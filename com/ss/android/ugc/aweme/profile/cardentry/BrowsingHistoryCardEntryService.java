package com.ss.android.ugc.aweme.profile.cardentry;

import X.C19408410pj;
import X.C19411410qD;
import X.C221000mT;
import X.InterfaceC19407610pb;
import X.InterfaceC19408910po;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BrowsingHistoryCardEntryService implements InterfaceC19407610pb, InterfaceC19408910po {
    public static final Lazy<BrowsingHistoryCardEntryService> e = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(506));
    public IProfileCardEntryView a;
    public C19408410pj b;
    public boolean c;
    public boolean d;

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2) {
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj, CardReportEvent cardReportEvent) {
        return null;
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LJ(C19408410pj c19408410pj, C19411410qD c19411410qD) {
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ boolean LJFF(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        return false;
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LJI(C19408410pj c19408410pj, C19411410qD c19411410qD) {
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LJII(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z) {
    }

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    @Override // X.InterfaceC19408910po
    public final void LJIIJ(IProfileCardEntryView iProfileCardEntryView) {
        this.a = null;
        this.b = null;
    }

    @Override // X.InterfaceC19408910po
    public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
        this.a = iProfileCardEntryView;
        this.b = c19408410pj;
        LJIIJJI(iProfileCardEntryView, c19408410pj);
    }

    public final void LJIIJJI(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
        Object obj;
        IProfileCardEntryView iProfileCardEntryView2;
        Map<String, Object> map;
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LIZJ(c19408410pj);
            if (this.d) {
                String string = iProfileCardEntryView.getContext().getString(R.string.__res_0x7f117037, c19408410pj.LIZLLL.title);
                if (this.a != null && string != null && string.length() != 0) {
                    C19408410pj c19408410pj2 = this.b;
                    if (c19408410pj2 == null || (map = c19408410pj2.LJ) == null || (obj = map.get("PARAM_IS_FIRST_CARD")) == null) {
                        obj = Boolean.FALSE;
                    }
                    if (!(obj instanceof Boolean)) {
                        obj = null;
                    }
                    if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                        this.c = true;
                    }
                    boolean z = !Keva.getRepo("REPO_BROWSING_HISTORY_GUIDE_BUBBLE_HAS_SHOWN").getBoolean("KEY_BROWSING_HISTORY_GUIDE_BUBBLE_HAS_SHOWN", false);
                    if (((this.c && z) || C221000mT.LIZ) && (iProfileCardEntryView2 = this.a) != null && iProfileCardEntryView2.LIZIZ(string)) {
                        this.c = false;
                        Keva.getRepo("REPO_BROWSING_HISTORY_GUIDE_BUBBLE_HAS_SHOWN").storeBoolean("KEY_BROWSING_HISTORY_GUIDE_BUBBLE_HAS_SHOWN", true);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        this.d = true;
        this.a = iProfileCardEntryView;
        this.b = c19408410pj;
        LJIIJJI(iProfileCardEntryView, c19408410pj);
        return this;
    }

    @Override // X.InterfaceC19408910po
    public final void LJIIIZ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2, int i) {
        this.d = z2;
    }
}
