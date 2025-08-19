package com.ss.android.ugc.aweme.teen.profile.util;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes33.dex */
public /* synthetic */ class TeenBDUploaderManager$uploadImage$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    public static final TeenBDUploaderManager$uploadImage$2 INSTANCE = new TeenBDUploaderManager$uploadImage$2();

    public TeenBDUploaderManager$uploadImage$2() {
        super(1, CrashlyticsWrapper.class, "logException", "logException(Ljava/lang/Throwable;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th) {
        CrashlyticsWrapper.logException(th);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke2(th);
        return Unit.INSTANCE;
    }
}
