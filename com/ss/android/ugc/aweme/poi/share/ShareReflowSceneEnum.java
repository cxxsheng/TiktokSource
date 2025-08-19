package com.ss.android.ugc.aweme.poi.share;

import com.bytedance.ugc.glue.monitor.UGCMonitor;

/* loaded from: classes17.dex */
public enum ShareReflowSceneEnum {
    VIDEO(UGCMonitor.TYPE_VIDEO),
    POI("poi"),
    GOODS_DETAIL("goodsdetail");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    ShareReflowSceneEnum(String str) {
        this.value = str;
    }
}
