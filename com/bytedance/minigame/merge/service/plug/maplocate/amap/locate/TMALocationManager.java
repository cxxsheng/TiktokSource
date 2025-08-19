package com.bytedance.minigame.merge.service.plug.maplocate.amap.locate;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.core.SuggestionCity;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch;
import com.byted.mgl.merge.service.api.location.Locator;
import com.byted.mgl.merge.service.api.location.LocatorService;
import com.byted.mgl.merge.service.model.BdpLatLng;
import com.byted.mgl.merge.service.model.BdpLocation;
import com.byted.mgl.merge.service.model.BdpLocator;
import com.byted.mgl.merge.service.model.BdpPoiInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes30.dex */
public class TMALocationManager implements BdpLocator {
    public Context context;
    public BdpLocator.ILocationListener mMainListener;
    public ArrayList<Locator> mImpls = new ArrayList<>();
    public List<BdpLocator.ILocationListener> mListeners = new CopyOnWriteArrayList();
    public int useCount = 0;

    @Override // com.byted.mgl.merge.service.model.BdpLocator
    public BdpLocation getLastKnwonLocation() {
        BdpLocation lastKnownLocation;
        Iterator<Locator> it = this.mImpls.iterator();
        while (it.hasNext()) {
            Locator next = it.next();
            if (next != null && (lastKnownLocation = next.getLastKnownLocation()) != null) {
                return lastKnownLocation;
            }
        }
        return null;
    }

    @Override // com.byted.mgl.merge.service.model.BdpLocator
    public synchronized void stopLocate(BdpLocator.ILocationListener iLocationListener) {
        if (!this.mListeners.contains(iLocationListener)) {
            return;
        }
        this.mListeners.remove(iLocationListener);
        int i = this.useCount - 1;
        this.useCount = i;
        if (i == 0) {
            Iterator<Locator> it = this.mImpls.iterator();
            while (it.hasNext()) {
                Locator next = it.next();
                next.setLocationChangeListener(null);
                next.stopLocate();
            }
        }
    }

    public TMALocationManager(Context context) {
        if (context != null) {
            this.context = context;
            Context applicationContext = context.getApplicationContext();
            this.mMainListener = new BdpLocator.ILocationListener() { // from class: com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.TMALocationManager.1
                @Override // com.byted.mgl.merge.service.model.BdpLocator.ILocationListener
                public void onLocationChanged(BdpLocation bdpLocation) {
                    if (bdpLocation == null) {
                        return;
                    }
                    synchronized (TMALocationManager.this) {
                        Iterator<BdpLocator.ILocationListener> it = TMALocationManager.this.mListeners.iterator();
                        while (it.hasNext()) {
                            it.next().onLocationChanged(bdpLocation);
                        }
                    }
                }
            };
            Locator locationImpl = ((LocatorService) BdpManager.getInst().getService(LocatorService.class)).getLocationImpl(applicationContext);
            if (locationImpl != null) {
                this.mImpls.add(locationImpl);
                return;
            }
            try {
                this.mImpls.add(new GaodeLocationImpl(applicationContext));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.se.plu1.map1.am.loc7.tma4", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("TMALocationManager", "amap init exception，maybe not depend", th);
            }
            this.mImpls.add(new SystemLocationImpl(applicationContext));
            return;
        }
        throw new RuntimeException("null context");
    }

    @Override // com.byted.mgl.merge.service.model.BdpLocator
    public synchronized void startLocate(BdpLocator.LocateConfig locateConfig, BdpLocator.ILocationListener iLocationListener) {
        this.useCount++;
        this.mListeners.add(iLocationListener);
        if (this.useCount == 1) {
            Iterator<Locator> it = this.mImpls.iterator();
            while (it.hasNext()) {
                Locator next = it.next();
                if (next != null) {
                    next.setLocationChangeListener(this.mMainListener);
                    next.startLocate(locateConfig.isUseGps);
                }
            }
        }
    }

    /* loaded from: classes41.dex */
    public static class LatLngPoiSearchTask implements BdpLocator.ISearchTask, PoiSearch.OnPoiSearchListener {
        public BdpLocator.PoiResultCallback callback;
        public Context context;
        public volatile boolean isCancel;
        public double latitude;
        public double longitude;
        public int page;
        public int pageSize;
        public int searchRadiusInMeters;

        @Override // com.byted.mgl.merge.service.model.BdpLocator.ISearchTask
        public void cancel() {
            this.isCancel = true;
        }

        @Override // com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener
        public void onPoiItemSearched(PoiItem poiItem, int i) {
        }

        @Override // com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener
        public void onPoiSearched(PoiResult poiResult, int i) {
            String provinceName;
            if (!this.isCancel) {
                if (poiResult != null && i == 1000) {
                    ArrayList arrayList = new ArrayList(this.pageSize);
                    if (poiResult.getPois() != null) {
                        Iterator<PoiItem> it = poiResult.getPois().iterator();
                        while (it.hasNext()) {
                            PoiItem next = it.next();
                            BdpPoiInfo bdpPoiInfo = new BdpPoiInfo();
                            bdpPoiInfo.poiName = next.getTitle();
                            LatLonPoint latLonPoint = next.getLatLonPoint();
                            bdpPoiInfo.latLng = new BdpLatLng(latLonPoint.getLatitude(), latLonPoint.getLongitude());
                            bdpPoiInfo.distanceInMeter = next.getDistance();
                            if (!TextUtils.isEmpty(next.getSnippet())) {
                                provinceName = next.getSnippet();
                            } else {
                                provinceName = next.getProvinceName();
                            }
                            bdpPoiInfo.poiAddress = provinceName;
                            arrayList.add(bdpPoiInfo);
                        }
                    }
                    if (!this.isCancel) {
                        this.callback.onSucceed(arrayList);
                        return;
                    }
                    return;
                }
                this.callback.onFailed();
            }
        }

        public LatLngPoiSearchTask(Context context, BdpLatLng bdpLatLng, int i, int i2, int i3, BdpLocator.PoiResultCallback poiResultCallback) {
            this.context = context;
            if (bdpLatLng != null) {
                double d = bdpLatLng.latitude;
                this.latitude = d;
                double d2 = bdpLatLng.longitude;
                this.longitude = d2;
                this.searchRadiusInMeters = i3;
                this.pageSize = i;
                this.page = i2;
                this.callback = poiResultCallback;
                doSearch(d, d2, i, i2, i3, poiResultCallback);
            }
        }

        private void doSearch(double d, double d2, int i, int i2, int i3, BdpLocator.PoiResultCallback poiResultCallback) {
            PoiSearch.Query query = new PoiSearch.Query("", "", null);
            query.setPageSize(i);
            query.setPageNum(i2);
            try {
                PoiSearch poiSearch = new PoiSearch(this.context, query);
                poiSearch.setBound(new PoiSearch.SearchBound(new LatLonPoint(d, d2), i3));
                poiSearch.setOnPoiSearchListener(this);
                poiSearch.searchPOIAsyn();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.se.plu1.map1.am.loc7.tma6", "dosea", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
    }

    /* loaded from: classes41.dex */
    public static class KeywordPoiSearchTask implements BdpLocator.ISearchTask, PoiSearch.OnPoiSearchListener {
        public BdpLocator.PoiResultCallback callback;
        public String city;
        public Context context;
        public final BdpLatLng currentLocation;
        public volatile boolean isCancel;
        public String keyword;
        public int page;
        public int pageSize;

        @Override // com.byted.mgl.merge.service.model.BdpLocator.ISearchTask
        public void cancel() {
            this.isCancel = true;
        }

        @Override // com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener
        public void onPoiItemSearched(PoiItem poiItem, int i) {
        }

        @Override // com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener
        public void onPoiSearched(PoiResult poiResult, int i) {
            List<SuggestionCity> searchSuggestionCitys;
            if (!this.isCancel) {
                if (poiResult != null && i == 1000) {
                    ArrayList<PoiItem> pois = poiResult.getPois();
                    if ((pois == null || pois.isEmpty()) && TextUtils.isEmpty(this.city) && (searchSuggestionCitys = poiResult.getSearchSuggestionCitys()) != null && !searchSuggestionCitys.isEmpty() && !this.isCancel) {
                        doSearch(this.currentLocation, this.keyword, searchSuggestionCitys.get(0).getCityName(), this.pageSize, this.page);
                        return;
                    }
                    ArrayList arrayList = new ArrayList(this.pageSize);
                    if (pois != null && !pois.isEmpty()) {
                        Iterator<PoiItem> it = poiResult.getPois().iterator();
                        while (it.hasNext()) {
                            PoiItem next = it.next();
                            BdpPoiInfo bdpPoiInfo = new BdpPoiInfo();
                            bdpPoiInfo.poiName = next.getTitle();
                            LatLonPoint latLonPoint = next.getLatLonPoint();
                            bdpPoiInfo.latLng = new BdpLatLng(latLonPoint.getLatitude(), latLonPoint.getLongitude());
                            bdpPoiInfo.distanceInMeter = next.getDistance();
                            bdpPoiInfo.poiAddress = next.getSnippet();
                            arrayList.add(bdpPoiInfo);
                        }
                    }
                    if (!this.isCancel) {
                        this.callback.onSucceed(arrayList);
                        return;
                    }
                    return;
                }
                this.callback.onFailed();
            }
        }

        private void doSearch(BdpLatLng bdpLatLng, String str, String str2, int i, int i2) {
            this.city = str2;
            PoiSearch.Query query = new PoiSearch.Query(str, "", str2);
            query.setPageSize(i);
            if (bdpLatLng != null) {
                query.setLocation(new LatLonPoint(bdpLatLng.latitude, bdpLatLng.longitude));
            }
            query.setPageNum(i2);
            try {
                PoiSearch poiSearch = new PoiSearch(this.context, query);
                poiSearch.setOnPoiSearchListener(this);
                poiSearch.searchPOIAsyn();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.se.plu1.map1.am.loc7.tma8", "dosea", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }

        public KeywordPoiSearchTask(Context context, BdpLatLng bdpLatLng, String str, String str2, int i, int i2, BdpLocator.PoiResultCallback poiResultCallback) {
            this.context = context;
            this.keyword = str;
            this.pageSize = i;
            this.page = i2;
            this.callback = poiResultCallback;
            this.currentLocation = bdpLatLng;
            doSearch(bdpLatLng, str, str2, i, i2);
        }
    }

    @Override // com.byted.mgl.merge.service.model.BdpLocator
    public BdpLocator.ISearchTask searchPoiListByLatLng(BdpLatLng bdpLatLng, int i, int i2, int i3, BdpLocator.PoiResultCallback poiResultCallback) {
        Locator locationImpl = ((LocatorService) BdpManager.getInst().getService(LocatorService.class)).getLocationImpl(this.context);
        if (locationImpl != null) {
            return locationImpl.searchPoiListByLatLng(this.context, bdpLatLng, i, i2, i3, poiResultCallback);
        }
        if (bdpLatLng != null) {
            return new LatLngPoiSearchTask(this.context, bdpLatLng, i, i2, i3, poiResultCallback);
        }
        return null;
    }

    @Override // com.byted.mgl.merge.service.model.BdpLocator
    public BdpLocator.ISearchTask searchPoiListByKeyword(BdpLatLng bdpLatLng, String str, String str2, int i, int i2, BdpLocator.PoiResultCallback poiResultCallback) {
        LocatorService locatorService = (LocatorService) BdpManager.getInst().getService(LocatorService.class);
        if (locatorService.getLocationImpl(this.context) != null) {
            return locatorService.getLocationImpl(this.context).searchPoiListByKeyword(this.context, bdpLatLng, str, str2, i, i2, poiResultCallback);
        }
        return new KeywordPoiSearchTask(this.context, bdpLatLng, str, str2, i, i2, poiResultCallback);
    }
}
