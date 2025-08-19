package kotlin.jvm.internal;

import X.C08HJ;
import X.C0X9X;
import X.C1053070dOw;
import X.C225500nC;
import X.C829940WaL;
import X.C834890WiK;
import X.C848500XAf;
import X.C848530XAi;
import X.C848540XAj;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import androidx.core.graphics.ColorUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.skity.graphics.Style;
import com.bytedance.skity.graphics.TileMode;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.experiment.CommentDecodeLiveAsyncFixSettings;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuPermissionPanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.DanmakuControlStruct;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes14.dex */
public class ALambdaS71S0201000_20 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS71S0201000_20 aLambdaS71S0201000_20, Object obj) throws InterruptedException {
        ImageModel newImage = (ImageModel) obj;
        Intrinsics.checkNotNullParameter(newImage, "newImage");
        if (((Boolean) CommentDecodeLiveAsyncFixSettings.LIZ.getValue()).booleanValue()) {
            try {
                ((CountDownLatch) aLambdaS71S0201000_20.l0).await();
                Function2 function2 = (Function2) aLambdaS71S0201000_20.l1;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(aLambdaS71S0201000_20.i2), newImage);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.ut.ImagesOpenAlbumUtils$handleImagesResult$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("live decode Interrupted exception");
                commentLoggerBuilderLIZIZ.LJI = e;
                commentLoggerBuilderLIZIZ.LIZLLL();
            }
        } else {
            Function2 function22 = (Function2) aLambdaS71S0201000_20.l1;
            if (function22 != null) {
                function22.invoke(Integer.valueOf(aLambdaS71S0201000_20.i2), newImage);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS71S0201000_20 aLambdaS71S0201000_20, Object obj) {
        DanmakuControlStruct danmakuControlStruct;
        if (((BaseResponse) obj).status_code == 0) {
            Aweme aweme = (Aweme) aLambdaS71S0201000_20.l0;
            if (aweme != null && (danmakuControlStruct = aweme.danmakuControl) != null) {
                danmakuControlStruct.postPrivilegeLevel = aLambdaS71S0201000_20.i2;
            }
            if (((DanmakuPermissionPanel) aLambdaS71S0201000_20.l1).isAdded()) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "设置成功", null, null, 0, false, null, false, 252, null);
                ((DanmakuPermissionPanel) aLambdaS71S0201000_20.l1).onItemClick.invoke(Integer.valueOf(aLambdaS71S0201000_20.i2));
            }
        } else if (((DanmakuPermissionPanel) aLambdaS71S0201000_20.l1).isAdded()) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "设置失败", null, null, 0, false, null, false, 252, null);
        }
        if (((DanmakuPermissionPanel) aLambdaS71S0201000_20.l1).isAdded()) {
            ((DanmakuPermissionPanel) aLambdaS71S0201000_20.l1).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS71S0201000_20 aLambdaS71S0201000_20, Object obj) {
        switch (((Number) obj).intValue()) {
            case 1:
                TextPaint textPaint = new TextPaint();
                DanmakuConfig danmakuConfig = (DanmakuConfig) aLambdaS71S0201000_20.l0;
                int i = aLambdaS71S0201000_20.i2;
                C848540XAj c848540XAj = (C848540XAj) aLambdaS71S0201000_20.l1;
                textPaint.setStyle(Paint.Style.FILL);
                textPaint.setTextSize(danmakuConfig.getTextSize());
                textPaint.setStrokeWidth(danmakuConfig.getTextStrokeWidth());
                textPaint.setColor(ColorUtils.setAlphaComponent(danmakuConfig.getTextColor(), i));
                if (Build.VERSION.SDK_INT >= 30 && danmakuConfig.getTextLetterSpacing() > 0.0f) {
                    textPaint.setLetterSpacing(danmakuConfig.getTextLetterSpacing());
                }
                boolean z = C225500nC.LIZ;
                if (C225500nC.LIZ) {
                    textPaint.setTypeface(Typeface.DEFAULT_BOLD);
                }
                C08HJ.LIZ(textPaint);
                c848540XAj.getClass();
                C848540XAj.LIZ(textPaint);
                return textPaint;
            case 2:
                TextPaint textPaint2 = new TextPaint();
                DanmakuConfig danmakuConfig2 = (DanmakuConfig) aLambdaS71S0201000_20.l0;
                int i2 = aLambdaS71S0201000_20.i2;
                C848540XAj c848540XAj2 = (C848540XAj) aLambdaS71S0201000_20.l1;
                textPaint2.setStyle(Paint.Style.STROKE);
                textPaint2.setTextSize(danmakuConfig2.getTextSize());
                textPaint2.setStrokeWidth(danmakuConfig2.getTextStrokeWidth());
                textPaint2.setColor(ColorUtils.setAlphaComponent(danmakuConfig2.getTextStrokeColor(), (((danmakuConfig2.getTextStrokeColor() >> 24) & 255) * i2) / 255));
                if (Build.VERSION.SDK_INT >= 30 && danmakuConfig2.getTextLetterSpacing() > 0.0f) {
                    textPaint2.setLetterSpacing(danmakuConfig2.getTextLetterSpacing());
                }
                boolean z2 = C225500nC.LIZ;
                if (C225500nC.LIZ) {
                    textPaint2.setTypeface(Typeface.DEFAULT_BOLD);
                }
                C08HJ.LIZ(textPaint2);
                c848540XAj2.getClass();
                C848540XAj.LIZ(textPaint2);
                return textPaint2;
            case 3:
                Paint paint = new Paint();
                DanmakuConfig danmakuConfig3 = (DanmakuConfig) aLambdaS71S0201000_20.l0;
                int i3 = aLambdaS71S0201000_20.i2;
                C848540XAj c848540XAj3 = (C848540XAj) aLambdaS71S0201000_20.l1;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(danmakuConfig3.getBorderWidth());
                paint.setColor(ColorUtils.setAlphaComponent(danmakuConfig3.getBorderColor(), i3));
                c848540XAj3.getClass();
                C848540XAj.LIZ(paint);
                return paint;
            case 4:
                Paint paint2 = new Paint();
                DanmakuConfig danmakuConfig4 = (DanmakuConfig) aLambdaS71S0201000_20.l0;
                int i4 = aLambdaS71S0201000_20.i2;
                C848540XAj c848540XAj4 = (C848540XAj) aLambdaS71S0201000_20.l1;
                paint2.setStyle(Paint.Style.FILL);
                paint2.setStrokeWidth(danmakuConfig4.getBorderWidth());
                paint2.setColor(ColorUtils.setAlphaComponent(536870911, (i4 * 31) / 255));
                c848540XAj4.getClass();
                C848540XAj.LIZ(paint2);
                return paint2;
            case 5:
                Paint paint3 = new Paint();
                DanmakuConfig danmakuConfig5 = (DanmakuConfig) aLambdaS71S0201000_20.l0;
                int i5 = aLambdaS71S0201000_20.i2;
                C848540XAj c848540XAj5 = (C848540XAj) aLambdaS71S0201000_20.l1;
                paint3.setStyle(Paint.Style.FILL);
                paint3.setStrokeWidth(danmakuConfig5.getBorderWidth());
                paint3.setColor(ColorUtils.setAlphaComponent(352321535, (i5 * 20) / 255));
                c848540XAj5.getClass();
                C848540XAj.LIZ(paint3);
                return paint3;
            case 6:
                Paint paint4 = new Paint();
                DanmakuConfig danmakuConfig6 = (DanmakuConfig) aLambdaS71S0201000_20.l0;
                int i6 = aLambdaS71S0201000_20.i2;
                C848540XAj c848540XAj6 = (C848540XAj) aLambdaS71S0201000_20.l1;
                paint4.setStyle(Paint.Style.FILL);
                paint4.setTextSize(danmakuConfig6.getTextSize());
                AhaUtil.Companion.getClass();
                paint4.setColor(ColorUtils.setAlphaComponent(C829940WaL.LIZ(AppContextManager.INSTANCE.getApplicationContext(), R.color.__res_0x7f060bde), i6));
                c848540XAj6.getClass();
                C848540XAj.LIZ(paint4);
                return paint4;
            case 7:
                Paint paint5 = new Paint();
                DanmakuConfig danmakuConfig7 = (DanmakuConfig) aLambdaS71S0201000_20.l0;
                int i7 = aLambdaS71S0201000_20.i2;
                C848540XAj c848540XAj7 = (C848540XAj) aLambdaS71S0201000_20.l1;
                paint5.setStyle(Paint.Style.FILL);
                paint5.setTextSize(danmakuConfig7.getTextSize() * 0.8f);
                paint5.setColor(C834890WiK.LIZIZ(C0X9X.LIZ, i7));
                c848540XAj7.getClass();
                C848540XAj.LIZ(paint5);
                return paint5;
            case 8:
                Paint paint6 = new Paint();
                int i8 = aLambdaS71S0201000_20.i2;
                C848540XAj c848540XAj8 = (C848540XAj) aLambdaS71S0201000_20.l1;
                paint6.setStyle(Paint.Style.FILL);
                paint6.setColor(C834890WiK.LIZIZ(C0X9X.LIZIZ, i8));
                c848540XAj8.getClass();
                C848540XAj.LIZ(paint6);
                return paint6;
            case 9:
                Paint paint7 = new Paint();
                int i9 = aLambdaS71S0201000_20.i2;
                C848540XAj c848540XAj9 = (C848540XAj) aLambdaS71S0201000_20.l1;
                paint7.setStyle(Paint.Style.FILL);
                paint7.setShader(new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, Color.argb((i9 * 41) / 255, 170, 170, 170), 0, Shader.TileMode.CLAMP));
                c848540XAj9.getClass();
                C848540XAj.LIZ(paint7);
                return paint7;
            default:
                throw new RuntimeException("Unknown Paint");
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS71S0201000_20 aLambdaS71S0201000_20, Object obj) {
        switch (((Number) obj).intValue()) {
            case 1:
                com.bytedance.skity.graphics.Paint paint = new com.bytedance.skity.graphics.Paint();
                DanmakuConfig danmakuConfig = (DanmakuConfig) aLambdaS71S0201000_20.l0;
                int i = aLambdaS71S0201000_20.i2;
                C848530XAi c848530XAi = (C848530XAi) aLambdaS71S0201000_20.l1;
                paint.setStyle(Style.StrokeThenFill);
                paint.setTextSize(danmakuConfig.getTextSize());
                paint.setStrokeWidth(danmakuConfig.getTextStrokeWidth());
                paint.setColor(ColorUtils.setAlphaComponent(danmakuConfig.getTextColor(), i));
                paint.setStrokeColor(ColorUtils.setAlphaComponent(danmakuConfig.getTextStrokeColor(), (((danmakuConfig.getTextStrokeColor() >> 24) & 255) * i) / 255));
                if (Build.VERSION.SDK_INT >= 30) {
                    danmakuConfig.getTextLetterSpacing();
                }
                c848530XAi.getClass();
                C848530XAi.LIZ(paint);
                return paint;
            case 2:
                com.bytedance.skity.graphics.Paint paint2 = new com.bytedance.skity.graphics.Paint();
                DanmakuConfig danmakuConfig2 = (DanmakuConfig) aLambdaS71S0201000_20.l0;
                int i2 = aLambdaS71S0201000_20.i2;
                C848530XAi c848530XAi2 = (C848530XAi) aLambdaS71S0201000_20.l1;
                paint2.setStyle(Style.Stroke);
                paint2.setTextSize(danmakuConfig2.getTextSize());
                paint2.setStrokeWidth(danmakuConfig2.getTextStrokeWidth());
                paint2.setColor(ColorUtils.setAlphaComponent(danmakuConfig2.getTextStrokeColor(), (((danmakuConfig2.getTextStrokeColor() >> 24) & 255) * i2) / 255));
                if (Build.VERSION.SDK_INT >= 30) {
                    danmakuConfig2.getTextLetterSpacing();
                }
                c848530XAi2.getClass();
                C848530XAi.LIZ(paint2);
                return paint2;
            case 3:
                com.bytedance.skity.graphics.Paint paint3 = new com.bytedance.skity.graphics.Paint();
                DanmakuConfig danmakuConfig3 = (DanmakuConfig) aLambdaS71S0201000_20.l0;
                int i3 = aLambdaS71S0201000_20.i2;
                C848530XAi c848530XAi3 = (C848530XAi) aLambdaS71S0201000_20.l1;
                paint3.setStyle(Style.Stroke);
                paint3.setStrokeWidth(danmakuConfig3.getBorderWidth());
                paint3.setColor(ColorUtils.setAlphaComponent(danmakuConfig3.getBorderColor(), i3));
                c848530XAi3.getClass();
                C848530XAi.LIZ(paint3);
                return paint3;
            case 4:
                com.bytedance.skity.graphics.Paint paint4 = new com.bytedance.skity.graphics.Paint();
                DanmakuConfig danmakuConfig4 = (DanmakuConfig) aLambdaS71S0201000_20.l0;
                int i4 = aLambdaS71S0201000_20.i2;
                C848530XAi c848530XAi4 = (C848530XAi) aLambdaS71S0201000_20.l1;
                paint4.setStyle(Style.Fill);
                paint4.setStrokeWidth(danmakuConfig4.getBorderWidth());
                paint4.setColor(ColorUtils.setAlphaComponent(536870911, (i4 * 31) / 255));
                c848530XAi4.getClass();
                C848530XAi.LIZ(paint4);
                return paint4;
            case 5:
                com.bytedance.skity.graphics.Paint paint5 = new com.bytedance.skity.graphics.Paint();
                DanmakuConfig danmakuConfig5 = (DanmakuConfig) aLambdaS71S0201000_20.l0;
                int i5 = aLambdaS71S0201000_20.i2;
                C848530XAi c848530XAi5 = (C848530XAi) aLambdaS71S0201000_20.l1;
                paint5.setStyle(Style.Fill);
                paint5.setStrokeWidth(danmakuConfig5.getBorderWidth());
                paint5.setColor(ColorUtils.setAlphaComponent(352321535, (i5 * 20) / 255));
                c848530XAi5.getClass();
                C848530XAi.LIZ(paint5);
                return paint5;
            case 6:
                com.bytedance.skity.graphics.Paint paint6 = new com.bytedance.skity.graphics.Paint();
                DanmakuConfig danmakuConfig6 = (DanmakuConfig) aLambdaS71S0201000_20.l0;
                int i6 = aLambdaS71S0201000_20.i2;
                C848530XAi c848530XAi6 = (C848530XAi) aLambdaS71S0201000_20.l1;
                paint6.setStyle(Style.Fill);
                paint6.setTextSize(danmakuConfig6.getTextSize());
                AhaUtil.Companion.getClass();
                paint6.setColor(ColorUtils.setAlphaComponent(C829940WaL.LIZ(AppContextManager.INSTANCE.getApplicationContext(), R.color.__res_0x7f060bde), i6));
                c848530XAi6.getClass();
                C848530XAi.LIZ(paint6);
                return paint6;
            case 7:
                com.bytedance.skity.graphics.Paint paint7 = new com.bytedance.skity.graphics.Paint();
                DanmakuConfig danmakuConfig7 = (DanmakuConfig) aLambdaS71S0201000_20.l0;
                int i7 = aLambdaS71S0201000_20.i2;
                C848530XAi c848530XAi7 = (C848530XAi) aLambdaS71S0201000_20.l1;
                paint7.setStyle(Style.Fill);
                paint7.setTextSize(danmakuConfig7.getTextSize() * 0.8f);
                paint7.setColor(C834890WiK.LIZIZ(C0X9X.LIZ, i7));
                c848530XAi7.getClass();
                C848530XAi.LIZ(paint7);
                return paint7;
            case 8:
                com.bytedance.skity.graphics.Paint paint8 = new com.bytedance.skity.graphics.Paint();
                int i8 = aLambdaS71S0201000_20.i2;
                C848530XAi c848530XAi8 = (C848530XAi) aLambdaS71S0201000_20.l1;
                paint8.setStyle(Style.Fill);
                paint8.setColor(C834890WiK.LIZIZ(C0X9X.LIZIZ, i8));
                c848530XAi8.getClass();
                C848530XAi.LIZ(paint8);
                return paint8;
            case 9:
                com.bytedance.skity.graphics.Paint paint9 = new com.bytedance.skity.graphics.Paint();
                int i9 = aLambdaS71S0201000_20.i2;
                C848530XAi c848530XAi9 = (C848530XAi) aLambdaS71S0201000_20.l1;
                paint9.setStyle(Style.Fill);
                int iArgb = Color.argb((i9 * 41) / 255, 170, 170, 170);
                com.bytedance.skity.graphics.Shader.Companion.getClass();
                com.bytedance.skity.graphics.Shader shaderLIZ = C848500XAf.LIZ(0.0f, 0.0f, 1.0f, 0.0f, new int[]{iArgb, 0}, null, TileMode.CLAMP);
                shaderLIZ.setLocalMatrix(new Matrix());
                paint9.setShader(shaderLIZ);
                c848530XAi9.getClass();
                C848530XAi.LIZ(paint9);
                return paint9;
            default:
                throw new RuntimeException("Unknown Paint");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0201000_20(DanmakuConfig danmakuConfig, int i, C848540XAj c848540XAj, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = danmakuConfig;
        this.i2 = i;
        this.l1 = c848540XAj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS71S0201000_20(CountDownLatch countDownLatch, CountDownLatch countDownLatch2, Function2<? super Integer, ? super ImageModel, Unit> function2, int i) {
        super(1);
        this.$t = i;
        this.l0 = countDownLatch;
        this.l1 = countDownLatch2;
        this.i2 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0201000_20(DanmakuConfig danmakuConfig, int i, C848530XAi c848530XAi, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = danmakuConfig;
        this.i2 = i;
        this.l1 = c848530XAi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0201000_20(Aweme aweme, int i, DanmakuPermissionPanel danmakuPermissionPanel, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = aweme;
        this.i2 = i;
        this.l1 = danmakuPermissionPanel;
    }
}
