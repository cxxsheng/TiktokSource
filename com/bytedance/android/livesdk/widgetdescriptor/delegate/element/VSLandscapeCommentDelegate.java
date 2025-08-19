package com.bytedance.android.livesdk.widgetdescriptor.delegate.element;

import X.C1567305y8;
import X.C1634230sWI;
import X.C1718006hL;
import X.InterfaceC1162204Zt;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.delegate.ElementDelegate;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSLandscapeCommentDelegate extends ElementDelegate<C1567305y8> {
    @Override // com.bytedance.android.live.core.tetris.layer.core.element.delegate.ElementDelegate
    public final void LIZLLL() {
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.delegate.ElementDelegate
    public final void LIZJ() {
        IVSPlayerService iVSPlayerService;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C1718006hL c1718006hLProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        Observable<Boolean> observableOnValueChanged;
        DataCenter dataCenter = LIZIZ().getDataCenter();
        if (dataCenter != null && (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(dataCenter)) != null && (c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter)) != null && (interfaceC1162204ZtQl1 = c1718006hLProvideContext.ql1()) != null && (observableOnValueChanged = interfaceC1162204ZtQl1.onValueChanged()) != null) {
            LifecycleOwner lifecycleOwner = this.d;
            if (lifecycleOwner == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                lifecycleOwner = null;
            }
            InterfaceC918970Zue interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(C1634230sWI.LJFF(lifecycleOwner));
            if (interfaceC918970Zue != null) {
                interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 983), 635));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSLandscapeCommentDelegate(ElementType elementType) {
        super(elementType);
        Intrinsics.checkNotNullParameter(elementType, "elementType");
    }
}
