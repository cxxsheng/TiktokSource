package com.ss.android.ugc.aweme.discover.mixfeed.ui.cover;

import X.C0Y43;
import X.C0Y4Z;
import X.C0Y9R;
import X.C0YN2;
import X.C0YYD;
import X.C1181120gjT;
import X.C1697760uAl;
import X.C8398039t;
import X.C850700XIr;
import X.C870990XzS;
import X.C888870YnC;
import X.InterfaceC1992507kW;
import Y.ACallableS408S0100000_21;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoViewHolderContentOptimize;
import com.ss.android.ugc.aweme.favorites.ui.DmtTabTextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.view.MusicTimeView;
import com.ss.android.ugc.aweme.search.absettings.SearchPaymentSegmentDistribute;
import com.ss.android.ugc.aweme.search.mob.SearchMobEvent;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PaidCover implements C0Y9R {
    public static final /* synthetic */ int LJIJI = 0;
    public final View LIZ;
    public final Function0<Unit> LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public SmartImageView LJ;
    public DmtTabTextView LJFF;
    public LinearLayout LJI;
    public View LJII;
    public View LJIIIIZZ;
    public DuxTextView LJIIIZ;
    public DuxTextView LJIIJ;
    public DuxTextView LJIIJJI;
    public Function1<? super Integer, Unit> LJIIL;
    public View LJIILIIL;
    public MusicTimeView LJIILJJIL;
    public Aweme LJIILL;
    public C850700XIr LJIILLIIL;
    public Map<String, ? extends Map<String, String>> LJIIZILJ;
    public C870990XzS LJIJ;

    @Override // X.C0Y9R
    public final void LJJJLIIL() {
    }

    public final MusicTimeView LIZLLL() {
        if (this.LJIILJJIL == null) {
            this.LJIILJJIL = (MusicTimeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.ruu);
        }
        return this.LJIILJJIL;
    }

    public final View LJ() {
        if (this.LJIILIIL == null) {
            this.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.oe4);
        }
        return this.LJIILIIL;
    }

    public final void LJFF() {
        SmartImageView smartImageView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[hideCoverExceptMask] ");
        sb.append(LIZJ(this.LJIILL));
        C1181120gjT.LIZ("PaidCover", StringBuilderCache.release(sb));
        C870990XzS c870990XzS = this.LJIJ;
        if (c870990XzS != null && c870990XzS.LJI && (smartImageView = this.LJ) != null) {
            smartImageView.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0072 A[PHI: r2
      0x0072: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:28:0x0070, B:26:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0093 A[PHI: r2
      0x0093: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:28:0x0070, B:30:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0Y43 LIZIZ() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r6.LJIILL
            java.lang.String r3 = ""
            if (r5 == 0) goto La8
            boolean r0 = r5.isSeriesAweme()
            if (r0 == 0) goto L29
            X.0Y43 r4 = new X.0Y43
            java.lang.String r2 = r5.getSeriesId()
            java.lang.String r0 = "getSeriesId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            long r0 = r5.getSeriesCurrentEpisode()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            com.ss.android.ugc.aweme.payment.trackevent.SpuType r0 = com.ss.android.ugc.aweme.payment.trackevent.SpuType.SERIES
            java.lang.String r0 = r0.getValue()
            r4.<init>(r2, r1, r3, r0)
            return r4
        L29:
            boolean r0 = r5.isMixAweme()
            if (r0 == 0) goto L5b
            X.0Y43 r4 = new X.0Y43
            java.lang.String r2 = r5.getMixId()
            java.lang.String r0 = "getMixId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r5.getMixInfo()
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.feed.model.MixStatisStruct r0 = r0.statis
            if (r0 == 0) goto L50
            long r0 = r0.currentEpisode
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L51
        L50:
            r1 = r3
        L51:
            com.ss.android.ugc.aweme.payment.trackevent.SpuType r0 = com.ss.android.ugc.aweme.payment.trackevent.SpuType.MIX
            java.lang.String r0 = r0.getValue()
            r4.<init>(r2, r1, r3, r0)
            return r4
        L5b:
            boolean r0 = r5.isCopyRightLongVideo()
            if (r0 == 0) goto L95
            X.0Y43 r4 = new X.0Y43
            com.ss.ugc.aweme.LVideoBriefStruct r1 = r5.lvideoBrief
            if (r1 == 0) goto L6f
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r1.albumInfo
            if (r0 == 0) goto L6f
            java.lang.String r2 = r0.albumId
            if (r2 != 0) goto L72
        L6f:
            r2 = r3
            if (r1 == 0) goto L93
        L72:
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r1.episodeInfo
            if (r0 == 0) goto L93
            int r0 = r0.seq
        L78:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r5.lvideoBrief
            if (r0 == 0) goto L89
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto L89
            java.lang.String r0 = r0.episodeId
            if (r0 == 0) goto L89
            r3 = r0
        L89:
            com.ss.android.ugc.aweme.payment.trackevent.SpuType r0 = com.ss.android.ugc.aweme.payment.trackevent.SpuType.LVIDEO
            java.lang.String r0 = r0.getValue()
            r4.<init>(r2, r1, r3, r0)
            return r4
        L93:
            r0 = 0
            goto L78
        L95:
            X.0Y43 r4 = new X.0Y43
            java.lang.String r1 = r5.getAid()
            if (r1 != 0) goto L9e
            r1 = r3
        L9e:
            com.ss.android.ugc.aweme.payment.trackevent.SpuType r0 = com.ss.android.ugc.aweme.payment.trackevent.SpuType.AWEME
            java.lang.String r0 = r0.getValue()
            r4.<init>(r1, r3, r3, r0)
            return r4
        La8:
            X.0Y43 r0 = new X.0Y43
            r0.<init>(r3, r3, r3, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.ui.cover.PaidCover.LIZIZ():X.0Y43");
    }

    public final void LJII() {
        String str;
        String str2;
        String aid;
        if (C0Y4Z.LIZJ(this.LJIILL)) {
            C870990XzS c870990XzS = this.LJIJ;
            if (c870990XzS != null && c870990XzS.LJII) {
                str = "trail_end";
            } else {
                str = "on_trail";
            }
            C0Y43 c0y43LIZIZ = LIZIZ();
            boolean zLJI = C1697760uAl.LIZIZ.LJI(this.LJIILL);
            String str3 = ProfileManager.VERSION;
            if (!zLJI) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            if (!C0Y4Z.LIZIZ(this.LJIILL)) {
                str3 = "0";
            }
            SearchMobEvent searchMobEvent = new SearchMobEvent("pay_video_card_click");
            Aweme aweme = this.LJIILL;
            String authorUid = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            searchMobEvent.LJJIJIL(aid);
            Aweme aweme2 = this.LJIILL;
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            }
            searchMobEvent.LJJIFFI(authorUid);
            searchMobEvent.LJJIJIIJI("general_search");
            searchMobEvent.LJJJ("general_search");
            String str4 = c0y43LIZIZ.LIZLLL;
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            searchMobEvent.LJ("spu_type", str4, c8398039t);
            searchMobEvent.LJ("spu_id", c0y43LIZIZ.LIZ, c8398039t);
            searchMobEvent.LJ("episode_rank", c0y43LIZIZ.LIZIZ, c8398039t);
            searchMobEvent.LJ("episode_id", c0y43LIZIZ.LIZJ, c8398039t);
            searchMobEvent.LJ("status", str, c8398039t);
            searchMobEvent.LJ("is_paid", str3, c8398039t);
            searchMobEvent.LJ("is_trailer", str2, c8398039t);
            searchMobEvent.LJ("card_style", "video_card", c8398039t);
            Task.callInBackground(new ACallableS408S0100000_21(searchMobEvent, 5));
        }
    }

    public final void LJIIIIZZ() {
        String str;
        String str2;
        String aid;
        if (C0Y4Z.LIZJ(this.LJIILL)) {
            C870990XzS c870990XzS = this.LJIJ;
            if (c870990XzS != null && c870990XzS.LJII) {
                str = "trail_end";
            } else {
                str = "on_trail";
            }
            C0Y43 c0y43LIZIZ = LIZIZ();
            boolean zLJI = C1697760uAl.LIZIZ.LJI(this.LJIILL);
            String str3 = ProfileManager.VERSION;
            if (!zLJI) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            if (!C0Y4Z.LIZIZ(this.LJIILL)) {
                str3 = "0";
            }
            SearchMobEvent searchMobEvent = new SearchMobEvent("pay_video_card_show");
            Aweme aweme = this.LJIILL;
            String authorUid = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            searchMobEvent.LJJIJIL(aid);
            Aweme aweme2 = this.LJIILL;
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            }
            searchMobEvent.LJJIFFI(authorUid);
            searchMobEvent.LJJIJIIJI("general_search");
            searchMobEvent.LJJJ("general_search");
            String str4 = c0y43LIZIZ.LIZLLL;
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            searchMobEvent.LJ("spu_type", str4, c8398039t);
            searchMobEvent.LJ("spu_id", c0y43LIZIZ.LIZ, c8398039t);
            searchMobEvent.LJ("episode_rank", c0y43LIZIZ.LIZIZ, c8398039t);
            searchMobEvent.LJ("episode_id", c0y43LIZIZ.LIZJ, c8398039t);
            searchMobEvent.LJ("status", str, c8398039t);
            searchMobEvent.LJ("is_paid", str3, c8398039t);
            searchMobEvent.LJ("is_trailer", str2, c8398039t);
            searchMobEvent.LJ("card_style", "video_card", c8398039t);
            Map<String, ? extends Map<String, String>> map = this.LJIIZILJ;
            if (map != null) {
                searchMobEvent.appendExtraParams(map.get("pay_video_card_show"));
            }
            Task.callInBackground(new ACallableS408S0100000_21(searchMobEvent, 6));
        }
    }

    public final void LJI() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SmartImageView smartImageView;
        DmtTabTextView dmtTabTextView;
        LinearLayout linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3;
        Integer numValueOf;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = this.LIZJ;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.e5__res_0x7f0a257a);
        }
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        DuxTextView duxTextView4 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, R.id.fcc);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.b3);
        } else {
            smartImageView = null;
        }
        this.LJ = smartImageView;
        View view = this.LIZLLL;
        if (view != null) {
            dmtTabTextView = (DmtTabTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3t__res_0x7f0ac190);
        } else {
            dmtTabTextView = null;
        }
        this.LJFF = dmtTabTextView;
        View view2 = this.LIZLLL;
        if (view2 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uh5);
        } else {
            linearLayout = null;
        }
        this.LJI = linearLayout;
        View view3 = this.LIZLLL;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._4e__res_0x7f0ac57e);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view4 = this.LIZJ;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.s6k);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view5 = this.LIZJ;
        if (view5 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.r_r_res_0x7f0a78bd);
        } else {
            duxTextView = null;
        }
        this.LJIIIZ = duxTextView;
        View view6 = this.LIZJ;
        if (view6 != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.r_s_res_0x7f0a78be);
        } else {
            duxTextView2 = null;
        }
        this.LJIIJ = duxTextView2;
        View view7 = this.LIZJ;
        if (view7 != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.szx);
        } else {
            duxTextView3 = null;
        }
        this.LJIIJJI = duxTextView3;
        this.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.oe4);
        this.LJIILJJIL = (MusicTimeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.ruu);
        boolean zLJ = C0Y4Z.LJ(this.LJIILL);
        boolean zLIZIZ = SearchPaymentSegmentDistribute.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[initViews] unpaidPreviewVideo:");
        sb.append(zLJ);
        sb.append(" enable:");
        sb.append(zLIZIZ);
        sb.append(" paymentVideoPreviewHelper:");
        C870990XzS c870990XzS = this.LJIJ;
        if (c870990XzS != null) {
            numValueOf = Integer.valueOf(c870990XzS.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        sb.append(LIZJ(this.LJIILL));
        C1181120gjT.LIZ("PaidCover", StringBuilderCache.release(sb));
        if (zLJ && zLIZIZ && this.LJIJ == null) {
            C870990XzS c870990XzS2 = new C870990XzS();
            ALambdaS905S0100000_21 aLambdaS905S0100000_21 = new ALambdaS905S0100000_21(this, 52);
            LinearLayout linearLayout2 = this.LJI;
            DuxTextView duxTextView5 = this.LJIIJ;
            View view8 = this.LJII;
            MusicTimeView musicTimeViewLIZLLL = LIZLLL();
            c870990XzS2.LIZ = linearLayout2;
            if (duxTextView5 != null) {
                C0YN2.LJIIJ(duxTextView5, 4, false, true, true, false);
                duxTextView4 = duxTextView5;
            }
            c870990XzS2.LIZIZ = duxTextView4;
            c870990XzS2.LIZJ = view8;
            c870990XzS2.LIZLLL = aLambdaS905S0100000_21;
            c870990XzS2.LJ = musicTimeViewLIZLLL;
            this.LJIJ = c870990XzS2;
        }
    }

    @Override // X.C0Y9R
    public final void LJJJJZI(Aweme aweme) {
        LIZ(aweme, null);
    }

    @Override // X.C0Y9R
    public final void LJJJJZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[hideCover] ");
        sb.append(LIZJ(this.LJIILL));
        C1181120gjT.LIZ("PaidCover", StringBuilderCache.release(sb));
        View view = this.LIZLLL;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void LJIIIZ(Aweme aweme) {
        RelativeLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C870990XzS c870990XzS = this.LJIJ;
        if (c870990XzS != null) {
            c870990XzS.LIZ(aweme);
        }
        View viewLJ = LJ();
        if (viewLJ != null) {
            viewLJ.setVisibility(0);
        }
        MusicTimeView musicTimeViewLIZLLL = LIZLLL();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (musicTimeViewLIZLLL != null) {
            layoutParams2 = musicTimeViewLIZLLL.getLayoutParams();
        }
        if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.removeRule(21);
            layoutParams.addRule(0, R.id.oe4);
            layoutParams.setMarginEnd(0);
        }
        DuxTextView duxTextView = this.LJIIIZ;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        DuxTextView duxTextView2 = this.LJIIJJI;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(0);
        }
    }

    @Override // X.C0Y9R
    public final void LJJJJLL(boolean z) {
        Aweme aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showCover] ");
        sb.append(LIZJ(this.LJIILL));
        C1181120gjT.LIZ("PaidCover", StringBuilderCache.release(sb));
        if (C0Y4Z.LJFF(this.LJIILL) == 2 || C1697760uAl.LIZIZ.LJIIIZ(this.LJIILL) || ((aweme = this.LJIILL) != null && aweme.isLimitedFreeSeries())) {
            View view = this.LIZLLL;
            if (view != null) {
                view.setVisibility(0);
            }
            LinearLayout linearLayout = this.LJI;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            View view2 = this.LJII;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
    }

    public final String LIZJ(Aweme aweme) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Integer numValueOf5;
        Integer numValueOf6;
        Integer numValueOf7;
        Integer numValueOf8;
        Integer numValueOf9;
        Integer numValueOf10;
        Integer numValueOf11;
        String strLIZ = C0YYD.LIZ(aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(' ');
        sb.append(strLIZ);
        sb.append('\n');
        StringBuilder sb2 = new StringBuilder("coverContainer:");
        View view = this.LIZJ;
        Integer numValueOf12 = null;
        if (view != null) {
            numValueOf = Integer.valueOf(C888870YnC.LIZIZ(view));
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(" coverLayout:");
        View view2 = this.LIZLLL;
        if (view2 != null) {
            numValueOf2 = Integer.valueOf(C888870YnC.LIZIZ(view2));
        } else {
            numValueOf2 = null;
        }
        sb2.append(numValueOf2);
        sb2.append(" coverImage:");
        SmartImageView smartImageView = this.LJ;
        if (smartImageView != null) {
            numValueOf3 = Integer.valueOf(C888870YnC.LIZIZ(smartImageView));
        } else {
            numValueOf3 = null;
        }
        sb2.append(numValueOf3);
        sb2.append(" unPaidMask:");
        DmtTabTextView dmtTabTextView = this.LJFF;
        if (dmtTabTextView != null) {
            numValueOf4 = Integer.valueOf(C888870YnC.LIZIZ(dmtTabTextView));
        } else {
            numValueOf4 = null;
        }
        sb2.append(numValueOf4);
        sb2.append(" previewEndMask:");
        LinearLayout linearLayout = this.LJI;
        if (linearLayout != null) {
            numValueOf5 = Integer.valueOf(C888870YnC.LIZIZ(linearLayout));
        } else {
            numValueOf5 = null;
        }
        sb2.append(numValueOf5);
        sb2.append(" videoGrayMask:");
        View view3 = this.LJII;
        if (view3 != null) {
            numValueOf6 = Integer.valueOf(C888870YnC.LIZIZ(view3));
        } else {
            numValueOf6 = null;
        }
        sb2.append(numValueOf6);
        sb2.append(" payTagLayout:");
        View view4 = this.LJIIIIZZ;
        if (view4 != null) {
            numValueOf7 = Integer.valueOf(C888870YnC.LIZIZ(view4));
        } else {
            numValueOf7 = null;
        }
        sb2.append(numValueOf7);
        sb2.append(" nonPaidTv:");
        DuxTextView duxTextView = this.LJIIIZ;
        if (duxTextView != null) {
            numValueOf8 = Integer.valueOf(C888870YnC.LIZIZ(duxTextView));
        } else {
            numValueOf8 = null;
        }
        sb2.append(numValueOf8);
        sb2.append(" nonPaidPreviewCountDown:");
        DuxTextView duxTextView2 = this.LJIIJ;
        if (duxTextView2 != null) {
            numValueOf9 = Integer.valueOf(C888870YnC.LIZIZ(duxTextView2));
        } else {
            numValueOf9 = null;
        }
        sb2.append(numValueOf9);
        sb2.append(" paidTv:");
        DuxTextView duxTextView3 = this.LJIIJJI;
        if (duxTextView3 != null) {
            numValueOf10 = Integer.valueOf(C888870YnC.LIZIZ(duxTextView3));
        } else {
            numValueOf10 = null;
        }
        sb2.append(numValueOf10);
        sb2.append(" playBtn:");
        View viewLJ = LJ();
        if (viewLJ != null) {
            numValueOf11 = Integer.valueOf(C888870YnC.LIZIZ(viewLJ));
        } else {
            numValueOf11 = null;
        }
        sb2.append(numValueOf11);
        sb2.append(" musicTime:");
        MusicTimeView musicTimeViewLIZLLL = LIZLLL();
        if (musicTimeViewLIZLLL != null) {
            numValueOf12 = Integer.valueOf(C888870YnC.LIZIZ(musicTimeViewLIZLLL));
        }
        sb2.append(numValueOf12);
        sb.append(sb2.toString());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r14, X.C865830Xr8 r15) {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.ui.cover.PaidCover.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, X.0Xr8):void");
    }

    public PaidCover(View view, Function0 function0, View view2, int i) {
        function0 = (i & 2) != 0 ? null : function0;
        view2 = (i & 4) != 0 ? null : view2;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = function0;
        this.LIZJ = view2;
        if (!SearchMixVideoViewHolderContentOptimize.LIZ()) {
            LJI();
        }
    }
}
