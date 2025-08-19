package com.ss.android.ugc.aweme.feed.extend.digg;

import X.InterfaceC1328530kZE;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public /* synthetic */ class DiggExtendEventHelper$sendCustomDiggRequest$1 extends FunctionReferenceImpl implements Function6<InterfaceC1328530kZE, QContext, QModel, Aweme, Boolean, Function1<? super Throwable, ? extends Unit>, Boolean> {
    public static final DiggExtendEventHelper$sendCustomDiggRequest$1 INSTANCE = new DiggExtendEventHelper$sendCustomDiggRequest$1();

    public DiggExtendEventHelper$sendCustomDiggRequest$1() {
        super(6, InterfaceC1328530kZE.class, "sendCustomDiggRequest", "sendCustomDiggRequest(Lcom/ss/android/ugc/aweme/kiwi/presenter/QContext;Lcom/ss/android/ugc/aweme/kiwi/model/QModel;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLkotlin/jvm/functions/Function1;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function6
    public /* bridge */ /* synthetic */ Boolean invoke(InterfaceC1328530kZE interfaceC1328530kZE, QContext qContext, QModel qModel, Aweme aweme, Boolean bool, Function1<? super Throwable, ? extends Unit> function1) {
        return invoke(interfaceC1328530kZE, qContext, qModel, aweme, bool.booleanValue(), (Function1<? super Throwable, Unit>) function1);
    }

    public final Boolean invoke(InterfaceC1328530kZE p0, QContext p1, QModel qModel, Aweme aweme, boolean z, Function1<? super Throwable, Unit> p5) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p5, "p5");
        return Boolean.valueOf(p0.sendCustomDiggRequest(p1, qModel, aweme, z, p5));
    }
}
