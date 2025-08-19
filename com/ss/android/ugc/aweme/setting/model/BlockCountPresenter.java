package com.ss.android.ugc.aweme.setting.model;

import X.C0G80;
import X.C1008460cEz;
import X.C2244551CmQ;
import com.ss.android.ugc.aweme.setting.api.BlackApiManager;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class BlockCountPresenter extends C2244551CmQ<C0G80<BlackList>, IBlockCountView> {
    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
    }

    public BlockCountPresenter() {
        bindModel(new C0G80<BlackList>() { // from class: com.ss.android.ugc.aweme.setting.model.BlockCountPresenter.1
            @Override // X.C0G80
            public final boolean checkParams(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // X.C0G80
            public final boolean sendRequest(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: com.ss.android.ugc.aweme.setting.model.BlockCountPresenter$1$sendRequest$1
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return BlackApiManager.LIZIZ();
                    }
                }, 0);
                return true;
            }
        });
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        T t2;
        K k = this.mView;
        if (k != 0 && (t2 = this.mModel) != 0) {
            ((IBlockCountView) k).Ww();
        }
    }
}
