package com.ss.android.ugc.aweme.miniapp.ad;

import android.app.Application;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.BehaviorBundle;
import com.lynx.tasm.ui.image.FrescoBackgroundImageLoader;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxIniterKt {
    public static final void LIZ(Application applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        if (LynxEnv.inst().hasInited()) {
            BdpLogger.i("LynxIniter", "LynxEnv has inited");
            return;
        }
        if (BdpManager.getInst().isDebugMode() || "local_test".equals(BdpAppInfoUtil.getInstance().getChannel())) {
            LynxEnv.inst().setEnableDevtoolDebug(true);
            LynxEnv.inst().enableLynxDebug(true);
            LynxEnv.inst().enableDevtool(true);
            LynxEnv.inst().setCheckPropsSetter(false);
            Fresco.initialize(applicationContext);
        }
        LynxEnv.inst().setBackgroundImageLoader(new FrescoBackgroundImageLoader());
        LynxEnv.inst().enableRedBox(false);
        LynxEnv.inst().init(applicationContext, null, null, new BehaviorBundle() { // from class: com.ss.android.ugc.aweme.miniapp.ad.LynxIniterKt$initLynxEnv$1
            @Override // com.lynx.tasm.behavior.BehaviorBundle
            public final List<Behavior> create() {
                return MiniGameServiceProxy.inst().getService().getLynxBehaviors();
            }
        }, null);
        BdpLogger.i("LynxIniter", "LynxEnv init done");
    }
}
