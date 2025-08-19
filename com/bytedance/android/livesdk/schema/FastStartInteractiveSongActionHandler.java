package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C0BHC;
import X.C0BHE;
import X.C0C1Y;
import X.C0C7H;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.schema.model.FastStartInteractiveSongSchemeModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class FastStartInteractiveSongActionHandler implements IBaseSchemaHandler<FastStartInteractiveSongSchemeModel> {
    public static final C0BHC Companion = new Object() { // from class: X.0BHC
    };

    private final boolean checkAudioSceneOpenPlayModeEnable() {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || !iInteractService.isPaidInteractAudienceOnOrBiddingOpen()) {
            return true;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a334);
        return false;
    }

    private final boolean checkVideoSceneOpenPlayModeEnable() {
        C0C1Y selfDisciplineService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && iInteractService.isPaidInteractAudienceOnOrBiddingOpen()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a334);
            return false;
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 == null || (selfDisciplineService = iInteractService2.getSelfDisciplineService()) == null || !selfDisciplineService.isSelfDisciplineOn()) {
            return true;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a4b4);
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_start_multi_order_sing");
        }
        return false;
    }

    private final void openInteractiveSong(String str) {
        C0BHE interactiveSongService;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyJl1;
        String targetStr = getTargetStr(str, "enter_from");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyJl1 = roomContextLIZLLL.Jl1()) != null) {
            interfaceC1162704ZyJl1.setValue(CollectionsKt__CollectionsKt.arrayListOf(19));
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interactiveSongService = iInteractService.getInteractiveSongService()) != null) {
            interactiveSongService.P(targetStr);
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.fas9", "gtarstr2", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("FastStartSelfDisciplineActionHandler", e.toString());
            return "";
        }
    }

    private final boolean startLive(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://video_record?record_type=live&source_params=");
        sb.append(str);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            return iBaseLiveActionHandler.handle(context, uri);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, FastStartInteractiveSongSchemeModel fastStartInteractiveSongSchemeModel) {
        String sourceParams;
        Integer numValueOf;
        boolean z;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        if (context == null || fastStartInteractiveSongSchemeModel == null || (sourceParams = fastStartInteractiveSongSchemeModel.getSourceParams()) == null) {
            return false;
        }
        try {
            numValueOf = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
                z = true;
            } else {
                z = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.fas9", "h", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (z) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null) {
                numValueOf = Integer.valueOf(iInteractService.getCurrentScene());
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() == 0) {
                    ToastUtil.centerToast(R.string.__res_0x7f119d3c);
                    return true;
                }
                if (numValueOf.intValue() != 12 && numValueOf.intValue() != 8) {
                    if (numValueOf.intValue() == 5) {
                        if (checkAudioSceneOpenPlayModeEnable()) {
                            openInteractiveSong(sourceParams);
                            return true;
                        }
                    } else if (numValueOf.intValue() == 16) {
                        openInteractiveSong(sourceParams);
                        return true;
                    }
                } else {
                    if (LiveFlavorUtils.isDylite) {
                        ToastUtil.centerToast(R.string.__res_0x7f11a27e);
                        return false;
                    }
                    if (checkVideoSceneOpenPlayModeEnable()) {
                        openInteractiveSong(sourceParams);
                        return true;
                    }
                }
                return true;
            }
            ToastUtil.centerToast(R.string.__res_0x7f119d3c);
            return true;
        }
        if (C0C7H.LJIIJ().LJIIL()) {
            ToastUtil.centerToast(R.string.__res_0x7f119d2f);
            return true;
        }
        if (LiveFlavorUtils.isDylite && StringsKt__StringsJVMKt.equals$default(getTargetStr(sourceParams, "live_scene"), UGCMonitor.TYPE_VIDEO, false, 2, null)) {
            ToastUtil.centerToast(R.string.__res_0x7f11a27e);
            return false;
        }
        startLive(context, sourceParams);
        return true;
    }
}
