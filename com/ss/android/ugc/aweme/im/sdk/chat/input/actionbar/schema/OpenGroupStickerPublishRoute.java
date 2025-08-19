package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C0KJV;
import X.C1723450uqC;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.external.ui.ConversationStickerConfig;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS2S3000000_9;
import kotlin.jvm.internal.ALambdaS9S3100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class OpenGroupStickerPublishRoute extends BaseActionbarRoute {
    public static final C0KJV Companion = new Object() { // from class: X.0KJV
    };
    public String convId;
    public String enterFrom;
    public String enterMethod;

    public final Callback generateCameraCallback$im_douyin_only_impl_release() {
        return CreationDslKt.callback(AFLambdaS365S0000000_12.get$arr$(390));
    }

    public final EditComposerCompat generateVideoComposer$im_douyin_only_impl_release() {
        return CreationDslKt.editor(AFLambdaS365S0000000_12.get$arr$(392));
    }

    public final CameraComposer generateCameraComposer$im_douyin_only_impl_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CreationDslKt.camera(new ALambdaS2S3000000_9("snap", UGCMonitor.TYPE_PHOTO, UGCMonitor.TYPE_VIDEO, 3));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(final Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.FALSE;
        }
        this.enterFrom = getParam("enter_from");
        this.enterMethod = getParam("enter_method");
        String param = getParam("cid");
        this.convId = param;
        if (param != null && param.length() != 0) {
            C1723450uqC.LIZ().LJIIIIZZ(this.convId, new IRequestListener<Conversation>() { // from class: X.0Ji8
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("OpenGroupStickerPublishRoute getConversationAsync onFailure, error = ");
                    sb.append(iMError);
                    IMLog.i(StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                    asyncServiceAsyncSpi.withDialog(context);
                    asyncServiceAsyncSpi.execute(new ALambdaS235S0300000_12(this, context, conversation, 31));
                }
            });
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public final BizDataCompat generateBizData$im_douyin_only_impl_release(String shootWay, String enterFrom, String enterMethod, ConversationStickerConfig conversationStickerConfig) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(conversationStickerConfig, "conversationStickerConfig");
        return CreationDslKt.bizData(new ALambdaS9S3100000_12(shootWay, enterFrom, enterMethod, conversationStickerConfig, 1));
    }
}
