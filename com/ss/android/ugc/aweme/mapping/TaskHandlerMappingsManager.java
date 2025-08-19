package com.ss.android.ugc.aweme.mapping;

import com.bytedance.ies.ugc.aweme.aweme_ug_compiler.ITaskHandlerMappingsManager;
import java.util.Map;

/* loaded from: classes19.dex */
public class TaskHandlerMappingsManager implements ITaskHandlerMappingsManager {
    @Override // com.bytedance.ies.ugc.aweme.aweme_ug_compiler.ITaskHandlerMappingsManager
    public void getColdStartInitHandlers(Map<String, String> map) {
        map.put("biz_task_manager", "com.ss.android.ugc.aweme.task.handler.UGBizTaskManagerHandler");
        map.put("follow_widget_guide", "com.ss.android.ugc.aweme.task.handler.CoinFollowWidgetTaskHandler");
        map.put("follow_widget_sign_in", "com.ss.android.ugc.aweme.task.handler.CoinFollowWidgetUnderTaskHandler");
        map.put("friend_widget_guide", "com.ss.android.ugc.aweme.task.handler.CoinFriendWidgetTaskHandler");
        map.put("friend_widget_sign_in", "com.ss.android.ugc.aweme.task.handler.CoinFriendWidgetUnderTaskHandler");
        map.put("incentive_login", "com.ss.android.ugc.aweme.task.handler.AtomIncentiveLoginTaskHandler");
        map.put("mall_widget_guide_create", "com.ss.android.ugc.aweme.task.handler.CoinMallWidgetAccessTaskHandler");
        map.put("mall_widget_guide_reopen", "com.ss.android.ugc.aweme.task.handler.CoinMallWidgetUnderTaskHandler");
        map.put("message_widget_guide", "com.ss.android.ugc.aweme.task.handler.CoinMessageWidgetTaskHandler");
        map.put("message_widget_sign_in", "com.ss.android.ugc.aweme.task.handler.CoinMessageWidgetUnderTaskHandler");
        map.put("mole_follow_widget_guide", "com.ss.android.ugc.aweme.task.handler.FollowWidgetTaskHandler");
        map.put("mole_follow_widget_sign_in", "com.ss.android.ugc.aweme.task.handler.FollowWidgetUnderTaskHandler");
        map.put("mole_friend_widget_guide", "com.ss.android.ugc.aweme.task.handler.FriendWidgetTaskHandler");
        map.put("mole_friend_widget_sign_in", "com.ss.android.ugc.aweme.task.handler.FriendWidgetUnderTaskHandler");
        map.put("mole_mall_widget_guide_create", "com.ss.android.ugc.aweme.task.handler.MallWidgetAccessTaskHandler");
        map.put("mole_mall_widget_guide_reopen", "com.ss.android.ugc.aweme.task.handler.MallWidgetUnderTaskHandler");
        map.put("mole_message_widget_guide", "com.ss.android.ugc.aweme.task.handler.MessageWidgetTaskHandler");
        map.put("mole_message_widget_sign_in", "com.ss.android.ugc.aweme.task.handler.MessageWidgetUnderTaskHandler");
        map.put("watch_video", "com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskHandler");
    }

    @Override // com.bytedance.ies.ugc.aweme.aweme_ug_compiler.ITaskHandlerMappingsManager
    public void getDefaultHandlers(Map<String, String> map) {
    }

    public int getMapSize() {
        return 19;
    }
}
