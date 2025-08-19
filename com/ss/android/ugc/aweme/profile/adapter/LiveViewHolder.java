package com.ss.android.ugc.aweme.profile.adapter;

import X.C0ZP5;
import X.C19346410fj;
import X.C787460Uo1;
import X.InterfaceC909240Zex;
import Y.ACListenerS58S0100000_21;
import Y.AConsumerS292S0200000_48;
import Y.AObjectS183S0100000_48;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.adapter.LiveViewHolder;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.functions.Consumer;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class LiveViewHolder extends RecyclerView.ViewHolder implements Observer<Boolean> {
    public final FragmentActivity a;
    public final TextView b;
    public final RemoteImageView c;
    public final FrameLayout d;
    public final TextView e;
    public final TextView f;
    public Room g;
    public final C19346410fj h;
    public boolean i;
    public Consumer<C787460Uo1> j;
    public final C0ZP5 k;
    public final InterfaceC909240Zex l;

    public final void j2() {
        final ImageModel cover;
        l2(new View[]{this.b, this.d, this.e}, AFLambdaS407S0000000_48.get$arr$(128));
        l2(new View[]{this.c, this.f}, AFLambdaS407S0000000_48.get$arr$(129));
        Room room = this.g;
        if (room != null && (cover = room.getCover()) != null) {
            final UrlModel urlModel = new UrlModel();
            urlModel.setUri(cover.getUri());
            urlModel.setUrlList(cover.getUrls());
            TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.1CuN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RemoteImageView remoteImageView = this.c;
                    FrescoHelper.LIZLLL(remoteImageView, urlModel, remoteImageView.getWidth(), this.c.getHeight(), C2263821DcP.LIZIZ.LJIIZILJ((cover.width * 1.0f) / this.c.getWidth()));
                }
            });
        }
    }

    public final void k2(LifecycleOwner lifecycleOwner) {
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        LivePlayerView playerView = this.l.getPlayerView();
        if (playerView != null && (client = playerView.getClient()) != null && (eventHub = client.getEventHub()) != null) {
            eventHub.getFirstFrame().observe(lifecycleOwner, new AObjectS183S0100000_48(this, 72));
            eventHub.getPlayComplete().observe(lifecycleOwner, new AObjectS183S0100000_48(this, 73));
            eventHub.getPlayerMediaError().observe(lifecycleOwner, new AObjectS183S0100000_48(this, 74));
        }
    }

    public final void h2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        Room room2 = this.g;
        if (room2 == null || room2.getId() != room.getId()) {
            i2(room);
        }
        this.g = room;
        if (this.i) {
            this.l.LJJIJ(true, room, this.d, this.k, new ALambdaS932S0100000_48(this, 369));
        }
        this.e.setText(String.valueOf(room.getUserCount()));
        this.h.a.observe(this.a, this);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Room room = this.g;
        if (room != null) {
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(obj, bool)) {
                this.l.LJJIJ(true, room, this.d, this.k, new ALambdaS932S0100000_48(this, 370));
            } else {
                this.l.stop();
                l2(new View[]{this.b, this.e}, AFLambdaS407S0000000_48.get$arr$(126));
                l2(new View[]{this.c}, AFLambdaS407S0000000_48.get$arr$(NitaOptAB.OPEN_ALL));
            }
            if (Intrinsics.areEqual(obj, bool)) {
                i2(room);
            }
            boolean zAreEqual = Intrinsics.areEqual(obj, bool);
            this.i = zAreEqual;
            if (zAreEqual) {
                Consumer<C787460Uo1> aConsumerS292S0200000_48 = this.j;
                if (aConsumerS292S0200000_48 == null) {
                    aConsumerS292S0200000_48 = new AConsumerS292S0200000_48(room, this, 0);
                }
                this.j = aConsumerS292S0200000_48;
            }
        }
    }

    public final void i2(Room room) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("scene_id", "1009");
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "others_homepage");
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        User owner = room.getOwner();
        String idString = null;
        if (owner != null) {
            idString = owner.getIdString();
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", idString);
        eventMapBuilderNewBuilder.appendParam("room_id", room.getId());
        eventMapBuilderNewBuilder.appendParam("request_id", room.getRequestId());
        eventMapBuilderNewBuilder.appendParam("enter_method", "live_cover");
        eventMapBuilderNewBuilder.appendParam("visibility_range", room.visibilityRange);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
        if (!(!mapCreateReportParams.isEmpty())) {
            PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
        }
        for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
            if (entry.getValue() != null) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.adapter.LiveViewHolder", "com.ss.android.ugc.aweme.profile.adapter.LiveViewHolder", "logLiveShow", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "0");
    }

    public static void l2(View[] viewArr, Function1 function1) {
        for (View view : viewArr) {
            function1.invoke(view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveViewHolder(FragmentActivity activity, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3gk_res_0x7f0abf60);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v_w_res_0x7f0a921a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.geb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3kz_res_0x7f0ac016);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iq4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.h = (C19346410fj) ViewModelProviders.of(activity).get(C19346410fj.class);
        LivePlayerScene.LIZ.getClass();
        this.k = LivePlayerScene.LJI;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS58S0100000_21(this, 65));
        this.l = LiveOuterService.LLLLLLIL().LJZI(new Runnable() { // from class: X.1CuM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b.setVisibility(0);
                this.a.d.setVisibility(0);
                this.a.e.setVisibility(0);
                this.a.c.setVisibility(8);
                this.a.f.setVisibility(8);
                final LiveViewHolder liveViewHolder = this.a;
                TimonTransmit.android_view_View_postDelayed(liveViewHolder.c, new Runnable() { // from class: X.1CuO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        liveViewHolder.l.setMute(true);
                    }
                }, 1000L);
            }
        });
    }
}
