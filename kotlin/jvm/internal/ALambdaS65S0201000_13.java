package kotlin.jvm.internal;

import X.C0IFC;
import X.C0LXN;
import X.C0LXO;
import X.C0LXR;
import X.C0MXW;
import X.C554330Lhs;
import X.C554370Lhw;
import X.C563140Lw5;
import X.InterfaceC551120Lch;
import X.InterfaceC568000M9j;
import com.bytedance.android.accessibilityLib_Core.config.base.AbstractBaseConfig;
import com.bytedance.android.accessibilityLib_Core.config.bean.ViewVirtualNode;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultMaterialItemCombinedIterator;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sayhello.SayHelloCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sayhello.SayHelloState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleItemBean;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleModel;
import com.ss.android.ugc.aweme.watchlater.fragment.BaseListFragment;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public class ALambdaS65S0201000_13 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS65S0201000_13 aLambdaS65S0201000_13, Object obj) {
        ViewVirtualNode createNode = (ViewVirtualNode) obj;
        Intrinsics.checkNotNullParameter(createNode, "$this$createNode");
        AccessibilityCommonToolExtKt.LJ("config for screeen read begin");
        createNode.LIZIZ = Integer.valueOf(aLambdaS65S0201000_13.i2);
        boolean z = true;
        createNode.LJIIJJI = true;
        C563140Lw5[] c563140Lw5Arr = (C563140Lw5[]) aLambdaS65S0201000_13.l0;
        createNode.LJI = c563140Lw5Arr;
        if (c563140Lw5Arr == null) {
            z = false;
        }
        createNode.LJIIJJI = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config for screen read end，now the virtualNodeInfo = ");
        sb.append(((AbstractBaseConfig) aLambdaS65S0201000_13.l1).LIZIZ());
        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS65S0201000_13 aLambdaS65S0201000_13, Object obj) {
        if (aLambdaS65S0201000_13.i2 >= 0) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) aLambdaS65S0201000_13.l0);
            QRStyleItemBean qRStyleItemBean = (QRStyleItemBean) mutableList.remove(aLambdaS65S0201000_13.i2);
            ((ChangeQRStyleFragmentVM) aLambdaS65S0201000_13.l1).dl1(new C0LXN(mutableList));
            PublishSubject<C0LXR> publishSubject = C0LXO.LIZ;
            QRStyleModel event = qRStyleItemBean.getStyleModel();
            Intrinsics.checkNotNullParameter(event, "event");
            C0LXO.LIZIZ.onNext(event);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS65S0201000_13 aLambdaS65S0201000_13, Object obj) {
        List list = CollectionsKt___CollectionsKt.toList(((BaseListFragment) aLambdaS65S0201000_13.l1).u);
        if (!list.isEmpty()) {
            BaseListFragment.SV((BaseListFragment) aLambdaS65S0201000_13.l1, aLambdaS65S0201000_13.i2, list, null, (Function1) aLambdaS65S0201000_13.l0, 4);
        }
        ((BaseListFragment) aLambdaS65S0201000_13.l1).u.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS65S0201000_13 aLambdaS65S0201000_13, Object obj) {
        Triple triple = (Triple) obj;
        Intrinsics.checkNotNullParameter(triple, "<destruct>");
        C0IFC c0ifc = (C0IFC) triple.getFirst();
        ArrayList arrayList = (ArrayList) triple.getSecond();
        ArrayList arrayList2 = (ArrayList) triple.getThird();
        int size = aLambdaS65S0201000_13.i2 - (arrayList.size() - ((List) aLambdaS65S0201000_13.l0).size());
        if (!arrayList2.isEmpty() && size > 0 && c0ifc.LIZIZ) {
            return ((DefaultMaterialItemCombinedIterator) aLambdaS65S0201000_13.l1).LJFF(size, c0ifc, arrayList, arrayList2);
        }
        Observable observableJust = Observable.just(TuplesKt.to(c0ifc, TuplesKt.to(arrayList, Unit.INSTANCE)));
        Intrinsics.checkNotNull(observableJust);
        return observableJust;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS65S0201000_13 aLambdaS65S0201000_13, Object obj) {
        C554370Lhw c554370Lhw;
        List list;
        List list2 = (List) obj;
        if (((Ref.BooleanRef) aLambdaS65S0201000_13.l1).element && list2 != null && !list2.isEmpty() && (c554370Lhw = (C554370Lhw) ((C2FeedAbsFlow) aLambdaS65S0201000_13.l0).ol1().getValue()) != null) {
            int i = aLambdaS65S0201000_13.i2;
            ArrayList arrayList = (ArrayList) c554370Lhw.LIZIZ;
            if (arrayList.size() > i && 1 != 0 && (list = CollectionsKt___CollectionsKt.toList(arrayList.subList(i, arrayList.size()))) != null && (true ^ list.isEmpty())) {
                c554370Lhw.LIZIZ(new C554330Lhs(list), "enter_load_more");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS65S0201000_13 aLambdaS65S0201000_13, Object obj) {
        Message messageLJJIL;
        SayHelloState setState = (SayHelloState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Message currentMessage = ((SayHelloCellLogic) aLambdaS65S0201000_13.l1).getCurrentMessage();
        CellInteract cellInteractVisit = ((C0MXW) aLambdaS65S0201000_13.l0).visit(aLambdaS65S0201000_13.i2 - 1);
        SayHelloContent sayHelloContent = null;
        if (cellInteractVisit != null) {
            messageLJJIL = cellInteractVisit.LJJIL();
        } else {
            messageLJJIL = null;
        }
        SessionInfo sessionInfo = ((SayHelloCellLogic) aLambdaS65S0201000_13.l1).getSessionInfo();
        T t2 = ((SayHelloCellLogic) aLambdaS65S0201000_13.l1).getSplitData().LIZIZ;
        if (t2 instanceof SayHelloContent) {
            sayHelloContent = (SayHelloContent) t2;
        }
        return setState.copy(currentMessage, messageLJJIL, sessionInfo, sayHelloContent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS65S0201000_13(int i, int i2, List<? extends InterfaceC568000M9j> list, DefaultMaterialItemCombinedIterator defaultMaterialItemCombinedIterator) {
        super(1);
        this.$t = defaultMaterialItemCombinedIterator;
        this.i2 = i;
        this.l0 = i2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0201000_13(int i, C563140Lw5[] c563140Lw5Arr, AbstractBaseConfig abstractBaseConfig, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = c563140Lw5Arr;
        this.l1 = abstractBaseConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS65S0201000_13(int i, int i2, List<QRStyleItemBean> list, ChangeQRStyleFragmentVM changeQRStyleFragmentVM) {
        super(1);
        this.$t = changeQRStyleFragmentVM;
        this.i2 = i;
        this.l0 = i2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0201000_13(SayHelloCellLogic sayHelloCellLogic, C0MXW c0mxw, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = sayHelloCellLogic;
        this.l0 = c0mxw;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS65S0201000_13(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlow, int i) {
        super(1);
        this.$t = i;
        this.l1 = booleanRef;
        this.l0 = booleanRef2;
        this.i2 = c2FeedAbsFlow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS65S0201000_13(BaseListFragment baseListFragment, BaseListFragment baseListFragment2, int i, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = baseListFragment;
        this.i2 = baseListFragment2;
        this.l0 = i;
    }
}
