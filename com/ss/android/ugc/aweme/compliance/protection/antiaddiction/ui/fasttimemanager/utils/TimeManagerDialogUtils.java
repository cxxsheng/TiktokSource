package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.utils;

import X.C1322220kP3;
import X.C1322280kP9;
import X.C1322580kPd;
import X.C1692760u2h;
import X.C404520Fmp;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.settings.AntiAddictionFastTimeManagerSettingHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class TimeManagerDialogUtils {
    public static final TimeManagerDialogUtils LIZ = new TimeManagerDialogUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(251));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(150));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(151));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(253));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(153));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(152));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(252));

    public static TextPaint LIZJ(Context context) {
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        synchronized (C1692760u2h.LIZ()) {
        }
        textPaint.setTypeface(null);
        textPaint.setColor(-1726605277);
        textPaint.setTextSize(UIUtils.dip2Px(context, 11.0f));
        return textPaint;
    }

    public static String LIZLLL(String str, String str2) {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return str2;
        }
        return str;
    }

    public static GradientDrawable LIZ(TimeManagerDialogUtils timeManagerDialogUtils, Context context) {
        timeManagerDialogUtils.getClass();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(context, 8.0f));
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(638982179);
        return gradientDrawable;
    }

    public final C1322220kP3 LIZIZ(Context context, boolean z) {
        String strLIZIZ;
        String strLIZLLL;
        String strLIZJ;
        String strLIZLLL2;
        String str;
        int iLIZ;
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawableLIZ;
        List list;
        List list2;
        List list3;
        float fMeasureText;
        String strLJ;
        String strLJFF;
        int iLIZLLL;
        Context applicationContext = context;
        if (applicationContext == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        C404520Fmp c404520Fmp = AntiAddictionFastTimeManagerSettingHolder.LIZIZ;
        int i = 2;
        if (z) {
            if (c404520Fmp != null) {
                strLJ = c404520Fmp.LJ();
            } else {
                strLJ = null;
            }
            strLIZLLL = LIZLLL(strLJ, "很晚了，睡个好觉");
            if (c404520Fmp != null) {
                strLJFF = c404520Fmp.LJFF();
            } else {
                strLJFF = null;
            }
            strLIZLLL2 = LIZLLL(strLJFF, "设置睡觉提醒，开启健康生活");
            str = "提醒我睡觉";
            if (c404520Fmp != null) {
                iLIZLLL = c404520Fmp.LIZLLL();
            } else {
                iLIZLLL = 2200;
            }
            Lazy lazy = LJ;
            int iIndexOf = ((List) lazy.getValue()).indexOf(Integer.valueOf(iLIZLLL));
            if (iIndexOf >= 0) {
                i = iIndexOf;
            }
            gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{1582428314, -1073872995, -17011});
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(applicationContext, 8.0f));
            gradientDrawable.setShape(0);
            gradientDrawable.setGradientType(0);
            gradientDrawableLIZ = LIZ(this, applicationContext);
            list = (List) lazy.getValue();
            list2 = (List) LJFF.getValue();
            list3 = (List) LJI.getValue();
        } else {
            if (c404520Fmp != null) {
                strLIZIZ = c404520Fmp.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            strLIZLLL = LIZLLL(strLIZIZ, "累了吧，休息一下");
            if (c404520Fmp != null) {
                strLIZJ = c404520Fmp.LIZJ();
            } else {
                strLIZJ = null;
            }
            strLIZLLL2 = LIZLLL(strLIZJ, "开启休息提醒，合理分配时间");
            str = "提醒我休息";
            if (c404520Fmp != null) {
                iLIZ = c404520Fmp.LIZ();
            } else {
                iLIZ = 120;
            }
            Lazy lazy2 = LIZIZ;
            int iIndexOf2 = ((List) lazy2.getValue()).indexOf(Integer.valueOf(iLIZ));
            if (iIndexOf2 < 0) {
                iIndexOf2 = 2;
            }
            gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{1582428314, -1766720138});
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(applicationContext, 8.0f));
            gradientDrawable.setShape(0);
            gradientDrawable.setGradientType(0);
            gradientDrawableLIZ = LIZ(this, applicationContext);
            list = (List) lazy2.getValue();
            list2 = (List) LIZJ.getValue();
            list3 = (List) LIZLLL.getValue();
            i = iIndexOf2;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        try {
            Typeface typeface = (Typeface) AFLambdaS326S0000000_28.get$arr$(149).invoke();
            if (typeface != null) {
                textPaint.setTypeface(typeface);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.fas4.ut.tim22", "ctypsaf1", "java/lang/Exception", ProfileManager.VERSION);
            synchronized (C1692760u2h.LIZ()) {
            }
        }
        textPaint.setColor(-15329245);
        textPaint.setTextSize(UIUtils.dip2Px(applicationContext, 14.0f));
        TextPaint textPaintLIZJ = LIZJ(applicationContext);
        if (list.size() == list3.size() && list.size() == list2.size()) {
            list2.size();
            list3.size();
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            String str2 = (String) list3.get(i2);
            if (str2.length() == 0) {
                fMeasureText = 0.0f;
            } else {
                fMeasureText = textPaintLIZJ.measureText(str2);
            }
            String str3 = (String) list2.get(i2);
            arrayList.add(new C1322280kP9(fMeasureText, textPaint.measureText(str3), ((Number) list.get(i2)).intValue(), str2, str3));
        }
        return new C1322220kP3(strLIZLLL, strLIZLLL2, str, new C1322580kPd(arrayList, i, gradientDrawableLIZ, gradientDrawable, textPaint, textPaintLIZJ));
    }
}
