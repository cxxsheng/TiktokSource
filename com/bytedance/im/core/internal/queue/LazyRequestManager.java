package com.bytedance.im.core.internal.queue;

import X.InterfaceC20395514kY;
import X.InterfaceC20459914uw;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.utils.IImHandler;
import java.util.List;

/* loaded from: classes37.dex */
public class LazyRequestManager implements InterfaceC20395514kY {
    public static final InterfaceC20395514kY c = new AnonymousClass1();
    public volatile InterfaceC20395514kY a = c;
    public IImHandler b;

    /* renamed from: com.bytedance.im.core.internal.queue.LazyRequestManager$1, reason: invalid class name */
    public class AnonymousClass1 implements InterfaceC20395514kY {
        @Override // X.InterfaceC20395514kY
        public final void release() {
        }

        @Override // X.InterfaceC20395514kY
        public final void clear() {
            throw new IllegalStateException("can't access here");
        }

        @Override // X.InterfaceC20395514kY
        public final void H1(IImHandler iImHandler) {
            throw new IllegalStateException("can't access here");
        }

        @Override // X.InterfaceC20395514kY
        public final void L(RequestItem requestItem) {
            throw new IllegalStateException("can't access here");
        }

        @Override // X.InterfaceC20395514kY
        public final void LLLLJ(List<Long> list) {
            throw new IllegalStateException("can't access here");
        }

        @Override // X.InterfaceC20395514kY
        public final void z(Response response, TraceStruct traceStruct) {
            throw new IllegalStateException("can't access here");
        }
    }

    @Override // X.InterfaceC20395514kY
    public final void release() {
        this.a.getClass();
    }

    @Override // X.InterfaceC20395514kY
    public final void clear() {
        if (this.a != c) {
            ((AnonymousClass1) this.a).clear();
            throw null;
        }
    }

    @Override // X.InterfaceC20395514kY
    public final void LLLLJ(List<Long> list) {
        if (this.a != c) {
            ((AnonymousClass1) this.a).LLLLJ(list);
            throw null;
        }
    }

    public LazyRequestManager(InterfaceC20459914uw interfaceC20459914uw) {
        if (interfaceC20459914uw != null) {
        } else {
            throw new NullPointerException("producer is null");
        }
    }

    @Override // X.InterfaceC20395514kY
    public final void H1(IImHandler iImHandler) {
        if (this.a != c) {
            ((AnonymousClass1) this.a).H1(iImHandler);
            throw null;
        }
        this.b = iImHandler;
    }

    @Override // X.InterfaceC20395514kY
    public final void L(RequestItem requestItem) {
        boolean z;
        InterfaceC20395514kY interfaceC20395514kY = this.a;
        InterfaceC20395514kY interfaceC20395514kY2 = c;
        if (interfaceC20395514kY != interfaceC20395514kY2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            synchronized (this) {
                if (this.a == interfaceC20395514kY2) {
                    throw null;
                }
            }
        }
        ((AnonymousClass1) this.a).L(requestItem);
        throw null;
    }

    @Override // X.InterfaceC20395514kY
    public final void z(Response response, TraceStruct traceStruct) {
        boolean z;
        InterfaceC20395514kY interfaceC20395514kY = this.a;
        InterfaceC20395514kY interfaceC20395514kY2 = c;
        if (interfaceC20395514kY != interfaceC20395514kY2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            synchronized (this) {
                if (this.a == interfaceC20395514kY2) {
                    throw null;
                }
            }
        }
        ((AnonymousClass1) this.a).z(response, traceStruct);
        throw null;
    }
}
