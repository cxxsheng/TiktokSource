package com.ss.android.ugc.aweme.goldbooster;

import X.C1128950fNK;
import X.C779860Ubl;
import X.InterfaceC1128400fMR;
import X.InterfaceC1128960fNL;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService;
import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.INewPendantFactory;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PendantGrayService implements IPendantGrayService {
    public static final C1128950fNK Companion = new Object() { // from class: X.0fNK
    };
    public Boolean isSetPendantGray;
    public final Lazy keva$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(269));
    public final Lazy listenerList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(270));

    private final Keva getKeva() {
        Object value = this.keva$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    private final CopyOnWriteArrayList<InterfaceC1128960fNL> getListenerList() {
        return (CopyOnWriteArrayList) this.listenerList$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService
    public boolean isPendantSetGray() {
        Boolean boolIsSetPendantGray = isSetPendantGray();
        if (boolIsSetPendantGray != null) {
            return boolIsSetPendantGray.booleanValue();
        }
        return false;
    }

    private final Boolean isSetPendantGray() {
        if (this.isSetPendantGray == null) {
            this.isSetPendantGray = Boolean.valueOf(getKeva().getBoolean("is_set_gray", false));
        }
        return this.isSetPendantGray;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService
    public void addListener(InterfaceC1128960fNL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getListenerList().add(listener);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService
    public void removeListener(InterfaceC1128960fNL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getListenerList().remove(listener);
    }

    private final void setSetPendantGray(Boolean bool) {
        this.isSetPendantGray = bool;
        if (bool != null) {
            getKeva().storeBoolean("is_set_gray", bool.booleanValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService
    public void setPendantGray(Boolean bool, String enterFrom) {
        boolean zBooleanValue;
        InterfaceC1128400fMR interfaceC1128400fMRLIZ;
        Set<IPendant> setLJFF;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPendantGray: enterFrom=");
        sb.append(enterFrom);
        sb.append(", isSetGray=");
        sb.append(bool);
        sb.append(", this.isSetPendantGray=");
        sb.append(isSetPendantGray());
        C779860Ubl.LIZJ("PendantGrayService", StringBuilderCache.release(sb));
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!Intrinsics.areEqual(isSetPendantGray(), Boolean.valueOf(zBooleanValue))) {
            setSetPendantGray(Boolean.valueOf(zBooleanValue));
            IPendantFactory iPendantFactory = (IPendantFactory) ServiceManagerExt.getOrNull(IPendantFactory.class);
            if (iPendantFactory != null && (setLJFF = iPendantFactory.LJFF()) != null) {
                Iterator<T> it = setLJFF.iterator();
                while (it.hasNext()) {
                    ((IPendant) it.next()).setPendantGray(zBooleanValue);
                }
            }
            INewPendantFactory iNewPendantFactory = (INewPendantFactory) ServiceManagerExt.getOrNull(INewPendantFactory.class);
            if (iNewPendantFactory != null && (interfaceC1128400fMRLIZ = iNewPendantFactory.LIZ("shopping_allowance")) != null) {
                interfaceC1128400fMRLIZ.setPendantGray(zBooleanValue);
            }
            CopyOnWriteArrayList<InterfaceC1128960fNL> listenerList = getListenerList();
            if (!listenerList.isEmpty()) {
                Iterator<InterfaceC1128960fNL> it2 = listenerList.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZ(isSetPendantGray());
                }
            }
        }
    }
}
