package com.ss.android.ugc.aweme.feed.quick.common;

import X.C1277010jE8;
import X.C19452010wl;
import X.C818850VxY;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeFeedAnchorEnabledExp;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.poi.model.PoiFeedDouInnerCardConf;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoAbstractNewSyleExperiment;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedRootModuleConfig {
    public final int LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public final boolean LIZLLL;
    public boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final String LJIILL;
    public String LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public boolean LJJII;
    public boolean LJJIII;
    public boolean LJJIIJ;
    public boolean LJJIIJZLJL;
    public boolean LJJIIZ;
    public boolean LJJIIZI;
    public boolean LJJIJ;
    public boolean LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public boolean LJJIJIL;
    public boolean LJJIJL;
    public boolean LJJIJLIJ;
    public boolean LJJIL;
    public boolean LJJIZ;
    public int LJJJ;

    public final void setShowAutoPlayModule(boolean z) {
    }

    public final void setShowDislikeModule(boolean z) {
    }

    public final void setShowVideoRedPackTagModule(boolean z) {
    }

    public final boolean LIZIZ() {
        if (this.LJIILIIL) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        if (!this.LIZLLL && !this.LJIILIIL) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (!this.LIZJ && !this.LJ && !this.LIZLLL && !this.LJFF && !this.LJIILIIL) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        if (!VideoAbstractNewSyleExperiment.LIZ()) {
            if (Intrinsics.areEqual(this.LJIILLIIL, "from_search") || Intrinsics.areEqual(this.LJIILLIIL, "from_search_mix")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZ() {
        Object objInvoke;
        if (NunkiOptAB.LIZ()) {
            Boolean bool = Boolean.FALSE;
            AFLambdaS317S0000000_19 aFLambdaS317S0000000_19 = AFLambdaS317S0000000_19.get$arr$(606);
            Nunki nunki = C818850VxY.LIZ;
            if (nunki.LJIIIIZZ && nunki.LJII) {
                objInvoke = C1277010jE8.LIZIZ(nunki.LIZIZ().LJ("enable_spot_mask_degrade", bool, aFLambdaS317S0000000_19), aFLambdaS317S0000000_19);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                objInvoke = aFLambdaS317S0000000_19.invoke();
            }
            return ((Boolean) objInvoke).booleanValue();
        }
        if (BizDegradeStrategy.LIZ("enable_spot_mask_degrade")) {
            return false;
        }
        return true;
    }

    public final boolean LIZLLL() {
        if (!NunkiOptAB.LIZ() && BizDegradeStrategy.LIZ("enable_feed_anchor_degrade") && ((Set) AwemeFeedAnchorEnabledExp.LIZJ.getValue()).isEmpty()) {
            return false;
        }
        boolean z = this.LIZJ;
        if ((!C19452010wl.LIZIZ.LIZLLL().LJ() && z) || this.LJ || this.LIZLLL || this.LJFF || this.LJIILIIL) {
            return false;
        }
        return true;
    }

    public final boolean LJ() {
        boolean z = this.LIZJ;
        if (C19452010wl.LIZIZ.LIZLLL().LJ()) {
            z = false;
        }
        if (Intrinsics.areEqual(this.LIZIZ, "prop_page") || Intrinsics.areEqual(this.LIZIZ, "single_song") || Intrinsics.areEqual(this.LIZIZ, "mv_page") || this.LJ || z || this.LJI || this.LIZLLL || this.LJFF || this.LJIIIIZZ || this.LJIIIZ || this.LJJIIZI || this.LJIILIIL || this.LJJIIJZLJL || this.LJIIJ || this.LJIIJJI) {
            return false;
        }
        return true;
    }

    public final void setShowAvatarModule(boolean z) {
        this.LJIJ = z;
    }

    public final void setShowCocreatorModule(boolean z) {
        this.LJJIIJ = z;
    }

    public final void setShowCollectModule(boolean z) {
        this.LJIL = z;
    }

    public final void setShowCommentModule(boolean z) {
        this.LJIJJ = z;
    }

    public final void setShowDiggModule(boolean z) {
        this.LJIJI = z;
    }

    public final void setShowFeedTitleModule(boolean z) {
        this.LJJIFFI = z;
    }

    public final void setShowMusicCoverModule(boolean z) {
        this.LJJ = z;
    }

    public final void setShowPhotosLeftGenericModule(boolean z) {
        this.LJJII = z;
    }

    public final void setShowShareModule(boolean z) {
        this.LJIJJLI = z;
    }

    public final void setShowVideoDescModule(boolean z) {
        this.LJJI = z;
    }

    public static boolean LJII(FeedParam feedParam) {
        PoiFeedParam poiFeedParam;
        PoiFeedDouInnerCardConf mTradeInnerCardConf;
        if (feedParam == null || (poiFeedParam = feedParam.getPoiFeedParam()) == null || (mTradeInnerCardConf = poiFeedParam.getMTradeInnerCardConf()) == null || !Intrinsics.areEqual(mTradeInnerCardConf.getCanCloseCard(), Boolean.FALSE)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FeedRootModuleConfig(int i, String str, int i2, String str2, int i3) {
        boolean z;
        String str3 = str2;
        if ((i3 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(i, str, false, false, i2, false, false, false, false, false, false, false, z, (i3 & 131072) != 0 ? null : str3);
    }

    public FeedRootModuleConfig(int i, String eventType, boolean z, boolean z2, int i2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = i;
        this.LIZIZ = eventType;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = i2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = z4;
        this.LJIIJ = z5;
        this.LJIIJJI = z6;
        this.LJIIL = z7;
        this.LJIILIIL = z8;
        this.LJIILJJIL = z9;
        this.LJIILL = str;
        this.LJIJ = z10;
        this.LJIJI = z10;
        this.LJIJJ = z10;
        this.LJIJJLI = z10;
        this.LJIL = z10;
        this.LJJ = z10;
        this.LJJI = z10;
        this.LJJIFFI = z10;
        this.LJJII = z10;
        this.LJJIIJ = true;
        this.LJJIJIIJI = true;
    }
}
