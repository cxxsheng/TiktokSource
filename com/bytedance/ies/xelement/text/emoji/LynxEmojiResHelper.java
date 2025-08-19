package com.bytedance.ies.xelement.text.emoji;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LynxEmojiResHelper implements ILynxEmojiAdapter {
    public static final Companion Companion = new Companion();
    public static LynxEmojiResHelper sInstance;
    public ILynxEmojiAdapter adapter;

    @JvmStatic
    public static final LynxEmojiResHelper getInstance() {
        return Companion.getInstance();
    }

    public final ILynxEmojiAdapter getAdapter() {
        ILynxEmojiAdapter iLynxEmojiAdapter = this.adapter;
        if (iLynxEmojiAdapter != null) {
            return iLynxEmojiAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
    public int getAllEmojiCount() {
        return getAdapter().getAllEmojiCount();
    }

    @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
    public String getEmojiResourceMd5() {
        return getAdapter().getEmojiResourceMd5();
    }

    public static final class Companion {
        @JvmStatic
        public final LynxEmojiResHelper getInstance() {
            if (LynxEmojiResHelper.sInstance == null) {
                synchronized (LynxEmojiResHelper.class) {
                    if (LynxEmojiResHelper.sInstance == null) {
                        LynxEmojiResHelper.sInstance = new LynxEmojiResHelper();
                    }
                }
            }
            LynxEmojiResHelper lynxEmojiResHelper = LynxEmojiResHelper.sInstance;
            Intrinsics.checkNotNull(lynxEmojiResHelper);
            return lynxEmojiResHelper;
        }
    }

    public final void setAdapter(ILynxEmojiAdapter iLynxEmojiAdapter) {
        Intrinsics.checkNotNullParameter(iLynxEmojiAdapter, "<set-?>");
        this.adapter = iLynxEmojiAdapter;
    }

    @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
    public Drawable getTabIcon(Context context) {
        return getAdapter().getTabIcon(context);
    }

    @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
    public boolean isValidEmojiText(String str) {
        return getAdapter().isValidEmojiText(str);
    }

    public final LinkedHashMap<String, Integer> calculateEmojiCount(CharSequence charSequence) {
        int iValueOf;
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        if (TextUtils.isEmpty(charSequence)) {
            return linkedHashMap;
        }
        Matcher matcher = LynxEmojiViewHelper.INSTANCE.getSEmojiPattern().matcher(charSequence);
        while (matcher.find()) {
            String emojiText = matcher.group();
            if (isValidEmojiText(emojiText)) {
                Integer num = linkedHashMap.get(emojiText);
                if (num != null && num.intValue() > 0) {
                    iValueOf = Integer.valueOf(num.intValue() + 1);
                } else {
                    iValueOf = 1;
                }
                Intrinsics.checkNotNullExpressionValue(emojiText, "emojiText");
                linkedHashMap.put(emojiText, iValueOf);
            }
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
    public Drawable getRealDrawable(Context context, String str) {
        return getAdapter().getRealDrawable(context, str);
    }

    @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
    public List<LynxBaseEmoji> loadBaseEmoji(int i, int i2) {
        return getAdapter().loadBaseEmoji(i, i2);
    }

    @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
    public List<LynxBaseEmoji> loadBaseEmojiAndEnsureSize(List<String> list, int i) {
        return getAdapter().loadBaseEmojiAndEnsureSize(list, i);
    }
}
