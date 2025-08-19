package com.ss.android.ugc.aweme.shortvideo.cut;

import X.C2181871AKo;
import androidx.core.util.Pair;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes42.dex */
public final class CutMultiVideoViewModel extends ViewModel implements ByteXGenericLifecycleObserver {
    public final MutableLiveData<Pair<Integer, Integer>> a = new MutableLiveData<>();
    public final HashMap<String, Integer> b = new HashMap<>();
    public final MutableLiveData<Long> c = new MutableLiveData<>();
    public final MutableLiveData<Long> d = new MutableLiveData<>();
    public final MutableLiveData<Float> e = new MutableLiveData<>();
    public final MutableLiveData<Void> f = new MutableLiveData<>();
    public final MutableLiveData<VideoSegment> g = new MutableLiveData<>();
    public final MutableLiveData<Pair<Integer, Integer>> h = new MutableLiveData<>();
    public final MutableLiveData<Void> i = new MutableLiveData<>();
    public final MutableLiveData<Void> j = new MutableLiveData<>();
    public final MutableLiveData<C2181871AKo> k = new MutableLiveData<>();
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f12377m;
    public long n;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void Yk1(float f, long j, List list) {
        int iIntValue;
        this.d.setValue(Long.valueOf(j));
        if (this.a.getValue() != null) {
            iIntValue = this.a.getValue().second.intValue();
        } else {
            iIntValue = 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (!((VideoSegment) list.get(i)).j) {
                arrayList.add(list.get(i));
            }
        }
        long jLJ = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            jLJ = (long) (jLJ + ((r0.LJ() - r0.LJIIIIZZ()) / (((VideoSegment) arrayList.get(i2)).LJII() * f)));
            if (jLJ > j) {
                this.a.setValue(Pair.create(Integer.valueOf(iIntValue), Integer.valueOf(i2)));
                return;
            }
        }
    }
}
