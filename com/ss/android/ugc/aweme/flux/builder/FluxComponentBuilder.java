package com.ss.android.ugc.aweme.flux.builder;

import X.C1240920iHv;
import X.C791450UuS;
import X.C791750Uuw;
import X.C791930UvE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.flux.core.data.FluxComponentDataAction;
import com.ss.android.ugc.aweme.flux.core.data.FluxComponentIntent;
import com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import com.ss.android.ugc.aweme.flux.utils.BlockMutableSharedFlow;
import com.ss.android.ugc.aweme.flux.utils.CoroutineTaskChannel;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes13.dex */
public final class FluxComponentBuilder {
    public final C791750Uuw LIZ;
    public boolean LIZIZ;
    public volatile C791450UuS LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final CoroutineTaskChannel LJFF;

    public final FluxDataCoreViewModel LIZ() {
        return (FluxDataCoreViewModel) this.LIZLLL.getValue();
    }

    public final void LIZJ() {
        C1240920iHv.LIZ(LIZLLL("FluxComponentBuilder.init"));
        LJ(Reflection.getOrCreateKotlinClass(FluxComponentDataAction.CreateComponentsData.class));
        LJ(Reflection.getOrCreateKotlinClass(FluxComponentDataAction.BindComponentsData.class));
        LJ(Reflection.getOrCreateKotlinClass(FluxComponentDataAction.DisplayComponentsData.class));
        LJ(Reflection.getOrCreateKotlinClass(FluxComponentDataAction.HideComponentsData.class));
        LJ(Reflection.getOrCreateKotlinClass(FluxComponentDataAction.UnbindComponentsData.class));
        LJ(Reflection.getOrCreateKotlinClass(FluxComponentDataAction.DestroyComponentsData.class));
        if (((Boolean) FluxExp.LJI.getValue()).booleanValue()) {
            LIZ().al1(new FluxComponentIntent.ViewHolderInit(this.LIZ));
            LIZ().al1(new C791930UvE(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{FluxComponentId.AVATAR.getValue(), FluxComponentId.DIGG.getValue(), FluxComponentId.COMMENT.getValue(), FluxComponentId.SHARE.getValue(), FluxComponentId.COLLECT.getValue(), FluxComponentId.MUSIC_COVER.getValue()})));
        } else {
            LIZ().Zk1(new FluxComponentIntent.ViewHolderInit(this.LIZ));
        }
    }

    public final void LJ(KClass<? extends FluxComponentDataAction> actionClass) {
        FluxDataCoreViewModel fluxDataCoreViewModelLIZ = LIZ();
        fluxDataCoreViewModelLIZ.getClass();
        Intrinsics.checkNotNullParameter(actionClass, "actionClass");
        BlockMutableSharedFlow<FluxComponentDataAction> blockMutableSharedFlowEl1 = fluxDataCoreViewModelLIZ.el1(actionClass);
        ((ArrayList) blockMutableSharedFlowEl1.LIZ).add(new FluxComponentBuilder$observeEvent$1(this, actionClass, null));
    }

    public FluxComponentBuilder(C791750Uuw pageParams) {
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        this.LIZ = pageParams;
        this.LIZJ = C791450UuS.LIZIZ;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 483));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 484));
        this.LJFF = new CoroutineTaskChannel();
    }

    public final String LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.LIZ.LIZ.hashCode());
        sb.append("]: ");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x025e  */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.flux.core.data.FluxComponentDataAction r17, kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instructions count: 891
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flux.builder.FluxComponentBuilder.LIZIZ(com.ss.android.ugc.aweme.flux.core.data.FluxComponentDataAction, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
