package com.ss.android.ugc.aweme.mix.playback;

import X.C0M2I;
import X.C1298410jme;
import X.C1301530jrg;
import X.C2008507n6;
import X.InterfaceC1313810kBU;
import Y.AConsumerS115S0100000_28;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.api.MixDetailApi;
import com.ss.android.ugc.aweme.mix.model.MixList;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S0101000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class MixPlaybackViewModel extends ViewModel implements InterfaceC1313810kBU, ByteXGenericLifecycleObserver {
    public static final int j = C0M2I.LIZ.LIZIZ();
    public final String a;
    public final MutableLiveData<C1301530jrg> b;
    public final MutableLiveData<Integer> c;
    public final MixDetailApi d;
    public ArrayList<C1298410jme> e;
    public boolean f;
    public Disposable g;
    public boolean h;
    public boolean i;

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.i = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.i = false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        this.i = false;
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return this.f;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        EventBusWrapper.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        Zk1(0, j);
        EventBusWrapper.register(this);
    }

    @Override // X.InterfaceC1313810kBU
    public final void LLZL(int i) {
        if (2 == i) {
            Zk1(0, j);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2008507n6 event) {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.i && (i = event.LIZ) > 0) {
            Zk1(1, i);
        }
    }

    public MixPlaybackViewModel(String str) {
        this.a = str;
        MutableLiveData<C1301530jrg> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = new MutableLiveData<>();
        MixDetailApi.LIZ.getClass();
        this.d = MixDetailApi.Companion.LIZ();
        this.f = true;
        mutableLiveData.setValue(new C1301530jrg(new ArrayList()));
    }

    public final void Yk1(List<Aweme> list) {
        ArrayList<Aweme> arrayList;
        C1301530jrg value = this.b.getValue();
        if (value != null && (arrayList = value.LIZIZ) != null) {
            HashSet hashSet = new HashSet();
            Iterator<Aweme> it = arrayList.iterator();
            while (it.hasNext()) {
                String aid = it.next().getAid();
                if (aid == null) {
                    aid = "";
                }
                hashSet.add(aid);
            }
            int i = 0;
            while (i < list.size()) {
                if (CollectionsKt___CollectionsKt.contains(hashSet, list.get(i).getAid())) {
                    list.remove(i);
                } else {
                    i++;
                }
            }
        }
    }

    public final void Zk1(final int i, int i2) {
        int size;
        ArrayList<Aweme> arrayList;
        if (this.a != null && !this.h) {
            if (!this.f && i != 2) {
                return;
            }
            this.h = true;
            C1301530jrg value = this.b.getValue();
            if (value != null && (arrayList = value.LIZIZ) != null) {
                size = arrayList.size();
            } else {
                size = 0;
            }
            final long j2 = size;
            ArrayList<C1298410jme> arrayList2 = this.e;
            if (arrayList2 != null) {
                Iterator<C1298410jme> it = arrayList2.iterator();
                while (it.hasNext()) {
                    C1298410jme next = it.next();
                    if (i != 0) {
                        if (i == 2) {
                            next.getClass();
                        }
                    } else {
                        next.getClass();
                    }
                }
            }
            this.g = this.d.getMixListAweme(this.a, j2, i2, 2, false, "app").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new Function1<MixList, Unit>() { // from class: com.ss.android.ugc.aweme.mix.playback.MixPlaybackViewModel$getPlayBackList$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MixList mixList) {
                    boolean z;
                    ArrayList<Aweme> arrayList3;
                    C1301530jrg value2;
                    MixList mixList2 = mixList;
                    ArrayList<C1298410jme> arrayList4 = this.this$0.e;
                    if (arrayList4 != null) {
                        int i3 = i;
                        Iterator<C1298410jme> it2 = arrayList4.iterator();
                        while (it2.hasNext()) {
                            C1298410jme next2 = it2.next();
                            if (i3 != 0) {
                                if (i3 == 2) {
                                    next2.LIZLLL();
                                }
                            } else {
                                next2.LIZIZ();
                            }
                        }
                    }
                    MixPlaybackViewModel mixPlaybackViewModel = this.this$0;
                    if (mixList2.hasMore == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mixPlaybackViewModel.f = z;
                    mixPlaybackViewModel.h = false;
                    List<Aweme> list = mixList2.awemeList;
                    if (list != null && !list.isEmpty()) {
                        this.this$0.c.setValue(3);
                        C1301530jrg value3 = this.this$0.b.getValue();
                        if (value3 != null) {
                            value3.LIZJ = (int) j2;
                        }
                        C1301530jrg value4 = this.this$0.b.getValue();
                        if (value4 != null && (arrayList3 = value4.LIZIZ) != null) {
                            int i4 = i;
                            MixPlaybackViewModel mixPlaybackViewModel2 = this.this$0;
                            if (i4 != 0) {
                                if (i4 != 1) {
                                    if (i4 == 2 && (value2 = mixPlaybackViewModel2.b.getValue()) != null) {
                                        List<Aweme> list2 = mixList2.awemeList;
                                        Intrinsics.checkNotNull(list2);
                                        value2.LIZLLL = new ArrayList<>(list2);
                                    }
                                } else {
                                    List<Aweme> list3 = mixList2.awemeList;
                                    Intrinsics.checkNotNull(list3);
                                    mixPlaybackViewModel2.Yk1(list3);
                                    List<Aweme> list4 = mixList2.awemeList;
                                    Intrinsics.checkNotNull(list4);
                                    arrayList3.addAll(0, list4);
                                }
                            } else {
                                List<Aweme> list5 = mixList2.awemeList;
                                Intrinsics.checkNotNull(list5);
                                mixPlaybackViewModel2.Yk1(list5);
                                List<Aweme> list6 = mixList2.awemeList;
                                Intrinsics.checkNotNull(list6);
                                arrayList3.addAll(list6);
                            }
                        }
                        C1301530jrg value5 = this.this$0.b.getValue();
                        if (value5 != null) {
                            List<Aweme> list7 = mixList2.awemeList;
                            Intrinsics.checkNotNull(list7);
                            value5.LIZ = list7.size();
                        }
                        MutableLiveData<C1301530jrg> mutableLiveData = this.this$0.b;
                        mutableLiveData.setValue(mutableLiveData.getValue());
                    } else if (this.this$0.c.getValue() == null) {
                        this.this$0.c.setValue(2);
                    }
                    return Unit.INSTANCE;
                }
            }, 64), new AConsumerS115S0100000_28((Function1) new ALambdaS129S0101000_28(this, i, 7), 64));
        }
    }
}
