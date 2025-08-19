package kotlin.jvm.internal;

import X.C1224770hrs;
import X.C1231880i3L;
import com.ss.android.ugc.aweme.c2page.common.flow.RequestType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hubble.feed.model.C2MiddlePageInnerModel;
import com.ss.android.ugc.aweme.hubble.feed.network.PageC2FeedResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes20.dex */
public class ALambdaS3S0210100_26 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0210100_26 aLambdaS3S0210100_26, Object obj) {
        EventBusWrapper.post(new C1224770hrs(aLambdaS3S0210100_26.z2, System.currentTimeMillis() - aLambdaS3S0210100_26.j3, false));
        C2MiddlePageInnerModel c2MiddlePageInnerModel = (C2MiddlePageInnerModel) aLambdaS3S0210100_26.l1;
        RequestType requestType = (RequestType) aLambdaS3S0210100_26.l0;
        c2MiddlePageInnerModel.getClass();
        int i = C2MiddlePageInnerModel.d;
        if (i < 5) {
            C2MiddlePageInnerModel.d = i + 1;
            c2MiddlePageInnerModel.LJIILIIL(requestType);
        }
        C1231880i3L.LIZ("No more data in retryFetchFeedListDataAndLoadFlow", null);
        ((C2MiddlePageInnerModel) aLambdaS3S0210100_26.l1).LJIIZILJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0210100_26 aLambdaS3S0210100_26, Object obj) {
        int iIntValue;
        PageC2FeedResponse pageC2FeedResponse = (PageC2FeedResponse) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS3S0210100_26.j3;
        C2MiddlePageInnerModel c2MiddlePageInnerModel = (C2MiddlePageInnerModel) aLambdaS3S0210100_26.l1;
        Integer offset = pageC2FeedResponse.getOffset();
        if (offset != null) {
            iIntValue = offset.intValue();
        } else {
            iIntValue = 0;
        }
        c2MiddlePageInnerModel.b = iIntValue;
        if (pageC2FeedResponse.getFeedList() == null && pageC2FeedResponse.status_code != 0) {
            C2MiddlePageInnerModel c2MiddlePageInnerModel2 = (C2MiddlePageInnerModel) aLambdaS3S0210100_26.l1;
            RequestType requestType = (RequestType) aLambdaS3S0210100_26.l0;
            c2MiddlePageInnerModel2.getClass();
            int i = C2MiddlePageInnerModel.d;
            if (i < 5) {
                C2MiddlePageInnerModel.d = i + 1;
                c2MiddlePageInnerModel2.LJIILIIL(requestType);
            }
            C1231880i3L.LIZ("No more data in retryFetchFeedListDataAndLoadFlow", null);
            EventBusWrapper.post(new C1224770hrs(aLambdaS3S0210100_26.z2, jCurrentTimeMillis, false));
        } else {
            C2MiddlePageInnerModel c2MiddlePageInnerModel3 = (C2MiddlePageInnerModel) aLambdaS3S0210100_26.l1;
            List<Aweme> feedList = pageC2FeedResponse.getFeedList();
            if (feedList == null) {
                feedList = CollectionsKt__CollectionsKt.emptyList();
            }
            c2MiddlePageInnerModel3.LJIILL(feedList, pageC2FeedResponse.isHasMore());
            C2MiddlePageInnerModel.d = 0;
            EventBusWrapper.post(new C1224770hrs(aLambdaS3S0210100_26.z2, jCurrentTimeMillis, true));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0210100_26(long j, boolean z, C2MiddlePageInnerModel c2MiddlePageInnerModel, RequestType requestType, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.z2 = z;
        this.l1 = c2MiddlePageInnerModel;
        this.l0 = requestType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0210100_26(long j, C2MiddlePageInnerModel c2MiddlePageInnerModel, boolean z, RequestType requestType, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l1 = c2MiddlePageInnerModel;
        this.z2 = z;
        this.l0 = requestType;
    }
}
