package com.ss.android.ugc.aweme.feed.mensa.behavior.transform.biz;

import X.C19SC;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final /* synthetic */ class TruncatePreciselyTransform$transform$3 extends FunctionReferenceImpl implements Function6<C19SC, MensaContext, Aweme, Boolean, Float, Integer, String> {
    public static final TruncatePreciselyTransform$transform$3 INSTANCE = new TruncatePreciselyTransform$transform$3();

    public TruncatePreciselyTransform$transform$3() {
        super(6, C19SC.class, "provideEndOmitText", "provideEndOmitText(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZFI)Ljava/lang/String;", 0);
    }

    public final String invoke(C19SC p0, MensaContext p1, Aweme p2, boolean z, float f, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        return p0.provideEndOmitText(p1, p2, z, f, i);
    }

    @Override // kotlin.jvm.functions.Function6
    public /* bridge */ /* synthetic */ String invoke(C19SC c19sc, MensaContext mensaContext, Aweme aweme, Boolean bool, Float f, Integer num) {
        return invoke(c19sc, mensaContext, aweme, bool.booleanValue(), f.floatValue(), num.intValue());
    }
}
