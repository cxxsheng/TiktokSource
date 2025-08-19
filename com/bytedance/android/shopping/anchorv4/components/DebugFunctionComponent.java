package com.bytedance.android.shopping.anchorv4.components;

import X.AbstractC333690Cvs;
import X.C324610ChE;
import X.C357840Dtj;
import X.InterfaceC324480Ch1;
import Y.ACListenerS42S0100000_4;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.RoundedFrameLayout;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.components.DebugFunctionComponent;
import com.bytedance.android.shopping.anchorv4.helper.JisooManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class DebugFunctionComponent extends AbstractC333690Cvs implements InterfaceC324480Ch1 {
    public final FrameLayout c;
    public final View d;
    public final Lazy e;

    @Override // X.AbstractC333690Cvs, X.InterfaceC333860Cw9
    public final void onCreate() {
        LJJJZ();
    }

    static {
        new Object() { // from class: X.0CQh
        };
    }

    public DebugFunctionComponent() {
        this(null, null);
    }

    @Override // X.InterfaceC324480Ch1
    public final void LJJJI() {
        ECBaseHostService eCBaseHostService = ECBaseHostService.INSTANCE;
        boolean z = eCBaseHostService.getIECSPService().getBoolean("debug_function", false);
        eCBaseHostService.getIECSPService().setBoolean("debug_function", !z);
        if (z) {
            FrameLayout frameLayout = this.c;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, (View) this.e.getValue());
                return;
            }
            return;
        }
        LJJJZ();
    }

    public final void LJJJZ() {
        FrameLayout frameLayout;
        View view;
        boolean z = C324610ChE.LIZ;
        if (z && (view = this.d) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.051r
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC13284051r.class.getName());
                    return LIZ(this, view2);
                }

                public static boolean LIZ(ViewOnLongClickListenerC13284051r viewOnLongClickListenerC13284051r, View view2) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC13284051r.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.com7.DebugFunctionComponent$displayPossibleDebugButton$1", "com_bytedance_android_shopping_anchorv4_components_DebugFunctionComponent$displayPossibleDebugButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    viewOnLongClickListenerC13284051r.a.LJJJI();
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        boolean z2 = ECBaseHostService.INSTANCE.getIECSPService().getBoolean("debug_function", false);
        if (z && z2 && (frameLayout = this.c) != null) {
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0Cdt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DebugFunctionComponent debugFunctionComponent = this.a;
                    FrameLayout frameLayout2 = debugFunctionComponent.c;
                    View view2 = (View) debugFunctionComponent.e.getValue();
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C357840Dtj.LIZIZ(30), C357840Dtj.LIZIZ(30));
                    layoutParams.gravity = 8388627;
                    layoutParams.leftMargin = C357840Dtj.LIZIZ(15);
                    frameLayout2.addView(view2, layoutParams);
                }
            });
        }
    }

    public DebugFunctionComponent(FrameLayout frameLayout, View view) {
        this.c = frameLayout;
        this.d = view;
        this.e = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.bytedance.android.shopping.anchorv4.components.DebugFunctionComponent$theDebugView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                final Context context;
                final DebugFunctionComponent debugFunctionComponent = this.this$0;
                FrameLayout frameLayout2 = debugFunctionComponent.c;
                if (frameLayout2 != null && (context = frameLayout2.getContext()) != null) {
                    RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(context);
                    roundedFrameLayout.setBackgroundColor(-65536);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundedFrameLayout, new ACListenerS42S0100000_4(context, 36));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(roundedFrameLayout, new View.OnLongClickListener() { // from class: X.0D35
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view2) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                return LIZ(this, view2);
                            }
                            OperateMonitor.onLongClick(view2, C0D35.class.getName());
                            return LIZ(this, view2);
                        }

                        public static boolean LIZ(C0D35 c0d35, View view2) {
                            String simpleName;
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",3,");
                                    sb.append(c0d35.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.com7.DebugFunctionComponent$buildDebugView$1$2", "com_bytedance_android_shopping_anchorv4_components_DebugFunctionComponent$buildDebugView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            c0d35.getClass();
                            if (JisooManager.LIZLLL.LIZ()) {
                                if (JisooManager.LIZLLL.LIZ()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(ECAppInfoService.INSTANCE.getApplicationContext(), "start reload", 0));
                                    JisooManager.LIZIZ(null);
                                }
                            } else {
                                DebugFunctionComponent debugFunctionComponent2 = debugFunctionComponent;
                                final Context context2 = context;
                                debugFunctionComponent2.getClass();
                                final EditText editText = new EditText(context2);
                                AlertDialog.Builder builder = new AlertDialog.Builder(context2);
                                builder.setTitle("输入跳转schema").setView(editText).setNegativeButton("取消", C0D36.a);
                                builder.setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: X.0BG8
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        ECRouterService.INSTANCE.openSchema(context2, editText.getText().toString());
                                    }
                                });
                                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(builder);
                            }
                            if (Boolean.TRUE != null) {
                                return true;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    });
                    roundedFrameLayout.setRadius(C357840Dtj.LIZIZ(15));
                    return roundedFrameLayout;
                }
                return null;
            }
        });
    }
}
