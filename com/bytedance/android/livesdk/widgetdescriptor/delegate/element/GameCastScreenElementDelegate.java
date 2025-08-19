package com.bytedance.android.livesdk.widgetdescriptor.delegate.element;

import X.AbstractC1443570nYm;
import X.C1567305y8;
import X.C1618306Fe;
import X.InterfaceC1162704Zy;
import X.InterfaceC15840061z;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.delegate.ElementDelegate;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class GameCastScreenElementDelegate extends ElementDelegate<C1567305y8> {
    public final Lazy g;

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.delegate.ElementDelegate
    public final void LIZLLL() {
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.delegate.ElementDelegate
    public final void LIZJ() {
        RoomContext roomContextLIZIZ;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyMm1;
        Observable<AbstractC1443570nYm<PadOrientation>> observableOnValueChanged;
        LJ();
        if (PadConfigUtils.LIZJ() && (roomContextLIZIZ = LIZIZ().LIZIZ()) != null && (interfaceC1162704ZyMm1 = roomContextLIZIZ.mm1()) != null && (observableOnValueChanged = interfaceC1162704ZyMm1.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 981), 633));
        }
    }

    public final void LJ() {
        MutableLiveData<VideoViewParams> params;
        InterfaceC15840061z interfaceC15840061z = (InterfaceC15840061z) this.g.getValue();
        LifecycleOwner lifecycleOwner = null;
        if (interfaceC15840061z != null && (params = interfaceC15840061z.getParams()) != null) {
            LifecycleOwner lifecycleOwner2 = this.d;
            if (lifecycleOwner2 != null) {
                lifecycleOwner = lifecycleOwner2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            }
            params.observe(lifecycleOwner, new AObjectS143S0100000_3(this, 141));
            VideoViewParams value = params.getValue();
            if (value != null) {
                LJFF(value);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameCastScreenElementDelegate(ElementType elementType) {
        super(elementType);
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 480));
    }

    public final void LJFF(VideoViewParams videoViewParams) {
        int iLJIIIZ;
        if (C1618306Fe.LJIIJ(LIZIZ())) {
            iLJIIIZ = videoViewParams.a;
        } else {
            iLJIIIZ = videoViewParams.a + ((int) UtilityKotlinExtentionsKt.LJIIIZ(1));
        }
        ElementConstraint elementConstraint = new ElementConstraint(iLJIIIZ, -1);
        ElementConstraint.Side side = ElementConstraint.Side.TOP;
        elementConstraint.LJFF(side, side, videoViewParams.c);
        ElementConstraint.Side side2 = ElementConstraint.Side.LEFT;
        elementConstraint.LJ(side2, side2, 0.0f);
        ElementConstraint.Side side3 = ElementConstraint.Side.RIGHT;
        elementConstraint.LJ(side3, side3, 0.0f);
        elementConstraint.LJIIJ = 0;
        LIZ(elementConstraint);
    }
}
