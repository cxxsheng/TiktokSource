package com.bytedance.android.shopping.anchorv4.bottom;

import X.C326810Ckm;
import X.C332260CtZ;
import X.C335100Cy9;
import Y.AConsumerS95S0100000_7;
import android.os.SystemClock;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3Api;
import com.bytedance.android.shopping.anchorv3.repository.dto.PreviewLikeListResponse;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.TagsScrollBoxComponentView;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LikeComponent {
    public final AnchorV4VM LIZ;
    public final TagsScrollBoxComponentView LIZIZ;
    public final LikeMeta LIZJ;
    public final C332260CtZ LIZLLL;

    public final void LIZ() {
        int i;
        Observable<PreviewLikeListResponse> observableError;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c25937.d72922", Boolean.FALSE);
        btmItemBuilder.withView(this.LIZIZ);
        String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.LIZ;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("btm_id", strCreateBtmId), TuplesKt.to("button_location", this.LIZLLL.LIZJ), TuplesKt.to("is_click", Integer.valueOf(!this.LIZJ.isLike() ? 1 : 0)), TuplesKt.to("stay_duration", Long.valueOf((SystemClock.uptimeMillis() - this.LIZLLL.LIZ) / 1000)), TuplesKt.to("cost_price", Long.valueOf(this.LIZJ.getCostPrice())), TuplesKt.to("real_price", Long.valueOf(this.LIZJ.getRealPrice())));
            anchorV4TrackerImplLIZIZ.LIZ("click_like_button", true, "", false, null);
        }
        CompositeDisposable compositeDisposable = this.LIZLLL.LIZLLL;
        C335100Cy9 c335100Cy9 = AnchorV3Api.LIZ;
        String productId = this.LIZJ.getProductId();
        if (productId == null) {
            productId = "";
        }
        if (this.LIZJ.isLike()) {
            i = 2;
        } else {
            i = 1;
        }
        String commissionInfo = this.LIZJ.getCommissionInfo();
        c335100Cy9.getClass();
        AnchorV3Api anchorV3Api = C335100Cy9.LIZIZ;
        if (anchorV3Api == null || (observableError = anchorV3Api.shopLikeList(productId, 1, i, 1, commissionInfo)) == null) {
            observableError = Observable.error(new Throwable());
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        compositeDisposable.add(observableError.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 103), 20), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 104), 20)));
    }

    public LikeComponent(AnchorV4VM anchorV4VM, TagsScrollBoxComponentView tagsScrollBoxComponentView, LikeMeta likeMeta, C332260CtZ nativeParam) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(likeMeta, "likeMeta");
        Intrinsics.checkNotNullParameter(nativeParam, "nativeParam");
        this.LIZ = anchorV4VM;
        this.LIZIZ = tagsScrollBoxComponentView;
        this.LIZJ = likeMeta;
        this.LIZLLL = nativeParam;
    }
}
