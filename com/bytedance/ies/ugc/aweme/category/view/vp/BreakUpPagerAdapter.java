package com.bytedance.ies.ugc.aweme.category.view.vp;

import X.AbstractC1663970tIG;
import X.AbstractC1664180tIb;
import X.C1664140tIX;
import android.os.Handler;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class BreakUpPagerAdapter<VH extends AbstractC1664180tIb> extends AbstractC1663970tIG<VH> {
    public final boolean a;
    public boolean b;
    public final SparseArray<LinkedList<VH>> c = new SparseArray<>(1);
    public final LinkedList<Runnable> d = new LinkedList<>();
    public final Lazy e = LazyKt__LazyJVMKt.lazy((BreakUpPagerAdapter$handler$2) new Function0<Handler>() { // from class: com.bytedance.ies.ugc.aweme.category.view.vp.BreakUpPagerAdapter$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "BreakUpPagerAdapter$handler$2_invoke");
            return transmitHandler;
        }
    });

    public BreakUpPagerAdapter(boolean z) {
        this.a = z;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        return new C1664140tIX(this, container, i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(obj, "obj");
        VH vh = ((C1664140tIX) obj).LIZLLL;
        if (vh != null && view == vh.a) {
            return true;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        C1664140tIX c1664140tIX = (C1664140tIX) obj;
        Runnable runnable = c1664140tIX.LJ;
        if (runnable != null) {
            c1664140tIX.LJ = null;
            QmiHandler.removeCallbacks2((Handler) c1664140tIX.LIZ.e.getValue(), runnable);
            c1664140tIX.LIZ.d.remove(runnable);
        }
        VH vh = c1664140tIX.LIZLLL;
        if (vh != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1664140tIX.LIZIZ, vh.a);
            c1664140tIX.LIZ.LJJIIJ(vh);
            int i2 = vh.b;
            LinkedList<VH> linkedList = c1664140tIX.LIZ.c.get(i2);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
                c1664140tIX.LIZ.c.put(i2, linkedList);
            }
            linkedList.push(vh);
        }
    }
}
