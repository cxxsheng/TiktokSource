package com.tt.miniapp.card;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Surface;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessType;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS65S2100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CardCommandHelper {
    public static final CardCommandHelper INSTANCE = new CardCommandHelper();
    public static final Set<String> mCommandList = SetsKt__SetsKt.setOf((Object[]) new String[]{"command_create_card", "command_show_card", "command_hide_card", "command_close_card", "command_update_card", "command_card_cast_start", "command_card_cast_pause", "command_card_cast_resume", "command_card_cast_stop", "command_card_cast_update", "command_live_message", "command_card_bind_surface", "command_card_surface_change", "command_card_surface_destroyed", "command_card_on_touch", "command_card_blank_event"});
    public static final Lazy ipcProvider$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(521));

    private final MiniAppCardIpcProvider getIpcProvider() {
        return (MiniAppCardIpcProvider) ipcProvider$delegate.getValue();
    }

    private final int getCardIdFromParam(Bundle bundle) {
        return bundle.getInt("card_id", -1);
    }

    public final boolean shouldHandle(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        return mCommandList.contains(command);
    }

    public final Bundle executeMethod(String command, String appId, Bundle param, @Callback IpcBaseCallback<Bundle> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(param, "param");
        LaunchInfo bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(appId);
        if (bindLaunchInfo == null) {
            return null;
        }
        if (bindLaunchInfo.getProcessType() == ProcessType.Host) {
            handleCommandDirectly(appId, command, param, ipcBaseCallback);
            return null;
        }
        getIpcProvider().executeCommand(appId, command, param, ipcBaseCallback);
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final Bundle handleCommandDirectly(String appId, String command, Bundle param, IpcBaseCallback<Bundle> ipcBaseCallback) {
        String string;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleCommand, appId=");
        sb.append(appId);
        sb.append(", command=");
        sb.append(command);
        BdpLogger.i("CardCommandHelper", StringBuilderCache.release(sb));
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
        if (appContextByAppId == null) {
            return null;
        }
        MiniAppCardService miniAppCardService = (MiniAppCardService) appContextByAppId.getService(MiniAppCardService.class);
        int cardIdFromParam = getCardIdFromParam(param);
        switch (command.hashCode()) {
            case -1518699596:
                if (!command.equals("command_card_blank_event") || (string = param.getString("mini_app_card_blank_param")) == null || string.length() == 0) {
                    return null;
                }
                miniAppCardService.blankCheckEvent(string);
                return null;
            case -875976664:
                if (command.equals("command_live_message")) {
                    String string2 = param.getString("live_message");
                    String string3 = param.getString("event_name");
                    if (string3 == null || string3.length() == 0 || string2 == null || string2.length() == 0) {
                        return null;
                    }
                    BdpPool.executeQuickly(new ALambdaS65S2100000_11(appContextByAppId, string3, string2, 5));
                    return null;
                }
                return null;
            case 523683833:
                if (command.equals("command_hide_card")) {
                    miniAppCardService.hideCard(cardIdFromParam);
                    return null;
                }
                return null;
            case 608819819:
                if (command.equals("command_close_card")) {
                    miniAppCardService.closeCard(cardIdFromParam);
                    return null;
                }
                return null;
            case 619230674:
                if (command.equals("command_update_card")) {
                    miniAppCardService.updateCardSize(cardIdFromParam, param.getInt("width", -1), param.getInt("height", -1));
                    return null;
                }
                return null;
            case 675037597:
                if (command.equals("command_card_surface_change")) {
                    miniAppCardService.onSurfaceChanged(cardIdFromParam, (Surface) param.getParcelable("cast_surface"), param.getInt("mini_app_card_surface_width", -1), param.getInt("mini_app_card_surface_height", -1));
                    return null;
                }
                return null;
            case 699102591:
                if (command.equals("command_create_card")) {
                    miniAppCardService.createCard(cardIdFromParam, param.getInt("width", -1), param.getInt("height", -1), ipcBaseCallback);
                    return null;
                }
                return null;
            case 1022253298:
                if (command.equals("command_card_cast_resume")) {
                    miniAppCardService.resumeCast(cardIdFromParam);
                    return null;
                }
                return null;
            case 1117833614:
                if (command.equals("command_card_cast_update")) {
                    miniAppCardService.updateCastConfig(cardIdFromParam, param.getInt("fps", -1));
                    return null;
                }
                return null;
            case 1186545542:
                if (command.equals("command_card_bind_surface")) {
                    miniAppCardService.onSurfaceCreate(cardIdFromParam, (Surface) param.getParcelable("cast_surface"), param.getInt("mini_app_card_surface_width", -1), param.getInt("mini_app_card_surface_height", -1), ipcBaseCallback);
                    return null;
                }
                return null;
            case 1328867130:
                if (command.equals("command_card_on_touch")) {
                    miniAppCardService.onTouchEvent(cardIdFromParam, (MotionEvent) param.getParcelable("mini_app_card_touch_event"));
                    return null;
                }
                return null;
            case 1539769612:
                if (command.equals("command_card_surface_destroyed")) {
                    miniAppCardService.onSurfaceDestroyed(cardIdFromParam, (Surface) param.getParcelable("cast_surface"));
                    return null;
                }
                return null;
            case 1555032209:
                if (command.equals("command_card_cast_pause")) {
                    miniAppCardService.pauseCast(cardIdFromParam);
                    return null;
                }
                return null;
            case 1558349565:
                if (command.equals("command_card_cast_start")) {
                    miniAppCardService.startCast(cardIdFromParam, (Surface) param.getParcelable("cast_surface"), param.getInt("fps", -1));
                    return null;
                }
                return null;
            case 2061641502:
                if (command.equals("command_show_card")) {
                    miniAppCardService.showCard(cardIdFromParam);
                    return null;
                }
                return null;
            case 2128479751:
                if (command.equals("command_card_cast_stop")) {
                    miniAppCardService.stopCast(cardIdFromParam);
                    return null;
                }
                return null;
            default:
                return null;
        }
    }
}
