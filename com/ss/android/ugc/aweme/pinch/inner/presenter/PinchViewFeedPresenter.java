package com.ss.android.ugc.aweme.pinch.inner.presenter;

import X.AbstractC1072510duI;
import X.C1093580eSH;
import X.C1658270t94;
import X.C1658410t9I;
import X.InterfaceC1658360t9D;
import X.InterfaceC1673860tYD;
import Y.AObjectS170S0100000_33;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.pinch.experiment.PinchEnableSlideExp;
import com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PinchViewFeedPresenter extends AbstractC1072510duI {
    public View k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f11570m;
    public final Lazy n;

    @Override // X.AbstractC1072510duI
    public final void LJIILJJIL() {
        View viewInvoke;
        VideoPinchUtil videoPinchUtil;
        Function0<? extends View> function0;
        Function0<? extends View> function02;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PinchViewFeedPresenter onBind():");
        C1658270t94 c1658270t94 = this.b;
        View viewInvoke2 = null;
        if (c1658270t94 != null && (function02 = c1658270t94.LJIIIIZZ) != null) {
            viewInvoke = function02.invoke();
        } else {
            viewInvoke = null;
        }
        sb.append(viewInvoke);
        StringBuilderCache.release(sb);
        C1658270t94 c1658270t942 = this.b;
        if (c1658270t942 != null && (function0 = c1658270t942.LJIIIIZZ) != null) {
            viewInvoke2 = function0.invoke();
        }
        this.k = viewInvoke2;
        if (LJIIZILJ() && (videoPinchUtil = this.c) != null) {
            videoPinchUtil.LJJIJIIJIL(this.k);
        }
    }

    @Override // X.AbstractC1072510duI
    public final void LJIIJJI() {
        Fragment fragment;
        C1658410t9I c1658410t9I;
        Fragment fragment2;
        Fragment fragment3;
        Fragment fragment4;
        InterfaceC1658360t9D interfaceC1658360t9D = this.g;
        Fragment fragment5 = null;
        if (interfaceC1658360t9D != null) {
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null) {
                fragment4 = c1658270t94.LIZIZ;
            } else {
                fragment4 = null;
            }
            interfaceC1658360t9D.FR0(fragment4, new AObjectS170S0100000_33(this, 333));
        }
        InterfaceC1658360t9D interfaceC1658360t9D2 = this.g;
        if (interfaceC1658360t9D2 != null) {
            C1658270t94 c1658270t942 = this.b;
            if (c1658270t942 != null) {
                fragment3 = c1658270t942.LIZIZ;
            } else {
                fragment3 = null;
            }
            interfaceC1658360t9D2.nG(fragment3, new AObjectS170S0100000_33(this, 334));
        }
        if (PinchEnableSlideExp.LIZ() && (c1658410t9I = this.f) != null) {
            C1658270t94 c1658270t943 = this.b;
            if (c1658270t943 != null) {
                fragment2 = c1658270t943.LIZIZ;
            } else {
                fragment2 = null;
            }
            c1658410t9I.V30(fragment2, new AObjectS170S0100000_33(this, 339));
        }
        if (!LJIIZILJ()) {
            return;
        }
        C1658410t9I c1658410t9I2 = this.f;
        if (c1658410t9I2 != null) {
            C1658270t94 c1658270t944 = this.b;
            if (c1658270t944 != null) {
                fragment = c1658270t944.LIZIZ;
            } else {
                fragment = null;
            }
            AObjectS170S0100000_33 aObjectS170S0100000_33 = new AObjectS170S0100000_33(this, 335);
            if (fragment != null) {
                c1658410t9I2.f3574m.observe(fragment, aObjectS170S0100000_33);
            }
        }
        C1658410t9I c1658410t9I3 = this.f;
        if (c1658410t9I3 != null) {
            C1658270t94 c1658270t945 = this.b;
            if (c1658270t945 != null) {
                fragment5 = c1658270t945.LIZIZ;
            }
            c1658410t9I3.KC(fragment5, new AObjectS170S0100000_33(this, 336));
        }
    }

    public final boolean LJIIZILJ() {
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        VideoPinchUtil videoPinchUtil;
        C1658270t94 c1658270t94;
        if (this.c != null && VideoPinchUtil.LJJ(this.k)) {
            return true;
        }
        if ((this.k instanceof ImageView) && (c1658270t94 = this.b) != null && Intrinsics.areEqual(c1658270t94.LJIJJ, Boolean.TRUE)) {
            return true;
        }
        String str = null;
        if (this.k instanceof ImageView) {
            MemoriesAweme.Companion companion = MemoriesAweme.Companion;
            C1658270t94 c1658270t942 = this.b;
            if (c1658270t942 != null) {
                aweme3 = c1658270t942.LJII;
            } else {
                aweme3 = null;
            }
            if (companion.isSubStory(aweme3) && (videoPinchUtil = this.c) != null) {
                videoPinchUtil.LJJIJIIJIL(this.k);
            }
        }
        if (this.k instanceof FrameLayout) {
            C1658270t94 c1658270t943 = this.b;
            if (c1658270t943 != null && (aweme2 = c1658270t943.LJII) != null && MusicCardExtKt.LIZIZ(aweme2)) {
                return true;
            }
            InterfaceC1673860tYD interfaceC1673860tYDLIZIZ = C1093580eSH.LIZIZ.LIZIZ();
            C1658270t94 c1658270t944 = this.b;
            if (c1658270t944 != null) {
                aweme = c1658270t944.LJII;
                str = c1658270t944.LJ;
            } else {
                aweme = null;
            }
            if (interfaceC1673860tYDLIZIZ.LJIIIIZZ(aweme, str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchViewFeedPresenter(View rootView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 873));
    }
}
