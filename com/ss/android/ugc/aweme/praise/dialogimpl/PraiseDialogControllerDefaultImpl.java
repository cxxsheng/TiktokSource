package com.ss.android.ugc.aweme.praise.dialogimpl;

import X.C01Z8;
import X.C0X57;
import X.C19911512og;
import Y.AContinuationS319S0200000_40;
import android.content.Context;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.UgPraiseNewStyleDialogExp;
import com.ss.android.ugc.aweme.feedback.FeedbackServiceProxy;
import com.ss.android.ugc.aweme.global.config.settings.pojo.AppStoreMessage;
import com.ss.android.ugc.aweme.praise.IPraiseDialogController;
import com.ss.android.ugc.aweme.praise.IPraiseKeva;
import com.ss.android.ugc.aweme.praise.PraiseGuideDialog;
import com.ss.android.ugc.aweme.praise.PraiseKeva;
import com.ss.android.ugc.aweme.specact.legacy.FissionSPManagerSpi;
import com.ss.android.ugc.aweme.specact.pendant.IFissionSPManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PraiseDialogControllerDefaultImpl implements IPraiseDialogController {
    public static volatile PraiseDialogControllerDefaultImpl LIZIZ;
    public boolean LIZ;

    public static PraiseDialogControllerDefaultImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (PraiseDialogControllerDefaultImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PraiseDialogControllerDefaultImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    public final void LIZ(Context context) {
        Task.delay(300L).continueWith(new AContinuationS319S0200000_40(this, context, 2), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS319S0200000_40(this, context, 3), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    public final String LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f1180cd);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    public final String LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f1180da);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    public final String LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f1180e1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    public final String LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f1180df);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    public final String LJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f110ebe);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    public final boolean LJIIJ(Context context) {
        if (!LJIIL(context, false)) {
            return false;
        }
        IPraiseKeva iPraiseKevaLJIIL = PraiseKeva.LJIIL();
        iPraiseKevaLJIIL.LJ(false);
        if (!iPraiseKevaLJIIL.LIZLLL() && !iPraiseKevaLJIIL.LIZJ()) {
            IPraiseKeva iPraiseKevaLJIIL2 = PraiseKeva.LJIIL();
            iPraiseKevaLJIIL2.LJ(true);
            if (!iPraiseKevaLJIIL2.LIZJ()) {
                return true;
            }
            C19911512og.LIZ.getClass();
            C19911512og.LIZIZ("Clicked the active dialog submit button", false);
            return false;
        }
        C19911512og.LIZ.getClass();
        C19911512og.LIZIZ("Clicked the like dialog feedback or submit button", false);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    public final void LJIIJJI(boolean z) {
        LJIILJJIL("rating_show", z);
        IPraiseKeva iPraiseKevaLJIIL = PraiseKeva.LJIIL();
        iPraiseKevaLJIIL.LJ(z);
        iPraiseKevaLJIIL.LJII(System.currentTimeMillis());
        iPraiseKevaLJIIL.LIZIZ(String.valueOf(AppContextManager.INSTANCE.getBussinessVersionCode()));
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    public final void tryShowLikeDialog(Context context) {
        if (this.LIZ) {
            this.LIZ = false;
            Task.delay(300L).continueWith(new AContinuationS319S0200000_40(this, context, 4), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS319S0200000_40(this, context, 5), Task.UI_THREAD_EXECUTOR);
        } else {
            C19911512og.LIZ.getClass();
            C19911512og.LIZIZ("conditions not met or not return from 「thumbs-up」list", false);
        }
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    public final void enterLikeList(int i) {
        int iIntValue;
        try {
            Integer newLikeNum = C01Z8.LIZIZ.LIZ.getLikePraiseDialogInfo().getNewLikeNum();
            Intrinsics.checkNotNullExpressionValue(newLikeNum, "getNewLikeNum(...)");
            iIntValue = newLikeNum.intValue();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pra.dia3.pra1", "enlikli", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            iIntValue = 3;
        }
        if (i >= iIntValue) {
            this.LIZ = true;
            C19911512og.LIZ.getClass();
            C19911512og.LIZ("into the 「thumbs-up」list,Condition is met like num " + i + " minLikeNum " + iIntValue, false);
            return;
        }
        C19911512og.LIZ.getClass();
        C19911512og.LIZ("into the 「thumbs-up」list,But conditions not met like num " + i + " minLikeNum " + iIntValue, false);
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    public final boolean LJIIIZ(Context context) {
        int iIntValue;
        IFissionSPManager iFissionSPManagerLIZIZ;
        if (!LJIIL(context, true)) {
            return false;
        }
        IPraiseKeva iPraiseKevaLJIIL = PraiseKeva.LJIIL();
        iPraiseKevaLJIIL.LJ(true);
        if (!iPraiseKevaLJIIL.LIZLLL() && !iPraiseKevaLJIIL.LIZJ()) {
            IPraiseKeva iPraiseKevaLJIIL2 = PraiseKeva.LJIIL();
            iPraiseKevaLJIIL2.LJ(false);
            if (!iPraiseKevaLJIIL2.LIZLLL() && !iPraiseKevaLJIIL2.LIZJ()) {
                int iIntValue2 = 7;
                try {
                    AppStoreMessage appStoreScore = C01Z8.LIZIZ.LIZ.getAppStoreScore();
                    Integer section = appStoreScore.getSection();
                    Intrinsics.checkNotNullExpressionValue(section, "getSection(...)");
                    iIntValue2 = section.intValue();
                    Integer threshold = appStoreScore.getThreshold();
                    Intrinsics.checkNotNullExpressionValue(threshold, "getThreshold(...)");
                    iIntValue = threshold.intValue();
                } catch (NullValueException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pra.dia3.pra1", "cansact2di", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                    iIntValue = 1;
                }
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFissionSPManager.class, false);
                if (serviceFromMap != null) {
                    iFissionSPManagerLIZIZ = (IFissionSPManager) serviceFromMap;
                } else {
                    iFissionSPManagerLIZIZ = FissionSPManagerSpi.LIZIZ();
                }
                Intrinsics.checkNotNull(context);
                if (iFissionSPManagerLIZIZ.LIZ(context, iIntValue2, iIntValue)) {
                    return true;
                }
                C19911512og c19911512og = C19911512og.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not conditions ");
                sb.append(iIntValue2);
                sb.append(" day ");
                sb.append(iIntValue);
                sb.append(" active");
                String strRelease = StringBuilderCache.release(sb);
                c19911512og.getClass();
                C19911512og.LIZIZ(strRelease, true);
                return false;
            }
            C19911512og.LIZ.getClass();
            C19911512og.LIZIZ("Clicked the like dialog feedback or submit button", true);
            return false;
        }
        C19911512og.LIZ.getClass();
        C19911512og.LIZIZ("Clicked the active dialog feedback or submit button", true);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    public final void LIZJ(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJIILJJIL("rating_cancel", z);
    }

    public static void LJIILJJIL(String str, boolean z) {
        String str2;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (z) {
            str2 = "activation";
        } else {
            str2 = "like";
        }
        eventMapBuilder.appendParam("rating_window_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.praise.dialogimpl.PraiseDialogControllerDefaultImpl", "com.ss.android.ugc.aweme.praise.dialogimpl.PraiseDialogControllerDefaultImpl", "mobEvent", "(Ljava/lang/String;Z)V", "0");
    }

    public final void LJIILL(Context context, boolean z) {
        if (z) {
            if (((Boolean) UgPraiseNewStyleDialogExp.LIZ.getValue()).booleanValue()) {
                Intrinsics.checkNotNull(context);
                new C0X57(context, this).LIZ();
            } else {
                Intrinsics.checkNotNull(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PraiseGuideDialog(context, true, this));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    public final void LJ(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJIILJJIL("rating_feedback", z);
        IPraiseKeva iPraiseKevaLJIIL = PraiseKeva.LJIIL();
        iPraiseKevaLJIIL.LJ(z);
        iPraiseKevaLJIIL.LIZ(true);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "praise_dialog");
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("FAQ", mapBuilder, "com.ss.android.ugc.aweme.praise.dialogimpl.PraiseDialogControllerDefaultImpl", "com.ss.android.ugc.aweme.praise.dialogimpl.PraiseDialogControllerDefaultImpl", "clickFeedback", "(Landroid/view/View;Z)V", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_feedback_entrance", mapBuilder, "com.ss.android.ugc.aweme.praise.dialogimpl.PraiseDialogControllerDefaultImpl", "com.ss.android.ugc.aweme.praise.dialogimpl.PraiseDialogControllerDefaultImpl", "clickFeedback", "(Landroid/view/View;Z)V", "0");
        FeedbackServiceProxy.INSTANCE.getFeedbackService().LJIIIIZZ();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if (r0.intValue() != 0) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4, types: [long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIL(android.content.Context r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.praise.dialogimpl.PraiseDialogControllerDefaultImpl.LJIIL(android.content.Context, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x020e  */
    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(android.view.View r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 653
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.praise.dialogimpl.PraiseDialogControllerDefaultImpl.LJIIIIZZ(android.view.View, boolean):void");
    }
}
