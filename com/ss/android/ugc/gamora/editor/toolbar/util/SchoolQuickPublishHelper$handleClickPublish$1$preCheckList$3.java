package com.ss.android.ugc.gamora.editor.toolbar.util;

import X.C2268221DjV;
import X.C739390Ssg;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final /* synthetic */ class SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$3 extends FunctionReferenceImpl implements Function1<Function0<? extends Unit>, Unit> {
    public static final SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$3 INSTANCE = new SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$3();

    public SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$3() {
        super(1, Intrinsics.Kotlin.class, "checkTeenMode", "handleClickPublish$checkTeenMode(Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
        invoke2((Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Function0<Unit> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        if (C2268221DjV.LIZ().getAccountService().isTeenModeOn()) {
            RuntimeBehaviorManager.LIZ("TE");
            CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), C739390Ssg.LIZJ(R.string.__res_0x7f1188ca));
        } else {
            p0.invoke();
        }
    }
}
