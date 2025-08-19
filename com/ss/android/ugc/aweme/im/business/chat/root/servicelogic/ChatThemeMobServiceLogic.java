package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1723450uqC;
import X.C548880LXv;
import X.InterfaceC1728110uxi;
import Y.AConsumerS100S0100000_13;
import android.os.Handler;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeMobSettings;
import com.ss.android.ugc.aweme.im.abtest.IMEnterChatServiceLogicOptExp;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatThemeMobServiceLogic;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeNetApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class ChatThemeMobServiceLogic extends RipsServiceLogic {
    public final SessionInfo c;
    public final Lazy d;
    public long e;
    public long f;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void doLogicAfterFirstFrame() {
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final boolean needFirstFrameOpt() {
        return IMEnterChatServiceLogicOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        QmiHandler.removeCallbacksAndMessages2((Handler) this.d.getValue(), null);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        long readIndex;
        super.onCreate();
        EventBusWrapper.register(this);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.c.getConversationId());
        if (conversationLJII != null) {
            readIndex = conversationLJII.getReadIndex();
        } else {
            readIndex = 0;
        }
        this.f = readIndex;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onCreateOpt() {
        long readIndex;
        super.onCreateOpt();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.c.getConversationId());
        if (conversationLJII != null) {
            readIndex = conversationLJII.getReadIndex();
        } else {
            readIndex = 0;
        }
        this.f = readIndex;
    }

    @Subscribe
    public final void onChangeChatThemeOnlyMe(C548880LXv event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, this.c.getConversationId())) {
            LJIILLIIL(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatThemeMobServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(223));
    }

    public final void LJIILLIIL(final int i) {
        QmiHandler.removeCallbacksAndMessages2((Handler) this.d.getValue(), null);
        ((Handler) this.d.getValue()).postDelayed(new Runnable() { // from class: X.0Ldq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ChatThemeBg usingBgV3;
                ChatThemeMobServiceLogic chatThemeMobServiceLogic = this.a;
                int i2 = i;
                chatThemeMobServiceLogic.getClass();
                ChatTheme chatThemeLIZ = C548820LXp.LIZ(C0LYA.a, C1723450uqC.LIZ().LJII(chatThemeMobServiceLogic.c.getConversationId()));
                if (chatThemeLIZ == null) {
                    ChatTheme.Companion.getClass();
                    chatThemeLIZ = ChatTheme.DEFAULT_THEME;
                }
                if (chatThemeLIZ.getUsingBgV3().isDefaultBg()) {
                    usingBgV3 = new ChatThemeBg("", "", "", "");
                } else {
                    usingBgV3 = chatThemeLIZ.getUsingBgV3();
                }
                C551820Ldp c551820Ldp = new C551820Ldp(chatThemeMobServiceLogic.c.getConversationId(), chatThemeLIZ.getKey(), usingBgV3, Integer.valueOf(i2));
                ChatThemeNetApi.LIZ.getClass();
                ChatThemeNetApi.Companion.LIZ().reportChatThemeInfo(c551820Ldp).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS100S0100000_13((Function1) AFLambdaS365S0000000_12.get$arr$(355), 48), new AConsumerS100S0100000_13((Function1) AFLambdaS365S0000000_12.get$arr$(356), 48));
            }
        }, ((Number) IMChatThemeMobSettings.LIZ.getValue()).intValue());
    }

    public final void LJIIZILJ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.getIndex() <= this.f) {
            IMLog iMLog = IMLog.LIZ;
            return;
        }
        if (msg.getIndex() <= this.e) {
            IMLog iMLog2 = IMLog.LIZ;
            return;
        }
        this.e = msg.getIndex();
        if (msg.isSelf()) {
            IMLog iMLog3 = IMLog.LIZ;
        } else {
            LJIILLIIL(1);
        }
    }
}
