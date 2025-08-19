package com.ss.android.ugc.aweme.profile.videocover.presenter;

import X.C09CC;
import X.C1366190lXy;
import X.C2337208z1;
import X.C568660MBx;
import Y.AObjectS166S0100000_29;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;

/* loaded from: classes24.dex */
public final class ProfileCoverSeekbarPresenter extends QPresenter {
    public DmtTextView a;
    public DmtTextView b;
    public final AObjectS166S0100000_29 c = new AObjectS166S0100000_29(this, 197);
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 631));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        long jDuration;
        C09CC c09cc;
        OISeekbarModel seekbarModel;
        NextLiveData<C1366190lXy> nextLiveData;
        this.a = (DmtTextView) getQuery().find(R.id.xwy).viewNullable();
        this.b = (DmtTextView) getQuery().find(R.id.ygy).viewNullable();
        C2337208z1 c2337208z1 = (C2337208z1) this.d.getValue();
        if (c2337208z1 != null && (nextLiveData = c2337208z1.d) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), this.c);
        }
        if (qModel != null) {
            if ((qModel instanceof C09CC) && (c09cc = (C09CC) qModel) != null && (seekbarModel = c09cc.getSeekbarModel()) != null) {
                jDuration = seekbarModel.duration();
            } else {
                jDuration = 0;
            }
            DmtTextView dmtTextView = this.b;
            if (dmtTextView != null) {
                dmtTextView.setText(C568660MBx.LIZ(C568660MBx.LJ((int) jDuration)));
            }
        }
    }
}
