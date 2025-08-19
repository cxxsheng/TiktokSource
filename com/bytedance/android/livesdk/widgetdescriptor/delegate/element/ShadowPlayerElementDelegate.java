package com.bytedance.android.livesdk.widgetdescriptor.delegate.element;

import X.AbstractC1443570nYm;
import X.C06AF;
import X.C06FP;
import X.C1567305y8;
import X.C1618306Fe;
import X.C1621630sBy;
import X.InterfaceC1162704Zy;
import X.InterfaceC15840061z;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.GlobalElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.delegate.ElementDelegate;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ShadowPlayerElementDelegate extends ElementDelegate<C1567305y8> {
    public final Lazy g;

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.delegate.ElementDelegate
    public final void LIZLLL() {
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.delegate.ElementDelegate
    public final void LIZJ() {
        RoomContext roomContextLIZIZ;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyMm1;
        Observable<AbstractC1443570nYm<PadOrientation>> observableOnValueChanged;
        C06FP.LIZ("ShadowPlayerElementDelegate: onElementAdded");
        MutableLiveData<VideoViewParams> params = ((InterfaceC15840061z) this.g.getValue()).getParams();
        LifecycleOwner lifecycleOwner = this.d;
        if (lifecycleOwner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            lifecycleOwner = null;
        }
        params.observe(lifecycleOwner, new AObjectS143S0100000_3(this, 143));
        VideoViewParams value = params.getValue();
        if (value != null) {
            LJ(value);
        }
        if (PadConfigUtils.LIZJ() && (roomContextLIZIZ = LIZIZ().LIZIZ()) != null && (interfaceC1162704ZyMm1 = roomContextLIZIZ.mm1()) != null && (observableOnValueChanged = interfaceC1162704ZyMm1.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 982), 634));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadowPlayerElementDelegate(GlobalElementType elementType) {
        super(elementType);
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 481));
    }

    public final void LJ(VideoViewParams videoViewParams) {
        ElementConstraint elementConstraint;
        DataCenter dataCenter;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShadowPlayerElementDelegate: updateVirtualPlayerWidget,using param:");
        sb.append(videoViewParams);
        C06FP.LIZ(StringBuilderCache.release(sb));
        DataCenter dataCenter2 = LIZIZ().getDataCenter();
        if (dataCenter2 != null) {
            Boolean bool = Boolean.FALSE;
            if (Intrinsics.areEqual(dataCenter2.get("cmd_player_view_measure_ready", (String) bool), bool) && (dataCenter = LIZIZ().getDataCenter()) != null) {
                dataCenter.lambda$put$1("cmd_player_view_measure_ready", Boolean.TRUE);
            }
        }
        if (LandscapePublicScreenUtils.isSpiltMode(C06AF.LIZ(LIZIZ()), C1618306Fe.LJIJ(LIZIZ())) && C1618306Fe.LJII(LIZIZ()) && LandscapePublicScreenUtils.isEnableLandscapeChat(C1618306Fe.LJIJ(LIZIZ()))) {
            elementConstraint = new ElementConstraint(videoViewParams.a, C1621630sBy.LJIL());
        } else {
            elementConstraint = new ElementConstraint(videoViewParams.a, videoViewParams.b);
        }
        ElementConstraint.Side side = ElementConstraint.Side.TOP;
        elementConstraint.LJFF(side, side, videoViewParams.c);
        ElementConstraint.Side side2 = ElementConstraint.Side.LEFT;
        elementConstraint.LJ(side2, side2, 0.0f);
        ElementConstraint.Side side3 = ElementConstraint.Side.RIGHT;
        elementConstraint.LJ(side3, side3, 0.0f);
        elementConstraint.LJIIJ = 0;
        if (PadConfigUtils.LIZJ() && C06AF.LIZJ(LIZIZ())) {
            if (!OrientationUtils.LJIIL()) {
                ElementConstraint.Side side4 = ElementConstraint.Side.BOTTOM;
                elementConstraint.LIZJ(side4, ElementType.LJ, side4, 0.0f);
            } else {
                ElementConstraint.Side side5 = ElementConstraint.Side.BOTTOM;
                elementConstraint.LJ(side5, side5, 0.0f);
            }
        }
        LIZ(elementConstraint);
    }
}
