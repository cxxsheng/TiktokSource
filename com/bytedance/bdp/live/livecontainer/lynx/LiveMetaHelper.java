package com.bytedance.bdp.live.livecontainer.lynx;

import X.C0H2V;
import X.C1796940wkj;
import X.C19780412Kp;
import android.content.Context;
import com.bytedance.bdp.bdpbase.core.BdpSDKInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.live.livecontainer.base.LiveContainerParams;
import com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo;
import com.bytedance.bdp.live.livecontainer.meta.LiveMeta;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LiveMetaHelper {
    public static final LiveMetaHelper INSTANCE = new LiveMetaHelper();
    public static final String LIZ = "aid";
    public static final String LIZIZ = Constants.EXTRA_KEY_APP_VERSION;
    public static final String LIZJ = "target";
    public static final String LIZLLL = "meta_basepath";
    public static final String LJ = "meta_baseurl";
    public static final String LJFF = "meta_channel";
    public static final String LJI = "meta_deviceid";
    public static final String LJII = "meta_download";
    public static final String LJIIIIZZ = "meta_decompress";

    public final String getKEY_AID() {
        return LIZ;
    }

    public final String getKEY_APP_VERSION() {
        return LIZIZ;
    }

    public final String getKEY_META_BASEPATH() {
        return LIZLLL;
    }

    public final String getKEY_META_BASEURL() {
        return LJ;
    }

    public final String getKEY_META_DECOMPRESS() {
        return LJIIIIZZ;
    }

    public final String getKEY_TARGET() {
        return LIZJ;
    }

    public final void useMeta(final Context context, LiveSchemaInfo liveSchemaInfo, LiveContainerParams liveContainerParams, final LiveMeta.LiveMetaListener liveMetaListener) {
        boolean zBooleanValue;
        BdpHostInfo hostInfo;
        BdpHostInfo hostInfo2;
        BdpHostInfo hostInfo3;
        BdpHostInfo hostInfo4;
        BdpInfoService bdpInfoService = (BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class);
        final C1796940wkj c1796940wkj = new C1796940wkj();
        boolean zBooleanValue2 = true;
        try {
            String str = C19780412Kp.LIZIZ(context).LIZJ;
            Intrinsics.checkExpressionValueIsNotNull(str, "getCode(context).code");
            c1796940wkj.LIZLLL = str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.l.livecontainer.ly.LiveMetaHelper", "createMetaInfoParams", "java/lang/Exception", ProfileManager.VERSION);
            c1796940wkj.LIZ = true;
            ((ArrayList) c1796940wkj.LIZIZ).add("Failed to generate TTCode");
        }
        Object obj = liveContainerParams.getMap().get(LIZLLL);
        Object obj2 = null;
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str2 = (String) obj;
        String str3 = "";
        if (str2 == null) {
            c1796940wkj.LIZ = true;
            ((ArrayList) c1796940wkj.LIZIZ).add("Missing basic path to store downloaded files");
            str2 = "";
        }
        c1796940wkj.LJIIJ = str2;
        Object obj3 = liveContainerParams.getMap().get(LJ);
        if (!(obj3 instanceof String)) {
            obj3 = null;
        }
        String str4 = (String) obj3;
        if (str4 == null) {
            c1796940wkj.LIZ = true;
            ((ArrayList) c1796940wkj.LIZIZ).add("Missing basic url to fetch meta info");
        } else {
            str3 = str4;
        }
        c1796940wkj.LIZJ = str3;
        Object obj4 = liveContainerParams.getMap().get(LIZJ);
        if (obj4 != null) {
            c1796940wkj.LJIIIZ = (String) obj4;
            Object obj5 = liveContainerParams.getMap().get(LIZ);
            if (!(obj5 instanceof String)) {
                obj5 = null;
            }
            String appId = (String) obj5;
            if (appId != null || (bdpInfoService != null && (hostInfo4 = bdpInfoService.getHostInfo()) != null && (appId = hostInfo4.getAppId()) != null)) {
                c1796940wkj.LJIIIIZZ = appId;
            } else {
                c1796940wkj.LIZ = true;
                ((ArrayList) c1796940wkj.LIZIZ).add("AID is null");
            }
            Object obj6 = liveContainerParams.getMap().get(LIZIZ);
            if (!(obj6 instanceof String)) {
                obj6 = null;
            }
            String versionName = (String) obj6;
            if (versionName != null || (bdpInfoService != null && (hostInfo3 = bdpInfoService.getHostInfo()) != null && (versionName = hostInfo3.getVersionName()) != null)) {
                c1796940wkj.LJII = versionName;
            } else {
                c1796940wkj.LIZ = true;
                ((ArrayList) c1796940wkj.LIZIZ).add("APP VERSION is null");
            }
            Object obj7 = liveContainerParams.getMap().get(LJFF);
            if (!(obj7 instanceof String)) {
                obj7 = null;
            }
            String channel = (String) obj7;
            if (channel != null || (bdpInfoService != null && (hostInfo2 = bdpInfoService.getHostInfo()) != null && (channel = hostInfo2.getChannel()) != null)) {
                c1796940wkj.LJIIL = channel;
            } else {
                c1796940wkj.LIZ = true;
                ((ArrayList) c1796940wkj.LIZIZ).add("CHANNEL is null");
            }
            Object obj8 = liveContainerParams.getMap().get(LJI);
            if (!(obj8 instanceof String)) {
                obj8 = null;
            }
            String deviceId = (String) obj8;
            if (deviceId != null || (bdpInfoService != null && (hostInfo = bdpInfoService.getHostInfo()) != null && (deviceId = hostInfo.getDeviceId(liveSchemaInfo.getAppId())) != null)) {
                c1796940wkj.LJIIJJI = deviceId;
            } else {
                c1796940wkj.LIZ = true;
                ((ArrayList) c1796940wkj.LIZIZ).add("DEVICE ID is null");
            }
            Object obj9 = liveContainerParams.getMap().get(LJII);
            if (!(obj9 instanceof Boolean)) {
                obj9 = null;
            }
            Boolean bool = (Boolean) obj9;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            c1796940wkj.LJIILJJIL = zBooleanValue;
            Object obj10 = liveContainerParams.getMap().get(LJIIIIZZ);
            if (obj10 instanceof Boolean) {
                obj2 = obj10;
            }
            Boolean bool2 = (Boolean) obj2;
            if (bool2 != null) {
                zBooleanValue2 = bool2.booleanValue();
            }
            c1796940wkj.LJIILL = zBooleanValue2;
            BdpManager inst = BdpManager.getInst();
            Intrinsics.checkExpressionValueIsNotNull(inst, "BdpManager.getInst()");
            BdpSDKInfo sdkInfo = inst.getSDKInfo();
            Intrinsics.checkExpressionValueIsNotNull(sdkInfo, "sdkInfo");
            Intrinsics.checkExpressionValueIsNotNull(sdkInfo.getBdpSDKVersion(), "sdkInfo.bdpSDKVersion");
            c1796940wkj.LJ = liveSchemaInfo.getVersionType();
            c1796940wkj.LJFF = liveSchemaInfo.getAppId();
            c1796940wkj.LJIILIIL = (String) liveSchemaInfo.e.getValue();
            if (c1796940wkj.LIZ) {
                liveMetaListener.onMetaFail(LiveMeta.INSTANCE.getSTAGE_PARSE_PARAMS(), (String) CollectionsKt___CollectionsKt.firstOrNull((List) c1796940wkj.LIZIZ));
                return;
            } else {
                C0H2V.LIZ.executeIO(new Runnable() { // from class: X.0wdU
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e5, code lost:
                    
                        if (r0 != null) goto L30;
                     */
                    /* JADX WARN: Type inference failed for: r3v7, types: [X.0wdV] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 520
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1792450wdU.run():void");
                    }
                });
                return;
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
    }
}
