package kotlin.jvm.internal;

import X.C15F6;
import X.C20529815Ev;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.story.api.model.UserStory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes12.dex */
public class ALambdaS352S0000000_1 extends Lambda implements Function1 {
    public final int $t;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS352S0000000_1(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS352S0000000_1 aLambdaS352S0000000_1, Object obj) {
        C15F6 keySyncTo = (C15F6) obj;
        Intrinsics.checkNotNullParameter(keySyncTo, "$this$keySyncTo");
        Function2<Long, List<? extends UserStory>, Unit> function2 = new Function2<Long, List<? extends UserStory>, Unit>() { // from class: com.ss.android.ugc.aweme.story.repo.lifefeed.LifeFeedRepository$special$$inlined$syncAppendedListTo$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Long l, List<? extends UserStory> list) {
                l.longValue();
                return Unit.INSTANCE;
            }
        };
        keySyncTo.getClass();
        keySyncTo.LIZIZ = function2;
        keySyncTo.LIZJ = new Function3<Long, List<? extends UserStory>, List<? extends UserStory>, List<? extends UserStory>>() { // from class: com.ss.android.ugc.aweme.story.repo.lifefeed.LifeFeedRepository$special$$inlined$syncAppendedListTo$1$2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ List<? extends UserStory> invoke(Long l, List<? extends UserStory> list, List<? extends UserStory> list2) {
                boolean z;
                List<? extends UserStory> listEmptyList = list;
                List<? extends UserStory> listEmptyList2 = list2;
                if (l.longValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (listEmptyList != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
                        for (UserStory userStory : listEmptyList) {
                            C20529815Ev.LIZ(userStory);
                            arrayList.add(userStory);
                        }
                        return arrayList;
                    }
                    return null;
                }
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
                for (UserStory userStory2 : listEmptyList) {
                    C20529815Ev.LIZ(userStory2);
                    arrayList2.add(userStory2);
                }
                return CollectionsKt___CollectionsKt.plus((Collection) listEmptyList2, (Iterable) arrayList2);
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS352S0000000_1 aLambdaS352S0000000_1, Object obj) {
        String uid;
        List<UserStory> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(it, 10));
        for (UserStory userStory : it) {
            User user = userStory.getUser();
            if (user == null || (uid = user.getUid()) == null) {
                uid = "";
            }
            arrayList.add(TuplesKt.to(uid, userStory));
        }
        return arrayList;
    }
}
