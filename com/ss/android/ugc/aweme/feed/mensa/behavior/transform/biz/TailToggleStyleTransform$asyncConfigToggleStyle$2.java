package com.ss.android.ugc.aweme.feed.mensa.behavior.transform.biz;

import X.C19SC;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final /* synthetic */ class TailToggleStyleTransform$asyncConfigToggleStyle$2 extends FunctionReferenceImpl implements Function3<C19SC, MensaContext, Aweme, String> {
    public static final TailToggleStyleTransform$asyncConfigToggleStyle$2 INSTANCE = new TailToggleStyleTransform$asyncConfigToggleStyle$2();

    public TailToggleStyleTransform$asyncConfigToggleStyle$2() {
        super(3, C19SC.class, "provideToggleText", "provideToggleText(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final String invoke(C19SC p0, MensaContext p1, Aweme p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        return p0.provideToggleText(p1, p2);
    }
}
