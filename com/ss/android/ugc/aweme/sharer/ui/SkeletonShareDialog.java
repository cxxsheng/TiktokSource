package com.ss.android.ugc.aweme.sharer.ui;

import X.C1427705bc;
import X.C552050LeC;
import X.C811450Vlc;
import X.C853520XTn;
import X.InterfaceC1093650eSO;
import X.InterfaceC1094210eTI;
import X.InterfaceC1427605bb;
import X.InterfaceC549230LZe;
import Y.ACListenerS61S0100000_24;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.SkeletonShareDialog;
import com.ss.android.ugc.aweme.sharer.ui.bar.ShareActionBar;
import com.ss.android.ugc.aweme.sharer.ui.bar.ShareChannelBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class SkeletonShareDialog extends BottomSheetSharePanel {
    public SharePanelConfig config;
    public final Context ctx;

    public final SharePanelConfig getConfig() {
        return this.config;
    }

    public void superDismiss() {
        super.dismiss();
    }

    private final void showShareLine() {
        findViewById(R.id.x3__res_0x7f0a9d3c).setVisibility(0);
    }

    public final void hideLine() {
        findViewById(R.id.x3__res_0x7f0a9d3c).setVisibility(8);
    }

    private final void setupCancel() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.x4z), new ACListenerS61S0100000_24(this, 137));
    }

    private final void setupTopView() {
        if (this.config.getTopView() != null) {
            ((ViewGroup) findViewById(R.id.x5f)).addView(this.config.getTopView());
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        InterfaceC1093650eSO listener = this.config.getListener();
        if (listener != null) {
            listener.LIZIZ(this.ctx, this.config.getSharePackage());
        }
    }

    private final void adjustActionTitleCenter() {
        ViewGroup.LayoutParams layoutParams = findViewById(R.id.x0__res_0x7f0a9cc4).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.setMargins(0, 0, 0, 0);
        layoutParams2.addRule(9, 0);
        layoutParams2.addRule(14);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.x0__res_0x7f0a9cc4), layoutParams2);
    }

    private final void setupCancelButton() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.c1__res_0x7f0a17f9), new ACListenerS61S0100000_24(this, 138));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.c19), new ACListenerS61S0100000_24(this, 139));
    }

    private final void showShareTitleCenter() {
        ViewGroup.LayoutParams layoutParams = findViewById(R.id.x5b).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.setMargins(0, 0, 0, 0);
        layoutParams2.addRule(9, 0);
        layoutParams2.addRule(14);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.x5b), layoutParams2);
        View viewFindViewById = findViewById(R.id.x5d);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
    }

    private final void setupChannels() {
        List<InterfaceC1094210eTI> channels;
        if (this.config.getHideNotInstalledChannel()) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) this.config.getChannels(), (Function1) new ALambdaS908S0100000_24(this, 646));
        }
        if (!this.config.getBanOutsideChannel() && (channels = this.config.getChannels()) != null && !channels.isEmpty()) {
            ShareChannelBar shareChannelBar = (ShareChannelBar) findViewById(R.id.x4__res_0x7f0a9d67);
            List<InterfaceC1094210eTI> channels2 = this.config.getChannels();
            shareChannelBar.getClass();
            Intrinsics.checkNotNullParameter(channels2, "channels");
            shareChannelBar.a = channels2;
            C1427705bc c1427705bc = shareChannelBar.c;
            c1427705bc.getClass();
            c1427705bc.f = channels2;
            c1427705bc.notifyDataSetChanged();
            ShareChannelBar shareChannelBar2 = (ShareChannelBar) findViewById(R.id.x4__res_0x7f0a9d67);
            InterfaceC1427605bb interfaceC1427605bb = new InterfaceC1427605bb() { // from class: X.0eSM
                @Override // X.InterfaceC1427605bb
                public final void LIZ(InterfaceC1094210eTI channel) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    SkeletonShareDialog skeletonShareDialog = this.a;
                    skeletonShareDialog.ugItemShowReport(skeletonShareDialog.getConfig().getSharePackage(), channel.key());
                }

                @Override // X.InterfaceC1427605bb
                public final void onChannelClicked(InterfaceC1094210eTI channel) {
                    boolean zLJI;
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    if (!this.a.getConfig().getSharePackage().intercept(channel, this.a.ctx)) {
                        zLJI = channel.LJI(this.a.ctx, this.a.getConfig().getSharePackage().selectContent(channel));
                        C1093370eRw.LIZ(this.a.getConfig());
                    } else {
                        zLJI = true;
                    }
                    InterfaceC1093650eSO listener = this.a.getConfig().getListener();
                    if (listener != null) {
                        listener.LIZJ(channel, zLJI, this.a.getConfig().getSharePackage(), this.a.ctx);
                    }
                    if (!channel.s2()) {
                        this.a.dismiss();
                    }
                }
            };
            shareChannelBar2.getClass();
            shareChannelBar2.b = interfaceC1427605bb;
            return;
        }
        findViewById(R.id.x47).setVisibility(8);
        findViewById(R.id.x1a).setVisibility(0);
    }

    private final void setupActions() {
        boolean z;
        List<InterfaceC1094210eTI> channels;
        List<SheetAction> actions = this.config.getActions();
        if (actions != null && !actions.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            View viewFindViewById = findViewById(R.id.x4s);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            findViewById(R.id.x4q).setVisibility(8);
            findViewById(R.id.x3__res_0x7f0a9d3c).setVisibility(8);
            return;
        }
        if (this.config.getBanOutsideChannel() || (channels = this.config.getChannels()) == null || channels.isEmpty()) {
            findViewById(R.id.x0__res_0x7f0a9cc4).setVisibility(0);
        }
        ShareActionBar shareActionBar = (ShareActionBar) findViewById(R.id.x4q);
        List<SheetAction> actions2 = this.config.getActions();
        shareActionBar.getClass();
        Intrinsics.checkNotNullParameter(actions2, "actions");
        shareActionBar.a = actions2;
        C552050LeC c552050LeC = shareActionBar.c;
        c552050LeC.getClass();
        c552050LeC.b = actions2;
        c552050LeC.notifyDataSetChanged();
        ShareActionBar shareActionBar2 = (ShareActionBar) findViewById(R.id.x4q);
        InterfaceC549230LZe interfaceC549230LZe = new InterfaceC549230LZe() { // from class: X.0eSL
            @Override // X.InterfaceC549230LZe
            public final void LIZIZ(SheetAction action) {
                Intrinsics.checkNotNullParameter(action, "action");
                SkeletonShareDialog skeletonShareDialog = this.a;
                skeletonShareDialog.ugItemShowReport(skeletonShareDialog.getConfig().getSharePackage(), action.key());
            }

            @Override // X.InterfaceC549230LZe
            public final void LIZ(SheetAction action) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (!this.a.getConfig().getSharePackage().interceptSheetAction(action, this.a.ctx)) {
                    SkeletonShareDialog skeletonShareDialog = this.a;
                    action.execute(skeletonShareDialog.ctx, skeletonShareDialog.getConfig().getSharePackage());
                }
                InterfaceC1093650eSO listener = this.a.getConfig().getListener();
                if (listener != null) {
                    listener.LIZLLL(action, this.a.getConfig().getSharePackage(), this.a.ctx);
                }
                if (action.enable()) {
                    this.a.dismiss();
                } else {
                    if (!action.dismissForDisableAction()) {
                        return;
                    }
                    this.a.dismiss();
                }
            }
        };
        shareActionBar2.getClass();
        shareActionBar2.b = interfaceC549230LZe;
        final Function0<Boolean> scrollToActionTailIf = this.config.getScrollToActionTailIf();
        if (scrollToActionTailIf == null) {
            return;
        }
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0LeG
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                if (scrollToActionTailIf.invoke().booleanValue()) {
                    View viewFindViewById2 = this.findViewById(R.id.x4q);
                    final SkeletonShareDialog skeletonShareDialog = this;
                    TimonTransmit.android_view_View_postDelayed(viewFindViewById2, new Runnable() { // from class: X.0LeF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ShareActionBar shareActionBar3 = (ShareActionBar) skeletonShareDialog.findViewById(R.id.x4q);
                            if (!shareActionBar3.a.isEmpty()) {
                                shareActionBar3.d.smoothScrollToPosition(shareActionBar3.a.size() - 1);
                            }
                        }
                    }, 300L);
                }
            }
        });
    }

    private final void setupText() {
        ((TextView) findViewById(R.id.x0__res_0x7f0a9cc4)).setText(this.ctx.getResources().getText(R.string.__res_0x7f115e3a));
        ((TextView) findViewById(R.id.x0__res_0x7f0a9cc4)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.ctx, this.config.getShareTitleColorRes()));
        ((DmtTextView) findViewById(R.id.x0__res_0x7f0a9cc4)).setAlpha(this.config.getShareTitleAlpha());
        ((TextView) findViewById(R.id.x5b)).setText(this.ctx.getResources().getText(this.config.getShareTitle()));
        ((TextView) findViewById(R.id.x5b)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.ctx, this.config.getShareTitleColorRes()));
        ((DmtTextView) findViewById(R.id.x5b)).setAlpha(this.config.getShareTitleAlpha());
        ((TextView) findViewById(R.id.x4z)).setText(this.ctx.getResources().getText(this.config.getCancelTitle()));
    }

    public final void setConfig(SharePanelConfig sharePanelConfig) {
        Intrinsics.checkNotNullParameter(sharePanelConfig, "<set-?>");
        this.config = sharePanelConfig;
    }

    public final void addViewOnMiddle(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((ViewGroup) findViewById(R.id.x49)).addView(view);
    }

    public final void addViewOnTop(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((ViewGroup) findViewById(R.id.x5f)).addView(view);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            C853520XTn.LJIILL(window);
        }
        setContentView(R.layout.__res_0x7f0d1f32);
        C811450Vlc.LIZ(this, findViewById(R.id.x4__res_0x7f0a9d66), true, true);
        setupTopView();
        setupChannels();
        setupActions();
        setupText();
        setupCancel();
        setupCancelButton();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042 A[PHI: r6
      0x0042: PHI (r6v2 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:22:0x0040, B:20:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ugItemShowReport(com.ss.android.ugc.aweme.sharer.ui.SharePackage r12, java.lang.String r13) {
        /*
            r11 = this;
            r2 = r11
            if (r12 == 0) goto L11
            android.os.Bundle r1 = r12.getExtras()
            if (r1 == 0) goto L11
            java.lang.String r0 = "schema_type"
            java.lang.String r5 = r1.getString(r0)
            if (r5 != 0) goto L1b
        L11:
            com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig r0 = r2.config
            int r0 = r0.getSchemeType()
            java.lang.String r5 = java.lang.String.valueOf(r0)
        L1b:
            if (r12 == 0) goto L2b
            android.os.Bundle r1 = r12.getExtras()
            if (r1 == 0) goto L2b
            java.lang.String r0 = "panel_name"
            java.lang.String r3 = r1.getString(r0)
            if (r3 != 0) goto L2d
        L2b:
            java.lang.String r3 = "share_3row_panel"
        L2d:
            java.lang.String r7 = ""
            if (r12 == 0) goto L3f
            android.os.Bundle r1 = r12.getExtras()
            if (r1 == 0) goto L3f
            java.lang.String r0 = "enter_from"
            java.lang.String r6 = r1.getString(r0)
            if (r6 != 0) goto L42
        L3f:
            r6 = r7
            if (r12 == 0) goto L49
        L42:
            java.lang.String r0 = r12.getIdentifier()
            if (r0 == 0) goto L49
            r7 = r0
        L49:
            r8 = 0
            r9 = 32
            r4 = r13
            r10 = r8
            ugShareFunctionShow$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sharer.ui.SkeletonShareDialog.ugItemShowReport(com.ss.android.ugc.aweme.sharer.ui.SharePackage, java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkeletonShareDialog(Context ctx, int i, SharePanelConfig config) {
        super(ctx, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(config, "config");
        this.ctx = ctx;
        this.config = config;
    }

    private final void ugShareFunctionShow(String str, String str2, String str3, String str4, String str5, String str6) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str4);
        eventMapBuilderNewBuilder.appendParam("object_id", str5);
        eventMapBuilderNewBuilder.appendParam("function_name", str2);
        eventMapBuilderNewBuilder.appendParam("share_scene", str6);
        eventMapBuilderNewBuilder.appendParam("schema_type", str3);
        eventMapBuilderNewBuilder.appendParam("panel_name", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_share_client_share_function_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharer.ui.SkeletonShareDialog", "com.ss.android.ugc.aweme.sharer.ui.SkeletonShareDialog", "ugShareFunctionShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static /* synthetic */ void ugShareFunctionShow$default(SkeletonShareDialog skeletonShareDialog, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if (obj == null) {
            if ((i & 32) != 0) {
                str6 = null;
            }
            skeletonShareDialog.ugShareFunctionShow(str, str2, str3, str4, str5, str6);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ugShareFunctionShow");
    }
}
