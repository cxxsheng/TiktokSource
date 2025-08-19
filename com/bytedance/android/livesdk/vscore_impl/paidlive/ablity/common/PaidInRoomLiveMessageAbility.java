package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common;

import X.C07V1;
import X.C07V4;
import X.C07VH;
import X.InterfaceC1702406ep;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PaidInRoomLiveMessageAbility implements C07V4, C07VH {
    public final IPaidScope a;
    public final Lazy b;
    public final PaidInRoomLiveMessageAbility$paidLiveMessageManager$1 c;

    @Override // X.C07V4
    public final C07V1 F7() {
        return this.c;
    }

    @Override // X.C07VH
    public final void onStart() {
        IMessageManager iMessageManagerLIZ = LIZ();
        if (iMessageManagerLIZ != null) {
            iMessageManagerLIZ.startMessage();
        }
    }

    public final IMessageManager LIZ() {
        return (IMessageManager) this.a.getPaidScopeDataProvider().getDataCenter().get("data_message_manager", (String) null);
    }

    @Override // X.C07VH
    public final void onStop() {
        IMessageManager iMessageManagerLIZ = LIZ();
        if (iMessageManagerLIZ != null) {
            iMessageManagerLIZ.stopMessage(false);
        }
        IMessageManager iMessageManagerLIZ2 = LIZ();
        if (iMessageManagerLIZ2 != null) {
            iMessageManagerLIZ2.release();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.PaidInRoomLiveMessageAbility$paidLiveMessageManager$1] */
    public PaidInRoomLiveMessageAbility(IPaidScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 405));
        this.c = new C07V1() { // from class: com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.PaidInRoomLiveMessageAbility$paidLiveMessageManager$1
            @Override // X.C07V1
            public final void LIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                InterfaceC1702406ep interfaceC1702406ep = (InterfaceC1702406ep) this.LIZ.b.getValue();
                if (interfaceC1702406ep != null) {
                    interfaceC1702406ep.LIZ(new ALambdaS887S0100000_3(listener, 906));
                }
                IMessageManager iMessageManagerLIZ = this.LIZ.LIZ();
                if (iMessageManagerLIZ != null) {
                    iMessageManagerLIZ.addMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
            }

            @Override // X.C07V1
            public final void LIZIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                InterfaceC1702406ep interfaceC1702406ep = (InterfaceC1702406ep) this.LIZ.b.getValue();
                if (interfaceC1702406ep != null) {
                    interfaceC1702406ep.LIZ(new ALambdaS887S0100000_3(listener, 907));
                }
                IMessageManager iMessageManagerLIZ = this.LIZ.LIZ();
                if (iMessageManagerLIZ != null) {
                    iMessageManagerLIZ.removeMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
            }
        };
    }
}
