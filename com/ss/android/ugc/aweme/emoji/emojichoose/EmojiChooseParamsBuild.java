package com.ss.android.ugc.aweme.emoji.emojichoose;

/* loaded from: classes29.dex */
public final class EmojiChooseParamsBuild {
    public final EmojiChooseParams LIZ;

    public final EmojiChooseParams build() {
        return this.LIZ;
    }

    public final EmojiChooseParamsBuild buildSmallEmojis() {
        this.LIZ.isBuildSmallEmojis = true;
        return this;
    }

    public final EmojiChooseParamsBuild setLandscape(boolean z) {
        this.LIZ.isLandscape = z;
        return this;
    }

    public final EmojiChooseParamsBuild setLightDarkMode(boolean z) {
        this.LIZ.lightDarkMode = z;
        return this;
    }

    public EmojiChooseParamsBuild(int i) {
        this.LIZ = new EmojiChooseParams(i);
    }
}
