package com.ss.android.ugc.aweme.feed.multi_device_resume.ui;

import X.AbstractC1679530thM;
import X.C05DQ;
import X.C1006870cCQ;
import X.C112J;
import X.C1679940ti1;
import X.C2227308hI;
import X.C856600XcF;
import Y.ACListenerS42S0100000_4;
import Y.ADListenerS428S0200000_19;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.constant.MDRClientType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MultiDeviceResumeNoticePopupTask extends AbstractC1679530thM {

    public static final class MDRNoticeDialog extends AbstractDialog {
        public final Aweme aweme;
        public final String enterFrom;
        public final int fromDeviceType;
        public final View.OnClickListener onCancelListener;
        public final View.OnClickListener onResumeListener;
        public final String title;

        @Override // com.bytedance.dux.dialog.base.AbstractDialog
        public int getLayout() {
            return R.layout.__res_0x7f0d0955;
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(C1006870cCQ.LIZIZ(this.aweme).LIZ));
            lightenImageRequestBuilderLoad.into((ISmartImageView) findViewById(R.id.m_z_res_0x7f0a58ff));
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.display();
            TextView textView = (TextView) findViewById(R.id.cko);
            textView.setText("继续播放");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS42S0100000_4(this, 266));
            ((TextView) findViewById(R.id._2ok_res_0x7f0aba58)).setText(this.title);
            TextView textView2 = (TextView) findViewById(R.id._2oj_res_0x7f0aba57);
            textView2.setText("可在“播放设置”进行关闭，前往设置");
            Intrinsics.checkNotNull(textView2);
            C05DQ.LIZ(textView2, "前往设置", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"), new ALambdaS477S0200000_4(this, textView2, 26), null, 18);
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            setCloseIconEnabled(true, new ACListenerS42S0100000_4(this, 267));
            AbstractDialog.applyCloseIconStyle$default(this, AbstractDialog.CloseIconStyle.DARK, null, null, 6, null);
            ThreadUtils.LIZJ(MultiDeviceResumeExperiment.LIZJ().LJFF(), new Runnable() { // from class: X.0uCs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.dismiss();
                }
            });
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MDRNoticeDialog(Context context, String title, Aweme aweme, String enterFrom, int i, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
            super(context, false, false);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            this.title = title;
            this.aweme = aweme;
            this.enterFrom = enterFrom;
            this.fromDeviceType = i;
            this.onResumeListener = onClickListener;
            this.onCancelListener = onClickListener2;
        }
    }

    @Override // X.AbstractC1679530thM, X.InterfaceC19820312Zy
    public final void showPopView(C112J context, final C856600XcF wrapper) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        super.showPopView(context, wrapper);
        String str = (String) PopViewManager.LIZLLL(MiPushMessage.KEY_TITLE);
        String str2 = "";
        if (str == null) {
            str = "";
        }
        Integer num = (Integer) PopViewManager.LIZLLL("from_device_type");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        String str3 = (String) PopViewManager.LIZLLL("enter_from");
        if (str3 != null) {
            str2 = str3;
        }
        Aweme aweme = (Aweme) PopViewManager.LIZLLL("aweme");
        View.OnClickListener onClickListener = (View.OnClickListener) PopViewManager.LIZLLL("on_resume");
        View.OnClickListener onClickListener2 = (View.OnClickListener) PopViewManager.LIZLLL("on_cancel");
        Function0 function0 = (Function0) PopViewManager.LIZLLL("on_dismiss");
        Function1 function1 = (Function1) PopViewManager.LIZLLL("ref_callback");
        final MDRNoticeDialog mDRNoticeDialog = new MDRNoticeDialog(context.LIZ, str, aweme, str2, iIntValue, onClickListener, onClickListener2);
        mDRNoticeDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0thO
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                wrapper.LJ();
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(mDRNoticeDialog, new ADListenerS428S0200000_19(wrapper, function0, 3));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(mDRNoticeDialog);
        if (function1 != null) {
            function1.invoke(new Object(mDRNoticeDialog) { // from class: X.0thP
            });
        }
        MDRClientType.Companion.getClass();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_popup_show", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", str2), TuplesKt.to("continued_broadcast_from", C1679940ti1.LIZ(iIntValue))), "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "reportPopupShow", "(Ljava/lang/String;I)V", "0");
    }
}
