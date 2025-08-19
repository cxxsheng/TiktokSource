package com.ss.android.ugc.aweme.sticker.reply.comment.view;

import X.C0XNL;
import X.C1214150hak;
import X.C1680520tix;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import defpackage.v2;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes28.dex */
public final class QAStickerContentView extends FrameLayout {
    public int a;
    public View b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12805m;
    public final Lazy n;
    public final Lazy o;

    public final int getStyle() {
        return this.a;
    }

    private final LinearLayout getAvatarListLayout() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final AvatarListOverlapView getAvatarListView() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AvatarListOverlapView) value;
    }

    private final DmtTextView getAvatarRightTextView() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    private final ImageView getBottomIconLeft() {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final DmtTextView getBottomTextRight() {
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    private final ViewGroup getContentLayout() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    private final SimpleDraweeView getMsgEmojiView() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SimpleDraweeView) value;
    }

    private final DmtTextView getMsgEmojiViewTextView() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    private final DmtTextView getTopTextView() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final boolean getAvatarListVisibility() {
        int i = this.a;
        if (i != 0 && i != 2) {
            return false;
        }
        return true;
    }

    public final LinearLayout getBottomActionLayout() {
        Object value = this.f12805m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final ViewGroup getContainer() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final View getDivider() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final DmtTextView getMsgTextView() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final View getRoot() {
        View view = this.b;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("root");
        return null;
    }

    public final String getTextWhenDeleted() {
        int i = this.a;
        if (i != 0 && i != 1) {
            return "此评论已被删除";
        }
        return "此提问已被删除";
    }

    public final void setStyle(int i) {
        this.a = i;
    }

    public final void setRoot(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.b = view;
    }

    public final void LJII(boolean z) {
        int i;
        LinearLayout avatarListLayout = getAvatarListLayout();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        avatarListLayout.setVisibility(i);
    }

    public final int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = this.a;
        if (i != 0 && i != 1) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF168EF9");
    }

    public final void setBottomLayoutState(boolean z) {
        if (z) {
            getBottomActionLayout().setAlpha(1.0f);
        } else {
            getBottomActionLayout().setAlpha(0.5f);
        }
        ViewExtensionsKt.setEnable(getBottomActionLayout(), z);
    }

    public final Drawable LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.a == 2) {
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082b6c);
            if (drawable != null) {
                DrawableCompat.setTint(drawable, LIZIZ(context));
                return drawable;
            }
        } else {
            Drawable drawable2 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08311f);
            if (drawable2 != null) {
                DrawableCompat.setTint(drawable2, LIZIZ(context));
                return drawable2;
            }
        }
        return null;
    }

    public final String LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = this.a;
        if (i != 0 && i != 1) {
            String string = context.getString(R.string.__res_0x7f1172b1);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = context.getString(R.string.__res_0x7f1172b0);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public final String LJ(String str) {
        int i;
        if (str.length() == 0) {
            return null;
        }
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 != 1) {
                i = R.string.__res_0x7f1172b5;
            } else {
                i = R.string.__res_0x7f1172b4;
            }
        } else {
            i = R.string.__res_0x7f1172b3;
        }
        return getContext().getResources().getString(i, str);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.rep5.com4.v.QAStickerContentView", "com_ss_android_ugc_aweme_sticker_reply_comment_view_QAStickerContentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAvatarRightText(String str) {
        if (TextUtils.isEmpty(str)) {
            getAvatarRightTextView().setVisibility(8);
            return;
        }
        if (!ViewExtensionsKt.isVisibile(getAvatarRightTextView())) {
            getAvatarRightTextView().setVisibility(0);
        }
        getAvatarRightTextView().setText(str);
    }

    public final void setCommentMsg(String str) {
        if (TextUtils.isEmpty(str)) {
            getMsgTextView().setVisibility(8);
            return;
        }
        getMsgTextView().setText(str);
        IAVServiceProxy iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false);
        if (iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin != null && iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin.getUiService() != null) {
            EmojiViewHelper.checkEmoji(getMsgTextView());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QAStickerContentView(Context context) throws Throwable {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1037));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1038));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1043));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1042));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1041));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1040));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1031));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1032));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1033));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1039));
        this.f12805m = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1034));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1035));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1036));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2c39, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        setRoot(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public static String LIZ(long j) {
        boolean z;
        if (j <= 0) {
            return "";
        }
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('+');
            sb.append(j);
            return StringBuilderCache.release(sb);
        }
        if (ImSdkSlowDbOpCostLimitSettings.DEFAULT <= j && j < 1000000) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('+');
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf((j / 1000.0d) / 10.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb2.append(str);
            sb2.append(" 万");
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append('+');
        sb3.append(RangesKt___RangesKt.coerceAtMost(j / 10000, 999L));
        sb3.append(" 万");
        return StringBuilderCache.release(sb3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.04HN, android.view.View, com.facebook.drawee.view.DraweeView, com.facebook.drawee.view.SimpleDraweeView, com.ss.android.ugc.aweme.base.ui.RemoteImageView] */
    public final void setAvatarImages(List<C1680520tix> list) {
        AvatarListOverlapView avatarListView = getAvatarListView();
        avatarListView.getClass();
        if (list != null) {
            int size = list.size();
            if (!list.isEmpty()) {
                avatarListView.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(avatarListView);
                int i = 0;
                for (Object obj : CollectionsKt___CollectionsKt.reversed(list)) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C1680520tix c1680520tix = (C1680520tix) obj;
                    if (i < avatarListView.a) {
                        final Context context = avatarListView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        final AttributeSet attributeSet = null;
                        ?? r4 = new CircleImageView(context, attributeSet) { // from class: X.04HN
                            public final Paint r;
                            public final PorterDuffXfermode s;

                            /* renamed from: t, reason: collision with root package name */
                            public Bitmap f1172t;
                            public boolean u;

                            @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
                            public final void onDetachedFromWindow() {
                                super.onDetachedFromWindow();
                                ImageStopLossLanect.clearImage(this);
                            }

                            private final float getXOffset() {
                                return UIUtils.dip2Px(getContext(), -19.0f);
                            }

                            public final void setCrescentEnable(boolean z) {
                                this.u = z;
                                postInvalidate();
                            }

                            @Override // com.ss.android.ugc.aweme.base.ui.CircleImageView, com.ss.android.ugc.aweme.base.ui.AnimatedImageView, com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.rep5.com4.v.CrescentImageView", "com_ss_android_ugc_aweme_sticker_reply_comment_view_CrescentImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            @Override // com.ss.android.ugc.aweme.base.ui.CircleImageView, android.widget.ImageView, android.view.View
                            public final void onDraw(Canvas canvas) {
                                Intrinsics.checkNotNullParameter(canvas, "canvas");
                                if (this.u) {
                                    if (this.f1172t == null) {
                                        int measuredWidth = getMeasuredWidth();
                                        float f = measuredWidth / 2.0f;
                                        this.f1172t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(measuredWidth, getMeasuredHeight(), Bitmap.Config.ALPHA_8);
                                        Bitmap bitmap = this.f1172t;
                                        Intrinsics.checkNotNull(bitmap);
                                        Canvas canvas2 = new Canvas(bitmap);
                                        canvas2.translate(getXOffset(), 0.0f);
                                        canvas2.drawCircle(f, f, f, this.r);
                                    }
                                    int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
                                    super.onDraw(canvas);
                                    this.r.setXfermode(this.s);
                                    Bitmap bitmap2 = this.f1172t;
                                    if (bitmap2 != null) {
                                        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, this.r);
                                    }
                                    this.r.setXfermode(null);
                                    canvas.restoreToCount(iSaveLayer);
                                    return;
                                }
                                super.onDraw(canvas);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, attributeSet);
                                Intrinsics.checkNotNullParameter(context, "context");
                                this.r = new Paint();
                                this.s = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
                                this.u = true;
                            }
                        };
                        if (i == size - 1) {
                            r4.setCrescentEnable(false);
                        }
                        GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) r4.getHierarchy();
                        RoundingParams roundingParams = ((GenericDraweeHierarchy) r4.getHierarchy()).getRoundingParams();
                        if (roundingParams == null) {
                            roundingParams = new RoundingParams();
                        }
                        roundingParams.setBorder(0, com.ss.android.ugc.tools.utils.UIUtils.dip2Px(context, 3.5f));
                        genericDraweeHierarchy.setRoundingParams(roundingParams);
                        int iDip2Px = (int) com.ss.android.ugc.tools.utils.UIUtils.dip2Px(context, 3.5f);
                        r4.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
                        Integer num = c1680520tix.LIZIZ;
                        if (num != null) {
                            FrescoHelper.bindDrawableResource(r4, num.intValue());
                            r4.setCrescentEnable(false);
                        } else {
                            FrescoHelper.LJIIJJI(c1680520tix.LIZ, r4);
                        }
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.ss.android.ugc.tools.utils.UIUtils.dip2Px(context, 31.0f), (int) com.ss.android.ugc.tools.utils.UIUtils.dip2Px(context, 31.0f));
                        layoutParams.gravity = 21;
                        layoutParams.setMarginEnd(((int) com.ss.android.ugc.tools.utils.UIUtils.dip2Px(context, 19.0f)) * i);
                        avatarListView.addView((View) r4, layoutParams);
                    }
                    i = i2;
                }
                return;
            }
        }
        avatarListView.setVisibility(8);
    }

    public final void setTopText(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            getTopTextView().setVisibility(0);
            float fMeasureText = getTopTextView().getPaint().measureText(str);
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 150, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (fRoundToInt >= fMeasureText) {
                getTopTextView().setText(str);
                return;
            }
            int length = str.length() - 4;
            String strSubstring = str.substring(0, length);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("... ");
            String strSubstring2 = str.substring(length, str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb.append(strSubstring2);
            String strRelease = StringBuilderCache.release(sb);
            float fMeasureText2 = getTopTextView().getPaint().measureText(strSubstring);
            float fMeasureText3 = getTopTextView().getPaint().measureText(strRelease);
            while (fRoundToInt - fMeasureText2 < fMeasureText3 && strSubstring.length() - 1 > 0) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                fMeasureText2 = getTopTextView().getPaint().measureText(strSubstring);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strSubstring);
            sb2.append(strRelease);
            getTopTextView().setText(StringBuilderCache.release(sb2));
            return;
        }
        getTopTextView().setVisibility(8);
    }

    public final void LJI(int i, Drawable drawable, String str) {
        getBottomTextRight().setText(str);
        getBottomTextRight().setTextColor(i);
        getBottomIconLeft().setImageDrawable(drawable);
    }

    public final void LJFF(UrlModel urlModel, boolean z, boolean z2) {
        List<String> urlList;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && !urlList.isEmpty()) {
            if (z2) {
                C1214150hak.LJFF(getMsgTextView(), 0);
                getMsgEmojiViewTextView().setText(getResources().getString(R.string.__res_0x7f1116a4));
                getMsgEmojiViewTextView().setVisibility(0);
                getMsgEmojiView().setVisibility(8);
                return;
            }
            float f = 10;
            C1214150hak.LJFF(getMsgTextView(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            getMsgEmojiViewTextView().setVisibility(8);
            getMsgEmojiView().setVisibility(0);
            List<String> urlList2 = urlModel.getUrlList();
            String str = null;
            if (urlList2 != null) {
                str = urlList2.get(0);
            }
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.ARGB_8888);
            imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
            imageDecodeOptionsBuilder.setDecodeAllFrames(false);
            imageDecodeOptionsBuilder.setForceStaticImage(true);
            ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder);
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(getMsgEmojiView().getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(z);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(new ImageRequest[]{imageRequestBuild});
            getMsgEmojiView().setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            ViewGroup.LayoutParams layoutParams = getMsgEmojiView().getLayoutParams();
            if (getMsgTextView().getVisibility() == 0) {
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams2.topMargin = 0;
                    return;
                }
                return;
            }
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
                return;
            }
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            return;
        }
        C1214150hak.LJFF(getMsgTextView(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        getMsgEmojiViewTextView().setVisibility(8);
        getMsgEmojiView().setVisibility(8);
    }
}
