package com.bytedance.android.shopping.anchorv4.bottom;

import X.C332270Cta;
import X.C335100Cy9;
import X.C336090Czk;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ec.common.api.abilities.CollectCallback;
import com.bytedance.android.ec.common.api.abilities.CollectOptional;
import com.bytedance.android.ec.common.api.abilities.CollectRequired;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3Api;
import com.bytedance.android.shopping.verify.AuthUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS583S0200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public final class CollectComponentAbility {
    public final Context LIZ;
    public final CollectRequired LIZIZ;
    public final CollectOptional LIZJ;
    public final CollectCallback LIZLLL;

    /* JADX WARN: Type inference failed for: r0v1, types: [T, io.reactivex.disposables.Disposable] */
    public final Disposable LIZIZ() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (C336090Czk.LIZ()) {
            AuthUtils authUtils = AuthUtils.LIZ;
            C332270Cta c332270Cta = C332270Cta.LIZ;
            Context context = this.LIZ;
            c332270Cta.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            long promotionSource = this.LIZJ.getPromotionSource();
            ALambdaS583S0200000_7 aLambdaS583S0200000_7 = new ALambdaS583S0200000_7(objectRef, (Ref.ObjectRef<Disposable>) this, (CollectComponentAbility) 8);
            authUtils.getClass();
            AuthUtils.LIZ(activityLIZ, promotionSource, null, aLambdaS583S0200000_7);
        } else {
            objectRef.element = LIZ();
        }
        return (Disposable) objectRef.element;
    }

    public final Disposable LIZ() {
        int i;
        this.LIZLLL.logCallBack();
        C335100Cy9 c335100Cy9 = AnchorV3Api.LIZ;
        String itemId = this.LIZJ.getItemId();
        String promotionId = this.LIZIZ.getPromotionId();
        String authorId = this.LIZJ.getAuthorId();
        if (authorId == null) {
            authorId = "";
        }
        String secAuthorId = this.LIZJ.getSecAuthorId();
        if (secAuthorId == null) {
            secAuthorId = "";
        }
        if (this.LIZIZ.getCollected()) {
            i = 2;
        } else {
            i = 1;
        }
        String metaParam = this.LIZJ.getMetaParam();
        String promotionId2 = this.LIZIZ.getPromotionId();
        String productId = this.LIZIZ.getProductId();
        c335100Cy9.getClass();
        return C335100Cy9.LIZ(itemId, promotionId, 1, authorId, secAuthorId, metaParam, promotionId2, i, null, productId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 101), 19), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 102), 19));
    }

    public CollectComponentAbility(Context context, CollectRequired required, CollectOptional optional, CollectCallback callbacks) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(required, "required");
        Intrinsics.checkNotNullParameter(optional, "optional");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.LIZ = context;
        this.LIZIZ = required;
        this.LIZJ = optional;
        this.LIZLLL = callbacks;
    }
}
