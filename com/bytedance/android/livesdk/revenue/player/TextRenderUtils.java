package com.bytedance.android.livesdk.revenue.player;

import X.AbstractC1597450rYy;
import X.C1587540rIz;
import X.C1597160rYV;
import X.C1597180rYX;
import X.C1597440rYx;
import X.C1605660rmD;
import X.C1605840rmV;
import X.C658270Pl8;
import X.InterfaceC1605670rmE;
import X.InterfaceC1605720rmJ;
import X.InterfaceC20938116ps;
import Y.AActionS586S0100000_23;
import Y.AFunctionS464S0100000_32;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.net.Uri;
import android.text.Spannable;
import android.text.SpannableString;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.dress.config.TextAlignType;
import com.bytedance.android.livesdk.revenue.player.TextRenderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.functions.BiFunction;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes27.dex */
public final class TextRenderUtils implements InterfaceC1605670rmE {
    public final InterfaceC1605720rmJ LIZ;

    public TextRenderUtils(C1605840rmV deps) {
        Intrinsics.checkNotNullParameter(deps, "deps");
        this.LIZ = deps;
    }

    public final C1587540rIz LJFF(Map<String, ? extends ITextPiece> map) {
        C1587540rIz c1587540rIz = new C1587540rIz();
        if (this.LIZ.isAnchor() || ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).isAudienceLinkEngineOn()) {
            c1587540rIz.LJIIJ = true;
        }
        c1587540rIz.LJIIJJI = map;
        return c1587540rIz;
    }

    public static Single LJI(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (Intrinsics.areEqual(uri, Uri.EMPTY)) {
            Single singleJust = Single.just(C1597180rYX.LIZ(new Error("invalid uri")));
            Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
            return singleJust;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setForceStaticImage(true);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
        final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), null);
        Single singleDoOnDispose = Single.create(new SingleOnSubscribe() { // from class: X.0rmR
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<AbstractC1597450rYy<Bitmap>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0rmS
                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                        SingleEmitter<AbstractC1597450rYy<Bitmap>> singleEmitter = it;
                        Intrinsics.checkNotNull(singleEmitter);
                        RxUtilKt.LJI(singleEmitter, C1597180rYX.LIZ(new Error("image load failed")));
                    }

                    @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                    public final void onNewResultImpl(Bitmap bitmap) {
                        AbstractC1597450rYy c1597440rYx;
                        SingleEmitter<AbstractC1597450rYy<Bitmap>> singleEmitter = it;
                        Intrinsics.checkNotNull(singleEmitter);
                        if (bitmap == null) {
                            c1597440rYx = C1597180rYX.LIZ(new Error("image load failed"));
                        } else {
                            c1597440rYx = new C1597440rYx(bitmap.copy(bitmap.getConfig(), true));
                        }
                        RxUtilKt.LJI(singleEmitter, c1597440rYx);
                    }
                }, UiThreadImmediateExecutorService.getInstance());
            }
        }).doOnDispose(new AActionS586S0100000_23(dataSourceFetchDecodedImage, 0));
        Intrinsics.checkNotNullExpressionValue(singleDoOnDispose, "doOnDispose(...)");
        return singleDoOnDispose;
    }

    public static String LJIIIIZZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        if (StringsKt__StringsJVMKt.endsWith$default(str, "...", false, 2, null)) {
            str = str.substring(0, str.length() - 3);
            Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
            if (str.length() >= 2) {
                str = str.substring(0, str.length() - 1);
                Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
            }
        } else if (str.length() >= 2) {
            str = str.substring(0, str.length() - 1);
            Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
        }
        sb.append(str);
        sb.append("...");
        return StringBuilderCache.release(sb);
    }

    public static float LJII(Context context, Spannable spannable) {
        TextView textView = new TextView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new FrameLayout.LayoutParams(-2, -2));
        textView.setMaxLines(1);
        textView.setText(spannable);
        textView.measure(0, 0);
        return textView.getMeasuredWidth() / textView.getMeasuredHeight();
    }

    public static Bitmap LJIIIZ(Bitmap bitmap, int i, int i2) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, bitmap.getConfig());
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(0, 0, i, i2), (Paint) null);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static Bitmap LIZLLL(Context context, Spannable spannable, int i, int i2, TextAlignType align) {
        Pair pair;
        float measuredWidth;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        Intrinsics.checkNotNullParameter(align, "align");
        if (i == 0 || i2 == 0) {
            return null;
        }
        TextView textView = new TextView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new FrameLayout.LayoutParams(-2, -2));
        textView.setMaxLines(1);
        textView.setText(spannable);
        textView.measure(0, 0);
        int measuredWidth2 = textView.getMeasuredWidth();
        int measuredHeight = textView.getMeasuredHeight();
        if (measuredWidth2 == 0 || measuredHeight == 0) {
            return null;
        }
        textView.layout(0, 0, measuredWidth2, measuredHeight);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(measuredWidth2, measuredHeight, Bitmap.Config.ARGB_8888);
        textView.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "also(...)");
        float f = measuredWidth2 / measuredHeight;
        float f2 = i / i2;
        if (f > f2) {
            pair = TuplesKt.to(Integer.valueOf(textView.getMeasuredWidth()), Integer.valueOf((int) (textView.getMeasuredWidth() / f2)));
        } else {
            pair = TuplesKt.to(Integer.valueOf((int) (textView.getMeasuredHeight() * f2)), Integer.valueOf(textView.getMeasuredHeight()));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iIntValue, ((Number) pair.getSecond()).intValue(), Bitmap.Config.ARGB_8888);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 == null) {
            return null;
        }
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
        int i3 = C1605660rmD.LIZ[align.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    measuredWidth = iIntValue - textView.getMeasuredWidth();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                measuredWidth = 0.0f;
            }
        } else {
            measuredWidth = (iIntValue - textView.getMeasuredWidth()) / 2;
        }
        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, measuredWidth, (r8 / 2) - (textView.getMeasuredHeight() / 2), (Paint) null);
        return LJIIIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, i, i2);
    }

    @Override // X.InterfaceC1605670rmE
    public final Single<AbstractC1597450rYy<Bitmap>> LIZIZ(Context context, IText template, Map<String, ? extends ITextPiece> map, int i, int i2, TextAlignType align) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(align, "align");
        return LJ(context, template, map, i, i2, align, false);
    }

    public final Single<AbstractC1597450rYy<Bitmap>> LIZJ(Context context, Uri image, Uri uri, final boolean z, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(image, "image");
        if (i > 0 && i2 > 0) {
            Single singleLJI = LJI(image);
            if (uri == null) {
                uri = Uri.EMPTY;
            }
            Intrinsics.checkNotNull(uri);
            Single<AbstractC1597450rYy<Bitmap>> singleZip = Single.zip(singleLJI, LJI(uri), new BiFunction() { // from class: X.0rmH
                @Override // io.reactivex.functions.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    AbstractC1597450rYy res = (AbstractC1597450rYy) obj;
                    AbstractC1597450rYy defaultRes = (AbstractC1597450rYy) obj2;
                    Intrinsics.checkNotNullParameter(res, "res");
                    Intrinsics.checkNotNullParameter(defaultRes, "defaultRes");
                    Bitmap bitmap = (Bitmap) res.LIZIZ();
                    if (bitmap == null && (bitmap = (Bitmap) defaultRes.LIZIZ()) == null) {
                        return C1597180rYX.LIZ(new Error("avatar load failed"));
                    }
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    Paint paint = new Paint();
                    TextRenderUtils textRenderUtils = this;
                    int i3 = i;
                    int i4 = i2;
                    textRenderUtils.getClass();
                    Bitmap bitmapLJIIIZ = TextRenderUtils.LJIIIZ(bitmap, i3, i4);
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint.setShader(new BitmapShader(bitmapLJIIIZ, tileMode, tileMode));
                    if (!z) {
                        canvas.drawRect(0.0f, 0.0f, i, i2, paint);
                    } else {
                        float f = i / 2.0f;
                        canvas.drawCircle(f, i2 / 2.0f, f, paint);
                    }
                    return new C1597440rYx(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleZip, "zip(...)");
            return singleZip;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unexpected size: ");
        sb.append(i);
        sb.append('x');
        sb.append(i2);
        Single<AbstractC1597450rYy<Bitmap>> singleJust = Single.just(C1597180rYX.LIZ(new Error(StringBuilderCache.release(sb))));
        Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
        return singleJust;
    }

    public final Single<AbstractC1597450rYy<Bitmap>> LJ(final Context context, final IText text, Map<String, ? extends ITextPiece> map, final int i, final int i2, final TextAlignType textAlignType, final boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        Single singleCreate = Single.create(new C1597160rYV(text, map, this));
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        Single<AbstractC1597450rYy<Bitmap>> map2 = singleCreate.map(new AFunctionS464S0100000_32((Function1) new Function1<AbstractC1597450rYy<SpannableString>, AbstractC1597450rYy<Bitmap>>() { // from class: com.bytedance.android.livesdk.revenue.player.TextRenderUtils$drawTextBase$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ AbstractC1597450rYy<Bitmap> invoke(AbstractC1597450rYy<SpannableString> abstractC1597450rYy) {
                Bitmap bitmapLIZLLL;
                AbstractC1597450rYy<SpannableString> res = abstractC1597450rYy;
                Intrinsics.checkNotNullParameter(res, "res");
                SpannableString spannableStringLIZIZ = res.LIZIZ();
                if (spannableStringLIZIZ == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("convert text to spannable failed: ");
                    sb.append(res.LIZ());
                    return C1597180rYX.LIZ(new Error(StringBuilderCache.release(sb)));
                }
                if (z) {
                    TextRenderUtils textRenderUtils = this.this$0;
                    Context context2 = context;
                    textRenderUtils.getClass();
                    Intrinsics.checkNotNullParameter(context2, "context");
                    TextView textView = new TextView(context2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new FrameLayout.LayoutParams(-2, -2));
                    textView.setMaxLines(1);
                    textView.setText(spannableStringLIZIZ);
                    textView.measure(0, 0);
                    int measuredWidth = textView.getMeasuredWidth();
                    int measuredHeight = textView.getMeasuredHeight();
                    if (measuredWidth != 0 && measuredHeight != 0) {
                        textView.layout(0, 0, measuredWidth, measuredHeight);
                        bitmapLIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                        textView.draw(new Canvas(bitmapLIZLLL));
                    }
                    IText iText = text;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("text render failed: text=");
                    sb2.append(iText);
                    return C1597180rYX.LIZ(new Error(StringBuilderCache.release(sb2)));
                }
                TextRenderUtils textRenderUtils2 = this.this$0;
                Context context3 = context;
                int i3 = i;
                int i4 = i2;
                TextAlignType textAlignType2 = textAlignType;
                textRenderUtils2.getClass();
                bitmapLIZLLL = TextRenderUtils.LIZLLL(context3, spannableStringLIZIZ, i3, i4, textAlignType2);
                if (bitmapLIZLLL != null) {
                    return new C1597440rYx(bitmapLIZLLL);
                }
                IText iText2 = text;
                StringBuilder sb22 = StringBuilderCache.get();
                sb22.append("text render failed: text=");
                sb22.append(iText2);
                return C1597180rYX.LIZ(new Error(StringBuilderCache.release(sb22)));
            }
        }, 47));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        return map2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(8:75|(0)(5:79|(3:82|(1:116)|80)|115|87|88)|104|90|94|(1:96)|97|(1:99)(0))|89|104|90|94|(0)|97|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0255, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0256, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, "c.b.a.li.rev1.pl.TextRenderUtils", "prepareUserInfoForMp4$drawAvatarBorder", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r5 = kotlin.ResultKt.createFailure(r5);
        kotlin.Result.m1866constructorimpl(r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0141 A[PHI: r32
      0x0141: PHI (r32v1 X.0rmI) = (r32v0 X.0rmI), (r32v5 X.0rmI) binds: [B:45:0x013d, B:29:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0146 A[PHI: r12 r32
      0x0146: PHI (r12v1 X.0rmI) = (r12v0 X.0rmI), (r12v3 X.0rmI) binds: [B:48:0x0142, B:32:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r32v2 X.0rmI) = (r32v1 X.0rmI), (r32v4 X.0rmI) binds: [B:48:0x0142, B:32:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x026d  */
    @Override // X.InterfaceC1605670rmE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Single<X.AbstractC1597450rYy<java.util.List<X.C1GEZ>>> LIZ(final android.content.Context r41, java.lang.String r42, final com.bytedance.android.live.base.model.message.IText r43, final java.util.Map<java.lang.String, ? extends com.bytedance.android.live.base.model.message.ITextPiece> r44, final com.bytedance.android.live.profit.dress.config.TextAlignType r45, java.lang.String r46, java.lang.String r47, final int r48, boolean r49, X.C1605710rmI r50) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.revenue.player.TextRenderUtils.LIZ(android.content.Context, java.lang.String, com.bytedance.android.live.base.model.message.IText, java.util.Map, com.bytedance.android.live.profit.dress.config.TextAlignType, java.lang.String, java.lang.String, int, boolean, X.0rmI):io.reactivex.Single");
    }
}
