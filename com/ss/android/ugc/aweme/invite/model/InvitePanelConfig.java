package com.ss.android.ugc.aweme.invite.model;

import X.C15JT;
import X.C2251121Cx1;
import X.InterfaceC20519915Ba;
import X.InterfaceC20521715Bs;
import X.InterfaceC20522015Bv;
import X.InterfaceC20604815dD;
import X.InterfaceC2250911Cwg;
import X.InterfaceC2251061Cwv;
import X.InterfaceC2251131Cx2;
import X.InterfaceC2251141Cx3;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.AcquaintanceStatus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

/* loaded from: classes44.dex */
public final class InvitePanelConfig {
    public static final /* synthetic */ int LJJJJLI = 0;
    public String LIZIZ;
    public String LIZJ;
    public int LJ;
    public Integer LJFF;
    public String LJI;
    public String LJII;
    public Room LJIIIIZZ;
    public Boolean LJIIIZ;
    public boolean LJIIL;
    public Integer LJIILIIL;
    public InterfaceC2250911Cwg LJIILJJIL;
    public InterfaceC20522015Bv LJIILL;
    public InterfaceC2251061Cwv LJIILLIIL;
    public InterfaceC20521715Bs LJIIZILJ;
    public InterfaceC2251131Cx2 LJIJ;
    public InterfaceC2251141Cx3 LJIJI;
    public Map<String, Long> LJIJJ;
    public Set<String> LJIJJLI;
    public InterfaceC20519915Ba LJIL;
    public DIAweTypeEnum LJJIJIL;
    public String LJJIJLIJ;
    public String LJJIL;
    public String LJJIZ;
    public String LJJJ;
    public String LJJJI;
    public String LJJJIL;
    public String LJJJJ;
    public String LJJJJI;
    public boolean LJJJJIZL;
    public C15JT LJJJJJ;
    public InterfaceC20604815dD LJJJJJL;
    public Integer LJJJJL;
    public String LIZ = "";
    public String LIZLLL = "";
    public final boolean LJIIJ = true;
    public boolean LJIIJJI = true;
    public String LJJ = "";
    public String LJJI = "";
    public String LJJIFFI = "";
    public String LJJII = "";
    public String LJJIII = "";
    public String LJJIIJ = "";
    public String LJJIIJZLJL = "";
    public String LJJIIZ = "";
    public String LJJIIZI = "";
    public String LJJIJ = "";
    public String LJJIJIIJI = "";
    public final Lazy LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(637));
    public final Lazy LJJIJL = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(367));

    public final C2251121Cx1 LIZ() {
        return (C2251121Cx1) this.LJJIJL.getValue();
    }

    public final HashMap<String, String> LIZIZ() {
        return (HashMap) this.LJJIJIIJIL.getValue();
    }

    public final boolean LIZJ() {
        if (this.LJJIJIL == DIAweTypeEnum.DI_FAMILIAR_KTV) {
            return true;
        }
        return false;
    }

    public final void LIZLLL(Room room) {
        Long lValueOf;
        String idString;
        String secUid;
        User owner;
        User owner2;
        this.LJIIIIZZ = room;
        Long lValueOf2 = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        this.LIZ = String.valueOf(lValueOf);
        Room room2 = this.LJIIIIZZ;
        if (room2 != null && (owner2 = room2.getOwner()) != null) {
            idString = owner2.getIdString();
        } else {
            idString = null;
        }
        this.LIZIZ = idString;
        Room room3 = this.LJIIIIZZ;
        String str = "";
        if (room3 == null || (owner = room3.getOwner()) == null || (secUid = owner.getSecUid()) == null) {
            secUid = "";
        }
        this.LIZJ = secUid;
        Room room4 = this.LJIIIIZZ;
        if (room4 != null) {
            lValueOf2 = Long.valueOf(room4.getAcquaintanceStatus());
        }
        long value = AcquaintanceStatus.Friends.getValue();
        if (lValueOf2 != null && lValueOf2.longValue() == value) {
            str = "friends";
        } else {
            long value2 = AcquaintanceStatus.Private.getValue();
            if (lValueOf2 != null && lValueOf2.longValue() == value2) {
                str = "private";
            }
        }
        this.LJJIJIIJI = str;
        LIZIZ().put("privacy_status", str);
        LIZIZ().put("privacy_status", this.LJJIJIIJI);
    }
}
