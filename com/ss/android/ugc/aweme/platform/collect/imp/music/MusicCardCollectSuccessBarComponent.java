package com.ss.android.ugc.aweme.platform.collect.imp.music;

import X.AbstractC1340820kt3;
import X.C0G0A;
import X.C1340890ktA;
import X.InterfaceC1340110kru;
import X.InterfaceC1340780ksz;
import android.app.Activity;
import android.content.Context;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicCardCollectSuccessBarComponent<V extends InterfaceC1340780ksz> extends AbstractC1340820kt3<C0G0A, V, BaseResponse> {
    public final Function0<Map<String, String>> d;
    public final Lazy e;

    public MusicCardCollectSuccessBarComponent() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MusicCardCollectSuccessBarComponent(Function0<? extends Map<String, String>> function0) {
        this.d = function0;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 544));
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZLLL(boolean z) {
        DuxPopupNotice duxPopupNotice = ((C1340890ktA) this.e.getValue()).LIZLLL;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZJ(boolean z) {
        Activity activity;
        InterfaceC1340110kru interfaceC1340110kru = this.a;
        Context context = null;
        if (interfaceC1340110kru != null) {
            context = interfaceC1340110kru.context();
        }
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            if (z) {
                ((C1340890ktA) this.e.getValue()).LIZ(activity);
                return;
            }
            DuxPopupNotice duxPopupNotice = ((C1340890ktA) this.e.getValue()).LIZLLL;
            if (duxPopupNotice == null) {
                return;
            }
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZ(Object response, boolean z) {
        Intrinsics.checkNotNullParameter(response, "response");
    }
}
