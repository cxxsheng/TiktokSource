package com.ss.android.ugc.incentive_publish.shortvideo.videoredpack;

import X.C0WJ2;
import X.C1145640foF;
import X.C1147140fqf;
import X.C1147400fr5;
import X.C1147410fr6;
import X.C1147430fr8;
import X.C1147470frC;
import X.C2044207sr;
import X.C817760Vvn;
import X.InterfaceC1147480frD;
import Y.ACListenerS50S0100000_13;
import android.R;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.goldbooster.taskpage.IPolarisAdapterDepend;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class VideoRedPacketShareDialog extends DialogFragment {
    public static final C1145640foF Companion = new C1145640foF();
    public LinearLayout mBtnShareToQQ;
    public LinearLayout mBtnShareToWechat;
    public C1147410fr6 mCommandRequest;
    public String mItemId;
    public ImageView mIvClose;
    public Integer mRedPacketNum;
    public C1147400fr5 mShareVideoEventData;
    public DmtTextView mTvMainTitle;
    public final IGoldBoosterDialog mIGoldBoosterDialog = GoldBoosterDialogDowngradeImpl.LIZ();
    public C0WJ2 mDialogInfo = new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.VIDEO_RED_PACK_SHARE.getValue(), -1);

    public final void closeDialog() {
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.post(new C2044207sr(true));
    }

    private final void onEventVideoRedPacketShareShow() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("redpacket_video_share_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketEvent", "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketEvent", "onEventVideoRedPacketShareShow", "()V", "0");
    }

    public final void onClickShareToQQ() {
        Context context = getContext();
        if (context != null) {
            C1147140fqf c1147140fqf = new C1147140fqf();
            c1147140fqf.LJ = "qq";
            c1147140fqf.LIZIZ();
            onEventShareVideo("qq");
            getShareCommand(context, "qq");
        }
    }

    public final void onClickShareToWechat() {
        Context context = getContext();
        if (context != null) {
            C1147140fqf c1147140fqf = new C1147140fqf();
            c1147140fqf.LJ = "weixin";
            c1147140fqf.LIZIZ();
            onEventShareVideo("weixin");
            getShareCommand(context, "weixin");
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 17;
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
    }

    public final void markLocalCommand(String command) {
        Keva keva = C1147470frC.LIZ;
        Intrinsics.checkNotNullParameter(command, "command");
        C1147470frC.LIZ.storeString("command_key", command);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.Theme.Translucent.NoTitleBar);
    }

    public final void hideLoadingDialog(Dialog dialog) {
        if (dialog != null) {
            try {
                dialog.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.inc5.sho.vid32.vid71", "hiloadi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    private final void onEventShareVideo(String str) {
        String str2;
        String str3;
        HashMap map = new HashMap();
        C1147400fr5 c1147400fr5 = this.mShareVideoEventData;
        Aweme aweme = null;
        if (c1147400fr5 != null) {
            str2 = c1147400fr5.LIZ;
        } else {
            str2 = null;
        }
        map.put("enter_from", str2);
        map.put("platform", str);
        C1147400fr5 c1147400fr52 = this.mShareVideoEventData;
        if (c1147400fr52 != null) {
            str3 = c1147400fr52.LIZIZ;
        } else {
            str3 = null;
        }
        map.put("log_pb", str3);
        IPolarisAdapterDepend iPolarisAdapterDepend = (IPolarisAdapterDepend) ServiceManager.get().getService(IPolarisAdapterDepend.class);
        if (iPolarisAdapterDepend != null) {
            C1147400fr5 c1147400fr53 = this.mShareVideoEventData;
            if (c1147400fr53 != null) {
                aweme = c1147400fr53.LIZJ;
            }
            iPolarisAdapterDepend.onEventShareVideo(map, aweme);
        }
    }

    public final void goToShareAPP(String str) {
        C1147430fr8.LIZIZ.getClass();
        InterfaceC1147480frD interfaceC1147480frD = (InterfaceC1147480frD) ((HashMap) C1147430fr8.LIZ).get(str);
        if (interfaceC1147480frD == null) {
            DmtToast.makeNeutralToast(getContext(), "应用未安装").show();
        } else if (ToolUtils.isInstalledApp(getContext(), interfaceC1147480frD.getPackageName())) {
            ToolUtils.openInstalledApp(getContext(), interfaceC1147480frD.getPackageName());
        } else {
            DmtToast.makeNeutralToast(getContext(), interfaceC1147480frD.LIZ(getContext())).show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void getShareCommand(android.content.Context r8, java.lang.String r9) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.views.DmtLoadingDialog r3 = new com.ss.android.ugc.aweme.views.DmtLoadingDialog
            r3.<init>(r8)
            android.app.Dialog r0 = r7.getDialog()     // Catch: java.lang.Exception -> Lf
            if (r0 == 0) goto L1e
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(r0)     // Catch: java.lang.Exception -> Lf
            goto L1e
        Lf:
            r5 = move-exception
            java.lang.String r4 = "c.s.a.u.inc5.sho.vid32.vid71"
            java.lang.String r2 = "gshcom5"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)
        L1e:
            X.0fr7 r4 = new X.0fr7
            r4.<init>(r8)
            X.0fr6 r0 = r7.mCommandRequest
            r6 = 0
            if (r0 == 0) goto L9b
            java.lang.String r5 = r0.LIZ
            java.lang.Integer r0 = r0.LIZIZ
            if (r0 == 0) goto L9c
            int r2 = r0.intValue()
        L32:
            X.0fr6 r0 = r7.mCommandRequest
            if (r0 == 0) goto L99
            java.lang.String r1 = r0.LIZJ
            java.lang.String r6 = r0.LIZLLL
        L3a:
            boolean r0 = com.bytedance.common.utility.NetworkUtils.isNetworkAvailable(r8)
            if (r0 != 0) goto L77
            X.0sOw r4 = X.C1629670sOw.a
        L42:
            kotlin.jvm.internal.ALambdaS107S1200000_25 r2 = new kotlin.jvm.internal.ALambdaS107S1200000_25
            r0 = 12
            r2.<init>(r7, r8, r9, r0)
            Y.AConsumerS112S0100000_25 r1 = new Y.AConsumerS112S0100000_25
            r0 = 143(0x8f, float:2.0E-43)
            r1.<init>(r2, r0)
            io.reactivex.Maybe r4 = r4.doOnSuccess(r1)
            kotlin.jvm.internal.ALambdaS888S0100000_4 r2 = new kotlin.jvm.internal.ALambdaS888S0100000_4
            r0 = 800(0x320, float:1.121E-42)
            r2.<init>(r8, r0)
            Y.AConsumerS112S0100000_25 r1 = new Y.AConsumerS112S0100000_25
            r0 = 143(0x8f, float:2.0E-43)
            r1.<init>(r2, r0)
            io.reactivex.Maybe r1 = r4.doOnError(r1)
            X.0fr9 r0 = new X.0fr9
            r0.<init>()
            io.reactivex.Maybe r0 = r1.doFinally(r0)
            X.0sOm r0 = r0.LJIIIZ()
            r0.LJIIL()
            return
        L77:
            com.ss.android.ugc.incentive_publish.share.command.ShareGenerateCommandApi r0 = r4.LIZIZ
            io.reactivex.Maybe r1 = r0.getCommand(r5, r2, r1, r6)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Maybe r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Maybe r2 = r1.observeOn(r0)
            Y.AConsumerS112S0100000_25 r1 = new Y.AConsumerS112S0100000_25
            r0 = 176(0xb0, float:2.47E-43)
            r1.<init>(r4, r0)
            io.reactivex.Maybe r4 = r2.doOnError(r1)
            goto L42
        L99:
            r1 = r6
            goto L3a
        L9b:
            r5 = r6
        L9c:
            r2 = 1
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketShareDialog.getShareCommand(android.content.Context, java.lang.String):void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        onEventVideoRedPacketShareShow();
        this.mTvMainTitle = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id._2___res_0x7f0abded);
        this.mBtnShareToWechat = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.cn__res_0x7f0a15ce);
        this.mBtnShareToQQ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.cn__res_0x7f0a15cd);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.iv_close);
        this.mIvClose = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS50S0100000_13(this, 257));
        }
        LinearLayout linearLayout = this.mBtnShareToWechat;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS50S0100000_13(this, 258));
        }
        LinearLayout linearLayout2 = this.mBtnShareToQQ;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS50S0100000_13(this, 259));
        }
        this.mIGoldBoosterDialog.mobShowSuccessEvent(this.mDialogInfo, 0, false);
        DmtTextView dmtTextView = this.mTvMainTitle;
        if (dmtTextView != null) {
            String strLJFF = C817760Vvn.LJFF(com.ss.android.ugc.aweme.R.string.__res_0x7f113776);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            String str = String.format(strLJFF, Arrays.copyOf(new Object[]{this.mRedPacketNum}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            dmtTextView.setText(str);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d148a, viewGroup, false);
    }

    public final void copyContentToClipBoard(Context context, String content, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip((ClipboardManager) systemService, ClipData.newPlainText(content, content));
        if ((!StringsKt__StringsKt.isBlank(content)) && !TextUtils.isEmpty(str)) {
            DmtToast.makePositiveToast(context, str).show();
        }
    }

    public final void setData(Integer num, String str, C1147410fr6 c1147410fr6, C1147400fr5 c1147400fr5) {
        this.mRedPacketNum = num;
        this.mItemId = str;
        this.mCommandRequest = c1147410fr6;
        this.mShareVideoEventData = c1147400fr5;
    }
}
