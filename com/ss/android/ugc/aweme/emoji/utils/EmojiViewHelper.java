package com.ss.android.ugc.aweme.emoji.utils;

import X.C1740710vI2;
import X.C1849260y77;
import X.C1862420ySL;
import X.C846450X2i;
import X.InterfaceC1861410yQi;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.view.EmojiSpan;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes31.dex */
public class EmojiViewHelper {
    public static final Pattern LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\[)([^\\[\\]]+)(])");
    public static boolean LIZIZ = false;

    public static ISmallEmojiAdapter LJIIJJI() {
        return EmojiServiceProxy.get().getSmartAdapter();
    }

    public static int checkEmoji(TextView textView) {
        return LJ(textView, null, 0);
    }

    public static boolean LIZIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                if (LIZ.matcher(str).find()) {
                    return true;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.emo", "chcon36emfas1", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static int LJIIJ(String str) {
        int i = 0;
        if (!TextUtils.isEmpty(str)) {
            try {
                while (LIZ.matcher(str).find()) {
                    i++;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.emo", "gemnum1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return i;
    }

    public static int LIZLLL(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(?:[\\uD83C\\uDF00-\\uD83D\\uDDFF]|[\\uD83E\\uDD00-\\uD83E\\uDDFF]|[\\uD83D\\uDE00-\\uD83D\\uDE4F]|[\\uD83D\\uDE80-\\uD83D\\uDEFF]|[\\u2600-\\u26FF]\\uFE0F?|[\\u2700-\\u27BF]\\uFE0F?|\\u24C2\\uFE0F?|[\\uD83C\\uDDE6-\\uD83C\\uDDFF]{1,2}|[\\uD83C\\uDD70\\uD83C\\uDD71\\uD83C\\uDD7E\\uD83C\\uDD7F\\uD83C\\uDD8E\\uD83C\\uDD91-\\uD83C\\uDD9A]\\uFE0F?|[\\u0023\\u002A\\u0030-\\u0039]\\uFE0F?\\u20E3|[\\u2194-\\u2199\\u21A9-\\u21AA]\\uFE0F?|[\\u2B05-\\u2B07\\u2B1B\\u2B1C\\u2B50\\u2B55]\\uFE0F?|[\\u2934\\u2935]\\uFE0F?|[\\u3030\\u303D]\\uFE0F?|[\\u3297\\u3299]\\uFE0F?|[\\uD83C\\uDE01\\uD83C\\uDE02\\uD83C\\uDE1A\\uD83C\\uDE2F\\uD83C\\uDE32-\\uD83C\\uDE3A\\uD83C\\uDE50\\uD83C\\uDE51]\\uFE0F?|[\\u203C\\u2049]\\uFE0F?|[\\u25AA\\u25AB\\u25B6\\u25C0\\u25FB-\\u25FE]\\uFE0F?|[\\u00A9\\u00AE]\\uFE0F?|[\\u2122\\u2139]\\uFE0F?|\\uD83C\\uDC04\\uFE0F?|\\uD83C\\uDCCF\\uFE0F?|[\\u231A\\u231B\\u2328\\u23CF\\u23E9-\\u23F3\\u23F8-\\u23FA]\\uFE0F?)").matcher(str);
            while (matcher.find()) {
                arrayList.add(matcher.group());
            }
            for (int i = 0; i < arrayList.size(); i++) {
                ((String) arrayList.get(i)).getClass();
            }
            Matcher matcher2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\[)([^\\[\\]]+)(])").matcher(str);
            while (matcher2.find()) {
                String strGroup = matcher2.group();
                if (LJIIJJI().getRealDrawable(PlatformAbility.LIZIZ.getApplication().getCurrentActivity(), strGroup) != null) {
                    arrayList.add(strGroup);
                }
            }
            int length = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                length += ((String) arrayList.get(i2)).length();
            }
            if (length == 0) {
                return 0;
            }
            if (length == str.length()) {
                return 1;
            }
            return 2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.emo", "chcon11sysem", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static void LIZ(RemoteImageView remoteImageView, BaseEmoji baseEmoji) {
        LJIIJJI().bindBaseEmoji(remoteImageView, baseEmoji);
    }

    public static int LIZJ(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        List listLJIIL = LJIIL(context, str, null);
        if (CollectionUtils.isEmpty(listLJIIL)) {
            return 0;
        }
        Iterator it = ((ArrayList) listLJIIL).iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((String) it.next()).length();
        }
        if (str.length() > length) {
            return 2;
        }
        if (str.length() != length) {
            return 0;
        }
        return 1;
    }

    public static void LJII(TextView textView, String str, String str2) {
        LJI(textView, null, str, str2, 0, -1);
    }

    public static CharSequence LJFF(CharSequence charSequence, int i, C846450X2i c846450X2i) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Activity currentActivity = platformAbility.getApplication().getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = platformAbility.getApplication().getTopActivity();
        }
        SpannableString spannableString = new SpannableString(charSequence);
        if (!LJIILJJIL(currentActivity, charSequence, spannableString, null, false, c846450X2i)) {
            return charSequence;
        }
        LJIILL(currentActivity, i, charSequence, spannableString, -1, null, false, c846450X2i, null);
        return spannableString;
    }

    public static int LJ(final TextView textView, C846450X2i c846450X2i, int i) {
        final int selectionStart;
        int lineHeight = i;
        if (LIZIZ) {
            return -1;
        }
        LIZIZ = true;
        CharSequence text = textView.getText();
        SpannableString spannableString = new SpannableString(text);
        if (!LJIILJJIL(textView.getContext(), text, spannableString, null, false, c846450X2i)) {
            LIZIZ = false;
            return -1;
        }
        boolean z = textView instanceof EditText;
        if (z) {
            selectionStart = textView.getSelectionStart();
        } else {
            selectionStart = 0;
        }
        if (lineHeight <= 0) {
            lineHeight = textView.getLineHeight();
        }
        int iLJIILL = LJIILL(textView.getContext(), lineHeight, text, spannableString, -1, null, false, c846450X2i, new InterfaceC1861410yQi() { // from class: X.0yQg
            @Override // X.InterfaceC1861410yQi
            public final void LIZ(int i2, int i3) {
                int i4 = selectionStart;
                if (i4 > i2 && i4 < i3) {
                    TextView textView2 = textView;
                    if (textView2 instanceof EditText) {
                        ((EditText) textView2).setSelection(i3);
                    }
                }
            }
        });
        if (z) {
            Editable editableText = textView.getEditableText();
            if (editableText != null) {
                editableText.replace(0, editableText.length(), spannableString);
            }
        } else {
            textView.setText(spannableString);
        }
        LIZIZ = false;
        return iLJIILL;
    }

    public static List LJIIL(Context context, String str, C846450X2i c846450X2i) {
        if (context == null) {
            context = PlatformAbility.LIZIZ.getApplication().getCurrentActivity();
        }
        if (context == null) {
            context = PlatformAbility.LIZIZ.getApplication().getTopActivity();
        }
        if (context != null && !TextUtils.isEmpty(str)) {
            ArrayList arrayList = new ArrayList();
            try {
                Matcher matcher = LIZ.matcher(str);
                while (matcher.find()) {
                    String strGroup = matcher.group();
                    if (c846450X2i != null && c846450X2i.LIZ(strGroup) != null) {
                        arrayList.add(strGroup);
                    } else if (LJIIJJI().getRealDrawable(context, strGroup) != null) {
                        arrayList.add(strGroup);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.emo", "gvalemostr2", "java/lang/Exception", ProfileManager.VERSION);
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static CharSequence convertToEmojiSpan(Context context, CharSequence charSequence, int i) {
        int i2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ISmallEmojiAdapter iSmallEmojiAdapterLJIIJJI = LJIIJJI();
        SpannableString spannableString = new SpannableString(charSequence);
        int i3 = 0;
        try {
            Matcher matcher = LIZ.matcher(charSequence);
            i2 = 0;
            while (matcher.find()) {
                try {
                    int iStart = matcher.start();
                    int iEnd = matcher.end();
                    String strGroup = matcher.group();
                    Drawable realDrawable = iSmallEmojiAdapterLJIIJJI.getRealDrawable(context, strGroup);
                    if (realDrawable != null) {
                        i2++;
                        realDrawable.setBounds(0, 0, (int) ((i * ((realDrawable.getIntrinsicWidth() + 0.0f) / realDrawable.getIntrinsicHeight())) + 0.5f), i);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new EmojiSpan(realDrawable, Integer.valueOf(iEnd - iStart), strGroup, "convertToEmojiSpan"), iStart, iEnd, 33);
                    }
                } catch (Exception e) {
                    e = e;
                    i3 = i2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.emo", "con1temspa", "java/lang/Exception", ProfileManager.VERSION);
                    i2 = i3;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("EmojiViewHelper xxx convertToEmojiSpan new cost: ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb.append("ms enter_from:  ");
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    EmojiMobHelper.LIZ(i2, System.currentTimeMillis() - jCurrentTimeMillis, "converToEmojiSpan", "other");
                    return spannableString;
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("EmojiViewHelper xxx convertToEmojiSpan new cost: ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append("ms enter_from:  ");
        IMLog.LIZ(StringBuilderCache.release(sb2));
        EmojiMobHelper.LIZ(i2, System.currentTimeMillis() - jCurrentTimeMillis, "converToEmojiSpan", "other");
        return spannableString;
    }

    public static boolean LJIILIIL(EmojiSpan emojiSpan, SpannableString spannableString, List<C1849260y77> list, int i) {
        if (list != null && i != -1) {
            try {
                C1849260y77 c1849260y77 = list.get(i);
                if (spannableString.getSpanStart(emojiSpan) != c1849260y77.LIZ || spannableString.getSpanEnd(emojiSpan) != c1849260y77.LIZIZ || emojiSpan.getText() != c1849260y77.LIZJ) {
                    return false;
                }
                if (emojiSpan.getDrawable() == null) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.emo", "isspaalr", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e(e);
            }
        }
        return false;
    }

    public static CharSequence LJIIIZ(Context context, CharSequence charSequence, int i, String str, String str2) {
        return LJIIIIZZ(context, charSequence, i, C1862420ySL.LIZJ, str, str2);
    }

    public static CharSequence LJIIIIZZ(Context context, CharSequence charSequence, int i, int i2, String str, String str2) {
        int i3;
        int i4;
        if (!C1862420ySL.LIZIZ) {
            return convertToEmojiSpan(context, charSequence, i);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ISmallEmojiAdapter iSmallEmojiAdapterLJIIJJI = LJIIJJI();
        SpannableString spannableString = new SpannableString(charSequence);
        try {
            Matcher matcher = LIZ.matcher(charSequence);
            i4 = 0;
            while (true) {
                try {
                    if (!matcher.find()) {
                        break;
                    }
                    i3 = i4 + 1;
                    if (i4 == i2 && i2 > 0) {
                        i4 = i3;
                        break;
                    }
                    try {
                        int iStart = matcher.start();
                        int iEnd = matcher.end();
                        String strGroup = matcher.group();
                        Drawable realDrawable = iSmallEmojiAdapterLJIIJJI.getRealDrawable(context, strGroup);
                        if (realDrawable != null) {
                            realDrawable.setBounds(0, 0, (int) ((i * ((realDrawable.getIntrinsicWidth() + 0.0f) / realDrawable.getIntrinsicHeight())) + 0.5f), i);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new EmojiSpan(realDrawable, Integer.valueOf(iEnd - iStart), strGroup, "convertToEmojiSpan"), iStart, iEnd, 33);
                        }
                        i4 = i3;
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.emo", "con1temspalim", "java/lang/Exception", ProfileManager.VERSION);
                        i4 = i3;
                        EmojiMobHelper.LIZ(i4, System.currentTimeMillis() - jCurrentTimeMillis, str, str2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("EmojiViewHelper xxx convertToEmojiSpanLimit new cost: ");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        sb.append("ms enter_from:  ");
                        sb.append(str2);
                        IMLog.LIZ(StringBuilderCache.release(sb));
                        return spannableString;
                    }
                } catch (Exception e2) {
                    e = e2;
                    i3 = i4;
                }
            }
        } catch (Exception e3) {
            e = e3;
            i3 = 0;
        }
        EmojiMobHelper.LIZ(i4, System.currentTimeMillis() - jCurrentTimeMillis, str, str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("EmojiViewHelper xxx convertToEmojiSpanLimit new cost: ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append("ms enter_from:  ");
        sb2.append(str2);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        return spannableString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    public static boolean LJIILJJIL(Context context, CharSequence charSequence, SpannableString spannableString, List list, boolean z, C846450X2i c846450X2i) {
        ?? arrayList;
        boolean z2;
        Drawable drawableLIZ;
        if (list == null) {
            arrayList = LJIIL(context, charSequence.toString(), c846450X2i);
        } else {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C1849260y77) it.next()).LIZJ);
            }
        }
        int size = arrayList.size();
        if (TextUtils.isEmpty(charSequence) || size <= 0) {
            return false;
        }
        EmojiSpan[] emojiSpanArr = (EmojiSpan[]) spannableString.getSpans(0, spannableString.length(), EmojiSpan.class);
        if (emojiSpanArr != null && emojiSpanArr.length > 0) {
            if (emojiSpanArr.length != size) {
                z2 = true;
            } else {
                z2 = false;
            }
            int length = emojiSpanArr.length;
            for (int i = 0; i < length; i++) {
                EmojiSpan emojiSpan = emojiSpanArr[i];
                if (!z || !LJIILIIL(emojiSpan, spannableString, list, i)) {
                    spannableString.removeSpan(emojiSpan);
                }
                if (c846450X2i == null) {
                    drawableLIZ = null;
                } else {
                    drawableLIZ = c846450X2i.LIZ(emojiSpan.getText().toString());
                }
                if ((i < size && !z2 && !TextUtils.equals(emojiSpan.getText(), (CharSequence) arrayList.get(i))) || drawableLIZ != null) {
                    z2 = true;
                }
            }
            if (!z2) {
                return false;
            }
        }
        return true;
    }

    public static int LJI(final TextView textView, C846450X2i c846450X2i, String str, String str2, int i, int i2) {
        ArrayList arrayList;
        Drawable realDrawable;
        int i3 = i2;
        int lineHeight = i;
        if (lineHeight <= 0) {
            lineHeight = textView.getLineHeight();
        }
        if (!C1862420ySL.LIZIZ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iLJ = LJ(textView, c846450X2i, lineHeight);
            EmojiMobHelper.LIZ(iLJ, System.currentTimeMillis() - jCurrentTimeMillis, str, str2);
            return iLJ;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (LIZIZ) {
            return -1;
        }
        LIZIZ = true;
        CharSequence text = textView.getText();
        SpannableString spannableString = new SpannableString(text);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmojiViewHelper xxx checkEmoji new stage 1 cost: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
        sb.append("ms enter_from:  ");
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (C1862420ySL.LJ) {
            Context context = textView.getContext();
            String string = text.toString();
            if ((context != null || (context = C1740710vI2.LJ()) != null) && !TextUtils.isEmpty(string)) {
                arrayList = new ArrayList();
                long jCurrentTimeMillis3 = 0;
                try {
                    Matcher matcher = LIZ.matcher(string);
                    while (matcher.find()) {
                        String strGroup = matcher.group();
                        int iStart = matcher.start();
                        int iEnd = matcher.end();
                        long jCurrentTimeMillis4 = System.currentTimeMillis();
                        if ((c846450X2i != null && (realDrawable = c846450X2i.LIZ(strGroup)) != null) || (realDrawable = LJIIJJI().getRealDrawable(context, strGroup)) != null) {
                            arrayList.add(new C1849260y77(iStart, iEnd, strGroup, realDrawable));
                        }
                        jCurrentTimeMillis3 += System.currentTimeMillis() - jCurrentTimeMillis4;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.emo", "gvalemspadat7", "java/lang/Exception", ProfileManager.VERSION);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("EmojiViewHelper xxx getValidEmojiSpanDatas getDrawable cost: ");
                sb2.append(jCurrentTimeMillis3);
                IMLog.LIZ(StringBuilderCache.release(sb2));
            } else {
                arrayList = new ArrayList();
            }
        } else {
            arrayList = null;
        }
        Context context2 = textView.getContext();
        boolean z = C1862420ySL.LJFF;
        if (!LJIILJJIL(context2, text, spannableString, arrayList, z, c846450X2i)) {
            LIZIZ = false;
            return -1;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("EmojiViewHelper xxx checkEmoji new stage 2 cost: ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis2);
        sb3.append("ms enter_from: ");
        sb3.append(str2);
        IMLog.LIZ(StringBuilderCache.release(sb3));
        final int selectionStart = textView.getSelectionStart();
        int i4 = C1862420ySL.LIZJ;
        if (i3 <= 0) {
            i3 = i4;
        }
        int iLJIILL = LJIILL(textView.getContext(), lineHeight, text, spannableString, i3, arrayList, z, c846450X2i, new InterfaceC1861410yQi() { // from class: X.0yQh
            @Override // X.InterfaceC1861410yQi
            public final void LIZ(int i5, int i6) {
                int i7 = selectionStart;
                if (i7 > i5 && i7 < i6) {
                    ((EditText) textView).setSelection(i6);
                }
            }
        });
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("EmojiViewHelper xxx checkEmoji new stage 3 cost: ");
        sb4.append(System.currentTimeMillis() - jCurrentTimeMillis2);
        sb4.append("ms enter_from: ");
        sb4.append(str2);
        IMLog.LIZ(StringBuilderCache.release(sb4));
        int selectionStart2 = textView.getSelectionStart();
        int selectionEnd = textView.getSelectionEnd();
        textView.setText(spannableString);
        if (textView instanceof EditText) {
            ((EditText) textView).setSelection(selectionStart2, selectionEnd);
        }
        LIZIZ = false;
        EmojiMobHelper.LIZ(iLJIILL, System.currentTimeMillis() - jCurrentTimeMillis2, str, str2);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("EmojiViewHelper xxx checkEmoji new cost: ");
        sb5.append(System.currentTimeMillis() - jCurrentTimeMillis2);
        sb5.append("ms enter_from:  ");
        sb5.append(str2);
        IMLog.LIZ(StringBuilderCache.release(sb5));
        return iLJIILL;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:(2:64|19)|(11:(5:24|(1:30)|31|(0)(1:71)|46)(1:23)|66|34|(1:36)|37|(1:41)|42|(1:44)|45|70|46)|60|33) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010c, code lost:
    
        r8 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x004b A[EDGE_INSN: B:69:0x004b->B:17:0x004b BREAK  A[LOOP:0: B:56:0x0104->B:46:0x0102], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJIILL(android.content.Context r20, int r21, java.lang.CharSequence r22, android.text.SpannableString r23, int r24, final java.util.List r25, boolean r26, X.C846450X2i r27, X.InterfaceC1861410yQi r28) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper.LJIILL(android.content.Context, int, java.lang.CharSequence, android.text.SpannableString, int, java.util.List, boolean, X.0X2i, X.0yQi):int");
    }
}
