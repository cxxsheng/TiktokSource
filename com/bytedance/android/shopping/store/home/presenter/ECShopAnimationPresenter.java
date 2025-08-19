package com.bytedance.android.shopping.store.home.presenter;

import X.C0DU9;
import X.C602770Ndo;
import Y.AObjectS11S0500000_14;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.home.presenter.ECShopAnimationPresenter;
import com.bytedance.android.shopping.store.home.view.ECShopMarqueeTextView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECShopAnimationPresenter extends ECShopBasePresenter implements ByteXGenericLifecycleObserver {
    public final Lazy r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f7223t;
    public int u;
    public int v;
    public int w;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopAnimationPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 378));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 42), false);
    }

    public final ImageView R0(View view) {
        view.setAlpha(1.0f);
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            return null;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        ImageView imageView = new ImageView(view.getContext());
        imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, view.getLayoutParams());
        imageView.setClickable(false);
        U0(imageView, view);
        imageView.setVisibility(8);
        this.s = true;
        return imageView;
    }

    public final Pair<ECShopMarqueeTextView, View> S0(ECShopMarqueeTextView eCShopMarqueeTextView) {
        Intrinsics.checkNotNullParameter(eCShopMarqueeTextView, "<this>");
        Context context = eCShopMarqueeTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECShopMarqueeTextView eCShopMarqueeTextView2 = new ECShopMarqueeTextView(context, null, 4, 0);
        eCShopMarqueeTextView2.setText(eCShopMarqueeTextView.getText());
        eCShopMarqueeTextView2.setTextSize(0, eCShopMarqueeTextView.getTextSize());
        eCShopMarqueeTextView2.setTextColor(eCShopMarqueeTextView.getCurrentTextColor());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCShopMarqueeTextView2, eCShopMarqueeTextView.getLayoutParams());
        eCShopMarqueeTextView2.setClickable(false);
        eCShopMarqueeTextView2.setTypeface(Typeface.DEFAULT_BOLD);
        RelativeLayout relativeLayout = new RelativeLayout(eCShopMarqueeTextView.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new ViewGroup.LayoutParams(-2, -2));
        relativeLayout.addView(eCShopMarqueeTextView2);
        U0(relativeLayout, eCShopMarqueeTextView);
        relativeLayout.setVisibility(8);
        return new Pair<>(eCShopMarqueeTextView2, relativeLayout);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, android.widget.ImageView] */
    public final void M0(View view, View view2) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C602770Ndo c602770Ndo = new C602770Ndo(view, view2);
        objectRef.element = R0(view);
        d0().y1.LIZIZ(i0(), new AObjectS11S0500000_14(this, view, objectRef, c602770Ndo, view2, 1), false);
        d0().C1.LIZIZ(i0(), new AObjectS152S0100000_14(c602770Ndo, 40), false);
    }

    public final void U0(View view, View view2) {
        ((ViewGroup) this.r.getValue()).addView(view);
        view.setX(C0DU9.LIZJ(view2)[0]);
        view.setY(C0DU9.LIZJ(view2)[1]);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, X.0Ndo] */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
    public final void Q0(final ECShopMarqueeTextView eCShopMarqueeTextView, final ECShopMarqueeTextView eCShopMarqueeTextView2) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = new C602770Ndo(eCShopMarqueeTextView, eCShopMarqueeTextView2);
        Pair<ECShopMarqueeTextView, View> pairS0 = S0(eCShopMarqueeTextView);
        objectRef.element = pairS0.getFirst();
        objectRef2.element = pairS0.getSecond();
        d0().y1.LIZIZ(i0(), new Observer() { // from class: X.0Ndn
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                boolean z;
                float fFloatValue;
                Float f = (Float) obj;
                C598120NRf c598120NRf = this.a.d0().W;
                if (c598120NRf != null && c598120NRf.LJII()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && !this.a.f0()) {
                    if (Intrinsics.areEqual(f, 0.0f)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.a.r.getValue(), objectRef2.element);
                        Pair<ECShopMarqueeTextView, View> pairS02 = this.a.S0(eCShopMarqueeTextView);
                        objectRef.element = (T) pairS02.getFirst();
                        objectRef2.element = (T) pairS02.getSecond();
                        objectRef3.element.LIZ();
                        eCShopMarqueeTextView.setAlpha(1.0f);
                        View view = objectRef2.element;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        View view2 = objectRef2.element;
                        if (view2 != null) {
                            Ref.ObjectRef<C602770Ndo> objectRef4 = objectRef3;
                            C0DU9.LJIIIIZZ(view2, objectRef4.element.LJ);
                            C0DU9.LIZLLL(view2, objectRef4.element.LJFF);
                            view2.setX(objectRef4.element.LJIIIIZZ);
                            view2.setY(objectRef4.element.LJIIIZ);
                        }
                        this.a.v = 0;
                        eCShopMarqueeTextView.LJJ();
                        return;
                    }
                    if (Intrinsics.areEqual(f, 1.0f)) {
                        View view3 = objectRef2.element;
                        if (view3 != null) {
                            Ref.ObjectRef<C602770Ndo> objectRef5 = objectRef3;
                            C0DU9.LJIIIIZZ(view3, objectRef5.element.LJI);
                            C0DU9.LIZLLL(view3, objectRef5.element.LJII);
                            view3.setX(objectRef5.element.LJIIJ - (view3.getWidth() / 2));
                            view3.setY(objectRef5.element.LJIIJJI + (view3.getHeight() / 2));
                        }
                        eCShopMarqueeTextView2.setAlpha(1.0f);
                        this.a.v = 1;
                        final Ref.ObjectRef<View> objectRef6 = objectRef2;
                        View view4 = objectRef6.element;
                        if (view4 == null) {
                            return;
                        }
                        final ECShopMarqueeTextView eCShopMarqueeTextView3 = eCShopMarqueeTextView2;
                        TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.0Ndp
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                View view5 = objectRef6.element;
                                if (view5 != null) {
                                    view5.setVisibility(8);
                                }
                                eCShopMarqueeTextView3.LJJ();
                            }
                        });
                        return;
                    }
                    ECShopAnimationPresenter eCShopAnimationPresenter = this.a;
                    int i = eCShopAnimationPresenter.v;
                    if (i == 0) {
                        eCShopAnimationPresenter.w = 0;
                        intRef.element = eCShopAnimationPresenter.f7223t;
                    } else if (i == 1) {
                        intRef.element = eCShopAnimationPresenter.u;
                        eCShopAnimationPresenter.w = 1;
                    }
                    eCShopAnimationPresenter.v = 2;
                    eCShopMarqueeTextView.LJIL();
                    eCShopMarqueeTextView2.LJIL();
                    eCShopMarqueeTextView2.setAlpha(0.0f);
                    eCShopMarqueeTextView.setAlpha(0.0f);
                    View view5 = objectRef2.element;
                    if (view5 != null) {
                        view5.setVisibility(0);
                    }
                    View view6 = objectRef2.element;
                    if (view6 == null) {
                        return;
                    }
                    Ref.ObjectRef<C602770Ndo> objectRef7 = objectRef3;
                    Ref.ObjectRef<ECShopMarqueeTextView> objectRef8 = objectRef;
                    ECShopAnimationPresenter eCShopAnimationPresenter2 = this.a;
                    Ref.IntRef intRef2 = intRef;
                    C602770Ndo c602770Ndo = objectRef7.element;
                    int i2 = c602770Ndo.LJI;
                    int i3 = c602770Ndo.LJ;
                    int i4 = c602770Ndo.LJII - c602770Ndo.LJFF;
                    int i5 = c602770Ndo.LJIIJ - c602770Ndo.LJIIIIZZ;
                    int i6 = c602770Ndo.LJIIJJI - c602770Ndo.LJIIIZ;
                    Intrinsics.checkNotNull(f);
                    int iFloatValue = i3 + ((int) ((i2 - i3) * f.floatValue()));
                    int iFloatValue2 = objectRef7.element.LJFF + ((int) (i4 * f.floatValue()));
                    C0DU9.LJIIIIZZ(view6, iFloatValue);
                    C0DU9.LIZLLL(view6, iFloatValue2);
                    C602770Ndo c602770Ndo2 = objectRef7.element;
                    float f2 = c602770Ndo2.LJIIL;
                    float fFloatValue2 = f2 + ((c602770Ndo2.LJIILIIL - f2) * f.floatValue());
                    ECShopMarqueeTextView eCShopMarqueeTextView4 = objectRef8.element;
                    if (eCShopMarqueeTextView4 != null) {
                        eCShopMarqueeTextView4.setTextSize(0, fFloatValue2);
                    }
                    float fFloatValue3 = (objectRef7.element.LJIIIIZZ + (i5 * f.floatValue())) - (iFloatValue / 2);
                    float fFloatValue4 = objectRef7.element.LJIIIZ + (i6 * f.floatValue()) + (iFloatValue2 / 2);
                    view6.setX(fFloatValue3);
                    view6.setY(fFloatValue4);
                    if (eCShopAnimationPresenter2.w == 0) {
                        fFloatValue = (-intRef2.element) * (1 - f.floatValue());
                    } else {
                        fFloatValue = (-intRef2.element) * f.floatValue();
                    }
                    ECShopMarqueeTextView eCShopMarqueeTextView5 = objectRef8.element;
                    if (eCShopMarqueeTextView5 == null) {
                        return;
                    }
                    C333070Cus.LIZJ(eCShopMarqueeTextView5, (int) fFloatValue);
                    return;
                }
                eCShopMarqueeTextView.setVisibility(0);
                eCShopMarqueeTextView.setAlpha(1.0f);
                View view7 = objectRef2.element;
                if (view7 == null) {
                    return;
                }
                view7.setVisibility(8);
            }
        }, false);
        d0().C1.LIZIZ(i0(), new AObjectS152S0100000_14(objectRef3, 41), false);
    }
}
