package com.ss.android.ugc.aweme.pinch.inner.presenter;

import X.AbstractC1072510duI;
import X.C1658270t94;
import X.C1658410t9I;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pinch.ui.ImageCanvasView;
import com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PinchViewImagePresenter extends AbstractC1072510duI {
    public View k;
    public final Lazy l;

    @Override // X.AbstractC1072510duI
    public final void LJIILLIIL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.image_view);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationX(0.0f);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationY(0.0f);
        LJIIZILJ(false);
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILJJIL() {
        View viewInvoke;
        Aweme aweme;
        String str;
        Function0<? extends View> function0;
        C1658270t94 c1658270t94 = this.b;
        View view = null;
        if (c1658270t94 != null && (function0 = c1658270t94.LJIIIIZZ) != null) {
            viewInvoke = function0.invoke();
        } else {
            viewInvoke = null;
        }
        this.k = viewInvoke;
        MemoriesAweme.Companion companion = MemoriesAweme.Companion;
        C1658270t94 c1658270t942 = this.b;
        if (c1658270t942 != null) {
            aweme = c1658270t942.LJII;
        } else {
            aweme = null;
        }
        if (!companion.isSubStory(aweme)) {
            C1658270t94 c1658270t943 = this.b;
            if (c1658270t943 == null || !Intrinsics.areEqual(c1658270t943.LJIJJ, Boolean.TRUE)) {
                C1658270t94 c1658270t944 = this.b;
                if (c1658270t944 != null) {
                    str = c1658270t944.LJ;
                } else {
                    str = null;
                }
                if (!TextUtils.equals(str, "livesdk_co_play")) {
                    if (this.k instanceof ImageView) {
                        ImageCanvasView imageCanvasView = (ImageCanvasView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.image_view);
                        View view2 = this.k;
                        if (view2 instanceof ImageView) {
                            view = view2;
                        }
                        imageCanvasView.setImageView(view);
                        VideoPinchUtil videoPinchUtil = this.c;
                        if (videoPinchUtil != null) {
                            videoPinchUtil.LJJIIZI(imageCanvasView, this.a);
                        }
                        ViewGroup viewGroup = this.d;
                        if (viewGroup != null) {
                            viewGroup.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                        }
                        imageCanvasView.setVisibility(0);
                        VideoPinchUtil videoPinchUtil2 = this.c;
                        if (videoPinchUtil2 != null) {
                            videoPinchUtil2.LJJIJIL(imageCanvasView);
                        }
                        LJIIZILJ(true);
                    }
                    if (this.k instanceof FrameLayout) {
                        ImageCanvasView imageCanvasView2 = (ImageCanvasView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.image_view);
                        imageCanvasView2.setImageView(this.k);
                        VideoPinchUtil videoPinchUtil3 = this.c;
                        if (videoPinchUtil3 != null) {
                            videoPinchUtil3.LJJIIZI(imageCanvasView2, this.a);
                        }
                        ViewGroup viewGroup2 = this.d;
                        if (viewGroup2 != null) {
                            viewGroup2.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                        }
                        imageCanvasView2.setVisibility(0);
                        VideoPinchUtil videoPinchUtil4 = this.c;
                        if (videoPinchUtil4 != null) {
                            videoPinchUtil4.LJJIJIL(imageCanvasView2);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchViewImagePresenter(View rootView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 874));
    }

    public final void LJIIZILJ(boolean z) {
        Integer num;
        ViewGroup viewGroup;
        C1658270t94 c1658270t94 = this.b;
        Fragment fragment = null;
        if (c1658270t94 != null && (num = c1658270t94.LJJIJLIJ) != null) {
            if (z && (viewGroup = this.d) != null) {
                viewGroup.setBackgroundColor(num.intValue());
                return;
            }
            return;
        }
        if (z) {
            C1658410t9I c1658410t9I = this.f;
            if (c1658410t9I != null) {
                if (c1658270t94 != null) {
                    fragment = c1658270t94.LIZIZ;
                }
                c1658410t9I.TI0(fragment, (Observer) this.l.getValue());
                return;
            }
            return;
        }
        C1658410t9I c1658410t9I2 = this.f;
        if (c1658410t9I2 == null) {
            return;
        }
        c1658410t9I2.TM((Observer) this.l.getValue());
    }
}
