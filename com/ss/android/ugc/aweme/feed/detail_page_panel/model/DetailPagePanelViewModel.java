package com.ss.android.ugc.aweme.feed.detail_page_panel.model;

import X.C877703Oi;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes20.dex */
public final class DetailPagePanelViewModel extends ViewModel {
    public static final /* synthetic */ int E = 0;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final QArchLiveData<Pair<String, Boolean>> a = new QArchLiveData<>();
    public final QArchLiveData<DetailPagePanelLifecycle> b = new QArchLiveData<>();
    public final QArchLiveData<String> c = new QArchLiveData<>();
    public final QArchLiveData<Integer> d = new QArchLiveData<>();
    public final QArchLiveData<Boolean> e;
    public final QArchLiveData<Boolean> f;
    public final QArchLiveData<Pair<String, Boolean>> g;
    public final QArchLiveData<Integer> h;
    public final QArchLiveData<Pair<Float, Float>> i;
    public final QArchLiveData<Boolean> j;
    public final QArchLiveData<Boolean> k;
    public final QArchLiveData<Pair<Float, Float>> l;

    /* renamed from: m, reason: collision with root package name */
    public final QArchLiveData<Boolean> f9847m;
    public final QArchLiveData<Boolean> n;
    public final QArchLiveData<Boolean> o;
    public final QArchLiveData<Pair<Boolean, View>> p;
    public final QArchLiveData<Pair<Boolean, View>> q;
    public final QArchLiveData<Integer> r;
    public final QArchLiveData<Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final QArchLiveData<Boolean> f9848t;
    public final QArchLiveData<DetailPagePausePanelLayout.DetailPagePausePanelState> u;
    public final QArchLiveData<DetailPagePausePanelLayout.DetailPagePausePanelState> v;
    public final QArchLiveData<Boolean> w;
    public final QArchLiveData<Boolean> x;
    public final QArchLiveData<Boolean> y;
    public final QArchLiveData<C877703Oi> z;

    public final QArchLiveData<Boolean> Yk1() {
        return (QArchLiveData) this.B.getValue();
    }

    public DetailPagePanelViewModel() {
        new QArchLiveData();
        this.e = new QArchLiveData<>();
        this.f = new QArchLiveData<>();
        this.g = new QArchLiveData<>();
        new QArchLiveData(-1);
        this.h = new QArchLiveData<>();
        this.i = new QArchLiveData<>();
        this.j = new QArchLiveData<>();
        this.k = new QArchLiveData<>();
        this.l = new QArchLiveData<>();
        this.f9847m = new QArchLiveData<>();
        this.n = new QArchLiveData<>();
        this.o = new QArchLiveData<>();
        this.p = new QArchLiveData<>();
        this.q = new QArchLiveData<>();
        new QArchLiveData();
        this.r = new QArchLiveData<>();
        this.s = new QArchLiveData<>();
        this.f9848t = new QArchLiveData<>();
        this.u = new QArchLiveData<>();
        this.v = new QArchLiveData<>();
        this.w = new QArchLiveData<>();
        this.x = new QArchLiveData<>();
        this.y = new QArchLiveData<>();
        this.z = new QArchLiveData<>();
        new QArchLiveData();
        this.A = FeedDescExternalKt.LIZLLL(AFLambdaS300S0000000_4.get$arr$(351));
        this.B = FeedDescExternalKt.LIZLLL(AFLambdaS300S0000000_4.get$arr$(352));
        this.C = FeedDescExternalKt.LIZLLL(AFLambdaS300S0000000_4.get$arr$(349));
        this.D = FeedDescExternalKt.LIZLLL(AFLambdaS300S0000000_4.get$arr$(350));
    }
}
