package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C0C5M;
import X.C0CCE;
import X.C312290C5w;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.schema.model.StartKtvOrderTabSchemaModel;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class StartKtvOrderTabActionHandler implements IBaseSchemaHandler<StartKtvOrderTabSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_start_ktv_selected_order_tab");
        }
        return false;
    }

    private final boolean checkScene(JSONObject jSONObject) throws JSONException {
        LiveMode streamType;
        Integer numValueOf;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epIn1;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epHn1;
        C0CCE value2;
        C0C5M c0c5mLJJIII;
        InterfaceC1162204Zt<Room> room;
        Room value3;
        Object obj = jSONObject.get(Scene.SCENE_SERVICE);
        Object obj2 = jSONObject.get("live_scene");
        if (obj2 == null) {
            obj2 = Boolean.TRUE;
        }
        C04YG c04yg = RoomContext.R9;
        Integer numValueOf2 = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value3 = room.getValue()) != null) {
            streamType = value3.getStreamType();
        } else {
            streamType = null;
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1702406epHn1 = roomContextLIZLLL2.hn1()) != null && (value2 = interfaceC1702406epHn1.getValue()) != null && (c0c5mLJJIII = value2.LJJIII()) != null) {
            numValueOf = Integer.valueOf(c0c5mLJJIII.LIZ);
        } else {
            numValueOf = null;
        }
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 != null && (interfaceC1702406epIn1 = roomContextLIZLLL3.in1()) != null && (value = interfaceC1702406epIn1.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            numValueOf2 = Integer.valueOf(c312290C5wLJJIII.LIZ);
        }
        if (Intrinsics.areEqual(obj2, "audio")) {
            if (streamType != LiveMode.AUDIO) {
                return false;
            }
            if (obj == null) {
                return true;
            }
            return Intrinsics.areEqual(numValueOf2, obj);
        }
        if (!Intrinsics.areEqual(obj2, UGCMonitor.TYPE_VIDEO)) {
            return true;
        }
        if (streamType != LiveMode.VIDEO) {
            return false;
        }
        if (obj == null) {
            return true;
        }
        return Intrinsics.areEqual(numValueOf, obj);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, StartKtvOrderTabSchemaModel startKtvOrderTabSchemaModel) {
        String sourceParams;
        if (context == null || startKtvOrderTabSchemaModel == null || (sourceParams = startKtvOrderTabSchemaModel.getSourceParams()) == null) {
            return false;
        }
        try {
            if (!isIntercept(sourceParams, context)) {
                startLive(context, sourceParams);
                return true;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.sta86", "h", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0030 A[PHI: r0
      0x0030: PHI (r0v11 android.content.Context) = (r0v6 android.content.Context), (r0v12 android.content.Context) binds: [B:10:0x0047, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean startLive(android.content.Context r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sslocal://video_record?record_type=live&source_params="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.net.Uri r2 = android.net.Uri.parse(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startLive "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "StartKtvOrderTabActionHandler"
            com.bytedance.android.live.core.log.ALogger.d(r0, r1)
            boolean r0 = r4 instanceof android.app.Activity
            if (r0 == 0) goto L3e
            r0 = r4
            if (r0 == 0) goto L3e
        L30:
            r4 = r0
        L31:
            java.lang.Class<com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler> r0 = com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler r0 = (com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler) r0
            boolean r0 = r0.handle(r4, r2)
            return r0
        L3e:
            com.bytedance.android.live.core.utils.ActivityUtil r0 = com.bytedance.android.live.core.utils.ActivityUtil.LIZ
            r0.getClass()
            android.app.Activity r0 = com.bytedance.android.live.core.utils.ActivityUtil.LIZLLL()
            if (r0 == 0) goto L31
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.StartKtvOrderTabActionHandler.startLive(android.content.Context, java.lang.String):boolean");
    }

    private final boolean isIntercept(String str, Context context) {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) == null || !interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            return false;
        }
        JSONObject jSONObject = new JSONObject(str);
        ALogger.i("StartKtvOrderTabActionHandler", str);
        if (checkScene(jSONObject)) {
            StringBuilder sb = new StringBuilder();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                sb.append(next);
                sb.append("=");
                sb.append(jSONObject.get(next));
                sb.append("&");
            }
            sb.deleteCharAt(sb.length() - 1);
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sslocal://webcast_inroom_ktv_order_panel?");
                sb2.append((Object) sb);
                iBaseLiveActionHandler.handle(context, StringBuilderCache.release(sb2));
            }
            return true;
        }
        ToastUtil.centerToast(R.string.__res_0x7f119697);
        return true;
    }
}
