package com.ss.android.ugc.aweme.notification.general.view.rips.logic;

import X.C03JU;
import X.C0UUI;
import X.C1034140cuP;
import X.C14O0;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.dux.tools.ContextExtKt;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTypeListLogicApi;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import java.util.List;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GeneralNoticeTypeListLogic extends NestedRipsLogic<C0UUI> implements IGeneralNoticeTypeListLogicApi {
    @Override // com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTypeListLogicApi
    public int getFirstNoticeTypeStructType() {
        return -1;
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
            liveData.observe(lifecycleOwner, new C03JU(new ALambdaS925S0100000_41(this, 95)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralNoticeTypeListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    @Override // com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTypeListLogicApi
    public void showTypeList(List<C1034140cuP> list) {
        setState(new ALambdaS903S0100000_19(list, (List<String>) 526));
    }
}
