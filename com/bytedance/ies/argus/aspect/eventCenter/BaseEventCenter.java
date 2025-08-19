package com.bytedance.ies.argus.aspect.eventCenter;

import X.C1523330pdQ;
import X.C1524030peY;
import X.InterfaceC1523980peT;
import X.InterfaceC1524380pf7;
import com.bytedance.ies.argus.api.params.BaseAspectParams;
import com.bytedance.ies.argus.base.ArgusMonitor;
import com.bytedance.ies.argus.base.ArgusReportPlatform;
import com.bytedance.ies.argus.bean.ArgusContainerAspect;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.argus.strategy.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* loaded from: classes26.dex */
public final class BaseEventCenter {
    public final InterfaceC1523980peT LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final ConcurrentHashMap<InterfaceC1524380pf7, Deferred<?>> LIZLLL;
    public final ConcurrentHashMap<InterfaceC1524380pf7, Boolean> LJ;

    public final class VerifyHandler<PARAMS extends BaseAspectParams<REWRITE_PAYLOAD>, REWRITE_PAYLOAD extends a> {
        public final InterfaceC1524380pf7 LIZ;
        public final AspectContext<PARAMS, REWRITE_PAYLOAD> LIZIZ;
        public final List<Deferred<?>> LIZJ;
        public boolean LIZLLL;
        public final /* synthetic */ BaseEventCenter LJ;

        public final C1524030peY<REWRITE_PAYLOAD> LIZIZ() {
            return this.LIZIZ.LIZIZ();
        }

        public final void LIZJ(ArgusReportPlatform type) {
            Intrinsics.checkNotNullParameter(type, "type");
            C1523330pdQ c1523330pdQ = this.LIZIZ.LJIIJ;
            c1523330pdQ.getClass();
            c1523330pdQ.LIZLLL = type;
        }

        public final void LIZ(Deferred<?> deferred) {
            if (deferred != null) {
                ((ArrayList) this.LIZJ).add(deferred);
            }
            if (!(!((ArrayList) this.LIZJ).isEmpty())) {
                Lazy lazy = ArgusMonitor.LIZ;
                ArgusMonitor.LIZIZ(this.LIZIZ);
            } else {
                BuildersKt__Builders_commonKt.launch$default(this.LJ.LIZ(), null, null, new BaseEventCenter$VerifyHandler$executeReportTask$2(this, null), 3, null);
            }
        }

        public VerifyHandler(BaseEventCenter baseEventCenter, InterfaceC1524380pf7 aspect, PARAMS params) {
            Intrinsics.checkNotNullParameter(aspect, "aspect");
            Intrinsics.checkNotNullParameter(params, "params");
            this.LJ = baseEventCenter;
            this.LIZ = aspect;
            baseEventCenter.getClass();
            AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext = new AspectContext<>(aspect, params);
            aspectContext.LIZJ = baseEventCenter.LIZ.getContainerContext();
            this.LIZIZ = aspectContext;
            new LinkedHashMap();
            this.LIZJ = new ArrayList();
        }
    }

    public final CoroutineScope LIZ() {
        return (CoroutineScope) this.LIZJ.getValue();
    }

    public final boolean LIZIZ(ArgusContainerAspect aspect) {
        Intrinsics.checkNotNullParameter(aspect, "aspect");
        if (!Intrinsics.areEqual(this.LJ.get(aspect), Boolean.TRUE) && this.LIZLLL.get(aspect) == null) {
            return false;
        }
        return true;
    }

    public BaseEventCenter(InterfaceC1523980peT depend) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        this.LIZ = depend;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(88));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(89));
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new ConcurrentHashMap<>();
    }
}
