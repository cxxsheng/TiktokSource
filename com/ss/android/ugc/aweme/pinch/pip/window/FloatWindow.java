package com.ss.android.ugc.aweme.pinch.pip.window;

import X.C0XNL;
import X.C1655700t4v;
import X.C1659760tBT;
import X.C1665990tLW;
import X.C19591011e5;
import X.C21629519e6;
import X.InterfaceC1657860t8P;
import Y.ACListenerS32S0300000_33;
import Y.ACListenerS41S0100000_3;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.floatwindow.NoTouchSeekBar;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FloatWindow extends BaseFloatWindow {
    public WeakReference<NoTouchSeekBar> F;
    public final int G;
    public final ACListenerS41S0100000_3 H;
    public final FloatWindow$backAction$1 I;

    /* renamed from: J, reason: collision with root package name */
    public final ACListenerS32S0300000_33 f11575J;
    public final ACListenerS41S0100000_3 K;
    public final ACListenerS41S0100000_3 L;

    @Override // com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow
    public final void LJII() {
    }

    public final void LJJII() {
        IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
        if (familiarStoryService.LJ()) {
            familiarStoryService.LIZLLL(false);
        }
        InterfaceC1657860t8P storyFeedViewModel = this.c.getStoryFeedViewModel();
        if (storyFeedViewModel != null && storyFeedViewModel.wL()) {
            storyFeedViewModel.s81();
        }
    }

    @Override // com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow
    public final void LJIILL(boolean z) {
        int i;
        View view;
        if (z) {
            i = R.drawable.__res_0x7f081556;
        } else {
            i = R.drawable.__res_0x7f081557;
        }
        WeakReference<View> weakReference = this.q;
        ImageView imageView = null;
        if (weakReference != null && (view = weakReference.get()) != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ep);
        }
        if ((imageView instanceof ImageView) && imageView != null) {
            imageView.setImageResource(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow
    public final View LJIILIIL(Context context) {
        ViewGroup viewGroup;
        int width;
        int height;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d098d, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        this.F = new WeakReference<>(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tav));
        if (viewInflate instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewInflate;
        } else {
            viewGroup = null;
        }
        LJJI(viewGroup, R.id.bl__res_0x7f0a0ecd, this.L);
        LJJI(viewGroup, R.id.jh7, this.K);
        LJJI(viewGroup, R.id.ep, this.f11575J);
        LJJI(viewGroup, R.id.close, this.H);
        LJJI(viewGroup, R.id.anp, this.I);
        Video video = this.d.getVideo();
        if (video != null) {
            width = video.getWidth();
        } else {
            width = 1;
        }
        Video video2 = this.d.getVideo();
        if (video2 != null) {
            height = video2.getHeight();
        } else {
            height = 1;
        }
        if (height < width) {
            LJJIFFI(viewGroup, R.id.bl__res_0x7f0a0ecd, 29, 32);
            LJJIFFI(viewGroup, R.id.jh7, 29, 32);
            LJJIFFI(viewGroup, R.id.ep, 32, 36);
            LJJIFFI(viewGroup, R.id.qhx, 38, null);
            LJJIFFI(viewGroup, R.id.qhy, 38, null);
            LJJIFFI(viewGroup, R.id.qhz, null, 19);
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0110  */
    @Override // com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(boolean r9) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.pip.window.FloatWindow.LJIILLIIL(boolean):void");
    }

    public final void LJJIIJ(int i) {
        Video video;
        String storyWrappedAwemeId;
        SmartImageView smartImageView;
        int i2;
        String str;
        IPinchViewModel pinchViewModel;
        String str2;
        String uid;
        IPinchViewModel pinchViewModel2;
        Video video2;
        Aweme aweme = this.d;
        if (aweme == null) {
            return;
        }
        if (!LJIIL()) {
            if (C21629519e6.LJJJIL(aweme)) {
                LJJIII(i, aweme);
            } else {
                int i3 = i * 1000;
                IPlayerManager playerManager = this.c.getPlayerManager();
                if (playerManager != null && (video2 = this.d.getVideo()) != null) {
                    int duration = video2.getDuration();
                    long currentPosition = playerManager.getCurrentPosition();
                    long j = duration - currentPosition;
                    if (i3 > 0) {
                        if (j >= i3) {
                            playerManager.seek(((currentPosition + r0) * 100.0f) / duration);
                        } else {
                            playerManager.seek(0.0f);
                        }
                    } else if (i3 < 0) {
                        if (currentPosition >= Math.abs(i3)) {
                            playerManager.seek(((currentPosition + i3) * 100.0f) / duration);
                        } else {
                            playerManager.seek(0.0f);
                        }
                    }
                }
            }
        } else if (C21629519e6.LJJJIL(aweme)) {
            LJJIII(i, aweme);
        } else {
            int i4 = i * 1000;
            IPlayerManager playerManager2 = this.c.getPlayerManager();
            if (playerManager2 != null && (video = this.d.getVideo()) != null) {
                int duration2 = video.getDuration();
                int currentPosition2 = (int) playerManager2.getCurrentPosition();
                int i5 = duration2 - currentPosition2;
                if (i4 > 0) {
                    if (i5 >= i4) {
                        playerManager2.seek(((currentPosition2 + i4) * 100.0f) / duration2);
                    } else {
                        LJJII();
                        C1659760tBT feedPIPViewModel = this.c.getFeedPIPViewModel();
                        C1655700t4v c1655700t4v = new C1655700t4v();
                        c1655700t4v.LIZ = 1;
                        c1655700t4v.LIZIZ = this.d.getStoryWrappedAwemeId();
                        feedPIPViewModel.Ig1(c1655700t4v);
                    }
                } else if (i4 < 0) {
                    if (currentPosition2 >= Math.abs(i4)) {
                        playerManager2.seek(((currentPosition2 + i4) * 100.0f) / duration2);
                    } else {
                        List<Aweme> listLJI = LJI();
                        if (listLJI != null && listLJI.indexOf(this.d) == 0) {
                            playerManager2.seek(0.0f);
                        } else {
                            C1659760tBT feedPIPViewModel2 = this.c.getFeedPIPViewModel();
                            C1655700t4v c1655700t4v2 = new C1655700t4v();
                            c1655700t4v2.LIZ = 2;
                            Aweme aweme2 = this.d;
                            if (aweme2 != null) {
                                storyWrappedAwemeId = aweme2.getStoryWrappedAwemeId();
                            } else {
                                storyWrappedAwemeId = null;
                            }
                            c1655700t4v2.LIZIZ = storyWrappedAwemeId;
                            feedPIPViewModel2.Ig1(c1655700t4v2);
                            LJJII();
                            WeakReference<SmartImageView> weakReference = this.p;
                            if (weakReference != null && (smartImageView = weakReference.get()) != null) {
                                C1665990tLW.LIZIZ(smartImageView, AppContextManager.INSTANCE.getApplicationContext());
                            }
                        }
                    }
                }
            }
        }
        FeedFloatWindowConfig feedFloatWindowConfig = this.c;
        if (feedFloatWindowConfig != null && (pinchViewModel2 = feedFloatWindowConfig.getPinchViewModel()) != null && pinchViewModel2.HU0()) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (i > 0) {
            str = "forward";
        } else {
            str = "backward";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        eventMapBuilderNewBuilder.appendParam("is_small_window", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("is_pinch_background", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fast_forward_backward", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pinch.pip.util.FeedPIPMobHelper", "com.ss.android.ugc.aweme.pinch.pip.util.FeedPIPMobHelper", "mobFastForward", "(Ljava/lang/String;I)V", "0");
        FeedFloatWindowConfig feedFloatWindowConfig2 = this.c;
        if (feedFloatWindowConfig2 != null && (pinchViewModel = feedFloatWindowConfig2.getPinchViewModel()) != null && pinchViewModel.HU0()) {
            if (i > 0) {
                str2 = "front";
            } else {
                str2 = "back";
            }
            String eventType = this.c.getEventType();
            String value = this.c.getFeedPIPViewModel().d.getValue();
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", eventType);
            eventMapBuilderNewBuilder2.appendParam("is_small_window", ProfileManager.VERSION);
            if (value == null) {
                value = "switch_to_background";
            }
            eventMapBuilderNewBuilder2.appendParam("small_window_enter_method", value);
            String aid = aweme.getAid();
            String str3 = "";
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder2.appendParam("group_id", aid);
            User author = aweme.getAuthor();
            if (author != null && (uid = author.getUid()) != null) {
                str3 = uid;
            }
            eventMapBuilderNewBuilder2.appendParam("author_id", str3);
            eventMapBuilderNewBuilder2.appendParam("small_window_type", "pinch");
            eventMapBuilderNewBuilder2.appendParam("action_type", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_click_progress_speed", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.pinch.pip.util.FeedPIPMobHelper", "com.ss.android.ugc.aweme.pinch.pip.util.FeedPIPMobHelper", "mobProgressSpeed", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }

    public final void LJJIII(int i, Aweme aweme) {
        float f;
        long currentPosition;
        int i2;
        float f2;
        int i3;
        int i4 = i * 1000;
        IPlayerManager playerManager = this.c.getPlayerManager();
        if (playerManager == null) {
            return;
        }
        long duration = playerManager.getDuration();
        long j = i4;
        long currentPosition2 = playerManager.getCurrentPosition() + j;
        if (currentPosition2 < duration && currentPosition2 >= 0) {
            f = (currentPosition2 * 100.0f) / duration;
        } else {
            f = 0.0f;
        }
        ImageAlbumMusicInfo imageAlbumMusicInfo = aweme.imageAlbumMusicInfo;
        if (imageAlbumMusicInfo != null && imageAlbumMusicInfo.endTime > imageAlbumMusicInfo.beginTime) {
            IPlayerManager playerManager2 = this.c.getPlayerManager();
            int duration2 = 0;
            if (playerManager2 == null) {
                currentPosition = 0;
            } else {
                ImageAlbumMusicInfo imageAlbumMusicInfo2 = aweme.imageAlbumMusicInfo;
                if (imageAlbumMusicInfo2 != null && imageAlbumMusicInfo2.endTime > imageAlbumMusicInfo2.beginTime) {
                    long currentPosition3 = playerManager2.getCurrentPosition();
                    ImageAlbumMusicInfo imageAlbumMusicInfo3 = aweme.imageAlbumMusicInfo;
                    if (imageAlbumMusicInfo3 != null) {
                        i2 = imageAlbumMusicInfo3.beginTime;
                    } else {
                        i2 = 0;
                    }
                    currentPosition = currentPosition3 - i2;
                } else {
                    currentPosition = playerManager2.getCurrentPosition();
                }
            }
            if (C21629519e6.LJJJIL(aweme)) {
                ImageAlbumMusicInfo imageAlbumMusicInfo4 = aweme.imageAlbumMusicInfo;
                if (imageAlbumMusicInfo4 != null && imageAlbumMusicInfo4.endTime > imageAlbumMusicInfo4.beginTime) {
                    if (imageAlbumMusicInfo4 != null) {
                        i3 = imageAlbumMusicInfo4.endTime;
                        duration2 = imageAlbumMusicInfo4.beginTime;
                    } else {
                        i3 = 0;
                    }
                    duration2 = i3 - duration2;
                } else {
                    Music music = aweme.getMusic();
                    if (music != null) {
                        duration2 = music.getDuration();
                    }
                    duration2 *= 1000;
                }
            } else {
                Video video = aweme.getVideo();
                if (video != null) {
                    duration2 = video.getDuration();
                }
            }
            long j2 = currentPosition + j;
            if (j2 < duration2 && j2 >= 0) {
                f2 = j2 + imageAlbumMusicInfo.beginTime;
            } else {
                f2 = imageAlbumMusicInfo.beginTime;
            }
            f = (f2 * 100.0f) / duration;
        }
        playerManager.seek(f);
    }

    public final void LJJI(ViewGroup viewGroup, int i, View.OnClickListener onClickListener) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, onClickListener);
        }
    }

    public final void LJJIFFI(ViewGroup viewGroup, int i, Integer num, Integer num2) {
        ViewGroup.LayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            if (num != null) {
                num.intValue();
                layoutParams.width = (int) UIUtils.dip2Px(this.a, num.intValue() * 1.0f);
            }
            if (num2 != null) {
                num2.intValue();
                layoutParams.height = (int) UIUtils.dip2Px(this.a, num2.intValue() * 1.0f);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.pinch.pip.window.FloatWindow$backAction$1] */
    public FloatWindow(final FragmentActivity activity, Fragment fragment, final FeedFloatWindowConfig config, Aweme curAweme) {
        super(activity, fragment, config, curAweme);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(curAweme, "curAweme");
        this.G = 15;
        this.H = new ACListenerS41S0100000_3(this, 389);
        this.I = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.pinch.pip.window.FloatWindow$backAction$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PendingIntent.CanceledException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, FloatWindow$backAction$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(FloatWindow$backAction$1 floatWindow$backAction$1, View view) throws PendingIntent.CanceledException {
                String simpleName;
                floatWindow$backAction$1.a.LIZLLL();
                C19591011e5.LJ(AppContextManager.INSTANCE.getApplicationContext(), new ALambdaS864S0100000_33(activity, 883));
                FloatWindow floatWindow = floatWindow$backAction$1.a;
                Bundle bundle = new Bundle();
                bundle.putString("close_type", "click_in");
                floatWindow.LJ(bundle);
                String value = config.getFeedPIPViewModel().d.getValue();
                if (value == null) {
                    value = "switch_to_background";
                }
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("small_window_enter_method", value);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("fullscreen_small_window", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.pinch.pip.util.FeedPIPMobHelper", "com.ss.android.ugc.aweme.pinch.pip.util.FeedPIPMobHelper", "enterFloatWinFullScreen", "(Ljava/lang/String;)V", "0");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(floatWindow$backAction$1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.pip.wi.FloatWindow$backAction$1", "com_ss_android_ugc_aweme_pinch_pip_window_FloatWindow$backAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        this.f11575J = new ACListenerS32S0300000_33(this, curAweme, config, 5);
        this.K = new ACListenerS41S0100000_3(this, 390);
        this.L = new ACListenerS41S0100000_3(this, 388);
    }
}
