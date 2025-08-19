package com.ss.android.ugc.aweme.im.format.chatroom.single.logic;

import X.C0K1J;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.network.FormatNetworkStatusChangeLogic;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatGetRoomStateLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final CompositeDisposable f;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        this.f.clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatGetRoomStateLogic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatGetRoomStateLogic.class, "formatNetworkStatusLogic", "getFormatNetworkStatusLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/network/FormatNetworkStatusChangeLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatGetRoomStateLogic.class, "formatSwitchChatModeLogic", "getFormatSwitchChatModeLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/single/logic/FormatSwitchChatModeLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        MutableLiveData<Integer> mutableLiveData;
        super.onCreate();
        FormatNetworkStatusChangeLogic formatNetworkStatusChangeLogic = (FormatNetworkStatusChangeLogic) this.d.getValue(this, g[1]);
        if (formatNetworkStatusChangeLogic != null && (mutableLiveData = formatNetworkStatusChangeLogic.c) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K1J(new ALambdaS918S0100000_34(this, 717)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatGetRoomStateLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJI(this, FormatPlayServiceLogic.class, null);
        this.d = getInjectionAware().LJI(this, FormatNetworkStatusChangeLogic.class, null);
        this.e = getInjectionAware().LJI(this, FormatSwitchChatModeLogic.class, null);
        this.f = new CompositeDisposable();
    }
}
