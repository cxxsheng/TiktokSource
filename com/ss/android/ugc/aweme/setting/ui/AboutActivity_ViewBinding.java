package com.ss.android.ugc.aweme.setting.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes38.dex */
public class AboutActivity_ViewBinding implements Unbinder {
    public AboutActivity LIZ;
    public View LIZIZ;
    public View LIZJ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        AboutActivity aboutActivity = this.LIZ;
        if (aboutActivity != null) {
            this.LIZ = null;
            aboutActivity.a = null;
            aboutActivity.b = null;
            aboutActivity.c = null;
            aboutActivity.d = null;
            aboutActivity.e = null;
            aboutActivity.f = null;
            aboutActivity.g = null;
            aboutActivity.h = null;
            aboutActivity.i = null;
            aboutActivity.j = null;
            aboutActivity.n = null;
            aboutActivity.o = null;
            aboutActivity.l = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, null);
            this.LIZJ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public AboutActivity_ViewBinding(final AboutActivity aboutActivity, View view) {
        this.LIZ = aboutActivity;
        aboutActivity.a = (TextView) Utils.findRequiredViewAsType(view, R.id._3_f_res_0x7f0ac493, "field 'mVersionView'", TextView.class);
        aboutActivity.b = (CommonItemView) Utils.findRequiredViewAsType(view, R.id._4vr_res_0x7f0ac816, "field 'mVisitWebsite'", CommonItemView.class);
        aboutActivity.c = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.e8j, "field 'mCopyEmail'", CommonItemView.class);
        aboutActivity.d = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.e8l, "field 'mCopyInformEmail'", CommonItemView.class);
        aboutActivity.e = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.ai5, "field 'mAlgorithmReportEmail'", CommonItemView.class);
        aboutActivity.f = (CommonItemView) Utils.findRequiredViewAsType(view, R.id._4vq_res_0x7f0ac815, "field 'mReportPhone'", CommonItemView.class);
        aboutActivity.g = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.z_f, "field 'mTeenagerHotline'", CommonItemView.class);
        aboutActivity.h = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.hky, "field 'mElderHotline'", CommonItemView.class);
        aboutActivity.i = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.fkl, "field 'mCustomerService'", CommonItemView.class);
        aboutActivity.j = Utils.findRequiredView(view, R.id.status_bar, "field 'statusBar'");
        aboutActivity.n = (ImageView) Utils.findRequiredViewAsType(view, R.id.a1d, "field 'mAppIcon'", ImageView.class);
        aboutActivity.o = (DmtTextView) Utils.findRequiredViewAsType(view, R.id.a1k, "field 'mAppIcon'", DmtTextView.class);
        aboutActivity.k = (NestedScrollView) Utils.findRequiredViewAsType(view, R.id.sr_, "field 'mScrollView'", NestedScrollView.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.ueq, "field 'mPreChannel' and method 'clickPre'");
        aboutActivity.l = (TextView) Utils.castView(viewFindRequiredView, R.id.ueq, "field 'mPreChannel'", TextView.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.15vI
            /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // butterknife.internal.DebouncingOnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void doClick(android.view.View r13) {
                /*
                    r12 = this;
                    com.ss.android.ugc.aweme.setting.ui.AboutActivity r4 = r1
                    long[] r1 = r4.q
                    int r0 = r1.length
                    r3 = 1
                    int r0 = r0 - r3
                    r6 = 0
                    java.lang.System.arraycopy(r1, r3, r1, r6, r0)
                    long[] r5 = r4.q
                    int r2 = r5.length
                    int r2 = r2 - r3
                    long r0 = android.os.SystemClock.uptimeMillis()
                    r5[r2] = r0
                    long r9 = android.os.SystemClock.uptimeMillis()
                    long[] r0 = r4.q
                    r0 = r0[r6]
                    long r9 = r9 - r0
                    r7 = 1000(0x3e8, double:4.94E-321)
                    int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
                    if (r0 > 0) goto Lca
                    X.01Z8 r0 = X.C01Z8.LIZIZ
                    com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy r0 = r0.LIZ
                    java.lang.Integer r0 = r0.getFirstInstallTime()
                    int r0 = r0.intValue()
                    long r1 = (long) r0
                    long r1 = r1 * r7
                    r10 = 0
                    int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
                    java.lang.String r9 = "c.s.a.u.aw.set.ui.abo2"
                    java.lang.String r8 = "1"
                    java.lang.String r7 = "java/lang/Exception"
                    if (r0 > 0) goto L5f
                    com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                    android.content.Context r0 = r0.getApplicationContext()
                    android.content.pm.PackageManager r1 = r0.getPackageManager()     // Catch: java.lang.Exception -> L55
                    java.lang.String r0 = r0.getPackageName()     // Catch: java.lang.Exception -> L55
                    android.content.pm.PackageInfo r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r1, r0, r6)     // Catch: java.lang.Exception -> L55
                    long r1 = com.ss.android.ugc.aweme.setting.ui.AboutActivity.X3(r0)     // Catch: java.lang.Exception -> L55
                    goto L5f
                L55:
                    r1 = move-exception
                    java.lang.String r0 = "gfirins2timil"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r9, r0, r7, r8)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
                    goto L81
                L5f:
                    int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
                    if (r0 <= 0) goto L81
                    java.text.SimpleDateFormat r10 = new java.text.SimpleDateFormat     // Catch: java.lang.Exception -> L78
                    java.lang.String r5 = "yyyy/MM/dd HH:mm"
                    java.util.Locale r0 = java.util.Locale.getDefault()     // Catch: java.lang.Exception -> L78
                    r10.<init>(r5, r0)     // Catch: java.lang.Exception -> L78
                    java.util.Date r0 = new java.util.Date     // Catch: java.lang.Exception -> L78
                    r0.<init>(r1)     // Catch: java.lang.Exception -> L78
                    java.lang.String r1 = r10.format(r0)     // Catch: java.lang.Exception -> L78
                    goto L83
                L78:
                    r1 = move-exception
                    java.lang.String r0 = "clpre1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r9, r0, r7, r8)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
                L81:
                    java.lang.String r1 = ""
                L83:
                    r0 = 5
                    java.lang.Object[] r5 = new java.lang.Object[r0]
                    java.lang.String r0 = com.ss.android.common.applog.AppLog.getServerDeviceId()
                    r5[r6] = r0
                    com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                    java.lang.String r0 = r0.getCurUserId()
                    r5[r3] = r0
                    r0 = 2
                    r5[r0] = r1
                    com.bytedance.ies.ugc.appcontext.AppContextManager r3 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                    java.lang.String r1 = r3.getChannel()
                    r0 = 3
                    r5[r0] = r1
                    X.0IJF r2 = X.C0IJF.LJIIL()
                    android.content.Context r1 = r3.getApplicationContext()
                    java.lang.String r0 = "pre_install_channel"
                    java.lang.String r1 = r2.LJFF(r1, r0)
                    r0 = 4
                    r5[r0] = r1
                    java.lang.String r0 = "did: %s\nuid: %s\nact_time: %s\nchannel: %s\npre_install_channel: %s\n"
                    java.lang.String r2 = java.lang.String.format(r0, r5)
                    android.widget.TextView r1 = r4.l
                    r0 = 1120403456(0x42c80000, float:100.0)
                    float r0 = X.C1300104w8.LIZ(r4, r0)
                    int r0 = (int) r0
                    r1.setMinHeight(r0)
                    android.widget.TextView r0 = r4.l
                    r0.setText(r2)
                Lca:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20716915vI.doClick(android.view.View):void");
            }
        });
        View viewFindRequiredView2 = Utils.findRequiredView(view, R.id.back_btn, "method 'exit'");
        this.LIZJ = viewFindRequiredView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView2, new DebouncingOnClickListener() { // from class: X.16bq
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                aboutActivity.exit(view2);
            }
        });
    }
}
