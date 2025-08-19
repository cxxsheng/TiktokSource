package com.bytedance.android.shopping.api.video;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PlayItemBuilder {
    public String LIZ;
    public String LIZIZ;
    public ArrayList<String> LIZLLL;
    public long LJ;
    public long LJFF;
    public CodecType LIZJ = CodecType.CODEC_TYPE_264;
    public final String LJI = "";

    public final ECPlayItem build() {
        String str;
        ArrayList<String> arrayList;
        String str2 = this.LIZ;
        if (str2 != null && (str = this.LIZIZ) != null && (arrayList = this.LIZLLL) != null) {
            return new ECPlayItem(str2, str, 0, this.LIZJ, arrayList, this.LJ, (int) this.LJFF, this.LJI, 0);
        }
        return null;
    }

    public final PlayItemBuilder setDuration(long j) {
        this.LJFF = j;
        return this;
    }

    public final PlayItemBuilder setSize(long j) {
        this.LJ = j;
        return this;
    }

    public final PlayItemBuilder setCodecType(CodecType codecType) {
        Intrinsics.checkNotNullParameter(codecType, "codecType");
        this.LIZJ = codecType;
        return this;
    }

    public final PlayItemBuilder setKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZIZ = key;
        return this;
    }

    public final PlayItemBuilder setVideoKey(String videoKey) {
        Intrinsics.checkNotNullParameter(videoKey, "videoKey");
        this.LIZ = videoKey;
        return this;
    }

    public final PlayItemBuilder addUrl(String url) {
        ArrayList<String> arrayList;
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.LIZLLL == null) {
            this.LIZLLL = new ArrayList<>();
        }
        if (url.length() > 0 && (arrayList = this.LIZLLL) != null) {
            arrayList.add(url);
        }
        return this;
    }
}
