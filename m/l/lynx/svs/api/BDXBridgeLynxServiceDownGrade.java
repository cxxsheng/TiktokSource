package m.l.lynx.svs.api;

import com.bytedance.ies.xbridge.api.IPlatformDataProcessor;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NotImplementedError;

/* loaded from: classes26.dex */
public final class BDXBridgeLynxServiceDownGrade implements IBDXBridgeLynxService {
    @Override // m.l.lynx.svs.api.IBDXBridgeLynxService
    public final IPlatformDataProcessor LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }
}
