package com.ss.android.ugc.aweme.innerpush.api.handler;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class LocalBaseInnerPushHandler implements IIMCInnerPushHandler {
    public abstract String businessType();

    public abstract String imcGroup();

    public abstract String imcType();

    public abstract long templateID();

    public abstract String templateTag();

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.IIMCInnerPushHandler
    public String imcBusinessKey() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(imcGroup());
        sb.append(':');
        sb.append(imcType());
        return StringBuilderCache.release(sb);
    }

    public final String addInnerPushRequest(InnerPushRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
        request.setImcTemplateTag(templateTag());
        request.setImcTemplateID(templateID());
        request.setImcGroup(imcGroup());
        request.setImcType(imcType());
        return iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.addInnerPushRequest(request, this);
    }
}
