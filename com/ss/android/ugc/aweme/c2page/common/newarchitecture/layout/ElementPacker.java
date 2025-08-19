package com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout;

import X.C1B7B;
import X.C1B7C;
import X.C1B7E;
import X.C1B7F;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes42.dex */
public abstract class ElementPacker {
    public final LinkedBlockingQueue<Aweme> LIZ = new LinkedBlockingQueue<>();

    public boolean LIZ(Aweme item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return true;
    }

    public abstract boolean LIZIZ(Aweme aweme);

    public boolean LIZJ() {
        return false;
    }

    public KClass<? extends ElementPacker> LIZLLL() {
        return null;
    }

    public abstract int LJ();

    public void LJFF() {
    }

    public void LJI(Aweme item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public final C1B7C LJII(LayoutStrategy strategy, C1B7E packState, boolean z, final Function1<? super Aweme, Boolean> allowRepair) {
        int iLJ;
        int size;
        Object next;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(packState, "packState");
        Intrinsics.checkNotNullParameter(allowRepair, "allowRepair");
        ArrayList arrayList = new ArrayList();
        if (packState instanceof C1B7F) {
            iLJ = LJ();
        } else if (packState instanceof C1B7B) {
            iLJ = ((C1B7B) packState).LIZIZ;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (this.LIZ.size() < iLJ) {
            if (!LIZJ() && LJ() % 2 == 0 && this.LIZ.size() % 2 != 0) {
                size = this.LIZ.size() - 1;
            } else {
                size = this.LIZ.size();
            }
        } else {
            size = iLJ;
        }
        if (z) {
            if (size < 0) {
                size = 0;
            }
            try {
                List list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.LIZ), new Function1<Aweme, Boolean>() { // from class: com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout.ElementPacker$provideData$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme) {
                        Aweme aweme2 = aweme;
                        Function1<Aweme, Boolean> function1 = allowRepair;
                        Intrinsics.checkNotNull(aweme2);
                        return function1.invoke(aweme2);
                    }
                }), size));
                arrayList.addAll(list);
                this.LIZ.removeAll(list);
                size = list.size();
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2p.com.new8.lay.ele4", "pro12d", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        } else {
            for (int i = 0; i < size; i++) {
                Aweme awemePoll = this.LIZ.poll();
                if (awemePoll != null) {
                    arrayList.add(awemePoll);
                }
            }
        }
        if (iLJ == size) {
            return new C1B7C(arrayList, C1B7F.LIZ);
        }
        if (!Intrinsics.areEqual(LIZLLL(), Reflection.getOrCreateKotlinClass(getClass()))) {
            int i2 = iLJ - size;
            if (LIZLLL() == null) {
                return new C1B7C(arrayList, new C1B7B(Reflection.getOrCreateKotlinClass(getClass()), i2));
            }
            C1B7B c1b7b = new C1B7B(Reflection.getOrCreateKotlinClass(getClass()), i2);
            Iterator<T> it = strategy.LIZLLL().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(next.getClass()), LIZLLL())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ElementPacker elementPacker = (ElementPacker) next;
            if (elementPacker == null) {
                return new C1B7C(arrayList, c1b7b);
            }
            C1B7C c1b7cLJII = elementPacker.LJII(strategy, c1b7b, true, new ElementPacker$provideData$patchResult$1(this));
            Iterator<T> it2 = c1b7cLJII.LIZ.iterator();
            while (it2.hasNext()) {
                LJI((Aweme) it2.next());
            }
            arrayList.addAll(c1b7cLJII.LIZ);
            if (c1b7cLJII.LIZ.isEmpty()) {
                LJFF();
            }
            C1B7E c1b7e = c1b7cLJII.LIZIZ;
            C1B7F c1b7f = C1B7F.LIZ;
            if (Intrinsics.areEqual(c1b7e, c1b7f)) {
                return new C1B7C(arrayList, c1b7f);
            }
            return new C1B7C(arrayList, new C1B7B(Reflection.getOrCreateKotlinClass(getClass()), i2 - c1b7cLJII.LIZ.size()));
        }
        throw new Error("error: loop depend");
    }
}
