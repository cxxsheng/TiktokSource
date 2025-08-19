package com.bytedance.minigame.preload;

import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS77S0500000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class UnityGamePreloadTask extends PreloadTask {
    public static final Companion Companion = new Companion();
    public final MiniAppMetaInfo inputMetaInfo;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask
    public Chain<Unit> getTask() {
        if (isFinish()) {
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        Chain<N> chainJoin = chainCreate.join(new ALambdaS587S0200000_11(this, longRef, 142));
        chainJoin.runOnAsync();
        Chain chainNullJoin = chainJoin.map(new ALambdaS331S0300000_11(objectRef2, (Ref.ObjectRef<Long>) this, (UnityGamePreloadTask) booleanRef, (Ref.BooleanRef) 142)).nullJoin(new ALambdaS948S0100000_11(this, 305));
        chainNullJoin.trace("start prefetch request data");
        return chainNullJoin.certain(new ALambdaS77S0500000_11(longRef, (Ref.LongRef) this, (UnityGamePreloadTask) objectRef, (Ref.ObjectRef<String>) objectRef2, (Ref.ObjectRef<Long>) booleanRef, (Ref.BooleanRef) 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityGamePreloadTask(Context context, SchemaInfo schemaInfo, ExtraParams extraParams, int i, int i2, TriggerType triggerType, boolean z, String preloadId, PreloadTask.PreloadStateListener stateListener, MiniAppMetaInfo miniAppMetaInfo) {
        super(context, schemaInfo, extraParams, i, i2, triggerType, z, preloadId, stateListener, miniAppMetaInfo);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(stateListener, "stateListener");
        this.inputMetaInfo = miniAppMetaInfo;
    }
}
