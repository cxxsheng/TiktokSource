package com.bytedance.android.shopping.api.video;

import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.android.shopping.api.playback.IECSubTitleListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ECVideoModelBuilder {
    public String LIZ;
    public ECPlayerOptions LIZIZ;
    public ArrayList<ECPlayItem> LIZJ;
    public long LJ;
    public List<ExplainReplaySubTitle> LJII;
    public IECSubTitleListener LJIIIIZZ;
    public final long LIZLLL = -1;
    public int LJFF = -1;
    public int LJI = -1;

    public final ECVideoModel build() {
        ArrayList<ECPlayItem> arrayList;
        String str = this.LIZ;
        if (str != null && (arrayList = this.LIZJ) != null) {
            return new ECVideoModel(str, this.LJ, null, arrayList, null, this.LIZIZ, this.LIZLLL, 0.0f, null, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ);
        }
        return null;
    }

    public final ECVideoModelBuilder setPlayerOptions(ECPlayerOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.LIZIZ = options;
        return this;
    }

    public final ECVideoModelBuilder setVid(String newVid) {
        Intrinsics.checkNotNullParameter(newVid, "newVid");
        this.LIZ = newVid;
        return this;
    }

    public final ECVideoModelBuilder setDuration(Long l) {
        long jLongValue;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        this.LJ = jLongValue;
        return this;
    }

    public final ECVideoModelBuilder addPlayItem(ECPlayItem playItem) {
        Intrinsics.checkNotNullParameter(playItem, "playItem");
        if (this.LIZJ == null) {
            this.LIZJ = new ArrayList<>();
        }
        ArrayList<ECPlayItem> arrayList = this.LIZJ;
        if (arrayList != null) {
            arrayList.add(playItem);
        }
        return this;
    }

    public final ECVideoModelBuilder setVideoSize(int i, int i2) {
        this.LJI = i2;
        this.LJFF = i;
        return this;
    }
}
