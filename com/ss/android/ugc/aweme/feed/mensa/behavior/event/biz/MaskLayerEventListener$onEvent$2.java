package com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz;

import X.C19SC;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public /* synthetic */ class MaskLayerEventListener$onEvent$2 extends FunctionReferenceImpl implements Function3<C19SC, MensaContext, Aweme, Boolean> {
    public static final MaskLayerEventListener$onEvent$2 INSTANCE = new MaskLayerEventListener$onEvent$2();

    public MaskLayerEventListener$onEvent$2() {
        super(3, C19SC.class, "avoidEnterMaskLayerByClickSpan", "avoidEnterMaskLayerByClickSpan(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Boolean invoke(C19SC p0, MensaContext p1, Aweme aweme) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Boolean.valueOf(p0.avoidEnterMaskLayerByClickSpan(p1, aweme));
    }
}
