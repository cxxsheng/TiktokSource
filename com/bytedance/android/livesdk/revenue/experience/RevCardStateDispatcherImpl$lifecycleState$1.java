package com.bytedance.android.livesdk.revenue.experience;

import X.C0ZSH;
import X.C1624410sGS;
import X.InterfaceC1624400sGR;
import com.bytedance.android.live.room.api.messagewindow.lifecycle.ICardLifecycle$State;
import com.bytedance.android.livesdk.revenue.experience.IRevCardLifecycle$State;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final /* synthetic */ class RevCardStateDispatcherImpl$lifecycleState$1 extends FunctionReferenceImpl implements Function1<C0ZSH, InterfaceC1624400sGR> {
    public static final RevCardStateDispatcherImpl$lifecycleState$1 INSTANCE = new RevCardStateDispatcherImpl$lifecycleState$1();

    public RevCardStateDispatcherImpl$lifecycleState$1() {
        super(1, C1624410sGS.class, "toRevType", "toRevType(Lcom/bytedance/android/live/room/api/messagewindow/state/source/CardStateSource;)Lcom/bytedance/android/livesdk/revenue/experience/IRevCardStateSource;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final InterfaceC1624400sGR invoke(final C0ZSH p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new InterfaceC1624400sGR(p0) { // from class: X.0sGQ
            public final C0ZSH LIZ;

            @Override // X.InterfaceC1624400sGR
            public final IRevCardLifecycle$State getState() {
                ICardLifecycle$State iCardLifecycle$State = this.LIZ.LIZIZ;
                Intrinsics.checkNotNullParameter(iCardLifecycle$State, "<this>");
                switch (C1624350sGM.LIZ[iCardLifecycle$State.ordinal()]) {
                    case 1:
                        return IRevCardLifecycle$State.Initialized;
                    case 2:
                        return IRevCardLifecycle$State.Created;
                    case 3:
                        return IRevCardLifecycle$State.Stored;
                    case 4:
                        return IRevCardLifecycle$State.Started;
                    case 5:
                        return IRevCardLifecycle$State.Showed;
                    case 6:
                        return IRevCardLifecycle$State.Hidden;
                    case 7:
                        return IRevCardLifecycle$State.Destroyed;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }

            {
                Intrinsics.checkNotNullParameter(p0, "original");
                this.LIZ = p0;
            }
        };
    }
}
