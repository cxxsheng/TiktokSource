package com.ss.android.ugc.aweme.memories.importpipeline;

import X.AbstractC1387760m6l;
import X.AbstractC1387800m6p;
import X.C0S48;
import X.C1387770m6m;
import X.C1387780m6n;
import X.C1387790m6o;
import X.C1387810m6q;
import X.C1387820m6r;
import X.C1387830m6s;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.album.performance.MaterialProcessPipeline;
import com.ss.android.ugc.aweme.memories.importpipeline.ImportProcessor;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class ImportProcessor {
    public static final C0S48 LJIILLIIL;
    public static final /* synthetic */ KProperty<Object>[] LJIIZILJ;
    public static ImportProcessor LJIJ;
    public final String LIZ;
    public final boolean LIZIZ;
    public LifecycleOwner LIZJ;
    public final Lazy LIZLLL;
    public final C1387810m6q LJ;
    public final C1387830m6s LJFF;
    public final SingleVideo LJI;
    public final SingleImage LJII;
    public final MultiVideo LJIIIIZZ;
    public final MultiImage LJIIIZ;
    public final MixMediaType LJIIJ;
    public final C1387770m6m LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public final C1387780m6n LJIILJJIL;
    public final C1387790m6o LJIILL;

    public final MaterialProcessPipeline LIZJ() {
        return (MaterialProcessPipeline) this.LIZLLL.getValue();
    }

    public final int LIZIZ() {
        return getValue(this, LJIIZILJ[1]).intValue();
    }

    public final int LIZLLL() {
        return getValue(this, LJIIZILJ[2]).intValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(ImportProcessor.class, "currentState", "getCurrentState()Lcom/ss/android/ugc/aweme/memories/importpipeline/MediaProcessState;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(ImportProcessor.class, "imageCount", "getImageCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(ImportProcessor.class, "videoCount", "getVideoCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        LJIIZILJ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        LJIILLIIL = new C0S48();
    }

    public final void LIZ() {
        if (!this.LIZIZ) {
            return;
        }
        this.LJ.LIZ.clear();
        C1387830m6s c1387830m6s = this.LJFF;
        C1387770m6m c1387770m6m = this.LJIIJJI;
        KProperty<?>[] kPropertyArr = LJIIZILJ;
        c1387770m6m.setValue(this, kPropertyArr[0], c1387830m6s);
        setValue(this, kPropertyArr[1], 0);
        setValue(this, kPropertyArr[2], 0);
        LIZJ().LJ();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0m6n] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0m6o] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0m6m] */
    public ImportProcessor(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = creationId;
        this.LIZIZ = true;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 358));
        C1387810m6q c1387810m6q = new C1387810m6q();
        this.LJ = c1387810m6q;
        final C1387830m6s c1387830m6s = C1387830m6s.LIZ;
        this.LJFF = c1387830m6s;
        this.LJI = new SingleVideo(c1387810m6q, LIZJ());
        this.LJII = new SingleImage(c1387810m6q, LIZJ());
        this.LJIIIIZZ = new MultiVideo(c1387810m6q, LIZJ());
        this.LJIIIZ = new MultiImage(c1387810m6q);
        this.LJIIJ = new MixMediaType(c1387810m6q, LIZJ());
        this.LJIIJJI = new ObservableProperty<AbstractC1387800m6p>(c1387830m6s) { // from class: X.0m6m
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, AbstractC1387800m6p abstractC1387800m6p, AbstractC1387800m6p abstractC1387800m6p2) {
                Intrinsics.checkNotNullParameter(property, "property");
                AbstractC1387800m6p abstractC1387800m6p3 = abstractC1387800m6p2;
                AbstractC1387800m6p abstractC1387800m6p4 = abstractC1387800m6p;
                if (!Intrinsics.areEqual(abstractC1387800m6p4, abstractC1387800m6p3)) {
                    C1387810m6q c1387810m6q2 = this.LJ;
                    c1387810m6q2.getClass();
                    Intrinsics.checkNotNullParameter(abstractC1387800m6p4, "<set-?>");
                    c1387810m6q2.LIZIZ = abstractC1387800m6p4;
                    this.LJ.getClass();
                    abstractC1387800m6p3.LIZIZ();
                }
            }
        };
        final int i = 0;
        this.LJIILJJIL = new ObservableProperty<Integer>(i) { // from class: X.0m6n
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                boolean z;
                Intrinsics.checkNotNullParameter(property, "property");
                int iIntValue = num2.intValue();
                num.intValue();
                ImportProcessor importProcessor = this;
                boolean z2 = true;
                if (iIntValue > 0 && importProcessor.LIZLLL() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                importProcessor.LJIIL = z;
                ImportProcessor importProcessor2 = this;
                if (iIntValue != 0 || importProcessor2.LIZLLL() <= 0) {
                    z2 = false;
                }
                importProcessor2.LJIILIIL = z2;
            }
        };
        this.LJIILL = new ObservableProperty<Integer>(i) { // from class: X.0m6o
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                boolean z;
                Intrinsics.checkNotNullParameter(property, "property");
                int iIntValue = num2.intValue();
                num.intValue();
                ImportProcessor importProcessor = this;
                boolean z2 = true;
                if (iIntValue == 0 && importProcessor.LIZIZ() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                importProcessor.LJIIL = z;
                ImportProcessor importProcessor2 = this;
                if (iIntValue <= 0 || importProcessor2.LIZIZ() != 0) {
                    z2 = false;
                }
                importProcessor2.LJIILIIL = z2;
            }
        };
    }

    public final void LJ(Memento item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!this.LIZIZ) {
            return;
        }
        C1387810m6q c1387810m6q = this.LJ;
        c1387810m6q.getClass();
        c1387810m6q.LIZ.add(item);
        if (MementoExtKt.LIZIZ(item)) {
            setValue(this, LJIIZILJ[2], Integer.valueOf(LIZLLL() + 1));
        }
        if (MementoExtKt.LIZ(item)) {
            setValue(this, LJIIZILJ[1], Integer.valueOf(LIZIZ() + 1));
        }
        LJFF(new C1387820m6r(item));
    }

    public final void LJFF(AbstractC1387760m6l abstractC1387760m6l) {
        AbstractC1387800m6p abstractC1387800m6p;
        if (this.LJIIL) {
            if (LIZIZ() > 1) {
                abstractC1387800m6p = this.LJIIIZ;
            } else if (LIZIZ() == 1) {
                abstractC1387800m6p = this.LJII;
            } else {
                abstractC1387800m6p = this.LJFF;
            }
        } else if (this.LJIILIIL) {
            if (LIZLLL() > 1) {
                abstractC1387800m6p = this.LJIIIIZZ;
            } else if (LIZLLL() == 1) {
                abstractC1387800m6p = this.LJI;
            } else {
                abstractC1387800m6p = this.LJFF;
            }
        } else {
            abstractC1387800m6p = this.LJIIJ;
        }
        C1387770m6m c1387770m6m = this.LJIIJJI;
        KProperty<?>[] kPropertyArr = LJIIZILJ;
        c1387770m6m.setValue(this, kPropertyArr[0], abstractC1387800m6p);
        getValue(this, kPropertyArr[0]).LIZJ(abstractC1387760m6l);
    }
}
