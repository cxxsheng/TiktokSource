package kotlin.jvm.internal;

import X.C1080240e6l;
import X.C1526730piu;
import X.C858660XfZ;
import Y.ADListenerS433S0200000_28;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedLynxAdLightFeedbackComponent;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.TeenNewUserIntroPageActivity;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.settings.TeenDialogInAnimationExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.NewUpdatedTeenGuideDialogV2;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.PopupWindowStruct;
import com.ss.android.ugc.aweme.experiment.LoadingAnimDelayHelper;
import com.ss.android.ugc.aweme.experiment.LoadingAnimationDelayTime;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.tools_detail.ToolsDetailRouteServiceImpl;
import com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes22.dex */
public class ALambdaS156S1200000_28 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS156S1200000_28 aLambdaS156S1200000_28) {
        final Context context = (Context) aLambdaS156S1200000_28.l1;
        final String str = aLambdaS156S1200000_28.s0;
        final DialogInterface.OnDismissListener onDismissListener = (DialogInterface.OnDismissListener) aLambdaS156S1200000_28.l2;
        Task.call(new Callable() { // from class: X.0kEu
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i;
                try {
                    Context context2 = context;
                    TeenDialogController.LIZ.getClass();
                    PopupWindowStruct popupWindowStruct = TeenDialogController.LIZIZ;
                    Intrinsics.checkNotNull(popupWindowStruct);
                    String str2 = str;
                    if (TeenDialogInAnimationExp.LIZ()) {
                        i = R.style.__res_0x7f120b35;
                    } else {
                        i = 0;
                    }
                    NewUpdatedTeenGuideDialogV2 newUpdatedTeenGuideDialogV2 = new NewUpdatedTeenGuideDialogV2(context2, popupWindowStruct, str2, i);
                    C1315920kEt.LIZ.getClass();
                    C1315920kEt.LIZJ = newUpdatedTeenGuideDialogV2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(newUpdatedTeenGuideDialogV2);
                    ALog.i("TeenDialogController", "show new teen guide for Title Top black Dialog");
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(newUpdatedTeenGuideDialogV2, new ADListenerS433S0200000_28(onDismissListener, newUpdatedTeenGuideDialogV2, 0));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.ut.TeenDialogController$getDifferentStyle$1$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("ShowTeenDialog", e);
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS156S1200000_28 aLambdaS156S1200000_28) {
        BulletContainerView bulletContainerView = (BulletContainerView) aLambdaS156S1200000_28.l1;
        String str = aLambdaS156S1200000_28.s0;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf("ad_commerce");
        Bundle bundle = ((FeedLynxAdLightFeedbackComponent) aLambdaS156S1200000_28.l2).D;
        Context context = ((BulletContainerView) aLambdaS156S1200000_28.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        bulletContainerView.loadUri(BulletUriBuilder.LIZIZ(str, listListOf, bundle, new C1526730piu(context)), ((FeedLynxAdLightFeedbackComponent) aLambdaS156S1200000_28.l2).D, null, (FeedLynxAdLightFeedbackComponent) aLambdaS156S1200000_28.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS156S1200000_28 aLambdaS156S1200000_28) {
        TeenageModeManager teenageModeManager = TeenageModeManager.LIZ;
        TeenNewUserIntroPageActivity teenNewUserIntroPageActivity = (TeenNewUserIntroPageActivity) aLambdaS156S1200000_28.l2;
        C858660XfZ c858660XfZ = new C858660XfZ((TokenEnum) aLambdaS156S1200000_28.l1);
        c858660XfZ.LIZ(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, aLambdaS156S1200000_28.s0);
        teenageModeManager.LJIIJJI(teenNewUserIntroPageActivity, c858660XfZ.LIZJ(), 1, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS156S1200000_28 aLambdaS156S1200000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        TeenNewUserIntroPageActivity teenNewUserIntroPageActivity = (TeenNewUserIntroPageActivity) aLambdaS156S1200000_28.l2;
        C858660XfZ c858660XfZ = new C858660XfZ((TokenEnum) aLambdaS156S1200000_28.l1);
        c858660XfZ.LIZ(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, aLambdaS156S1200000_28.s0);
        TeenageModeManagerNew.LJIIJJI(teenNewUserIntroPageActivity, c858660XfZ.LIZJ(), 1, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS156S1200000_28 aLambdaS156S1200000_28) {
        TeenageModeManager teenageModeManager = TeenageModeManager.LIZ;
        TeenNewUserIntroPageActivity teenNewUserIntroPageActivity = (TeenNewUserIntroPageActivity) aLambdaS156S1200000_28.l2;
        C858660XfZ c858660XfZ = new C858660XfZ((TokenEnum) aLambdaS156S1200000_28.l1);
        c858660XfZ.LIZ(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, aLambdaS156S1200000_28.s0);
        teenageModeManager.LJIIL(teenNewUserIntroPageActivity, c858660XfZ.LIZJ(), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS156S1200000_28 aLambdaS156S1200000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        TeenNewUserIntroPageActivity teenNewUserIntroPageActivity = (TeenNewUserIntroPageActivity) aLambdaS156S1200000_28.l2;
        C858660XfZ c858660XfZ = new C858660XfZ((TokenEnum) aLambdaS156S1200000_28.l1);
        c858660XfZ.LIZ(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, aLambdaS156S1200000_28.s0);
        TeenageModeManagerNew.LJIIL(teenNewUserIntroPageActivity, c858660XfZ.LIZJ(), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS156S1200000_28 aLambdaS156S1200000_28) {
        String aid;
        if (LoadingAnimationDelayTime.LIZ() > 0) {
            ((LoadingAnimDelayHelper) aLambdaS156S1200000_28.l2).LIZIZ.remove(aLambdaS156S1200000_28.s0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append((LoadingAnimDelayHelper) aLambdaS156S1200000_28.l2);
            sb.append(" onStopAnimation awemeId ");
            Aweme aweme = (Aweme) aLambdaS156S1200000_28.l1;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            StringBuilderCache.release(sb);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS156S1200000_28 aLambdaS156S1200000_28) {
        int i;
        String aid;
        ToolsDetailRouteService toolsDetailRouteServiceLJI = ToolsDetailRouteServiceImpl.LJI();
        Context context = ((C1080240e6l) aLambdaS156S1200000_28.l2).LJ;
        String str = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        String str2 = aLambdaS156S1200000_28.s0;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        C1080240e6l c1080240e6l = (C1080240e6l) aLambdaS156S1200000_28.l2;
        String str4 = c1080240e6l.LIZJ;
        if (str4 == null) {
            str4 = "";
        }
        Aweme aweme = c1080240e6l.LIZIZ;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str3 = aid;
        }
        int i2 = ((Ref.IntRef) aLambdaS156S1200000_28.l1).element;
        Aweme aweme2 = ((C1080240e6l) aLambdaS156S1200000_28.l2).LIZIZ;
        if (aweme2 != null) {
            i = aweme2.isDynamicTemplate;
            str = aweme2.dynamicTemplateTransitionPath;
        } else {
            i = 0;
        }
        toolsDetailRouteServiceLJI.LIZLLL(context, str2, str4, str3, i2, null, 10086, "page_search", i, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1200000_28(LoadingAnimDelayHelper loadingAnimDelayHelper, String str, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l2 = loadingAnimDelayHelper;
        this.s0 = str;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1200000_28(TeenNewUserIntroPageActivity teenNewUserIntroPageActivity, TokenEnum tokenEnum, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = teenNewUserIntroPageActivity;
        this.l1 = tokenEnum;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1200000_28(C1080240e6l c1080240e6l, String str, Ref.IntRef intRef, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1080240e6l;
        this.s0 = str;
        this.l1 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1200000_28(BulletContainerView bulletContainerView, String str, FeedLynxAdLightFeedbackComponent feedLynxAdLightFeedbackComponent, int i) {
        super(0);
        this.$t = i;
        this.l1 = bulletContainerView;
        this.s0 = str;
        this.l2 = feedLynxAdLightFeedbackComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1200000_28(Context context, String str, DialogInterface.OnDismissListener onDismissListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
        this.l2 = onDismissListener;
    }
}
