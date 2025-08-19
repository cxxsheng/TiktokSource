package com.ss.android.ugc.aweme.out;

import com.ss.android.ugc.aweme.external.ui.UIServiceImpl;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.composer.IComposerSchemaService;
import com.ss.android.ugc.aweme.services.external.IUIService;
import com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class ExternalAsyncServiceImpl implements AsyncAVService {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(450));

    @Override // com.ss.android.ugc.aweme.services.AsyncAVService
    public final IComposerSchemaService composerSchemaService() {
        return ComposerSchemaServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.AsyncAVService
    public final IUIService uiService() {
        return (UIServiceImpl) this.LIZ.getValue();
    }
}
