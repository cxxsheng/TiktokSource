package com.ss.android.ugc.aweme.im.innerstream.impl.extension.step;

import X.AbstractC2264551Dda;
import X.C0G0D;
import X.C1181004cv;
import X.C1680020ti9;
import X.C2264421DdN;
import X.C2264501DdV;
import X.C2264571Ddc;
import X.C2264701Ddp;
import X.C319450CXk;
import X.InterfaceC1731670v3S;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.LoadStatus;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class NormalIMAwemeProviderStep extends AbstractC2264551Dda<Object, C2264421DdN, C319450CXk> {
    public final C2264701Ddp LJI;

    public InterfaceC1731670v3S LJIL() {
        return this.LJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Ddp] */
    public NormalIMAwemeProviderStep(C2264501DdV stepContext) {
        super(stepContext);
        Intrinsics.checkNotNullParameter(stepContext, "stepContext");
        this.LJI = new InterfaceC1731670v3S() { // from class: X.1Ddp
            @Override // X.InterfaceC1731670v3S
            public final void onIMLoadNewerResult(C2264421DdN response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.a.LJIJ(new C2264571Ddc(response, LoadStatus.LOAD_MORE));
            }

            @Override // X.InterfaceC1731670v3S
            public final void onIMLoadOlderResult(C2264421DdN response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.a.LJIJ(new C2264571Ddc(response, LoadStatus.LOAD_OLD));
            }

            @Override // X.InterfaceC1731670v3S
            public final void onIMRefreshResult(C2264421DdN response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.a.LJIJ(new C2264571Ddc(response, LoadStatus.REFRESH));
            }

            @Override // X.InterfaceC1731670v3S
            public final void onIMRegisterResult(C2264421DdN response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.a.LJIJ(new C2264571Ddc(response, LoadStatus.INIT));
            }
        };
    }

    @Override // X.AbstractC2264521DdX
    public final void LJIIZILJ(C2264571Ddc<Object> inputData) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        IIMAwemeIdProvider iIMAwemeIdProvider = this.LJ.LIZLLL;
        if (iIMAwemeIdProvider != null) {
            iIMAwemeIdProvider.refresh();
        }
    }

    @Override // X.AbstractC2264551Dda
    public boolean LJIJJ(C2264571Ddc<Object> stepResult) {
        Intrinsics.checkNotNullParameter(stepResult, "stepResult");
        return !this.LJ.LIZ;
    }

    @Override // X.AbstractC2264521DdX
    public void LJIILL(C2264571Ddc<Object> inputData) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        IIMAwemeIdProvider iIMAwemeIdProvider = this.LJ.LIZLLL;
        if (iIMAwemeIdProvider != null) {
            iIMAwemeIdProvider.LIZ(LJIJJLI(false));
        }
    }

    @Override // X.AbstractC2264521DdX
    public void LJIILLIIL(C2264571Ddc<Object> inputData) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        IIMAwemeIdProvider iIMAwemeIdProvider = this.LJ.LIZLLL;
        if (iIMAwemeIdProvider != null) {
            iIMAwemeIdProvider.LJII(LJIJJLI(true));
        }
    }

    @Override // X.AbstractC2264521DdX
    public final void LJIIL(C2264571Ddc<Object> inputData) {
        QPlayVM qPlayVM;
        C1680020ti9 c1680020ti9;
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        Fragment fragmentP = this.LJ.LJ.getFragmentP();
        if (fragmentP != null) {
            ViewModel viewModel = ViewModelProviders.of(fragmentP).get((Class<ViewModel>) QPlayVM.class);
            if ((viewModel instanceof QPlayVM) && (qPlayVM = (QPlayVM) viewModel) != null && (c1680020ti9 = qPlayVM.y) != null) {
                c1680020ti9.observe(fragmentP, new C1181004cv(new ALambdaS932S0100000_48(this, 181)));
            }
        }
        IIMAwemeIdProvider iIMAwemeIdProvider = this.LJ.LIZLLL;
        if (iIMAwemeIdProvider != null) {
            iIMAwemeIdProvider.LJ(LJIL());
        }
    }

    public final long LJIJJLI(boolean z) {
        Object objLast;
        Long lValueOf;
        long jLJII = -1;
        if (this.LJ.LIZJ.isEmpty()) {
            return -1L;
        }
        if (z) {
            objLast = CollectionsKt___CollectionsKt.first((List<? extends Object>) this.LJ.LIZJ);
        } else {
            objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) this.LJ.LIZJ);
        }
        try {
            String aid = ((Aweme) objLast).getAid();
            if (aid != null) {
                lValueOf = Long.valueOf(Long.parseLong(aid));
            } else {
                lValueOf = null;
            }
            jLJII = C0G0D.LJII(lValueOf);
            return jLJII;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.inn15.im.ext1.ste.nor18", "gimqcur", "java/lang/Exception", ProfileManager.VERSION);
            return jLJII;
        }
    }

    @Override // X.AbstractC2264521DdX
    public final boolean LJII(C319450CXk params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        String str = params.LIZIZ;
        if (str != null) {
            IIMAwemeIdProvider iIMAwemeIdProvider = this.LJ.LIZLLL;
            if (iIMAwemeIdProvider != null) {
                iIMAwemeIdProvider.deleteItem(str);
                return true;
            }
            return true;
        }
        return false;
    }
}
