package com.ss.android.ugc.aweme.shareplatform.root;

import X.AbstractC1069140dor;
import X.AbstractC1082920eB5;
import X.C1084170eD6;
import X.C1085200eEl;
import X.C1088300eJl;
import X.C1HEQ;
import X.InterfaceC1082590eAY;
import X.InterfaceC1088310eJm;
import X.InterfaceC1094210eTI;
import android.os.Bundle;
import com.ss.android.ugc.aweme.SharePlatformServiceImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class ShareChannelModel extends AbstractC1069140dor implements InterfaceC1088310eJm {
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f12342m;
    public int o;
    public AbstractC1082920eB5 p;
    public InterfaceC1094210eTI q;
    public SheetAction r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12343t;
    public Bundle j = new Bundle();
    public InterfaceC1082590eAY k = SceneType.initial;
    public VisualMode n = VisualMode.initial;
    public final int s = 2;

    public void LJFF() {
    }

    public SheetAction LJIILL() {
        return null;
    }

    public InterfaceC1094210eTI LJIILLIIL() {
        return null;
    }

    @Override // X.AbstractC1069140dor, com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // X.AbstractC1069140dor
    public int LJIIIIZZ() {
        return this.o;
    }

    @Override // X.AbstractC1069140dor
    public final int LJIIJJI() {
        return this.l;
    }

    @Override // X.AbstractC1069140dor
    public final VisualMode LJIIL() {
        return this.n;
    }

    public int LJIIZILJ() {
        return this.s;
    }

    public C1HEQ LIZLLL() {
        return getIcon();
    }

    public C1HEQ LJIJ() {
        return getIcon();
    }

    public C1HEQ LJIJI() {
        return getIcon();
    }

    public C1HEQ LJIJJ() {
        return LIZLLL();
    }

    public C1HEQ LJJI() {
        return getIcon();
    }

    public C1HEQ LJJII() {
        return LIZLLL();
    }

    public C1085200eEl LJIJJLI() {
        return new C1085200eEl("", "default");
    }

    public final C1084170eD6 LJIL() {
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null) {
            return abstractC1082920eB5.LJI;
        }
        return null;
    }

    public final SharePackage LJJ() {
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null) {
            return abstractC1082920eB5.LIZIZ();
        }
        return null;
    }

    public C1088300eJl LJJIIJ() {
        return new C1088300eJl(new Bundle(), "default");
    }

    public final void LJJIII() {
        if (this.f12343t) {
            return;
        }
        this.f12343t = true;
        int iLJIIZILJ = LJIIZILJ();
        if (iLJIIZILJ != 1) {
            if (iLJIIZILJ == 3) {
                this.r = LJIILL();
                return;
            }
            return;
        }
        this.q = LJIILLIIL();
    }

    public final Bundle LJJIFFI() {
        if (!this.c) {
            Bundle bundleLIZ = SharePlatformServiceImpl.LJIIJJI().LIZ(LJII(), LJJIIJ());
            Intrinsics.checkNotNullParameter(bundleLIZ, "<set-?>");
            this.j = bundleLIZ;
            this.c = true;
        }
        return this.j;
    }

    @Override // X.AbstractC1069140dor, X.InterfaceC1064730dhk
    public void LJ(int i) {
        this.o = i;
    }

    @Override // X.AbstractC1069140dor, X.InterfaceC1064730dhk
    public final void setPos(int i) {
        this.l = i;
    }

    @Override // X.AbstractC1069140dor, X.InterfaceC1064730dhk
    public final void LIZ(VisualMode visualMode) {
        Intrinsics.checkNotNullParameter(visualMode, "<set-?>");
        this.n = visualMode;
    }
}
