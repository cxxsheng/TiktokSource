package com.bytedance.android.window.shop.home.presenter;

import X.C0NP7;
import X.C357840Dtj;
import X.C612510NtW;
import X.C612640Ntj;
import Y.AConsumerS101S0100000_14;
import Y.AObjectS141S0100000_1;
import Y.AObjectS152S0100000_14;
import Y.AObjectS71S0200000_14;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.graphics.ColorUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.window.shop.home.presenter.AbsECWindowPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowDialogStyledBackgroundPresenter;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiFunction;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECWindowDialogStyledBackgroundPresenter extends AbsECWindowPresenter {
    public static final Pair<IntRange, Pair<Integer, Integer>>[] u = {new Pair<>(new IntRange(0, 60), new Pair(-10467277, -11061460)), new Pair<>(new IntRange(61, 180), new Pair(-12761035, -13747149)), new Pair<>(new IntRange(181, ReportExperiment.MASK_REPORT), new Pair(-14139034, -14340008)), new Pair<>(new IntRange(241, 300), new Pair(-14014906, -13094055)), new Pair<>(new IntRange(301, 360), new Pair(-10540229, -12116188))};
    public static final Pair<Integer, Integer> v = new Pair<>(-10592674, -10592674);
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 58));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 664));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 665));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 663));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 662));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7329m = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 658));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 659));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 660));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 661));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 657));
    public final float[][] r = new float[101][];
    public final float s = DimensUtilKt.getDpFloat(12);

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f7330t = new CompositeDisposable();

    public final SimpleDraweeView n0() {
        return (SimpleDraweeView) this.p.getValue();
    }

    public final FrameLayout o0() {
        return (FrameLayout) this.k.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        this.f7330t.clear();
        super.onUnBind();
    }

    public final SimpleDraweeView q0() {
        return (SimpleDraweeView) this.i.getValue();
    }

    public final View r0() {
        return (View) this.h.getValue();
    }

    public final synchronized float[] p0(float f) {
        int i;
        if (f <= 0.0f) {
            i = 0;
        } else if (f >= 1.0f) {
            i = 100;
        } else {
            i = (int) (100 * f);
        }
        float[] fArr = this.r[i];
        if (fArr != null) {
            return fArr;
        }
        float f2 = this.s * (1 - f);
        float[] fArrLIZIZ = C612510NtW.LIZIZ(f2, f2, 0.0f, 0.0f);
        this.r[i] = fArrLIZIZ;
        return fArrLIZIZ;
    }

    public static Pair m0(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            float[] fArr = new float[3];
            ECColorUtils.INSTANCE.getClass();
            Integer numLIZIZ = ECColorUtils.LIZIZ(str);
            if (numLIZIZ != null) {
                Color.colorToHSV(numLIZIZ.intValue(), fArr);
                int i = (int) fArr[0];
                float f = fArr[1];
                float f2 = fArr[2];
                float f3 = 100;
                if (f * f3 > 10.0f && f2 * f3 > 10.0f) {
                    Pair<IntRange, Pair<Integer, Integer>>[] pairArr = u;
                    int length = pairArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        Pair<IntRange, Pair<Integer, Integer>> pair = pairArr[i2];
                        IntRange first = pair.getFirst();
                        int first2 = first.getFirst();
                        if (i <= first.getLast() && first2 <= i) {
                            Pair<Integer, Integer> second = pair.getSecond();
                            if (second != null) {
                                return second;
                            }
                        } else {
                            i2++;
                        }
                    }
                    return v;
                }
                return v;
            }
            return v;
        }
        return v;
    }

    public final void k0(Observer<? super int[]> observer) {
        View viewR0 = r0();
        Integer numValueOf = Integer.valueOf(C357840Dtj.LIZIZ(88));
        int height = viewR0.getHeight();
        if (height <= 0) {
            if (numValueOf == null) {
                height = 0;
            } else {
                height = numValueOf.intValue();
            }
        }
        final float fLIZIZ = height / (C357840Dtj.LIZIZ(145) + height);
        final SimpleDraweeView simpleDraweeViewQ0 = q0();
        final float f = 0.0f;
        final Function1 function1 = null;
        a0().k.LIZIZ(d0(), new com.ss.android.ugc.aweme.compat.nullable.Observer(this) { // from class: X.0Ntm
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ECUrlModel eCUrlModel;
                String firstUrl;
                C609660Nov c609660Nov = ((C0NP7) obj).LIZJ;
                if (c609660Nov != null && (eCUrlModel = c609660Nov.LJI) != null && (firstUrl = eCUrlModel.getFirstUrl()) != null) {
                    SimpleDraweeView simpleDraweeView = simpleDraweeViewQ0;
                    final float f2 = f;
                    final float f3 = fLIZIZ;
                    final Function1<int[], Unit> function12 = function1;
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(firstUrl));
                    imageRequestBuilderNewBuilderWithSource.setPostprocessor(new BasePostprocessor(f2, f3, function12) { // from class: X.0wDi
                        public final float LIZ;
                        public final float LIZIZ;
                        public final Function1<int[], Unit> LIZJ;

                        @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                        public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
                            if (bitmap == null) {
                                CloseableReference<Bitmap> closeableReferenceProcess = super.process(bitmap, platformBitmapFactory);
                                Intrinsics.checkNotNullExpressionValue(closeableReferenceProcess, "process(...)");
                                return closeableReferenceProcess;
                            }
                            if (platformBitmapFactory == null) {
                                CloseableReference<Bitmap> closeableReferenceProcess2 = super.process(bitmap, (PlatformBitmapFactory) null);
                                Intrinsics.checkNotNullExpressionValue(closeableReferenceProcess2, "process(...)");
                                return closeableReferenceProcess2;
                            }
                            int height2 = (int) (this.LIZ * bitmap.getHeight());
                            CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(bitmap, 0, height2, bitmap.getWidth(), ((int) (this.LIZIZ * bitmap.getHeight())) - height2);
                            Function1<int[], Unit> function13 = this.LIZJ;
                            if (function13 != null) {
                                Bitmap bitmap2 = closeableReferenceCreateBitmap.get();
                                int[] iArr = new int[bitmap2.getWidth()];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap2, iArr, 0, bitmap2.getWidth(), 0, bitmap2.getHeight() - 1, bitmap2.getWidth(), 1);
                                function13.invoke(iArr);
                            }
                            CloseableReference<Bitmap> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
                            if (closeableReferenceCloneOrNull == null) {
                                CloseableReference<Bitmap> closeableReferenceProcess3 = super.process(bitmap, platformBitmapFactory);
                                Intrinsics.checkNotNullExpressionValue(closeableReferenceProcess3, "process(...)");
                                return closeableReferenceProcess3;
                            }
                            return closeableReferenceCloneOrNull;
                        }

                        {
                            this.LIZ = f2;
                            this.LIZIZ = f3;
                            this.LIZJ = function12;
                        }
                    });
                    simpleDraweeView.setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
                    return;
                }
                SimpleDraweeView simpleDraweeView2 = simpleDraweeViewQ0;
                final float f4 = f;
                final float f5 = fLIZIZ;
                final Function1<int[], Unit> function13 = function1;
                ImageRequestBuilder imageRequestBuilderNewBuilderWithResourceId = ImageRequestBuilder.newBuilderWithResourceId(R.drawable.__res_0x7f081b4c);
                DimensUtilKt.getDpFloat(475);
                int i = C612510NtW.LIZ;
                imageRequestBuilderNewBuilderWithResourceId.setPostprocessor(new BasePostprocessor(f4, f5, function13) { // from class: X.0wDi
                    public final float LIZ;
                    public final float LIZIZ;
                    public final Function1<int[], Unit> LIZJ;

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
                        if (bitmap == null) {
                            CloseableReference<Bitmap> closeableReferenceProcess = super.process(bitmap, platformBitmapFactory);
                            Intrinsics.checkNotNullExpressionValue(closeableReferenceProcess, "process(...)");
                            return closeableReferenceProcess;
                        }
                        if (platformBitmapFactory == null) {
                            CloseableReference<Bitmap> closeableReferenceProcess2 = super.process(bitmap, (PlatformBitmapFactory) null);
                            Intrinsics.checkNotNullExpressionValue(closeableReferenceProcess2, "process(...)");
                            return closeableReferenceProcess2;
                        }
                        int height2 = (int) (this.LIZ * bitmap.getHeight());
                        CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(bitmap, 0, height2, bitmap.getWidth(), ((int) (this.LIZIZ * bitmap.getHeight())) - height2);
                        Function1<int[], Unit> function132 = this.LIZJ;
                        if (function132 != null) {
                            Bitmap bitmap2 = closeableReferenceCreateBitmap.get();
                            int[] iArr = new int[bitmap2.getWidth()];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap2, iArr, 0, bitmap2.getWidth(), 0, bitmap2.getHeight() - 1, bitmap2.getWidth(), 1);
                            function132.invoke(iArr);
                        }
                        CloseableReference<Bitmap> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
                        if (closeableReferenceCloneOrNull == null) {
                            CloseableReference<Bitmap> closeableReferenceProcess3 = super.process(bitmap, platformBitmapFactory);
                            Intrinsics.checkNotNullExpressionValue(closeableReferenceProcess3, "process(...)");
                            return closeableReferenceProcess3;
                        }
                        return closeableReferenceCloneOrNull;
                    }

                    {
                        this.LIZ = f4;
                        this.LIZIZ = f5;
                        this.LIZJ = function13;
                    }
                });
                simpleDraweeView2.setImageRequest(imageRequestBuilderNewBuilderWithResourceId.build());
            }
        }, false);
        final SimpleDraweeView simpleDraweeViewN0 = n0();
        final ALambdaS898S0100000_14 aLambdaS898S0100000_14 = new ALambdaS898S0100000_14(observer, (Observer<? super int[]>) 434);
        final float f2 = 1.0f;
        a0().k.LIZIZ(d0(), new com.ss.android.ugc.aweme.compat.nullable.Observer(this) { // from class: X.0Ntm
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ECUrlModel eCUrlModel;
                String firstUrl;
                C609660Nov c609660Nov = ((C0NP7) obj).LIZJ;
                if (c609660Nov != null && (eCUrlModel = c609660Nov.LJI) != null && (firstUrl = eCUrlModel.getFirstUrl()) != null) {
                    SimpleDraweeView simpleDraweeView = simpleDraweeViewN0;
                    final float f22 = fLIZIZ;
                    final float f3 = f2;
                    final Function1 function12 = aLambdaS898S0100000_14;
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(firstUrl));
                    imageRequestBuilderNewBuilderWithSource.setPostprocessor(new BasePostprocessor(f22, f3, function12) { // from class: X.0wDi
                        public final float LIZ;
                        public final float LIZIZ;
                        public final Function1<int[], Unit> LIZJ;

                        @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                        public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
                            if (bitmap == null) {
                                CloseableReference<Bitmap> closeableReferenceProcess = super.process(bitmap, platformBitmapFactory);
                                Intrinsics.checkNotNullExpressionValue(closeableReferenceProcess, "process(...)");
                                return closeableReferenceProcess;
                            }
                            if (platformBitmapFactory == null) {
                                CloseableReference<Bitmap> closeableReferenceProcess2 = super.process(bitmap, (PlatformBitmapFactory) null);
                                Intrinsics.checkNotNullExpressionValue(closeableReferenceProcess2, "process(...)");
                                return closeableReferenceProcess2;
                            }
                            int height2 = (int) (this.LIZ * bitmap.getHeight());
                            CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(bitmap, 0, height2, bitmap.getWidth(), ((int) (this.LIZIZ * bitmap.getHeight())) - height2);
                            Function1<int[], Unit> function132 = this.LIZJ;
                            if (function132 != null) {
                                Bitmap bitmap2 = closeableReferenceCreateBitmap.get();
                                int[] iArr = new int[bitmap2.getWidth()];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap2, iArr, 0, bitmap2.getWidth(), 0, bitmap2.getHeight() - 1, bitmap2.getWidth(), 1);
                                function132.invoke(iArr);
                            }
                            CloseableReference<Bitmap> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
                            if (closeableReferenceCloneOrNull == null) {
                                CloseableReference<Bitmap> closeableReferenceProcess3 = super.process(bitmap, platformBitmapFactory);
                                Intrinsics.checkNotNullExpressionValue(closeableReferenceProcess3, "process(...)");
                                return closeableReferenceProcess3;
                            }
                            return closeableReferenceCloneOrNull;
                        }

                        {
                            this.LIZ = f22;
                            this.LIZIZ = f3;
                            this.LIZJ = function12;
                        }
                    });
                    simpleDraweeView.setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
                    return;
                }
                SimpleDraweeView simpleDraweeView2 = simpleDraweeViewN0;
                final float f4 = fLIZIZ;
                final float f5 = f2;
                final Function1 function13 = aLambdaS898S0100000_14;
                ImageRequestBuilder imageRequestBuilderNewBuilderWithResourceId = ImageRequestBuilder.newBuilderWithResourceId(R.drawable.__res_0x7f081b4c);
                DimensUtilKt.getDpFloat(475);
                int i = C612510NtW.LIZ;
                imageRequestBuilderNewBuilderWithResourceId.setPostprocessor(new BasePostprocessor(f4, f5, function13) { // from class: X.0wDi
                    public final float LIZ;
                    public final float LIZIZ;
                    public final Function1<int[], Unit> LIZJ;

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
                        if (bitmap == null) {
                            CloseableReference<Bitmap> closeableReferenceProcess = super.process(bitmap, platformBitmapFactory);
                            Intrinsics.checkNotNullExpressionValue(closeableReferenceProcess, "process(...)");
                            return closeableReferenceProcess;
                        }
                        if (platformBitmapFactory == null) {
                            CloseableReference<Bitmap> closeableReferenceProcess2 = super.process(bitmap, (PlatformBitmapFactory) null);
                            Intrinsics.checkNotNullExpressionValue(closeableReferenceProcess2, "process(...)");
                            return closeableReferenceProcess2;
                        }
                        int height2 = (int) (this.LIZ * bitmap.getHeight());
                        CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(bitmap, 0, height2, bitmap.getWidth(), ((int) (this.LIZIZ * bitmap.getHeight())) - height2);
                        Function1<int[], Unit> function132 = this.LIZJ;
                        if (function132 != null) {
                            Bitmap bitmap2 = closeableReferenceCreateBitmap.get();
                            int[] iArr = new int[bitmap2.getWidth()];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap2, iArr, 0, bitmap2.getWidth(), 0, bitmap2.getHeight() - 1, bitmap2.getWidth(), 1);
                            function132.invoke(iArr);
                        }
                        CloseableReference<Bitmap> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
                        if (closeableReferenceCloneOrNull == null) {
                            CloseableReference<Bitmap> closeableReferenceProcess3 = super.process(bitmap, platformBitmapFactory);
                            Intrinsics.checkNotNullExpressionValue(closeableReferenceProcess3, "process(...)");
                            return closeableReferenceProcess3;
                        }
                        return closeableReferenceCloneOrNull;
                    }

                    {
                        this.LIZ = f4;
                        this.LIZIZ = f5;
                        this.LIZJ = function13;
                    }
                });
                simpleDraweeView2.setImageRequest(imageRequestBuilderNewBuilderWithResourceId.build());
            }
        }, false);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if (C612510NtW.LIZ(o0(), new ALambdaS898S0100000_14(this, 432)) == null) {
            FrameLayout frameLayoutO0 = o0();
            View view = (View) this.q.getValue();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C357840Dtj.LIZIZ(32), C357840Dtj.LIZIZ(4));
            layoutParams.gravity = 1;
            layoutParams.setMargins(0, C357840Dtj.LIZIZ(6), 0, 0);
            frameLayoutO0.addView(view, layoutParams);
        }
        ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.g27).view();
        if (C612510NtW.LIZ(viewGroup, new ALambdaS885S0100000_1(this, 26)) == null) {
            viewGroup.addView(q0());
            View view2 = (View) this.j.getValue();
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams2.gravity = 80;
            viewGroup.addView(view2, -1, layoutParams2);
        }
        if (C612510NtW.LIZ((View) this.l.getValue(), new ALambdaS898S0100000_14(this, 433)) == null) {
            ((ViewGroup) this.l.getValue()).addView((View) this.n.getValue(), 0, new ViewGroup.LayoutParams(-1, C357840Dtj.LIZIZ(130)));
            ViewGroup viewGroup2 = (ViewGroup) this.l.getValue();
            View view3 = (View) this.o.getValue();
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams3.setMargins(0, C357840Dtj.LIZIZ(130), 0, 0);
            viewGroup2.addView(view3, 0, layoutParams3);
            ((ViewGroup) this.l.getValue()).addView(n0(), 0, new ViewGroup.LayoutParams(-1, -1));
            ((ViewGroup) this.l.getValue()).addView((View) this.f7329m.getValue(), 0, new ViewGroup.LayoutParams(-1, -1));
        }
        a0().k.LIZIZ(d0(), new AObjectS152S0100000_14(this, 295), true);
        a0().y.observe(d0(), new AObjectS141S0100000_1(this, 11));
        a0().x.observe(d0(), new AObjectS152S0100000_14(this, 296));
        final C612640Ntj<C0NP7> source = a0().k;
        Intrinsics.checkNotNullParameter(source, "source");
        this.f7330t.add(Observable.zip(new ObservableSource() { // from class: X.0Ntt
            @Override // io.reactivex.ObservableSource
            public final void subscribe(final Observer<? super T> observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                T value = source.getValue();
                if (value != null) {
                    observer.onNext(value);
                    observer.onComplete();
                } else {
                    View view4 = this.getView();
                    final C612650Ntk<T> c612650Ntk = source;
                    final AbsECWindowPresenter absECWindowPresenter = this;
                    TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.0Ntx
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c612650Ntk.LIZIZ(absECWindowPresenter.d0(), new AObjectS71S0200000_14(observer, c612650Ntk, 20), true);
                        }
                    });
                }
            }
        }, new ObservableSource() { // from class: X.0Nto
            @Override // io.reactivex.ObservableSource
            public final void subscribe(final Observer<? super int[]> observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                if (this.a.q0().getHeight() != 0 && this.a.n0().getHeight() != 0) {
                    this.a.k0(observer);
                    return;
                }
                SimpleDraweeView simpleDraweeViewQ0 = this.a.q0();
                final ECWindowDialogStyledBackgroundPresenter eCWindowDialogStyledBackgroundPresenter = this.a;
                TimonTransmit.android_view_View_post(simpleDraweeViewQ0, new Runnable() { // from class: X.0Ntp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ECWindowDialogStyledBackgroundPresenter eCWindowDialogStyledBackgroundPresenter2 = eCWindowDialogStyledBackgroundPresenter;
                        Observer<? super int[]> observer2 = observer;
                        Intrinsics.checkNotNull(observer2);
                        eCWindowDialogStyledBackgroundPresenter2.k0(observer2);
                    }
                });
            }
        }, new BiFunction() { // from class: X.0Ntn
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                String str;
                C0NP7 headerResponse = (C0NP7) obj;
                int[] lastLineColors = (int[]) obj2;
                Intrinsics.checkNotNullParameter(headerResponse, "headerResponse");
                Intrinsics.checkNotNullParameter(lastLineColors, "lastLineColors");
                this.LIZ.getClass();
                C609660Nov c609660Nov = headerResponse.LIZJ;
                if (c609660Nov != null) {
                    str = c609660Nov.LJIIIIZZ;
                } else {
                    str = null;
                }
                Pair pairM0 = ECWindowDialogStyledBackgroundPresenter.m0(str);
                int length = lastLineColors.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    lastLineColors[i2] = ColorUtils.compositeColors(lastLineColors[i], ((Number) pairM0.getSecond()).intValue());
                    i++;
                    i2++;
                }
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(lastLineColors, lastLineColors.length, 1, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                return TuplesKt.to(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, headerResponse);
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 435), 93), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(209), 93)));
    }

    public final void s0(Bitmap bitmap, Pair pair) {
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        int iBlendARGB = ColorUtils.blendARGB(iIntValue, iIntValue2, r0().getHeight() / (r0().getHeight() + o0().getHeight()));
        int[][] iArr = {new int[]{iIntValue, iBlendARGB}, new int[]{iBlendARGB, iIntValue2}};
        GenericDraweeHierarchy hierarchy = q0().getHierarchy();
        GradientDrawable gradientDrawable = new GradientDrawable();
        C612510NtW.LJ(gradientDrawable, (int[]) iArr[0].clone());
        hierarchy.setBackgroundImage(gradientDrawable);
        View view = (View) this.f7329m.getValue();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        C612510NtW.LJ(gradientDrawable2, (int[]) iArr[1].clone());
        gradientDrawable2.setCornerRadii(p0(0.0f));
        C612510NtW.LIZLLL(view, gradientDrawable2);
        if (bitmap != null) {
            a0().k.LIZIZ(d0(), new AObjectS71S0200000_14(this, bitmap, 26), true);
        } else {
            a0().k.LIZIZ(d0(), new AObjectS71S0200000_14(this, iArr, 27), true);
        }
    }
}
