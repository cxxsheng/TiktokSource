package com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitCheckInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class GroupTagInterceptor extends AbsInterceptor {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.AbsInterceptor
    public String getExitDimension() {
        return "group_tag";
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

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    @Override // com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitCheckInfo exitInfo(com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto L25
            com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage r0 = r7.getInnerPushMessage()
            if (r0 == 0) goto L15
            com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo r0 = r0.getTemplateInfo()
            if (r0 == 0) goto L15
            java.lang.String r4 = r0.getGroupTag()
            if (r4 != 0) goto L19
        L15:
            java.lang.String r4 = r7.getImcGroup()
        L19:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L27
            java.lang.String r0 = "group tag exit info is empty, skip check"
            com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog.d(r0)
            return r5
        L25:
            r4 = r5
            goto L19
        L27:
            com.ss.android.ugc.aweme.innerpush.ab.InnerPushExitInfoSettings r0 = com.ss.android.ugc.aweme.innerpush.ab.InnerPushExitInfoSettings.INSTANCE
            com.ss.android.ugc.aweme.innerpush.ab.InnerPushExitInfoSettings$ExitConfig r0 = r0.getValue()
            java.util.List r0 = r0.getGroupTagExitInfo()
            if (r0 == 0) goto L5d
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L3c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L57
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitInfo r0 = (com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitInfo) r0
            java.lang.String r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L3c
            r3.add(r1)
            goto L3c
        L57:
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L65
        L5d:
            com.ss.android.ugc.aweme.innerpush.manager.backoff.util.SetIdAndRuleProcessor r1 = com.ss.android.ugc.aweme.innerpush.manager.backoff.util.SetIdAndRuleProcessor.INSTANCE
            com.ss.android.ugc.aweme.innerpush.api.model.InnerPushDimensionEnum r0 = com.ss.android.ugc.aweme.innerpush.api.model.InnerPushDimensionEnum.GROUP
            java.util.List r3 = r1.getBatchExitInfo(r4, r0)
        L65:
            com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitCheckInfo r1 = r6.findAndMergeExitInfo(r3)
            if (r1 == 0) goto L76
            r1.setName(r4)
            java.lang.String r0 = r6.getExitDimension()
            r1.setDimension(r0)
            return r1
        L76:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.GroupTagInterceptor.exitInfo(com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest):com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitCheckInfo");
    }
}
