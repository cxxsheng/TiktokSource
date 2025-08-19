package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.mob;

import X.AbstractC1852350yC6;
import X.C1851700yB3;
import X.C1852430yCE;
import X.C1852440yCF;
import X.InterfaceC1852290yC0;
import android.content.Context;
import com.bytedance.dux.tools.ContextExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ABIMSkyLightBirthdayModifyShow;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.ActiveStatusInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BirthdayInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.VirtualAvatarGuest;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SkylightVirtualBuryRegistry implements SkylightComponentRegistry {
    public static volatile SkylightVirtualBuryRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightVirtualBuryRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightVirtualBuryRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightVirtualBuryRegistry();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final C1852440yCF getGroup() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final C1852430yCE getPriority() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final AbstractC1852350yC6<? extends InterfaceC1852290yC0> create() {
        return new C1851700yB3() { // from class: X.0yB2
            @Override // X.C1851700yB3
            public final int LJLILLLLZI(RecommendFriendsInfo info) {
                Intrinsics.checkNotNullParameter(info, "info");
                VirtualAvatarGuest virtualAvatarGuestLJIJ = info.LJIJ();
                if (virtualAvatarGuestLJIJ != null && virtualAvatarGuestLJIJ.LIZIZ() != null) {
                    return 1;
                }
                return 0;
            }

            @Override // X.C1851700yB3, com.ss.android.ugc.aweme.im.sdk.relations.vh.components.mob.SkylightBuryComponent, X.AbstractC1852350yC6
            public final boolean LJJLL(C0BII c0bii) {
                Object obj;
                RecommendFriendsInfo recommendFriendsInfo;
                boolean z;
                C1852870yCw c1852870yCw;
                C1852870yCw c1852870yCw2;
                boolean z2 = c0bii instanceof C1852870yCw;
                Object obj2 = null;
                if (z2 && (c1852870yCw2 = (C1852870yCw) c0bii) != null) {
                    obj = c1852870yCw2.LIZJ;
                } else {
                    obj = null;
                }
                if (obj instanceof BirthdayInfo) {
                    recommendFriendsInfo = (RecommendFriendsInfo) obj;
                } else {
                    recommendFriendsInfo = null;
                }
                if (recommendFriendsInfo != null && recommendFriendsInfo.LJIJI() && ABIMSkyLightBirthdayModifyShow.LIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z2 && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                    obj2 = c1852870yCw.LIZJ;
                }
                if ((obj2 instanceof ActiveStatusInfo) && obj2 != null) {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    if (platformAbility.getProfile().LIZ()) {
                        boolean z3 = C1848000y55.LIZ;
                        if (platformAbility.getProfile().LIZ()) {
                            return true;
                        }
                    }
                }
                if (z) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.relations.vh.components.mob.SkylightBuryComponent, X.InterfaceC1851820yBF
            public final void LJJJJI(RecommendFriendsInfo info) {
                String strLJIIL;
                boolean z;
                boolean z2;
                String str;
                int i;
                Intrinsics.checkNotNullParameter(info, "info");
                if (info.LJIJJLI()) {
                    strLJIIL = info.LJII();
                } else {
                    strLJIIL = info.LJIIL();
                }
                RemoteImageView remoteImageViewLJI = null;
                int iLJIJI = UserActiveStatusManager.LJIJI(strLJIIL, null, info.LJIJJLI());
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                if (iLJIJI > 0) {
                    z = true;
                } else {
                    z = false;
                }
                String strLJJ = LJJ(info, Boolean.valueOf(z));
                if (info.LJJIFFI()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String str2 = "";
                if (z2) {
                    str = "private";
                } else if (!info.LJIJJLI()) {
                    str = "";
                } else {
                    str = "group";
                }
                InterfaceC1852020yBZ interfaceC1852020yBZ = (InterfaceC1852020yBZ) LJJJZ(InterfaceC1852020yBZ.class);
                if (interfaceC1852020yBZ != null) {
                    remoteImageViewLJI = interfaceC1852020yBZ.LJI();
                }
                C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D.LJIL(iLJIJI, "online_dot");
                c1849320y7D.LJJIFFI("chat_type", str);
                c1849320y7D.LJJIFFI("to_conversation_id", info.LJII());
                String str3 = info.v;
                if (str3 == null) {
                    str3 = "";
                }
                c1849320y7D.LJJIFFI("request_id", str3);
                if (remoteImageViewLJI != null && remoteImageViewLJI.getVisibility() == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                c1849320y7D.LJIL(i, "has_avatar");
                c1849320y7D.LJIL(LJLILLLLZI(info), "has_emotion");
                c1849320y7D.LJIL(LJJLIIIJ() + 1, "index");
                String strLJIILLIIL = info.LJIILLIIL(false);
                if (strLJIILLIIL == null) {
                    strLJIILLIIL = "";
                }
                c1849320y7D.LJJIFFI("to_user_id", strLJIILLIIL);
                c1849320y7D.LJJIFFI("type", "friend");
                c1849320y7D.LJJIFFI("awe_type", strLJJ);
                c1849320y7D.LJJIFFI("click_type", "cell");
                c1849320y7D.LJJIFFI("content_type", C1851580yAr.LIZ(info));
                C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
                Context context = LJJLIIIIJ().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ContextExtKt.LIZ(context);
                c1736950vByLIZJ.getClass();
                C1852280yBz c1852280yBz = C1852280yBz.LIZIZ;
                String strLJIILLIIL2 = info.LJIILLIIL(false);
                if (strLJIILLIIL2 != null) {
                    str2 = strLJIILLIIL2;
                }
                String circleType = c1852280yBz.getCircleType(str2);
                if (circleType != null) {
                    c1849320y7D.LJJIFFI("circle_type", circleType);
                }
                c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
                C1866710yZG.LJFF("online_board_cell_click", c1849320y7D.builder());
            }

            @Override // X.C1851700yB3, com.ss.android.ugc.aweme.im.sdk.relations.vh.components.mob.SkylightBuryComponent, X.InterfaceC1851820yBF
            public final String LJJ(RecommendFriendsInfo info, Boolean bool) {
                Intrinsics.checkNotNullParameter(info, "info");
                if (info.LJIJI()) {
                    return "birthday";
                }
                return super.LJJ(info, bool);
            }
        };
    }

    public SkylightVirtualBuryRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LJIILL;
        this.LIZIZ = C1852430yCE.LJ;
    }
}
