package com.huawei.updatesdk.service.f;

import X.C0XNL;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.updatesdk.service.otaupdate.g;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes3.dex */
public class a {
    public com.huawei.updatesdk.service.f.b a;
    public Context b;
    public String c;
    public CharSequence d;
    public AlertDialog e;
    public AlertDialog.Builder f;
    public DialogInterface.OnShowListener g;
    public DialogInterface.OnDismissListener h;

    /* renamed from: com.huawei.updatesdk.service.f.a$a, reason: collision with other inner class name */
    public enum EnumC0165a {
        CONFIRM,
        CANCEL
    }

    public interface b {
        void a();
    }

    public a(Context context, String str, CharSequence charSequence) {
        this.b = context;
        this.c = str;
        this.d = charSequence;
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        this.f = builder;
        builder.setTitle(this.c);
        this.f.setPositiveButton(g.b(context, "upsdk_third_app_dl_sure_cancel_download"), (DialogInterface.OnClickListener) null);
        this.f.setNegativeButton(g.b(context, "upsdk_cancel"), (DialogInterface.OnClickListener) null);
        this.f.setMessage(this.d);
    }

    public static a a(Context context, String str, CharSequence charSequence) {
        return ((context instanceof Activity) && ((Activity) context).isFinishing()) ? new c(context, str, charSequence) : new a(context, str, charSequence);
    }

    public void a() {
        AlertDialog.Builder builder = this.f;
        if (builder == null) {
            return;
        }
        builder.setNegativeButton((CharSequence) null, (DialogInterface.OnClickListener) null);
    }

    public void a(int i, int i2) {
        AlertDialog alertDialog;
        Button button;
        if (com.huawei.updatesdk.service.e.b.a().b() < 11 || (alertDialog = this.e) == null || (button = alertDialog.getButton(-1)) == null) {
            return;
        }
        button.setBackgroundResource(i);
        button.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.b.getResources(), i2));
    }

    public void a(DialogInterface.OnDismissListener onDismissListener) {
        this.h = onDismissListener;
    }

    public void a(DialogInterface.OnKeyListener onKeyListener) {
        AlertDialog alertDialog = this.e;
        if (alertDialog != null) {
            alertDialog.setOnKeyListener(onKeyListener);
        }
    }

    public void a(DialogInterface.OnShowListener onShowListener) {
        this.g = onShowListener;
    }

    public void a(View view) {
        ImageView imageView;
        if (this.f != null) {
            int iB = com.huawei.updatesdk.service.e.b.a().b();
            if ((iB < 11 || iB >= 17) && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, g.a(view.getContext(), "divider"))) != null) {
                imageView.setVisibility(8);
            }
            this.f.setMessage((CharSequence) null);
            this.f.setView(view);
        }
    }

    public void a(EnumC0165a enumC0165a, String str) {
        int i;
        AlertDialog alertDialog = this.e;
        if (alertDialog == null) {
            return;
        }
        if (enumC0165a == EnumC0165a.CONFIRM) {
            i = -1;
        } else if (enumC0165a != EnumC0165a.CANCEL) {
            return;
        } else {
            i = -2;
        }
        Button button = alertDialog.getButton(i);
        if (button != null) {
            button.setText(str);
            button.setAllCaps(true);
        }
    }

    public void a(b bVar) {
        Context context = this.b;
        if (context == null || ((Activity) context).isFinishing()) {
            if (bVar != null) {
                bVar.a();
                return;
            }
            return;
        }
        if (b()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show dlg error, mContext = ");
            sb.append(this.b);
            sb.append(", mContext.isFinishing is ");
            Context context2 = this.b;
            sb.append(context2 == null ? "mContext == null" : Boolean.valueOf(((Activity) context2).isFinishing()));
            com.huawei.updatesdk.a.a.b.a.a.a.d("BaseAlertDialog", StringBuilderCache.release(sb));
            return;
        }
        try {
            AlertDialog alertDialogCreate = this.f.create();
            this.e = alertDialogCreate;
            alertDialogCreate.setCanceledOnTouchOutside(false);
            this.e.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.huawei.updatesdk.service.f.a.1
                @Override // android.content.DialogInterface.OnShowListener
                public void onShow(DialogInterface dialogInterface) {
                    AlertDialog alertDialog = (AlertDialog) dialogInterface;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(alertDialog.getButton(-1), new View.OnClickListener() { // from class: com.huawei.updatesdk.service.f.a.1.1
                        public void com_huawei_updatesdk_service_f_a$1$1__onClick$___twin___(View view) {
                            if (a.this.a != null) {
                                a.this.a.a();
                            }
                        }

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            com_huawei_updatesdk_service_f_a$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                        }

                        public static void com_huawei_updatesdk_service_f_a$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC01641 viewOnClickListenerC01641, View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                com_huawei_updatesdk_service_f_a$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC01641, view);
                            } else {
                                OperateMonitor.onClick(view, viewOnClickListenerC01641.getClass().getName());
                                com_huawei_updatesdk_service_f_a$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC01641, view);
                            }
                        }

                        public static void com_huawei_updatesdk_service_f_a$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC01641 viewOnClickListenerC01641, View view) {
                            String simpleName;
                            viewOnClickListenerC01641.com_huawei_updatesdk_service_f_a$1$1__onClick$___twin___(view);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(",2,");
                                    sb2.append(viewOnClickListenerC01641.toString());
                                    sb2.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb2.append(simpleName);
                                    sb2.append(',');
                                    sb2.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb2));
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                    Button button = alertDialog.getButton(-2);
                    if (button != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new View.OnClickListener() { // from class: com.huawei.updatesdk.service.f.a.1.2
                            public void com_huawei_updatesdk_service_f_a$1$2__onClick$___twin___(View view) {
                                if (a.this.a != null) {
                                    a.this.a.b();
                                }
                            }

                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                ViewEventTracker.onViewClick(view);
                                com_huawei_updatesdk_service_f_a$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                            }

                            public static void com_huawei_updatesdk_service_f_a$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    com_huawei_updatesdk_service_f_a$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                                } else {
                                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                                    com_huawei_updatesdk_service_f_a$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                                }
                            }

                            public static void com_huawei_updatesdk_service_f_a$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                                String simpleName;
                                anonymousClass2.com_huawei_updatesdk_service_f_a$1$2__onClick$___twin___(view);
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(System.currentTimeMillis());
                                        sb2.append(",2,");
                                        sb2.append(anonymousClass2.toString());
                                        sb2.append(',');
                                        if (view == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view.getClass().getSimpleName();
                                        }
                                        sb2.append(simpleName);
                                        sb2.append(',');
                                        sb2.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb2));
                                    }
                                } catch (Exception unused) {
                                }
                            }
                        });
                    }
                    if (a.this.g != null) {
                        a.this.g.onShow(dialogInterface);
                    }
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this.e, new DialogInterface.OnDismissListener() { // from class: com.huawei.updatesdk.service.f.a.2
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    if (a.this.h != null) {
                        a.this.h.onDismiss(dialogInterface);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.e);
            this.e.getButton(-1).requestFocus();
        } catch (Exception e) {
            if (bVar != null) {
                bVar.a();
            }
            com.huawei.updatesdk.a.a.b.a.a.a.a("BaseAlertDialog", "show dlg error, e: ", e);
        }
    }

    public void a(com.huawei.updatesdk.service.f.b bVar) {
        this.a = bVar;
    }

    public void a(boolean z) {
        AlertDialog alertDialog = this.e;
        if (alertDialog != null) {
            alertDialog.setCancelable(z);
        }
    }

    public boolean b() {
        AlertDialog alertDialog = this.e;
        return alertDialog != null && alertDialog.isShowing();
    }

    public void c() {
        try {
            AlertDialog alertDialog = this.e;
            if (alertDialog != null) {
                alertDialog.dismiss();
                this.e = null;
            }
        } catch (IllegalArgumentException unused) {
            com.huawei.updatesdk.a.a.b.a.a.a.a("BaseAlertDialog", "dialog dismiss IllegalArgumentException");
        }
    }
}
