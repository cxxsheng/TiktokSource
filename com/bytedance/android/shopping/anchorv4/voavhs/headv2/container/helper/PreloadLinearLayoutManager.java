package com.bytedance.android.shopping.anchorv4.voavhs.headv2.container.helper;

import X.C0D3Q;
import X.C337140D3l;
import X.C357840Dtj;
import X.InterfaceC330420Cqb;
import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.anchorv3.PdpTaskManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PreloadLinearLayoutManager extends LinearLayoutManager {
    public final int a;
    public boolean b;

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int getExtraLayoutSpace(RecyclerView.State state) {
        int extraLayoutSpace = super.getExtraLayoutSpace(state);
        if (extraLayoutSpace == 0 && this.b) {
            return this.a;
        }
        return extraLayoutSpace;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadLinearLayoutManager(Context context, InterfaceC330420Cqb headAbility) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        this.a = C357840Dtj.LIZ(10);
        if (C337140D3l.LIZLLL()) {
            PdpTaskManager pdpTaskManager = headAbility.getAnchorV4VM().P2;
            C0D3Q c0d3q = new C0D3Q() { // from class: X.0CsZ
                @Override // X.C0D3Q
                public final void LIZLLL() {
                    this.LJ.b = true;
                }

                {
                    super(3);
                }
            };
            TransmitHandler transmitHandler = PdpTaskManager.LJIIJ;
            pdpTaskManager.LJII(c0d3q, false);
            return;
        }
        this.b = true;
    }
}
