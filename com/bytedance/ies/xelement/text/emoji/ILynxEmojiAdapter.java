package com.bytedance.ies.xelement.text.emoji;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.List;

/* loaded from: classes43.dex */
public interface ILynxEmojiAdapter {
    int getAllEmojiCount();

    String getEmojiResourceMd5();

    Drawable getRealDrawable(Context context, String str);

    Drawable getTabIcon(Context context);

    boolean isValidEmojiText(String str);

    List<LynxBaseEmoji> loadBaseEmoji(int i, int i2);

    List<LynxBaseEmoji> loadBaseEmojiAndEnsureSize(List<String> list, int i);
}
