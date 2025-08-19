package com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt;

import X.AbstractC1140420ffp;
import X.C0UOI;
import X.C1140410ffo;
import X.C1320604zR;
import X.C1451405fR;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C1839010xqa;
import X.C1839100xqj;
import X.C1839150xqo;
import X.C1I11;
import X.InterfaceC1657406Uf;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS73S0100000_36;
import Y.ADListenerS718S0100000_36;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.IMMediaAlbumLargeFontExpKt;
import com.ss.android.ugc.aweme.im.group.api.model.dispatch.PasswordDetail;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordV2Helper;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupTokenMigrateSetting;
import com.ss.android.ugc.aweme.im.sdk.group.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ImImageView;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class GroupInvitePasswordBottomSheetV2Opt extends BaseBottomShareDialog {
    public static final C1839100xqj Companion = new Object() { // from class: X.0xqj
    };
    public final FragmentActivity activity;
    public final Lazy channelBtnIv$delegate;
    public final Lazy channelBtnIv2$delegate;
    public final Lazy channelBtnTv$delegate;
    public final Lazy channelBtnTv2$delegate;
    public final Lazy channelRv$delegate;
    public final Lazy channelRv2$delegate;
    public final Lazy closeBtnIv$delegate;
    public DialogInterface.OnDismissListener dismissListener;
    public long enterTime;
    public final Lazy errorView$delegate;
    public String expirationDateFormat;
    public final Lazy expirationDateTv$delegate;
    public boolean finishWithDone;
    public final List<AbstractC1140420ffp> inviteChannelList;
    public final C1839010xqa invitePasswordParams;
    public final Lazy loadingView$delegate;
    public Observer<C1I11> mConfigurationObserver;
    public Function1<? super BottomSheetDialog, Boolean> mainBtnClickListener;
    public String mainBtnText;
    public final Lazy multiChannelTargetCl$delegate;
    public final Lazy passwordCl$delegate;
    public final Lazy passwordCl2$delegate;
    public final Lazy passwordTv$delegate;
    public final Lazy passwordWrapper$delegate;
    public final Lazy pwdHelper$delegate;
    public final Lazy retryBtn$delegate;
    public final Lazy rootView$delegate;
    public final Lazy singleChannelBtnLl$delegate;
    public final Lazy singleChannelBtnLl2$delegate;
    public String title;
    public final Lazy titleTv$delegate;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d189e;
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

    public final List<AbstractC1140420ffp> getInviteChannelList() {
        return this.inviteChannelList;
    }

    public final C1839010xqa getInvitePasswordParams() {
        return this.invitePasswordParams;
    }

    public final Function1<BottomSheetDialog, Boolean> getMainBtnClickListener() {
        return this.mainBtnClickListener;
    }

    public final void dismissWithFinish() {
        this.finishWithDone = true;
        C1451405fR.LIZIZ(this);
    }

    private final ImImageView getChannelBtnIv() {
        return (ImImageView) this.channelBtnIv$delegate.getValue();
    }

    private final ImImageView getChannelBtnIv2() {
        return (ImImageView) this.channelBtnIv2$delegate.getValue();
    }

    private final DmtTextView getChannelBtnTv() {
        return (DmtTextView) this.channelBtnTv$delegate.getValue();
    }

    private final DmtTextView getChannelBtnTv2() {
        return (DmtTextView) this.channelBtnTv2$delegate.getValue();
    }

    private final RecyclerView getChannelRv() {
        return (RecyclerView) this.channelRv$delegate.getValue();
    }

    private final RecyclerView getChannelRv2() {
        return (RecyclerView) this.channelRv2$delegate.getValue();
    }

    private final ImImageView getCloseBtnIv() {
        return (ImImageView) this.closeBtnIv$delegate.getValue();
    }

    private final ConstraintLayout getErrorView() {
        return (ConstraintLayout) this.errorView$delegate.getValue();
    }

    private final DmtTextView getExpirationDateTv() {
        return (DmtTextView) this.expirationDateTv$delegate.getValue();
    }

    private final DmtLoadingLayout getLoadingView() {
        return (DmtLoadingLayout) this.loadingView$delegate.getValue();
    }

    private final ConstraintLayout getMultiChannelTargetCl() {
        return (ConstraintLayout) this.multiChannelTargetCl$delegate.getValue();
    }

    private final ConstraintLayout getPasswordCl() {
        return (ConstraintLayout) this.passwordCl$delegate.getValue();
    }

    private final ConstraintLayout getPasswordCl2() {
        return (ConstraintLayout) this.passwordCl2$delegate.getValue();
    }

    private final DmtTextView getPasswordTv() {
        return (DmtTextView) this.passwordTv$delegate.getValue();
    }

    private final ConstraintLayout getPasswordWrapper() {
        return (ConstraintLayout) this.passwordWrapper$delegate.getValue();
    }

    private final DmtTextView getRetryBtn() {
        return (DmtTextView) this.retryBtn$delegate.getValue();
    }

    private final LinearLayout getSingleChannelBtnLl() {
        return (LinearLayout) this.singleChannelBtnLl$delegate.getValue();
    }

    private final LinearLayout getSingleChannelBtnLl2() {
        return (LinearLayout) this.singleChannelBtnLl2$delegate.getValue();
    }

    private final DmtTextView getTitleTv() {
        return (DmtTextView) this.titleTv$delegate.getValue();
    }

    private final void initRootView() {
        TimonTransmit.android_view_View_post(getRootView(), new Runnable() { // from class: X.0xqh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getRootView().getLayoutParams().height = (int) UIUtils.dip2Px(this.a.getMContext(), 383.0f);
                this.a.getRootView().setPadding((int) UIUtils.dip2Px(this.a.getMContext(), 16.0f), (int) UIUtils.dip2Px(this.a.getMContext(), 14.0f), (int) UIUtils.dip2Px(this.a.getMContext(), 16.0f), (int) UIUtils.dip2Px(this.a.getMContext(), 20.0f));
                this.a.getRootView().requestLayout();
            }
        });
    }

    public final GroupInvitePasswordV2Helper getPwdHelper() {
        return (GroupInvitePasswordV2Helper) this.pwdHelper$delegate.getValue();
    }

    public final ConstraintLayout getRootView() {
        return (ConstraintLayout) this.rootView$delegate.getValue();
    }

    private final void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCloseBtnIv(), new ACListenerS40S0100000_2(this, 2584));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS718S0100000_36(this, 2));
    }

    private final void initStatusView() {
        getLoadingView().setVisibility(8);
        getErrorView().setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getRetryBtn(), new ACListenerS40S0100000_2(this, 2588));
    }

    private final void observeData() {
        getPwdHelper().LIZLLL.observe(getMLifecycleOwner(), new C1320604zR(new ALambdaS920S0100000_36(this, 181)));
        getPwdHelper().LJ.observe(getMLifecycleOwner(), new C1320604zR(new ALambdaS903S0100000_19(this, 493)));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0xqz] */
    private final void initMultiChannels() {
        getMultiChannelTargetCl().setVisibility(0);
        getSingleChannelBtnLl().setVisibility(8);
        getChannelRv().setLayoutManager(new LinearLayoutManager(getMContext(), 0, false));
        getChannelRv2().setLayoutManager(new LinearLayoutManager(getMContext(), 0, false));
        C1140410ffo c1140410ffo = new C1140410ffo(this.inviteChannelList, new InterfaceC1657406Uf() { // from class: X.0xqz
            @Override // X.InterfaceC1657406Uf
            public final void LIZ(AbstractC1140420ffp abstractC1140420ffp) {
                Integer numValueOf;
                String desc;
                String aid;
                GroupInvitePasswordV2Helper pwdHelper = this.LIZ.getPwdHelper();
                pwdHelper.getClass();
                if (abstractC1140420ffp != null && (numValueOf = Integer.valueOf(abstractC1140420ffp.LIZ)) != null) {
                    if (numValueOf.intValue() == 20) {
                        PasswordDetail passwordDetail = pwdHelper.LJFF;
                        String str = "";
                        if (passwordDetail == null || (aid = passwordDetail.getAid()) == null) {
                            aid = "";
                        }
                        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(aid);
                        if (longOrNull != null && longOrNull.longValue() > 0) {
                            String str2 = C1848800y6N.LIZ;
                            C1839010xqa c1839010xqa = pwdHelper.LIZIZ;
                            C1848800y6N.LJJJLIIL("group_my_post_invite_click", c1839010xqa.LIZIZ, c1839010xqa.LJIILJJIL);
                            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                            InterfaceC1754250vds legacy = platformAbility.getLegacy();
                            InterfaceC1754250vds legacy2 = platformAbility.getLegacy();
                            platformAbility.getDetailFeed().LJII();
                            C0MIK c0mikLJJIJIIJIL = legacy2.LJJIJIIJIL("//aweme/detail");
                            c0mikLJJIJIIJIL.LIZ.LIZIZ("video_from", "from_profile_other");
                            c0mikLJJIJIIJIL.LIZ.LIZIZ("video_type", "0");
                            c0mikLJJIJIIJIL.LIZ.LIZIZ("tab_name", "output");
                            String strLIZ = C0FQE.LIZ();
                            strLIZ.toString();
                            c0mikLJJIJIIJIL.LIZ.LIZIZ("userid", strLIZ);
                            c0mikLJJIJIIJIL.LIZ.LIZIZ("profile_enterprise_type", "0");
                            String strLIZJ = C568800MCl.LIZJ();
                            if (strLIZJ != null) {
                                str = strLIZJ;
                            }
                            c0mikLJJIJIIJIL.LIZ.LIZIZ("sec_userid", str);
                            c0mikLJJIJIIJIL.LIZ.LIZIZ("id", aid);
                            c0mikLJJIJIIJIL.LIZ.LIZIZ("refer", "im_share");
                            c0mikLJJIJIIJIL.LIZ.LIZIZ("im_tag", "im_share");
                            legacy.LJIIL(c0mikLJJIJIIJIL.LIZIZ());
                            IMExtKt.setValueSafely(pwdHelper.LIZLLL, Unit.INSTANCE);
                            return;
                        }
                        C1745020vOz.LJII(ApplicationUtil.INSTANCE.getApplication(), R.string.__res_0x7f11454b, 0, 12);
                        return;
                    }
                    if (numValueOf == null) {
                        return;
                    }
                    if (numValueOf.intValue() == 19) {
                        Context context = pwdHelper.LIZ;
                        if (!(context instanceof FragmentActivity) || context == null) {
                            return;
                        }
                        PasswordDetail passwordDetail2 = pwdHelper.LJFF;
                        if (passwordDetail2 != null && (desc = passwordDetail2.getDesc()) != null && desc.length() != 0) {
                            String str3 = C1848800y6N.LIZ;
                            C1839010xqa c1839010xqa2 = pwdHelper.LIZIZ;
                            C1848800y6N.LJJJLIIL("im_group_friend_share_click", c1839010xqa2.LIZIZ, c1839010xqa2.LJIILJJIL);
                            C1839270xr0.LIZIZ.LJIJJLI((FragmentActivity) pwdHelper.LIZ, pwdHelper.LIZIZ, pwdHelper.LJFF);
                            IMExtKt.setValueSafely(pwdHelper.LIZLLL, Unit.INSTANCE);
                            return;
                        }
                        C1745020vOz.LJIIIIZZ(pwdHelper.LIZ, "未请求到口令", 0, 12);
                        return;
                    }
                    if (numValueOf.intValue() == 1) {
                        pwdHelper.LJI(true);
                    } else {
                        if (numValueOf.intValue() != 3) {
                            return;
                        }
                        pwdHelper.LJFF(true);
                    }
                }
            }
        });
        getChannelRv().setAdapter(c1140410ffo);
        getChannelRv2().setAdapter(c1140410ffo);
    }

    private final void initPasswordLayout() {
        getPasswordTv().setTextSize(13.0f);
        getPasswordTv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getMContext().getResources(), R.color.TextSecondary));
        DmtTextView passwordTv = getPasswordTv();
        ViewGroup.LayoutParams layoutParams = getPasswordTv().getLayoutParams();
        layoutParams.height = UExKt.LIZIZ(58);
        layoutParams.width = UExKt.LIZIZ(110);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(passwordTv, layoutParams);
        ConstraintLayout passwordWrapper = getPasswordWrapper();
        ViewGroup.LayoutParams layoutParams2 = getPasswordWrapper().getLayoutParams();
        layoutParams2.width = UExKt.LIZIZ(BalanceExecutionNormalLow.ID);
        layoutParams2.height = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(passwordWrapper, layoutParams2);
        getPasswordCl2().setVisibility(8);
    }

    private final void initSingleChannel4DouYin() {
        getSingleChannelBtnLl().setBackgroundResource(R.drawable.im_bg_invite_douyin_friends);
        getSingleChannelBtnLl2().setBackgroundResource(R.drawable.im_bg_invite_douyin_friends);
        getChannelBtnIv().setVisibility(8);
        getChannelBtnIv2().setVisibility(8);
        String str = this.mainBtnText;
        if (str != null && str.length() != 0) {
            getChannelBtnTv().setText(this.mainBtnText);
            getChannelBtnTv2().setText(this.mainBtnText);
        } else {
            getChannelBtnTv().setText(R.string.__res_0x7f1141bb);
            getChannelBtnTv2().setText(R.string.__res_0x7f1141bb);
        }
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 2585);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getSingleChannelBtnLl(), aCListenerS40S0100000_2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getSingleChannelBtnLl2(), aCListenerS40S0100000_2);
    }

    private final void initSingleChannel4QQ() {
        getSingleChannelBtnLl().setBackgroundResource(R.drawable.im_bg_invite_qq_friends);
        getSingleChannelBtnLl2().setBackgroundResource(R.drawable.im_bg_invite_qq_friends);
        getChannelBtnIv().setImageResource(R.drawable.im_ic_copy_to_qq_friends);
        getChannelBtnIv2().setImageResource(R.drawable.im_ic_copy_to_qq_friends);
        String str = this.mainBtnText;
        if (str != null && str.length() != 0) {
            getChannelBtnTv().setText(this.mainBtnText);
            getChannelBtnTv2().setText(this.mainBtnText);
        } else {
            getChannelBtnTv().setText(R.string.__res_0x7f113da6);
            getChannelBtnTv2().setText(R.string.__res_0x7f113da6);
        }
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 2586);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getSingleChannelBtnLl(), aCListenerS40S0100000_2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getSingleChannelBtnLl2(), aCListenerS40S0100000_2);
    }

    private final void initSingleChannel4Wechat() {
        getSingleChannelBtnLl().setBackgroundResource(R.drawable.im_bg_invite_wechat_friends);
        getSingleChannelBtnLl2().setBackgroundResource(R.drawable.im_bg_invite_wechat_friends);
        getChannelBtnIv().setImageResource(R.drawable.im_ic_copy_to_wechat_friends);
        getChannelBtnIv2().setImageResource(R.drawable.im_ic_copy_to_wechat_friends);
        String str = this.mainBtnText;
        if (str != null && str.length() != 0) {
            getChannelBtnTv().setText(this.mainBtnText);
            getChannelBtnTv2().setText(this.mainBtnText);
        } else {
            getChannelBtnTv().setText(R.string.__res_0x7f113da7);
            getChannelBtnTv2().setText(R.string.__res_0x7f113da7);
        }
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 2587);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getSingleChannelBtnLl(), aCListenerS40S0100000_2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getSingleChannelBtnLl2(), aCListenerS40S0100000_2);
    }

    private final void initSingleChannelBtn() {
        Integer numValueOf;
        getMultiChannelTargetCl().setVisibility(8);
        getSingleChannelBtnLl().setVisibility(0);
        AbstractC1140420ffp abstractC1140420ffp = (AbstractC1140420ffp) CollectionsKt___CollectionsKt.firstOrNull((List) this.inviteChannelList);
        if (abstractC1140420ffp != null && (numValueOf = Integer.valueOf(abstractC1140420ffp.LIZ)) != null) {
            if (numValueOf.intValue() == 19) {
                initSingleChannel4DouYin();
                return;
            }
            if (numValueOf.intValue() == 3) {
                initSingleChannel4QQ();
            } else if (numValueOf.intValue() == 1) {
                initSingleChannel4Wechat();
            } else {
                if (numValueOf.intValue() != 5) {
                    return;
                }
                initSingleChannel4CreateGroup();
            }
        }
    }

    private final void initSingleChannel4CreateGroup() {
        if (this.invitePasswordParams.LJIIJ) {
            getSingleChannelBtnLl().setBackgroundResource(R.drawable.im_create_group_and_share_v1_enable_btn_bg);
            getSingleChannelBtnLl2().setBackgroundResource(R.drawable.im_create_group_and_share_v1_enable_btn_bg);
            getChannelBtnIv().setVisibility(8);
            getChannelBtnIv2().setVisibility(8);
        } else {
            getChannelBtnIv().setImageResource(R.drawable.im_ic_copy_to_wechat_friends);
            getChannelBtnIv2().setImageResource(R.drawable.im_ic_copy_to_wechat_friends);
            getSingleChannelBtnLl().setBackgroundResource(R.drawable.im_bg_create_group_share);
            getSingleChannelBtnLl2().setBackgroundResource(R.drawable.im_bg_create_group_share);
        }
        String str = this.mainBtnText;
        if (str != null && str.length() != 0) {
            getChannelBtnTv().setText(this.mainBtnText);
            getChannelBtnTv2().setText(this.mainBtnText);
        } else {
            C1839010xqa c1839010xqa = this.invitePasswordParams;
            if (c1839010xqa.LJ) {
                if (c1839010xqa.LJIIJ) {
                    getChannelBtnTv().setText("建群并粘贴给站外朋友");
                    getChannelBtnTv2().setText("建群并粘贴给站外朋友");
                } else {
                    getChannelBtnTv().setText(R.string.__res_0x7f113dbe);
                    getChannelBtnTv2().setText(R.string.__res_0x7f113dbe);
                }
            } else if (c1839010xqa.LJIIJ) {
                getChannelBtnTv().setText("粘贴给站外朋友");
                getChannelBtnTv2().setText("粘贴给站外朋友");
            } else {
                getChannelBtnTv().setText(R.string.__res_0x7f113da7);
                getChannelBtnTv2().setText(R.string.__res_0x7f113da7);
            }
        }
        ACListenerS73S0100000_36 aCListenerS73S0100000_36 = new ACListenerS73S0100000_36(this, 25);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getSingleChannelBtnLl(), aCListenerS73S0100000_36);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getSingleChannelBtnLl2(), aCListenerS73S0100000_36);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a6  */
    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordBottomSheetV2Opt.initView():void");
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

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        LayoutInflater layoutInflaterLIZ = IMMediaAlbumLargeFontExpKt.LIZ(this.activity);
        if (layoutInflaterLIZ != null) {
            setContentView(layoutInflaterLIZ.inflate(getContentResId(), (ViewGroup) null));
        } else {
            super.setContentView(getContentResId());
        }
    }

    private final void updateUI(PasswordDetail passwordDetail) {
        long jLongValue;
        int length;
        String strSubstring;
        String strSubstring2;
        String strRelease;
        String strSubstring3;
        String strSubstring4;
        int i;
        String str;
        SharePackage sharePackage;
        String str2;
        Long localUpdateTimeMs = passwordDetail.getLocalUpdateTimeMs();
        long jLongValue2 = 0;
        if (localUpdateTimeMs != null) {
            jLongValue = localUpdateTimeMs.longValue();
        } else {
            jLongValue = 0;
        }
        Long expireIntervalMs = passwordDetail.getExpireIntervalMs();
        if (expireIntervalMs != null) {
            jLongValue2 = expireIntervalMs.longValue();
        }
        getExpirationDateTv().setText(getMContext().getString(R.string.__res_0x7f11460e, new SimpleDateFormat(this.expirationDateFormat, Locale.getDefault()).format(Long.valueOf(jLongValue + jLongValue2))));
        getPasswordTv().setVisibility(0);
        DmtTextView passwordTv = getPasswordTv();
        GroupInvitePasswordV2Helper pwdHelper = getPwdHelper();
        String token = passwordDetail.getToken();
        pwdHelper.getClass();
        if (token != null) {
            length = token.length();
        } else {
            length = 0;
        }
        String str3 = "";
        String itemType = null;
        if (TextUtils.isEmpty(token)) {
            strRelease = "";
        } else if ((length / 2) % 2 == 1) {
            StringBuilder sb = StringBuilderCache.get();
            if (token != null) {
                strSubstring3 = token.substring(0, (token.length() / 2) + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            } else {
                strSubstring3 = null;
            }
            sb.append(strSubstring3);
            sb.append('\n');
            if (token != null) {
                strSubstring4 = token.substring((token.length() / 2) + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
            } else {
                strSubstring4 = null;
            }
            sb.append(strSubstring4);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            if (token != null) {
                strSubstring = token.substring(0, token.length() / 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = null;
            }
            sb2.append(strSubstring);
            sb2.append('\n');
            if (token != null) {
                strSubstring2 = token.substring(token.length() / 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            } else {
                strSubstring2 = null;
            }
            sb2.append(strSubstring2);
            strRelease = StringBuilderCache.release(sb2);
        }
        passwordTv.setText(strRelease);
        GroupInvitePasswordV2Helper pwdHelper2 = getPwdHelper();
        String desc = passwordDetail.getDesc();
        String token2 = passwordDetail.getToken();
        pwdHelper2.getClass();
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null && !activityLJ.isFinishing()) {
            if (desc == null) {
                str2 = "";
            } else {
                str2 = desc;
            }
            pwdHelper2.LIZLLL(str2);
            if (((Number) IMGroupTokenMigrateSetting.LIZ.getValue()).intValue() != 0) {
                IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
                if (desc != null) {
                    str3 = desc;
                }
                proxy.saveShareCommandToSp(str3);
            } else {
                IIMMainProxy proxy2 = C1754270vdu.LIZ().getProxy();
                if (token2 != null) {
                    str3 = token2;
                }
                proxy2.saveShareCommandToSp(str3);
            }
        }
        String str4 = this.title;
        if (str4 != null && str4.length() != 0) {
            getTitleTv().setText(this.title);
        } else if (CollectionsKt___CollectionsKt.firstOrNull((List) this.inviteChannelList) instanceof C1839150xqo) {
            ShareParams shareParams = this.invitePasswordParams.LJI;
            if (shareParams != null && (sharePackage = shareParams.c) != null) {
                itemType = sharePackage.getItemType();
            }
            boolean zAreEqual = Intrinsics.areEqual(itemType, "aweme");
            if (this.invitePasswordParams.LJIIJ) {
                DmtTextView titleTv = getTitleTv();
                if (zAreEqual) {
                    str = "邀请朋友进群查看视频";
                } else {
                    str = "邀请朋友进群";
                }
                titleTv.setText(str);
            } else {
                DmtTextView titleTv2 = getTitleTv();
                if (zAreEqual) {
                    i = R.string.__res_0x7f11435d;
                } else {
                    i = R.string.__res_0x7f11435b;
                }
                titleTv2.setText(i);
            }
        } else {
            getTitleTv().setText(R.string.__res_0x7f11460f);
        }
        getSingleChannelBtnLl().setEnabled(true);
        getSingleChannelBtnLl().setAlpha(1.0f);
    }

    public final void updateState(PwdState pwdState, PasswordDetail passwordDetail) {
        if (!isShowing()) {
            return;
        }
        int i = C0UOI.LIZ[pwdState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                getPasswordCl().setVisibility(0);
                getPasswordCl2().setVisibility(8);
                getLoadingView().setVisibility(8);
                getErrorView().setVisibility(8);
                if (passwordDetail != null) {
                    updateUI(passwordDetail);
                    return;
                }
                return;
            }
            getTitleTv().setText(R.string.__res_0x7f114615);
            getPasswordCl().setVisibility(4);
            getPasswordCl2().setVisibility(4);
            getLoadingView().setVisibility(8);
            getErrorView().setVisibility(0);
            return;
        }
        getPasswordCl().setVisibility(4);
        getPasswordCl2().setVisibility(4);
        getLoadingView().setVisibility(0);
        getErrorView().setVisibility(8);
        getTitleTv().setText(R.string.__res_0x7f114616);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GroupInvitePasswordBottomSheetV2Opt(FragmentActivity activity, C1839010xqa invitePasswordParams, List<? extends AbstractC1140420ffp> inviteChannelList) {
        super(activity, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(invitePasswordParams, "invitePasswordParams");
        Intrinsics.checkNotNullParameter(inviteChannelList, "inviteChannelList");
        this.activity = activity;
        this.invitePasswordParams = invitePasswordParams;
        this.inviteChannelList = inviteChannelList;
        this.rootView$delegate = ViewExtentionKt.LIZLLL(this, R.id.wg4);
        this.passwordTv$delegate = ViewExtentionKt.LIZLLL(this, R.id.s4h);
        this.passwordWrapper$delegate = ViewExtentionKt.LIZLLL(this, R.id.s4j);
        this.closeBtnIv$delegate = ViewExtentionKt.LIZLLL(this, R.id.dwq);
        this.channelBtnIv$delegate = ViewExtentionKt.LIZLLL(this, R.id.db5);
        this.channelBtnIv2$delegate = ViewExtentionKt.LIZLLL(this, R.id.db6);
        this.channelBtnTv$delegate = ViewExtentionKt.LIZLLL(this, R.id.db7);
        this.channelBtnTv2$delegate = ViewExtentionKt.LIZLLL(this, R.id.db8);
        this.expirationDateTv$delegate = ViewExtentionKt.LIZLLL(this, R.id.h3b);
        this.titleTv$delegate = ViewExtentionKt.LIZLLL(this, R.id._0mf_res_0x7f0aad5b);
        this.passwordCl2$delegate = ViewExtentionKt.LIZLLL(this, R.id.s4g);
        this.passwordCl$delegate = ViewExtentionKt.LIZLLL(this, R.id.s4f);
        this.multiChannelTargetCl$delegate = ViewExtentionKt.LIZLLL(this, R.id.rm4);
        this.singleChannelBtnLl$delegate = ViewExtentionKt.LIZLLL(this, R.id.ydd);
        this.singleChannelBtnLl2$delegate = ViewExtentionKt.LIZLLL(this, R.id.yde);
        this.channelRv$delegate = ViewExtentionKt.LIZLLL(this, R.id.db__res_0x7f0a1a2e);
        this.channelRv2$delegate = ViewExtentionKt.LIZLLL(this, R.id.db_);
        this.loadingView$delegate = ViewExtentionKt.LIZLLL(this, R.id.pwz);
        this.errorView$delegate = ViewExtentionKt.LIZLLL(this, R.id.hva);
        this.retryBtn$delegate = ViewExtentionKt.LIZLLL(this, R.id.v6h);
        this.expirationDateFormat = getMContext().getString(R.string.__res_0x7f114007);
        this.pwdHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 317));
    }
}
