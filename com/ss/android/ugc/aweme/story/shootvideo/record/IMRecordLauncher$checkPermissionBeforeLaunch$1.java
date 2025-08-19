package com.ss.android.ugc.aweme.story.shootvideo.record;

import X.C0LAE;
import X.C2268221DjV;
import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final /* synthetic */ class IMRecordLauncher$checkPermissionBeforeLaunch$1 extends FunctionReferenceImpl implements Function1<Context, Unit> {
    public IMRecordLauncher$checkPermissionBeforeLaunch$1(Object obj) {
        super(1, obj, C0LAE.class, "onPermissionDisAllowed", "onPermissionDisAllowed(Landroid/content/Context;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Context context) {
        invoke2(context);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Context p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C2268221DjV.LIZ().LJIILLIIL().showCheckPermissionGuideDialog(p0);
    }
}
