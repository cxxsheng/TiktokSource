package com.bytedance.android.scope.internal;

import X.C07VH;
import X.C17W9;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ServiceDescriptor {
    public final Class<? extends C07VH> LIZ;
    public final Set<Class<?>> LIZIZ;
    public final Function2<C17W9, Class<?>, C07VH> LIZJ;
    public final ServiceFactory LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceDescriptor)) {
            return false;
        }
        ServiceDescriptor serviceDescriptor = (ServiceDescriptor) obj;
        return Intrinsics.areEqual(this.LIZ, serviceDescriptor.LIZ) && Intrinsics.areEqual(this.LIZIZ, serviceDescriptor.LIZIZ) && Intrinsics.areEqual(this.LIZJ, serviceDescriptor.LIZJ) && Intrinsics.areEqual(this.LIZLLL, serviceDescriptor.LIZLLL) && this.LJ == serviceDescriptor.LJ && this.LJFF == serviceDescriptor.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Function2<C17W9, Class<?>, C07VH> function2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (function2 == null ? 0 : function2.hashCode())) * 31;
        ServiceFactory serviceFactory = this.LIZLLL;
        return ((((iHashCode2 + (serviceFactory != null ? serviceFactory.hashCode() : 0)) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceDescriptor(serviceCls=");
        sb.append(this.LIZ);
        sb.append(", serviceTypes=");
        sb.append(this.LIZIZ);
        sb.append(", serviceCreator=");
        sb.append(this.LIZJ);
        sb.append(", serviceFactory=");
        sb.append(this.LIZLLL);
        sb.append(", serviceFactoryIndex=");
        sb.append(this.LJ);
        sb.append(", serviceAttributes=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Class<? extends C07VH> getServiceCls() {
        return this.LIZ;
    }

    public final int getServiceFactoryIndex() {
        return this.LJ;
    }

    public final Set<Class<?>> getServiceTypes() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ServiceDescriptor(Class<? extends C07VH> serviceCls, Set<? extends Class<?>> serviceTypes, ServiceFactory serviceFactory, int i) {
        this(serviceCls, serviceTypes, serviceFactory, i, 0, 0);
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        Intrinsics.checkNotNullParameter(serviceTypes, "serviceTypes");
        Intrinsics.checkNotNullParameter(serviceFactory, "serviceFactory");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ServiceDescriptor(Class<? extends C07VH> serviceCls, Set<? extends Class<?>> serviceTypes, ServiceFactory serviceFactory, int i, int i2) {
        this(serviceCls, serviceTypes, serviceFactory, i, i2, 0);
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        Intrinsics.checkNotNullParameter(serviceTypes, "serviceTypes");
        Intrinsics.checkNotNullParameter(serviceFactory, "serviceFactory");
    }

    public ServiceDescriptor(Class serviceCls, Set serviceTypes, ServiceFactory serviceFactory, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        Intrinsics.checkNotNullParameter(serviceTypes, "serviceTypes");
        this.LIZ = serviceCls;
        this.LIZIZ = serviceTypes;
        this.LIZJ = null;
        this.LIZLLL = serviceFactory;
        this.LJ = i;
        this.LJFF = i2;
    }
}
