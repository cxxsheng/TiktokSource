package com.ss.android.ugc.aweme.commerce.sdk.mall.message.messagedeleagete;

import X.C1FB1;
import X.C1FB7;
import X.C1FBC;
import X.C1FBF;
import X.C2306731FAu;
import Y.AConsumerS137S0100000_50;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleMessage;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallAbstractBubbleResult;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.api.MallBubbleGetAPI;
import com.ss.android.ugc.aweme.commerce.sdk.mall.message.MallMessageCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MallMessageDelegateV1 implements C1FBF {
    public final C1FBC LIZ;
    public final C1FB7 LIZIZ;
    public boolean LIZJ;

    @Override // X.C1FBF
    public final void LIZ() {
        LIZIZ();
    }

    public final void LIZIZ() {
        final MallBubbleMessage mallBubbleMessagePoll;
        if (this.LIZJ) {
            return;
        }
        C1FB7 c1fb7 = this.LIZIZ;
        if ((!c1fb7.LIZIZ.isEmpty()) && (mallBubbleMessagePoll = c1fb7.LIZIZ.poll()) != null) {
            this.LIZJ = true;
            ThreadUtils.LIZIZ(new Runnable(this) { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.message.messagedeleagete.MallMessageDelegateV1$handleMessage$1
                public CallbackRunnable _d_p;
                public final /* synthetic */ MallMessageDelegateV1 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Observable observableSubscribeOn;
                    Observable observableObserveOn;
                    MallBubbleGetAPI.LIZ.getClass();
                    Observable observableLIZJ = C1FB1.LIZJ(Integer.valueOf(mallBubbleMessagePoll.getMsgType()), Integer.valueOf(mallBubbleMessagePoll.getMsgSubType()), Integer.valueOf(C1FB1.LIZIZ()), C1FB1.LIZ(), mallBubbleMessagePoll.getExtra());
                    if (observableLIZJ != null && (observableSubscribeOn = observableLIZJ.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                        observableObserveOn.subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS522S0200000_50(this.b, mallBubbleMessagePoll, 30), 32), new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this.b, 138), 32));
                    }
                    C2306731FAu.LIZIZ(mallBubbleMessagePoll, MallAbstractBubbleResult.SUCCESS);
                }
            });
        }
    }

    public MallMessageDelegateV1(MallMessageCenter listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = new C1FB7(this);
    }
}
