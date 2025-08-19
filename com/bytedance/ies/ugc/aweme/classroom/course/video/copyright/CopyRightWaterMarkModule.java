package com.bytedance.ies.ugc.aweme.classroom.course.video.copyright;

import X.AbstractC843410Ww4;
import X.C0WRZ;
import Y.AObserverS250S0100000_20;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CopyRightWaterMarkModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CopyRightWaterMarkModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbstractC843410Ww4() { // from class: X.0WYB
            @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                super.onUnBind();
                ViewExtensionsKt.makeGone(getView());
                View view = getView();
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.classroom.course.video.copyright.view.CopyRightCoverView");
                C0WRZ c0wrz = (C0WRZ) view;
                ViewExtensionsKt.LJII(c0wrz.a);
                ViewExtensionsKt.LJII(c0wrz.b);
                QmiHandler.removeCallbacksAndMessages2(c0wrz.i, null);
            }

            @Override // X.AbstractC843410Ww4
            public final void s0(QModel qModel) {
                Y().c.observe(getQContext().lifecycleOwner(), new AObserverS250S0100000_20(this, 1), true);
            }
        };
    }

    public CopyRightWaterMarkModule() {
        super(R.id.ht__res_0x7f0a3671, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C0WRZ(context);
    }
}
