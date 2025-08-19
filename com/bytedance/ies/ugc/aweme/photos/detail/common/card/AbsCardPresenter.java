package com.bytedance.ies.ugc.aweme.photos.detail.common.card;

import X.C1071580dsn;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.common.AbsBasePresenter;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS855S0100000_24;

/* loaded from: classes18.dex */
public abstract class AbsCardPresenter<CardData, Model extends C1071580dsn<CardData>> extends AbsBasePresenter<Model> {
    public final Lazy h = CommonUtilsKt.LJJIIZ(new ALambdaS855S0100000_24((AbsCardPresenter) this, 23));

    public final CardData LJJIZ() {
        return LJJI().d;
    }

    public final ChainLifecycleOwner LJJJ() {
        return (ChainLifecycleOwner) this.h.getValue();
    }
}
