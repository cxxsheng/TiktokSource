package com.ss.android.ugc.aweme.goldbooster.commontaskcard;

import X.C1030560cod;
import X.C1138760fd9;
import X.C1139710feg;
import X.C1146630fpq;
import X.C1146680fpv;
import X.C1146690fpw;
import X.C1146800fq7;
import X.C813990Vpi;
import X.InterfaceC1653600t1X;
import X.InterfaceC1659530tB6;
import Y.AConsumerS112S0100000_25;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleObserver;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedGuideSceneInfo;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.goldbooster.api.ILiveStayTimeApi;
import com.ss.ugc.aweme.FeedEventCardInfo;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class FeedTaskCardCallback implements InterfaceC1653600t1X, ILiveLifecycleObserver {
    public static final Map<String, Function1<FeedGuideSceneInfo, Unit>> h = new LinkedHashMap();
    public static final Map<String, Boolean> i = new LinkedHashMap();
    public static Aweme j;
    public InterfaceC1659530tB6 a;
    public Aweme b;
    public long c;
    public long d;
    public int e;
    public boolean f;
    public long g;

    @Override // X.InterfaceC1653600t1X
    public final void unBind() {
        EventCenter.unregisterJsEventSubscriber("feed_lynx_card_task_done", null);
        EventCenter.unregisterJsEventSubscriber("feed_lynx_card_remove", null);
        EventCenter.registerJsEventSubscriber("pageReady", null);
        this.a = null;
    }

    public final void LJIIJJI() {
        String strLIZ;
        boolean z = FeedTaskCardModel.LJFF;
        C1146680fpv c1146680fpvLIZ = C1146690fpw.LIZ();
        if (c1146680fpvLIZ != null) {
            String strLIZIZ = c1146680fpvLIZ.LIZIZ();
            Aweme aweme = this.b;
            if (aweme != null) {
                strLIZ = C1030560cod.LIZ(aweme);
            } else {
                strLIZ = null;
            }
            if (TextUtils.equals(strLIZIZ, strLIZ)) {
                C1146690fpw.LIZIZ().storeString("feed_card_cache_data", "");
            }
        }
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZLLL(FeedPlayProgressParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZ(InterfaceC1659530tB6 context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        j = this.b;
        LJIIJ(true);
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZIZ(InterfaceC1659530tB6 context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        j = null;
        LJIIJ(false);
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZJ(InterfaceC1659530tB6 context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        LJIIJ(false);
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJFF(InterfaceC1659530tB6 context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        LJIIJ(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r0.onFeedPage() == true) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(boolean r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.commontaskcard.FeedTaskCardCallback.LJIIJ(boolean):void");
    }

    @Override // X.InterfaceC1653600t1X
    public void onJsBroadCastEvent(String str, JSONObject jSONObject) {
        C1146800fq7.onJsBroadCastEvent(this, str, jSONObject);
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.a = feedContext;
        this.b = aweme;
        EventCenter.registerJsEventSubscriber("feed_lynx_card_task_done", null);
        EventCenter.registerJsEventSubscriber("feed_lynx_card_remove", null);
        EventCenter.registerJsEventSubscriber("pageReady", null);
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJII(InterfaceC1659530tB6 context, IKitViewService iKitViewService) {
        FeedEventCardInfo feedEventCardInfo;
        String str;
        String strLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Aweme aweme = this.b;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (str = feedEventCardInfo.schema) != null) {
            i.put(str, Boolean.TRUE);
            Aweme aweme2 = this.b;
            if (aweme2 != null) {
                strLIZ = C1030560cod.LIZ(aweme2);
            } else {
                strLIZ = null;
            }
            C1138760fd9.LIZ(3, "success", null, strLIZ, null, false, 52);
        }
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJIIIIZZ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
        FeedEventCardInfo feedEventCardInfo;
        String str;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.d = System.currentTimeMillis();
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (str = feedEventCardInfo.schema) != null && !i.containsKey(str)) {
            C1138760fd9.LIZ(3, "start", null, C1030560cod.LIZ(aweme), null, false, 52);
        }
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJIIIZ(InterfaceC1659530tB6 context, Throwable th) {
        String strLIZ;
        String message;
        String strLIZ2;
        Intrinsics.checkNotNullParameter(context, "context");
        C1146630fpq c1146630fpq = C1146630fpq.LIZ;
        Aweme aweme = this.b;
        if (aweme == null || (strLIZ = C1030560cod.LIZ(aweme)) == null) {
            strLIZ = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadFail:");
        String message2 = null;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        c1146630fpq.onFeedTaskCardShowStatusEvent(strLIZ, "notShow", StringBuilderCache.release(sb), 0, false);
        Aweme aweme2 = this.b;
        if (aweme2 != null) {
            strLIZ2 = C1030560cod.LIZ(aweme2);
        } else {
            strLIZ2 = null;
        }
        if (th != null) {
            message2 = th.getMessage();
        }
        C1138760fd9.LIZ(3, "failed", null, strLIZ2, message2, false, 36);
        LJIIJJI();
    }

    @Override // com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleObserver
    public void onLifecycleEvent(ILiveLifecycleObserver.Event event, String roomId, Map<String, ? extends Object> map) {
        ILiveRoomService iLiveRoomServiceRoomService;
        Room currentRoomFromRoomContext;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (event == ILiveLifecycleObserver.Event.EnterLiveRoomSuccess) {
            this.g = System.currentTimeMillis();
            return;
        }
        if (event != ILiveLifecycleObserver.Event.InteractionFragmentDestroy) {
            return;
        }
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
        if (iLiveService == null || (iLiveRoomServiceRoomService = iLiveService.roomService()) == null || (currentRoomFromRoomContext = iLiveRoomServiceRoomService.getCurrentRoomFromRoomContext()) == null) {
            return;
        }
        ILiveStayTimeApi iLiveStayTimeApi = C813990Vpi.LIZ;
        String roomId2 = String.valueOf(currentRoomFromRoomContext.getRoomId());
        String ownerUserIdString = currentRoomFromRoomContext.getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - this.g);
        Intrinsics.checkNotNullParameter(roomId2, "roomId");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("room_id", roomId2);
        jsonObject.addProperty("room_uid", ownerUserIdString);
        jsonObject.addProperty("watch_time", Long.valueOf(seconds));
        Observable<C1139710feg<Object>> observableObserveOn = C813990Vpi.LIZ.report(jsonObject).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        observableObserveOn.subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS377S0000000_19.get$arr$(349), 55), new AConsumerS112S0100000_25((Function1) AFLambdaS377S0000000_19.get$arr$(350), 55));
    }
}
