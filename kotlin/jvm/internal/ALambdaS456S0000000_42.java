package kotlin.jvm.internal;

import X.C2360981HNl;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.story.api.model.UserStory;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes38.dex */
public class ALambdaS456S0000000_42 extends Lambda implements Function2 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS456S0000000_42(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS456S0000000_42 aLambdaS456S0000000_42, Object obj, Object obj2) {
        if (Intrinsics.areEqual(C2360981HNl.class, String.class)) {
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            return obj;
        }
        if (Intrinsics.areEqual(String.class, Unit.class)) {
            return Unit.INSTANCE;
        }
        throw new RuntimeException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS456S0000000_42 aLambdaS456S0000000_42, Object obj, Object obj2) {
        String uid;
        User user;
        String uid2;
        User user2;
        List curV = (List) obj2;
        Intrinsics.checkNotNullParameter(curV, "curV");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(curV, 10));
        for (Object obj3 : curV) {
            UserStory userStory = (UserStory) obj;
            UserStory userStory2 = (UserStory) obj3;
            String str = "";
            if (userStory2 == null || (user2 = userStory2.getUser()) == null || (uid = user2.getUid()) == null) {
                uid = "";
            }
            if (userStory != null && (user = userStory.getUser()) != null && (uid2 = user.getUid()) != null) {
                str = uid2;
            }
            if (TextUtils.equals(uid, str)) {
                userStory2.setReadFlag(userStory.getReadFlag());
                userStory2.setAwemeList(userStory.getAwemeList());
                userStory2.setTotalCount(userStory.getTotalCount());
                obj3 = userStory2;
            }
            arrayList.add(obj3);
        }
        return arrayList;
    }
}
