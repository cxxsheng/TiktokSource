package com.bytedance.android.livesdk.schema;

import X.C04NE;
import X.C0CAZ;
import X.C1445600nc3;
import X.C1445610nc4;
import X.InterfaceC1446490ndU;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.FastStartSchemaModel;
import com.bytedance.android.livesdkapi.config.FastStartLiveConfig;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.model.FlyingStarBroadcastConfig;
import com.bytedance.android.livesdkapi.service.IBaseBroadcastService;
import com.bytedance.livesdk.init.LiveInitExecutorProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class FastStartLiveActionHandler implements IBaseSchemaHandler<FastStartSchemaModel> {
    public static final C1445610nc4 Companion = new Object() { // from class: X.0nc4
    };

    private final InterfaceC1446490ndU fastStartLiveCallback() {
        return new InterfaceC1446490ndU() { // from class: X.0mvN
            @Override // X.InterfaceC1446490ndU
            public final void LIZIZ(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("keyStepName = ");
                sb.append(str);
                ALogger.e("FastStartLiveActionHandler", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1446490ndU
            public final void LIZ(int i, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resultCode = ");
                sb.append(i);
                sb.append("     message =  ");
                sb.append(str);
                ALogger.e("FastStartLiveActionHandler", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1446490ndU
            public final void LIZJ(String str, Room room) {
                Long lValueOf;
                ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setStreamerRoom(room);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resultCode = ");
                sb.append(0);
                sb.append("     message =  ");
                sb.append(str);
                sb.append("  roomid = ");
                if (room != null) {
                    lValueOf = Long.valueOf(room.getId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                ALogger.e("FastStartLiveActionHandler", StringBuilderCache.release(sb));
            }
        };
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_fast_live");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, FastStartSchemaModel fastStartSchemaModel) {
        String sourceParams;
        C04NE interactFloatWindowService;
        if (context == null || fastStartSchemaModel == null || (sourceParams = fastStartSchemaModel.getSourceParams()) == null) {
            return false;
        }
        LiveInitAssistant.INSTANCE.getClass();
        if (LiveInitAssistant.LJII.LIZIZ) {
            LiveInitExecutorProxy.INSTANCE.ensureLazy("FastStartLiveActionHandler");
        }
        C1445600nc3 c1445600nc3 = new SSettingKey<FlyingStarBroadcastConfig>() { // from class: X.0nc3
            {
                new FlyingStarBroadcastConfig();
                new FlyingStarBroadcastConfig();
            }
        };
        if (!c1445600nc3.getValue().enableBroadcast) {
            ToastUtil.centerToast(c1445600nc3.getValue().disableToast);
            return false;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interactFloatWindowService = iInteractService.getInteractFloatWindowService()) != null && ((C0CAZ) interactFloatWindowService).LIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f119f81);
            return false;
        }
        FastStartLiveConfig fastStartLiveConfig = new FastStartLiveConfig();
        fastStartLiveConfig.setSourcePrams(sourceParams);
        if ((context instanceof FragmentActivity) && !StringsKt__StringsKt.contains$default((CharSequence) sourceParams, (CharSequence) "chat_match", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) sourceParams, (CharSequence) "use_activity", false, 2, (Object) null)) {
            IBaseBroadcastService iBaseBroadcastService = (IBaseBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBaseBroadcastService != null) {
                iBaseBroadcastService.fastStartLive((FragmentActivity) context, fastStartLiveConfig, null, fastStartLiveCallback());
            }
            return true;
        }
        IBaseBroadcastService iBaseBroadcastService2 = (IBaseBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBaseBroadcastService2 != null) {
            iBaseBroadcastService2.fastStartLiveForSchema(context, fastStartLiveConfig, null, fastStartLiveCallback());
        }
        return true;
    }
}
