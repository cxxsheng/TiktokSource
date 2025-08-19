package com.bytedance.android.livesdkapi.service.floatwindow.platform;

import Y.AComparatorS72S0000000_19;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLogAbility;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.model.LiveBizWindowAbilityEnv;
import com.bytedance.android.livesdkapi.service.vs.IPaidInRoomFloatWindowAbilityCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveBizWindowAbilityCenter {
    public final LiveBizWindowAbilityEnv LIZ;
    public final List<AbsLiveBizWindowLayoutAbility> LIZIZ;
    public final List<AbsLiveBizWindowWidgetAbility> LIZJ;
    public final List<AbsLiveBizWindowLogAbility> LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final AbsLiveBizWindowLayoutAbility getCurLayoutAbility() {
        AbsLiveBizWindowLayoutAbility next;
        Iterator<AbsLiveBizWindowLayoutAbility> it = this.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.enable()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    public final AbsLiveBizWindowLogAbility getCurLogAbility() {
        AbsLiveBizWindowLogAbility next;
        Iterator<AbsLiveBizWindowLogAbility> it = this.LIZLLL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.enable()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    public final AbsLiveBizWindowWidgetAbility getCurWidgetAbility() {
        AbsLiveBizWindowWidgetAbility next;
        Iterator<AbsLiveBizWindowWidgetAbility> it = this.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.enable()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    public final void unInitAbility() {
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LIZJ).clear();
        ((ArrayList) this.LIZLLL).clear();
    }

    public final void initAbility() {
        AbsLiveBizWindowLogAbility absLiveBizWindowLogAbilityProvideWindowLogAbility;
        AbsLiveBizWindowLogAbility liveBizWindowLogAbility;
        AbsLiveBizWindowWidgetAbility absLiveBizWindowWidgetAbilityProvideWindowWidgetAbility;
        AbsLiveBizWindowWidgetAbility liveBizWindowWidgetAbility;
        AbsLiveBizWindowLayoutAbility absLiveBizWindowLayoutAbilityProvideWindowLayoutAbility;
        AbsLiveBizWindowLayoutAbility liveBizWindowLayoutAbility;
        IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) this.LJ.getValue();
        if (iHostCommerceServiceLive != null && (liveBizWindowLayoutAbility = iHostCommerceServiceLive.getLiveBizWindowLayoutAbility()) != null) {
            ((ArrayList) this.LIZIZ).add(liveBizWindowLayoutAbility);
        }
        IPaidInRoomFloatWindowAbilityCenter iPaidInRoomFloatWindowAbilityCenter = (IPaidInRoomFloatWindowAbilityCenter) this.LJFF.getValue();
        if (iPaidInRoomFloatWindowAbilityCenter != null && (absLiveBizWindowLayoutAbilityProvideWindowLayoutAbility = iPaidInRoomFloatWindowAbilityCenter.provideWindowLayoutAbility()) != null) {
            ((ArrayList) this.LIZIZ).add(absLiveBizWindowLayoutAbilityProvideWindowLayoutAbility);
        }
        IHostCommerceServiceLive iHostCommerceServiceLive2 = (IHostCommerceServiceLive) this.LJ.getValue();
        if (iHostCommerceServiceLive2 != null && (liveBizWindowWidgetAbility = iHostCommerceServiceLive2.getLiveBizWindowWidgetAbility()) != null) {
            ((ArrayList) this.LIZJ).add(liveBizWindowWidgetAbility);
        }
        IPaidInRoomFloatWindowAbilityCenter iPaidInRoomFloatWindowAbilityCenter2 = (IPaidInRoomFloatWindowAbilityCenter) this.LJFF.getValue();
        if (iPaidInRoomFloatWindowAbilityCenter2 != null && (absLiveBizWindowWidgetAbilityProvideWindowWidgetAbility = iPaidInRoomFloatWindowAbilityCenter2.provideWindowWidgetAbility()) != null) {
            ((ArrayList) this.LIZJ).add(absLiveBizWindowWidgetAbilityProvideWindowWidgetAbility);
        }
        IHostCommerceServiceLive iHostCommerceServiceLive3 = (IHostCommerceServiceLive) this.LJ.getValue();
        if (iHostCommerceServiceLive3 != null && (liveBizWindowLogAbility = iHostCommerceServiceLive3.getLiveBizWindowLogAbility()) != null) {
            ((ArrayList) this.LIZLLL).add(liveBizWindowLogAbility);
        }
        IPaidInRoomFloatWindowAbilityCenter iPaidInRoomFloatWindowAbilityCenter3 = (IPaidInRoomFloatWindowAbilityCenter) this.LJFF.getValue();
        if (iPaidInRoomFloatWindowAbilityCenter3 != null && (absLiveBizWindowLogAbilityProvideWindowLogAbility = iPaidInRoomFloatWindowAbilityCenter3.provideWindowLogAbility()) != null) {
            ((ArrayList) this.LIZLLL).add(absLiveBizWindowLogAbilityProvideWindowLogAbility);
        }
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((AbsLiveBizWindowLayoutAbility) it.next()).setAbilityEnv(this.LIZ);
        }
        Iterator it2 = ((ArrayList) this.LIZJ).iterator();
        while (it2.hasNext()) {
            ((AbsLiveBizWindowWidgetAbility) it2.next()).setAbilityEnv(this.LIZ);
        }
        Iterator it3 = ((ArrayList) this.LIZLLL).iterator();
        while (it3.hasNext()) {
            ((AbsLiveBizWindowLogAbility) it3.next()).setAbilityEnv(this.LIZ);
        }
        ArrayList arrayList = (ArrayList) this.LIZIZ;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS72S0000000_19(80));
        }
        ArrayList arrayList2 = (ArrayList) this.LIZJ;
        if (arrayList2.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new AComparatorS72S0000000_19(80));
        }
        ArrayList arrayList3 = (ArrayList) this.LIZLLL;
        if (arrayList3.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList3, new AComparatorS72S0000000_19(80));
        }
    }

    public LiveBizWindowAbilityCenter(LiveBizWindowAbilityEnv abilityEnv) {
        Intrinsics.checkNotNullParameter(abilityEnv, "abilityEnv");
        this.LIZ = abilityEnv;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
        this.LIZLLL = new ArrayList();
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(583));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(584));
    }
}
