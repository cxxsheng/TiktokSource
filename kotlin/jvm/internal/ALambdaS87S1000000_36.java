package kotlin.jvm.internal;

import X.C0FQE;
import X.C1754050vdY;
import X.C1845650y1I;
import X.C1851590yAs;
import X.C1853560yE3;
import X.C1857200yJv;
import com.bd.im.model.group.join.GetGroupNormalRecommendResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.topwindow.data.GlobalPlaneTopWindowManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS87S1000000_36 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S1000000_36(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS87S1000000_36 aLambdaS87S1000000_36, Object obj) {
        C1853560yE3 setState = (C1853560yE3) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1853560yE3.LIZ(setState, true, aLambdaS87S1000000_36.s0, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS87S1000000_36 aLambdaS87S1000000_36, Object obj) {
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (ABTestSelectPanelUIRefactor.LIZ()) {
            return aLambdaS87S1000000_36.s0;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS87S1000000_36 aLambdaS87S1000000_36, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(((C1857200yJv) obj).LIZIZ(), aLambdaS87S1000000_36.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS87S1000000_36 aLambdaS87S1000000_36, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GlobalPlaneTopWindowManager globalPlaneTopWindowManager = GlobalPlaneTopWindowManager.a;
        GlobalPlaneTopWindowManager.d.postValue(new Pair<>(aLambdaS87S1000000_36.s0, it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS87S1000000_36 aLambdaS87S1000000_36, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GlobalPlaneTopWindowManager globalPlaneTopWindowManager = GlobalPlaneTopWindowManager.a;
        GlobalPlaneTopWindowManager.d.postValue(new Pair<>(aLambdaS87S1000000_36.s0, it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS87S1000000_36 aLambdaS87S1000000_36, Object obj) {
        GetGroupNormalRecommendResponse.RecommendNormalGroupStruct recommend = (GetGroupNormalRecommendResponse.RecommendNormalGroupStruct) obj;
        Intrinsics.checkNotNullParameter(recommend, "recommend");
        IMModuleTag iMModuleTag = IMModuleTag.RECOMMEND_GROUP_CELL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loop recommend with ");
        sb.append(recommend.getUniqueIdentifier());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(recommend.getUniqueIdentifier(), aLambdaS87S1000000_36.s0)) {
            return null;
        }
        return recommend;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS87S1000000_36 aLambdaS87S1000000_36, Object obj) {
        String uid;
        int followStatus;
        IMUser iMUser = (IMUser) obj;
        String str = aLambdaS87S1000000_36.s0;
        str.toString();
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid, C0FQE.LIZ())) {
            followStatus = 0;
        } else if (iMUser != null) {
            followStatus = iMUser.getFollowStatus();
        } else {
            followStatus = -1;
        }
        C1851590yAs.LIZIZ(followStatus, "message_recent_search", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS87S1000000_36 aLambdaS87S1000000_36, Object obj) {
        List<GetGroupNormalRecommendResponse.RecommendNormalGroupStruct> listLJJLIIIJLJLI;
        GetGroupNormalRecommendResponse getGroupNormalRecommendResponse = (GetGroupNormalRecommendResponse) obj;
        if (getGroupNormalRecommendResponse != null && (listLJJLIIIJLJLI = getGroupNormalRecommendResponse.LJJLIIIJLJLI()) != null) {
            String str = aLambdaS87S1000000_36.s0;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLIIIJLJLI, 10));
            for (GetGroupNormalRecommendResponse.RecommendNormalGroupStruct recommendNormalGroupStruct : listLJJLIIIJLJLI) {
                if (Intrinsics.areEqual(recommendNormalGroupStruct.getUniqueIdentifier(), str)) {
                    recommendNormalGroupStruct.setUnReadCount(0);
                }
                arrayList.add(recommendNormalGroupStruct);
            }
            getGroupNormalRecommendResponse.LJJLIIIJLLLLLLLZ(arrayList);
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            Intrinsics.checkNotNullExpressionValue(c1754050vdYLJ, "get(...)");
            C1845650y1I.LJ(getGroupNormalRecommendResponse, c1754050vdYLJ);
        }
        return Unit.INSTANCE;
    }
}
