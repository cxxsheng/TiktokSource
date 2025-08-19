package com.ss.android.ugc.aweme.enterprise.shop;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.enterprise.shop.model.ImageInfo;
import com.ss.android.ugc.aweme.enterprise.shop.model.VideoInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;

/* loaded from: classes2.dex */
public final class EnterpriseShopViewModel extends ViewModel {
    public final String a = "EnterpriseShop";
    public final MutableLiveData<VideoInfo> b = new MutableLiveData<>();
    public final MutableLiveData<ImageInfo> c = new MutableLiveData<>();
    public final String d = "https://api.amemv.com";
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(209));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 57));
}
