package com.ss.android.ugc.aweme.music.uipack.view;

import X.AbstractC1390720mBX;
import X.C0XNL;
import X.C674970QSu;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.music.uipack.view.MusicUIPackImageTextView;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public final class MusicUIPackImageTextView extends FrameLayout {
    public static final int H = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF");
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public String E;
    public int F;
    public LinearLayout G;
    public SmartImageView a;
    public SmartImageView b;
    public TextView c;
    public LinearLayout d;
    public ImageView e;
    public View f;
    public View g;
    public FrameLayout h;
    public ImageView i;
    public int j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f11409m;
    public boolean n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public Animation f11410t;
    public boolean u;
    public Drawable v;
    public String w;
    public int x;
    public Drawable y;
    public Drawable z;

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000");
    }

    public final void LIZ(float f) {
        SmartImageView smartImageView = this.a;
        SmartImageView smartImageView2 = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            smartImageView = null;
        }
        smartImageView.setAlpha(f);
        SmartImageView smartImageView3 = this.b;
        if (smartImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
        } else {
            smartImageView2 = smartImageView3;
        }
        smartImageView2.setAlpha(f);
    }

    public final void LIZIZ(Bitmap bitmap) {
        SmartImageView smartImageView = this.a;
        SmartImageView smartImageView2 = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            smartImageView = null;
        }
        smartImageView.setImageBitmap(bitmap);
        SmartImageView smartImageView3 = this.a;
        if (smartImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
        } else {
            smartImageView2 = smartImageView3;
        }
        smartImageView2.setPadding(0, 0, 0, 0);
    }

    public final void LIZJ(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        SmartImageView smartImageView = this.a;
        SmartImageView smartImageView2 = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            smartImageView = null;
        }
        smartImageView.setImageDrawable(drawable);
        SmartImageView smartImageView3 = this.a;
        if (smartImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
        } else {
            smartImageView2 = smartImageView3;
        }
        smartImageView2.setPadding(0, 0, 0, 0);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.v.MusicUIPackImageTextView", "com_ss_android_ugc_aweme_music_uipack_view_MusicUIPackImageTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setClickStatusColor(int i) {
        Drawable drawableLIZIZ;
        if (this.l) {
            drawableLIZIZ = C674970QSu.LIZ(i, 0, this.s);
            Intrinsics.checkNotNull(drawableLIZIZ);
        } else {
            drawableLIZIZ = C674970QSu.LIZIZ(i, 0, this.s, this.o);
            Intrinsics.checkNotNull(drawableLIZIZ);
        }
        View view = this.f;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderView");
            view = null;
        }
        view.setBackground(drawableLIZIZ);
    }

    public final void LJ(boolean z) {
        int i;
        TextView textView = null;
        if (this.q) {
            TextView textView2 = this.c;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
                textView2 = null;
            }
            textView2.setSelected(z);
            if (z) {
                if (this.f11409m) {
                    TextView textView3 = this.c;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
                        textView3 = null;
                    }
                    textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c03));
                }
            } else {
                TextView textView4 = this.c;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
                    textView4 = null;
                }
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white));
            }
        }
        if (this.p) {
            View view = this.f;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("borderView");
                view = null;
            }
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        if (z && this.A) {
            TextView textView5 = this.c;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
            } else {
                textView = textView5;
            }
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            return;
        }
        TextView textView6 = this.c;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
            textView6 = null;
        }
        textView6.setEllipsize(null);
    }

    public final Bitmap LJFF(Bitmap bitmap) {
        SmartImageView smartImageView = this.b;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
            smartImageView = null;
        }
        int measuredWidth = smartImageView.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, measuredWidth, measuredWidth, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(measuredWidth, measuredWidth, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, tileMode, tileMode));
        float f = measuredWidth / 2;
        canvas.drawCircle(f, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, 0.0f, 0.0f, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public final void LJI(boolean z) {
        ImageView imageView = null;
        if (z) {
            ImageView imageView2 = this.e;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingImageView");
                imageView2 = null;
            }
            imageView2.clearAnimation();
            ImageView imageView3 = this.e;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingImageView");
                imageView3 = null;
            }
            imageView3.setVisibility(0);
            ImageView imageView4 = this.e;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingImageView");
            } else {
                imageView = imageView4;
            }
            imageView.startAnimation(this.f11410t);
            return;
        }
        ImageView imageView5 = this.e;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingImageView");
            imageView5 = null;
        }
        imageView5.setVisibility(8);
        ImageView imageView6 = this.e;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingImageView");
        } else {
            imageView = imageView6;
        }
        imageView.clearAnimation();
    }

    public final void setText(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() != 0) {
            TextView textView = this.c;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
                textView = null;
            }
            if (((int) textView.getPaint().measureText(charSequence, 0, charSequence.length())) > this.j) {
                if (this.A) {
                    TextView textView3 = this.c;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
                        textView3 = null;
                    }
                    textView3.setGravity(8388611);
                } else {
                    TextView textView4 = this.c;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
                        textView4 = null;
                    }
                    textView4.setGravity(17);
                }
            } else {
                TextView textView5 = this.c;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
                    textView5 = null;
                }
                textView5.setGravity(17);
            }
            LinearLayout linearLayout = this.d;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textLayout");
                linearLayout = null;
            }
            linearLayout.setVisibility(0);
            TextView textView6 = this.c;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
                textView6 = null;
            }
            textView6.setVisibility(0);
            TextView textView7 = this.c;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
            } else {
                textView2 = textView7;
            }
            textView2.setText(charSequence);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicUIPackImageTextView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        int iDp2px;
        int iDp2px2;
        int i;
        Drawable drawableLIZIZ;
        int i2;
        int i3;
        int i4;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11409m = true;
        this.u = true;
        this.A = true;
        this.E = "";
        this.s = (int) UIUtils.dip2Px(context, 2.0f);
        this.f11410t = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f010494);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04019f, R.attr.__res_0x7f0401f0, R.attr.__res_0x7f0402ac, R.attr.__res_0x7f0403ab, R.attr.__res_0x7f04057c, R.attr.__res_0x7f0405cf, R.attr.__res_0x7f040615, R.attr.__res_0x7f040759, R.attr.__res_0x7f04075a, R.attr.__res_0x7f04075b, R.attr.__res_0x7f04075c, R.attr.__res_0x7f04076a, R.attr.__res_0x7f04076b, R.attr.__res_0x7f04076c, R.attr.__res_0x7f04076d, R.attr.__res_0x7f04076e, R.attr.__res_0x7f040770, R.attr.__res_0x7f040771, R.attr.__res_0x7f040772, R.attr.__res_0x7f040783, R.attr.__res_0x7f040784, R.attr.__res_0x7f040785, R.attr.__res_0x7f040787, R.attr.__res_0x7f0407c5, R.attr.__res_0x7f040865, R.attr.__res_0x7f04088e, R.attr.__res_0x7f040926, R.attr.__res_0x7f04094c, R.attr.__res_0x7f040970, R.attr.__res_0x7f040984, R.attr.__res_0x7f0409ad, R.attr.__res_0x7f0409ae, R.attr.__res_0x7f040b36, R.attr.__res_0x7f040bf7, R.attr.__res_0x7f040bfe, R.attr.__res_0x7f040c34, R.attr.__res_0x7f040c35, R.attr.__res_0x7f040d21, R.attr.__res_0x7f040d98, R.attr.__res_0x7f040d9f, R.attr.__res_0x7f040da6, R.attr.__res_0x7f040dbb, R.attr.__res_0x7f040dbc, R.attr.__res_0x7f040dc0, R.attr.__res_0x7f040dc1, R.attr.__res_0x7f040dda, R.attr.__res_0x7f040e09, R.attr.__res_0x7f040eca, R.attr.__res_0x7f040ed9, R.attr.__res_0x7f040eda});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.j = (int) typedArrayObtainStyledAttributes.getDimension(20, 0.0f);
            this.k = (int) typedArrayObtainStyledAttributes.getDimension(19, 0.0f);
            boolean z = typedArrayObtainStyledAttributes.getBoolean(9, false);
            this.l = z;
            this.n = typedArrayObtainStyledAttributes.getBoolean(10, z);
            this.o = (int) typedArrayObtainStyledAttributes.getDimension(32, 0.0f);
            this.p = typedArrayObtainStyledAttributes.getBoolean(13, true);
            this.q = typedArrayObtainStyledAttributes.getBoolean(17, true);
            this.r = typedArrayObtainStyledAttributes.getBoolean(14, false);
            typedArrayObtainStyledAttributes.getBoolean(16, true);
            this.u = typedArrayObtainStyledAttributes.getBoolean(15, true);
            this.w = typedArrayObtainStyledAttributes.getString(45);
            this.v = typedArrayObtainStyledAttributes.getDrawable(25);
            this.x = (int) typedArrayObtainStyledAttributes.getDimension(29, 0.0f);
            typedArrayObtainStyledAttributes.getBoolean(28, false);
            this.A = typedArrayObtainStyledAttributes.getBoolean(39, true);
            this.B = typedArrayObtainStyledAttributes.getBoolean(36, false);
            this.y = typedArrayObtainStyledAttributes.getDrawable(30);
            this.F = typedArrayObtainStyledAttributes.getColor(31, H);
            this.C = (int) typedArrayObtainStyledAttributes.getDimension(40, UIUtils.dip2Px(context, 4.0f));
            this.D = (int) typedArrayObtainStyledAttributes.getDimension(2, UIUtils.dip2Px(context, 4.0f));
            typedArrayObtainStyledAttributes.recycle();
        }
        this.G = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        LinearLayout linearLayout = this.G;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewLayout");
            linearLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        LinearLayout linearLayout2 = this.G;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewLayout");
            linearLayout2 = null;
        }
        linearLayout2.setOrientation(1);
        this.a = new SmartImageView(context);
        this.b = new SmartImageView(context);
        this.c = new TextView(context);
        this.f = new View(context);
        FrameLayout frameLayout = new FrameLayout(context);
        if (this.p) {
            iDp2px = ((this.s * 2) + this.j) - UnitUtils.dp2px(1.0d);
            iDp2px2 = ((this.s * 2) + this.k) - UnitUtils.dp2px(1.0d);
        } else {
            iDp2px = this.j;
            iDp2px2 = this.k;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iDp2px, iDp2px2);
        layoutParams2.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(this.j, this.k);
        layoutParams3.gravity = 17;
        SmartImageView smartImageView = this.a;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            smartImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams3);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(iRoundToInt, iRoundToInt);
        layoutParams4.gravity = 17;
        SmartImageView smartImageView2 = this.b;
        if (smartImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
            smartImageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams4);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iDp2px, iDp2px2);
        View view = this.f;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderView");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams5);
        this.e = new ImageView(context);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = 17;
        ImageView imageView = this.e;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingImageView");
            imageView = null;
        }
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f0825df));
        ImageView imageView2 = this.e;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingImageView");
            imageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams6);
        SmartImageView smartImageView3 = this.a;
        if (smartImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            smartImageView3 = null;
        }
        frameLayout.addView(smartImageView3);
        SmartImageView smartImageView4 = this.b;
        if (smartImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
            smartImageView4 = null;
        }
        frameLayout.addView(smartImageView4);
        View view2 = this.f;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderView");
            view2 = null;
        }
        frameLayout.addView(view2);
        ImageView imageView3 = this.e;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingImageView");
            imageView3 = null;
        }
        frameLayout.addView(imageView3);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(this.j, -2);
        layoutParams7.gravity = 1;
        layoutParams7.topMargin = this.C;
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.d = linearLayout3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams7);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams8.weight = 1.0f;
        layoutParams8.gravity = 1;
        TextView textView = this.c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams8);
        TextView textView2 = this.c;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
            textView2 = null;
        }
        textView2.setGravity(17);
        LinearLayout linearLayout4 = this.d;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textLayout");
            linearLayout4 = null;
        }
        TextView textView3 = this.c;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
            textView3 = null;
        }
        linearLayout4.addView(textView3);
        this.g = new View(context);
        int iDip2Px = (int) UIUtils.dip2Px(context, 6.0f);
        if (this.u) {
            FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(iDip2Px, iDip2Px);
            layoutParams9.gravity = 8388661;
            View view3 = this.g;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dotView");
                view3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams9);
            View view4 = this.g;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dotView");
                view4 = null;
            }
            frameLayout.addView(view4);
        } else {
            LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(iDip2Px, iDip2Px);
            layoutParams10.gravity = 8388661;
            layoutParams10.weight = 0.0f;
            View view5 = this.g;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dotView");
                view5 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams10);
            LinearLayout linearLayout5 = this.d;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textLayout");
                linearLayout5 = null;
            }
            View view6 = this.g;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dotView");
                view6 = null;
            }
            linearLayout5.addView(view6);
        }
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(this.j, -2);
        layoutParams11.gravity = 1;
        layoutParams11.topMargin = this.D;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams11);
        ImageView imageView4 = new ImageView(context);
        this.i = imageView4;
        imageView4.setImageResource(R.drawable.__res_0x7f0805eb);
        int iDip2Px2 = (int) UIUtils.dip2Px(context, 4.0f);
        FrameLayout.LayoutParams layoutParams12 = new FrameLayout.LayoutParams(iDip2Px2, iDip2Px2);
        layoutParams12.gravity = 1;
        ImageView imageView5 = this.i;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDotView");
            imageView5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView5, layoutParams12);
        FrameLayout frameLayout3 = this.h;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDotLayout");
            frameLayout3 = null;
        }
        ImageView imageView6 = this.i;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDotView");
            imageView6 = null;
        }
        frameLayout3.addView(imageView6);
        LinearLayout linearLayout6 = this.G;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewLayout");
            linearLayout6 = null;
        }
        linearLayout6.addView(frameLayout);
        LinearLayout linearLayout7 = this.G;
        if (linearLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewLayout");
            linearLayout7 = null;
        }
        LinearLayout linearLayout8 = this.d;
        if (linearLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textLayout");
            linearLayout8 = null;
        }
        linearLayout7.addView(linearLayout8);
        LinearLayout linearLayout9 = this.G;
        if (linearLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewLayout");
            linearLayout9 = null;
        }
        FrameLayout frameLayout4 = this.h;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDotLayout");
            frameLayout4 = null;
        }
        linearLayout9.addView(frameLayout4);
        LinearLayout linearLayout10 = this.G;
        if (linearLayout10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewLayout");
            linearLayout10 = null;
        }
        addView(linearLayout10);
        RoundingParams roundingParams = new RoundingParams();
        GenericDraweeHierarchy genericDraweeHierarchyBuild = new GenericDraweeHierarchyBuilder(getResources()).build();
        int i5 = this.F;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c03);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061bfa);
        if (this.l) {
            roundingParams.setRoundAsCircle(true);
            genericDraweeHierarchyBuild.setRoundingParams(roundingParams);
            if (this.y == null) {
                i = 0;
                this.y = C674970QSu.LIZ(i5, i5, 0);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            roundingParams.setRoundAsCircle(false);
            roundingParams.setCornersRadius(this.o);
            if (this.y == null) {
                this.y = C674970QSu.LIZIZ(i5, i5, 0, this.o);
            }
        }
        if (this.n) {
            drawableLIZIZ = C674970QSu.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, i, this.s);
            Intrinsics.checkNotNullExpressionValue(drawableLIZIZ, "createCircleNormalDrawable(...)");
            this.z = C674970QSu.LIZ(i5, i5, i);
        } else {
            drawableLIZIZ = C674970QSu.LIZIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, i, this.s, this.o);
            Intrinsics.checkNotNullExpressionValue(drawableLIZIZ, "createRectNormalDrawable(...)");
            this.z = C674970QSu.LIZIZ(i5, i5, i, this.o);
        }
        genericDraweeHierarchyBuild.setRoundingParams(roundingParams);
        genericDraweeHierarchyBuild.setPlaceholderImage(this.y);
        genericDraweeHierarchyBuild.setFailureImage(this.y);
        SmartImageView smartImageView5 = this.a;
        if (smartImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            smartImageView5 = null;
        }
        smartImageView5.setHierarchy(genericDraweeHierarchyBuild);
        SmartImageView smartImageView6 = this.a;
        if (smartImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            smartImageView6 = null;
        }
        int i6 = this.x;
        smartImageView6.setPadding(i6, i6, i6, i6);
        if (this.B) {
            SmartImageView smartImageView7 = this.a;
            if (smartImageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageView");
                smartImageView7 = null;
            }
            smartImageView7.setBackground(this.z);
        }
        RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(13.0f);
        SmartImageView smartImageView8 = this.b;
        if (smartImageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
            smartImageView8 = null;
        }
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(getResources());
        genericDraweeHierarchyBuilder.setRoundingParams(roundingParamsFromCornersRadius);
        smartImageView8.setHierarchy(genericDraweeHierarchyBuilder.build());
        View view7 = this.f;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderView");
            view7 = null;
        }
        view7.setBackground(drawableLIZIZ);
        View view8 = this.f;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderView");
            view8 = null;
        }
        view8.setVisibility(8);
        ImageView imageView7 = this.e;
        if (imageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingImageView");
            imageView7 = null;
        }
        imageView7.setVisibility(8);
        LinearLayout linearLayout11 = this.d;
        if (linearLayout11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textLayout");
            linearLayout11 = null;
        }
        if (this.q) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout11.setVisibility(i2);
        TextView textView4 = this.c;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
            textView4 = null;
        }
        if (this.q) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        textView4.setVisibility(i3);
        if (this.A) {
            this.A = true;
            TextView textView5 = this.c;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
                textView5 = null;
            }
            textView5.setSingleLine();
            TextView textView6 = this.c;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
                textView6 = null;
            }
            textView6.setHorizontalFadingEdgeEnabled(true);
            TextView textView7 = this.c;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
                textView7 = null;
            }
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView7.setFadingEdgeLength((int) UIUtils.dip2Px(context2, 4.0f));
        }
        TextView textView8 = this.c;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
            textView8 = null;
        }
        textView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white));
        TextView textView9 = this.c;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
            textView9 = null;
        }
        textView9.setTextSize(1, 11.0f);
        TextView textView10 = this.c;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dmtTextView");
            textView10 = null;
        }
        textView10.setTypeface(Typeface.defaultFromStyle(0));
        Drawable drawableLIZ = C674970QSu.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, this.s);
        View view9 = this.g;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dotView");
            view9 = null;
        }
        view9.setBackground(drawableLIZ);
        View view10 = this.g;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dotView");
            view10 = null;
        }
        view10.setVisibility(8);
        if (this.v != null) {
            SmartImageView smartImageView9 = this.a;
            if (smartImageView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageView");
                smartImageView9 = null;
            }
            smartImageView9.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            SmartImageView smartImageView10 = this.a;
            if (smartImageView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageView");
                smartImageView10 = null;
            }
            smartImageView10.setImageDrawable(this.v);
            SmartImageView smartImageView11 = this.a;
            if (smartImageView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageView");
                smartImageView11 = null;
            }
            smartImageView11.setBackground(this.z);
        }
        if (!TextUtils.isEmpty(this.w)) {
            setText(this.w);
        }
        boolean z2 = this.r;
        FrameLayout frameLayout5 = this.h;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDotLayout");
            frameLayout5 = null;
        }
        if (z2) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        frameLayout5.setVisibility(i4);
    }

    public final void LIZLLL(final String url, boolean z, final AbstractC1390720mBX abstractC1390720mBX) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!TextUtils.isEmpty(url) && !TextUtils.equals(this.E, url)) {
            this.E = url;
            SmartImageView smartImageView = this.b;
            SmartImageView smartImageView2 = null;
            if (smartImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarView");
                smartImageView = null;
            }
            smartImageView.setVisibility(4);
            if (abstractC1390720mBX != null && abstractC1390720mBX.LIZ()) {
                if (z) {
                    abstractC1390720mBX.LIZJ();
                    SmartImageView smartImageView3 = this.a;
                    if (smartImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imageView");
                        smartImageView3 = null;
                    }
                    smartImageView3.setController(null);
                    abstractC1390720mBX.LIZIZ();
                    Fresco.getImagePipeline().fetchDecodedImage(ImageRequest.fromUri(Uri.parse(url)), abstractC1390720mBX).subscribe(new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: com.ss.android.ugc.aweme.music.uipack.view.MusicUIPackImageTextView$loadIconImageWithFresco$1
                        @Override // com.facebook.datasource.BaseDataSubscriber
                        public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                            dataSource.close();
                            SmartImageView smartImageView4 = this.LIZ.a;
                            if (smartImageView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("imageView");
                                smartImageView4 = null;
                            }
                            AVFrescoHelper.bindImage(smartImageView4, url, abstractC1390720mBX);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
                        @Override // com.facebook.datasource.BaseDataSubscriber
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onNewResultImpl(com.facebook.datasource.DataSource<com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>> r12) {
                            /*
                                Method dump skipped, instructions count: 283
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.view.MusicUIPackImageTextView$loadIconImageWithFresco$1.onNewResultImpl(com.facebook.datasource.DataSource):void");
                        }
                    }, CallerThreadExecutor.getInstance());
                    return;
                }
                SmartImageView smartImageView4 = this.a;
                if (smartImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageView");
                } else {
                    smartImageView2 = smartImageView4;
                }
                AVFrescoHelper.bindImage(smartImageView2, url, abstractC1390720mBX);
                return;
            }
            if (z) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(url);
                lightenImageRequestBuilderLoad.with(getContext());
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0kzy
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(url);
                        SmartImageView smartImageView5 = this.a.a;
                        if (smartImageView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("imageView");
                            smartImageView5 = null;
                        }
                        lightenImageRequestBuilderLoad2.into(smartImageView5);
                        lightenImageRequestBuilderLoad2.display();
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        Drawable drawableLIZ;
                        if (bitmap == null || (drawableLIZ = C2293861Ejl.LIZ(this.a.LJFF(bitmap))) == null) {
                            return;
                        }
                        SmartImageView smartImageView5 = this.a.b;
                        SmartImageView smartImageView6 = null;
                        if (smartImageView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
                            smartImageView5 = null;
                        }
                        smartImageView5.setImageDrawable(drawableLIZ);
                        SmartImageView smartImageView7 = this.a.b;
                        if (smartImageView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
                            smartImageView7 = null;
                        }
                        smartImageView7.setVisibility(0);
                        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
                        FamiliarToolsToolsServiceImpl.LJIIIZ().LJFF();
                        int iLJI = C2255171D8m.LIZ.LJI(bitmap);
                        MusicUIPackImageTextView musicUIPackImageTextView = this.a;
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setGradientType(0);
                        gradientDrawable.setColor(iLJI);
                        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                        gradientDrawable.setShape(0);
                        gradientDrawable.setCornerRadius(musicUIPackImageTextView.o);
                        SmartImageView smartImageView8 = musicUIPackImageTextView.a;
                        if (smartImageView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("imageView");
                        } else {
                            smartImageView6 = smartImageView8;
                        }
                        smartImageView6.setImageDrawable(gradientDrawable);
                    }
                });
                return;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(url);
            SmartImageView smartImageView5 = this.a;
            if (smartImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageView");
            } else {
                smartImageView2 = smartImageView5;
            }
            lightenImageRequestBuilderLoad2.into(smartImageView2);
            lightenImageRequestBuilderLoad2.display();
        }
    }
}
