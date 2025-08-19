package com.ss.android.ugc.aweme.external.download;

import Y.AConsumerS99S0100000_12;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.external.AVLegoTask;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.service.IMusicServiceV2;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS128S1200000_48;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class SubscribeDownloadEventTask extends AVLegoTask implements JsEventSubscriber {
    @Override // com.ss.android.ugc.aweme.lego.extensions.PluginLegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return "SubscribeDownloadEventTask";
    }

    @Override // com.ss.android.ugc.aweme.lego.extensions.PluginLegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.SPARSE;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        EventCenter.registerJsEventSubscriber("activity_preload_video", this);
        EventCenter.registerJsEventSubscriber("activity_preload_plugin", this);
        EventCenter.registerJsEventSubscriber("activity_preload_music", this);
        EventCenter.registerJsEventSubscriber("activity_preload_mv", this);
        EventCenter.registerJsEventSubscriber("activity_preload_prop", this);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        String eventName = jsEvent.getEventName();
        String strOptStringOrNull = null;
        switch (eventName.hashCode()) {
            case -1102189223:
                if (eventName.equals("activity_preload_plugin")) {
                    CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", "preLoadDyLiteToolsPlugin");
                    ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin", null);
                    break;
                }
                break;
            case -453700801:
                if (eventName.equals("activity_preload_music")) {
                    XReadableMap params = jsEvent.getParams();
                    if (params != null) {
                        strOptStringOrNull = XCollectionsKt.optStringOrNull(params, "musicid", "");
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchMusic musicId:");
                    sb.append(strOptStringOrNull);
                    CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb));
                    if (strOptStringOrNull != null && !TextUtils.isEmpty(strOptStringOrNull) && TextUtils.isDigitsOnly(strOptStringOrNull)) {
                        IMusicServiceV2 iMusicServiceV2LIZJ = MusicServiceV2Impl.LIZJ();
                        iMusicServiceV2LIZJ.queryMusicById(strOptStringOrNull).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS128S1200000_48(strOptStringOrNull, this, iMusicServiceV2LIZJ, 3), 33), new AConsumerS99S0100000_12((Function1) new ALambdaS63S1000000_12(strOptStringOrNull, 52), 33));
                        break;
                    }
                }
                break;
            case -445761131:
                if (eventName.equals("activity_preload_video")) {
                    ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS896S0100000_12(jsEvent, 283));
                    break;
                }
                break;
            case 9932495:
                if (eventName.equals("activity_preload_mv")) {
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null) {
                        strOptStringOrNull = XCollectionsKt.optStringOrNull(params2, "mvid", "");
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetchMv mvid:");
                    sb2.append(strOptStringOrNull);
                    CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb2));
                    if (strOptStringOrNull != null && !TextUtils.isEmpty(strOptStringOrNull) && TextUtils.isDigitsOnly(strOptStringOrNull)) {
                        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS63S1000000_12(strOptStringOrNull, 53));
                        break;
                    }
                }
                break;
            case 955282185:
                if (eventName.equals("activity_preload_prop")) {
                    XReadableMap params3 = jsEvent.getParams();
                    if (params3 != null) {
                        strOptStringOrNull = XCollectionsKt.optStringOrNull(params3, "propid", "");
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("fetchSticker stickerId:");
                    sb3.append(strOptStringOrNull);
                    CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb3));
                    if (strOptStringOrNull != null && !TextUtils.isEmpty(strOptStringOrNull) && TextUtils.isDigitsOnly(strOptStringOrNull)) {
                        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS63S1000000_12(strOptStringOrNull, 54));
                        break;
                    }
                }
                break;
        }
    }
}
