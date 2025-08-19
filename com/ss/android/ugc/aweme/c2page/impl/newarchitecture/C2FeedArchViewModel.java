package com.ss.android.ugc.aweme.c2page.impl.newarchitecture;

import X.C23459091a;
import X.C23460091b;
import X.InterfaceC534800KrT;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes6.dex */
public final class C2FeedArchViewModel extends ViewModel implements IDispatcher {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(52));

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

    public final <I extends InterfaceC534800KrT> Job Yk1(KClass<I> eventKClass, CoroutineScope coroutineScope, CoroutineDispatcher dispatcher, Function1<? super I, Unit> block) {
        Object objPutIfAbsent;
        CoroutineScope viewModelScope = coroutineScope;
        Intrinsics.checkNotNullParameter(eventKClass, "eventKClass");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(block, "block");
        String qualifiedName = eventKClass.getQualifiedName();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a.getValue();
        Object objLIZ = concurrentHashMap.get(qualifiedName);
        if (objLIZ == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(qualifiedName, (objLIZ = C23460091b.LIZ()))) != null) {
            objLIZ = objPutIfAbsent;
        }
        C23459091a c23459091a = (C23459091a) objLIZ;
        if (viewModelScope == null) {
            viewModelScope = ViewModelKt.getViewModelScope(this);
        }
        return BuildersKt__Builders_commonKt.launch$default(viewModelScope, dispatcher, null, new C2FeedArchViewModel$observeEvent$1(c23459091a, block, null), 2, null);
    }
}
