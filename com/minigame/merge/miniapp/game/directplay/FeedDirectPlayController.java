package com.minigame.merge.miniapp.game.directplay;

import android.os.Bundle;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedModel;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class FeedDirectPlayController {
    public static final ConcurrentHashMap<String, Bundle> LIZ = new ConcurrentHashMap<>();
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"command_bind_direct_play_surface", "command_unbind_direct_play_surface", "command_feed_direct_play_lifecycle", "command_mute_mode_status", "command_card_select_status", "command_upload_feed_game_screenshot"});

    public static void LIZ(String appId, boolean z, SubscribeFeedModel subscribeModel, IpcBaseCallback ipcCallback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(subscribeModel, "subscribeModel");
        Intrinsics.checkNotNullParameter(ipcCallback, "ipcCallback");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
        if (appContextByAppId != null) {
            if (z) {
                ((SubscribeFeedService) appContextByAppId.getService(SubscribeFeedService.class)).requestSubscribeFeed(subscribeModel, new ALambdaS948S0100000_11(ipcCallback, (IpcBaseCallback<String>) 369));
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("请求取消订阅，subscribeModel：");
            sb.append(subscribeModel.getScene());
            sb.append("  ");
            sb.append(subscribeModel.getContentIds());
            BdpLogger.i("FeedDirectPlayController", StringBuilderCache.release(sb));
            ((SubscribeFeedService) appContextByAppId.getService(SubscribeFeedService.class)).requestUnsubscribeFeed(subscribeModel, new ALambdaS948S0100000_11(ipcCallback, (IpcBaseCallback<String>) 370));
        }
    }
}
