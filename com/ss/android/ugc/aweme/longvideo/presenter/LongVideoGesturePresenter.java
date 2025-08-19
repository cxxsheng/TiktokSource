package com.ss.android.ugc.aweme.longvideo.presenter;

import X.C2297908sg;
import X.C2337408z3;
import X.C2337608z5;
import X.InterfaceC1659530tB6;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import com.ss.android.ugc.aweme.longvideo.presenter.LongVideoGesturePresenter;
import com.ss.android.ugc.aweme.longvideo.ui.LongVideoGestureLayout;
import com.ss.android.ugc.aweme.longvideo.vm.LongVideoFeedItemFragmentVM;
import com.ss.android.ugc.aweme.o.oseekbar.viewmodel.OSeekbarTrackEvent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class LongVideoGesturePresenter extends AbsLVFeedPresenter {
    public int c;
    public LongVideoFeedItemFragmentVM d;
    public ScrollMode b = ScrollMode.NONE;
    public final C2337408z3 e = new C2337608z5() { // from class: X.08z3
        public boolean a;

        @Override // X.C2337608z5
        public final void LIZ() {
            QLiveData<Boolean> qLiveDataYk1;
            NextLiveData<C2337008yz> nextLiveData;
            if (this.a) {
                ALog.i("lv_feed_share_tag", "Gesture: onActionUp");
                LongVideoFeedItemFragmentVM longVideoFeedItemFragmentVM = this.b.d;
                if (longVideoFeedItemFragmentVM != null && (nextLiveData = longVideoFeedItemFragmentVM.d) != null) {
                    C2337008yz c2337008yz = new C2337008yz();
                    c2337008yz.LIZ = OSeekbarTrackEvent.END_TOUCH;
                    nextLiveData.postValue(c2337008yz);
                }
                LongVideoFeedItemFragmentVM longVideoFeedItemFragmentVM2 = this.b.d;
                if (longVideoFeedItemFragmentVM2 != null && (qLiveDataYk1 = longVideoFeedItemFragmentVM2.Yk1()) != null) {
                    qLiveDataYk1.postValue(Boolean.TRUE);
                }
                this.a = false;
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent e) {
            InterfaceC1659530tB6 interfaceC1659530tB6;
            FeedPlayerContext feedPlayerContext;
            Aweme aweme;
            Intrinsics.checkNotNullParameter(e, "e");
            VideoItemParams videoItemParams = this.b.videoItemParams;
            if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                VideoItemParams videoItemParams2 = this.b.videoItemParams;
                if (videoItemParams2 != null) {
                    aweme = videoItemParams2.getAweme();
                } else {
                    aweme = null;
                }
                feedPlayerContext.currentPosition(aweme);
            }
            this.b.b = LongVideoGesturePresenter.ScrollMode.NONE;
            return super.onDown(e);
        }

        @Override // X.C2337608z5
        public void onReceiveTouchEvent(MotionEvent motionEvent) {
            LongVideoFeedItemFragmentVM longVideoFeedItemFragmentVM;
            NextLiveData<C2337708z6> nextLiveData;
            super.onReceiveTouchEvent(motionEvent);
            if ((motionEvent != null && motionEvent.getAction() == 0) || !this.a || (longVideoFeedItemFragmentVM = this.b.d) == null || (nextLiveData = longVideoFeedItemFragmentVM.f) == null) {
                return;
            }
            C2337708z6 c2337708z6 = new C2337708z6(null);
            c2337708z6.LIZ = motionEvent;
            nextLiveData.postValue(c2337708z6);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent e) {
            InterfaceC1659530tB6 interfaceC1659530tB6;
            FeedPlayerContext feedPlayerContext;
            Aweme aweme;
            Intrinsics.checkNotNullParameter(e, "e");
            LongVideoGesturePresenter longVideoGesturePresenter = this.b;
            VideoItemParams videoItemParams = longVideoGesturePresenter.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s-1624311618(...)");
            longVideoGesturePresenter.getClass();
            if (videoItemParams.isFeedLongVideoCardCanOperate) {
                ALog.i("lv_feed_share_tag", "Gesture: onDoubleClick");
                final LongVideoGesturePresenter longVideoGesturePresenter2 = this.b;
                VideoItemParams videoItemParams2 = longVideoGesturePresenter2.videoItemParams;
                if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                    VideoItemParams videoItemParams3 = longVideoGesturePresenter2.videoItemParams;
                    if (videoItemParams3 != null) {
                        aweme = videoItemParams3.getAweme();
                    } else {
                        aweme = null;
                    }
                    feedPlayerContext.LJIILLIIL(aweme, false, true);
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LongVideoGesturePresenter_onDoubleClick");
                transmitHandler.postDelayed(new Runnable() { // from class: X.08NO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FeedPlayerContext feedPlayerContext2;
                        Boolean boolValueOf;
                        InterfaceC1659530tB6 interfaceC1659530tB62 = longVideoGesturePresenter2.videoItemParams.mFeedContext;
                        if (interfaceC1659530tB62 != null && (feedPlayerContext2 = interfaceC1659530tB62.feedPlayerContext()) != null && (boolValueOf = Boolean.valueOf(feedPlayerContext2.LJIJI(longVideoGesturePresenter2.videoItemParams.getAweme()))) != null) {
                            LongVideoGesturePresenter longVideoGesturePresenter3 = longVideoGesturePresenter2;
                            boolValueOf.booleanValue();
                            InterfaceC2230608hp interfaceC2230608hpLIZ = C2297908sg.LIZ(longVideoGesturePresenter3.videoItemParams);
                            if (interfaceC2230608hpLIZ != null) {
                                interfaceC2230608hpLIZ.LIZ(!boolValueOf.booleanValue());
                            }
                        }
                    }
                }, 100L);
            }
            return super.onDoubleTap(e);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent e) {
            QLiveData<Boolean> qLiveDataZk1;
            QLiveData<Boolean> qLiveDataZk12;
            Boolean value;
            QLiveData<Boolean> qLiveDataZk13;
            Intrinsics.checkNotNullParameter(e, "e");
            ALog.i("lv_feed_share_tag", "Gesture: onSingleClick");
            LongVideoGesturePresenter longVideoGesturePresenter = this.b;
            LongVideoFeedItemFragmentVM longVideoFeedItemFragmentVM = longVideoGesturePresenter.d;
            if (longVideoFeedItemFragmentVM != null && (qLiveDataZk12 = longVideoFeedItemFragmentVM.Zk1()) != null && (value = qLiveDataZk12.getValue()) != null) {
                LongVideoFeedItemFragmentVM longVideoFeedItemFragmentVM2 = longVideoGesturePresenter.d;
                if (longVideoFeedItemFragmentVM2 != null && (qLiveDataZk13 = longVideoFeedItemFragmentVM2.Zk1()) != null) {
                    qLiveDataZk13.postValue(Boolean.valueOf(!value.booleanValue()));
                }
            } else {
                LongVideoFeedItemFragmentVM longVideoFeedItemFragmentVM3 = longVideoGesturePresenter.d;
                if (longVideoFeedItemFragmentVM3 != null && (qLiveDataZk1 = longVideoFeedItemFragmentVM3.Zk1()) != null) {
                    qLiveDataZk1.postValue(Boolean.FALSE);
                }
            }
            return super.onSingleTapConfirmed(e);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
            NextLiveData<C2337708z6> nextLiveData;
            NextLiveData<C2337008yz> nextLiveData2;
            QLiveData<Boolean> qLiveDataYk1;
            InterfaceC1659530tB6 interfaceC1659530tB6;
            FeedPlayerContext feedPlayerContext;
            NextLiveData<C1366190lXy> nextLiveData3;
            Intrinsics.checkNotNullParameter(e2, "e2");
            if (motionEvent == null) {
                return super.onScroll(motionEvent, e2, f, f2);
            }
            float rawX = motionEvent.getRawX() - e2.getRawX();
            float rawY = motionEvent.getRawY() - e2.getRawY();
            VideoItemParams videoItemParams = this.b.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s-1624311618(...)");
            if (videoItemParams.isFeedLongVideoCardCanOperate) {
                int i = C2337508z4.LIZ[this.b.b.ordinal()];
                Aweme aweme = null;
                if (i != 1) {
                    if (i == 2) {
                        int screenWidth = UIUtils.getScreenWidth(this.b.getQContext().context());
                        VideoItemParams videoItemParams2 = this.b.videoItemParams;
                        if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                            VideoItemParams videoItemParams3 = this.b.videoItemParams;
                            if (videoItemParams3 != null) {
                                aweme = videoItemParams3.getAweme();
                            }
                            float fMin = Math.min((feedPlayerContext.currentPosition(aweme) / this.b.c) + ((-rawX) / screenWidth), 1.0f);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Gesture: onScrolling, targetRatio: ");
                            sb.append(fMin);
                            ALog.i("lv_feed_share_tag", StringBuilderCache.release(sb));
                            LongVideoFeedItemFragmentVM longVideoFeedItemFragmentVM = this.b.d;
                            if (longVideoFeedItemFragmentVM != null && (nextLiveData3 = longVideoFeedItemFragmentVM.e) != null) {
                                C1366190lXy c1366190lXy = new C1366190lXy();
                                c1366190lXy.LIZ = (int) (fMin * this.b.c);
                                c1366190lXy.LIZIZ = true;
                                nextLiveData3.postValue(c1366190lXy);
                            }
                            return true;
                        }
                        return super.onScroll(motionEvent, e2, f, f2);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                float f3 = 10;
                if (Math.abs(rawX) - Math.abs(rawY) > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) && Math.abs(rawX) > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                    ALog.i("lv_feed_share_tag", "Gesture: onScroll start");
                    LongVideoGesturePresenter longVideoGesturePresenter = this.b;
                    longVideoGesturePresenter.b = LongVideoGesturePresenter.ScrollMode.SELECT;
                    this.a = true;
                    LongVideoFeedItemFragmentVM longVideoFeedItemFragmentVM2 = longVideoGesturePresenter.d;
                    if (longVideoFeedItemFragmentVM2 != null && (qLiveDataYk1 = longVideoFeedItemFragmentVM2.Yk1()) != null) {
                        qLiveDataYk1.postValue(Boolean.FALSE);
                    }
                    LongVideoFeedItemFragmentVM longVideoFeedItemFragmentVM3 = this.b.d;
                    if (longVideoFeedItemFragmentVM3 != null && (nextLiveData2 = longVideoFeedItemFragmentVM3.d) != null) {
                        C2337008yz c2337008yz = new C2337008yz();
                        c2337008yz.LIZ = OSeekbarTrackEvent.START_TOUCH;
                        nextLiveData2.postValue(c2337008yz);
                    }
                    LongVideoFeedItemFragmentVM longVideoFeedItemFragmentVM4 = this.b.d;
                    if (longVideoFeedItemFragmentVM4 != null && (nextLiveData = longVideoFeedItemFragmentVM4.f) != null) {
                        C2337708z6 c2337708z6 = new C2337708z6(null);
                        c2337708z6.LIZ = motionEvent;
                        nextLiveData.postValue(c2337708z6);
                    }
                }
            }
            return super.onScroll(motionEvent, e2, f, f2);
        }
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ScrollMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScrollMode[] $VALUES;
        public static final ScrollMode NONE;
        public static final ScrollMode SELECT;

        public static EnumEntries<ScrollMode> getEntries() {
            return $ENTRIES;
        }

        public static ScrollMode[] values() {
            return (ScrollMode[]) $VALUES.clone();
        }

        static {
            ScrollMode scrollMode = new ScrollMode("NONE", 0);
            NONE = scrollMode;
            ScrollMode scrollMode2 = new ScrollMode("SELECT", 1);
            SELECT = scrollMode2;
            ScrollMode[] scrollModeArr = {scrollMode, scrollMode2};
            $VALUES = scrollModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scrollModeArr);
        }

        public static ScrollMode valueOf(String str) {
            return (ScrollMode) Enum.valueOf(ScrollMode.class, str);
        }

        public ScrollMode(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
    public final void bind(VideoItemParams videoItemParams) {
        int duration;
        Video video;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.videoItemParams = videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
        LongVideoFeedItemFragmentVM longVideoFeedItemFragmentVMLIZIZ = null;
        String aid = null;
        if (interfaceC1659530tB6 != null) {
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            }
            longVideoFeedItemFragmentVMLIZIZ = C2297908sg.LIZIZ(interfaceC1659530tB6, aid);
        }
        this.d = longVideoFeedItemFragmentVMLIZIZ;
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 != null && (video = aweme2.getVideo()) != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        this.c = duration;
        LongVideoGestureLayout longVideoGestureLayout = (LongVideoGestureLayout) getQuery().find(R.id.p_r).view();
        longVideoGestureLayout.setGestureDetector(new GestureDetector(getQContext().context(), this.e));
        longVideoGestureLayout.setGestureListener(this.e);
    }
}
