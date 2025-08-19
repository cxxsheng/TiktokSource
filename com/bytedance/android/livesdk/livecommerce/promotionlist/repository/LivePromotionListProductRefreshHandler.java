package com.bytedance.android.livesdk.livecommerce.promotionlist.repository;

import X.C0OP6;
import X.C0OQ3;
import X.C0OV6;
import X.C1490130ols;
import X.C2344691GjY;
import X.C2345431Gkk;
import X.C622230OLy;
import X.InterfaceC2345481Gkp;
import X.InterfaceC2345491Gkq;
import X.InterfaceC2346081Gln;
import X.InterfaceC623250OPw;
import Y.AConsumerS101S0100000_14;
import com.bytedance.android.ec.common.api.UpdateLocalViewType;
import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LivePromotionListProductRefreshHandler extends ProductRefreshMessageHandler {
    public final C2345431Gkk LIZJ;
    public final InterfaceC2345491Gkq LIZLLL;
    public final InterfaceC2345481Gkp LJ;
    public final Function0<List<C2344691GjY>> LJFF;
    public final Function0<List<C0OQ3>> LJI;
    public final Function3<List<String>, Boolean, UpdateLocalViewType, Unit> LJII;
    public final IDisposableScope LJIIIIZZ;
    public final List<InterfaceC2346081Gln> LJIIIZ;
    public final InterfaceC623250OPw LJIIJ;

    @Override // com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler
    public final int LIZ() {
        return 1;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler
    public final int LIZIZ() {
        return 1;
    }

    public final void LJI(C0OP6 c0op6, C0OP6 c0op62) {
        this.LIZLLL.LJI(CollectionsKt__CollectionsJVMKt.listOf(c0op62));
        c0op62.getClientData().LIZIZ = c0op6.getClientData().LIZIZ;
        c0op62.setLocalNum(c0op6.getLocalNum());
    }

    @Override // com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler
    public final void LIZLLL(int i, String promotionId) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        if (i == 3) {
            C622230OLy c622230OLy = new C622230OLy("livesdk_hot_atmosphere_message_received", BaseParams.INSTANCE);
            c622230OLy.LIZJ("promotion_id", promotionId);
            c622230OLy.LIZJ("use_new_message", ProfileManager.VERSION);
            c622230OLy.LIZJ(Scene.SCENE_SERVICE, "promotion_list");
            c622230OLy.LIZJ("handled", ProfileManager.VERSION);
            c622230OLy.LJII(null);
            this.LJII.invoke(CollectionsKt__CollectionsJVMKt.listOf(promotionId), Boolean.FALSE, UpdateLocalViewType.HOT_ATMOSPHERE);
            return;
        }
        this.LJII.invoke(CollectionsKt__CollectionsJVMKt.listOf(promotionId), Boolean.FALSE, UpdateLocalViewType.UPDATE_ALL);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler
    public final void LJFF(String path, Map<String, String> extraParams, List<String> promotionIds, Function1<? super C0OP6, Unit> function1, C0OV6 c0ov6) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(promotionIds, "promotionIds");
        if (this.LIZJ == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = promotionIds.iterator();
        while (it.hasNext()) {
            arrayList.add(new C1490130ols(null, (String) it.next(), null, 5));
        }
        Disposable disposableSubscribe = this.LJ.LIZJ(path, this.LIZJ, arrayList, extraParams).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14(this, (LivePromotionListProductRefreshHandler) promotionIds, (List<String>) 38), 23), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(70), 23));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this.LJIIIIZZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LivePromotionListProductRefreshHandler(C2345431Gkk c2345431Gkk, InterfaceC2345491Gkq localDataSource, InterfaceC2345481Gkp remoteDataSource, Function0<? extends List<C2344691GjY>> getCurrentTabData, Function0<? extends List<C0OQ3>> getCurrentRemovedTabData, Function3<? super List<String>, ? super Boolean, ? super UpdateLocalViewType, Unit> notifyDataChangedCallback, IDisposableScope disposableScope, List<? extends InterfaceC2346081Gln> refreshDataHandler) {
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(getCurrentTabData, "getCurrentTabData");
        Intrinsics.checkNotNullParameter(getCurrentRemovedTabData, "getCurrentRemovedTabData");
        Intrinsics.checkNotNullParameter(notifyDataChangedCallback, "notifyDataChangedCallback");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(refreshDataHandler, "refreshDataHandler");
        this.LIZJ = c2345431Gkk;
        this.LIZLLL = localDataSource;
        this.LJ = remoteDataSource;
        this.LJFF = getCurrentTabData;
        this.LJI = getCurrentRemovedTabData;
        this.LJII = notifyDataChangedCallback;
        this.LJIIIIZZ = disposableScope;
        this.LJIIIZ = refreshDataHandler;
        this.LJIIJ = localDataSource.LIZ();
    }
}
