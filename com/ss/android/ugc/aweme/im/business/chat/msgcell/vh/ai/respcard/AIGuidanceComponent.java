package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.respcard;

import X.AbstractC1706290uOW;
import X.C0FF8;
import X.C1706270uOU;
import X.C1707490uQS;
import X.C1708980uSr;
import X.C1729700v0H;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C514810K0u;
import X.C558270LoE;
import Y.ACListenerS33S0300000_34;
import Y.AObjectS171S0100000_34;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMFormatFpsOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIChatStatusServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class AIGuidanceComponent extends AbstractC1706290uOW {
    public static final /* synthetic */ KProperty<Object>[] s;

    /* renamed from: t, reason: collision with root package name */
    public static final List<String> f10505t;
    public final ReadOnlyProperty i;
    public final ReadOnlyProperty j;
    public final ReadOnlyProperty k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final ReadOnlyProperty f10506m;
    public RecyclerView n;
    public C1706270uOU o;
    public ChatRoomState p;
    public final Function1<ChatRoomState, Unit> q;
    public final Function1<C558270LoE, Unit> r;

    public final ListLogicApi LJI() {
        return (ListLogicApi) this.i.getValue(this, s[0]);
    }

    public final SessionInfo LJII() {
        return (SessionInfo) this.l.getValue();
    }

    @Override // X.AbstractC1706290uOW
    public final void LJ() {
        RecyclerView recyclerView = this.n;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        ReadOnlyProperty readOnlyProperty = this.j;
        KProperty<?>[] kPropertyArr = s;
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[1]);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(new AObjectS171S0100000_34((Function1) this.q, 76));
        }
        LiveData<C558270LoE> chatBgChange = ((ChatRoomRootUIApi) this.f10506m.getValue(this, kPropertyArr[3])).getChatBgChange();
        if (chatBgChange != null) {
            chatBgChange.removeObserver(new C514810K0u(this.r));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGuidanceComponent.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGuidanceComponent.class, "chatRoomStateService", "getChatRoomStateService()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIGuidanceComponent.class, "aiChatStatusServiceLogic", "getAiChatStatusServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/msgcell/common/content/root/ai/AIChatStatusServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AIGuidanceComponent.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        f10505t = new ArrayList();
    }

    public final class GuidanceViewHolder extends RecyclerView.ViewHolder {
        public final DuxTextView a;
        public Message b;
        public final /* synthetic */ AIGuidanceComponent c;

        public final void h2() {
            String string;
            String secSender;
            String conversationId;
            Long lValueOf;
            Long lValueOf2;
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            c0ff8.LIZ.LJ = "GuidanceViewHolder-imUser";
            Message message = this.c.f;
            CharSequence text = null;
            if (message != null) {
                string = Long.valueOf(message.getSender()).toString();
            } else {
                string = null;
            }
            c0ff8.LIZ.LIZ = string;
            Message message2 = this.c.f;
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
            c1849320y7D.LJJIFFI("enter_method", "");
            Message message3 = this.c.f;
            if (message3 != null) {
                conversationId = message3.getConversationId();
            } else {
                conversationId = null;
            }
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            c1849320y7D.LJJIFFI("ai_name", C1729700v0H.LJIIJ(this.c.f, iMUserLJJ, this.c.LJII().getConversationId()));
            Message message4 = this.c.f;
            if (message4 != null) {
                lValueOf = Long.valueOf(message4.getSender());
            } else {
                lValueOf = null;
            }
            c1849320y7D.LJI(lValueOf, "to_user_id");
            Message message5 = this.c.f;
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
            }
            c1849320y7D.LJIILIIL(text, MiPushMessage.KEY_TOPIC);
            C1866710yZG.LJFF("click_ai_recommend_topic", c1849320y7D.builder());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GuidanceViewHolder(AIGuidanceComponent aIGuidanceComponent, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.c = aIGuidanceComponent;
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._x_res_0x7f0a0669);
            this.a = duxTextView;
            if (duxTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS33S0300000_34(duxTextView, aIGuidanceComponent, this, 6));
            }
        }
    }

    @Override // X.AbstractC1706290uOW
    public final void LIZLLL(View componentRoot) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(componentRoot, "componentRoot");
        if ((componentRoot instanceof RecyclerView) && (recyclerView = (RecyclerView) componentRoot) != null) {
            this.n = recyclerView;
            C1706270uOU c1706270uOU = new C1706270uOU(this);
            this.o = c1706270uOU;
            RecyclerView recyclerView2 = this.n;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(c1706270uOU);
            }
            RecyclerView recyclerView3 = this.n;
            if (recyclerView3 != null) {
                recyclerView3.setLayoutManager(new LinearLayoutManager(this.b.getContext()));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0072, code lost:
    
        if ((r7.getCreatedAt() + 15000) > com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils.getServerTimeMillis()) goto L23;
     */
    @Override // X.AbstractC1706290uOW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(com.bytedance.im.core.model.Message r7) {
        /*
            r6 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting.LIZIZ()
            r5 = 0
            if (r0 == 0) goto L74
            boolean r0 = X.C1709040uSx.LIZLLL(r7)
            if (r0 == 0) goto L74
            com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi r0 = r6.LJI()
            java.util.List r0 = r0.getMessageList()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            if (r0 == 0) goto L75
            java.lang.String r1 = r0.getUuid()
        L26:
            java.lang.String r0 = r7.getUuid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L74
            boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJJ(r7)
            if (r0 == 0) goto L74
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ImStreamMultiLoadingSettings.LIZ()
            if (r0 == 0) goto L77
            kotlin.properties.ReadOnlyProperty r1 = r6.d
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.AbstractC1706290uOW.h
            r0 = r0[r5]
            java.lang.Object r0 = r1.getValue(r6, r0)
            com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic) r0
            if (r0 == 0) goto L5e
            java.lang.String r1 = X.C1708980uSr.LIZIZ(r7)
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = r0.d
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r1)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L74
        L5e:
            boolean r0 = X.C1709040uSx.LJIIJ(r7)
            if (r0 != 0) goto L77
            long r3 = r7.getCreatedAt()
            r0 = 15000(0x3a98, float:2.102E-41)
            long r0 = (long) r0
            long r3 = r3 + r0
            long r1 = com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils.getServerTimeMillis()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L77
        L74:
            return r5
        L75:
            r1 = 0
            goto L26
        L77:
            int[] r0 = com.ss.android.ugc.aweme.im.abtest.IMAILikeMsgBlackListSetting.LIZ
            int r0 = r7.getMsgType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.IMAILikeMsgBlackListSetting.LIZ(r0)
            if (r0 == 0) goto L88
            return r5
        L88:
            java.util.List r0 = X.C1708980uSr.LIZLLL(r7)
            boolean r0 = X.C1748690vUu.LIZIZ(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.respcard.AIGuidanceComponent.LJFF(com.bytedance.im.core.model.Message):boolean");
    }

    @Override // X.AbstractC1706290uOW
    public final void LIZJ(Message msg) {
        String uuid;
        String string;
        String secSender;
        String str;
        String uuid2;
        String conversationId;
        Long lValueOf;
        Long lValueOf2;
        List<C1707490uQS> list;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(msg, "msg");
        List<C1707490uQS> listLIZLLL = C1708980uSr.LIZLLL(msg);
        int i = 0;
        if (!listLIZLLL.isEmpty()) {
            ChatRoomState chatRoomState = this.p;
            if (chatRoomState != ChatRoomState.MULTI_CHOOSE && chatRoomState != ChatRoomState.REPORT && (recyclerView = this.n) != null) {
                recyclerView.setVisibility(0);
            }
            C1706270uOU c1706270uOU = this.o;
            if (c1706270uOU != null) {
                list = c1706270uOU.a;
            } else {
                list = null;
            }
            if (!Intrinsics.areEqual(listLIZLLL, list)) {
                C1706270uOU c1706270uOU2 = this.o;
                if (c1706270uOU2 != null) {
                    c1706270uOU2.b = msg;
                    ((ArrayList) c1706270uOU2.a).clear();
                    ((ArrayList) c1706270uOU2.a).addAll(listLIZLLL);
                }
                C1706270uOU c1706270uOU3 = this.o;
                if (c1706270uOU3 != null) {
                    c1706270uOU3.notifyDataSetChanged();
                }
            }
            ReadOnlyProperty readOnlyProperty = this.j;
            KProperty<?>[] kPropertyArr = s;
            ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[1]);
            if (chatRoomStateServiceLogic != null) {
                chatRoomStateServiceLogic.LJIILLIIL(new AObjectS171S0100000_34((Function1) this.q, 76));
            }
            LiveData<C558270LoE> chatBgChange = ((ChatRoomRootUIApi) this.f10506m.getValue(this, kPropertyArr[3])).getChatBgChange();
            if (chatBgChange != null) {
                chatBgChange.observe((LifecycleOwner) this.c.get(LifecycleOwner.class, null), new C514810K0u(this.r));
            }
            if (!LJI().longClickWindowsIsShowing()) {
                if (IMFormatFpsOptExp.LIZIZ()) {
                    TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0uOV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJI().scrollToBottom("AiGuidanceComponent", true, null, -1);
                        }
                    });
                } else {
                    LJI().startSmoothScrollToBottom("AiGuidanceComponent");
                }
            }
        } else {
            RecyclerView recyclerView2 = this.n;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(8);
            }
        }
        List<String> list2 = f10505t;
        Message message = this.f;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        if (!CollectionsKt___CollectionsKt.contains(list2, uuid)) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            c0ff8.LIZ.LJ = "AIGuidanceComponent-mobShow";
            Message message2 = this.f;
            if (message2 != null) {
                string = Long.valueOf(message2.getSender()).toString();
            } else {
                string = null;
            }
            c0ff8.LIZ.LIZ = string;
            Message message3 = this.f;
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
                    Message message4 = this.f;
                    if (message4 != null) {
                        conversationId = message4.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    c1849320y7D.LJJIFFI("conversation_id", conversationId);
                    c1849320y7D.LJJIFFI("ai_name", C1729700v0H.LJIIJ(this.f, iMUserLJJ, LJII().getConversationId()));
                    Message message5 = this.f;
                    if (message5 != null) {
                        lValueOf = Long.valueOf(message5.getSender());
                    } else {
                        lValueOf = null;
                    }
                    c1849320y7D.LJI(lValueOf, "to_user_id");
                    Message message6 = this.f;
                    if (message6 != null) {
                        lValueOf2 = Long.valueOf(message6.getSender());
                    } else {
                        lValueOf2 = null;
                    }
                    c1849320y7D.LJI(lValueOf2, "ai_user_id");
                    c1849320y7D.LJJIFFI("chat_type", "ai_role");
                    c1849320y7D.LJIL(i, "index");
                    c1849320y7D.LJJIFFI(MiPushMessage.KEY_TOPIC, c1707490uQS.LIZ);
                    C1866710yZG.LJFF("show_ai_recommend_topic", c1849320y7D.builder());
                    i = i2;
                }
                List<String> list3 = f10505t;
                Message message7 = this.f;
                if (message7 != null && (uuid2 = message7.getUuid()) != null) {
                    str = uuid2;
                }
                ((ArrayList) list3).add(str);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGuidanceComponent(View itemView, InjectionAware injectionAware) {
        super(R.id._4q7_res_0x7f0ac75b, itemView, injectionAware);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.i = this.c.LJIIIZ(this, ListLogicApi.class, null);
        this.j = this.c.LJI(this, ChatRoomStateServiceLogic.class, null);
        this.k = this.c.LJI(this, AIChatStatusServiceLogic.class, null);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 520));
        this.f10506m = this.c.LJIIIZ(this, ChatRoomRootUIApi.class, null);
        this.q = new ALambdaS918S0100000_34(this, 631);
        this.r = new ALambdaS918S0100000_34(this, 630);
    }
}
