package com.google.common.collect;

import X.AbstractC212705185s;
import X.C185E;
import X.InterfaceC212706185t;
import X.InterfaceC212708185v;
import java.io.Serializable;

/* loaded from: classes39.dex */
public final class Multisets {

    public static class ImmutableEntry<E> extends AbstractC212705185s<E> implements Serializable {
        public static final long serialVersionUID = 0;
        public final int count;
        public final E element;

        public ImmutableEntry<E> nextInBucket() {
            return null;
        }

        @Override // X.InterfaceC212706185t
        public final int getCount() {
            return this.count;
        }

        @Override // X.InterfaceC212706185t
        public final E getElement() {
            return this.element;
        }

        public ImmutableEntry(E e, int i) {
            this.element = e;
            this.count = i;
            C185E.LIZIZ(i, "count");
        }
    }

    public static boolean LIZ(InterfaceC212708185v<?> interfaceC212708185v, Object obj) {
        if (obj == interfaceC212708185v) {
            return true;
        }
        if (obj instanceof InterfaceC212708185v) {
            InterfaceC212708185v interfaceC212708185v2 = (InterfaceC212708185v) obj;
            if (interfaceC212708185v.size() == interfaceC212708185v2.size() && interfaceC212708185v.entrySet().size() == interfaceC212708185v2.entrySet().size()) {
                for (InterfaceC212706185t interfaceC212706185t : interfaceC212708185v2.entrySet()) {
                    if (interfaceC212708185v.count(interfaceC212706185t.getElement()) != interfaceC212706185t.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }
}
