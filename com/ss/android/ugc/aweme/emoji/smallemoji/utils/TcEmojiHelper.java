package com.ss.android.ugc.aweme.emoji.smallemoji.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class TcEmojiHelper {
    public static final HashMap<String, Integer> LIZ = new HashMap<String, Integer>() { // from class: com.ss.android.ugc.aweme.emoji.smallemoji.utils.TcEmojiHelper.1
        {
            put("[666]", Integer.valueOf(R.drawable.__res_0x7f085d21));
            put("[大笑]", Integer.valueOf(R.drawable.__res_0x7f085d22));
            put("[送心]", Integer.valueOf(R.drawable.__res_0x7f085d27));
            put("[发]", Integer.valueOf(R.drawable.__res_0x7f085d23));
            put("[红包]", Integer.valueOf(R.drawable.__res_0x7f085d25));
            put("[福]", Integer.valueOf(R.drawable.__res_0x7f085d24));
            put("[派对]", Integer.valueOf(R.drawable.__res_0x7f085d26));
        }
    };

    public static Drawable tryGetTc21Emoji(Context context, String str) {
        Integer num;
        if (context != null && (num = LIZ.get(str)) != null) {
            return ContextCompat.getDrawable(context, num.intValue());
        }
        return null;
    }
}
