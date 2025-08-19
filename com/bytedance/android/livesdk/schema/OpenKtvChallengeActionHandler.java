package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C1929007aH;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1702306eo;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.schema.model.OpenKtvChallengeModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class OpenKtvChallengeActionHandler implements IBaseSchemaHandler<OpenKtvChallengeModel> {
    public static final C1929007aH Companion = new Object() { // from class: X.07aH
    };

    private final String getOpenSource(String str) {
        String targetStr = getTargetStr(str, "enter_method");
        if (targetStr == null) {
            return "";
        }
        return targetStr;
    }

    private final boolean contentKtvChallengePlayMode(OpenKtvChallengeModel openKtvChallengeModel) {
        ArrayList<Integer> playModes;
        if (openKtvChallengeModel != null && (playModes = openKtvChallengeModel.getPlayModes()) != null) {
            return playModes.contains(6);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_open_ktv_challenge");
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.ope42", "gtarstr2", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("OpenKtvChallengeActionHandler", e.toString());
            return "";
        }
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, OpenKtvChallengeModel openKtvChallengeModel) {
        String sourceParams;
        if (context == null || openKtvChallengeModel == null || (sourceParams = openKtvChallengeModel.getSourceParams()) == null) {
            return false;
        }
        try {
            if (!isIntercept(context, openKtvChallengeModel)) {
                startLive(context, sourceParams);
                return true;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.ope42", "h", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    private final boolean isIntercept(Context context, OpenKtvChallengeModel openKtvChallengeModel) {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        if (!contentKtvChallengePlayMode(openKtvChallengeModel)) {
            return false;
        }
        String sourceParams = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) == null || !interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            return false;
        }
        if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isMultiLinkScene()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b07e);
            return true;
        }
        if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isKtvChallengeOpened()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b07c);
            return true;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11b081);
        if (openKtvChallengeModel != null) {
            sourceParams = openKtvChallengeModel.getSourceParams();
        }
        String openSource = getOpenSource(sourceParams);
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter != null) {
            filter.put("open_source", openSource);
        }
        ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).openKtvChallenge(openSource, context);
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
        ALogger.d("OpenKtvChallengeActionHandler", StringBuilderCache.release(sb2));
        if (!(context instanceof Activity)) {
            ActivityUtil.LIZ.getClass();
            context = ActivityUtil.LIZLLL();
        }
        return ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, uri);
    }
}
