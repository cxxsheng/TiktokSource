package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal;

import X.C1101110eeQ;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IIMHandlerCenter;
import com.bytedance.im.core.model.IConversationListModel;
import com.bytedance.im.core.model.IConversationModel;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationSubInfo;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCreateConversationBean;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMProxyConversationModelImpl implements IMProxyConversationModel {
    public final IIMHandlerCenter LIZ;
    public final IConversationListModel LIZIZ;
    public final IConversationModel LIZJ;

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationModel
    public final void saveDraft(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZJ.saveDraft(content);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationModel
    public final void updateLocalExt(Map<String, String> localExt) {
        Intrinsics.checkNotNullParameter(localExt, "localExt");
        this.LIZJ.updateLocal(localExt, null);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationModel
    public final void deleteConversation(final IMProxyCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.deleteConversation(this.LIZJ.getConversationId(), new IRequestListener<String>() { // from class: X.14r5
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(String str) {
                if (str != null) {
                    callback.onSuccess(str);
                }
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFailure(new C1867620yaj(error));
            }
        });
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationModel
    public final void markConversationRead(Long l) {
        if (l == null) {
            this.LIZIZ.markConversationRead(this.LIZJ.getConversationId());
        } else {
            this.LIZIZ.markConversationRead(this.LIZJ.getConversationId(), l.longValue());
        }
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationModel
    public final void createSubInfo(IMProxyCreateConversationBean bean, IMProxyCallback<IMProxyConversationSubInfo> callback) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZJ.createSubInfo(C1101110eeQ.LIZ(bean), C1101110eeQ.LIZIZ(callback, AFLambdaS399S0000000_41.get$arr$(23)));
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationModel
    public final void mute(boolean z, IMProxyCallback<IMProxyConversation> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZJ.mute(z, C1101110eeQ.LIZIZ(callback, new ALambdaS925S0100000_41(this, 29)));
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationModel
    public final void stickTop(boolean z, IMProxyCallback<IMProxyConversation> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZJ.stickTop(z, C1101110eeQ.LIZIZ(callback, new ALambdaS925S0100000_41(this, 30)));
    }

    public IMProxyConversationModelImpl(IIMHandlerCenter imHandlerCenter, IConversationListModel convListModel, IConversationModel conversationModel) {
        Intrinsics.checkNotNullParameter(imHandlerCenter, "imHandlerCenter");
        Intrinsics.checkNotNullParameter(convListModel, "convListModel");
        Intrinsics.checkNotNullParameter(conversationModel, "conversationModel");
        this.LIZ = imHandlerCenter;
        this.LIZIZ = convListModel;
        this.LIZJ = conversationModel;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationModel
    public final void getConversationInfoFromHandler(int i, long j, int i2, IMProxyCallback<IMProxyConversation> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.getConversationInfoByConvIdAndShortId(i, this.LIZJ.getConversationId(), j, i2, C1101110eeQ.LIZIZ(callback, new ALambdaS925S0100000_41(this, 28)));
    }
}
