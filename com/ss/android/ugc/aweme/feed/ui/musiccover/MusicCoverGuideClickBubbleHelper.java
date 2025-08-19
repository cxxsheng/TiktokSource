package com.ss.android.ugc.aweme.feed.ui.musiccover;

import X.C0SHH;
import X.C1347650l44;
import X.C1348180l4v;
import X.C1348190l4w;
import X.C427410Gie;
import X.C951690alQ;
import X.RunnableC1347840l4N;
import X.ViewTreeObserverOnDrawListenerC1348130l4q;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.musiccover.MusicCoverGuideClickBubbleHelper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class MusicCoverGuideClickBubbleHelper {
    public VideoItemParams LIZ;
    public View LIZIZ;
    public ViewTreeObserverOnDrawListenerC1348130l4q LIZJ;
    public RunnableC1347840l4N LIZLLL;
    public Runnable LJ;
    public Runnable LJFF;
    public boolean LJIIIIZZ;
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 247));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 246));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(326));

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("change_music_bubble_show_id_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        Fragment fragment;
        ViewModelProvider viewModelProviderLIZ;
        C1348190l4w c1348190l4w;
        QLiveData<C1348180l4v> qLiveData;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        RunnableC1347840l4N runnableC1347840l4N = this.LIZLLL;
        if (runnableC1347840l4N != null) {
            View view2 = this.LIZIZ;
            if (view2 != null) {
                TimonTransmit.android_view_View_removeCallbacks(view2, runnableC1347840l4N);
            }
            this.LIZLLL = null;
        }
        Runnable runnable = this.LJ;
        if (runnable != null) {
            View view3 = this.LIZIZ;
            if (view3 != null) {
                TimonTransmit.android_view_View_removeCallbacks(view3, runnable);
            }
            this.LJ = null;
        }
        Runnable runnable2 = this.LJFF;
        if (runnable2 != null) {
            View view4 = this.LIZIZ;
            if (view4 != null) {
                TimonTransmit.android_view_View_removeCallbacks(view4, runnable2);
            }
            this.LJFF = null;
        }
        if (this.LIZJ != null && (view = this.LIZIZ) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0l4s
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewTreeObserver viewTreeObserver;
                    View view5 = this.a.LIZIZ;
                    if (view5 != null && (viewTreeObserver = view5.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver, this.a.LIZJ);
                    }
                    this.a.LIZJ = null;
                }
            });
        }
        View view5 = this.LIZIZ;
        if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.rqx)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(Boolean.FALSE);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        if (this.LJIIIIZZ) {
            this.LJIIIIZZ = false;
            VideoItemParams videoItemParams = this.LIZ;
            if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null && (c1348190l4w = (C1348190l4w) viewModelProviderLIZ.get(C1348190l4w.class)) != null && (qLiveData = c1348190l4w.b) != null) {
                qLiveData.postValue(new C1348180l4v(true));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0l4q] */
    public final void LIZLLL() {
        String eventType;
        final View view;
        final DuxPopoverLayout duxPopoverLayout;
        String aid;
        Aweme aweme = (Aweme) this.LJII.getValue();
        if (!MuteModeService.LIZIZ.LIZIZ() && C427410Gie.LIZ()) {
            VideoItemParams videoItemParams = this.LIZ;
            String strRelease = null;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            if (Intrinsics.areEqual(eventType, "personal_homepage")) {
                C1347650l44.LIZ.getClass();
                if (C1347650l44.LIZIZ(aweme)) {
                    if (C0SHH.LIZ() && C1347650l44.LIZJ(aweme)) {
                        return;
                    }
                    if (aweme != null && (aid = aweme.getAid()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(aid);
                        Music music = aweme.getMusic();
                        if (music != null) {
                            strRelease = music.getMid();
                        }
                        sb.append(strRelease);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    String[] stringArray = ((Keva) this.LJIIIZ.getValue()).getStringArray(LIZIZ(), new String[0]);
                    Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                    List list = ArraysKt___ArraysKt.toList(stringArray);
                    if ((C1347650l44.LIZJ(aweme) && list.contains(strRelease)) || (view = this.LIZIZ) == null || (duxPopoverLayout = (DuxPopoverLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rqx)) == null) {
                        return;
                    }
                    this.LIZJ = new ViewTreeObserver.OnDrawListener() { // from class: X.0l4q
                        @Override // android.view.ViewTreeObserver.OnDrawListener
                        public final void onDraw() {
                            String aid2;
                            String mid;
                            Music music2;
                            if (duxPopoverLayout.getHeight() == 0) {
                                duxPopoverLayout.invalidate();
                                return;
                            }
                            Object tag = duxPopoverLayout.getTag();
                            Boolean bool = Boolean.TRUE;
                            if (Intrinsics.areEqual(tag, bool)) {
                                return;
                            }
                            duxPopoverLayout.setTag(bool);
                            DuxPopoverLayout duxPopoverLayout2 = duxPopoverLayout;
                            final View view2 = view;
                            final MusicCoverGuideClickBubbleHelper musicCoverGuideClickBubbleHelper = this;
                            TimonTransmit.android_view_View_post(duxPopoverLayout2, new Runnable() { // from class: X.0l4t
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(view2.getViewTreeObserver(), musicCoverGuideClickBubbleHelper.LIZJ);
                                    musicCoverGuideClickBubbleHelper.LIZJ = null;
                                }
                            });
                            C1347650l44 c1347650l44 = C1347650l44.LIZ;
                            Aweme aweme2 = (Aweme) this.LJII.getValue();
                            c1347650l44.getClass();
                            if (C1347650l44.LIZJ(aweme2)) {
                                Keva keva = (Keva) this.LJIIIZ.getValue();
                                this.getClass();
                                String[] stringArray2 = keva.getStringArray(MusicCoverGuideClickBubbleHelper.LIZIZ(), new String[0]);
                                Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
                                List mutableList = ArraysKt___ArraysKt.toMutableList(stringArray2);
                                Aweme aweme3 = (Aweme) this.LJII.getValue();
                                if (aweme3 != null && (aid2 = aweme3.getAid()) != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(aid2);
                                    Aweme aweme4 = (Aweme) this.LJII.getValue();
                                    if (aweme4 != null && (music2 = aweme4.getMusic()) != null) {
                                        mid = music2.getMid();
                                    } else {
                                        mid = null;
                                    }
                                    sb2.append(mid);
                                    String strRelease2 = StringBuilderCache.release(sb2);
                                    if (strRelease2 != null) {
                                        mutableList.add(strRelease2);
                                    }
                                }
                                Keva keva2 = (Keva) this.LJIIIZ.getValue();
                                this.getClass();
                                keva2.storeStringArray(MusicCoverGuideClickBubbleHelper.LIZIZ(), (String[]) mutableList.toArray(new String[0]));
                            }
                            final MusicCoverGuideClickBubbleHelper musicCoverGuideClickBubbleHelper2 = this;
                            final DuxPopoverLayout duxPopoverLayout3 = duxPopoverLayout;
                            Runnable runnable = new Runnable() { // from class: X.0l4r
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String eventType2;
                                    String aid3;
                                    Fragment fragment;
                                    ViewModelProvider viewModelProviderLIZ;
                                    C1348190l4w c1348190l4w;
                                    QLiveData<C1348180l4v> qLiveData;
                                    musicCoverGuideClickBubbleHelper2.LIZJ(duxPopoverLayout3);
                                    MusicCoverGuideClickBubbleHelper musicCoverGuideClickBubbleHelper3 = musicCoverGuideClickBubbleHelper2;
                                    musicCoverGuideClickBubbleHelper3.LJIIIIZZ = true;
                                    VideoItemParams videoItemParams2 = musicCoverGuideClickBubbleHelper3.LIZ;
                                    String eventType3 = null;
                                    if (videoItemParams2 != null && (fragment = videoItemParams2.fragment) != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null && (c1348190l4w = (C1348190l4w) viewModelProviderLIZ.get(C1348190l4w.class)) != null && (qLiveData = c1348190l4w.b) != null) {
                                        qLiveData.postValue(new C1348180l4v(false));
                                    }
                                    MusicCoverGuideClickBubbleHelper musicCoverGuideClickBubbleHelper4 = musicCoverGuideClickBubbleHelper2;
                                    musicCoverGuideClickBubbleHelper4.getClass();
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    VideoItemParams videoItemParams3 = musicCoverGuideClickBubbleHelper4.LIZ;
                                    if (videoItemParams3 != null) {
                                        eventType2 = videoItemParams3.getEventType();
                                    } else {
                                        eventType2 = null;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("enter_from", eventType2);
                                    eventMapBuilderNewBuilder.appendParam("replace_music_status", "not_replaced");
                                    Aweme aweme5 = (Aweme) musicCoverGuideClickBubbleHelper4.LJII.getValue();
                                    if (aweme5 != null) {
                                        aid3 = aweme5.getAid();
                                    } else {
                                        aid3 = null;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("group_id", aid3);
                                    VideoItemParams videoItemParams4 = musicCoverGuideClickBubbleHelper4.LIZ;
                                    if (videoItemParams4 != null) {
                                        eventType3 = videoItemParams4.getEventType();
                                    }
                                    eventMapBuilderNewBuilder.appendParam("enter_from", eventType3);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("replace_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.musiccover.MusicCoverGuideClickBubbleHelper", "com.ss.android.ugc.aweme.feed.ui.musiccover.MusicCoverGuideClickBubbleHelper", "mobChangeMusicBubbleShow", "()V", "0");
                                }
                            };
                            musicCoverGuideClickBubbleHelper2.LJFF = runnable;
                            TimonTransmit.android_view_View_postDelayed(view, runnable, 1000L);
                        }
                    };
                    duxPopoverLayout.setVisibility(4);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rqy);
                    if (textView != null) {
                        textView.setText(view.getResources().getString(R.string.__res_0x7f111b28));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(view.getViewTreeObserver(), this.LIZJ);
                }
            }
        }
    }

    public final void LIZJ(DuxPopoverLayout bubble) {
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        View view = this.LIZIZ;
        if (view == null) {
            return;
        }
        bubble.f7514m = bubble.getHeight() / 2;
        bubble.n = 2;
        bubble.setMBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
        int height = (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rqu).getHeight() - bubble.getHeight()) / 2;
        ViewGroup.LayoutParams layoutParams = bubble.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = height;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bubble, marginLayoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(bubble, new ACListenerS40S0100000_2(this, 2149));
        bubble.setVisibility(0);
        bubble.requestLayout();
        Runnable runnable = new Runnable() { // from class: X.0l4u
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
            }
        };
        this.LJ = runnable;
        TimonTransmit.android_view_View_postDelayed(view, runnable, 5000L);
    }

    public MusicCoverGuideClickBubbleHelper(VideoItemParams videoItemParams, View view) {
        this.LIZ = videoItemParams;
        this.LIZIZ = view;
    }
}
