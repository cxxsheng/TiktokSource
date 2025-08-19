package com.ss.android.ugc.aweme.im.sdk.group;

import X.C1246904nY;
import X.C1723450uqC;
import X.C1729700v0H;
import X.C1740710vI2;
import X.C1750380vXd;
import X.C1754050vdY;
import X.C1831510xeU;
import X.C1838710xq6;
import X.C1848030y58;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C1ITA;
import X.C2348771Gq8;
import X.C614380NwX;
import X.InterfaceC1034680cvH;
import X.InterfaceC2348781Gq9;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS48S0200000_36;
import Y.ACListenerS73S0100000_36;
import Y.ADListenerS718S0100000_36;
import Y.ASListenerS2S0000000_6;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bd.im.model.share.MobParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.ImShareGroupDialog;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper;
import com.ss.android.ugc.aweme.im.sdk.share.panel.adapter.SharePanelHeadAdapter;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeMoreIMContact;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApi;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImShareGroupDialog extends BaseBottomShareDialog implements InterfaceC1034680cvH {
    public final FragmentActivity activity;
    public Conversation conversation;
    public String conversationId;
    public LinearLayout groupSettingLayout;
    public LinearLayout groupShareLayout;
    public SharePanelHeadAdapter headAdapter;
    public RecyclerView headRecyclerView;
    public ImageView ivUserActiveWarning;
    public MobParams mobParams;
    public SharePackage sharePackage;
    public String source;
    public SharePanelViewModel viewModel;

    @Override // X.InterfaceC1034680cvH
    public void checkAndShare(boolean z, IMContact iMContact, int i) {
    }

    public void dismissDialog() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1c2d;
    }

    @Override // X.InterfaceC1034680cvH
    public void onDefaultContactSelect(List<IMContact> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public void onLoadFlsContactListComplete(int i) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    private final String getEnterFrom() {
        Bundle extras;
        String string;
        SharePackage sharePackage = this.sharePackage;
        if (sharePackage == null || (extras = sharePackage.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
            return "chat";
        }
        return string;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        SharePanelViewModel sharePanelViewModel = this.viewModel;
        if (sharePanelViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel = null;
        }
        sharePanelViewModel.onDestroy();
    }

    private final C1246904nY getGroupShowProfile() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1246904nY c1246904nY = new C1246904nY(context);
        c1246904nY.setImage(R.drawable.im_ic_group_show_profile);
        String string = c1246904nY.getContext().getString(R.string.__res_0x7f114ac7);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c1246904nY.setTitle(string);
        c1246904nY.setSwitch(ConversationExtKt.LLJLL(this.conversation));
        c1246904nY.D1(new ALambdaS561S0200000_36(this, c1246904nY, 95), true);
        return c1246904nY;
    }

    private final C1246904nY getGroupStickerInviteView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1246904nY c1246904nY = new C1246904nY(context);
        c1246904nY.setImage(R.drawable.im_ic_cameralogo);
        String string = c1246904nY.getContext().getString(R.string.__res_0x7f11420b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c1246904nY.setTitle(string);
        c1246904nY.D1(new ALambdaS867S0100000_36(this, 468), false);
        return c1246904nY;
    }

    private final C1246904nY getSharePasswordCodeView() {
        C1246904nY c1246904nY = new C1246904nY(this.activity);
        c1246904nY.setImage(R.drawable.im_ic_share_password);
        String string = c1246904nY.getContext().getString(R.string.__res_0x7f114a59);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c1246904nY.setTitle(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1246904nY, new ACListenerS73S0100000_36(this, 36));
        return c1246904nY;
    }

    private final C1246904nY getShareQQView() {
        C1246904nY c1246904nY = new C1246904nY(this.activity);
        c1246904nY.setImage(R.drawable.im_icon_share_qq);
        String string = c1246904nY.getContext().getString(R.string.__res_0x7f114a8a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c1246904nY.setTitle(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1246904nY, new ACListenerS73S0100000_36(this, 37));
        return c1246904nY;
    }

    private final C1246904nY getShareQrCodeView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1246904nY c1246904nY = new C1246904nY(context);
        c1246904nY.setImage(R.drawable.im_ic_share_qr);
        String string = c1246904nY.getContext().getString(R.string.__res_0x7f114a69);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c1246904nY.setTitle(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1246904nY, new ACListenerS48S0200000_36(this, c1246904nY, 14));
        return c1246904nY;
    }

    private final C1246904nY getShareWeiXinView() {
        C1246904nY c1246904nY = new C1246904nY(this.activity);
        c1246904nY.setImage(R.drawable.im_ic_share_weichat);
        String string = c1246904nY.getContext().getString(R.string.__res_0x7f114a8d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c1246904nY.setTitle(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1246904nY, new ACListenerS73S0100000_36(this, 38));
        return c1246904nY;
    }

    private final void initActiveWarning() {
        if (C1754050vdY.LJ().LJZ()) {
            ImageView imageView = this.ivUserActiveWarning;
            ImageView imageView2 = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivUserActiveWarning");
                imageView = null;
            }
            imageView.setImageResource(R.drawable.im_ic_user_active_warning_light);
            ImageView imageView3 = this.ivUserActiveWarning;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivUserActiveWarning");
                imageView3 = null;
            }
            imageView3.setVisibility(0);
            ImageView imageView4 = this.ivUserActiveWarning;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivUserActiveWarning");
            } else {
                imageView2 = imageView4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 2737));
        }
    }

    public final void showUserActiveWarningDialog() {
        DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
        builder.setTitle(R.string.__res_0x7f1112a0);
        C1ITA c1ita = C1ITA.LIZ;
        String str = C1ITA.LJIIJ;
        if (str != null) {
            builder.setMessage(str);
        } else {
            builder.setMessage(R.string.__res_0x7f11129b);
        }
        builder.setPositiveButton(R.string.__res_0x7f11129c, new DialogInterface.OnClickListener() { // from class: X.0xpm
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.create().showDmtDialog();
    }

    private final void initGroupSettingView() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        this.conversation = conversationLJII;
        LinearLayout linearLayout = null;
        if (GroupConfigsManager.LJIJI(conversationLJII)) {
            LinearLayout linearLayout2 = this.groupSettingLayout;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupSettingLayout");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(0);
            LinearLayout linearLayout3 = this.groupSettingLayout;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupSettingLayout");
            } else {
                linearLayout = linearLayout3;
            }
            linearLayout.addView(getGroupShowProfile());
            return;
        }
        LinearLayout linearLayout4 = this.groupSettingLayout;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupSettingLayout");
            linearLayout4 = null;
        }
        linearLayout4.setVisibility(8);
        LinearLayout linearLayout5 = this.groupShareLayout;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupShareLayout");
            linearLayout5 = null;
        }
        IMViewExtKt.setTopMargin(linearLayout5, (int) UIUtils.dip2Px(getContext(), 4.0f));
    }

    private final void initGroupShareView() {
        LinearLayout linearLayout = this.groupShareLayout;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupShareLayout");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        if (ToolUtils.isInstalledApp(getMContext(), "com.tencent.mm")) {
            LinearLayout linearLayout3 = this.groupShareLayout;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupShareLayout");
                linearLayout3 = null;
            }
            linearLayout3.addView(getShareWeiXinView());
        }
        if (ToolUtils.isInstalledApp(getMContext(), "com.tencent.mobileqq")) {
            LinearLayout linearLayout4 = this.groupShareLayout;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupShareLayout");
                linearLayout4 = null;
            }
            linearLayout4.addView(getShareQQView());
        }
        LinearLayout linearLayout5 = this.groupShareLayout;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupShareLayout");
            linearLayout5 = null;
        }
        linearLayout5.addView(getShareQrCodeView());
        LinearLayout linearLayout6 = this.groupShareLayout;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupShareLayout");
        } else {
            linearLayout2 = linearLayout6;
        }
        linearLayout2.addView(getSharePasswordCodeView());
    }

    private final void initViewModel() {
        SharePanelViewModel sharePanelViewModel = new SharePanelViewModel(this.sharePackage, "ImShareGroupDialog");
        this.viewModel = sharePanelViewModel;
        sharePanelViewModel.d = this;
        SharePanelViewModel.ClickAction clickAction = SharePanelViewModel.ClickAction.SEND;
        Intrinsics.checkNotNullParameter(clickAction, "<set-?>");
        sharePanelViewModel.w = clickAction;
        SharePanelViewModel sharePanelViewModel2 = this.viewModel;
        SharePanelViewModel sharePanelViewModel3 = null;
        if (sharePanelViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel2 = null;
        }
        sharePanelViewModel2.u = false;
        SharePanelViewModel sharePanelViewModel4 = this.viewModel;
        if (sharePanelViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel4 = null;
        }
        sharePanelViewModel4.v = false;
        SharePanelViewModel sharePanelViewModel5 = this.viewModel;
        if (sharePanelViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel5 = null;
        }
        sharePanelViewModel5.f10870t = true;
        SharePanelViewModel sharePanelViewModel6 = this.viewModel;
        if (sharePanelViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            sharePanelViewModel3 = sharePanelViewModel6;
        }
        sharePanelViewModel3.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        String groupCreateType;
        String string;
        Bundle extras;
        super.initView();
        this.conversation = C1723450uqC.LIZ().LJII(this.conversationId);
        View viewFindViewById = findViewById(R.id.ns_);
        Intrinsics.checkNotNull(viewFindViewById);
        this.ivUserActiveWarning = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.qpe);
        Intrinsics.checkNotNull(viewFindViewById2);
        this.headRecyclerView = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.j_q_res_0x7f0a45e3);
        Intrinsics.checkNotNull(viewFindViewById3);
        this.groupSettingLayout = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.j_t_res_0x7f0a45e6);
        Intrinsics.checkNotNull(viewFindViewById4);
        this.groupShareLayout = (LinearLayout) viewFindViewById4;
        this.conversation = C1723450uqC.LIZ().LJII(this.conversationId);
        initActiveWarning();
        initGroupSettingView();
        initGroupShareView();
        initViewModel();
        RecyclerView recyclerView = this.headRecyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
            recyclerView = null;
        }
        recyclerView.addItemDecoration(new C614380NwX(UnitUtils.dp2px(12.0d), UnitUtils.dp2px(6.0d), UnitUtils.dp2px(26.0d)));
        RecyclerView recyclerView3 = this.headRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
            recyclerView3 = null;
        }
        SharePanelViewModel sharePanelViewModel = this.viewModel;
        if (sharePanelViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel = null;
        }
        this.headAdapter = new SharePanelHeadAdapter(recyclerView3, sharePanelViewModel, false, false);
        RecyclerView recyclerView4 = this.headRecyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
            recyclerView4 = null;
        }
        SharePanelHeadAdapter sharePanelHeadAdapter = this.headAdapter;
        if (sharePanelHeadAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headAdapter");
            sharePanelHeadAdapter = null;
        }
        recyclerView4.setAdapter(sharePanelHeadAdapter);
        RecyclerView recyclerView5 = this.headRecyclerView;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
            recyclerView5 = null;
        }
        recyclerView5.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        RecyclerView recyclerView6 = this.headRecyclerView;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
            recyclerView6 = null;
        }
        recyclerView6.setNestedScrollingEnabled(false);
        RecyclerView recyclerView7 = this.headRecyclerView;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
            recyclerView7 = null;
        }
        recyclerView7.setClipChildren(false);
        RecyclerView recyclerView8 = this.headRecyclerView;
        if (recyclerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
            recyclerView8 = null;
        }
        recyclerView8.setClipToPadding(false);
        RecyclerView recyclerView9 = this.headRecyclerView;
        if (recyclerView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
        } else {
            recyclerView2 = recyclerView9;
        }
        recyclerView2.addOnScrollListener(new ASListenerS2S0000000_6(2));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS718S0100000_36(this, 6));
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (conversationLJII != null) {
            groupCreateType = ConversationExtKt.LJJJJ(conversationLJII);
        } else {
            groupCreateType = "";
        }
        String str = this.conversationId;
        SharePackage sharePackage = this.sharePackage;
        if (sharePackage == null || (extras = sharePackage.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
            string = "chat";
        }
        String str2 = C1848800y6N.LIZ;
        Intrinsics.checkNotNullParameter(groupCreateType, "groupCreateType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("enter_from", string);
        c1849320y7D.LJJIFFI("group_create_type", groupCreateType);
        C1866710yZG.LJFF("im_group_invite_panel_show", c1849320y7D.builder());
    }

    @Override // X.InterfaceC1034680cvH
    public void onRemoveContact(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
    }

    public final void updateShowInProfileSwitch(DuxSwitch duxSwitch) {
        duxSwitch.setChecked(ConversationExtKt.LLJLL(this.conversation));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImShareGroupDialog(FragmentActivity activity) {
        super(activity, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.conversationId = "";
    }

    public final void logGroupInvitePanelClick(String str) {
        String string;
        Bundle extras;
        String str2 = this.conversationId;
        SharePackage sharePackage = this.sharePackage;
        if (sharePackage == null || (extras = sharePackage.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
            string = "chat";
        }
        C1848800y6N.LJJJLZIJ(str2, string, str);
    }

    @Override // X.InterfaceC1034680cvH
    public void sendSharePackage(final IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        logGroupInvitePanelClick("friend");
        new C2348771Gq8(getContext(), new InterfaceC2348781Gq9() { // from class: X.0xpR
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                String identifier;
                CollectionsKt__CollectionsJVMKt.listOf(contact);
                SharePackage sharePackage = this.sharePackage;
                if (sharePackage != null && (identifier = sharePackage.getIdentifier()) != null) {
                    C970390bFa.LIZ(identifier);
                }
                IMInternalProxy.get().getShareService().LJJIJ(this.getContext(), contact, this.sharePackage, new Callback() { // from class: X.0Lrb
                    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                    public final void run(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            UIUtils.displayToast(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11494a));
                        }
                    }
                });
            }
        }).sendMsg();
    }

    @Override // X.InterfaceC1034680cvH
    public void onLoadComplete(List<IMContact> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        SharePanelHeadAdapter sharePanelHeadAdapter = null;
        RecyclerView recyclerView = null;
        if (list.isEmpty()) {
            RecyclerView recyclerView2 = this.headRecyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.setVisibility(8);
            return;
        }
        SharePanelHeadAdapter sharePanelHeadAdapter2 = this.headAdapter;
        if (sharePanelHeadAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headAdapter");
        } else {
            sharePanelHeadAdapter = sharePanelHeadAdapter2;
        }
        sharePanelHeadAdapter.LLLLLILLIL(list, true);
    }

    public final SharePackage parseGroup(MobParams mobParams) {
        String enterMethod;
        String name;
        String enterFrom;
        ConversationCoreInfo coreInfo;
        String icon;
        ConversationCoreInfo coreInfo2;
        this.conversation = C1723450uqC.LIZ().LJII(this.conversationId);
        if (mobParams == null || (enterMethod = mobParams.getEnterMethod()) == null) {
            enterMethod = "click_top_corner";
        }
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.LIZIZ = this.conversationId;
        Conversation conversation = this.conversation;
        String str = "";
        if (conversation == null || (coreInfo2 = conversation.getCoreInfo()) == null || (name = coreInfo2.getName()) == null) {
            name = "";
        }
        builder.LIZJ = name;
        builder.itemType("group");
        builder.LIZJ("conversation_id", this.conversationId);
        Conversation conversation2 = this.conversation;
        if (conversation2 != null && (coreInfo = conversation2.getCoreInfo()) != null && (icon = coreInfo.getIcon()) != null) {
            str = icon;
        }
        builder.LIZJ("conversation_icon", str);
        String string = getContext().getString(R.string.app_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        builder.LIZJ("app_name", string);
        builder.LIZJ("group_id", this.conversationId);
        if (mobParams == null || (enterFrom = mobParams.getEnterFrom()) == null) {
            enterFrom = "message";
        }
        builder.LIZJ("enter_from", enterFrom);
        builder.LIZJ("enter_method", enterMethod);
        builder.LIZJ("function_type", "group");
        builder.LIZLLL("hideBottomTips", Intrinsics.areEqual(enterMethod, "click_top_corner"));
        return new SharePackage(builder);
    }

    @Override // X.InterfaceC1034680cvH
    public void showFastReplyFragment(IMContact contact) {
        FragmentActivity fragmentActivity;
        C1838710xq6 c1838710xq6;
        Bundle extras;
        Bundle extras2;
        Intrinsics.checkNotNullParameter(contact, "contact");
        SharePackage sharePackage = this.sharePackage;
        if (sharePackage != null && (extras2 = sharePackage.getExtras()) != null) {
            extras2.putBoolean("notify_share_after_reply_dismiss", true);
        }
        SharePackage sharePackage2 = this.sharePackage;
        if (sharePackage2 != null && (extras = sharePackage2.getExtras()) != null) {
            extras.putBoolean("mob_extra_params", true);
        }
        Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
        if ((activityLIZIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZIZ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(C1729700v0H.LJIIL(contact));
            sb.append(' ');
            C1848030y58 c1848030y58 = new C1848030y58(StringBuilderCache.release(sb), contact.getDisplayAvatar());
            c1848030y58.LJFF = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", getEnterFrom()));
            if (Intrinsics.areEqual(this.source, "chat")) {
                c1838710xq6 = new C1838710xq6(0);
            } else {
                c1838710xq6 = null;
            }
            c1848030y58.LJIIJJI = c1838710xq6;
            IMInternalProxy.get().getShareService().LJJLIIIJILLIZJL(fragmentActivity, c1848030y58, contact, null);
            dismiss();
        }
    }

    public final void updateShowGroupInProfileSetting(final String str, final DuxSwitch duxSwitch) {
        String str2;
        String string;
        String str3;
        Bundle extras;
        Intrinsics.checkNotNullParameter(duxSwitch, "switch");
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            return;
        }
        duxSwitch.setEnabled(false);
        if (ConversationExtKt.LLJLL(conversationLJII)) {
            str2 = "off";
        } else {
            str2 = "on";
        }
        String strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
        SharePackage sharePackage = this.sharePackage;
        if (sharePackage == null || (extras = sharePackage.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
            string = "chat";
        }
        C1854550yFe.LIZJ(str, str2, strLJJJJ, string, "set");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final boolean zLLJLL = ConversationExtKt.LLJLL(conversationLJII);
        ImApi imApi = C1750380vXd.LIZ;
        Long lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        if (zLLJLL) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        C1831510xeU.LIZJ(imApi.sendGroupUpdateRequest(lValueOf, 2, str3), new ApiObserver<BaseResponse>() { // from class: X.0xeh
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onComplete() {
                IMLog.LIZJ("sendGroupUpgradeRequest onComplete");
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                String errorMsg;
                Intrinsics.checkNotNullParameter(e, "e");
                DuxSwitch duxSwitch2 = duxSwitch;
                if (duxSwitch2 != null) {
                    duxSwitch2.setEnabled(true);
                }
                this.updateShowInProfileSwitch(duxSwitch);
                Context context = duxSwitch.getContext();
                if (context != null) {
                    errorMsg = context.getString(R.string.__res_0x7f1145f0);
                } else {
                    errorMsg = null;
                }
                if (e instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) e;
                    if (!TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                        errorMsg = apiServerException.getErrorMsg();
                    }
                }
                DuxToast.showToast(C1740710vI2.LIZJ(), errorMsg, (Drawable) null);
                IMLog.e("sendGroupUpgradeRequest", e);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(BaseResponse baseResponse) {
                String string2;
                BaseResponse baseResponse2 = baseResponse;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendGroupUpgradeRequest ");
                sb.append(baseResponse2);
                IMLog.i(StringBuilderCache.release(sb));
                DuxSwitch duxSwitch2 = duxSwitch;
                if (duxSwitch2 != null) {
                    duxSwitch2.setEnabled(true);
                }
                if (baseResponse2 != null) {
                    String str4 = str;
                    long j = jCurrentTimeMillis;
                    boolean z = zLLJLL;
                    ImShareGroupDialog imShareGroupDialog = this;
                    DuxSwitch duxSwitch3 = duxSwitch;
                    String str5 = "off";
                    if (baseResponse2.status_code == 0) {
                        C561310Lt8 c561310Lt8 = C561310Lt8.LIZIZ;
                        Long lValueOf2 = Long.valueOf(System.currentTimeMillis() - j);
                        if (!z) {
                            str5 = "on";
                        }
                        c561310Lt8.LIZJ("GroupManagerSettingFragment", "show_at_profile", "/aweme/v1/im/group/update/", str4, ProfileManager.VERSION, lValueOf2, null, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_status", str5)));
                    } else {
                        C561310Lt8 c561310Lt82 = C561310Lt8.LIZIZ;
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                        if (!z) {
                            str5 = "on";
                        }
                        c561310Lt82.LIZJ("GroupManagerSettingFragment", "show_at_profile", "/aweme/v1/im/group/update/", str4, ProfileManager.VERSION, Long.valueOf(jCurrentTimeMillis2), Integer.valueOf(baseResponse2.error_code), Integer.valueOf(baseResponse2.status_code), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_status", str5)));
                        imShareGroupDialog.updateShowInProfileSwitch(duxSwitch3);
                        C398470Fd4.LIZ(duxSwitch3.getContext(), baseResponse2.status_msg);
                    }
                }
                String value = RefreshFrom.GROUP_SHOW_IN_PROFILE_SETTING.getValue();
                Conversation conversation = conversationLJII;
                if (conversation != null) {
                    string2 = Long.valueOf(conversation.getConversationShortId()).toString();
                } else {
                    string2 = null;
                }
                EventBusWrapper.post(new C1830460xcn(value, string2, null));
            }
        }, null);
    }

    public final void initData(String str, MobParams mobParams, String str2) {
        if (str == null) {
            str = "";
        }
        this.conversationId = str;
        this.mobParams = mobParams;
        this.sharePackage = parseGroup(mobParams);
        this.source = str2;
    }

    @Override // X.InterfaceC1034680cvH
    public boolean onContactSelect(IMContact contact, boolean z, int i) {
        Bundle extras;
        Intrinsics.checkNotNullParameter(contact, "contact");
        if (contact instanceof FakeMoreIMContact) {
            SharePackage sharePackage = this.sharePackage;
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                extras.putString("enter_from", "long_press_more");
            }
            ContactSelectHelper contactSelectHelper = ContactSelectHelper.LIZ;
            Context contextLJ = C1740710vI2.LJ();
            if (contextLJ == null) {
                contextLJ = getContext();
            }
            Intrinsics.checkNotNull(contextLJ);
            SharePackage sharePackage2 = this.sharePackage;
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "share_group"), TuplesKt.to("enter_method", "share_group"));
            contactSelectHelper.getClass();
            ContactSelectHelper.LJFF(contextLJ, sharePackage2, null, mapMapOf, null);
            dismiss();
        }
        return false;
    }
}
