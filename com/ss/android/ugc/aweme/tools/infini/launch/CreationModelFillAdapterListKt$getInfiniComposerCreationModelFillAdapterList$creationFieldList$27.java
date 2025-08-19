package com.ss.android.ugc.aweme.tools.infini.launch;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.aweme.social.SocialData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$27 extends FunctionReferenceImpl implements Function1<SocialData, Unit> {
    public CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$27(Object obj) {
        super(1, obj, CreationData.class, "setSocialData", "setSocialData(Lcom/ss/ugc/aweme/social/SocialData;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SocialData socialData) {
        invoke2(socialData);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SocialData socialData) {
        ((BaseShortVideoContext) this.receiver).setSocialData(socialData);
    }
}
