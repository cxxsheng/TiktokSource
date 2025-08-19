package com.bytedance.qss.module.actor.business;

import X.AbstractC2337061GTl;
import X.C1GU2;
import X.C1GUD;
import X.InterfaceC856650XcK;
import com.bytedance.qss.logger.LLog;
import kotlin.Unit;

/* loaded from: classes48.dex */
public final class ActorModule extends AbstractC2337061GTl implements C1GU2 {
    public static final C1GUD Companion = new Object() { // from class: X.1GUD
    };

    @Override // X.AbstractC2337061GTl, X.InterfaceC2337141GTt
    public InterfaceC856650XcK taskFactory() {
        return new InterfaceC856650XcK() { // from class: X.1GUM
            public final C827900WSz LIZ = new C827900WSz("ACTOR", 2);

            @Override // X.C0WT5
            public final C827900WSz getProperty() {
                return this.LIZ;
            }

            @Override // X.InterfaceC856650XcK
            public final InterfaceC856670XcM LJFF() {
                final C827900WSz c827900WSz = this.LIZ;
                return new AbstractC2337221GUb(c827900WSz) { // from class: X.1GUU
                    @Override // X.InterfaceC856680XcN
                    public final Unit run() {
                        LLog.LIZ("ActorTask", "ActorTask load success", new Object[0]);
                        return Unit.INSTANCE;
                    }
                };
            }
        };
    }

    @Override // X.AbstractC2337061GTl, X.InterfaceC2337141GTt
    public void install(int i) {
        super.install(i);
        LLog.LIZ("ActorModule", "ActorModule install", new Object[0]);
    }
}
