package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel;

import X.C1719050uj6;
import X.C967770bBM;
import android.os.Looper;
import android.os.MessageQueue;
import com.ss.android.ugc.aweme.emoji.experiment.ABImAnimationSmallEmojiExp;
import com.ss.android.ugc.aweme.emoji.experiment.ImAnimateEmojiDiskOpt;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ImAnimateEmojiResource;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyConfigData;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMPreloadWithRedDot;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class InputPanelLogic extends BasicRipsLogic<C1719050uj6> {
    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        Map<String, ImAnimateEmojiResource> mapLJJLJ;
        ImAnimateEmojiResource imAnimateEmojiResource;
        super.onCreate();
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0v8k
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                ((InterfaceC1728110uxi) this.LIZ.getInjectionAware().get(InterfaceC1728110uxi.class, null)).LIZLLL(InputPanelUI.class);
                return false;
            }
        });
        if (ABImAnimationSmallEmojiExp.LIZ() && !ImAnimateEmojiDiskOpt.LIZ()) {
            StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
            StrategyConfigData strategyConfigDataLJIILIIL = StrategyConfigManager.LJIILIIL();
            String configName = null;
            IBusinessData iBusinessDataLJIIJ = StrategyConfigManager.LJIIJ(strategyConfigManager, "emoji_zip", null, 14);
            if (iBusinessDataLJIIJ != null) {
                configName = iBusinessDataLJIIJ.getConfigName();
            }
            if (strategyConfigDataLJIILIIL != null && (mapLJJLJ = strategyConfigDataLJIILIIL.LJJLJ()) != null && (imAnimateEmojiResource = mapLJJLJ.get(configName)) != null) {
                EmojiServiceProxy.get().getSmallService().LJ(new C967770bBM(imAnimateEmojiResource.LIZIZ(), imAnimateEmojiResource.LIZJ(), imAnimateEmojiResource.LIZLLL(), imAnimateEmojiResource.LIZ()));
            } else {
                IMLog.i("未获取到动态小表情资源");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputPanelLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (!AbIMPreloadWithRedDot.LIZ()) {
            EmojiServiceProxy.get().preloadResources(true);
        }
    }
}
