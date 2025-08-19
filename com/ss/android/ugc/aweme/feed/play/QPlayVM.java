package com.ss.android.ugc.aweme.feed.play;

import X.C1680010ti8;
import X.C1680020ti9;
import X.C1680030tiA;
import X.RunnableC1358590lLi;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.ArrayDeque;
import java.util.Deque;

/* loaded from: classes28.dex */
public class QPlayVM extends QViewModel {
    public final C1680020ti9 A;
    public final C1680020ti9 B;
    public final C1680020ti9 C;
    public final C1680020ti9 D;
    public final C1680020ti9 E;
    public final C1680030tiA a;
    public final C1680020ti9 b;
    public final C1680020ti9 c;
    public final QArchLiveData<FeedFirstFrameParam> d;
    public final C1680020ti9 e;
    public final C1680020ti9 f;
    public final C1680020ti9 g;
    public final C1680020ti9 h;
    public final C1680020ti9 i;
    public final C1680020ti9 j;
    public final QArchLiveData<FeedPlayPrepareParam> k;
    public final C1680020ti9 l;

    /* renamed from: m, reason: collision with root package name */
    public final C1680020ti9 f10002m;
    public QArchLiveData<FeedPausePlayParam> mPausePlay;
    public final C1680020ti9 n;
    public final C1680020ti9 o;
    public final C1680020ti9 p;
    public final C1680020ti9 q;
    public final C1680020ti9 r;
    public final C1680020ti9 s;

    /* renamed from: t, reason: collision with root package name */
    public final C1680020ti9 f10003t;
    public final C1680020ti9 u;
    public final C1680020ti9 v;
    public final C1680020ti9 w;
    public final C1680020ti9 x;
    public final C1680020ti9 y;
    public final QArchLiveData<Boolean> z;

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        if (this.a != null) {
            ViewPagerOnPageSelectedOpt.LIZ.getClass();
            if (((Boolean) ViewPagerOnPageSelectedOpt.LJII.getValue()).booleanValue() && (!((ArrayDeque) r1.LIZIZ).isEmpty())) {
                ALog.e("vp2", "QPlayVM state error, onCleared but is delay recording");
            }
            C1680030tiA c1680030tiA = this.a;
            Deque<RunnableC1358590lLi> deque = c1680030tiA.LIZIZ;
            if (deque != null) {
                ((ArrayDeque) deque).clear();
            }
            C1680010ti8 c1680010ti8 = c1680030tiA.LIZ;
            if (c1680010ti8 != null) {
                c1680010ti8.LIZ.clear();
            }
        }
    }

    public QPlayVM() {
        C1680030tiA c1680030tiA = new C1680030tiA();
        this.a = c1680030tiA;
        this.b = new C1680020ti9(c1680030tiA);
        this.c = new C1680020ti9(c1680030tiA);
        this.d = new QArchLiveData<>();
        this.e = new C1680020ti9(c1680030tiA);
        this.mPausePlay = new C1680020ti9(c1680030tiA);
        this.f = new C1680020ti9(c1680030tiA);
        this.g = new C1680020ti9(c1680030tiA);
        this.h = new C1680020ti9(c1680030tiA);
        this.i = new C1680020ti9(c1680030tiA);
        this.j = new C1680020ti9(c1680030tiA);
        this.k = new QArchLiveData<>();
        this.l = new C1680020ti9(c1680030tiA);
        this.f10002m = new C1680020ti9(c1680030tiA);
        this.n = new C1680020ti9(c1680030tiA);
        this.o = new C1680020ti9(c1680030tiA);
        this.p = new C1680020ti9(c1680030tiA);
        this.q = new C1680020ti9(c1680030tiA);
        this.r = new C1680020ti9(c1680030tiA);
        this.s = new C1680020ti9(c1680030tiA);
        this.f10003t = new C1680020ti9(c1680030tiA);
        this.u = new C1680020ti9(c1680030tiA);
        this.v = new C1680020ti9(c1680030tiA);
        this.w = new C1680020ti9(c1680030tiA);
        this.x = new C1680020ti9(c1680030tiA);
        this.y = new C1680020ti9(c1680030tiA);
        new C1680020ti9(c1680030tiA);
        new C1680020ti9(c1680030tiA);
        new C1680020ti9(c1680030tiA);
        new C1680020ti9(c1680030tiA);
        new C1680020ti9(c1680030tiA);
        new C1680020ti9(c1680030tiA);
        new C1680020ti9(c1680030tiA);
        this.z = new QArchLiveData<>();
        this.A = new C1680020ti9(c1680030tiA);
        this.B = new C1680020ti9(c1680030tiA);
        this.C = new C1680020ti9(c1680030tiA);
        this.D = new C1680020ti9(c1680030tiA);
        this.E = new C1680020ti9(c1680030tiA);
    }
}
