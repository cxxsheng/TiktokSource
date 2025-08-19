package com.bytedance.bdlocation.service;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.api.IBPEALocal;
import com.bytedance.bdlocation.api.IBeaconManager;
import com.bytedance.bdlocation.api.ILocate;
import com.bytedance.bdlocation.api.IManager;
import com.bytedance.bdlocation.api.IRegionDataCore;
import com.bytedance.bdlocation.api.IShakeManager;
import com.bytedance.bdlocation.api.ITraceRouteManager;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.provider.DefaultBeaconProvider;
import com.bytedance.bdlocation.provider.DefaultBpeaProvider;
import com.bytedance.bdlocation.provider.DefaultRegionDataCore;
import com.bytedance.bdlocation.provider.DefaultShakeProvider;
import com.bytedance.bdlocation.provider.DefaultTraceRouteProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes41.dex */
public class BDLocationExtrasService {
    public static ILocate sAmapLocate;
    public static volatile IBPEALocal sBPEAManager;
    public static IBeaconManager sBeaconManager;
    public static ILocate sByteLocate;
    public static ILocate sGmapLocate;
    public static IRegionDataCore sIRegionDataCore;
    public static ILocate sMockLocate;
    public static IShakeManager sShakeManager;
    public static ILocate sSysLocate;
    public static ILocate sTmapLocate;
    public static ITraceRouteManager sTraceRouteManager;

    public static ILocate getNewAMapLocate() {
        return (ILocate) getLocalManager("com.bytedance.bdlocation.amap.AMapLocationImpl");
    }

    public static synchronized ILocate getAmapLocate() {
        if (sAmapLocate == null) {
            sAmapLocate = (ILocate) getLocalManager("com.bytedance.bdlocation.amap.AMapLocationImpl");
        }
        return sAmapLocate;
    }

    public static synchronized ILocate getByteLocate() {
        if (sByteLocate == null) {
            sByteLocate = (ILocate) getLocalManager("com.bytedance.bdlocation.bytelocation.ByteLocationImpl");
        }
        return sByteLocate;
    }

    public static synchronized ILocate getGmapLocate() {
        if (sGmapLocate == null) {
            sGmapLocate = (ILocate) getLocalManager("com.bytedance.bdlocation.glocation.GoogleLocationImpl");
        }
        return sGmapLocate;
    }

    public static synchronized ILocate getMockLocate() {
        if (sMockLocate == null) {
            sMockLocate = (ILocate) getLocalManager("com.bytedance.bdlocation.locationmock.MockLocationImpl");
        }
        return sMockLocate;
    }

    public static synchronized ILocate getTmapLocate() {
        if (sTmapLocate == null) {
            sTmapLocate = (ILocate) getLocalManager("com.bytedance.bdlocation.tencent.TencentLocationImpl");
        }
        return sTmapLocate;
    }

    public static IBPEALocal getBPEAManager() {
        IBPEALocal iBPEALocal;
        IBPEALocal iBPEALocal2 = sBPEAManager;
        if (iBPEALocal2 != null) {
            return iBPEALocal2;
        }
        synchronized (BDLocationExtrasService.class) {
            if (sBPEAManager == null && BDLocationConfig.enableBpea()) {
                sBPEAManager = (IBPEALocal) getLocalManager("com.bytedance.location_bpea.BPEAManager");
            }
            if (sBPEAManager == null) {
                sBPEAManager = new DefaultBpeaProvider();
            }
            iBPEALocal = sBPEAManager;
        }
        return iBPEALocal;
    }

    public static synchronized IBeaconManager getBeaconManager() {
        if (sBeaconManager == null) {
            sBeaconManager = (IBeaconManager) getLocalManager("com.bytedance.byte_beacon.BeaconManagerImpl");
        }
        if (sBeaconManager == null) {
            sBeaconManager = new DefaultBeaconProvider();
        }
        return sBeaconManager;
    }

    public static synchronized IRegionDataCore getRegionDataCore() {
        if (sIRegionDataCore == null) {
            sIRegionDataCore = (IRegionDataCore) getLocalManager("com.bytedance.region_data.RegionDataCore");
        }
        if (sIRegionDataCore == null) {
            sIRegionDataCore = new DefaultRegionDataCore();
        }
        return sIRegionDataCore;
    }

    public static synchronized IShakeManager getShakeManager() {
        if (sShakeManager == null) {
            sShakeManager = (IShakeManager) getLocalManager("com.bytedance.bdlocation_impl.shake.ShakeManager");
        }
        if (sShakeManager == null) {
            sShakeManager = new DefaultShakeProvider();
        }
        return sShakeManager;
    }

    public static synchronized ITraceRouteManager getTraceRouteManager() {
        if (sTraceRouteManager == null) {
            sTraceRouteManager = (ITraceRouteManager) getLocalManager("com.bytedance.bdlocation.traceroute.TraceRouterCore");
        }
        if (sTraceRouteManager == null) {
            sTraceRouteManager = new DefaultTraceRouteProvider();
        }
        return sTraceRouteManager;
    }

    public static void setAmapLocate(ILocate iLocate) {
        sAmapLocate = iLocate;
    }

    public static void setByteLocate(ILocate iLocate) {
        sByteLocate = iLocate;
    }

    public static void setGmapLocate(ILocate iLocate) {
        sGmapLocate = iLocate;
    }

    public static void setShakeManager(IShakeManager iShakeManager) {
        sShakeManager = iShakeManager;
    }

    public static IBPEALocal getBPEAManagerWithTag(boolean z) {
        if (z) {
            return new DefaultBpeaProvider();
        }
        return getBPEAManager();
    }

    public static synchronized ILocate getSysLocate(Context context) {
        if (sSysLocate == null) {
            sSysLocate = new SystemBaseLocationImpl(context);
        }
        return sSysLocate;
    }

    public static IManager getLocalManager(String str) {
        IManager iManager = null;
        try {
            IManager iManager2 = (IManager) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getConstructor(Context.class).newInstance(BDLocationConfig.getContext());
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getLocalManager:");
                sb.append(str);
                Logger.d(StringBuilderCache.release(sb));
                return iManager2;
            } catch (Throwable th) {
                th = th;
                iManager = iManager2;
                CatcherTrace.reportThrowable(th, "c.b.bdl.se.BDLocationExtrasService", "getLocalManager", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BDLocationExtrasService getLocalManager error：");
                sb2.append(th.toString());
                Logger.i(StringBuilderCache.release(sb2));
                return iManager;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static synchronized ILocate getLocate(Context context, int i) {
        ILocate sysLocate;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                sysLocate = null;
                            } else {
                                sysLocate = getTmapLocate();
                            }
                        } else {
                            sysLocate = getMockLocate();
                        }
                    } else {
                        sysLocate = getByteLocate();
                    }
                } else {
                    sysLocate = getGmapLocate();
                }
            } else {
                sysLocate = getAmapLocate();
            }
        } else {
            sysLocate = getSysLocate(context);
        }
        return sysLocate;
    }
}
