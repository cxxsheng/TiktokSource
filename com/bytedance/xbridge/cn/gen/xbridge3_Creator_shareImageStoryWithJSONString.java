package com.bytedance.xbridge.cn.gen;

import X.AbstractC518820KGf;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_shareImageStoryWithJSONString {
    public static IDLXBridgeMethod create() {
        return new AbstractC518820KGf() { // from class: X.0KP8
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                InterfaceC518840KGh params = (InterfaceC518840KGh) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = ActivityStack.getTopActivity();
                }
                Intrinsics.checkNotNull(ownerActivity);
                PhotosShareSingleImageComposerKt.LJIIIZ(ownerActivity, params.getJsonString(), new AtomicBoolean(false), new VideoShareToDailyListener() { // from class: X.0L9A
                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onStart() {
                        ALog.i("ShareImageToStoryMethod", "onStart");
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final boolean onAllReady() {
                        ALog.i("ShareImageToStoryMethod", "onAllReady");
                        callback.onRawSuccess(null);
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onAnyFail() {
                        ALog.i("ShareImageToStoryMethod", "onAnyFail");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "startSharePhotos failed", null, 4, null);
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onBeforeCompose(Object obj) {
                        VideoShareToDailyListener.DefaultImpls.onBeforeCompose(this, obj);
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onProgress(int i) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onProgress=");
                        sb.append(i);
                        ALog.i("ShareImageToStoryMethod", StringBuilderCache.release(sb));
                    }
                }, params.getEnterFrom(), "click", false, null);
            }
        };
    }
}
