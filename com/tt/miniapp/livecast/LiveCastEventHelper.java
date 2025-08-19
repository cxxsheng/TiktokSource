package com.tt.miniapp.livecast;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.event.Event;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LiveCastEventHelper {
    public static final LiveCastEventHelper INSTANCE = new LiveCastEventHelper();

    public final void mpLiveProjectionReturnPageClick(BdpAppContext appContext, final String str) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Event.Builder builder = Event.builder("mp_live_projection_return_page_click", appContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.livecast.LiveCastEventHelper.mpLiveProjectionReturnPageClick.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("live_category", str);
            }
        });
        builder.flush();
    }

    public final void mpLiveProjectionReturnPageShow(BdpAppContext appContext, final String str) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Event.Builder builder = Event.builder("mp_live_projection_return_page_show", appContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.livecast.LiveCastEventHelper.mpLiveProjectionReturnPageShow.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("live_category", str);
            }
        });
        builder.flush();
    }

    public final void mpLiveProjectionBtnClick(BdpAppContext appContext, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Event.Builder builder = Event.builder("mp_live_projection_button_click", appContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.livecast.LiveCastEventHelper.mpLiveProjectionBtnClick.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("enter_from_merge", "live_take_page");
                kv("live_category", str);
                kv("button_type", str2);
            }
        });
        builder.flush();
    }

    public final void mpLiveProjectionBtnShow(BdpAppContext appContext, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Event.Builder builder = Event.builder("mp_live_projection_button_show", appContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.livecast.LiveCastEventHelper.mpLiveProjectionBtnShow.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("enter_from_merge", "live_take_page");
                kv("live_category", str);
                kv("button_type", str2);
            }
        });
        builder.flush();
    }

    public final void mpLiveProjectionEnd(BdpAppContext appContext, final String str, final String str2, final long j, final long j2, final long j3) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Event.Builder builder = Event.builder("livesdk_mp_live_projection_end", appContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.livecast.LiveCastEventHelper.mpLiveProjectionEnd.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("live_category", str);
                kv("end_source", str2);
                kv("projection_duration", Long.valueOf(j));
                kv("open_mp_duration", Long.valueOf(j2));
                kv("close_mp_duration", Long.valueOf(j3));
            }
        });
        builder.flush();
    }
}
