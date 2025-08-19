package com.ss.android.ugc.aweme.profile.widgets;

import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileState;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public /* synthetic */ class BaseMyProfileGuideWidget$getProfileState$1 extends FunctionReferenceImpl implements Function1<ProfileState, ProfileState> {
    public static final BaseMyProfileGuideWidget$getProfileState$1 INSTANCE = new BaseMyProfileGuideWidget$getProfileState$1();

    public BaseMyProfileGuideWidget$getProfileState$1() {
        super(1, FunctoolsKt.class, "identity", "identity(Ljava/lang/Object;)Ljava/lang/Object;", 1);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final ProfileState invoke2(ProfileState p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return p0;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ ProfileState invoke(ProfileState profileState) {
        ProfileState profileState2 = profileState;
        invoke2(profileState2);
        return profileState2;
    }
}
