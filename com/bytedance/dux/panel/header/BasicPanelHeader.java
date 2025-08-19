package com.bytedance.dux.panel.header;

import X.C829210WYa;
import X.C840630Wra;
import android.content.Context;
import android.view.View;
import androidx.appcompat.view.ContextThemeWrapper;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class BasicPanelHeader {
    public final Context LIZ;
    public boolean LIZIZ;
    public final int LIZJ;
    public boolean LIZLLL;
    public C829210WYa LJ;
    public C840630Wra LJFF;
    public boolean LJI;

    public String LIZJ() {
        return null;
    }

    public abstract View LIZLLL();

    public final C840630Wra LIZIZ() {
        C840630Wra c840630Wra = this.LJFF;
        if (c840630Wra == null) {
            return LIZ(this, this.LIZ);
        }
        return c840630Wra;
    }

    public View LJ() {
        C829210WYa c829210WYa = this.LJ;
        if (c829210WYa == null) {
            C829210WYa c829210WYa2 = new C829210WYa(LIZIZ(), null);
            this.LJ = c829210WYa2;
            return c829210WYa2;
        }
        return c829210WYa;
    }

    public final void setForceSupportSwipeToClose(boolean z) {
        this.LJI = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0Wra] */
    public static C840630Wra LIZ(BasicPanelHeader basicPanelHeader, final Context baseContext) {
        C840630Wra c840630Wra;
        boolean z = basicPanelHeader.LIZIZ;
        basicPanelHeader.getClass();
        Intrinsics.checkNotNullParameter(baseContext, "baseContext");
        if (basicPanelHeader.LIZJ != 0) {
            final int i = basicPanelHeader.LIZJ;
            return new ContextThemeWrapper(baseContext, i) { // from class: X.0Wra
            };
        }
        if (z) {
            final int i2 = R.style.__res_0x7f12033c;
            c840630Wra = new ContextThemeWrapper(baseContext, i2) { // from class: X.0Wra
            };
        } else {
            final int i3 = R.style.__res_0x7f12033b;
            c840630Wra = new ContextThemeWrapper(baseContext, i3) { // from class: X.0Wra
            };
        }
        basicPanelHeader.LJFF = c840630Wra;
        return c840630Wra;
    }

    public BasicPanelHeader(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, z, i, 8);
    }

    public BasicPanelHeader(Context context, boolean z, boolean z2, int i) {
        this.LIZ = context;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = z2;
        this.LJI = true;
    }

    public /* synthetic */ BasicPanelHeader(Context context, boolean z, int i, int i2) {
        this(context, (i2 & 2) != 0 ? false : z, false, (i2 & 4) != 0 ? 0 : i);
    }
}
