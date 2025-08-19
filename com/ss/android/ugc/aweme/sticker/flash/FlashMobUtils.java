package com.ss.android.ugc.aweme.sticker.flash;

import X.C742640Sxv;
import X.C743300Syz;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.StickerContainerOptResize;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class FlashMobUtils {
    public static final FlashMobUtils LIZ = new FlashMobUtils();
    public static final int LIZIZ;

    public final String getDefaultTracts() {
        return "[{\"end_time\":9999000.0,\"h\":0.0,\"r\":0.0,\"s\":0.8,\"start_time\":0.0,\"w\":0.0,\"x\":0.29,\"y\":0.22,\"p\":-1}]";
    }

    static {
        int iRoundToInt;
        if (RomUtils.isHarmony()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        LIZIZ = iRoundToInt;
    }

    public static String LIZIZ(String str) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null);
        if (!(!listSplit$default.isEmpty())) {
            return str;
        }
        return (String) listSplit$default.get(listSplit$default.size() - 1);
    }

    public static void LJIILIIL(DuxTextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setGravity(17);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setShadowLayer(8.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
        textView.setElevation(UIUtils.dip2Px(6.0f));
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = -2;
        marginLayoutParams.height = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
    }

    public static int LJII(Context context, Paint paint) {
        float stickerTitleTextSize = C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleTextSize();
        Paint paint2 = new Paint(paint);
        paint2.setTextSize(stickerTitleTextSize);
        return LJIIIZ(context, "定位标准定位标准.", paint2);
    }

    public static int LJIIIIZZ(Context context, Paint paint) {
        float stickerTitleTextSize = C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleTextSize();
        Paint paint2 = new Paint(paint);
        paint2.setTextSize(stickerTitleTextSize);
        return LJIIIZ(context, "定位标准定位标准定位标准定位标准.", paint2);
    }

    public static int LJFF(Context context, Paint paint) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paint, "paint");
        float stickerTitleTextSize = C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleTextSize();
        Paint paint2 = new Paint(paint);
        paint2.setTextSize(stickerTitleTextSize);
        return LJIIIZ(context, "定位标准定位标准定位标准定位标准定位标准.", paint2);
    }

    public static int LJI(Context context, Paint paint) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paint, "paint");
        float stickerTitleTextSize = C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleTextSize();
        Paint paint2 = new Paint(paint);
        paint2.setTextSize(stickerTitleTextSize);
        return LJIIIZ(context, "定位标准定位标准标准.", paint2);
    }

    public static String LJIIL(String str, String str2) {
        try {
            new JSONObject(str).get("flash_mob_detail_join_btn_text").toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.fla.fla7", "paribtte", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!LoaderUtil.INSTANCE.isNotNullOrEmpty(str2)) {
            str2 = C742640Sxv.LIZ().getJoinDesc();
        }
        if (str2 == null) {
            return C742640Sxv.LIZ().getJoinDesc();
        }
        return str2;
    }

    public final String generateTipsSafely(Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return generateTips(context, j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.fla.fla7", "getipsaf1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "Tools-Client.sticker", Log.getStackTraceString(e));
            return "";
        }
    }

    public static boolean LIZ(User user, List list) {
        List listSubList;
        String uri;
        if (list == null || (listSubList = list.subList(0, Math.min(list.size(), 3))) == null) {
            return false;
        }
        for (Object obj : listSubList) {
            FlashMobUtils flashMobUtils = LIZ;
            String uri2 = ((UrlModel) obj).getUri();
            UrlModel avatarThumb = user.getAvatarThumb();
            if (avatarThumb != null) {
                uri = avatarThumb.getUri();
            } else {
                uri = null;
            }
            flashMobUtils.getClass();
            if (uri2 != null && uri != null && Intrinsics.areEqual(LIZIZ(uri2), LIZIZ(uri))) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public static void LJIILJJIL(View stickerView, DuxTextView duxTextView) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        if (duxTextView != null) {
            duxTextView.setX(stickerView.getX() + ((stickerView.getWidth() - duxTextView.getWidth()) / 2.0f));
            float f = 8;
            duxTextView.setY(stickerView.getY() + stickerView.getHeight() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            duxTextView.setPivotX(duxTextView.getWidth() / 2.0f);
            duxTextView.setPivotY((-MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - (stickerView.getHeight() / 2.0f));
            duxTextView.setScaleX(stickerView.getScaleX());
            duxTextView.setScaleY(stickerView.getScaleY());
            duxTextView.setRotation(stickerView.getRotation());
        }
    }

    public final String generateTips(Context context, long j) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = "";
        if (j == 0) {
            return "";
        }
        Object[] objArr = new Object[2];
        if (j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            strValueOf = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j / 10000.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
        } else {
            strValueOf = String.valueOf(j);
        }
        objArr[0] = strValueOf;
        if (j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            str = "万";
        }
        objArr[1] = str;
        String string = context.getString(R.string.__res_0x7f1130c4, objArr);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static RectF LIZLLL(ConstraintLayout view, ViewGroup viewGroup) {
        Object parent;
        float x;
        float y;
        View view2;
        ViewParent parent2;
        View view3;
        ViewParent parent3;
        Intrinsics.checkNotNullParameter(view, "view");
        int i = view.getResources().getDisplayMetrics().widthPixels;
        int i2 = view.getResources().getDisplayMetrics().heightPixels;
        int width = view.getWidth();
        int height = view.getHeight();
        Matrix matrix = new Matrix(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view));
        int i3 = 0;
        float y2 = 0.0f;
        float f = width;
        float f2 = height;
        float[] fArr = {0.0f, 0.0f, f, 0.0f, 0.0f, f2, f, f2};
        matrix.mapPoints(fArr);
        float f3 = i;
        float f4 = i2;
        float f5 = 0.0f;
        float f6 = 0.0f;
        do {
            int i4 = i3 * 2;
            float f7 = fArr[i4];
            if (f7 < f3) {
                f3 = f7;
            }
            if (f7 > f5) {
                f5 = f7;
            }
            float f8 = fArr[i4 + 1];
            if (f8 < f4) {
                f4 = f8;
            }
            if (f8 > f6) {
                f6 = f8;
            }
            i3++;
        } while (i3 < 4);
        Object parent4 = null;
        if (viewGroup != null && (parent3 = viewGroup.getParent()) != null) {
            parent = parent3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view3 = (View) parent) != null) {
            x = view3.getX();
        } else {
            x = 0.0f;
        }
        if (viewGroup != null && (parent2 = viewGroup.getParent()) != null) {
            parent4 = parent2.getParent();
        }
        if ((parent4 instanceof View) && (view2 = (View) parent4) != null) {
            y = view2.getY();
        } else {
            y = 0.0f;
        }
        if (StickerContainerOptResize.isOpen()) {
            boolean z = viewGroup instanceof View;
            if (z && viewGroup != null) {
                x = viewGroup.getX();
            } else {
                x = 0.0f;
            }
            if (z && viewGroup != null) {
                y2 = viewGroup.getY();
            }
            y = y2;
        }
        return new RectF(f3 + x, f4 + y, f5 + x, f6 + y);
    }

    public static boolean LJIIJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C743300Syz.LIZ().getFlashTitleConfig().getRightIconWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C743300Syz.LIZ().getFlashTitleConfig().getRightIconMarginRight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C743300Syz.LIZ().getFlashTitleConfig().getRightIconMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (i + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C743300Syz.LIZ().getFlashTitleConfig().getTitleIconWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleMarginRight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C743300Syz.LIZ().getFlashTitleConfig().getTitleIconMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C743300Syz.LIZ().getFlashTitleConfig().getTitleIconMarginRight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iRoundToInt > ScreenUtils.getScreenWidth(context) - (LIZIZ * 2)) {
            return true;
        }
        return false;
    }

    public static int LJIIIZ(Context context, String text, Paint paint) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            return 0;
        }
        float stickerTitleTextSize = C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleTextSize();
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        if (paint != null) {
            stickerTitleTextSize = paint.getTextSize();
        }
        duxTextView.setTextSize(stickerTitleTextSize);
        duxTextView.setGravity(16);
        return (int) duxTextView.getPaint().measureText(text);
    }

    public static int LJ(AppCompatEditText textView, String text, float f) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textView, "textView");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (C743300Syz.LIZ().getFlashMobStickerConfig().getStickerMinWidth() - C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleMarginLeft()) - C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleMarginRight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (iRoundToInt < 0) {
            iRoundToInt = 0;
        }
        TextPaint textPaint = new TextPaint(textView.getPaint());
        textPaint.setTextSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return new DynamicLayout(text, textPaint, iRoundToInt, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount();
    }

    public static boolean LJIIJJI(String text, Paint textPaint, FlashMobInteractCommonStickerView sticker) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        float stickerTitleTextSize = C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleTextSize();
        Context context = sticker.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Paint paint = new Paint(textPaint);
        paint.setTextSize(stickerTitleTextSize);
        int iLJIIIZ = LJIIIZ(context, text, paint);
        Context context2 = sticker.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        if (iLJIIIZ >= LJFF(context2, textPaint)) {
            return true;
        }
        return false;
    }

    public static float LIZJ(Context context, String str, Paint paint, int i) {
        float f;
        float stickerTitleTextSize = C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleTextSize();
        if (paint == null) {
            paint = new Paint();
        }
        paint.setTextSize(stickerTitleTextSize);
        int iLJIIIZ = LJIIIZ(context, str, paint);
        int iLJIIIIZZ = LJIIIIZZ(context, new Paint());
        if (ScreenUtils.getScreenWidth(context) < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 360, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            f = 13.0f;
        } else {
            f = 15.0f;
        }
        if (iLJIIIZ > iLJIIIIZZ || LJIIJ(iLJIIIZ, context)) {
            stickerTitleTextSize = f;
        }
        paint.setTextSize(stickerTitleTextSize);
        int iLJIIIZ2 = LJIIIZ(context, str, paint);
        if (iLJIIIZ2 > iLJIIIIZZ || LJIIJ(iLJIIIZ2, context)) {
            return stickerTitleTextSize - 2;
        }
        return stickerTitleTextSize;
    }
}
