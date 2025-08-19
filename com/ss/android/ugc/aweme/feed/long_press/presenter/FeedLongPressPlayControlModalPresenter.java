package com.ss.android.ugc.aweme.feed.long_press.presenter;

import X.AbstractC21647719h2;
import X.C1077180e1p;
import X.C1091360eOh;
import X.C1656390t62;
import X.C1672560tW7;
import X.C1690690tzM;
import X.C299240BhP;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC1227810hwm;
import X.InterfaceC1659530tB6;
import X.InterfaceC1671360tUB;
import X.InterfaceC1672660tWH;
import X.InterfaceC2060107vQ;
import X.InterfaceC2195308c8;
import X.InterfaceC860503Hs;
import X.InterfaceC861103Hy;
import Y.ACallableS5S2100000_22;
import Y.AUListenerS0S0300001_1;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.IHorizonContext;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.VideoViewHolderRootView;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.speed.LongPressFastSpeedModeSource;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalBottomTipsExp;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalFastSpeedExp;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalHotAreaHeightConfig;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalHotAreaWidthConfig;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalItemsExp;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.gesture.LPModalGestureDetector;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ui.LongPressPlayControlModalUIHelper;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.utils.LongPressPlayModalHelper;
import com.ss.android.ugc.aweme.feed.long_press.presenter.FeedLongPressPlayControlModalPresenter;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfigV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.recommend.IRenameManager;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedLongPressPlayControlModalPresenter extends IExtendBusinessFeedKtAsyncPresenter<InterfaceC1671360tUB, InterfaceC860503Hs> {
    public FeedItemFragmentVM I;

    /* renamed from: J, reason: collision with root package name */
    public IFeedSlidesPhotosVM f9886J;
    public InterfaceC2060107vQ K;
    public Toast N;

    /* renamed from: t, reason: collision with root package name */
    public View f9888t;
    public final Lazy u = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 324));
    public final Lazy v = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 325));
    public final Lazy w = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 327));
    public final Lazy x = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 326));
    public final Lazy y = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 318));
    public final Lazy z = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 314));
    public final Lazy A = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 317));
    public final Lazy B = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 316));
    public final Lazy C = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 315));
    public final Lazy D = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 319));
    public final Lazy E = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 322));
    public final Lazy F = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 321));
    public final C1672560tW7 G = new InterfaceC1672660tWH() { // from class: X.0tW7
        public static final void LIZJ(final FeedLongPressPlayControlModalPresenter feedLongPressPlayControlModalPresenter) {
            C1669580tRJ c1669580tRJH;
            float x;
            float y;
            feedLongPressPlayControlModalPresenter.getClass();
            FragmentActivity activity = feedLongPressPlayControlModalPresenter.getQContext().activity();
            VideoItemParams videoItemParams = feedLongPressPlayControlModalPresenter.LJJIZ();
            MotionEvent motionEvent = feedLongPressPlayControlModalPresenter.LJJL().j;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
            C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            InterfaceC1669560tRH interfaceC1669560tRH = (InterfaceC1669560tRH) C1328480kZ9.LIZ(feedItemFragment).getAbility(InterfaceC1669560tRH.class);
            if (interfaceC1669560tRH != null) {
                c1669580tRJH = interfaceC1669560tRH.h();
            } else {
                c1669580tRJH = null;
            }
            C1671330tU8 c1671330tU8 = C1671330tU8.LIZ;
            Fragment fragment = videoItemParams.fragment;
            C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
            String eventType = videoItemParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            FeedParam feedParamLJJ = videoItemParams.LJJ();
            int iLJI = videoItemParams.LJI();
            Aweme awemeLJJIIJ = videoItemParams.LJJIIJ();
            if (motionEvent != null) {
                x = motionEvent.getX();
                y = motionEvent.getY();
            } else {
                x = 0.0f;
                y = 0.0f;
            }
            C1671340tU9 c1671340tU9 = new C1671340tU9(activity, fragment, c1025120cfr, eventType, feedParamLJJ, "LongPressPlayControlModal", iLJI, awemeLJJIIJ, x, y, c1669580tRJH, 1184);
            c1671330tU8.getClass();
            C1671330tU8.LIZIZ(activity, c1671340tU9);
            int i = LongPressPlayControlModalUIHelper.LIZ;
            Object value = feedLongPressPlayControlModalPresenter.y.getValue();
            if (value != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(value, (Property<Object, Float>) View.TRANSLATION_Y, 0.0f, TypedValue.applyDimension(1, -120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.start();
            }
            View viewLJJLI = feedLongPressPlayControlModalPresenter.LJJLI();
            if (viewLJJLI != null) {
                TimonTransmit.android_view_View_postDelayed(viewLJJLI, new Runnable() { // from class: X.0tWG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        feedLongPressPlayControlModalPresenter.LJJLIIIJLJLI(true);
                    }
                }, 300L);
            }
            feedLongPressPlayControlModalPresenter.LJJJLL();
        }

        @Override // X.InterfaceC1672660tWH
        public final void LIZ(AbstractC1672610tWC finalState) {
            String str;
            String str2;
            String aid;
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            String aid2 = null;
            if (Intrinsics.areEqual(finalState, C1672680tWJ.LIZ)) {
                LIZJ(this.LIZ);
            } else {
                boolean z = true;
                if (finalState instanceof C1672600tWB) {
                    int i = C1672570tW8.LIZ[((C1672600tWB) finalState).LIZ.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                this.LIZ.LJJLIIIJLJLI(false);
                                this.LIZ.LJJJLL();
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            FeedLongPressPlayControlModalPresenter feedLongPressPlayControlModalPresenter = this.LIZ;
                            float f = 2.0f;
                            if (feedLongPressPlayControlModalPresenter.M != 2.0f) {
                                z = false;
                            }
                            if (z) {
                                f = 1.0f;
                                str = "已取消锁定 2 倍速播放";
                                str2 = "middle_long_press_locking_cancel";
                            } else {
                                str = "已锁定，长按上滑恢复 1 倍速";
                                str2 = "middle_long_press_locking";
                            }
                            NextLiveData<Triple<String, String, Float>> nextLiveData = ((C1656390t62) feedLongPressPlayControlModalPresenter.L.getValue()).a;
                            Aweme awemeLJJIJLIJ = feedLongPressPlayControlModalPresenter.LJJIJLIJ();
                            if (awemeLJJIJLIJ != null) {
                                aid = awemeLJJIJLIJ.getAid();
                            } else {
                                aid = null;
                            }
                            nextLiveData.setValue(new Triple<>(aid, feedLongPressPlayControlModalPresenter.h, Float.valueOf(f)));
                            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                            feedPinchService.getSpeedService().LJIILLIIL("middle_long_press_locking");
                            feedPinchService.getSpeedService().LJIJI(LongPressFastSpeedModeSource.LONG_PRESS_PLAY_MODAL, false);
                            feedLongPressPlayControlModalPresenter.LJJLIL(str);
                            C2044507su.LIZ(feedLongPressPlayControlModalPresenter.h, feedLongPressPlayControlModalPresenter.LJJIJLIJ(), f, str2);
                            this.LIZ.LJJLIIIJLJLI(false);
                        }
                    } else {
                        LIZJ(this.LIZ);
                    }
                } else if (finalState instanceof C1672590tWA) {
                    this.LIZ.LJJLIIIJLJLI(false);
                    this.LIZ.LJJJLL();
                    int i2 = C1672570tW8.LIZIZ[((C1672590tWA) finalState).LIZ.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                LongPressPlayModalHelper.LIZLLL(this.LIZ.getQContext().activity(), this.LIZ.LJJIZ(), false);
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            LongPressPlayModalHelper.LIZLLL(this.LIZ.getQContext().activity(), this.LIZ.LJJIZ(), true);
                        }
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onGestureCompleted: ");
            sb.append(finalState);
            sb.append(", [");
            Aweme awemeLJJIJLIJ2 = this.LIZ.LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null) {
                aid2 = awemeLJJIJLIJ2.getAid();
            }
            sb.append(aid2);
            sb.append(']');
            feedCommonLogger.i("LPPlayControlModal", StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC1672660tWH
        public final void LIZIZ(AbstractC1672610tWC newState) {
            boolean z;
            View viewLJJLIIIJILLIZJL;
            View viewLJJLIIIJ;
            LPModalGestureDetector.SwipeDirection swipeDirection;
            String str;
            Drawable drawable;
            Intrinsics.checkNotNullParameter(newState, "newState");
            C1672680tWJ c1672680tWJ = C1672680tWJ.LIZ;
            String aid = null;
            if (!Intrinsics.areEqual(newState, c1672680tWJ)) {
                if (newState instanceof C1672600tWB) {
                    int i = C1672570tW8.LIZ[((C1672600tWB) newState).LIZ.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                TextView textViewLJJJZ = this.LIZ.LJJJZ();
                                if (textViewLJJJZ != null) {
                                    this.LIZ.getClass();
                                    textViewLJJJZ.setText("松手 取消面板");
                                }
                                FeedLongPressPlayControlModalPresenter feedLongPressPlayControlModalPresenter = this.LIZ;
                                feedLongPressPlayControlModalPresenter.LJJLJ(null, feedLongPressPlayControlModalPresenter.LJJLIIIJJI(), false, true);
                                FeedLongPressPlayControlModalPresenter feedLongPressPlayControlModalPresenter2 = this.LIZ;
                                feedLongPressPlayControlModalPresenter2.getClass();
                                int i2 = LongPressPlayControlModalUIHelper.LIZ;
                                LongPressPlayControlModalUIHelper.LJIIJJI(feedLongPressPlayControlModalPresenter2.LJJLI());
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            TextView textViewLJJJZ2 = this.LIZ.LJJJZ();
                            if (textViewLJJJZ2 != null) {
                                textViewLJJJZ2.setText("");
                            }
                            FeedLongPressPlayControlModalPresenter feedLongPressPlayControlModalPresenter3 = this.LIZ;
                            float f = feedLongPressPlayControlModalPresenter3.M;
                            if (f == 2.0f) {
                                str = "松手取消锁定 2 倍速";
                            } else {
                                str = "松手锁定 2 倍速";
                            }
                            if (f == 2.0f) {
                                drawable = ContextCompat.getDrawable(feedLongPressPlayControlModalPresenter3.getQContext().context(), R.drawable.__res_0x7f082e2d);
                            } else {
                                drawable = ContextCompat.getDrawable(feedLongPressPlayControlModalPresenter3.getQContext().context(), R.drawable.__res_0x7f082c68);
                            }
                            feedLongPressPlayControlModalPresenter3.LJJLJ(drawable, str, true, false);
                            FeedLongPressPlayControlModalPresenter feedLongPressPlayControlModalPresenter4 = this.LIZ;
                            feedLongPressPlayControlModalPresenter4.getClass();
                            int i3 = LongPressPlayControlModalUIHelper.LIZ;
                            LongPressPlayControlModalUIHelper.LJIIJJI(feedLongPressPlayControlModalPresenter4.LJJLI());
                        }
                    } else {
                        TextView textViewLJJJZ3 = this.LIZ.LJJJZ();
                        if (textViewLJJJZ3 != null) {
                            this.LIZ.getClass();
                            textViewLJJJZ3.setText("松手 打开面板");
                        }
                        FeedLongPressPlayControlModalPresenter feedLongPressPlayControlModalPresenter5 = this.LIZ;
                        feedLongPressPlayControlModalPresenter5.LJJLJ(null, feedLongPressPlayControlModalPresenter5.LJJLIIIJJI(), false, true);
                    }
                } else if (newState instanceof C1672590tWA) {
                    int i4 = C1672570tW8.LIZIZ[((C1672590tWA) newState).LIZ.ordinal()];
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 == 3) {
                                int i5 = LongPressPlayControlModalUIHelper.LIZ;
                                LongPressPlayControlModalUIHelper.LJIIIIZZ(this.LIZ.LJJIZ(), this.LIZ.LJJLIIIJ(), false, true);
                                LongPressPlayControlModalUIHelper.LJIIJ(this.LIZ.LJJIZ(), this.LIZ.LJJJZ(), false);
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            int i6 = LongPressPlayControlModalUIHelper.LIZ;
                            LongPressPlayControlModalUIHelper.LJIIIIZZ(this.LIZ.LJJIZ(), this.LIZ.LJJLIIIJILLIZJL(), true, true);
                            LongPressPlayControlModalUIHelper.LJIIJ(this.LIZ.LJJIZ(), this.LIZ.LJJJZ(), true);
                        }
                    } else {
                        int i7 = LongPressPlayControlModalUIHelper.LIZ;
                        LongPressPlayControlModalUIHelper.LJIIIIZZ(this.LIZ.LJJIZ(), this.LIZ.LJJLIIIJILLIZJL(), true, false);
                        LongPressPlayControlModalUIHelper.LJIIIIZZ(this.LIZ.LJJIZ(), this.LIZ.LJJLIIIJ(), false, false);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (Intrinsics.areEqual(newState, c1672680tWJ) || ((newState instanceof C1672600tWB) && ((C1672600tWB) newState).LIZ == LPModalGestureDetector.SwipeDirection.NONE)) {
                z = true;
                TextView textViewLJJJZ4 = this.LIZ.LJJJZ();
                if (textViewLJJJZ4 != null) {
                    textViewLJJJZ4.setText("松手 打开面板");
                }
            } else {
                z = false;
            }
            FeedLongPressPlayControlModalPresenter feedLongPressPlayControlModalPresenter6 = this.LIZ;
            feedLongPressPlayControlModalPresenter6.getClass();
            if ((newState instanceof C1672600tWB) && ((swipeDirection = ((C1672600tWB) newState).LIZ) == LPModalGestureDetector.SwipeDirection.NONE || swipeDirection == LPModalGestureDetector.SwipeDirection.UP)) {
                viewLJJLIIIJILLIZJL = feedLongPressPlayControlModalPresenter6.LJJLIIIJILLIZJL();
                viewLJJLIIIJ = feedLongPressPlayControlModalPresenter6.LJJLIIIJ();
            } else {
                viewLJJLIIIJILLIZJL = null;
                viewLJJLIIIJ = null;
            }
            if (z) {
                int i8 = LongPressPlayControlModalUIHelper.LIZ;
                LongPressPlayControlModalUIHelper.LJFF((View) feedLongPressPlayControlModalPresenter6.y.getValue(), true);
                LongPressPlayControlModalUIHelper.LJII(feedLongPressPlayControlModalPresenter6.LJJJZ(), (View) feedLongPressPlayControlModalPresenter6.C.getValue(), (LottieAnimationView) feedLongPressPlayControlModalPresenter6.z.getValue(), viewLJJLIIIJILLIZJL, viewLJJLIIIJ, true);
                LongPressPlayControlModalUIHelper.LIZLLL((LottieAnimationView) feedLongPressPlayControlModalPresenter6.z.getValue(), true);
            } else {
                int i9 = LongPressPlayControlModalUIHelper.LIZ;
                LongPressPlayControlModalUIHelper.LJFF((View) feedLongPressPlayControlModalPresenter6.y.getValue(), false);
                LongPressPlayControlModalUIHelper.LJII(feedLongPressPlayControlModalPresenter6.LJJJZ(), (View) feedLongPressPlayControlModalPresenter6.C.getValue(), (LottieAnimationView) feedLongPressPlayControlModalPresenter6.z.getValue(), viewLJJLIIIJILLIZJL, viewLJJLIIIJ, false);
                LongPressPlayControlModalUIHelper.LIZLLL((LottieAnimationView) feedLongPressPlayControlModalPresenter6.z.getValue(), false);
            }
            FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onGestureStateChanged: ");
            sb.append(newState);
            sb.append(", [");
            Aweme awemeLJJIJLIJ = this.LIZ.LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                aid = awemeLJJIJLIJ.getAid();
            }
            sb.append(aid);
            sb.append(']');
            feedCommonLogger.i("LPPlayControlModal", StringBuilderCache.release(sb));
        }
    };
    public final Lazy H = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 320));
    public final Lazy L = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 323));
    public float M = 1.0f;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f9887O = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(290));

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter
    public final Class<InterfaceC1671360tUB> LJJJJLL() {
        return InterfaceC1671360tUB.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter
    public final Class<InterfaceC860503Hs> LJJJJZ() {
        return InterfaceC860503Hs.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter
    public final InterfaceC861103Hy LJJJJLI() {
        return new InterfaceC1671360tUB() { // from class: X.0tW6
            @Override // X.InterfaceC1671360tUB
            public final boolean LLZZ(String eventType, String requestId) {
                boolean z;
                ImageView imageView;
                ImageView imageView2;
                TextView textView;
                TextView textView2;
                View viewLJJLIIIIJ;
                View viewLJJLIIIIJ2;
                FeedViewPagerContext feedViewPagerContext;
                C1657820t8L c1657820t8LBh0;
                IHorizonContext iHorizonContext;
                HandyViewPager handyViewPager;
                FeedPlayerContext feedPlayerContext;
                InterfaceC1659530tB6 interfaceC1659530tB6;
                FeedPlayerContext feedPlayerContext2;
                TextView textViewLJJJZ;
                View viewLJJLIIIIJ3;
                View viewLJJLIIIIJ4;
                View viewLJJLIIIIJ5;
                View viewLJJLIIIIJ6;
                ImageView imageView3;
                ImageView imageView4;
                View viewLIZIZ;
                TextView textView3;
                View viewLIZIZ2;
                TextView textView4;
                ImageView imageView5;
                ImageView imageView6;
                Integer num;
                String aid;
                float speed;
                View viewLJJLIIIIJ7;
                String aid2;
                MutableLiveData<Pair<String, Boolean>> mutableLiveDataZf0;
                View viewLJJLIIIIJ8;
                ISimPlayer.IVideoInfoProvider videoInfoProvider;
                View viewLJJLIIIIJ9;
                Toast toast;
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                FragmentActivity activity = this.a.getQContext().activity();
                VideoItemParams videoItemParams = this.a.LJJIZ();
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                if (!Intrinsics.areEqual(requestId, "PinchMore") && !FeedPinchService.INSTANCE.getPinchService().isPinchingOrStableView(activity, videoItemParams.getEventType()) && !C13E4.LIZJ(videoItemParams.getAweme(), videoItemParams.getEventType())) {
                    LPPFunctionConfig.LPPFunctionConfigData lPPFunctionConfigData = LPPFunctionConfig.LIZ;
                    String eventType2 = videoItemParams.getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
                    if (LPPFunctionConfig.LIZ(C1091270eOY.LIZIZ(eventType2).LIZIZ())) {
                        FeedLongPressPlayControlModalPresenter feedLongPressPlayControlModalPresenter = this.a;
                        feedLongPressPlayControlModalPresenter.LJJL().b = true;
                        WeakReference<Toast> weakReference = DuxToast.lastShownToast;
                        if (weakReference != null && (toast = weakReference.get()) != null) {
                            toast.cancel();
                        }
                        Toast toast2 = feedLongPressPlayControlModalPresenter.N;
                        if (toast2 != null) {
                            toast2.cancel();
                        }
                        DuxTextView duxTextViewLJJLIIIJJIZ = feedLongPressPlayControlModalPresenter.LJJLIIIJJIZ();
                        if (duxTextViewLJJLIIIJJIZ != null && (viewLJJLIIIIJ9 = FeedLongPressPlayControlModalPresenter.LJJLIIIIJ(duxTextViewLJJLIIIJJIZ)) != null) {
                            viewLJJLIIIIJ9.setVisibility(8);
                        }
                        DuxTextView duxTextViewLJJLIIIJJIZ2 = feedLongPressPlayControlModalPresenter.LJJLIIIJJIZ();
                        String aid3 = null;
                        if (duxTextViewLJJLIIIJJIZ2 != null) {
                            duxTextViewLJJLIIIJJIZ2.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                        }
                        ImageView imageView7 = (ImageView) feedLongPressPlayControlModalPresenter.x.getValue();
                        if (imageView7 != null) {
                            imageView7.setVisibility(8);
                        }
                        feedLongPressPlayControlModalPresenter.LJJL().c = false;
                        if (((Boolean) LongPressPlayControlModalFastSpeedExp.LIZ.getValue()).booleanValue()) {
                            if (!LongPressPlayModalHelper.LIZIZ(feedLongPressPlayControlModalPresenter.getQContext().context(), feedLongPressPlayControlModalPresenter.LJJIZ(), feedLongPressPlayControlModalPresenter.I, feedLongPressPlayControlModalPresenter.f9886J)) {
                                FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                                feedLongPressPlayControlModalPresenter.LJJLIL(feedPinchService.getSpeedService().LJIIZILJ(feedLongPressPlayControlModalPresenter.getQContext().context(), feedLongPressPlayControlModalPresenter.LJJIJLIJ(), feedPinchService.getSpeedService().LJIILJJIL(feedLongPressPlayControlModalPresenter.LJJIZ())));
                            } else {
                                ICastService companion = ICastService.LIZ.getInstance();
                                Aweme awemeLJJIJLIJ = feedLongPressPlayControlModalPresenter.LJJIJLIJ();
                                if (awemeLJJIJLIJ != null) {
                                    aid = awemeLJJIJLIJ.getAid();
                                } else {
                                    aid = null;
                                }
                                if (!companion.LJIIL(aid)) {
                                    C1690690tzM.LIZJ().getClass();
                                    ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
                                    if (iSimPlayerLJI != null && (videoInfoProvider = iSimPlayerLJI.getVideoInfoProvider()) != null) {
                                        speed = videoInfoProvider.getSpeed();
                                    } else {
                                        speed = 1.0f;
                                    }
                                    feedLongPressPlayControlModalPresenter.M = speed;
                                    FeedPinchService feedPinchService2 = FeedPinchService.INSTANCE;
                                    if (Intrinsics.areEqual(feedPinchService2.getSpeedService().LJIIIZ(feedLongPressPlayControlModalPresenter.LJJIJLIJ(), feedLongPressPlayControlModalPresenter.h), "SLIDE")) {
                                        DuxTextView duxTextViewLJJLIIIJJIZ3 = feedLongPressPlayControlModalPresenter.LJJLIIIJJIZ();
                                        if (duxTextViewLJJLIIIJJIZ3 != null && (viewLJJLIIIIJ8 = FeedLongPressPlayControlModalPresenter.LJJLIIIIJ(duxTextViewLJJLIIIJJIZ3)) != null) {
                                            viewLJJLIIIIJ8.setVisibility(0);
                                        }
                                        feedLongPressPlayControlModalPresenter.LJJLJ(null, "快速浏览中", false, false);
                                        int i = LongPressPlayControlModalUIHelper.LIZ;
                                        LongPressPlayControlModalUIHelper.LJIIIZ((LottieAnimationView) feedLongPressPlayControlModalPresenter.x.getValue(), "common_feed_long_press_speed_double_triangle.json");
                                    } else {
                                        DuxTextView duxTextViewLJJLIIIJJIZ4 = feedLongPressPlayControlModalPresenter.LJJLIIIJJIZ();
                                        if (duxTextViewLJJLIIIJJIZ4 != null && (viewLJJLIIIIJ7 = FeedLongPressPlayControlModalPresenter.LJJLIIIIJ(duxTextViewLJJLIIIJJIZ4)) != null) {
                                            viewLJJLIIIIJ7.setVisibility(0);
                                        }
                                        feedLongPressPlayControlModalPresenter.LJJLJ(null, feedLongPressPlayControlModalPresenter.LJJLIIIJJI(), false, false);
                                        feedLongPressPlayControlModalPresenter.LJJL().c = true;
                                        int i2 = LongPressPlayControlModalUIHelper.LIZ;
                                        LongPressPlayControlModalUIHelper.LJIIIZ((LottieAnimationView) feedLongPressPlayControlModalPresenter.x.getValue(), "common_feed_long_press_speed_top_arrow_up.json");
                                    }
                                    if (feedLongPressPlayControlModalPresenter.M != 2.0f) {
                                        Aweme awemeLJJIJLIJ2 = feedLongPressPlayControlModalPresenter.LJJIJLIJ();
                                        if (awemeLJJIJLIJ2 != null) {
                                            aid2 = awemeLJJIJLIJ2.getAid();
                                        } else {
                                            aid2 = null;
                                        }
                                        Triple<String, String, Float> triple = new Triple<>(aid2, feedLongPressPlayControlModalPresenter.h, Float.valueOf(2.0f));
                                        ((C1656390t62) feedLongPressPlayControlModalPresenter.L.getValue()).a.setValue(triple);
                                        feedPinchService2.getSpeedService().LJIILLIIL("middle_long_press");
                                        InterfaceC2060107vQ interfaceC2060107vQ = feedLongPressPlayControlModalPresenter.K;
                                        if (interfaceC2060107vQ != null && (mutableLiveDataZf0 = interfaceC2060107vQ.Zf0()) != null) {
                                            Aweme awemeLJJIJLIJ3 = feedLongPressPlayControlModalPresenter.LJJIJLIJ();
                                            if (awemeLJJIJLIJ3 != null) {
                                                aid3 = awemeLJJIJLIJ3.getAid();
                                            }
                                            mutableLiveDataZf0.setValue(TuplesKt.to(aid3, Boolean.TRUE));
                                        }
                                        feedPinchService2.getSpeedService().LJIJI(LongPressFastSpeedModeSource.LONG_PRESS_PLAY_MODAL, true);
                                        C2044507su.LIZ(feedLongPressPlayControlModalPresenter.h, feedLongPressPlayControlModalPresenter.LJJIJLIJ(), triple.getThird().floatValue(), "middle_long_press");
                                    }
                                }
                            }
                        }
                        int i3 = LongPressPlayControlModalUIHelper.LIZ;
                        View viewLJJLI = feedLongPressPlayControlModalPresenter.LJJLI();
                        final View view = (View) feedLongPressPlayControlModalPresenter.u.getValue();
                        final View view2 = (View) feedLongPressPlayControlModalPresenter.y.getValue();
                        final View viewLJJLIIIJILLIZJL = feedLongPressPlayControlModalPresenter.LJJLIIIJILLIZJL();
                        final View viewLJJLIIIJ = feedLongPressPlayControlModalPresenter.LJJLIIIJ();
                        TextView textViewLJJJZ2 = feedLongPressPlayControlModalPresenter.LJJJZ();
                        View view3 = (View) feedLongPressPlayControlModalPresenter.C.getValue();
                        if (viewLJJLI != null) {
                            viewLJJLI.setAlpha(1.0f);
                        }
                        if (viewLJJLIIIJILLIZJL != null) {
                            View viewLIZIZ3 = LongPressPlayControlModalUIHelper.LIZIZ(viewLJJLIIIJILLIZJL);
                            if (viewLIZIZ3 != null) {
                                viewLIZIZ3.setAlpha(0.0f);
                            }
                            viewLJJLIIIJILLIZJL.setScaleX(1.0f);
                            viewLJJLIIIJILLIZJL.setScaleY(1.0f);
                        }
                        if (viewLJJLIIIJ != null) {
                            View viewLIZIZ4 = LongPressPlayControlModalUIHelper.LIZIZ(viewLJJLIIIJ);
                            if (viewLIZIZ4 != null) {
                                viewLIZIZ4.setAlpha(0.0f);
                            }
                            viewLJJLIIIJ.setScaleX(1.0f);
                            viewLJJLIIIJ.setScaleY(1.0f);
                        }
                        if (textViewLJJJZ2 != null) {
                            textViewLJJJZ2.setTranslationY(0.0f);
                        }
                        if (view3 != null) {
                            view3.setTranslationY(0.0f);
                            view3.setAlpha(1.0f);
                        }
                        if (view2 != null) {
                            view2.setTranslationY(0.0f);
                            view2.setAlpha(0.0f);
                        }
                        final float fApplyDimension = TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, CameraPositionSearchWaitTime.DEFAULT);
                        valueAnimatorOfInt.setDuration(CameraPositionSearchWaitTime.DEFAULT);
                        valueAnimatorOfInt.setInterpolator(LongPressPlayControlModalUIHelper.LIZLLL);
                        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0gIz
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator it) {
                                Integer numValueOf;
                                View viewLIZIZ5;
                                View viewLIZIZ6;
                                View viewLIZIZ7;
                                Intrinsics.checkNotNullParameter(it, "it");
                                float animatedFraction = it.getAnimatedFraction();
                                View view4 = view2;
                                View viewLIZIZ8 = null;
                                if (view4 != null) {
                                    numValueOf = Integer.valueOf(view4.getHeight());
                                } else {
                                    numValueOf = null;
                                }
                                if (C0G0D.LJI(numValueOf) > 0) {
                                    View view5 = view2;
                                    if (view5 != null) {
                                        view5.setAlpha(1.0f);
                                    }
                                    View view6 = view2;
                                    float f = 1 - animatedFraction;
                                    if (view6 != null) {
                                        view6.setTranslationY(f * view6.getHeight());
                                    }
                                }
                                View view7 = viewLJJLIIIJILLIZJL;
                                if (view7 != null) {
                                    viewLIZIZ5 = LongPressPlayControlModalUIHelper.LIZIZ(view7);
                                } else {
                                    viewLIZIZ5 = null;
                                }
                                float f2 = 1 - animatedFraction;
                                float f3 = fApplyDimension;
                                if (viewLIZIZ5 != null) {
                                    viewLIZIZ5.setTranslationY(f3 * f2);
                                }
                                View view8 = viewLJJLIIIJ;
                                if (view8 != null) {
                                    viewLIZIZ8 = LongPressPlayControlModalUIHelper.LIZIZ(view8);
                                }
                                float f4 = fApplyDimension;
                                if (viewLIZIZ8 != null) {
                                    viewLIZIZ8.setTranslationY(f2 * f4);
                                }
                                View view9 = viewLJJLIIIJILLIZJL;
                                if (view9 != null && (viewLIZIZ7 = LongPressPlayControlModalUIHelper.LIZIZ(view9)) != null) {
                                    viewLIZIZ7.setAlpha(animatedFraction * 1.0f);
                                }
                                View view10 = viewLJJLIIIJ;
                                if (view10 != null && (viewLIZIZ6 = LongPressPlayControlModalUIHelper.LIZIZ(view10)) != null) {
                                    viewLIZIZ6.setAlpha(animatedFraction * 1.0f);
                                }
                                View view11 = view;
                                if (view11 != null) {
                                    view11.setAlpha(animatedFraction * 1.0f);
                                }
                            }
                        });
                        Intrinsics.checkNotNull(valueAnimatorOfInt);
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0gJ0
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                View viewLIZIZ5;
                                View viewLIZIZ6;
                                View viewLIZIZ7;
                                View viewLIZIZ8;
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                View view4 = view2;
                                if (view4 != null) {
                                    view4.setAlpha(1.0f);
                                }
                                View view5 = view2;
                                if (view5 != null) {
                                    view5.setTranslationY(0.0f);
                                }
                                View view6 = viewLJJLIIIJILLIZJL;
                                if (view6 != null && (viewLIZIZ8 = LongPressPlayControlModalUIHelper.LIZIZ(view6)) != null) {
                                    viewLIZIZ8.setTranslationY(0.0f);
                                }
                                View view7 = viewLJJLIIIJ;
                                if (view7 != null && (viewLIZIZ7 = LongPressPlayControlModalUIHelper.LIZIZ(view7)) != null) {
                                    viewLIZIZ7.setTranslationY(0.0f);
                                }
                                View view8 = viewLJJLIIIJILLIZJL;
                                if (view8 != null && (viewLIZIZ6 = LongPressPlayControlModalUIHelper.LIZIZ(view8)) != null) {
                                    viewLIZIZ6.setAlpha(1.0f);
                                }
                                View view9 = viewLJJLIIIJ;
                                if (view9 != null && (viewLIZIZ5 = LongPressPlayControlModalUIHelper.LIZIZ(view9)) != null) {
                                    viewLIZIZ5.setAlpha(1.0f);
                                }
                                View view10 = view;
                                if (view10 != null) {
                                    view10.setAlpha(1.0f);
                                }
                            }
                        });
                        valueAnimatorOfInt.start();
                        if (viewLJJLI != null) {
                            viewLJJLI.setVisibility(0);
                        }
                        LongPressPlayControlModalUIHelper.LJIIJJI(viewLJJLI);
                        final LottieAnimationView lottieAnimationView = (LottieAnimationView) feedLongPressPlayControlModalPresenter.z.getValue();
                        if (lottieAnimationView != null) {
                            lottieAnimationView.setVisibility(0);
                            lottieAnimationView.setAlpha(1.0f);
                            lottieAnimationView.setTranslationY(0.0f);
                            lottieAnimationView.setTag(R.id.epd, null);
                            if (lottieAnimationView.getComposition() == null) {
                                lottieAnimationView.setAnimation("common_feed_long_press_play_control_modal_bottom_arrow.json");
                                ((HashSet) lottieAnimationView.i).add(new InterfaceC1672710tWM() { // from class: X.0tWI
                                    @Override // X.InterfaceC1672710tWM
                                    public final void LIZ() {
                                        lottieAnimationView.setProgress(0.5f);
                                    }
                                });
                            } else {
                                lottieAnimationView.setProgress(0.5f);
                            }
                        }
                        LongPressPlayControlModalUIHelper.LJFF((View) feedLongPressPlayControlModalPresenter.y.getValue(), true);
                        VideoItemParams videoItemParams2 = feedLongPressPlayControlModalPresenter.LJJIZ();
                        View viewLJJLI2 = feedLongPressPlayControlModalPresenter.LJJLI();
                        Intrinsics.checkNotNullParameter(videoItemParams2, "videoItemParams");
                        Aweme aweme = videoItemParams2.getAweme();
                        if (aweme != null && (num = aweme.userRecommendStatus) != null && num.intValue() == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (viewLJJLI2 != null) {
                            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJLI2, R.id.p38);
                            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJLI2, R.id.p3__res_0x7f0a6ad0);
                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJLI2, R.id.p3__res_0x7f0a6ace);
                            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJLI2, R.id.p4a);
                        } else {
                            imageView = null;
                            imageView2 = null;
                            textView = null;
                            textView2 = null;
                        }
                        if (z) {
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.__res_0x7f082f4a);
                            }
                            if (imageView2 != null) {
                                imageView2.setImageResource(R.drawable.__res_0x7f082f4a);
                            }
                            if (textView != null) {
                                textView.setText(C2253641D2p.LIZIZ.LJJIJIIJI().LIZJ());
                            }
                            if (textView2 != null) {
                                textView2.setText(C2253641D2p.LIZIZ.LJJIJIIJI().LIZJ());
                            }
                        } else {
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.__res_0x7f082f42);
                            }
                            if (imageView2 != null) {
                                imageView2.setImageResource(R.drawable.__res_0x7f082f42);
                            }
                            if (textView != null) {
                                textView.setText(C2253641D2p.LIZIZ.LJJIJIIJI().LIZ(IRenameManager.RecommendEntranceScene.LONG_PRESS_PANEL));
                            }
                            if (textView2 != null) {
                                textView2.setText(C2253641D2p.LIZIZ.LJJIJIIJI().LIZ(IRenameManager.RecommendEntranceScene.LONG_PRESS_PANEL));
                            }
                        }
                        VideoItemParams videoItemParams3 = feedLongPressPlayControlModalPresenter.LJJIZ();
                        View view4 = (View) feedLongPressPlayControlModalPresenter.B.getValue();
                        View view5 = (View) feedLongPressPlayControlModalPresenter.A.getValue();
                        Intrinsics.checkNotNullParameter(videoItemParams3, "videoItemParams");
                        LPPFunctionConfig.LPPFunctionConfigData lPPFunctionConfigData2 = LPPFunctionConfig.LIZ;
                        String eventType3 = videoItemParams3.getEventType();
                        Intrinsics.checkNotNullExpressionValue(eventType3, "getEventType(...)");
                        if (LPPFunctionConfigV2.LIZ(C1091270eOY.LIZIZ(eventType3).LIZIZ())) {
                            if (view4 != null) {
                                view4.setVisibility(0);
                            }
                            if (view5 != null) {
                                view5.setVisibility(8);
                            }
                        } else {
                            if (view4 != null) {
                                view4.setVisibility(8);
                            }
                            if (view5 != null) {
                                view5.setVisibility(0);
                            }
                        }
                        TextView textViewLJJJZ3 = feedLongPressPlayControlModalPresenter.LJJJZ();
                        if (textViewLJJJZ3 != null) {
                            textViewLJJJZ3.setText("松手 打开面板");
                        }
                        View viewLJJLIIIJILLIZJL2 = feedLongPressPlayControlModalPresenter.LJJLIIIJILLIZJL();
                        View viewLJJLIIIJ2 = feedLongPressPlayControlModalPresenter.LJJLIIIJ();
                        if (viewLJJLIIIJILLIZJL2 != null) {
                            viewLJJLIIIJILLIZJL2.setBackgroundColor(LongPressPlayControlModalUIHelper.LIZIZ);
                        }
                        if (viewLJJLIIIJ2 != null) {
                            viewLJJLIIIJ2.setBackgroundColor(LongPressPlayControlModalUIHelper.LIZIZ);
                        }
                        if (viewLJJLIIIJILLIZJL2 != null) {
                            viewLJJLIIIJILLIZJL2.setScaleX(1.0f);
                        }
                        if (viewLJJLIIIJ2 != null) {
                            viewLJJLIIIJ2.setScaleY(1.0f);
                            viewLJJLIIIJ2.setScaleX(1.0f);
                            viewLJJLIIIJ2.setScaleY(1.0f);
                        }
                        C1672580tW9 c1672580tW9LIZIZ = LongPressPlayControlModalItemsExp.LIZIZ(true);
                        if (c1672580tW9LIZIZ != null) {
                            int i4 = c1672580tW9LIZIZ.LJ;
                            if (viewLJJLIIIJILLIZJL2 != null && (imageView6 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJLIIIJILLIZJL2, R.id.p4m)) != null) {
                                imageView6.setColorFilter(i4);
                            }
                        }
                        C1672580tW9 c1672580tW9LIZIZ2 = LongPressPlayControlModalItemsExp.LIZIZ(false);
                        if (c1672580tW9LIZIZ2 != null) {
                            int i5 = c1672580tW9LIZIZ2.LJ;
                            if (viewLJJLIIIJ2 != null && (imageView5 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJLIIIJ2, R.id.p4i)) != null) {
                                imageView5.setColorFilter(i5);
                            }
                        }
                        if (viewLJJLIIIJILLIZJL2 != null && (viewLIZIZ2 = LongPressPlayControlModalUIHelper.LIZIZ(viewLJJLIIIJILLIZJL2)) != null && (textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.p4n)) != null) {
                            textView4.setText("");
                        }
                        if (viewLJJLIIIJ2 != null && (viewLIZIZ = LongPressPlayControlModalUIHelper.LIZIZ(viewLJJLIIIJ2)) != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.p4j)) != null) {
                            textView3.setText("");
                        }
                        VideoItemParams videoItemParams4 = feedLongPressPlayControlModalPresenter.LJJIZ();
                        View viewLJJLI3 = feedLongPressPlayControlModalPresenter.LJJLI();
                        Intrinsics.checkNotNullParameter(videoItemParams4, "videoItemParams");
                        C1672580tW9 c1672580tW9LIZIZ3 = LongPressPlayControlModalItemsExp.LIZIZ(true);
                        if (c1672580tW9LIZIZ3 != null) {
                            if (viewLJJLI3 != null) {
                                imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJLI3, R.id.p4m);
                            } else {
                                imageView4 = null;
                            }
                            LongPressPlayControlModalUIHelper.LJ(videoItemParams4, imageView4, LongPressPlayControlModalItemsExp.LIZ(true), c1672580tW9LIZIZ3);
                        }
                        C1672580tW9 c1672580tW9LIZIZ4 = LongPressPlayControlModalItemsExp.LIZIZ(false);
                        if (c1672580tW9LIZIZ4 != null) {
                            if (viewLJJLI3 != null) {
                                imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJLI3, R.id.p4i);
                            } else {
                                imageView3 = null;
                            }
                            LongPressPlayControlModalUIHelper.LJ(videoItemParams4, imageView3, LongPressPlayControlModalItemsExp.LIZ(false), c1672580tW9LIZIZ4);
                        }
                        if (LongPressPlayModalHelper.LJ(feedLongPressPlayControlModalPresenter.LJJIZ(), true)) {
                            View viewLJJLIIIJILLIZJL3 = feedLongPressPlayControlModalPresenter.LJJLIIIJILLIZJL();
                            if (viewLJJLIIIJILLIZJL3 != null && (viewLJJLIIIIJ6 = FeedLongPressPlayControlModalPresenter.LJJLIIIIJ(viewLJJLIIIJILLIZJL3)) != null) {
                                viewLJJLIIIIJ6.setVisibility(0);
                            }
                            View viewLJJLIIIJILLIZJL4 = feedLongPressPlayControlModalPresenter.LJJLIIIJILLIZJL();
                            if (viewLJJLIIIJILLIZJL4 != null && (viewLJJLIIIIJ5 = FeedLongPressPlayControlModalPresenter.LJJLIIIIJ(viewLJJLIIIJILLIZJL4)) != null) {
                                viewLJJLIIIIJ5.setAlpha(1.0f);
                            }
                            feedLongPressPlayControlModalPresenter.LJJLIIIJLLLLLLLZ(feedLongPressPlayControlModalPresenter.LJJLIIIJILLIZJL(), true);
                        } else {
                            View viewLJJLIIIJILLIZJL5 = feedLongPressPlayControlModalPresenter.LJJLIIIJILLIZJL();
                            if (viewLJJLIIIJILLIZJL5 != null && (viewLJJLIIIIJ = FeedLongPressPlayControlModalPresenter.LJJLIIIIJ(viewLJJLIIIJILLIZJL5)) != null) {
                                viewLJJLIIIIJ.setVisibility(8);
                            }
                            feedLongPressPlayControlModalPresenter.LJJL().d = null;
                        }
                        if (LongPressPlayModalHelper.LJ(feedLongPressPlayControlModalPresenter.LJJIZ(), false)) {
                            View viewLJJLIIIJ3 = feedLongPressPlayControlModalPresenter.LJJLIIIJ();
                            if (viewLJJLIIIJ3 != null && (viewLJJLIIIIJ4 = FeedLongPressPlayControlModalPresenter.LJJLIIIIJ(viewLJJLIIIJ3)) != null) {
                                viewLJJLIIIIJ4.setVisibility(0);
                            }
                            View viewLJJLIIIJ4 = feedLongPressPlayControlModalPresenter.LJJLIIIJ();
                            if (viewLJJLIIIJ4 != null && (viewLJJLIIIIJ3 = FeedLongPressPlayControlModalPresenter.LJJLIIIIJ(viewLJJLIIIJ4)) != null) {
                                viewLJJLIIIIJ3.setAlpha(1.0f);
                            }
                            feedLongPressPlayControlModalPresenter.LJJLIIIJLLLLLLLZ(feedLongPressPlayControlModalPresenter.LJJLIIIJ(), false);
                        } else {
                            View viewLJJLIIIJ5 = feedLongPressPlayControlModalPresenter.LJJLIIIJ();
                            if (viewLJJLIIIJ5 != null && (viewLJJLIIIIJ2 = FeedLongPressPlayControlModalPresenter.LJJLIIIIJ(viewLJJLIIIJ5)) != null) {
                                viewLJJLIIIIJ2.setVisibility(8);
                            }
                            feedLongPressPlayControlModalPresenter.LJJL().e = null;
                        }
                        if (!((Boolean) LongPressPlayControlModalBottomTipsExp.LIZ.getValue()).booleanValue() && (textViewLJJJZ = feedLongPressPlayControlModalPresenter.LJJJZ()) != null) {
                            textViewLJJJZ.setVisibility(8);
                        }
                        FragmentActivity activity2 = feedLongPressPlayControlModalPresenter.getQContext().activity();
                        String str = feedLongPressPlayControlModalPresenter.h;
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        CleanModeService.INSTANCE.toggleCleanMode(activity2, str, (CleanModeCommand) LongPressPlayControlModalUIHelper.LJFF.getValue());
                        InterfaceC1659530tB6 interfaceC1659530tB62 = feedLongPressPlayControlModalPresenter.LJJIZ().mFeedContext;
                        if (interfaceC1659530tB62 != null && (feedPlayerContext = interfaceC1659530tB62.feedPlayerContext()) != null && feedPlayerContext.LJIJI(feedLongPressPlayControlModalPresenter.LJJIJLIJ()) && (interfaceC1659530tB6 = feedLongPressPlayControlModalPresenter.LJJIZ().mFeedContext) != null && (feedPlayerContext2 = interfaceC1659530tB6.feedPlayerContext()) != null) {
                            feedPlayerContext2.LJJIL(feedLongPressPlayControlModalPresenter.LJJIJLIJ());
                        }
                        DialogShowingManager.Companion.getInstance(feedLongPressPlayControlModalPresenter.getQContext().activity()).setLongPressPlayModalShowing(true);
                        C565630M0g c565630M0g = AbstractC21647719h2.w;
                        FragmentActivity fragmentActivityActivity = feedLongPressPlayControlModalPresenter.getQContext().activity();
                        c565630M0g.getClass();
                        C565630M0g.LIZ(fragmentActivityActivity).Ol1("LPPlayControlModal", false);
                        C788130Up6 c788130Up6 = C788130Up6.LIZ;
                        FragmentActivity fragmentActivityActivity2 = feedLongPressPlayControlModalPresenter.getQContext().activity();
                        Intrinsics.checkNotNull(fragmentActivityActivity2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                        c788130Up6.getClass();
                        InterfaceC1227810hwm interfaceC1227810hwm = (InterfaceC1227810hwm) C788130Up6.LJFF(InterfaceC1227810hwm.class, fragmentActivityActivity2);
                        if (interfaceC1227810hwm != null) {
                            interfaceC1227810hwm.s5(false);
                        }
                        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = feedLongPressPlayControlModalPresenter.f9886J;
                        if (iFeedSlidesPhotosVM != null && (c1657820t8LBh0 = iFeedSlidesPhotosVM.bh0()) != null && (iHorizonContext = (IHorizonContext) c1657820t8LBh0.getValue()) != null && (handyViewPager = iHorizonContext.getHandyViewPager()) != null) {
                            handyViewPager.requestDisallowInterceptTouchEvent(true);
                        }
                        InterfaceC1659530tB6 interfaceC1659530tB63 = feedLongPressPlayControlModalPresenter.LJJIZ().mFeedContext;
                        if (interfaceC1659530tB63 != null && (feedViewPagerContext = interfaceC1659530tB63.feedViewPagerContext()) != null) {
                            feedViewPagerContext.LJIILLIIL(true);
                            return true;
                        }
                        return true;
                    }
                }
                return false;
            }
        };
    }

    public final TextView LJJJZ() {
        return (TextView) this.D.getValue();
    }

    public final LPModalGestureDetector LJJL() {
        return (LPModalGestureDetector) this.H.getValue();
    }

    public final View LJJLIIIJ() {
        return (View) this.F.getValue();
    }

    public final View LJJLIIIJILLIZJL() {
        return (View) this.E.getValue();
    }

    public final DuxTextView LJJLIIIJJIZ() {
        return (DuxTextView) this.w.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        View rootView;
        VideoViewHolderRootView videoViewHolderRootView;
        InterfaceC2195308c8 interfaceC2195308c8 = LJJIZ().mFeedUGView;
        if (interfaceC2195308c8 != null) {
            rootView = interfaceC2195308c8.getRootView();
        } else {
            rootView = null;
        }
        if ((rootView instanceof VideoViewHolderRootView) && (videoViewHolderRootView = (VideoViewHolderRootView) rootView) != null) {
            videoViewHolderRootView.setLongPressPlayControlModalListener(null);
        }
    }

    public final String LJJLIIIJJI() {
        if (Intrinsics.areEqual(FeedPinchService.INSTANCE.getSpeedService().LJIIIZ(LJJIJLIJ(), this.h), "SLIDE")) {
            return "快速浏览中";
        }
        if (this.M == 2.0f) {
            return "上滑取消锁定 2 倍速";
        }
        return "2倍速播放中，上滑锁定";
    }

    public final View LJJLI() {
        ViewStub viewStub;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.f9888t == null) {
            View view = LJJIZ().fragment.getView();
            View view2 = null;
            if (view == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p4o)) == null) {
                View view3 = LJJIZ().fragment.getView();
                if (view3 != null) {
                    viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._4rz_res_0x7f0ac77b);
                } else {
                    viewStub = null;
                }
                View viewLIZJ = C1077180e1p.LIZJ(viewStub);
                if (viewLIZJ != null) {
                    LongPressPlayControlModalUIHelper.LIZJ(viewLIZJ);
                    view2 = viewLIZJ;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = view2;
            }
            this.f9888t = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        return this.f9888t;
    }

    public final void LJJJLL() {
        String aid;
        Float fValueOf;
        String aid2;
        MutableLiveData<Pair<String, Boolean>> mutableLiveDataZf0;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        if (!((Boolean) LongPressPlayControlModalFastSpeedExp.LIZ.getValue()).booleanValue() || !LongPressPlayModalHelper.LIZIZ(getQContext().context(), LJJIZ(), this.I, this.f9886J)) {
            return;
        }
        ICastService companion = ICastService.LIZ.getInstance();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String aid3 = null;
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        if (companion.LJIIL(aid)) {
            return;
        }
        C1690690tzM.LIZJ().getClass();
        ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
        if (iSimPlayerLJI != null && (videoInfoProvider = iSimPlayerLJI.getVideoInfoProvider()) != null) {
            fValueOf = Float.valueOf(videoInfoProvider.getSpeed());
        } else {
            fValueOf = null;
        }
        if (Intrinsics.areEqual(fValueOf, this.M)) {
            return;
        }
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            aid2 = awemeLJJIJLIJ2.getAid();
        } else {
            aid2 = null;
        }
        ((C1656390t62) this.L.getValue()).a.setValue(new Triple<>(aid2, this.h, Float.valueOf(this.M)));
        InterfaceC2060107vQ interfaceC2060107vQ = this.K;
        if (interfaceC2060107vQ != null && (mutableLiveDataZf0 = interfaceC2060107vQ.Zf0()) != null) {
            Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
            if (awemeLJJIJLIJ3 != null) {
                aid3 = awemeLJJIJLIJ3.getAid();
            }
            mutableLiveDataZf0.setValue(TuplesKt.to(aid3, Boolean.FALSE));
        }
        FeedPinchService.INSTANCE.getSpeedService().LJIJI(LongPressFastSpeedModeSource.LONG_PRESS_PLAY_MODAL, false);
    }

    public static View LJJLIIIIJ(View view) {
        ViewParent parent;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof View)) {
            return null;
        }
        return (View) parent;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.I = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.f9886J = PhotosService.LIZIZ.getFeedSlidesPhotosVM(fragment);
        this.K = FeedPinchService.INSTANCE.getSpeedService().LJ(fragment.getActivity(), this.h);
    }

    public final void LJJLIL(CharSequence charSequence) {
        Toast toast;
        Context context = getQContext().context();
        int i = LongPressPlayControlModalUIHelper.LIZ;
        DuxToast.showText(context, charSequence, 48, 0, LongPressPlayControlModalUIHelper.LIZ, -1, 0);
        WeakReference<Toast> weakReference = DuxToast.lastShownToast;
        if (weakReference != null) {
            toast = weakReference.get();
        } else {
            toast = null;
        }
        this.N = toast;
    }

    public final void LJJLIIIJLJLI(boolean z) {
        int i;
        FeedViewPagerContext feedViewPagerContext;
        LJJL().b = false;
        if (z) {
            int i2 = LongPressPlayControlModalUIHelper.LIZ;
            FragmentActivity activity = getQContext().activity();
            VideoItemParams videoItemParams = LJJIZ();
            LJJLI();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
            if (!((C1091360eOh) LPPFunctionConfigV2.LIZIZ.getValue()).LIZIZ()) {
                CleanModeService.INSTANCE.toggleCleanMode(activity, videoItemParams.getEventType(), (CleanModeCommand) LongPressPlayControlModalUIHelper.LJI.getValue());
            }
            i = 0;
        } else {
            int i3 = LongPressPlayControlModalUIHelper.LIZ;
            FragmentActivity activity2 = getQContext().activity();
            String str = this.h;
            Intrinsics.checkNotNullParameter(activity2, "activity");
            CleanModeService.INSTANCE.toggleCleanMode(activity2, str, (CleanModeCommand) LongPressPlayControlModalUIHelper.LJI.getValue());
            String str2 = this.h;
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (str2 != null && awemeLJJIJLIJ != null) {
                Task.call(new ACallableS5S2100000_22(str2, awemeLJJIJLIJ, "close", 0), MobClickHelper.getExecutorService());
            }
            i = CameraPositionSearchWaitTime.DEFAULT;
        }
        final View viewLJJLI = LJJLI();
        Object value = this.u.getValue();
        View viewLJJLIIIIJ = LJJLIIIIJ(LJJLIIIJILLIZJL());
        View viewLJJLIIIIJ2 = LJJLIIIIJ(LJJLIIIJ());
        if (value != null && viewLJJLIIIIJ != null && viewLJJLIIIIJ2 != null) {
            float fApplyDimension = TypedValue.applyDimension(1, -40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i);
            long j = i;
            valueAnimatorOfInt.setDuration(j);
            valueAnimatorOfInt.setInterpolator(LongPressPlayControlModalUIHelper.LIZLLL);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS0S0300001_1(fApplyDimension, viewLJJLIIIIJ, viewLJJLIIIIJ2, viewLJJLI, 1));
            Intrinsics.checkNotNull(valueAnimatorOfInt);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.07v4
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    View view = viewLJJLI;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                }
            });
            valueAnimatorOfInt.start();
            if (viewLJJLI != null) {
                TimonTransmit.android_view_View_postDelayed(viewLJJLI, new Runnable() { // from class: X.0lBp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        viewLJJLI.setVisibility(8);
                    }
                }, j);
            }
        } else if (viewLJJLI != null) {
            viewLJJLI.setVisibility(8);
        }
        DialogShowingManager.Companion.getInstance(getQContext().activity()).setLongPressPlayModalShowing(false);
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        c565630M0g.getClass();
        C565630M0g.LIZ(fragmentActivityActivity).Ol1("LPPlayControlModal", true);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity fragmentActivityActivity2 = getQContext().activity();
        Intrinsics.checkNotNull(fragmentActivityActivity2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        c788130Up6.getClass();
        InterfaceC1227810hwm interfaceC1227810hwm = (InterfaceC1227810hwm) C788130Up6.LJFF(InterfaceC1227810hwm.class, fragmentActivityActivity2);
        if (interfaceC1227810hwm != null) {
            interfaceC1227810hwm.s5(true);
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
        if (interfaceC1659530tB6 != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null) {
            feedViewPagerContext.LJIILLIIL(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        VideoViewHolderRootView videoViewHolderRootView;
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC2195308c8 interfaceC2195308c8 = LJJIZ().mFeedUGView;
        View rootView = null;
        if (interfaceC2195308c8 != null) {
            rootView = interfaceC2195308c8.getRootView();
        }
        if ((rootView instanceof VideoViewHolderRootView) && (videoViewHolderRootView = (VideoViewHolderRootView) rootView) != null) {
            videoViewHolderRootView.setLongPressPlayControlModalListener(LJJL());
        }
    }

    public final void LJJLIIIJLLLLLLLZ(final View view, final boolean z) {
        if (view == null) {
            return;
        }
        if (view.getVisibility() == 0 && view.getMeasuredWidth() == 0) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0tWF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJLIIIJLLLLLLLZ(view, z);
                }
            });
            return;
        }
        if (z) {
            if (LJJL().d == null) {
                LJJL().d = LJJLIIJ(this, view);
                return;
            }
            return;
        }
        if (LJJL().e != null) {
            return;
        }
        LJJL().e = LJJLIIJ(this, view);
    }

    public static final RectF LJJLIIJ(FeedLongPressPlayControlModalPresenter feedLongPressPlayControlModalPresenter, View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        float f = rect.left;
        int height = rect.top + (view.getHeight() / 2);
        feedLongPressPlayControlModalPresenter.getClass();
        Lazy lazy = LongPressPlayControlModalHotAreaHeightConfig.LIZ;
        return new RectF(f, (height - (((Number) lazy.getValue()).intValue() / 2)) - view.getTranslationY(), ((Number) LongPressPlayControlModalHotAreaWidthConfig.LIZ.getValue()).intValue() + f, ((rect.top + (view.getHeight() / 2)) + (((Number) lazy.getValue()).intValue() / 2)) - view.getTranslationY());
    }

    public final void LJJLJ(Drawable drawable, String str, boolean z, boolean z2) {
        int i;
        if (z2) {
            int i2 = LongPressPlayControlModalUIHelper.LIZ;
            LongPressPlayControlModalUIHelper.LJIIIZ((LottieAnimationView) this.x.getValue(), null);
        } else {
            int i3 = LongPressPlayControlModalUIHelper.LIZ;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) this.x.getValue();
            if (lottieAnimationView != null && lottieAnimationView.getVisibility() == 0) {
                lottieAnimationView.cancelAnimation();
                lottieAnimationView.setVisibility(8);
            }
        }
        DuxTextView duxTextViewLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (duxTextViewLJJLIIIJJIZ != null) {
            duxTextViewLJJLIIIJJIZ.setText(str);
        }
        DuxTextView duxTextViewLJJLIIIJJIZ2 = LJJLIIIJJIZ();
        if (duxTextViewLJJLIIIJJIZ2 != null) {
            duxTextViewLJJLIIIJJIZ2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        int iIntValue = -1;
        if (z) {
            i = ViewCompat.MEASURED_STATE_MASK;
        } else {
            i = -1;
        }
        DuxTextView duxTextViewLJJLIIIJJIZ3 = LJJLIIIJJIZ();
        if (duxTextViewLJJLIIIJJIZ3 != null) {
            duxTextViewLJJLIIIJJIZ3.setTextColor(i);
        }
        DuxTextView duxTextViewLJJLIIIJJIZ4 = LJJLIIIJJIZ();
        if (duxTextViewLJJLIIIJJIZ4 != null) {
            duxTextViewLJJLIIIJJIZ4.setSupportCompoundDrawablesTintList(ColorStateList.valueOf(i));
        }
        View view = (View) this.v.getValue();
        if (view != null) {
            if (!z) {
                iIntValue = ((Number) this.f9887O.getValue()).intValue();
            }
            C299240BhP.LJFF(view, Integer.valueOf(iIntValue), Float.valueOf(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }
}
