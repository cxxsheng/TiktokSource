package com.bytedance.ies.ugc.aweme.dito.model;

import X.C1910320zhb;
import X.C1916670zrq;
import X.C577410Me0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class LynxDitoStringDataModel extends LynxDitoModel {
    public final Lazy LJIIJJI;

    @Override // com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel, com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel
    public final Object LIZ(JsonObject data) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(data, "data");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (((Boolean) this.LJIIJJI.getValue()).booleanValue()) {
                objCreateFailure = C577410Me0.LIZ.toJson((JsonElement) data);
            } else {
                objCreateFailure = super.LIZ(data);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.mo.lyn102", "decmodd", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decodeModelData error:");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            sb.append(",stack:");
            sb.append(thM1869exceptionOrNullimpl.getStackTrace());
            c1916670zrq.e("Dito", StringBuilderCache.release(sb));
            objCreateFailure = super.LIZ(data);
        }
        this.LJIIIIZZ = System.currentTimeMillis() - jCurrentTimeMillis;
        C1916670zrq.LIZ.d("LynxDitoModel", "===decodeModelData,nodeTag:" + this.LIZIZ.LIZIZ + ",cost:" + this.LJIIIIZZ);
        return objCreateFailure;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxDitoStringDataModel(DitoViewModel viewModel, C1910320zhb treeNode) {
        super(viewModel, treeNode);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(NitaOptAB.OPEN_ALL));
    }
}
