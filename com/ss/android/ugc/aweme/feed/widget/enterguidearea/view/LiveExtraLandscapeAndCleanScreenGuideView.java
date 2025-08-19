package com.ss.android.ugc.aweme.feed.widget.enterguidearea.view;

import X.C07PV;
import X.C0XNL;
import X.C0ZO6;
import X.C0ZVG;
import X.C916520Zqh;
import X.InterfaceC1616790s4A;
import X.InterfaceC920600ZxH;
import Y.ACListenerS59S0100000_22;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveExtraLandscapeAndCleanScreenGuideView extends FrameLayout implements InterfaceC920600ZxH {
    public final String a;
    public Disposable b;
    public VHPreviewContext c;
    public Room d;
    public Aweme e;
    public boolean f;
    public String g;

    @Override // X.InterfaceC920600ZxH
    public final void LIZIZ() {
        this.f = false;
    }

    @Override // X.InterfaceC920600ZxH
    public View getView() {
        return this;
    }

    public final Aweme getAweme() {
        return this.e;
    }

    public final String getEventType() {
        return this.a;
    }

    public final Disposable getPlayerDispose() {
        return this.b;
    }

    public final VHPreviewContext getPreviewCont() {
        return this.c;
    }

    public final Room getRoom() {
        return this.d;
    }

    @Override // X.InterfaceC920600ZxH
    public final void LIZJ() {
        getView();
        if (getVisibility() == 0) {
            LIZ();
        }
        this.f = true;
    }

    @Override // X.InterfaceC920600ZxH
    public final void unBind() {
        getView();
        setVisibility(8);
        VHPreviewContext vHPreviewContext = this.c;
        if (vHPreviewContext != null) {
            vHPreviewContext.L0 = false;
        }
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
    }

    public final void LIZ() {
        String ownerUserIdString;
        Long lValueOf;
        String str;
        String requestId;
        EpisodeExtraInfo episodeExtraInfo;
        boolean z;
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Room room = this.d;
        String logStage = null;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", ownerUserIdString);
        Room room2 = this.d;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
        VHPreviewContext vHPreviewContext = this.c;
        if (vHPreviewContext != null) {
            str = vHPreviewContext.j;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        Aweme aweme = this.e;
        String str3 = "0";
        if (aweme == null || (requestId = aweme.getRequestId()) == null) {
            requestId = "0";
        }
        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
        eventMapBuilderNewBuilder.appendParam("show_page", "preview");
        Room room3 = this.d;
        if (room3 != null && (episodeExtraInfo = room3.episodeExtra) != null) {
            eventMapBuilderNewBuilder.appendParam("vs_episode_id", String.valueOf(episodeExtraInfo.id));
            eventMapBuilderNewBuilder.appendParam("vs_ep_group_id", episodeExtraInfo.itemId);
            Room room4 = this.d;
            if (room4 != null && room4.isMergeVSRoom()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_vs", str2);
            eventMapBuilderNewBuilder.appendParam("vs_season_id", episodeExtraInfo.seasonId);
            EpisodeMod episodeMod = episodeExtraInfo.mod;
            if (episodeMod != null || (episodeMod = episodeExtraInfo.episodeMod) != null) {
                logStage = episodeMod.getLogStage();
            }
            eventMapBuilderNewBuilder.appendParam("vs_episode_stage", logStage);
            eventMapBuilderNewBuilder.appendParam("vs_screen_type", "portrait");
            Room room5 = this.d;
            if (room5 != null) {
                boolean z2 = C07PV.LIZ;
                if (C07PV.LIZIZ(room5) == 2) {
                    str3 = ProfileManager.VERSION;
                }
            }
            eventMapBuilderNewBuilder.appendParam("vs_is_portraid_content", str3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(this.g, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.enterguidearea.view.LiveExtraLandscapeAndCleanScreenGuideView", "com.ss.android.ugc.aweme.feed.widget.enterguidearea.view.LiveExtraLandscapeAndCleanScreenGuideView", "mobLandScapeShow", "()V", "0");
    }

    public final void setAweme(Aweme aweme) {
        this.e = aweme;
    }

    public final void setPlayerDispose(Disposable disposable) {
        this.b = disposable;
    }

    public final void setPreviewCont(VHPreviewContext vHPreviewContext) {
        this.c = vHPreviewContext;
    }

    public final void setRoom(Room room) {
        this.d = room;
    }

    public final void setShowing(boolean z) {
        this.f = z;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent17.v.LiveExtraLandscapeAndCleanScreenGuideView", "com_ss_android_ugc_aweme_feed_widget_enterguidearea_view_LiveExtraLandscapeAndCleanScreenGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveExtraLandscapeAndCleanScreenGuideView(Context context, String str) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = str;
        this.g = "livesdk_screen_rotate_icon_show";
        if (C916520Zqh.LIZ) {
            FrameLayout.inflate(context, R.layout.__res_0x7f0d2262, this);
        } else {
            FrameLayout.inflate(context, R.layout.__res_0x7f0d2261, this);
        }
    }

    @Override // X.InterfaceC920600ZxH
    public final void LIZLLL(VHPreviewContext vHPreviewContext, C0ZVG c0zvg, Aweme aweme) {
        Room room;
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent;
        IRoom liveRoom;
        this.e = aweme;
        Disposable disposableSubscribe = null;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            room = AwemeUtilsKt.toRoom(liveRoom);
        } else {
            room = null;
        }
        this.d = room;
        this.c = vHPreviewContext;
        getView();
        setVisibility(8);
        VHPreviewContext vHPreviewContext2 = this.c;
        if (vHPreviewContext2 != null) {
            vHPreviewContext2.L0 = false;
        }
        getView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS59S0100000_22(this, 36));
        getView();
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uh__res_0x7f0a86a7);
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f084386);
        }
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
        if (c0zvg != null && (interfaceC1616790s4ABl1 = c0zvg.bl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABl1.onEvent()) != null) {
            disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 503), 186));
        }
        this.b = disposableSubscribe;
    }
}
