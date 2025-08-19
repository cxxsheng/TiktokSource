package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.avator;

import X.AbstractC1851770yBA;
import X.AbstractC1852350yC6;
import X.C1851810yBE;
import X.C1852430yCE;
import X.C1852440yCF;
import X.InterfaceC1852290yC0;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes31.dex */
public final class SkylightConfigureAvatarRegistry implements SkylightComponentRegistry {
    public static volatile SkylightConfigureAvatarRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightConfigureAvatarRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightConfigureAvatarRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightConfigureAvatarRegistry();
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
        return new AbstractC1851770yBA<C1851810yBE>() { // from class: X.0yAv
            public final boolean LJIILJJIL = true;

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLI() {
                return this.LJIILJJIL;
            }

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLL(C0BII c0bii) {
                C1852870yCw c1852870yCw;
                Object obj = null;
                if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                    obj = c1852870yCw.LIZJ;
                }
                if ((obj instanceof IconInfo) && obj != null) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void LJLI(C1851810yBE c1851810yBE) {
                List<String> urlList;
                List<String> urlList2;
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(new ArrayList());
                UrlModel avatarMedium = PlatformAbility.LIZIZ.getAccount().getCurUser().getAvatarMedium();
                if (avatarMedium != null) {
                    urlList = avatarMedium.getUrlList();
                } else {
                    urlList = null;
                }
                List listLIZ = C0G0D.LIZ(urlList);
                if (C1748690vUu.LIZIZ(listLIZ) && (urlList2 = urlModel.getUrlList()) != 0) {
                    urlList2.add(CollectionsKt___CollectionsKt.first(listLIZ));
                }
                AvatarImageView avatarImageView = this.LJIIL;
                if (avatarImageView != null) {
                    avatarImageView.setVisibility(0);
                }
                C0MOY.LIZ(this.LJIIL, urlModel, c1851810yBE.LIZLLL.getFirst().intValue(), c1851810yBE.LIZLLL.getSecond().intValue());
            }

            @Override // X.AbstractC1852350yC6
            public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
                Object obj;
                IconInfo iconInfo;
                boolean z;
                Pair pair;
                String str;
                Integer numValueOf;
                String str2;
                String str3;
                String str4;
                C1852870yCw c1852870yCw;
                Integer numValueOf2 = null;
                if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                    obj = c1852870yCw.LIZJ;
                } else {
                    obj = null;
                }
                if (!(obj instanceof IconInfo) || (iconInfo = (IconInfo) obj) == null) {
                    return null;
                }
                AbstractC1851800yBD abstractC1851800yBDLIZ = C1851400yAZ.LIZ(iconInfo.LJJI());
                Map<String, String> mapLJIIJ = iconInfo.LJIIJ();
                if (mapLJIIJ != null && (str4 = mapLJIIJ.get("show_self_image")) != null && str4.equals(ProfileManager.VERSION)) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                Map<String, String> mapLJIIJ2 = iconInfo.LJIIJ();
                if (mapLJIIJ2 != null && (str = mapLJIIJ2.get("avatar_need_resize_option")) != null && str.equals(ProfileManager.VERSION)) {
                    Map<String, String> mapLJIIJ3 = iconInfo.LJIIJ();
                    if (mapLJIIJ3 != null && (str3 = mapLJIIJ3.get("avatar_width")) != null) {
                        numValueOf = Integer.valueOf(Integer.parseInt(str3));
                    } else {
                        numValueOf = null;
                    }
                    Map<String, String> mapLJIIJ4 = iconInfo.LJIIJ();
                    if (mapLJIIJ4 != null && (str2 = mapLJIIJ4.get("avatar_height")) != null) {
                        numValueOf2 = Integer.valueOf(Integer.parseInt(str2));
                    }
                    if (numValueOf != null && numValueOf.intValue() > 0) {
                        int iIntValue = numValueOf.intValue();
                        if (numValueOf2 != null && numValueOf2.intValue() > 0) {
                            int iIntValue2 = numValueOf2.intValue();
                            AvatarImageView avatarImageView = this.LJIIL;
                            if (avatarImageView != null) {
                                int width = avatarImageView.getWidth();
                                if (this.LJIIL != null) {
                                    float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(Math.max((width * 1.0f) / iIntValue, (r0.getHeight() * 1.0f) / iIntValue2), 1.0f);
                                    pair = new Pair(Integer.valueOf((int) (numValueOf.intValue() * fCoerceAtMost)), Integer.valueOf((int) (numValueOf2.intValue() * fCoerceAtMost)));
                                } else {
                                    pair = new Pair(0, 0);
                                }
                            } else {
                                pair = new Pair(0, 0);
                            }
                        } else {
                            pair = new Pair(0, 0);
                        }
                    } else {
                        pair = new Pair(0, 0);
                    }
                } else {
                    pair = new Pair(0, 0);
                }
                return new C1851810yBE(iconInfo, abstractC1851800yBDLIZ, boolValueOf, pair);
            }

            @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
            /* renamed from: LJL, reason: merged with bridge method [inline-methods] */
            public final void LJJZZIII(C1851810yBE state, UpdateStateFrom from) {
                String strLIZLLL;
                int iLJJI;
                Integer numValueOf;
                IconInfo iconInfo;
                Integer numValueOf2;
                String strLIZLLL2;
                String strLJ;
                InterfaceC1851900yBN interfaceC1851900yBN;
                InterfaceC1851900yBN interfaceC1851900yBN2;
                InterfaceC1851900yBN interfaceC1851900yBN3;
                String strLIZLLL3;
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(from, "from");
                super.LJJZZIII(state, from);
                IconInfo iconInfo2 = state.LIZ;
                AvatarImageView avatarImageView = this.LJIIL;
                RemoteImageView remoteImageView = this.LJIILIIL;
                String strLIZLLL4 = null;
                if (iconInfo2 != null) {
                    strLIZLLL = iconInfo2.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                Context context = LJJLIIIIJ().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1851220yAH c1851220yAH = C1851220yAH.LIZ;
                if (iconInfo2 != null) {
                    iLJJI = iconInfo2.LJJI();
                    numValueOf = Integer.valueOf(iconInfo2.LJJIFFI());
                } else {
                    iLJJI = 0;
                    numValueOf = null;
                }
                String strValueOf = String.valueOf(numValueOf);
                c1851220yAH.getClass();
                boolean zLIZJ = C1851220yAH.LIZJ(iLJJI, 1, strValueOf);
                Boolean bool = state.LIZJ;
                Boolean bool2 = Boolean.TRUE;
                C1851420yAb c1851420yAb = new C1851420yAb(avatarImageView, remoteImageView, strLIZLLL, context, zLIZJ, Intrinsics.areEqual(bool, bool2), iconInfo2);
                AbstractC1851800yBD abstractC1851800yBD = state.LIZIZ;
                if (abstractC1851800yBD != null && !abstractC1851800yBD.LJIILIIL(c1851420yAb) && (iconInfo = state.LIZ) != null && (numValueOf2 = Integer.valueOf(iconInfo.LIZJ())) != null) {
                    if (numValueOf2.intValue() == 1) {
                        AvatarImageView avatarImageView2 = this.LJIIL;
                        if (avatarImageView2 != null) {
                            avatarImageView2.setVisibility(8);
                        }
                        RemoteImageView remoteImageView2 = this.LJIILIIL;
                        if (remoteImageView2 != null) {
                            remoteImageView2.setVisibility(0);
                        }
                        if (C1865790yXm.LJIILJJIL() && C1748690vUu.LIZ(state.LIZ.LJ())) {
                            strLIZLLL3 = state.LIZ.LJ();
                        } else {
                            strLIZLLL3 = state.LIZ.LIZLLL();
                        }
                        C1851220yAH.LJ(this.LJIILIIL, strLIZLLL3, LJJLIIIIJ().getContext());
                        return;
                    }
                    if (numValueOf2.intValue() == 2) {
                        AvatarImageView avatarImageView3 = this.LJIIL;
                        if (avatarImageView3 != null) {
                            avatarImageView3.setVisibility(0);
                        }
                        RemoteImageView remoteImageView3 = this.LJIILIIL;
                        if (remoteImageView3 != null) {
                            remoteImageView3.setVisibility(8);
                        }
                        LJLI(state);
                        return;
                    }
                    if (numValueOf2.intValue() != 0) {
                        return;
                    }
                    AvatarImageView avatarImageView4 = this.LJIIL;
                    if (avatarImageView4 != null) {
                        avatarImageView4.setVisibility(0);
                    }
                    RemoteImageView remoteImageView4 = this.LJIILIIL;
                    if (remoteImageView4 != null) {
                        remoteImageView4.setVisibility(8);
                    }
                    AvatarImageView avatarImageView5 = this.LJIIL;
                    if (avatarImageView5 != null) {
                        avatarImageView5.p = true;
                    }
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUrlList(new ArrayList());
                    if (state.LIZ != null && Intrinsics.areEqual(state.LIZJ, bool2) && ((state.LIZ.LJJI() == TopWindowType.CloseFriend.getType() && ((interfaceC1851900yBN = (InterfaceC1851900yBN) LJJJZ(InterfaceC1851900yBN.class)) == null || !interfaceC1851900yBN.LJIIIZ() || ((interfaceC1851900yBN2 = (InterfaceC1851900yBN) LJJJZ(InterfaceC1851900yBN.class)) != null && interfaceC1851900yBN2.LJIIIZ() && (interfaceC1851900yBN3 = (InterfaceC1851900yBN) LJJJZ(InterfaceC1851900yBN.class)) != null && interfaceC1851900yBN3.LIZ()))) || C1851220yAH.LIZJ(state.LIZ.LJJI(), 1, String.valueOf(state.LIZ.LJJIFFI())))) {
                        LJLI(state);
                        return;
                    }
                    if (C1865790yXm.LJIILJJIL()) {
                        IconInfo iconInfo3 = state.LIZ;
                        if (iconInfo3 != null) {
                            strLJ = iconInfo3.LJ();
                        } else {
                            strLJ = null;
                        }
                        if (C1748690vUu.LIZ(strLJ)) {
                            List<String> urlList = urlModel.getUrlList();
                            if (urlList != null) {
                                IconInfo iconInfo4 = state.LIZ;
                                if (iconInfo4 != null) {
                                    strLIZLLL4 = iconInfo4.LJ();
                                }
                                urlList.add(strLIZLLL4);
                            }
                            C0MOY.LIZ(this.LJIIL, urlModel, state.LIZLLL.getFirst().intValue(), state.LIZLLL.getSecond().intValue());
                            return;
                        }
                    }
                    IconInfo iconInfo5 = state.LIZ;
                    if (iconInfo5 != null) {
                        strLIZLLL2 = iconInfo5.LIZLLL();
                    } else {
                        strLIZLLL2 = null;
                    }
                    if (C1748690vUu.LIZ(strLIZLLL2)) {
                        List<String> urlList2 = urlModel.getUrlList();
                        if (urlList2 != null) {
                            IconInfo iconInfo6 = state.LIZ;
                            if (iconInfo6 != null) {
                                strLIZLLL4 = iconInfo6.LIZLLL();
                            }
                            urlList2.add(strLIZLLL4);
                        }
                        C0MOY.LIZ(this.LJIIL, urlModel, state.LIZLLL.getFirst().intValue(), state.LIZLLL.getSecond().intValue());
                        return;
                    }
                    if (Intrinsics.areEqual(state.LIZJ, bool2)) {
                        LJLI(state);
                        return;
                    }
                    AvatarImageView avatarImageView6 = this.LJIIL;
                    if (avatarImageView6 == null) {
                        return;
                    }
                    avatarImageView6.setVisibility(8);
                }
            }
        };
    }

    public SkylightConfigureAvatarRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LIZJ;
        this.LIZIZ = C1852430yCE.LIZJ;
    }
}
