package com.ss.android.ugc.aweme.dsp.luna;

import X.C12X6;
import X.C12X8;
import X.C12XE;
import X.C1418870muw;
import X.C19518511Hw;
import X.C19806612Ur;
import X.C19806712Us;
import X.C19883912kE;
import X.C2193221Alp;
import X.C2193231Alq;
import X.C2194141AnJ;
import X.C2196361Aqt;
import X.C2196381Aqv;
import X.C2196401Aqx;
import X.C2196791Ara;
import X.C2199171AvQ;
import X.C501470Jeo;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.music.fullsong.service.GuideUserLunaV2ServiceImpl;
import com.ss.android.ugc.aweme.music.service.IGuideUserLunaV2Service;
import com.ss.android.ugc.aweme.user_export_api.ExportMethod;
import com.ss.android.ugc.aweme.user_export_api.ExportResult;
import com.ss.android.ugc.aweme.user_export_api.IUserExportService;
import com.ss.android.ugc.aweme.user_export_impl.UserExportService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS116S0400000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS66S1300000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class GuideUseLunaUtils {
    public static final GuideUseLunaUtils LIZ = new GuideUseLunaUtils();
    public static C19518511Hw LIZIZ = new C19518511Hw(0);
    public static long LIZJ = -1;
    public static boolean LIZLLL;
    public static Integer LJ;
    public static Boolean LJFF;
    public static Long LJI;
    public static long LJII;
    public static long LJIIIIZZ;

    public static boolean LJIJJLI() {
        Lazy lazy = MusicKVUtils.LIZ;
        return ((Boolean) MusicKVUtils.LJ(Boolean.FALSE, "is_luna_download_cache")).booleanValue();
    }

    public static boolean LJJIFFI() {
        if (!LJIL(false)) {
            return false;
        }
        Lazy lazy = MusicKVUtils.LIZ;
        if (((Number) MusicKVUtils.LIZLLL("guide_use_luna_dialog_v2_directly_guide", Integer.valueOf(DirectlyGuideState.DEFAULT.ordinal()))).intValue() != DirectlyGuideState.ENABLE.ordinal()) {
            return false;
        }
        return true;
    }

    public final void LJJ() {
        if (LIZLLL) {
            return;
        }
        LIZLLL = true;
        if (DspMusicSettings.LJIIJ().LJFF().LJIILJJIL() != 0) {
            return;
        }
        C501470Jeo.LIZ(AFLambdaS344S0000000_46.get$arr$(219));
    }

    public final String LJIILLIIL() {
        C12X8 c12x8LIZLLL = C12XE.LIZLLL(GuideUseLunaScene.DOWNLOADER_CONTROLLER);
        BaseLunaLaunchLogParams baseLunaLaunchLogParams = new BaseLunaLaunchLogParams();
        HashMap map = new HashMap();
        map.putAll((HashMap) baseLunaLaunchLogParams.LIZJ.getValue());
        map.put("sub_scene_name", LJ(c12x8LIZLLL.LIZIZ));
        map.put("gd_label", c12x8LIZLLL.LIZIZ);
        map.put("scene_name", "aweme_direct_regular");
        Uri.Builder builderBuildUpon = Uri.parse("luna://luna.com/playing").buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        NetMediaType netMediaType = NetMediaType.TRACK;
        String str = c12x8LIZLLL.LIZIZ;
        getClass();
        LIZIZ(builderBuildUpon, "", null, netMediaType, str, map, null, null, null);
        return builderBuildUpon.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    public static String LJ(String str) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = str;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            int appId = AppContextManager.INSTANCE.getAppId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(appId);
            callResult.value = StringBuilderCache.release(sb);
        }
        return (String) callScope.getCallResult().value;
    }

    public final Map<String, String> LJIJ(Integer num) {
        int i;
        HashMap map = null;
        if (num != null) {
            num.intValue();
            C1418870muw c1418870muw = C2196791Ara.LIZ;
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1418870muw c1418870muw2 = C2196791Ara.LIZ;
            C1418870muw c1418870muw3 = (C1418870muw) settingsManager.getValueSafely("music_diversion_strategy_parse_rule", C1418870muw.class, c1418870muw2);
            if (c1418870muw3 != null) {
                c1418870muw2 = c1418870muw3;
            }
            Map<String, Integer> mapLIZ = c1418870muw2.LIZ();
            if (mapLIZ != null && (!mapLIZ.isEmpty())) {
                map = new HashMap();
                for (Map.Entry<String, Integer> entry : mapLIZ.entrySet()) {
                    String key = entry.getKey();
                    int iIntValue = num.intValue();
                    int iIntValue2 = entry.getValue().intValue();
                    if ((iIntValue & iIntValue2) == iIntValue2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    map.put(key, String.valueOf(i));
                }
            }
        }
        return map;
    }

    public final Map<String, String> LJIJI(Long l) {
        int i;
        HashMap map = null;
        if (l != null) {
            l.longValue();
            C1418870muw c1418870muw = C2196791Ara.LIZ;
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1418870muw c1418870muw2 = C2196791Ara.LIZ;
            C1418870muw c1418870muw3 = (C1418870muw) settingsManager.getValueSafely("music_diversion_strategy_parse_rule", C1418870muw.class, c1418870muw2);
            if (c1418870muw3 != null) {
                c1418870muw2 = c1418870muw3;
            }
            Map<String, Long> mapLIZIZ = c1418870muw2.LIZIZ();
            if (mapLIZIZ != null && (!mapLIZIZ.isEmpty())) {
                map = new HashMap();
                for (Map.Entry<String, Long> entry : mapLIZIZ.entrySet()) {
                    String key = entry.getKey();
                    long jLongValue = l.longValue();
                    long jLongValue2 = entry.getValue().longValue();
                    if ((jLongValue & jLongValue2) == jLongValue2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    map.put(key, String.valueOf(i));
                }
                map.put("luna_source_info", FormatExtensionKtKt.toJSONString(map));
            }
        }
        return map;
    }

    public static boolean LJIL(boolean z) {
        IUserExportService iUserExportServiceLIZJ;
        Boolean bool;
        try {
            Result.m1866constructorimpl(BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new GuideUseLunaUtils$isLunaInstalled$1$1(null), 3, null));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.lun.gui11", "islunins3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (z) {
            if (System.currentTimeMillis() - LJII > 120000) {
                LJIIIIZZ = DspMusicSettings.LJIIJ().LJII();
                LJII = System.currentTimeMillis();
            }
            Long l = LJI;
            if (l != null) {
                long jLongValue = l.longValue();
                long j = LJIIIIZZ;
                long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                if (0 <= jCurrentTimeMillis && jCurrentTimeMillis <= j && (bool = LJFF) != null) {
                    return bool.booleanValue();
                }
            }
        }
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            Boolean bool2 = LJFF;
            if (bool2 == null) {
                Lazy lazy = MusicKVUtils.LIZ;
                bool2 = (Boolean) MusicKVUtils.LJ(Boolean.FALSE, "is_luna_install_cache");
            }
            return bool2.booleanValue();
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            Boolean bool3 = LJFF;
            if (bool3 == null) {
                Lazy lazy2 = MusicKVUtils.LIZ;
                bool3 = (Boolean) MusicKVUtils.LJ(Boolean.FALSE, "is_luna_install_cache");
            }
            return bool3.booleanValue();
        }
        if (AppMonitor.INSTANCE.isAppBackground()) {
            Boolean bool4 = LJFF;
            if (bool4 == null) {
                Lazy lazy3 = MusicKVUtils.LIZ;
                bool4 = (Boolean) MusicKVUtils.LJ(Boolean.FALSE, "is_luna_install_cache");
            }
            return bool4.booleanValue();
        }
        ExecutorService executorService = UserExportService.LIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUserExportService.class, false);
        if (serviceFromMap != null) {
            iUserExportServiceLIZJ = (IUserExportService) serviceFromMap;
        } else {
            iUserExportServiceLIZJ = UserExportService.LIZJ();
        }
        boolean zLIZ = iUserExportServiceLIZJ.LIZ(AppContextManager.INSTANCE.getApplicationContext(), "com.luna.music");
        LJFF = Boolean.valueOf(zLIZ);
        Lazy lazy4 = MusicKVUtils.LIZ;
        MusicKVUtils.LJII(Boolean.valueOf(zLIZ), "is_luna_install_cache");
        LJI = Long.valueOf(System.currentTimeMillis());
        return zLIZ;
    }

    public static void LJIIJJI(String zlinkUrl, Map map) {
        Intrinsics.checkNotNullParameter(zlinkUrl, "zlinkUrl");
        C19806612Ur c19806612Ur = new C19806612Ur(AppContextManager.INSTANCE.getApplicationContext());
        c19806612Ur.LIZJ = zlinkUrl;
        C19806712Us c19806712UsLIZIZ = c19806612Ur.LIZIZ();
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue().toString());
            }
        }
        LJIIZILJ(true, c19806712UsLIZIZ, null, new ALambdaS512S0200000_39(map2, (HashMap<String, String>) c19806712UsLIZIZ, (C19806712Us) 173));
    }

    public static String LJIJJ(String originString, String replaceString, String str) {
        Intrinsics.checkNotNullParameter(originString, "originString");
        Intrinsics.checkNotNullParameter(replaceString, "replaceString");
        if (!StringsKt__StringsKt.contains$default((CharSequence) originString, (CharSequence) "[x]", false, 2, (Object) null)) {
            if (str == null) {
                return originString;
            }
            return str;
        }
        return StringsKt__StringsJVMKt.replaceFirst$default(originString, "[x]", replaceString, false, 4, (Object) null);
    }

    public static void LJJI(C12X6 c12x6, HashMap map, C19806712Us c19806712Us) {
        Pair pair;
        IGuideUserLunaV2Service iGuideUserLunaV2ServiceLIZJ;
        String dataString;
        int i = C2196361Aqt.LIZJ[c12x6.LIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Intent intent = c19806712Us.LIZJ;
                if (intent != null) {
                    dataString = intent.getDataString();
                } else {
                    dataString = null;
                }
                pair = new Pair("active_user", dataString);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            pair = new Pair("new_user", c19806712Us.LIZIZ);
        }
        String str = (String) pair.getFirst();
        String str2 = (String) pair.getSecond();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGuideUserLunaV2Service.class, false);
        if (serviceFromMap != null) {
            iGuideUserLunaV2ServiceLIZJ = (IGuideUserLunaV2Service) serviceFromMap;
        } else {
            iGuideUserLunaV2ServiceLIZJ = GuideUserLunaV2ServiceImpl.LIZJ();
        }
        iGuideUserLunaV2ServiceLIZJ.LIZIZ(str, c12x6.LIZIZ.name(), str2, map);
    }

    public static void LJIIZILJ(boolean z, C19806712Us c19806712Us, C12X8 c12x8, Function1 function1) {
        IUserExportService iUserExportServiceLIZJ;
        C12X6 c12x6;
        if (z) {
            if (c19806712Us.LIZIZ.length() == 0) {
                c12x6 = new C12X6(ExportMethod.ZLINK, ExportResult.ZLINK_IS_NULL);
            } else {
                RxExtKt.io2main(C19883912kE.LIZ.requestZlink(c19806712Us.LIZIZ)).subscribe();
                c12x6 = new C12X6(ExportMethod.ZLINK, ExportResult.SUCCEED);
            }
            function1.invoke(c12x6);
            return;
        }
        Intent intent = c19806712Us.LIZJ;
        if (intent != null) {
            if (LJIL(false)) {
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                IDspHelper iDspHelper = (IDspHelper) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IDspHelper.class));
                if (iDspHelper != null) {
                    iDspHelper.LJIIIZ();
                    LunaDownloadUtils.LIZ.LJIIJ(intent, c12x8);
                }
            } else {
                ServiceManager serviceManager2 = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
                IDspHelper iDspHelper2 = (IDspHelper) ServiceManagerExt.getOrNull(serviceManager2, Reflection.getOrCreateKotlinClass(IDspHelper.class));
                if (iDspHelper2 != null) {
                    iDspHelper2.LJIIIZ();
                    LunaDownloadUtils.LIZ.LJIILJJIL(c12x8);
                }
            }
        }
        ExecutorService executorService = UserExportService.LIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUserExportService.class, false);
        if (serviceFromMap != null) {
            iUserExportServiceLIZJ = (IUserExportService) serviceFromMap;
        } else {
            iUserExportServiceLIZJ = UserExportService.LIZJ();
        }
        iUserExportServiceLIZJ.LIZIZ(c19806712Us, function1);
    }

    public static void LJII(String albumId, GuideUseLunaScene scene, C2193231Alq launchLogParams, boolean z) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(launchLogParams, "launchLogParams");
        C2199171AvQ.LIZJ(scene, null);
        C12X8 c12x8LIZLLL = C12XE.LIZLLL(scene);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("luna://luna.com/album?album_id=");
        sb.append(albumId);
        sb.append("&gd_label=");
        sb.append(c12x8LIZLLL.LIZIZ);
        sb.append("&campaign=");
        DiversionCampaignName diversionCampaignName = DiversionCampaignName.MUSIC_CARD;
        sb.append(diversionCampaignName.getCampaignName());
        sb.append("&scene=");
        DiversionCampaignScene diversionCampaignScene = DiversionCampaignScene.ALBUM;
        sb.append(diversionCampaignScene.getCampaignScene());
        sb.append("&from_channel=aweme&scene_name=aweme_direct_regular&sub_scene_name=");
        sb.append(LJ(c12x8LIZLLL.LIZIZ));
        Uri.Builder builderBuildUpon = Uri.parse(StringBuilderCache.release(sb)).buildUpon();
        Uri.Builder builderAppendQueryParameter = Uri.parse(c12x8LIZLLL.LIZIZ()).buildUpon().appendQueryParameter("did", DeviceRegisterManager.getDeviceId()).appendQueryParameter("album_id", albumId).appendQueryParameter("campaign", diversionCampaignName.getCampaignName()).appendQueryParameter(Scene.SCENE_SERVICE, diversionCampaignScene.getCampaignScene()).appendQueryParameter("from_channel", "aweme").appendQueryParameter("sub_scene_name", LJ(c12x8LIZLLL.LIZIZ)).appendQueryParameter("scene_name", "aweme_direct_regular");
        HashMap map = new HashMap();
        map.putAll((HashMap) launchLogParams.LIZJ.getValue());
        map.put("sub_scene_name", LJ(c12x8LIZLLL.LIZIZ));
        map.put("gd_label", c12x8LIZLLL.LIZIZ);
        map.put("scene_name", "aweme_direct_regular");
        builderBuildUpon.appendQueryParameter("launch_log_params", FormatExtensionKtKt.toJSONString(map));
        builderAppendQueryParameter.appendQueryParameter("launch_log_params", FormatExtensionKtKt.toJSONString(map));
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(builderBuildUpon.build());
        C19806612Ur c19806612Ur = new C19806612Ur(AppContextManager.INSTANCE.getApplicationContext());
        String string = builderAppendQueryParameter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c19806612Ur.LIZJ = string;
        c19806612Ur.LIZLLL = intent;
        C19806712Us c19806712UsLIZIZ = c19806612Ur.LIZIZ();
        LJIIZILJ(z, c19806712UsLIZIZ, c12x8LIZLLL, new ALambdaS116S0400000_39(map, (HashMap<String, String>) c19806712UsLIZIZ, (C19806712Us) null, (Function1<? super Boolean, Unit>) c12x8LIZLLL, (C12X8) 6));
    }

    public final void LJIIJ(GuideUseLunaScene scene, BaseLunaLaunchLogParams launchLogParams, HashMap<String, String> map, boolean z, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(launchLogParams, "launchLogParams");
        C2199171AvQ.LIZJ(scene, null);
        LJIILIIL("", null, NetMediaType.TRACK, C12XE.LIZLLL(scene), null, null, launchLogParams, map, z, function1, null, null, null, null);
    }

    public static void LIZLLL(Uri.Builder builder, GuideUseLunaScene guideUseLunaScene, String str, String str2, C2193221Alp c2193221Alp, String str3) throws JSONException {
        String str4;
        switch (C2196361Aqt.LIZIZ[guideUseLunaScene.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                str4 = "aweme_video_luna_playlist";
                break;
            case 6:
            case 7:
            case 8:
                str4 = "aweme_video_luna_playlist_play";
                break;
            case 9:
            case 10:
            case 11:
                str4 = "aweme_video_luna_playlist_more";
                break;
            default:
                str4 = "";
                break;
        }
        builder.appendQueryParameter(Scene.SCENE_SERVICE, DiversionCampaignScene.PLAYLIST.getCampaignScene());
        builder.appendQueryParameter("gd_label", str);
        builder.appendQueryParameter("playlist_id", str2);
        builder.appendQueryParameter("sub_scene_name", LJ(str4));
        builder.appendQueryParameter("scene_name", "aweme_direct_regular");
        if (str3 != null) {
            builder.appendQueryParameter("track_id", str3);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sub_scene_name", LJ(str4));
        jSONObject.put("scene_name", "aweme_direct_regular");
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("meta_song_id", str3);
        for (Map.Entry entry : ((HashMap) c2193221Alp.LIZJ.getValue()).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        builder.appendQueryParameter("launch_log_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public static void LJIIIIZZ(String artistId, String userId, GuideUseLunaScene scene, C2194141AnJ launchLogParams, HashMap map, boolean z) {
        Intrinsics.checkNotNullParameter(artistId, "artistId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(launchLogParams, "launchLogParams");
        C2199171AvQ.LIZJ(scene, null);
        C12X8 c12x8LIZLLL = C12XE.LIZLLL(scene);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("luna://luna.com/artist?artist_id=");
        sb.append(artistId);
        sb.append("&user_id=");
        sb.append(userId);
        sb.append("&start_play=1&campaign=");
        DiversionCampaignName diversionCampaignName = DiversionCampaignName.ARTIST;
        sb.append(diversionCampaignName.getCampaignName());
        sb.append("&scene=");
        DiversionCampaignScene diversionCampaignScene = DiversionCampaignScene.MUSICIAN_HOMEPAGE;
        sb.append(diversionCampaignScene.getCampaignScene());
        sb.append("&gd_label=");
        sb.append(c12x8LIZLLL.LIZIZ);
        sb.append("&from_channel=aweme&scene_name=aweme_direct_regular&sub_scene_name=");
        sb.append(LJ(c12x8LIZLLL.LIZIZ));
        Uri.Builder builderBuildUpon = Uri.parse(StringBuilderCache.release(sb)).buildUpon();
        Uri.Builder builderAppendQueryParameter = Uri.parse(c12x8LIZLLL.LIZIZ()).buildUpon().appendQueryParameter("did", DeviceRegisterManager.getDeviceId()).appendQueryParameter("artist_id", artistId).appendQueryParameter("user_id", userId).appendQueryParameter("start_play", ProfileManager.VERSION).appendQueryParameter("campaign", diversionCampaignName.getCampaignName()).appendQueryParameter(Scene.SCENE_SERVICE, diversionCampaignScene.getCampaignScene()).appendQueryParameter("from_channel", "aweme").appendQueryParameter("sub_scene_name", LJ(c12x8LIZLLL.LIZIZ)).appendQueryParameter("scene_name", "aweme_direct_regular");
        HashMap map2 = new HashMap();
        map2.putAll((HashMap) launchLogParams.LIZJ.getValue());
        map2.putAll(map);
        map2.put("sub_scene_name", LJ(c12x8LIZLLL.LIZIZ));
        map2.put("gd_label", c12x8LIZLLL.LIZIZ);
        map2.put("scene_name", "aweme_direct_regular");
        builderBuildUpon.appendQueryParameter("launch_log_params", FormatExtensionKtKt.toJSONString(map2));
        builderAppendQueryParameter.appendQueryParameter("launch_log_params", FormatExtensionKtKt.toJSONString(map2));
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(builderBuildUpon.build());
        C19806612Ur c19806612Ur = new C19806612Ur(AppContextManager.INSTANCE.getApplicationContext());
        String string = builderAppendQueryParameter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c19806612Ur.LIZJ = string;
        c19806612Ur.LIZLLL = intent;
        C19806712Us c19806712UsLIZIZ = c19806612Ur.LIZIZ();
        LJIIZILJ(z, c19806712UsLIZIZ, c12x8LIZLLL, new ALambdaS116S0400000_39(map2, (HashMap<String, String>) c19806712UsLIZIZ, (C19806712Us) null, (Function1<? super Boolean, Unit>) c12x8LIZLLL, (C12X8) 7));
    }

    public final void LJIIL(String trackId, C12X8 zlinkParams, Integer num, Long l, BaseLunaLaunchLogParams launchLogParams, HashMap<String, String> map, boolean z, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(zlinkParams, "zlinkParams");
        Intrinsics.checkNotNullParameter(launchLogParams, "launchLogParams");
        C2199171AvQ.LIZJ(null, zlinkParams);
        LJIILIIL(trackId, null, NetMediaType.TRACK, zlinkParams, num, l, launchLogParams, map, z, function1, null, null, null, null);
    }

    public final void LJIILL(String mvId, GuideUseLunaScene scene, Integer num, Long l, C2196401Aqx launchLogParams, HashMap<String, String> map, boolean z, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(launchLogParams, "launchLogParams");
        C2199171AvQ.LIZJ(scene, null);
        LJIILIIL(mvId, null, NetMediaType.MV, C12XE.LIZLLL(scene), num, l, launchLogParams, map, z, function1, null, null, null, null);
    }

    public static void LIZIZ(Uri.Builder builder, String str, List list, NetMediaType netMediaType, String str2, HashMap map, String str3, String str4, HashMap map2) {
        Uri.Builder builderAppendQueryParameter = builder.appendQueryParameter("did", DeviceRegisterManager.getDeviceId());
        int i = C2196361Aqt.LIZ[netMediaType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                builderAppendQueryParameter.appendQueryParameter("track_id", str);
                if (list != null) {
                    builderAppendQueryParameter.appendQueryParameter("track_id_list", FormatExtensionKtKt.toJSONString(list));
                }
                if (str3 == null || str3.length() <= 0) {
                    str3 = DiversionCampaignName.FULL_TRACK.getCampaignName();
                }
                builderAppendQueryParameter.appendQueryParameter("campaign", str3);
                if (str4 == null || str4.length() <= 0) {
                    str4 = DiversionCampaignScene.TRACK.getCampaignScene();
                }
                builderAppendQueryParameter.appendQueryParameter(Scene.SCENE_SERVICE, str4);
            } else {
                builderAppendQueryParameter.appendQueryParameter("video_id", str);
                builderAppendQueryParameter.appendQueryParameter("video_type", "ugc_video");
                builderAppendQueryParameter.appendQueryParameter(Scene.SCENE_SERVICE, DiversionCampaignScene.UGC_VIDEO.getCampaignScene());
            }
        } else {
            builderAppendQueryParameter.appendQueryParameter("mv_id", str);
            builderAppendQueryParameter.appendQueryParameter("video_type", "mv");
            builderAppendQueryParameter.appendQueryParameter("campaign", DiversionCampaignName.MV.getCampaignName());
            builderAppendQueryParameter.appendQueryParameter(Scene.SCENE_SERVICE, DiversionCampaignScene.MV.getCampaignScene());
        }
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                builderAppendQueryParameter.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        builderAppendQueryParameter.appendQueryParameter("from_channel", "aweme").appendQueryParameter("gd_label", str2).appendQueryParameter("sub_scene_name", LJ(str2)).appendQueryParameter("scene_name", "aweme_direct_regular").appendQueryParameter("launch_log_params", FormatExtensionKtKt.toJSONString(map));
    }

    public static void LJIIIZ(GuideUseLunaScene scene, String playlistId, C2193221Alp launchLogParams, String str, boolean z, Function1 function1, boolean z2, Function1 function12, int i) {
        Function1 function13 = function12;
        Function1 function14 = function1;
        String str2 = str;
        if ((i & 8) != 0) {
            str2 = null;
        }
        boolean z3 = false;
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            function14 = null;
        }
        if ((i & 64) == 0) {
            z3 = z2;
        }
        if ((i & 128) != 0) {
            function13 = null;
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(launchLogParams, "launchLogParams");
        C2199171AvQ.LIZJ(scene, null);
        launchLogParams.LIZ(LIZIZ);
        String str3 = C12XE.LIZLLL(scene).LIZIZ;
        Uri.Builder builderBuildUpon = Uri.parse(C12XE.LIZLLL(scene).LIZIZ()).buildUpon();
        builderBuildUpon.appendQueryParameter("from_channel", "aweme");
        Intrinsics.checkNotNull(builderBuildUpon);
        LIZLLL(builderBuildUpon, scene, str3, playlistId, launchLogParams, str2);
        builderBuildUpon.appendQueryParameter("item_id", launchLogParams.LJ);
        builderBuildUpon.appendQueryParameter("did", DeviceRegisterManager.getDeviceId());
        if (z) {
            builderBuildUpon.appendQueryParameter("campaign", DiversionCampaignName.PLAYLIST_COLLECT.getCampaignName());
        } else {
            builderBuildUpon.appendQueryParameter("campaign", DiversionCampaignName.PLAYLIST.getCampaignName());
        }
        Uri uriBuild = builderBuildUpon.build();
        Uri.Builder builderBuildUpon2 = Uri.parse("luna://luna.com/playlist?from_channel=aweme").buildUpon();
        Intrinsics.checkNotNull(builderBuildUpon2);
        LIZLLL(builderBuildUpon2, scene, str3, playlistId, launchLogParams, str2);
        builderBuildUpon2.appendQueryParameter("campaign", DiversionCampaignName.PLAYLIST.getCampaignName());
        if (str2 != null) {
            builderBuildUpon2.appendQueryParameter("target_track_id", str2);
        }
        if (z) {
            builderBuildUpon2.appendQueryParameter("need_collect", ProfileManager.VERSION);
        }
        Uri uriBuild2 = builderBuildUpon2.build();
        C19806612Ur c19806612Ur = new C19806612Ur(AppContextManager.INSTANCE.getApplicationContext());
        String string = uriBuild.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c19806612Ur.LIZJ = string;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uriBuild2);
        c19806612Ur.LIZLLL = intent;
        C19806712Us c19806712UsLIZIZ = c19806612Ur.LIZIZ();
        LJIIZILJ(z3, c19806712UsLIZIZ, C12XE.LIZLLL(scene), new ALambdaS66S1300000_39(c19806712UsLIZIZ, (C19806712Us) function14, (Function1<? super Boolean, Unit>) function13, (Function1<? super Boolean, Unit>) str3, (String) 2));
    }

    public final void LJFF(GuideUseLunaScene scene, C2196381Aqv launchLogParams, Integer num, Long l, String trackId, String str, String str2, String str3, HashMap map, HashMap map2, List list, Function1 function1, boolean z) {
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(launchLogParams, "launchLogParams");
        C2199171AvQ.LIZJ(scene, null);
        LJIILIIL(trackId, list, NetMediaType.TRACK, C12XE.LIZLLL(scene), num, l, launchLogParams, map, z, function1, str, str2, str3, map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x023d  */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, X.12Y1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2197541Asn LIZ(com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene r47, X.C2196331Aqq r48, X.C2196661ArN r49, X.C2196351Aqs r50, X.C2196761ArX r51, android.view.View.OnClickListener r52, kotlin.jvm.functions.Function1 r53, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene r54, X.C2196311Aqo r55, X.C12X8 r56, kotlin.jvm.functions.Function2 r57, boolean r58, int r59) {
        /*
            Method dump skipped, instructions count: 1302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LIZ(com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene, X.1Aqq, X.1ArN, X.1Aqs, X.1ArX, android.view.View$OnClickListener, kotlin.jvm.functions.Function1, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene, X.1Aqo, X.12X8, kotlin.jvm.functions.Function2, boolean, int):X.1Asn");
    }

    public final void LJIILIIL(String str, List<String> list, NetMediaType netMediaType, C12X8 c12x8, Integer num, Long l, BaseLunaLaunchLogParams baseLunaLaunchLogParams, HashMap<String, String> map, boolean z, Function1<? super Boolean, Unit> function1, String str2, String str3, String str4, HashMap<String, String> map2) {
        HashMap map3 = new HashMap();
        map3.putAll((HashMap) baseLunaLaunchLogParams.LIZJ.getValue());
        if (map != null) {
            map3.putAll(map);
        }
        Map<String, String> mapLJIJ = LJIJ(num);
        if (mapLJIJ != null) {
            map3.putAll(mapLJIJ);
        }
        Map<String, String> mapLJIJI = LJIJI(l);
        if (mapLJIJI != null) {
            map3.putAll(mapLJIJI);
        }
        map3.put("sub_scene_name", LJ(c12x8.LIZIZ));
        map3.put("gd_label", c12x8.LIZIZ);
        map3.put("scene_name", "aweme_direct_regular");
        if (str4 == null || StringsKt__StringsKt.isBlank(str4) || str4 == null) {
            int i = C2196361Aqt.LIZ[netMediaType.ordinal()];
            if (i != 1 && i != 2) {
                str4 = "luna://luna.com/playing";
            } else {
                str4 = "luna://luna.com/videoplay";
            }
        }
        Uri.Builder builderBuildUpon = Uri.parse(str4).buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        LIZIZ(builderBuildUpon, str, list, netMediaType, c12x8.LIZIZ, map3, str2, str3, map2);
        Uri.Builder builderBuildUpon2 = Uri.parse(c12x8.LIZIZ()).buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon2, "buildUpon(...)");
        LIZIZ(builderBuildUpon2, str, list, netMediaType, c12x8.LIZIZ, map3, str2, str3, map2);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(builderBuildUpon.build());
        C19806612Ur c19806612Ur = new C19806612Ur(AppContextManager.INSTANCE.getApplicationContext());
        String string = builderBuildUpon2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c19806612Ur.LIZJ = string;
        c19806612Ur.LIZLLL = intent;
        C19806712Us c19806712UsLIZIZ = c19806612Ur.LIZIZ();
        LJIIZILJ(z, c19806712UsLIZIZ, c12x8, new ALambdaS116S0400000_39(map3, (HashMap<String, String>) c19806712UsLIZIZ, (C19806712Us) function1, (Function1<? super Boolean, Unit>) c12x8, (C12X8) 8));
    }
}
