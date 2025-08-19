package com.ss.android.ugc.aweme.notification.general.view.rips.logic;

import X.C0UUP;
import X.C14O0;
import X.C15AD;
import X.C870103Lk;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.dux.tools.ContextExtKt;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTopBusinessLogicApi;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GeneralNoticeTopBusinessTabUILogic extends NestedRipsLogic<C0UUP> implements IGeneralNoticeTopBusinessLogicApi {
    public boolean canShowBusinessSubTabList;
    public C15AD generalNoticeParams;
    public Integer mCurrentBusinessTabId;
    public Integer noticeHasRead;

    @Override // com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTopBusinessLogicApi
    public boolean canShowBusinessSubTabList() {
        return this.canShowBusinessSubTabList;
    }

    @Override // com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTopBusinessLogicApi
    public Integer getBusinessTabId() {
        return this.mCurrentBusinessTabId;
    }

    public final Integer getMCurrentBusinessTabId() {
        return this.mCurrentBusinessTabId;
    }

    public final Integer getNoticeHasRead() {
        return this.noticeHasRead;
    }

    @Override // com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTopBusinessLogicApi
    public Integer getNoticeHasReadStatus() {
        return this.noticeHasRead;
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
            liveData.observe(lifecycleOwner, new C870103Lk(new ALambdaS925S0100000_41(this, 94)));
        }
    }

    public final void setMCurrentBusinessTabId(Integer num) {
        this.mCurrentBusinessTabId = num;
    }

    public final void setNoticeHasRead(Integer num) {
        this.noticeHasRead = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralNoticeTopBusinessTabUILogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.generalNoticeParams = (C15AD) getInjectionAware().get(C15AD.class, null);
        this.mCurrentBusinessTabId = 0;
        this.noticeHasRead = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hookResponse(NoticeResponse noticeResponse) {
        boolean z;
        if (this.generalNoticeParams.LIZ == 90) {
            setState(new ALambdaS925S0100000_41(noticeResponse, 93));
        }
        C0UUP c0uup = (C0UUP) getState();
        if (c0uup != null && c0uup.a != null) {
            z = true;
        } else {
            z = false;
        }
        this.canShowBusinessSubTabList = z;
    }
}
