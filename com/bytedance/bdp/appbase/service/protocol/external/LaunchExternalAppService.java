package com.bytedance.bdp.appbase.service.protocol.external;

import X.C0JRZ;
import X.C1809170x4S;
import X.C496150JRa;
import android.content.Context;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.service.protocol.external.entity.LaunchAppError;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class LaunchExternalAppService extends ContextService<BdpAppContext> {
    public abstract boolean canDownloadWhenAppNotInstall();

    public abstract boolean canLaunchApp();

    public abstract String generateLaunchScheme(String str);

    public abstract C0JRZ getExternalAppInfo(Context context, String str);

    public abstract C496150JRa getLaunchAppConfig();

    public abstract boolean hasPermission();

    public abstract boolean isSceneValid();

    public abstract void launchExternalApp(C1809170x4S c1809170x4S, ExtendOperateListener<LaunchAppError> extendOperateListener);

    public abstract void preload();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchExternalAppService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
