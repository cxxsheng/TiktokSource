package com.ss.android.ugc.aweme.profile.service;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public /* synthetic */ class ProfileDependentComponentServiceDefault$startCameraActivity$1 extends FunctionReferenceImpl implements Function5<Activity, Fragment, Integer, String, String, Unit> {
    public ProfileDependentComponentServiceDefault$startCameraActivity$1(Object obj) {
        super(5, obj, ProfileDependentComponentServiceDefault.class, "startCameraActivityDefault", "startCameraActivityDefault(Landroid/app/Activity;Landroidx/fragment/app/Fragment;ILjava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Unit invoke(Activity activity, Fragment fragment, Integer num, String str, String str2) {
        invoke(activity, fragment, num.intValue(), str, str2);
        return Unit.INSTANCE;
    }

    public final void invoke(Activity p0, Fragment fragment, int i, String p3, String p4) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p3, "p3");
        Intrinsics.checkNotNullParameter(p4, "p4");
        this.receiver.getClass();
    }
}
