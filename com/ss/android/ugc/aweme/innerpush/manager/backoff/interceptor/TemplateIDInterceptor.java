package com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushDimensionEnum;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitCheckInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.util.SetIdAndRuleProcessor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class TemplateIDInterceptor extends AbsInterceptor {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.AbsInterceptor
    public String getExitDimension() {
        return "template_id";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.AbsInterceptor
    public String getNotClickQueueKey(InnerPushExitCheckInfo exitCheckInfo) {
        Intrinsics.checkNotNullParameter(exitCheckInfo, "exitCheckInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getExitDimension());
        sb.append('_');
        sb.append(exitCheckInfo.getName());
        sb.append("_click");
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.AbsInterceptor
    public String getSlideQueueKey(InnerPushExitCheckInfo exitCheckInfo) {
        Intrinsics.checkNotNullParameter(exitCheckInfo, "exitCheckInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getExitDimension());
        sb.append('_');
        sb.append(exitCheckInfo.getName());
        sb.append("_slide");
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.IInterceptor
    public InnerPushExitCheckInfo exitInfo(InnerPushRequest innerPushRequest) {
        InnerPushMessage innerPushMessage;
        InnerPushTemplateInfo templateInfo;
        Long templateId;
        InnerPushMessage innerPushMessage2;
        List<InnerPushExitInfo> batchExitInfo;
        if (innerPushRequest != null && (innerPushMessage = innerPushRequest.getInnerPushMessage()) != null && (templateInfo = innerPushMessage.getTemplateInfo()) != null) {
            InnerPushMessage innerPushMessage3 = innerPushRequest.getInnerPushMessage();
            if (innerPushMessage3 != null) {
                templateId = innerPushMessage3.getTemplateId();
            } else {
                templateId = null;
            }
            String strValueOf = String.valueOf(templateId);
            List<InnerPushExitInfo> exitInfo = templateInfo.getExitInfo();
            if (exitInfo != null && !exitInfo.isEmpty() && (innerPushMessage2 = innerPushRequest.getInnerPushMessage()) != null && innerPushMessage2.getTemplateId() != null) {
                List<InnerPushExitInfo> exitInfo2 = templateInfo.getExitInfo();
                if (exitInfo2 != null && !exitInfo2.isEmpty()) {
                    batchExitInfo = templateInfo.getExitInfo();
                } else {
                    batchExitInfo = SetIdAndRuleProcessor.INSTANCE.getBatchExitInfo(strValueOf, InnerPushDimensionEnum.TEMPLATE_ID);
                }
                InnerPushExitCheckInfo innerPushExitCheckInfoFindAndMergeExitInfo = findAndMergeExitInfo(batchExitInfo);
                if (innerPushExitCheckInfoFindAndMergeExitInfo != null) {
                    innerPushExitCheckInfoFindAndMergeExitInfo.setDimension(getExitDimension());
                    innerPushExitCheckInfoFindAndMergeExitInfo.setName(strValueOf);
                }
                return innerPushExitCheckInfoFindAndMergeExitInfo;
            }
        }
        return null;
    }
}
