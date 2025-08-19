package com.ss.android.ugc.aweme.comment.model;

import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.emoji.model.Emoji;

/* loaded from: classes18.dex */
public class CommentEmoji {
    public String cloneXDefaultUrl;
    public String content;
    public Drawable drawable;
    public Emoji emoji;
    public String name;
    public String stickerId;

    public final String LIZ() {
        return this.cloneXDefaultUrl;
    }

    public final String LIZIZ() {
        return this.content;
    }

    public final Drawable LIZJ() {
        return this.drawable;
    }

    public final Emoji LIZLLL() {
        return this.emoji;
    }

    public final String LJ() {
        return this.name;
    }

    public final void LJFF(String str) {
        this.content = str;
    }

    public final void LJI(Drawable drawable) {
        this.drawable = drawable;
    }

    public final void LJII(String str) {
        this.name = str;
    }
}
