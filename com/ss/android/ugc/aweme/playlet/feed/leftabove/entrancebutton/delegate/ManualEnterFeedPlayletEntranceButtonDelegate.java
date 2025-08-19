package com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonType;
import com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate.FeedPlayletEntranceButtonDelegate;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentButtonSwitchConfig;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes19.dex */
public final class ManualEnterFeedPlayletEntranceButtonDelegate extends FeedPlayletEntranceButtonDelegate {
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 279));

    @Override // com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate.FeedPlayletEntranceButtonDelegate, X.AbstractC1106470en4
    public final void LIZLLL(FeedPlayProgressParam param) {
        Aweme aweme;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        Object next;
        EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list2;
        Object next2;
        EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig2;
        QContext qContext;
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        Intrinsics.checkNotNullParameter(param, "param");
        if (this.LJFF == FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState.CURRENT_UNLOCKED && (aweme = this.LIZJ) != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.guidanceButtons) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    EntertainmentButtonInfo entertainmentButtonInfo = (EntertainmentButtonInfo) next;
                    if (entertainmentButtonInfo != null && entertainmentButtonInfo.type == CeButtonType.BUTTON_TYPE_GUIDE_WATCH_ALL.getValue()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            EntertainmentButtonInfo entertainmentButtonInfo2 = (EntertainmentButtonInfo) next;
            if (entertainmentButtonInfo2 != null && (entertainmentButtonSwitchConfig = entertainmentButtonInfo2.guideWatchAllSwitchConfig) != null) {
                if (entertainmentButtonSwitchConfig.timeCountType == 1) {
                    if (param.LJ() < ((Number) this.LJIIJJI.getValue()).longValue()) {
                        return;
                    }
                } else if (entertainmentButtonSwitchConfig.timeCountType != 2 || param.LIZLLL() - param.LJ() > ((Number) this.LJIIJJI.getValue()).longValue()) {
                    return;
                }
                if (this.LJFF == FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState.CURRENT_UNLOCKED) {
                    FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState feedEntranceButtonState = FeedPlayletEntranceButtonDelegate.FeedEntranceButtonState.MANUAL_ENTER;
                    Intrinsics.checkNotNullParameter(feedEntranceButtonState, "<set-?>");
                    this.LJFF = feedEntranceButtonState;
                    LJIIIIZZ();
                    Aweme aweme2 = this.LIZJ;
                    if (aweme2 != null && (entertainmentUIConfig2 = aweme2.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.guidanceButtons) != null) {
                        Iterator<T> it2 = list2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                EntertainmentButtonInfo entertainmentButtonInfo3 = (EntertainmentButtonInfo) next2;
                                if (entertainmentButtonInfo3 != null && entertainmentButtonInfo3.type == CeButtonType.BUTTON_TYPE_GUIDE_WATCH_ALL.getValue()) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        EntertainmentButtonInfo entertainmentButtonInfo4 = (EntertainmentButtonInfo) next2;
                        if (entertainmentButtonInfo4 == null || (entertainmentButtonSwitchConfig2 = entertainmentButtonInfo4.guideWatchAllSwitchConfig) == null || (qContext = this.LIZIZ) == null || (lifecycleOwner = qContext.lifecycleOwner()) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
                            return;
                        }
                        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new ManualEnterFeedPlayletEntranceButtonDelegate$tryMoveToManualEnter$2$1(this, entertainmentButtonSwitchConfig2, null), 3, null);
                    }
                }
            }
        }
    }
}
