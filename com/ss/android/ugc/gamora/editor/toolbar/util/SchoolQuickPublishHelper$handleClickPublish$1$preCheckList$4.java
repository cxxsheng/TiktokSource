package com.ss.android.ugc.gamora.editor.toolbar.util;

import X.C2268221DjV;
import android.app.Activity;
import com.ss.android.ugc.aweme.school.SchoolCircleBtnType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final /* synthetic */ class SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$4 extends FunctionReferenceImpl implements Function1<Function0<? extends Unit>, Unit> {
    public final /* synthetic */ Activity $activity;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$4(Activity activity) {
        super(1, Intrinsics.Kotlin.class, "checkVerifySchool", "handleClickPublish$checkVerifySchool(Landroid/app/Activity;Lkotlin/jvm/functions/Function0;)V", 0);
        this.$activity = activity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
        invoke2((Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Function0<Unit> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C2268221DjV.LIZ().LJJZ().LIZIZ(this.$activity, SchoolCircleBtnType.EDIT, new ALambdaS860S0100000_29(p0, (Function0<Unit>) 1251), AFLambdaS327S0000000_29.get$arr$(493));
    }
}
