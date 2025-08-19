package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance;

import X.AbstractC1838680xq3;
import X.C1840460xsv;
import X.C1840530xt2;
import X.C1840770xtQ;
import X.InterfaceC1838040xp1;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RecentShareListPlaceRender extends AbstractC1838680xq3 {
    public final SharePackage LIZIZ;
    public final C1840770xtQ LIZJ;
    public final MutableLiveData<List<IMContact>> LIZLLL;
    public final Function2<Boolean, IMContact, Unit> LJ;

    @Override // X.AbstractC1838680xq3
    public final View LIZ(Context context) {
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
        if (interfaceC1838040xp1 != null) {
            lifecycleOwner = interfaceC1838040xp1.lifecycleOwner();
        } else {
            lifecycleOwner = null;
        }
        View view = new C1840460xsv(new C1840530xt2(context, lifecycleOwner, this.LIZIZ, new ALambdaS867S0100000_36(this, OpenOptimizeTakePhotoMaxW.OPTION_W), this.LIZJ), null, null, this.LIZIZ, this.LIZLLL, this.LJ).j;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecentShareListPlaceRender(SharePackage sharePackage, C1840770xtQ c1840770xtQ, MutableLiveData<List<IMContact>> mutableLiveData, Function2<? super Boolean, ? super IMContact, Unit> function2) {
        this.LIZIZ = sharePackage;
        this.LIZJ = c1840770xtQ;
        this.LIZLLL = mutableLiveData;
        this.LJ = function2;
    }
}
