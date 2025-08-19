package com.ss.android.ugc.aweme.hotspot.xtab.skylight.component;

import X.C03ZF;
import X.C1009330cGO;
import X.C14HE;
import X.C202392141b;
import X.C782170UfU;
import X.C920003bv;
import X.InterfaceC2202321B1f;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.OptimizeCaptionMargin;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.experiment.FeedLeftBottomViewStyleExp;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotSkyLightAnimTimeAB;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class TopBackgroundStateComponent implements InterfaceC2202321B1f {
    public final WeakReference<C1009330cGO> LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final boolean LIZLLL;
    public final Lazy LJ;
    public final MutableLiveData<Boolean> LJFF;

    @Override // X.InterfaceC2202321B1f
    public final void LIZ(boolean z) {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onCreate() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onDestroy() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onPause() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onResume() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onStart() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onStop() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZJ() {
        C1009330cGO c1009330cGO;
        WeakReference<C1009330cGO> weakReference = this.LIZ;
        if (weakReference != null && (c1009330cGO = weakReference.get()) != null) {
            View mTopSpace = c1009330cGO.mTopSpace;
            Intrinsics.checkNotNullExpressionValue(mTopSpace, "mTopSpace");
            mTopSpace.setAlpha(0.0f);
        }
    }

    public TopBackgroundStateComponent(WeakReference<C1009330cGO> weakReference) {
        Context context;
        MutableLiveData<Boolean> mutableLiveData;
        View viewLLLZLZ;
        C1009330cGO c1009330cGO;
        C1009330cGO c1009330cGO2;
        FragmentActivity fragmentActivity;
        C1009330cGO c1009330cGO3;
        this.LIZ = weakReference;
        int i = C14HE.LJIIL;
        this.LIZLLL = C920003bv.LIZ.LJIIIIZZ;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 747));
        View viewLLLZLZ2 = null;
        if (weakReference != null && (c1009330cGO3 = weakReference.get()) != null) {
            context = c1009330cGO3.getContext();
        } else {
            context = null;
        }
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && FeedLeftBottomViewStyleExp.LIZ() && OptimizeCaptionMargin.LIZ()) {
            mutableLiveData = ((C202392141b) ViewModelProviders.of(fragmentActivity).get(C202392141b.class)).h;
        } else {
            mutableLiveData = null;
        }
        this.LJFF = mutableLiveData;
        if (weakReference != null && (c1009330cGO2 = weakReference.get()) != null) {
            viewLLLZLZ = c1009330cGO2.LLLZLZ(R.id.byq);
        } else {
            viewLLLZLZ = null;
        }
        this.LIZIZ = viewLLLZLZ;
        if (weakReference != null && (c1009330cGO = weakReference.get()) != null) {
            viewLLLZLZ2 = c1009330cGO.LLLZLZ(R.id.r0r);
        }
        this.LIZJ = viewLLLZLZ2;
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZIZ(int i, boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        View view;
        if (this.LIZLLL && (view = this.LIZIZ) != null) {
            C03ZF.LIZ(view, false, HotSpotSkyLightAnimTimeAB.LIZ(), false, null, null, 28);
        }
        View view2 = this.LIZJ;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        C782170UfU c782170UfU = (C782170UfU) this.LJ.getValue();
        if (c782170UfU != null && (mutableLiveData = c782170UfU.a) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        MutableLiveData<Boolean> mutableLiveData2 = this.LJFF;
        if (mutableLiveData2 != null) {
            mutableLiveData2.setValue(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZLLL(int i, boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        C1009330cGO c1009330cGO;
        Context context;
        WeakReference<C1009330cGO> weakReference;
        C1009330cGO c1009330cGO2;
        FullFeedExtensionsFactory fullFeedExtensionsFactory;
        SkyViewProvider skyViewProviderLJIJ;
        Drawable drawableKQ;
        View view;
        View view2;
        if (this.LIZLLL && (view2 = this.LIZIZ) != null) {
            C03ZF.LIZ(view2, true, HotSpotSkyLightAnimTimeAB.LIZ(), false, null, null, 28);
        }
        View view3 = this.LIZJ;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        WeakReference<C1009330cGO> weakReference2 = this.LIZ;
        if (weakReference2 != null && (c1009330cGO = weakReference2.get()) != null && (context = c1009330cGO.getContext()) != null && (weakReference = this.LIZ) != null && (c1009330cGO2 = weakReference.get()) != null && (fullFeedExtensionsFactory = c1009330cGO2.b2) != null && (skyViewProviderLJIJ = fullFeedExtensionsFactory.LJIJ()) != null && (drawableKQ = skyViewProviderLJIJ.KQ(context)) != null && (view = this.LIZJ) != null) {
            view.setBackground(drawableKQ);
        }
        C782170UfU c782170UfU = (C782170UfU) this.LJ.getValue();
        if (c782170UfU != null && (mutableLiveData = c782170UfU.a) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        MutableLiveData<Boolean> mutableLiveData2 = this.LJFF;
        if (mutableLiveData2 != null) {
            mutableLiveData2.setValue(Boolean.TRUE);
        }
    }
}
