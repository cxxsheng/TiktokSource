package com.ss.android.ugc.push.permission_dialog;

import X.C0HDD;
import X.C14UL;
import X.C15GE;
import X.C15GI;
import X.C15GR;
import X.C1747110vSM;
import X.C20534315Go;
import X.InterfaceC20534015Gl;
import X.InterfaceC20534115Gm;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideScene;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.service.PizzaPopViewExtendService;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.settings.PushGuidePopViewExperiment;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes38.dex */
public final class CenterPermissionDialogFragment extends AppCompatDialogFragment implements SceneInterface {
    public static final C20534315Go Companion = new Object() { // from class: X.15Go
    };
    public HashMap<String, Object> dialogReportCommonData;
    public boolean hasReportShow;
    public IPushPermissionGuideData pushGuideParams;
    public C15GR pushPermissionDialogAttr;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/push/permission_dialog/CenterPermissionDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CenterPermissionDialogFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_ss_android_ugc_push_permission_dialog_CenterPermissionDialogFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction transaction, String str) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        return 0;
    }

    public void reportPermissionOpen() {
        reportDialogEvent("open");
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (!this.hasReportShow) {
            reportDialogShow();
            this.hasReportShow = true;
        }
    }

    public final void openAppNotificationSetting() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(null), 3, null);
    }

    private final String getContentFromPushGuideParams() {
        IPushPermissionGuideData iPushPermissionGuideData = this.pushGuideParams;
        if (iPushPermissionGuideData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pushGuideParams");
            iPushPermissionGuideData = null;
        }
        String content = iPushPermissionGuideData.getContent();
        if (content == null || content.length() == 0) {
            return "你现在无法接收到朋友的新消息通知，请到系统「设置-通知-抖音」中开启";
        }
        return content;
    }

    private final String getTitleFromPushGuideParams() {
        IPushPermissionGuideData iPushPermissionGuideData = this.pushGuideParams;
        if (iPushPermissionGuideData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pushGuideParams");
            iPushPermissionGuideData = null;
        }
        String title = iPushPermissionGuideData.getTitle();
        if (title == null || title.length() == 0) {
            return "开启朋友的消息通知";
        }
        return title;
    }

    public void reportDialogShow() {
        reportDialogEvent("show");
        DefaultIMOpenPushService.LJIILIIL().LJIIJ("show", "ug_center_popup");
    }

    public void reportPositiveBtnClick() {
        reportDialogEvent("click");
        IPushPermissionGuideData iPushPermissionGuideData = this.pushGuideParams;
        if (iPushPermissionGuideData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pushGuideParams");
            iPushPermissionGuideData = null;
        }
        C15GE.LIZJ(iPushPermissionGuideData);
    }

    public void reportDialogClose() {
        reportDialogEvent("close");
        if (PushGuidePopViewExperiment.LIZ()) {
            PizzaPopViewExtendService.LJI().LIZIZ("PushGuideCenterDialogRegistry", PopViewClickType.HOLD);
        }
        DefaultIMOpenPushService.LJIILIIL().LJIIJ("click", "ug_center_popup");
    }

    private final void reportDialogEvent(String str) {
        C15GE.LIZ("message", "modal_view", str, "default", this.dialogReportCommonData);
    }

    @DebugMetadata(c = "com.ss.android.ugc.push.permission_dialog.CenterPermissionDialogFragment$openAppNotificationSetting$1", f = "CenterPermissionDialogFragment.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.push.permission_dialog.CenterPermissionDialogFragment$openAppNotificationSetting$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                PushPermissionDialogPuller.PushPermissionInterface pushPermissionInterface = PushPermissionDialogPuller.LIZ;
                this.label = 1;
                if (PushPermissionDialogPuller.LIZIZ(3, "receive_push_range", this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IPushPermissionGuideData iPushPermissionGuideData = this.pushGuideParams;
        if (iPushPermissionGuideData == null) {
            this.pushGuideParams = new PushPermissionGuideResponse();
            this.hasReportShow = true;
            dismissAllowingStateLoss();
        } else {
            HashMap<String, Object> mapLIZJ = C15GI.LIZJ(iPushPermissionGuideData, this.pushPermissionDialogAttr);
            this.dialogReportCommonData = mapLIZJ;
            mapLIZJ.put("selection_type", "only_friend");
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(contextRequireContext);
        duxAlertDialogBuilder.title(getTitleFromPushGuideParams());
        duxAlertDialogBuilder.message(getContentFromPushGuideParams());
        IPushPermissionGuideData iPushPermissionGuideData = this.pushGuideParams;
        IPushPermissionGuideData iPushPermissionGuideData2 = null;
        if (iPushPermissionGuideData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pushGuideParams");
            iPushPermissionGuideData = null;
        }
        String positiveBtnText = iPushPermissionGuideData.getPositiveBtnText();
        if (positiveBtnText == null) {
            positiveBtnText = "去开启";
        }
        duxAlertDialogBuilder.positiveButton(positiveBtnText, new ALambdaS979S0100000_42(this, 70));
        IPushPermissionGuideData iPushPermissionGuideData3 = this.pushGuideParams;
        if (iPushPermissionGuideData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pushGuideParams");
        } else {
            iPushPermissionGuideData2 = iPushPermissionGuideData3;
        }
        String strLJJIJIL = iPushPermissionGuideData2.LJJIJIL();
        if (strLJJIJIL == null) {
            strLJJIJIL = "暂不开启";
        }
        duxAlertDialogBuilder.negativeButton(strLJJIJIL, new ALambdaS979S0100000_42(this, 71));
        duxAlertDialogBuilder.autoDismiss(false);
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        duxAlertDialogBuild.setCanceledOnTouchOutside(false);
        return duxAlertDialogBuild;
    }

    public final void setDialogParams(IPushPermissionGuideData pushGuideParams, C15GR c15gr) {
        Intrinsics.checkNotNullParameter(pushGuideParams, "pushGuideParams");
        this.pushGuideParams = pushGuideParams;
        this.pushPermissionDialogAttr = c15gr;
    }

    public final void negativeBtnClickListener(DialogInterface dialogInterface, int i) {
        InterfaceC20534015Gl interfaceC20534015GlLIZ;
        C15GR c15gr = this.pushPermissionDialogAttr;
        if (c15gr != null && (interfaceC20534015GlLIZ = c15gr.LIZ()) != null) {
            interfaceC20534015GlLIZ.LIZ(this);
        }
        reportDialogClose();
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        IPushPermissionGuideData iPushPermissionGuideData = this.pushGuideParams;
        if (iPushPermissionGuideData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pushGuideParams");
            iPushPermissionGuideData = null;
        }
        if (!C15GI.LIZ(manager, iPushPermissionGuideData)) {
            return;
        }
        C14UL.LIZJ(PushGuideScene.FIRST_CHAT);
        super.show(manager, str);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        IPushPermissionGuideData iPushPermissionGuideData = this.pushGuideParams;
        if (iPushPermissionGuideData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pushGuideParams");
            iPushPermissionGuideData = null;
        }
        if (!C15GI.LIZ(manager, iPushPermissionGuideData)) {
            return;
        }
        C14UL.LIZJ(PushGuideScene.FIRST_CHAT);
        super.showNow(manager, str);
    }

    public final void positiveBtnClickListener(DialogInterface dialogInterface, int i) {
        InterfaceC20534115Gm interfaceC20534115GmLIZJ;
        C15GR c15gr = this.pushPermissionDialogAttr;
        if (c15gr != null && (interfaceC20534115GmLIZJ = c15gr.LIZJ()) != null) {
            interfaceC20534115GmLIZJ.LIZ(this);
        }
        C1747110vSM c1747110vSM = new C1747110vSM();
        c1747110vSM.LIZ = new ALambdaS873S0100000_42(this, 612);
        new ALambdaS926S0100000_42(this, 556);
        DefaultIMOpenPushService.LJIILIIL().LJIIIIZZ(c1747110vSM);
    }

    public void com_ss_android_ugc_push_permission_dialog_CenterPermissionDialogFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1001 && C0HDD.LIZJ(getContext())) {
            reportPermissionOpen();
            openAppNotificationSetting();
        }
        dismissAllowingStateLoss();
    }
}
