package com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs;

import X.C0TI1;
import X.C0TJO;
import X.C0U3O;
import X.C0U46;
import X.C0XNL;
import X.C752010TVc;
import X.C759570Tk8;
import X.C770270U3i;
import X.C770340U3p;
import X.C770360U3r;
import X.C770380U3t;
import X.C770390U3u;
import X.C770400U3v;
import X.InterfaceC766370Tv6;
import X.InterfaceC770260U3h;
import X.InterfaceC770280U3j;
import X.InterfaceC770290U3k;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ArrayDrawable;
import com.facebook.drawee.drawable.ForwardingDrawable;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RootDrawable;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.PublishNewPreviewOptimizeExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.PublishThumbImagesGuidePopupWindow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.properties.ObservableProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class ImagePublishBigCoverContainer extends ConstraintLayout {
    public static final C759570Tk8 F;
    public static final /* synthetic */ KProperty<Object>[] G;
    public static final Interpolator H;
    public static final Interpolator I;
    public boolean A;
    public boolean B;
    public final Lazy C;
    public final C770380U3t D;
    public boolean E;
    public final int a;
    public final C770340U3p b;
    public final C0U46 c;
    public ViewGroup d;
    public InterfaceC770260U3h e;
    public View f;
    public ViewGroup g;
    public RecyclerView h;
    public ViewPager2 i;
    public final List<C752010TVc> j;
    public final C770400U3v k;
    public final C770390U3u l;

    /* renamed from: m, reason: collision with root package name */
    public final C770360U3r f12620m;
    public boolean n;
    public int o;
    public boolean p;
    public InterfaceC770290U3k q;
    public Function2<? super Integer, ? super Boolean, Unit> r;
    public C0TJO s;

    /* renamed from: t, reason: collision with root package name */
    public C0TI1 f12621t;
    public View.OnClickListener u;
    public InterfaceC766370Tv6 v;
    public View.OnClickListener w;
    public InterfaceC770280U3j x;
    public Function2<? super Integer, ? super Integer, Unit> y;
    public boolean z;

    public final boolean getDisableAddImages() {
        return this.z;
    }

    public final boolean getDisableDeleteImages() {
        return this.A;
    }

    public final boolean getEnableEditCover() {
        return this.p;
    }

    public final View.OnClickListener getOnAddImageListener() {
        return this.w;
    }

    public final View.OnClickListener getOnCoverChooseListener() {
        return this.u;
    }

    public final C0TI1 getOnCoverUpdateListener() {
        return this.f12621t;
    }

    public final InterfaceC770280U3j getOnDragStartListener() {
        return this.x;
    }

    public final Function2<Integer, Boolean, Unit> getOnItemClickListener() {
        return this.r;
    }

    public final InterfaceC770290U3k getOnItemDeletedListener() {
        return this.q;
    }

    public final C0TJO getOnItemSwapListener() {
        return this.s;
    }

    public final Function2<Integer, Integer, Unit> getOnSlideListener() {
        return this.y;
    }

    public final InterfaceC766370Tv6 getOnViewHolderEventListener() {
        return this.v;
    }

    private final ItemTouchHelper getTouchHelper() {
        return (ItemTouchHelper) this.C.getValue();
    }

    public final void E1() {
        getTouchHelper().attachToRecyclerView(null);
    }

    public final boolean getDisableDelete() {
        if (!this.B && !this.A) {
            return false;
        }
        return true;
    }

    public final int getCurrentItem() {
        return getValue(this, G[1]).intValue();
    }

    public final void I1() {
        try {
            Result.m1866constructorimpl(Boolean.valueOf(performHapticFeedback(1, 2)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.ima23.thu1.ima36", "vib", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Tk8] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(ImagePublishBigCoverContainer.class, "isDragging", "isDragging()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(ImagePublishBigCoverContainer.class, "currentItem", "getCurrentItem()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(ImagePublishBigCoverContainer.class, "isExpand", "isExpand()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        G = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        F = new Object() { // from class: X.0Tk8
        };
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        H = interpolatorCreate;
        Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(...)");
        I = interpolatorCreate2;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lh9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (ViewPager2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lh7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.g = viewGroup;
        ViewPager2 viewPager2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewContainer");
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lit);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.h = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageRecyclerView");
            recyclerView = null;
        }
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Rv
            public final int a = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.set(this.a, 0, 0, 0);
            }
        });
        recyclerView.setAdapter(this.b);
        ViewPager2 viewPager22 = this.i;
        if (viewPager22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageViewPager");
        } else {
            viewPager2 = viewPager22;
        }
        viewPager2.registerOnPageChangeCallback(this.D);
        viewPager2.setAdapter(this.c);
        viewPager2.setPageTransformer(new ViewPager2.PageTransformer() { // from class: X.08bv
            @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
            public final void transformPage(View page, float f) {
                Intrinsics.checkNotNullParameter(page, "page");
                page.setAlpha(RangesKt___RangesKt.coerceAtLeast(1 - (Math.abs(f) * 2), 0.0f));
            }
        });
    }

    public final void setDisableAddImages(boolean z) {
        this.z = z;
    }

    public final void setDisableDeleteImages(boolean z) {
        this.A = z;
    }

    public final void setEnableEditCover(boolean z) {
        this.p = z;
    }

    public final void setOnAddImageListener(View.OnClickListener onClickListener) {
        this.w = onClickListener;
    }

    public final void setOnCoverChooseListener(View.OnClickListener onClickListener) {
        this.u = onClickListener;
    }

    public final void setOnCoverUpdateListener(C0TI1 c0ti1) {
        this.f12621t = c0ti1;
    }

    public final void setOnDragStartListener(InterfaceC770280U3j interfaceC770280U3j) {
        this.x = interfaceC770280U3j;
    }

    public final void setOnItemClickListener(Function2<? super Integer, ? super Boolean, Unit> function2) {
        this.r = function2;
    }

    public final void setOnItemDeletedListener(InterfaceC770290U3k interfaceC770290U3k) {
        this.q = interfaceC770290U3k;
    }

    public final void setOnItemSwapListener(C0TJO c0tjo) {
        this.s = c0tjo;
    }

    public final void setOnSlideListener(Function2<? super Integer, ? super Integer, Unit> function2) {
        this.y = function2;
    }

    public final void setOnViewHolderEventListener(InterfaceC766370Tv6 interfaceC766370Tv6) {
        this.v = interfaceC766370Tv6;
    }

    public final void setMinItemCount(int i) {
        if (i <= 0) {
            return;
        }
        this.o = i;
    }

    public final void setCurrentItem(int i) {
        setValue(this, G[1], Integer.valueOf(i));
    }

    public final void setDragging(boolean z) {
        setValue(this, G[0], Boolean.valueOf(z));
    }

    public final void setExpand(boolean z) {
        setValue(this, G[2], Boolean.valueOf(z));
    }

    public final void setShowFirstImageGuide(boolean z) {
        C770270U3i.LIZ.storeBoolean("show_guide_cover_binding_firset_image", false);
        this.E = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.ima23.thu1.ima36", "com_ss_android_ugc_aweme_shortvideo_ui_images_thumbs_ImagePublishBigCoverContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void H1(SimpleDraweeView simpleDraweeView) {
        GenericDraweeHierarchy hierarchy;
        Drawable topLevelDrawable;
        Drawable drawable;
        if (simpleDraweeView != null && (hierarchy = simpleDraweeView.getHierarchy()) != null && (topLevelDrawable = hierarchy.getTopLevelDrawable()) != null && (topLevelDrawable instanceof RootDrawable)) {
            Drawable current = ((ForwardingDrawable) topLevelDrawable).getCurrent();
            if ((current instanceof ArrayDrawable) && (drawable = ((ArrayDrawable) current).getDrawable(2)) != null && simpleDraweeView.getWidth() != 0 && simpleDraweeView.getHeight() != 0) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(simpleDraweeView.getWidth(), simpleDraweeView.getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                drawable.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                BitmapDrawable bitmapDrawable = new BitmapDrawable(simpleDraweeView.getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                GenericDraweeHierarchy hierarchy2 = simpleDraweeView.getHierarchy();
                if (hierarchy2 != null) {
                    hierarchy2.setFadeDuration(0);
                    hierarchy2.setPlaceholderImage(bitmapDrawable);
                }
            }
        }
    }

    public final void setThumbnailData(final List<C752010TVc> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.j, getCurrentItem());
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.0U3x
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return data.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return ((ArrayList) this.a.j).size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                if (i != i2) {
                    this.a.getClass();
                    if (i != 0) {
                        this.a.getClass();
                        if (i2 != 0) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                return Intrinsics.areEqual(((ArrayList) this.a.j).get(i), data.get(i2));
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        ((ArrayList) this.j).clear();
        ((ArrayList) this.j).addAll(data);
        diffResultCalculateDiff.dispatchUpdatesTo(this.b);
        diffResultCalculateDiff.dispatchUpdatesTo(this.c);
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) data, orNull), 0);
        ViewPager2 viewPager2 = this.i;
        RecyclerView recyclerView = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageViewPager");
            viewPager2 = null;
        }
        viewPager2.setCurrentItem(iCoerceAtLeast, false);
        ViewPager2 viewPager22 = this.i;
        if (viewPager22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageViewPager");
            viewPager22 = null;
        }
        TimonTransmit.android_view_View_post(viewPager22, new Runnable() { // from class: X.0U40
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewPager2 viewPager23 = this.a.i;
                if (viewPager23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageViewPager");
                    viewPager23 = null;
                }
                viewPager23.requestTransform();
            }
        });
        RecyclerView recyclerView2 = this.h;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageRecyclerView");
        } else {
            recyclerView = recyclerView2;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0U3b
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ComponentActivity componentActivity;
                ImagePublishBigCoverContainer imagePublishBigCoverContainer = this.a;
                if (imagePublishBigCoverContainer.E && ((ArrayList) imagePublishBigCoverContainer.j).size() > 1) {
                    ImagePublishBigCoverContainer imagePublishBigCoverContainer2 = this.a;
                    if (imagePublishBigCoverContainer2.d != null) {
                        PublishThumbImagesGuidePopupWindow.TrianglePosition trianglePosition = PublishThumbImagesGuidePopupWindow.TrianglePosition.LEFT_TOP;
                        PublishThumbImagesGuidePopupWindow.WindowPosition windowPosition = PublishThumbImagesGuidePopupWindow.WindowPosition.CENTER_DOWN;
                        String string = imagePublishBigCoverContainer2.getContext().getString(R.string.__res_0x7f1107ba);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        C770480U4d c770480U4d = new C770480U4d(trianglePosition, windowPosition, string, 52);
                        Context context = this.a.getContext();
                        RecyclerView recyclerView3 = null;
                        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                            ImagePublishBigCoverContainer imagePublishBigCoverContainer3 = this.a;
                            PublishThumbImagesGuidePopupWindow publishThumbImagesGuidePopupWindow = new PublishThumbImagesGuidePopupWindow(C0R66.LIZLLL(imagePublishBigCoverContainer3, componentActivity));
                            Context context2 = imagePublishBigCoverContainer3.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            RecyclerView recyclerView4 = imagePublishBigCoverContainer3.h;
                            if (recyclerView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("imageRecyclerView");
                            } else {
                                recyclerView3 = recyclerView4;
                            }
                            publishThumbImagesGuidePopupWindow.LIZ(context2, recyclerView3, 1, c770480U4d);
                            imagePublishBigCoverContainer3.setShowFirstImageGuide(false);
                        }
                    }
                }
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImagePublishBigCoverContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D1(View deleteZone, ViewGroup fakeItemContainer, C0U3O c0u3o) {
        Intrinsics.checkNotNullParameter(deleteZone, "deleteZone");
        Intrinsics.checkNotNullParameter(fakeItemContainer, "fakeItemContainer");
        this.f = deleteZone;
        this.d = fakeItemContainer;
        this.e = c0u3o;
        ItemTouchHelper touchHelper = getTouchHelper();
        RecyclerView recyclerView = this.h;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageRecyclerView");
            recyclerView = null;
        }
        touchHelper.attachToRecyclerView(recyclerView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0U3u] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0U3r] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0U3t] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0U46] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0U3v] */
    public ImagePublishBigCoverContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.b = new C770340U3p(this);
        this.c = new RecyclerView.Adapter<RecyclerView.ViewHolder>() { // from class: X.0U46
            public final PipelineDraweeControllerBuilder a = Fresco.newDraweeControllerBuilder();

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return ((ArrayList) this.b.j).size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i2) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0332, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
                return new C0U48((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x0084  */
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindViewHolder(final androidx.recyclerview.widget.RecyclerView.ViewHolder r7, int r8) {
                /*
                    r6 = this;
                    java.lang.String r0 = "holder"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    boolean r0 = r7 instanceof X.C0U48
                    if (r0 != 0) goto La
                    return
                La:
                    r5 = r7
                    X.0U48 r5 = (X.C0U48) r5
                    android.view.View r2 = r5.b
                    com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r6.b
                    boolean r0 = r0.getEnableEditCover()
                    r1 = 0
                    if (r0 == 0) goto L84
                    com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r6.b
                    r0.getClass()
                    if (r8 != 0) goto L84
                L1f:
                    r2.setVisibility(r1)
                    com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r6.b
                    java.util.List<X.0TVc> r0 = r0.j
                    java.util.ArrayList r0 = (java.util.ArrayList) r0
                    java.lang.Object r0 = r0.get(r8)
                    X.0TVc r0 = (X.C752010TVc) r0
                    java.lang.String r2 = r0.LIZ
                    com.facebook.drawee.view.SimpleDraweeView r0 = r5.a
                    java.lang.Object r0 = r0.getTag()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                    if (r0 != 0) goto L6b
                    com.facebook.drawee.view.SimpleDraweeView r0 = r5.a
                    r0.setTag(r2)
                    com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r1 = r6.b
                    com.facebook.drawee.view.SimpleDraweeView r0 = r5.a
                    r1.H1(r0)
                    com.facebook.drawee.view.SimpleDraweeView r4 = r5.a
                    com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r3 = r6.a
                    java.io.File r0 = new java.io.File
                    r0.<init>(r2)
                    android.net.Uri r0 = android.net.Uri.fromFile(r0)
                    r3.setUri(r0)
                    X.0U4B r2 = new X.0U4B
                    com.facebook.drawee.view.SimpleDraweeView r1 = r5.a
                    android.view.View r0 = r5.b
                    r2.<init>(r1, r0)
                    r3.setControllerListener(r2)
                    com.facebook.drawee.controller.AbstractDraweeController r0 = r3.build()
                    r4.setController(r0)
                L6b:
                    android.view.View r2 = r5.b
                    X.0U44 r1 = new X.0U44
                    com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r6.b
                    r1.<init>()
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
                    com.facebook.drawee.view.SimpleDraweeView r2 = r5.a
                    X.0U3y r1 = new X.0U3y
                    com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r6.b
                    r1.<init>()
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
                    return
                L84:
                    r1 = 8
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0U46.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
            }
        };
        this.j = new ArrayList();
        final Boolean bool = Boolean.FALSE;
        this.k = new ObservableProperty<Boolean>(bool) { // from class: X.0U3v
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                Intrinsics.checkNotNullParameter(property, "property");
                boolean zBooleanValue = bool3.booleanValue();
                bool2.booleanValue();
                ViewPager2 viewPager2 = this.i;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageViewPager");
                    viewPager2 = null;
                }
                viewPager2.setUserInputEnabled(!zBooleanValue);
            }
        };
        final int i2 = 0;
        this.l = new ObservableProperty<Integer>(i2) { // from class: X.0U3u
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                final int iIntValue = num2.intValue();
                final int iIntValue2 = num.intValue();
                RecyclerView recyclerView = this.h;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageRecyclerView");
                    recyclerView = null;
                }
                final ImagePublishBigCoverContainer imagePublishBigCoverContainer = this;
                TimonTransmit.android_view_View_postOnAnimation(recyclerView, new Runnable() { // from class: X.0U41
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        imagePublishBigCoverContainer.b.notifyItemChanged(iIntValue2);
                        imagePublishBigCoverContainer.b.notifyItemChanged(iIntValue);
                    }
                });
            }
        };
        final Boolean bool2 = Boolean.TRUE;
        this.f12620m = new ObservableProperty<Boolean>(bool2) { // from class: X.0U3r
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool3, Boolean bool4) {
                Intrinsics.checkNotNullParameter(property, "property");
                boolean zBooleanValue = bool4.booleanValue();
                if (bool3.booleanValue() != zBooleanValue) {
                    if (!PublishNewPreviewOptimizeExperiment.LIZ()) {
                        ViewPager2 viewPager2 = null;
                        if (zBooleanValue) {
                            ViewPropertyAnimator duration = this.animate().translationY(0.0f).setDuration(400L);
                            Interpolator interpolator = ImagePublishBigCoverContainer.I;
                            duration.setInterpolator(interpolator);
                            ViewPager2 viewPager22 = this.i;
                            if (viewPager22 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("imageViewPager");
                            } else {
                                viewPager2 = viewPager22;
                            }
                            viewPager2.animate().alpha(1.0f).setDuration(400L).setInterpolator(interpolator);
                        } else {
                            ViewPropertyAnimator duration2 = this.animate().translationY((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - this.getHeight()).setDuration(300L);
                            Interpolator interpolator2 = ImagePublishBigCoverContainer.H;
                            duration2.setInterpolator(interpolator2);
                            ViewPager2 viewPager23 = this.i;
                            if (viewPager23 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("imageViewPager");
                            } else {
                                viewPager2 = viewPager23;
                            }
                            viewPager2.animate().alpha(0.0f).setDuration(300L).setInterpolator(interpolator2);
                        }
                    }
                    ImagePublishBigCoverContainer imagePublishBigCoverContainer = this;
                    imagePublishBigCoverContainer.b.notifyItemChanged(imagePublishBigCoverContainer.getCurrentItem());
                }
                this.B = !zBooleanValue;
            }
        };
        this.o = 2;
        this.p = true;
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS543S0200000_18(context, this, 27));
        this.D = new ViewPager2.OnPageChangeCallback() { // from class: X.0U3t
            public int a;
            public boolean b;
            public int c;

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i3) {
                if (i3 != 0) {
                    if (i3 == 1) {
                        this.b = true;
                        if (this.a == 0) {
                            this.c = this.d.getCurrentItem();
                        }
                    }
                } else if (this.b) {
                    Function2<Integer, Integer, Unit> onSlideListener = this.d.getOnSlideListener();
                    if (onSlideListener != null) {
                        onSlideListener.invoke(Integer.valueOf(this.c), Integer.valueOf(this.d.getCurrentItem()));
                    }
                    this.b = false;
                }
                this.a = i3;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i3) {
                this.d.setCurrentItem(i3);
                ImagePublishBigCoverContainer imagePublishBigCoverContainer = this.d;
                if (!imagePublishBigCoverContainer.k.getValue(imagePublishBigCoverContainer, ImagePublishBigCoverContainer.G[0]).booleanValue()) {
                    RecyclerView recyclerView = this.d.h;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imageRecyclerView");
                        recyclerView = null;
                    }
                    recyclerView.smoothScrollToPosition(i3);
                }
            }
        };
        this.E = C770270U3i.LIZ.getBoolean("show_guide_cover_binding_firset_image", true);
    }
}
