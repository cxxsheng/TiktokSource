package com.ss.android.ugc.aweme.miniapp.share.entity;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public class TitleObject {
    public String LIZ;
    public ArrayList<HashtagTitleMarker> LIZIZ;
    public ArrayList<MentionTitleMarker> LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleObject{title='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", hashtagTitleMarkers=");
        sb.append(this.LIZIZ);
        sb.append(", mentionTitleMarkers=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(PublishTitleMarker publishTitleMarker) {
        if (publishTitleMarker instanceof HashtagTitleMarker) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new ArrayList<>();
            }
            this.LIZIZ.add(publishTitleMarker);
        } else if (publishTitleMarker instanceof MentionTitleMarker) {
            if (this.LIZJ == null) {
                this.LIZJ = new ArrayList<>();
            }
            this.LIZJ.add(publishTitleMarker);
        }
    }
}
