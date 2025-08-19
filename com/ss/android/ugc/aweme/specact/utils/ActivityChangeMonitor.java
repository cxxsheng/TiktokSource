package com.ss.android.ugc.aweme.specact.utils;

import X.C14YG;
import X.C14YL;
import X.InterfaceC1254460idl;
import Y.AConsumerS128S0100000_41;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ActivityChangeMonitor {
    public String LIZ = "";
    public final LinkedList<C14YG> LIZIZ = new LinkedList<>();
    public final C14YL LIZJ;
    public final Disposable LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0idl, X.14YL] */
    public ActivityChangeMonitor() {
        ?? r1 = new InterfaceC1254460idl() { // from class: X.14YL
            @Override // X.InterfaceC1254460idl
            public final void LIZ(String activityClassName) {
                Intrinsics.checkNotNullParameter(activityClassName, "activityClassName");
                this.LIZ.LIZ(activityClassName);
            }
        };
        this.LIZJ = r1;
        RouteMonitor.LJJJJLL().LJJJJIZL(r1);
        this.LIZLLL = AppMonitor.INSTANCE.getActivityResumedOb().subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS925S0100000_41(this, 113), 60));
    }

    public final void LIZ(String str) {
        synchronized (this.LIZ) {
            if (!Intrinsics.areEqual(str, this.LIZ)) {
                this.LIZ = str;
                Iterator<C14YG> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(str);
                }
            }
        }
    }
}
