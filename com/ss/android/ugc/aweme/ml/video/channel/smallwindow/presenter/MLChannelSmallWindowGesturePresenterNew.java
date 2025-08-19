package com.ss.android.ugc.aweme.ml.video.channel.smallwindow.presenter;

import X.C0YXE;
import X.C1685610trA;
import X.C1B52;
import X.InterfaceC1685250tqa;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.event.VideoJumpClickFrom;
import com.ss.android.ugc.aweme.ml.video.channel.mob.SmallWindowMobHelper;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.smallwindow.presenter.MLChannelSmallWindowGesturePresenterNew;
import com.ss.android.ugc.aweme.ml.video.channel.ui.gesture.MLChannelGestureContainer;
import com.ss.android.ugc.aweme.ml.video.channel.ui.gesture.MLChannelGestureDispatcher;
import com.ss.android.ugc.aweme.ml.video.channel.ui.gesture.strategy.PlayableCardDisallowStrategy;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MLChannelSmallWindowGesturePresenterNew extends MLVideoChannelBaseQPresenter {
    public final Fragment h;
    public final LifecycleOwner i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11349m;
    public boolean n;

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter
    public final void onResume() {
        Y();
    }

    public final C0YXE Z() {
        return (C0YXE) this.k.getValue();
    }

    public final void Y() {
        View viewViewNullable;
        QArchLiveData<Boolean> qArchLiveData;
        Aweme aweme;
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData2;
        MLChannelPlayableCardModel value;
        if (!this.n || (viewViewNullable = getQuery().viewNullable()) == null) {
            return;
        }
        C1B52 c1b52T = T();
        if (c1b52T != null) {
            QUIManager uiManager = getQContext().getUiManager();
            C0YXE c0yxeZ = Z();
            if (c0yxeZ != null && (qArchLiveData2 = c0yxeZ.d) != null && (value = qArchLiveData2.getValue()) != null) {
                aweme = value.a;
            } else {
                aweme = null;
            }
            c1b52T.wM(new C1685610trA(viewViewNullable, uiManager, false, aweme));
        }
        this.n = false;
        C0YXE c0yxeZ2 = Z();
        if (c0yxeZ2 != null && (qArchLiveData = c0yxeZ2.e) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter
    public final void X(MLChannelPlayableCardModel model) {
        MLChannelGestureContainer mLChannelGestureContainer;
        Intrinsics.checkNotNullParameter(model, "model");
        View view = getView();
        if ((view instanceof MLChannelGestureContainer) && (mLChannelGestureContainer = (MLChannelGestureContainer) view) != null) {
            MLChannelGestureDispatcher mLChannelGestureDispatcher = new MLChannelGestureDispatcher();
            ((List) mLChannelGestureDispatcher.LIZ.getValue()).add(new InterfaceC1685250tqa() { // from class: X.0tqS
                @Override // X.InterfaceC1685250tqa
                public final void LIZLLL() {
                    this.LIZ.Y();
                }

                @Override // X.InterfaceC1685250tqa
                public final void LIZJ() {
                    QArchLiveData<MLChannelPlayableCardModel> qArchLiveData;
                    MLChannelPlayableCardModel value;
                    Aweme aweme;
                    Integer value2;
                    QArchLiveData<Boolean> qArchLiveData2;
                    QArchLiveData<Integer> qArchLiveData3;
                    QArchLiveData<MLChannelPlayableCardModel> qArchLiveData4;
                    MLChannelPlayableCardModel value3;
                    MLChannelSmallWindowGesturePresenterNew mLChannelSmallWindowGesturePresenterNew = this.LIZ;
                    C0YXE c0yxeZ = mLChannelSmallWindowGesturePresenterNew.Z();
                    if (c0yxeZ != null && (qArchLiveData = c0yxeZ.d) != null && (value = qArchLiveData.getValue()) != null) {
                        C1B52 c1b52T = mLChannelSmallWindowGesturePresenterNew.T();
                        if (c1b52T != null) {
                            Aweme aweme2 = value.a;
                            Context context = mLChannelSmallWindowGesturePresenterNew.getView().getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            c1b52T.Ej0(new C1688600tvz(aweme2, null, context, VideoJumpClickFrom.CLICK_FROM_SMALL_WINDOW, null, false, null, 228), false);
                        }
                        C0YXE c0yxeZ2 = mLChannelSmallWindowGesturePresenterNew.Z();
                        Boolean value4 = null;
                        if (c0yxeZ2 != null && (qArchLiveData4 = c0yxeZ2.d) != null && (value3 = qArchLiveData4.getValue()) != null) {
                            aweme = value3.a;
                        } else {
                            aweme = null;
                        }
                        C0YXE c0yxeZ3 = mLChannelSmallWindowGesturePresenterNew.Z();
                        if (c0yxeZ3 != null && (qArchLiveData3 = c0yxeZ3.i) != null) {
                            value2 = qArchLiveData3.getValue();
                        } else {
                            value2 = null;
                        }
                        C1686390tsQ c1686390tsQ = (C1686390tsQ) mLChannelSmallWindowGesturePresenterNew.l.getValue();
                        if (c1686390tsQ != null && (qArchLiveData2 = c1686390tsQ.d) != null) {
                            value4 = qArchLiveData2.getValue();
                        }
                        SmallWindowMobHelper.LIZ(aweme, value2, value4);
                    }
                }

                @Override // X.InterfaceC1685250tqa
                public final void LIZ() {
                    C1B52 c1b52T;
                    QArchLiveData<MLChannelPlayableCardModel> qArchLiveData;
                    MLChannelPlayableCardModel value;
                    View view2;
                    DPlayerState playerState;
                    QArchLiveData<Boolean> qArchLiveData2;
                    QArchLiveData<MLChannelPlayableCardModel> qArchLiveData3;
                    MLChannelPlayableCardModel value2;
                    C09DR player;
                    MLChannelSmallWindowGesturePresenterNew mLChannelSmallWindowGesturePresenterNew = this.LIZ;
                    Aweme aweme = null;
                    if (C569300MEj.LIZ((Point) mLChannelSmallWindowGesturePresenterNew.f11349m.getValue())) {
                        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(mLChannelSmallWindowGesturePresenterNew.getQContext().getUiManager());
                        if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
                            playerState = player.getPlayerState();
                        } else {
                            playerState = null;
                        }
                        if (playerState == DPlayerState.STATE_PLAYING) {
                            C1B52 c1b52T2 = mLChannelSmallWindowGesturePresenterNew.T();
                            if (c1b52T2 != null) {
                                View viewViewNullable = mLChannelSmallWindowGesturePresenterNew.getQuery().viewNullable();
                                QUIManager uiManager = mLChannelSmallWindowGesturePresenterNew.getQContext().getUiManager();
                                C0YXE c0yxeZ = mLChannelSmallWindowGesturePresenterNew.Z();
                                if (c0yxeZ != null && (qArchLiveData3 = c0yxeZ.d) != null && (value2 = qArchLiveData3.getValue()) != null) {
                                    aweme = value2.a;
                                }
                                c1b52T2.wM(new C1685610trA(viewViewNullable, uiManager, true, aweme));
                            }
                            mLChannelSmallWindowGesturePresenterNew.n = true;
                            C0YXE c0yxeZ2 = mLChannelSmallWindowGesturePresenterNew.Z();
                            if (c0yxeZ2 != null && (qArchLiveData2 = c0yxeZ2.e) != null) {
                                qArchLiveData2.setValue(Boolean.TRUE);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    Rect rect = new Rect();
                    Rect rect2 = new Rect();
                    Fragment fragment = mLChannelSmallWindowGesturePresenterNew.getQContext().getFragment();
                    if (fragment != null && (view2 = fragment.getView()) != null) {
                        view2.getGlobalVisibleRect(rect);
                    }
                    mLChannelSmallWindowGesturePresenterNew.getView().getGlobalVisibleRect(rect2);
                    View viewViewNullable2 = mLChannelSmallWindowGesturePresenterNew.getQuery().viewNullable();
                    C0YXE c0yxeZ3 = mLChannelSmallWindowGesturePresenterNew.Z();
                    if (c0yxeZ3 != null && (qArchLiveData = c0yxeZ3.d) != null && (value = qArchLiveData.getValue()) != null) {
                        aweme = value.a;
                    }
                    if (viewViewNullable2 == null || aweme == null || (c1b52T = mLChannelSmallWindowGesturePresenterNew.T()) == null) {
                        return;
                    }
                    c1b52T.Ej0(new C2200971AyK(aweme, viewViewNullable2, 0, (Point) mLChannelSmallWindowGesturePresenterNew.f11349m.getValue(), rect, mLChannelSmallWindowGesturePresenterNew.h, rect2, 0, 132), false);
                }

                @Override // X.InterfaceC1685250tqa
                public final void LIZIZ(MotionEvent ev) {
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    MLChannelSmallWindowGesturePresenterNew mLChannelSmallWindowGesturePresenterNew = this.LIZ;
                    mLChannelSmallWindowGesturePresenterNew.getClass();
                    if (ev.getActionMasked() == 0) {
                        ((Point) mLChannelSmallWindowGesturePresenterNew.f11349m.getValue()).x = (int) ev.getRawX();
                        ((Point) mLChannelSmallWindowGesturePresenterNew.f11349m.getValue()).y = (int) ev.getRawY();
                    }
                }
            });
            mLChannelGestureContainer.setDispatcher(mLChannelGestureDispatcher);
            final QUIManager uiManager = getQContext().getUiManager();
            mLChannelGestureContainer.LJIILIIL(1.0f, new PlayableCardDisallowStrategy(uiManager) { // from class: X.0tqT
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(uiManager);
                    Intrinsics.checkNotNullParameter(uiManager, "uiManager");
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLChannelSmallWindowGesturePresenterNew(Fragment fragment, LifecycleOwner lifecycleOwner) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.h = fragment;
        this.i = lifecycleOwner;
        this.j = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 694));
        this.k = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 693));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 692));
        this.f11349m = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(561));
    }
}
