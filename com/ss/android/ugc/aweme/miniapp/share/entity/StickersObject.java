package com.ss.android.ugc.aweme.miniapp.share.entity;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public class StickersObject {
    public ArrayList<HashtagSticker> LIZ;
    public ArrayList<MentionSticker> LIZIZ;
    public ArrayList<CustomSticker> LIZJ;
    public ArrayList<TextSticker> LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickersObject{hashtagStickers=");
        sb.append(this.LIZ);
        sb.append(", mentionStickers=");
        sb.append(this.LIZIZ);
        sb.append(", customStickers=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(Sticker sticker) {
        if (sticker == null) {
            return;
        }
        if (sticker instanceof HashtagSticker) {
            if (this.LIZ == null) {
                this.LIZ = new ArrayList<>();
            }
            this.LIZ.add(sticker);
            return;
        }
        if (sticker instanceof MentionSticker) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new ArrayList<>();
            }
            this.LIZIZ.add(sticker);
        } else if (sticker instanceof CustomSticker) {
            if (this.LIZJ == null) {
                this.LIZJ = new ArrayList<>();
            }
            this.LIZJ.add(sticker);
        } else if (sticker instanceof TextSticker) {
            if (this.LIZLLL == null) {
                this.LIZLLL = new ArrayList<>();
            }
            this.LIZLLL.add(sticker);
        }
    }
}
