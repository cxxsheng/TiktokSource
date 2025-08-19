package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.diretlyblow;

import X.AbstractC1852350yC6;
import X.C1852000yBX;
import X.C1852430yCE;
import X.C1852440yCF;
import X.InterfaceC1852290yC0;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.DotInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SkylightDirectlyBelowRegistry implements SkylightComponentRegistry {
    public static volatile SkylightDirectlyBelowRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightDirectlyBelowRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightDirectlyBelowRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightDirectlyBelowRegistry();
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
        return new SkylightVHComponent<C1852000yBX>() { // from class: X.0yB1
            public final boolean LJIIJJI = true;
            public AppCompatTextView LJIIL;
            public RemoteImageView LJIILIIL;

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLL(C0BII c0bii) {
                return true;
            }

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLI() {
                return this.LJIIJJI;
            }

            @Override // X.AbstractC1852350yC6
            public final void LJJLIIIJJIZ() {
                this.LJIIL = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id._15n_res_0x7f0ab6ba);
                this.LJIILIIL = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.mvm);
            }

            @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent, X.AbstractC1852350yC6
            public final void LJJLIIIJILLIZJL(UpdateStateFrom from) {
                Intrinsics.checkNotNullParameter(from, "from");
                super.LJJLIIIJILLIZJL(from);
                RemoteImageView remoteImageView = this.LJIILIIL;
                if (remoteImageView != null) {
                    remoteImageView.setVisibility(8);
                }
                AppCompatTextView appCompatTextView = this.LJIIL;
                if (appCompatTextView != null) {
                    appCompatTextView.setVisibility(8);
                }
            }

            @Override // X.AbstractC1852350yC6
            public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
                Object obj;
                C1852870yCw c1852870yCw;
                C1852000yBX c1852000yBX = new C1852000yBX();
                BaseInfo baseInfo = null;
                if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                    obj = c1852870yCw.LIZJ;
                } else {
                    obj = null;
                }
                if (obj instanceof IconInfo) {
                    baseInfo = (BaseInfo) obj;
                }
                c1852000yBX.LIZ = baseInfo;
                return c1852000yBX;
            }

            @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
            /* renamed from: LJL, reason: merged with bridge method [inline-methods] */
            public final void LJJZZIII(C1852000yBX state, UpdateStateFrom from) {
                DotInfo dotInfoLJIIIZ;
                Integer numLJFF;
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(from, "from");
                super.LJJZZIII(state, from);
                BaseInfo baseInfo = state.LIZ;
                if (baseInfo != null) {
                    if (baseInfo instanceof IconInfo) {
                        RemoteImageView remoteImageView = this.LJIILIIL;
                        if (remoteImageView != null) {
                            remoteImageView.setBackgroundResource(R.drawable.im_bg_skylight_button);
                        }
                        String str = C1720520ulT.LIZ;
                        C1720520ulT.LJ(4.0f, this.LJIIL);
                        IconInfo icon = (IconInfo) baseInfo;
                        RemoteImageView remoteImageView2 = this.LJIILIIL;
                        if (remoteImageView2 != null) {
                            remoteImageView2.setVisibility(8);
                        }
                        if (this.LJIILIIL != null && (dotInfoLJIIIZ = icon.LJIIIZ()) != null && dotInfoLJIIIZ.LIZLLL() == 1) {
                            if (C1865790yXm.LJIILJJIL() && C1748690vUu.LIZ(icon.LJIILL())) {
                                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.LJIILIIL);
                                frescoLoadParams.LIZLLL = icon.LJIILL();
                                frescoLoadParams.setCallerId("interactive_vh");
                                frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.FIT_XY;
                                RemoteImageView remoteImageView3 = this.LJIILIIL;
                                if (remoteImageView3 != null) {
                                    remoteImageView3.setVisibility(0);
                                }
                                ImFrescoHelper.loadFresco(frescoLoadParams);
                            } else if (C1748690vUu.LIZ(icon.LJIILJJIL())) {
                                FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(this.LJIILIIL);
                                frescoLoadParams2.LIZLLL = icon.LJIILJJIL();
                                frescoLoadParams2.setCallerId("interactive_vh");
                                RemoteImageView remoteImageView4 = this.LJIILIIL;
                                if (remoteImageView4 != null) {
                                    remoteImageView4.setVisibility(0);
                                }
                                frescoLoadParams2.LJJIJIIJIL = ScalingUtils.ScaleType.FIT_XY;
                                ImFrescoHelper.loadFresco(frescoLoadParams2);
                            } else {
                                AbstractC1851800yBD abstractC1851800yBDLIZ = C1851400yAZ.LIZ(icon.LJJI());
                                if (abstractC1851800yBDLIZ != null && Integer.valueOf(abstractC1851800yBDLIZ.LJII()) != null) {
                                    AbstractC1851800yBD abstractC1851800yBDLIZ2 = C1851400yAZ.LIZ(icon.LJJI());
                                    if (abstractC1851800yBDLIZ2 != null && (numLJFF = abstractC1851800yBDLIZ2.LJFF()) != null) {
                                        int iIntValue = numLJFF.intValue();
                                        RemoteImageView remoteImageView5 = this.LJIILIIL;
                                        if (remoteImageView5 != null) {
                                            remoteImageView5.setVisibility(0);
                                        }
                                        RemoteImageView remoteImageView6 = this.LJIILIIL;
                                        if (remoteImageView6 != null) {
                                            remoteImageView6.setImageResource(iIntValue);
                                        }
                                    }
                                } else {
                                    RemoteImageView remoteImageView7 = this.LJIILIIL;
                                    if (remoteImageView7 != null) {
                                        C1707880uR5.LIZLLL(remoteImageView7);
                                    }
                                }
                            }
                        }
                        Intrinsics.checkNotNullParameter(icon, "icon");
                        AppCompatTextView appCompatTextView = this.LJIIL;
                        if (appCompatTextView != null) {
                            appCompatTextView.setVisibility(8);
                        }
                        if (C1851440yAd.LIZ(icon)) {
                            AppCompatTextView appCompatTextView2 = this.LJIIL;
                            if (appCompatTextView2 != null) {
                                appCompatTextView2.setVisibility(0);
                            }
                            AppCompatTextView appCompatTextView3 = this.LJIIL;
                            if (appCompatTextView3 != null) {
                                appCompatTextView3.setIncludeFontPadding(false);
                                appCompatTextView3.setLines(1);
                                ViewGroup.LayoutParams layoutParams = appCompatTextView3.getLayoutParams();
                                if (layoutParams != null) {
                                    layoutParams.width = C1850170y8a.L;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView3, layoutParams);
                                }
                                appCompatTextView3.setText(C0FEA.LIZ(R.string.__res_0x7f1145cd));
                                appCompatTextView3.setBackground(ContextCompat.getDrawable(appCompatTextView3.getContext(), R.drawable.im_bg_session_list_stealth_text));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    RemoteImageView remoteImageView8 = this.LJIILIIL;
                    if (remoteImageView8 != null) {
                        remoteImageView8.setVisibility(8);
                    }
                    AppCompatTextView appCompatTextView4 = this.LJIIL;
                    if (appCompatTextView4 == null) {
                        return;
                    }
                    appCompatTextView4.setVisibility(8);
                }
            }
        };
    }

    public SkylightDirectlyBelowRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LJIIJJI;
        this.LIZIZ = C1852430yCE.LIZJ;
    }
}
