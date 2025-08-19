package com.facebook.drawee.view;

import X.C0XNL;
import X.C1884810z2S;
import X.C1884830z2U;
import X.C1885490z3Y;
import X.C1885520z3b;
import X.C2399681Iq3;
import X.InterfaceC1885390z3O;
import X.InterfaceC1885400z3P;
import X.InterfaceC1885430z3S;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.internal.Supplier;
import com.facebook.common.logging.FLog;
import com.facebook.common.util.Lazy;
import com.facebook.common.util.UriUtil;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.fackbook.drawee.DefaultDraweeConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.image.FrescoDetachOpt;
import com.ss.android.ugc.aweme.lancet.FrescoLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.reflect.Field;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public class SimpleDraweeView extends GenericDraweeView {
    public static InterfaceC1885390z3O sDefaultDraweePlaceHolderConfig;
    public static Supplier<? extends AbstractDraweeControllerBuilder> sDraweecontrollerbuildersupplier;
    public static boolean sEnableLazySize;
    public static boolean sEnableVisibleOpt;
    public static InterfaceC1885400z3P sIDraweecontrollerbuildersupplier;
    public Lazy<AbstractDraweeControllerBuilder> mControllerBuilder;

    public static void shutDown() {
        sDraweecontrollerbuildersupplier = null;
    }

    public boolean com_facebook_drawee_view_SimpleDraweeView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_facebook_drawee_view_SimpleDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onVisibilityAggregated(boolean z) throws IllegalAccessException, IllegalArgumentException {
        com_facebook_drawee_view_SimpleDraweeView_com_ss_android_ugc_aweme_lancet_FrescoLancet_onVisibilityAggregated(this, z);
    }

    public void setImageURI(Uri uri, String str, String str2, Object obj) {
        if (sEnableLazySize && uri != null) {
            AbstractDraweeControllerBuilder abstractDraweeControllerBuilder = this.mControllerBuilder.get();
            abstractDraweeControllerBuilder.setCallerContext(obj);
            abstractDraweeControllerBuilder.setOldController(getController());
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            imageRequestBuilderNewBuilderWithSource.setPublicKey(str);
            imageRequestBuilderNewBuilderWithSource.setUrlKey(str2);
            setLazySizeAttach(new LazySizeAttach(imageRequestBuilderNewBuilderWithSource, abstractDraweeControllerBuilder, this));
            return;
        }
        AbstractDraweeControllerBuilder abstractDraweeControllerBuilder2 = this.mControllerBuilder.get();
        abstractDraweeControllerBuilder2.setCallerContext(obj);
        setController(abstractDraweeControllerBuilder2.setUri(uri, str, str2).setOldController(getController()).build());
    }

    public AbstractDraweeControllerBuilder getControllerBuilder() {
        return this.mControllerBuilder.get();
    }

    static {
        DefaultDraweeConfig.LIZJ.getClass();
        kotlin.Lazy lazy = DefaultDraweeConfig.LIZIZ;
        KProperty[] kPropertyArr = DefaultDraweeConfig.LIZ;
        sDraweecontrollerbuildersupplier = (Supplier) lazy.getValue();
        sEnableVisibleOpt = true;
    }

    public Uri getImageUri() {
        DraweeController controller = getController();
        if (controller instanceof AbstractDraweeController) {
            ImageRequest imageRequest = ((AbstractDraweeController) controller).getImageRequest();
            if (imageRequest instanceof ImageRequest) {
                return imageRequest.getSourceUri();
            }
            return null;
        }
        return null;
    }

    public static void enableLazySize(boolean z) {
        sEnableLazySize = z;
    }

    public static void enableVisibleOpt(boolean z) {
        sEnableVisibleOpt = z;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
    }

    public SimpleDraweeView(Context context) {
        super(context);
        this.mControllerBuilder = new Lazy<AbstractDraweeControllerBuilder>() { // from class: X.0z3M
            @Override // com.facebook.common.util.Lazy
            public final AbstractDraweeControllerBuilder initialValue() {
                if (!this.LIZ.isInEditMode()) {
                    if (SimpleDraweeView.sDraweecontrollerbuildersupplier == null) {
                        Preconditions.checkNotNull(SimpleDraweeView.sIDraweecontrollerbuildersupplier, "SimpleDraweeView was not initialized!");
                        Preconditions.checkNotNull(SimpleDraweeView.sIDraweecontrollerbuildersupplier.LIZ(), "SimpleDraweeView was not initialized!");
                        SimpleDraweeView.sDraweecontrollerbuildersupplier = SimpleDraweeView.sIDraweecontrollerbuildersupplier.LIZ();
                    }
                    return SimpleDraweeView.sDraweecontrollerbuildersupplier.get();
                }
                return null;
            }
        };
        init(context, null);
    }

    public static void initialize(InterfaceC1885400z3P interfaceC1885400z3P) {
        sIDraweecontrollerbuildersupplier = interfaceC1885400z3P;
        interfaceC1885400z3P.LIZIZ();
        sDefaultDraweePlaceHolderConfig = null;
    }

    private void setDefaultPlaceHolder(TypedArray typedArray) {
        InterfaceC1885390z3O interfaceC1885390z3O = sDefaultDraweePlaceHolderConfig;
        if (interfaceC1885390z3O == null) {
            return;
        }
        setDefaultPlaceHolderImage(typedArray, interfaceC1885390z3O);
        setDefaultFailureImage(typedArray, sDefaultDraweePlaceHolderConfig);
    }

    public void com_facebook_drawee_view_SimpleDraweeView__onVisibilityAggregated$___twin___(final boolean z) {
        UiThreadImmediateExecutorService.getInstance().execute(new Runnable() { // from class: X.0z3N
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Drawable drawable;
                super/*android.widget.ImageView*/.onVisibilityAggregated(z);
                if (SimpleDraweeView.sEnableVisibleOpt) {
                    if ((z || !C1889150z9S.isOptSimpleDraweeViewAnr()) && (drawable = this.b.getDrawable()) != null) {
                        drawable.setVisible(true, false);
                    }
                }
            }
        });
    }

    public void setActualImageResource(int i) {
        setActualImageResource(i, null);
    }

    public static void initialize(Supplier<? extends AbstractDraweeControllerBuilder> supplier) {
        sDraweecontrollerbuildersupplier = supplier;
        sDefaultDraweePlaceHolderConfig = supplier.get().getDraweePlaceHolderConfig();
    }

    public void setImageRequest(ImageRequest imageRequest) {
        AbstractDraweeControllerBuilder abstractDraweeControllerBuilder = this.mControllerBuilder.get();
        abstractDraweeControllerBuilder.setImageRequest(imageRequest);
        abstractDraweeControllerBuilder.setOldController(getController());
        setController(abstractDraweeControllerBuilder.build());
    }

    public void setImageURI(String str) {
        setImageURI(str, (Object) null);
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        setImageURI(uri, (Object) null);
    }

    public void setActualImageResource(int i, Object obj) {
        setImageURI(UriUtil.getUriForResourceId(i), obj);
    }

    public void setImageURI(String str, Object obj) {
        Uri uri;
        if (str != null) {
            uri = Uri.parse(str);
        } else {
            uri = null;
        }
        setImageURI(uri, obj);
    }

    public void setPreviewHashImage(String str, C1885490z3Y c1885490z3Y) {
        setPreviewHashImage(str, c1885490z3Y, (InterfaceC1885430z3S) null);
    }

    public SimpleDraweeView(Context context, GenericDraweeHierarchy genericDraweeHierarchy) {
        super(context, genericDraweeHierarchy);
        this.mControllerBuilder = new Lazy<AbstractDraweeControllerBuilder>() { // from class: X.0z3M
            @Override // com.facebook.common.util.Lazy
            public final AbstractDraweeControllerBuilder initialValue() {
                if (!this.LIZ.isInEditMode()) {
                    if (SimpleDraweeView.sDraweecontrollerbuildersupplier == null) {
                        Preconditions.checkNotNull(SimpleDraweeView.sIDraweecontrollerbuildersupplier, "SimpleDraweeView was not initialized!");
                        Preconditions.checkNotNull(SimpleDraweeView.sIDraweecontrollerbuildersupplier.LIZ(), "SimpleDraweeView was not initialized!");
                        SimpleDraweeView.sDraweecontrollerbuildersupplier = SimpleDraweeView.sIDraweecontrollerbuildersupplier.LIZ();
                    }
                    return SimpleDraweeView.sDraweecontrollerbuildersupplier.get();
                }
                return null;
            }
        };
        init(context, null);
    }

    public SimpleDraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mControllerBuilder = new Lazy<AbstractDraweeControllerBuilder>() { // from class: X.0z3M
            @Override // com.facebook.common.util.Lazy
            public final AbstractDraweeControllerBuilder initialValue() {
                if (!this.LIZ.isInEditMode()) {
                    if (SimpleDraweeView.sDraweecontrollerbuildersupplier == null) {
                        Preconditions.checkNotNull(SimpleDraweeView.sIDraweecontrollerbuildersupplier, "SimpleDraweeView was not initialized!");
                        Preconditions.checkNotNull(SimpleDraweeView.sIDraweecontrollerbuildersupplier.LIZ(), "SimpleDraweeView was not initialized!");
                        SimpleDraweeView.sDraweecontrollerbuildersupplier = SimpleDraweeView.sIDraweecontrollerbuildersupplier.LIZ();
                    }
                    return SimpleDraweeView.sDraweecontrollerbuildersupplier.get();
                }
                return null;
            }
        };
        init(context, attributeSet);
    }

    public static boolean com_facebook_drawee_view_SimpleDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SimpleDraweeView simpleDraweeView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(simpleDraweeView.com_facebook_drawee_view_SimpleDraweeView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, simpleDraweeView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void com_facebook_drawee_view_SimpleDraweeView_com_ss_android_ugc_aweme_lancet_FrescoLancet_onVisibilityAggregated(SimpleDraweeView simpleDraweeView, boolean z) throws IllegalAccessException, IllegalArgumentException {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            simpleDraweeView.com_facebook_drawee_view_SimpleDraweeView__onVisibilityAggregated$___twin___(z);
            return;
        }
        if (((Number) FrescoDetachOpt.LIZ.getValue()).intValue() == 1 && !z) {
            try {
                Field field = FrescoLancet.mVisibilityAggregatedField;
                if (field != null) {
                    field.setBoolean(simpleDraweeView, true);
                }
                simpleDraweeView.com_facebook_drawee_view_SimpleDraweeView__onVisibilityAggregated$___twin___(z);
                Field field2 = FrescoLancet.mVisibilityAggregatedField;
                if (field2 != null) {
                    field2.setBoolean(simpleDraweeView, false);
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        simpleDraweeView.com_facebook_drawee_view_SimpleDraweeView__onVisibilityAggregated$___twin___(z);
    }

    public void setBlurHashImage(String str, C1884810z2S c1884810z2S) {
        if (TextUtils.isEmpty(str)) {
            FLog.d("SimpleDraweeView", "setBlurHashImage, blurHash is null!");
            return;
        }
        DraweeController controller = getController();
        ImageRequest imageRequest = null;
        if (controller instanceof AbstractDraweeController) {
            ImageRequest imageRequest2 = ((AbstractDraweeController) controller).getImageRequest();
            if ((imageRequest2 instanceof ImageRequest) && (imageRequest = imageRequest2) != null) {
                imageRequest.setPreviewUsed(true);
                imageRequest.setPreviewAlgo(1);
            }
        }
        new C1884830z2U(str, c1884810z2S, new C1885520z3b(this, c1884810z2S, SystemClock.uptimeMillis(), imageRequest, str));
    }

    private void setDefaultFailureImage(TypedArray typedArray, InterfaceC1885390z3O interfaceC1885390z3O) {
        ScalingUtils.ScaleType scaleTypeLIZJ;
        if (typedArray.hasValue(5)) {
            return;
        }
        if (interfaceC1885390z3O.LIZJ() == null) {
            scaleTypeLIZJ = ScalingUtils.ScaleType.FIT_XY;
        } else {
            scaleTypeLIZJ = interfaceC1885390z3O.LIZJ();
        }
        Drawable drawableLJI = interfaceC1885390z3O.LJI();
        if (drawableLJI != null) {
            getHierarchy().setFailureImage(drawableLJI, scaleTypeLIZJ);
        } else if (interfaceC1885390z3O.LJ() != 0) {
            getHierarchy().setFailureImage(interfaceC1885390z3O.LJ(), scaleTypeLIZJ);
        } else if (interfaceC1885390z3O.LIZLLL() != 0) {
            getHierarchy().setFailureImage(interfaceC1885390z3O.LIZLLL(), scaleTypeLIZJ);
        }
    }

    private void setDefaultPlaceHolderImage(TypedArray typedArray, InterfaceC1885390z3O interfaceC1885390z3O) {
        ScalingUtils.ScaleType scaleTypeLJFF;
        if (typedArray.hasValue(8)) {
            return;
        }
        if (interfaceC1885390z3O.LJFF() == null) {
            scaleTypeLJFF = ScalingUtils.ScaleType.FIT_XY;
        } else {
            scaleTypeLJFF = interfaceC1885390z3O.LJFF();
        }
        Drawable drawableLJI = interfaceC1885390z3O.LJI();
        if (drawableLJI != null) {
            getHierarchy().setPlaceholderImage(drawableLJI, scaleTypeLJFF);
        } else if (interfaceC1885390z3O.LIZIZ() != 0) {
            getHierarchy().setPlaceholderImage(interfaceC1885390z3O.LIZIZ(), scaleTypeLJFF);
        } else if (interfaceC1885390z3O.LIZ() != 0) {
            getHierarchy().setPlaceholderImage(interfaceC1885390z3O.LIZ(), scaleTypeLJFF);
        }
    }

    private void init(Context context, AttributeSet attributeSet) {
        int resourceId;
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("SimpleDraweeView#init");
            }
            if (isInEditMode()) {
                getHierarchy().setRoundingParams(null);
                getTopLevelDrawable().setVisible(true, false);
                getTopLevelDrawable().invalidateSelf();
            }
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040066, R.attr.actualImageScaleType, R.attr.__res_0x7f0400ca, R.attr.__res_0x7f040109, R.attr.fadeDuration, R.attr.failureImage, R.attr.__res_0x7f0404aa, R.attr.__res_0x7f0407ed, R.attr.placeholderImage, R.attr.placeholderImageScaleType, R.attr.roundAsCircle, R.attr.roundBottomLeft, R.attr.roundBottomRight, R.attr.roundTopLeft, R.attr.roundTopRight, R.attr.roundedCornerRadius, R.attr.roundingBorderColor, R.attr.__res_0x7f040994, R.attr.roundingBorderWidth, R.attr.__res_0x7f0409a0, R.attr.__res_0x7f0409a1, R.attr.__res_0x7f0409ab, R.attr.__res_0x7f0409ac, R.attr.__res_0x7f040a14, R.attr.__res_0x7f040a36, R.attr.progressBarImage, R.attr.__res_0x7f040a39, R.attr.__res_0x7f040acf, R.attr.__res_0x7f040ad0, R.attr.__res_0x7f040b39, R.attr.__res_0x7f040d13});
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(3)) {
                        setImageURI(Uri.parse(typedArrayObtainStyledAttributes.getString(3)), (Object) null);
                    } else if (typedArrayObtainStyledAttributes.hasValue(0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1)) != -1) {
                        if (isInEditMode()) {
                            setImageResource(resourceId);
                        } else {
                            setActualImageResource(resourceId);
                        }
                    }
                    setDefaultPlaceHolder(typedArrayObtainStyledAttributes);
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            }
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }

    public void setImageURI(Uri uri, Object obj) {
        if (sEnableLazySize && uri != null) {
            AbstractDraweeControllerBuilder abstractDraweeControllerBuilder = this.mControllerBuilder.get();
            abstractDraweeControllerBuilder.setCallerContext(obj);
            abstractDraweeControllerBuilder.setOldController(getController());
            setLazySizeAttach(new LazySizeAttach(ImageRequestBuilder.newBuilderWithSource(uri), abstractDraweeControllerBuilder, this));
            return;
        }
        AbstractDraweeControllerBuilder abstractDraweeControllerBuilder2 = this.mControllerBuilder.get();
        abstractDraweeControllerBuilder2.setCallerContext(obj);
        setController(abstractDraweeControllerBuilder2.setUri(uri).setOldController(getController()).build());
    }

    public void setImageURI(Uri uri, String str, String str2) {
        setImageURI(uri, str, str2, null);
    }

    public void setPreviewHashImage(String str, String str2, C1885490z3Y c1885490z3Y) {
        setPreviewHashImage(str, str2, c1885490z3Y, null);
    }

    public void setImageURIWithBlur(Uri uri, String str, C1885490z3Y c1885490z3Y) {
        setImageURI(uri, (Object) null, false);
        if (!TextUtils.isEmpty(str)) {
            setPreviewHashImage(str, c1885490z3Y, (InterfaceC1885430z3S) null);
        }
    }

    public void setController(DraweeController draweeController, String str, C1884810z2S c1884810z2S) {
        setController(draweeController);
        if (!TextUtils.isEmpty(str)) {
            setBlurHashImage(str, c1884810z2S);
            if (draweeController instanceof AbstractDraweeController) {
                ((AbstractDraweeController) draweeController).setEnableHeaderBlurhash(false);
            }
        }
    }

    public void setImageURI(Uri uri, String str, C1884810z2S c1884810z2S) {
        setImageURI(uri, (Object) null, false);
        if (!TextUtils.isEmpty(str)) {
            setBlurHashImage(str, c1884810z2S);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setPreviewHashImage(final java.lang.String r11, X.C1885490z3Y r12, final X.InterfaceC1885430z3S r13) {
        /*
            r10 = this;
            r9 = r11
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 == 0) goto Lf
            java.lang.String r1 = "SimpleDraweeView"
            java.lang.String r0 = "setPreviewHashImage, base64data is null!"
            com.facebook.common.logging.FLog.d(r1, r0)
            return
        Lf:
            r3 = r10
            com.facebook.drawee.interfaces.DraweeController r1 = r3.getController()
            boolean r0 = r1 instanceof com.facebook.drawee.controller.AbstractDraweeController
            if (r0 == 0) goto L4f
            com.facebook.drawee.controller.AbstractDraweeController r1 = (com.facebook.drawee.controller.AbstractDraweeController) r1
            com.facebook.imagepipeline.request.ImageRequest r8 = r1.getImageRequest()
            boolean r0 = r8 instanceof com.facebook.imagepipeline.request.ImageRequest
            if (r0 == 0) goto L4f
        L22:
            r7 = r12
            if (r8 == 0) goto L35
            r0 = 1
            r8.setPreviewUsed(r0)
            if (r7 == 0) goto L4a
            boolean r0 = r7.isOptVvic()
            if (r0 == 0) goto L4a
            r0 = 3
            r8.setPreviewAlgo(r0)
        L35:
            long r5 = android.os.SystemClock.uptimeMillis()
            X.0z3W r1 = new X.0z3W
            X.0z3Z r2 = new X.0z3Z
            r4 = r13
            r2.<init>(r3, r4, r5, r7, r8, r9)
            X.0z3Q r0 = new X.0z3Q
            r0.<init>()
            r1.<init>(r9, r7, r2, r0)
            return
        L4a:
            r0 = 2
            r8.setPreviewAlgo(r0)
            goto L35
        L4f:
            r8 = 0
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.drawee.view.SimpleDraweeView.setPreviewHashImage(java.lang.String, X.0z3Y, X.0z3S):void");
    }

    public SimpleDraweeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mControllerBuilder = new Lazy<AbstractDraweeControllerBuilder>() { // from class: X.0z3M
            @Override // com.facebook.common.util.Lazy
            public final AbstractDraweeControllerBuilder initialValue() {
                if (!this.LIZ.isInEditMode()) {
                    if (SimpleDraweeView.sDraweecontrollerbuildersupplier == null) {
                        Preconditions.checkNotNull(SimpleDraweeView.sIDraweecontrollerbuildersupplier, "SimpleDraweeView was not initialized!");
                        Preconditions.checkNotNull(SimpleDraweeView.sIDraweecontrollerbuildersupplier.LIZ(), "SimpleDraweeView was not initialized!");
                        SimpleDraweeView.sDraweecontrollerbuildersupplier = SimpleDraweeView.sIDraweecontrollerbuildersupplier.LIZ();
                    }
                    return SimpleDraweeView.sDraweecontrollerbuildersupplier.get();
                }
                return null;
            }
        };
        init(context, attributeSet);
    }

    public void setImageURI(String str, String str2, C1884810z2S c1884810z2S) {
        setImageURI(str, (Object) null);
        if (!TextUtils.isEmpty(str2)) {
            setBlurHashImage(str2, c1884810z2S);
        }
    }

    public void setImageURI(String str, String str2, String str3) {
        Uri uri;
        if (str != null) {
            uri = Uri.parse(str);
        } else {
            uri = null;
        }
        setImageURI(uri, str2, str3, null);
    }

    public void setImageURI(Uri uri, Object obj, boolean z) {
        if (sEnableLazySize && uri != null) {
            AbstractDraweeControllerBuilder abstractDraweeControllerBuilder = this.mControllerBuilder.get();
            abstractDraweeControllerBuilder.setCallerContext(obj);
            abstractDraweeControllerBuilder.setOldController(getController());
            abstractDraweeControllerBuilder.setEnableHeaderBlurhash(z);
            setLazySizeAttach(new LazySizeAttach(ImageRequestBuilder.newBuilderWithSource(uri), abstractDraweeControllerBuilder, this));
            return;
        }
        AbstractDraweeControllerBuilder abstractDraweeControllerBuilder2 = this.mControllerBuilder.get();
        abstractDraweeControllerBuilder2.setCallerContext(obj);
        abstractDraweeControllerBuilder2.setEnableHeaderBlurhash(z);
        setController(abstractDraweeControllerBuilder2.setUri(uri).setOldController(getController()).build());
    }

    public SimpleDraweeView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mControllerBuilder = new Lazy<AbstractDraweeControllerBuilder>() { // from class: X.0z3M
            @Override // com.facebook.common.util.Lazy
            public final AbstractDraweeControllerBuilder initialValue() {
                if (!this.LIZ.isInEditMode()) {
                    if (SimpleDraweeView.sDraweecontrollerbuildersupplier == null) {
                        Preconditions.checkNotNull(SimpleDraweeView.sIDraweecontrollerbuildersupplier, "SimpleDraweeView was not initialized!");
                        Preconditions.checkNotNull(SimpleDraweeView.sIDraweecontrollerbuildersupplier.LIZ(), "SimpleDraweeView was not initialized!");
                        SimpleDraweeView.sDraweecontrollerbuildersupplier = SimpleDraweeView.sIDraweecontrollerbuildersupplier.LIZ();
                    }
                    return SimpleDraweeView.sDraweecontrollerbuildersupplier.get();
                }
                return null;
            }
        };
        init(context, attributeSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setPreviewHashImage(java.lang.String r16, final java.lang.String r17, X.C1885490z3Y r18, final X.InterfaceC1885430z3S r19) {
        /*
            r15 = this;
            r8 = r17
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 == 0) goto L10
            java.lang.String r1 = "SimpleDraweeView"
            java.lang.String r0 = "setPreviewHashImage, base64data is null!"
            com.facebook.common.logging.FLog.d(r1, r0)
            return
        L10:
            r2 = r15
            com.facebook.drawee.interfaces.DraweeController r1 = r2.getController()
            boolean r0 = r1 instanceof com.facebook.drawee.controller.AbstractDraweeController
            if (r0 == 0) goto L57
            com.facebook.drawee.controller.AbstractDraweeController r1 = (com.facebook.drawee.controller.AbstractDraweeController) r1
            com.facebook.imagepipeline.request.ImageRequest r7 = r1.getImageRequest()
            boolean r0 = r7 instanceof com.facebook.imagepipeline.request.ImageRequest
            if (r0 == 0) goto L57
        L23:
            r6 = r18
            if (r7 == 0) goto L37
            r0 = 1
            r7.setPreviewUsed(r0)
            if (r6 == 0) goto L52
            boolean r0 = r6.isOptVvic()
            if (r0 == 0) goto L52
            r0 = 3
            r7.setPreviewAlgo(r0)
        L37:
            long r4 = android.os.SystemClock.uptimeMillis()
            X.0z3W r9 = new X.0z3W
            X.0z3a r1 = new X.0z3a
            r3 = r19
            r1.<init>(r2, r3, r4, r6, r7, r8)
            X.0z3R r14 = new X.0z3R
            r14.<init>()
            r11 = r16
            r10 = r8
            r12 = r6
            r13 = r1
            r9.<init>(r10, r11, r12, r13, r14)
            return
        L52:
            r0 = 2
            r7.setPreviewAlgo(r0)
            goto L37
        L57:
            r7 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.drawee.view.SimpleDraweeView.setPreviewHashImage(java.lang.String, java.lang.String, X.0z3Y, X.0z3S):void");
    }
}
