package com.bytedance.minigame.merge.appbase.service.protocol.extra;

import android.content.Context;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.appbase.service.protocol.extra.entity.LaunchAppCallback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public abstract class ExtraAbilityService extends ContextService<BdpAppContext> {
    public abstract boolean canLaunchApp();

    public abstract boolean checkAppInstall(Context context, String str);

    public abstract void launchApp(Context context, String str, String str2, LaunchAppCallback launchAppCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtraAbilityService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
