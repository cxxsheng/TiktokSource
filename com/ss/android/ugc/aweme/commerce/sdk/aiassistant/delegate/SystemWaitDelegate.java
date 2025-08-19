package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate;

import X.C2039707s8;
import X.C2325231FtG;
import X.C374220Ef3;
import X.InterfaceC1094920eUR;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes47.dex */
public final class SystemWaitDelegate implements InterfaceC1094920eUR {
    public final List<String> LIZ;

    @Override // X.InterfaceC1094920eUR
    public final List<String> LIZ() {
        return this.LIZ;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.SystemWaitDelegate$2", f = "SystemWaitDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.SystemWaitDelegate$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<C2039707s8, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = SystemWaitDelegate.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C2039707s8 c2039707s8, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(c2039707s8, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C2039707s8 c2039707s8 = (C2039707s8) this.L$0;
                if (c2039707s8 != null && c2039707s8.LIZ != null && !c2039707s8.LIZ.isEmpty()) {
                    ((ArrayList) SystemWaitDelegate.this.LIZ).clear();
                    ((ArrayList) SystemWaitDelegate.this.LIZ).addAll(c2039707s8.LIZ);
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public SystemWaitDelegate(LifecycleOwner lifecycleOwner, ShoppingGuideViewModel vm) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.LIZ = new ArrayList();
        C374220Ef3.LIZJ(vm, lifecycleOwner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.SystemWaitDelegate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2325231FtG) obj).LJFF;
            }
        }, new AnonymousClass2(null));
    }
}
