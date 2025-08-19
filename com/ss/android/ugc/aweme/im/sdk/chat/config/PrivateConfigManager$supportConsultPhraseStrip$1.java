package com.ss.android.ugc.aweme.im.sdk.chat.config;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final /* synthetic */ class PrivateConfigManager$supportConsultPhraseStrip$1 extends FunctionReferenceImpl implements Function1<IPrivateConfig, Boolean> {
    public static final PrivateConfigManager$supportConsultPhraseStrip$1 INSTANCE = new PrivateConfigManager$supportConsultPhraseStrip$1();

    public PrivateConfigManager$supportConsultPhraseStrip$1() {
        super(1, IPrivateConfig.class, "supportConsultPhraseStrip", "supportConsultPhraseStrip()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(IPrivateConfig p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.LJII());
    }
}
