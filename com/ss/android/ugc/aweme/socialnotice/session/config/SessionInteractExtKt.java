package com.ss.android.ugc.aweme.socialnotice.session.config;

import X.AnonymousClass1592;
import X.C1860750yPe;
import X.C205139158s;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS32S1201000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SessionInteractExtKt {
    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
    public static final C1860750yPe LIZ(AnonymousClass1592 anonymousClass1592) {
        boolean z;
        Intrinsics.checkNotNullParameter(anonymousClass1592, "<this>");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (!C205139158s.LIZIZ.LIZIZ().LJIJJ()) {
            return null;
        }
        if (anonymousClass1592.i == 50) {
            z = true;
        } else {
            z = false;
        }
        return new C1860750yPe(z, false, null, null);
    }

    public static final void LIZIZ(AnonymousClass1592 anonymousClass1592, Context context, int i, String sessionId, Function1<? super Boolean, Unit> function1) {
        String str;
        int i2;
        Intrinsics.checkNotNullParameter(anonymousClass1592, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (anonymousClass1592.i == 50) {
            str = "取消置顶";
            i2 = R.drawable.__res_0x7f080962;
        } else {
            str = "置顶";
            i2 = R.drawable.__res_0x7f080961;
        }
        IMInternalProxy.get().getSessionLongClickPopoverService().LIZIZ(i2, str, false, new ALambdaS32S1201000_12(anonymousClass1592, (AnonymousClass1592) function1, (Function1<? super Boolean, Unit>) i, (int) sessionId, (String) 1));
        if (context instanceof Activity) {
            IMInternalProxy.get().getSessionLongClickPopoverService().LIZLLL((Activity) context);
        }
    }
}
