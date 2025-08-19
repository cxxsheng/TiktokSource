package com.ss.android.ugc.aweme.im.sdk.chat.utils;

import X.C2354181Gyr;
import X.C2354191Gys;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMNoticeStringPieceSpeicalPunctStr;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePiece;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ClickNoticePiece;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextNoticePiece;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes48.dex */
public final class IMNoticeLocalInsertUtil {
    public static final IMNoticeLocalInsertUtil LIZ = new IMNoticeLocalInsertUtil();
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;
    public static final String LJI;
    public static final String LJII;

    public final String getCOMPILE_PUNCTUATION_END_MARK() {
        return LIZLLL;
    }

    public final String getCOMPILE_PUNCTUATION_START_MARK() {
        return LIZJ;
    }

    public final String getCOMPILE_SPACE_MARK() {
        return LJ;
    }

    static {
        Lazy lazy = IMNoticeStringPieceSpeicalPunctStr.LIZ;
        String str = (String) IMNoticeStringPieceSpeicalPunctStr.LIZ.getValue();
        if (str == null) {
            str = ".,!?;:？：，。";
        }
        LIZIZ = str;
        C2354181Gyr c2354181Gyr = C2354191Gys.LIZ;
        C2354181Gyr c2354181Gyr2 = C2354191Gys.LIZ;
        String strLIZLLL = c2354181Gyr2.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "^[\\p{Punct}].*";
        }
        LIZJ = strLIZLLL;
        String strLJ = c2354181Gyr2.LJ();
        if (strLJ == null) {
            strLJ = ".*[\\p{Punct}]$";
        }
        LIZLLL = strLJ;
        String strLJFF = c2354181Gyr2.LJFF();
        if (strLJFF == null) {
            strLJFF = "^\\s|\\s$";
        }
        LJ = strLJFF;
        String strLIZ = c2354181Gyr2.LIZ();
        if (strLIZ == null) {
            strLIZ = "(\\-|\\+|\\*|\\¥|\\#)?(([0-9]{1,})(\\.|\\,|\\/|\\*|\\-|\\:|\\+|\\-))?([0-9]{1,}(\\%|\\°C|\\°|s|km|m|kg)?)";
        }
        LJFF = strLIZ;
        String strLIZIZ = c2354181Gyr2.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = ".*\\S{1,} $ ";
        }
        LJI = strLIZIZ;
        String strLIZJ = c2354181Gyr2.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "^ \\S{1,}.*";
        }
        LJII = strLIZJ;
    }

    public final boolean isEndWithPunctuationMark(String str) {
        if (str.length() == 0) {
            return false;
        }
        return StringsKt__StringsKt.contains$default((CharSequence) LIZIZ, str.charAt(str.length() - 1), false, 2, (Object) null);
    }

    public final List<String> getDigitMatchList(String str) {
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(LJFF).matcher(str);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            String strGroup = matcher.group();
            Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
            arrayList.add(strGroup);
        }
        return arrayList;
    }

    public final boolean isNeedAddSpace(BaseNoticePiece baseNoticePiece) {
        String text;
        if (baseNoticePiece == null) {
            return false;
        }
        BaseNoticePiece baseNoticePiece2 = null;
        if (baseNoticePiece instanceof TextNoticePiece) {
            baseNoticePiece2 = baseNoticePiece;
        }
        if (baseNoticePiece2 == null || (text = baseNoticePiece2.getText()) == null) {
            if (!(baseNoticePiece instanceof ClickNoticePiece)) {
                return true;
            }
            text = baseNoticePiece.getText();
        }
        return !isEndWithPunctuationMark(text);
    }

    public final boolean isDigitMatchError(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        List<String> digitMatchList = getDigitMatchList(content);
        for (String str : digitMatchList) {
            if (!LIZ.isDigitSpaceMatch(StringsKt__StringsKt.indexOf$default((CharSequence) content, str, 0, false, 6, (Object) null), str.length(), content)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMNoticeLocalInsertUtil 检验失败 数字校验 ***text");
                sb.append(content);
                sb.append("****前后空格有问题");
                sb.append(str);
                IMLog.LIZ(StringBuilderCache.release(sb));
                return true;
            }
        }
        List<String> digitMatchList2 = getDigitMatchList(StringsKt__StringsJVMKt.replace$default(content, " ", "", false, 4, (Object) null));
        if (digitMatchList.size() == digitMatchList2.size()) {
            int size = digitMatchList.size();
            for (int i = 0; i < size; i++) {
                if (!Intrinsics.areEqual(digitMatchList.get(i), digitMatchList2.get(i))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("IMNoticeLocalInsertUtil 检验失败 数字校验 ***text");
                    sb2.append(content);
                    sb2.append("**** 是否有问题");
                    sb2.append(true);
                    sb2.append(" matchList");
                    sb2.append(digitMatchList);
                    sb2.append(" matchListNoSpace");
                    sb2.append(digitMatchList2);
                    IMLog.LIZ(StringBuilderCache.release(sb2));
                }
            }
            return false;
        }
        return true;
    }

    public final boolean isPatternMatch(String content, String pattern) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(pattern).matcher(content).find();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.ut.IMNoticeLocalInsertUtil", "ispat1mat", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    public final SystemContent clientSetTipsSystemContent(int i, String str, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        String strRelease = "";
        int i2 = 1;
        BaseNoticePiece baseNoticePiece = null;
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            BaseNoticePiece baseNoticePiece2 = (BaseNoticePiece) obj;
            if (LIZ.isNeedAddSpace(baseNoticePiece)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(' ');
                strRelease = StringBuilderCache.release(sb);
            }
            SystemContent.Key key = baseNoticePiece2.getKey(i2);
            if (key != null) {
                arrayList.add(key);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("{{");
                sb2.append(i2);
                sb2.append("}}");
                strRelease = StringBuilderCache.release(sb2);
                i2++;
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append(baseNoticePiece2.getText());
                strRelease = StringBuilderCache.release(sb3);
            }
            baseNoticePiece = baseNoticePiece2;
            i3 = i4;
        }
        SystemContent systemContent = new SystemContent();
        systemContent.setType(i);
        systemContent.setTips(strRelease);
        systemContent.setTemplate((SystemContent.Key[]) arrayList.toArray(new SystemContent.Key[0]));
        systemContent.setScene(str);
        return systemContent;
    }

    public final boolean isDigitSpaceMatch(int i, int i2, String str) {
        boolean z;
        String strSubstring = str.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(i + i2, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMNoticeLocalInsertUtil isDigitSpaceMatch content");
        sb.append(str);
        sb.append(" index");
        sb.append(i);
        sb.append(" length");
        sb.append(i2);
        sb.append(" pre");
        sb.append(strSubstring);
        sb.append(" end");
        sb.append(strSubstring2);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (strSubstring.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String str2 = LJI;
            if (!isPatternMatch(strSubstring, str2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMNoticeLocalInsertUtil isDigitSpaceMatch pre");
                sb2.append(strSubstring);
                sb2.append(' ');
                sb2.append(isPatternMatch(strSubstring, str2));
                IMLog.LIZ(StringBuilderCache.release(sb2));
                return false;
            }
        }
        if (strSubstring2.length() > 0) {
            String str3 = LJII;
            if (!isPatternMatch(strSubstring2, str3)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("IMNoticeLocalInsertUtil isDigitSpaceMatch end");
                sb3.append(strSubstring2);
                sb3.append(' ');
                sb3.append(isPatternMatch(strSubstring2, str3));
                IMLog.LIZ(StringBuilderCache.release(sb3));
                return false;
            }
        }
        return true;
    }
}
