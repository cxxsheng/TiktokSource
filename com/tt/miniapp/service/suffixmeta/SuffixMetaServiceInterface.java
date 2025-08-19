package com.tt.miniapp.service.suffixmeta;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class SuffixMetaServiceInterface extends ContextService<BdpAppContext> {

    public interface SuffixMetaListener {
        void onError(String str);

        void onSuccess(SuffixMetaEntity suffixMetaEntity);
    }

    public abstract SuffixMetaEntity get();

    public abstract SuffixMetaEntity get(boolean z);

    public abstract SuffixMetaEntity getOrNull(boolean z);

    public abstract SuffixMetaEntity getOrWait(boolean z);

    public abstract void getRemoteImmediately(SuffixMetaListener suffixMetaListener);

    public abstract JSONObject mockSuffixMeta(JSONObject jSONObject);

    public abstract void removeLocalCache(List<String> list, boolean z);

    public abstract void requestSuffixMeta();

    public abstract void subscribe(SuffixMetaListener suffixMetaListener);

    public abstract void unsubscribe(SuffixMetaListener suffixMetaListener);

    public SuffixMetaServiceInterface(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
