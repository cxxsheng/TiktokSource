package com.ss.android.ugc.aweme.familiar.dot.processor;

import X.C1024850cfQ;
import X.C1024870cfS;
import X.C1D3O;
import X.C1D3U;
import X.C1D3W;
import X.C1D3Y;
import X.C1D42;
import X.C1D46;
import X.C1D47;
import X.C1D48;
import X.C1D4B;
import X.C1D4F;
import X.C1D4H;
import X.C1D4J;
import X.C1D4L;
import X.C1D4R;
import X.C1D4S;
import X.C1D4T;
import X.C1D4W;
import X.C2254011D4a;
import X.C2254051D4e;
import X.C2254101D4j;
import X.InterfaceC2254111D4k;
import X.InterfaceC2254121D4l;
import Y.AActionS606S0100000_48;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.dot.FTDListenerService;
import com.ss.android.ugc.aweme.familiar.notice.FTDShowResult;
import com.ss.android.ugc.aweme.familiar.notice.IFTDListenerService;
import com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS44S0500000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes44.dex */
public final class FTDHandlerManager {
    public C1024870cfS LIZIZ;
    public Disposable LIZJ;
    public C1D42 LJFF;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final C1D3O LIZ = new C1D3O(this);
    public FTDShowResult LIZLLL = FTDShowResult.START;
    public final CopyOnWriteArraySet<C1D4F<?>> LJ = new CopyOnWriteArraySet<>();
    public final C2254101D4j LJI = new Object() { // from class: X.1D4j
    };

    public final C1D47 LJ() {
        return (C1D47) this.LJIIJ.getValue();
    }

    public final C1D46 LJFF() {
        return (C1D46) this.LJIIJJI.getValue();
    }

    public final String LIZJ() {
        return LJI(LJ().LIZJ, LJFF().LIZJ);
    }

    public final String LIZLLL() {
        return LJI(LJ().LIZLLL, LJFF().LIZLLL);
    }

    public final void LJIIJ() {
        C1024870cfS c1024870cfS = this.LIZIZ;
        if (c1024870cfS != null) {
            c1024870cfS.LIZLLL = new C1024850cfQ(LIZJ(), LIZLLL(), false, LJFF().LJI(), LJFF().LJFF, null, null, 112);
        }
        IFTDListenerService iFTDListenerServiceLIZIZ = FTDListenerService.LIZIZ();
        if (iFTDListenerServiceLIZIZ != null) {
            iFTDListenerServiceLIZIZ.LIZ(new ALambdaS932S0100000_48(this, 90));
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1D4j] */
    public FTDHandlerManager() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 102));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 104));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 105));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 100));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 103));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 101));
    }

    public final void LIZ(C1D4F<?> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LJ.add(handler);
    }

    public final void LJIIJJI(C1D4F<?> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LJ.remove(handler);
    }

    public final void LJII(String type) {
        C1D46 c1d46LJFF = LJFF();
        Bundle bundle = new Bundle();
        Intrinsics.checkNotNullParameter(type, "type");
        bundle.putString("hide_type", type);
        c1d46LJFF.LIZIZ(new C1D4W(bundle));
    }

    public final void LJIIIIZZ(String type) {
        C1D47 c1d47LJ = LJ();
        Bundle bundle = new Bundle();
        Intrinsics.checkNotNullParameter(type, "type");
        bundle.putString("hide_type", type);
        c1d47LJ.LIZIZ(new C1D4W(bundle));
    }

    public final void LIZIZ(List<? extends InterfaceC2254121D4l> list) {
        Object next;
        C2254011D4a c2254011D4a;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof C1D4T) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof C1D4T)) {
                next = null;
            }
            C1D4T c1d4t = (C1D4T) next;
            if (c1d4t != null && (c2254011D4a = c1d4t.LIZJ) != null && c2254011D4a.LIZIZ) {
                return;
            }
        }
        ((C1D4F) this.LJIIL.getValue()).LIZIZ(null);
    }

    public final void LJIIL(final C1D42 pi) {
        boolean z;
        final boolean z2;
        Intrinsics.checkNotNullParameter(pi, "pi");
        this.LJFF = pi;
        Pair<IFTDRegistry, C1D4L> pair = pi.LIZ;
        IFTDRegistry first = pair.getFirst();
        C1D4L second = pair.getSecond();
        InterfaceC2254111D4k interfaceC2254111D4k = second.LIZ;
        final List<InterfaceC2254121D4l> list = second.LIZIZ;
        final String str = pi.LIZJ;
        if (first.getType() == C1D3Y.LIZ()) {
            z = false;
        } else {
            Iterator<C1D4F<?>> it = this.LJ.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(null);
            }
            z = true;
        }
        if (second.LIZJ.LIZ && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        final C1024870cfS c1024870cfS = new C1024870cfS(first.getType(), new ArrayList());
        if (interfaceC2254111D4k instanceof C1D4R) {
            c1024870cfS.LIZJ = Integer.valueOf(((C1D4R) interfaceC2254111D4k).LIZIZ).intValue();
        } else if (interfaceC2254111D4k instanceof C2254051D4e) {
            interfaceC2254111D4k.getClass();
            Intrinsics.checkNotNullParameter(null, "<set-?>");
        }
        LJIILIIL(c1024870cfS, FTDShowResult.START);
        FamiliarDotType type = pair.getFirst().getType();
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager$showBubbleObservable$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<FTDShowResult> emitter) {
                T next;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                FTDHandlerManager fTDHandlerManager = this.LIZ;
                List<InterfaceC2254121D4l> list2 = list;
                String str2 = str;
                ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(emitter, (ObservableEmitter<FTDShowResult>) 94);
                fTDHandlerManager.getClass();
                if (list2 != null) {
                    Iterator<T> it2 = list2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (next instanceof C1D4T) {
                                break;
                            }
                        } else {
                            next = (T) null;
                            break;
                        }
                    }
                    if (!(next instanceof C1D4T)) {
                        next = null;
                    }
                    C1D4T c1d4t = next;
                    if (c1d4t != null) {
                        if (StringsKt__StringsJVMKt.startsWith$default(str2, "resume_", false, 2, null)) {
                            C1D4H.LIZLLL(fTDHandlerManager, "bubble return by resume");
                            aLambdaS932S0100000_48.invoke(FTDShowResult.BUBBLE_FAIL);
                            return;
                        } else {
                            ((C1D4B) fTDHandlerManager.LJIIL.getValue()).LIZLLL(c1d4t, aLambdaS932S0100000_48);
                            return;
                        }
                    }
                }
                C1D4H.LIZLLL(fTDHandlerManager, "bubbleData == null");
                aLambdaS932S0100000_48.invoke(FTDShowResult.BUBBLE_FAIL);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        this.LIZJ = observableCreate.flatMap(new AFunctionS479S0100000_48((Function1) new ALambdaS44S0500000_48(this, (FTDHandlerManager) c1024870cfS, (C1024870cfS) list, (List<? extends InterfaceC2254121D4l>) interfaceC2254111D4k, (InterfaceC2254111D4k) type, (FamiliarDotType) 0), 6)).flatMap(new AFunctionS479S0100000_48((Function1) new Function1<FTDShowResult, ObservableSource<? extends FTDShowResult>>() { // from class: com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager$showProcess$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<? extends FTDShowResult> invoke(FTDShowResult fTDShowResult) {
                C1D4S c1d4s;
                C1D4J c1d4j;
                boolean z3;
                C1D3U c1d3u;
                C1D3W c1d3w;
                Object next;
                Object next2;
                FTDShowResult dotShowResult = fTDShowResult;
                Intrinsics.checkNotNullParameter(dotShowResult, "dotShowResult");
                this.this$0.LJIILIIL(c1024870cfS, dotShowResult);
                List<InterfaceC2254121D4l> list2 = list;
                if (list2 != null) {
                    Iterator<T> it2 = list2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (next2 instanceof C1D4S) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    if (!(next2 instanceof C1D4S)) {
                        next2 = null;
                    }
                    c1d4s = (C1D4S) next2;
                } else {
                    c1d4s = null;
                }
                List<InterfaceC2254121D4l> list3 = list;
                if (list3 != null) {
                    Iterator<T> it3 = list3.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next = it3.next();
                            if (next instanceof C1D4J) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof C1D4J)) {
                        next = null;
                    }
                    c1d4j = (C1D4J) next;
                } else {
                    c1d4j = null;
                }
                if (c1d4s != null && (c1d3w = c1d4s.LIZJ) != null && c1d3w.LIZLLL) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3 || (c1d4j != null && (c1d3u = c1d4j.LIZJ) != null && c1d3u.LJI)) {
                    final FTDHandlerManager fTDHandlerManager = this.this$0;
                    final boolean z4 = z2;
                    final C1D42 c1d42 = pi;
                    fTDHandlerManager.getClass();
                    Pair<IFTDRegistry, C1D4L> pair2 = c1d42.LIZ;
                    FamiliarDotType type2 = pair2.getFirst().getType();
                    List<InterfaceC2254121D4l> list4 = pair2.getSecond().LIZIZ;
                    if (dotShowResult.isSuccess()) {
                        C1D3Y.LIZ = type2;
                    }
                    fTDHandlerManager.LIZIZ(list4);
                    Observable observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager$showAvatarObservable$1
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<FTDShowResult> emitter) {
                            C1D4F<?> next3;
                            C1D48 c1d48;
                            T next4;
                            T next5;
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            FTDHandlerManager fTDHandlerManager2 = fTDHandlerManager;
                            boolean z5 = z4;
                            C1D42 c1d422 = c1d42;
                            ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(emitter, (ObservableEmitter<FTDShowResult>) 92);
                            fTDHandlerManager2.getClass();
                            if (StringsKt__StringsJVMKt.startsWith$default(c1d422.LIZJ, "resume_", false, 2, null)) {
                                C1D4H.LIZLLL(fTDHandlerManager2, "avatar return by resume");
                                aLambdaS932S0100000_48.invoke(FTDShowResult.AVATAR_FAIL);
                                return;
                            }
                            List<InterfaceC2254121D4l> list5 = c1d422.LIZ.getSecond().LIZIZ;
                            if (list5 != null) {
                                Iterator<T> it4 = list5.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        next4 = it4.next();
                                        if (next4 instanceof C1D4S) {
                                            break;
                                        }
                                    } else {
                                        next4 = (T) null;
                                        break;
                                    }
                                }
                                if (!(next4 instanceof C1D4S)) {
                                    next4 = null;
                                }
                                C1D4S c1d4s2 = next4;
                                Iterator<T> it5 = list5.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        next5 = it5.next();
                                        if (next5 instanceof C1D4J) {
                                            break;
                                        }
                                    } else {
                                        next5 = (T) null;
                                        break;
                                    }
                                }
                                if (!(next5 instanceof C1D4J)) {
                                    next5 = null;
                                }
                                C1D4J c1d4j2 = next5;
                                if (c1d4s2 != null) {
                                    fTDHandlerManager2.LJ().LIZJ(c1d4s2, aLambdaS932S0100000_48);
                                    return;
                                } else if (c1d4j2 != null) {
                                    fTDHandlerManager2.LJFF().LIZJ(c1d4j2, aLambdaS932S0100000_48);
                                    return;
                                }
                            }
                            if (z5) {
                                C1D4H.LIZLLL(fTDHandlerManager2, "show last avatar cache");
                                Iterator<C1D4F<?>> it6 = fTDHandlerManager2.LJ.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        next3 = it6.next();
                                        if (next3 instanceof C1D48) {
                                            break;
                                        }
                                    } else {
                                        next3 = null;
                                        break;
                                    }
                                }
                                C1D4F<?> c1d4f = next3;
                                if (c1d4f != null && (c1d4f instanceof C1D48) && (c1d48 = (C1D48) c1d4f) != null) {
                                    c1d48.LJFF();
                                }
                                aLambdaS932S0100000_48.invoke(FTDShowResult.AVATAR_FAIL);
                                return;
                            }
                            fTDHandlerManager2.LJ().LIZIZ(null);
                            fTDHandlerManager2.LJFF().LIZIZ(null);
                            C1D4H.LIZLLL(fTDHandlerManager2, "hide all avatar");
                            aLambdaS932S0100000_48.invoke(FTDShowResult.AVATAR_FAIL);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
                    return observableCreate2;
                }
                final FTDHandlerManager fTDHandlerManager2 = this.this$0;
                final boolean z5 = z2;
                final C1D42 c1d422 = pi;
                fTDHandlerManager2.getClass();
                Pair<IFTDRegistry, C1D4L> pair3 = c1d422.LIZ;
                FamiliarDotType type3 = pair3.getFirst().getType();
                List<InterfaceC2254121D4l> list5 = pair3.getSecond().LIZIZ;
                if (dotShowResult.isSuccess()) {
                    fTDHandlerManager2.LIZIZ(list5);
                    C1D3Y.LIZ = type3;
                    Observable observableCreate3 = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager$showAvatarObservable$1
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<FTDShowResult> emitter) {
                            C1D4F<?> next3;
                            C1D48 c1d48;
                            T next4;
                            T next5;
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            FTDHandlerManager fTDHandlerManager22 = fTDHandlerManager2;
                            boolean z52 = z5;
                            C1D42 c1d4222 = c1d422;
                            ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(emitter, (ObservableEmitter<FTDShowResult>) 92);
                            fTDHandlerManager22.getClass();
                            if (StringsKt__StringsJVMKt.startsWith$default(c1d4222.LIZJ, "resume_", false, 2, null)) {
                                C1D4H.LIZLLL(fTDHandlerManager22, "avatar return by resume");
                                aLambdaS932S0100000_48.invoke(FTDShowResult.AVATAR_FAIL);
                                return;
                            }
                            List<InterfaceC2254121D4l> list52 = c1d4222.LIZ.getSecond().LIZIZ;
                            if (list52 != null) {
                                Iterator<T> it4 = list52.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        next4 = it4.next();
                                        if (next4 instanceof C1D4S) {
                                            break;
                                        }
                                    } else {
                                        next4 = (T) null;
                                        break;
                                    }
                                }
                                if (!(next4 instanceof C1D4S)) {
                                    next4 = null;
                                }
                                C1D4S c1d4s2 = next4;
                                Iterator<T> it5 = list52.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        next5 = it5.next();
                                        if (next5 instanceof C1D4J) {
                                            break;
                                        }
                                    } else {
                                        next5 = (T) null;
                                        break;
                                    }
                                }
                                if (!(next5 instanceof C1D4J)) {
                                    next5 = null;
                                }
                                C1D4J c1d4j2 = next5;
                                if (c1d4s2 != null) {
                                    fTDHandlerManager22.LJ().LIZJ(c1d4s2, aLambdaS932S0100000_48);
                                    return;
                                } else if (c1d4j2 != null) {
                                    fTDHandlerManager22.LJFF().LIZJ(c1d4j2, aLambdaS932S0100000_48);
                                    return;
                                }
                            }
                            if (z52) {
                                C1D4H.LIZLLL(fTDHandlerManager22, "show last avatar cache");
                                Iterator<C1D4F<?>> it6 = fTDHandlerManager22.LJ.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        next3 = it6.next();
                                        if (next3 instanceof C1D48) {
                                            break;
                                        }
                                    } else {
                                        next3 = null;
                                        break;
                                    }
                                }
                                C1D4F<?> c1d4f = next3;
                                if (c1d4f != null && (c1d4f instanceof C1D48) && (c1d48 = (C1D48) c1d4f) != null) {
                                    c1d48.LJFF();
                                }
                                aLambdaS932S0100000_48.invoke(FTDShowResult.AVATAR_FAIL);
                                return;
                            }
                            fTDHandlerManager22.LJ().LIZIZ(null);
                            fTDHandlerManager22.LJFF().LIZIZ(null);
                            C1D4H.LIZLLL(fTDHandlerManager22, "hide all avatar");
                            aLambdaS932S0100000_48.invoke(FTDShowResult.AVATAR_FAIL);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableCreate3, "create(...)");
                    return observableCreate3;
                }
                fTDHandlerManager2.LJ().LIZIZ(null);
                fTDHandlerManager2.LJFF().LIZIZ(null);
                Observable observableJust = Observable.just(FTDShowResult.AVATAR_FAIL);
                Intrinsics.checkNotNull(observableJust);
                return observableJust;
            }
        }, 6)).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(this, c1024870cfS, 25), 20), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 95), 20), new AActionS606S0100000_48(this, 1));
    }

    public static String LJI(String str, String str2) {
        if (str.length() <= 0) {
            if (str2.length() > 0) {
                return str2;
            }
            return "";
        }
        return str;
    }

    public final void LJIILIIL(C1024870cfS c1024870cfS, FTDShowResult fTDShowResult) {
        this.LIZLLL = fTDShowResult;
        c1024870cfS.LIZIZ.add(fTDShowResult);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("展示状态切换: ");
        sb.append(fTDShowResult.getDesc());
        C1D4H.LIZLLL(this, StringBuilderCache.release(sb));
    }

    public final void LJIIIZ(String source, String aid) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(aid, "aid");
        C1024870cfS c1024870cfS = this.LIZIZ;
        if (c1024870cfS != null) {
            c1024870cfS.LIZLLL = new C1024850cfQ(null, null, false, LJFF().LJI(), LJFF().LJFF, aid, source, 67);
        }
        IFTDListenerService iFTDListenerServiceLIZIZ = FTDListenerService.LIZIZ();
        if (iFTDListenerServiceLIZIZ != null) {
            iFTDListenerServiceLIZIZ.LIZ(new ALambdaS932S0100000_48(this, 89));
        }
    }
}
