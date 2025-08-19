package com.ss.android.ugc.aweme.favorites.model;

import X.AbstractC1023460cdB;
import X.C1008460cEz;
import X.C1030960cpH;
import X.C1341480ku7;
import X.C1694080u4p;
import X.C19458110xk;
import X.InterfaceC410620Fwf;
import Y.ACallableS19S0100100_38;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ug.Log;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.favorites.viewmodel.LvFeedCollectVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class MediumCollectModelV2 extends AbstractC1023460cdB<C1030960cpH, C19458110xk> implements ByteXGenericLifecycleObserver {
    public final Fragment a;
    public final Lazy b;
    public boolean c;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // X.AbstractC1023460cdB
    public final List<C1030960cpH> getItems() {
        return LJIILIIL().a;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return LJIILIIL().d;
    }

    public final LvFeedCollectVM LJIILIIL() {
        return (LvFeedCollectVM) this.b.getValue();
    }

    @Override // X.C0G80
    public final void onUnbind() {
        super.onUnbind();
        this.a.getLifecycle().removeObserver(this);
        EventBusWrapper.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        String albumId;
        boolean z;
        boolean z2 = LJIILIIL().e;
        Iterator<C1030960cpH> it = LJIILIIL().a.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            C1030960cpH next = it.next();
            C1694080u4p c1694080u4p = C1694080u4p.LIZIZ;
            CompassInfo compassInfoLIZ = next.LIZ();
            if (compassInfoLIZ != null) {
                albumId = compassInfoLIZ.getAlbumId();
            } else {
                albumId = null;
            }
            boolean zLIZJ = c1694080u4p.LIZJ(albumId);
            CompassInfo compassInfoLIZ2 = next.LIZ();
            if (compassInfoLIZ2 != null && compassInfoLIZ2.getLabelV2() == 6) {
                z = true;
            } else {
                z = false;
            }
            if (zLIZJ && !z) {
                z3 = true;
            }
        }
        if (!z3 && !this.c) {
            if (z2) {
                this.mListQueryType = 4;
                List<InterfaceC410620Fwf> list = this.mNotifyListeners;
                if (list != null) {
                    Iterator<InterfaceC410620Fwf> it2 = list.iterator();
                    while (it2.hasNext()) {
                        it2.next().onSuccess();
                    }
                }
            }
        } else {
            refreshList(new Object[0]);
        }
        this.c = false;
        LJIILIIL().e = false;
        Log.i("MediumCollectModelV2", "onResume - needRefresh:" + z3 + ", loadMoreByFeed:" + z2);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIJJI(LJIILIIL().c);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserCollectEvent(C1341480ku7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.c = true;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIJJI(0L);
    }

    public final void LJIIJJI(long j) {
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS19S0100100_38(this, j, 1), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, X.10xk, java.lang.Object] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        Iterator<C1030960cpH> it;
        boolean zBooleanValue;
        ?? EmptyList;
        long jLongValue;
        ArrayList<C1030960cpH> arrayListLJ;
        ?? r7 = (C19458110xk) obj;
        if (r7 != 0) {
            ArrayList<C1030960cpH> arrayListLJ2 = r7.LJ();
            if (arrayListLJ2 != null) {
                it = arrayListLJ2.iterator();
            } else {
                it = null;
            }
            while (true) {
                zBooleanValue = false;
                if (it == null || !it.hasNext()) {
                    break;
                } else if (it.next().LIZJ() == 2) {
                    it.remove();
                }
            }
            boolean zIsEmpty = CollectionUtils.isEmpty(r7.LJ());
            this.mIsNewDataEmpty = zIsEmpty;
            if (!zIsEmpty) {
                int i = this.mListQueryType;
                if (i != 1) {
                    if (i == 4) {
                        if (this.mData == null) {
                            this.mData = r7;
                            ArrayList<C1030960cpH> arrayListLJ3 = r7.LJ();
                            if (arrayListLJ3 != null) {
                                Iterator<C1030960cpH> it2 = arrayListLJ3.iterator();
                                while (it2.hasNext()) {
                                    CompassInfo compassInfoLIZ = it2.next().LIZ();
                                    if (compassInfoLIZ != null) {
                                        compassInfoLIZ.setLogPb(r7.LIZLLL());
                                    }
                                }
                            }
                        } else {
                            ArrayList<C1030960cpH> arrayListLJ4 = r7.LJ();
                            if (arrayListLJ4 != null && (arrayListLJ = ((C19458110xk) this.mData).LJ()) != null) {
                                arrayListLJ.addAll(arrayListLJ4);
                            }
                            C19458110xk c19458110xk = (C19458110xk) this.mData;
                            Boolean boolLIZJ = r7.LIZJ();
                            if (boolLIZJ == null) {
                                boolLIZJ = Boolean.FALSE;
                            }
                            c19458110xk.LJI(boolLIZJ);
                            ((C19458110xk) this.mData).LJFF(r7.LIZIZ());
                        }
                    }
                } else {
                    EventBusWrapper.post(r7);
                    this.mData = r7;
                    ArrayList<C1030960cpH> arrayListLJ5 = r7.LJ();
                    if (arrayListLJ5 != null) {
                        Iterator<C1030960cpH> it3 = arrayListLJ5.iterator();
                        while (it3.hasNext()) {
                            CompassInfo compassInfoLIZ2 = it3.next().LIZ();
                            if (compassInfoLIZ2 != null) {
                                compassInfoLIZ2.setLogPb(r7.LIZLLL());
                            }
                        }
                    }
                    LvFeedCollectVM lvFeedCollectVMLJIILIIL = LJIILIIL();
                    lvFeedCollectVMLJIILIIL.a.clear();
                    lvFeedCollectVMLJIILIIL.b.clear();
                }
            } else if (this.mListQueryType == 1) {
                this.mData = r7;
                ArrayList<C1030960cpH> arrayListLJ6 = r7.LJ();
                if (arrayListLJ6 != null) {
                    Iterator<C1030960cpH> it4 = arrayListLJ6.iterator();
                    while (it4.hasNext()) {
                        CompassInfo compassInfoLIZ3 = it4.next().LIZ();
                        if (compassInfoLIZ3 != null) {
                            compassInfoLIZ3.setLogPb(r7.LIZLLL());
                        }
                    }
                }
                LvFeedCollectVM lvFeedCollectVMLJIILIIL2 = LJIILIIL();
                lvFeedCollectVMLJIILIIL2.a.clear();
                lvFeedCollectVMLJIILIIL2.b.clear();
            }
            LvFeedCollectVM lvFeedCollectVMLJIILIIL3 = LJIILIIL();
            Collection collectionLJ = ((C19458110xk) this.mData).LJ();
            if (collectionLJ == null) {
                collectionLJ = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList<C1030960cpH> arrayList = new ArrayList<>((Collection<? extends C1030960cpH>) collectionLJ);
            lvFeedCollectVMLJIILIIL3.getClass();
            lvFeedCollectVMLJIILIIL3.a = arrayList;
            ArrayList arrayList2 = LJIILIIL().b;
            List<Aweme> listLIZ = r7.LIZ();
            if (listLIZ != null) {
                EmptyList = new ArrayList();
                for (Object obj2 : listLIZ) {
                    if (((Aweme) obj2).isCopyRightLongVideo()) {
                        EmptyList.add(obj2);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList2.addAll(EmptyList);
            LvFeedCollectVM lvFeedCollectVMLJIILIIL4 = LJIILIIL();
            Long lLIZIZ = ((C19458110xk) this.mData).LIZIZ();
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 0;
            }
            lvFeedCollectVMLJIILIIL4.c = jLongValue;
            LvFeedCollectVM lvFeedCollectVMLJIILIIL5 = LJIILIIL();
            Boolean boolLIZJ2 = ((C19458110xk) this.mData).LIZJ();
            if (boolLIZJ2 != null) {
                zBooleanValue = boolLIZJ2.booleanValue();
            }
            lvFeedCollectVMLJIILIIL5.d = zBooleanValue;
        }
    }

    public MediumCollectModelV2(Fragment fragment, String str, String str2) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 210));
        setUid(str);
        setSecUid(str2);
        fragment.getLifecycle().addObserver(this);
        EventBusWrapper.register(this);
    }
}
