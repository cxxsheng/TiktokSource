package com.ss.android.ugc.aweme.emoji.interfaces;

import X.C1752580vbB;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.dux.utils.ReplaceStrategy;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* loaded from: classes29.dex */
public interface ISmallEmojiAdapter {
    String LIZ(String str);

    Bitmap LIZIZ(Context context, String str);

    void LIZJ(RemoteImageView remoteImageView, BaseEmoji baseEmoji, C1752580vbB c1752580vbB, Function2 function2);

    Drawable LIZLLL(Context context, String str, ReplaceStrategy replaceStrategy);

    String LJ(String str);

    String LJFF(String str);

    void bindBaseEmoji(RemoteImageView remoteImageView, BaseEmoji baseEmoji);

    int getAllEmojiCount();

    String getEmojiResourceMd5();

    Drawable getRealDrawable(Context context, String str);

    Drawable getTabIcon(Context context);

    boolean isValidEmojiText(String str);

    List<BaseEmoji> loadBaseEmoji(int i, int i2);

    List<BaseEmoji> loadBaseEmojiAndEnsureSize(List<String> list, int i);
}
