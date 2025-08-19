package com.ss.android.ugc.aweme.notification.general.view.rips.logic;

import X.C03JT;
import X.C0IR7;
import X.C14O0;
import X.C157R;
import X.C15AA;
import X.C15AD;
import X.C205154159h;
import X.C960890b0G;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.dux.tools.ContextExtKt;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTitleLogicApi;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTopBusinessLogicApi;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeSubscribeStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS107S0110000_41;
import kotlin.jvm.internal.ALambdaS140S0101000_41;
import kotlin.jvm.internal.ALambdaS54S0001000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes37.dex */
public final class GeneralNoticeTitleUILogic extends NestedRipsLogic<C15AA> implements IGeneralNoticeTitleLogicApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public C15AD generalNoticeParams;
    public final ReadOnlyProperty iGeneralNoticeTopBusinessApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final IGeneralNoticeTopBusinessLogicApi getIGeneralNoticeTopBusinessApi() {
        return (IGeneralNoticeTopBusinessLogicApi) this.iGeneralNoticeTopBusinessApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTitleLogicApi
    public String getCenterTitleBarText() {
        String str;
        C15AA c15aa = (C15AA) getState();
        if (c15aa == null || (str = c15aa.c) == null) {
            return "";
        }
        return str;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GeneralNoticeTitleUILogic.class, "iGeneralNoticeTopBusinessApi", "getIGeneralNoticeTopBusinessApi()Lcom/ss/android/ugc/aweme/notification/general/view/rips/api/IGeneralNoticeTopBusinessLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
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
            liveData.observe(lifecycleOwner, new C03JT(new ALambdaS925S0100000_41(this, 90)));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPinnedStatusChanged(C0IR7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        setState(new ALambdaS925S0100000_41(event, 92));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onGroupDisturbChanged(C960890b0G event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.generalNoticeParams.LIZ == event.LIZ) {
            setState(new ALambdaS925S0100000_41(event, 91));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNotificationIndicatorEvent(NotificationIndicator event) {
        Intrinsics.checkNotNullParameter(event, "event");
        setState(new ALambdaS54S0001000_41(C157R.LIZ("GeneralNoticeTitleUI#getNoticeUnReadCount"), 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralNoticeTitleUILogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.generalNoticeParams = (C15AD) getInjectionAware().get(C15AD.class, null);
        this.iGeneralNoticeTopBusinessApi$delegate = getInjectionAware().LJI(this, IGeneralNoticeTopBusinessLogicApi.class, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, kotlin.Unit] */
    public final void hookResponse(NoticeResponse noticeResponse) {
        String str;
        SparseArray<NoticeSubscribeStruct> sparseArray;
        boolean z;
        List<NoticeSubscribeStruct> list;
        IGeneralNoticeTopBusinessLogicApi iGeneralNoticeTopBusinessApi;
        Integer businessTabId;
        C15AA c15aa = (C15AA) getState();
        if (c15aa != null) {
            str = c15aa.c;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            setState(new ALambdaS925S0100000_41(noticeResponse, 87));
        }
        int i = 0;
        if (this.generalNoticeParams.LIZ != 90 || ((iGeneralNoticeTopBusinessApi = getIGeneralNoticeTopBusinessApi()) != null && (businessTabId = iGeneralNoticeTopBusinessApi.getBusinessTabId()) != null && businessTabId.intValue() == 0)) {
            C15AA c15aa2 = (C15AA) getState();
            if (c15aa2 == null || (sparseArray = c15aa2.a) == null) {
                sparseArray = new SparseArray<>();
            }
            List<NoticeSubscribeStruct> list2 = noticeResponse.subscribeStructList;
            if (list2 != null) {
                for (NoticeSubscribeStruct noticeSubscribeStruct : list2) {
                    sparseArray.put(noticeSubscribeStruct.LIZ(), noticeSubscribeStruct);
                }
            }
            if (noticeResponse.foldStatus == 1) {
                z = true;
            } else {
                z = false;
            }
            setState(new ALambdaS107S0110000_41((SparseArray) sparseArray, (SparseArray<NoticeSubscribeStruct>) z, true));
            if (C205154159h.LIZ(this.generalNoticeParams.LIZIZ)) {
                setState(new ALambdaS925S0100000_41(noticeResponse, 88));
            } else {
                C15AD c15ad = this.generalNoticeParams;
                if (c15ad.LJIILIIL || (z && !c15ad.LJIIIIZZ && ((list = noticeResponse.subscribeStructList) == null || list.isEmpty()))) {
                    i = 8;
                }
                setState(new ALambdaS140S0101000_41(i, noticeResponse, 1));
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            setState(new ALambdaS925S0100000_41(noticeResponse, 89));
        }
    }
}
