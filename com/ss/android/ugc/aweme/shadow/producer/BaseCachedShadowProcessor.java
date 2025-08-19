package com.ss.android.ugc.aweme.shadow.producer;

import X.C1303140juH;
import X.C930303da;
import X.InterfaceC1303110juE;
import X.InterfaceC945900ac5;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS325S0300000_52;

/* loaded from: classes49.dex */
public abstract class BaseCachedShadowProcessor implements InterfaceC945900ac5, InterfaceC1303110juE {
    public Drawable LIZ;
    public int LIZIZ = -1;

    public abstract Drawable LIZJ();

    public abstract int LIZLLL();

    public abstract boolean LJ();

    @Override // X.InterfaceC945900ac5
    public final boolean isEnable() {
        if (LJ()) {
            CopyOnWriteArrayList<InterfaceC1303110juE> copyOnWriteArrayList = C1303140juH.LIZ;
            C1303140juH.LIZ.add(this);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1303110juE
    public final void onConfigChange(Configuration configuration) {
        this.LIZIZ = -1;
    }

    @Override // X.InterfaceC945900ac5
    public final void LIZ(View view, C930303da c930303da) {
        if (this.LIZIZ < 0) {
            this.LIZIZ = ScreenUtils.getStatusBarHeight();
        }
        if (this.LIZ == null || this.LIZIZ <= 0) {
            this.LIZ = LIZJ();
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS325S0300000_52(view, this, c930303da, 6));
    }
}
