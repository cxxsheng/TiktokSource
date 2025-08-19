package com.ixigua.create.publish.video.coverpick.cut;

import X.AbstractC972770bJQ;
import X.C1777200wEt;
import X.C1777300wF3;
import X.C1777330wF6;
import X.C1777390wFC;
import X.C1777550wFS;
import X.InterfaceC1777250wEy;
import X.InterfaceC1777340wF7;
import android.content.Context;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.subjects.BehaviorSubject;
import java.util.UUID;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes30.dex */
public final class OperationService implements CoroutineScope {
    public final CoroutineContext a;
    public final C1777330wF6 b;
    public final C1777300wF3 c;
    public final C1777550wFS d;
    public final BehaviorSubject<C1777200wEt> e;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a;
    }

    public static void LIZ(OperationService operationService, C1777390wFC action) {
        Intrinsics.checkNotNullParameter(action, "action");
        BuildersKt__Builders_commonKt.launch$default(operationService, Dispatchers.getMain(), null, new OperationService$execute$1(action, operationService, null, null), 2, null);
    }

    public final void LIZIZ(AbstractC972770bJQ action, InterfaceC1777250wEy interfaceC1777250wEy) {
        Intrinsics.checkNotNullParameter(action, "action");
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new OperationService$executeWithoutRecord$1(action, this, interfaceC1777250wEy, null), 2, null);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wF5] */
    public OperationService(Context context, CoroutineContext routineContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routineContext, "routineContext");
        this.a = routineContext;
        BehaviorSubject<C1777200wEt> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.e = behaviorSubjectCreate;
        C1777300wF3 c1777300wF3 = new C1777300wF3(context, new InterfaceC1777340wF7() { // from class: X.0wF5
            public C1777350wF8 LIZ;

            @Override // X.InterfaceC1777340wF7
            public final C1777350wF8 LIZ() {
                C1777350wF8 c1777350wF8 = this.LIZ;
                Intrinsics.checkNotNull(c1777350wF8);
                return c1777350wF8;
            }

            @Override // X.InterfaceC1777340wF7
            public final void LIZIZ(C1777350wF8 project) {
                Intrinsics.checkNotNullParameter(project, "project");
                this.LIZ = project;
            }

            @Override // X.InterfaceC1777340wF7
            public final C1777350wF8 LIZJ(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return new C1777350wF8(StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null), name, 8388601);
            }
        });
        this.c = c1777300wF3;
        C1777550wFS c1777550wFS = new C1777550wFS(true);
        this.d = c1777550wFS;
        this.b = new C1777330wF6(context, c1777300wF3, c1777550wFS);
    }
}
