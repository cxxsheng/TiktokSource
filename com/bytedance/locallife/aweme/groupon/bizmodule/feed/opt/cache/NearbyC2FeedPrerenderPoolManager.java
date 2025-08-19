package com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache;

import X.C967660bBB;
import X.C967680bBD;
import X.C986110bew;
import X.C986250bfA;
import X.C986270bfC;
import X.C986290bfE;
import X.C986320bfH;
import X.C986360bfL;
import X.C986370bfM;
import X.InterfaceC986310bfG;
import android.util.LruCache;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPreRenderExp;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2FeedPrerenderPoolManager implements InterfaceC986310bfG<C2Model> {
    public final RecyclerView.RecycledViewPool LIZ;
    public final Map<C986290bfE, C986270bfC> LIZIZ = new LinkedHashMap();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State INIT;
        public static final State RENDERED;
        public static final State RENDERING;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("INIT", 0);
            INIT = state;
            State state2 = new State("RENDERING", 1);
            RENDERING = state2;
            State state3 = new State("RENDERED", 2);
            RENDERED = state3;
            State[] stateArr = {state, state2, state3};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public final void LIZIZ() {
        synchronized (this) {
            C986110bew.LIZ(AFLambdaS321S0000000_23.get$arr$(76));
            Iterator it = ((LinkedHashMap) this.LIZIZ).values().iterator();
            while (it.hasNext()) {
                ((C986270bfC) it.next()).evictAll();
            }
        }
    }

    public final List<RecyclerView.ViewHolder> LIZLLL() {
        Object obj;
        Collection<C986250bfA> collectionValues;
        RecyclerView.ViewHolder viewHolder;
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((LinkedHashMap) this.LIZIZ).values().iterator();
            while (it.hasNext()) {
                Map<C986360bfL<C2Model>, C986250bfA> mapSnapshot = ((C986270bfC) it.next()).snapshot();
                if (mapSnapshot != null && (collectionValues = mapSnapshot.values()) != null) {
                    Iterator<T> it2 = collectionValues.iterator();
                    while (it2.hasNext()) {
                        C986370bfM c986370bfM = ((C986250bfA) it2.next()).LIZJ;
                        if (c986370bfM != null && (viewHolder = c986370bfM.LIZ) != null) {
                            arrayList.add(viewHolder);
                        }
                    }
                }
            }
            Result.m1866constructorimpl(arrayList);
            obj = arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.op.ca.nea117", "gpre16ca", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        return (List) obj2;
    }

    public final List<Integer> LIZJ(C986290bfE templateKey) {
        Map<C986360bfL<C2Model>, C986250bfA> mapSnapshot;
        boolean z;
        Intrinsics.checkNotNullParameter(templateKey, "templateKey");
        synchronized (this) {
            C986270bfC c986270bfC = (C986270bfC) ((LinkedHashMap) this.LIZIZ).get(templateKey);
            if (c986270bfC != null && (mapSnapshot = c986270bfC.snapshot()) != null) {
                Collection<C986250bfA> collectionValues = mapSnapshot.values();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionValues) {
                    C986250bfA c986250bfA = (C986250bfA) obj;
                    if (c986250bfA.LIZ() && c986250bfA.LIZ != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Integer.valueOf(((C986250bfA) it.next()).LIZ));
                }
                return CollectionsKt___CollectionsKt.sorted(arrayList2);
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NearbyC2FeedPrerenderPoolManager(RecyclerView.RecycledViewPool recycledViewPool) {
        List<C967680bBD> listLJIIJ;
        Object next;
        this.LIZ = recycledViewPool;
        List<C986290bfE> list = NearbyC2FeedPreRenderExp.LJIIIIZZ;
        if (list != null) {
            for (C986290bfE templateKey : list) {
                Map<C986290bfE, C986270bfC> map = this.LIZIZ;
                final RecyclerView.RecycledViewPool recycledViewPool2 = this.LIZ;
                Lazy lazy = NearbyC2FeedPreRenderExp.LIZ;
                Intrinsics.checkNotNullParameter(templateKey, "templateKey");
                Map<C986290bfE, Integer> map2 = NearbyC2FeedPreRenderExp.LIZIZ;
                final int iLIZJ = 0;
                if (map2.containsKey(templateKey)) {
                    Integer num = (Integer) ((LinkedHashMap) map2).get(templateKey);
                    if (num != null) {
                        iLIZJ = num.intValue();
                    }
                } else {
                    C967660bBB c967660bBBLIZ = NearbyC2FeedPreRenderExp.LIZ();
                    if (c967660bBBLIZ != null && (listLJIIJ = c967660bBBLIZ.LJIIJ()) != null) {
                        Iterator<T> it = listLJIIJ.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                C967680bBD c967680bBD = (C967680bBD) next;
                                if (Intrinsics.areEqual(c967680bBD.LIZIZ(), templateKey.LIZ) && Intrinsics.areEqual(c967680bBD.LIZ(), templateKey.LIZIZ)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C967680bBD c967680bBD2 = (C967680bBD) next;
                        if (c967680bBD2 != null) {
                            NearbyC2FeedPreRenderExp.LIZIZ.put(templateKey, Integer.valueOf(c967680bBD2.LIZJ()));
                            iLIZJ = c967680bBD2.LIZJ();
                        }
                    }
                }
                map.put(templateKey, new LruCache<C986360bfL<C2Model>, C986250bfA>(recycledViewPool2, iLIZJ) { // from class: X.0bfC
                    public final RecyclerView.RecycledViewPool LIZ;

                    {
                        super(iLIZJ);
                        this.LIZ = recycledViewPool2;
                    }

                    @Override // android.util.LruCache
                    public final void entryRemoved(boolean z, C986360bfL<C2Model> c986360bfL, C986250bfA c986250bfA, C986250bfA c986250bfA2) {
                        RecyclerView.ViewHolder viewHolder;
                        C986370bfM c986370bfM;
                        C986360bfL<C2Model> c986360bfL2 = c986360bfL;
                        C986250bfA c986250bfA3 = c986250bfA;
                        if (z) {
                            new ALambdaS548S0200000_23(c986250bfA3, (C986250bfA) c986360bfL2, (C986360bfL<C2Model>) 4);
                            RecyclerView.RecycledViewPool recycledViewPool3 = this.LIZ;
                            if (recycledViewPool3 != null) {
                                if (c986250bfA3 != null && (c986370bfM = c986250bfA3.LIZJ) != null) {
                                    viewHolder = c986370bfM.LIZ;
                                } else {
                                    viewHolder = null;
                                }
                                recycledViewPool3.putRecycledView(viewHolder);
                            }
                        }
                    }
                });
            }
        }
    }

    public final C986250bfA LJ(C986290bfE templateKey, C986360bfL<C2Model> dataKey) {
        C986250bfA c986250bfARemove;
        Intrinsics.checkNotNullParameter(templateKey, "templateKey");
        Intrinsics.checkNotNullParameter(dataKey, "dataKey");
        synchronized (this) {
            C986270bfC c986270bfC = (C986270bfC) ((LinkedHashMap) this.LIZIZ).get(templateKey);
            if (c986270bfC != null && (c986250bfARemove = c986270bfC.remove(dataKey)) != null) {
                if (c986250bfARemove.LIZ()) {
                    return c986250bfARemove;
                }
            }
            return null;
        }
    }

    @Override // X.InterfaceC986310bfG
    public final C986320bfH LIZ(C986290bfE templateKey, C986360bfL<C2Model> key, C986250bfA renderCard) {
        Intrinsics.checkNotNullParameter(templateKey, "templateKey");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(renderCard, "renderCard");
        synchronized (this) {
            if (!renderCard.LIZ()) {
                return new C986320bfH(false, null);
            }
            C986270bfC c986270bfC = (C986270bfC) ((LinkedHashMap) this.LIZIZ).get(templateKey);
            if (c986270bfC == null) {
                return new C986320bfH(false, null);
            }
            return new C986320bfH(true, c986270bfC.put(key, renderCard));
        }
    }
}
