package com.bytedance.android.livesdk.widget;

import X.C04YG;
import X.C1435400nLb;
import X.InterfaceC1702406ep;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS440S0100000_6;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.WishFinishMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Action;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureDrop;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class WishFinishGestureWidget extends LiveRecyclableWidget {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 701));
    public RoomContext b;
    public ILiveEffectComposerManager c;
    public CompositeDisposable d;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d44fe;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        CompositeDisposable compositeDisposable = this.d;
        if (compositeDisposable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cd");
            compositeDisposable = null;
        }
        compositeDisposable.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        final IMessageManager value;
        super.onResume();
        this.d = new CompositeDisposable();
        RoomContext roomContext = this.b;
        if (roomContext != null && (interfaceC1702406epLJIIL = roomContext.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            final MessageType messageType = MessageType.WISH_FINISH_MESSAGE;
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.04W6
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v0, types: [X.04W8, com.ss.ugc.live.sdk.message.interfaces.OnMessageListener] */
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<T> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    final ?? r3 = new OnMessageListener() { // from class: X.04W8
                        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                        public final void onMessage(IMessage iMessage) {
                            if (iMessage instanceof WishFinishMessage) {
                                it.onNext(iMessage);
                            }
                        }
                    };
                    final IMessageManager iMessageManager = value;
                    final MessageType messageType2 = messageType;
                    it.setDisposable(Disposables.LIZ(new Action() { // from class: X.04W7
                        @Override // io.reactivex.functions.Action
                        public final void run() {
                            iMessageManager.removeMessageListener(messageType2.getIntType(), r3);
                        }
                    }));
                    value.addMessageListener(messageType.getIntType(), (OnMessageListener) r3);
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Flowable flowable = observableCreate.toFlowable(BackpressureStrategy.DROP);
            AConsumerS117S0100000_30 aConsumerS117S0100000_30 = new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(335), 566);
            flowable.getClass();
            ObjectHelper.requireNonNull(aConsumerS117S0100000_30, "onDrop is null");
            Disposable disposableLJJIIZI = new FlowableOnBackpressureDrop(flowable, aConsumerS117S0100000_30).LJIILLIIL(new AFunctionS440S0100000_6(new ALambdaS914S0100000_30(this, 1177), 40), 1, Flowable.a).LJJIIZI();
            CompositeDisposable compositeDisposable = this.d;
            if (compositeDisposable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cd");
                compositeDisposable = null;
            }
            RxUtilKt.LIZIZ(disposableLJJIIZI, compositeDisposable);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.b = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        List<String> list = LiveEffectContext.LJII;
        this.c = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ();
    }
}
