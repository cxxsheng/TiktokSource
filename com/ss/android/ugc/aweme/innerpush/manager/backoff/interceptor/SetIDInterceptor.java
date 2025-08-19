package com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitCheckInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.util.SetIdAndRuleProcessor;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SetIDInterceptor extends AbsInterceptor {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.AbsInterceptor
    public String getExitDimension() {
        return "set_id";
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
        String imcGroup;
        Long templateId;
        String value;
        InnerPushMessage innerPushMessage;
        InnerPushTemplateInfo templateInfo;
        InnerPushTemplateInfo templateInfo2;
        SetIdAndRuleProcessor setIdAndRuleProcessor = SetIdAndRuleProcessor.INSTANCE;
        String imcType = "";
        if (innerPushRequest == null) {
            imcGroup = "";
        } else {
            InnerPushMessage innerPushMessage2 = innerPushRequest.getInnerPushMessage();
            if (innerPushMessage2 == null || (templateInfo2 = innerPushMessage2.getTemplateInfo()) == null || (imcGroup = templateInfo2.getGroupTag()) == null) {
                imcGroup = innerPushRequest.getImcGroup();
            }
            InnerPushMessage innerPushMessage3 = innerPushRequest.getInnerPushMessage();
            if (innerPushMessage3 == null || (templateInfo = innerPushMessage3.getTemplateInfo()) == null || (imcType = templateInfo.getTypeTag()) == null) {
                imcType = innerPushRequest.getImcType();
            }
        }
        if (innerPushRequest != null && (innerPushMessage = innerPushRequest.getInnerPushMessage()) != null) {
            templateId = innerPushMessage.getTemplateId();
        } else {
            templateId = null;
        }
        List<InnerPushExitInfo> shareExitInfo = setIdAndRuleProcessor.getShareExitInfo(imcGroup, imcType, String.valueOf(templateId));
        if (shareExitInfo != null) {
            InnerPushExitInfo innerPushExitInfo = (InnerPushExitInfo) CollectionsKt___CollectionsKt.firstOrNull((List) shareExitInfo);
            if (innerPushExitInfo != null) {
                value = innerPushExitInfo.getValue();
            } else {
                value = null;
            }
            if (TextUtils.isEmpty(value)) {
                InnerPushLog.d("set id exit info is empty, skip check");
                return null;
            }
            InnerPushExitCheckInfo innerPushExitCheckInfoFindAndMergeExitInfo = findAndMergeExitInfo(shareExitInfo);
            if (innerPushExitCheckInfoFindAndMergeExitInfo != null) {
                innerPushExitCheckInfoFindAndMergeExitInfo.setName(value);
                innerPushExitCheckInfoFindAndMergeExitInfo.setDimension(getExitDimension());
                return innerPushExitCheckInfoFindAndMergeExitInfo;
            }
        }
        return null;
    }
}
