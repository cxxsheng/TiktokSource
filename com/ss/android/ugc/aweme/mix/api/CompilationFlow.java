package com.ss.android.ugc.aweme.mix.api;

import X.C0M2I;
import X.C0M2J;
import X.C1296900jkD;
import X.C1699230uD8;
import X.C1699630uDm;
import X.C554320Lhr;
import Y.AActionS593S0100000_33;
import Y.AConsumerS120S0100000_33;
import Y.AFunctionS465S0100000_33;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.mix.model.MixInfo;
import com.ss.android.ugc.aweme.mix.model.MixList;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS12S0000100_4;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.LongRange;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class CompilationFlow extends BaseCompilationFlow {
    public static int[] I;

    /* renamed from: J, reason: collision with root package name */
    public static final Map<String, TreeSet<Long>> f11291J = new LinkedHashMap();
    public boolean A;
    public boolean B;
    public Observable<MixStruct> C;
    public final int D;
    public int E;
    public int F;
    public final NextLiveData<Throwable> G;
    public final NextLiveData<Throwable> H;
    public long w;
    public final Lazy x;
    public LongRange y;
    public CompositeDisposable z;

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void pl1(List<Aweme> list, boolean z, boolean z2) {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void fl1() {
        Gl1();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void gl1() {
        Gl1();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void hl1() {
        Gl1();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void il1() {
        Gl1();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void jl1() {
        Gl1();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    /* renamed from: Sl1, reason: merged with bridge method [inline-methods] */
    public FlowAwemeSet ql1() {
        return new FlowAwemeSet(0);
    }

    @Override // X.AbstractC554310Lhq, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Gl1();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final boolean Yk1() {
        if (super.Yk1() && !this.B) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final boolean Zk1() {
        if (super.Zk1() && !this.B) {
            return true;
        }
        return false;
    }

    public final void Gl1() {
        this.z.dispose();
        this.z = new CompositeDisposable();
        this.A = false;
        this.B = false;
        this.C = null;
    }

    public final long Ll1() {
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) nl1());
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
            return mixStatisStruct.currentEpisode;
        }
        return this.w;
    }

    public final long Ml1() {
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.lastOrNull((List) nl1());
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
            return mixStatisStruct.currentEpisode;
        }
        return this.w;
    }

    public final Integer Jl1(long j) {
        if (!Ql1(j)) {
            return null;
        }
        return Integer.valueOf(CollectionsKt__CollectionsKt.binarySearch$default(nl1(), 0, 0, new ALambdaS12S0000100_4(j, 2), 3, (Object) null));
    }

    public final Aweme Kl1(long j) {
        Integer numJl1 = Jl1(j);
        if (numJl1 == null || numJl1.intValue() < 0) {
            return null;
        }
        return (Aweme) CollectionsKt___CollectionsKt.getOrNull(nl1(), Math.abs(numJl1.intValue()));
    }

    public final boolean Rl1(long j) {
        if (CollectionsKt__CollectionsKt.binarySearch$default(nl1(), 0, 0, new ALambdaS12S0000100_4(j, 3), 3, (Object) null) >= 0) {
            return true;
        }
        return false;
    }

    public final void Hl1(boolean z) {
        Observable<MixStruct> observableObserveOn;
        Disposable disposableSubscribe;
        Observable<MixStruct> observableNl1 = Nl1(z);
        if (observableNl1 != null && (observableObserveOn = observableNl1.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(182), 57), new AConsumerS120S0100000_33((Function1) AFLambdaS383S0000000_25.get$arr$(447), 57))) != null) {
            this.z.add(disposableSubscribe);
        }
    }

    public final Aweme Il1(long j) {
        Integer numJl1 = Jl1(j);
        if (numJl1 != null) {
            int iIntValue = numJl1.intValue();
            if (iIntValue >= 0) {
                return (Aweme) CollectionsKt___CollectionsKt.getOrNull(nl1(), Math.abs(iIntValue));
            }
            return (Aweme) CollectionsKt___CollectionsKt.getOrNull(nl1(), Math.abs(iIntValue) - 1);
        }
        return null;
    }

    public final boolean Ql1(long j) {
        if (((ArrayList) nl1()).isEmpty()) {
            long jLl1 = Ll1();
            if (j <= Ml1() && jLl1 <= j) {
                ml1(null);
            }
        }
        long jLl12 = Ll1();
        if (j <= Ml1() && jLl12 <= j) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(HashMap<String, Object> map) {
        Boolean boolValueOf = Boolean.valueOf(Tl1(this.y.getLast(), this.D, 2, new ALambdaS917S0100000_33(this, 380), new ALambdaS917S0100000_33(this, 381), false, false, false, null));
        if (!boolValueOf.booleanValue()) {
            boolValueOf.booleanValue();
            xl1();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
        Boolean boolValueOf = Boolean.valueOf(Tl1(this.y.getFirst(), this.D, 1, new ALambdaS917S0100000_33(this, 382), new ALambdaS917S0100000_33(this, 383), false, false, false, null));
        if (!boolValueOf.booleanValue()) {
            boolValueOf.booleanValue();
            Al1();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ml1(HashMap<String, Object> map) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj = null;
        if (map != null) {
            obj = map.get("reload");
        }
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Boolean boolValueOf = Boolean.valueOf(Tl1(0L, this.E, 2, new ALambdaS917S0100000_33(this, 384), new ALambdaS917S0100000_33(this, 385), zBooleanValue, true, true, map));
        if (!boolValueOf.booleanValue()) {
            boolValueOf.booleanValue();
            bC0();
        }
    }

    public final Observable<MixStruct> Nl1(boolean z) {
        boolean z2;
        Observable<MixInfo> observableObserveOn;
        Observable observableFlatMap;
        Observable observableDoOnTerminate;
        if (Fl1().LIZ.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Observable<MixStruct> observableDoOnError = null;
        if (z2) {
            return null;
        }
        if (this.A) {
            return this.C;
        }
        this.A = true;
        MixStruct mixStructLIZ = Fl1().LIZ();
        if (((mixStructLIZ != null && (!z) && (observableFlatMap = Observable.just(mixStructLIZ)) != null) || ((observableObserveOn = ((MixDetailApi) this.x.getValue()).getMixInfo(Fl1().LIZ, false, "app").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread())) != null && (observableFlatMap = observableObserveOn.flatMap(new AFunctionS465S0100000_33(new ALambdaS917S0100000_33(this, 386), 11))) != null)) && (observableDoOnTerminate = observableFlatMap.doOnTerminate(new AActionS593S0100000_33(this, 1))) != null) {
            observableDoOnError = observableDoOnTerminate.doOnError(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 387), 57));
        }
        this.C = observableDoOnError;
        return observableDoOnError;
    }

    public final void Pl1(String str, List list) {
        if (str != null && str.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (list != null && jSONObject.length() == list.size()) {
                    return;
                }
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.get(next));
                }
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        TypeIntrinsics.asMutableMap(map).remove(((Aweme) it.next()).getAid());
                    }
                }
                Map<String, TreeSet<Long>> map2 = f11291J;
                TreeSet<Long> treeSetSortedSetOf = (TreeSet) ((LinkedHashMap) map2).get(Fl1().LIZ);
                if (treeSetSortedSetOf == null) {
                    treeSetSortedSetOf = SetsKt__SetsJVMKt.sortedSetOf(new Long[0]);
                }
                treeSetSortedSetOf.addAll(map.values());
                map2.put(Fl1().LIZ, treeSetSortedSetOf);
                Objects.toString(map2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.api.com381", "hmis3d", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00c7 A[LOOP:2: B:79:0x00c7->B:88:0x00f1, LOOP_START, PHI: r11
      0x00c7: PHI (r11v3 long) = (r11v2 long), (r11v4 long) binds: [B:78:0x00c5, B:88:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fa A[PHI: r5
      0x00fa: PHI (r5v1 long) = (r5v0 long), (r5v3 long), (r5v3 long), (r5v3 long) binds: [B:90:0x00f7, B:65:0x00a9, B:67:0x00af, B:69:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Ol1(java.util.List r10, long r11, long r13, boolean r15) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.api.CompilationFlow.Ol1(java.util.List, long, long, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationFlow(String mixId, MixStruct mixStruct, long j, List<? extends Aweme> list, C1699630uDm c1699630uDm, C554320Lhr config) {
        long j2;
        long jMax;
        MixStatisStruct mixStatisStruct;
        boolean z;
        MixStatisStruct mixStatisStruct2;
        MixStatisStruct mixStatisStruct3;
        super(mixId, mixStruct, c1699630uDm, config);
        Intrinsics.checkNotNullParameter(mixId, "mixId");
        Intrinsics.checkNotNullParameter(config, "config");
        this.w = j;
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(390));
        long j3 = this.w;
        this.y = new LongRange(j3 - 1, j3 - 1);
        this.z = new CompositeDisposable();
        C0M2J c0m2j = C0M2I.LIZ;
        this.D = c0m2j.LIZIZ();
        this.E = c0m2j.LIZJ();
        this.F = c0m2j.LIZ();
        this.G = new NextLiveData<>();
        this.H = new NextLiveData<>();
        if (list != null) {
            if (!list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                if (arrayList.isEmpty()) {
                    jMax = this.w - 1;
                } else {
                    MixStruct mixInfo = ((Aweme) arrayList.get(0)).getMixInfo();
                    if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
                        j2 = mixStatisStruct.currentEpisode - 1;
                    } else {
                        j2 = 0;
                    }
                    jMax = Math.max(j2, 0L);
                }
                this.y = new LongRange(jMax, arrayList.size() + jMax);
                MixStruct mixInfo2 = ((Aweme) CollectionsKt___CollectionsKt.last((List) arrayList)).getMixInfo();
                if (mixInfo2 != null && (mixStatisStruct3 = mixInfo2.statis) != null && mixStatisStruct3.currentEpisode < mixStatisStruct3.updatedToEpisode) {
                    z = true;
                } else {
                    z = false;
                }
                MixStruct mixInfo3 = ((Aweme) CollectionsKt___CollectionsKt.first((List) arrayList)).getMixInfo();
                super.pl1(arrayList, z, (mixInfo3 == null || (mixStatisStruct2 = mixInfo3.statis) == null || mixStatisStruct2.currentEpisode <= 1) ? false : true);
            }
        }
    }

    public /* synthetic */ CompilationFlow(String str, MixStruct mixStruct, long j, List list, C1699630uDm c1699630uDm, C554320Lhr c554320Lhr, int i) {
        this(str, (i & 2) != 0 ? null : mixStruct, (i & 4) != 0 ? 1L : j, (i & 8) != 0 ? null : list, (i & 16) == 0 ? c1699630uDm : null, (i & 32) != 0 ? new C554320Lhr(false, false, false, false, 31) : c554320Lhr);
    }

    public final boolean Tl1(final long j, final int i, final int i2, final Function1<? super MixList, Unit> function1, final Function1<? super Throwable, Unit> function12, boolean z, final boolean z2, boolean z3, final HashMap<String, Object> map) {
        final C1699230uD8 c1699230uD8LIZJ;
        Observable<R> observableFlatMap;
        Observable observableDoOnTerminate;
        String str;
        if (this.B) {
            return true;
        }
        this.B = true;
        if (z3) {
            if (Intrinsics.areEqual(this.u, "compilation_detail")) {
                str = "mix_video_detail";
            } else {
                str = "mix_video_play";
            }
            c1699230uD8LIZJ = C1296900jkD.LIZJ(Fl1().LIZ, str);
        } else {
            c1699230uD8LIZJ = null;
        }
        if (c1699230uD8LIZJ != null) {
            C1699230uD8 c1699230uD8 = C1296900jkD.LIZJ;
            if (!Intrinsics.areEqual(c1699230uD8LIZJ, c1699230uD8) && c1699230uD8LIZJ.LJIIIZ() && c1699230uD8LIZJ.LJIIIIZZ == 0) {
                c1699230uD8LIZJ.LJIIIIZZ = System.currentTimeMillis();
            }
            if (!Intrinsics.areEqual(c1699230uD8LIZJ, c1699230uD8) && c1699230uD8LIZJ.LJIIIZ()) {
                c1699230uD8LIZJ.LJJI = c1699230uD8LIZJ.LJIIIIZZ - c1699230uD8LIZJ.LJFF;
            }
        }
        Observable<MixStruct> observableNl1 = Nl1(z);
        if (observableNl1 != null && (observableFlatMap = observableNl1.flatMap(new AFunctionS465S0100000_33(new Function1<MixStruct, ObservableSource<? extends MixList>>() { // from class: com.ss.android.ugc.aweme.mix.api.CompilationFlow$load$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:48:0x00ec  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ io.reactivex.ObservableSource<? extends com.ss.android.ugc.aweme.mix.model.MixList> invoke(com.ss.android.ugc.aweme.feed.model.MixStruct r16) {
                /*
                    Method dump skipped, instructions count: 253
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.api.CompilationFlow$load$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 11))) != 0 && (observableDoOnTerminate = observableFlatMap.doOnTerminate(new AActionS593S0100000_33(this, 2))) != null) {
            final C1699230uD8 c1699230uD82 = c1699230uD8LIZJ;
            Disposable disposableSubscribe = observableDoOnTerminate.subscribe(new AConsumerS120S0100000_33((Function1) new Function1<MixList, Unit>() { // from class: com.ss.android.ugc.aweme.mix.api.CompilationFlow$load$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:118:0x020d  */
                /* JADX WARN: Removed duplicated region for block: B:85:0x0186  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.mix.model.MixList r20) {
                    /*
                        Method dump skipped, instructions count: 570
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.api.CompilationFlow$load$3.invoke(java.lang.Object):java.lang.Object");
                }
            }, 57), new AConsumerS120S0100000_33((Function1) new ALambdaS506S0200000_33(this, (CompilationFlow) function12, (Function1<? super Throwable, Unit>) 45), 57));
            if (disposableSubscribe != null) {
                this.z.add(disposableSubscribe);
                return true;
            }
            return false;
        }
        return false;
    }
}
