package com.lynx.tasm.fontface;

import android.graphics.Typeface;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;

/* loaded from: classes21.dex */
public class StyledTypeface {
    public static final String TAG = "StyledTypeface";
    public Typeface mOriginTypeface;
    public Typeface[] mStyledFontFace;

    public StyledTypeface(Typeface typeface) {
        Typeface[] typefaceArr = new Typeface[4];
        this.mStyledFontFace = typefaceArr;
        this.mOriginTypeface = typeface;
        typefaceArr[0] = typeface;
    }

    public boolean checkTypefaceHasCreated(int i) {
        if (this.mStyledFontFace[i] != null) {
            return true;
        }
        return false;
    }

    public Typeface getStyledTypeFace(int i) {
        if (i < 0 || i > 3) {
            i = 0;
        }
        Typeface[] typefaceArr = this.mStyledFontFace;
        if (typefaceArr[i] == null) {
            try {
                typefaceArr[i] = Typeface.create(this.mOriginTypeface, i);
            } catch (ArrayIndexOutOfBoundsException e) {
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create typeface failed, style: ");
                sb.append(i);
                sb.append(", origin typeface: ");
                sb.append(this.mOriginTypeface);
                sb.append(", Typeface.create function is not thread safe lower than Android 9, exception: ");
                sb.append(e);
                LLog.e(str, StringBuilderCache.release(sb));
            }
        }
        return this.mStyledFontFace[i];
    }
}
