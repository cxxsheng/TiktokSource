package com.ss.android.ugc.aweme.longervideo.landscape;

import X.C09AE;
import X.C09C0;
import X.C09CK;
import X.C09CM;
import X.C09EG;
import X.C0M2K;
import X.C1667410tNo;
import X.C1692490u2G;
import X.C1692800u2l;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1697760uAl;
import X.C1DW4;
import X.C20150213m5;
import X.C21620319cc;
import X.C2297808sf;
import X.C2310908um;
import X.C2315108vS;
import X.C23689099w;
import X.InterfaceC2373109Bm;
import X.InterfaceC2382109Ey;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.FeedLandscapeLargeFontExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager;
import com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode;
import com.ss.android.ugc.aweme.longervideo.landscape.datasource.LandscapeDefaultDataSource;
import com.ss.android.ugc.aweme.longervideo.landscape.entrance.LandscapeEntranceModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity;
import com.ss.android.ugc.aweme.longervideo.landscape.home.activity.PadFullScreenFeedActivity;
import com.ss.android.ugc.aweme.longervideo.landscape.home.activity.TvFullScreenFeedActivity;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeShotTransitionSettings;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.ml.video.setting.UserSettings;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class LongerVideoLandscapeServiceImpl implements ILongerVideoLandscapeService {
    public static volatile LongerVideoLandscapeServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(657));

    public static LongerVideoLandscapeServiceImpl LJIILLIIL() {
        if (LIZIZ == null) {
            synchronized (LongerVideoLandscapeServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LongerVideoLandscapeServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService
    public final Class<? extends FragmentActivity> LJII() {
        return LandscapeFeedActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService
    public final LandscapeEntranceModule LIZ() {
        return new LandscapeEntranceModule();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService
    public final LandscapeDefaultDataSource LIZLLL() {
        return new LandscapeDefaultDataSource();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService
    public final C20150213m5 LJFF() {
        return (C20150213m5) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService
    public final boolean LJIILJJIL() {
        return AppMonitor.INSTANCE.getCurrentActivity() instanceof LandscapeFeedActivity;
    }

    public static ILongerVideoLandscapeService LJIILL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILongerVideoLandscapeService.class, false);
        if (serviceFromMap != null) {
            return (ILongerVideoLandscapeService) serviceFromMap;
        }
        return LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService
    public final HashMap<String, String> LJI() {
        String str;
        HashMap<String, String> map = new HashMap<>();
        boolean z = C09C0.LIZ;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_fitscreen", str);
        if (!C09C0.LIZIZ) {
            str2 = "0";
        }
        map.put("is_landscape_first", str2);
        return map;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService
    public final int LJIILIIL() {
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        if (c21620319cc.LIZJ().LJIIZILJ() != null) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (c21620319cc.LIZLLL() && FeedLandscapeLargeFontExp.LIZ()) {
            if (c21620319cc.LIZIZ() == FeedFontMode.SCALE_100) {
                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 35, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (LargeFontModeService.LIZ().isElderModeEnable()) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService
    public final String LJIIIIZZ(boolean z) {
        return C23689099w.LIZ(z, PlaybackMode.AUTO_NEXT).getMob();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService
    public final QModel createLandscapeFeedItem(Aweme aweme) {
        LandscapeFeedItem landscapeFeedItem = new LandscapeFeedItem();
        landscapeFeedItem.setAweme(aweme);
        return landscapeFeedItem;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService
    public final boolean LJIIJ(Aweme aweme) {
        if (aweme == null || !C2315108vS.LJFF(aweme) || aweme.isCopyRightLongVideo() || C1667410tNo.LJI(aweme)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService
    public final void LJIIJJI(PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        UserSettings.Api api = UserSettings.LIZ;
        for (C09CK c09ck : C2310908um.LIZ) {
            c09ck.getClass();
            int iLLLLJI = settings.LLLLJI();
            c09ck.LIZIZ = iLLLLJI;
            UserSettings.Api api2 = UserSettings.LIZ;
            String field = c09ck.LIZ;
            Intrinsics.checkNotNullParameter(field, "field");
            UserSettings.LIZ().storeInt(field, iLLLLJI);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService
    public final boolean LIZIZ(Aweme aweme) {
        if (aweme == null || TextUtils.isEmpty(aweme.getAid()) || aweme.isDelete() || aweme.getAwemeType() == 133 || aweme.getAwemeType() == 136) {
            return false;
        }
        if (C1692800u2l.LJ(aweme) && !C1697760uAl.LIZIZ.LJIILIIL(aweme)) {
            return false;
        }
        if (C1693080u3D.LIZJ(aweme) && !C1693090u3E.LJ(aweme) && !C1693090u3E.LJFF(aweme)) {
            return false;
        }
        if (C1693080u3D.LJIILL(aweme) && !C1693090u3E.LJIL(aweme) && !C1693090u3E.LJJ(aweme)) {
            return false;
        }
        C1692490u2G c1692490u2G = C1692490u2G.LIZIZ;
        if (c1692490u2G.LJIIIZ(aweme) && c1692490u2G.LJII(aweme)) {
            return false;
        }
        Integer num = aweme.horizontalType;
        if ((num == null || num.intValue() != 1) && !LongerVideoSizeUtils.LIZIZ(aweme)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService
    public final void LJIIIZ(C09EG landscapeParams) {
        Class cls;
        Bundle bundle;
        Configuration configuration;
        Intrinsics.checkNotNullParameter(landscapeParams, "landscapeParams");
        ISimPlayer iSimPlayer = LandscapeFeedActivity.f;
        C09C0.LIZIZ = true;
        Context context = landscapeParams.LIZ;
        if (C1DW4.LIZIZ.LIZIZ() || ((bundle = landscapeParams.LJII) != null && !bundle.getBoolean("forceLandscape", true))) {
            cls = PadFullScreenFeedActivity.class;
        } else {
            int i = C2297808sf.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Resources resources = context.getResources();
            if (resources != null && (configuration = resources.getConfiguration()) != null && (configuration.uiMode & 15) == 4) {
                cls = TvFullScreenFeedActivity.class;
            } else {
                cls = LandscapeFeedActivity.class;
            }
        }
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.putExtras(landscapeParams.LJII);
        intent.putExtra("enter_method", landscapeParams.LJI);
        C0M2K.LIZ(intent, "landscape_data_source", landscapeParams.LIZLLL);
        InterfaceC2373109Bm interfaceC2373109Bm = landscapeParams.LJ;
        if (interfaceC2373109Bm != null) {
            C0M2K.LIZ(intent, "landscape_data_listener", interfaceC2373109Bm);
        }
        InterfaceC2382109Ey interfaceC2382109Ey = landscapeParams.LJFF;
        if (interfaceC2382109Ey != null) {
            C0M2K.LIZ(intent, "landscape_lifecycle_listener", interfaceC2382109Ey);
        }
        Object obj = landscapeParams.LIZJ;
        if (obj != null) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.video.simplayer.ISimPlayer");
            LandscapeFeedActivity.f = (ISimPlayer) obj;
        }
        if (intent.getBooleanExtra("landscape_enable_cache", false)) {
            LandscapeFeedCacheManager.LIZ.getClass();
            LandscapeFeedCacheManager.LJ();
            C09CM.LIZ(landscapeParams.LIZLLL);
        }
        if (context instanceof Activity) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context, intent, 1228);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService
    public final boolean LIZJ(Aweme aweme, ISimPlayer player) {
        Intrinsics.checkNotNullParameter(player, "player");
        if (C09AE.LIZ(aweme)) {
            if (!((Boolean) LandscapeShotTransitionSettings.LIZ.getValue()).booleanValue() && C09AE.LIZIZ(aweme, player)) {
                return false;
            }
            return true;
        }
        return false;
    }
}
