package com.bytedance.android.window.shop.innerflow.holder.module;

import X.AbstractC612920NuB;
import X.C357840Dtj;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public abstract class ECWindowInnerFlowVideoItemModule extends QUIModule {
    public final View a;
    public final int b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowInnerFlowVideoItemModule(View root) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(root, "root");
        this.a = root;
        this.b = C357840Dtj.LIZIZ(12);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        AbstractC612920NuB abstractC612920NuB;
        final int i;
        if ((qModel instanceof AbstractC612920NuB) && (abstractC612920NuB = (AbstractC612920NuB) qModel) != null) {
            if (abstractC612920NuB.LIZIZ()) {
                i = 0;
            } else {
                i = this.b;
            }
            if (this.a.getPaddingBottom() != i) {
                Runnable runnable = new Runnable() { // from class: X.0NuU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view = this.a.a;
                        view.setPadding(view.getPaddingLeft(), this.a.a.getPaddingTop(), this.a.a.getPaddingRight(), i);
                    }
                };
                if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    runnable.run();
                } else {
                    TimonTransmit.android_view_View_post(this.a, runnable);
                }
            }
            return super.visibility(qModel);
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
