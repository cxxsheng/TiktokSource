package com.ss.android.ugc.aweme.interaction.clonex.compose;

import X.C1ARU;
import X.C1ARW;
import X.C2183631ARi;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LightInteractComponent extends AndroidViewModel {
    public static final /* synthetic */ int e = 0;
    public final Map<String, List<C1ARU>> a;
    public final MutableLiveData<C2183631ARi> b;
    public final List<C1ARW> c;
    public final Lazy d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightInteractComponent(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = new LinkedHashMap();
        this.b = new MutableLiveData<>();
        this.c = CollectionsKt__CollectionsJVMKt.listOf(new C1ARW(0));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(365));
    }
}
