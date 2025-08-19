package com.minigame.merge.miniapp.monitor;

import X.C0J0T;
import X.C1802650wtw;
import X.C484670Iso;
import X.C493380JGj;
import X.C496360JRv;
import Y.ADListenerS702S0100000_11;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.minigame.merge.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes4.dex */
public class MiniAppPerformanceDialog extends ContextService<C484670Iso> {
    public long a;
    public long b;
    public TextView c;
    public TextView d;
    public Dialog e;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public void saveLaunchTime(long j) {
    }

    public void dismissDialog() {
        Dialog dialog = this.e;
        if (dialog != null && dialog.isShowing()) {
            this.e.dismiss();
        }
        ((SwitchManager) getAppContext().getService(SwitchManager.class)).setPerformanceSwitchOn(false);
    }

    public void saveReRenderTime(long j) {
        this.b = j;
    }

    public void saveRenderTime(long j) {
        this.a = j;
    }

    public MiniAppPerformanceDialog(C484670Iso c484670Iso) {
        super(c484670Iso);
        this.a = -1L;
        this.b = -1L;
    }

    public static void LIZ(TextView textView) {
        textView.setTextSize(14.0f);
        textView.setGravity(19);
        textView.setTextColor(ResUtils.getColor(R.color.__res_0x7f061348));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updatePerformanceInfo(android.content.Context r10, com.bytedance.bdp.appbase.base.entity.PerformanceEntity r11) {
        /*
            r9 = this;
            if (r11 != 0) goto L3
            return
        L3:
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUG
            r6 = 2
            if (r0 == 0) goto L17
            java.lang.Object[] r2 = new java.lang.Object[r6]
            r1 = 0
            java.lang.String r0 = "performance"
            r2[r1] = r0
            r0 = 1
            r2[r0] = r11
            java.lang.String r0 = "MiniAppPerformanceDialog"
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r0, r2)
        L17:
            android.widget.TextView r0 = r9.c
            java.lang.String r2 = " --"
            if (r0 == 0) goto L49
            java.lang.StringBuffer r5 = new java.lang.StringBuffer
            r0 = 2131843661(0x7f115a4d, float:1.9320693E38)
            java.lang.String r0 = r10.getString(r0)
            r5.<init>(r0)
            com.bytedance.bdp.appbase.base.entity.PerformanceEntity$CpuInfo r0 = r11.cpuInfo
            if (r0 == 0) goto L89
            double r0 = r0.cpuRate
            r7 = 0
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 <= 0) goto L89
            r3 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r0 = r0 * r3
            double r0 = com.tt.miniapp.monitor.performance.PerfDataPacker.keepTwoSignificantDigits(r0)
            r5.append(r0)
            java.lang.String r0 = " %"
            r5.append(r0)
        L44:
            android.widget.TextView r0 = r9.c
            r0.setText(r5)
        L49:
            android.widget.TextView r0 = r9.d
            if (r0 == 0) goto L84
            java.lang.StringBuffer r4 = new java.lang.StringBuffer
            r0 = 2131843670(0x7f115a56, float:1.9320711E38)
            java.lang.String r0 = r10.getString(r0)
            r4.<init>(r0)
            com.bytedance.bdp.appbase.base.entity.PerformanceEntity$MemoryInfo r0 = r11.memoryInfo
            if (r0 == 0) goto L85
            java.math.BigDecimal r5 = new java.math.BigDecimal
            com.bytedance.bdp.appbase.base.entity.PerformanceEntity$MemoryInfo r0 = r11.memoryInfo
            long r2 = r0.javaHeapUsedSize
            float r1 = (float) r2
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 * r0
            r0 = 1149239296(0x44800000, float:1024.0)
            float r1 = r1 / r0
            double r0 = (double) r1
            r5.<init>(r0)
            r0 = 4
            java.math.BigDecimal r0 = r5.setScale(r6, r0)
            float r0 = r0.floatValue()
            r4.append(r0)
            java.lang.String r0 = " MB"
            r4.append(r0)
        L7f:
            android.widget.TextView r0 = r9.d
            r0.setText(r4)
        L84:
            return
        L85:
            r4.append(r2)
            goto L7f
        L89:
            r5.append(r2)
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.monitor.MiniAppPerformanceDialog.updatePerformanceInfo(android.content.Context, com.bytedance.bdp.appbase.base.entity.PerformanceEntity):void");
    }

    public void showPerformanceDialog(Context context, C0J0T c0j0t) {
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d25aa, null);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nn9);
        linearLayout.setShowDividers(0);
        this.e = new Dialog(context, R.style.mgl_i_transparent_window);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) C496360JRv.LIZIZ(38.0f));
        layoutParams.leftMargin = (int) C496360JRv.LIZIZ(14.0f);
        TextView textView = new TextView(context);
        LIZ(textView);
        textView.setTextSize(16.0f);
        textView.setText(context.getText(R.string.__res_0x7f115a55));
        linearLayout.addView(textView, layoutParams);
        View view = new View(context);
        view.setBackgroundColor(ResUtils.getColor(R.color.__res_0x7f061310));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, (int) C496360JRv.LIZIZ(0.5f)));
        linearLayout.addView(view);
        PerformanceService performanceService = (PerformanceService) getAppContext().getService(PerformanceService.class);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        LIZ(textView2);
        linearLayout.addView(this.c, layoutParams);
        TextView textView3 = new TextView(context);
        this.d = textView3;
        LIZ(textView3);
        linearLayout.addView(this.d, layoutParams);
        TextView textView4 = new TextView(context);
        StringBuffer stringBuffer = new StringBuffer(context.getString(R.string.__res_0x7f115a50));
        stringBuffer.append(performanceService.getLastFps());
        stringBuffer.append(" fps");
        LIZ(textView4);
        textView4.setText(stringBuffer);
        linearLayout.addView(textView4, layoutParams);
        performanceService.addPerformanceMonitorListener(new C493380JGj(this, context));
        TextView textView5 = new TextView(context);
        StringBuffer stringBuffer2 = new StringBuffer(context.getString(R.string.__res_0x7f115a52));
        long j = this.a;
        if (j >= 0) {
            stringBuffer2.append(j);
            stringBuffer2.append(" ms");
        } else {
            stringBuffer2.append(" --");
        }
        LIZ(textView5);
        textView5.setText(stringBuffer2);
        linearLayout.addView(textView5, layoutParams);
        TextView textView6 = new TextView(context);
        StringBuffer stringBuffer3 = new StringBuffer(context.getString(R.string.__res_0x7f115a51));
        long j2 = this.b;
        if (j2 >= 0) {
            stringBuffer3.append(j2);
            stringBuffer3.append(" ms");
        } else {
            stringBuffer3.append(" --");
        }
        LIZ(textView6);
        textView6.setText(stringBuffer3);
        linearLayout.addView(textView6, layoutParams);
        TextView textView7 = new TextView(context);
        String appId = getAppContext().e.getAppId();
        StringBuffer stringBuffer4 = new StringBuffer(context.getString(R.string.__res_0x7f115a54));
        stringBuffer4.append(C1802650wtw.LIZIZ(appId).LIZJ());
        stringBuffer4.append(" B");
        LIZ(textView7);
        textView7.setText(stringBuffer4);
        linearLayout.addView(textView7, layoutParams);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this.e, new ADListenerS702S0100000_11(c0j0t, 2));
        this.e.setContentView(viewInflate);
        Window window = this.e.getWindow();
        if (window != null) {
            if (TextUtils.equals(DevicesUtil.getBrand().toLowerCase(), "huawei") && getAppContext().e.isGame()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 2822);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.flags = 8;
            window.setAttributes(attributes);
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setWindowAnimations(R.style.mgl_i_anim_dialog_bottom);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 2304);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.e);
        ((SwitchManager) getAppContext().getService(SwitchManager.class)).setPerformanceSwitchOn(true);
    }
}
