package com.ss.android.ugc.aweme.enterprise.messagecard.view.product.vm;

import X.AbstractC1881090ywS;
import X.C1704970uMO;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.product.ProductContent;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes32.dex */
public final class EnterpriseProductListRepository {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(258));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(452));
    public final MutableLiveData<AbstractC1881090ywS<List<ProductContent>, List<ProductContent>>> LIZJ = new MutableLiveData<>();

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Message message, C1704970uMO c1704970uMO) {
        T mutableList;
        List<ProductContent> list;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (c1704970uMO != null && (list = c1704970uMO.LIZ) != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = 0;
        }
        objectRef2.element = mutableList;
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.LIZ.getValue(), null, null, new EnterpriseProductListRepository$getProductList$1(objectRef, this, c1704970uMO, objectRef2, message, null), 3, null);
    }
}
