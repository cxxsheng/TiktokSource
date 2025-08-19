package com.bytedance.ies.ugc.aweme.dito.core.manager;

import X.C1910070zhC;
import X.C1910210zhQ;
import X.C1916670zrq;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.log.error.BODY_UPDATE_ERROR;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS48S0310000_37;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class DitoUpdateData {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DitoUpdateData)) {
            return false;
        }
        DitoUpdateData ditoUpdateData = (DitoUpdateData) obj;
        return Intrinsics.areEqual(this.LIZ, ditoUpdateData.LIZ) && Intrinsics.areEqual(this.LIZIZ, ditoUpdateData.LIZIZ) && this.LIZJ == ditoUpdateData.LIZJ && this.LIZLLL == ditoUpdateData.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoUpdateData(containerType=");
        sb.append(this.LIZ);
        sb.append(", updateType=");
        sb.append(this.LIZIZ);
        sb.append(", startIndex=");
        sb.append(this.LIZJ);
        sb.append(", length=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(C1910210zhQ adapter, DitoViewModel viewModel) {
        boolean z;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update adapter的数据大小 : ");
        sb.append(((ArrayList) adapter.c).size());
        c1916670zrq.i("dito_log", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update: ");
        sb2.append(this);
        c1916670zrq.i("dito_log", StringBuilderCache.release(sb2));
        if (this.LIZJ == -1) {
            c1916670zrq.e("dito_log", "DitoUpdateData Index: error");
            BODY_UPDATE_ERROR body_update_error = BODY_UPDATE_ERROR.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("DitoUpdateData Index: error,adapter size:");
            sb3.append(((ArrayList) adapter.c).size());
            sb3.append(",startIndex==-1");
            DitoExtUtilsKt.LJIIJ(viewModel, body_update_error, Log.getStackTraceString(new Exception(StringBuilderCache.release(sb3))), new LinkedHashMap(), null, null);
            return;
        }
        C1910070zhC c1910070zhC = viewModel.LJIIJ().LJIILLIIL;
        if (c1910070zhC != null && c1910070zhC.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        final ALambdaS48S0310000_37 aLambdaS48S0310000_37 = new ALambdaS48S0310000_37(this, adapter, z, viewModel, 0);
        if (z && (recyclerView = viewModel.a.l) != null && recyclerView.isComputingLayout()) {
            RecyclerView recyclerView2 = viewModel.a.l;
            if (recyclerView2 != null) {
                TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.0JaI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        aLambdaS48S0310000_37.invoke();
                    }
                });
                return;
            }
            return;
        }
        aLambdaS48S0310000_37.invoke();
    }

    public DitoUpdateData(String str, String updateType, int i, int i2) {
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        this.LIZ = str;
        this.LIZIZ = updateType;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
