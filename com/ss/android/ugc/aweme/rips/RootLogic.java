package com.ss.android.ugc.aweme.rips;

import X.C1708080uRP;
import X.C1E62;
import X.InterfaceC1719220ujN;
import com.ss.android.ugc.aweme.IMEnterChatServiceLogicDispatchOptExp;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class RootLogic extends NestedRipsLogic<C1708080uRP> {
    public final List<C1E62> serviceLogics;
    public final List<C1E62> serviceLogicsAfterFirstFrame;

    public final List<C1E62> getServiceLogics$rips_release() {
        return this.serviceLogics;
    }

    public final List<C1E62> getServiceLogicsAfterFirstFrame$rips_release() {
        return this.serviceLogicsAfterFirstFrame;
    }

    public final void attach(Function1<? super InterfaceC1719220ujN, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(new InterfaceC1719220ujN() { // from class: X.0v34
            @Override // X.InterfaceC1719220ujN
            public final void LIZ(Class<? extends RipsServiceLogic> clazz) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                this.LIZ.getServiceLogics$rips_release().add(new C1E62(null, RipsServiceLogic.ServiceType.Basic, clazz));
            }

            @Override // X.InterfaceC1719220ujN
            public final void LIZJ(Class<? extends RipsServiceLogic> clazz, RipsServiceLogic.ServiceType type) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                Intrinsics.checkNotNullParameter(type, "type");
                RipsServiceLogic.ServiceType serviceType = RipsServiceLogic.ServiceType.BusinessAfterFirstFrame;
                if (type == serviceType && ((Boolean) IMEnterChatServiceLogicDispatchOptExp.LIZIZ.getValue()).booleanValue()) {
                    this.LIZ.getServiceLogicsAfterFirstFrame$rips_release().add(new C1E62(null, serviceType, clazz));
                } else {
                    this.LIZ.getServiceLogics$rips_release().add(new C1E62(null, RipsServiceLogic.ServiceType.Business, clazz));
                }
            }

            @Override // X.InterfaceC1719220ujN
            public final void LIZIZ(C1719260ujR config, RipsServiceLogic.ServiceType type, Class clazz) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(type, "type");
                RipsServiceLogic.ServiceType serviceType = RipsServiceLogic.ServiceType.BusinessAfterFirstFrame;
                if (type == serviceType && ((Boolean) IMEnterChatServiceLogicDispatchOptExp.LIZIZ.getValue()).booleanValue()) {
                    this.LIZ.getServiceLogicsAfterFirstFrame$rips_release().add(new C1E62(config, serviceType, clazz));
                } else {
                    this.LIZ.getServiceLogics$rips_release().add(new C1E62(config, RipsServiceLogic.ServiceType.Business, clazz));
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.serviceLogics = new ArrayList();
        this.serviceLogicsAfterFirstFrame = new ArrayList();
    }
}
