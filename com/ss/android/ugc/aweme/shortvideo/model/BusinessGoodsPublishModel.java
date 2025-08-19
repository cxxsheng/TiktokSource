package com.ss.android.ugc.aweme.shortvideo.model;

import java.util.Objects;

/* loaded from: classes38.dex */
public class BusinessGoodsPublishModel {
    public String draftId;
    public String title;
    public String videoPath;

    public final String LIZ() {
        return this.draftId;
    }

    public final String LIZIZ() {
        return this.title;
    }

    public final String LIZJ() {
        return this.videoPath;
    }

    public final int hashCode() {
        String str = this.videoPath;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void LIZLLL(String str) {
        this.videoPath = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return Objects.equals(this.videoPath, ((BusinessGoodsPublishModel) obj).videoPath);
        }
        return false;
    }

    public BusinessGoodsPublishModel(String str, String str2) {
        this.draftId = str;
        this.title = str2;
    }
}
