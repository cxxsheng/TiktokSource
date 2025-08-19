package com.ss.android.ugc.aweme.feed.long_press_panel.model;

import X.C0CX6;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

/* loaded from: classes18.dex */
public final class LongPressPanelViewModel extends QViewModel {
    public final MutableLiveData<String> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final Lazy c = FeedDescExternalKt.LIZLLL(AFLambdaS300S0000000_4.get$arr$(386));
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final Lazy e = FeedDescExternalKt.LIZLLL(AFLambdaS300S0000000_4.get$arr$(385));
    public final Lazy f = FeedDescExternalKt.LIZLLL(AFLambdaS300S0000000_4.get$arr$(387));
    public final Lazy g = FeedDescExternalKt.LIZLLL(AFLambdaS300S0000000_4.get$arr$(388));
    public final Lazy h = FeedDescExternalKt.LIZLLL(AFLambdaS322S0000000_24.get$arr$(408));
    public final MutableLiveData<Boolean> i = new MutableLiveData<>();
    public final MutableLiveData<Boolean> j = new MutableLiveData<>();
    public final LinkedHashSet<IMContact> k = new LinkedHashSet<>();
    public final LinkedHashSet<IMContact> l = new LinkedHashSet<>();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedHashSet<IMContact> f9895m = new LinkedHashSet<>();
    public final LinkedHashSet<IMContact> n = new LinkedHashSet<>();
    public List<? extends IMContact> o = CollectionsKt__CollectionsKt.emptyList();
    public final MutableLiveData<C0CX6> p = new MutableLiveData<>();
    public final MutableLiveData<Boolean> q = new MutableLiveData<>();
    public final QLiveData<int[]> r;
    public final MutableLiveData<Long> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Long> f9896t;
    public final MutableLiveData<Long> u;
    public final MutableLiveData<IMContact> v;

    public LongPressPanelViewModel() {
        new MutableLiveData();
        new MutableLiveData();
        this.r = new QLiveData<>();
        this.s = new MutableLiveData<>();
        this.f9896t = new MutableLiveData<>();
        this.u = new MutableLiveData<>();
        this.v = new MutableLiveData<>();
    }
}
