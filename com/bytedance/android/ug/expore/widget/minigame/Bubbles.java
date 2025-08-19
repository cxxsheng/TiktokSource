package com.bytedance.android.ug.expore.widget.minigame;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class Bubbles implements Serializable {

    @SerializedName("game")
    public final GamePromotion game;

    @SerializedName("md5_key")
    public final String md5Key;

    @SerializedName("short_notice")
    public final String shortNotice;

    public final Bubbles copy(GamePromotion gamePromotion, String shortNotice, String md5Key) {
        Intrinsics.checkNotNullParameter(shortNotice, "shortNotice");
        Intrinsics.checkNotNullParameter(md5Key, "md5Key");
        return new Bubbles(gamePromotion, shortNotice, md5Key);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bubbles)) {
            return false;
        }
        Bubbles bubbles = (Bubbles) obj;
        return Intrinsics.areEqual(this.game, bubbles.game) && Intrinsics.areEqual(this.shortNotice, bubbles.shortNotice) && Intrinsics.areEqual(this.md5Key, bubbles.md5Key);
    }

    public int hashCode() {
        GamePromotion gamePromotion = this.game;
        return ((((gamePromotion == null ? 0 : gamePromotion.hashCode()) * 31) + this.shortNotice.hashCode()) * 31) + this.md5Key.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bubbles(game=");
        sb.append(this.game);
        sb.append(", shortNotice=");
        sb.append(this.shortNotice);
        sb.append(", md5Key=");
        sb.append(this.md5Key);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GamePromotion getGame() {
        return this.game;
    }

    public final String getMd5Key() {
        return this.md5Key;
    }

    public final String getShortNotice() {
        return this.shortNotice;
    }

    public Bubbles() {
        this(null, "", "");
    }

    public Bubbles(GamePromotion gamePromotion, String shortNotice, String md5Key) {
        Intrinsics.checkNotNullParameter(shortNotice, "shortNotice");
        Intrinsics.checkNotNullParameter(md5Key, "md5Key");
        this.game = gamePromotion;
        this.shortNotice = shortNotice;
        this.md5Key = md5Key;
    }
}
