package kotlin.jvm.internal;

import X.C0JJS;
import X.C1797280wlH;
import X.InterfaceC1797330wlM;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.minigame.merge.app.minigame.basic.interrupt.GameInterruptService;
import com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveGuideIntoHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.ui.GLiveGuideDialog;
import com.minigame.merge.miniapp.popup.BdpPopupService;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.trust.BdpTrustService;
import com.tt.miniapp.trust.DistrustUIType;
import com.tt.miniapp.trust.DistrustedCallback;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS81S1300000_11;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public class ALambdaS4S3300000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S3300000_11 aLambdaS4S3300000_11) {
        final GLiveGuideDialog gLiveGuideDialogNewInst = GLiveGuideDialog.Companion.newInst(((GLiveGuideIntoHelper) aLambdaS4S3300000_11.l5).getService(), aLambdaS4S3300000_11.s2, ((GLiveGuideIntoHelper) aLambdaS4S3300000_11.l5).loadAnimConfig((FragmentActivity) aLambdaS4S3300000_11.l3), aLambdaS4S3300000_11.s1, aLambdaS4S3300000_11.s0, (Function1) aLambdaS4S3300000_11.l4);
        final GLiveGuideIntoHelper gLiveGuideIntoHelper = (GLiveGuideIntoHelper) aLambdaS4S3300000_11.l5;
        gLiveGuideDialogNewInst.setCustomDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveGuideIntoHelper$showLiveGrantDialog$2$1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                GLiveGuideIntoHelper gLiveGuideIntoHelper2 = gLiveGuideIntoHelper;
                gLiveGuideIntoHelper2.mLiveGuideInterrupt = ((GameInterruptService) gLiveGuideIntoHelper2.getCtx().getService(GameInterruptService.class)).remove(gLiveGuideIntoHelper.mLiveGuideInterrupt);
            }
        });
        BdpPopupService bdpPopupService = (BdpPopupService) ((GLiveGuideIntoHelper) aLambdaS4S3300000_11.l5).getCtx().getService(BdpPopupService.class);
        InterfaceC1797330wlM.LLLZZ.getClass();
        final int i = C0JJS.LIZLLL;
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS4S3300000_11.l3;
        final GLiveGuideIntoHelper gLiveGuideIntoHelper2 = (GLiveGuideIntoHelper) aLambdaS4S3300000_11.l5;
        bdpPopupService.submit(new C1797280wlH(gLiveGuideDialogNewInst, fragmentActivity, i) { // from class: com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveGuideIntoHelper$showLiveGrantDialog$2$2
            @Override // X.C1797280wlH
            public void onDialogShow(boolean z) {
                if (z) {
                    GLiveGuideIntoHelper gLiveGuideIntoHelper3 = gLiveGuideIntoHelper2;
                    gLiveGuideIntoHelper3.mLiveGuideInterrupt = ((GameInterruptService) gLiveGuideIntoHelper3.getCtx().getService(GameInterruptService.class)).push(new IInterrupted.Stub(3), gLiveGuideIntoHelper2.mLiveGuideInterrupt);
                }
                super.onDialogShow(z);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S3300000_11 aLambdaS4S3300000_11) {
        BdpTrustService bdpTrustService;
        if (((Ref.BooleanRef) aLambdaS4S3300000_11.l3).element && (bdpTrustService = AppbrandSinglePage.Companion.getBdpTrustService()) != null) {
            MiniAppContext appContext = ((AppbrandSinglePage) aLambdaS4S3300000_11.l5).getAppContext();
            String str = aLambdaS4S3300000_11.s0;
            String str2 = aLambdaS4S3300000_11.s2;
            DistrustUIType distrustUIType = DistrustUIType.PLATFORM_IM;
            final BdpTitleBar bdpTitleBar = (BdpTitleBar) aLambdaS4S3300000_11.l4;
            final AppbrandSinglePage appbrandSinglePage = (AppbrandSinglePage) aLambdaS4S3300000_11.l5;
            bdpTrustService.handleAppDistrusted(appContext, str, str2, distrustUIType, null, new DistrustedCallback() { // from class: com.tt.miniapp.page.AppbrandSinglePage$updateTitleBarLeftView$5$1$1
                @Override // com.tt.miniapp.trust.DistrustedCallback
                public void distrustedUIContent(boolean z, Boolean bool, ArrayList<String> arrayList) {
                    if (z) {
                        BdpPool.runOnMain(new ALambdaS536S0200000_11(bdpTitleBar, appbrandSinglePage, 135));
                    }
                }
            });
        }
        AppbrandSinglePage.Companion companion = AppbrandSinglePage.Companion;
        BdpTrustService bdpTrustService2 = companion.getBdpTrustService();
        if (bdpTrustService2 != null) {
            MiniAppContext appContext2 = ((AppbrandSinglePage) aLambdaS4S3300000_11.l5).getAppContext();
            String str3 = aLambdaS4S3300000_11.s0;
            String str4 = aLambdaS4S3300000_11.s2;
            DistrustUIType distrustUIType2 = DistrustUIType.ENTER_TOAST;
            final AppbrandSinglePage appbrandSinglePage2 = (AppbrandSinglePage) aLambdaS4S3300000_11.l5;
            final String str5 = aLambdaS4S3300000_11.s1;
            bdpTrustService2.handleAppDistrusted(appContext2, str3, str4, distrustUIType2, null, new DistrustedCallback() { // from class: com.tt.miniapp.page.AppbrandSinglePage$updateTitleBarLeftView$5$1$2
                @Override // com.tt.miniapp.trust.DistrustedCallback
                public void distrustedUIContent(boolean z, Boolean bool, ArrayList<String> arrayList) {
                    if (z) {
                        BdpPool.runOnMain(new ALambdaS81S1300000_11(appbrandSinglePage2, (AppbrandSinglePage) arrayList, (ArrayList<String>) str5, (String) bool, (Boolean) 5));
                    }
                }
            });
        }
        BdpTrustService bdpTrustService3 = companion.getBdpTrustService();
        if (bdpTrustService3 != null) {
            MiniAppContext appContext3 = ((AppbrandSinglePage) aLambdaS4S3300000_11.l5).getAppContext();
            final String str6 = aLambdaS4S3300000_11.s0;
            final String str7 = aLambdaS4S3300000_11.s2;
            DistrustUIType distrustUIType3 = DistrustUIType.STRONG_BOTTOM_TOAST;
            final AppbrandSinglePage appbrandSinglePage3 = (AppbrandSinglePage) aLambdaS4S3300000_11.l5;
            final String str8 = aLambdaS4S3300000_11.s1;
            bdpTrustService3.handleAppDistrusted(appContext3, str6, str7, distrustUIType3, null, new DistrustedCallback() { // from class: com.tt.miniapp.page.AppbrandSinglePage$updateTitleBarLeftView$5$1$3
                @Override // com.tt.miniapp.trust.DistrustedCallback
                public void distrustedUIContent(boolean z, Boolean bool, ArrayList<String> arrayList) {
                    if (z) {
                        BdpPool.runOnMain(new ALambdaS81S1300000_11(appbrandSinglePage3, (AppbrandSinglePage) arrayList, (ArrayList<String>) str8, (String) bool, (Boolean) 6));
                        return;
                    }
                    BdpTrustService bdpTrustService4 = AppbrandSinglePage.Companion.getBdpTrustService();
                    if (bdpTrustService4 == null) {
                        return;
                    }
                    MiniAppContext appContext4 = appbrandSinglePage3.getAppContext();
                    String str9 = str6;
                    String str10 = str7;
                    DistrustUIType distrustUIType4 = DistrustUIType.WEEK_BOTTOM_TOAST;
                    final AppbrandSinglePage appbrandSinglePage4 = appbrandSinglePage3;
                    final String str11 = str8;
                    bdpTrustService4.handleAppDistrusted(appContext4, str9, str10, distrustUIType4, null, new DistrustedCallback() { // from class: com.tt.miniapp.page.AppbrandSinglePage$updateTitleBarLeftView$5$1$3$distrustedUIContent$2
                        @Override // com.tt.miniapp.trust.DistrustedCallback
                        public void distrustedUIContent(boolean z2, Boolean bool2, ArrayList<String> arrayList2) {
                            if (z2) {
                                BdpPool.runOnMain(new ALambdaS81S1300000_11(appbrandSinglePage4, (AppbrandSinglePage) arrayList2, (ArrayList<String>) str11, (String) bool2, (Boolean) 7));
                            } else {
                                appbrandSinglePage4.showOrderCommentCardIfNeed();
                            }
                        }
                    });
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S3300000_11(GLiveGuideIntoHelper gLiveGuideIntoHelper, GLiveGuideIntoHelper gLiveGuideIntoHelper2, String str, FragmentActivity fragmentActivity, String str2, String str3, Function1<? super Integer, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l5 = gLiveGuideIntoHelper;
        this.s2 = gLiveGuideIntoHelper2;
        this.l3 = str;
        this.s1 = fragmentActivity;
        this.s0 = str2;
        this.l4 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S3300000_11(Ref.BooleanRef booleanRef, AppbrandSinglePage appbrandSinglePage, String str, String str2, BdpTitleBar bdpTitleBar, String str3, int i) {
        super(0);
        this.$t = i;
        this.l3 = booleanRef;
        this.l5 = appbrandSinglePage;
        this.s0 = str;
        this.s2 = str2;
        this.l4 = bdpTitleBar;
        this.s1 = str3;
    }
}
