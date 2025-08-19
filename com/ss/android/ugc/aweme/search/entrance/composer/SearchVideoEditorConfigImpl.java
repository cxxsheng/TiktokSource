package com.ss.android.ugc.aweme.search.entrance.composer;

import com.ss.android.ugc.aweme.services.composer.ISearchVideoEditorConfig;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SearchVideoEditorConfigImpl implements ISearchVideoEditorConfig {
    public static volatile SearchVideoEditorConfigImpl LIZ;

    public static SearchVideoEditorConfigImpl LIZ() {
        if (LIZ == null) {
            synchronized (SearchVideoEditorConfigImpl.class) {
                if (LIZ == null) {
                    LIZ = new SearchVideoEditorConfigImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.ISearchVideoEditorConfig
    public final void supplyVideoCreationConfig(Function2<? super String, ? super Function1<? super InfiniEditorComposerDraftModel, ? extends EditorComposer>, Unit> editConfigRegister, Function2<? super String, ? super Function1<? super PublishComposerDraftModel, ? extends PublishComposer>, Unit> publishConfigRegister, Function2<? super String, ? super Function1<? super BizDataComposerDraftModel, ? extends BizData>, Unit> bizDataRegister, Function2<? super String, ? super Function1<? super FeatureConfigDraftModel, ? extends FeatureConfig>, Unit> featureRegister) {
        Intrinsics.checkNotNullParameter(editConfigRegister, "editConfigRegister");
        Intrinsics.checkNotNullParameter(publishConfigRegister, "publishConfigRegister");
        Intrinsics.checkNotNullParameter(bizDataRegister, "bizDataRegister");
        Intrinsics.checkNotNullParameter(featureRegister, "featureRegister");
        Creation creation = CreationDslKt.creation(new ALambdaS896S0100000_12(this, 749));
        editConfigRegister.invoke("SearchVideoEditorTag", new ALambdaS896S0100000_12(creation, 750));
        publishConfigRegister.invoke("SearchVideoPublishTag", new ALambdaS896S0100000_12(creation, 751));
        bizDataRegister.invoke("SearchVideoBizDataTag", new ALambdaS896S0100000_12(creation, 752));
        featureRegister.invoke("SearchVideoFeatureTag", new ALambdaS896S0100000_12(creation, 753));
    }
}
