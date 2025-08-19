package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupguideaftercreate;

import X.C05I4;
import X.C0FF8;
import X.C0MWH;
import X.C0MXR;
import X.C1714980ucX;
import X.C1723450uqC;
import X.C1735980vAP;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1749660vWT;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1831510xeU;
import X.C1838840xqJ;
import X.C1839270xr0;
import X.C1845650y1I;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C1GP6;
import X.C1GP7;
import X.C398470Fd4;
import X.C573520MUp;
import X.InterfaceC1720860um1;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS129S0200000_36;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupguideaftercreate.FansGroupGuideAfterCreateCellUI;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.KeyWordAnimateViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SetUpGroupInvitePasswordContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFansResponse;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.resource.DEmojiConfig;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.view.DmtStatusViewDialog;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IImGroupService;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS12S1500000_34;
import kotlin.jvm.internal.ALambdaS27S1400000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FansGroupGuideAfterCreateCellUI extends AbsCellUI<FansGroupGuideAfterCreateState> {
    public static final C1749660vWT Companion = new Object() { // from class: X.0vWT
    };
    public SetUpGroupInvitePasswordContent content;
    public String conversationId;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C573520MUp item;
    public C573520MUp itemData;
    public DmtTextView quickInviteBtn;
    public DmtTextView subTitleView;
    public DmtTextView titleView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(FansGroupGuideAfterCreateCellLogic.class);
        }
        return null;
    }

    private final String getTitleText() {
        String conversationId;
        SessionInfo sessionInfo;
        C573520MUp c573520MUp = this.itemData;
        if (c573520MUp != null && (sessionInfo = c573520MUp.LJI) != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII != null) {
            ConversationExtKt.LLIIIZ(conversationLJII);
        }
        String string = getItemView().getContext().getString(R.string.__res_0x7f11424c);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final void initEvents() {
        DmtTextView dmtTextView = this.quickInviteBtn;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2408));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.kdf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2409));
    }

    private final void preloadRecommendFans() {
        final DmtStatusViewDialog dmtStatusViewDialog;
        Activity activity;
        Context context = getItemView().getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            dmtStatusViewDialog = new DmtStatusViewDialog(activity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtStatusViewDialog);
        } else {
            dmtStatusViewDialog = null;
        }
        C1831510xeU.LIZJ(ChatRoomApiUtil.LIZ.getInviteFansList(3), new ApiObserver<RecommendFansResponse>() { // from class: X.0vWR
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZIZ(ApiObserver.ErrorType errorType) {
                this.showError(null, dmtStatusViewDialog);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                this.showError(null, dmtStatusViewDialog);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(RecommendFansResponse recommendFansResponse) {
                String str;
                RecommendFansResponse recommendFansResponse2 = recommendFansResponse;
                DmtStatusViewDialog dmtStatusViewDialog2 = dmtStatusViewDialog;
                if (dmtStatusViewDialog2 != null) {
                    dmtStatusViewDialog2.dismiss();
                }
                if (recommendFansResponse2 != null && recommendFansResponse2.status_code == 0) {
                    this.enterChooseContact(recommendFansResponse2);
                    return;
                }
                FansGroupGuideAfterCreateCellUI fansGroupGuideAfterCreateCellUI = this;
                if (recommendFansResponse2 != null) {
                    str = recommendFansResponse2.status_msg;
                } else {
                    str = null;
                }
                fansGroupGuideAfterCreateCellUI.showError(str, dmtStatusViewDialog);
            }
        }, null);
    }

    public final void enterFullPageAddMember() {
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null) {
            return;
        }
        EnterRelationParams.V2.getClass();
        EnterRelationParams enterRelationParams = EnterRelationParams.Companion.LIZ(4, null).LIZ;
        enterRelationParams.F = "FansGroupGuideAfterCreateViewHolder";
        enterRelationParams.C = 1;
        enterRelationParams.A = this.conversationId;
        enterRelationParams.D = 220;
        C1754270vdu.LJFF().startRelationSelectActivity(activityLJ, enterRelationParams);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.conversationId;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("card_type", "loyal_fans_invite");
        C1866710yZG.LJFF("fansgroup_guide_card_show", c1849320y7D.builder());
    }

    public final void quickInvite() {
        if (C1838840xqJ.LIZIZ.LIZJ().LJIIJ(C1723450uqC.LIZ().LJII(this.conversationId))) {
            C1745020vOz.LJII(getItemView().getContext(), R.string.__res_0x7f113f12, 0, 12);
            return;
        }
        C1GP6.LIZ(new C1GP7() { // from class: X.0Lra
            @Override // X.C1GP7
            public final void LIZLLL() {
            }

            @Override // X.C1GP7
            public final void LJ() {
            }

            @Override // X.C1GP7
            public final TimeUnit LIZJ() {
                return TimeUnit.HOURS;
            }

            @Override // X.C1GP7
            public final Long LIZ() {
                return 24L;
            }

            @Override // X.C1GP7
            public final boolean show() {
                this.LIZ.preloadRecommendFansNoLoyal();
                return false;
            }

            @Override // X.C1GP7
            public final Long LIZIZ() {
                return Long.MAX_VALUE;
            }

            @Override // X.C1GP7
            public final void onFail() {
                C1745020vOz.LJII(this.LIZ.getItemView().getContext(), R.string.__res_0x7f114349, 0, 12);
            }

            @Override // X.C1GP7
            public final String getKey() {
                String conversationId;
                SessionInfo sessionInfo;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FANSGROUP_INVITE_NEW_");
                C573520MUp c573520MUp = this.LIZ.item;
                if (c573520MUp == null || (sessionInfo = c573520MUp.LJI) == null || (conversationId = sessionInfo.getConversationId()) == null) {
                    conversationId = "";
                }
                sb.append(conversationId);
                return StringBuilderCache.release(sb);
            }

            @Override // X.C1GP7
            public final void LJFF(C1GPA storageModel) {
                Intrinsics.checkNotNullParameter(storageModel, "storageModel");
            }
        });
        String str = C1848800y6N.LIZ;
        C1848800y6N.LJJJJI(this.conversationId);
    }

    private final void setImages() {
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.kde);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.kdf);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.kdg);
        String strLJJIIJ = C1754270vdu.LIZLLL().LJJIIJ(C1723450uqC.LIZ().LJII(this.conversationId));
        if (remoteImageView != null) {
            C0MWH.LIZ(remoteImageView, strLJJIIJ, "FansGroupGuideAfterCreateViewHolder");
        }
        if (simpleDraweeView != null) {
            simpleDraweeView.setImageResource(R.drawable.im_icon_fansgroup_guide_plus);
            simpleDraweeView.setBackground(ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_bg_fans_group_guide_puls));
        }
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        if (simpleDraweeView != null) {
            simpleDraweeView.setVisibility(0);
        }
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public final void preloadRecommendFansNoLoyal() {
        FragmentActivity fragmentActivity;
        Boolean boolValueOf;
        Member member;
        Context context = getItemView().getContext();
        int role = 0;
        if (context != null) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (boolValueOf = Boolean.valueOf(C1839270xr0.LIZIZ.LJII(fragmentActivity, conversationLJII))) != null && !boolValueOf.booleanValue()) {
                EnterRelationParams.V2.getClass();
                EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(4, null);
                builderLIZ.LIZ.F = "FansGroupGuideAfterCreateViewHolder.preloadRecommendFansNoLoyal";
                if (conversationLJII != null && (member = conversationLJII.getMember()) != null) {
                    role = member.getRole();
                }
                EnterRelationParams enterRelationParams = builderLIZ.LIZ;
                enterRelationParams.C = role;
                enterRelationParams.A = this.conversationId;
                enterRelationParams.D = 220;
                C1754270vdu.LJFF().startRelationSelectActivity(context, enterRelationParams);
                return;
            }
            return;
        }
        C1745020vOz.LJIIIIZZ(null, "操作失败", 0, 12);
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    public final void enterChooseContact(RecommendFansResponse recommendFansResponse) {
        ImTask.callInBackground("FansGroupGuideAfterCreateViewHolder_enterChooseContact", new ACallableS129S0200000_36(this, recommendFansResponse, 3));
    }

    public final void inviteFrequency(final String str) {
        if (str == null) {
            return;
        }
        C1GP6.LIZ(new C1GP7() { // from class: X.0LrZ
            @Override // X.C1GP7
            public final void LIZLLL() {
            }

            @Override // X.C1GP7
            public final void LJ() {
            }

            @Override // X.C1GP7
            public final void onFail() {
            }

            @Override // X.C1GP7
            public final boolean show() {
                return true;
            }

            @Override // X.C1GP7
            public final TimeUnit LIZJ() {
                return TimeUnit.HOURS;
            }

            @Override // X.C1GP7
            public final Long LIZ() {
                return 24L;
            }

            @Override // X.C1GP7
            public final Long LIZIZ() {
                return Long.MAX_VALUE;
            }

            @Override // X.C1GP7
            public final String getKey() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FANSGROUP_INVITE_NEW_");
                sb.append(str);
                return StringBuilderCache.release(sb);
            }

            @Override // X.C1GP7
            public final void LJFF(C1GPA storageModel) {
                Intrinsics.checkNotNullParameter(storageModel, "storageModel");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
    }

    private final void tryShowAnimation(C573520MUp c573520MUp) {
        String conversationId;
        NextLiveData<InterfaceC1720860um1> nextLiveDataYk1;
        SessionInfo sessionInfo = c573520MUp.LJI;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        Intrinsics.checkNotNullExpressionValue(c1754050vdYLJ, "get(...)");
        if (C1845650y1I.LIZJ(c1754050vdYLJ, conversationId)) {
            DEmojiConfig dEmojiConfigLJI = IMResourceManager.LJI();
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            InteractiveLogicApi interactiveLogicApi = (InteractiveLogicApi) RipsDslKt.getRipsService(context, InteractiveLogicApi.class, RipsScene.ChatRoom);
            if (interactiveLogicApi != null && (dEmojiConfigLJI instanceof DEmojiConfig)) {
                interactiveLogicApi.play(new C1735980vAP(dEmojiConfigLJI));
            } else {
                KeyWordAnimateViewModel keyWordAnimateViewModelLIZ = C1714980ucX.LIZ(getItemView().getContext());
                if (keyWordAnimateViewModelLIZ != null && (nextLiveDataYk1 = keyWordAnimateViewModelLIZ.Yk1()) != null) {
                    nextLiveDataYk1.postValue(dEmojiConfigLJI);
                }
            }
            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
            Intrinsics.checkNotNullExpressionValue(c1754050vdYLJ2, "get(...)");
            C1845650y1I.LIZLLL(c1754050vdYLJ2, conversationId, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1919, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void showError(String str, DmtStatusViewDialog dmtStatusViewDialog) {
        if (dmtStatusViewDialog != null) {
            dmtStatusViewDialog.dismiss();
        }
        if (str == null) {
            str = getItemView().getContext().getString(R.string.__res_0x7f114529);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        C1745020vOz.LJIIIIZZ(getItemView().getContext(), str, 0, 12);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((FansGroupGuideAfterCreateState) c05i4, i, (List<? extends Object>) list);
    }

    public final void sendInviteCard(Context context, List<String> list, String str) {
        IImGroupService groupService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getGroupService();
        Intrinsics.checkNotNull(str);
        groupService.LJJJJJL(0, str, list, true);
        DuxToast.showText(context, "邀请已发送");
    }

    public final void logInvite(String cid, int i, int i2) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        new C1854550yFe();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(cid);
        HashMap map = new HashMap();
        map.put("add_cnt", String.valueOf(i));
        map.put("conversation_id", cid);
        map.put("invite_cnt", String.valueOf(i2));
        map.put("group_type", ConversationExtKt.LJJJLZIJ(conversationLJII));
        map.put("enter_method", "guide_card");
        map.put("previous_page", "chat");
        C1866710yZG.LJFF("group_add_complete_click", map);
    }

    public void onBindState(FansGroupGuideAfterCreateState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C573520MUp c573520MUp;
        C0MXR<?> c0mxr2;
        String conversationId;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C0MXR<?> c0mxr3 = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C573520MUp) {
            c573520MUp = (C573520MUp) c0mxr;
        } else {
            c573520MUp = null;
        }
        this.itemData = c573520MUp;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 != null) {
            c0mxr2 = cellInteractLIZ2.b;
        } else {
            c0mxr2 = null;
        }
        Intrinsics.checkNotNull(c0mxr2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.InviteData");
        this.item = (C573520MUp) c0mxr2;
        SetUpGroupInvitePasswordContent setUpGroupInvitePasswordContent = this.content;
        if (setUpGroupInvitePasswordContent != null) {
            conversationId = setUpGroupInvitePasswordContent.getConversationId();
        } else {
            conversationId = null;
        }
        this.conversationId = conversationId;
        this.titleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.kec);
        this.subTitleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.keb);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.ke2);
        this.quickInviteBtn = dmtTextView;
        if (dmtTextView != null) {
            dmtTextView.setText(getItemView().getContext().getString(R.string.__res_0x7f11424f));
        }
        DmtTextView dmtTextView2 = this.titleView;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(getTitleText());
        }
        DmtTextView dmtTextView3 = this.subTitleView;
        if (dmtTextView3 != null) {
            dmtTextView3.setText(getItemView().getContext().getString(R.string.__res_0x7f114251));
        }
        setImages();
        initEvents();
        CellInteract cellInteractLIZ3 = getMHolderContext().LIZ();
        if (cellInteractLIZ3 != null) {
            c0mxr3 = cellInteractLIZ3.b;
        }
        Intrinsics.checkNotNull(c0mxr3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.InviteData");
        tryShowAnimation((C573520MUp) c0mxr3);
    }

    public final void inviteMemberDirectly(Context context, final List<? extends IMContact> list, final String str, final BottomSheetDialog bottomSheetDialog, final Function3<? super CheckMsgInfo, ? super IMError, ? super List<? extends Member>, Unit> function3) {
        C398470Fd4.LIZIZ(context, str, new Runnable() { // from class: X.0FaN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NumberFormatException {
                long j;
                IImGroupService groupService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getGroupService();
                AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(str);
                List<IMContact> list2 = list;
                final Function3<CheckMsgInfo, IMError, List<? extends Member>, Unit> function32 = function3;
                final BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
                addGroupMemberParams.LIZ(C1836420xmP.LIZ(6, C568800MCl.LIZLLL(), null));
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (IMContact iMContact : list2) {
                    Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                    String uid = ((IMUser) iMContact).getUid();
                    if (uid != null) {
                        j = Long.parseLong(uid);
                    } else {
                        j = 0;
                    }
                    arrayList.add(Long.valueOf(j));
                }
                addGroupMemberParams.LIZJ(arrayList);
                addGroupMemberParams.LJII("FansGroupGuideAfterCreateViewHolder");
                addGroupMemberParams.LJI = new IRequestListener2<List<? extends Member>>() { // from class: X.0FaL
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        C1835800xlP.LJ(C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true), iMError);
                        BottomSheetDialog bottomSheetDialog3 = bottomSheetDialog2;
                        if (bottomSheetDialog3 != null) {
                            bottomSheetDialog3.dismiss();
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.im.core.client.callback.IRequestListener2
                    public final void onSuccessWithInfo(List<? extends Member> list3, IMError iMError) {
                        String checkMsg;
                        if (iMError != null) {
                            checkMsg = iMError.getCheckMsg();
                        } else {
                            checkMsg = null;
                        }
                        function32.invoke(GsonUtil.LJ(CheckMsgInfo.class, checkMsg), iMError, list3);
                    }
                };
                groupService.LJIIIIZZ(addGroupMemberParams);
            }
        });
    }

    public final void parseCheckMsg(Context context, String str, CheckMsgInfo checkMsgInfo, List<String> list, List<String> list2, BottomSheetDialog bottomSheetDialog) throws Resources.NotFoundException {
        Integer statusCode;
        String string;
        if (list.isEmpty()) {
            return;
        }
        Integer statusCode2 = checkMsgInfo.getStatusCode();
        if (statusCode2 != null && statusCode2.intValue() == 7508) {
            IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getGroupService().LJ(context, "当前群聊人数过多，为避免打扰，需对方同意后才能进入群聊", new ALambdaS27S1400000_34((List) list, (List<String>) this, (FansGroupGuideAfterCreateCellUI) str, (String) context, (Context) bottomSheetDialog, (BottomSheetDialog) 2));
            return;
        }
        Integer statusCode3 = checkMsgInfo.getStatusCode();
        if ((statusCode3 == null || statusCode3.intValue() != 7511) && ((statusCode = checkMsgInfo.getStatusCode()) == null || statusCode.intValue() != 7504)) {
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
                return;
            }
            return;
        }
        List<IMUser> invalidMembers = checkMsgInfo.getInvalidMembers();
        if (invalidMembers != null) {
            StringBuilder sb = new StringBuilder();
            for (IMUser iMUser : invalidMembers) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = iMUser.getUid();
                c0ff8.LIZ.LIZIZ = iMUser.getSecUid();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "GroupMemberAdd-parseCheckMsg";
                IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam);
                if (iMUserLJJIFFI != null) {
                    sb.append(iMUserLJJIFFI.getDisplayName());
                    sb.append("、");
                } else {
                    sb.append(iMUser.getDisplayName());
                    sb.append("、");
                }
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1);
            }
            if (invalidMembers.size() > 1) {
                string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114128, sb.toString(), Integer.valueOf(invalidMembers.size()));
            } else {
                string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114127, sb.toString());
            }
            Intrinsics.checkNotNull(string);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(invalidMembers, 10));
            Iterator<T> it = invalidMembers.iterator();
            while (it.hasNext()) {
                String uidS = ((IMContact) it.next()).getUidS();
                if (uidS == null) {
                    uidS = "";
                }
                arrayList.add(uidS);
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList2.addAll(list2);
            IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getGroupService().LJ(context, string, new ALambdaS12S1500000_34((List) arrayList2, (List<String>) str, (String) context, (Context) this, (FansGroupGuideAfterCreateCellUI) bottomSheetDialog, (BottomSheetDialog) list2, (List<String>) 1));
        }
    }
}
