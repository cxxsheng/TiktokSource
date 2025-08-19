package kotlin.jvm.internal;

import X.C20846216b3;
import X.C20846716b8;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListManagerV2Impl;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListTip;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.BaseAnchorListManager;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes38.dex */
public class ALambdaS646S0200000_42 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS646S0200000_42(Function1 function1, Function1<? super K, Boolean> function12, Function1<? super List<? extends V>, ? extends List<? extends V1>> function13) {
        super(3);
        this.$t = function13;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS646S0200000_42(Function2 function2, Function2<? super V1, ? super V, Boolean> function22, Function2<? super V1, ? super V, ? extends V1> function23) {
        super(3);
        this.$t = function23;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS646S0200000_42(AnchorListManagerV2Impl anchorListManagerV2Impl, ICommonFeedService.ItemSignature itemSignature, int i) {
        super(3);
        this.$t = i;
        this.l1 = anchorListManagerV2Impl;
        this.l0 = itemSignature;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS646S0200000_42 aLambdaS646S0200000_42, Object obj, Object obj2, Object obj3) {
        List listEmptyList = (List) obj2;
        List listEmptyList2 = (List) obj3;
        if (((Boolean) ((Function1) aLambdaS646S0200000_42.l1).invoke(obj)).booleanValue()) {
            if (listEmptyList != null) {
                return (List) ((Function1) aLambdaS646S0200000_42.l0).invoke(listEmptyList);
            }
            return null;
        }
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt___CollectionsKt.plus((Collection) listEmptyList2, (Iterable) ((Function1) aLambdaS646S0200000_42.l0).invoke(listEmptyList));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS646S0200000_42 aLambdaS646S0200000_42, Object obj, Object obj2, Object obj3) {
        List list = (List) obj3;
        if (list != null) {
            Function2 function2 = (Function2) aLambdaS646S0200000_42.l0;
            Function2 function22 = (Function2) aLambdaS646S0200000_42.l1;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Object objInvoke : list) {
                if (obj2 != null && ((Boolean) function2.invoke(objInvoke, obj2)).booleanValue()) {
                    objInvoke = function22.invoke(objInvoke, obj2);
                }
                arrayList.add(objInvoke);
            }
            return arrayList;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS646S0200000_42 aLambdaS646S0200000_42, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        List<AnchorPublishStruct> anchors = (List) obj2;
        AnchorListTip anchorListTip = (AnchorListTip) obj3;
        Intrinsics.checkNotNullParameter(anchors, "anchors");
        ((AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1).LJFF.set(false);
        if (zBooleanValue) {
            AnchorListManagerV2Impl anchorListManagerV2Impl = (AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("real time anchors fetch success");
            sb.append(anchors.size());
            String strRelease = StringBuilderCache.release(sb);
            anchorListManagerV2Impl.getClass();
            AnchorListManagerV2Impl.LJIILLIIL(strRelease);
            ((AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1).LJIILL(anchors);
            AnchorListManagerV2Impl anchorListManagerV2Impl2 = (AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1;
            ICommonFeedService.ItemSignature itemSignature = (ICommonFeedService.ItemSignature) aLambdaS646S0200000_42.l0;
            anchorListManagerV2Impl2.getClass();
            AnchorListManagerV2Impl.LJIJ(anchors, itemSignature);
            ((AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1).LJII.put(((ICommonFeedService.ItemSignature) aLambdaS646S0200000_42.l0).LIZIZ, anchors);
            ((AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1).LJI.LJI(BaseAnchorListManager.LJIIJJI(), (ICommonFeedService.ItemSignature) aLambdaS646S0200000_42.l0, anchors);
            ((AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1).LJI.LJII(anchorListTip);
            ((AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1).getClass();
            EventBusWrapper.post(new C20846716b8());
        } else {
            ((AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1).getClass();
            AnchorListManagerV2Impl.LJIILLIIL("real time anchors fetch failed");
            ((AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1).LJII.remove(((ICommonFeedService.ItemSignature) aLambdaS646S0200000_42.l0).LIZIZ);
            C20846216b3 c20846216b3 = ((AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1).LJI;
            synchronized (c20846216b3) {
                c20846216b3.LJFF();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS646S0200000_42 aLambdaS646S0200000_42, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        List<AnchorPublishStruct> anchors = (List) obj2;
        AnchorListTip anchorListTip = (AnchorListTip) obj3;
        Intrinsics.checkNotNullParameter(anchors, "anchors");
        ((AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1).LJIIIIZZ.set(false);
        if (zBooleanValue) {
            AnchorListManagerV2Impl anchorListManagerV2Impl = (AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recommend anchors fetch success");
            sb.append(anchors.size());
            String strRelease = StringBuilderCache.release(sb);
            anchorListManagerV2Impl.getClass();
            AnchorListManagerV2Impl.LJIILLIIL(strRelease);
            AnchorListManagerV2Impl anchorListManagerV2Impl2 = (AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1;
            ICommonFeedService.ItemSignature itemSignature = (ICommonFeedService.ItemSignature) aLambdaS646S0200000_42.l0;
            anchorListManagerV2Impl2.getClass();
            AnchorListManagerV2Impl.LJIJ(anchors, itemSignature);
            ((AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1).LJIIIZ.LJI(BaseAnchorListManager.LJIIJJI(), (ICommonFeedService.ItemSignature) aLambdaS646S0200000_42.l0, anchors);
            ((AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1).LJIIIZ.LJII(anchorListTip);
            ((AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1).getClass();
            EventBusWrapper.post(new C20846716b8());
        } else {
            ((AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1).getClass();
            AnchorListManagerV2Impl.LJIILLIIL("recommend anchors fetch failed");
            C20846216b3 c20846216b3 = ((AnchorListManagerV2Impl) aLambdaS646S0200000_42.l1).LJIIIZ;
            synchronized (c20846216b3) {
                c20846216b3.LJFF();
            }
        }
        return Unit.INSTANCE;
    }
}
