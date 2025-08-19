package com.ss.android.ugc.aweme.sharer;

import X.AbstractC20673315oG;
import X.C0H7J;
import X.C20673215oF;
import X.C20693015rR;
import X.C20693115rS;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class IntentChannel extends AbstractChannel {
    public abstract String LJIIIIZZ();

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public boolean isInstalled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJIIIIZZ = LJIIIIZZ();
        if (TextUtils.isEmpty(strLJIIIIZZ)) {
            return true;
        }
        Intrinsics.checkNotNull(strLJIIIIZZ);
        return C0H7J.LIZ(context, strLJIIIIZZ);
    }

    public final boolean LJ(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        String strLJIIIIZZ = LJIIIIZZ();
        if (TextUtils.isEmpty(strLJIIIIZZ)) {
            return true;
        }
        Intrinsics.checkNotNull(strLJIIIIZZ);
        return C0H7J.LIZ(context, strLJIIIIZZ);
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LIZIZ(C20673215oF content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.setPackage(LJIIIIZZ());
        intent.putExtra("android.intent.extra.TEXT", content.LIZIZ);
        RouteOutCertDataHelper.INSTANCE.injectRouteOutCertIdToIntent("46080002", intent);
        return LIZJ(context, intent);
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJIIJJI(C20693115rS content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("video/*");
        intent.setPackage(LJIIIIZZ());
        intent.putExtra("android.intent.extra.STREAM", content.LIZIZ);
        intent.putExtra("android.intent.extra.TEXT", content.LIZJ);
        RouteOutCertDataHelper.INSTANCE.injectRouteOutCertIdToIntent("46080002", intent);
        return LIZJ(context, intent);
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJIILIIL(C20693015rR content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/*");
        intent.setPackage(LJIIIIZZ());
        intent.putExtra("android.intent.extra.STREAM", content.LIZIZ);
        intent.putExtra("android.intent.extra.TEXT", content.LIZJ);
        RouteOutCertDataHelper.INSTANCE.injectRouteOutCertIdToIntent("46080002", intent);
        return LIZJ(context, intent);
    }
}
