package kotlin.jvm.internal;

import X.C1361910lR4;
import X.C1386760m59;
import android.content.Context;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.search.back.SearchBackServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.MemoryType;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public class ALambdaS118S1300000_29 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS118S1300000_29 aLambdaS118S1300000_29, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        String str = aLambdaS118S1300000_29.s0;
        if (str != null && str.length() != 0) {
            ((SearchBackServiceImpl) aLambdaS118S1300000_29.l3).LIZIZ((Context) aLambdaS118S1300000_29.l1, aLambdaS118S1300000_29.s0);
        }
        ((Ref.ObjectRef) aLambdaS118S1300000_29.l2).element = "back";
        C1361910lR4.LIZ("search_return_window", "click_return", ((SearchBackServiceImpl) aLambdaS118S1300000_29.l3).LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS118S1300000_29 aLambdaS118S1300000_29, Object obj, Object obj2) {
        FeedItemFragmentVM feedVM;
        QLiveData<Unit> qLiveData;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        ((Function1) aLambdaS118S1300000_29.l1).invoke(Boolean.valueOf(zBooleanValue));
        if (zBooleanValue) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService().addMemoryTypes(CollectionsKt__CollectionsJVMKt.listOf(MemoryType.LOCAL));
            IFeedViewHolder iFeedViewHolder = (IFeedViewHolder) aLambdaS118S1300000_29.l2;
            if (iFeedViewHolder != null && (feedVM = iFeedViewHolder.getFeedVM()) != null && (qLiveData = feedVM.h6) != null) {
                qLiveData.setValue(Unit.INSTANCE);
            }
        }
        if (zBooleanValue2) {
            LaunchConfig launchConfig = ((C1386760m59) aLambdaS118S1300000_29.l3).LIZ.getLaunchConfig();
            String str = aLambdaS118S1300000_29.s0;
            LaunchConfig launchConfig2 = ((C1386760m59) aLambdaS118S1300000_29.l3).LIZ.getLaunchConfig();
            if (launchConfig2 != null) {
                MemoriesPlayerMob.LJJIIZI(launchConfig2);
            }
            MemoriesPlayerMob.LJI(zBooleanValue, str, launchConfig);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS118S1300000_29(String str, String str2, SearchBackServiceImpl searchBackServiceImpl, Context context, Ref.ObjectRef<String> objectRef) {
        super(2);
        this.$t = objectRef;
        this.s0 = str;
        this.l3 = str2;
        this.l1 = searchBackServiceImpl;
        this.l2 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS118S1300000_29(Function1 function1, Function1<? super Boolean, Unit> function12, IFeedViewHolder iFeedViewHolder, C1386760m59 c1386760m59, String str) {
        super(2);
        this.$t = str;
        this.l1 = function1;
        this.l2 = function12;
        this.l3 = iFeedViewHolder;
        this.s0 = c1386760m59;
    }
}
