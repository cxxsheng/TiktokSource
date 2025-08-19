package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.lowerright;

import X.AbstractC1851660yAz;
import X.AbstractC1852350yC6;
import X.C1852430yCE;
import X.C1852440yCF;
import X.InterfaceC1852290yC0;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SkylightBirthdaySubscriptRegistry implements SkylightComponentRegistry {
    public static volatile SkylightBirthdaySubscriptRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightBirthdaySubscriptRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightBirthdaySubscriptRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightBirthdaySubscriptRegistry();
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
        return new AbstractC1851660yAz() { // from class: X.0yB6
            public final boolean LJIILIIL = true;
            public final String LJIILJJIL = "birthday";

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLI() {
                return this.LJIILIIL;
            }

            @Override // X.AbstractC1851660yAz
            public final String LJL() {
                return this.LJIILJJIL;
            }

            @Override // X.AbstractC1852350yC6
            /* renamed from: LJLIL, reason: merged with bridge method [inline-methods] */
            public final C1851950yBS LJJZ(C0BII c0bii) {
                Object obj;
                C1852870yCw c1852870yCw;
                C1851950yBS c1851950yBS = new C1851950yBS(0);
                RecommendFriendsInfo recommendFriendsInfo = null;
                if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                    obj = c1852870yCw.LIZJ;
                } else {
                    obj = null;
                }
                if (obj instanceof RecommendFriendsInfo) {
                    recommendFriendsInfo = (RecommendFriendsInfo) obj;
                }
                c1851950yBS.LIZ = recommendFriendsInfo;
                return c1851950yBS;
            }

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLL(C0BII c0bii) {
                RecommendFriendsInfo recommendFriendsInfo;
                Intrinsics.checkNotNull(c0bii, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.vh.model.SkylightVHModel");
                C1852870yCw c1852870yCw = (C1852870yCw) c0bii;
                Object obj = c1852870yCw.LIZJ;
                Object obj2 = null;
                if ((obj instanceof RecommendFriendsInfo) && (recommendFriendsInfo = (RecommendFriendsInfo) obj) != null && recommendFriendsInfo.LJIJI() && !PlatformAbility.LIZIZ.getProfile().LIZ()) {
                    InterfaceC1852030yBa interfaceC1852030yBa = (InterfaceC1852030yBa) LJJJZ(InterfaceC1852030yBa.class);
                    if (interfaceC1852030yBa == null) {
                        return true;
                    }
                    if (c0bii instanceof C1852870yCw) {
                        obj2 = c1852870yCw.LIZJ;
                    }
                    if (!interfaceC1852030yBa.LJJIJIL(obj2)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC1851660yAz
            public final void LJLI(C1851950yBS state, UpdateStateFrom from) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(from, "from");
                super.LJLI(state, from);
                if (this.LJIIIIZZ) {
                    LJLIIIL(state.LIZ, 0);
                }
            }

            @Override // X.AbstractC1851660yAz
            public final void LJLIIIL(RecommendFriendsInfo recommendFriendsInfo, Integer num) {
                RemoteImageView remoteImageView = this.LJIIJJI;
                if (remoteImageView != null) {
                    remoteImageView.setImageResource(R.drawable.im_ic_avatar_birthday_cake);
                }
                InterfaceC1852030yBa interfaceC1852030yBa = (InterfaceC1852030yBa) LJJJZ(InterfaceC1852030yBa.class);
                if (interfaceC1852030yBa != null && !interfaceC1852030yBa.LJJJJLL(recommendFriendsInfo)) {
                    RemoteImageView remoteImageView2 = this.LJIIJJI;
                    if (remoteImageView2 != null) {
                        remoteImageView2.setVisibility(8);
                        return;
                    }
                    return;
                }
                RemoteImageView remoteImageView3 = this.LJIIJJI;
                if (remoteImageView3 != null) {
                    remoteImageView3.setVisibility(0);
                }
                if (recommendFriendsInfo != null) {
                    Pair<Boolean, String> pairLJJIJLIJ = LJJIJLIJ(recommendFriendsInfo);
                    InterfaceC1851820yBF interfaceC1851820yBF = (InterfaceC1851820yBF) LJJJZ(InterfaceC1851820yBF.class);
                    if (interfaceC1851820yBF != null) {
                        HashMap<String, Pair<Boolean, String>> map = BaseUserViewHolder.E;
                        if (map != null) {
                            String strLJIIL = recommendFriendsInfo.LJIIL();
                            if (strLJIIL == null) {
                                strLJIIL = "";
                            }
                            map.get(strLJIIL);
                        }
                        interfaceC1851820yBF.LJIIIIZZ(recommendFriendsInfo, pairLJJIJLIJ, num);
                    }
                }
            }
        };
    }

    public SkylightBirthdaySubscriptRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LJ;
        this.LIZIZ = C1852430yCE.LIZLLL;
    }
}
