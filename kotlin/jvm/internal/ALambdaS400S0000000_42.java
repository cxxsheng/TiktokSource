package kotlin.jvm.internal;

import X.C15F6;
import X.C15F8;
import X.C2360981HNl;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes38.dex */
public class ALambdaS400S0000000_42 extends Lambda implements Function1 {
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
    public ALambdaS400S0000000_42(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS400S0000000_42 aLambdaS400S0000000_42, Object obj) {
        C15F6 keySyncTo = (C15F6) obj;
        Intrinsics.checkNotNullParameter(keySyncTo, "$this$keySyncTo");
        ALambdaS456S0000000_42 aLambdaS456S0000000_42 = new ALambdaS456S0000000_42(0);
        keySyncTo.getClass();
        keySyncTo.LIZIZ = aLambdaS456S0000000_42;
        keySyncTo.LIZJ = new Function3<C2360981HNl, List<? extends GifEmoji>, List<? extends GifEmoji>, List<? extends GifEmoji>>() { // from class: com.ss.android.ugc.aweme.comment.repo.GifEmojiListRepository$special$$inlined$syncAppendedListTo$default$1$2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ List<? extends GifEmoji> invoke(C2360981HNl c2360981HNl, List<? extends GifEmoji> list, List<? extends GifEmoji> list2) {
                List<? extends GifEmoji> listEmptyList = list;
                List<? extends GifEmoji> listEmptyList2 = list2;
                if (c2360981HNl.LIZIZ == 0) {
                    if (listEmptyList == null) {
                        return null;
                    }
                    return listEmptyList;
                }
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (listEmptyList != null) {
                    return CollectionsKt___CollectionsKt.plus((Collection) listEmptyList2, (Iterable) listEmptyList);
                }
                throw new RuntimeException();
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS400S0000000_42 aLambdaS400S0000000_42, Object obj) {
        C15F8 predicatedSyncTo = (C15F8) obj;
        Intrinsics.checkNotNullParameter(predicatedSyncTo, "$this$predicatedSyncTo");
        AFLambdaS457S0000000_42 block = AFLambdaS457S0000000_42.get$arr$(26);
        predicatedSyncTo.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        predicatedSyncTo.LIZIZ = block;
        predicatedSyncTo.LIZJ = new ALambdaS456S0000000_42(1);
        return Unit.INSTANCE;
    }
}
