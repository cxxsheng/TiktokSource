package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.ailike;

import X.AbstractC1706170uOK;
import X.C0FF8;
import X.C1706260uOT;
import X.C1706630uP4;
import X.C1707490uQS;
import X.C1708980uSr;
import X.C1729700v0H;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C514800K0t;
import X.C558270LoE;
import Y.ACListenerS33S0300000_34;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.IMFormatFpsOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class AIMsgGuidanceView extends AbstractC1706170uOK {
    public static final List<String> n = new ArrayList();
    public final Context a;
    public final SessionInfo b;
    public final Lazy c;
    public final LifecycleOwner d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public RecyclerView h;
    public C1706260uOT i;
    public ChatRoomState j;
    public final Function1<ChatRoomState, Unit> k;
    public final Function1<C558270LoE, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public Message f10490m;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1a76;
    }

    @Override // X.AbstractC1706170uOK
    public final void LIZLLL() {
        setVisibility(8);
    }

    @Override // X.AbstractC1706170uOK
    public final void LJ() {
        LiveData<C558270LoE> chatBgChange;
        RecyclerView recyclerView = this.h;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setVisibility(8);
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) this.f.getValue();
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(new AObjectS171S0100000_34((Function1) this.k, 67));
        }
        ChatRoomRootUIApi chatRoomRootUIApi = (ChatRoomRootUIApi) this.e.getValue();
        if (chatRoomRootUIApi != null && (chatBgChange = chatRoomRootUIApi.getChatBgChange()) != null) {
            chatBgChange.removeObserver(new C514800K0t(this.l));
        }
    }

    public final class GuidanceViewHolder extends RecyclerView.ViewHolder {
        public final DuxTextView a;
        public final View b;
        public Message c;
        public final /* synthetic */ AIMsgGuidanceView d;

        public final void h2() {
            String string;
            String secSender;
            String conversationId;
            Long lValueOf;
            Long lValueOf2;
            CharSequence text;
            SingleSessionInfo singleSessionInfo;
            String conversationId2;
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            c0ff8.LIZ.LJ = "GuidanceViewHolder-imUser";
            Message message = this.d.f10490m;
            IMUser fromUser = null;
            if (message != null) {
                string = Long.valueOf(message.getSender()).toString();
            } else {
                string = null;
            }
            c0ff8.LIZ.LIZ = string;
            Message message2 = this.d.f10490m;
            if (message2 == null || (secSender = message2.getSecSender()) == null) {
                secSender = null;
            }
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZIZ = secSender;
            IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
            if (iMUserLJJ == null) {
                return;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", "chat");
            String str = "";
            c1849320y7D.LJJIFFI("enter_method", "");
            Message message3 = this.d.f10490m;
            if (message3 != null) {
                conversationId = message3.getConversationId();
            } else {
                conversationId = null;
            }
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            SessionInfo sessionInfo = this.d.b;
            if (sessionInfo != null && (conversationId2 = sessionInfo.getConversationId()) != null) {
                str = conversationId2;
            }
            c1849320y7D.LJJIFFI("ai_name", C1729700v0H.LJIIJ(this.d.f10490m, iMUserLJJ, str));
            Message message4 = this.d.f10490m;
            if (message4 != null) {
                lValueOf = Long.valueOf(message4.getSender());
            } else {
                lValueOf = null;
            }
            c1849320y7D.LJI(lValueOf, "to_user_id");
            Message message5 = this.d.f10490m;
            if (message5 != null) {
                lValueOf2 = Long.valueOf(message5.getSender());
            } else {
                lValueOf2 = null;
            }
            c1849320y7D.LJI(lValueOf2, "ai_user_id");
            c1849320y7D.LJJIFFI("chat_type", "ai_role");
            c1849320y7D.LJIL(getAdapterPosition(), "index");
            DuxTextView duxTextView = this.a;
            if (duxTextView != null) {
                text = duxTextView.getText();
            } else {
                text = null;
            }
            c1849320y7D.LJIILIIL(text, MiPushMessage.KEY_TOPIC);
            Map<String, String> mapBuilder = c1849320y7D.builder();
            AIMsgGuidanceView aIMsgGuidanceView = this.d;
            Message message6 = aIMsgGuidanceView.f10490m;
            if (message6 != null) {
                Set<String> set = C1706630uP4.LIZ;
                String conversationId3 = message6.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId3, "getConversationId(...)");
                boolean zIsSelf = message6.isSelf();
                String strValueOf = String.valueOf(message6.getMsgId());
                SessionInfo sessionInfo2 = aIMsgGuidanceView.b;
                if ((sessionInfo2 instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo2) != null) {
                    fromUser = singleSessionInfo.getFromUser();
                }
                C1706630uP4.LIZ(conversationId3, mapBuilder, zIsSelf, strValueOf, fromUser);
            }
            C1866710yZG.LJFF("click_ai_recommend_topic", mapBuilder);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GuidanceViewHolder(AIMsgGuidanceView aIMsgGuidanceView, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.d = aIMsgGuidanceView;
            this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._x_res_0x7f0a0669);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._z_res_0x7f0a066b);
            this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS33S0300000_34(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aIMsgGuidanceView, this, 5));
            }
        }
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        RecyclerView recyclerView = (RecyclerView) parentView;
        this.h = recyclerView;
        this.i = new C1706260uOT(this);
        RecyclerView recyclerView2 = this.h;
        RecyclerView recyclerView3 = null;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        C1706260uOT c1706260uOT = this.i;
        if (c1706260uOT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guidanceAdapter");
            c1706260uOT = null;
        }
        recyclerView2.setAdapter(c1706260uOT);
        RecyclerView recyclerView4 = this.h;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView3 = recyclerView4;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
    }

    @Override // X.AbstractC1706170uOK
    public final void LIZJ(Message msg) {
        String uuid;
        String string;
        String secSender;
        String str;
        String uuid2;
        String conversationId;
        Long lValueOf;
        Long lValueOf2;
        IMUser fromUser;
        SingleSessionInfo singleSessionInfo;
        String conversationId2;
        ChatRoomRootUIApi chatRoomRootUIApi;
        LiveData<C558270LoE> chatBgChange;
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.f10490m = msg;
        List<C1707490uQS> listLIZLLL = C1708980uSr.LIZLLL(msg);
        int i = 0;
        if (!listLIZLLL.isEmpty()) {
            ChatRoomState chatRoomState = this.j;
            if (chatRoomState != ChatRoomState.MULTI_CHOOSE && chatRoomState != ChatRoomState.REPORT) {
                RecyclerView recyclerView = this.h;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView = null;
                }
                recyclerView.setVisibility(0);
            }
            C1706260uOT c1706260uOT = this.i;
            if (c1706260uOT == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guidanceAdapter");
                c1706260uOT = null;
            }
            if (!Intrinsics.areEqual(listLIZLLL, c1706260uOT.a)) {
                C1706260uOT c1706260uOT2 = this.i;
                if (c1706260uOT2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guidanceAdapter");
                    c1706260uOT2 = null;
                }
                c1706260uOT2.getClass();
                c1706260uOT2.b = msg;
                ((ArrayList) c1706260uOT2.a).clear();
                ((ArrayList) c1706260uOT2.a).addAll(listLIZLLL);
                C1706260uOT c1706260uOT3 = this.i;
                if (c1706260uOT3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guidanceAdapter");
                    c1706260uOT3 = null;
                }
                c1706260uOT3.notifyDataSetChanged();
            }
            ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) this.f.getValue();
            if (chatRoomStateServiceLogic != null) {
                chatRoomStateServiceLogic.LJIILLIIL(new AObjectS171S0100000_34((Function1) this.k, 67));
            }
            if (this.d != null && (chatRoomRootUIApi = (ChatRoomRootUIApi) this.e.getValue()) != null && (chatBgChange = chatRoomRootUIApi.getChatBgChange()) != null) {
                chatBgChange.observe(this.d, new C514800K0t(this.l));
            }
            ListLogicApi listLogicApi = (ListLogicApi) this.c.getValue();
            if (listLogicApi == null || !listLogicApi.longClickWindowsIsShowing()) {
                if (IMFormatFpsOptExp.LIZIZ()) {
                    RecyclerView recyclerView2 = this.h;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        recyclerView2 = null;
                    }
                    TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.0uOR
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ListLogicApi listLogicApi2 = (ListLogicApi) this.a.c.getValue();
                            if (listLogicApi2 != null) {
                                listLogicApi2.scrollToBottom("AiGuidanceComponent", true, null, -1);
                            }
                        }
                    });
                } else {
                    ListLogicApi listLogicApi2 = (ListLogicApi) this.c.getValue();
                    if (listLogicApi2 != null) {
                        listLogicApi2.startSmoothScrollToBottom("AiGuidanceComponent");
                    }
                }
            }
        } else {
            RecyclerView recyclerView3 = this.h;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView3 = null;
            }
            recyclerView3.setVisibility(8);
        }
        List<String> list = n;
        Message message = this.f10490m;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        if (!CollectionsKt___CollectionsKt.contains(list, uuid)) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            c0ff8.LIZ.LJ = "AIGuidanceComponent-mobShow";
            Message message2 = this.f10490m;
            if (message2 != null) {
                string = Long.valueOf(message2.getSender()).toString();
            } else {
                string = null;
            }
            c0ff8.LIZ.LIZ = string;
            Message message3 = this.f10490m;
            if (message3 != null) {
                secSender = message3.getSecSender();
            } else {
                secSender = null;
            }
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZIZ = secSender;
            IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
            if (iMUserLJJ != null) {
                Iterator<T> it = listLIZLLL.iterator();
                while (true) {
                    str = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C1707490uQS c1707490uQS = (C1707490uQS) next;
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("enter_from", "chat");
                    c1849320y7D.LJJIFFI("enter_method", "");
                    Message message4 = this.f10490m;
                    if (message4 != null) {
                        conversationId = message4.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    c1849320y7D.LJJIFFI("conversation_id", conversationId);
                    SessionInfo sessionInfo = this.b;
                    if (sessionInfo != null && (conversationId2 = sessionInfo.getConversationId()) != null) {
                        str = conversationId2;
                    }
                    c1849320y7D.LJJIFFI("ai_name", C1729700v0H.LJIIJ(this.f10490m, iMUserLJJ, str));
                    Message message5 = this.f10490m;
                    if (message5 != null) {
                        lValueOf = Long.valueOf(message5.getSender());
                    } else {
                        lValueOf = null;
                    }
                    c1849320y7D.LJI(lValueOf, "to_user_id");
                    Message message6 = this.f10490m;
                    if (message6 != null) {
                        lValueOf2 = Long.valueOf(message6.getSender());
                    } else {
                        lValueOf2 = null;
                    }
                    c1849320y7D.LJI(lValueOf2, "ai_user_id");
                    c1849320y7D.LJJIFFI("chat_type", "ai_role");
                    c1849320y7D.LJIL(i, "index");
                    c1849320y7D.LJJIFFI(MiPushMessage.KEY_TOPIC, c1707490uQS.LIZ);
                    Map<String, String> mapBuilder = c1849320y7D.builder();
                    Message message7 = this.f10490m;
                    if (message7 != null) {
                        Set<String> set = C1706630uP4.LIZ;
                        String conversationId3 = message7.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId3, "getConversationId(...)");
                        boolean zIsSelf = message7.isSelf();
                        String strValueOf = String.valueOf(message7.getMsgId());
                        SessionInfo sessionInfo2 = this.b;
                        if ((sessionInfo2 instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo2) != null) {
                            fromUser = singleSessionInfo.getFromUser();
                        } else {
                            fromUser = null;
                        }
                        C1706630uP4.LIZ(conversationId3, mapBuilder, zIsSelf, strValueOf, fromUser);
                    }
                    C1866710yZG.LJFF("show_ai_recommend_topic", mapBuilder);
                    i = i2;
                }
                List<String> list2 = n;
                Message message8 = this.f10490m;
                if (message8 != null && (uuid2 = message8.getUuid()) != null) {
                    str = uuid2;
                }
                ((ArrayList) list2).add(str);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIMsgGuidanceView(ViewStub viewStub, Context context) {
        SessionInfo sessionInfo;
        Context context2;
        Context context3;
        super(viewStub);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        LifecycleOwner lifecycleOwner = null;
        if (viewStub != null && (context3 = viewStub.getContext()) != null) {
            sessionInfo = (SessionInfo) RipsDslKt.getRipsValue(context3, SessionInfo.class, null, RipsScene.ChatRoom);
        } else {
            sessionInfo = null;
        }
        this.b = sessionInfo;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 461));
        if (viewStub != null && (context2 = viewStub.getContext()) != null) {
            lifecycleOwner = (LifecycleOwner) RipsDslKt.getRipsValue(context2, LifecycleOwner.class, null, RipsScene.ChatRoom);
        }
        this.d = lifecycleOwner;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 462));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 463));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 460));
        this.k = new ALambdaS918S0100000_34(this, 582);
        this.l = new ALambdaS918S0100000_34(this, 581);
    }
}
