package com.ss.android.ugc.aweme.im.business.chat.feature.editrecallmsg;

import X.InterfaceC1728110uxi;
import X.InterfaceC577380Mdx;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class RecallEditServiceLogic extends RipsServiceLogic implements InterfaceC577380Mdx {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final Lazy c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
    }

    @Override // X.InterfaceC577380Mdx
    public final void requireEditFocus() {
        LJIILLIIL().requireEditFocus();
    }

    @Override // X.InterfaceC577380Mdx
    public final void LJI() {
        LJIILLIIL().clearInputMayHint(null);
    }

    @Override // X.InterfaceC577380Mdx
    public final void LJIILL() {
        LJIILLIIL().switchInput(4, true, true);
    }

    public final InputDrawerApi LJIILLIIL() {
        return (InputDrawerApi) this.d.getValue(this, g[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecallEditServiceLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecallEditServiceLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecallEditServiceLogic.class, "refMsgApi", "getRefMsgApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC577380Mdx
    public final void LJIIIIZZ(String str) {
        LJIILLIIL().addRecallWithLengthCheck(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecallEditServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 235));
        this.d = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.e = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.f = getInjectionAware().LJIIIZ(this, RefMsgApi.class, null);
        new MutableLiveData();
    }

    @Override // X.InterfaceC577420Me1
    public final void onReferenceMsg(Message message, String str) {
        ((RefMsgApi) this.f.getValue(this, g[2])).onReferenceMsg(message, "recallEdit");
    }

    @Override // X.InterfaceC577420Me1
    public final void onReferenceMsg(Message message, String defaultInput, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(defaultInput, "defaultInput");
        ((RefMsgApi) this.f.getValue(this, g[2])).onReferenceMsg(message, defaultInput, map, null);
    }
}
