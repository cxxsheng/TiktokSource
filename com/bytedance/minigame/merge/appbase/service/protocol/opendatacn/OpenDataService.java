package com.bytedance.minigame.merge.appbase.service.protocol.opendatacn;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.minigame.merge.appbase.service.protocol.opendatacn.entity.UserRelation;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class OpenDataService extends ContextService<BdpAppContext> {
    public abstract Chain<DataFetchResult<JSONObject>> getUserCloudStorage(JSONArray jSONArray);

    public abstract Chain<DataFetchResult<JSONObject>> getUserCloudStorageByRelation(JSONArray jSONArray, UserRelation userRelation);

    public abstract Chain<BaseOperateResult> removeUserCloudStorage(JSONArray jSONArray);

    public abstract Chain<BaseOperateResult> setUserCloudStorage(JSONArray jSONArray);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenDataService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
