package com.bytedance.android.livesdk.widget.schedule;

import X.AbstractC2336241GQh;
import X.AbstractC2336311GQo;
import X.AbstractC2336321GQp;
import X.C909600ZfX;
import X.InterfaceC2336331GQq;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class WidgetLoadState {
    public final InterfaceC2336331GQq LIZ;
    public DataCenter LIZIZ;
    public final StateMachine<AbstractC2336311GQo, AbstractC2336241GQh, AbstractC2336321GQp> LIZJ;

    public WidgetLoadState(InterfaceC2336331GQq widgetLoadStageHandle) {
        Intrinsics.checkNotNullParameter(widgetLoadStageHandle, "widgetLoadStageHandle");
        this.LIZ = widgetLoadStageHandle;
        this.LIZJ = C909600ZfX.LIZ(new ALambdaS935S0100000_51(this, 128));
    }

    public final void LIZ(final Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZJ.transition(new AbstractC2336241GQh(room) { // from class: X.1GQg
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(room, true);
                Intrinsics.checkNotNullParameter(room, "room");
            }
        }, null);
    }

    public final void LIZJ(final Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZJ.transition(new AbstractC2336241GQh(room) { // from class: X.1GQj
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(room, true);
                Intrinsics.checkNotNullParameter(room, "room");
            }
        }, null);
    }

    public final void LIZLLL(final Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZJ.transition(new AbstractC2336241GQh(room) { // from class: X.1GQk
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(room, true);
                Intrinsics.checkNotNullParameter(room, "room");
            }
        }, null);
    }

    public final void LIZIZ(final Room room, final boolean z) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZJ.transition(new AbstractC2336241GQh(room, z) { // from class: X.1GQi
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(room, z);
                Intrinsics.checkNotNullParameter(room, "room");
            }
        }, null);
    }
}
