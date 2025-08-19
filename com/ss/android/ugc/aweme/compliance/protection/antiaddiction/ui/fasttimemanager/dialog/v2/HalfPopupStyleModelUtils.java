package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2;

import O.O;
import X.C08XO;
import X.C1316830kGM;
import X.C1317600kHb;
import X.C1322300kPB;
import X.C1322610kPg;
import X.C1322640kPj;
import X.C1322670kPm;
import X.C1322680kPn;
import X.C1322690kPo;
import X.C1322700kPp;
import X.C1322710kPq;
import X.C1540640q5L;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.resource.UnslidableGeckoHelper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ttm.player.MediaPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class HalfPopupStyleModelUtils {
    public static final float[] LIZ;

    public static Context LIZ() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    static {
        float fDip2Px = UIUtils.dip2Px(LIZ(), 8.0f);
        LIZ = new float[]{fDip2Px, fDip2Px, fDip2Px, fDip2Px};
    }

    public static final class SliderConfigUtils {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(250));
        public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(148));
        public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(249));
        public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(145));
        public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(146));

        public static Paint LIZIZ(String str) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            paint.setStyle(Paint.Style.FILL);
            return paint;
        }

        public static TextPaint LIZJ(Context context, String str) {
            TextPaint textPaint = new TextPaint();
            textPaint.setAntiAlias(true);
            textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            textPaint.setTextSize(UIUtils.dip2Px(context, 12.0f));
            return textPaint;
        }

        public static List LIZ(TextPaint textPaint, TextPaint textPaint2, List list, List list2, List list3) {
            float fMeasureText;
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                int iIntValue = ((Number) list.get(i)).intValue();
                String str = (String) list2.get(i);
                float fMeasureText2 = textPaint.measureText(str);
                String str2 = (String) list3.get(i);
                if (str2.length() == 0) {
                    fMeasureText = 0.0f;
                } else {
                    fMeasureText = textPaint2.measureText(str2);
                }
                arrayList.add(new C1322300kPB(fMeasureText2, fMeasureText, iIntValue, str, str2));
            }
            return arrayList;
        }
    }

    public static Drawable LJFF(C1322610kPg c1322610kPg, String str) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(LIZ(), 20.0f));
        String strLIZ = c1322610kPg.LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1322610kPg.LIZ()));
            return gradientDrawable;
        }
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        return gradientDrawable;
    }

    public static C1322680kPn LIZJ(C1322610kPg c1322610kPg, String str) {
        Drawable drawableLJFF = LJFF(c1322610kPg, str);
        Uri uriFromFile = null;
        if (StringUtilsKt.isNonNullOrEmpty(c1322610kPg.LIZLLL()) && StringUtilsKt.isNonNullOrEmpty(c1322610kPg.LIZIZ())) {
            try {
                C1540640q5L c1540640q5L = new C1540640q5L(LIZ(), UnslidableGeckoHelper.LIZ());
                new StringBuilder();
                File file = new File(c1540640q5L.LIZIZ(O.C(c1322610kPg.LIZLLL(), File.separator, c1322610kPg.LIZIZ())));
                if (file.exists()) {
                    uriFromFile = Uri.fromFile(file);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.ant.ui.fas4.di.v2.hal14", "pabamodfosty3", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return new C1322680kPn(drawableLJFF, uriFromFile);
    }

    public static C1322700kPp LIZIZ(int i, boolean z) {
        String strRelease;
        if (z) {
            String strValueOf = String.valueOf(i / 100);
            String strValueOf2 = String.valueOf(i % 100);
            if (Intrinsics.areEqual(strValueOf2, "0")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strValueOf);
                sb.append((char) 28857);
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strValueOf);
                sb2.append((char) 28857);
                sb2.append(strValueOf2);
                strRelease = StringBuilderCache.release(sb2);
            }
            if (strValueOf.length() == 1) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append('0');
                sb3.append(strValueOf);
                strValueOf = StringBuilderCache.release(sb3);
            }
            if (strValueOf2.length() == 1) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append('0');
                sb4.append(strValueOf2);
                strValueOf2 = StringBuilderCache.release(sb4);
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strValueOf);
            sb5.append(':');
            sb5.append(strValueOf2);
            String strRelease2 = StringBuilderCache.release(sb5);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease);
            sb6.append("将提醒你睡觉");
            return new C1322700kPp(i, strRelease2, "", StringBuilderCache.release(sb6));
        }
        if (i == 30) {
            return new C1322700kPp(i, "30", "分钟", "每隔30分钟将提醒你休息");
        }
        int i2 = i / 60;
        String strValueOf3 = String.valueOf(i2);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("每隔");
        sb7.append(i2);
        sb7.append("小时将提醒你休息");
        return new C1322700kPp(i, strValueOf3, "小时", StringBuilderCache.release(sb7));
    }

    public static C08XO LJ(C1322610kPg c1322610kPg, String str, String str2, String str3) {
        String strLJI = c1322610kPg.LJI();
        if (strLJI == null) {
            strLJI = "更改";
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(LIZ(), 22.0f));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
        String strLJIIIIZZ = c1322610kPg.LJIIIIZZ();
        if (strLJIIIIZZ != null && strLJIIIIZZ.length() != 0) {
            str3 = c1322610kPg.LJIIIIZZ();
        }
        return new C08XO(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, gradientDrawable, strLJI, str3);
    }

    public static C1322710kPq LJI(C1322610kPg c1322610kPg, String str, String str2, String str3) {
        String strLJI;
        String strLJI2 = c1322610kPg.LJI();
        boolean z = true;
        if (strLJI2 != null && strLJI2.length() != 0) {
            strLJI = c1322610kPg.LJI();
        } else {
            strLJI = "更多设置进入 使用管理助手";
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        String strLJIIIIZZ = c1322610kPg.LJIIIIZZ();
        if (strLJIIIIZZ != null && strLJIIIIZZ.length() != 0) {
            str3 = c1322610kPg.LJIIIIZZ();
        }
        String strLJII = c1322610kPg.LJII();
        if (strLJII == null) {
            strLJII = "";
        }
        SpannableString spannableString = new SpannableString(strLJI);
        if (strLJII.length() != 0) {
            z = false;
        }
        if (!z && StringsKt__StringsKt.contains$default((CharSequence) strLJI, (CharSequence) strLJII, false, 2, (Object) null)) {
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLJI, strLJII, 0, false, 6, (Object) null);
            int length = strLJII.length() + iIndexOf$default;
            if (iIndexOf$default > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), 0, iIndexOf$default, 17);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, iIndexOf$default, length, 17);
            if (strLJI.length() > length) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), length, strLJI.length(), 17);
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), 0, strLJI.length(), 17);
        }
        return new C1322710kPq(spannableString, str3);
    }

    public static C1322690kPo LJIIIIZZ(C1322610kPg c1322610kPg, String str, String str2, String str3, String str4) {
        C1316830kGM c1316830kGM;
        List<C1316830kGM> listLJIILL = c1322610kPg.LJIILL();
        if (listLJIILL != null && !listLJIILL.isEmpty()) {
            if (c1322610kPg.LJIILL().size() == 1) {
                c1316830kGM = c1322610kPg.LJIILL().get(0);
            } else {
                C1317600kHb.LJJJJIZL.getClass();
                int i = C1317600kHb.LJJJJJ.getInt("key_half_popup_title_last_index", -1);
                final Ref.IntRef intRef = new Ref.IntRef();
                int i2 = i + 1;
                intRef.element = i2;
                if (i2 >= c1322610kPg.LJIILL().size()) {
                    intRef.element = 0;
                }
                Task.callInBackground(new Callable() { // from class: X.02gR
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C1317630kHe c1317630kHe = C1317600kHb.LJJJJIZL;
                        int i3 = intRef.element;
                        c1317630kHe.getClass();
                        C1317600kHb.LJJJJJ.storeInt("key_half_popup_title_last_index", i3);
                        return Unit.INSTANCE;
                    }
                });
                c1316830kGM = c1322610kPg.LJIILL().get(intRef.element);
            }
        } else {
            c1316830kGM = new C1316830kGM(str, str3);
        }
        String strLIZ = c1316830kGM.LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            str = c1316830kGM.LIZ();
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
        String strLIZIZ = c1316830kGM.LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            str3 = c1316830kGM.LIZIZ();
        }
        return new C1322690kPo(str, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, str3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str4));
    }

    public static C1322670kPm LIZLLL(C1322610kPg c1322610kPg, String str, String str2, String str3, String str4, String str5) {
        String strLJFF;
        String strLJIILIIL = str3;
        String strLJFF2 = c1322610kPg.LJFF();
        if (strLJFF2 != null && strLJFF2.length() != 0) {
            strLJFF = c1322610kPg.LJFF();
        } else {
            strLJFF = "取消";
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
        String strLJIILIIL2 = c1322610kPg.LJIILIIL();
        if (strLJIILIIL2 != null && strLJIILIIL2.length() != 0) {
            strLJIILIIL = c1322610kPg.LJIILIIL();
        }
        return new C1322670kPm(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str4), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str5), strLJFF, strLJIILIIL);
    }

    public static C1322640kPj LJII(C1322610kPg c1322610kPg, int i, List list, String str, String str2, List list2, String str3) {
        List listLJIIL = list;
        Integer numLIZJ = c1322610kPg.LIZJ();
        if (numLIZJ != null) {
            i = numLIZJ.intValue();
        }
        if (c1322610kPg.LJIIL() != null && c1322610kPg.LJIIL().size() == 3) {
            listLJIIL = c1322610kPg.LJIIL();
        }
        int iIndexOf = listLJIIL.indexOf(Integer.valueOf(i));
        if (iIndexOf == -1) {
            iIndexOf = 0;
        }
        String strLJIIJJI = c1322610kPg.LJIIJJI();
        if (strLJIIJJI != null && strLJIIJJI.length() != 0) {
            str = c1322610kPg.LJIIJJI();
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
        List<String> listLJIIJ = c1322610kPg.LJIIJ();
        if (listLJIIJ != null && !listLJIIJ.isEmpty()) {
            list2 = c1322610kPg.LJIIJ();
        }
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TL_BR;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) it.next())));
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, CollectionsKt___CollectionsKt.toIntArray(arrayList));
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(LIZ(), 16.0f));
        gradientDrawable.setGradientType(0);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(UIUtils.dip2Px(LIZ(), 16.0f));
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3));
        return new C1322640kPj(listLJIIL, iIndexOf, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, gradientDrawable, gradientDrawable2);
    }
}
