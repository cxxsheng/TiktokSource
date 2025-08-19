package com.ss.android.ugc.aweme.im.picker.rips.service;

import X.AbstractC1123630fEk;
import X.C0MQE;
import X.C1841180xu5;
import X.C572400MQh;
import X.InterfaceC1728110uxi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.contactpicker.utils.CommonExtKt;
import com.ss.android.ugc.aweme.im.picker.rips.list.PickerListUIApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes6.dex */
public final class PickerPageServiceLogic extends RipsServiceLogic implements CoroutineScope {
    public final CoroutineContext c;
    public final C1841180xu5 d;
    public final MutableStateFlow<AbstractC1123630fEk> e;
    public final MutableStateFlow<C572400MQh> f;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    public final PickerListUIApi LJIILLIIL() {
        C572400MQh value = this.f.getValue();
        if (value == null) {
            return null;
        }
        return (PickerListUIApi) getInjectionAware().LJ(PickerListUIApi.class, String.valueOf(value.hashCode()));
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        C0MQE c0mqe = this.d.LIZ;
        int i = c0mqe.LIZIZ;
        if (i >= 0 && i < c0mqe.LIZ.size()) {
            CommonExtKt.LIZIZ(this.e, this, this.d.LIZ.LIZ.get(i));
        } else {
            CommonExtKt.LIZIZ(this.e, this, CollectionsKt___CollectionsKt.firstOrNull((List) this.d.LIZ.LIZ));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerPageServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
        this.d = (C1841180xu5) getInjectionAware().get(C1841180xu5.class, null);
        this.e = StateFlowKt.MutableStateFlow(null);
        this.f = StateFlowKt.MutableStateFlow(null);
    }

    public final void LJIIZILJ(C572400MQh c572400MQh, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        IMModuleTag iMModuleTag = IMModuleTag.PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCurSelectList: ");
        sb.append(c572400MQh);
        sb.append(" from: ");
        sb.append(from);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        CommonExtKt.LIZIZ(this.f, this, c572400MQh);
    }
}
