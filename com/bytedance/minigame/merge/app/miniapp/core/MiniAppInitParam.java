package com.bytedance.minigame.merge.app.miniapp.core;

import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;

/* loaded from: classes4.dex */
public class MiniAppInitParam {
    public PreloadEntryType entryType;
    public int index;
    public SchemaInfo mSchemaInfo;
    public BdpStartUpParam mStartUpParam;
    public String preloadId;
    public int processId;
    public long startTs;

    public SchemaInfo getSchemaInfo() {
        return this.mSchemaInfo;
    }

    public BdpStartUpParam getStartUpParam() {
        return this.mStartUpParam;
    }

    public MiniAppInitParam(PreloadEntryType preloadEntryType, String str, long j, int i, int i2) {
        this.entryType = preloadEntryType;
        this.preloadId = str;
        this.startTs = j;
        this.processId = i;
        this.index = i2;
    }
}
