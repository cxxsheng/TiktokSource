package com.bytedance.creativex.camerakit.camera.session.event;

import X.C0RA8;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import kotlin.Pair;

/* loaded from: classes9.dex */
public abstract class SessionContextChangeEvent {
    public /* synthetic */ SessionContextChangeEvent(int i) {
        this();
    }

    public abstract Pair<C0RA8<?>, ICaptureSessionContext> LIZ();

    public static final class DidChange extends SessionContextChangeEvent {
        public final Pair<C0RA8<?>, ICaptureSessionContext> LIZ;

        @Override // com.bytedance.creativex.camerakit.camera.session.event.SessionContextChangeEvent
        public final Pair<C0RA8<?>, ICaptureSessionContext> LIZ() {
            return this.LIZ;
        }

        public DidChange(Pair pair) {
            super(0);
            this.LIZ = pair;
        }
    }

    public SessionContextChangeEvent() {
    }
}
