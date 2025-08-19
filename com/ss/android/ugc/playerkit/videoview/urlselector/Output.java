package com.ss.android.ugc.playerkit.videoview.urlselector;

import X.C20042013Nf;
import X.C20042513Nk;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes36.dex */
public class Output {
    public final VideoUrlHook LIZ;
    public final String LIZIZ;
    public final Input LIZJ;
    public C20042513Nk LIZLLL;
    public boolean LJ;

    public final C20042013Nf LIZ() {
        Input input = this.LIZJ;
        if (input != null) {
            return input.LJ;
        }
        return new C20042013Nf();
    }

    public final String toString() {
        String name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Output{url='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", urlHook=");
        VideoUrlHook videoUrlHook = this.LIZ;
        if (videoUrlHook == null) {
            name = "null";
        } else {
            name = videoUrlHook.getName();
        }
        sb.append(name);
        sb.append(", videoProcessedUrl=");
        sb.append(this.LIZLLL);
        sb.append(", forceSoftwareDecode=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public Output(String str, VideoUrlHook videoUrlHook, Input input) {
        String name;
        this.LIZIZ = str;
        this.LIZ = videoUrlHook;
        this.LIZJ = input;
        C20042013Nf c20042013NfLIZ = LIZ();
        if (videoUrlHook != null) {
            name = videoUrlHook.getName();
        } else {
            name = "unknown";
        }
        c20042013NfLIZ.LIZ("video_url_hooker", name);
    }
}
