package com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery;

import X.C03IN;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GalleryViewModel extends ViewModel {
    public final MutableLiveData a = new MutableLiveData(Boolean.FALSE);
    public final MutableLiveData b = new MutableLiveData(0);
    public final MutableLiveData c = new MutableLiveData(0);
    public final MutableLiveData d = new MutableLiveData(-1);
    public final MutableLiveData e = new MutableLiveData(-1);
    public final MutableLiveData f = new MutableLiveData(0);
    public final MutableLiveData g;
    public final MutableLiveData h;
    public final MediatorLiveData i;
    public Boolean j;
    public boolean k;

    public GalleryViewModel() {
        MutableLiveData mutableLiveData = new MutableLiveData(MapsKt__MapsKt.emptyMap());
        this.g = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData(MapsKt__MapsKt.emptyMap());
        this.h = mutableLiveData2;
        AFLambdaS420S0000000_7 combine = AFLambdaS420S0000000_7.get$arr$(7);
        Intrinsics.checkNotNullParameter(combine, "combine");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(mutableLiveData, new C03IN(new ALambdaS227S0300000_4(mediatorLiveData, (MediatorLiveData<Object>) combine, (Function2<Object, Object, Object>) mutableLiveData2, (LiveData<Object>) 4)));
        mediatorLiveData.addSource(mutableLiveData2, new C03IN(new ALambdaS227S0300000_4(mediatorLiveData, (MediatorLiveData<Object>) combine, (Function2<Object, Object, Object>) mutableLiveData, (LiveData<Object>) 5)));
        this.i = mediatorLiveData;
        this.k = true;
    }

    public static void Yk1(MutableLiveData mutableLiveData, Object obj) {
        if ((mutableLiveData instanceof MutableLiveData) && mutableLiveData != null) {
            mutableLiveData.setValue(obj);
        }
    }

    public final void Zk1(ShowDependsOn depend, State state) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        Intrinsics.checkNotNullParameter(state, "state");
        Map mapEmptyMap = (Map) this.h.getValue();
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Yk1(this.h, MapsKt__MapsKt.plus(mapEmptyMap, TuplesKt.to(depend, state)));
    }
}
