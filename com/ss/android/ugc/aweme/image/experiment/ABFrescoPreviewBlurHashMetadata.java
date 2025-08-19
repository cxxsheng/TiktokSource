package com.ss.android.ugc.aweme.image.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fresco_preview_blur_hash_metadata")
/* loaded from: classes.dex */
public final class ABFrescoPreviewBlurHashMetadata {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ABFrescoPreviewBlurHashMetadata$frescoMetadata$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.image.experiment.ABFrescoPreviewBlurHashMetadata$frescoMetadata$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ABFrescoPreviewBlurHashMetadata.LIZ;
            String strLJFF = c385001UvLJ.LJFF("fresco_preview_blur_hash_metadata", "com/ss/android/ugc/aweme/image/experiment/ABFrescoPreviewBlurHashMetadata", "", "default");
            if (strLJFF == null) {
                Lazy lazy2 = ABFrescoPreviewBlurHashMetadata.LIZ;
                return "";
            }
            return strLJFF;
        }
    });
}
