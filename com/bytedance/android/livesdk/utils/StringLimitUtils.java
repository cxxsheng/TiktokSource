package com.bytedance.android.livesdk.utils;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class StringLimitUtils {
    static {
        new StringLimitUtils();
    }

    public static String ellipsisString$default(String content, int i, String ellipsis, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            ellipsis = "...";
        }
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(ellipsis, "ellipsis");
        if (content.length() > i) {
            int iCodePointCount = content.codePointCount(0, content.length());
            if (iCodePointCount > 0) {
                int i3 = iCodePointCount + 1;
                for (int i4 = 1; i4 < i3; i4++) {
                    int iOffsetByCodePoints = content.offsetByCodePoints(0, i4 - 1);
                    int iOffsetByCodePoints2 = content.offsetByCodePoints(0, i4);
                    if (iOffsetByCodePoints < i && iOffsetByCodePoints2 > i) {
                        StringBuilder sb = StringBuilderCache.get();
                        String strSubstring = content.substring(0, iOffsetByCodePoints2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        sb.append(strSubstring);
                        if (i4 >= iCodePointCount) {
                            ellipsis = "";
                        }
                        sb.append(ellipsis);
                        return StringBuilderCache.release(sb);
                    }
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            String strSubstring2 = content.substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb2.append(strSubstring2);
            sb2.append(ellipsis);
            return StringBuilderCache.release(sb2);
        }
        return content;
    }
}
