package com.tt.miniapphost.ad.banner.pangle;

import android.app.Application;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdLoadType;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapphost.ad.util.TimeLineHelper;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS184S0400000_47;
import kotlin.jvm.internal.ALambdaS983S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class MicroAppPangleHelper {
    public static final Companion Companion = new Companion();
    public static volatile Boolean hasInitSuccess;

    public static final class Companion {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:31:0x003d A[FALL_THROUGH, RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int mapToBannerAdErrCode(int r4) {
            /*
                r3 = this;
                r1 = -11
                if (r4 == r1) goto L44
                r1 = -10
                if (r4 == r1) goto L44
                r1 = -5
                if (r4 == r1) goto L44
                r1 = -4
                if (r4 == r1) goto L44
                r1 = -3
                if (r4 == r1) goto L44
                r1 = -2
                if (r4 == r1) goto L44
                r1 = -1
                r2 = 1003(0x3eb, float:1.406E-42)
                if (r4 == r1) goto L3d
                r1 = 117(0x75, float:1.64E-43)
                if (r4 == r1) goto L3d
                r1 = 118(0x76, float:1.65E-43)
                if (r4 == r1) goto L44
                r1 = 127(0x7f, float:1.78E-43)
                if (r4 == r1) goto L3d
                r1 = 128(0x80, float:1.794E-43)
                if (r4 == r1) goto L3d
                switch(r4) {
                    case -8: goto L44;
                    case 113: goto L44;
                    case 123: goto L3d;
                    case 601: goto L44;
                    case 602: goto L44;
                    case 603: goto L44;
                    case 604: goto L44;
                    case 605: goto L44;
                    case 606: goto L44;
                    case 607: goto L44;
                    case 608: goto L44;
                    case 609: goto L44;
                    case 610: goto L44;
                    case 611: goto L44;
                    case 612: goto L44;
                    case 20001: goto L41;
                    case 40001: goto L44;
                    case 40013: goto L3d;
                    case 40016: goto L3d;
                    case 40029: goto L41;
                    case 40034: goto L3d;
                    case 50001: goto L3d;
                    default: goto L2c;
                }
            L2c:
                switch(r4) {
                    case 101: goto L3d;
                    case 102: goto L44;
                    case 103: goto L44;
                    default: goto L2f;
                }
            L2f:
                switch(r4) {
                    case 107: goto L3d;
                    case 108: goto L3d;
                    case 109: goto L3d;
                    default: goto L32;
                }
            L32:
                switch(r4) {
                    case 40004: goto L3e;
                    case 40005: goto L3e;
                    case 40006: goto L3e;
                    case 40007: goto L3e;
                    case 40008: goto L3e;
                    case 40009: goto L3d;
                    default: goto L35;
                }
            L35:
                switch(r4) {
                    case 40018: goto L3d;
                    case 40019: goto L3d;
                    case 40020: goto L41;
                    case 40021: goto L3d;
                    case 40022: goto L3d;
                    default: goto L38;
                }
            L38:
                r0 = 40026(0x9c5a, float:5.6088E-41)
                if (r0 == r4) goto L41
            L3d:
                return r2
            L3e:
                r2 = 1001(0x3e9, float:1.403E-42)
                return r2
            L41:
                r2 = 1004(0x3ec, float:1.407E-42)
                return r2
            L44:
                r2 = 1000(0x3e8, float:1.401E-42)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapphost.ad.banner.pangle.MicroAppPangleHelper.Companion.mapToBannerAdErrCode(int):int");
        }

        public static final class InitResult {
            public final String failReason;
            public final boolean success;

            public final InitResult copy(boolean z, String str) {
                return new InitResult(z, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof InitResult)) {
                    return false;
                }
                InitResult initResult = (InitResult) obj;
                return this.success == initResult.success && Intrinsics.areEqual(this.failReason, initResult.failReason);
            }

            public int hashCode() {
                int i = (this.success ? 1231 : 1237) * 31;
                String str = this.failReason;
                return i + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InitResult(success=");
                sb.append(this.success);
                sb.append(", failReason=");
                sb.append(this.failReason);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final String getFailReason() {
                return this.failReason;
            }

            public final boolean getSuccess() {
                return this.success;
            }

            public InitResult(boolean z, String str) {
                this.success = z;
                this.failReason = str;
            }
        }

        public final synchronized InitResult initTTAdSdk(Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            Boolean bool = MicroAppPangleHelper.hasInitSuccess;
            if (bool != null) {
                bool.booleanValue();
                return new InitResult(true, null);
            }
            BdpLogger.i("MicroAppPangleHelper", "do init pangle ad");
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.runOnIO();
            return (InitResult) chainCreate.map(new ALambdaS983S0100000_47(application, 19)).getOrThrow();
        }

        private final JSONObject buildJsonPair(String str, String str2) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", str);
            jSONObject.put("value", str2);
            return jSONObject;
        }

        public final String buildVideoUserDataJsonString(BdpAppContext bdpAppContext, MiniAppAdModel miniAppAdModel) {
            JSONObject bdpLog;
            String strOptString;
            String strOptString2;
            String strOptString3;
            String strOptString4;
            JSONArray jSONArray = new JSONArray();
            StringBuilder sb = new StringBuilder();
            try {
                IAppInfo appInfo = bdpAppContext.getAppInfo();
                sb.append(appInfo.getLaunchFrom());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(',');
                String groupId = ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getGroupId();
                String str = "";
                if (groupId == null) {
                    groupId = "";
                }
                sb2.append(groupId);
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(',');
                sb3.append(appInfo.getTtId());
                sb.append(StringBuilderCache.release(sb3));
                SchemaInfo schemeInfo = appInfo.getSchemeInfo();
                String strOptString5 = null;
                if (schemeInfo != null) {
                    bdpLog = schemeInfo.getBdpLog();
                } else {
                    bdpLog = null;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(',');
                if (bdpLog != null) {
                    strOptString = bdpLog.optString("enter_from_merge");
                } else {
                    strOptString = null;
                }
                if (strOptString == null) {
                    strOptString = "";
                }
                sb4.append(strOptString);
                sb.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(',');
                if (bdpLog != null) {
                    strOptString2 = bdpLog.optString("entrance_form");
                } else {
                    strOptString2 = null;
                }
                if (strOptString2 == null) {
                    strOptString2 = "";
                }
                sb5.append(strOptString2);
                sb.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(',');
                if (bdpLog != null) {
                    strOptString3 = bdpLog.optString("enter_position");
                } else {
                    strOptString3 = null;
                }
                if (strOptString3 == null) {
                    strOptString3 = "";
                }
                sb6.append(strOptString3);
                sb.append(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(',');
                String deviceId = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getDeviceId("");
                if (deviceId == null) {
                    deviceId = "";
                }
                sb7.append(deviceId);
                sb.append(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(',');
                if (bdpLog != null) {
                    strOptString4 = bdpLog.optString("author_id");
                } else {
                    strOptString4 = null;
                }
                if (strOptString4 == null) {
                    strOptString4 = "";
                }
                sb8.append(strOptString4);
                sb.append(StringBuilderCache.release(sb8));
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(',');
                String realtimeRoomId = ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getRealtimeRoomId();
                if (realtimeRoomId == null) {
                    realtimeRoomId = "";
                }
                sb9.append(realtimeRoomId);
                sb.append(StringBuilderCache.release(sb9));
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(',');
                if (bdpLog != null) {
                    strOptString5 = bdpLog.optString("is_ad_channel");
                }
                if (strOptString5 != null) {
                    str = strOptString5;
                }
                sb10.append(str);
                sb.append(StringBuilderCache.release(sb10));
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append(',');
                sb11.append(appInfo.getLocation());
                sb.append(StringBuilderCache.release(sb11));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ban.pan24.mic12", "buviusdjstr", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("MicroAppPangleHelper", e);
            }
            Companion companion = MicroAppPangleHelper.Companion;
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "append.toString()");
            jSONArray.put(companion.buildJsonPair("inner_media_args", string));
            String string2 = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "JSONArray().apply {\n    …\n            }.toString()");
            return string2;
        }

        public final void createVideoView(final BdpAppContext appContext, final MiniAppAdModel showModel, final AdCallback callback, final TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(showModel, "showModel");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(rewardVideoAdListener, "rewardVideoAdListener");
            BdpLogger.d("MicroAppPangleHelper", "createVideoView");
            final Application applicationContext = appContext.getApplicationContext();
            final TimeLineHelper timeLineHelper = new TimeLineHelper(appContext, UGCMonitor.TYPE_VIDEO);
            timeLineHelper.startCreate();
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.runOnIO();
            chainCreate.map(new ALambdaS184S0400000_47(applicationContext, showModel, callback, timeLineHelper, 4)).map(new Function2<Flow, Unit, Unit>() { // from class: com.tt.miniapphost.ad.banner.pangle.MicroAppPangleHelper$Companion$createVideoView$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Unit unit) throws JSONException {
                    Flow map = flow;
                    Unit unit2 = unit;
                    Intrinsics.checkNotNullParameter(map, "$this$map");
                    if (unit2 == null) {
                        showModel.onAdError(1003, "flow is null", 1, "F");
                        callback.onFailure(1003, "flow is null", 1, "F");
                        return null;
                    }
                    BdpAppContext bdpAppContext = appContext;
                    MiniAppAdModel miniAppAdModel = showModel;
                    AdEventServiceImpl.videoAdRequest(true, bdpAppContext, miniAppAdModel.adUnitId, null, miniAppAdModel.multiMode, miniAppAdModel.multitonRewardTimes);
                    AdSlot.Builder builder = new AdSlot.Builder();
                    builder.setCodeId(showModel.csjadUnitId);
                    builder.setSupportDeepLink(true);
                    builder.setAdCount(1);
                    builder.setAdLoadType(TTAdLoadType.PRELOAD);
                    builder.setUserData(MicroAppPangleHelper.Companion.buildVideoUserDataJsonString(appContext, showModel));
                    AdSlot adSlotBuild = builder.build();
                    TTAdNative tTAdNativeCreateAdNative = TTAdSdk.getAdManager().createAdNative(applicationContext);
                    final TTAdNative.RewardVideoAdListener rewardVideoAdListener2 = rewardVideoAdListener;
                    final TimeLineHelper timeLineHelper2 = timeLineHelper;
                    tTAdNativeCreateAdNative.loadRewardVideoAd(adSlotBuild, new TTAdNative.RewardVideoAdListener() { // from class: com.tt.miniapphost.ad.banner.pangle.MicroAppPangleHelper$Companion$createVideoView$2.1
                        @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
                        public void onRewardVideoCached() {
                            rewardVideoAdListener2.onRewardVideoCached();
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
                        public void onRewardVideoAdLoad(TTRewardVideoAd tTRewardVideoAd) {
                            rewardVideoAdListener2.onRewardVideoAdLoad(tTRewardVideoAd);
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
                        public void onRewardVideoCached(TTRewardVideoAd tTRewardVideoAd) {
                            if (tTRewardVideoAd != null) {
                                timeLineHelper2.renderAdSuccess();
                            }
                            rewardVideoAdListener2.onRewardVideoCached(tTRewardVideoAd);
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener, com.bytedance.sdk.openadsdk.common.CommonListener
                        public void onError(int i, String str) {
                            rewardVideoAdListener2.onError(i, str);
                        }
                    });
                    return Unit.INSTANCE;
                }
            }).start();
        }
    }
}
