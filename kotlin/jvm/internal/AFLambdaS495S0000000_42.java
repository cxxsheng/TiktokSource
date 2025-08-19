package kotlin.jvm.internal;

import X.C20529715Eu;
import X.C344601Fh;
import X.C344701Fi;
import X.C345501Fq;
import X.C396201Zd;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.story.api.model.AwemeWithComment;
import com.ss.android.ugc.aweme.story.api.model.IdWithScoreStruct;
import com.ss.android.ugc.aweme.story.api.model.UserStory;
import com.ss.android.ugc.aweme.story.feed.model.LifeOneUserModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes38.dex */
public class AFLambdaS495S0000000_42 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(9);
    public final int $t;

    public static AFLambdaS495S0000000_42 get$arr$(int i) {
        AFLambdaS495S0000000_42 aFLambdaS495S0000000_42 = (AFLambdaS495S0000000_42) arr$.get(i);
        if (aFLambdaS495S0000000_42 != null) {
            return aFLambdaS495S0000000_42;
        }
        arr$.compareAndSet(i, null, new AFLambdaS495S0000000_42(i));
        return (AFLambdaS495S0000000_42) arr$.get(i);
    }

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
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS495S0000000_42(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS495S0000000_42 aFLambdaS495S0000000_42, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS495S0000000_42 aFLambdaS495S0000000_42, Object obj, Object obj2, Object obj3) {
        String str = (String) obj3;
        Intrinsics.checkNotNullParameter((String) obj, "<anonymous parameter 0>");
        C396201Zd.LIZ.getClass();
        return C396201Zd.LIZ(str, (String) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS495S0000000_42 aFLambdaS495S0000000_42, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj3, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS495S0000000_42 aFLambdaS495S0000000_42, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj3, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS495S0000000_42 aFLambdaS495S0000000_42, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj3, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS495S0000000_42 aFLambdaS495S0000000_42, Object obj, Object obj2, Object obj3) {
        UserStory userStory;
        LifeOneUserModel lifeOneUserModel = (LifeOneUserModel) obj2;
        Intrinsics.checkNotNullParameter((C344701Fi) obj, "<unused var>");
        if (lifeOneUserModel != null && (userStory = lifeOneUserModel.getUserStory()) != null) {
            return userStory;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS495S0000000_42 aFLambdaS495S0000000_42, Object obj, Object obj2, Object obj3) {
        UserStory userStory;
        LifeOneUserModel lifeOneUserModel = (LifeOneUserModel) obj2;
        Intrinsics.checkNotNullParameter((C344601Fh) obj, "<unused var>");
        if (lifeOneUserModel != null && (userStory = lifeOneUserModel.getUserStory()) != null) {
            return userStory;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS495S0000000_42 aFLambdaS495S0000000_42, Object obj, Object obj2, Object obj3) {
        String storyId;
        C345501Fq newK = (C345501Fq) obj;
        UserStory userStory = (UserStory) obj3;
        Intrinsics.checkNotNullParameter(newK, "newK");
        newK.getClass();
        Intrinsics.checkNotNullParameter(null, "storyId");
        List<AwemeWithComment> awemeList = userStory.getAwemeList();
        if (awemeList != null) {
            Iterator<T> it = awemeList.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int i2 = i + 1;
                AwemeWithComment awemeWithComment = (AwemeWithComment) it.next();
                if (awemeWithComment == null || (storyId = awemeWithComment.getStoryId()) == null) {
                    storyId = "";
                }
                if (TextUtils.equals(storyId, null)) {
                    awemeWithComment.setRead(true);
                    if (i == awemeList.size() - 1) {
                        userStory.setReadFlag(1);
                    }
                } else {
                    awemeWithComment.setRead(true);
                    i = i2;
                }
            }
        }
        return userStory;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS495S0000000_42 aFLambdaS495S0000000_42, Object obj, Object obj2, Object obj3) {
        C20529715Eu newK = (C20529715Eu) obj;
        UserStory userStory = (UserStory) obj3;
        Intrinsics.checkNotNullParameter(newK, "newK");
        if (userStory != null) {
            List<AwemeWithComment> awemeList = userStory.getAwemeList();
            Intrinsics.checkNotNullExpressionValue(awemeList, "getAwemeList(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : awemeList) {
                if (!Intrinsics.areEqual(newK.LIZ, ((AwemeWithComment) obj4).getStoryId())) {
                    arrayList.add(obj4);
                }
            }
            if (arrayList.size() < userStory.getAwemeList().size()) {
                userStory.setTotalCount(userStory.getTotalCount() - 1);
            }
            userStory.setAwemeList(arrayList);
            List<IdWithScoreStruct> allStoryList = userStory.getAllStoryList();
            Intrinsics.checkNotNullExpressionValue(allStoryList, "getAllStoryList(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj5 : allStoryList) {
                if (!Intrinsics.areEqual(newK.LIZ, ((IdWithScoreStruct) obj5).getStroyId())) {
                    arrayList2.add(obj5);
                }
            }
            userStory.setAllStoryList(arrayList2);
            return userStory;
        }
        return null;
    }
}
