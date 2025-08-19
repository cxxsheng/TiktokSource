package com.bytedance.dux.indicator;

import O.O;
import X.C0XNL;
import X.C1ECR;
import X.C1EI9;
import X.C2277081Dxn;
import X.C2281741ECr;
import X.C2281761ECt;
import X.InterfaceC2277071Dxm;
import X.InterfaceC2281771ECu;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.indicator.DuxBaseIndicator;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS71S0001000_25;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public abstract class DuxBaseIndicator extends FrameLayout {
    public boolean a;
    public final String b;
    public final ArrayList<View> c;
    public float d;
    public float e;
    public int f;
    public float g;
    public boolean h;
    public int i;
    public float j;
    public InterfaceC2281771ECu k;
    public InterfaceC2277071Dxm l;

    public abstract void LIZ(int i);

    public abstract C2281761ECt LIZIZ();

    public abstract void LIZLLL(int i);

    public abstract void LJII();

    public abstract C2281741ECr getCustom();

    public final boolean getDotsClickable() {
        return this.h;
    }

    public final int getDotsColor() {
        return this.f;
    }

    public final float getDotsCornerRadius() {
        return this.g;
    }

    public final float getDotsSize() {
        return this.d;
    }

    public final float getDotsSpacing() {
        return this.e;
    }

    public final int getDotsStrokeColor() {
        return this.i;
    }

    public final float getDotsStrokeWidth() {
        return this.j;
    }

    public final boolean getLimitLargeFontScale() {
        return this.a;
    }

    public final InterfaceC2281771ECu getPager() {
        return this.k;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LJ();
    }

    /* renamed from: com.bytedance.dux.indicator.DuxBaseIndicator$setViewPager$2, reason: invalid class name */
    public static final class AnonymousClass2 extends DataSetObserver implements InterfaceC2277071Dxm {
        public final /* synthetic */ ViewPager LIZIZ;

        @Override // X.InterfaceC2277071Dxm
        public final Function1<InterfaceC2277071Dxm, Unit> LIZ() {
            return new ALambdaS933S0100000_49(this.LIZIZ, 130);
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            super.onChanged();
            DuxBaseIndicator.this.LJ();
        }

        public AnonymousClass2(ViewPager viewPager) {
            this.LIZIZ = viewPager;
        }
    }

    /* renamed from: com.bytedance.dux.indicator.DuxBaseIndicator$setViewPager2$2, reason: invalid class name and case insensitive filesystem */
    public final class C2428622 extends RecyclerView.AdapterDataObserver implements InterfaceC2277071Dxm {
        public final /* synthetic */ ViewPager2 LIZIZ;

        @Override // X.InterfaceC2277071Dxm
        public final Function1<InterfaceC2277071Dxm, Unit> LIZ() {
            return new ALambdaS933S0100000_49(this.LIZIZ, 131);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            super.onChanged();
            DuxBaseIndicator.this.LJ();
        }

        public C2428622(ViewPager2 viewPager2) {
            this.LIZIZ = viewPager2;
        }
    }

    public final void LJ() {
        if (this.k == null) {
            return;
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1ECs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuxBaseIndicator duxBaseIndicator = this.a;
                if (duxBaseIndicator.k != null) {
                    int size = duxBaseIndicator.c.size();
                    InterfaceC2281771ECu interfaceC2281771ECu = duxBaseIndicator.k;
                    Intrinsics.checkNotNull(interfaceC2281771ECu);
                    if (size < interfaceC2281771ECu.getCount()) {
                        InterfaceC2281771ECu interfaceC2281771ECu2 = duxBaseIndicator.k;
                        Intrinsics.checkNotNull(interfaceC2281771ECu2);
                        int count = interfaceC2281771ECu2.getCount() - duxBaseIndicator.c.size();
                        int size2 = duxBaseIndicator.c.size();
                        for (int i = 0; i < count; i++) {
                            duxBaseIndicator.LIZ(i + size2);
                        }
                    } else {
                        int size3 = duxBaseIndicator.c.size();
                        InterfaceC2281771ECu interfaceC2281771ECu3 = duxBaseIndicator.k;
                        Intrinsics.checkNotNull(interfaceC2281771ECu3);
                        if (size3 > interfaceC2281771ECu3.getCount()) {
                            int size4 = duxBaseIndicator.c.size();
                            InterfaceC2281771ECu interfaceC2281771ECu4 = duxBaseIndicator.k;
                            Intrinsics.checkNotNull(interfaceC2281771ECu4);
                            int count2 = size4 - interfaceC2281771ECu4.getCount();
                            duxBaseIndicator.c.size();
                            for (int i2 = 0; i2 < count2; i2++) {
                                duxBaseIndicator.LJII();
                            }
                        }
                    }
                }
                this.a.LJFF();
                this.a.LJI();
                DuxBaseIndicator duxBaseIndicator2 = this.a;
                InterfaceC2281771ECu interfaceC2281771ECu5 = duxBaseIndicator2.k;
                if (interfaceC2281771ECu5 != null) {
                    Intrinsics.checkNotNull(interfaceC2281771ECu5);
                    if (interfaceC2281771ECu5.LIZ()) {
                        InterfaceC2281771ECu interfaceC2281771ECu6 = duxBaseIndicator2.k;
                        Intrinsics.checkNotNull(interfaceC2281771ECu6);
                        interfaceC2281771ECu6.LIZIZ();
                        C2281761ECt c2281761ECtLIZIZ = duxBaseIndicator2.LIZIZ();
                        InterfaceC2281771ECu interfaceC2281771ECu7 = duxBaseIndicator2.k;
                        Intrinsics.checkNotNull(interfaceC2281771ECu7);
                        interfaceC2281771ECu7.LIZJ(c2281761ECtLIZIZ);
                        InterfaceC2281771ECu interfaceC2281771ECu8 = duxBaseIndicator2.k;
                        Intrinsics.checkNotNull(interfaceC2281771ECu8);
                        c2281761ECtLIZIZ.LIZJ(0.0f, interfaceC2281771ECu8.getCurrentItem());
                    }
                }
                InterfaceC2281771ECu pager = this.a.getPager();
                if (pager != null && pager.getCount() == 1) {
                    ViewExtensionsKt.LJII(this.a);
                } else {
                    ViewExtensionsKt.LJIIIIZZ(this.a);
                }
            }
        });
    }

    public final void LJFF() {
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            LIZLLL(i);
        }
    }

    public final void LJI() {
        InterfaceC2281771ECu interfaceC2281771ECu = this.k;
        if (interfaceC2281771ECu == null) {
            return;
        }
        Intrinsics.checkNotNull(interfaceC2281771ECu);
        int count = interfaceC2281771ECu.getCount();
        for (int i = 0; i < count; i++) {
            InterfaceC2281771ECu interfaceC2281771ECu2 = this.k;
            Intrinsics.checkNotNull(interfaceC2281771ECu2);
            if (i != interfaceC2281771ECu2.getCurrentItem()) {
                View view = this.c.get(i);
                Intrinsics.checkNotNullExpressionValue(view, "get(...)");
                IndicatorExternalsKt.LIZ(view, (int) this.d);
            }
        }
    }

    public final void setDotsClickable(boolean z) {
        this.h = z;
    }

    public final void setLimitLargeFontScale(boolean z) {
        this.a = z;
    }

    public final void setDotsColor(int i) {
        if (this.f != i) {
            this.f = i;
            LJFF();
        }
    }

    public final void setDotsCornerRadius(float f) {
        if (this.g != f) {
            this.g = f;
            LJFF();
        }
    }

    public final void setDotsStrokeColor(int i) {
        if (this.i != i) {
            this.i = i;
            LJFF();
        }
    }

    public final void setDotsStrokeWidth(float f) {
        if (this.j != f) {
            this.j = f;
            LJFF();
        }
    }

    public final void setPager(InterfaceC2281771ECu interfaceC2281771ECu) {
        InterfaceC2281771ECu interfaceC2281771ECu2 = this.k;
        if (interfaceC2281771ECu2 != null) {
            Intrinsics.checkNotNull(interfaceC2281771ECu2);
            interfaceC2281771ECu2.LIZIZ();
        }
        this.k = interfaceC2281771ECu;
    }

    private final void setPagerDataSetObserver(InterfaceC2277071Dxm interfaceC2277071Dxm) {
        InterfaceC2277071Dxm interfaceC2277071Dxm2 = this.l;
        if (interfaceC2277071Dxm2 != null) {
            Intrinsics.checkNotNull(interfaceC2277071Dxm2);
            Function1<InterfaceC2277071Dxm, Unit> function1LIZ = interfaceC2277071Dxm2.LIZ();
            InterfaceC2277071Dxm interfaceC2277071Dxm3 = this.l;
            Intrinsics.checkNotNull(interfaceC2277071Dxm3);
            function1LIZ.invoke(interfaceC2277071Dxm3);
        }
        this.l = interfaceC2277071Dxm;
    }

    public final void setDotsSize(float f) {
        if (this.d != f) {
            this.d = f;
            setDotsCornerRadius(f / 2);
            LJI();
        }
    }

    @Deprecated(message = "需要 pageCount, 否则搭配banner的无限横划时可能出错", replaceWith = @ReplaceWith(expression = "setViewPager(ViewPager, Int) or setViewPager(ViewPager, () -> Int)", imports = {}))
    public final void setViewPager(ViewPager viewPager) {
        int count;
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        PagerAdapter adapter = viewPager.getAdapter();
        if (adapter != null) {
            count = adapter.getCount();
        } else {
            count = 1;
        }
        setViewPager(viewPager, count);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.du.ind1.DuxBaseIndicator", "com_bytedance_dux_indicator_DuxBaseIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDotsSpacing(float f) {
        if (this.e != f) {
            this.e = f;
            InterfaceC2281771ECu interfaceC2281771ECu = this.k;
            if (interfaceC2281771ECu != null) {
                Intrinsics.checkNotNull(interfaceC2281771ECu);
                int currentItem = interfaceC2281771ECu.getCurrentItem();
                for (int i = 0; i < currentItem; i++) {
                    View view = this.c.get(i);
                    Intrinsics.checkNotNullExpressionValue(view, "get(...)");
                    IndicatorExternalsKt.setHorizontalMargin(view, (int) this.e);
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxBaseIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setViewPager(ViewPager viewPager, int i) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        LJIIIIZZ(viewPager, new ALambdaS71S0001000_25(i, 0));
    }

    public final int LIZJ(int i, int i2) {
        try {
            i %= i2;
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.ind1.DuxBaseIndicator", "mod", "java/lang/Exception", ProfileManager.VERSION);
            if (e instanceof ArithmeticException) {
                C1EI9.LIZIZ(this.b, O.C("不要乱除0呀 ", e.getMessage()), e);
                return i;
            }
            C1EI9.LIZIZ(this.b, "抓住了一个Exception并ignore", e);
            return i;
        }
    }

    public final void LJIIIIZZ(ViewPager viewPager, Function0<Integer> pageCount) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(pageCount, "pageCount");
        if (viewPager.getAdapter() != null) {
            setPagerDataSetObserver(new AnonymousClass2(viewPager));
            PagerAdapter adapter = viewPager.getAdapter();
            Intrinsics.checkNotNull(adapter);
            Object obj = this.l;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.database.DataSetObserver");
            adapter.registerDataSetObserver((DataSetObserver) obj);
            setPager(new C1ECR(viewPager, this, pageCount));
            LJ();
            return;
        }
        throw new IllegalStateException("Set an adapter to the view pager before initializing the dots indicator ~");
    }

    public final void setViewPager2(ViewPager2 viewPager, int i) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        ALambdaS71S0001000_25 aLambdaS71S0001000_25 = new ALambdaS71S0001000_25(i, 1);
        if (viewPager.getAdapter() != null) {
            setPagerDataSetObserver(new C2428622(viewPager));
            RecyclerView.Adapter adapter = viewPager.getAdapter();
            Intrinsics.checkNotNull(adapter);
            Object obj = this.l;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.AdapterDataObserver");
            adapter.registerAdapterDataObserver((RecyclerView.AdapterDataObserver) obj);
            setPager(new C2277081Dxn(viewPager, this, aLambdaS71S0001000_25));
            LJ();
            return;
        }
        throw new IllegalStateException("Set an adapter to the view pager before initializing the dots indicator ~");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxBaseIndicator(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        this.b = "DuxBaseIndicator";
        this.c = new ArrayList<>();
        this.d = getCustom().LIZ;
        this.e = getCustom().LIZIZ;
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156);
        float f = 2;
        this.g = this.d / f;
        this.h = true;
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.LineReverse2);
        float f2 = (float) 0.5d;
        this.j = TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04085e});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.a = typedArrayObtainStyledAttributes.getBoolean(0, this.a);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, getCustom().LIZJ);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
            setDotsSize(typedArrayObtainStyledAttributes2.getDimension(getCustom().LIZLLL, getCustom().LIZ));
            setDotsSpacing(typedArrayObtainStyledAttributes2.getDimension(getCustom().LJ, getCustom().LIZIZ));
            setDotsColor(typedArrayObtainStyledAttributes2.getColor(getCustom().LJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156)));
            setDotsCornerRadius(typedArrayObtainStyledAttributes2.getDimension(getCustom().LJI, this.d / f));
            this.h = typedArrayObtainStyledAttributes2.getBoolean(getCustom().LJII, true);
            setDotsStrokeColor(typedArrayObtainStyledAttributes2.getColor(getCustom().LJIIIIZZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.LineReverse2)));
            setDotsStrokeWidth(typedArrayObtainStyledAttributes2.getDimension(getCustom().LJIIIZ, TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            typedArrayObtainStyledAttributes2.recycle();
        }
    }
}
