package com.ss.android.ugc.aweme.search.visualsearch.module;

import androidx.core.view.KeyEventDispatcher;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityId;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class VSearchAudioInputModuleFactory implements IModule.IFactory {
    public static volatile VSearchAudioInputModuleFactory LIZ;

    public static VSearchAudioInputModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (VSearchAudioInputModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new VSearchAudioInputModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "VisualSearchAudioInputAssistV2";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new BaseModule() { // from class: X.0gyh
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void LLLLLLLZIL(C0ZHL moduleContext) {
                C1190570gyi c1190570gyi;
                InterfaceC1178870gfq interfaceC1178870gfq;
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                super.LLLLLLLZIL(moduleContext);
                KeyEventDispatcher.Component component = moduleContext.LIZJ;
                InterfaceC1190660gyr interfaceC1190660gyrDf = null;
                if ((component instanceof InterfaceC1178870gfq) && (interfaceC1178870gfq = (InterfaceC1178870gfq) component) != null) {
                    interfaceC1190660gyrDf = interfaceC1178870gfq.df(AbilityId.VISUAL_AUDIO_INPUT_ASSIST.getId());
                }
                if ((interfaceC1190660gyrDf instanceof C1190570gyi) && (c1190570gyi = (C1190570gyi) interfaceC1190660gyrDf) != null) {
                    c1190570gyi.c = moduleContext;
                }
            }
        };
    }
}
