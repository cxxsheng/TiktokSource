package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS145S0110000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ChatPadServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final SessionInfo c;
    public final MutableLiveData<Boolean> d;
    public final ReadOnlyProperty e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatPadServiceLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        this.d.setValue(Boolean.valueOf(this.c.getPadModeInitIsLandScope()));
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        ((List) this.f.getValue()).clear();
        ((List) this.h.getValue()).clear();
        ((List) this.g.getValue()).clear();
    }

    public final void LJIILLIIL(boolean z) {
        ThreadExtensionKt.postOnUiThread(new ALambdaS145S0110000_34(this, z, 4));
    }

    public final void LJIIZILJ(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((List) this.g.getValue()).add(listener);
    }

    public final void LJIJ(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((List) this.h.getValue()).add(listener);
    }

    public final void LJIJI(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((List) this.f.getValue()).add(listener);
    }

    public final void LJIJJ(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((List) this.f.getValue()).remove(listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatPadServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = new MutableLiveData<>(Boolean.TRUE);
        this.e = getInjectionAware().LJI(this, ListLogicApi.class, null);
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(521));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(520));
        this.h = LazyKt__LazyJVMKt.lazy((ChatPadServiceLogic$msgTabClickListeners$2) new Function0<List<Function1<? super Boolean, ? extends Unit>>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic$msgTabClickListeners$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<Function1<? super Boolean, ? extends Unit>> invoke() {
                return new ArrayList();
            }
        });
    }
}
