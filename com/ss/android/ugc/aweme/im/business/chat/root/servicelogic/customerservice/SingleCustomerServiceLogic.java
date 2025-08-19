package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.customerservice;

import X.C0K17;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.IMEnterChatServiceLogicOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.customerservice.CustomerServiceViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class SingleCustomerServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final SessionInfo c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final Lazy f;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final boolean needFirstFrameOpt() {
        return IMEnterChatServiceLogicOptExp.LIZ();
    }

    public final CustomerServiceViewModel LJIILLIIL() {
        return (CustomerServiceViewModel) this.f.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleCustomerServiceLogic.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleCustomerServiceLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void doLogicAfterFirstFrame() {
        ((AbsUserInfoServiceLogic) this.d.getValue(this, g[0])).LJIILLIIL().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K17(new ALambdaS897S0100000_13(this, 414)));
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onCreateOpt() {
        super.onCreateOpt();
        CustomerServiceViewModel customerServiceViewModelLJIILLIIL = LJIILLIIL();
        if (customerServiceViewModelLJIILLIIL != null) {
            customerServiceViewModelLJIILLIIL.bl1((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null), this.c);
        }
        ((ListLogicApi) this.e.getValue(this, g[1])).registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0MPx
            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onDelMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoadOlderMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoading() {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onRecallMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onUpdateMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String str) {
                CustomerServiceViewModel customerServiceViewModelLJIILLIIL2 = this.a.LJIILLIIL();
                if (customerServiceViewModelLJIILLIIL2 != null) {
                    customerServiceViewModelLJIILLIIL2.dl1(list);
                }
            }
        }, false);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        CustomerServiceViewModel customerServiceViewModelLJIILLIIL = LJIILLIIL();
        if (customerServiceViewModelLJIILLIIL != null) {
            customerServiceViewModelLJIILLIIL.bl1((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null), this.c);
        }
        ReadOnlyProperty readOnlyProperty = this.d;
        KProperty<?>[] kPropertyArr = g;
        ((AbsUserInfoServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[0])).LJIILLIIL().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K17(new ALambdaS897S0100000_13(this, 415)));
        ((ListLogicApi) this.e.getValue(this, kPropertyArr[1])).registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0MPw
            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onDelMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoadOlderMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoading() {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onRecallMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onUpdateMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String str) {
                CustomerServiceViewModel customerServiceViewModelLJIILLIIL2 = this.a.LJIILLIIL();
                if (customerServiceViewModelLJIILLIIL2 != null) {
                    customerServiceViewModelLJIILLIIL2.dl1(list);
                }
            }
        }, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleCustomerServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = getInjectionAware().LJIIIZ(this, AbsUserInfoServiceLogic.class, null);
        this.e = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 440));
    }
}
