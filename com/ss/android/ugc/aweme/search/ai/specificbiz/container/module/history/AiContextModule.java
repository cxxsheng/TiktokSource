package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import X.C0ZHL;
import X.C1200530hEm;
import X.C1202560hI3;
import X.C1203740hJx;
import X.C1203820hK5;
import X.C854703Fm;
import X.C942103fU;
import X.InterfaceC1200350hEU;
import X.InterfaceC1204490hLA;
import Y.AObjectS164S0100000_26;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiContextViewModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiContextModule extends BaseModule implements ActivityStack.OnAppBackGroundListener, InterfaceC1204490hLA {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 711));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 712));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 714));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 713));

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        I0();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        I0();
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // X.InterfaceC1204490hLA
    public final boolean LJI() {
        AiContextViewModel aiContextViewModel = (AiContextViewModel) this.e.getValue();
        if (aiContextViewModel != null && aiContextViewModel.bl1().LIZ()) {
            return true;
        }
        return false;
    }

    public final void I0() {
        String conversationId;
        AiContextViewModel aiContextViewModel = (AiContextViewModel) this.e.getValue();
        if (aiContextViewModel != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveLatestConversationInfo ");
            AiConversationInfo aiConversationInfo = aiContextViewModel.b;
            if (aiConversationInfo != null) {
                conversationId = aiConversationInfo.getConversationId();
            } else {
                conversationId = null;
            }
            sb.append(conversationId);
            StringBuilderCache.release(sb);
            if (aiContextViewModel.b != null) {
                aiContextViewModel.bl1().LIZJ(aiContextViewModel.b);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        MutableLiveData<C1202560hI3> mutableLiveData;
        MutableLiveData<C1203820hK5> mutableLiveData2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1200350hEU) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC1200350hEU) {
            obj = next;
        }
        InterfaceC1200350hEU interfaceC1200350hEU = (InterfaceC1200350hEU) obj;
        if (interfaceC1200350hEU != null) {
            interfaceC1200350hEU.p(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 136));
        }
        if (C942103fU.LIZ) {
            C1203740hJx c1203740hJx = (C1203740hJx) this.f.getValue();
            if (c1203740hJx != null && (mutableLiveData2 = c1203740hJx.d) != null) {
                mutableLiveData2.observe(moduleContext.LIZIZ, new C854703Fm(new ALambdaS910S0100000_26(this, 362)));
            }
        } else {
            C1200530hEm c1200530hEm = (C1200530hEm) this.g.getValue();
            if (c1200530hEm != null && (mutableLiveData = c1200530hEm.a) != null) {
                mutableLiveData.observe(moduleContext.LIZIZ, new C854703Fm(new ALambdaS910S0100000_26(this, 363)));
            }
        }
        ActivityStack.addAppBackGroundListener(this);
    }
}
