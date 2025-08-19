package com.ss.android.ugc.aweme.feed.utils;

import X.C1396740mLF;
import X.InterfaceC1381950lxO;
import android.view.View;
import android.view.ViewConfiguration;
import com.ss.android.ugc.aweme.specact.mesentra.PullExtendLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LongTouchListener implements View.OnTouchListener {
    public static final /* synthetic */ int p = 0;
    public final View a;
    public final int b;
    public final boolean c;
    public final Function1<View, Boolean> d;
    public float e;
    public float f;
    public final float g;
    public boolean h;
    public boolean i;
    public View.OnTouchListener j;
    public final boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10119m;
    public InterfaceC1381950lxO n;
    public final C1396740mLF o;

    public static PullExtendLayout LIZ(View view) {
        View view2 = null;
        if (view == null) {
            return null;
        }
        if (view instanceof PullExtendLayout) {
            return (PullExtendLayout) view;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            view2 = (View) parent;
        }
        return LIZ(view2);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0154  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r10, android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.utils.LongTouchListener.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LongTouchListener(View view, int i, boolean z, Function1<? super View, Boolean> enableLongClick) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(enableLongClick, "enableLongClick");
        this.a = view;
        this.b = i;
        this.c = z;
        this.d = enableLongClick;
        this.g = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.k = true;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 346));
        this.f10119m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 347));
        this.o = new C1396740mLF(this);
    }
}
