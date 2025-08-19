package com.bytedance.bdlocation.bytelocation;

import X.C21760519zE;
import X.C21760619zF;
import X.InterfaceC21761119zK;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.api.location.ByteLocationClientOption;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.BaseLocate;
import com.bytedance.bdlocation.callback.BDLocationCallback;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.client.BDPoint;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;

/* loaded from: classes41.dex */
public class ByteLocationImpl extends BaseLocate {
    public ByteListener mByteListener;
    public Handler mHandler;
    public C21760519zE mLocationClient;

    @Override // com.bytedance.bdlocation.api.ILocate
    public float calculateLineDistance(BDPoint bDPoint, BDPoint bDPoint2) {
        return -1.0f;
    }

    @Override // com.bytedance.bdlocation.api.ILocate
    public BDPoint convertGCJ02(BDPoint bDPoint) {
        return null;
    }

    @Override // com.bytedance.bdlocation.api.ILocate
    public String getLocateName() {
        return "ByteLocation";
    }

    @Override // com.bytedance.bdlocation.api.ILocate
    public boolean isAMapDataAvailable(double d, double d2) {
        return true;
    }

    @Override // com.bytedance.bdlocation.api.ILocate
    public void stopLocation() {
        Logger.i("ByteLocationImpl: stopLocation() is executed.");
        this.mHandler = null;
        C21760519zE c21760519zE = this.mLocationClient;
        if (c21760519zE != null) {
            ByteListener byteListener = this.mByteListener;
            if (byteListener != null) {
                ((CopyOnWriteArrayList) c21760519zE.LIZIZ.LIZIZ.LIZIZ).remove(byteListener);
                C21760519zE c21760519zE2 = this.mLocationClient;
                c21760519zE2.getClass();
                Logger.i("ByteLocationClient: release() is executed.");
                try {
                    C21760619zF c21760619zF = c21760519zE2.LIZIZ;
                    c21760619zF.LIZLLL();
                    ((CopyOnWriteArrayList) c21760619zF.LIZIZ.LIZIZ).clear();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.api.loc2.ByteLocationClient", "rel", "java/lang/Exception", ProfileManager.VERSION);
                    Logger.i("ByteLocationClient: release() has an error and the message: %s", e.getLocalizedMessage());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                this.mByteListener = null;
                this.mLocationClient = null;
            } else {
                throw new NullPointerException("listener should not null");
            }
        }
        onLocateStop("ByteLocation");
    }

    public ByteLocationImpl(Context context) {
        super(context);
    }

    private ByteLocationClientOption.LocationMode transLocationModel(LocationOption locationOption) {
        int mode = locationOption.getMode();
        if (mode == 0) {
            return ByteLocationClientOption.LocationMode.Battery_Saving;
        }
        if (mode == 1) {
            return ByteLocationClientOption.LocationMode.Device_Sensors;
        }
        return ByteLocationClientOption.LocationMode.Hight_Accuracy;
    }

    public class ByteListener implements InterfaceC21761119zK {
        public BDLocationCallback mCallback;
        public Handler mHandler;
        public long mLocationStartTime = SystemClock.elapsedRealtime();
        public LocationOption mOption;

        @Override // X.InterfaceC21761119zK
        public void onError(BDLocationException bDLocationException) throws JSONException {
            if (this.mOption.isOnceLocation()) {
                LocationMonitor.doDesiredLocationDuration(ByteLocationImpl.this.getLocateName(), SystemClock.elapsedRealtime() - this.mLocationStartTime, bDLocationException.getCode(), bDLocationException.getDetailMessage(), null, this.mOption.isChineseRegion(), 0);
            } else {
                LocationMonitor.doContinueLocation(ByteLocationImpl.this.getLocateName(), bDLocationException.getCode(), bDLocationException.getDetailMessage(), this.mOption.isChineseRegion(), 0, "", null);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ByteLocationImpl: ByteListener onError() and the message is ");
            sb.append(bDLocationException.getMessage());
            Logger.i(StringBuilderCache.release(sb));
            this.mCallback.onError(bDLocationException);
        }

        @Override // X.InterfaceC21761119zK
        public void onLocationChanged(final BDLocation bDLocation) throws JSONException {
            String address;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ByteLocationImpl: ByteListener onLocationChanged() is executed and the location is ");
            if (bDLocation == null) {
                address = "";
            } else {
                address = bDLocation.getAddress();
            }
            sb.append(address);
            Logger.i(StringBuilderCache.release(sb));
            Handler handler = this.mHandler;
            if (handler != null && bDLocation != null) {
                handler.post(new Runnable() { // from class: com.bytedance.bdlocation.bytelocation.ByteLocationImpl.ByteListener.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        if (ByteListener.this.mCallback != null) {
                            bDLocation.setLocationMs(System.currentTimeMillis());
                            if (ByteListener.this.mOption.isOnceLocation()) {
                                LocationMonitor.locationTraceLogEnd(ByteListener.this.mOption.getLocationTraceLogger(), "core_locate_duration");
                                String locateName = ByteLocationImpl.this.getLocateName();
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                ByteListener byteListener = ByteListener.this;
                                LocationMonitor.doDesiredLocationDuration(locateName, jElapsedRealtime - byteListener.mLocationStartTime, "200", "success", null, byteListener.mOption.isChineseRegion(), bDLocation.getLocationType());
                            } else {
                                LocationMonitor.doContinueLocation(ByteLocationImpl.this.getLocateName(), "200", "success", ByteListener.this.mOption.isChineseRegion(), bDLocation.getLocationType(), "", null);
                            }
                            ByteListener.this.mCallback.onLocationChanged(bDLocation);
                        }
                    }
                });
                return;
            }
            BDLocationException bDLocationException = new BDLocationException("byte location error", "ByteLocation", "42");
            if (this.mOption.isOnceLocation()) {
                LocationMonitor.locationTraceLogEnd(this.mOption.getLocationTraceLogger(), "core_locate_duration");
                LocationMonitor.doDesiredLocationDuration(ByteLocationImpl.this.getLocateName(), SystemClock.elapsedRealtime() - this.mLocationStartTime, "42", "byte location error", null, this.mOption.isChineseRegion(), 0);
            } else {
                LocationMonitor.doContinueLocation(ByteLocationImpl.this.getLocateName(), bDLocationException.getCode(), bDLocationException.getDetailMessage(), this.mOption.isChineseRegion(), 0, "", null);
            }
            this.mCallback.onError(bDLocationException);
        }

        public ByteListener(Handler handler, BDLocationCallback bDLocationCallback, LocationOption locationOption) {
            this.mHandler = handler;
            this.mCallback = bDLocationCallback;
            this.mOption = locationOption;
            LocationMonitor.locationTraceLogBegin(this.mOption.getLocationTraceLogger(), "core_locate_duration");
        }
    }

    private C21760519zE buildClient(LocationOption locationOption) {
        ByteLocationClientOption byteLocationClientOption = new ByteLocationClientOption(locationOption);
        if (locationOption != null && locationOption.getGeocodeMode() == 0) {
            byteLocationClientOption.LIZLLL = 0;
        } else {
            byteLocationClientOption.LIZLLL = 1;
        }
        long interval = locationOption.getInterval();
        if (interval <= 0) {
            byteLocationClientOption.LIZ = 0L;
        } else if (interval < 1000) {
            byteLocationClientOption.LIZ = 1000L;
        } else {
            byteLocationClientOption.LIZ = interval;
        }
        byteLocationClientOption.LJ = transLocationModel(locationOption);
        byteLocationClientOption.LJI = locationOption.getUploadInterval();
        byteLocationClientOption.LJII = locationOption.getUploadSource();
        byteLocationClientOption.LJIIJ = locationOption.getTriggerType();
        byteLocationClientOption.LJFF = locationOption.getLocationTimeOutMs();
        byteLocationClientOption.LJIIJJI = locationOption.isOnceLocation();
        byteLocationClientOption.LJIIL = locationOption.isLatestAdminVersion();
        byteLocationClientOption.LJIILIIL = locationOption.getBpeaCert();
        byteLocationClientOption.LJIILJJIL = locationOption.getStartLocationTime();
        byteLocationClientOption.LJIIIIZZ = locationOption.getLocationExtraBean();
        byteLocationClientOption.LJIIIZ = locationOption.getExtra();
        byteLocationClientOption.LJIILL = locationOption.getLocationTraceLogger();
        byteLocationClientOption.LJIILLIIL = locationOption.getLocateId();
        byteLocationClientOption.LJIIZILJ = locationOption.getLocationExtraDataServer();
        C21760519zE c21760519zE = new C21760519zE(BDLocationConfig.getContext());
        c21760519zE.LIZ = byteLocationClientOption;
        return c21760519zE;
    }

    @Override // com.bytedance.bdlocation.api.ILocate
    public void startLocation(BDLocationCallback bDLocationCallback, LocationOption locationOption, Looper looper) {
        Logger.i("location-trace-core ByteLocationImpl: startLocation() is executed.");
        if (!locationOption.isOnceLocation()) {
            startContinuousLocation(bDLocationCallback, locationOption, looper);
        } else {
            startOnceLocation(bDLocationCallback, locationOption, looper);
        }
    }

    private void startOnceLocation(BDLocationCallback bDLocationCallback, LocationOption locationOption, Looper looper) {
        Logger.i("ByteLocationImpl: startOnceLocation() is executed.");
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "ByteLocationImpl_startOnceLocation_handler");
        C21760519zE c21760519zEBuildClient = buildClient(locationOption);
        c21760519zEBuildClient.LIZ(new ByteListener(transmitHandler, bDLocationCallback, locationOption));
        c21760519zEBuildClient.LIZIZ();
        onLocateStart("ByteLocation");
    }

    private void startContinuousLocation(BDLocationCallback bDLocationCallback, LocationOption locationOption, Looper looper) {
        if (this.mLocationClient != null) {
            stopLocation();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ByteLocationImpl: startContinuousLocation() is executed and the interval is ");
        sb.append(locationOption.getInterval());
        Logger.i(StringBuilderCache.release(sb));
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "ByteLocationImpl_startContinuousLocation_mHandler");
        this.mHandler = transmitHandler;
        this.mLocationClient = buildClient(locationOption);
        ByteListener byteListener = new ByteListener(this.mHandler, bDLocationCallback, locationOption);
        this.mByteListener = byteListener;
        this.mLocationClient.LIZ(byteListener);
        this.mLocationClient.LIZIZ();
        onLocateStart("ByteLocation");
    }
}
