package com.ss.android.ugc.playerkit.model.meta;

import java.io.Serializable;

/* loaded from: classes36.dex */
public class VideoTagInfo implements Serializable {
    public String itemInfoVideoTagV2Level1;
    public String itemInfoVideoTagV2Level2;

    public String VideoTagV2Level1() {
        return this.itemInfoVideoTagV2Level1;
    }

    public String VideoTagV2Level2() {
        return this.itemInfoVideoTagV2Level2;
    }

    public VideoTagInfo(String str, String str2) {
        this.itemInfoVideoTagV2Level1 = str;
        this.itemInfoVideoTagV2Level2 = str2;
    }
}
