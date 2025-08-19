package com.ss.android.ugc.aweme.tools.infini.quicksave;

import X.C0KP4;
import X.C526580KeD;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.port.internal.Task;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class InfiniSaveLocalTaskCallback extends C526580KeD {
    public final AwemeDraft LIZ;
    public final boolean LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;

    @Override // X.InterfaceC526530Ke8
    public final void LIZIZ(Task<CreationData, String> task, C0KP4<String> result) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(result, "result");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new InfiniSaveLocalTaskCallback$onFinished$1(result, this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InfiniSaveLocalTaskCallback(AwemeDraft tempDraft, boolean z, Function1<? super Boolean, Unit> clearSaveLocalLoading) {
        Intrinsics.checkNotNullParameter(tempDraft, "tempDraft");
        Intrinsics.checkNotNullParameter(clearSaveLocalLoading, "clearSaveLocalLoading");
        this.LIZ = tempDraft;
        this.LIZIZ = z;
        this.LIZJ = clearSaveLocalLoading;
    }
}
