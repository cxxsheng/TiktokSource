package com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel;

import X.AbstractC1718440ui7;
import X.C1273204rn;
import X.C1451405fR;
import X.C14K2;
import X.C1711420uWn;
import X.C19273510Lq;
import X.C1D8O;
import X.C1DE0;
import X.C2256591DDy;
import X.C962700b3B;
import Y.ACListenerS33S0300000_34;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.service.experiment.ImStrangerDetailOptSetting;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS161S1200000_34;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMFeedLiveChannel extends AbstractC1718440ui7 {
    public static final /* synthetic */ int LJIIL = 0;
    public final XrMobParams LJIIJ;
    public final int LJIIJJI;

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJ() {
        return R.drawable.im_ic_feed_share_live;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJFF() {
        return R.string.__res_0x7f113fa7;
    }

    @Override // X.AbstractC1718440ui7
    public final int LJIIJ() {
        return R.drawable.im_ic_feed_share_live;
    }

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return this.LJIIJJI;
    }

    /* loaded from: classes23.dex */
    public static abstract class InnerAdaptDialog extends BaseBottomShareDialog implements C1D8O {
        public void executePadAdaptOperation() {
        }

        @Override // X.C1D8O
        public float getPadAdaptContentPaddingTop() {
            return 6.0f;
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            super.onStateChanged(lifecycleOwner, event);
        }

        public C2256591DDy getPadAdaptDialogConfig() {
            return C1273204rn.LIZ();
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
        public void onHostPause() {
            if (!PadCustomViewServiceImpl.LIZIZ().LJI()) {
                super.onHostPause();
            }
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
        public void onHostResume() {
            if (!PadCustomViewServiceImpl.LIZIZ().LJI()) {
                super.onHostResume();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerAdaptDialog(Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMFeedLiveChannel(XrMobParams xrMobParams, InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = xrMobParams;
        this.LJIIJJI = 11;
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        IMUser singleChatFromUser;
        Intrinsics.checkNotNullParameter(context, "context");
        C1711420uWn.LIZ(this.LIZ.LIZ, null);
        SessionInfo sessionInfo = this.LIZ.LIZ;
        if (C962700b3B.LIZJ && sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null && singleChatFromUser.getFollowStatus() != 2) {
            UIUtils.displayToast(context, ImStrangerDetailOptSetting.LIZ());
            return false;
        }
        LJIILL(context, fragment, new ALambdaS573S0200000_48(this, context, 30));
        return true;
    }

    /* loaded from: classes36.dex */
    public static final class Companion {
        public static void LIZIZ(Context context, IMUser imUser, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(imUser, "imUser");
            IMFeedLiveChannel iMFeedLiveChannel = new IMFeedLiveChannel(new XrMobParams("", "", null, null), new InputPanelParams(new SessionInfo()));
            iMFeedLiveChannel.LJ = "share_feed";
            iMFeedLiveChannel.LJIILL(context, null, new ALambdaS161S1200000_34(context, imUser, str, 6));
        }

        public static void LIZ(Context context, IMUser iMUser, String str) {
            String uid;
            Intrinsics.checkNotNullParameter(context, "context");
            IManageRoomService iManageRoomServiceLJIIJJI = FeedLiveShareServiceImpl.LJIIL().LJIIJJI();
            C14K2 c14k2 = new C14K2();
            c14k2.LJJIIZ = "personal";
            String str2 = "";
            if (iMUser == null || (uid = iMUser.getUid()) == null) {
                uid = "";
            }
            c14k2.LJIILL = uid;
            if (iMUser != null) {
                iMUser.getSecUid();
                String displayName = iMUser.getDisplayName();
                if (displayName != null) {
                    str2 = displayName;
                }
            }
            c14k2.LJIILLIIL = str2;
            if (iMUser != null) {
                iMUser.getFollowStatus();
            }
            c14k2.LIZ = true;
            C19273510Lq c19273510Lq = new C19273510Lq();
            c19273510Lq.LIZ = "message";
            c19273510Lq.LJI = "message";
            c19273510Lq.LJII = "live_cover";
            c19273510Lq.LIZIZ = str;
            c14k2.LIZIZ = c19273510Lq;
            iManageRoomServiceLJIIJJI.LIZJ(context, c14k2);
        }
    }

    public final void LJIILL(final Context context, LifecycleOwner lifecycleOwner, final Function0<Unit> function0) {
        if (!Intrinsics.areEqual(this.LJ, "action_bar") && !Intrinsics.areEqual(this.LJ, "share_feed")) {
            function0.invoke();
            return;
        }
        InnerAdaptDialog innerAdaptDialog = new InnerAdaptDialog(context) { // from class: com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel$confirmDialog$bottomSheetDialog$1
            @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
            public int getContentResId() {
                return R.layout.__res_0x7f0d1a85;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel.InnerAdaptDialog, com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner2, event);
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel.InnerAdaptDialog, X.InterfaceC2256481DDn
            public void executePadAdaptOperation() {
                View viewFindViewById = findViewById(R.id.b5b);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                View viewFindViewById2 = findViewById(R.id.space);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(8);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel.InnerAdaptDialog, X.InterfaceC2256481DDn
            public C2256591DDy getPadAdaptDialogConfig() {
                return new C2256591DDy(0, false, new C1DE0(0.0f, 0.0f, 0.0f, 10.0f), null, false, false, false, false, false, false, 4091);
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
            public void initView() {
                TextView textView = (TextView) findViewById(R.id.ij__res_0x7f0a3b25);
                if (textView != null) {
                    textView.setText(R.string.__res_0x7f113fa7);
                }
                View viewFindViewById = findViewById(R.id.o5w);
                if (viewFindViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS33S0300000_34(function0, this, this, 10));
                }
                View viewFindViewById2 = findViewById(R.id.b5b);
                if (viewFindViewById2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 2657));
                }
            }

            {
                int iLJIIIIZZ = PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f1208c9, true);
            }
        };
        C1451405fR.LIZ(innerAdaptDialog, 6, lifecycleOwner);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(innerAdaptDialog);
    }
}
