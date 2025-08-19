package com.bytedance.minigame.merge.service.plug.maplocate.amap.locate;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.location.Locator;
import com.byted.mgl.merge.service.model.BdpCoordinateTransformUtil;
import com.byted.mgl.merge.service.model.BdpLatLng;
import com.byted.mgl.merge.service.model.BdpLocation;
import com.byted.mgl.merge.service.model.BdpLocator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AbsLocationProvider implements Locator {
    public boolean isStarted;
    public volatile BdpLocation mLastLocData = getLocationCache();
    public BdpLocator.ILocationListener mOnLocationChangedListener;
    public SharedPreferences mPreferences;

    public abstract int getLocationType();

    public abstract String getSharedPreferenceSaveKey();

    public abstract void onRealLocateStart(boolean z);

    public abstract void onRealLocateStop();

    @Override // com.byted.mgl.merge.service.api.location.Locator
    public BdpLocator.ISearchTask searchPoiListByKeyword(Context context, BdpLatLng bdpLatLng, String str, String str2, int i, int i2, BdpLocator.PoiResultCallback poiResultCallback) {
        return null;
    }

    @Override // com.byted.mgl.merge.service.api.location.Locator
    public BdpLocator.ISearchTask searchPoiListByLatLng(Context context, BdpLatLng bdpLatLng, int i, int i2, int i3, BdpLocator.PoiResultCallback poiResultCallback) {
        return null;
    }

    @Override // com.byted.mgl.merge.service.api.location.Locator
    public void stopLocate() {
        if (!this.isStarted) {
            return;
        }
        this.isStarted = false;
        onRealLocateStop();
    }

    @Override // com.byted.mgl.merge.service.api.location.Locator
    public BdpLocation getLastKnownLocation() {
        if (this.mLastLocData == null) {
            return null;
        }
        new BdpLocation(this.mLastLocData);
        return new BdpLocation(this.mLastLocData);
    }

    public BdpLocation getLocationCache() {
        try {
            String string = this.mPreferences.getString(getSharedPreferenceSaveKey(), null);
            if (!TextUtils.isEmpty(string)) {
                return BdpLocation.fromJson(new JSONObject(string));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.se.plu1.map1.am.loc7.abs107", "gloc1ca", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable(getSharedPreferenceSaveKey(), "onRealLocateStop", th);
        }
        return null;
    }

    @Override // com.byted.mgl.merge.service.api.location.Locator
    public void setLocationChangeListener(BdpLocator.ILocationListener iLocationListener) {
        this.mOnLocationChangedListener = iLocationListener;
    }

    public void notifyFailed(int i) {
        notifyFailed(i, 0);
    }

    @Override // com.byted.mgl.merge.service.api.location.Locator
    public void startLocate(boolean z) {
        if (this.isStarted) {
            return;
        }
        this.isStarted = true;
        onRealLocateStart(z);
    }

    public AbsLocationProvider(Context context) {
        this.mPreferences = KevaSpAopHook.getSharedPreferences(context, "sp_mgl_location", 0);
    }

    public void notifySuccess(BdpLocation bdpLocation) {
        if (bdpLocation != null && bdpLocation.getStatusCode() == 0 && BdpCoordinateTransformUtil.isValidLatLng(bdpLocation.getLatitude(), bdpLocation.getLongitude())) {
            bdpLocation.setLocType(getLocationType());
            BdpLocation bdpLocation2 = new BdpLocation(bdpLocation);
            this.mLastLocData = bdpLocation2;
            SharedPreferences.Editor editorEdit = this.mPreferences.edit();
            editorEdit.putString(getSharedPreferenceSaveKey(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(bdpLocation2.toJson()));
            editorEdit.apply();
            BdpLocator.ILocationListener iLocationListener = this.mOnLocationChangedListener;
            if (iLocationListener != null) {
                iLocationListener.onLocationChanged(new BdpLocation(bdpLocation2));
            }
        }
    }

    public void notifyFailed(int i, int i2) {
        BdpLocation bdpLocation = new BdpLocation("default");
        bdpLocation.setLocType(getLocationType());
        bdpLocation.setStatusCode(i);
        bdpLocation.setRawImplStatusCode(i2);
        BdpLocator.ILocationListener iLocationListener = this.mOnLocationChangedListener;
        if (iLocationListener != null) {
            iLocationListener.onLocationChanged(bdpLocation);
        }
    }
}
