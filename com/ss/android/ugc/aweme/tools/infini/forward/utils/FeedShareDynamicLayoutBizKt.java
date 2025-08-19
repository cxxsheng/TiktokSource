package com.ss.android.ugc.aweme.tools.infini.forward.utils;

import X.C715310Ruw;
import com.ss.android.ugc.aweme.services.share_story.layout.Align;
import com.ss.android.ugc.aweme.services.share_story.layout.Constraints;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.View;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS147S1200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class FeedShareDynamicLayoutBizKt {
    public static final void LIZ(CreationData creationData) {
        String nleString;
        String animationJson;
        DynamicLayout dynamicLayout;
        Constraints constraints;
        Align top;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
        if (shareToStoryModel != null && (animationJson = shareToStoryModel.getAnimationJson()) != null && (dynamicLayout = SerializerUtilKt.toDynamicLayout(animationJson)) != null) {
            View viewFindViewById = DynamicLayoutExtKt.findViewById(dynamicLayout, "placeholderContainer");
            if (viewFindViewById != null && (constraints = viewFindViewById.getConstraints()) != null && (top = constraints.getTop()) != null) {
                top.setOffset(Float.valueOf(-100.0f));
            }
            ShareToStoryModel shareToStoryModel2 = creationData.getShareToStoryModel();
            if (shareToStoryModel2 != null) {
                shareToStoryModel2.setAnimationJson(SerializerUtilKt.serialize(dynamicLayout));
            }
        }
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (nleString = infiniPackData.getNleString()) != null && !StringsKt__StringsKt.isBlank(nleString)) {
            C715310Ruw.LJ("", new ALambdaS147S1200000_18(nleString, creationData, infiniPackData, 3));
        }
    }
}
