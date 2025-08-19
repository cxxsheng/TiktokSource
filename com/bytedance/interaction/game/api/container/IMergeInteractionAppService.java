package com.bytedance.interaction.game.api.container;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.interaction.game.api.config.InteractiveConfig;
import com.bytedance.interaction.game.api.service.IInteractionService;

/* loaded from: classes4.dex */
public interface IMergeInteractionAppService extends IInteractionService {
    void init(Application application, InteractiveConfig interactiveConfig);

    boolean isInteractionGame(String str);

    void open(Context context, Bundle bundle, String str);

    void registerGame(String str);

    void removeInteractionGame(String str);

    void setDebug(boolean z);
}
