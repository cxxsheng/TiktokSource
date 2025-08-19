package com.bytedance.minigame.merge.app.minigame.basic.util.cache;

import com.bytedance.bdp.appbase.chain.Chain;
import com.google.gson.JsonObject;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class AbsGameReportDataCreator {
    public abstract Chain<List<JsonObject>> getReportModel();
}
