package com.ss.android.ugc.aweme.listen.v2.viewmodel;

import X.AbstractC20195513tO;
import X.C1351150l9i;
import X.C1748690vUu;
import X.C20140813kZ;
import X.C509840JsJ;
import X.RunnableC1351220l9p;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.listen.player.AudioPlayMode;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.RefreshParam;
import com.ss.android.ugc.aweme.listen.v2.player.PlayingItemInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ListenAwemeFragmentVM extends ViewModel implements Observer<List<C20140813kZ>> {
    public final EntranceParam a;
    public final RefreshParam b;
    public final AbstractC20195513tO c;
    public final FeedParam d;
    public final String e;
    public final MutableLiveData<PlayingItemInfo> f;
    public final NextLiveData<Boolean> g;
    public final Lazy h;
    public final Lazy i;
    public MutableLiveData<Boolean> j;
    public final float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final List<Runnable> f10995m;
    public final MutableLiveData<Float> n;
    public final MutableLiveData<Integer> o;
    public final NextLiveData<Boolean> p;
    public final MutableLiveData<Boolean> q;
    public final MutableLiveData<AudioPlayMode> r;
    public final MutableLiveData<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f10996t;
    public final MutableLiveData<String> u;
    public final int v;
    public long w;
    public int x;
    public final TransmitHandler y;
    public final RunnableC1351220l9p z;

    public final C20140813kZ Yk1() {
        PlayingItemInfo value = this.f.getValue();
        if (value != null) {
            return value.LIZ;
        }
        return null;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        QmiHandler.removeCallbacks2(this.y, this.z);
        ((RecyclerView.RecycledViewPool) this.h.getValue()).clear();
        ((RecyclerView.RecycledViewPool) this.i.getValue()).clear();
    }

    public final void Zk1(Fragment fragment) {
        long jElapsedRealtime;
        int i;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        RefreshParam refreshParam = this.b;
        if (refreshParam != null) {
            jElapsedRealtime = refreshParam.f;
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.w = jElapsedRealtime;
        RefreshParam refreshParam2 = this.b;
        if (refreshParam2 != null) {
            i = refreshParam2.g;
        } else {
            i = 0;
        }
        this.x = i;
        this.c.v.observe(fragment, this);
        if (C1351150l9i.LIZ(this.a)) {
            this.r.observeForever(new C509840JsJ(new ALambdaS912S0100000_28(this, 187)));
            if (this.a.r && Intrinsics.areEqual(this.s.getValue(), Boolean.FALSE)) {
                this.y.postDelayed(this.z, PageSessionHandleDelay.DEFAULT);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(List<C20140813kZ> list) {
        AudioPlayMode value;
        String aid;
        Aweme aweme;
        String aid2;
        Aweme aweme2;
        List<C20140813kZ> value2 = list;
        Intrinsics.checkNotNullParameter(value2, "value");
        MutableLiveData<AudioPlayMode> mutableLiveData = this.r;
        AudioPlayMode value3 = null;
        if (mutableLiveData != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        int i = -1;
        if (value == AudioPlayMode.PLAY_IN_REVERSE) {
            CollectionsKt___CollectionsKt.reversed(value2);
            Iterator it = ((ArrayList) this.c.nl1()).iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String aid3 = ((C20140813kZ) it.next()).getAweme().getAid();
                C20140813kZ c20140813kZYk1 = Yk1();
                if (c20140813kZYk1 != null && (aweme2 = c20140813kZYk1.getAweme()) != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(aid3, aid2)) {
                    i = i2;
                    break;
                }
                i2++;
            }
        } else {
            Iterator it2 = ((ArrayList) this.c.nl1()).iterator();
            int i3 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                String aid4 = ((C20140813kZ) it2.next()).getAweme().getAid();
                C20140813kZ c20140813kZYk12 = Yk1();
                if (c20140813kZYk12 != null && (aweme = c20140813kZYk12.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid4, aid)) {
                    i = i3;
                    break;
                }
                i3++;
            }
            i++;
        }
        if (C1748690vUu.LIZIZ(value2)) {
            if (i >= 0 && i <= ((ArrayList) this.c.nl1()).size()) {
                this.c.ul1(i, value2);
            } else {
                MutableLiveData<AudioPlayMode> mutableLiveData2 = this.r;
                if (mutableLiveData2 != null) {
                    value3 = mutableLiveData2.getValue();
                }
                if (value3 == AudioPlayMode.PLAY_IN_REVERSE) {
                    this.c.ul1(0, value2);
                } else {
                    AbstractC20195513tO abstractC20195513tO = this.c;
                    abstractC20195513tO.ul1(((ArrayList) abstractC20195513tO.nl1()).size(), value2);
                }
            }
        }
        this.c.v.removeObserver(this);
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.0l9p] */
    public ListenAwemeFragmentVM(EntranceParam entranceParam, RefreshParam refreshParam, AbstractC20195513tO dataFlow, FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(entranceParam, "entranceParam");
        Intrinsics.checkNotNullParameter(dataFlow, "dataFlow");
        this.a = entranceParam;
        this.b = refreshParam;
        this.c = dataFlow;
        this.d = feedParam;
        this.e = "listen_video";
        this.f = new MutableLiveData<>();
        this.g = new NextLiveData<>();
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(373));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(372));
        this.k = 1.0f;
        this.f10995m = new ArrayList();
        this.n = new MutableLiveData<>(Float.valueOf(0.0f));
        this.o = new MutableLiveData<>();
        this.p = new NextLiveData<>();
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>(AudioPlayMode.PLAY_IN_ORDER);
        Boolean bool = Boolean.FALSE;
        this.s = new MutableLiveData<>(bool);
        this.f10996t = new MutableLiveData<>(bool);
        this.u = new MutableLiveData<>();
        this.v = entranceParam.n;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ListenAwemeFragmentVM_<init>_handler");
        this.y = transmitHandler;
        this.z = new Runnable() { // from class: X.0l9p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.s.setValue(Boolean.TRUE);
            }
        };
    }
}
