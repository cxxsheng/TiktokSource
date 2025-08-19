package com.ss.android.ugc.aweme.feed.presenter;

import X.C1068580dnx;
import X.C2178271A6s;
import X.C2244551CmQ;
import X.InterfaceC1068720doB;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* loaded from: classes18.dex */
public class ItemDeletePresenter extends C2244551CmQ<C1068580dnx, InterfaceC1068720doB> {
    public String a;
    public Aweme b;
    public boolean c;

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        if (this.mView != 0 && this.mModel != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onItemDelete ");
            sb.append((String) this.mModel.getData());
            CrashlyticsWrapper.log(6, "DeleteAweme", StringBuilderCache.release(sb));
            ((InterfaceC1068720doB) this.mView).onItemDeleteSuccess((String) this.mModel.getData(), ((C1068580dnx) this.mModel).a);
        }
        C2178271A6s.LIZJ(-1, "feed_delete_aweme_api_monitor", null, null, null);
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        return super.sendRequest(objArr);
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        K k = this.mView;
        if (k != 0) {
            ((InterfaceC1068720doB) k).onItemDeleteFailed(exc, ((C1068580dnx) this.mModel).a);
        }
        C2178271A6s.LIZJ(-1, "feed_delete_aweme_api_monitor", C2178271A6s.LIZ(exc), null, exc);
    }
}
