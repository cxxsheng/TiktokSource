package com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate;

import X.C1043940dAD;
import X.C1102770eh6;
import X.C1693080u3D;
import X.InterfaceC790590Ut4;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate.AutoEnterFeedPlayletEntranceButtonDelegate;
import com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate.FeedPlayletEntranceButtonDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentButtonSwitchConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes19.dex */
public final class AutoEnterFeedPlayletEntranceButtonDelegate extends FeedPlayletEntranceButtonDelegate {
    public FragmentManager LJIIL;
    public final C1102770eh6 LJIIJJI = new InterfaceC790590Ut4() { // from class: X.0eh6
        @Override // X.InterfaceC790590Ut4
        public final void LJI(Fragment fragment, FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            if (!(fragment instanceof InterfaceC1056080dTn)) {
                AutoEnterFeedPlayletEntranceButtonDelegate autoEnterFeedPlayletEntranceButtonDelegate = this.a;
                if (autoEnterFeedPlayletEntranceButtonDelegate.LJFF == FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState.AUTO_ENTER) {
                    autoEnterFeedPlayletEntranceButtonDelegate.LJIIJ();
                }
            }
        }
    };
    public final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 275));
    public final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 273));
    public final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 272));

    @Override // com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate.FeedPlayletEntranceButtonDelegate, X.AbstractC1106470en4
    public final void LIZJ() {
        FragmentManager fragmentManager = this.LJIIL;
        if (fragmentManager != null) {
            fragmentManager.removeFragmentOnAttachListener(this.LJIIJJI);
        }
        this.LJIIL = null;
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        super.LIZJ();
    }

    public final void LJIIJ() {
        QContext qContext;
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState feedEntranceButtonState = this.LJFF;
        if (feedEntranceButtonState != FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState.AUTO_ENTER && feedEntranceButtonState != FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState.CURRENT_UNLOCKED) {
            return;
        }
        FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState feedEntranceButtonState2 = FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState.AFTER_AUTO_ENTER;
        Intrinsics.checkNotNullParameter(feedEntranceButtonState2, "<set-?>");
        this.LJFF = feedEntranceButtonState2;
        LJIIIIZZ();
        EntertainmentButtonInfo entertainmentButtonInfoLJI = LJI();
        if (entertainmentButtonInfoLJI == null || (qContext = this.LIZIZ) == null || (lifecycleOwner = qContext.lifecycleOwner()) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AutoEnterFeedPlayletEntranceButtonDelegate$tryMoveToAfterAutoEnter$1$1(this, entertainmentButtonInfoLJI, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate.FeedPlayletEntranceButtonDelegate
    public final void LJIIIZ() {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        if (this.LJFF != FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState.NONE) {
            return;
        }
        if (!C1693080u3D.LJII(this.LIZJ) && !C1693080u3D.LJI(this.LIZJ)) {
            return;
        }
        FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState feedEntranceButtonState = FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState.CURRENT_UNLOCKED;
        Intrinsics.checkNotNullParameter(feedEntranceButtonState, "<set-?>");
        this.LJFF = feedEntranceButtonState;
        EntertainmentButtonInfo entertainmentButtonInfoLJI = LJI();
        if (entertainmentButtonInfoLJI != null) {
            LJIIIIZZ();
            QContext qContext = this.LIZIZ;
            if (qContext == null || (lifecycleOwner = qContext.lifecycleOwner()) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AutoEnterFeedPlayletEntranceButtonDelegate$tryMoveToCurrentUnlocked$1$1(this, entertainmentButtonInfoLJI, null), 3, null);
        }
    }

    @Subscribe
    public final void onCommentDialogEvent(C1043940dAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 1 && this.LJFF == FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState.AUTO_ENTER) {
            LJIIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate.FeedPlayletEntranceButtonDelegate, X.AbstractC1106470en4
    public final void LIZLLL(FeedPlayProgressParam param) {
        long jLongValue;
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        LifecycleOwner lifecycleOwner2;
        LifecycleCoroutineScope lifecycleScope2;
        LifecycleOwner lifecycleOwner3;
        LifecycleCoroutineScope lifecycleScope3;
        Intrinsics.checkNotNullParameter(param, "param");
        EntertainmentButtonInfo entertainmentButtonInfoLJI = LJI();
        if (entertainmentButtonInfoLJI != null) {
            long jLIZLLL = param.LIZLLL() - param.LJ();
            EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig = entertainmentButtonInfoLJI.guideWatchAllSwitchConfig;
            if (entertainmentButtonSwitchConfig != null && entertainmentButtonSwitchConfig.timeCountType == 1) {
                jLongValue = param.LIZLLL() - ((Number) this.LJIILIIL.getValue()).longValue();
            } else {
                jLongValue = ((Number) this.LJIILIIL.getValue()).longValue();
            }
            FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState feedEntranceButtonState = this.LJFF;
            FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState feedEntranceButtonState2 = FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState.CURRENT_UNLOCKED;
            if (feedEntranceButtonState == feedEntranceButtonState2) {
                if (jLIZLLL <= jLongValue && jLIZLLL >= 5000 && feedEntranceButtonState == feedEntranceButtonState2) {
                    FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState feedEntranceButtonState3 = FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState.AUTO_ENTER;
                    Intrinsics.checkNotNullParameter(feedEntranceButtonState3, "<set-?>");
                    this.LJFF = feedEntranceButtonState3;
                    LJIIIIZZ();
                    QContext qContext = this.LIZIZ;
                    if (qContext == null || (lifecycleOwner3 = qContext.lifecycleOwner()) == null || (lifecycleScope3 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner3)) == null) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(lifecycleScope3, null, null, new AutoEnterFeedPlayletEntranceButtonDelegate$tryMoveToAutoEnter$1(this, jLIZLLL, jLongValue, null), 3, null);
                    return;
                }
                return;
            }
            FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState feedEntranceButtonState4 = FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState.AUTO_ENTER;
            if (feedEntranceButtonState != feedEntranceButtonState4 || feedEntranceButtonState != feedEntranceButtonState4) {
                return;
            }
            String str = null;
            if (jLIZLLL > jLongValue) {
                Intrinsics.checkNotNullParameter(feedEntranceButtonState2, "<set-?>");
                this.LJFF = feedEntranceButtonState2;
                EntertainmentButtonInfo entertainmentButtonInfoLJI2 = LJI();
                if (entertainmentButtonInfoLJI2 == null) {
                    return;
                }
                LJIIIIZZ();
                QContext qContext2 = this.LIZIZ;
                if (qContext2 == null || (lifecycleOwner2 = qContext2.lifecycleOwner()) == null || (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2)) == null) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, null, null, new AutoEnterFeedPlayletEntranceButtonDelegate$onAutoEnterProgressChange$1$1(this, entertainmentButtonInfoLJI2, null), 3, null);
                return;
            }
            QContext qContext3 = this.LIZIZ;
            if (qContext3 != null && (lifecycleOwner = qContext3.lifecycleOwner()) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AutoEnterFeedPlayletEntranceButtonDelegate$onAutoEnterProgressChange$2(this, jLIZLLL, jLongValue, null), 3, null);
            }
            if (jLIZLLL >= 500) {
                return;
            }
            EntertainmentButtonInfo entertainmentButtonInfoLJI3 = LJI();
            if (entertainmentButtonInfoLJI3 != null) {
                EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig2 = entertainmentButtonInfoLJI3.guideWatchAllSwitchConfig;
                if (entertainmentButtonSwitchConfig2 != null) {
                    str = entertainmentButtonSwitchConfig2.schema;
                }
                LJ(4, str, true);
            }
            LJII("auto_inner", true);
            LJIIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate.FeedPlayletEntranceButtonDelegate, X.AbstractC1106470en4
    public final void LIZIZ(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LIZIZ(qContext, videoItemParams, aweme);
        FragmentManager supportFragmentManager = qContext.activity().getSupportFragmentManager();
        this.LJIIL = supportFragmentManager;
        if (supportFragmentManager != null) {
            supportFragmentManager.addFragmentOnAttachListener(this.LJIIJJI);
        }
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }
}
