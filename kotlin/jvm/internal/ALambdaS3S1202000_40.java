package kotlin.jvm.internal;

import X.C20101313eC;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.data.FeedDataOperation;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.FeedDataContextMonitor;
import com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes36.dex */
public class ALambdaS3S1202000_40 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public int i4;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1202000_40 aLambdaS3S1202000_40) {
        final FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate = (FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS3S1202000_40.l2;
        final String str = aLambdaS3S1202000_40.s0;
        final List list = (List) aLambdaS3S1202000_40.l1;
        final int i = aLambdaS3S1202000_40.i3;
        final int i2 = aLambdaS3S1202000_40.i4;
        return (ReplaceResult) iFeedDataContextDelegate.LJIIZILJ(str, "replaceItems", new Function1<FeedDataOperation, ReplaceResult>() { // from class: com.ss.android.ugc.aweme.feed.plato.core.FeedDataContextMonitor$IFeedDataContextDelegate$replaceItems$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ReplaceResult invoke(FeedDataOperation feedDataOperation) {
                String string;
                FeedDataOperation feedDataOperation2 = feedDataOperation;
                ReplaceResult replaceResultLJIIIZ = iFeedDataContextDelegate.LIZIZ.LJIIIZ(i, i2, str, list);
                int i3 = i;
                List<Aweme> list2 = list;
                if (feedDataOperation2 != null) {
                    if (replaceResultLJIIIZ == null || (string = Integer.valueOf(replaceResultLJIIIZ.LIZ).toString()) == null) {
                        string = "-999";
                    }
                    feedDataOperation2.appendParam("status_code", string);
                    feedDataOperation2.appendParam("position", String.valueOf(i3));
                    ArrayList arrayList = new ArrayList(list2);
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((Aweme) it.next()).getAid());
                    }
                    feedDataOperation2.appendParam("aid", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    feedDataOperation2.appendParam("size", String.valueOf(list2.size()));
                }
                return replaceResultLJIIIZ;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1202000_40 aLambdaS3S1202000_40) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insert media to SC ,sceneId = ");
        sb.append(aLambdaS3S1202000_40.s0);
        sb.append(",mediaList = ");
        List list = (List) aLambdaS3S1202000_40.l1;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" , startPotion = ");
        sb.append(aLambdaS3S1202000_40.i4);
        sb.append(", count = ");
        sb.append(aLambdaS3S1202000_40.i3);
        C20101313eC.LIZ("PMOperate_DVManager", StringBuilderCache.release(sb));
        ((DVideoPreloadManager) aLambdaS3S1202000_40.l2).LIZLLL.LJJJ(aLambdaS3S1202000_40.i4, aLambdaS3S1202000_40.i3, aLambdaS3S1202000_40.s0, (List) aLambdaS3S1202000_40.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S1202000_40(String str, String str2, List<? extends SimVideoUrlModel> list, int i, int i2, DVideoPreloadManager dVideoPreloadManager) {
        super(0);
        this.$t = dVideoPreloadManager;
        this.s0 = str;
        this.l1 = str2;
        this.i4 = list;
        this.i3 = i;
        this.l2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S1202000_40(FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate, FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate2, String str, List<Aweme> list, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = iFeedDataContextDelegate;
        this.s0 = iFeedDataContextDelegate2;
        this.l1 = str;
        this.i3 = list;
        this.i4 = i;
    }
}
