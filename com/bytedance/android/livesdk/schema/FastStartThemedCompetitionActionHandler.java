package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C0BHF;
import X.C0C7H;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC311130C1k;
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
import com.bytedance.android.livesdk.schema.model.FastStartThemedCompetitionSchemaModel;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class FastStartThemedCompetitionActionHandler implements IBaseSchemaHandler<FastStartThemedCompetitionSchemaModel> {
    public static final C0BHF Companion = new Object() { // from class: X.0BHF
    };

    private final void openThemedCompetition() {
        InterfaceC311130C1k themedCompetitionService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && Intrinsics.areEqual(iInteractService.isThemedCompetitionOn(), Boolean.TRUE)) {
            ToastUtil.centerToast(R.string.__res_0x7f11b141);
            return;
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 == null || (themedCompetitionService = iInteractService2.getThemedCompetitionService()) == null) {
            return;
        }
        themedCompetitionService.k9("theme_convenient");
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_start_themed_competition");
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
            interfaceC1162704ZyJl12.setValue(CollectionsKt__CollectionsKt.arrayListOf(22));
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
        ALogger.i("FastStartThemedCompetitionActionHandler", StringBuilderCache.release(sb));
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.updateSwitchSceneSource(getTargetStr(str, "source"));
        }
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 != null && (interfaceC1702406epZl1 = roomContextLIZLLL3.zl1()) != null && (value2 = interfaceC1702406epZl1.getValue()) != null) {
            value2.lambda$put$1("cmd_init_video_talk_room_with_pending_play_mode", 22);
        }
    }

    private final void switchToVoiceChat(String str) {
        ArrayList<Integer> value;
        InterfaceC1702406ep<DataCenter> interfaceC1702406epZl1;
        DataCenter value2;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyJl1;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyJl12;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyJl12 = roomContextLIZLLL.Jl1()) != null) {
            interfaceC1162704ZyJl12.setValue(CollectionsKt__CollectionsKt.arrayListOf(22));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchToVoiceChat ");
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1162704ZyJl1 = roomContextLIZLLL2.Jl1()) != null) {
            value = interfaceC1162704ZyJl1.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        ALogger.i("FastStartThemedCompetitionActionHandler", StringBuilderCache.release(sb));
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.updateSwitchSceneSource(getTargetStr(str, "source"));
        }
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 != null && (interfaceC1702406epZl1 = roomContextLIZLLL3.zl1()) != null && (value2 = interfaceC1702406epZl1.getValue()) != null) {
            value2.lambda$put$1("cmd_init_voice_chat_room_with_pending_play_mode", 22);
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.fas25", "gtarstr2", "org/json/JSONException", ProfileManager.VERSION);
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
        ALogger.i("FastStartThemedCompetitionActionHandler", StringBuilderCache.release(sb2));
        return ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, uri);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, FastStartThemedCompetitionSchemaModel fastStartThemedCompetitionSchemaModel) {
        String sourceParams;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        LiveMode value;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        if (context == null || fastStartThemedCompetitionSchemaModel == null || (sourceParams = fastStartThemedCompetitionSchemaModel.getSourceParams()) == null) {
            return false;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(sourceParams);
        Intrinsics.checkNotNull(stringBuffer);
        stringBuffer.insert(StringsKt__StringsKt.getLastIndex(stringBuffer), ",\"play_mode\":[\"22\"]");
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C04YG c04yg = RoomContext.R9;
        Integer numValueOf = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (interfaceC1702306eoYl1 = roomContextLIZLLL2.Yl1()) != null) {
                value = interfaceC1702306eoYl1.getValue();
            } else {
                value = null;
            }
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null) {
                numValueOf = Integer.valueOf(iInteractService.getCurrentScene());
            }
            if (value == LiveMode.VIDEO) {
                if (numValueOf != null) {
                    if (numValueOf.intValue() != 0 && numValueOf.intValue() != 4) {
                        if (numValueOf.intValue() == 12 || numValueOf.intValue() == 8 || numValueOf.intValue() == 16) {
                            openThemedCompetition();
                        }
                    } else {
                        switchToVideoTalk(string);
                        return true;
                    }
                }
                ToastUtil.centerToast(R.string.__res_0x7f11b14a);
                return true;
            }
            if (value == LiveMode.AUDIO) {
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 0) {
                        switchToVoiceChat(string);
                        return true;
                    }
                    if (numValueOf.intValue() == 5 || numValueOf.intValue() == 9 || numValueOf.intValue() == 16) {
                        openThemedCompetition();
                        return true;
                    }
                }
                ToastUtil.centerToast(R.string.__res_0x7f11b140);
                return true;
            }
            return true;
        }
        if (C0C7H.LJIIJ().LJIIL()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b146);
            return true;
        }
        startLive(context, string);
        return true;
    }
}
