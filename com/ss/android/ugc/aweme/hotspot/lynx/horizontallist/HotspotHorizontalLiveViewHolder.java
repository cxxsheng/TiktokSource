package com.ss.android.ugc.aweme.hotspot.lynx.horizontallist;

import X.AbstractC1326900kWb;
import X.C0ZP4;
import X.C0ZP5;
import X.C0ZP6;
import X.C1326920kWd;
import X.C918490Zts;
import X.C921650Zyy;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes16.dex */
public final class HotspotHorizontalLiveViewHolder extends AbstractC1326900kWb {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f10429m = 0;
    public final LivePlayerView i;
    public final SmartImageView j;
    public final ImageView k;
    public long l;

    static {
        C0ZP5 c0zp5 = C0ZP4.LIZ;
        C0ZP6.LIZ("hotspot_viewholder");
    }

    @Override // X.AbstractC1326900kWb
    public final void onDestroy() {
        this.j.setVisibility(0);
        this.i.release();
    }

    @Override // X.AbstractC1326900kWb
    public final void onResume() {
        Aweme aweme = this.c;
        if (aweme != null) {
            LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
            liveLogParamLJFF.LIZ = "trending_page";
            liveLogParamLJFF.LIZIZ = "trending_card";
            liveLogParamLJFF.LJ = "click";
            LiveOuterService.LLLLLLIL().LLIIIJ();
            C921650Zyy.LIZ.LIZJ(liveLogParamLJFF);
        }
    }

    @Override // X.AbstractC1326900kWb
    public final void LIZLLL() {
        IRoom liveRoom;
        Room room;
        StreamUrl streamUrl;
        Aweme aweme = this.c;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null && (streamUrl = room.getStreamUrl()) != null) {
            LiveRequest.Builder builder = new LiveRequest.Builder();
            String multiStreamData = streamUrl.getMultiStreamData();
            String str = "";
            if (multiStreamData == null) {
                multiStreamData = "";
            }
            builder.streamData(multiStreamData);
            String multiStreamDefaultQualitySdkKey = streamUrl.getMultiStreamDefaultQualitySdkKey();
            if (multiStreamDefaultQualitySdkKey != null) {
                str = multiStreamDefaultQualitySdkKey;
            }
            builder.getClass();
            builder.LIZIZ = str;
            this.i.getClient().stream(builder.build(), new ALambdaS906S0100000_22(this, 572));
        }
    }

    @Override // X.AbstractC1326900kWb
    public final void pausePlay() {
        Aweme aweme;
        IRoom liveRoom;
        String idString;
        this.i.stop();
        this.j.setVisibility(0);
        if (this.l != 0 && (aweme = this.c) != null && (liveRoom = aweme.getLiveRoom()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.l;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", "trending_page");
            eventMapBuilderNewBuilder.appendParam("enter_method", "trending_card");
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            IBaseUser owner = liveRoom.getOwner();
            String requestId = null;
            if (owner != null) {
                idString = owner.getIdString();
            } else {
                idString = null;
            }
            eventMapBuilderNewBuilder.appendParam("anchor_id", C918490Zts.LJFF(idString));
            eventMapBuilderNewBuilder.appendParam("room_id", liveRoom.getId());
            Aweme aweme2 = this.c;
            if (aweme2 != null) {
                requestId = aweme2.getRequestId();
            }
            eventMapBuilderNewBuilder.appendParam("request_id", requestId);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_duration_v2", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.lynx.horizontallist.HotspotHorizontalLiveViewHolder", "com.ss.android.ugc.aweme.hotspot.lynx.horizontallist.HotspotHorizontalLiveViewHolder", "logDuration", "()V", "0");
            this.l = 0L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotspotHorizontalLiveViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.i = (LivePlayerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.snb);
        this.j = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o3n);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_o_res_0x7f0a6602);
    }

    @Override // X.AbstractC1326900kWb
    public final void h2(Aweme aweme, List<? extends Aweme> awemeList, C1326920kWd mViewParam, String taskId, int i) {
        Room room;
        ImageModel imageModelCover;
        List<String> list;
        String str;
        IRoom liveRoom;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(mViewParam, "mViewParam");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        super.h2(aweme, awemeList, mViewParam, taskId, i);
        Long lValueOf = null;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            room = AwemeUtilsKt.toRoom(liveRoom);
        } else {
            room = null;
        }
        LivePlayerView livePlayerView = this.i;
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        }
        livePlayerView.updateIdentifier(String.valueOf(lValueOf));
        if (room != null && (imageModelCover = room.cover()) != null && (list = imageModelCover.mUrls) != null && (str = (String) CollectionsKt___CollectionsKt.random(list, Random.Default)) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.into(this.j);
            lightenImageRequestBuilderLoad.display();
        }
        if (mViewParam.LJI == 1) {
            this.k.setImageResource(R.drawable.__res_0x7f082564);
        } else {
            this.k.setImageResource(R.drawable.__res_0x7f082563);
        }
        this.l = 0L;
    }
}
