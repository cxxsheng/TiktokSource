package com.ss.android.ugc.aweme.comment.ui.longpress;

import X.C03HU;
import X.C1035590cwk;
import X.C1057150dVW;
import X.C1057310dVm;
import X.C1069070dok;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.ALambdaS497S0200000_24;

/* loaded from: classes18.dex */
public final class CommentLongPressDialogProvider$createScrollModel$1 extends C1035590cwk {
    public final /* synthetic */ DialogFragment a;

    public CommentLongPressDialogProvider$createScrollModel$1(DialogFragment dialogFragment) {
        this.a = dialogFragment;
    }

    @Override // X.C1035590cwk, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        final C1057310dVm c1057310dVmLIZ;
        super.onBind(qModel);
        if (!(qModel instanceof C1069070dok)) {
            return;
        }
        NestedScrollView nestedScrollView = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x2k);
        DialogFragment dialogFragment = this.a;
        if (dialogFragment == null || (c1057310dVmLIZ = C1057150dVW.LIZ(dialogFragment)) == null) {
            return;
        }
        c1057310dVmLIZ.a.observe(this.a, new C03HU(new ALambdaS497S0200000_24(nestedScrollView, this, 58)));
        nestedScrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: X.0dhC
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                c1057310dVmLIZ.b.setValue(Boolean.TRUE);
            }
        });
    }
}
