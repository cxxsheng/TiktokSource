package com.ss.android.ugc.aweme.bizmodule.fullfeed.viewmodel;

import X.C979900bUv;
import X.C979980bV3;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyPendantStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes17.dex */
public final class NearbyCommonResourceViewModel extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final MutableLiveData<NearbyPendantStruct> a;
    public final MutableLiveData<NearbyPendantStruct> b;
    public final C979980bV3 c;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0bV3] */
    public NearbyCommonResourceViewModel() {
        MutableLiveData<NearbyPendantStruct> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = mutableLiveData;
        this.c = new Object() { // from class: X.0bV3
        };
    }

    public final void Yk1(NearbyPageType pageType, C979900bUv requestParam, Map<String, String> customParam) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Intrinsics.checkNotNullParameter(customParam, "customParam");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NearbyCommonResourceViewModel$sendRequest$1(this, pageType, requestParam, customParam, null), 2, null);
    }
}
