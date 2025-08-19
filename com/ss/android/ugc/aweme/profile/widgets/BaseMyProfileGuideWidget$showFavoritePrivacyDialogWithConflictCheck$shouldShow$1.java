package com.ss.android.ugc.aweme.profile.widgets;

import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideState;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public /* synthetic */ class BaseMyProfileGuideWidget$showFavoritePrivacyDialogWithConflictCheck$shouldShow$1 extends FunctionReferenceImpl implements Function1<MyProfileGuideState, MyProfileGuideState> {
    public static final BaseMyProfileGuideWidget$showFavoritePrivacyDialogWithConflictCheck$shouldShow$1 INSTANCE = new BaseMyProfileGuideWidget$showFavoritePrivacyDialogWithConflictCheck$shouldShow$1();

    public BaseMyProfileGuideWidget$showFavoritePrivacyDialogWithConflictCheck$shouldShow$1() {
        super(1, FunctoolsKt.class, "identity", "identity(Ljava/lang/Object;)Ljava/lang/Object;", 1);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final MyProfileGuideState invoke2(MyProfileGuideState p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return p0;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ MyProfileGuideState invoke(MyProfileGuideState myProfileGuideState) {
        MyProfileGuideState myProfileGuideState2 = myProfileGuideState;
        invoke2(myProfileGuideState2);
        return myProfileGuideState2;
    }
}
