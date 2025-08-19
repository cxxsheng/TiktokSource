package com.bytedance.bdp.app.interactgame.biz.launch;

import X.InterfaceC472570IYi;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.SafeBundle;
import com.tt.miniapp.container.LaunchData;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class InteractLaunchSchedulerService extends ContextService<InteractGameContext> {
    public String a;
    public String b;
    public boolean c;
    public boolean d;
    public String e;

    public abstract SafeBundle getLaunchExtraBundle();

    public abstract void onGameFirstPaint();

    public abstract void onGameFloatViewFirstPaint();

    public abstract void preload();

    public abstract void putAppInBackground(boolean z);

    public abstract void registerLaunchStatusListener(InterfaceC472570IYi interfaceC472570IYi);

    public abstract void reportLaunchError(int i, String str);

    public abstract void restartOnNewIntent(SchemaInfo schemaInfo, LaunchData launchData);

    public abstract void startLaunch(SchemaInfo schemaInfo, JSONObject jSONObject, LaunchData launchData, BdpAppContainer bdpAppContainer, BdpAppStatusListener bdpAppStatusListener);

    public abstract void tryFinishApp(int i);

    public abstract void unRegisterLaunchStatusListener(InterfaceC472570IYi interfaceC472570IYi);

    public abstract Chain<Unit> waitSonicViewReady();

    public final boolean getHasLaunched() {
        return this.c;
    }

    public final String getLaunchType() {
        return this.b;
    }

    public final boolean getMGameFirstPaint() {
        return this.d;
    }

    public final String getMLastErrorMsg() {
        return this.e;
    }

    public final String getMStartMode() {
        return this.a;
    }

    public final void setHasLaunched(boolean z) {
        this.c = z;
    }

    public final void setMGameFirstPaint(boolean z) {
        this.d = z;
    }

    public final void setLaunchType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    public final void setMLastErrorMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    public final void setMStartMode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractLaunchSchedulerService(InteractGameContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "";
        this.b = "";
        this.e = "";
    }

    public static /* synthetic */ void startLaunch$default(InteractLaunchSchedulerService interactLaunchSchedulerService, SchemaInfo schemaInfo, JSONObject jSONObject, LaunchData launchData, BdpAppContainer bdpAppContainer, BdpAppStatusListener bdpAppStatusListener, int i, Object obj) {
        if (obj == null) {
            if ((i & 16) != 0) {
                bdpAppStatusListener = null;
            }
            interactLaunchSchedulerService.startLaunch(schemaInfo, jSONObject, launchData, bdpAppContainer, bdpAppStatusListener);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startLaunch");
    }
}
