package com.ss.android.ugc.aweme.feed.widget.bottomsearch.broadcastanchor;

import X.AbstractC916820ZrB;
import X.C916730Zr2;
import X.C920120ZwV;
import X.InterfaceC916870ZrG;
import Y.AConsumerS109S0100000_22;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewLiveAnchorPointGuideData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.keva.Keva;
import com.bytedance.livesdk.preview.base.BottomBarAreaPriority;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveBroadcastAnchorGuideWidget extends AbstractC916820ZrB {
    public RemoteImageView B;
    public DuxTextView C;
    public TextView D;
    public Aweme u;
    public Room v;
    public Disposable w;
    public Disposable x;
    public PreviewLiveAnchorPointGuideData y;

    /* renamed from: t, reason: collision with root package name */
    public final String f10181t = "LiveBroadcastAnchorGuideWidget";
    public final CompositeDisposable z = new CompositeDisposable();
    public final BroadcastAnchorFrequencyCheckHelper A = new BroadcastAnchorFrequencyCheckHelper("LiveBroadcastAnchorGuideWidget");

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d226d;
    }

    @Override // X.AbstractC916820ZrB, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o2k;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return this.f10181t;
    }

    @Override // X.AbstractC916820ZrB
    public final InterfaceC916870ZrG ui() {
        return BottomBarAreaPriority.BROADCAST_START_LIVE_WIDGET;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        super.Zh();
        clear();
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final String getPreviewClientComponentKey() {
        IPreviewClientComponentKey.INSTANCE.getClass();
        return IPreviewClientComponentKey.LJIIIZ;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        clear();
    }

    public final void clear() {
        ALogger.i(this.f10181t, "clear");
        this.z.clear();
        Disposable disposable = this.w;
        if (disposable != null) {
            disposable.dispose();
        }
        this.w = null;
        Disposable disposable2 = this.x;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.x = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ei() {
        super.ei();
        clear();
        if (((Boolean) AnchorPointBottomBarSettingBugFix.LIZ.getValue()).booleanValue() && this.containerView.getVisibility() == 0) {
            this.containerView.setVisibility(8);
            VHWidget.si(this, C916730Zr2.class, null, 6);
        }
    }

    public final void Ai() {
        long jLongValue;
        Long disappearTimeInterval;
        Disposable disposable = this.x;
        if (disposable != null) {
            disposable.dispose();
        }
        Long disappearTimeInterval2 = null;
        this.x = null;
        String str = this.f10181t;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start dismiss after ");
        PreviewLiveAnchorPointGuideData previewLiveAnchorPointGuideData = this.y;
        if (previewLiveAnchorPointGuideData != null) {
            disappearTimeInterval2 = previewLiveAnchorPointGuideData.getDisappearTimeInterval();
        }
        sb.append(disappearTimeInterval2);
        sb.append(' ');
        ALogger.i(str, StringBuilderCache.release(sb));
        PreviewLiveAnchorPointGuideData previewLiveAnchorPointGuideData2 = this.y;
        if (previewLiveAnchorPointGuideData2 != null && (disappearTimeInterval = previewLiveAnchorPointGuideData2.getDisappearTimeInterval()) != null) {
            jLongValue = disappearTimeInterval.longValue();
        } else {
            jLongValue = 525;
        }
        this.x = Observable.timer(jLongValue, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 488), 179));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        long jLongValue;
        Long showTimeInterval;
        long jLongValue2;
        Long latestLiveRecord;
        super.gi();
        ALogger.i(this.f10181t, "onViewHolderSelect");
        if (this.containerView.getVisibility() == 0) {
            Ai();
            return;
        }
        PreviewLiveAnchorPointGuideData previewLiveAnchorPointGuideData = this.y;
        if (previewLiveAnchorPointGuideData != null && Intrinsics.areEqual(previewLiveAnchorPointGuideData.isRecall(), Boolean.TRUE)) {
            BroadcastAnchorFrequencyCheckHelper broadcastAnchorFrequencyCheckHelper = this.A;
            PreviewLiveAnchorPointGuideData previewLiveAnchorPointGuideData2 = this.y;
            long jLongValue3 = 0;
            if (previewLiveAnchorPointGuideData2 != null && (latestLiveRecord = previewLiveAnchorPointGuideData2.getLatestLiveRecord()) != null) {
                jLongValue = latestLiveRecord.longValue();
            } else {
                jLongValue = 0;
            }
            String str = broadcastAnchorFrequencyCheckHelper.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("time offset = ");
            sb.append(((Number) AnchorPointTimeSetting.LIZ.getValue()).intValue());
            ALogger.i(str, StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jLongValue < 86400000) {
                ALogger.i(broadcastAnchorFrequencyCheckHelper.LIZ, "ret by start live");
                return;
            }
            if (jCurrentTimeMillis < ((Keva) broadcastAnchorFrequencyCheckHelper.LIZJ.getValue()).getLong("anchor_point_no_show_until", 0L)) {
                ALogger.i(broadcastAnchorFrequencyCheckHelper.LIZ, "ret by ban");
                return;
            }
            if (jCurrentTimeMillis - ((Keva) broadcastAnchorFrequencyCheckHelper.LIZJ.getValue()).getLong("anchor_point_last_show_timestamp", 0L) < 86400000) {
                ALogger.i(broadcastAnchorFrequencyCheckHelper.LIZ, "ret by show once");
                return;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            String[] stringArray = ((Keva) broadcastAnchorFrequencyCheckHelper.LIZIZ.getValue()).getStringArray("PREVIEW_BROAD_CAST_GUIDE_LAST_SHOW_LIST", new String[0]);
            if (stringArray != null) {
                ArrayList arrayList = new ArrayList(stringArray.length);
                for (String str2 : stringArray) {
                    Intrinsics.checkNotNull(str2);
                    Long lSafeToLong = IMExtKt.safeToLong(str2);
                    if (lSafeToLong != null) {
                        jLongValue2 = lSafeToLong.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    arrayList.add(Long.valueOf(jLongValue2));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((Number) next).longValue() > jCurrentTimeMillis2 - 86400000) {
                        arrayList2.add(next);
                    }
                }
                if (arrayList2.size() > 0) {
                    ALogger.i(broadcastAnchorFrequencyCheckHelper.LIZ, "ret by other");
                    return;
                }
            }
            ALogger.i(this.f10181t, "try show");
            PreviewLiveAnchorPointGuideData previewLiveAnchorPointGuideData3 = this.y;
            if (previewLiveAnchorPointGuideData3 != null && (showTimeInterval = previewLiveAnchorPointGuideData3.getShowTimeInterval()) != null) {
                jLongValue3 = showTimeInterval.longValue();
            }
            Disposable disposable = this.w;
            if (disposable != null) {
                disposable.dispose();
            }
            this.w = null;
            Disposable disposable2 = this.x;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.x = null;
            String str3 = this.f10181t;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start count down ");
            sb2.append(jLongValue3);
            ALogger.i(str3, StringBuilderCache.release(sb2));
            this.w = Observable.timer(jLongValue3, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 489), 179), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(199), 179));
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        super.Th(i);
        clear();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Vh(int i) {
        super.Vh(i);
        ALogger.i(this.f10181t, "onHolderResumeP");
        if (this.containerView.getVisibility() == 0) {
            Ai();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        Aweme aweme;
        PreviewExposeData previewExposeData;
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        PreviewLiveAnchorPointGuideData liveAnchorPointGuideData = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        } else {
            aweme = null;
        }
        this.u = aweme;
        this.v = room;
        if (room != null && (previewExposeData = room.exposeData) != null) {
            liveAnchorPointGuideData = previewExposeData.getLiveAnchorPointGuideData();
        }
        this.y = liveAnchorPointGuideData;
        this.B = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.yyj);
        this.C = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.am6);
        this.D = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.amb);
    }

    @Override // X.AbstractC916820ZrB, X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        PreviewExposeData previewExposeData;
        PreviewLiveAnchorPointGuideData liveAnchorPointGuideData;
        boolean z = false;
        if (((Boolean) AnchorPointBottomBarSetting.LIZ.getValue()).booleanValue() && room != null && (previewExposeData = room.exposeData) != null && (liveAnchorPointGuideData = previewExposeData.getLiveAnchorPointGuideData()) != null && Intrinsics.areEqual(liveAnchorPointGuideData.isRecall(), Boolean.TRUE)) {
            z = true;
        }
        String str = this.f10181t;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canLoad = ");
        sb.append(z);
        ALogger.i(str, StringBuilderCache.release(sb));
        return z;
    }

    public final void zi(Map map, boolean z) {
        String str;
        Room room;
        String ownerUserIdString;
        Object requestId;
        IRoom liveRoom;
        ALogger.i(this.f10181t, "sendLog");
        if (z) {
            str = "livesdk_live_watch_recommend_show";
        } else {
            str = "livesdk_live_watch_recommend_click";
        }
        Aweme aweme = this.u;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            room = AwemeUtilsKt.toRoom(liveRoom);
        } else {
            room = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Object objValueOf = "";
        if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", ownerUserIdString);
        if (room != null) {
            objValueOf = Long.valueOf(room.getId());
        }
        eventMapBuilderNewBuilder.appendParam("room_id", objValueOf);
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", Eh().j);
        eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        Aweme aweme2 = this.u;
        if (aweme2 == null || (requestId = aweme2.getRequestId()) == null) {
            requestId = 0;
        }
        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
        eventMapBuilderNewBuilder.appendParam("click_area", "main_btn");
        eventMapBuilderNewBuilder.appendParam("event_page", "live");
        eventMapBuilderNewBuilder.appendParam("anchor_scene", "preview_anchor");
        eventMapBuilderNewBuilder.appendParam("show_area", "bottom_anchor");
        if (map != null) {
            eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.bottomsearch.broadcastanchor.LiveBroadcastAnchorGuideWidget", "com.ss.android.ugc.aweme.feed.widget.bottomsearch.broadcastanchor.LiveBroadcastAnchorGuideWidget", "sendLog", "(ZLjava/util/Map;)V", "0");
    }
}
