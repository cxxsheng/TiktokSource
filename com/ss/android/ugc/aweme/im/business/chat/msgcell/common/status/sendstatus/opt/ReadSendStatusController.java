package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt;

import X.C1717290ugG;
import X.C1717300ugH;
import X.C1729600v07;
import X.C559630LqQ;
import X.InterfaceC1702260uI1;
import X.InterfaceC2170908Vs;
import Y.AConsumerS121S0100000_34;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ReadSendStatusController implements InterfaceC2170908Vs {
    public final InterfaceC1702260uI1 a;
    public Message b;
    public final BehaviorSubject<C1717290ugG> c;

    public void LJIJJLI(Message message, ReadSendStateKey readSendStateKey) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(readSendStateKey, "readSendStateKey");
    }

    public void LJIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.InterfaceC2170908Vs
    public final void LJIILIIL() {
        Message message = this.b;
        if (message != null) {
            this.a.resendMsg(message);
        } else {
            C559630LqQ.LJFF("call resendMsg with unbind controller plz check code", false, false, false, 14);
        }
    }

    public ReadSendStatusController(InterfaceC1702260uI1 service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.a = service;
        BehaviorSubject<C1717290ugG> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(new C1717290ugG((ReadSendStateKey) null, (Message) null, 7));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.c = behaviorSubjectCreateDefault;
    }

    @Override // X.InterfaceC2170808Vr
    public final Disposable LJIIIIZZ(Function1<? super C1717290ugG, Unit> onNext) {
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        if (this.b == null) {
            C559630LqQ.LJFF("call subscribe with unbind controller plz check code", false, false, false, 14);
        }
        Disposable disposableSubscribe = this.c.subscribe(new AConsumerS121S0100000_34(onNext, 55), new AConsumerS121S0100000_34((ReadSendStatusController$subscribe$2) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStatusController$subscribe$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("err ");
                sb.append(th);
                C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                return Unit.INSTANCE;
            }
        }, 55));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // X.InterfaceC2170908Vs
    public final void LJIILJJIL(FragmentActivity fragmentActivity, Message msg) {
        Long lValueOf;
        Integer numValueOf;
        Boolean boolValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Message message = this.b;
        if (message != null) {
            LJIL(message);
        }
        this.b = msg;
        C1717300ugH c1717300ugH = new C1717300ugH(msg.getUuid(), 1);
        StringBuilder sb = StringBuilderCache.get();
        Message message2 = this.b;
        if (message2 != null) {
            lValueOf = Long.valueOf(message2.getMsgId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(" state ");
        Message message3 = this.b;
        if (message3 != null) {
            numValueOf = Integer.valueOf(message3.getMsgStatus());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        Message message4 = this.b;
        if (message4 != null) {
            boolValueOf = Boolean.valueOf(CommonExtKt.LJIILJJIL(message4));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(' ');
        sb.append(this);
        IMLog.i(StringBuilderCache.release(sb));
        Message message5 = this.b;
        if (message5 != null) {
            numValueOf2 = Integer.valueOf(message5.getMsgStatus());
        } else {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            if (numValueOf2.intValue() == 0) {
                LJIJJ(ReadSendStateKey.PENDING, "bind", new ALambdaS918S0100000_34(c1717300ugH, 625));
            } else if (numValueOf2.intValue() == 1) {
                LJIJJ(ReadSendStateKey.SENDING, "bind", new ALambdaS918S0100000_34(c1717300ugH, 626));
            } else if (numValueOf2.intValue() == 3) {
                LJIJJ(ReadSendStateKey.SEND_FAIL, "bind", new ALambdaS918S0100000_34(c1717300ugH, 627));
            } else if (numValueOf2.intValue() == 2 && CommonExtKt.LJIILJJIL(msg)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("has edit ");
                sb2.append(C1729600v07.LIZJ(msg));
                IMLog.LIZ(StringBuilderCache.release(sb2));
                LJIJJ(ReadSendStateKey.SEND_SUCCESS, "bind", null);
            } else {
                LJIJJ(ReadSendStateKey.IDLE, "bind", null);
            }
        } else {
            LJIJJ(ReadSendStateKey.IDLE, "bind", null);
        }
        LJIJJLI(msg, this.c.blockingFirst().LIZ);
    }

    public final void LJIJJ(ReadSendStateKey status, String source, Function1<? super C1717300ugH, C1717300ugH> function1) {
        String uuid;
        C1717290ugG c1717290ugG;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("move to state ");
        sb.append(status.name());
        sb.append(" msguuid: ");
        Message message = this.b;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        sb.append(" source: ");
        sb.append(source);
        IMLog.LIZ(StringBuilderCache.release(sb));
        C1717290ugG value = this.c.getValue();
        if (value == null) {
            value = new C1717290ugG(ReadSendStateKey.IDLE, this.b, 4);
        }
        BehaviorSubject<C1717290ugG> behaviorSubject = this.c;
        if (function1 == null) {
            Message message2 = this.b;
            C1717300ugH extraInfo = value.LIZJ;
            Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
            c1717290ugG = new C1717290ugG(status, message2, extraInfo);
        } else {
            Message message3 = this.b;
            C1717300ugH extraInfo2 = function1.invoke(value.LIZJ);
            Intrinsics.checkNotNullParameter(extraInfo2, "extraInfo");
            c1717290ugG = new C1717290ugG(status, message3, extraInfo2);
        }
        behaviorSubject.onNext(c1717290ugG);
    }
}
