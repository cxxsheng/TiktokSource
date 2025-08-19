package com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base;

import X.C1001630c3y;
import X.C1022180cb7;
import X.C1D5G;
import X.C972830bJW;
import X.InterfaceC1005100c9Z;
import Y.AConsumerS110S0100000_23;
import Y.AFunctionS456S0100000_23;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.NearbyTabPopupMenu;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupCloseType;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS148S1100000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyTabPopupMenuManager {
    public static final C972830bJW<NearbyTabPopupMenuManager> LJIJI = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(143));
    public final NearbyPageType LIZ;
    public WeakReference<NearbyTabPopupMenu> LIZIZ;
    public Disposable LIZJ;
    public Disposable LIZLLL;
    public NearbyTabPopupMenuBubbleManager LJ;
    public C1001630c3y LJFF;
    public final Lazy LJI;
    public volatile boolean LJII;
    public Integer LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public Integer LJIIJ;
    public volatile boolean LJIIJJI;
    public Integer LJIIL;
    public volatile boolean LJIILIIL;
    public Integer LJIILJJIL;
    public volatile boolean LJIILL;
    public Boolean LJIILLIIL;
    public volatile boolean LJIIZILJ;
    public Integer LJIJ;

    public final Keva LIZJ() {
        return (Keva) this.LJI.getValue();
    }

    public final Map<String, String> LIZIZ() {
        String str;
        HashMap map = new HashMap();
        if (LJIIIIZZ()) {
            str = "double_arrow";
        } else {
            str = "underline";
        }
        map.put("fresh_tab_icon", str);
        return map;
    }

    public final Observable<NearbyCities> LIZ() {
        Observable<NearbyCities> map = Observable.just(1).map(new AFunctionS456S0100000_23(new ALambdaS907S0100000_23(this, 266), 10)).map(new AFunctionS456S0100000_23(new ALambdaS907S0100000_23(this, 267), 10));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public final boolean LJ() {
        Integer numValueOf;
        Integer num;
        if (this.LIZ != NearbyPageType.TAB_NEARBY) {
            return false;
        }
        if (this.LJIILIIL) {
            num = this.LJIILJJIL;
        } else {
            if (LIZJ().contains("dual_card_style")) {
                numValueOf = Integer.valueOf(LIZJ().getInt("dual_card_style", 0));
            } else {
                numValueOf = null;
            }
            this.LJIILJJIL = numValueOf;
            this.LJIILIIL = true;
            num = this.LJIILJJIL;
        }
        if (num == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final boolean LJFF() {
        Boolean boolValueOf;
        Boolean bool;
        if (this.LIZ != NearbyPageType.TAB_NEARBY) {
            return false;
        }
        if (this.LJIILL) {
            bool = this.LJIILLIIL;
        } else {
            if (LIZJ().contains("dual_dislike_switch")) {
                boolValueOf = Boolean.valueOf(LIZJ().getBoolean("dual_dislike_switch", false));
            } else {
                boolValueOf = null;
            }
            this.LJIILLIIL = boolValueOf;
            this.LJIILL = true;
            bool = this.LJIILLIIL;
        }
        return Intrinsics.areEqual(bool, Boolean.TRUE);
    }

    public final boolean LJI() {
        Integer numValueOf;
        Integer num;
        if (this.LIZ != NearbyPageType.TAB_NEARBY) {
            return false;
        }
        if (this.LJIIJJI) {
            num = this.LJIIL;
        } else {
            if (LIZJ().contains("disable_video_auto_play")) {
                numValueOf = Integer.valueOf(LIZJ().getInt("disable_video_auto_play", 0));
            } else {
                numValueOf = null;
            }
            this.LJIIL = numValueOf;
            this.LJIIJJI = true;
            num = this.LJIIL;
        }
        if (num == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final boolean LJII() {
        Integer numValueOf;
        Integer num;
        if (this.LIZ != NearbyPageType.TAB_NEARBY) {
            return false;
        }
        if (this.LJII) {
            num = this.LJIIIIZZ;
        } else {
            if (LIZJ().contains("dual_opt_ab")) {
                numValueOf = Integer.valueOf(LIZJ().getInt("dual_opt_ab", 0));
            } else {
                numValueOf = null;
            }
            this.LJIIIIZZ = numValueOf;
            this.LJII = true;
            num = this.LJIIIIZZ;
        }
        if (num == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final boolean LJIIIIZZ() {
        Integer numValueOf;
        Integer num;
        if (this.LIZ != NearbyPageType.TAB_NEARBY) {
            return false;
        }
        if (this.LJIIIZ) {
            num = this.LJIIJ;
        } else {
            if (LIZJ().contains("tab_icon_style")) {
                numValueOf = Integer.valueOf(LIZJ().getInt("tab_icon_style", 0));
            } else {
                numValueOf = null;
            }
            this.LJIIJ = numValueOf;
            this.LJIIIZ = true;
            num = this.LJIIJ;
        }
        if (num == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final void LJIIJ() {
        final NearbyTabPopupMenuBubbleManager nearbyTabPopupMenuBubbleManager;
        if (LJII() && (nearbyTabPopupMenuBubbleManager = this.LJ) != null) {
            final ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(this, 274);
            if (NearbyTabPopupMenuBubbleManager.LIZ(null)) {
                C1022180cb7 c1022180cb7 = new C1022180cb7("homepage_nearby", "点击可切换浏览模式", 5);
                c1022180cb7.LIZJ = 5;
                c1022180cb7.LIZLLL = true;
                c1022180cb7.LIZIZ = "nearby_dual_guide_v1_bubble";
                C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                if (mPFHomeTabBubbleAbility != null) {
                    mPFHomeTabBubbleAbility.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.0FSz
                        @Override // X.InterfaceC1005100c9Z
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onDismiss() {
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onFail(String failMessage) {
                            Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onShow() {
                            nearbyTabPopupMenuBubbleManager.LIZIZ();
                            Function0<Unit> function0 = aLambdaS854S0100000_23;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                    });
                }
            }
        }
    }

    public final void LJIIJJI() {
        if (!LJII()) {
            return;
        }
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZJ = LIZ().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(144), 31), new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(145), 31));
    }

    public NearbyTabPopupMenuManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 273));
    }

    public final Observable<NearbyCities> LJIIIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Observable<NearbyCities> map = Observable.just(1).map(new AFunctionS456S0100000_23(new ALambdaS135S1100000_9(this, enterFrom, 6), 10)).map(new AFunctionS456S0100000_23(new ALambdaS907S0100000_23(this, 268), 10));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static void LJIIL(NearbyTabPopupMenuManager nearbyTabPopupMenuManager) {
        if (nearbyTabPopupMenuManager.LJII()) {
            Disposable disposable = nearbyTabPopupMenuManager.LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
            nearbyTabPopupMenuManager.LIZLLL = nearbyTabPopupMenuManager.LIZ().flatMap(new AFunctionS456S0100000_23(new ALambdaS148S1100000_23(nearbyTabPopupMenuManager, "", 6), 10)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(146), 31), new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 31));
        }
    }

    public final void LIZLLL(NearbyTabPopupCloseType closeType, boolean z) {
        WeakReference<NearbyTabPopupMenu> weakReference;
        NearbyTabPopupMenu nearbyTabPopupMenu;
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        if (LJII() && (weakReference = this.LIZIZ) != null && (nearbyTabPopupMenu = weakReference.get()) != null) {
            nearbyTabPopupMenu.LIZ(closeType, z);
        }
    }
}
