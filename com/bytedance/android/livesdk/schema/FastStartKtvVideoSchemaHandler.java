package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C0C5M;
import X.C0C6Q;
import X.C0CCE;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C269780Aaz;
import X.C274780Aj3;
import X.C310440BzT;
import X.C312180C5l;
import X.C312290C5w;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC308780Bwn;
import X.InterfaceC312270C5u;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.FastStartKtvVideoModel;
import com.bytedance.android.livesdk.config.LIVE_VIDEO_KTV_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_VIDEO_KTV_PERFORMANCE_LIMIT;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class FastStartKtvVideoSchemaHandler implements IBaseSchemaHandler<FastStartKtvVideoModel> {
    public static final C312180C5l Companion = new Object() { // from class: X.0C5l
    };

    public final boolean roomSupportVideoKtv() {
        if (!LIVE_VIDEO_KTV_ENABLE.INSTANCE.getValue().booleanValue()) {
            return false;
        }
        float score = DeviceScoreHelper.getScore(true);
        if (score > 0.0f && score < LIVE_VIDEO_KTV_PERFORMANCE_LIMIT.INSTANCE.getValue().floatValue()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_fast_ktv_live");
        }
        return false;
    }

    private final void openMultipleKtv(FastStartKtvVideoModel fastStartKtvVideoModel) {
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
        DataCenter value;
        if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isKtvComponentV2Enable()) {
            Boolean bool = Boolean.TRUE;
            String enterMethod = fastStartKtvVideoModel.getEnterMethod();
            if (enterMethod == null) {
                enterMethod = "";
            }
            ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).sendKtvComponentV2Command(new C269780Aaz(1, bool, enterMethod, null, bool, fastStartKtvVideoModel.getEnterMethod(), null, null, CameraPositionSearchWaitTime.DEFAULT));
            return;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1()) == null || (value = interfaceC1162704ZyYl1.getValue()) == null) {
            return;
        }
        value.lambda$put$1("cmd_open_ktv_component_with_link_check", new Pair(Boolean.TRUE, fastStartKtvVideoModel.getEnterMethod()));
    }

    public final void initPageLogger(FastStartKtvVideoModel fastStartKtvVideoModel) {
        Intrinsics.checkNotNullParameter(fastStartKtvVideoModel, "fastStartKtvVideoModel");
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter.getMap().get("enter_method") == null) {
            Map<String, String> map = filter.getMap();
            Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
            map.put("enter_method", fastStartKtvVideoModel.getEnterMethod());
        }
        if (filter.getMap().get("open_source") == null) {
            Map<String, String> map2 = filter.getMap();
            Intrinsics.checkNotNullExpressionValue(map2, "getMap(...)");
            map2.put("open_source", fastStartKtvVideoModel.getEnterMethod());
        }
        if (filter.getMap().get("source") == null) {
            Map<String, String> map3 = filter.getMap();
            Intrinsics.checkNotNullExpressionValue(map3, "getMap(...)");
            map3.put("source", fastStartKtvVideoModel.getEnterMethod());
        }
        if (filter.getMap().get("enter_from_merge") == null) {
            Map<String, String> map4 = filter.getMap();
            Intrinsics.checkNotNullExpressionValue(map4, "getMap(...)");
            map4.put("enter_from_merge", fastStartKtvVideoModel.getEnterFromMerge());
        }
    }

    private final boolean isIntercept(FastStartKtvVideoModel fastStartKtvVideoModel) {
        boolean z;
        Integer numValueOf;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
        DataCenter value;
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl12;
        DataCenter value2;
        RoomContext roomContextLIZLLL;
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl13;
        DataCenter value3;
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl14;
        DataCenter value4;
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl15;
        DataCenter value5;
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl16;
        DataCenter value6;
        C0C6Q c0c6qLLJZIJLIL;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epXm1;
        C310440BzT value7;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value8;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epHn1;
        C0CCE value9;
        C0C5M c0c5mLJJIII;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epIn1;
        InterfaceC312270C5u value10;
        C312290C5w c312290C5wLJJIII;
        Integer numValueOf2;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        if (fastStartKtvVideoModel == null) {
            return true;
        }
        Integer scene = fastStartKtvVideoModel.getScene();
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL2.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
            RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL3 != null && (interfaceC1702406epIn1 = roomContextLIZLLL3.in1()) != null && (value10 = interfaceC1702406epIn1.getValue()) != null && (c312290C5wLJJIII = value10.LJJIII()) != null && (numValueOf2 = Integer.valueOf(c312290C5wLJJIII.LIZ)) != null && (numValueOf2.intValue() == 5 || numValueOf2.intValue() == 2 || numValueOf2.intValue() == 9)) {
                ToastUtil.centerToast(R.string.__res_0x7f11b084);
                return true;
            }
            RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL4 != null && (interfaceC1702406epHn1 = roomContextLIZLLL4.hn1()) != null && (value9 = interfaceC1702406epHn1.getValue()) != null && (c0c5mLJJIII = value9.LJJIII()) != null) {
                numValueOf = Integer.valueOf(c0c5mLJJIII.LIZ);
            } else {
                numValueOf = null;
            }
            RoomContext roomContextLIZLLL5 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL5 != null && (interfaceC1702406epXm1 = roomContextLIZLLL5.xm1()) != null && (value7 = interfaceC1702406epXm1.getValue()) != null && (interfaceC1162204ZtBl1 = value7.bl1()) != null && (value8 = interfaceC1162204ZtBl1.getValue()) != null) {
                boolValueOf = Boolean.valueOf(CollectionsKt___CollectionsKt.contains(value8, fastStartKtvVideoModel.getKtvType()));
            } else {
                boolValueOf = null;
            }
            InterfaceC308780Bwn interfaceC308780BwnTeamFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).teamFightService();
            if (interfaceC308780BwnTeamFightService != null && (c0c6qLLJZIJLIL = interfaceC308780BwnTeamFightService.LLJZIJLIL()) != null) {
                boolValueOf2 = Boolean.valueOf(c0c6qLLJZIJLIL.LLLLIL());
            } else {
                boolValueOf2 = null;
            }
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolValueOf2, bool)) {
                ToastUtil.centerToast(R.string.__res_0x7f1193b4);
                return true;
            }
            if (Intrinsics.areEqual(scene, numValueOf)) {
                if (Intrinsics.areEqual(boolValueOf, bool)) {
                    ToastUtil.centerToast(R.string.__res_0x7f119e90);
                    return true;
                }
                Integer ktvType = fastStartKtvVideoModel.getKtvType();
                if (ktvType != null && ktvType.intValue() == 10) {
                    RoomContext roomContextLIZLLL6 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                    if (roomContextLIZLLL6 != null && (interfaceC1162704ZyYl16 = roomContextLIZLLL6.yl1()) != null && (value6 = interfaceC1162704ZyYl16.getValue()) != null) {
                        value6.lambda$put$1("cmd_toast_when_open_ktv_by_schema", C1621630sBy.LJJIII(R.string.__res_0x7f11ae86));
                    }
                    openMultipleKtv(fastStartKtvVideoModel);
                    initPageLogger(fastStartKtvVideoModel);
                }
                return true;
            }
            if (numValueOf != null && (numValueOf.intValue() == 8 || numValueOf.intValue() == 12)) {
                if (Intrinsics.areEqual(boolValueOf, bool)) {
                    ToastUtil.centerToast(R.string.__res_0x7f119e90);
                    return true;
                }
                Intrinsics.checkNotNull(numValueOf);
                int iIntValue = numValueOf.intValue();
                Intrinsics.checkNotNull(scene);
                int iIntValue2 = scene.intValue();
                Integer uiLayout = fastStartKtvVideoModel.getUiLayout();
                Intrinsics.checkNotNull(uiLayout);
                switchScene(iIntValue, iIntValue2, uiLayout.intValue(), fastStartKtvVideoModel.getEnterFromMerge());
                Integer ktvType2 = fastStartKtvVideoModel.getKtvType();
                if (ktvType2 != null && ktvType2.intValue() == 10) {
                    RoomContext roomContextLIZLLL7 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                    if (roomContextLIZLLL7 != null && (interfaceC1162704ZyYl15 = roomContextLIZLLL7.yl1()) != null && (value5 = interfaceC1162704ZyYl15.getValue()) != null) {
                        value5.lambda$put$1("cmd_toast_when_open_ktv_by_schema", C1621630sBy.LJJIII(R.string.__res_0x7f1192e3));
                    }
                    if (scene.intValue() == 8) {
                        RoomContext roomContextLIZLLL8 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                        if (roomContextLIZLLL8 != null && (interfaceC1162704ZyYl14 = roomContextLIZLLL8.yl1()) != null && (value4 = interfaceC1162704ZyYl14.getValue()) != null) {
                            value4.lambda$put$1("cmd_func_type_when_open_ktv_by_schema", "radio");
                        }
                    } else if (scene.intValue() == 12 && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && (interfaceC1162704ZyYl13 = roomContextLIZLLL.yl1()) != null && (value3 = interfaceC1162704ZyYl13.getValue()) != null) {
                        value3.lambda$put$1("cmd_func_type_when_open_ktv_by_schema", "party");
                    }
                    openMultipleKtv(fastStartKtvVideoModel);
                    initPageLogger(fastStartKtvVideoModel);
                    return true;
                }
                return true;
            }
            if (Intrinsics.areEqual(boolValueOf, bool)) {
                ToastUtil.centerToast(R.string.__res_0x7f119e90);
                return true;
            }
            RoomContext roomContextLIZLLL9 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL9 != null && (interfaceC1162704ZyYl12 = roomContextLIZLLL9.yl1()) != null && (value2 = interfaceC1162704ZyYl12.getValue()) != null) {
                value2.lambda$put$1("cmd_toast_when_open_ktv_by_schema", C1621630sBy.LJJIII(R.string.__res_0x7f1192e3));
            }
            RoomContext roomContextLIZLLL10 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL10 != null && (interfaceC1162704ZyYl1 = roomContextLIZLLL10.yl1()) != null && (value = interfaceC1162704ZyYl1.getValue()) != null) {
                value.lambda$put$1("cmd_init_video_talk_room_with_pending_schema_config", fastStartKtvVideoModel);
            }
            initPageLogger(fastStartKtvVideoModel);
            return true;
        }
        if (scene == null || ((scene.intValue() != 8 && scene.intValue() != 12) || roomSupportVideoKtv())) {
            return false;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a7c7);
        return true;
    }

    private final boolean startLive(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://video_record?record_type=live&source_params=");
        sb.append(str);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startLive ");
        sb2.append(uri);
        ALogger.d("FastStartKtvVideoSchemaHandler", StringBuilderCache.release(sb2));
        return ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, uri);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, FastStartKtvVideoModel fastStartKtvVideoModel) {
        if (context == null || fastStartKtvVideoModel == null) {
            return false;
        }
        try {
            if (!isIntercept(fastStartKtvVideoModel)) {
                String jSONString = JsonUtil.toJSONString(fastStartKtvVideoModel);
                Intrinsics.checkNotNull(jSONString);
                startLive(context, jSONString);
                return true;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.fas18", "h", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    public final void switchScene(int i, int i2, int i3, String str) {
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).switchScene(i, i2, str, Integer.valueOf(i3));
    }
}
