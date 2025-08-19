package com.ss.android.ugc.aweme.innerpush.api.handler;

import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class IMCBaseInnerPushHandler extends AbsBaseInnerPushHandler implements IIMCInnerPushHandler {
    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.IIMCInnerPushHandler
    public String imcBusinessKey() {
        return businessType();
    }

    public final String addInnerPushRequest(InnerPushRequest request) {
        InnerPushTemplateInfo templateInfo;
        long jLongValue;
        Intrinsics.checkNotNullParameter(request, "request");
        IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
        InnerPushMessage innerPushMessage = request.getInnerPushMessage();
        if (innerPushMessage != null && (templateInfo = innerPushMessage.getTemplateInfo()) != null) {
            Long templateId = request.getInnerPushMessage().getTemplateId();
            if (templateId != null) {
                jLongValue = templateId.longValue();
            } else {
                jLongValue = -1;
            }
            request.setImcTemplateID(jLongValue);
            String groupTag = templateInfo.getGroupTag();
            String str = "";
            if (groupTag == null) {
                groupTag = "";
            }
            request.setImcGroup(groupTag);
            String typeTag = templateInfo.getTypeTag();
            if (typeTag != null) {
                str = typeTag;
            }
            request.setImcType(str);
        }
        return iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.addInnerPushRequest(request, this);
    }
}
