package com.ss.android.ugc.aweme.servicimpl.aigc;

import X.C0GU8;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class InjectHelper implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680160QfL b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InjectHelper.class, "asyncLoadingApi", "getAsyncLoadingApi()Lcom/ss/android/ugc/gamora/recorder/effect/RecordAsyncLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    public InjectHelper(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, C0GU8.class);
    }

    public final <T extends InterfaceC383470Ety> void LIZ(Class<T> calzz, Function1<? super T, Unit> onReady) {
        Intrinsics.checkNotNullParameter(calzz, "calzz");
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        ObjectContainerExtensionsKt.LIZIZ(this.a, calzz, new ALambdaS893S0100000_9((Function1) onReady, 471));
    }
}
