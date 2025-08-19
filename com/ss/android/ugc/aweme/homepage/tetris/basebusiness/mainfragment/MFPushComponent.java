package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C039G;
import X.C0O4K;
import X.C1018603rp;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.callback.OnInnerPushStateChangeListener;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public final class MFPushComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(564));
    public C1018603rp b;

    static {
        ArrayList arrayList = new ArrayList(2);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_RESUME, false, "onCreateView"));
        arrayList.add(new C0O4K(102, 0, State.ON_STOP, false, "onStop"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFPushComponent";
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.03rp] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (this.b == null) {
                this.b = new OnInnerPushStateChangeListener() { // from class: X.03rp
                    @Override // com.ss.android.ugc.aweme.innerpush.api.callback.OnInnerPushStateChangeListener
                    public final void onInnerPushDismiss() {
                    }

                    @Override // com.ss.android.ugc.aweme.innerpush.api.callback.OnInnerPushStateChangeListener
                    public final void onInnerPushShow() {
                    }
                };
            }
            C1018603rp c1018603rp = this.b;
            if (c1018603rp != null) {
                ((IInnerPushService) this.a.getValue()).registerOnInnerPushStateChangeListener(c1018603rp);
                return;
            }
            return;
        }
        if (i == 102 && this.b != null) {
            IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
            C1018603rp c1018603rp2 = this.b;
            if (c1018603rp2 != null) {
                iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.unregisterOnInnerPushStateChangeListener(c1018603rp2);
            }
        }
    }
}
