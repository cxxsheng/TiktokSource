package com.ss.android.ugc.aweme.comment.model;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class RiskModel extends ViewModel {
    public static final Companion Companion = new Companion();
    public boolean isShowing;
    public boolean isCanShowRiskTips = true;
    public boolean isAwemeFirstPublish = true;

    public final void Zk1() {
        this.isAwemeFirstPublish = false;
    }

    public final boolean Yk1() {
        return this.isCanShowRiskTips;
    }

    public final void al1(boolean z) {
        this.isCanShowRiskTips = z;
    }

    public final void bl1(boolean z) {
        this.isShowing = z;
    }

    public static final class Companion {
        @JvmStatic
        public static RiskModel LIZ(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return (RiskModel) ViewModelProviders.of(activity).get(RiskModel.class);
        }
    }
}
