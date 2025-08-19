package com.ss.android.ugc.aweme.im.service.model;

import X.C1839430xrG;
import X.C1839480xrL;
import X.C1839490xrM;
import X.C1839500xrN;
import X.C1839510xrO;
import X.C1839520xrP;
import X.C1839530xrQ;
import X.C1839570xrU;
import X.C1839600xrX;
import X.C1839610xrY;
import X.C1839730xrk;
import X.C1840630xtC;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ContactParams {
    public static final /* synthetic */ int LJJ = 0;
    public C1839570xrU LIZ = new C1839570xrU(null, null, false, false, false, false, false, 255);
    public C1839610xrY LIZIZ = new C1839600xrX().LIZ();
    public C1839500xrN LIZJ;
    public C1839520xrP LIZLLL;
    public TitleParams LJ;
    public ITopEntrance LJFF;
    public SearchParams LJI;
    public C1839730xrk LJII;
    public EntranceParams LJIIIIZZ;
    public ListParams LJIIIZ;
    public C1839480xrL LJIIJ;
    public HashMap<String, String> LJIIJJI;
    public IPanelEventListener LJIIL;
    public IContactSelectFragmentDismissListener LJIILIIL;
    public String LJIILJJIL;
    public C1839430xrG LJIILL;
    public C1840630xtC LJIILLIIL;
    public SharePackage LJIIZILJ;
    public transient IImShareCallback LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;

    public static final class Builder {
        public final ContactParams LIZ = new ContactParams();

        public final ContactParams build() {
            return this.LIZ;
        }

        public final void LIZ(EntranceParams entranceParams) {
            Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
            this.LIZ.LJIIIIZZ = entranceParams;
        }

        public final void LIZIZ(ListParams listParams) {
            Intrinsics.checkNotNullParameter(listParams, "listParams");
            this.LIZ.LJIIIZ = listParams;
        }

        public final void LIZJ(HashMap mobMap) {
            Intrinsics.checkNotNullParameter(mobMap, "mobMap");
            this.LIZ.LJIIJJI = mobMap;
        }
    }

    public ContactParams() {
        C1839510xrO c1839510xrO = new C1839510xrO();
        C1839500xrN c1839500xrN = new C1839500xrN();
        c1839500xrN.LIZ = c1839510xrO.LIZ;
        this.LIZJ = c1839500xrN;
        C1839530xrQ c1839530xrQ = new C1839530xrQ();
        C1839520xrP c1839520xrP = new C1839520xrP();
        c1839520xrP.LIZ = c1839530xrQ.LIZ;
        this.LIZLLL = c1839520xrP;
        this.LJI = new SearchParams.Builder().build();
        this.LJIIIZ = new ListParams.Builder().build();
        C1839490xrM c1839490xrM = new C1839490xrM();
        C1839480xrL c1839480xrL = new C1839480xrL();
        c1839480xrL.LIZ = c1839490xrM.LIZ;
        c1839480xrL.LIZIZ = c1839490xrM.LIZIZ;
        this.LJIIJ = c1839480xrL;
    }
}
