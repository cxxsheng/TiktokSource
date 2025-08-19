package com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushExitInfoSettings;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitCheckInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class TemplateTagInterceptor extends AbsInterceptor {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.AbsInterceptor
    public String getExitDimension() {
        return "template_tag";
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
        String imcTemplateTag;
        ArrayList arrayList;
        if (innerPushRequest != null) {
            InnerPushMessage innerPushMessage = innerPushRequest.getInnerPushMessage();
            if (innerPushMessage == null || (imcTemplateTag = innerPushMessage.getTemplateTag()) == null) {
                imcTemplateTag = innerPushRequest.getImcTemplateTag();
            }
        } else {
            imcTemplateTag = null;
        }
        if (TextUtils.isEmpty(imcTemplateTag)) {
            InnerPushLog.d("template tag exit info is empty, skip check");
            return null;
        }
        List<InnerPushExitInfo> templateTagExitInfo = InnerPushExitInfoSettings.INSTANCE.getValue().getTemplateTagExitInfo();
        if (templateTagExitInfo != null) {
            arrayList = new ArrayList();
            for (Object obj : templateTagExitInfo) {
                if (Intrinsics.areEqual(((InnerPushExitInfo) obj).getValue(), imcTemplateTag)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        InnerPushExitCheckInfo innerPushExitCheckInfoFindAndMergeExitInfo = findAndMergeExitInfo(arrayList);
        if (innerPushExitCheckInfoFindAndMergeExitInfo == null) {
            return null;
        }
        innerPushExitCheckInfoFindAndMergeExitInfo.setName(imcTemplateTag);
        innerPushExitCheckInfoFindAndMergeExitInfo.setDimension(getExitDimension());
        return innerPushExitCheckInfoFindAndMergeExitInfo;
    }
}
