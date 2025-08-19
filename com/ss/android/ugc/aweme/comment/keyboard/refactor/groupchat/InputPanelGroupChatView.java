package com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat;

import X.C0XNL;
import X.C1036370cy0;
import X.C1055690dTA;
import X.InterfaceC1035470cwY;
import X.InterfaceC1049550dJG;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS166S0110000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class InputPanelGroupChatView extends ConstraintLayout {
    public final ImageView a;
    public final DuxTextView b;
    public final ImageView c;
    public InterfaceC1035470cwY d;
    public C1055690dTA e;

    public final void D1(boolean z) {
        C1055690dTA c1055690dTA = this.e;
        if (c1055690dTA != null) {
            c1055690dTA.LJIIL(z);
        }
        C1036370cy0 c1036370cy0 = InterfaceC1049550dJG.LLZLLIL;
        C1055690dTA c1055690dTA2 = this.e;
        c1036370cy0.getClass();
        InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(c1055690dTA2);
        if (interfaceC1049550dJGLIZ != null) {
            interfaceC1049550dJGLIZ.openKeyboard(true, 500L, true);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.re.groupchat.InputPanelGroupChatView", "com_ss_android_ugc_aweme_comment_keyboard_refactor_groupchat_InputPanelGroupChatView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InputPanelGroupChatView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputPanelGroupChatView(final Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d045d, this, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ob2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fsm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.InputPanelGroupChatView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                final boolean zLJII;
                String simpleName;
                C1055690dTA c1055690dTA = InputPanelGroupChatView.this.e;
                if (c1055690dTA != null) {
                    zLJII = c1055690dTA.LJII();
                } else {
                    zLJII = false;
                }
                C1055690dTA c1055690dTA2 = InputPanelGroupChatView.this.e;
                if (c1055690dTA2 != null) {
                    c1055690dTA2.LJIIL(true);
                }
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                duxAlertDialogBuilder.title(context.getString(R.string.__res_0x7f1109ad));
                String string = context.getString(R.string.__res_0x7f1109ac);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                duxAlertDialogBuilder.positiveButton(string, new ALambdaS166S0110000_24(InputPanelGroupChatView.this, zLJII, 0));
                String string2 = context.getString(R.string.__res_0x7f1109ab);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                duxAlertDialogBuilder.negativeButton(string2, new ALambdaS166S0110000_24(InputPanelGroupChatView.this, zLJII, 1));
                final InputPanelGroupChatView inputPanelGroupChatView = InputPanelGroupChatView.this;
                duxAlertDialogBuilder.onCancel(new DialogInterface.OnCancelListener() { // from class: X.0cwX
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        inputPanelGroupChatView.D1(zLJII);
                    }
                });
                duxAlertDialogBuilder.show();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.re.groupchat.InputPanelGroupChatView$1", "com_ss_android_ugc_aweme_comment_keyboard_refactor_groupchat_InputPanelGroupChatView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
