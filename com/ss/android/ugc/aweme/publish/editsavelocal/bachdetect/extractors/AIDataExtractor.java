package com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.extractors;

import X.C1898770zOy;
import X.C2268221DjV;
import X.C540670L2g;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.ISaveLocalExtractor;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorEffect;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class AIDataExtractor implements ISaveLocalExtractor {
    public static AIDataExtractor LIZIZ() {
        return new AIDataExtractor();
    }

    @Override // com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.ISaveLocalExtractor
    public final Object LIZ(CreationData creationData, Continuation<? super Map<String, ? extends List<String>>> continuation) {
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorEffect effect;
        String effectExtraExtractorImage;
        File fileLIZJ = C1898770zOy.LIZJ(C1898770zOy.LIZ(C2268221DjV.LIZ().LJJIJL().LIZIZ(creationData.getEditContextModel().getCreationId(), DraftResourceType.INFINI_SAVE_LOCAL_BACH_FRAMES), false), "ai");
        fileLIZJ.mkdirs();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (effect = feature.getEffect()) != null && (effectExtraExtractorImage = effect.getEffectExtraExtractorImage()) != null && (!StringsKt__StringsKt.isBlank(effectExtraExtractorImage))) {
            File fileLIZ = C1898770zOy.LIZ(effectExtraExtractorImage, false);
            String name = fileLIZ.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String absolutePath = C1898770zOy.LIZJ(fileLIZJ, name).getAbsolutePath();
            if (fileLIZ.exists()) {
                String absolutePath2 = fileLIZ.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                Intrinsics.checkNotNull(absolutePath);
                if (C540670L2g.LIZ(absolutePath2, absolutePath)) {
                    linkedHashMap.put(fileLIZ.getAbsolutePath(), CollectionsKt__CollectionsJVMKt.listOf(absolutePath));
                }
            }
        }
        return linkedHashMap;
    }
}
