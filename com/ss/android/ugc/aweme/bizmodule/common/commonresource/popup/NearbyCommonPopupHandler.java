package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup;

import X.C1167504ak;
import X.C976230bP0;
import X.C977960bRn;
import X.InterfaceC973680bKt;
import X.InterfaceC979920bUx;
import X.InterfaceC979990bV4;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.growth.DiamondCommonBannerExclusionManager;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ResourceType;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonResourceDataStruct;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyCommonPopupHandler implements InterfaceC979920bUx {
    public final ICommonResourceAbility a;
    public final InterfaceC973680bKt b;
    public final Lazy c;

    @Override // X.InterfaceC979920bUx
    public final void LIZ() {
    }

    @Override // X.InterfaceC979920bUx
    public final void LIZJ() {
    }

    @Override // X.InterfaceC979920bUx
    public final void onRequestFail() {
    }

    public final List<InterfaceC979990bV4> LIZIZ() {
        return (List) this.c.getValue();
    }

    @Override // X.InterfaceC979920bUx
    public final ResourceType[] getResourceType() {
        return new ResourceType[]{ResourceType.BOTTOM_BANNER, ResourceType.POPUP};
    }

    @Override // X.InterfaceC979920bUx
    public final void LIZLLL() {
        List<InterfaceC979990bV4> listLIZIZ = LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                ((InterfaceC979990bV4) it.next()).LIZLLL();
            }
        }
    }

    @Override // X.InterfaceC979920bUx
    public final Map<String, String> LJIILIIL() {
        HashMap map = new HashMap();
        List<InterfaceC979990bV4> listLIZIZ = LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                ((InterfaceC979990bV4) it.next()).LJIIIZ();
            }
        }
        return map;
    }

    @Override // X.InterfaceC979920bUx
    public final void handlePageResume() {
        List<InterfaceC979990bV4> listLIZIZ = LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                ((InterfaceC979990bV4) it.next()).handlePageResume();
            }
        }
    }

    @Override // X.InterfaceC979920bUx
    public final void onDestroy() {
        List<InterfaceC979990bV4> listLIZIZ = LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                ((InterfaceC979990bV4) it.next()).onDestroy();
            }
        }
    }

    @Override // X.InterfaceC979920bUx
    public final List<RefreshType> LJIJ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new RefreshType[]{RefreshType.INIT, RefreshType.PULL_DOWN, RefreshType.CLICK_BOTTOM_NAV, RefreshType.REFRESH_FULL_AND_DUAL, RefreshType.UNDERTAKE_AUTO_REFRESH, RefreshType.TRIGGER_RESOURCE, RefreshType.ORDER_MSG, RefreshType.JSB_TRIGGER_FEED_RESOURCE, RefreshType.JSB_TRIGGER_RESOURCE, RefreshType.JSB_TRIGGER_FEED_RESOURCE_SETTING, RefreshType.JSB_TRIGGER_RESOURCE_SETTING});
    }

    @Override // X.InterfaceC979920bUx
    public final void LLILZ(CommonResourceDataStruct commonResourceDataStruct) {
        LJ(commonResourceDataStruct);
    }

    @Override // X.InterfaceC979920bUx
    public final void LJIIL(InterfaceC973680bKt context) {
        MutableLiveData<CommonResourceDataStruct> mutableLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        List<InterfaceC979990bV4> listLIZIZ = LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                ((InterfaceC979990bV4) it.next()).LJIIL(context);
            }
        }
        C977960bRn c977960bRnLIZ = C976230bP0.LIZ(context.getFragment());
        if (c977960bRnLIZ != null && (mutableLiveData = c977960bRnLIZ.d) != null) {
            mutableLiveData.observe(context.getFragment(), new C1167504ak(new ALambdaS907S0100000_23(this, 253)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00a7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonResourceDataStruct r12) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.NearbyCommonPopupHandler.LJ(com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonResourceDataStruct):void");
    }

    public NearbyCommonPopupHandler(CommonResourceAbility commonResourceAbility, InterfaceC973680bKt popupContext, DiamondCommonBannerExclusionManager diamondCommonBannerExclusionManager) {
        Intrinsics.checkNotNullParameter(popupContext, "popupContext");
        this.a = commonResourceAbility;
        this.b = popupContext;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 244));
    }
}
