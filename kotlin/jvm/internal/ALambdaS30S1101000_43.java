package kotlin.jvm.internal;

import X.C17IX;
import X.C17JX;
import X.C1920190zxW;
import X.C2572309vq;
import X.C651402Zh;
import X.C941030aUE;
import Y.AComparatorS59S0000000_5;
import com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter;
import com.bytedance.android.live.anchorlink.usercenter.ListUpdateType;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes39.dex */
public class ALambdaS30S1101000_43 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S1101000_43 aLambdaS30S1101000_43, Object obj) {
        ApiException apiException;
        Throwable th = (Throwable) obj;
        if (Intrinsics.areEqual(aLambdaS30S1101000_43.s0, "multi_anchor_link_widget_create") && (!(th instanceof ApiServerException) || (apiException = (ApiException) th) == null || apiException.getErrorCode() != 31001)) {
            ((AnchorLinkUserCenter) aLambdaS30S1101000_43.l1).LIZJ(aLambdaS30S1101000_43.i2, "request_failed_retry");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S1101000_43 aLambdaS30S1101000_43, Object obj) {
        C2572309vq c2572309vq;
        List<AnchorLinkUser> list;
        String idString;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE != null && (c2572309vq = (C2572309vq) c941030aUE.data) != null && (list = c2572309vq.LIZ) != null) {
            AnchorLinkUserCenter anchorLinkUserCenter = (AnchorLinkUserCenter) aLambdaS30S1101000_43.l1;
            String str = aLambdaS30S1101000_43.s0;
            int i = aLambdaS30S1101000_43.i2;
            C17IX c17ix = anchorLinkUserCenter.o;
            String logId = c941030aUE.logId;
            Intrinsics.checkNotNullExpressionValue(logId, "logId");
            c17ix.LJIIZILJ(str, logId, list);
            ListUpdateType listUpdateType = ListUpdateType.LIST_API;
            int i2 = anchorLinkUserCenter.b;
            String str2 = c941030aUE.logId;
            if (str2 == null) {
                str2 = "";
            }
            anchorLinkUserCenter.p = new C1920190zxW(listUpdateType, str, i2, str2, 0L, 48);
            if (i == 1 || i == 4) {
                ((CopyOnWriteArrayList) anchorLinkUserCenter.d).clear();
                List<AnchorLinkUser> list2 = anchorLinkUserCenter.d;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((AnchorLinkUser) obj2).getStatus() == 1) {
                        arrayList.add(obj2);
                    }
                }
                ((CopyOnWriteArrayList) list2).addAll(arrayList);
                Iterator<C17JX> it = anchorLinkUserCenter.k.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C17JX next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    C17JX c17jx = next;
                    if (c17jx != null) {
                        int i3 = anchorLinkUserCenter.b;
                        List<AnchorLinkUser> list3 = anchorLinkUserCenter.d;
                        list.size();
                        c17jx.LIZLLL(i3, list3);
                    }
                }
            }
            if (i == 2 || i == 4) {
                Iterator it2 = ((CopyOnWriteArrayList) anchorLinkUserCenter.c).iterator();
                while (it2.hasNext()) {
                    AnchorLinkUser anchorLinkUser = (AnchorLinkUser) it2.next();
                    C651402Zh<String, AnchorLinkUser> c651402Zh = anchorLinkUserCenter.i;
                    User user = anchorLinkUser.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    c651402Zh.put(idString, anchorLinkUser);
                }
                ((CopyOnWriteArrayList) anchorLinkUserCenter.c).clear();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    if (((AnchorLinkUser) obj3).getStatus() == 2) {
                        arrayList2.add(obj3);
                    }
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                if (mutableList.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(mutableList, new AComparatorS59S0000000_5(1));
                }
                ((CopyOnWriteArrayList) anchorLinkUserCenter.c).addAll(mutableList);
                Iterator<C17JX> it3 = anchorLinkUserCenter.k.iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    C17JX next2 = it3.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    C17JX c17jx2 = next2;
                    if (c17jx2 != null) {
                        c17jx2.LIZJ(anchorLinkUserCenter.b, anchorLinkUserCenter.c);
                    }
                }
            }
            if (i == 4) {
                anchorLinkUserCenter.g.clear();
                ArrayList<AnchorLinkUser> arrayList3 = anchorLinkUserCenter.g;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : list) {
                    AnchorLinkUser anchorLinkUser2 = (AnchorLinkUser) obj4;
                    if (anchorLinkUser2.getStatus() == 2 || anchorLinkUser2.getStatus() == 1) {
                        arrayList4.add(obj4);
                    }
                }
                arrayList3.addAll(CollectionsKt___CollectionsKt.sortedWith(arrayList4, new AComparatorS59S0000000_5(2)));
                Iterator<C17JX> it4 = anchorLinkUserCenter.k.iterator();
                Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                while (it4.hasNext()) {
                    C17JX next3 = it4.next();
                    Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                    C17JX c17jx3 = next3;
                    if (c17jx3 != null) {
                        c17jx3.LJ(anchorLinkUserCenter.b, anchorLinkUserCenter.g);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S1101000_43(AnchorLinkUserCenter anchorLinkUserCenter, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = anchorLinkUserCenter;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S1101000_43(String str, AnchorLinkUserCenter anchorLinkUserCenter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l1 = anchorLinkUserCenter;
        this.i2 = i;
    }
}
