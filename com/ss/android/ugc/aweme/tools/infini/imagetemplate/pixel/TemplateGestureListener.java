package com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel;

import X.C0S4R;
import X.C1FYK;
import X.C731830SgU;
import X.C731840SgV;
import X.C733190Sig;
import X.C733480Sj9;
import X.C733580SjJ;
import X.C734710Sl8;
import X.C734720Sl9;
import X.C734770SlE;
import X.C734800SlH;
import X.C734810SlI;
import X.C736350Snm;
import X.C736360Snn;
import X.C737430SpW;
import X.InterfaceC732430ShS;
import X.InterfaceC733950Sju;
import X.InterfaceC734430Skg;
import X.InterfaceC734820SlJ;
import Y.AComparatorS70S0000000_17;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.gesture.GestureDispatcher;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.ui.StickerHelpBoxView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S0300002_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS8S0100002_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public final class TemplateGestureListener extends GestureDispatcher implements InterfaceC732430ShS<BaseSticker> {
    public final Function0<InterfaceC733950Sju> s;

    /* renamed from: t, reason: collision with root package name */
    public final Function0<C734810SlI> f13402t;
    public final Function0<Unit> u;
    public final List<Integer> v;
    public final Lazy w;
    public BaseSticker x;

    @Override // X.InterfaceC732430ShS
    public final void LJII() {
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.tools.sticker.gesture.GestureDispatcher, X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onDoubleClick(MotionEvent motionEvent) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMoveEnd(C1FYK c1fyk) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMultiPointerDown(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMultiPointerMove(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMultiPointerSingleTapDown(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMultiPointerSingleTapUp(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMultiPointerUp(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotationEnd(float f) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScaleEnd(float f) {
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.gesture.GestureDispatcher, X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onSingleTapUp(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return true;
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIL() {
        LJ();
    }

    @Override // com.ss.android.ugc.tools.sticker.gesture.GestureDispatcher
    public final boolean LJFF(BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return C731840SgV.LIZ(sticker);
    }

    @Override // com.ss.android.ugc.tools.sticker.gesture.GestureDispatcher, X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotation(float f) {
        BaseSticker baseSticker = this.x;
        if (baseSticker != null) {
            baseSticker.LJLLILLLL(f);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.gesture.GestureDispatcher, X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScale(ScaleGestureDetector scaleFactor) {
        Intrinsics.checkNotNullParameter(scaleFactor, "scaleFactor");
        BaseSticker baseSticker = this.x;
        if (baseSticker != null) {
            baseSticker.LJLLL(scaleFactor.getScaleFactor());
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.gesture.GestureDispatcher, X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onUp(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f13402t.invoke() == null) {
            return super.onUp(event);
        }
        float y = event.getY() - r0.LIZLLL;
        BaseSticker baseSticker = this.x;
        if (baseSticker != null) {
            baseSticker.LJZI(event.getX(), y);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.gesture.GestureDispatcher, X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onMove(C1FYK detector) {
        BaseSticker baseSticker;
        float x;
        Intrinsics.checkNotNullParameter(detector, "detector");
        C731830SgU c731830SgU = C731830SgU.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMove： ");
        sb.append(this.x);
        c731830SgU.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[GestureDispatcher:onMove] target: ");
        sb2.append(this.f);
        sb2.append(", canMove: ");
        sb2.append(LIZIZ());
        sb2.append(", deltaX: ");
        sb2.append(detector.LJIIJ.x);
        sb2.append(", deltaY: ");
        sb2.append(detector.LJIIJ.y);
        C737430SpW.LIZ(StringBuilderCache.release(sb2));
        boolean z = false;
        if (!LIZIZ() || (baseSticker = this.x) == null) {
            return false;
        }
        MotionEvent motionEvent = detector.LIZJ;
        float y = -1.0f;
        if (motionEvent == null) {
            x = -1.0f;
        } else {
            x = motionEvent.getX();
        }
        float fLJIIZILJ = LJIIZILJ(x, this.s.invoke());
        MotionEvent motionEvent2 = detector.LIZJ;
        if (motionEvent2 != null) {
            y = motionEvent2.getY();
        }
        float fLJIJ = LJIJ(y, this.s.invoke());
        if (this.h) {
            Iterator it = ((ArrayList) this.e).iterator();
            while (it.hasNext()) {
                InterfaceC734820SlJ interfaceC734820SlJ = (InterfaceC734820SlJ) it.next();
                if (!interfaceC734820SlJ.LJIIJJI(baseSticker)) {
                    PointF pointF = detector.LJIIJ;
                    if (interfaceC734820SlJ.LIZJ(baseSticker, pointF.x, pointF.y, fLJIIZILJ, fLJIJ)) {
                        z = true;
                    }
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[GestureDispatcher:onMove] target: ");
            sb3.append(this.f);
            sb3.append(", intercept: ");
            sb3.append(z);
            C737430SpW.LIZ(StringBuilderCache.release(sb3));
            if (z) {
                return true;
            }
        }
        this.k = true;
        C731830SgU c731830SgU2 = C731830SgU.LIZJ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("移动 x: ");
        sb4.append(detector.LJIIJ.x);
        sb4.append(" y: ");
        sb4.append(detector.LJIIJ.y);
        c731830SgU2.LIZ(StringBuilderCache.release(sb4));
        PointF pointF2 = detector.LJIIJ;
        return baseSticker.LJLLI(pointF2.x, pointF2.y);
    }

    public static float LJIIZILJ(float f, InterfaceC733950Sju interfaceC733950Sju) {
        StickerContainer container;
        C734710Sl8 c734710Sl8LJJIIZI;
        if (C0S4R.LIZ()) {
            if (interfaceC733950Sju != null && (c734710Sl8LJJIIZI = interfaceC733950Sju.LJJIIZI()) != null) {
                return c734710Sl8LJJIIZI.LJII(f);
            }
            return 0.0f;
        }
        if (interfaceC733950Sju != null) {
            container = interfaceC733950Sju.getContainer();
        } else {
            container = null;
        }
        return C734770SlE.LIZJ(f, container);
    }

    public static float LJIJ(float f, InterfaceC733950Sju interfaceC733950Sju) {
        ViewGroup viewGroupLJIJJ;
        C734710Sl8 c734710Sl8LJJIIZI;
        if (C0S4R.LIZ()) {
            float f2 = 0.0f;
            if (interfaceC733950Sju == null || (c734710Sl8LJJIIZI = interfaceC733950Sju.LJJIIZI()) == null) {
                return 0.0f;
            }
            C734720Sl9 c734720Sl9 = c734710Sl8LJJIIZI.LIZIZ;
            if (c734720Sl9 != null) {
                f2 = c734720Sl9.LJII;
            }
            return f - f2;
        }
        if (interfaceC733950Sju != null) {
            viewGroupLJIJJ = interfaceC733950Sju.LJIJJ();
        } else {
            viewGroupLJIJJ = null;
        }
        return C734770SlE.LJFF(f, viewGroupLJIJJ);
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIILL(BaseSticker baseSticker, float f, float f2) {
        C734810SlI c734810SlIInvoke;
        Function0<InterfaceC733950Sju> function0;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        BaseSticker sticker = baseSticker;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (this.x != null && (c734810SlIInvoke = this.f13402t.invoke()) != null && !sticker.LJJJJJL().LJIILIIL(f, f2) && (function0 = this.s) != null && (interfaceC733950SjuInvoke = function0.invoke()) != null) {
            float fLJIIZILJ = LJIIZILJ(f, interfaceC733950SjuInvoke);
            float f3 = f2 - c734810SlIInvoke.LIZIZ;
            BaseSticker baseSticker2 = this.x;
            if (baseSticker2 != null) {
                LIZJ(baseSticker2, new ALambdaS8S0100002_17(baseSticker2, fLJIIZILJ, f3, 4));
                baseSticker2.LJLL(fLJIIZILJ, f3);
            }
        }
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIIJJI(Object obj, float f, float f2) {
        StickerContainer container;
        StickerContainer container2;
        BaseSticker target = (BaseSticker) obj;
        Intrinsics.checkNotNullParameter(target, "target");
        C731830SgU c731830SgU = C731830SgU.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClick： ");
        sb.append(this.x);
        c731830SgU.LIZ(StringBuilderCache.release(sb));
        if (this.v.contains(Integer.valueOf(target.LJJLI()))) {
            return true;
        }
        boolean z = false;
        if (Intrinsics.areEqual(target, this.w.getValue()) || target.LJJLI() == 29) {
            Boolean boolValueOf = null;
            if (target instanceof C733190Sig) {
                boolValueOf = Boolean.valueOf(target.LJII(f, f2));
            }
            if (UnitExtensionKt.isNotTrue(boolValueOf)) {
                List listPlus = CollectionsKt___CollectionsKt.plus((Collection) this.q, (Iterable) this.r);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listPlus) {
                    if (((BaseSticker) obj2).LJJLI() == 29) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    BaseSticker baseSticker = (BaseSticker) it.next();
                    Intrinsics.checkNotNull(baseSticker, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.pixeltemplateresourceslot.PixelTemplateResourceSlot");
                    arrayList2.add(baseSticker);
                }
                for (C733480Sj9 c733480Sj9 : CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS70S0000000_17(21))) {
                    if ((c733480Sj9 instanceof C733190Sig) && c733480Sj9 != null) {
                        if (C733580SjJ.LIZ(f, f2, c733480Sj9.LJJJJLI(), c733480Sj9.LJJJJIZL()) || c733480Sj9.LJII(f, f2)) {
                            if (c733480Sj9.l) {
                                this.a.LJIILJJIL(c733480Sj9);
                                if (C0S4R.LIZ()) {
                                    return true;
                                }
                                boolean zLJIIL = this.s.invoke().LJIIL();
                                StickerHelpBoxView helpBoxView = c733480Sj9.f2231O.LJJIIZ().getHelpBoxView();
                                if (c733480Sj9.L.LIZIZ.isAigcSlot() || zLJIIL) {
                                    z = true;
                                }
                                helpBoxView.LJIJI(z);
                                return true;
                            }
                        }
                    }
                }
            }
        }
        BaseSticker baseSticker2 = this.x;
        if (baseSticker2 != null && this.g) {
            if (!(baseSticker2 instanceof C733190Sig)) {
                this.a.LJIILIIL(baseSticker2);
                Function1<? super BaseSticker, Unit> function1 = this.i;
                if (function1 != null) {
                    function1.invoke(baseSticker2);
                }
            }
            C731830SgU c731830SgU2 = C731830SgU.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("删除按钮状态： ");
            sb2.append(baseSticker2.LJJJJJL().LJIIIIZZ());
            c731830SgU2.LIZ(StringBuilderCache.release(sb2));
            if (this.b.LJFF && baseSticker2.LJJJJJL().LJIIIIZZ() && (baseSticker2.LJJJJJL().LJIIL(f, f2) || baseSticker2.LJJJJJL().LJIILIIL(f, f2) || baseSticker2.LJJJJJL().LJIIJJI(f, f2) || baseSticker2.LJJJJJL().LJIILL(f, f2) || baseSticker2.LJII(f, f2))) {
                return true;
            }
            if (!baseSticker2.LJJJJJL().LJIIIIZZ() && !baseSticker2.LJJJJJL().LJIIJ()) {
                C734810SlI c734810SlIInvoke = this.f13402t.invoke();
                if (c734810SlIInvoke != null && (container2 = this.s.invoke().getContainer()) != null) {
                    this.a.LJIILJJIL(baseSticker2);
                    float width = container2.getWidth() * c734810SlIInvoke.LIZJ;
                    float height = container2.getHeight() * c734810SlIInvoke.LIZJ;
                    float fLJIL = (baseSticker2.LJIL() * width) + ((container2.getWidth() - width) / 2);
                    float fLJJ = (baseSticker2.LJJ() * height) + c734810SlIInvoke.LJFF;
                    float fLJJLIIIJJI = baseSticker2.LJJLIIIJJI() * width * 0.5f;
                    float fLJJIL = baseSticker2.LJJIL() * height * 0.5f;
                    return baseSticker2.LJLJL(new RectF(fLJIL - fLJJLIIIJJI, fLJJ - fLJJIL, fLJIL + fLJJLIIIJJI, fLJJ + fLJJIL));
                }
            } else {
                this.a.LJIILJJIL(baseSticker2);
                C734810SlI c734810SlIInvoke2 = this.f13402t.invoke();
                if (c734810SlIInvoke2 != null && (container = this.s.invoke().getContainer()) != null) {
                    this.a.LJIILJJIL(baseSticker2);
                    C736350Snm.LIZ.getClass();
                    C736350Snm.LJ(container);
                    C736350Snm.LIZJ(container);
                    float width2 = container.getWidth() * c734810SlIInvoke2.LIZJ;
                    float height2 = container.getHeight() * c734810SlIInvoke2.LIZJ;
                    float fLJIL2 = (baseSticker2.LJIL() * width2) + ((container.getWidth() - width2) / 2);
                    float fLJJ2 = (baseSticker2.LJJ() * height2) + c734810SlIInvoke2.LJFF;
                    float fLJJLIIIJJI2 = baseSticker2.LJJLIIIJJI() * width2 * 0.5f;
                    float fLJJIL2 = baseSticker2.LJJIL() * height2 * 0.5f;
                    baseSticker2.LJLJLLL(new RectF(fLJIL2 - fLJJLIIIJJI2, fLJJ2 - fLJJIL2, fLJIL2 + fLJJLIIIJJI2, fLJJ2 + fLJJIL2));
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TemplateGestureListener(Function0<? extends InterfaceC733950Sju> stickerService, Function0<C734810SlI> params, Function0<Unit> function0, List<Integer> filterTouchStickerType) {
        super(((InterfaceC733950Sju) stickerService.invoke()).LJIIIZ(), ((InterfaceC733950Sju) stickerService.invoke()).getConfig(), ((InterfaceC733950Sju) stickerService.invoke()).LJIJJ());
        Intrinsics.checkNotNullParameter(stickerService, "stickerService");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(filterTouchStickerType, "filterTouchStickerType");
        this.s = stickerService;
        this.f13402t = params;
        this.u = function0;
        this.v = filterTouchStickerType;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 602));
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIIIZZ(BaseSticker baseSticker, float f, float f2, float f3, float f4) {
        C734810SlI c734810SlIInvoke;
        Function0<InterfaceC733950Sju> function0;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        BaseSticker sticker = baseSticker;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        C731830SgU c731830SgU = C731830SgU.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActionEnd： ");
        sb.append(this.x);
        c731830SgU.LIZ(StringBuilderCache.release(sb));
        if (this.x != null && (c734810SlIInvoke = this.f13402t.invoke()) != null && !sticker.LJJJJJL().LJIILIIL(f, f2) && (function0 = this.s) != null && (interfaceC733950SjuInvoke = function0.invoke()) != null) {
            float fLJIIZILJ = LJIIZILJ(f3, interfaceC733950SjuInvoke);
            float f5 = f2 - c734810SlIInvoke.LIZIZ;
            BaseSticker baseSticker2 = this.x;
            if (baseSticker2 != null) {
                LIZJ(baseSticker2, new ALambdaS8S0100002_17(baseSticker2, fLJIIZILJ, f5, 3));
                baseSticker2.LJZI(fLJIIZILJ, f5);
            }
        }
    }

    public final BaseSticker LJIILLIIL(BaseSticker baseSticker, int i, int i2, float f, float f2) {
        int iIntValue;
        boolean z;
        InterfaceC733950Sju interfaceC733950SjuInvoke = this.s.invoke();
        C736360Snn c736360SnnLJIIIZ = interfaceC733950SjuInvoke.LJIIIZ();
        if (ExtensionKt.LJIIJ()) {
            Function0<Integer> function0 = this.b.LJI;
            if (function0 != null) {
                iIntValue = function0.invoke().intValue();
            } else {
                iIntValue = -1;
            }
            boolean zLJIJJLI = interfaceC733950SjuInvoke.LJIJJLI();
            if (baseSticker.LJLI() && baseSticker.LJLJJI(iIntValue)) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[GestureDispatcher:findTarget] sticker: ");
            sb.append(baseSticker);
            sb.append(", isStickerTimeInvalid: ");
            sb.append(z);
            sb.append(", curTime: ");
            sb.append(iIntValue);
            sb.append(", startTime: ");
            sb.append(baseSticker.LJJJLZIJ());
            sb.append(", endTime: ");
            sb.append(baseSticker.LJJIIZI());
            sb.append(", uiStartTime: ");
            sb.append(baseSticker.LJJLIIIJ());
            sb.append(", uiEndTime: ");
            sb.append(baseSticker.LJJLIIIIJ());
            C737430SpW.LIZ(StringBuilderCache.release(sb));
            if (iIntValue >= 0 && z && zLJIJJLI) {
                return null;
            }
        }
        float f3 = i;
        float f4 = i2;
        if (!baseSticker.l || !baseSticker.LJLJI() || !baseSticker.LJJLL(f3, f4, baseSticker.LJJJJIZL(), c736360SnnLJIIIZ)) {
            return null;
        }
        this.x = baseSticker;
        return baseSticker;
    }

    @Override // X.InterfaceC732430ShS
    public final BaseSticker LJIIJ(int i, int i2, float f, float f2, Function2 function2) {
        List listReversed = CollectionsKt___CollectionsKt.reversed(this.r);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listReversed) {
            if (((BaseSticker) obj).LJII(i, i2)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BaseSticker baseSticker = (BaseSticker) it.next();
            BaseSticker baseStickerLJIILLIIL = LJIILLIIL(baseSticker, i, i2, f, f2);
            if (baseStickerLJIILLIIL != null) {
                C731830SgU c731830SgU = C731830SgU.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("模板里的贴纸 命中 ");
                sb.append(baseSticker.k);
                c731830SgU.LIZ(StringBuilderCache.release(sb));
                this.x = baseStickerLJIILLIIL;
                return baseStickerLJIILLIIL;
            }
        }
        List<BaseSticker> list = this.q;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = ((ArrayList) list).iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (!(next instanceof C733190Sig)) {
                arrayList2.add(next);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            BaseSticker baseSticker2 = (BaseSticker) it3.next();
            BaseSticker baseStickerLJIILLIIL2 = LJIILLIIL(baseSticker2, i, i2, f, f2);
            if (baseStickerLJIILLIIL2 != null) {
                C731830SgU c731830SgU2 = C731830SgU.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("用户自己加的贴纸 命中 ");
                sb2.append(baseSticker2.k);
                c731830SgU2.LIZ(StringBuilderCache.release(sb2));
                this.x = baseStickerLJIILLIIL2;
                return baseStickerLJIILLIIL2;
            }
        }
        for (BaseSticker baseSticker3 : CollectionsKt___CollectionsKt.reversed(this.r)) {
            BaseSticker baseStickerLJIILLIIL3 = LJIILLIIL(baseSticker3, i, i2, f, f2);
            if (baseStickerLJIILLIIL3 != null && (function2 == null || !((Boolean) function2.invoke(this.c, baseStickerLJIILLIIL3)).booleanValue())) {
                C731830SgU c731830SgU3 = C731830SgU.LIZJ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("模板里的贴纸 命中 ");
                sb3.append(baseSticker3.k);
                c731830SgU3.LIZ(StringBuilderCache.release(sb3));
                this.x = baseStickerLJIILLIIL3;
                return baseStickerLJIILLIIL3;
            }
        }
        List<BaseSticker> list2 = this.q;
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = ((ArrayList) list2).iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            if (next2 instanceof C733190Sig) {
                arrayList3.add(next2);
            }
        }
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            BaseSticker baseStickerLJIILLIIL4 = LJIILLIIL((BaseSticker) it5.next(), i, i2, f, f2);
            if (baseStickerLJIILLIIL4 != null) {
                return baseStickerLJIILLIIL4;
            }
        }
        this.x = null;
        return (BaseSticker) this.w.getValue();
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIILIIL(BaseSticker baseSticker, View touchLayer, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        BaseSticker target = baseSticker;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        List<InterfaceC734820SlJ> list = this.e;
        if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                InterfaceC734820SlJ interfaceC734820SlJ = (InterfaceC734820SlJ) it.next();
                if (!interfaceC734820SlJ.LJIIJJI(target) && interfaceC734820SlJ.LJIIL(target, f5, f6)) {
                    return false;
                }
            }
        }
        BaseSticker baseSticker2 = this.x;
        if (baseSticker2 != null) {
            baseSticker2.LJZ(f3, f4, f3 * touchLayer.getWidth(), f4 * touchLayer.getHeight(), f6, f5, z);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [T, X.0SlH] */
    @Override // X.InterfaceC732430ShS
    public final boolean LJIILJJIL(BaseSticker baseSticker, View touchLayer, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z) {
        float f9 = f8;
        BaseSticker target = baseSticker;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        C731830SgU c731830SgU = C731830SgU.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSingleFingerAction： ");
        sb.append(this.x);
        c731830SgU.LIZ(StringBuilderCache.release(sb));
        BaseSticker baseSticker2 = this.x;
        if (baseSticker2 == null) {
            return false;
        }
        if (!Intrinsics.areEqual(baseSticker2, this.w.getValue())) {
            if (!this.g) {
                return false;
            }
            if (this.d == 1) {
                List<InterfaceC734820SlJ> list = this.e;
                if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        InterfaceC734820SlJ interfaceC734820SlJ = (InterfaceC734820SlJ) it.next();
                        if (!interfaceC734820SlJ.LJIIJJI(baseSticker2) && interfaceC734820SlJ.LJIIL(baseSticker2, f7, f9)) {
                            return false;
                        }
                    }
                }
            }
            if (!baseSticker2.n) {
                f9 = 0.0f;
            }
            float fLJIIZILJ = LJIIZILJ(f3, this.s.invoke());
            float fLJIJ = LJIJ(f4, this.s.invoke());
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new C734800SlH(touchLayer.getWidth() * f5, touchLayer.getHeight() * f6, f7, f9);
            boolean zLJIILL = baseSticker2.LJJJJJL().LJIILL(f, f2);
            if (this.d == -1) {
                this.d = zLJIILL ? 1 : 0;
            }
            if (this.h && this.d == 0) {
                baseSticker2 = baseSticker2;
                LIZJ(baseSticker2, new ALambdaS0S0300002_17(baseSticker2, (BaseSticker) this, (TemplateGestureListener) objectRef, (Ref.ObjectRef<C734800SlH>) fLJIIZILJ, fLJIJ, 2.8E-45f));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[GestureDispatcher:onMove] target: ");
                sb2.append(baseSticker2);
                sb2.append(", intercept: ");
                sb2.append(objectRef.element);
                C737430SpW.LIZIZ(StringBuilderCache.release(sb2));
            }
            this.k = true;
            InterfaceC734430Skg interfaceC734430Skg = this.a;
            if (target.LJJLI() != 29) {
                target = null;
            }
            interfaceC734430Skg.LJIILJJIL(target);
            StickerContainer container = this.s.invoke().getContainer();
            C736350Snm.LIZ.getClass();
            int iLJ = C736350Snm.LJ(container);
            int iLIZJ = C736350Snm.LIZJ(container);
            int i = this.d;
            C734800SlH c734800SlH = (C734800SlH) objectRef.element;
            float f10 = c734800SlH.LIZ;
            float f11 = c734800SlH.LIZIZ;
            baseSticker2.LJLLLL(i, f10 / iLJ, f11 / iLIZJ, f10, f11, f9, f7, z);
            if (z) {
                this.d = -1;
            }
        }
        return true;
    }
}
