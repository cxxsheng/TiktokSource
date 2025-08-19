package com.ss.android.ugc.aweme.utils;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.utils.AnchorChecker;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AnchorUpdater {
    public final MutableLiveData<AnchorTransData> LIZ = new MutableLiveData<>();
    public AnchorChecker LIZIZ;

    public final AnchorChecker getAnchorChecker() {
        return this.LIZIZ;
    }

    public final AnchorTransData getValue() {
        return this.LIZ.getValue();
    }

    public final void setAnchorChecker(AnchorChecker anchorChecker) {
        this.LIZIZ = anchorChecker;
    }

    public final void setValue(final AnchorTransData anchorTransData) {
        final ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(this, 553);
        AnchorChecker anchorChecker = this.LIZIZ;
        if (anchorChecker == null) {
            aLambdaS926S0100000_42.invoke(anchorTransData);
        } else if (anchorTransData == null) {
            anchorChecker.cancelNowCheck();
            aLambdaS926S0100000_42.invoke(null);
        } else {
            anchorChecker.LIZ(anchorTransData, null, new AnchorChecker.OnCheckStateListener() { // from class: X.16Y9
                @Override // com.ss.android.ugc.aweme.utils.AnchorChecker.OnCheckStateListener
                public final void onChecked(AnchorChecker.CheckState checkState) {
                    Intrinsics.checkNotNullParameter(checkState, "checkState");
                    if (checkState instanceof AnchorChecker.CheckState.Success) {
                        aLambdaS926S0100000_42.invoke(anchorTransData);
                    } else if (!(checkState instanceof AnchorChecker.CheckState.Cancel) && !(checkState instanceof AnchorChecker.CheckState.Fail)) {
                        if (checkState instanceof AnchorChecker.CheckState.Checking) {
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        aLambdaS926S0100000_42.invoke(null);
                    }
                }
            });
        }
    }

    public final void LIZ(LifecycleOwner owner, Observer<AnchorTransData> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.observe(owner, observer);
    }
}
