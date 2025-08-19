package com.ss.android.ugc.aweme.im.format.chatroom.single.logic;

import X.C03KC;
import X.C1707860uR3;
import X.InterfaceC1707870uR4;
import X.InterfaceC1728110uxi;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.format.service.IFormatSDKService;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatGiftServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final InterfaceC1707870uR4 c;
    public final ReadOnlyProperty d;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatGiftServiceLogic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        InterfaceC1707870uR4 interfaceC1707870uR4 = this.c;
        if (interfaceC1707870uR4 != null) {
            interfaceC1707870uR4.LIZIZ();
        }
        InterfaceC1707870uR4 interfaceC1707870uR42 = this.c;
        if (interfaceC1707870uR42 != null) {
            interfaceC1707870uR42.stop();
        }
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        MutableLiveData<C1707860uR3> mutableLiveData;
        super.onCreate();
        InterfaceC1707870uR4 interfaceC1707870uR4 = this.c;
        if (interfaceC1707870uR4 != null) {
            interfaceC1707870uR4.LIZ((Context) getInjectionAware().get(Context.class, null));
        }
        FormatPlayServiceLogic formatPlayServiceLogic = (FormatPlayServiceLogic) this.d.getValue(this, e[0]);
        if (formatPlayServiceLogic != null && (mutableLiveData = formatPlayServiceLogic.f) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C03KC(new ALambdaS918S0100000_34(this, 718)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatGiftServiceLogic(InterfaceC1728110uxi ripsContext) {
        InterfaceC1707870uR4 interfaceC1707870uR4CreateGiftService;
        ILive live;
        IFormatSDKService formatSDKService;
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (formatSDKService = live.getFormatSDKService()) != null) {
            interfaceC1707870uR4CreateGiftService = formatSDKService.createGiftService();
        } else {
            interfaceC1707870uR4CreateGiftService = null;
        }
        this.c = interfaceC1707870uR4CreateGiftService;
        this.d = getInjectionAware().LJI(this, FormatPlayServiceLogic.class, null);
    }
}
