package com.ss.android.ugc.aweme.detail.ultra.component.arch.context;

import X.C23459091a;
import X.C23460091b;
import X.InterfaceC534800KrT;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes6.dex */
public final class DispatcherViewModel extends ViewModel implements IDispatcher {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(77));

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher
    public final <I extends InterfaceC534800KrT> void M70(I action, IDispatcher.EventType eventType) {
        MutableSharedFlow<Object> mutableSharedFlow;
        boolean z;
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a.getValue();
        String qualifiedName = Reflection.getOrCreateKotlinClass(action.getClass()).getQualifiedName();
        Object objLIZ = concurrentHashMap.get(qualifiedName);
        if (objLIZ == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(qualifiedName, (objLIZ = C23460091b.LIZ()))) != null) {
            objLIZ = objPutIfAbsent;
        }
        C23459091a c23459091a = (C23459091a) objLIZ;
        if (eventType != IDispatcher.EventType.NONE) {
            mutableSharedFlow = c23459091a.LIZIZ;
        } else {
            mutableSharedFlow = c23459091a.LIZ;
        }
        if (eventType == IDispatcher.EventType.STICKY_CONSUMED_ONCE) {
            z = true;
        } else {
            z = false;
        }
        c23459091a.LIZJ = z;
        mutableSharedFlow.tryEmit(action);
    }
}
