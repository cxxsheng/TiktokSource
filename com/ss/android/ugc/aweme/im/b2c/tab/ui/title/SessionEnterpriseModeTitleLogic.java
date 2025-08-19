package com.ss.android.ugc.aweme.im.b2c.tab.ui.title;

import X.C1865360yX5;
import X.C20437814rN;
import X.InterfaceC1865440yXD;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMessageTabShowLoadingExp;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.NetworkDependImpl;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.MessageTabNetWorkDelegate;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionNetWorkUnConnectedApi;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public class SessionEnterpriseModeTitleLogic extends BasicRipsLogic<C1865360yX5> implements InterfaceC1865440yXD {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final Lazy messageTabNetWorkModel$delegate;
    public final ReadOnlyProperty sessionTitleApi$delegate;

    public String getNormalTitle() {
        return "服务消息";
    }

    private final MessageTabNetWorkDelegate getMessageTabNetWorkModel() {
        return (MessageTabNetWorkDelegate) this.messageTabNetWorkModel$delegate.getValue();
    }

    private final SessionNetWorkUnConnectedApi getSessionTitleApi() {
        return (SessionNetWorkUnConnectedApi) this.sessionTitleApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        getMessageTabNetWorkModel().LIZIZ();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SessionEnterpriseModeTitleLogic.class, "sessionTitleApi", "getSessionTitleApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/titlebar/title/SessionNetWorkUnConnectedApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        MessageTabNetWorkDelegate messageTabNetWorkModel = getMessageTabNetWorkModel();
        messageTabNetWorkModel.LJI("onDestroy");
        if (ImMessageTabShowLoadingExp.LIZ()) {
            C20437814rN.LJ();
            NetworkDependImpl.LIZ.LJ(messageTabNetWorkModel);
            ActivityStack.removeAppBackGroundListener(messageTabNetWorkModel.d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionEnterpriseModeTitleLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.sessionTitleApi$delegate = getInjectionAware().LJI(this, SessionNetWorkUnConnectedApi.class, null);
        this.messageTabNetWorkModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 267));
    }

    @Override // X.InterfaceC1865440yXD
    public void onStatusChange(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        setState(new ALambdaS920S0100000_36(this, 99));
                        SessionNetWorkUnConnectedApi sessionTitleApi = getSessionTitleApi();
                        if (sessionTitleApi != null) {
                            sessionTitleApi.onNetWorkStatusChange(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                setState(new ALambdaS920S0100000_36(this, 98));
                SessionNetWorkUnConnectedApi sessionTitleApi2 = getSessionTitleApi();
                if (sessionTitleApi2 == null) {
                    return;
                }
                sessionTitleApi2.onNetWorkStatusChange(false);
                return;
            }
            setState(AFLambdaS394S0000000_36.get$arr$(42));
            SessionNetWorkUnConnectedApi sessionTitleApi3 = getSessionTitleApi();
            if (sessionTitleApi3 != null) {
                sessionTitleApi3.onNetWorkStatusChange(true);
            }
            getMessageTabNetWorkModel().LIZJ();
            return;
        }
        setState(AFLambdaS394S0000000_36.get$arr$(41));
        SessionNetWorkUnConnectedApi sessionTitleApi4 = getSessionTitleApi();
        if (sessionTitleApi4 == null) {
            return;
        }
        sessionTitleApi4.onNetWorkStatusChange(true);
    }
}
