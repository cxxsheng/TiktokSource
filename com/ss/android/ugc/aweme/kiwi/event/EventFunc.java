package com.ss.android.ugc.aweme.kiwi.event;

import X.C23459091a;
import X.C23460091b;
import X.InterfaceC23453090u;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelKt;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes45.dex */
public final class EventFunc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(QStateViewModel stateViewModel, InterfaceC23453090u event, boolean z) {
        MutableSharedFlow<Object> mutableSharedFlow;
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(stateViewModel, "stateViewModel");
        Intrinsics.checkNotNullParameter(event, "event");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) stateViewModel.a.getValue();
        String qualifiedName = Reflection.getOrCreateKotlinClass(event.getClass()).getQualifiedName();
        Object objLIZ = concurrentHashMap.get(qualifiedName);
        if (objLIZ == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(qualifiedName, (objLIZ = C23460091b.LIZ()))) != null) {
            objLIZ = objPutIfAbsent;
        }
        C23459091a c23459091a = (C23459091a) objLIZ;
        if (z) {
            mutableSharedFlow = c23459091a.LIZIZ;
        } else {
            mutableSharedFlow = c23459091a.LIZ;
        }
        mutableSharedFlow.tryEmit(event);
    }

    public static void LIZ(CoroutineScope coroutineScope, C23459091a c23459091a, CoroutineContext coroutineContext, Function1 function1) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, coroutineContext, null, new EventFunc$collect$1(c23459091a, function1, null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, coroutineContext, null, new EventFunc$collect$2(c23459091a, function1, null), 2, null);
    }

    public static void LIZIZ(QStateViewModel stateViewModel, boolean z, LifecycleOwner lifecycleOwner, CoroutineContext coroutineContext, KClass eventKClass, Function1 block, int i) {
        Object objPutIfAbsent;
        CoroutineContext dispatcher = coroutineContext;
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            lifecycleOwner2 = null;
        }
        if ((i & 8) != 0) {
            dispatcher = EmptyCoroutineContext.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stateViewModel, "stateViewModel");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(eventKClass, "eventKClass");
        Intrinsics.checkNotNullParameter(block, "block");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) stateViewModel.a.getValue();
        String qualifiedName = eventKClass.getQualifiedName();
        Object objLIZ = concurrentHashMap.get(qualifiedName);
        if (objLIZ == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(qualifiedName, (objLIZ = C23460091b.LIZ()))) != null) {
            objLIZ = objPutIfAbsent;
        }
        C23459091a c23459091a = (C23459091a) objLIZ;
        if (z) {
            Intrinsics.checkNotNull(lifecycleOwner2);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2), null, null, new EventFunc$observeEvent$1(lifecycleOwner2, c23459091a, dispatcher, block, null), 3, null);
        } else {
            CoroutineScope viewModelScope = QViewModelKt.getViewModelScope(stateViewModel);
            Intrinsics.checkNotNull(c23459091a);
            LIZ(viewModelScope, c23459091a, dispatcher, block);
        }
    }
}
