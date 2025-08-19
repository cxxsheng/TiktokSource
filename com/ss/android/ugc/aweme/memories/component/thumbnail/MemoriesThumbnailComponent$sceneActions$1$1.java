package com.ss.android.ugc.aweme.memories.component.thumbnail;

import X.InterfaceC1374940lm5;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class MemoriesThumbnailComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<PlaceholderAweme.StatusType, Unit> {
    public MemoriesThumbnailComponent$sceneActions$1$1(Object obj) {
        super(1, obj, InterfaceC1374940lm5.class, "addOrUpdatePlaceHolder", "addOrUpdatePlaceHolder(Lcom/ss/android/ugc/aweme/services/social/memories/sharememories/model/PlaceholderAweme$StatusType;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PlaceholderAweme.StatusType statusType) {
        invoke2(statusType);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(PlaceholderAweme.StatusType p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InterfaceC1374940lm5) this.receiver).vd1(p0);
    }
}
