package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C0BHA;
import X.C0C1Y;
import X.C0C58;
import X.C0C7H;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.schema.model.FastStartSelfDisciplineSchemeModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class FastStartSelfDisciplineActionHandler implements IBaseSchemaHandler<FastStartSelfDisciplineSchemeModel> {
    public static final C0BHA Companion = new Object() { // from class: X.0BHA
    };

    private final void openSelfDiscipline() {
        C0C1Y selfDisciplineService;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyJl1;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyJl12;
        C04YG c04yg = RoomContext.R9;
        ArrayList<Integer> value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyJl12 = roomContextLIZLLL.Jl1()) != null) {
            interfaceC1162704ZyJl12.setValue(CollectionsKt__CollectionsKt.arrayListOf(17));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openSelfDiscipline ");
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1162704ZyJl1 = roomContextLIZLLL2.Jl1()) != null) {
            value = interfaceC1162704ZyJl1.getValue();
        }
        sb.append(value);
        ALogger.d("FastStartSelfDisciplineActionHandler", StringBuilderCache.release(sb));
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (selfDisciplineService = iInteractService.getSelfDisciplineService()) != null) {
            selfDisciplineService.fastStartSelfDiscipline();
        }
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_start_self_discipline");
        }
        return false;
    }

    private final void switchToVideoTalk(String str) {
        ArrayList<Integer> value;
        InterfaceC1702406ep<DataCenter> interfaceC1702406epZl1;
        DataCenter value2;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyJl1;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyJl12;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyJl12 = roomContextLIZLLL.Jl1()) != null) {
            interfaceC1162704ZyJl12.setValue(CollectionsKt__CollectionsKt.arrayListOf(17));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchToVideoTalk ");
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1162704ZyJl1 = roomContextLIZLLL2.Jl1()) != null) {
            value = interfaceC1162704ZyJl1.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        ALogger.d("FastStartSelfDisciplineActionHandler", StringBuilderCache.release(sb));
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.updateSwitchSceneSource(getTargetStr(str, "source"));
        }
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 != null && (interfaceC1702406epZl1 = roomContextLIZLLL3.zl1()) != null && (value2 = interfaceC1702406epZl1.getValue()) != null) {
            value2.lambda$put$1("cmd_init_video_talk_room_with_pending_play_mode", 17);
        }
    }

    private final String getTargetStr(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            String strOptString = new JSONObject(str).optString(str2);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.fas8", "gtarstr2", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("FastStartSelfDisciplineActionHandler", e.toString());
            return "";
        }
    }

    private final boolean startLive(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://video_record?record_type=live&source_params=");
        sb.append(str);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startLive ");
        sb2.append(uri);
        ALogger.d("FastStartSelfDisciplineActionHandler", StringBuilderCache.release(sb2));
        return ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, uri);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, FastStartSelfDisciplineSchemeModel fastStartSelfDisciplineSchemeModel) {
        String sourceParams;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        if (context == null || fastStartSelfDisciplineSchemeModel == null || (sourceParams = fastStartSelfDisciplineSchemeModel.getSourceParams()) == null) {
            return false;
        }
        try {
            Integer numValueOf = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null && (numValueOf = Integer.valueOf(iInteractService.getCurrentScene())) != null && numValueOf.intValue() == 0) {
                    switchToVideoTalk(sourceParams);
                    return true;
                }
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 4) {
                        if (C0C58.LJIIL().LJIJJLI > 0) {
                            ToastUtil.centerToast(R.string.__res_0x7f11aefc);
                            return true;
                        }
                        switchToVideoTalk(sourceParams);
                        return true;
                    }
                    if (numValueOf.intValue() == 12 || numValueOf.intValue() == 8) {
                        openSelfDiscipline();
                        return true;
                    }
                }
                ToastUtil.centerToast(R.string.__res_0x7f11aefc);
                return true;
            }
            if (C0C7H.LJIIJ().LJIIL()) {
                ToastUtil.centerToast(R.string.__res_0x7f11aeef);
                return true;
            }
            startLive(context, sourceParams);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.fas8", "h", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }
}
