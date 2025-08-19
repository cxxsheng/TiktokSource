package com.ss.android.ugc.aweme.notification.general.view.rips.logic;

import X.C03JS;
import X.C14O0;
import X.C969770bEa;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.dux.tools.ContextExtKt;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTitleLogicApi;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes37.dex */
public final class GeneralNoticeBottomTabUILogic extends NestedRipsLogic<C969770bEa> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty iGeneralNoticeTitleApi$delegate;
    public String name;

    public final IGeneralNoticeTitleLogicApi getIGeneralNoticeTitleApi() {
        return (IGeneralNoticeTitleLogicApi) this.iGeneralNoticeTitleApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GeneralNoticeBottomTabUILogic.class, "iGeneralNoticeTitleApi", "getIGeneralNoticeTitleApi()Lcom/ss/android/ugc/aweme/notification/general/view/rips/api/IGeneralNoticeTitleLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        Object obj = null;
        Object obj2 = getInjectionAware().get(Context.class, null);
        if (obj2 instanceof FragmentActivity) {
            obj = obj2;
        }
        Context context = (Context) obj;
        if (context != null) {
            LiveData liveData = (LiveData) C14O0.LIZ((FragmentActivity) context).a.getValue();
            LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
            Intrinsics.checkNotNull(lifecycleOwner);
            liveData.observe(lifecycleOwner, new C03JS(new ALambdaS925S0100000_41(this, 79)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralNoticeBottomTabUILogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.iGeneralNoticeTitleApi$delegate = getInjectionAware().LJI(this, IGeneralNoticeTitleLogicApi.class, null);
    }
}
