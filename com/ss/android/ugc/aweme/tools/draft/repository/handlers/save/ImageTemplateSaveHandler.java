package com.ss.android.ugc.aweme.tools.draft.repository.handlers.save;

import X.C0TW1;
import X.C0TWK;
import X.C426320Ggt;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.imgtemplate.ImageTemplateData;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* loaded from: classes11.dex */
public final class ImageTemplateSaveHandler extends SimpleDraftSaveHandler {
    @Override // com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler
    public final List<C0TW1> LJI(C426320Ggt<VideoPublishEditModel> params) {
        AwemeDraftModel awemeDraftModelLJJIJ;
        List<ImageTemplateData> imageTemplateData;
        Intrinsics.checkNotNullParameter(params, "params");
        AwemeDraft awemeDraft = params.LIZIZ;
        if (awemeDraft != null && (awemeDraftModelLJJIJ = awemeDraft.LJJIJ()) != null && (imageTemplateData = awemeDraftModelLJJIJ.getImageTemplateData()) != null) {
            if (imageTemplateData.isEmpty()) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (final ImageTemplateData imageTemplateData2 : imageTemplateData) {
                MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(imageTemplateData2) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.ImageTemplateSaveHandler$getDraftSaveCommand$1$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((ImageTemplateData) this.receiver).getEditDataPath();
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj) {
                        ((ImageTemplateData) this.receiver).setEditDataPath((String) obj);
                    }
                };
                DraftResourceType draftResourceType = DraftResourceType.IMAGE_TEMPLATE;
                arrayList.add(C0TWK.LIZ(mutablePropertyReference0Impl, draftResourceType));
                arrayList.add(C0TWK.LIZJ(imageTemplateData2.getOriginImgPath(), null, draftResourceType, new ALambdaS902S0100000_18(imageTemplateData2, 425)));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
