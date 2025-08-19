package com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.viewmodel;

import X.C0G9G;
import X.C0G9H;
import X.C109X;
import X.C407860FsD;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.data.api.PadChildrenApiV2;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.bean.card.DataTypeMapToCardData;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes2.dex */
public final class PadChildrenV2ViewModel extends AndroidViewModel {
    public static final /* synthetic */ int g = 0;
    public final PadChildrenApiV2 a;
    public final MutableLiveData<C0G9H> b;
    public final MutableLiveData<C0G9G> c;
    public final MutableLiveData<C407860FsD> d;
    public final MutableLiveData<C407860FsD> e;
    public final AtomicReferenceArray<Boolean> f;

    public final void Zk1() {
        Yk1(1, new PadChildrenV2ViewModel$getChildInfo$1(this, null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadChildrenV2ViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Lazy lazy = DataTypeMapToCardData.LIZ;
        this.a = (PadChildrenApiV2) DataTypeMapToCardData.LIZ(PadChildrenApiV2.class);
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        AtomicReferenceArray<Boolean> atomicReferenceArray = new AtomicReferenceArray<>(3);
        Boolean bool = Boolean.FALSE;
        atomicReferenceArray.set(0, bool);
        atomicReferenceArray.set(1, bool);
        atomicReferenceArray.set(2, bool);
        this.f = atomicReferenceArray;
    }

    public final void al1(Integer num, Integer num2) {
        Yk1(0, new PadChildrenV2ViewModel$getSkyContent$1(this, num, num2, null));
    }

    public final void cl1(Integer num, String str) {
        Yk1(2, new PadChildrenV2ViewModel$setChildInfo$1(this, str, num, null));
    }

    public final void Yk1(int i, Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        if (this.f.get(i).booleanValue()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PadChildrenV2ViewModel$catchLaunch$1(this, i, function1, null), 2, null);
    }

    public final void bl1(String str, Integer num, String str2, boolean z, Function0<Unit> function0) {
        if (num != null && num.intValue() == 0) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (z) {
            this.e.postValue(new C407860FsD(num, str2, null, null, str));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get data failed: ");
        sb.append(num);
        sb.append('-');
        sb.append(str2);
        C109X.LIZIZ("PadChildrenV2ViewModel", StringBuilderCache.release(sb));
    }
}
