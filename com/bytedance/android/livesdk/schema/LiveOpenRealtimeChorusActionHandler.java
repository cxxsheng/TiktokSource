package com.bytedance.android.livesdk.schema;

import O.O;
import X.C1945107cs;
import X.C1945207ct;
import X.C309360Bxj;
import X.C310600Bzj;
import X.InterfaceC1162204Zt;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.utils.JsonUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class LiveOpenRealtimeChorusActionHandler implements IBaseSchemaHandler<C1945107cs> {
    public static final C1945207ct Companion = new Object() { // from class: X.07ct
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_open_real_time_chorus");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, C1945107cs c1945107cs) {
        String sourceParams;
        if (context == null || c1945107cs == null || (sourceParams = c1945107cs.getSourceParams()) == null) {
            return false;
        }
        try {
            if (!isIntercept(context, sourceParams)) {
                startLive(context, sourceParams);
                return true;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.sc.liv724", "h", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.i("LiveOpenRealtimeChorusActionHandler", O.C("handle exception: ", th.getMessage()));
            return true;
        }
    }

    private final boolean startLive(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_open_live?source_params=");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Uri uri = Uri.parse(strRelease);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startLive: ");
        sb2.append(strRelease);
        ALogger.i("LiveOpenRealtimeChorusActionHandler", StringBuilderCache.release(sb2));
        if (!(context instanceof Activity)) {
            ActivityUtil.LIZ.getClass();
            context = ActivityUtil.LIZLLL();
        }
        return ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, uri);
    }

    private final boolean isIntercept(Context context, String str) {
        IRoom value;
        int currentScene;
        Context contextLIZLLL = context;
        if (!Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            return false;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
            if (C310600Bzj.LIZ()) {
                ToastUtil.centerToast(R.string.__res_0x7f11acc4);
                return true;
            }
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (currentScene = iInteractService.getCurrentScene()) != 0) {
                JSONObject jsonObject = JsonUtilsKt.toJsonObject(str);
                int iOptInt = jsonObject.optInt("uilayout", 61);
                int iOptInt2 = jsonObject.optInt(Scene.SCENE_SERVICE, 9);
                String strOptString = jsonObject.optString("enter_from_merge");
                IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService2 != null) {
                    if (!(contextLIZLLL instanceof Activity)) {
                        ActivityUtil.LIZ.getClass();
                        contextLIZLLL = ActivityUtil.LIZLLL();
                    }
                    iInteractService2.switchSceneWithConfirmCheck(contextLIZLLL, currentScene, iOptInt2, strOptString, Integer.valueOf(iOptInt), 8);
                }
            } else {
                IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService3 != null) {
                    iInteractService3.initAndTurnOnChorusKTV();
                    return true;
                }
            }
            return true;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11acc3);
        return true;
    }
}
