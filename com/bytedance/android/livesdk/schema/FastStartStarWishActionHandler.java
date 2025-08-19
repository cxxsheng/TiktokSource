package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C0AT1;
import X.C0BH8;
import X.C0C7H;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.revenue.starwish.StarWishOutService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.schema.model.FastStartStarWishSchemeModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class FastStartStarWishActionHandler implements IBaseSchemaHandler<FastStartStarWishSchemeModel> {
    public static final C0BH8 Companion = new Object() { // from class: X.0BH8
    };

    private final boolean checkOpenPlayModeEnable() {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.getStarWishService();
            return true;
        }
        return true;
    }

    private final void openStarWish() {
        C0AT1 starWishService;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyJl1;
        ArrayList<Integer> value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyJl1 = roomContextLIZLLL.Jl1()) != null && (value = interfaceC1162704ZyJl1.getValue()) != null) {
            value.add(34);
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (starWishService = iInteractService.getStarWishService()) != null) {
            ((StarWishOutService) starWishService).LIZ();
        }
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_open_star_wish");
        }
        return false;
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.fas5", "gtarstr2", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("OpenKtvChallengeActionHandler", e.toString());
            return "";
        }
    }

    private final int getTargetValue(String str, String str2) {
        int iOptInt = 0;
        if (str == null) {
            return 0;
        }
        try {
            iOptInt = new JSONObject(str).optInt(str2);
            return iOptInt;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.fas5", "gtarva", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("OpenKtvChallengeActionHandler", e.toString());
            return iOptInt;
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
    public boolean handle(Context context, FastStartStarWishSchemeModel fastStartStarWishSchemeModel) {
        String sourceParams;
        Integer numValueOf;
        RoomContext roomContextLIZLLL;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle ");
        sb.append(fastStartStarWishSchemeModel);
        ALogger.d("FastStartStarWishActionHandler", StringBuilderCache.release(sb));
        if (context == null || fastStartStarWishSchemeModel == null || (sourceParams = fastStartStarWishSchemeModel.getSourceParams()) == null) {
            return false;
        }
        try {
            numValueOf = null;
            roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.fas5", "h", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null) {
                numValueOf = Integer.valueOf(iInteractService.getCurrentScene());
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() == 0) {
                    ToastUtil.centerToast(R.string.__res_0x7f11afcd);
                    return true;
                }
                if (numValueOf.intValue() == 12 || numValueOf.intValue() == 8 || numValueOf.intValue() == 5 || numValueOf.intValue() == 16) {
                    if (checkOpenPlayModeEnable()) {
                        openStarWish();
                        return true;
                    }
                    return true;
                }
            }
            ToastUtil.centerToast(R.string.__res_0x7f11afcd);
            return true;
        }
        if (C0C7H.LJIIJ().LJIIL()) {
            ToastUtil.centerToast(R.string.__res_0x7f119d2f);
            return true;
        }
        startLive(context, sourceParams);
        return true;
    }
}
