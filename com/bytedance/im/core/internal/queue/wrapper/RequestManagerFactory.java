package com.bytedance.im.core.internal.queue.wrapper;

import X.InterfaceC20395514kY;
import X.InterfaceC20423914p8;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.proto.Response;
import java.util.ArrayList;
import java.util.Comparator;

/* loaded from: classes50.dex */
public class RequestManagerFactory {

    /* renamed from: com.bytedance.im.core.internal.queue.wrapper.RequestManagerFactory$3, reason: invalid class name */
    /* loaded from: classes37.dex */
    public class AnonymousClass3 extends BaseRequestManagerInterceptor {
        @Override // X.InterfaceC20423914p8
        public final boolean LIZIZ(RequestItem requestItem) {
            return true;
        }

        @Override // X.InterfaceC20423914p8
        public final boolean LIZJ(Response response) {
            return true;
        }

        @Override // X.InterfaceC20423914p8
        public final RequestManagerPriority getPriority() {
            return RequestManagerPriority.LOW;
        }

        public AnonymousClass3(InterfaceC20395514kY interfaceC20395514kY) {
            super(interfaceC20395514kY);
        }
    }

    /* renamed from: com.bytedance.im.core.internal.queue.wrapper.RequestManagerFactory$4, reason: invalid class name */
    /* loaded from: classes37.dex */
    public class AnonymousClass4 extends BaseRequestManagerInterceptor {
        @Override // X.InterfaceC20423914p8
        public final boolean LIZJ(Response response) {
            return false;
        }

        @Override // X.InterfaceC20423914p8
        public final RequestManagerPriority getPriority() {
            return RequestManagerPriority.HIGH;
        }

        public AnonymousClass4(InterfaceC20395514kY interfaceC20395514kY) {
            super(interfaceC20395514kY);
        }

        @Override // X.InterfaceC20423914p8
        public final boolean LIZIZ(RequestItem requestItem) {
            requestItem.h3();
            return false;
        }
    }

    /* renamed from: com.bytedance.im.core.internal.queue.wrapper.RequestManagerFactory$1, reason: invalid class name */
    /* loaded from: classes19.dex */
    public class AnonymousClass1 extends ArrayList<InterfaceC20423914p8> {
        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(InterfaceC20423914p8 interfaceC20423914p8) {
            if (interfaceC20423914p8 == null) {
                return false;
            }
            return super.add((AnonymousClass1) interfaceC20423914p8);
        }
    }

    /* renamed from: com.bytedance.im.core.internal.queue.wrapper.RequestManagerFactory$2, reason: invalid class name */
    /* loaded from: classes37.dex */
    public class AnonymousClass2 implements Comparator<InterfaceC20423914p8> {
        @Override // java.util.Comparator
        public final int compare(InterfaceC20423914p8 interfaceC20423914p8, InterfaceC20423914p8 interfaceC20423914p82) {
            return interfaceC20423914p8.getPriority().compareTo(interfaceC20423914p82.getPriority());
        }
    }
}
