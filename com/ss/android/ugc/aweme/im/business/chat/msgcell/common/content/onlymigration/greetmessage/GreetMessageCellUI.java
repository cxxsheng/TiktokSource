package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.greetmessage;

import X.C05I4;
import X.C0FEA;
import X.C0MQ2;
import X.C1712860uZ7;
import X.C1712870uZ8;
import X.C1723450uqC;
import X.C1729570v04;
import X.C1730810v24;
import X.C1754620veT;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C20433414qf;
import X.C20456814uR;
import X.C503600JiF;
import X.C817760Vvn;
import Y.ACListenerS71S0100000_34;
import Y.ASListenerS23S0100000_34;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class GreetMessageCellUI extends AbsCellUI<GreetMessageCellState> implements Observer<ChatRoomState> {
    public static final C1712870uZ8 Companion = new Object() { // from class: X.0uZ8
    };
    public SayHelloContent currentContent;
    public Message currentMessage;
    public String emojiSituation;
    public C1730810v24 mAdapter;
    public AutoRTLImageView mCloseIv;
    public View mDivider;
    public List<? extends Emoji> mEmojis;
    public DmtTextView mGreetIv;
    public RecyclerView mRecyclerView;
    public DmtTextView mStrangeGreetTv;
    public int maxVisiblePos = -1;
    public SessionInfo sessionInfo;
    public Long uid;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    public final void deleteCurrentMessage() {
        EventBusWrapper.post(new C503600JiF(this.currentMessage));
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
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
        Message message = this.currentMessage;
        if (message != null && message.getMsgType() == 9997) {
            long jLJ = C1754620veT.LJ(message.getConversationId());
            if (jLJ > 0) {
                new C1854550yFe();
                String strValueOf = String.valueOf(jLJ);
                HashMap map = new HashMap();
                map.put("to_user_id", strValueOf);
                C1866710yZG.LJFF("birthday_gif_show", map);
            }
        }
    }

    public final String getVisibleEmojiIdList() {
        boolean z;
        int i;
        Object objValueOf;
        List<? extends Emoji> listSubList = this.mEmojis;
        if (listSubList != null && !listSubList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String strRelease = "";
        if (!z && (i = this.maxVisiblePos) >= 0) {
            if (i + 1 < listSubList.size()) {
                listSubList = listSubList.subList(0, this.maxVisiblePos + 1);
            }
            int size = listSubList.size();
            for (int i2 = 0; i2 < size; i2++) {
                Emoji emoji = listSubList.get(i2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                String jokerId = emoji.getJokerId();
                if (jokerId != null && jokerId.length() != 0) {
                    objValueOf = emoji.getJokerId();
                } else {
                    objValueOf = Long.valueOf(emoji.getId());
                }
                sb.append(objValueOf);
                strRelease = StringBuilderCache.release(sb);
                if (i2 != listSubList.size() - 1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(',');
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
        }
        return strRelease;
    }

    private final String getUserGender(int i) {
        int i2;
        if (i != 1) {
            if (i != 2) {
                i2 = R.string.__res_0x7f113ff4;
            } else {
                i2 = R.string.__res_0x7f113ff6;
            }
        } else {
            i2 = R.string.__res_0x7f113ffa;
        }
        String strLJFF = C817760Vvn.LJFF(i2);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState chatRoomState) {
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        AutoRTLImageView autoRTLImageView = this.mCloseIv;
        if (autoRTLImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS71S0100000_34(this, 22));
        }
    }

    @Subscribe
    public final void onDeleteMessage(C0MQ2 event) {
        AutoRTLImageView autoRTLImageView;
        Intrinsics.checkNotNullParameter(event, "event");
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo != null && sessionInfo.isSameConversation(event.LIZ)) {
            Message message = this.currentMessage;
            if ((message != null && message.getMsgType() == 9997) || (autoRTLImageView = this.mCloseIv) == null) {
                return;
            }
            autoRTLImageView.performClick();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void logOnlyOnceWhenAttachToWindow(Message message) {
        String str;
        String str2;
        SayHelloContent sayHelloContent;
        SayHelloContent sayHelloContent2;
        int groupRole;
        GroupSessionInfo groupSessionInfo;
        Intrinsics.checkNotNullParameter(message, "message");
        super.logOnlyOnceWhenAttachToWindow(message);
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo != null && sessionInfo.isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        SessionInfo sessionInfo2 = this.sessionInfo;
        if (sessionInfo2 != null && sessionInfo2.isGroupChat()) {
            SessionInfo sessionInfo3 = this.sessionInfo;
            if ((sessionInfo3 instanceof GroupSessionInfo) && (groupSessionInfo = (GroupSessionInfo) sessionInfo3) != null) {
                groupRole = groupSessionInfo.getGroupRole();
            } else {
                groupRole = 0;
            }
            if (groupRole == GroupRole.OWNER.getValue()) {
                str2 = "owner";
            } else {
                str2 = "member";
            }
        } else {
            str2 = "";
        }
        Message message2 = this.currentMessage;
        if (message2 != null && message2.getMsgType() == 1002 && (sayHelloContent2 = this.currentContent) != null && sayHelloContent2.getType() == 100202) {
            C1854550yFe.LJJLIIIJJIZ("host_active_lead", str, str2);
            return;
        }
        Message message3 = this.currentMessage;
        if (message3 != null && message3.getMsgType() == 1002 && (sayHelloContent = this.currentContent) != null && sayHelloContent.getType() == 100203) {
            C1854550yFe.LJJLIIIJJIZ("online_greet", str, str2);
            return;
        }
        Message message4 = this.currentMessage;
        if (message4 == null || message4.getMsgType() != 1002) {
            return;
        }
        C1854550yFe.LJJLIIIJJIZ("enter_group", str, str2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.mDivider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.f_f_res_0x7f0a2cea);
        this.mGreetIv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.j8i);
        this.mCloseIv = (AutoRTLImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.cjk);
        this.mRecyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.j8g);
        this.mStrangeGreetTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.y_9_res_0x7f0aa4a6);
        this.mAdapter = new C1730810v24();
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getItemView().getContext(), 0, false));
            recyclerView.setAdapter(this.mAdapter);
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new ASListenerS23S0100000_34(this, 12));
        }
        C1730810v24 c1730810v24 = this.mAdapter;
        if (c1730810v24 != null) {
            c1730810v24.y = new ALambdaS971S0100000_34(this, 30);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d195e, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((GreetMessageCellState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(GreetMessageCellState state, int i, List<? extends Object> payloads) {
        List<Emoji> emojiList;
        boolean z;
        boolean z2;
        DmtTextView dmtTextView;
        int gender;
        DmtTextView dmtTextView2;
        boolean z3;
        String string;
        String conversationId;
        String toastContent;
        String str;
        String str2;
        Integer numValueOf;
        IMUser singleChatFromUser;
        String conversationId2;
        String conversationId3;
        Map<String, String> localExt;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.currentMessage = state.getMsg();
        this.currentContent = state.getContent();
        this.sessionInfo = state.getSessionInfo();
        this.uid = state.getUid();
        SayHelloContent sayHelloContent = this.currentContent;
        if (sayHelloContent != null) {
            Message message = this.currentMessage;
            String conversationId4 = null;
            if (message != null) {
                emojiList = sayHelloContent.getEmojiList(message);
            } else {
                emojiList = null;
            }
            if (emojiList != null && !emojiList.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                Message message2 = this.currentMessage;
                if (message2 != null && message2.getMsgType() == 9997) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                String str3 = "";
                if (!z3) {
                    HashMap map = new HashMap();
                    Message message3 = this.currentMessage;
                    if (message3 != null && C20456814uR.LIZIZ(message3)) {
                        str = "group";
                    } else {
                        str = "private";
                    }
                    map.put("chat_type", str);
                    Message message4 = this.currentMessage;
                    if (message4 != null && message4.getMsgType() == 1002) {
                        switch (sayHelloContent.getType()) {
                            case 100202:
                                str2 = "group_creator_warming";
                                break;
                            case 100203:
                                str2 = "group_online_enter";
                                break;
                            default:
                                str2 = "group_new_member_enter";
                                break;
                        }
                    } else {
                        Message message5 = this.currentMessage;
                        if (message5 == null || message5.getMsgType() != 1010) {
                            str2 = "";
                        } else {
                            str2 = "stranger_greeting";
                        }
                    }
                    this.emojiSituation = str2;
                    map.put("emoji_situation", str2);
                    Message message6 = this.currentMessage;
                    if (message6 == null || !C20456814uR.LIZIZ(message6)) {
                        SessionInfo sessionInfo = this.sessionInfo;
                        if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
                            numValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
                        } else {
                            numValueOf = null;
                        }
                        map.put("relation_tag", String.valueOf(numValueOf));
                    }
                    Message message7 = this.currentMessage;
                    if (message7 == null || (localExt = message7.getLocalExt()) == null || localExt.get("is_logger") == null) {
                        Message message8 = this.currentMessage;
                        if (message8 != null) {
                            message8.addLocalExt("is_logger", "true");
                        }
                        Message message9 = this.currentMessage;
                        if (message9 != null) {
                            conversationId2 = message9.getConversationId();
                        } else {
                            conversationId2 = null;
                        }
                        String strValueOf = String.valueOf(C1754620veT.LJ(conversationId2));
                        new C1854550yFe();
                        Message message10 = this.currentMessage;
                        if (message10 != null) {
                            conversationId3 = message10.getConversationId();
                        } else {
                            conversationId3 = null;
                        }
                        C1854550yFe.LLILII(strValueOf, conversationId3, emojiList, false, map);
                    }
                }
                if (sayHelloContent.getType() == 100202) {
                    string = C0FEA.LIZ(R.string.__res_0x7f1141b6);
                    this.mEmojis = emojiList;
                } else if (sayHelloContent.getType() == 100203) {
                    UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                    UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.CHAT_PULL;
                    SessionInfo sessionInfo2 = this.sessionInfo;
                    if (sessionInfo2 != null) {
                        conversationId = sessionInfo2.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(userActiveFetchScene, conversationId);
                    StringBuilder sb = StringBuilderCache.get();
                    if (groupActiveInfoLJIIIZ != null) {
                        toastContent = groupActiveInfoLJIIIZ.getToastContent();
                    } else {
                        toastContent = null;
                    }
                    sb.append(toastContent);
                    sb.append(C0FEA.LIZ(R.string.__res_0x7f113f6b));
                    string = StringBuilderCache.release(sb);
                    this.mEmojis = emojiList;
                } else {
                    String helloText = sayHelloContent.getHelloText();
                    if (helloText != null && helloText.length() != 0) {
                        string = sayHelloContent.getHelloText();
                        if (string == null) {
                            string = "";
                        }
                        this.mEmojis = C1729570v04.LIZ(emojiList);
                    } else {
                        string = getItemView().getContext().getString(R.string.__res_0x7f1148cd);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        this.mEmojis = C1729570v04.LIZ(emojiList);
                    }
                }
                DmtTextView dmtTextView3 = this.mGreetIv;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText(string);
                }
                C1730810v24 c1730810v24 = this.mAdapter;
                if (c1730810v24 != null) {
                    SessionInfo sessionInfo3 = this.sessionInfo;
                    String str4 = this.emojiSituation;
                    if (str4 != null) {
                        str3 = str4;
                    }
                    c1730810v24.z = sessionInfo3;
                    c1730810v24.A = str3;
                }
                C1730810v24 c1730810v242 = this.mAdapter;
                if (c1730810v242 != null) {
                    c1730810v242.submitList(this.mEmojis, null);
                }
            }
            Message message11 = this.currentMessage;
            if (message11 != null && message11.getMsgType() == 1010) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                View view = this.mDivider;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (!C1712860uZ7.LIZ() && (dmtTextView2 = this.mStrangeGreetTv) != null) {
                    dmtTextView2.setVisibility(0);
                }
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                Message message12 = this.currentMessage;
                if (message12 != null) {
                    conversationId4 = message12.getConversationId();
                }
                IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(c20433414qfLIZ.LJII(conversationId4), "GreetMessageCellHolder-bind");
                DmtTextView dmtTextView4 = this.mGreetIv;
                if (dmtTextView4 != null) {
                    String strLIZ = C0FEA.LIZ(R.string.__res_0x7f11406e);
                    Object[] objArr = new Object[1];
                    if (iMUserLJIJJLI != null) {
                        gender = iMUserLJIJJLI.getGender();
                    } else {
                        gender = 0;
                    }
                    objArr[0] = getUserGender(gender);
                    String str5 = String.format(strLIZ, Arrays.copyOf(objArr, 1));
                    Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                    dmtTextView4.setText(str5);
                }
            } else {
                View view2 = this.mDivider;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                if (!C1712860uZ7.LIZ() && (dmtTextView = this.mStrangeGreetTv) != null) {
                    dmtTextView.setVisibility(8);
                }
            }
        }
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this);
        }
    }
}
