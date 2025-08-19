package com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog;

import X.AbstractC1140420ffp;
import X.C0XNL;
import X.C1095590eVW;
import X.C1451405fR;
import X.C1707880uR5;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C1839010xqa;
import X.C1839050xqe;
import X.C1839230xqw;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C505200Jkp;
import Y.ACListenerS40S0100000_2;
import Y.AContinuationS681S0100000_36;
import Y.ADListenerS718S0100000_36;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.common.utils.UExKt;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.group.api.model.dispatch.PasswordDetail;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.GroupInvitePasswordBottomSheetV3;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupTokenMigrateSetting;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class GroupInvitePasswordBottomSheetV3 extends BaseBottomShareDialog {
    public static final C1839230xqw Companion = new Object() { // from class: X.0xqw
    };
    public final FragmentActivity activity;
    public RecyclerView channelRecyclerView;
    public ImageView closeBtnIv;
    public DialogInterface.OnDismissListener dismissListener;
    public long enterTime;
    public DmtTextView expirationDateTv;
    public String failReason;
    public boolean finishWithDone;
    public final List<AbstractC1140420ffp> inviteChannelList;
    public final C1839010xqa invitePasswordParams;
    public LinearLayoutCompat loadingLayout;
    public ImageView loadingView;
    public PasswordDetail passwordDetail;
    public DmtTextView passwordTextView;
    public final RotateAnimation rotationAnimator;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d18a0;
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

    public final void dismissWithFinish() {
        this.finishWithDone = true;
        C1451405fR.LIZIZ(this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.loadingView;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    private final boolean isHost() {
        Member member;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.invitePasswordParams.LIZIZ);
        if (conversationLJII == null || !conversationLJII.isMember() || (member = conversationLJII.getMember()) == null || member.getRole() != GroupRole.OWNER.getValue()) {
            return false;
        }
        return true;
    }

    private final void requestCommonGroupShareInfo() {
        LinearLayoutCompat linearLayoutCompat = this.loadingLayout;
        if (linearLayoutCompat != null) {
            C1707880uR5.LJFF(linearLayoutCompat);
        }
        ImageView imageView = this.loadingView;
        if (imageView != null) {
            imageView.startAnimation(this.rotationAnimator);
        }
        CommonNetApiUtil.LIZJ(getContext(), this.invitePasswordParams.LIZIZ, new AContinuationS681S0100000_36(this, 12));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        this.closeBtnIv = (ImageView) findViewById(R.id.dwq);
        this.channelRecyclerView = (RecyclerView) findViewById(R.id.db_);
        this.passwordTextView = (DmtTextView) findViewById(R.id.s4h);
        this.expirationDateTv = (DmtTextView) findViewById(R.id.h3b);
        this.loadingLayout = (LinearLayoutCompat) findViewById(R.id.mub);
        this.loadingView = (ImageView) findViewById(R.id.loading_view);
        ImageView imageView = this.closeBtnIv;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2583));
        }
        PasswordDetail passwordDetail = this.invitePasswordParams.LIZJ;
        if (passwordDetail != null) {
            bindPassword(passwordDetail);
        } else {
            PasswordDetail passwordDetailFromLocal = getPasswordDetailFromLocal(this.invitePasswordParams.LIZIZ, getChannelType(this.inviteChannelList));
            this.passwordDetail = passwordDetailFromLocal;
            if (C1839050xqe.LIZ(passwordDetailFromLocal)) {
                IMLog.LIZJ("the pswDetail is null or expired need request from server");
                requestCommonGroupShareInfo();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("local passwordDetail is ");
                sb.append(this.passwordDetail);
                IMLog.i(StringBuilderCache.release(sb));
                PasswordDetail passwordDetail2 = this.passwordDetail;
                if (passwordDetail2 != null) {
                    bindPassword(passwordDetail2);
                }
            }
        }
        C1839010xqa c1839010xqa = this.invitePasswordParams;
        if (c1839010xqa.LJIILL == 1) {
            String str = C1848800y6N.LIZ;
            C1848800y6N.LJJJJZI(System.currentTimeMillis() - this.enterTime, c1839010xqa.LIZIZ, this.invitePasswordParams.LJIILJJIL);
        }
        RecyclerView.Adapter<C1095590eVW> adapter = new RecyclerView.Adapter<C1095590eVW>() { // from class: X.0ffn
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.getInviteChannelList().size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                final View viewInflate = View.inflate(parent.getContext(), R.layout.__res_0x7f0d1b43, null);
                Intrinsics.checkNotNull(viewInflate);
                RecyclerView.ViewHolder viewHolder = new RecyclerView.ViewHolder(viewInflate) { // from class: X.0eVW
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewInflate);
                        Intrinsics.checkNotNullParameter(viewInflate, "itemView");
                    }
                };
                final GroupInvitePasswordBottomSheetV3 groupInvitePasswordBottomSheetV3 = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.GroupInvitePasswordBottomSheetV3$initView$adapter$1$onCreateViewHolder$1$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, GroupInvitePasswordBottomSheetV3$initView$adapter$1$onCreateViewHolder$1$1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(GroupInvitePasswordBottomSheetV3$initView$adapter$1$onCreateViewHolder$1$1 groupInvitePasswordBottomSheetV3$initView$adapter$1$onCreateViewHolder$1$1, View view) {
                        Integer numValueOf;
                        AbstractC1140420ffp abstractC1140420ffp;
                        String desc;
                        String token;
                        Object tag = viewInflate.getTag();
                        String simpleName = null;
                        try {
                            if ((tag instanceof AbstractC1140420ffp) && (abstractC1140420ffp = (AbstractC1140420ffp) tag) != null) {
                                numValueOf = Integer.valueOf(abstractC1140420ffp.LIZ);
                                if (numValueOf != null) {
                                    if (numValueOf.intValue() == 21) {
                                        GroupInvitePasswordBottomSheetV3 groupInvitePasswordBottomSheetV32 = groupInvitePasswordBottomSheetV3;
                                        PasswordDetail passwordDetail3 = groupInvitePasswordBottomSheetV32.passwordDetail;
                                        if (passwordDetail3 != null) {
                                            desc = passwordDetail3.getDesc();
                                        } else {
                                            desc = null;
                                        }
                                        PasswordDetail passwordDetail4 = groupInvitePasswordBottomSheetV3.passwordDetail;
                                        if (passwordDetail4 != null) {
                                            token = passwordDetail4.getToken();
                                        } else {
                                            token = null;
                                        }
                                        groupInvitePasswordBottomSheetV32.clipToBoard(desc, token);
                                        DuxToast.showText(groupInvitePasswordBottomSheetV3.getContext(), R.string.__res_0x7f113da8);
                                        groupInvitePasswordBottomSheetV3.dismissWithFinish();
                                        groupInvitePasswordBottomSheetV3.mobShareGroupClick("share_link");
                                        groupInvitePasswordBottomSheetV3.mobShareEmojiClick("share_link");
                                    } else if (numValueOf.intValue() == 23) {
                                        groupInvitePasswordBottomSheetV3.mobShareGroupClick("qq");
                                        groupInvitePasswordBottomSheetV3.mobShareEmojiClick("qq");
                                        GroupInvitePasswordBottomSheetV3 groupInvitePasswordBottomSheetV33 = groupInvitePasswordBottomSheetV3;
                                        groupInvitePasswordBottomSheetV33.shareThirdParty("qq", "com.tencent.mobileqq", "group_qq_command_copy_click", groupInvitePasswordBottomSheetV33.getInvitePasswordParams().LJIILJJIL, new ALambdaS886S0100000_2(groupInvitePasswordBottomSheetV3, 253));
                                        String str2 = C1848800y6N.LIZ;
                                        C1848800y6N.LJJJLIIL("group_qq_invite_click", groupInvitePasswordBottomSheetV3.getInvitePasswordParams().LIZIZ, groupInvitePasswordBottomSheetV3.getInvitePasswordParams().LJIILJJIL);
                                    }
                                }
                                if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(",2,");
                                    sb2.append(groupInvitePasswordBottomSheetV3$initView$adapter$1$onCreateViewHolder$1$1.toString());
                                    sb2.append(',');
                                    if (view != null) {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb2.append(simpleName);
                                    sb2.append(',');
                                    sb2.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb2.toString());
                                    return;
                                }
                                return;
                            }
                            numValueOf = null;
                            if (!ReplayContext.LJFF.LIZIZ) {
                                return;
                            } else {
                                return;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.dis6.di.GroupInvitePasswordBottomSheetV3$initView$adapter$1$onCreateViewHolder$1$1", "com_ss_android_ugc_aweme_im_group_impl_business_dispatch_dialog_GroupInvitePasswordBottomSheetV3$initView$adapter$1$onCreateViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            return;
                        }
                        if (numValueOf != null) {
                            if (numValueOf.intValue() == 24) {
                                groupInvitePasswordBottomSheetV3.mobShareGroupClick("weixin_moment");
                                groupInvitePasswordBottomSheetV3.mobShareEmojiClick("weixin_moment");
                                GroupInvitePasswordBottomSheetV3 groupInvitePasswordBottomSheetV34 = groupInvitePasswordBottomSheetV3;
                                groupInvitePasswordBottomSheetV34.shareThirdParty("weixin_moments", "com.tencent.mm", "group_wx_command_copy_click", groupInvitePasswordBottomSheetV34.getInvitePasswordParams().LJIILJJIL, new ALambdaS886S0100000_2(groupInvitePasswordBottomSheetV3, 254));
                                String str3 = C1848800y6N.LIZ;
                                C1848800y6N.LJJJLIIL("group_wx_invite_click", groupInvitePasswordBottomSheetV3.getInvitePasswordParams().LIZIZ, groupInvitePasswordBottomSheetV3.getInvitePasswordParams().LJIILJJIL);
                            } else if (numValueOf.intValue() == 22) {
                                groupInvitePasswordBottomSheetV3.mobShareGroupClick("weixin");
                                groupInvitePasswordBottomSheetV3.mobShareEmojiClick("weixin");
                                GroupInvitePasswordBottomSheetV3 groupInvitePasswordBottomSheetV35 = groupInvitePasswordBottomSheetV3;
                                groupInvitePasswordBottomSheetV35.shareThirdParty("weixin", "com.tencent.mm", "group_wx_command_copy_click", groupInvitePasswordBottomSheetV35.getInvitePasswordParams().LJIILJJIL, new ALambdaS886S0100000_2(groupInvitePasswordBottomSheetV3, 255));
                                String str4 = C1848800y6N.LIZ;
                                C1848800y6N.LJJJLIIL("group_wx_invite_click", groupInvitePasswordBottomSheetV3.getInvitePasswordParams().LIZIZ, groupInvitePasswordBottomSheetV3.getInvitePasswordParams().LJIILJJIL);
                            }
                        }
                    }
                });
                return viewHolder;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                int i2;
                Intrinsics.checkNotNullParameter(holder, "holder");
                AbstractC1140420ffp channel = this.a.getInviteChannelList().get(i);
                holder.getClass();
                Intrinsics.checkNotNullParameter(channel, "channel");
                holder.itemView.setTag(channel);
                if (channel instanceof C1839140xqn) {
                    Drawable drawable = ContextCompat.getDrawable(holder.itemView.getContext(), channel.LIZIZ);
                    if (drawable != null) {
                        DrawableCompat.wrap(drawable);
                        drawable.mutate();
                        Context context = holder.itemView.getContext();
                        if (TiktokSkinHelper.isNightMode()) {
                            i2 = R.color.__res_0x7f0610f9;
                        } else {
                            i2 = R.color.__res_0x7f0610fa;
                        }
                        DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.x0v)).setImageDrawable(drawable);
                    }
                } else {
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.x0v)).setImageResource(channel.LIZIZ);
                }
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.x0w)).setText(channel.LIZJ);
            }
        };
        RecyclerView recyclerView = this.channelRecyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this.activity, 0, false));
        }
        RecyclerView recyclerView2 = this.channelRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(adapter);
        }
        RecyclerView recyclerView3 = this.channelRecyclerView;
        if (recyclerView3 != null) {
            final int iDp = (int) UExKt.dp(12);
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration(iDp) { // from class: X.08kC
                public final int a;
                public final int b = -1;

                {
                    this.a = iDp;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    int i;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getItemOffsets position ");
                    sb2.append(childAdapterPosition);
                    sb2.append(' ');
                    sb2.append(childAdapterPosition);
                    CrashlyticsWrapper.log("ActionItemDecoration", StringBuilderCache.release(sb2));
                    RecyclerView.Adapter adapter2 = parent.getAdapter();
                    if (adapter2 != null) {
                        itemCount = adapter2.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    if (childAdapterPosition < itemCount - 1) {
                        outRect.right = this.a;
                    }
                    if (childAdapterPosition == 0 && (i = this.b) != -1) {
                        outRect.left = i;
                    }
                }
            });
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS718S0100000_36(this, 1));
    }

    public final void setDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.dismissListener = onDismissListener;
    }

    public final void setFinishWithDone(boolean z) {
        this.finishWithDone = z;
    }

    private final int getChannelType(List<? extends AbstractC1140420ffp> list) {
        if (list.size() == 1) {
            return list.get(0).LIZ;
        }
        return 2;
    }

    public final void mobShareGroupClick(String str) {
        if (this.invitePasswordParams.LJIILL == 1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("to_user_id", "null");
            linkedHashMap.put("conversation_id", "null");
            linkedHashMap.put("enter_method", "group_invite_panel");
            linkedHashMap.put("enter_from", "chat_setting");
            linkedHashMap.put("platform", str);
            C1866710yZG.LJFF("im_group_friend_share_click", linkedHashMap);
        }
    }

    public final void mobShareEmojiClick(String str) {
        List<? extends SharePackage> list;
        SharePackage sharePackage;
        Bundle extras;
        C1839010xqa c1839010xqa = this.invitePasswordParams;
        if (c1839010xqa.LJIILL == 2 && (list = c1839010xqa.LJIIJJI) != null && (sharePackage = list.get(0)) != null && (extras = sharePackage.getExtras()) != null) {
            String string = extras.getString("author_id");
            long j = extras.getLong("emoji_resource_id");
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", "store_emoji_detail");
            c1849320y7D.LJIJJLI(j, "emoji_set_id");
            c1849320y7D.LJJIFFI("emoji_author_id", string);
            c1849320y7D.LJJIFFI("platform", str);
            c1849320y7D.LJJIFFI("enter_method", "click_share_button");
            C1866710yZG.LJFF("share_emoji", c1849320y7D.builder());
        }
    }

    public final void realClipToBoard(final String str) {
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            CrashlyticsWrapper.log(4, "GroupInvitePasswordBottomSheetV2", "innerClipToBoard not in main thread");
            RecyclerView recyclerView = this.channelRecyclerView;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0xqy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.realClipToBoard(str);
                    }
                });
                return;
            }
            return;
        }
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null && !activityLJ.isFinishing()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("innerClipToBoard:");
            sb.append(str);
            CrashlyticsWrapper.log(4, "GroupInvitePasswordBottomSheetV2", StringBuilderCache.release(sb));
            try {
                TMClipboardSuiteAbWrapper.setPrimaryClip((ClipboardManager) activityLJ.getSystemService("clipboard"), TokenCert.Companion.with("bpea-im_group_invite_password_bottom_sheet"), ClipData.newPlainText("", str));
                return;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.dis6.di.gro20", "rea1cli1tboa", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                this.failReason = "get_token_copy_fail";
                CrashlyticsWrapper.logException(e);
                return;
            }
        }
        this.failReason = "get_token_copy_fail";
    }

    private final String splitPassword(String str) {
        int length;
        String strSubstring;
        String strSubstring2;
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strSubstring3 = null;
        if ((length / 2) % 2 == 1) {
            StringBuilder sb = StringBuilderCache.get();
            if (str != null) {
                strSubstring2 = str.substring(0, (str.length() / 2) + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            } else {
                strSubstring2 = null;
            }
            sb.append(strSubstring2);
            sb.append('\n');
            if (str != null) {
                strSubstring3 = str.substring((str.length() / 2) + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            }
            sb.append(strSubstring3);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        if (str != null) {
            strSubstring = str.substring(0, str.length() / 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        sb2.append(strSubstring);
        sb2.append('\n');
        if (str != null) {
            strSubstring3 = str.substring(str.length() / 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        }
        sb2.append(strSubstring3);
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindPassword(com.ss.android.ugc.aweme.im.group.api.model.dispatch.PasswordDetail r8) {
        /*
            r7 = this;
            java.lang.Long r0 = r8.getLocalUpdateTimeMs()
            if (r0 == 0) goto L82
            java.lang.Long r0 = r8.getLocalUpdateTimeMs()
            r5 = 0
            if (r0 == 0) goto L82
            long r1 = r0.longValue()
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L82
            android.content.Context r1 = r7.getContext()
            r0 = 2131836935(0x7f114007, float:1.930705E38)
            java.lang.String r4 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            java.lang.Long r0 = r8.getLocalUpdateTimeMs()
            if (r0 == 0) goto L7f
            long r2 = r0.longValue()
        L30:
            java.lang.Long r0 = r8.getExpireIntervalMs()
            if (r0 == 0) goto L3a
            long r5 = r0.longValue()
        L3a:
            long r2 = r2 + r5
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat
            java.util.Locale r0 = java.util.Locale.getDefault()
            r1.<init>(r4, r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.lang.String r4 = r1.format(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r3 = r7.expirationDateTv
            if (r3 == 0) goto L64
            android.content.Context r2 = r7.getContext()
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 0
            r1[r0] = r4
            r0 = 2131838478(0x7f11460e, float:1.931018E38)
            java.lang.String r0 = r2.getString(r0, r1)
            r3.setText(r0)
        L64:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r7.passwordTextView
            if (r1 == 0) goto L73
            java.lang.String r0 = r8.getDesc()
            java.lang.String r0 = r7.splitPassword(r0)
            r1.setText(r0)
        L73:
            java.lang.String r1 = r8.getDesc()
            java.lang.String r0 = r8.getToken()
            r7.clipToBoard(r1, r0)
            return
        L7f:
            r2 = 0
            goto L30
        L82:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r7.expirationDateTv
            if (r0 == 0) goto L64
            X.C1707880uR5.LIZLLL(r0)
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.GroupInvitePasswordBottomSheetV3.bindPassword(com.ss.android.ugc.aweme.im.group.api.model.dispatch.PasswordDetail):void");
    }

    private final PasswordDetail getPasswordDetailFromLocal(String str, int i) {
        try {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_CHAT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPasswordDetailFromLocal groupId is ");
            sb.append(str);
            sb.append(' ');
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return (PasswordDetail) GsonUtil.LJ(PasswordDetail.class, C505200Jkp.LIZ(i, str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.dis6.di.gro20", "gpas2detfloc", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LJI(e);
            return null;
        }
    }

    public final void clipToBoard(String str, String str2) {
        String str3;
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null && !activityLJ.isFinishing()) {
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            realClipToBoard(str3);
            if (((Number) IMGroupTokenMigrateSetting.LIZ.getValue()).intValue() != 0) {
                IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
                if (str == null) {
                    str = "";
                }
                proxy.saveShareCommandToSp(str);
                return;
            }
            IIMMainProxy proxy2 = C1754270vdu.LIZ().getProxy();
            if (str2 == null) {
                str2 = "";
            }
            proxy2.saveShareCommandToSp(str2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GroupInvitePasswordBottomSheetV3(FragmentActivity activity, C1839010xqa invitePasswordParams, List<? extends AbstractC1140420ffp> inviteChannelList) {
        super(activity, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(invitePasswordParams, "invitePasswordParams");
        Intrinsics.checkNotNullParameter(inviteChannelList, "inviteChannelList");
        this.activity = activity;
        this.invitePasswordParams = invitePasswordParams;
        this.inviteChannelList = inviteChannelList;
        this.failReason = "";
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(1000L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.rotationAnimator = rotateAnimation;
    }

    public final void shareThirdParty(String str, String str2, String str3, Map<String, String> map, Function1<? super Boolean, Unit> function1) {
        List<? extends SharePackage> list;
        SharePackage sharePackage;
        String str4;
        boolean zIsInstalledApp = ToolUtils.isInstalledApp(getMContext(), str2);
        if (zIsInstalledApp) {
            C1754270vdu.LIZ().getProxy().shareToTargetChannel(getMContext(), str);
        }
        function1.invoke(Boolean.valueOf(zIsInstalledApp));
        C1839010xqa c1839010xqa = this.invitePasswordParams;
        int i = c1839010xqa.LJIILL;
        if (i == 1) {
            String str5 = C1848800y6N.LIZ;
            String str6 = c1839010xqa.LIZIZ;
            if (zIsInstalledApp) {
                str4 = "success";
            } else {
                str4 = "fail";
            }
            C1848800y6N.LJJJLL(str3, str6, isHost(), map, str4, null);
            return;
        }
        if (i != 2 || (list = c1839010xqa.LJIIJJI) == null || (sharePackage = list.get(0)) == null) {
            return;
        }
        String str7 = C1848800y6N.LIZ;
        Bundle extras = sharePackage.getExtras();
        String string = extras.getString("enter_from");
        long j = extras.getLong("emoji_resource_id");
        String string2 = extras.getString("author_id");
        String string3 = extras.getString("click_button");
        String string4 = extras.getString("enter_method");
        String string5 = extras.getString("chat_type");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", string);
        c1849320y7D.LJIJJLI(j, "emoji_set_id");
        c1849320y7D.LJJIFFI("emoji_author_id", string2);
        c1849320y7D.LJJIFFI("platform", string3);
        c1849320y7D.LJJIFFI("chat_type", string5);
        c1849320y7D.LJJIFFI("enter_method", string4);
        c1849320y7D.LJJIFFI("share_mode", "token");
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, "chat");
        C1866710yZG.LJFF("share_emoji_success", c1849320y7D.builder());
    }
}
