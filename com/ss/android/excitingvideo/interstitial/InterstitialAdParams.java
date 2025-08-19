package com.ss.android.excitingvideo.interstitial;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.InsertScreenView;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class InterstitialAdParams {
    public final ExcitingAdParamsModel LIZ;
    public final boolean LIZIZ;
    public final InsertScreenView.IViewDismissListenerV2 LIZJ;
    public final InsertScreenView.IViewShowListener LIZLLL;
    public final InsertScreenView.IToastListener LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterstitialAdParams)) {
            return false;
        }
        InterstitialAdParams interstitialAdParams = (InterstitialAdParams) obj;
        return Intrinsics.areEqual(this.LIZ, interstitialAdParams.LIZ) && this.LIZIZ == interstitialAdParams.LIZIZ && Intrinsics.areEqual(this.LIZJ, interstitialAdParams.LIZJ) && Intrinsics.areEqual(this.LIZLLL, interstitialAdParams.LIZLLL) && Intrinsics.areEqual(this.LJ, interstitialAdParams.LJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        boolean z = this.LIZIZ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        InsertScreenView.IViewDismissListenerV2 iViewDismissListenerV2 = this.LIZJ;
        int iHashCode2 = (i2 + (iViewDismissListenerV2 == null ? 0 : iViewDismissListenerV2.hashCode())) * 31;
        InsertScreenView.IViewShowListener iViewShowListener = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (iViewShowListener == null ? 0 : iViewShowListener.hashCode())) * 31;
        InsertScreenView.IToastListener iToastListener = this.LJ;
        return iHashCode3 + (iToastListener != null ? iToastListener.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterstitialAdParams(adParams=");
        sb.append(this.LIZ);
        sb.append(", isVertical=");
        sb.append(this.LIZIZ);
        sb.append(", dismissLister=");
        sb.append(this.LIZJ);
        sb.append(", showLister=");
        sb.append(this.LIZLLL);
        sb.append(", toastDelegate=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public InterstitialAdParams(ExcitingAdParamsModel adParams, boolean z, InsertScreenView.IViewDismissListenerV2 iViewDismissListenerV2, InsertScreenView.IViewShowListener iViewShowListener, InsertScreenView.IToastListener iToastListener) {
        Intrinsics.checkNotNullParameter(adParams, "adParams");
        this.LIZ = adParams;
        this.LIZIZ = z;
        this.LIZJ = iViewDismissListenerV2;
        this.LIZLLL = iViewShowListener;
        this.LJ = iToastListener;
    }
}
