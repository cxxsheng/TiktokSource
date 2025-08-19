package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C0GA9;
import X.C1002590c5W;
import X.C1009660cGv;
import X.C5660022l;
import X.C972830bJW;
import X.C973460bKX;
import X.C973570bKi;
import X.C973590bKk;
import X.C973600bKl;
import X.C975660bO5;
import X.C975700bO9;
import X.C976300bP7;
import X.C976360bPD;
import X.C976430bPK;
import X.C979050bTY;
import X.C979250bTs;
import X.C979280bTv;
import X.C979490bUG;
import X.C979900bUv;
import X.C979910bUw;
import X.C980970bWe;
import X.C981060bWn;
import X.C981630bXi;
import X.C989900bl3;
import X.C995490bu4;
import X.InterfaceC972370bIm;
import X.InterfaceC973680bKt;
import X.InterfaceC973700bKv;
import X.InterfaceC975600bNz;
import X.InterfaceC979920bUx;
import X.InterfaceC980940bWb;
import X.InterfaceC981130bWu;
import X.InterfaceC981650bXk;
import android.os.Bundle;
import android.view.View;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskConfig;
import com.bytedance.locallife.aweme.groupon.bizmodule.growth.DiamondCommonBannerExclusionManager;
import com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.bizmodule.c2feed.viewmodel.NearbyC2PartlyRefreshViewModel;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ResourceType;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance.C2ActivityEntranceData;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.commondialog.ClickThroughDialogDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonResourceDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.utils.CommonDialogPerfManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.Logger;
import com.vivo.push.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class NearbyC2ResourceComponent extends AbstractC981210bX2 implements InterfaceC972370bIm<CommonResourceDataStruct, C979900bUv>, InterfaceC973700bKv {
    public InterfaceC981130bWu i;
    public C973600bKl j;
    public DiamondCommonBannerExclusionManager k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7952m;
    public long n;

    public final List<InterfaceC979920bUx> LJIIZILJ() {
        return (List) this.f7952m.getValue();
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        InterfaceC981650bXk interfaceC981650bXkLIZ;
        C1009660cGv.LIZJ(this);
        List<InterfaceC979920bUx> listLJIIZILJ = LJIIZILJ();
        if (listLJIIZILJ != null) {
            Iterator<T> it = listLJIIZILJ.iterator();
            while (it.hasNext()) {
                ((InterfaceC979920bUx) it.next()).onDestroy();
            }
        }
        CommonResourceAbility commonResourceAbility = (CommonResourceAbility) this.l.getValue();
        C981630bXi c981630bXi = null;
        if (commonResourceAbility != null) {
            commonResourceAbility.LJIIJJI.clear();
            commonResourceAbility.LIZIZ = null;
            EventBusWrapper.unregister(commonResourceAbility);
            C1002590c5W.LIZ(commonResourceAbility.LIZ).unregister(commonResourceAbility);
            C995490bu4.LJ("nearbyLifeServiceDropDownDialogExposure", commonResourceAbility.LJIIL);
            C995490bu4.LJI("lifeMallDualPopUpCommonShowStatus", commonResourceAbility.LJIILIIL);
            commonResourceAbility.LIZJ = false;
            commonResourceAbility.LIZLLL = false;
            commonResourceAbility.LJ = false;
            commonResourceAbility.LJFF = null;
            commonResourceAbility.LJII = false;
            commonResourceAbility.LJI = null;
        }
        InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = this.a.LJIIIIZZ();
        if (interfaceC975600bNzLJIIIIZZ != null) {
            interfaceC975600bNzLJIIIIZZ.LIZIZ(this);
        }
        DiamondCommonBannerExclusionManager diamondCommonBannerExclusionManager = this.k;
        if (diamondCommonBannerExclusionManager != null) {
            InterfaceC973680bKt interfaceC973680bKt = diamondCommonBannerExclusionManager.LIZ;
            if (interfaceC973680bKt != null && (interfaceC981650bXkLIZ = interfaceC973680bKt.LIZ()) != null) {
                interfaceC981650bXkLIZ.LIZIZ(diamondCommonBannerExclusionManager.LIZLLL);
            }
            InterfaceC981650bXk interfaceC981650bXkLIZ2 = diamondCommonBannerExclusionManager.LIZ.LIZ();
            if (interfaceC981650bXkLIZ2 != null) {
                C981060bWn c981060bWn = diamondCommonBannerExclusionManager.LIZLLL;
                if (c981060bWn != null) {
                    c981630bXi = c981060bWn.d;
                }
                interfaceC981650bXkLIZ2.LIZ(c981630bXi);
            }
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePageResume(boolean z) {
        this.f = true;
        List<InterfaceC979920bUx> listLJIIZILJ = LJIIZILJ();
        if (listLJIIZILJ != null) {
            Iterator<T> it = listLJIIZILJ.iterator();
            while (it.hasNext()) {
                ((InterfaceC979920bUx) it.next()).handlePageResume();
            }
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePageStop(boolean z) {
        this.f = false;
        List<InterfaceC979920bUx> listLJIIZILJ = LJIIZILJ();
        if (listLJIIZILJ != null) {
            Iterator<T> it = listLJIIZILJ.iterator();
            while (it.hasNext()) {
                ((InterfaceC979920bUx) it.next()).LIZLLL();
            }
        }
    }

    @Override // X.InterfaceC973700bKv
    public final void LJJLL(C973590bKk<C975700bO9> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZJ.LIZ.requestResource()) {
            C973600bKl c973600bKl = params.LIZ;
            this.j = c973600bKl;
            LJIL(c973600bKl.LIZIZ, c973600bKl);
            this.n = System.currentTimeMillis();
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC989880bl1
    public final void LJI(View view) {
        InterfaceC973680bKt interfaceC973680bKt = this.a;
        InterfaceC981130bWu interfaceC981130bWu = this.i;
        if (interfaceC981130bWu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("c2Container");
            interfaceC981130bWu = null;
        }
        this.k = new DiamondCommonBannerExclusionManager(interfaceC973680bKt, interfaceC981130bWu);
        List<InterfaceC979920bUx> listLJIIZILJ = LJIIZILJ();
        if (listLJIIZILJ != null) {
            Iterator<T> it = listLJIIZILJ.iterator();
            while (it.hasNext()) {
                ((InterfaceC979920bUx) it.next()).LJIIL(this.a);
            }
        }
        CommonResourceAbility commonResourceAbility = (CommonResourceAbility) this.l.getValue();
        if (commonResourceAbility != null) {
            EventBusWrapper.register(commonResourceAbility);
            C1002590c5W.LIZ(commonResourceAbility.LIZ).register(commonResourceAbility);
            C995490bu4.LIZ("nearbyLifeServiceDropDownDialogExposure", commonResourceAbility.LJIIL, commonResourceAbility.LIZ);
            C995490bu4.LIZJ("lifeMallDualPopUpCommonShowStatus", commonResourceAbility.LJIILIIL, commonResourceAbility.LIZ);
        }
    }

    @Override // X.InterfaceC973700bKv
    public final void LJJII(C973460bKX data) {
        Intrinsics.checkNotNullParameter(data, "data");
        HomepageRefreshParams homepageRefreshParams = data.d;
        if (homepageRefreshParams != null && homepageRefreshParams.requestResource()) {
            CommonResourceDataStruct commonResourceDataStruct = new CommonResourceDataStruct(false, null, null, null, null, null, null, null, null);
            C973600bKl c973600bKl = data.b;
            if (c973600bKl == null) {
                c973600bKl = this.j;
            }
            if (data.a) {
                commonResourceDataStruct = new CommonResourceDataStruct(true, data.n, data.p, data.q, data.r, data.h, null, null, data.o);
                if (c973600bKl != null) {
                    LJIJJLI(c973600bKl.LIZIZ, commonResourceDataStruct, c973600bKl, this.n);
                }
            } else if (c973600bKl != null) {
                LJIJ(c973600bKl.LIZIZ, "fail", c973600bKl, this.n);
            }
            commonResourceDataStruct.setRefreshEvent(data.b);
            LJLJL(commonResourceDataStruct);
        }
    }

    @Override // X.InterfaceC972370bIm
    /* renamed from: LJJIFFI, reason: merged with bridge method [inline-methods] */
    public final void LJLJL(CommonResourceDataStruct data) {
        List<InterfaceC979920bUx> listLJIIZILJ;
        C979050bTY c979050bTYLIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        C972830bJW<CommonDialogPerfManager> c972830bJW = CommonDialogPerfManager.LJFF;
        CommonDialogPerfManager commonDialogPerfManagerLIZ = C973570bKi.LIZ(this.a.getPageType());
        if (commonDialogPerfManagerLIZ != null && commonDialogPerfManagerLIZ.LIZJ <= 0) {
            commonDialogPerfManagerLIZ.LIZJ = System.currentTimeMillis();
        }
        C973600bKl refreshEvent = data.getRefreshEvent();
        if ((refreshEvent != null || (refreshEvent = this.j) != null) && (listLJIIZILJ = LJIIZILJ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIIZILJ) {
                if (LJJ(refreshEvent.LIZIZ, (InterfaceC979920bUx) obj, refreshEvent)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC979920bUx) it.next()).LLILZ(data);
            }
        }
        AtomicTaskConfig atomicTaskConfig = data.getAtomicTaskConfig();
        new C979250bTs(this.a.getFragment()).LIZ(new C979280bTv("common_resource"));
        if (atomicTaskConfig != null && (c979050bTYLIZ = C976360bPD.LIZ(this.a.getFragment())) != null) {
            c979050bTYLIZ.al1(atomicTaskConfig);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJSBRefreshNearbyCommonDialogEvent(C979910bUw event) {
        int i;
        RefreshType refreshTypeLIZ;
        NearbyC2PartlyRefreshViewModel nearbyC2PartlyRefreshViewModelLIZ;
        NearbyC2PartlyRefreshViewModel nearbyC2PartlyRefreshViewModelLIZ2;
        Intrinsics.checkNotNullParameter(event, "event");
        int i2 = C0GA9.LIZ[this.a.getPageType().ordinal()];
        if (i2 != 1) {
            i = 2;
            if (i2 != 2) {
                if (i2 == 3) {
                    i = 1;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        } else {
            i = 4;
        }
        if ((event.LIZ & i) == 0 || C989900bl3.LJIILIIL(this.e)) {
            return;
        }
        if (event.LIZJ.isJsbRefreshFeed() && event.LJ && (nearbyC2PartlyRefreshViewModelLIZ2 = C976300bP7.LIZ(this.c)) != null && nearbyC2PartlyRefreshViewModelLIZ2.Yk1(this.c)) {
            refreshTypeLIZ = C975660bO5.LIZ(event.LIZJ);
        } else {
            refreshTypeLIZ = event.LIZJ;
        }
        if (refreshTypeLIZ != null) {
            C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, refreshTypeLIZ, new C976430bPK(event.LIZLLL, event.LIZIZ, 4), null, null, null, false, null, 0, BuildConfig.VERSION_CODE), this.a.getPageType());
        }
        if (event.LIZJ == RefreshType.JSB_TRIGGER_RESOURCE_SETTING && (nearbyC2PartlyRefreshViewModelLIZ = C976300bP7.LIZ(this.c)) != null) {
            nearbyC2PartlyRefreshViewModelLIZ.Yk1(this.c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2ResourceComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(nearbyC2Context, 124));
        this.f7952m = LazyKt__LazyJVMKt.lazy(new ALambdaS548S0200000_23(nearbyC2Context, this, 16));
    }

    public final void LJIL(RefreshType refreshType, C973600bKl c973600bKl) {
        List<InterfaceC979920bUx> listLJIIZILJ = LJIIZILJ();
        if (listLJIIZILJ != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIIZILJ) {
                if (LJJ(refreshType, (InterfaceC979920bUx) obj, c973600bKl)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC979920bUx) it.next()).LIZJ();
            }
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC981130bWu interfaceC981130bWuLJ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
        if (interfaceC981650bXkLIZ != null) {
            interfaceC981130bWuLJ = interfaceC981650bXkLIZ.LJ();
        } else {
            interfaceC981130bWuLJ = null;
        }
        Intrinsics.checkNotNull(interfaceC981130bWuLJ);
        this.i = interfaceC981130bWuLJ;
        C1009660cGv.LIZIZ(this);
        InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = this.a.LJIIIIZZ();
        if (interfaceC975600bNzLJIIIIZZ != null) {
            interfaceC975600bNzLJIIIIZZ.LJIIIIZZ(this);
        }
    }

    public static boolean LJJ(RefreshType refreshType, InterfaceC979920bUx interfaceC979920bUx, C973600bKl c973600bKl) {
        C976430bPK c976430bPK;
        List<Integer> list;
        if (!interfaceC979920bUx.LJIJ().contains(refreshType)) {
            return false;
        }
        Object obj = null;
        if (c973600bKl != null) {
            obj = c973600bKl.LIZJ;
        }
        if ((obj instanceof C976430bPK) && (c976430bPK = (C976430bPK) obj) != null && (list = c976430bPK.LIZIZ) != null) {
            ResourceType[] resourceType = interfaceC979920bUx.getResourceType();
            ArrayList arrayList = new ArrayList(resourceType.length);
            for (ResourceType resourceType2 : resourceType) {
                arrayList.add(Integer.valueOf(resourceType2.getValue()));
            }
            if (CollectionsKt___CollectionsKt.intersect(arrayList, CollectionsKt___CollectionsKt.toSet(list)).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
    @Override // X.InterfaceC972370bIm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJJJZI(X.C973590bKk<X.C979900bUv> r29, kotlin.coroutines.CoroutineContext r30, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonResourceDataStruct> r31) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2ResourceComponent.LJJJJZI(X.0bKk, kotlin.coroutines.CoroutineContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJIJ(RefreshType refreshType, String str, C973600bKl c973600bKl, long j) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("资源接口请求失败，原因:");
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        sb.append(str2);
        Logger.d("UserGrowthDevelopUtils", StringBuilderCache.release(sb));
        List<InterfaceC979920bUx> listLJIIZILJ = LJIIZILJ();
        if (listLJIIZILJ != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIIZILJ) {
                if (LJJ(refreshType, (InterfaceC979920bUx) obj, c973600bKl)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC979920bUx) it.next()).onRequestFail();
            }
        }
        HashMap map = new HashMap();
        map.put("request_duration", Long.valueOf(System.currentTimeMillis() - j));
        C5660022l.LIZ(str, map, false, "mall/resource");
    }

    public final void LJIJJLI(RefreshType refreshType, CommonResourceDataStruct commonResourceDataStruct, C973600bKl c973600bKl, long j) {
        String scene;
        CommonDataStruct commonData;
        String scene2;
        String scene3;
        String scene4;
        List<InterfaceC979920bUx> listLJIIZILJ = LJIIZILJ();
        if (listLJIIZILJ != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIIZILJ) {
                if (LJJ(refreshType, (InterfaceC979920bUx) obj, c973600bKl)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC979920bUx) it.next()).LIZ();
            }
        }
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        List<PopupDataStruct> popupList = commonResourceDataStruct.getPopupList();
        if (popupList != null) {
            if (!popupList.isEmpty()) {
                arrayList2.add("dialog");
            }
            Iterator<T> it2 = popupList.iterator();
            while (it2.hasNext()) {
                CommonDataStruct commonData2 = ((PopupDataStruct) it2.next()).getCommonData();
                if (commonData2 != null && (scene4 = commonData2.getScene()) != null) {
                    arrayList3.add(scene4);
                }
            }
        }
        List<PopupDataStruct> bannerList = commonResourceDataStruct.getBannerList();
        if (bannerList != null) {
            if (!bannerList.isEmpty()) {
                arrayList2.add("banner");
            }
            Iterator<T> it3 = bannerList.iterator();
            while (it3.hasNext()) {
                CommonDataStruct commonData3 = ((PopupDataStruct) it3.next()).getCommonData();
                if (commonData3 != null && (scene3 = commonData3.getScene()) != null) {
                    arrayList3.add(scene3);
                }
            }
        }
        List<ClickThroughDialogDataStruct> throughPopUpListData = commonResourceDataStruct.getThroughPopUpListData();
        if (throughPopUpListData != null) {
            if (!throughPopUpListData.isEmpty()) {
                arrayList2.add("pendant");
            }
            for (ClickThroughDialogDataStruct clickThroughDialogDataStruct : throughPopUpListData) {
                if (clickThroughDialogDataStruct != null && (commonData = clickThroughDialogDataStruct.getCommonData()) != null && (scene2 = commonData.getScene()) != null) {
                    arrayList3.add(scene2);
                }
            }
        }
        List<C2ActivityEntranceData> activityEntranceData = commonResourceDataStruct.getActivityEntranceData();
        if (activityEntranceData != null) {
            if (!activityEntranceData.isEmpty()) {
                arrayList2.add("activity_entrance");
            }
            Iterator<T> it4 = activityEntranceData.iterator();
            while (it4.hasNext()) {
                CommonDataStruct commonData4 = ((C2ActivityEntranceData) it4.next()).getCommonData();
                if (commonData4 != null && (scene = commonData4.getScene()) != null) {
                    arrayList3.add(scene);
                }
            }
        }
        C980970bWe topGuideData = commonResourceDataStruct.getTopGuideData();
        if (topGuideData != null) {
            arrayList2.add("top_guide");
            map.put("top_guide_type", Integer.valueOf(topGuideData.LIZLLL()));
        }
        if (!arrayList2.isEmpty()) {
            map.put("style", arrayList2.toString());
        }
        if (!arrayList3.isEmpty()) {
            map.put(Scene.SCENE_SERVICE, arrayList3.toString());
        }
        map.put("request_duration", Long.valueOf(System.currentTimeMillis() - j));
        C5660022l.LIZ(null, map, true, "mall/resource");
    }
}
