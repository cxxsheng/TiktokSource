package com.ss.android.ugc.aweme.search.ai.commonbiz.component.input.copilotpanel;

import X.C0Z4V;
import X.C0ZHL;
import X.C1203050hIq;
import X.C1204110hKY;
import X.C1205140hMD;
import X.C1205480hMl;
import X.C1205890hNQ;
import X.C2016907oS;
import X.C2061107va;
import X.InterfaceC1197140h9J;
import X.InterfaceC1203140hIz;
import X.InterfaceC1205170hMG;
import Y.AObjectS164S0100000_26;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.SearchAiKeepLiveStructGenerate;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CopilotPanelObserverModule extends BaseModule implements InterfaceC1205170hMG {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 476));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 477));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 478));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 475));
    public InterfaceC1203140hIz h;

    public final C1205480hMl I0() {
        return (C1205480hMl) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        SearchAiKeepLiveStructGenerate searchAiKeepLiveStructGenerate = SearchAiKeepLiveStructGenerate.LIZIZ;
        searchAiKeepLiveStructGenerate.getClass();
        searchAiKeepLiveStructGenerate.LIZ.remove(this);
    }

    @Override // X.InterfaceC1205170hMG
    public final void LJJI(Object data) {
        AiStreamCommand aiStreamCommand;
        C2061107va extra;
        C1204110hKY c1204110hKY;
        NextLiveData<Boolean> nextLiveData;
        Intrinsics.checkNotNullParameter(data, "data");
        if ((data instanceof AiStreamCommand) && (extra = (aiStreamCommand = (AiStreamCommand) data).getExtra()) != null && extra.LIZIZ() != null && (c1204110hKY = (C1204110hKY) this.f.getValue()) != null && (nextLiveData = c1204110hKY.d) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.FALSE)) {
            J0(aiStreamCommand);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        InterfaceC1203140hIz interfaceC1203140hIz;
        C1205140hMD c1205140hMD;
        InterfaceC1197140h9J interfaceC1197140h9JLJIILL;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        C1203050hIq c1203050hIq = (C1203050hIq) this.d.getValue();
        if (c1203050hIq != null) {
            interfaceC1203140hIz = c1203050hIq.b;
        } else {
            interfaceC1203140hIz = null;
        }
        this.h = interfaceC1203140hIz;
        SearchAiKeepLiveStructGenerate searchAiKeepLiveStructGenerate = SearchAiKeepLiveStructGenerate.LIZIZ;
        searchAiKeepLiveStructGenerate.getClass();
        searchAiKeepLiveStructGenerate.LIZ.add(this);
        C0Z4V c0z4v = (C0Z4V) this.g.getValue();
        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1197140h9JLJIILL = c1205140hMD.LJIILL()) != null) {
            interfaceC1197140h9JLJIILL.LLJJJ(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 103));
        }
    }

    public final void J0(AiStreamCommand aiStreamCommand) {
        C2016907oS c2016907oSLIZIZ;
        C1205480hMl c1205480hMlI0;
        NextLiveData<List<String>> nextLiveData;
        C1205480hMl c1205480hMlI02;
        NextLiveData<String> nextLiveData2;
        C1205480hMl c1205480hMlI03;
        NextLiveData<String> nextLiveData3;
        NextLiveData<C2016907oS> nextLiveData4;
        InterfaceC1203140hIz interfaceC1203140hIz;
        NextLiveData<Boolean> nextLiveData5;
        String strLIZIZ;
        NextLiveData<String> nextLiveData6;
        C1205890hNQ displayMsg = aiStreamCommand.getDisplayMsg();
        if (displayMsg != null && (strLIZIZ = displayMsg.LIZIZ()) != null) {
            InterfaceC1203140hIz interfaceC1203140hIz2 = this.h;
            if (interfaceC1203140hIz2 != null) {
                interfaceC1203140hIz2.LJJJI(strLIZIZ);
            }
            C1205480hMl c1205480hMlI04 = I0();
            if (c1205480hMlI04 != null && (nextLiveData6 = c1205480hMlI04.e) != null) {
                nextLiveData6.setValue(strLIZIZ);
            }
        }
        C1205480hMl c1205480hMlI05 = I0();
        if (c1205480hMlI05 != null && (nextLiveData5 = c1205480hMlI05.k) != null) {
            nextLiveData5.setValue(Boolean.TRUE);
        }
        C2061107va extra = aiStreamCommand.getExtra();
        if (extra != null && (c2016907oSLIZIZ = extra.LIZIZ()) != null) {
            C1203050hIq c1203050hIq = (C1203050hIq) this.d.getValue();
            if (c1203050hIq != null && (interfaceC1203140hIz = c1203050hIq.b) != null) {
                interfaceC1203140hIz.LLIZ();
            }
            C1205480hMl c1205480hMlI06 = I0();
            if (c1205480hMlI06 != null && (nextLiveData4 = c1205480hMlI06.j) != null) {
                nextLiveData4.setValue(c2016907oSLIZIZ);
            }
            String strLIZJ = c2016907oSLIZIZ.LIZJ();
            if (strLIZJ != null && (c1205480hMlI03 = I0()) != null && (nextLiveData3 = c1205480hMlI03.g) != null) {
                nextLiveData3.setValue(strLIZJ);
            }
            String strLIZIZ2 = c2016907oSLIZIZ.LIZIZ();
            if (strLIZIZ2 != null && (c1205480hMlI02 = I0()) != null && (nextLiveData2 = c1205480hMlI02.h) != null) {
                nextLiveData2.setValue(strLIZIZ2);
            }
            List<String> listLIZ = c2016907oSLIZIZ.LIZ();
            if (listLIZ != null && (c1205480hMlI0 = I0()) != null && (nextLiveData = c1205480hMlI0.i) != null) {
                nextLiveData.setValue(listLIZ);
            }
        }
    }
}
