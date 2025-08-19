package kotlin.jvm.internal;

import X.C1857800yKt;
import Y.AFunctionS468S0100000_36;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.shareprofiledialog.ProfileSharer$getAwemeList$1;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.FeedItemResponse;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import io.reactivex.ObservableSource;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ALambdaS32S2000000_36 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S2000000_36 aLambdaS32S2000000_36, Object obj) {
        C1857800yKt setState = (C1857800yKt) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1857800yKt.LIZIZ(setState, false, aLambdaS32S2000000_36.s1, aLambdaS32S2000000_36.s0, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS32S2000000_36 aLambdaS32S2000000_36, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            String str = aLambdaS32S2000000_36.s1;
            String str2 = aLambdaS32S2000000_36.s0;
            iMUser.setRemarkName(str);
            IMUserRepository.LJJJJIZL("updateOneIMMemberInfoInMem", str2, null, null, CollectionsKt__CollectionsKt.mutableListOf(iMUser));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S2000000_36 aLambdaS32S2000000_36, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ObservableSource map = CommonNetApiUtil.LIZ.getFeedItemList(3, aLambdaS32S2000000_36.s1, aLambdaS32S2000000_36.s0, 0, 18, 2).map(new AFunctionS468S0100000_36((ProfileSharer$getAwemeList$1) new Function1<FeedItemResponse, List<? extends Aweme>>() { // from class: com.ss.android.ugc.aweme.im.business.shareprofiledialog.ProfileSharer$getAwemeList$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ List<? extends Aweme> invoke(FeedItemResponse feedItemResponse) {
                FeedItemResponse it2 = feedItemResponse;
                Intrinsics.checkNotNullParameter(it2, "it");
                return it2.getItems();
            }
        }, 1));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S2000000_36(String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
    }
}
