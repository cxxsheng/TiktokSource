package com.ss.android.ugc.aweme.property;

import X.C0T4E;
import X.C0T4G;
import X.C0T52;
import X.C0T53;
import X.C0T54;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

@ABKey("post_page_enable_use_new_preview_style")
/* loaded from: classes49.dex */
public final class PublishNewPreviewStyleExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(376));

    public static boolean LIZ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        if (!((Boolean) LIZ.getValue()).booleanValue() || publishData.getBusinessType().LIZIZ) {
            return false;
        }
        if (publishData instanceof EditModelPublishData) {
            ((EditModelPublishData) publishData).getEditModel();
            return false;
        }
        if (publishData instanceof CreationDataPublishData) {
            CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
            C0T4E businessType = publishData.getBusinessType();
            if (businessType instanceof C0T52) {
                publishData.getBusinessType().getClass();
                if (CreationReviewerExtKt.LLJLILLLLZIIL(creationData)) {
                    return false;
                }
                if (!C0T54.LIZIZ(publishData) && !C0T54.LIZJ(publishData)) {
                    return ((Boolean) PublishImageNewPreviewStyleExperiment.LIZ.getValue()).booleanValue();
                }
                return ((Boolean) PublishNoteNewPreviewStyleExperiment.LIZ.getValue()).booleanValue();
            }
            if (businessType instanceof C0T4G) {
                publishData.getBusinessType().getClass();
                return ((Boolean) PublishVideoNewPreviewStyleExperiment.LIZ.getValue()).booleanValue();
            }
            if (businessType instanceof C0T53) {
                publishData.getBusinessType().getClass();
                return ((Boolean) PublishVideoNewPreviewStyleExperiment.LIZ.getValue()).booleanValue();
            }
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException();
    }
}
