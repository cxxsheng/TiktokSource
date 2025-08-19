package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupnotice;

import X.C05I4;
import X.C1736770vBg;
import X.C1740710vI2;
import X.C1854550yFe;
import X.C2234501CQz;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.im.core.api.exp.ImAddOrUpdateMsgOptExperiment;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemNoticeMobHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupNoticeCellUI extends AbsCellUI<GroupNoticeState> implements Observer<ChatRoomState> {
    public GroupNoticeContent content;
    public Message message;
    public SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        String enterFromForMob;
        String conversationId;
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
        GroupNoticeContent groupNoticeContent = this.content;
        if (groupNoticeContent != null) {
            int type = groupNoticeContent.getType();
            String str = "";
            if (type != 225) {
                switch (type) {
                    case 100122:
                        C1854550yFe.LJLJJLL("admin");
                        break;
                    case 100123:
                        C1854550yFe.LJLJJLL("announce");
                        break;
                }
            } else {
                SessionInfo sessionInfo = this.sessionInfo;
                if (sessionInfo == null || (enterFromForMob = sessionInfo.getEnterFromForMob()) == null) {
                    enterFromForMob = "";
                }
                C1854550yFe.LJJJLL(enterFromForMob, "show");
            }
            Message message = this.message;
            if (message != null && (conversationId = message.getConversationId()) != null) {
                str = conversationId;
            }
            reportTemplateKeyShowEvent(groupNoticeContent, str);
        }
        Message message2 = this.message;
        if (message2 != null && CommonExtKt.LJI(message2)) {
            C1854550yFe.LJLLJ(this.message, this.sessionInfo);
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        onChatRoomStateChange(t2);
    }

    private final void onChatRoomStateChange(ChatRoomState chatRoomState) {
        InterceptTouchLinearLayout interceptTouchLinearLayout;
        boolean z;
        View mMyView = getMMyView();
        if ((mMyView instanceof InterceptTouchLinearLayout) && (interceptTouchLinearLayout = (InterceptTouchLinearLayout) mMyView) != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchLinearLayout.setIntercept(z);
        }
    }

    private final void reportTemplateKeyShowEvent(GroupNoticeContent groupNoticeContent, String str) {
        Message message = this.message;
        if (message != null) {
            SystemNoticeMobHelper.LJ(message, groupNoticeContent, new ALambdaS138S1100000_13(groupNoticeContent, str, 11));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1961, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((GroupNoticeState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(GroupNoticeState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        NoticeCellLogic noticeCellLogic;
        boolean zContainsKey;
        Boolean boolValueOf;
        String conversationId;
        Map<String, String> map;
        Map<String, String> localExt;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.content = state.getContent();
        this.message = state.getMessage();
        this.sessionInfo = state.getSessionInfo();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this);
        }
        GroupNoticeContent groupNoticeContent = this.content;
        if (groupNoticeContent != null) {
            Message message = state.getMessage();
            boolean zContainsKey2 = false;
            if (message != null && (ext = message.getExt()) != null) {
                zContainsKey = ext.containsKey("group_notice_show");
            } else {
                zContainsKey = false;
            }
            groupNoticeContent.setHasShow(zContainsKey);
            if (!groupNoticeContent.getHasShow() && ImAddOrUpdateMsgOptExperiment.LIZ()) {
                Message message2 = state.getMessage();
                if (message2 != null && (localExt = message2.getLocalExt()) != null) {
                    zContainsKey2 = localExt.containsKey("group_notice_show");
                }
                groupNoticeContent.setHasShow(zContainsKey2);
            }
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            String conversationId2 = null;
            if (cellInteractLIZ != null) {
                boolValueOf = Boolean.valueOf(cellInteractLIZ.isWallpaperFinalSet());
            } else {
                boolValueOf = null;
            }
            int iLJI = MessageViewHelper.LJI(getItemView().getContext(), Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
            Message message3 = state.getMessage();
            if (message3 != null) {
                conversationId = message3.getConversationId();
            } else {
                conversationId = null;
            }
            String noticeText = groupNoticeContent.getNoticeText(conversationId);
            int type = groupNoticeContent.getType();
            if (type != 100127) {
                if (type != 100131) {
                    switch (type) {
                        case 100121:
                            StateHelper stateHelper = StateHelper.LIZ;
                            InterfaceC581950MlK mHolderContext = getMHolderContext();
                            String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114196);
                            int type2 = groupNoticeContent.getType();
                            Message message4 = state.getMessage();
                            if (message4 != null) {
                                conversationId2 = message4.getConversationId();
                            }
                            stateHelper.getClass();
                            StateHelper.LJIJJLI(mHolderContext, noticeText, string, groupNoticeContent, type2, conversationId2, iLJI);
                            break;
                        case 100122:
                            StateHelper stateHelper2 = StateHelper.LIZ;
                            InterfaceC581950MlK mHolderContext2 = getMHolderContext();
                            String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1143c7);
                            int type3 = groupNoticeContent.getType();
                            Message message5 = state.getMessage();
                            if (message5 != null) {
                                conversationId2 = message5.getConversationId();
                            }
                            stateHelper2.getClass();
                            StateHelper.LJIJJLI(mHolderContext2, noticeText, string2, groupNoticeContent, type3, conversationId2, iLJI);
                            break;
                        case 100123:
                            StateHelper stateHelper3 = StateHelper.LIZ;
                            InterfaceC581950MlK mHolderContext3 = getMHolderContext();
                            String string3 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111206);
                            int type4 = groupNoticeContent.getType();
                            Message message6 = state.getMessage();
                            if (message6 != null) {
                                conversationId2 = message6.getConversationId();
                            }
                            stateHelper3.getClass();
                            StateHelper.LJIJJLI(mHolderContext3, noticeText, string3, groupNoticeContent, type4, conversationId2, iLJI);
                            break;
                        default:
                            StateHelper stateHelper4 = StateHelper.LIZ;
                            InterfaceC581950MlK mHolderContext4 = getMHolderContext();
                            int type5 = groupNoticeContent.getType();
                            Message message7 = state.getMessage();
                            if (message7 != null) {
                                conversationId2 = message7.getConversationId();
                            }
                            stateHelper4.getClass();
                            StateHelper.LJIJJLI(mHolderContext4, noticeText, null, groupNoticeContent, type5, conversationId2, iLJI);
                            break;
                    }
                } else {
                    StateHelper stateHelper5 = StateHelper.LIZ;
                    InterfaceC581950MlK mHolderContext5 = getMHolderContext();
                    int type6 = groupNoticeContent.getType();
                    Message message8 = state.getMessage();
                    if (message8 != null) {
                        conversationId2 = message8.getConversationId();
                    }
                    stateHelper5.getClass();
                    StateHelper.LJIJJLI(mHolderContext5, noticeText, "去设置", groupNoticeContent, type6, conversationId2, iLJI);
                }
            } else {
                StateHelper stateHelper6 = StateHelper.LIZ;
                InterfaceC581950MlK mHolderContext6 = getMHolderContext();
                int type7 = groupNoticeContent.getType();
                Message message9 = state.getMessage();
                if (message9 != null) {
                    conversationId2 = message9.getConversationId();
                }
                stateHelper6.getClass();
                StateHelper.LJIJJLI(mHolderContext6, noticeText, "去查看", groupNoticeContent, type7, conversationId2, iLJI);
            }
            if (!groupNoticeContent.getHasShow()) {
                if (ImAddOrUpdateMsgOptExperiment.LIZ()) {
                    Message message10 = state.getMessage();
                    if (message10 != null) {
                        message10.addLocalExt("group_notice_show", "show");
                    }
                } else {
                    Message message11 = this.message;
                    if (message11 == null || (map = message11.getExt()) == null) {
                        map = new HashMap<>();
                    }
                    map.put("group_notice_show", "show");
                    Message message12 = state.getMessage();
                    if (message12 != null) {
                        message12.setExt(map);
                    }
                }
                Message message13 = state.getMessage();
                if (message13 != null) {
                    message13.setContent(GsonUtil.LJIIJJI(state.getContent()));
                }
                Message message14 = state.getMessage();
                UpdateMessageParam.LJIIIIZZ.getClass();
                UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                builder.LIZJ = true;
                builder.LIZLLL = true;
                C1736770vBg.LJJIFFI(message14, builder.LIZ());
            }
            if (IMExperienceOpt.LIZ(9)) {
                StateHelper stateHelper7 = StateHelper.LIZ;
                InterfaceC581950MlK mHolderContext7 = getMHolderContext();
                stateHelper7.getClass();
                StateHelper.LJJ(mHolderContext7, 12);
            } else {
                StateHelper stateHelper8 = StateHelper.LIZ;
                InterfaceC581950MlK mHolderContext8 = getMHolderContext();
                stateHelper8.getClass();
                StateHelper.LJJ(mHolderContext8, 14);
            }
        }
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 != null && (noticeCellLogic = (NoticeCellLogic) cellInteractLIZ2.LJIJI(NoticeCellLogic.class)) != null) {
            noticeCellLogic.setNoticeViewMaxWidth(UserPublishActiveness.INVALID_VALUE);
        }
    }
}
