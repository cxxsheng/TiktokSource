package com.ss.android.ugc.aweme.im.group.impl.business.setting.route;

import X.C1838840xqJ;
import X.C607002If;
import X.InterfaceC1749770vWe;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupMemberRemoveRouteAction implements IRouteAction {
    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String url, Bundle extra) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(extra, "extra");
        try {
            objCreateFailure = Uri.parse(url);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.rou.gro78", "op", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri = (Uri) objCreateFailure;
        String strLIZ = C607002If.LIZ(uri, "conversation_id");
        String strLIZ2 = C607002If.LIZ(uri, "enter_from");
        InterfaceC1749770vWe interfaceC1749770vWeLJFF = C1838840xqJ.LIZIZ.LJFF();
        if (!(context instanceof FragmentActivity)) {
            context = null;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        if (fragmentActivity == null) {
            return Unit.INSTANCE;
        }
        if (strLIZ == null) {
            strLIZ = "";
        }
        interfaceC1749770vWeLJFF.LJIIL(fragmentActivity, strLIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", strLIZ2)));
        return Unit.INSTANCE;
    }
}
