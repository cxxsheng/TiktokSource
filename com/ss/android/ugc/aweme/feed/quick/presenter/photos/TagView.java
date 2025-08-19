package com.ss.android.ugc.aweme.feed.quick.presenter.photos;

import X.C0XNL;
import X.C1666900tMz;
import X.C1666910tN0;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.LifeCardTagInteractionStickerStruct;
import com.ss.ugc.aweme.TagBean;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class TagView extends FrameLayout {
    public final TagBean a;
    public final TagViewConfig b;
    public final C1666910tN0 c;
    public final GraduallyHorizontalShowAnimation d;
    public final BackGround e;
    public final Text f;
    public final C1666900tMz g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final Lazy k;
    public Function2<? super TagBean, ? super TagView, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public Float[] f10056m;
    public boolean n;
    public final Lazy o;

    public final TagBean getBean() {
        return this.a;
    }

    public final Function2<TagBean, TagView, Unit> getOnShowSuccessCallback() {
        return this.l;
    }

    public final Float[] getResultPointPosition() {
        return this.f10056m;
    }

    public final boolean getUseNewTagViewGroupSize() {
        return this.n;
    }

    private final int getOffsetY() {
        return (-getMeasuredHeight()) / 2;
    }

    public final void LJI() {
        getBreathAnimator().cancel();
    }

    public final class BackGround {
        public final RectF LIZ = new RectF();
        public final Paint LIZIZ;
        public final RectF LIZJ;
        public final Lazy LIZLLL;
        public final Lazy LJ;
        public final Lazy LJFF;
        public final Lazy LJI;
        public final int LJII;

        public final float LIZIZ() {
            return ((Number) this.LJFF.getValue()).floatValue();
        }

        public final float LIZJ() {
            return ((Number) this.LIZLLL.getValue()).floatValue();
        }

        public BackGround() {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(TagView.this.getResources(), R.color.__res_0x7f06007e));
            paint.setStyle(Paint.Style.FILL);
            this.LIZIZ = paint;
            this.LIZJ = new RectF();
            this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(TagView.this, 422));
            this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 420));
            this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(TagView.this, 419));
            this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(TagView.this, 421));
            this.LJII = (int) TagView.this.LIZ(19.0f);
        }

        public final void LIZ(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            if (TagView.this.f.LIZIZ.getLineCount() == 1 && !TagView.this.i) {
                RectF rectF = this.LIZ;
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, this.LIZ.height() / 2.0f, this.LIZIZ);
                RectF rectF2 = this.LIZJ;
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, this.LIZJ.height() / 2.0f, (Paint) this.LJ.getValue());
                return;
            }
            canvas.drawRoundRect(this.LIZ, LIZIZ(), LIZIZ(), this.LIZIZ);
            canvas.drawRoundRect(this.LIZJ, ((Number) this.LJI.getValue()).floatValue(), ((Number) this.LJI.getValue()).floatValue(), (Paint) this.LJ.getValue());
        }
    }

    public final class Text {
        public final Lazy LIZ;
        public final TextView LIZIZ;
        public final TextView LIZJ;
        public final int LIZLLL;
        public final int LJ;
        public final int LJFF;
        public final int LJI;

        public final int LIZ() {
            return ((Number) this.LIZ.getValue()).intValue();
        }

        public Text() {
            String str;
            this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(TagView.this, 423));
            TextView textView = new TextView(TagView.this.getContext());
            textView.setTextSize(TagView.this.b.LJI());
            textView.setTextColor(-1);
            textView.setGravity(19);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine();
            this.LIZIZ = textView;
            TextView textView2 = new TextView(TagView.this.getContext());
            textView2.setTextSize(TagView.this.b.LJII());
            textView2.setTextColor(-1073741825);
            textView2.setGravity(8388627);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setSingleLine();
            this.LIZJ = textView2;
            this.LIZLLL = (int) TagView.this.LIZ(12.0f);
            this.LJ = (int) TagView.this.LIZ(9.0f);
            this.LJFF = (int) TagView.this.LIZ(24.0f);
            this.LJI = (int) TagView.this.LIZ(20.0f);
            TagInteractionStickerStruct tagInteractStruct = TagView.this.getBean().getTagInteractStruct();
            if (tagInteractStruct != null) {
                str = tagInteractStruct.title;
            } else {
                str = null;
            }
            textView.setText(str);
            TagView.this.addView(textView);
            TagInteractionStickerStruct tagInteractStruct2 = TagView.this.getBean().getTagInteractStruct();
            textView2.setText(tagInteractStruct2 != null ? tagInteractStruct2.subTitle : null);
            TagView.this.addView(textView2);
        }
    }

    private final ValueAnimator getBreathAnimator() {
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    private final int getOffsetX() {
        return -((int) this.c.LIZIZ());
    }

    public final void LJFF() {
        getBreathAnimator().cancel();
        getBreathAnimator().start();
    }

    public final int getTouchMargin() {
        return ((Number) this.k.getValue()).intValue();
    }

    public final void setOnShowSuccessCallback(Function2<? super TagBean, ? super TagView, Unit> function2) {
        this.l = function2;
    }

    public final void setUseNewTagViewGroupSize(boolean z) {
        this.n = z;
    }

    public final float LIZ(float f) {
        return this.b.LIZ(f);
    }

    public final void setResultPointPosition(Float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<set-?>");
        this.f10056m = fArr;
    }

    public final class GraduallyHorizontalShowAnimation {
        public float LIZIZ;
        public final Lazy LIZLLL;
        public final Path LIZ = new Path();
        public int LIZJ = 1;

        public GraduallyHorizontalShowAnimation() {
            this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(this, TagView.this, 34));
        }
    }

    public static boolean LJ(TagBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        TagInteractionStickerStruct tagInteractStruct = bean.getTagInteractStruct();
        if (tagInteractStruct != null && tagInteractStruct.type == 7) {
            return true;
        }
        return false;
    }

    public final int LIZJ(int i) {
        float x;
        if (LJII(this.a)) {
            x = this.a.getGlobalX();
        } else {
            x = this.a.getX();
        }
        return (int) ((x * i) + getOffsetX());
    }

    public final int LIZLLL(int i) {
        float y;
        if (LJII(this.a)) {
            y = this.a.getGlobalY();
        } else {
            y = this.a.getY();
        }
        return (int) ((y * i) + getOffsetY());
    }

    public final boolean LJII(TagBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        if (!this.n || bean.getGlobalContainerWidth() <= 0.0f || bean.getGlobalContainerHeight() <= 0.0f || bean.getGlobalX() <= 0.0f || bean.getGlobalY() <= 0.0f) {
            return false;
        }
        return true;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.ph.TagView", "com_ss_android_ugc_aweme_feed_quick_presenter_photos_TagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float fWidth;
        float fWidth2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.b.LJIIJJI()) {
            GraduallyHorizontalShowAnimation graduallyHorizontalShowAnimation = this.d;
            graduallyHorizontalShowAnimation.getClass();
            int i = graduallyHorizontalShowAnimation.LIZJ;
            if (i != 1) {
                if (i == 2) {
                    graduallyHorizontalShowAnimation.LIZ.reset();
                    TagView tagView = TagView.this;
                    RectF rectF = tagView.e.LIZ;
                    float f = rectF.top;
                    float f2 = rectF.bottom;
                    if (tagView.h) {
                        fWidth = rectF.right - (rectF.width() * graduallyHorizontalShowAnimation.LIZIZ);
                    } else {
                        fWidth = rectF.left;
                    }
                    TagView tagView2 = TagView.this;
                    if (tagView2.h) {
                        fWidth2 = tagView2.e.LIZ.right;
                    } else {
                        RectF rectF2 = tagView2.e.LIZ;
                        fWidth2 = rectF2.left + (rectF2.width() * graduallyHorizontalShowAnimation.LIZIZ);
                    }
                    canvas.save();
                    graduallyHorizontalShowAnimation.LIZ.addRoundRect(fWidth, f, fWidth2, f2, TagView.this.e.LIZIZ(), TagView.this.e.LIZIZ(), Path.Direction.CW);
                    TagView tagView3 = TagView.this;
                    if (tagView3.h) {
                        Path path = graduallyHorizontalShowAnimation.LIZ;
                        int measuredWidth = tagView3.getMeasuredWidth();
                        TagView tagView4 = TagView.this;
                        path.addRect(measuredWidth - tagView4.e.LJII, 0.0f, tagView4.getMeasuredWidth(), TagView.this.getHeight(), Path.Direction.CW);
                    } else {
                        graduallyHorizontalShowAnimation.LIZ.addRect(0.0f, 0.0f, tagView3.e.LJII, tagView3.getHeight(), Path.Direction.CW);
                    }
                    canvas.clipPath(graduallyHorizontalShowAnimation.LIZ);
                    TagView.this.c.LIZ(canvas);
                    canvas.saveLayerAlpha(fWidth, f, fWidth2, f2, (int) (255 * graduallyHorizontalShowAnimation.LIZIZ));
                    TagView.this.e.LIZ(canvas);
                    return;
                }
                return;
            }
            canvas.save();
            TagView tagView5 = TagView.this;
            if (tagView5.h) {
                int measuredWidth2 = tagView5.getMeasuredWidth();
                TagView tagView6 = TagView.this;
                canvas.clipRect(measuredWidth2 - tagView6.e.LJII, 0, tagView6.getMeasuredWidth(), TagView.this.getHeight());
            } else {
                canvas.clipRect(0, 0, tagView5.e.LJII, tagView5.getHeight());
            }
            TagView.this.c.LIZ(canvas);
            return;
        }
        this.c.LIZ(canvas);
        this.e.LIZ(canvas);
    }

    public final Pair<Integer, Integer> LIZIZ(int i, int i2) {
        return new Pair<>(Integer.valueOf(i - getOffsetX()), Integer.valueOf(i2 - getOffsetY()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagView(Context context, TagBean bean) {
        TagViewConfig tagViewConfig;
        boolean z;
        String str;
        boolean z2;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.a = bean;
        TagInteractionStickerStruct tagInteractStruct = bean.getTagInteractStruct();
        if (tagInteractStruct != null && tagInteractStruct.type == 6) {
            tagViewConfig = new AdTagViewConfig(context);
        } else {
            tagViewConfig = new TagViewConfig(context);
        }
        this.b = tagViewConfig;
        this.c = new C1666910tN0(this);
        this.d = new GraduallyHorizontalShowAnimation();
        this.e = new BackGround();
        this.f = new Text();
        this.g = new C1666900tMz(this);
        TagInteractionStickerStruct tagInteractStruct2 = bean.getTagInteractStruct();
        if (tagInteractStruct2 != null && tagInteractStruct2.orientation == 0) {
            z = true;
        } else {
            z = false;
        }
        this.h = !z;
        TagInteractionStickerStruct tagInteractStruct3 = bean.getTagInteractStruct();
        if (tagInteractStruct3 != null) {
            str = tagInteractStruct3.subTitle;
        } else {
            str = null;
        }
        this.i = StringUtilKt.isNotNullOrEmpty(str);
        TagInteractionStickerStruct tagInteractStruct4 = bean.getTagInteractStruct();
        if (tagInteractStruct4 != null && tagInteractStruct4.type > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.j = z2;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 424));
        this.f10056m = new Float[]{Float.valueOf(bean.getX()), Float.valueOf(bean.getY())};
        setWillNotDraw(false);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 288));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0152  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r12, int r13) {
        /*
            Method dump skipped, instructions count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagView.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        BackGround backGround = this.e;
        if (TagView.this.h) {
            backGround.LIZ.left = backGround.LIZJ();
            backGround.LIZ.right = (TagView.this.getWidth() - backGround.LJII) - backGround.LIZJ();
        } else {
            backGround.LIZ.left = backGround.LJII + backGround.LIZJ();
            backGround.LIZ.right = TagView.this.getWidth() - backGround.LIZJ();
        }
        backGround.LIZ.top = backGround.LIZJ() + TagView.this.getTouchMargin();
        backGround.LIZ.bottom = (TagView.this.getHeight() - backGround.LIZJ()) - TagView.this.getTouchMargin();
        if (TagView.this.h) {
            float f = 2;
            backGround.LIZJ.left = backGround.LIZJ() / f;
            backGround.LIZJ.right = (TagView.this.getWidth() - backGround.LJII) - (backGround.LIZJ() / f);
        } else {
            float f2 = 2;
            backGround.LIZJ.left = backGround.LJII + (backGround.LIZJ() / f2);
            backGround.LIZJ.right = TagView.this.getWidth() - (backGround.LIZJ() / f2);
        }
        float f3 = 2;
        backGround.LIZJ.top = (backGround.LIZJ() / f3) + TagView.this.getTouchMargin();
        backGround.LIZJ.bottom = (TagView.this.getHeight() - (backGround.LIZJ() / f3)) - TagView.this.getTouchMargin();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int iLIZ;
        int measuredHeight;
        int measuredHeight2;
        TagInteractionStickerStruct tagInteractStruct;
        LifeCardTagInteractionStickerStruct lifeCardTagInteractionStickerStruct;
        int measuredHeight3;
        int length;
        String str;
        String str2;
        int measuredHeight4;
        int measuredHeight5;
        TagInteractionStickerStruct tagInteractStruct2;
        LifeCardTagInteractionStickerStruct lifeCardTagInteractionStickerStruct2;
        Text text = this.f;
        TagView tagView = TagView.this;
        if (tagView.j) {
            i5 = text.LJFF;
        } else {
            i5 = text.LIZLLL;
        }
        int length2 = 0;
        if (LJ(tagView.getBean()) && (tagInteractStruct2 = TagView.this.getBean().getTagInteractStruct()) != null && (lifeCardTagInteractionStickerStruct2 = tagInteractStruct2.lifeCardTag) != null && lifeCardTagInteractionStickerStruct2.prefixIcon == 0) {
            i5 = text.LIZLLL;
        }
        TagInteractionStickerStruct tagInteractStruct3 = TagView.this.a.getTagInteractStruct();
        if (tagInteractStruct3 != null && tagInteractStruct3.type == 6 && !TagView.this.i) {
            iLIZ = 0;
        } else {
            iLIZ = text.LIZ();
        }
        if (TagView.this.h) {
            int measuredHeight6 = text.LIZIZ.getMeasuredHeight();
            if (TagView.this.i) {
                measuredHeight5 = text.LIZJ.getMeasuredHeight();
            } else {
                measuredHeight5 = 0;
            }
            int i6 = measuredHeight6 + measuredHeight5;
            int height = (TagView.this.getHeight() - i6) / 2;
            int height2 = (TagView.this.getHeight() + i6) / 2;
            TextView textView = text.LIZIZ;
            textView.layout(i5, height - iLIZ, textView.getMeasuredWidth() + i5, (height + text.LIZIZ.getMeasuredHeight()) - iLIZ);
            if (TagView.this.i) {
                TextView textView2 = text.LIZJ;
                textView2.layout(i5, (height2 - textView2.getMeasuredHeight()) - text.LIZ(), text.LIZJ.getMeasuredWidth() + i5, height2 - text.LIZ());
            }
        } else {
            int measuredHeight7 = text.LIZIZ.getMeasuredHeight();
            if (TagView.this.i) {
                measuredHeight = text.LIZJ.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            int i7 = measuredHeight7 + measuredHeight;
            int height3 = (TagView.this.getHeight() - i7) / 2;
            int height4 = (TagView.this.getHeight() + i7) / 2;
            TextView textView3 = text.LIZIZ;
            textView3.layout(TagView.this.e.LJII + i5, height3 - iLIZ, textView3.getMeasuredWidth() + i5 + TagView.this.e.LJII, (height3 + text.LIZIZ.getMeasuredHeight()) - iLIZ);
            TagView tagView2 = TagView.this;
            if (tagView2.i) {
                if (LJ(tagView2.getBean())) {
                    TextView textView4 = text.LIZJ;
                    textView4.layout(text.LJ + TagView.this.e.LJII, (height4 - textView4.getMeasuredHeight()) - text.LIZ(), text.LJ + text.LIZJ.getMeasuredWidth() + TagView.this.e.LJII, height4 - text.LIZ());
                } else {
                    TextView textView5 = text.LIZJ;
                    textView5.layout(TagView.this.e.LJII + i5, (height4 - textView5.getMeasuredHeight()) - text.LIZ(), i5 + text.LIZJ.getMeasuredWidth() + TagView.this.e.LJII, height4 - text.LIZ());
                }
            }
        }
        C1666900tMz c1666900tMz = this.g;
        TagView tagView3 = c1666900tMz.LJII;
        if (tagView3.j) {
            if (tagView3.h) {
                int i8 = c1666900tMz.LIZJ;
                int measuredHeight8 = tagView3.f.LIZIZ.getMeasuredHeight();
                TagView tagView4 = c1666900tMz.LJII;
                if (tagView4.i) {
                    measuredHeight4 = tagView4.f.LIZJ.getMeasuredHeight();
                } else {
                    measuredHeight4 = 0;
                }
                int height5 = (c1666900tMz.LJII.getHeight() - (measuredHeight8 + measuredHeight4)) / 2;
                int measuredHeight9 = c1666900tMz.LJII.f.LIZIZ.getMeasuredHeight();
                ImageView imageView = c1666900tMz.LIZ;
                int i9 = c1666900tMz.LIZIZ;
                imageView.layout(i8, ((measuredHeight9 - i9) / 2) + height5, i8 + i9, ((measuredHeight9 + i9) / 2) + height5);
            } else if (LJ(tagView3.getBean()) && (tagInteractStruct = c1666900tMz.LJII.getBean().getTagInteractStruct()) != null && (lifeCardTagInteractionStickerStruct = tagInteractStruct.lifeCardTag) != null && lifeCardTagInteractionStickerStruct.prefixIcon == 0) {
                c1666900tMz.LIZ.layout(0, 0, 0, 0);
            } else {
                TagView tagView5 = c1666900tMz.LJII;
                int i10 = tagView5.e.LJII + c1666900tMz.LIZJ;
                int measuredHeight10 = tagView5.f.LIZIZ.getMeasuredHeight();
                TagView tagView6 = c1666900tMz.LJII;
                if (tagView6.i) {
                    measuredHeight2 = tagView6.f.LIZJ.getMeasuredHeight();
                } else {
                    measuredHeight2 = 0;
                }
                int height6 = (c1666900tMz.LJII.getHeight() - (measuredHeight10 + measuredHeight2)) / 2;
                int measuredHeight11 = c1666900tMz.LJII.f.LIZIZ.getMeasuredHeight();
                ImageView imageView2 = c1666900tMz.LIZ;
                int i11 = c1666900tMz.LIZIZ;
                imageView2.layout(i10, ((measuredHeight11 - i11) / 2) + height6, i10 + i11, ((measuredHeight11 + i11) / 2) + height6);
            }
            int right = c1666900tMz.LJII.f.LIZIZ.getRight() + c1666900tMz.LJFF;
            int measuredHeight12 = c1666900tMz.LJII.f.LIZIZ.getMeasuredHeight();
            TagView tagView7 = c1666900tMz.LJII;
            if (tagView7.i) {
                measuredHeight3 = tagView7.f.LIZJ.getMeasuredHeight();
            } else {
                measuredHeight3 = 0;
            }
            int height7 = (c1666900tMz.LJII.getHeight() - (measuredHeight12 + measuredHeight3)) / 2;
            int measuredHeight13 = c1666900tMz.LJII.f.LIZIZ.getMeasuredHeight();
            if (LJ(c1666900tMz.LJII.getBean())) {
                TagView tagView8 = c1666900tMz.LJII;
                if (tagView8.i) {
                    TagInteractionStickerStruct tagInteractStruct4 = tagView8.getBean().getTagInteractStruct();
                    if (tagInteractStruct4 != null && (str2 = tagInteractStruct4.subTitle) != null) {
                        length = str2.length();
                    } else {
                        length = 0;
                    }
                    TagInteractionStickerStruct tagInteractStruct5 = c1666900tMz.LJII.getBean().getTagInteractStruct();
                    if (tagInteractStruct5 != null && (str = tagInteractStruct5.title) != null) {
                        length2 = str.length();
                    }
                    if (length > length2) {
                        ImageView imageView3 = c1666900tMz.LIZLLL;
                        int i12 = right - c1666900tMz.LJI;
                        int i13 = c1666900tMz.LJ;
                        imageView3.layout(i12, ((measuredHeight13 - i13) / 2) + height7, i12 + i13, ((measuredHeight13 + i13) / 2) + height7);
                        return;
                    }
                }
            }
            ImageView imageView4 = c1666900tMz.LIZLLL;
            int i14 = c1666900tMz.LJ;
            imageView4.layout(right, ((measuredHeight13 - i14) / 2) + height7, right + i14, ((measuredHeight13 + i14) / 2) + height7);
            return;
        }
        c1666900tMz.LIZ.layout(0, 0, 0, 0);
        c1666900tMz.LIZLLL.layout(0, 0, 0, 0);
    }
}
