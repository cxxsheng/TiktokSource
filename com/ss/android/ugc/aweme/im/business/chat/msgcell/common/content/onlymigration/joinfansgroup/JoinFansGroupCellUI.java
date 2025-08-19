package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.joinfansgroup;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MTK;
import X.C0MXR;
import X.C0MYS;
import X.C0MZ8;
import X.C1008460cEz;
import X.C1719280ujT;
import X.C1723250ups;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C20433414qf;
import X.C555440Ljf;
import X.InterfaceC581950MlK;
import Y.ACallableS2S1001000_34;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.IMFansGroupCardHideSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.model.JoinFansGroupContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent;
import com.ss.android.ugc.aweme.im.sdk.components.panel.BaseChatPanelComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.CardEntryResponse;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.views.InterceptTouchConstraintLayout;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class JoinFansGroupCellUI extends AbsCellUI<JoinFansGroupState> implements Observer<ChatRoomState>, WeakHandler.IHandler {
    public static final C1723250ups Companion = new Object() { // from class: X.0ups
    };
    public final C0MZ8 alphaAnimTouchHandle;
    public JoinFansGroupContent content;
    public Message currentMessage;
    public AvatarImageView groupAvatar;
    public int groupCount;
    public boolean isSelfMessage;
    public IMUser localUser;
    public final WeakHandler mWeakHandler;
    public IMUser mineUser;
    public InterceptTouchConstraintLayout rootView;
    public DmtTextView subTitleTextView;
    public DmtTextView titleTextView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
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

    public JoinFansGroupCellUI() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "JoinFansGroupCellUI_<init>_mWeakHandler");
        this.mWeakHandler = weakHandler;
        this.alphaAnimTouchHandle = new C0MZ8();
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(JoinFansGroupCellLogic.class);
        }
        return null;
    }

    public final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 30);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(this);
        }
    }

    private final BaseChatPanelComponent.BaseChatLiveData getPanelComponentOrRipsRootComponentLiveData() {
        BaseChatPanelComponent.BaseChatLiveData baseChatLiveData;
        LiveDataComponent liveDataComponent = (LiveDataComponent) getComponent(BaseChatPanelComponent.class);
        if (liveDataComponent != null && (baseChatLiveData = (BaseChatPanelComponent.BaseChatLiveData) liveDataComponent.LJIJ()) != null) {
            return baseChatLiveData;
        }
        LiveDataComponent liveDataComponent2 = (LiveDataComponent) getComponent(C1719280ujT.class);
        if (liveDataComponent2 == null) {
            return null;
        }
        return (BaseChatPanelComponent.BaseChatLiveData) liveDataComponent2.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        JoinFansGroupContent joinFansGroupContent = this.content;
        String conversationId = null;
        if ((joinFansGroupContent instanceof JoinFansGroupContent) && joinFansGroupContent != null && joinFansGroupContent.getType() == 11000) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            SessionInfo mSessionInfo = getMSessionInfo();
            if (mSessionInfo != null) {
                conversationId = mSessionInfo.getConversationId();
            }
            C1866710yZG.LJFF("invite_join_group_card_show", MapsKt__MapsKt.mapOf(TuplesKt.to("group_type", ConversationExtKt.LJJJLZIJ(c20433414qfLIZ.LJII(conversationId))), TuplesKt.to("show_type", "invite_join_group")));
        }
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    private final void onChatRoomStateChange(ChatRoomState chatRoomState) {
        boolean z;
        InterceptTouchConstraintLayout interceptTouchConstraintLayout = this.rootView;
        if (interceptTouchConstraintLayout != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchConstraintLayout.setIntercept(z);
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        onChatRoomStateChange(t2);
    }

    private final void bindForFan(C0MTK c0mtk) throws Resources.NotFoundException {
        IMUser singleChatFromUser;
        this.groupCount = C1754050vdY.LJ().LJIIL(c0mtk.LIZ.getConversationId());
        SessionInfo mSessionInfo = getMSessionInfo();
        if (mSessionInfo != null) {
            singleChatFromUser = mSessionInfo.getSingleChatFromUser();
        } else {
            singleChatFromUser = null;
        }
        bindSingleChatUser(singleChatFromUser, getMMine());
    }

    private final void bindForGroupOwner(Conversation conversation) {
        DmtTextView dmtTextView = this.titleTextView;
        if (dmtTextView != null) {
            dmtTextView.setText("邀请粉丝进群");
        }
        DmtTextView dmtTextView2 = this.subTitleTextView;
        if (dmtTextView2 != null) {
            dmtTextView2.setText("想要群活跃，快试试邀请更多粉丝进群吧~");
        }
        UrlModel urlModelLJJII = C1754270vdu.LIZLLL().LJJII(conversation);
        C555440Ljf c555440Ljf = new C555440Ljf(this.groupAvatar);
        c555440Ljf.LIZ.setUrlModel(urlModelLJJII);
        c555440Ljf.LIZ("cause_JoinFansGroupViewHolder");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
    }

    private final void updateContentBg(Message message) {
        if (message == null) {
            return;
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
        }
        DmtTextView dmtTextView = this.titleTextView;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
        }
        DmtTextView dmtTextView2 = this.subTitleTextView;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(android.os.Message message) {
        Integer numValueOf;
        CardEntryResponse cardEntryResponse = null;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null && numValueOf.intValue() == 2080) {
            try {
                Object obj = message.obj;
                if (obj instanceof CardEntryResponse) {
                    cardEntryResponse = (CardEntryResponse) obj;
                }
                addCreatorFansGroupCard(cardEntryResponse);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.joinfansgroup.JoinFansGroupCellUI", "hms", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("JoinFansGroupViewHolder", e.toString());
            }
        }
    }

    private final void addCreatorFansGroupCard(CardEntryResponse cardEntryResponse) throws Resources.NotFoundException {
        int iIntValue;
        Integer numLJJLIIIJLJLI;
        Integer numLJJLIIIJLJLI2;
        HashMap<String, String> localMap;
        String subtitle;
        String title;
        SessionInfo mSessionInfo = getMSessionInfo();
        String conversationId = null;
        if (mSessionInfo != null && (localMap = mSessionInfo.getLocalMap()) != null) {
            if (cardEntryResponse != null) {
                subtitle = cardEntryResponse.getSubtitle();
            } else {
                subtitle = null;
            }
            localMap.put("msg_local_invite_fans_group_subtitle", subtitle);
            if (cardEntryResponse != null) {
                title = cardEntryResponse.getTitle();
            } else {
                title = null;
            }
            localMap.put("msg_local_invite_fansgroup_title", title);
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        SessionInfo mSessionInfo2 = getMSessionInfo();
        if (mSessionInfo2 != null) {
            conversationId = mSessionInfo2.getConversationId();
        }
        int iIntValue2 = 0;
        if (cardEntryResponse != null && (numLJJLIIIJLJLI2 = cardEntryResponse.LJJLIIIJLJLI()) != null) {
            iIntValue = numLJJLIIIJLJLI2.intValue();
        } else {
            iIntValue = 0;
        }
        c1754050vdYLJ.LJL(iIntValue, conversationId);
        if (cardEntryResponse != null && (numLJJLIIIJLJLI = cardEntryResponse.LJJLIIIJLJLI()) != null) {
            iIntValue2 = numLJJLIIIJLJLI.intValue();
        }
        this.groupCount = iIntValue2;
        bindSingleChatUser(this.localUser, this.mineUser);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void logOnlyOnceWhenAttachToWindow(Message message) {
        String secUid;
        String conversationId;
        String uid;
        Intrinsics.checkNotNullParameter(message, "message");
        super.logOnlyOnceWhenAttachToWindow(message);
        JoinFansGroupContent joinFansGroupContent = this.content;
        Integer numValueOf = null;
        if ((joinFansGroupContent instanceof JoinFansGroupContent) && joinFansGroupContent != null && joinFansGroupContent.getType() == 11000) {
            return;
        }
        WeakHandler weakHandler = this.mWeakHandler;
        IMUser iMUser = this.localUser;
        if (iMUser != null) {
            secUid = iMUser.getSecUid();
        } else {
            secUid = null;
        }
        ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
        C1008460cEz.LIZIZ().LIZ(weakHandler, new ACallableS2S1001000_34(secUid, 0), 2080);
        SessionInfo mSessionInfo = getMSessionInfo();
        if (mSessionInfo != null) {
            conversationId = mSessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        IMUser iMUser2 = this.localUser;
        if (iMUser2 != null) {
            uid = iMUser2.getUid();
        } else {
            uid = null;
        }
        IMUser iMUser3 = this.localUser;
        if (iMUser3 != null) {
            numValueOf = Integer.valueOf(iMUser3.getFollowStatus());
        }
        C1854550yFe.LLFF(conversationId, uid, String.valueOf(numValueOf));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.groupAvatar = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.avatar);
        this.rootView = (InterceptTouchConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.root_view);
        this.subTitleTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.uvg);
        this.titleTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.title);
        setOnClickListener();
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        BaseChatPanelComponent.BaseChatLiveData panelComponentOrRipsRootComponentLiveData = getPanelComponentOrRipsRootComponentLiveData();
        if (panelComponentOrRipsRootComponentLiveData != null) {
            LiveData liveData = (LiveData) panelComponentOrRipsRootComponentLiveData.LIZ.getValue();
            Object context = getItemView().getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            liveData.observe((LifecycleOwner) context, new AObjectS171S0100000_34(this, 66));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1957, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void bindSingleChatUser(IMUser iMUser, IMUser iMUser2) throws Resources.NotFoundException {
        Boolean boolValueOf;
        int i;
        ViewGroup.LayoutParams layoutParams;
        Context context;
        ViewGroup.LayoutParams layoutParams2;
        Context context2;
        String string;
        HashMap<String, String> localMap;
        String string2;
        HashMap<String, String> localMap2;
        this.localUser = iMUser;
        this.mineUser = iMUser2;
        UrlModel avatarThumb = null;
        if (iMUser != null) {
            boolValueOf = Boolean.valueOf(iMUser.isBlocked());
        } else {
            boolValueOf = null;
        }
        if (((Boolean) IMFansGroupCardHideSettings.LIZ.getValue()).booleanValue()) {
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                contentView.setVisibility(8);
                return;
            }
            return;
        }
        if (this.groupCount > 0 && Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            DmtTextView dmtTextView = this.subTitleTextView;
            if (dmtTextView != null) {
                SessionInfo mSessionInfo = getMSessionInfo();
                if (mSessionInfo == null || (localMap2 = mSessionInfo.getLocalMap()) == null || (string2 = localMap2.get("msg_local_invite_fans_group_subtitle")) == null) {
                    string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114367);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                }
                dmtTextView.setText(string2);
            }
            DmtTextView dmtTextView2 = this.titleTextView;
            if (dmtTextView2 != null) {
                SessionInfo mSessionInfo2 = getMSessionInfo();
                if (mSessionInfo2 == null || (localMap = mSessionInfo2.getLocalMap()) == null || (string = localMap.get("msg_local_invite_fansgroup_title")) == null) {
                    string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114368);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                dmtTextView2.setText(string);
            }
            DmtTextView dmtTextView3 = this.titleTextView;
            if (dmtTextView3 != null && (layoutParams2 = dmtTextView3.getLayoutParams()) != null) {
                DmtTextView dmtTextView4 = this.titleTextView;
                if (dmtTextView4 != null) {
                    context2 = dmtTextView4.getContext();
                } else {
                    context2 = null;
                }
                layoutParams2.height = (int) UIUtils.dip2Px(context2, 21.0f);
                layoutParams2.width = -2;
            }
            DmtTextView dmtTextView5 = this.subTitleTextView;
            if (dmtTextView5 != null) {
                dmtTextView5.setVisibility(0);
            }
        } else {
            Resources resources = C1740710vI2.LIZJ().getResources();
            if (iMUser != null && iMUser.getGender() == 2) {
                i = R.string.__res_0x7f113ff6;
            } else {
                i = R.string.__res_0x7f113ffa;
            }
            String string3 = resources.getString(i);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113f34, string3);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            DmtTextView dmtTextView6 = this.titleTextView;
            if (dmtTextView6 != null) {
                dmtTextView6.setText(string4);
            }
            DmtTextView dmtTextView7 = this.titleTextView;
            if (dmtTextView7 != null && (layoutParams = dmtTextView7.getLayoutParams()) != null) {
                layoutParams.height = -2;
                DmtTextView dmtTextView8 = this.titleTextView;
                if (dmtTextView8 != null) {
                    context = dmtTextView8.getContext();
                } else {
                    context = null;
                }
                layoutParams.width = (int) UIUtils.dip2Px(context, 179.0f);
            }
            DmtTextView dmtTextView9 = this.subTitleTextView;
            if (dmtTextView9 != null) {
                dmtTextView9.setVisibility(8);
            }
        }
        C555440Ljf c555440Ljf = new C555440Ljf(this.groupAvatar);
        IMUser iMUser3 = this.localUser;
        if (iMUser3 != null) {
            avatarThumb = iMUser3.getAvatarThumb();
        }
        c555440Ljf.LIZ.setUrlModel(avatarThumb);
        c555440Ljf.LIZ("cause_JoinFansGroupViewHolder2");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((JoinFansGroupState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(JoinFansGroupState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        boolean z;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this);
        }
        JoinFansGroupContent joinFansGroupContent = this.content;
        if (joinFansGroupContent != null && joinFansGroupContent.getType() == 11000) {
            z = true;
        } else {
            z = false;
        }
        C0MXR<?> c0mxr = null;
        String conversationId = null;
        if (z) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            SessionInfo mSessionInfo = getMSessionInfo();
            if (mSessionInfo != null) {
                conversationId = mSessionInfo.getConversationId();
            }
            bindForGroupOwner(c20433414qfLIZ.LJII(conversationId));
            return;
        }
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.JoinFansGroupData");
        bindForFan((C0MTK) c0mxr);
    }
}
