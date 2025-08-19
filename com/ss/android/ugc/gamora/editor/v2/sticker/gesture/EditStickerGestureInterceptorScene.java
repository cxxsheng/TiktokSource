package com.ss.android.ugc.gamora.editor.v2.sticker.gesture;

import X.C728400Sax;
import X.C736800SoV;
import X.C736810SoW;
import X.C736840SoZ;
import X.C736890Soe;
import X.C737040Sot;
import X.C901003Xh;
import X.InterfaceC733730SjY;
import X.InterfaceC734820SlJ;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.ToolsVideoTemplateMainRatio;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes10.dex */
public final class EditStickerGestureInterceptorScene extends UIScene<C736890Soe, C736810SoW> {
    public ViewGroup a;
    public final List<InterfaceC734820SlJ> b = new ArrayList();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1159));
    public C736800SoV d;
    public boolean e;
    public RectF f;

    public final C728400Sax LLJJJ() {
        return (C728400Sax) this.c.getValue();
    }

    public final void LLJJJIL(RectF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        C736800SoV c736800SoV = this.d;
        if (c736800SoV == null) {
            this.f = rect;
        } else {
            c736800SoV.LJJI(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    public final void LLJJIJIIJIL(List<? extends BaseSticker> list) {
        float fLIZ = C901003Xh.LIZ(10.0f);
        if (list == null || list.isEmpty()) {
            list = getUiActions().LIZ.invoke().LJLLI();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof C736840SoZ) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C736840SoZ c736840SoZ = (C736840SoZ) it.next();
            RectF rectFLJJJJIZL = c736840SoZ.LJJJJIZL();
            rectFLJJJJIZL.inset(fLIZ, fLIZ);
            PointF pointFLJIILIIL = LLJJJ().LJIILIIL(new PointF[]{new PointF(rectFLJJJJIZL.left, rectFLJJJJIZL.top), new PointF(rectFLJJJJIZL.right, rectFLJJJJIZL.top), new PointF(rectFLJJJJIZL.left, rectFLJJJJIZL.bottom), new PointF(rectFLJJJJIZL.right, rectFLJJJJIZL.bottom)}, 0.0f, 0.0f);
            c736840SoZ.LJLLI(pointFLJIILIIL.x, pointFLJIILIIL.y);
            InterfaceC733730SjY<C736840SoZ> interfaceC733730SjY = c736840SoZ.M;
            if (interfaceC733730SjY != null) {
                interfaceC733730SjY.LJIIJ(c736840SoZ);
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorScene$initObservers$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C736890Soe) obj).LIZ;
            }
        }), new ALambdaS901S0100000_17(this, 909));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorScene$initObservers$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C736890Soe) obj).LIZIZ;
            }
        }), new ALambdaS901S0100000_17(this, 910));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorScene$initObservers$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C736890Soe) obj).LIZJ;
            }
        }), new ALambdaS901S0100000_17(this, 911));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorScene$initObservers$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C736890Soe) obj).LIZLLL;
            }
        }), new ALambdaS900S0100000_16(this, 1210));
    }

    public final void LLJJIJIL(List list, boolean z) {
        Float fValueOf;
        float fMin;
        if (!z) {
            return;
        }
        float fLIZ = C901003Xh.LIZ(10.0f);
        Float fValueOf2 = null;
        if (getUiActions().LIZ.invoke().LIZLLL() != null) {
            fValueOf = Float.valueOf(r0.LIZJ);
        } else {
            fValueOf = null;
        }
        if (getUiActions().LIZ.invoke().LIZLLL() != null) {
            fValueOf2 = Float.valueOf(r0.LIZLLL);
        }
        int screenWidth = UIUtils.getScreenWidth(getActivity());
        int screenHeight = UIUtils.getScreenHeight(getActivity());
        if (fValueOf != null && fValueOf2 != null) {
            float f = screenWidth;
            float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((f - fValueOf.floatValue()) / 2.0f, 0.0f);
            float f2 = screenHeight;
            float fCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast((f2 - fValueOf2.floatValue()) / 2.0f, 0.0f);
            RectF rectF = new RectF(fCoerceAtLeast, fCoerceAtLeast2, RangesKt___RangesKt.coerceAtMost(fValueOf.floatValue() + fCoerceAtLeast, f), RangesKt___RangesKt.coerceAtMost(fValueOf2.floatValue() + fCoerceAtLeast2, f2));
            C728400Sax c728400SaxLLJJJ = LLJJJ();
            c728400SaxLLJJJ.getClass();
            c728400SaxLLJJJ.b = rectF;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (ToolsVideoTemplateMainRatio.LIZ()) {
                    if ((obj instanceof TextStickerV2) || (obj instanceof C737040Sot) || (obj instanceof HashTagSticker)) {
                        arrayList.add(obj);
                    }
                } else if (obj instanceof TextStickerV2) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                BaseSticker baseSticker = (BaseSticker) it.next();
                PointF[] pointFArrLJJJJJ = baseSticker.LJJJJJ();
                ArrayList arrayList2 = new ArrayList(4);
                int i = 0;
                do {
                    arrayList2.add(Float.valueOf(pointFArrLJJJJJ[i].x));
                    i++;
                } while (i < 4);
                Float fM2315minOrNull = CollectionsKt___CollectionsKt.m2315minOrNull((Iterable<Float>) arrayList2);
                PointF[] pointFArrLJJJJJ2 = baseSticker.LJJJJJ();
                ArrayList arrayList3 = new ArrayList(4);
                int i2 = 0;
                do {
                    arrayList3.add(Float.valueOf(pointFArrLJJJJJ2[i2].x));
                    i2++;
                } while (i2 < 4);
                Float fM2307maxOrNull = CollectionsKt___CollectionsKt.m2307maxOrNull((Iterable<Float>) arrayList3);
                PointF[] pointFArrLJJJJJ3 = baseSticker.LJJJJJ();
                ArrayList arrayList4 = new ArrayList(4);
                int i3 = 0;
                do {
                    arrayList4.add(Float.valueOf(pointFArrLJJJJJ3[i3].y));
                    i3++;
                } while (i3 < 4);
                Float fM2315minOrNull2 = CollectionsKt___CollectionsKt.m2315minOrNull((Iterable<Float>) arrayList4);
                PointF[] pointFArrLJJJJJ4 = baseSticker.LJJJJJ();
                ArrayList arrayList5 = new ArrayList(4);
                int i4 = 0;
                do {
                    arrayList5.add(Float.valueOf(pointFArrLJJJJJ4[i4].y));
                    i4++;
                } while (i4 < 4);
                Float fM2307maxOrNull2 = CollectionsKt___CollectionsKt.m2307maxOrNull((Iterable<Float>) arrayList5);
                if (fM2315minOrNull != null && fM2307maxOrNull != null && fM2315minOrNull2 != null && fM2307maxOrNull2 != null) {
                    float f3 = 4 * fLIZ;
                    float fAbs = (Math.abs(fM2307maxOrNull.floatValue() - fM2315minOrNull.floatValue()) / baseSticker.LJJJJZI()) + f3;
                    float fAbs2 = (Math.abs(fM2307maxOrNull2.floatValue() - fM2315minOrNull2.floatValue()) / baseSticker.LJJJJZI()) + f3;
                    if (fValueOf2 != null && fValueOf != null) {
                        fMin = Math.min(fValueOf.floatValue() / fAbs, fValueOf2.floatValue() / fAbs2);
                    } else {
                        fMin = 0.0f;
                    }
                    if (baseSticker.LJJJJZI() > fMin) {
                        baseSticker.LLIIII(fMin);
                        baseSticker.LJJJJJL().LJII(0.5f, 0.5f);
                    } else {
                        RectF rectFLJJJJIZL = baseSticker.LJJJJIZL();
                        rectFLJJJJIZL.inset(fLIZ, fLIZ);
                        PointF pointFLJIILIIL = LLJJJ().LJIILIIL(new PointF[]{new PointF(rectFLJJJJIZL.left, rectFLJJJJIZL.top), new PointF(rectFLJJJJIZL.right, rectFLJJJJIZL.top), new PointF(rectFLJJJJIZL.left, rectFLJJJJIZL.bottom), new PointF(rectFLJJJJIZL.right, rectFLJJJJIZL.bottom)}, 0.0f, 0.0f);
                        baseSticker.LJLLI(pointFLJIILIIL.x, pointFLJIILIIL.y);
                        baseSticker.o = true;
                    }
                }
            }
        }
    }

    public final void LLJJL(RectF rectF, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        LLJJJ().LJJIJL(rectF, z, z2);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dd2, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.a = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return viewGroup;
    }
}
