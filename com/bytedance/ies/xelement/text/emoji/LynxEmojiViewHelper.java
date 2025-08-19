package com.bytedance.ies.xelement.text.emoji;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;

/* loaded from: classes43.dex */
public final class LynxEmojiViewHelper {
    public static final LynxEmojiViewHelper INSTANCE = new LynxEmojiViewHelper();
    public static Pattern sEmojiPattern = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\[)([^\\[\\]]+)(])");
    public static boolean sInCheck;

    public final Pattern getSEmojiPattern() {
        return sEmojiPattern;
    }

    public final void setSEmojiPattern(Pattern pattern) {
        sEmojiPattern = pattern;
    }

    public final int getEmojiNum(String str) {
        int i = 0;
        if (!TextUtils.isEmpty(str)) {
            while (sEmojiPattern.matcher(str).find()) {
                i++;
            }
        }
        return i;
    }

    public final void checkEmoji(TextView textView) {
        int selectionStart;
        boolean z;
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (sInCheck) {
            return;
        }
        sInCheck = true;
        CharSequence text = textView.getText();
        List<String> validEmojisStr = getValidEmojisStr(textView.getContext(), text.toString());
        int size = validEmojisStr.size();
        if (!TextUtils.isEmpty(text) && size > 0) {
            SpannableString spannableString = new SpannableString(text);
            LynxEmojiSpan[] lynxEmojiSpanArr = (LynxEmojiSpan[]) spannableString.getSpans(0, text.length(), LynxEmojiSpan.class);
            if (lynxEmojiSpanArr != null && lynxEmojiSpanArr.length > 0) {
                if (lynxEmojiSpanArr.length != size) {
                    z = true;
                } else {
                    z = false;
                }
                int length = lynxEmojiSpanArr.length;
                for (int i = 0; i < length; i++) {
                    LynxEmojiSpan lynxEmojiSpan = lynxEmojiSpanArr[i];
                    spannableString.removeSpan(lynxEmojiSpan);
                    if (i < size && !z && !TextUtils.equals(lynxEmojiSpan.getText(), validEmojisStr.get(i))) {
                        z = true;
                    }
                }
                if (!z) {
                    sInCheck = false;
                    return;
                }
            }
            boolean z2 = textView instanceof EditText;
            if (z2) {
                selectionStart = textView.getSelectionStart();
            } else {
                selectionStart = 0;
            }
            LynxEmojiResHelper companion = LynxEmojiResHelper.Companion.getInstance();
            Matcher matcher = sEmojiPattern.matcher(text);
            while (matcher.find()) {
                int iStart = matcher.start();
                int iEnd = matcher.end();
                String strGroup = matcher.group();
                Drawable realDrawable = companion.getRealDrawable(textView.getContext(), strGroup);
                if (realDrawable != null) {
                    int lineHeight = textView.getLineHeight();
                    realDrawable.setBounds(0, 0, (int) ((lineHeight * ((realDrawable.getIntrinsicWidth() + 0.0f) / realDrawable.getIntrinsicHeight())) + 0.5f), lineHeight);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new LynxEmojiSpan(realDrawable, Integer.valueOf(iEnd - iStart), strGroup), iStart, iEnd, 33);
                    if (selectionStart > iStart && selectionStart < iEnd && z2) {
                        ((EditText) textView).setSelection(iEnd);
                    }
                }
            }
            if (z2) {
                Editable editableText = textView.getEditableText();
                if (editableText != null) {
                    editableText.replace(0, text.length(), spannableString);
                }
            } else {
                textView.setText(spannableString);
            }
            sInCheck = false;
            return;
        }
        sInCheck = false;
    }

    public final int checkContainsEmoji(Context context, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (TextUtils.isEmpty(text)) {
            return 0;
        }
        List<String> validEmojisStr = getValidEmojisStr(context, text);
        if (validEmojisStr.isEmpty()) {
            return 0;
        }
        Iterator<String> it = validEmojisStr.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        if (text.length() > length) {
            return 2;
        }
        if (text.length() != length) {
            return 0;
        }
        return 1;
    }

    public final List<String> getValidEmojisStr(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            ArrayList arrayList = new ArrayList();
            Matcher matcher = sEmojiPattern.matcher(str);
            while (matcher.find()) {
                String emoji = matcher.group();
                if (LynxEmojiResHelper.Companion.getInstance().getRealDrawable(context, emoji) != null) {
                    Intrinsics.checkNotNullExpressionValue(emoji, "emoji");
                    arrayList.add(emoji);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public final String[] javaSplit(String src, String regex, int i) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(regex, "regex");
        if (TextUtils.isEmpty(src)) {
            return null;
        }
        Object[] array = new Regex(regex).split(src, RangesKt___RangesKt.coerceAtLeast(i, 0)).toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public final CharSequence convertToEmojiSpan(Context context, CharSequence charSequence, int i) {
        LynxEmojiResHelper companion = LynxEmojiResHelper.Companion.getInstance();
        Matcher matcher = sEmojiPattern.matcher(charSequence);
        SpannableString spannableString = new SpannableString(charSequence);
        while (matcher.find()) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            String strGroup = matcher.group();
            Drawable realDrawable = companion.getRealDrawable(context, strGroup);
            if (realDrawable != null) {
                realDrawable.setBounds(0, 0, (int) ((i * ((realDrawable.getIntrinsicWidth() + 0.0f) / realDrawable.getIntrinsicHeight())) + 0.5f), i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new LynxEmojiSpan(realDrawable, Integer.valueOf(iEnd - iStart), strGroup), iStart, iEnd, 33);
            }
        }
        return spannableString;
    }
}
