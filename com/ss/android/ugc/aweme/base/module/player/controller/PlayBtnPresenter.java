package com.ss.android.ugc.aweme.base.module.player.controller;

import X.C0Y2W;
import X.C1181130gjU;
import X.C1692520u2J;
import X.C21629519e6;
import X.C864440Xot;
import X.C864720XpL;
import X.C865370XqO;
import X.C870700Xyz;
import X.C888870YnC;
import Y.AObjectS159S0100000_21;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchRequestLayoutOptimize;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchIaaIapMusicTimeFixSettings;
import com.ss.android.ugc.aweme.search.performance.InterruptRequestLayoutImageView;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.PlayProgressStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PlayBtnPresenter extends SearchBasePresenter implements View.OnClickListener {
    public ImageView i;
    public ImageView j;
    public ImageView k;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(417));

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS159S0100000_21 f8641m = new AObjectS159S0100000_21(this, 65);

    public final String d0() {
        Integer numValueOf;
        Integer numValueOf2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playBtn:");
        ImageView imageView = this.i;
        Integer numValueOf3 = null;
        if (imageView != null) {
            numValueOf = Integer.valueOf(C888870YnC.LIZIZ(imageView));
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" pauseBtn:");
        ImageView imageView2 = this.j;
        if (imageView2 != null) {
            numValueOf2 = Integer.valueOf(C888870YnC.LIZIZ(imageView2));
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(" loadingBtn:");
        ImageView imageView3 = this.k;
        if (imageView3 != null) {
            numValueOf3 = Integer.valueOf(C888870YnC.LIZIZ(imageView3));
        }
        sb.append(numValueOf3);
        return StringBuilderCache.release(sb);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            c0(this, view);
        } else {
            OperateMonitor.onClick(view, PlayBtnPresenter.class.getName());
            c0(this, view);
        }
    }

    public final void e0(boolean z) {
        if (z) {
            ImageView imageView = this.k;
            if (imageView != null && imageView.getVisibility() == 0) {
                return;
            }
            ImageView imageView2 = this.k;
            if (imageView2 != null) {
                imageView2.startAnimation((Animation) this.l.getValue());
            }
            ImageView imageView3 = this.k;
            if (imageView3 == null) {
                return;
            }
            imageView3.setVisibility(0);
            return;
        }
        ImageView imageView4 = this.k;
        if (imageView4 != null && imageView4.getVisibility() == 8) {
            return;
        }
        ImageView imageView5 = this.k;
        if (imageView5 != null) {
            imageView5.clearAnimation();
        }
        ImageView imageView6 = this.k;
        if (imageView6 == null) {
            return;
        }
        imageView6.setVisibility(8);
    }

    public final void LJJLJLI(int i) {
        boolean z;
        Integer numValueOf;
        PlayProgressStruct playProgressStruct;
        Aweme aweme;
        String strLIZ = C0Y2W.LIZ(i);
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && C21629519e6.LJJJIL(aweme)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ImageView imageView = this.i;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.k;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            ImageView imageView3 = this.j;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[updatePlayStatusView] shouldHideVideoUI action:");
            sb.append(strLIZ);
            sb.append(' ');
            sb.append(T(getAweme()));
            C1181130gjU.LIZ("PlayBtnPresenter", StringBuilderCache.release(sb));
            return;
        }
        if (SearchIaaIapMusicTimeFixSettings.LIZ()) {
            C1692520u2J c1692520u2J = C1692520u2J.LIZIZ;
            Aweme aweme2 = getAweme();
            Aweme aweme3 = getAweme();
            if (aweme3 != null && (playProgressStruct = aweme3.playProgress) != null) {
                numValueOf = Integer.valueOf((int) playProgressStruct.playProgress);
            } else {
                numValueOf = null;
            }
            if (c1692520u2J.LJI(aweme2, numValueOf)) {
                ImageView imageView4 = this.i;
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
                e0(false);
                ImageView imageView5 = this.j;
                if (imageView5 != null) {
                    imageView5.setVisibility(8);
                    return;
                }
                return;
            }
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        ImageView imageView6 = this.i;
                        if (imageView6 != null) {
                            imageView6.setVisibility(8);
                        }
                        e0(false);
                        ImageView imageView7 = this.j;
                        if (imageView7 != null) {
                            imageView7.setVisibility(8);
                        }
                    }
                } else {
                    ImageView imageView8 = this.i;
                    if (imageView8 != null) {
                        imageView8.setVisibility(8);
                    }
                    ImageView imageView9 = this.j;
                    if (imageView9 != null) {
                        imageView9.setVisibility(8);
                    }
                    e0(true);
                }
            } else {
                e0(false);
                ImageView imageView10 = this.j;
                if (imageView10 != null) {
                    imageView10.setVisibility(8);
                }
                ImageView imageView11 = this.i;
                if (imageView11 != null) {
                    imageView11.setVisibility(0);
                }
            }
        } else {
            ImageView imageView12 = this.i;
            if (imageView12 != null) {
                imageView12.setVisibility(8);
            }
            e0(false);
            ImageView imageView13 = this.j;
            if (imageView13 != null) {
                imageView13.setVisibility(0);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[updatePlayStatusView] action:");
        sb2.append(strLIZ);
        sb2.append(' ');
        sb2.append(d0());
        sb2.append(' ');
        sb2.append(T(getAweme()));
        C1181130gjU.LIZ("PlayBtnPresenter", StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        boolean z;
        Aweme aweme;
        InterruptRequestLayoutImageView interruptRequestLayoutImageView;
        InterruptRequestLayoutImageView interruptRequestLayoutImageView2;
        InterruptRequestLayoutImageView interruptRequestLayoutImageView3;
        Intrinsics.checkNotNullParameter(model, "model");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onBindSafe] ");
        sb.append(T(model.f8617m));
        C1181130gjU.LIZ("PlayBtnPresenter", StringBuilderCache.release(sb));
        Query queryFind = getQuery().find(R.id.iv_play);
        queryFind.clickListener(this);
        this.i = (ImageView) queryFind.viewNullable();
        Query queryFind2 = getQuery().find(R.id.naa);
        queryFind2.clickListener(this);
        this.j = (ImageView) queryFind2.viewNullable();
        this.k = (ImageView) getQuery().find(R.id.kf__res_0x7f0a4712).viewNullable();
        if (SearchRequestLayoutOptimize.LIZ()) {
            ImageView imageView = this.i;
            if ((imageView instanceof InterruptRequestLayoutImageView) && (interruptRequestLayoutImageView3 = (InterruptRequestLayoutImageView) imageView) != null) {
                interruptRequestLayoutImageView3.setShouldShieldUnnecessaryRequestLayout(true);
            }
            ImageView imageView2 = this.j;
            if ((imageView2 instanceof InterruptRequestLayoutImageView) && (interruptRequestLayoutImageView2 = (InterruptRequestLayoutImageView) imageView2) != null) {
                interruptRequestLayoutImageView2.setShouldShieldUnnecessaryRequestLayout(true);
            }
            ImageView imageView3 = this.k;
            if ((imageView3 instanceof InterruptRequestLayoutImageView) && (interruptRequestLayoutImageView = (InterruptRequestLayoutImageView) imageView3) != null) {
                interruptRequestLayoutImageView.setShouldShieldUnnecessaryRequestLayout(true);
            }
        }
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && C21629519e6.LJJJIL(aweme)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ImageView imageView4 = this.i;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            ImageView imageView5 = this.k;
            if (imageView5 != null) {
                imageView5.setVisibility(8);
            }
            ImageView imageView6 = this.j;
            if (imageView6 != null) {
                imageView6.setVisibility(8);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[resetPlayStatusView] shouldHideVideoUI ");
            sb2.append(T(getAweme()));
            C1181130gjU.LIZ("PlayBtnPresenter", StringBuilderCache.release(sb2));
        } else {
            e0(false);
            ImageView imageView7 = this.j;
            if (imageView7 != null) {
                imageView7.setVisibility(8);
            }
            ImageView imageView8 = this.i;
            if (imageView8 != null) {
                imageView8.setVisibility(0);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[resetPlayStatusView] ");
            sb3.append(d0());
            sb3.append(' ');
            sb3.append(T(getAweme()));
            C1181130gjU.LIZ("PlayBtnPresenter", StringBuilderCache.release(sb3));
        }
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null) {
            c865370XqOU.w.observe(getQContext().lifecycleOwner(), this.f8641m);
            if (SearchIaaIapMusicTimeFixSettings.LIZ()) {
                c865370XqOU.K.observe(getQContext().lifecycleOwner(), new AObjectS159S0100000_21(this, 63));
                c865370XqOU.L.observe(getQContext().lifecycleOwner(), new AObjectS159S0100000_21(this, 64));
            }
        }
        View view = getView();
        if (view != null) {
            Lazy lazy = SearchTools.LIZ;
            view.setTranslationY(0.0f * SearchDensityTool.LIZIZ());
        }
        SearchCardParams searchCardParams2 = this.h;
        if (searchCardParams2 != null && searchCardParams2.F) {
            if (view != null) {
                float f = C864440Xot.LJIILLIIL;
                C870700Xyz.LIZJ(view, f, f, 0.0f, 0.0f, 0.0f, 0.0f);
                ImageView imageView9 = this.i;
                float f2 = C864440Xot.LIZLLL;
                float f3 = C864440Xot.LJ;
                C870700Xyz.LIZJ(imageView9, f, f, f2, f2, f3, f3);
                C870700Xyz.LIZJ(this.k, f, f, f3, f3, f3, f3);
                C870700Xyz.LIZJ(this.j, f, f, f2, f2, f3, f3);
            }
        } else if (view != null) {
            float f4 = C864440Xot.LJIJJLI;
            C870700Xyz.LIZJ(view, f4, f4, 0.0f, 0.0f, 0.0f, 0.0f);
            ImageView imageView10 = this.i;
            float f5 = C864440Xot.LJIIIIZZ;
            float f6 = C864440Xot.LIZLLL;
            C870700Xyz.LIZJ(imageView10, f4, f4, f5, f5, f6, f6);
            ImageView imageView11 = this.k;
            float f7 = C864440Xot.LJIIZILJ;
            C870700Xyz.LIZJ(imageView11, f7, f7, f6, f6, f6, f6);
            C870700Xyz.LIZJ(this.j, f4, f4, f5, f5, f6, f6);
        }
        C864720XpL c864720XpL = model.f8615J;
        if (c864720XpL != null) {
            c864720XpL.LIZLLL(getView());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c0(final com.ss.android.ugc.aweme.base.module.player.controller.PlayBtnPresenter r9, android.view.View r10) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.player.controller.PlayBtnPresenter.c0(com.ss.android.ugc.aweme.base.module.player.controller.PlayBtnPresenter, android.view.View):void");
    }
}
