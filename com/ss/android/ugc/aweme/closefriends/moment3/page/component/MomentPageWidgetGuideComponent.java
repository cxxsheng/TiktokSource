package com.ss.android.ugc.aweme.closefriends.moment3.page.component;

import X.AbstractC1403370mVw;
import X.C1168704aw;
import X.C1402160mTz;
import X.C1402170mU0;
import X.C1405340mZ7;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraPublishViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPageWidgetGuideComponent extends AbstractC1403370mVw {
    public static final /* synthetic */ int f = 0;
    public final Lazy e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPageWidgetGuideComponent(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(mExtHelper, 191));
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<C1402170mU0> mutableLiveData2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C1402160mTz c1402160mTz = (C1402160mTz) this.e.getValue();
        if (c1402160mTz != null && (mutableLiveData2 = c1402160mTz.a) != null) {
            mutableLiveData2.observe(lifecycleOwner, new C1168704aw(new ALambdaS913S0100000_29(this, 250)));
        }
        IMomentCameraPublishViewModel iMomentCameraPublishViewModelLJII = LJIIIIZZ().LIZJ().LJII();
        if (iMomentCameraPublishViewModelLJII != null && (mutableLiveData = ((NowPublishViewModel) iMomentCameraPublishViewModelLJII).c) != null) {
            mutableLiveData.observe(lifecycleOwner, new C1168704aw(new ALambdaS913S0100000_29(this, 251)));
        }
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }
}
