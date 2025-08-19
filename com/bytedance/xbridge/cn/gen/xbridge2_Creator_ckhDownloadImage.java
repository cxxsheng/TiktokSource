package com.bytedance.xbridge.cn.gen;

import X.C18I9;
import android.net.Uri;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class xbridge2_Creator_ckhDownloadImage {
    public static IDLXBridgeMethod create() {
        return new C18I9() { // from class: X.1G32
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                final C18IA params = (C18IA) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContextProviderFactory not found", null, 4, null);
                    return;
                }
                final C706280RgN c706280RgN = (C706280RgN) contextProviderFactory.provideInstance(C706280RgN.class);
                if (c706280RgN == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "BulletViewProvider not found", null, 4, null);
                    return;
                }
                ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithSource(Uri.parse(params.getImageUrl())).build();
                C1388880m8Z.LIZ(c706280RgN, params.getCallID(), 1, 0, "start", 0.0f);
                Fresco.getImagePipeline().getDataSourceSupplier(imageRequestBuild, null, ImageRequest.RequestLevel.FULL_FETCH).get().subscribe(new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0zP3
                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                        C1388880m8Z.LIZ(c706280RgN, params.getCallID(), 3, -1, String.valueOf(dataSource.getFailureCause()), 0.0f);
                    }

                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                        C1388880m8Z.LIZ(c706280RgN, params.getCallID(), 3, 0, "onNewResultImpl", 100.0f);
                    }

                    @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
                    public final void onProgressUpdate(DataSource<CloseableReference<CloseableImage>> dataSource) {
                        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                        super.onProgressUpdate(dataSource);
                        C1388880m8Z.LIZ(c706280RgN, params.getCallID(), 2, 0, "onProgressUpdate", dataSource.getProgress());
                    }
                }, new Executor() { // from class: com.ss.android.ugc.dynamic.bridge.DownloadImageBridge$handle$1$2
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        ThreadExtensionKt.LIZIZ(new ALambdaS881S0100000_50(runnable, 353));
                    }
                });
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(C18IB.class), null, 2, null);
            }
        };
    }
}
