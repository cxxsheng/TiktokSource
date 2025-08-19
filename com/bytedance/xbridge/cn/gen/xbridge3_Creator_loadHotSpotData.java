package com.bytedance.xbridge.cn.gen;

import X.AbstractC1218870hiM;
import Y.AConsumerS113S0100000_26;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.api.HotSearchApi;
import com.ss.android.ugc.aweme.search.model.HotSearchAwemeListModel;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS104S0400000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class xbridge3_Creator_loadHotSpotData {
    public static IDLXBridgeMethod create() {
        return new AbstractC1218870hiM() { // from class: X.0hiK
            /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.String] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                C0YDS c0ydsLIZ;
                Object obj;
                InterfaceC1218860hiL params = (InterfaceC1218860hiL) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity != null) {
                    String string = null;
                    if ((ownerActivity instanceof FragmentActivity) && (c0ydsLIZ = C0YDH.LIZ(ownerActivity)) != null) {
                        String hotspotWord = params.getHotspotWord();
                        if (hotspotWord == null) {
                            hotspotWord = "";
                        }
                        HotSearchAwemeListModel hotSearchAwemeListModelYk1 = c0ydsLIZ.Yk1(hotspotWord);
                        Map<String, Object> extraParams = params.getExtraParams();
                        int iLIZIZ = C1320290kLw.LIZIZ(params.getSessionid());
                        if (extraParams != null && (obj = extraParams.get("need_sync_cache")) != null) {
                            string = obj.toString();
                        }
                        if (Intrinsics.areEqual(string, ProfileManager.VERSION) && iLIZIZ != -1) {
                            List<Aweme> listLLLILZJ = C1IUN.LIZJ.LLLILZJ(iLIZIZ);
                            hotSearchAwemeListModelYk1.setData(params.getKey(), listLLLILZJ);
                            hotSearchAwemeListModelYk1.setSearchInitCacheList(String.valueOf(iLIZIZ), listLLLILZJ);
                            return;
                        }
                        HashMap map = new HashMap();
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = "";
                        Map<String, Object> params2 = params.getParams();
                        if (params2 != null) {
                            for (Map.Entry<String, Object> entry : params2.entrySet()) {
                                map.put(entry.getKey(), entry.getValue().toString());
                                if (Intrinsics.areEqual("sentence_id", entry.getKey())) {
                                    objectRef.element = entry.getValue().toString();
                                }
                            }
                        }
                        HotSearchApi.LIZ.getClass();
                        C1320410kM8.LIZIZ.getHotSearchStringApi(params.getPath(), map).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS113S0100000_26(new ALambdaS104S0400000_26(hotSearchAwemeListModelYk1, (HotSearchAwemeListModel) params, (InterfaceC1218860hiL) map, (HashMap<String, String>) callback, (CompletionBlock<InterfaceC1218880hiN>) 2), 27), new AConsumerS113S0100000_26(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.hotspot.hotsearch.jsb.LoadHotSpotDataMethod$loadHotSpotData$api$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                Throwable th2 = th;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("in getHotSearchStringApi sentenceId = ");
                                sb.append(objectRef.element);
                                sb.append(", error = ");
                                sb.append(th2.getMessage());
                                ALog.e("LoadHotSpotDataMethod", StringBuilderCache.release(sb));
                                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, String.valueOf(th2.getMessage()), null, 4, null);
                                return Unit.INSTANCE;
                            }
                        }, 27));
                    }
                }
            }
        };
    }
}
