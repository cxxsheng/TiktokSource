package com.ss.android.ugc.aweme.im.sdk.components.common;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

/* loaded from: classes5.dex */
public final class RootComponentManager extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(248));
    public final Lazy b = LazyKt__LazyJVMKt.lazy((RootComponentManager$fragComponents$2) new Function0<ConcurrentHashMap<Class<?>, MutableLiveData<Object>>>() { // from class: com.ss.android.ugc.aweme.im.sdk.components.common.RootComponentManager$fragComponents$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ConcurrentHashMap<Class<?>, MutableLiveData<Object>> invoke() {
            return new ConcurrentHashMap<>();
        }
    });
}
