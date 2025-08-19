package com.ss.android.ugc.aweme.commercialize.service;

import X.C2401121IsN;
import X.InterfaceC21615519bq;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ad.base.adviewcontroller.IAdViewControllerDelegateService;
import com.ss.android.ugc.aweme.commercialize.feed.FeedTypeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedTypeService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* loaded from: classes40.dex */
public final class AdViewControllerDelegateServiceImpl implements IAdViewControllerDelegateService {
    public static volatile AdViewControllerDelegateServiceImpl LIZ;

    public static AdViewControllerDelegateServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AdViewControllerDelegateServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdViewControllerDelegateServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1IsN] */
    @Override // com.ss.android.ugc.aweme.ad.base.adviewcontroller.IAdViewControllerDelegateService
    public final C2401121IsN LIZ() {
        return new InterfaceC21615519bq() { // from class: X.1IsN
            public Aweme LIZ;
            public Context LIZJ;
            public InterfaceC2401131IsO LIZLLL;
            public Object LJ;
            public Boolean LIZIZ = Boolean.TRUE;
            public boolean LJFF = false;

            @Override // X.InterfaceC21615319bo
            public final void LJI() {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return;
                }
                interfaceC2401131IsO.clickMusic(this.LIZJ, this.LIZ, null);
            }

            @Override // com.ss.android.ugc.aweme.ad.base.adviewcontroller.BaseListFragmentPanelAdInterface
            public final void LJIIJ() {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return;
                }
                interfaceC2401131IsO.handleVideoEventAvailable(this.LIZJ, this.LIZ);
            }

            @Override // X.InterfaceC21615419bp
            public final void LJIIJJI() {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return;
                }
                interfaceC2401131IsO.flingToIndexChange(this.LIZJ, this.LIZ);
            }

            @Override // X.InterfaceC21615419bp
            public final void LJIILL() {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return;
                }
                interfaceC2401131IsO.flingBackToFeedChange(this.LIZJ, this.LIZ);
            }

            @Override // X.InterfaceC21615319bo
            public final void LLLJL() {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return;
                }
                interfaceC2401131IsO.clickUserName(this.LIZJ, this.LIZ);
            }

            @Override // X.InterfaceC21615219bn
            public final void clear() {
                IFeedTypeService iFeedTypeServiceCreateIFeedTypeServicebyMonsterPlugin = FeedTypeServiceImpl.createIFeedTypeServicebyMonsterPlugin(false);
                if (iFeedTypeServiceCreateIFeedTypeServicebyMonsterPlugin != null) {
                    this.LIZLLL = iFeedTypeServiceCreateIFeedTypeServicebyMonsterPlugin.getNonAdType();
                }
            }

            @Override // X.InterfaceC21615219bn
            public final boolean hasAdPhone() {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return false;
                }
                return interfaceC2401131IsO.hasAdPhone();
            }

            @Override // X.InterfaceC21615219bn
            public final boolean hasLandPage() {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return false;
                }
                return interfaceC2401131IsO.hasLandPage();
            }

            @Override // X.InterfaceC21615219bn
            public final boolean hasOpenUrl() {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return false;
                }
                return interfaceC2401131IsO.hasOpenUrl();
            }

            @Override // X.InterfaceC21615219bn
            public final boolean isAd() {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return false;
                }
                return interfaceC2401131IsO.isAd();
            }

            @Override // X.InterfaceC21615219bn
            public final boolean isDownloadMode() {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return false;
                }
                return interfaceC2401131IsO.isDownloadMode();
            }

            @Override // X.InterfaceC21615219bn
            public final boolean isRealAuthor() {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return true;
                }
                return interfaceC2401131IsO.isRealAuthor();
            }

            @Override // X.InterfaceC21615419bp
            public final void onEnd() {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return;
                }
                interfaceC2401131IsO.onEnd(this.LIZJ, this.LIZ);
            }

            @Override // X.InterfaceC21615419bp
            public final void LJFF() {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return;
                }
                interfaceC2401131IsO.onVideoPageChange(this.LIZJ, this.LIZ, this.LIZIZ.booleanValue());
                this.LIZIZ = Boolean.FALSE;
            }

            @Override // X.InterfaceC21615219bn
            public final void LIZIZ(IFeedViewHolder iFeedViewHolder) {
                this.LJ = iFeedViewHolder;
            }

            @Override // X.InterfaceC21615219bn
            public final void LJIILIIL(FragmentActivity fragmentActivity) {
                LIZJ(fragmentActivity, this.LIZ);
            }

            @Override // X.InterfaceC21615319bo
            public final boolean LIZ(int i) {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return false;
                }
                return interfaceC2401131IsO.clickAdTransform(this.LIZJ, this.LIZ, i);
            }

            @Override // X.InterfaceC21615319bo
            public final void LJIIIZ(String str) {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return;
                }
                interfaceC2401131IsO.clickAvatar(this.LIZJ, this.LIZ, str);
            }

            @Override // X.InterfaceC21615319bo
            public final void LJIILJJIL(String str, boolean z) {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return;
                }
                interfaceC2401131IsO.clickDiggContainer(this.LIZJ, this.LIZ, z, str);
            }

            @Override // X.InterfaceC21615219bn
            public final void LIZJ(Context context, Aweme aweme) {
                this.LIZ = aweme;
                this.LIZJ = context;
                if (context != null && aweme != null) {
                    IFeedTypeService iFeedTypeServiceCreateIFeedTypeServicebyMonsterPlugin = FeedTypeServiceImpl.createIFeedTypeServicebyMonsterPlugin(false);
                    if (iFeedTypeServiceCreateIFeedTypeServicebyMonsterPlugin != null) {
                        this.LIZLLL = iFeedTypeServiceCreateIFeedTypeServicebyMonsterPlugin.valueOf(aweme);
                    }
                    this.LJFF = false;
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.adviewcontroller.BaseListFragmentPanelAdInterface
            public final void LIZLLL(int i, long j) {
                if (this.LIZLLL != null) {
                    if (this.LIZ.isAd() && this.LIZ.isMultiImage()) {
                        return;
                    }
                    this.LIZLLL.onPlayCompleted(this.LIZJ, this.LIZ, j, i);
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.adviewcontroller.BaseListFragmentPanelAdInterface
            public final void LJII(int i, int i2) {
                Aweme aweme = this.LIZ;
                if (aweme != null) {
                    if (aweme.isAd() && this.LIZ.isMultiImage()) {
                        return;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                return;
                            }
                            this.LJFF = true;
                            InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                            if (interfaceC2401131IsO == null) {
                                return;
                            }
                            interfaceC2401131IsO.adRePlay(this.LIZJ, this.LIZ);
                            return;
                        }
                        if (this.LJFF) {
                            this.LJFF = false;
                            return;
                        }
                        InterfaceC2401131IsO interfaceC2401131IsO2 = this.LIZLLL;
                        if (interfaceC2401131IsO2 == null) {
                            return;
                        }
                        interfaceC2401131IsO2.rePlay(this.LIZJ, this.LIZ, i2);
                        return;
                    }
                    if (this.LJFF) {
                        this.LJFF = false;
                        return;
                    }
                    InterfaceC2401131IsO interfaceC2401131IsO3 = this.LIZLLL;
                    if (interfaceC2401131IsO3 == null) {
                        return;
                    }
                    interfaceC2401131IsO3.play(this.LIZJ, this.LIZ, i2);
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.adviewcontroller.BaseListFragmentPanelAdInterface
            public final void LJ(int i, long j, String str) {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return;
                }
                interfaceC2401131IsO.destroyBreak(this.LIZJ, this.LIZ, str, j, i);
            }

            @Override // X.InterfaceC21615219bn
            public final void LJIIIIZZ(Context context, Aweme aweme, String str) {
                if (aweme != null && aweme.isAd()) {
                    AwemeRawAdExtensions.LIZIZ(aweme).setPageFrom(str);
                }
                LIZJ(context, aweme);
            }

            @Override // com.ss.android.ugc.aweme.ad.base.adviewcontroller.BaseListFragmentPanelAdInterface
            public final void LJIIL(String str, int i, long j, Aweme aweme) {
                InterfaceC2401131IsO interfaceC2401131IsO = this.LIZLLL;
                if (interfaceC2401131IsO == null) {
                    return;
                }
                interfaceC2401131IsO.changePageBreak(this.LIZJ, this.LIZ, aweme, str, j, i);
            }
        };
    }
}
