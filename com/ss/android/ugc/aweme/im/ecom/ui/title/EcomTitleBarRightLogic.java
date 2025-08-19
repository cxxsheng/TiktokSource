package com.ss.android.ugc.aweme.im.ecom.ui.title;

import X.C0UU7;
import X.C1831510xeU;
import Y.AActionS596S0100000_36;
import Y.AConsumerS123S0100000_36;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.ecom.api.EcomListApi;
import com.ss.android.ugc.aweme.im.ecom.ui.list.EcomSessionListApi;
import com.ss.android.ugc.aweme.im.sdk.providedservices.BusinessSessionProxyManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS29S0010000_19;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class EcomTitleBarRightLogic extends BasicRipsLogic<C0UU7> implements EcomTitleBarRightApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty ecomSessionListApi$delegate;

    public final EcomSessionListApi getEcomSessionListApi() {
        return (EcomSessionListApi) this.ecomSessionListApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EcomTitleBarRightLogic.class, "ecomSessionListApi", "getEcomSessionListApi()Lcom/ss/android/ugc/aweme/im/ecom/ui/list/EcomSessionListApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final void clearUnRead() {
        Class clsLIZIZ = PlatformAbility.LIZIZ.getBizSession().LIZIZ();
        if (clsLIZIZ != null) {
            BusinessSessionProxyManager.INSTANCE.clearUnRead("EcomTitleBarRightLogic.clearUnRead", clsLIZIZ);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(801);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList));
        sb.append(']');
        ((EcomListApi) C1831510xeU.LIZ(EcomListApi.class)).markRead(StringBuilderCache.release(sb)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(56), 20), new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this, 156), 20), new AActionS596S0100000_36(this, 0));
    }

    @Override // com.ss.android.ugc.aweme.im.ecom.ui.title.EcomTitleBarRightApi
    public void setVisibility(boolean z) {
        setState(new ALambdaS29S0010000_19(z, 12));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcomTitleBarRightLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.ecomSessionListApi$delegate = getInjectionAware().LJIIIZ(this, EcomSessionListApi.class, "114");
    }
}
