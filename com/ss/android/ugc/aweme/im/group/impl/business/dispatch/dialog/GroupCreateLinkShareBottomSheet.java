package com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog;

import X.C0XNL;
import X.C1451405fR;
import X.C1723450uqC;
import X.C1745020vOz;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1839010xqa;
import X.C1839030xqc;
import X.C1839270xr0;
import X.C1848800y6N;
import X.C1I11;
import X.InterfaceC1839040xqd;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS718S0100000_36;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.IMMediaAlbumLargeFontExpKt;
import com.ss.android.ugc.aweme.im.group.api.model.dispatch.PasswordDetail;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupCreateLinkShareBottomSheet extends BaseBottomShareDialog {
    public static final C1839030xqc Companion = new Object() { // from class: X.0xqc
    };
    public final FragmentActivity activity;
    public ImImageView channelBtnIv;
    public DmtTextView channelBtnTv;
    public ImImageView closeBtnIv;
    public DialogInterface.OnDismissListener dismissListener;
    public ConstraintLayout errorView;
    public boolean finishWithDone;
    public final C1839010xqa invitePasswordParams;
    public DmtLoadingLayout loadingView;
    public Observer<C1I11> mConfigurationObserver;
    public Function1<? super BottomSheetDialog, Boolean> mainBtnClickListener;
    public String mainBtnText;
    public ConstraintLayout passwordCl;
    public DmtTextView passwordTv;
    public DmtTextView retryBtn;
    public String shareLinkDetail;
    public Function1<? super BottomSheetDialog, Boolean> singleBtnClickListener;
    public LinearLayout singleChannelBtnLl;
    public String title;
    public DmtTextView titleTv;

    private final int getChannelType() {
        return 5;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d189f;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final DialogInterface.OnDismissListener getDismissListener() {
        return this.dismissListener;
    }

    public final boolean getFinishWithDone() {
        return this.finishWithDone;
    }

    public final C1839010xqa getInvitePasswordParams() {
        return this.invitePasswordParams;
    }

    public final Function1<BottomSheetDialog, Boolean> getMainBtnClickListener() {
        return this.mainBtnClickListener;
    }

    public final String getMainBtnText() {
        return this.mainBtnText;
    }

    public final Function1<BottomSheetDialog, Boolean> getSingleBtnClickListener() {
        return this.singleBtnClickListener;
    }

    public final String getTitle() {
        return this.title;
    }

    private final void initChannel() {
        logPasswordShowEvent();
        initSingleChannelBtn();
    }

    public final void dismissWithFinish() {
        this.finishWithDone = true;
        C1451405fR.LIZIZ(this);
    }

    public final void requestPassword() {
        updateState(0, null);
        requestCreateGroupShareInfo();
    }

    private final void initClickListener() {
        ImImageView imImageView = this.closeBtnIv;
        if (imImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imImageView, new ACListenerS40S0100000_2(this, 2581));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS718S0100000_36(this, 0));
    }

    private final void initStatusView() {
        DmtLoadingLayout dmtLoadingLayout = this.loadingView;
        if (dmtLoadingLayout != null) {
            dmtLoadingLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout = this.errorView;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        DmtTextView dmtTextView = this.retryBtn;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2582));
        }
    }

    private final void logPasswordShowEvent() {
        String str = C1848800y6N.LIZ;
        C1848800y6N.LJL("group_wx_command_copy_show", this.invitePasswordParams.LIZIZ, this.invitePasswordParams.LJIILJJIL, "lianjie", isHost());
    }

    private final void requestCreateGroupShareInfo() {
        SharePackage sharePackage;
        InterfaceC1839040xqd reflow = PlatformAbility.LIZIZ.getReflow();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1839010xqa c1839010xqa = this.invitePasswordParams;
        String str = c1839010xqa.LIZIZ;
        ShareParams shareParams = c1839010xqa.LJI;
        if (shareParams != null) {
            sharePackage = shareParams.c;
        } else {
            sharePackage = null;
        }
        Map<String, String> map = c1839010xqa.LJIILJJIL;
        if (map != null) {
            map.get("enter_from");
        }
        Map<String, String> map2 = this.invitePasswordParams.LJIILJJIL;
        if (map2 != null) {
            map2.get("enter_method");
        }
        reflow.LJII(context, str, sharePackage, new ALambdaS920S0100000_36(this, 180));
    }

    public final boolean isHost() {
        Member member;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.invitePasswordParams.LIZIZ);
        if (conversationLJII == null || !conversationLJII.isMember() || (member = conversationLJII.getMember()) == null || member.getRole() != GroupRole.OWNER.getValue()) {
            return false;
        }
        return true;
    }

    public final boolean jumpToWechat() {
        if (ToolUtils.isInstalledApp(getMContext(), "com.tencent.mm")) {
            C1754270vdu.LIZ().getProxy().shareToTargetChannel(getMContext(), "weixin");
            return true;
        }
        C1745020vOz.LJII(getContext(), R.string.__res_0x7f114d15, 0, 12);
        return false;
    }

    private final void initSingleChannelBtn() {
        ImImageView imImageView = this.channelBtnIv;
        if (imImageView != null) {
            imImageView.setImageResource(R.drawable.im_ic_copy_to_wechat_friends);
        }
        LinearLayout linearLayout = this.singleChannelBtnLl;
        if (linearLayout != null) {
            linearLayout.setBackgroundResource(R.drawable.im_bg_create_group_share);
        }
        String str = this.mainBtnText;
        if (str != null && str.length() != 0) {
            DmtTextView dmtTextView = this.channelBtnTv;
            if (dmtTextView != null) {
                dmtTextView.setText(this.mainBtnText);
            }
        } else if (this.invitePasswordParams.LJ) {
            DmtTextView dmtTextView2 = this.channelBtnTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(R.string.__res_0x7f113dc0);
            }
        } else {
            DmtTextView dmtTextView3 = this.channelBtnTv;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(R.string.__res_0x7f113da9);
            }
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.GroupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, GroupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(GroupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1 groupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1, View view) {
                Boolean boolInvoke;
                groupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1.getClass();
                String str2 = C1848800y6N.LIZ;
                C1848800y6N.LJJJLL("group_wx_command_copy_click", groupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1.a.getInvitePasswordParams().LIZIZ, groupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1.a.isHost(), groupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1.a.getInvitePasswordParams().LJIILJJIL, "success", "lianjie");
                Function1<BottomSheetDialog, Boolean> singleBtnClickListener = groupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1.a.getSingleBtnClickListener();
                String simpleName = null;
                if (singleBtnClickListener != null) {
                    boolInvoke = singleBtnClickListener.invoke(groupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1.a);
                } else {
                    boolInvoke = null;
                }
                if (!Intrinsics.areEqual(boolInvoke, Boolean.TRUE)) {
                    groupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1.a.getInvitePasswordParams().LJIILLIIL = groupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1.a.getContext().getString(R.string.__res_0x7f113dbd);
                    C1839270xr0 c1839270xr0 = C1839270xr0.LIZIZ;
                    GroupCreateLinkShareBottomSheet groupCreateLinkShareBottomSheet = groupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1.a;
                    c1839270xr0.LJIILJJIL(groupCreateLinkShareBottomSheet, groupCreateLinkShareBottomSheet.getInvitePasswordParams(), new ALambdaS867S0100000_36(groupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1.a, 316));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(groupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.dis6.di.GroupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_dispatch_dialog_GroupCreateLinkShareBottomSheet$initSingleChannelBtn$singleChannelBtnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        LinearLayout linearLayout2 = this.singleChannelBtnLl;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, onClickListener);
        }
    }

    private final void setupShareLink() {
        String desc = null;
        if (this.invitePasswordParams.LIZJ != null) {
            IMModuleTag iMModuleTag = IMModuleTag.CREATE_GROUP_SHARE_LINK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shareLink is ");
            sb.append(this.invitePasswordParams.LIZJ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            PasswordDetail passwordDetail = this.invitePasswordParams.LIZJ;
            if (passwordDetail != null) {
                desc = passwordDetail.getDesc();
            }
            initShareLink(desc);
            return;
        }
        String shareLinkFromLocal = getShareLinkFromLocal(this.invitePasswordParams.LIZIZ, getChannelType());
        if (shareLinkFromLocal != null && shareLinkFromLocal.length() != 0) {
            this.shareLinkDetail = shareLinkFromLocal;
            IMModuleTag iMModuleTag2 = IMModuleTag.CREATE_GROUP_SHARE_LINK;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("local shareLink is ");
            sb2.append(this.shareLinkDetail);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            updateUI(shareLinkFromLocal);
            return;
        }
        IMLog2.LIZJ(IMModuleTag.CREATE_GROUP_SHARE_LINK, "the shareLink is null request from server");
        requestPassword();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        this.passwordTv = (DmtTextView) findViewById(R.id.s4h);
        this.closeBtnIv = (ImImageView) findViewById(R.id.dwq);
        this.passwordCl = (ConstraintLayout) findViewById(R.id.s4f);
        this.loadingView = (DmtLoadingLayout) findViewById(R.id.pwz);
        this.errorView = (ConstraintLayout) findViewById(R.id.hva);
        this.retryBtn = (DmtTextView) findViewById(R.id.v6h);
        this.singleChannelBtnLl = (LinearLayout) findViewById(R.id.ydd);
        this.channelBtnTv = (DmtTextView) findViewById(R.id.db7);
        this.channelBtnIv = (ImImageView) findViewById(R.id.db5);
        this.titleTv = (DmtTextView) findViewById(R.id._0mf_res_0x7f0aad5b);
        initChannel();
        initStatusView();
        initClickListener();
        setupShareLink();
        if (this.invitePasswordParams.LJ) {
            C1839270xr0.LIZIZ.LJJ();
        }
        PlatformAbility.LIZIZ.getPad().executeOperationInPadMode(new ALambdaS879S0100000_48(this, 199));
    }

    public final void setDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.dismissListener = onDismissListener;
    }

    public final void setFinishWithDone(boolean z) {
        this.finishWithDone = z;
    }

    public final void setMainBtnClickListener(Function1<? super BottomSheetDialog, Boolean> function1) {
        this.mainBtnClickListener = function1;
    }

    public final void setMainBtnText(String str) {
        this.mainBtnText = str;
    }

    public final void setSingleBtnClickListener(Function1<? super BottomSheetDialog, Boolean> function1) {
        this.singleBtnClickListener = function1;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    private final void initShareLink(String str) {
        ConstraintLayout constraintLayout = this.errorView;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        DmtLoadingLayout dmtLoadingLayout = this.loadingView;
        if (dmtLoadingLayout != null) {
            dmtLoadingLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout2 = this.passwordCl;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        this.shareLinkDetail = str;
        updateUI(str);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        LayoutInflater layoutInflaterLIZ = IMMediaAlbumLargeFontExpKt.LIZ(this.activity);
        if (layoutInflaterLIZ != null) {
            setContentView(layoutInflaterLIZ.inflate(getContentResId(), (ViewGroup) null));
        } else {
            super.setContentView(getContentResId());
        }
    }

    private final void updateUI(String str) {
        DmtTextView dmtTextView = this.passwordTv;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
        }
        DmtTextView dmtTextView2 = this.passwordTv;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(str);
        }
        String str2 = this.title;
        if (str2 != null && str2.length() != 0) {
            DmtTextView dmtTextView3 = this.titleTv;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(this.title);
            }
        } else {
            DmtTextView dmtTextView4 = this.titleTv;
            if (dmtTextView4 != null) {
                dmtTextView4.setText(R.string.__res_0x7f11435d);
            }
        }
        LinearLayout linearLayout = this.singleChannelBtnLl;
        if (linearLayout != null) {
            linearLayout.setEnabled(true);
        }
        LinearLayout linearLayout2 = this.singleChannelBtnLl;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(1.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCreateLinkShareBottomSheet(FragmentActivity activity, C1839010xqa invitePasswordParams) {
        super(activity, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(invitePasswordParams, "invitePasswordParams");
        this.activity = activity;
        this.invitePasswordParams = invitePasswordParams;
    }

    private final String getShareLinkFromLocal(String groupId, int i) {
        String string = null;
        try {
            IMModuleTag iMModuleTag = IMModuleTag.CREATE_GROUP_SHARE_LINK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getShareLinkFromLocal groupId is ");
            sb.append(groupId);
            sb.append(' ');
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Keva keva = C1754050vdY.LJ().LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("KEY_SHARE_LINK_DETAIL_");
            sb2.append(groupId);
            sb2.append('_');
            sb2.append(i);
            string = keva.getString(StringBuilderCache.release(sb2), null);
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.dis6.di.GroupCreateLinkShareBottomSheet", "getShareLinkFromLocal", "java/lang/Exception", ProfileManager.VERSION);
            return string;
        }
    }

    public final void updateState(int i, String str) {
        if (i != 0) {
            if (i != 2) {
                if (str != null && str.length() != 0) {
                    ConstraintLayout constraintLayout = this.passwordCl;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(0);
                    }
                    DmtTextView dmtTextView = this.titleTv;
                    if (dmtTextView != null) {
                        dmtTextView.setVisibility(0);
                    }
                    DmtLoadingLayout dmtLoadingLayout = this.loadingView;
                    if (dmtLoadingLayout != null) {
                        dmtLoadingLayout.setVisibility(8);
                    }
                    ConstraintLayout constraintLayout2 = this.errorView;
                    if (constraintLayout2 != null) {
                        constraintLayout2.setVisibility(8);
                    }
                    this.shareLinkDetail = str;
                    saveLocal(this.shareLinkDetail, this.invitePasswordParams.LIZIZ, getChannelType());
                    updateUI(this.shareLinkDetail);
                    return;
                }
                updateState(2, null);
                return;
            }
            ConstraintLayout constraintLayout3 = this.passwordCl;
            if (constraintLayout3 != null) {
                constraintLayout3.setVisibility(4);
            }
            DmtTextView dmtTextView2 = this.titleTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(4);
            }
            DmtLoadingLayout dmtLoadingLayout2 = this.loadingView;
            if (dmtLoadingLayout2 != null) {
                dmtLoadingLayout2.setVisibility(8);
            }
            ConstraintLayout constraintLayout4 = this.errorView;
            if (constraintLayout4 == null) {
                return;
            }
            constraintLayout4.setVisibility(0);
            return;
        }
        DmtTextView dmtTextView3 = this.titleTv;
        if (dmtTextView3 != null) {
            dmtTextView3.setVisibility(0);
        }
        ConstraintLayout constraintLayout5 = this.passwordCl;
        if (constraintLayout5 != null) {
            constraintLayout5.setVisibility(4);
        }
        DmtLoadingLayout dmtLoadingLayout3 = this.loadingView;
        if (dmtLoadingLayout3 != null) {
            dmtLoadingLayout3.setVisibility(0);
        }
        ConstraintLayout constraintLayout6 = this.errorView;
        if (constraintLayout6 != null) {
            constraintLayout6.setVisibility(8);
        }
        DmtTextView dmtTextView4 = this.titleTv;
        if (dmtTextView4 == null) {
            return;
        }
        dmtTextView4.setText(R.string.__res_0x7f11435d);
    }

    private final void saveLocal(String str, String groupId, int i) {
        IMModuleTag iMModuleTag = IMModuleTag.CREATE_GROUP_SHARE_LINK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save shareLink local  groupId is ");
        sb.append(groupId);
        sb.append(" passwordDetail ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Keva keva = C1754050vdY.LJ().LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("KEY_SHARE_LINK_DETAIL_");
        sb2.append(groupId);
        sb2.append('_');
        sb2.append(i);
        keva.storeString(StringBuilderCache.release(sb2), str);
    }
}
