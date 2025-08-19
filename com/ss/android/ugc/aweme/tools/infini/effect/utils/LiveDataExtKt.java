package com.ss.android.ugc.aweme.tools.infini.effect.utils;

import Y.AObjectS156S0100000_18;
import Y.AObjectS66S0200000_4;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes45.dex */
public final class LiveDataExtKt {
    public static final <T> void LIZ(LiveData<T> liveData, LifecycleOwner lifecycleOwner, long j, Observer<? super T> observer, Function0<Unit> onTimeOut) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(onTimeOut, "onTimeOut");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AObjectS66S0200000_4 aObjectS66S0200000_4 = new AObjectS66S0200000_4(observer, objectRef, 21);
        objectRef.element = (T) BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new LiveDataExtKt$observeWithTimeout$1(j, onTimeOut, liveData, aObjectS66S0200000_4, null), 3, null);
        liveData.observe(lifecycleOwner, aObjectS66S0200000_4);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlinx.coroutines.Job] */
    public static final void LIZIZ(MutableLiveData mutableLiveData, LifecycleOwner lifecycleOwner, long j, AObjectS156S0100000_18 observer, Function0 onTimeOut) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(onTimeOut, "onTimeOut");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AObjectS66S0200000_4 aObjectS66S0200000_4 = new AObjectS66S0200000_4(observer, objectRef, 22);
        objectRef.element = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new LiveDataExtKt$safeObserveWithTimeout$1(j, onTimeOut, mutableLiveData, aObjectS66S0200000_4, null), 2, null);
        mutableLiveData.observe(lifecycleOwner, aObjectS66S0200000_4);
    }
}
