package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate;

import X.C1711020uW9;
import X.C1723450uqC;
import X.C1754620veT;
import X.C20433614qh;
import X.InterfaceC282500AvV;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatMarkReadDelayExp;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ReadStateMarkStrategy extends TransmitHandler implements InterfaceC282500AvV {
    public final String r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10492t;
    public final Lazy u;

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        C1711020uW9.onCreate(this);
    }

    @Override // X.InterfaceC282500AvV
    public final void onDestroy() {
        C1711020uW9.onDestroy(this);
    }

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        C1711020uW9.onStart(this);
    }

    @Override // X.InterfaceC282500AvV
    public final void onStop() {
        LJI();
        this.f10492t = false;
    }

    @Override // X.InterfaceC282500AvV
    public final void onResume() {
        this.f10492t = true;
        if (!ImEnterChatMarkReadDelayExp.LIZ()) {
            LJI();
        }
    }

    @Override // X.InterfaceC282500AvV
    public final void onPause() {
        if (((Boolean) ImEnterChatMarkReadDelayExp.LIZLLL.getValue()).booleanValue()) {
            QmiHandler.removeCallbacks2(this, (Runnable) this.u.getValue());
        }
        LJI();
        this.f10492t = false;
    }

    public final void LJI() {
        Boolean boolValueOf;
        Long lValueOf;
        Boolean boolValueOf2;
        if (!this.f10492t) {
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.r);
        if (conversationLJII != null && conversationLJII.isSingleChat() && ConversationExtKt.LLJJIJI(conversationLJII)) {
            C20433614qh.LJ().markConversationRead(C1754620veT.LIZ(this.r).LIZIZ);
            return;
        }
        Long lValueOf2 = null;
        if (conversationLJII != null && !conversationLJII.isTemp() && conversationLJII.getConversationShortId() > 0) {
            IMLog2.LJIIJ(IMModuleTag.READ_STATE_REFACTOR, "startMarkReadReal -2", null);
            C20433614qh.LJ().markConversationRead(C1754620veT.LIZ(this.r).LIZIZ);
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startMarkReadReal conversation not prepared: ");
        if (conversationLJII != null) {
            boolValueOf = Boolean.valueOf(conversationLJII.isTemp());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", ");
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startMarkReadReal conversation not prepared: ");
        if (conversationLJII != null) {
            boolValueOf2 = Boolean.valueOf(conversationLJII.isTemp());
        } else {
            boolValueOf2 = null;
        }
        sb2.append(boolValueOf2);
        sb2.append(", ");
        if (conversationLJII != null) {
            lValueOf2 = Long.valueOf(conversationLJII.getConversationShortId());
        }
        sb2.append(lValueOf2);
        StringBuilderCache.release(sb2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadStateMarkStrategy(String conversationId) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.r = conversationId;
        this.f10492t = true;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 498));
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == 1001) {
                QmiHandler.removeMessages2(this, 1001);
                if (this.s) {
                    LJI();
                }
                this.s = false;
            }
        } finally {
            StackCarrier.restore();
        }
    }
}
