package com.ss.android.ugc.aweme.ad.preload;

import X.C1033090csi;
import X.C1549510qJe;
import X.C1553810qQa;
import X.C8153030i;
import X.InterfaceC1545710qDW;
import X.InterfaceC1549070qIw;
import Y.ACallableS18S1100000_31;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.feed.preload.PreloadData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdLandPagePreloadServiceImpl implements IAdLandPagePreloadService {
    public static volatile AdLandPagePreloadServiceImpl LJIIIZ;
    public final String LIZ = "site";
    public final String LIZIZ = "third";
    public final String LIZJ = "\"/** adInfo **/\"";
    public final String LIZLLL = "preload_land_page_analytics";
    public String LJ = "";
    public String LJFF = "";
    public boolean LJI = true;
    public String LJII = "";
    public final Keva LJIIIIZZ = Keva.getRepo("commercial_preload_land_page_name");

    public static AdLandPagePreloadServiceImpl LJIILLIIL() {
        if (LJIIIZ == null) {
            synchronized (AdLandPagePreloadServiceImpl.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new AdLandPagePreloadServiceImpl();
                }
            }
        }
        return LJIIIZ;
    }

    static {
        int i = C1553810qQa.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService
    public final void LIZLLL() {
        PreloadAdWebHelper preloadAdWebHelper = PreloadAdWebHelper.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService
    public final void LIZ() {
        InterfaceC1545710qDW interfaceC1545710qDWLIZIZ = C1033090csi.LIZ.LIZIZ();
        if (interfaceC1545710qDWLIZIZ != null) {
            interfaceC1545710qDWLIZIZ.LIZ();
        }
    }

    public static IAdLandPagePreloadService LJIILL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdLandPagePreloadService.class, false);
        if (serviceFromMap != null) {
            return (IAdLandPagePreloadService) serviceFromMap;
        }
        return LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService
    public final boolean LJIILIIL() {
        InterfaceC1549070qIw interfaceC1549070qIwLIZJ;
        C1549510qJe c1549510qJe = C1033090csi.LIZ;
        if (c1549510qJe == null || (interfaceC1549070qIwLIZJ = c1549510qJe.LIZJ()) == null || !interfaceC1549070qIwLIZJ.LJIIZILJ()) {
            return false;
        }
        return true;
    }

    public final String LJIIZILJ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.LJI) {
                jSONObject.put("cid", this.LJII);
            } else {
                jSONObject.put("link_id", this.LJII);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.pre1.adl12", "glinex", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService
    public final JSONObject LJIIL(String str) {
        return C8153030i.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService
    public final String LIZIZ(Long l) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx_h5_");
        sb.append(l);
        sb.append('_');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService
    public final String LJIIJ(Long l) {
        if (l != null && l.longValue() > 0) {
            return this.LJIIIIZZ.getString(String.valueOf(l), "");
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService
    public final String LJ(String adInfo) {
        String string;
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        if (TextUtils.isEmpty(this.LJ)) {
            string = this.LJIIIIZZ.getString(this.LIZLLL, "");
        } else {
            string = this.LJ;
            Intrinsics.checkNotNull(string);
        }
        if (TextUtils.isEmpty(string)) {
            Intrinsics.checkNotNull(string);
            return string;
        }
        Intrinsics.checkNotNull(string);
        return StringsKt__StringsJVMKt.replace(string, this.LIZJ, adInfo, true);
    }

    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService
    public final void LJII(String str) {
        if (TextUtils.isEmpty(str)) {
            this.LJIIIIZZ.storeString(this.LIZLLL, "");
        } else {
            if (!TextUtils.isEmpty(this.LJ)) {
                return;
            }
            Task.callInBackground(new ACallableS18S1100000_31(this, str, 5));
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService
    public final String LJIIIIZZ(String str) {
        if (str != null) {
            if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "feed_site_", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "feed_third_", false, 2, (Object) null)) {
                if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "splash_site_", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "splash_third_", false, 2, (Object) null)) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "lynx_h5_", false, 2, (Object) null)) {
                        return "lynx_feed";
                    }
                    return "";
                }
                return "splash";
            }
            return "feed";
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService
    public final int LJIIIZ(String str) {
        if (!Intrinsics.areEqual(str, "9348182566307a39c7d3b8f71914abae") && !Intrinsics.areEqual(str, "2240075df776751327a0f078f51a39e6")) {
            InterfaceC1549070qIw interfaceC1549070qIwLIZJ = C1033090csi.LIZ.LIZJ();
            if (interfaceC1549070qIwLIZJ != null) {
                return interfaceC1549070qIwLIZJ.LJI();
            }
            return 10;
        }
        InterfaceC1549070qIw interfaceC1549070qIwLIZJ2 = C1033090csi.LIZ.LIZJ();
        if (interfaceC1549070qIwLIZJ2 != null) {
            return interfaceC1549070qIwLIZJ2.LIZLLL();
        }
        return 20;
    }

    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService
    public final int LJIIJJI(String str) {
        if (str != null) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) this.LIZ, false, 2, (Object) null)) {
                return 1;
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) this.LIZIZ, false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "lynx_h5_", false, 2, (Object) null)) {
                return 2;
            }
        }
        return 0;
    }

    public final void LJIJ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        eventMapBuilderNewBuilder.appendParam("sdk_url", this.LJFF);
        eventMapBuilderNewBuilder.appendParam("link_extra", LJIIZILJ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("staratlas_monitor_url_fail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl", "com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl", "sendStaratlasMonitorLog", "(ZLjava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService
    public final String LJFF(AwemeRawAd awemeRawAd) {
        String siteId;
        String channelName;
        PreloadData preloadData;
        if (awemeRawAd == null || (preloadData = awemeRawAd.getPreloadData()) == null || (siteId = preloadData.getSiteId()) == null) {
            siteId = "";
        }
        Long creativeId = null;
        if (awemeRawAd != null) {
            creativeId = awemeRawAd.getCreativeId();
            channelName = awemeRawAd.getChannelName();
        } else {
            channelName = null;
        }
        String strLJI = LJI(creativeId, siteId, "feed", channelName);
        if (strLJI != null && strLJI.length() > 0) {
            return strLJI;
        }
        String strLJI2 = LJI(creativeId, siteId, "splash", channelName);
        if (strLJI2 != null && strLJI2.length() > 0) {
            return strLJI2;
        }
        String strLJI3 = LJI(creativeId, siteId, "lynx_feed", channelName);
        if (strLJI3 == null || strLJI3.length() <= 0) {
            return "";
        }
        return strLJI3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService
    public final String LJIILJJIL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        switch (scene.hashCode()) {
            case -895866265:
                if (!scene.equals("splash")) {
                    return null;
                }
                return "4b23d2f9cfcf36f3fca6d5e78f3b7f98";
            case 3056825:
                if (!scene.equals("clue")) {
                    return null;
                }
                return "491404b69300c14a41ed45abda53bdd9";
            case 3138974:
                if (!scene.equals("feed")) {
                    return null;
                }
                return "4ab312f7094810afa84659d3dc6cf0fe";
            case 439403407:
                if (!scene.equals("lynx_splash")) {
                    return null;
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult();
                    return "2373bbcf94c1b893dad48961d0a2d086";
                }
                return (String) callScope.getCallResult().value;
            case 862628038:
                if (!scene.equals("lynx_feed")) {
                    return null;
                }
                return "2240075df776751327a0f078f51a39e6";
            case 1879139982:
                if (!scene.equals("playable")) {
                    return null;
                }
                return "2e00ab79b254b2f09ca94ea913ac333c";
            default:
                return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService
    public final void LIZJ(String str, String str2, boolean z) {
        this.LJFF = str;
        this.LJI = z;
        this.LJII = str2;
        if (TextUtils.isEmpty(str)) {
            LJIJ("url is empty");
        } else {
            Task.callInBackground(new ACallableS18S1100000_31(this, str, 6));
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService
    public final String LJI(Long l, String str, String scene, String str2) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (Intrinsics.areEqual(scene, "feed")) {
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("feed_site_");
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
            if (str2 != null && str2.length() != 0) {
                return str2;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("feed_third_");
            sb2.append(l);
            return StringBuilderCache.release(sb2);
        }
        if (Intrinsics.areEqual(scene, "splash")) {
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("splash_site_");
                sb3.append(str);
                return StringBuilderCache.release(sb3);
            }
            if (str2 != null && str2.length() != 0) {
                return str2;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("splash_third_");
            sb4.append(l);
            return StringBuilderCache.release(sb4);
        }
        return "";
    }
}
