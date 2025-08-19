package com.ss.android.ugc.aweme.invite.model;

import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes44.dex */
public final class FamiliarInviteReportParam {
    public String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public final String LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public String LJIJJ;
    public String LJIJJLI;
    public final Lazy LJIL;

    public final HashMap<String, String> LIZ() {
        return (HashMap) this.LJIL.getValue();
    }

    public FamiliarInviteReportParam() {
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = "";
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = "";
        this.LJIILIIL = "";
        this.LJIILJJIL = "";
        this.LJIILL = "";
        this.LJIILLIIL = "";
        this.LJIIZILJ = "";
        this.LJIJ = "";
        this.LJIJI = "";
        this.LJIJJ = "";
        this.LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(636));
    }

    public FamiliarInviteReportParam(InvitePanelConfig invitePanelConfig) {
        HashMap<String, String> mapLIZIZ;
        HashMap<String, String> mapLIZIZ2;
        String str;
        HashMap<String, String> mapLIZIZ3;
        String str2;
        HashMap<String, String> mapLIZIZ4;
        String str3;
        HashMap<String, String> mapLIZIZ5;
        String str4;
        HashMap<String, String> mapLIZIZ6;
        String str5;
        HashMap<String, String> mapLIZIZ7;
        String str6;
        HashMap<String, String> mapLIZIZ8;
        String str7;
        HashMap<String, String> mapLIZIZ9;
        String str8;
        HashMap<String, String> mapLIZIZ10;
        String str9;
        String str10;
        String str11;
        HashMap<String, String> mapLIZIZ11;
        String str12;
        this();
        String str13 = "";
        this.LIZIZ = (invitePanelConfig == null || (mapLIZIZ11 = invitePanelConfig.LIZIZ()) == null || (str12 = mapLIZIZ11.get("enter_from")) == null) ? "" : str12;
        this.LIZLLL = (invitePanelConfig == null || (str11 = invitePanelConfig.LIZ) == null) ? "" : str11;
        this.LIZJ = (invitePanelConfig == null || (str10 = invitePanelConfig.LIZIZ) == null) ? "" : str10;
        this.LJ = (invitePanelConfig == null || (mapLIZIZ10 = invitePanelConfig.LIZIZ()) == null || (str9 = mapLIZIZ10.get("live_type")) == null) ? "" : str9;
        this.LJFF = (invitePanelConfig == null || (mapLIZIZ9 = invitePanelConfig.LIZIZ()) == null || (str8 = mapLIZIZ9.get("function_type")) == null) ? "" : str8;
        this.LJIIIZ = (invitePanelConfig == null || (mapLIZIZ8 = invitePanelConfig.LIZIZ()) == null || (str7 = mapLIZIZ8.get("action_type")) == null) ? "" : str7;
        this.LJIIJ = (invitePanelConfig == null || (mapLIZIZ7 = invitePanelConfig.LIZIZ()) == null || (str6 = mapLIZIZ7.get("request_id")) == null) ? "" : str6;
        this.LJIIJJI = (invitePanelConfig == null || (mapLIZIZ6 = invitePanelConfig.LIZIZ()) == null || (str5 = mapLIZIZ6.get("log_pb")) == null) ? "" : str5;
        this.LJIIL = (invitePanelConfig == null || (mapLIZIZ5 = invitePanelConfig.LIZIZ()) == null || (str4 = mapLIZIZ5.get("video_id")) == null) ? "" : str4;
        this.LJII = (invitePanelConfig == null || (mapLIZIZ4 = invitePanelConfig.LIZIZ()) == null || (str3 = mapLIZIZ4.get("enter_from_merge")) == null) ? "" : str3;
        this.LJIIIIZZ = (invitePanelConfig == null || (mapLIZIZ3 = invitePanelConfig.LIZIZ()) == null || (str2 = mapLIZIZ3.get("enter_method")) == null) ? "" : str2;
        if (invitePanelConfig != null && (mapLIZIZ2 = invitePanelConfig.LIZIZ()) != null && (str = mapLIZIZ2.get("user_type")) != null) {
            str13 = str;
        }
        this.LJIIZILJ = str13;
        if (invitePanelConfig != null && (mapLIZIZ = invitePanelConfig.LIZIZ()) != null) {
            LIZ().putAll(mapLIZIZ);
        }
    }
}
