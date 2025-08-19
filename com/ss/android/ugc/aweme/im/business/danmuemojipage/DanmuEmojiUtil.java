package com.ss.android.ugc.aweme.im.business.danmuemojipage;

import X.C1374070lkg;
import X.C1723450uqC;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.NinePatchDrawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.bean.BackgroundImage;
import com.ss.android.ugc.aweme.emoji.bean.DanmuEmoji;
import com.ss.android.ugc.aweme.emoji.bean.FontSetting;
import com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSetting;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.danmuemoji.DanmuEmojiResManager;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes29.dex */
public final class DanmuEmojiUtil {
    public static final int LIZ = (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, NitaOptAB.OPEN_ALL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 66, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    public static final int LIZIZ;

    static {
        float f = 3;
        LIZIZ = (((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 96, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static void LIZLLL(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        IMLog2.LJFF(IMModuleTag.MANGO_DANMU, throwable);
    }

    public static void LJIIL(String logInfo) {
        Intrinsics.checkNotNullParameter(logInfo, "logInfo");
        IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, logInfo, null);
    }

    public static boolean LIZ(String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            LJIIL("conversation is null");
            return false;
        }
        if (PlatformAbility.LIZIZ.getPad().isPad()) {
            LJIIL("isPad");
            return false;
        }
        if (!ConversationExtKt.LLILZ(conversationLJII)) {
            LJIIL("enablePlayAnimation true");
            return true;
        }
        LJIIL("isPublicGroup");
        return false;
    }

    public static boolean LJIIIZ(String str) {
        Character chFirstOrNull = StringsKt___StringsKt.firstOrNull(str);
        if (chFirstOrNull != null && str.length() == 1) {
            if ((Character.isLetter(chFirstOrNull.charValue()) && (Character.isUpperCase(chFirstOrNull.charValue()) || Character.isLowerCase(chFirstOrNull.charValue()))) || Character.isDigit(chFirstOrNull.charValue())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(Conversation conversation) {
        DanmuEmoji danmuEmoji;
        boolean z;
        boolean z2;
        if (conversation == null) {
            LJIIL("conversation is null");
            return false;
        }
        if (PlatformAbility.LIZIZ.getPad().isPad()) {
            LJIIL("isPad");
            return false;
        }
        DanmuEmojiResManager.LIZ.getClass();
        long jLIZJ = DanmuEmojiResManager.LIZJ();
        IBusinessData iBusinessDataLJIIJ = StrategyConfigManager.LJIIJ(StrategyConfigManager.a, "danmaku_emoji", null, 14);
        if ((iBusinessDataLJIIJ instanceof DanmuEmoji) && (danmuEmoji = (DanmuEmoji) iBusinessDataLJIIJ) != null) {
            long startTime = danmuEmoji.getStartTime();
            long endTime = danmuEmoji.getEndTime();
            boolean zLLILZ = ConversationExtKt.LLILZ(conversation);
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(ConversationExtKt.LJLI(conversation));
            if (conversationLJII != null && ConversationExtKt.LLILZ(conversationLJII)) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isPublicGroup: ");
            sb.append(zLLILZ);
            sb.append(", isParentGroupPublic: ");
            sb.append(zLLILZ);
            LJIIL(StringBuilderCache.release(sb));
            if (!zLLILZ && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (jLIZJ > 0 && startTime > 0 && endTime > 0) {
                if (!z2 && jLIZJ > startTime && jLIZJ < endTime) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("enableShowEntrance: true, ");
                    sb2.append(jLIZJ);
                    sb2.append(", (");
                    sb2.append(startTime);
                    sb2.append(", ");
                    sb2.append(endTime);
                    sb2.append(')');
                    LJIIL(StringBuilderCache.release(sb2));
                    return true;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("enableShowEntrance: false, ");
                sb3.append(z2);
                sb3.append(", ");
                sb3.append(jLIZJ);
                sb3.append(", (");
                sb3.append(startTime);
                sb3.append(", ");
                sb3.append(endTime);
                sb3.append(')');
                LJIIL(StringBuilderCache.release(sb3));
                return false;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("enableShowEntrance: false, data is not valid, ");
            sb4.append(z2);
            sb4.append(", ");
            sb4.append(jLIZJ);
            sb4.append(", (");
            sb4.append(startTime);
            sb4.append(", ");
            sb4.append(endTime);
            sb4.append(')');
            LJIIL(StringBuilderCache.release(sb4));
            return false;
        }
        LJIIL("danmuEmojiData is null");
        return false;
    }

    public static boolean LIZJ(Message message, String str) {
        boolean z;
        if (DanmuEmojiSetting.LIZ().getEnableBubblEntry() == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean zLJJI = CommonExtKt.LJJI(message);
        boolean zLIZIZ = LIZIZ(C1723450uqC.LIZ().LJII(str));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableShowReplyEntrance: ");
        sb.append(z);
        sb.append(' ');
        sb.append(zLJJI);
        sb.append(' ');
        sb.append(zLIZIZ);
        LJIIL(StringBuilderCache.release(sb));
        if (!z || !zLJJI || !zLIZIZ) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Boolean, java.lang.Object] */
    public static final void LJFF(Ref.ObjectRef objectRef, Function1 function1, Ref.ObjectRef objectRef2) {
        T t2 = objectRef.element;
        ?? r2 = Boolean.TRUE;
        if (Intrinsics.areEqual(t2, (Object) r2)) {
            LJIIL("hasInvokeCallback");
        } else if (Intrinsics.areEqual(objectRef2.element, Boolean.FALSE)) {
            objectRef.element = r2;
            LJIIL("load failed");
            function1.invoke(null);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Boolean, java.lang.Object] */
    public static final void LJI(Ref.ObjectRef<Boolean> objectRef, Ref.ObjectRef<Boolean> objectRef2, Ref.ObjectRef<Boolean> objectRef3, Function1<? super C1374070lkg, Unit> function1, C1374070lkg c1374070lkg) {
        Boolean bool = objectRef.element;
        ?? r1 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, (Object) r1)) {
            LJIIL("hasInvokeCallback");
        } else if (Intrinsics.areEqual(objectRef2.element, (Object) r1) && objectRef3.element != null) {
            objectRef.element = r1;
            LJIIL("all finish load");
            function1.invoke(c1374070lkg);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Boolean, java.lang.Object] */
    public static final void LJIIJJI(Ref.ObjectRef<Boolean> objectRef, Ref.ObjectRef<Boolean> objectRef2, Ref.ObjectRef<Boolean> objectRef3, Ref.ObjectRef<Boolean> objectRef4, Function0<Unit> function0) {
        Boolean bool = objectRef.element;
        ?? r1 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, (Object) r1)) {
            LJIIL("loadCommerceData, hasInvokeCallback");
            return;
        }
        if (Intrinsics.areEqual(objectRef2.element, (Object) r1) && Intrinsics.areEqual(objectRef3.element, (Object) r1) && Intrinsics.areEqual(objectRef4.element, (Object) r1)) {
            objectRef.element = r1;
            LJIIL("loadCommerceData, all finish load");
            function0.invoke();
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Boolean, java.lang.Object] */
    public static final void LJIIJ(Ref.ObjectRef<Boolean> objectRef, Ref.ObjectRef<Boolean> objectRef2, Ref.ObjectRef<Boolean> objectRef3, Ref.ObjectRef<Boolean> objectRef4, Function0<Unit> function0) {
        Boolean bool = objectRef.element;
        ?? r2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, (Object) r2)) {
            LJIIL("loadCommerceData, hasInvokeCallback");
            return;
        }
        Boolean bool2 = objectRef2.element;
        Boolean bool3 = Boolean.FALSE;
        if (Intrinsics.areEqual(bool2, bool3) || Intrinsics.areEqual(objectRef3.element, bool3) || Intrinsics.areEqual(objectRef4.element, bool3)) {
            objectRef.element = r2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load failed, ");
            sb.append(objectRef2.element);
            sb.append(' ');
            sb.append(objectRef3.element);
            sb.append(' ');
            sb.append(objectRef4.element);
            LJIIL(StringBuilderCache.release(sb));
            function0.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(final com.ss.android.ugc.aweme.emoji.bean.BackgroundImage r29, final java.lang.String r30, final android.content.Context r31, final int r32, final kotlin.jvm.functions.Function1 r33) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil.LJ(com.ss.android.ugc.aweme.emoji.bean.BackgroundImage, java.lang.String, android.content.Context, int, kotlin.jvm.functions.Function1):void");
    }

    public static Bitmap LJII(NinePatchDrawable contentDrawable, BackgroundImage backgroundImage, String str, Context context, int i, int i2) {
        Object objCreateFailure;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String fontColor;
        FontSetting fontSetting;
        Intrinsics.checkNotNullParameter(contentDrawable, "contentDrawable");
        Intrinsics.checkNotNullParameter(context, "context");
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        textPaint.setFakeBoldText(true);
        Object obj = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            if (backgroundImage == null || (fontSetting = backgroundImage.getFontSetting()) == null) {
                fontColor = null;
            } else {
                fontColor = fontSetting.getFontColor();
            }
            sb.append(fontColor);
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb)));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.danmuemojipage.dan10", "ghor1dan1bit", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = num.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse);
        }
        textPaint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        int iMeasureText = (int) (textPaint.measureText(str) + 0.5f);
        int iMax = Math.max(LIZIZ, iMeasureText) + i + i2;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iMax, contentDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        contentDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        contentDrawable.draw(canvas);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        if (str != null) {
            canvas.drawText(str, ((iMax / 2.0f) - (iMeasureText / 2.0f)) + ((i - i2) / 2.0f), (canvas.getHeight() / 2) - ((fontMetrics.top + fontMetrics.bottom) / 2), textPaint);
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static Bitmap LJIIIIZZ(int i, int i2, Context context, NinePatchDrawable ninePatchDrawable, BackgroundImage backgroundImage, String str) {
        Object objCreateFailure;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        float fMeasureText;
        int iMeasureText;
        String fontColor;
        FontSetting fontSetting;
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        textPaint.setFakeBoldText(true);
        Object obj = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            if (backgroundImage == null || (fontSetting = backgroundImage.getFontSetting()) == null) {
                fontColor = null;
            } else {
                fontColor = fontSetting.getFontColor();
            }
            sb.append(fontColor);
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb)));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.danmuemojipage.dan10", "gver2dan1bit", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = num.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse);
        }
        textPaint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        if (str != null) {
            SparseIntArray sparseIntArrayLJJIJIIJIL = EmojiServiceProxy.get().LJJIJIIJIL(str);
            int i4 = 0;
            while (i4 < str.length()) {
                int i5 = i4 + 1;
                int i6 = sparseIntArrayLJJIJIIJIL.get(i4, -1);
                if (i6 != -1) {
                    i5 = i6;
                }
                String strSubstring = str.substring(i4, i5);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                arrayList.add(strSubstring);
                i4 = i5;
            }
        }
        float f = fontMetrics.bottom - fontMetrics.top;
        Iterator it = arrayList.iterator();
        int i7 = 0;
        int i8 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i9 = i8 + 1;
            if (i8 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) next;
            if (LJIIIZ(str2)) {
                iMeasureText = (int) (textPaint.measureText(str2) + 0.5f);
            } else {
                iMeasureText = (int) (0.5f + f);
            }
            i7 += iMeasureText;
            i8 = i9;
        }
        int i10 = LIZ;
        int iMax = Math.max(i10, i7) + i + i2;
        float f2 = i;
        float f3 = f2 - fontMetrics.top;
        if (i7 < i10) {
            f3 += (i10 - i7) / 2.0f;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(ninePatchDrawable.getIntrinsicWidth(), iMax, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        ninePatchDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        ninePatchDrawable.draw(canvas);
        if (i7 < i10) {
            f2 += (i10 - i7) / 2.0f;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            int i11 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str3 = (String) next2;
            if (LJIIIZ(str3)) {
                canvas.save();
                canvas.rotate(90.0f);
                canvas.drawText(str3, f2, -((canvas.getWidth() / 2) + ((fontMetrics.top + fontMetrics.bottom) / 2)), textPaint);
                canvas.restore();
                fMeasureText = textPaint.measureText(str3);
            } else {
                canvas.drawText(str3, (canvas.getWidth() / 2.0f) - (textPaint.measureText(str3) / 2.0f), f3, textPaint);
                fMeasureText = f;
            }
            f3 += fMeasureText;
            f2 += fMeasureText;
            i3 = i11;
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
