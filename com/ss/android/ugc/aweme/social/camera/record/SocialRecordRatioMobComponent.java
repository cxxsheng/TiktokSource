package com.ss.android.ugc.aweme.social.camera.record;

import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC685060QnF;
import bytekn.foundation.logger.Log;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SocialRecordRatioMobComponent extends LogicComponent<InterfaceC685060QnF> implements InterfaceC685060QnF, InterfaceC680210QfQ {
    public final ObjectContainer a;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        Log.INSTANCE.d("SocialRecordRatioMobComponent", "SocialRecordRatioMobComponent onCreate");
        if (this.a.LIZLLL(RecordRatioApiComponent.class)) {
            whenReadyOrThrowInternal(this.a, RecordRatioApiComponent.class, new ALambdaS900S0100000_16(this, 775));
        }
    }

    public SocialRecordRatioMobComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }
}
