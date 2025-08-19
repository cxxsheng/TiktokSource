package com.ss.android.ugc.aweme.socialrelation.read.query;

import X.AbstractC381960ErX;
import X.C194804113f;
import X.C379600Enj;
import X.C381700Er7;
import X.C381860ErN;
import X.C382600EsZ;
import X.C382740Esn;
import X.C383100EtN;
import X.C383130EtQ;
import X.C383170EtU;
import X.InterfaceC381970ErY;
import X.InterfaceC383120EtP;
import Y.AConsumerS96S0100000_8;
import Y.AFunctionS442S0100000_8;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import io.reactivex.Observable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public final class LocalizedDataSupportNetworkQueryImpl<P extends AbstractC381960ErX & InterfaceC381970ErY, T> extends C383100EtN<P, T> {
    public final InterfaceC383120EtP<P, T> LJFF;
    public final Lazy LJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizedDataSupportNetworkQueryImpl(InterfaceC383120EtP<P, T> dataProvider) {
        super(dataProvider);
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.LJFF = dataProvider;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 399));
    }

    public final C383130EtQ LJFF(C381860ErN params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List<ApiTable> listLIZ = params.LIZ();
        boolean z = true;
        if (!(!listLIZ.isEmpty()) || ((listLIZ instanceof Collection) && listLIZ.isEmpty())) {
            z = false;
        } else {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                if (!C381700Er7.LIZIZ.LJIIJJI((ApiTable) it.next())) {
                    break;
                }
            }
            z = false;
        }
        String dataTag = this.LJFF.getDataTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getByLocalPreferred start, params:");
        sb.append(params);
        sb.append(", LocalizedData notSync:");
        sb.append(z);
        C382740Esn.LIZIZ(dataTag, StringBuilderCache.release(sb));
        if (!z) {
            Observable<C382600EsZ<T>> observableDoOnNext = ((LocalQueryImpl) this.LJI.getValue()).LIZ(params).doOnNext(new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(objectRef, (Ref.ObjectRef<PointerHoverIconModifierNode>) 372), 33));
            Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
            return C383170EtU.LIZ(observableDoOnNext);
        }
        Observable<R> observableFlatMap = C381700Er7.LIZIZ.LJFF(new C379600Enj(RequestSource.SOCIAL_PLATFORM, listLIZ)).flatMap(new AFunctionS442S0100000_8(new ALambdaS231S0300000_8((LocalizedDataSupportNetworkQueryImpl) this, (LocalizedDataSupportNetworkQueryImpl<AbstractC381960ErX, Object>) params, (AbstractC381960ErX) objectRef, (Ref.ObjectRef<C194804113f>) 37), 10));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return C383170EtU.LIZ(observableFlatMap);
    }
}
