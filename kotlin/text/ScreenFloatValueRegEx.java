package kotlin.text;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes34.dex */
public final class ScreenFloatValueRegEx {
    public static final ScreenFloatValueRegEx INSTANCE = new ScreenFloatValueRegEx();
    public static final Regex value;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[eE][+-]?");
        sb.append("(\\p{Digit}+)");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("(0[xX]");
        sb2.append("(\\p{XDigit}+)");
        sb2.append("(\\.)?)|(0[xX]");
        sb2.append("(\\p{XDigit}+)");
        sb2.append("?(\\.)");
        sb2.append("(\\p{XDigit}+)");
        sb2.append(')');
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append('(');
        sb3.append("(\\p{Digit}+)");
        sb3.append("(\\.)?(");
        sb3.append("(\\p{Digit}+)");
        sb3.append("?)(");
        sb3.append(strRelease);
        sb3.append(")?)|(\\.(");
        sb3.append("(\\p{Digit}+)");
        sb3.append(")(");
        sb3.append(strRelease);
        sb3.append(")?)|((");
        sb3.append(strRelease2);
        sb3.append(")[pP][+-]?");
        sb3.append("(\\p{Digit}+)");
        sb3.append(')');
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[\\x00-\\x20]*[+-]?(NaN|Infinity|((");
        sb4.append(strRelease3);
        sb4.append(")[fFdD]?))[\\x00-\\x20]*");
        value = new Regex(StringBuilderCache.release(sb4));
    }
}
