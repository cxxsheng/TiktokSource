package com.ss.android.ugc.aweme.storytab;

import com.ss.android.ugc.aweme.familiar.tab.framework.config.SocialTabConfigBuilder;
import com.ss.android.ugc.aweme.storytab.ui.holder.StoryTabHolderTypeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public /* synthetic */ class StoryProfileTab$createFragment$1$1 extends FunctionReferenceImpl implements Function1<SocialTabConfigBuilder.SocialTabHolderFactoryRegister, Unit> {
    public static final StoryProfileTab$createFragment$1$1 INSTANCE = new StoryProfileTab$createFragment$1$1();

    public StoryProfileTab$createFragment$1$1() {
        super(1, StoryTabHolderTypeKt.class, "createStoryTabHolderFactory", "createStoryTabHolderFactory(Lcom/ss/android/ugc/aweme/familiar/tab/framework/config/SocialTabConfigBuilder$SocialTabHolderFactoryRegister;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SocialTabConfigBuilder.SocialTabHolderFactoryRegister socialTabHolderFactoryRegister) {
        invoke2(socialTabHolderFactoryRegister);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SocialTabConfigBuilder.SocialTabHolderFactoryRegister p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        StoryTabHolderTypeKt.LIZ(p0);
    }
}
