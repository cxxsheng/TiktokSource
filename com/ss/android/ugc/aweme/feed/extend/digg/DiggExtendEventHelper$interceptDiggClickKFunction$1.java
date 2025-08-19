package com.ss.android.ugc.aweme.feed.extend.digg;

import X.InterfaceC1328530kZE;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public /* synthetic */ class DiggExtendEventHelper$interceptDiggClickKFunction$1 extends FunctionReferenceImpl implements Function6<InterfaceC1328530kZE, QContext, QModel, Aweme, Boolean, String, Boolean> {
    public static final DiggExtendEventHelper$interceptDiggClickKFunction$1 INSTANCE = new DiggExtendEventHelper$interceptDiggClickKFunction$1();

    public DiggExtendEventHelper$interceptDiggClickKFunction$1() {
        super(6, InterfaceC1328530kZE.class, "interceptDiggClick", "interceptDiggClick(Lcom/ss/android/ugc/aweme/kiwi/presenter/QContext;Lcom/ss/android/ugc/aweme/kiwi/model/QModel;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/String;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function6
    public /* bridge */ /* synthetic */ Boolean invoke(InterfaceC1328530kZE interfaceC1328530kZE, QContext qContext, QModel qModel, Aweme aweme, Boolean bool, String str) {
        return invoke(interfaceC1328530kZE, qContext, qModel, aweme, bool.booleanValue(), str);
    }

    public final Boolean invoke(InterfaceC1328530kZE p0, QContext p1, QModel p2, Aweme p3, boolean z, String p5) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Intrinsics.checkNotNullParameter(p3, "p3");
        Intrinsics.checkNotNullParameter(p5, "p5");
        return Boolean.valueOf(p0.interceptDiggClick(p1, p2, p3, z, p5));
    }
}
