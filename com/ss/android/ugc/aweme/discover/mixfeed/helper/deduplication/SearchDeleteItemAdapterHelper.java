package com.ss.android.ugc.aweme.discover.mixfeed.helper.deduplication;

import X.C887990Ylm;
import X.C888000Yln;
import X.InterfaceC887980Yll;
import X.InterfaceC888300YmH;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public final class SearchDeleteItemAdapterHelper implements InterfaceC888300YmH<C887990Ylm> {
    public final InterfaceC887980Yll LIZ;
    public int LIZIZ;
    public final Lazy LIZJ;

    @Override // X.InterfaceC888300YmH
    public final Class<C887990Ylm> LIZ() {
        return C887990Ylm.class;
    }

    public final void LIZIZ() {
        if (!DeleteItemDontUseSafeEventBusWrapper.LIZ()) {
            C888000Yln.LIZJ.LIZ(this);
        } else {
            EventBusWrapper.register(this);
        }
    }

    public final void LIZJ() {
        if (!DeleteItemDontUseSafeEventBusWrapper.LIZ()) {
            C888000Yln.LIZJ.LIZLLL(this);
        } else {
            if (!DeleteItemDontUseSafeEventBusWrapper.LIZ()) {
                return;
            }
            EventBusWrapper.unregister(this);
        }
    }

    @Subscribe
    public final void onReceiveEvent(C887990Ylm deleteItemEvent) {
        Intrinsics.checkNotNullParameter(deleteItemEvent, "deleteItemEvent");
        if (this.LIZ.LLLLLLLLLL() == deleteItemEvent.LIZ) {
            this.LIZ.LLLLZIL(deleteItemEvent.LJ, deleteItemEvent.LIZIZ, deleteItemEvent.LJFF, null, deleteItemEvent.LIZJ);
        }
    }

    @Override // X.InterfaceC888300YmH
    public void onReceiveVideoEvent(C887990Ylm deleteItemEvent) {
        Intrinsics.checkNotNullParameter(deleteItemEvent, "deleteItemEvent");
        if (this.LIZ.LLLLLLLLLL() == deleteItemEvent.LIZ) {
            this.LIZ.LLLLZIL(deleteItemEvent.LJ, deleteItemEvent.LIZIZ, deleteItemEvent.LJFF, null, deleteItemEvent.LIZJ);
        }
    }

    public SearchDeleteItemAdapterHelper(InterfaceC887980Yll adapterHolder) {
        Intrinsics.checkNotNullParameter(adapterHolder, "adapterHolder");
        this.LIZ = adapterHolder;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(183));
        if (!DeleteItemDontUseSafeEventBusWrapper.LIZ()) {
            C888000Yln.LIZJ.LIZ(this);
        }
    }

    public final void LIZLLL(String str) {
        int iIntValue = 1;
        if (str != null && str.length() != 0) {
            Map map = (Map) this.LIZJ.getValue();
            Integer num = (Integer) ((Map) this.LIZJ.getValue()).get(str);
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            map.put(str, Integer.valueOf(iIntValue));
            return;
        }
        this.LIZIZ++;
    }
}
