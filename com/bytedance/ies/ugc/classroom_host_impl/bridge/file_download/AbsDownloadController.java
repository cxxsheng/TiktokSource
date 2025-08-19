package com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download;

import X.C508901ro;
import X.InterfaceC508501rk;
import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public abstract class AbsDownloadController {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(30));

    public abstract void LIZIZ(Map<String, ? extends Object> map, CompletionBlock<InterfaceC508501rk> completionBlock);

    public abstract void LJ(Map<String, ? extends Object> map, CompletionBlock<InterfaceC508501rk> completionBlock);

    public final Application LIZJ() {
        return (Application) this.LIZ.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.01ro] */
    public static C508901ro LIZ(Pair... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        return new InterfaceC508501rk(MapsKt__MapsKt.mapOf((Pair[]) Arrays.copyOf(pairs, pairs.length))) { // from class: X.01ro
            public Map<String, ? extends Object> LIZ;
            public final /* synthetic */ Map<String, Object> LIZIZ;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
            public final Map<String, Object> convert() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC508501rk
            public final Map<String, Object> getData() {
                return this.LIZ;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
            public final JSONObject toJSON() {
                return new JSONObject(this.LIZIZ);
            }

            @Override // X.InterfaceC508501rk
            public final void setData(Map<String, ? extends Object> map) {
                this.LIZ = map;
            }

            {
                this.LIZIZ = map;
                this.LIZ = map;
            }
        };
    }

    public static DownloadInfo LIZLLL(Map params, CompletionBlock callback) {
        Integer num;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = params.get("downloadId");
        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
            DownloadInfo downloadInfo = DownloadServiceManager.INSTANCE.getDownloadService().getDownloadInfo(num.intValue());
            if (downloadInfo == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("The DownloadInfo of '");
                sb.append(num);
                sb.append("' not found.");
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb), null, 4, null);
                return null;
            }
            return downloadInfo;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "The param 'downloadId' is empty.", null, 4, null);
        return null;
    }
}
