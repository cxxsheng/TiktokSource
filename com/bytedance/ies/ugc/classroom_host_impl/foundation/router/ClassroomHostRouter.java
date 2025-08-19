package com.bytedance.ies.ugc.classroom_host_impl.foundation.router;

import X.C1HMX;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.classroom.hostapi.foundation.IHostRouter;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.router.ClassroomOpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ClassroomHostRouter implements IHostRouter {
    @Override // com.bytedance.classroom.hostapi.foundation.IHostRouter
    public C1HMX route(Context context, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        return new C1HMX(context, schema) { // from class: X.1HMW
            public final SmartRoute LIZ;

            @Override // X.C1HMX
            public final void open() {
                this.LIZ.open();
            }

            @Override // X.C1HMX
            public final C1HMW LIZ(C1HMZ callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LIZ.withCallback(new ClassroomOpenResultCallback(callback));
                return this;
            }

            @Override // X.C1HMX
            public final C1HMW LIZIZ(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                this.LIZ.withParam(bundle);
                return this;
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(schema, "schema");
                this.LIZ = SmartRouter.buildRoute(context, schema);
            }
        };
    }
}
