package com.bytedance.nita.api;

import X.C1F6X;
import android.app.Activity;
import android.view.View;
import com.bytedance.nita.Nita;

/* loaded from: classes42.dex */
public abstract class AbsGlobalNitaView extends AbsNitaView {
    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final TtlType ttlType() {
        return TtlType.INFINITE;
    }

    public View getGlobalReuseView(int i) {
        String strViewTag = viewTag();
        Nita.INSTANCE.getClass();
        return (View) C1F6X.LIZ(Nita.LJI(), false, false, strViewTag, i);
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public View getView(int i, Activity activity, boolean z) {
        throw new RuntimeException(" get global used view , please invoke getGlobalReuseView or getReuseViewWithActvity ");
    }

    public View getReuseViewWithActvity(int i, Activity activity, boolean z) {
        return (View) C1F6X.LIZ(activity, true, z, viewTag(), i);
    }

    public static /* synthetic */ View getReuseViewWithActvity$default(AbsGlobalNitaView absGlobalNitaView, int i, Activity activity, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                z = true;
            }
            return absGlobalNitaView.getReuseViewWithActvity(i, activity, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getReuseViewWithActvity");
    }
}
