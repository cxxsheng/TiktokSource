package com.bytedance.android.livesdk.widget;

import X.C1756906nc;
import X.InterfaceC1162304Zu;
import Y.AActionS571S0100000_3;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdkapi.depend.live.vs.IVideoEventHub;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class CountdownTaskWidget extends RoomRecyclableWidget {
    public boolean a;
    public String b;
    public long c = -1;
    public String d;
    public String e;
    public JSONObject f;
    public Disposable g;
    public boolean h;
    public boolean i;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        super.onStart();
        this.h = true;
        Jg();
    }

    public final long Ig() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        Long l;
        RoomContext roomContext = getRoomContext();
        if (roomContext != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContext.d6.LIZ(roomContext, MiddlewareRoomContext.z8[178])) != null && (l = (Long) interfaceC1162304Zu.getValue()) != null && l.longValue() > 0) {
            return l.longValue();
        }
        return this.c;
    }

    public final void clear() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        this.a = false;
        this.i = false;
        this.b = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        RoomContext roomContext = getRoomContext();
        if (roomContext != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContext.d6.LIZ(roomContext, MiddlewareRoomContext.z8[178])) != null) {
            interfaceC1162304Zu.setValue(-1L);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
        this.h = false;
        Disposable disposable = this.g;
        if (disposable != null) {
            this.g = null;
            disposable.dispose();
        }
        this.i = false;
        if (this.a) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop countdown. duration=");
            sb.append(Ig());
            ALogger.i("CountdownTaskWidget", StringBuilderCache.release(sb));
        }
    }

    public final void Jg() {
        boolean z;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        Boolean value;
        IVideoEventHub iVideoEventHub;
        MutableLiveData<Boolean> firstFrame2;
        if (this.a && this.h && !this.i) {
            if (C1756906nc.LIZLLL(this.dataCenter) != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null && (iVideoEventHub = (IVideoEventHub) dataCenter.get("zygote_event_hub", (String) null)) != null && (firstFrame2 = iVideoEventHub.getFirstFrame()) != null) {
                    value = firstFrame2.getValue();
                } else {
                    return;
                }
            } else {
                ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                if (currentClient == null || (eventHub = currentClient.getEventHub()) == null || (firstFrame = eventHub.getFirstFrame()) == null) {
                    return;
                } else {
                    value = firstFrame.getValue();
                }
            }
            if (value != null && value.booleanValue()) {
                this.i = true;
                long jIg = Ig();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start countdown. duration=");
                sb.append(jIg);
                ALogger.i("CountdownTaskWidget", StringBuilderCache.release(sb));
                this.g = RxUtilKt.LIZJ(jIg * 1000, 1000L).subscribe(new AConsumerS91S0100000_3((Function1) new CountdownTaskWidget$startCountDown$1(this), 621), new AConsumerS91S0100000_3((Function1) new CountdownTaskWidget$startCountDown$2(this), 621), new AActionS571S0100000_3(this, 19));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c5  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r9) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.CountdownTaskWidget.onLoad(java.lang.Object[]):void");
    }
}
