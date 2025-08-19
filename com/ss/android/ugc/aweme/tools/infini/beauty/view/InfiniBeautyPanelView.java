package com.ss.android.ugc.aweme.tools.infini.beauty.view;

import X.AbstractC1021160cZT;
import X.AbstractC1390440mB5;
import X.C1390320mAt;
import X.C1390330mAu;
import X.C1390370mAy;
import X.C1390410mB2;
import X.C1390450mB6;
import X.C1390520mBD;
import X.C1390600mBL;
import X.C1391640mD1;
import X.C1391680mD5;
import X.C1392110mDm;
import X.C698400RKx;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class InfiniBeautyPanelView {
    public ViewGroup LIZ;
    public final InfiniBeautyContext LIZIZ;
    public final C1390370mAy LIZJ;
    public ViewGroup LIZLLL;
    public C1390410mB2 LJ;
    public C1390330mAu LJFF;
    public C1390320mAt LJI;
    public AbstractC1390440mB5 LJII;
    public C1391680mD5 LJIIIIZZ;
    public C1391640mD1 LJIIIZ;
    public C1391640mD1 LJIIJ;
    public C1391640mD1 LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;

    public final void LIZJ(C1391640mD1 data) {
        C1392110mDm c1392110mDm;
        C1390410mB2 c1390410mB2 = this.LJ;
        if (c1390410mB2 == null) {
            return;
        }
        this.LJIIJJI = data;
        Intrinsics.checkNotNullParameter(data, "data");
        List<C1392110mDm> listLIZ = data.LIZLLL.LIZ();
        if (listLIZ != null && (c1392110mDm = (C1392110mDm) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) != null) {
            View view = c1390410mB2.LIZJ;
            CustomSeekBarView customSeekBarView = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view = null;
            }
            view.setVisibility(0);
            c1390410mB2.LIZIZ.LIZJ(true);
            if (c1392110mDm.LIZ() && !data.LJIIZILJ()) {
                CustomSeekBarView customSeekBarView2 = c1390410mB2.LIZLLL;
                if (customSeekBarView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                    customSeekBarView2 = null;
                }
                customSeekBarView2.LIZ(50, -50);
                C698400RKx c698400RKx = data.LJ.LJII;
                int i = c698400RKx.LIZIZ;
                if (-50 <= i && i < 51) {
                    CustomSeekBarView customSeekBarView3 = c1390410mB2.LIZLLL;
                    if (customSeekBarView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                    } else {
                        customSeekBarView = customSeekBarView3;
                    }
                    customSeekBarView.setPercent(c698400RKx.LIZIZ);
                    return;
                }
                return;
            }
            CustomSeekBarView customSeekBarView4 = c1390410mB2.LIZLLL;
            if (customSeekBarView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                customSeekBarView4 = null;
            }
            customSeekBarView4.LIZ(100, 0);
            C698400RKx c698400RKx2 = data.LJ.LJII;
            int i2 = c698400RKx2.LIZIZ;
            if (i2 < 0 || i2 >= 101) {
                return;
            }
            CustomSeekBarView customSeekBarView5 = c1390410mB2.LIZLLL;
            if (customSeekBarView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            } else {
                customSeekBarView = customSeekBarView5;
            }
            customSeekBarView.setPercent(c698400RKx2.LIZIZ);
        }
    }

    public final void LIZIZ(C1391640mD1 c1391640mD1, boolean z) {
        Object next;
        if (this.LJ == null) {
            return;
        }
        if (c1391640mD1.LIZJ.isEmpty()) {
            LIZJ(c1391640mD1);
            return;
        }
        RecyclerView recyclerView = null;
        if (!z) {
            this.LJII = C1390450mB6.LIZ;
            this.LJIIIZ = c1391640mD1;
            C1390330mAu c1390330mAu = this.LJFF;
            if (c1390330mAu == null) {
                Intrinsics.throwUninitializedPropertyAccessException("beautyTitleBar");
                c1390330mAu = null;
            }
            String name = c1391640mD1.LIZ.getName();
            c1390330mAu.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            View view = c1390330mAu.LIZJ;
            if (view != null) {
                view.setVisibility(8);
                View view2 = c1390330mAu.LIZLLL;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("childBar");
                    view2 = null;
                }
                view2.setVisibility(0);
                TextView textView = c1390330mAu.LJFF;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("childTitle");
                    textView = null;
                }
                textView.setText(name);
                TextView textView2 = c1390330mAu.LJFF;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("childTitle");
                    textView2 = null;
                }
                textView2.setContentDescription(name);
            }
        }
        Iterator<T> it = c1391640mD1.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1391640mD1 c1391640mD12 = (C1391640mD1) next;
                if (c1391640mD12.LJ.LIZ && c1391640mD12.LIZ.getChildEffects().isEmpty() && !Intrinsics.areEqual(c1391640mD12.LIZ.getName(), "无")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1391640mD1 c1391640mD13 = (C1391640mD1) next;
        if (c1391640mD13 != null) {
            LIZJ(c1391640mD13);
        } else {
            C1390410mB2 c1390410mB2 = this.LJ;
            if (c1390410mB2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("beautySeekBar");
                c1390410mB2 = null;
            }
            View view3 = c1390410mB2.LIZJ;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view3 = null;
            }
            view3.setVisibility(8);
            c1390410mB2.LIZIZ.LIZJ(false);
        }
        C1390320mAt c1390320mAt = this.LJI;
        if (c1390320mAt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyListView");
            c1390320mAt = null;
        }
        c1390320mAt.getClass();
        if (!c1391640mD1.LIZJ.isEmpty()) {
            RecyclerView recyclerView2 = c1390320mAt.LIZLLL;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topRecyclerview");
                recyclerView2 = null;
            }
            recyclerView2.setVisibility(8);
            RecyclerView recyclerView3 = c1390320mAt.LJ;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childRecyclerView");
            } else {
                recyclerView = recyclerView3;
            }
            recyclerView.setVisibility(0);
            ((C1390600mBL) c1390320mAt.LJII.getValue()).LLLLIL(c1391640mD1.LIZJ);
        }
    }

    public final void LIZ(C1391680mD5 data, boolean z) {
        Object next;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.LJ == null) {
            return;
        }
        C1391640mD1 c1391640mD1 = this.LJIIJ;
        if (c1391640mD1 != null && c1391640mD1.LJIIJJI()) {
            return;
        }
        RecyclerView recyclerView = null;
        if (!z) {
            this.LJII = C1390520mBD.LIZ;
            this.LJIIIIZZ = data;
            C1390330mAu c1390330mAu = this.LJFF;
            if (c1390330mAu == null) {
                Intrinsics.throwUninitializedPropertyAccessException("beautyTitleBar");
                c1390330mAu = null;
            }
            c1390330mAu.LIZ();
        }
        Iterator<T> it = data.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1391640mD1 c1391640mD12 = (C1391640mD1) next;
                if (c1391640mD12.LJ.LIZ && c1391640mD12.LIZ.getChildEffects().isEmpty() && !Intrinsics.areEqual(c1391640mD12.LIZ.getName(), "无") && c1391640mD12.LIZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        final C1391640mD1 c1391640mD13 = (C1391640mD1) next;
        if (c1391640mD13 != null) {
            LIZJ(c1391640mD13);
            if (this.LJIILIIL) {
                this.LJIILIIL = false;
                TimonTransmit.android_view_View_postDelayed(this.LIZ, new Runnable() { // from class: X.0mB8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1390320mAt c1390320mAt = this.a.LJI;
                        RecyclerView recyclerView2 = null;
                        if (c1390320mAt == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("beautyListView");
                            c1390320mAt = null;
                        }
                        C1391640mD1 data2 = c1391640mD13;
                        c1390320mAt.getClass();
                        Intrinsics.checkNotNullParameter(data2, "data");
                        int iIndexOf = ((ArrayList) ((C1390600mBL) c1390320mAt.LJI.getValue()).d).indexOf(data2);
                        RecyclerView recyclerView3 = c1390320mAt.LIZLLL;
                        if (recyclerView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("topRecyclerview");
                        } else {
                            recyclerView2 = recyclerView3;
                        }
                        int i = iIndexOf + 2;
                        if (i < ((ArrayList) ((C1390600mBL) c1390320mAt.LJI.getValue()).d).size()) {
                            iIndexOf = i;
                        }
                        recyclerView2.scrollToPosition(iIndexOf);
                    }
                }, 100L);
            }
        } else {
            C1390410mB2 c1390410mB2 = this.LJ;
            if (c1390410mB2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("beautySeekBar");
                c1390410mB2 = null;
            }
            View view = c1390410mB2.LIZJ;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view = null;
            }
            view.setVisibility(8);
            c1390410mB2.LIZIZ.LIZJ(false);
        }
        C1390320mAt c1390320mAt = this.LJI;
        if (c1390320mAt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyListView");
            c1390320mAt = null;
        }
        c1390320mAt.getClass();
        RecyclerView recyclerView2 = c1390320mAt.LIZLLL;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topRecyclerview");
            recyclerView2 = null;
        }
        recyclerView2.setVisibility(0);
        RecyclerView recyclerView3 = c1390320mAt.LJ;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childRecyclerView");
        } else {
            recyclerView = recyclerView3;
        }
        recyclerView.setVisibility(8);
        ((C1390600mBL) c1390320mAt.LJI.getValue()).LLLLIL(data.LIZJ);
        ArrayList arrayList = new ArrayList();
        List<C1391640mD1> list = data.LIZJ;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            C1391640mD1 c1391640mD14 = (C1391640mD1) obj;
            if (c1391640mD14.LJIILL() || c1391640mD14.LJIIZILJ()) {
                arrayList2.add(obj);
            }
        }
        int size = arrayList2.size();
        c1390320mAt.LJFF = size;
        arrayList.add(TuplesKt.to(Integer.valueOf(size - 1), Unit.INSTANCE));
        ((AbstractC1021160cZT) c1390320mAt.LJIIIIZZ.getValue()).LLLLLJIL(arrayList);
    }

    public InfiniBeautyPanelView(ViewGroup container, InfiniBeautyContext beautyContext, C1390370mAy beautyViewAction) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(beautyContext, "beautyContext");
        Intrinsics.checkNotNullParameter(beautyViewAction, "beautyViewAction");
        this.LIZ = container;
        this.LIZIZ = beautyContext;
        this.LIZJ = beautyViewAction;
        this.LJII = C1390520mBD.LIZ;
        this.LJIILIIL = true;
        beautyContext.LIZIZ(new ALambdaS913S0100000_29(this, 668));
    }
}
