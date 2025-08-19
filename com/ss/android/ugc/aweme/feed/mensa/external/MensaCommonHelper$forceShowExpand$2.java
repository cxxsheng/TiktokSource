package com.ss.android.ugc.aweme.feed.mensa.external;

import X.C19SC;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public /* synthetic */ class MensaCommonHelper$forceShowExpand$2 extends FunctionReferenceImpl implements Function3<C19SC, MensaParams, Aweme, Boolean> {
    public static final MensaCommonHelper$forceShowExpand$2 INSTANCE = new MensaCommonHelper$forceShowExpand$2();

    public MensaCommonHelper$forceShowExpand$2() {
        super(3, C19SC.class, "forceShowExpand", "forceShowExpand(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaParams;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Boolean invoke(C19SC p0, MensaParams p1, Aweme p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        return Boolean.valueOf(p0.forceShowExpand(p1, p2));
    }
}
