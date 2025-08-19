package com.ss.android.ugc.aweme.feed.long_press_panel.utils;

import X.C1081270e8Q;
import X.C1086910eHW;
import X.C1090680eNb;
import X.C1092450eQS;
import X.C10W6;
import X.C13E4;
import X.C19512111Fk;
import X.C19P2;
import X.C2130508Ge;
import X.C21629519e6;
import X.InterfaceC1093480eS7;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.ILiveLongPressPanelService;
import com.bytedance.ies.hunter.popup.HunterPopup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedServiceImpl;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdCCrInnerRefineExperiment;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.dislike.ab.DislikePopupSettings;
import com.ss.android.ugc.aweme.dislike.ab.FeedDislikeInterestDialogAb;
import com.ss.android.ugc.aweme.experiment.LongPressPanelType;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.StoryFlowService;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPIconOptimize;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfigXiGua;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.interest.IInterestService;
import com.ss.android.ugc.aweme.interest.InterestServiceImpl;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.improve.action.DislikeAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelUtils {
    public static final LongPressPanelUtils LIZ = new LongPressPanelUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(364));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(334));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(335));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(337));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(338));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(339));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(340));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(341));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(342));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(343));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(344));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(345));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(346));
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(347));
    public static final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(348));
    public static final Lazy LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(349));
    public static final Lazy LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(350));
    public static final Lazy LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(352));
    public static final Lazy LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(353));
    public static final Lazy LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(354));
    public static final Lazy LJIJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(355));
    public static final Lazy LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(356));
    public static final Lazy LJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(357));
    public static final Lazy LJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(358));
    public static final Lazy LJJIFFI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(359));
    public static final Lazy LJJII = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(360));
    public static final Lazy LJJIII = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(361));
    public static final Lazy LJJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(362));
    public static final Lazy LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(363));
    public static final Lazy LJJIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(332));
    public static final Lazy LJJIIZI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(333));
    public static final Lazy LJJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(336));
    public static final Lazy LJJIJIIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(351));

    public static int LIZIZ() {
        return ((Number) LIZLLL.getValue()).intValue();
    }

    public static int LIZJ() {
        return ((Number) LJIIJ.getValue()).intValue();
    }

    public static int LIZLLL() {
        return ((Number) LJIIJJI.getValue()).intValue();
    }

    public static int LJ() {
        return ((Number) LJIILIIL.getValue()).intValue();
    }

    public static int LJFF() {
        return ((Number) LJIILJJIL.getValue()).intValue();
    }

    public static int LJI() {
        return ((Number) LJIILLIIL.getValue()).intValue();
    }

    public static int LJII() {
        return ((Number) LJJIIJ.getValue()).intValue();
    }

    public static int LJIIJ(int i) {
        LppAdaptLargeFontModeExp.LIZ.getClass();
        return (int) (i * LppAdaptLargeFontModeExp.LIZIZ());
    }

    public static int LJIIIZ(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return params.y.getExtras().getInt("is_from_graphic_detail", 0);
    }

    public static boolean LJJIFFI(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.j == LongPressPanelOccasion.EXTRA_XIGUA && ((Boolean) LPPFunctionConfigXiGua.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public static int LJIIJJI(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (LPPIconOptimize.LIZ() && !params.LIZ()) {
            return R.drawable.__res_0x7f082e26;
        }
        if (LPPIconOptimize.LIZ() && params.LIZ()) {
            return R.drawable.__res_0x7f082e27;
        }
        if (BgPIPPlayOptConfig.LIZ()) {
            return R.drawable.__res_0x7f0814f5;
        }
        return R.drawable.__res_0x7f082e7e;
    }

    public static boolean LJIIL(Aweme aweme) {
        List<String> arrayList;
        List<String> listLJLLI;
        boolean z;
        ILiveLongPressPanelService iLiveLongPressPanelService = (ILiveLongPressPanelService) ServiceManager.getService(ILiveLongPressPanelService.class);
        if (iLiveLongPressPanelService == null || (arrayList = iLiveLongPressPanelService.getLiveFeedItemList()) == null) {
            arrayList = new ArrayList<>();
        }
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            listLJLLI = iLiveOuterServiceLLLLLLIL.LJLLI();
        } else {
            listLJLLI = null;
        }
        if (listLJLLI != null && !listLJLLI.contains("message")) {
            z = true;
        } else {
            z = false;
        }
        if (aweme == null || !AccountProxyService.userService().isLogin() || C1086910eHW.LIZJ(aweme) || C10W6.LJIJJLI(aweme.getAuthor()) || z) {
            return false;
        }
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = "IM_MESSAGE".toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!arrayList.contains(lowerCase)) {
            return false;
        }
        return true;
    }

    public static boolean LJIILIIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (((awemeRawAdLIZIZ4 != null && awemeRawAdLIZIZ4.getRit() == 40016) || (((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getRit() == 28016) || (SearchAdCCrInnerRefineExperiment.LIZ() && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ2.getRit() == 40110))) && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ3.isNewDislikeInteractiveMode()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIL(String enterFrom) {
        IInterestService iInterestServiceLIZLLL;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!TextUtils.equals(enterFrom, "homepage_follow") && !TextUtils.equals(enterFrom, "homepage_hot") && !TextUtils.equals(enterFrom, "homepage_search_home") && !TextUtils.equals(enterFrom, "homepage_search_result") && !TextUtils.equals(enterFrom, "homepage_square") && !C1092450eQS.LIZ(enterFrom) && !TextUtils.equals(enterFrom, "homepage_mediumvideo") && !TextUtils.equals(enterFrom, "interest_channel_page") && !AdDetailFeedServiceImpl.LIZLLL().LIZJ(enterFrom)) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInterestService.class, false);
            if (serviceFromMap != null) {
                iInterestServiceLIZLLL = (IInterestService) serviceFromMap;
            } else {
                iInterestServiceLIZLLL = InterestServiceImpl.LIZLLL();
            }
            if (!iInterestServiceLIZLLL.LIZIZ(enterFrom)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0e8Q] */
    public static C1081270e8Q LJIILL(final LongPressPanelContext pContext, final LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pContext, "pContext");
        return new InterfaceC1093480eS7() { // from class: X.0e8Q
            @Override // X.InterfaceC1093480eS7
            public final Aweme LIZ() {
                return params.getAweme();
            }

            @Override // X.InterfaceC1093480eS7
            public final FragmentActivity LIZIZ() {
                return pContext.LIZIZ();
            }

            @Override // X.InterfaceC1093480eS7
            public final String LIZJ() {
                return params.LIZJ();
            }

            @Override // X.InterfaceC1093480eS7
            public final String LIZLLL() {
                return params.b;
            }

            @Override // X.InterfaceC1093480eS7
            public final SharePackage LJ() {
                return params.y;
            }
        };
    }

    public static boolean LJIJJLI(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (aweme == null) {
            return false;
        }
        return C2130508Ge.LIZ(LongPressPanelType.NEW, aweme, enterFrom);
    }

    public static void LJIILLIIL(TextView textView, Float f) {
        float fLIZIZ;
        if (textView != null) {
            if (f != null) {
                fLIZIZ = f.floatValue();
            } else {
                float textSize = textView.getTextSize();
                LppAdaptLargeFontModeExp.LIZ.getClass();
                fLIZIZ = textSize * LppAdaptLargeFontModeExp.LIZIZ();
            }
            textView.setTextSize(0, fLIZIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJIIIIZZ(float r3, android.content.Context r4) {
        /*
            boolean r0 = r4 instanceof android.app.Activity
            if (r0 == 0) goto L1a
            r2 = r4
            android.app.Activity r2 = (android.app.Activity) r2
            android.view.Window r0 = r2.getWindow()
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
            int r1 = r0.getHeight()
            int r0 = com.ss.android.ugc.aweme.adaptation.AdaptationScreenUtils.LIZ(r2)
            int r1 = r1 - r0
            if (r1 != 0) goto L2c
        L1a:
            if (r4 != 0) goto L28
            android.app.Activity r4 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            if (r4 != 0) goto L28
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r4 = r0.getApplicationContext()
        L28:
            int r1 = com.bytedance.common.utility.UIUtils.getScreenHeight(r4)
        L2c:
            float r0 = (float) r1
            float r0 = r0 * r3
            int r0 = (int) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils.LJIIIIZZ(float, android.content.Context):int");
    }

    public static boolean LJIJJ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (aweme == null || aweme.isAd() || LJJ(aweme, enterFrom) || C21629519e6.LJJJJLL(aweme) || C10W6.LJIIL(aweme)) {
            return false;
        }
        if (!TextUtils.equals(enterFrom, "homepage_familiar") && (!TextUtils.equals(enterFrom, "homepage_hot") || !aweme.isFamiliar())) {
            return false;
        }
        return true;
    }

    public static boolean LJJ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (aweme == null) {
            return false;
        }
        if ((!TextUtils.equals(enterFrom, "homepage_hot") && !TextUtils.equals(enterFrom, "homepage_familiar")) || !SchoolService.INSTANCE.LJIILJJIL(aweme) || aweme.isFamiliar()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils$createSimpleParentModule$1] */
    public static LongPressPanelUtils$createSimpleParentModule$1 LIZ(final View root, final C1090680eNb pUIManager, final LongPressPanelAbsModule module) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        return new LongPressPanelAbsModule(root, pUIManager, module) { // from class: com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils$createSimpleParentModule$1
            public final InterfaceC841560Wt5 g;
            public final /* synthetic */ LongPressPanelAbsModule h;
            public final /* synthetic */ View i;

            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final String moduleName() {
                return "LongPressPanelUtils$createSimpleParentModule$1";
            }

            @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
            public final InterfaceC841560Wt5 LJJ() {
                return this.g;
            }

            @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
            public final List<QUIModule> LJJIJLIJ() {
                return CollectionsKt__CollectionsJVMKt.listOf(this.h);
            }

            @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
            public final int LJJIII(LongPressPanelParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (LJJIJLIJ().isEmpty()) {
                    return 8;
                }
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
            public final View LJJIJ(Context context, ViewGroup viewGroup) {
                Intrinsics.checkNotNullParameter(context, "context");
                return this.i;
            }

            {
                this.h = module;
                Intrinsics.checkNotNullParameter(pUIManager, "<set-?>");
                this.b = pUIManager;
                this.g = module.LJJ();
            }
        };
    }

    public static boolean LJJI(String enterFrom, FeedParam feedParam, Aweme aweme) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (aweme == null || aweme.getAuthor() == null || aweme.isAd() || FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJII(aweme, feedParam)) {
            return false;
        }
        C19512111Fk.LIZIZ.getBlockService().LIZJ();
        if (TextUtils.equals(enterFrom, "homepage_familiar") && C10W6.LJIIL(aweme)) {
            return true;
        }
        if (aweme.getAuthor() != null && C10W6.LJIIJ(aweme.getAuthor()) && TextUtils.equals(enterFrom, "homepage_hot")) {
            return true;
        }
        if (C21629519e6.LJIJI(aweme)) {
            MomentService.INSTANCE.LJJJI().LIZLLL();
            return !C21629519e6.LJJJJLL(aweme);
        }
        return false;
    }

    public static boolean LJIJI(Aweme aweme, FeedParam feedParam, String enterFrom, String enterMethod, String scene) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (aweme == null || C13E4.LIZJ(aweme, enterFrom) || StoryFlowService.INSTANCE.shouldHideDislikeAction(aweme, enterFrom, enterMethod, scene) || FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJJI(aweme)) {
            return false;
        }
        if (LJIJJLI(aweme, enterFrom)) {
            return true;
        }
        if (LJJI(enterFrom, feedParam, aweme) && TextUtils.equals(enterFrom, "homepage_hot")) {
            return false;
        }
        if (LJIJJ(aweme, enterFrom)) {
            return true;
        }
        ShareExtService shareExtServiceExtService = ShareProxyService.extService();
        if ((shareExtServiceExtService == null || !shareExtServiceExtService.LJFF(aweme, enterFrom, "long_press")) && !LJIL(enterFrom) && !LJJ(aweme, enterFrom)) {
            return false;
        }
        return true;
    }

    public static void LJIJ(LongPressPanelUtils longPressPanelUtils, View view, Integer num, Integer num2, Integer num3, int i) {
        ViewGroup.LayoutParams layoutParams;
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            num3 = null;
        }
        longPressPanelUtils.getClass();
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            if (num != null) {
                num.intValue();
                layoutParams.width = num.intValue();
                layoutParams.height = num.intValue();
            }
            if (num2 != null) {
                layoutParams.width = num2.intValue();
            }
            if (num3 != null) {
                layoutParams.height = num3.intValue();
            }
        }
    }

    public static void LJIILJJIL(Context context, Aweme aweme, String enterFrom, String source, SharePackage sharePackage, Fragment fragment) {
        int i;
        DislikeAction dislikeActionLJIIZILJ;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (aweme == null || context == null) {
            return;
        }
        if (Intrinsics.areEqual(enterFrom, "homepage_hot") && !ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn() && !TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn() && AccountProxyService.userService().isLogin() && ((Boolean) FeedDislikeInterestDialogAb.LIZ.getValue()).booleanValue()) {
            HunterPopup.Companion companion = HunterPopup.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) DislikePopupSettings.LIZ.getValue());
            sb.append("&enter_method=long_press");
            Uri uri = Uri.parse(StringBuilderCache.release(sb));
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            companion.showPopup(context, uri, null, null);
            C19P2.LIZ(aweme, enterFrom, "long_press");
            return;
        }
        sharePackage.getExtras().putInt("button_type", 5);
        if (!TextUtils.equals(enterFrom, "compilation_play") && !TextUtils.equals(enterFrom, "others_homepage")) {
            i = 0;
        } else {
            i = 2;
        }
        if (C2130508Ge.LIZ(LongPressPanelType.NEW, aweme, enterFrom)) {
            ShareExtService shareExtServiceExtService = ShareProxyService.extService();
            if (source.length() == 0) {
                source = "long_press";
            }
            dislikeActionLJIIZILJ = shareExtServiceExtService.LJJ(aweme, enterFrom, source);
        } else {
            ShareExtService shareExtServiceExtService2 = ShareProxyService.extService();
            if (source.length() == 0) {
                source = "long_press";
            }
            dislikeActionLJIIZILJ = shareExtServiceExtService2.LJIIZILJ(enterFrom, i, aweme, source);
        }
        if (dislikeActionLJIIZILJ != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c49765.d081784", null);
            btmItemBuilder.withPageFinder(PageFinder.via(fragment));
            sharePackage.getExtras().putString("btm_id", btmSDK.createBtmId(btmItemBuilder.build()));
            dislikeActionLJIIZILJ.execute(context, sharePackage);
        }
    }
}
