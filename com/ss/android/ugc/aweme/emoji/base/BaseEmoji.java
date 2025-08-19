package com.ss.android.ugc.aweme.emoji.base;

import X.C1734840v8Z;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.emoji.model.Emoji;

/* loaded from: classes29.dex */
public class BaseEmoji extends C1734840v8Z {
    public int LIZ;
    public String LIZIZ;
    public String LIZJ;
    public Emoji LIZLLL;
    public String LJ;
    public boolean LJII;
    public String LJFF = "";
    public String LJI = "";
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";
    public int LJIIJ = 4;

    public Emoji getDetailEmoji() {
        return this.LIZLLL;
    }

    public String getLocalFilePath() {
        return this.LIZIZ;
    }

    public String getText() {
        return this.LIZJ;
    }

    public final boolean LIZ() {
        if (this.LIZLLL != null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        String str = this.LIZIZ;
        int iHashCode3 = 0;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int i = iHashCode * 31;
        String str2 = this.LIZJ;
        if (str2 == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        int i2 = (i + iHashCode2) * 31;
        Emoji emoji = this.LIZLLL;
        if (emoji != null) {
            iHashCode3 = emoji.hashCode();
        }
        return ((i2 + iHashCode3) * 31) + this.LIZ;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof BaseEmoji)) {
            return false;
        }
        BaseEmoji baseEmoji = (BaseEmoji) obj;
        if (((baseEmoji.LIZ <= 0 && TextUtils.isEmpty(baseEmoji.getLocalFilePath())) || baseEmoji.LIZ != this.LIZ || !TextUtils.equals(baseEmoji.getLocalFilePath(), getLocalFilePath()) || !TextUtils.equals(baseEmoji.getText(), getText())) && (baseEmoji.getDetailEmoji() == null || !baseEmoji.getDetailEmoji().equals(getDetailEmoji()))) {
            return false;
        }
        return true;
    }
}
