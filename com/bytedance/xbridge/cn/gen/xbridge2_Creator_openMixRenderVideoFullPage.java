package com.bytedance.xbridge.cn.gen;

import X.AbstractC1141350fhK;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.VideoViewLocationForCommonFeed;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class xbridge2_Creator_openMixRenderVideoFullPage {
    public static IDLXBridgeMethod create() {
        return new AbstractC1141350fhK() { // from class: X.0hjY
            public String d = "";

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                EventBusWrapper.unregister(this);
            }

            {
                EventBusWrapper.register(this);
            }

            @Subscribe
            public final void onEvent(C1215880hdX event) throws JSONException {
                Intrinsics.checkNotNullParameter(event, "event");
                if (TextUtils.equals(event.LIZ, this.d)) {
                    Event event2 = new Event("notification", System.currentTimeMillis(), null);
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("play_state", event.LIZIZ);
                    jSONObject2.put("current_time", Float.valueOf(RangesKt___RangesKt.coerceAtLeast(event.LIZJ, 0L) / 1000.0f));
                    jSONObject2.put("current_item_id", event.LIZLLL);
                    jSONObject2.put("react_id", event.LIZ);
                    jSONObject.put("data", jSONObject2);
                    jSONObject.put("eventName", "video_state_change");
                    event2.setMapParams(C399901aE.LIZ(jSONObject));
                    EventCenter.enqueueEvent(event2);
                }
            }

            public final VideoViewLocationForCommonFeed LIZJ(View view, Aweme aweme) {
                if (view == null) {
                    return null;
                }
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                VideoViewLocationForCommonFeed videoViewLocationForCommonFeed = new VideoViewLocationForCommonFeed();
                videoViewLocationForCommonFeed.setX(iArr[0]);
                videoViewLocationForCommonFeed.setY(iArr[1]);
                videoViewLocationForCommonFeed.setWidth(view.getWidth());
                videoViewLocationForCommonFeed.setHeight(view.getHeight());
                videoViewLocationForCommonFeed.setAid(aweme.getAid());
                videoViewLocationForCommonFeed.setOneOff(true);
                VideoViewLocationForCommonFeed.Companion.setAweme(aweme);
                videoViewLocationForCommonFeed.setToken(System.currentTimeMillis());
                return videoViewLocationForCommonFeed;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x006d A[Catch: Exception -> 0x0175, TryCatch #0 {Exception -> 0x0175, blocks: (B:3:0x004e, B:5:0x0059, B:7:0x0063, B:9:0x0067, B:55:0x016c, B:11:0x006d, B:13:0x007e, B:15:0x008e, B:17:0x00b3, B:21:0x00bc, B:28:0x00ca, B:29:0x00ce, B:30:0x00d2, B:32:0x00da, B:38:0x00e9, B:39:0x00ed, B:40:0x00f6, B:42:0x00fc, B:44:0x0104, B:46:0x010a, B:47:0x010f, B:49:0x0126, B:50:0x012a, B:33:0x00dd, B:53:0x0163), top: B:63:0x004e }] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r21, com.bytedance.ies.xbridge.model.idl.CompletionBlock r22, com.bytedance.ies.xbridge.XBridgePlatformType r23) {
                /*
                    Method dump skipped, instructions count: 420
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1219610hjY.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
            }
        };
    }
}
