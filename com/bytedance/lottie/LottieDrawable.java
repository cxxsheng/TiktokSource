package com.bytedance.lottie;

import X.AbstractC2366631Hdq;
import X.C1900160zRD;
import X.C2366461HdZ;
import X.C2366641Hdr;
import X.C2366721Hdz;
import X.C2367441Hf9;
import X.C2367701HfZ;
import X.C435830GwE;
import X.ChoreographerFrameCallbackC2368171HgK;
import X.InterfaceC2366301HdJ;
import X.InterfaceC2366421HdV;
import X.InterfaceC2368271HgU;
import Y.AUListenerS234S0100000_52;
import android.animation.Animator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Choreographer;
import androidx.collection.RenamedLongSparseArray;
import com.bytedance.lottie.LottieComposition;
import com.bytedance.lottie.model.layer.Layer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes49.dex */
public final class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {
    public final Matrix a = new Matrix();
    public LottieComposition b;
    public final ChoreographerFrameCallbackC2368171HgK c;
    public float d;
    public final ArrayList<InterfaceC2368271HgU> e;
    public C435830GwE f;
    public String g;
    public C2367441Hf9 h;
    public boolean i;
    public C2366721Hdz j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8072m;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.k;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        LIZLLL();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.c.k;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.e.clear();
        this.c.LIZIZ();
    }

    public final void LJIIIZ() {
        if (this.b == null) {
            return;
        }
        float f = this.d;
        setBounds(0, 0, (int) (r0.LJIIIIZZ.width() * f), (int) (this.b.LJIIIIZZ.height() * f));
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        if (this.b == null) {
            return -1;
        }
        return (int) (r0.LJIIIIZZ.height() * this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        if (this.b == null) {
            return -1;
        }
        return (int) (r0.LJIIIIZZ.width() * this.d);
    }

    public LottieDrawable() {
        ChoreographerFrameCallbackC2368171HgK choreographerFrameCallbackC2368171HgK = new ChoreographerFrameCallbackC2368171HgK();
        this.c = choreographerFrameCallbackC2368171HgK;
        this.d = 1.0f;
        new HashSet();
        this.e = new ArrayList<>();
        this.k = 255;
        this.f8072m = true;
        choreographerFrameCallbackC2368171HgK.addUpdateListener(new AUListenerS234S0100000_52(this, 2));
    }

    public final void LIZJ() {
        C435830GwE c435830GwE;
        if (this.f8072m && (c435830GwE = this.f) != null) {
            c435830GwE.LIZIZ();
        }
        ChoreographerFrameCallbackC2368171HgK choreographerFrameCallbackC2368171HgK = this.c;
        if (choreographerFrameCallbackC2368171HgK.k) {
            choreographerFrameCallbackC2368171HgK.cancel();
        }
        this.b = null;
        this.j = null;
        this.f = null;
        ChoreographerFrameCallbackC2368171HgK choreographerFrameCallbackC2368171HgK2 = this.c;
        choreographerFrameCallbackC2368171HgK2.j = null;
        choreographerFrameCallbackC2368171HgK2.h = -2.14748365E9f;
        choreographerFrameCallbackC2368171HgK2.i = 2.14748365E9f;
        invalidateSelf();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1Hdz] */
    public final void LIZIZ() {
        LottieComposition lottieComposition = this.b;
        Rect rect = lottieComposition.LJIIIIZZ;
        final Layer layer = new Layer(Collections.emptyList(), lottieComposition, "__container", -1L, Layer.LayerType.PreComp, -1L, null, Collections.emptyList(), new C2366461HdZ(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, Collections.emptyList(), Layer.MatteType.None, null);
        final LottieComposition lottieComposition2 = this.b;
        final List<Layer> list = lottieComposition2.LJII;
        this.j = new AbstractC2366631Hdq(this, layer, list, lottieComposition2) { // from class: X.1Hdz
            public AbstractC2367101Heb<Float, Float> LJIJJLI;
            public final List<AbstractC2366631Hdq> LJIL;
            public final RectF LJJ;
            public final RectF LJJI;

            @Override // X.AbstractC2366631Hdq
            public final void LJIIIZ(float f) {
                super.LJIIIZ(f);
                if (this.LJIJJLI != null) {
                    f = ((long) (this.LJIJJLI.LJ().floatValue() * 1000.0f)) / this.LJIIL.b.LIZIZ();
                }
                Layer layer2 = this.LJIILIIL;
                float f2 = layer2.LJIIL;
                if (f2 != 0.0f) {
                    f /= f2;
                }
                float f3 = layer2.LJIILIIL;
                LottieComposition lottieComposition3 = layer2.LIZIZ;
                float f4 = f - (f3 / (lottieComposition3.LJIIJ - lottieComposition3.LJIIIZ));
                int size = ((ArrayList) this.LJIL).size();
                while (true) {
                    size--;
                    if (size >= 0) {
                        ((AbstractC2366631Hdq) ((ArrayList) this.LJIL).get(size)).LJIIIZ(f4);
                    } else {
                        return;
                    }
                }
            }

            @Override // X.AbstractC2366631Hdq, X.InterfaceC2366301HdJ
            public final <T> void LIZ(T t2, C2367701HfZ<T> c2367701HfZ) {
                super.LIZ(t2, c2367701HfZ);
                if (t2 == InterfaceC2366421HdV.LJIL) {
                    if (c2367701HfZ == null) {
                        this.LJIJJLI = null;
                        return;
                    }
                    C2367171Hei c2367171Hei = new C2367171Hei(c2367701HfZ);
                    this.LJIJJLI = c2367171Hei;
                    LIZJ(c2367171Hei);
                }
            }

            @Override // X.AbstractC2366631Hdq, X.InterfaceC2366551Hdi
            public final void getBounds(RectF rectF, Matrix matrix) {
                super.getBounds(rectF, matrix);
                this.LJJ.set(0.0f, 0.0f, 0.0f, 0.0f);
                int size = ((ArrayList) this.LJIL).size();
                while (true) {
                    size--;
                    if (size >= 0) {
                        ((AbstractC2366631Hdq) ((ArrayList) this.LJIL).get(size)).getBounds(this.LJJ, this.LJIIJJI);
                        if (rectF.isEmpty()) {
                            rectF.set(this.LJJ);
                        } else {
                            rectF.set(Math.min(rectF.left, this.LJJ.left), Math.min(rectF.top, this.LJJ.top), Math.max(rectF.right, this.LJJ.right), Math.max(rectF.bottom, this.LJJ.bottom));
                        }
                    } else {
                        return;
                    }
                }
            }

            @Override // X.AbstractC2366631Hdq
            public final void LJFF(Canvas canvas, Matrix matrix, int i) {
                canvas.save();
                RectF rectF = this.LJJI;
                Layer layer2 = this.LJIILIIL;
                rectF.set(0.0f, 0.0f, layer2.LJIILJJIL, layer2.LJIILL);
                matrix.mapRect(this.LJJI);
                for (int size = ((ArrayList) this.LJIL).size() - 1; size >= 0; size--) {
                    if (this.LJJI.isEmpty() || canvas.clipRect(this.LJJI)) {
                        ((AbstractC2366631Hdq) ((ArrayList) this.LJIL).get(size)).draw(canvas, matrix, i);
                    }
                }
                canvas.restore();
                C1900160zRD.LIZ();
            }

            @Override // X.AbstractC2366631Hdq
            public final void LJIIIIZZ(C2366641Hdr c2366641Hdr, int i, List<C2366641Hdr> list2, C2366641Hdr c2366641Hdr2) {
                for (int i2 = 0; i2 < ((ArrayList) this.LJIL).size(); i2++) {
                    ((AbstractC2366631Hdq) ((ArrayList) this.LJIL).get(i2)).LIZIZ(c2366641Hdr, i, list2, c2366641Hdr2);
                }
            }

            {
                AbstractC2366631Hdq abstractC2366631Hdq;
                AbstractC2366631Hdq abstractC2366631Hdq2;
                super(this, layer);
                this.LJIL = new ArrayList();
                this.LJJ = new RectF();
                this.LJJI = new RectF();
                C2366781He5 c2366781He5 = layer.LJIJ;
                if (c2366781He5 != null) {
                    AbstractC2367101Heb<Float, Float> abstractC2367101HebLIZ = c2366781He5.LIZ();
                    this.LJIJJLI = abstractC2367101HebLIZ;
                    LIZJ(abstractC2367101HebLIZ);
                    this.LJIJJLI.LIZ(this);
                } else {
                    this.LJIJJLI = null;
                }
                RenamedLongSparseArray renamedLongSparseArray = new RenamedLongSparseArray(lottieComposition2.LJII.size());
                int size = list.size() - 1;
                AbstractC2366631Hdq abstractC2366631Hdq3 = null;
                while (true) {
                    if (size >= 0) {
                        final Layer layer2 = list.get(size);
                        switch (C2367661HfV.LIZ[layer2.LJ.ordinal()]) {
                            case 1:
                                abstractC2366631Hdq2 = new AbstractC2366631Hdq(this, layer2) { // from class: X.1Hdh
                                    public final C2366521Hdf LJIJJLI;

                                    @Override // X.AbstractC2366631Hdq, X.InterfaceC2366551Hdi
                                    public final void getBounds(RectF rectF, Matrix matrix) {
                                        super.getBounds(rectF, matrix);
                                        this.LJIJJLI.getBounds(rectF, this.LJIIJJI);
                                    }

                                    {
                                        super(this, layer2);
                                        C2366521Hdf c2366521Hdf = new C2366521Hdf(this, this, new C2366571Hdk("__container", layer2.LIZ));
                                        this.LJIJJLI = c2366521Hdf;
                                        c2366521Hdf.setContents(Collections.emptyList(), Collections.emptyList());
                                    }

                                    @Override // X.AbstractC2366631Hdq
                                    public final void LJFF(Canvas canvas, Matrix matrix, int i) {
                                        this.LJIJJLI.draw(canvas, matrix, i);
                                    }

                                    @Override // X.AbstractC2366631Hdq
                                    public final void LJIIIIZZ(C2366641Hdr c2366641Hdr, int i, List<C2366641Hdr> list2, C2366641Hdr c2366641Hdr2) {
                                        this.LJIJJLI.LIZIZ(c2366641Hdr, i, list2, c2366641Hdr2);
                                    }
                                };
                                break;
                            case 2:
                                abstractC2366631Hdq2 = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0047: IPUT 
                                      (wrap:??:0x0044: CONSTRUCTOR 
                                      (r27v0 'this' com.bytedance.lottie.LottieDrawable A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
                                      (r3v0 'layer' com.bytedance.lottie.model.layer.Layer A[DONT_INLINE])
                                      (r2v1 'list' java.util.List<com.bytedance.lottie.model.layer.Layer> A[DONT_INLINE])
                                      (r4v1 'lottieComposition2' com.bytedance.lottie.LottieComposition A[DONT_INLINE])
                                     A[MD:(com.bytedance.lottie.LottieDrawable, com.bytedance.lottie.model.layer.Layer, java.util.List<com.bytedance.lottie.model.layer.Layer>, com.bytedance.lottie.LottieComposition):void (m), WRAPPED] (LINE:327748) call: X.1Hdz.<init>(com.bytedance.lottie.LottieDrawable, com.bytedance.lottie.model.layer.Layer, java.util.List, com.bytedance.lottie.LottieComposition):void type: CONSTRUCTOR)
                                      (r27v0 'this' com.bytedance.lottie.LottieDrawable A[IMMUTABLE_TYPE, THIS])
                                     (LINE:327751) com.bytedance.lottie.LottieDrawable.j X.1Hdz in method: com.bytedance.lottie.LottieDrawable.LIZIZ():void, file: classes49.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:338)
                                    	... 5 more
                                    Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x007d: CONSTRUCTOR (r2v6 'abstractC2366631Hdq2' X.1Hdq) = 
                                      (r11v0 'this' com.bytedance.lottie.LottieDrawable)
                                      (r9v1 'layer2' com.bytedance.lottie.model.layer.Layer)
                                      (wrap:java.util.List<com.bytedance.lottie.model.layer.Layer>:0x0077: INVOKE 
                                      (wrap:java.util.Map<java.lang.String, java.util.List<com.bytedance.lottie.model.layer.Layer>>:0x0075: IGET (r14v0 'lottieComposition2' com.bytedance.lottie.LottieComposition) A[WRAPPED] (LINE:67502197) com.bytedance.lottie.LottieComposition.LIZJ java.util.Map)
                                      (wrap:java.lang.String:0x0073: IGET (r9v1 'layer2' com.bytedance.lottie.model.layer.Layer) A[WRAPPED] (LINE:67502195) com.bytedance.lottie.model.layer.Layer.LJI java.lang.String)
                                     INTERFACE call: java.util.Map.get(java.lang.Object):java.lang.Object A[MD:(java.lang.Object):V (c), WRAPPED] (LINE:67502199))
                                      (r14v0 'lottieComposition2' com.bytedance.lottie.LottieComposition)
                                     A[MD:(com.bytedance.lottie.LottieDrawable, com.bytedance.lottie.model.layer.Layer, java.util.List<com.bytedance.lottie.model.layer.Layer>, com.bytedance.lottie.LottieComposition):void (m)] (LINE:67502205) call: X.1Hdz.<init>(com.bytedance.lottie.LottieDrawable, com.bytedance.lottie.model.layer.Layer, java.util.List, com.bytedance.lottie.LottieComposition):void type: CONSTRUCTOR in method: X.1Hdz.<init>(com.bytedance.lottie.LottieDrawable, com.bytedance.lottie.model.layer.Layer, java.util.List<com.bytedance.lottie.model.layer.Layer>, com.bytedance.lottie.LottieComposition):void, file: classes49.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:84)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:175)
                                    	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:171)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                    	... 5 more
                                    Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: X.1Hdz
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:813)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 33 more
                                    */
                                /*
                                    this = this;
                                    X.1Hdz r1 = new X.1Hdz
                                    r0 = r27
                                    com.bytedance.lottie.LottieComposition r5 = r0.b
                                    android.graphics.Rect r2 = r5.LJIIIIZZ
                                    com.bytedance.lottie.model.layer.Layer r3 = new com.bytedance.lottie.model.layer.Layer
                                    java.util.List r4 = java.util.Collections.emptyList()
                                    java.lang.String r6 = "__container"
                                    r7 = -1
                                    com.bytedance.lottie.model.layer.Layer$LayerType r9 = com.bytedance.lottie.model.layer.Layer.LayerType.PreComp
                                    r12 = 0
                                    java.util.List r13 = java.util.Collections.emptyList()
                                    X.1HdZ r14 = new X.1HdZ
                                    r14.<init>()
                                    r15 = 0
                                    r3 = r3
                                    r18 = 0
                                    int r20 = r2.width()
                                    int r21 = r2.height()
                                    java.util.List r24 = java.util.Collections.emptyList()
                                    com.bytedance.lottie.model.layer.Layer$MatteType r25 = com.bytedance.lottie.model.layer.Layer.MatteType.None
                                    r10 = r7
                                    r16 = r15
                                    r17 = r15
                                    r19 = r18
                                    r22 = r12
                                    r23 = r12
                                    r26 = r12
                                    r3.<init>(r4, r5, r6, r7, r9, r10, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
                                    com.bytedance.lottie.LottieComposition r4 = r0.b
                                    java.util.List<com.bytedance.lottie.model.layer.Layer> r2 = r4.LJII
                                    r1.<init>(r0, r3, r2, r4)
                                    r0.j = r1
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lottie.LottieDrawable.LIZIZ():void");
                            }

                            public final void LIZLLL() {
                                float fLJFF;
                                if (this.j == null) {
                                    this.e.add(new InterfaceC2368271HgU() { // from class: X.1HgQ
                                        @Override // X.InterfaceC2368271HgU
                                        public final void run() {
                                            this.LIZ.LIZLLL();
                                        }
                                    });
                                    return;
                                }
                                ChoreographerFrameCallbackC2368171HgK choreographerFrameCallbackC2368171HgK = this.c;
                                choreographerFrameCallbackC2368171HgK.k = true;
                                boolean zLJII = choreographerFrameCallbackC2368171HgK.LJII();
                                Iterator it = ((CopyOnWriteArraySet) choreographerFrameCallbackC2368171HgK.b).iterator();
                                while (it.hasNext()) {
                                    Animator.AnimatorListener animatorListener = (Animator.AnimatorListener) it.next();
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        animatorListener.onAnimationStart(choreographerFrameCallbackC2368171HgK, zLJII);
                                    } else {
                                        animatorListener.onAnimationStart(choreographerFrameCallbackC2368171HgK);
                                    }
                                }
                                if (choreographerFrameCallbackC2368171HgK.LJII()) {
                                    fLJFF = choreographerFrameCallbackC2368171HgK.LIZJ();
                                } else {
                                    fLJFF = choreographerFrameCallbackC2368171HgK.LJFF();
                                }
                                choreographerFrameCallbackC2368171HgK.LJIIIZ((int) fLJFF);
                                choreographerFrameCallbackC2368171HgK.e = System.nanoTime();
                                choreographerFrameCallbackC2368171HgK.g = 0;
                                if (choreographerFrameCallbackC2368171HgK.k) {
                                    choreographerFrameCallbackC2368171HgK.LJIIIIZZ(false);
                                    Choreographer.getInstance().postFrameCallback(choreographerFrameCallbackC2368171HgK);
                                }
                            }

                            public final void LJ() {
                                if (this.j == null) {
                                    this.e.add(new InterfaceC2368271HgU() { // from class: X.1HgR
                                        @Override // X.InterfaceC2368271HgU
                                        public final void run() {
                                            this.LIZ.LJ();
                                        }
                                    });
                                    return;
                                }
                                ChoreographerFrameCallbackC2368171HgK choreographerFrameCallbackC2368171HgK = this.c;
                                choreographerFrameCallbackC2368171HgK.k = true;
                                choreographerFrameCallbackC2368171HgK.LJIIIIZZ(false);
                                Choreographer.getInstance().postFrameCallback(choreographerFrameCallbackC2368171HgK);
                                choreographerFrameCallbackC2368171HgK.e = System.nanoTime();
                                if (choreographerFrameCallbackC2368171HgK.LJII() && choreographerFrameCallbackC2368171HgK.f == choreographerFrameCallbackC2368171HgK.LJFF()) {
                                    choreographerFrameCallbackC2368171HgK.f = choreographerFrameCallbackC2368171HgK.LIZJ();
                                } else {
                                    if (choreographerFrameCallbackC2368171HgK.LJII() || choreographerFrameCallbackC2368171HgK.f != choreographerFrameCallbackC2368171HgK.LIZJ()) {
                                        return;
                                    }
                                    choreographerFrameCallbackC2368171HgK.f = choreographerFrameCallbackC2368171HgK.LJFF();
                                }
                            }

                            @Override // android.graphics.drawable.Drawable
                            public final void setAlpha(int i) {
                                this.k = i;
                            }

                            @Override // android.graphics.drawable.Drawable.Callback
                            public final void invalidateDrawable(Drawable drawable) {
                                Drawable.Callback callback = getCallback();
                                if (callback == null) {
                                    return;
                                }
                                callback.invalidateDrawable(this);
                            }

                            public final void LJFF(final int i) {
                                if (this.b == null) {
                                    this.e.add(new InterfaceC2368271HgU() { // from class: X.1HgP
                                        @Override // X.InterfaceC2368271HgU
                                        public final void run() {
                                            this.LIZIZ.LJFF(i);
                                        }
                                    });
                                } else {
                                    this.c.LJIIIZ(i);
                                }
                            }

                            public final void LJI(final int i) {
                                if (this.b == null) {
                                    this.e.add(new InterfaceC2368271HgU() { // from class: X.1HgT
                                        @Override // X.InterfaceC2368271HgU
                                        public final void run() {
                                            this.LIZIZ.LJI(i);
                                        }
                                    });
                                } else {
                                    ChoreographerFrameCallbackC2368171HgK choreographerFrameCallbackC2368171HgK = this.c;
                                    choreographerFrameCallbackC2368171HgK.LJIIJJI((int) choreographerFrameCallbackC2368171HgK.h, i);
                                }
                            }

                            public final void LJII(final int i) {
                                if (this.b == null) {
                                    this.e.add(new InterfaceC2368271HgU() { // from class: X.1HgS
                                        @Override // X.InterfaceC2368271HgU
                                        public final void run() {
                                            this.LIZIZ.LJII(i);
                                        }
                                    });
                                } else {
                                    ChoreographerFrameCallbackC2368171HgK choreographerFrameCallbackC2368171HgK = this.c;
                                    choreographerFrameCallbackC2368171HgK.LJIIJJI(i, (int) choreographerFrameCallbackC2368171HgK.i);
                                }
                            }

                            public final void LJIIIIZZ(final float f) {
                                LottieComposition lottieComposition = this.b;
                                if (lottieComposition == null) {
                                    this.e.add(new InterfaceC2368271HgU() { // from class: X.1HgO
                                        @Override // X.InterfaceC2368271HgU
                                        public final void run() {
                                            this.LIZIZ.LJIIIIZZ(f);
                                        }
                                    });
                                } else {
                                    float f2 = lottieComposition.LJIIIZ;
                                    LJFF((int) (f2 + (f * (lottieComposition.LJIIJ - f2))));
                                }
                            }

                            @Override // android.graphics.drawable.Drawable
                            public final void draw(Canvas canvas) {
                                float f;
                                if (this.j == null) {
                                    return;
                                }
                                float f2 = this.d;
                                float fMin = Math.min(canvas.getWidth() / this.b.LJIIIIZZ.width(), canvas.getHeight() / this.b.LJIIIIZZ.height());
                                if (f2 > fMin) {
                                    f = this.d / fMin;
                                } else {
                                    fMin = f2;
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    canvas.save();
                                    float fWidth = this.b.LJIIIIZZ.width() / 2.0f;
                                    float fHeight = this.b.LJIIIIZZ.height() / 2.0f;
                                    float f3 = fWidth * fMin;
                                    float f4 = fHeight * fMin;
                                    float f5 = this.d;
                                    canvas.translate((fWidth * f5) - f3, (f5 * fHeight) - f4);
                                    canvas.scale(f, f, f3, f4);
                                }
                                this.a.reset();
                                this.a.preScale(fMin, fMin);
                                this.j.draw(canvas, this.a, this.k);
                                C1900160zRD.LIZ();
                                if (f > 1.0f) {
                                    canvas.restore();
                                }
                            }

                            @Override // android.graphics.drawable.Drawable.Callback
                            public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
                                Drawable.Callback callback = getCallback();
                                if (callback == null) {
                                    return;
                                }
                                callback.unscheduleDrawable(this, runnable);
                            }

                            @Override // android.graphics.drawable.Drawable.Callback
                            public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
                                Drawable.Callback callback = getCallback();
                                if (callback == null) {
                                    return;
                                }
                                callback.scheduleDrawable(this, runnable, j);
                            }

                            public final <T> void LIZ(final C2366641Hdr c2366641Hdr, final T t2, final C2367701HfZ<T> c2367701HfZ) {
                                float f;
                                if (this.j == null) {
                                    this.e.add(new InterfaceC2368271HgU() { // from class: X.1HgN
                                        @Override // X.InterfaceC2368271HgU
                                        public final void run() {
                                            this.LIZLLL.LIZ(c2366641Hdr, t2, c2367701HfZ);
                                        }
                                    });
                                    return;
                                }
                                InterfaceC2366301HdJ interfaceC2366301HdJ = c2366641Hdr.LIZIZ;
                                if (interfaceC2366301HdJ != null) {
                                    interfaceC2366301HdJ.LIZ(t2, c2367701HfZ);
                                } else {
                                    ArrayList arrayList = new ArrayList();
                                    this.j.LIZIZ(c2366641Hdr, 0, arrayList, new C2366641Hdr(new String[0]));
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        ((C2366641Hdr) arrayList.get(i)).LIZIZ.LIZ(t2, c2367701HfZ);
                                    }
                                    if (!(true ^ arrayList.isEmpty())) {
                                        return;
                                    }
                                }
                                invalidateSelf();
                                if (t2 == InterfaceC2366421HdV.LJIL) {
                                    ChoreographerFrameCallbackC2368171HgK choreographerFrameCallbackC2368171HgK = this.c;
                                    LottieComposition lottieComposition = choreographerFrameCallbackC2368171HgK.j;
                                    if (lottieComposition == null) {
                                        f = 0.0f;
                                    } else {
                                        float f2 = choreographerFrameCallbackC2368171HgK.f;
                                        float f3 = lottieComposition.LJIIIZ;
                                        f = (f2 - f3) / (lottieComposition.LJIIJ - f3);
                                    }
                                    LJIIIIZZ(f);
                                }
                            }
                        }
