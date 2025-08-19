package kotlin.jvm.internal;

import X.C0E5M;
import X.C0OEQ;
import X.C620830OGo;
import X.C620840OGp;
import X.C620920OGx;
import X.InterfaceC338530D8u;
import androidx.paging.PositionalDataSource;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.list.entity.ECExposureDataVO;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.livesdk.livecommerce.livereplay.model.ECScrollProductCardData;
import com.bytedance.android.livesdk.livecommerce.livereplay.model.ECScrollProductCardResponse;
import com.bytedance.android.livesdk.livecommerce.livereplay.repository.ECScrollProductCardDataSource;
import com.bytedance.android.livesdk.livecommerce.livereplay.repository.NetState;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.homepage.chunked.HomepageChunkedCallback;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class ALambdaS35S0301000_14 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS35S0301000_14 aLambdaS35S0301000_14, Object obj) {
        ((ECMallFeed) aLambdaS35S0301000_14.l2).LJJLIIIJILLIZJL.LIZJ(aLambdaS35S0301000_14.i3, (List) aLambdaS35S0301000_14.l0, (Map) aLambdaS35S0301000_14.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S0301000_14 aLambdaS35S0301000_14, Object obj) {
        ECScrollProductCardResponse eCScrollProductCardResponse = (ECScrollProductCardResponse) obj;
        List<ECScrollProductCardData> replayCards = eCScrollProductCardResponse.getReplayCards();
        if (replayCards != null && !replayCards.isEmpty()) {
            PositionalDataSource.LoadRangeCallback loadRangeCallback = (PositionalDataSource.LoadRangeCallback) aLambdaS35S0301000_14.l0;
            ECScrollProductCardDataSource eCScrollProductCardDataSource = (ECScrollProductCardDataSource) aLambdaS35S0301000_14.l2;
            List<ECScrollProductCardData> replayCards2 = eCScrollProductCardResponse.getReplayCards();
            ECScrollProductCardDataSource eCScrollProductCardDataSource2 = (ECScrollProductCardDataSource) aLambdaS35S0301000_14.l2;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(replayCards2, 10));
            Iterator<T> it = replayCards2.iterator();
            while (it.hasNext()) {
                arrayList.add(C620840OGp.LIZ((ECScrollProductCardData) it.next(), eCScrollProductCardDataSource2.LIZLLL.LJ, eCScrollProductCardResponse.getServerTime()));
            }
            int i = aLambdaS35S0301000_14.i3;
            int i2 = ((PositionalDataSource.LoadRangeParams) aLambdaS35S0301000_14.l1).loadSize;
            int iIntValue = ((ECScrollProductCardDataSource) aLambdaS35S0301000_14.l2).LIZLLL.LIZLLL.invoke().intValue();
            eCScrollProductCardDataSource.getClass();
            loadRangeCallback.LIZ(ECScrollProductCardDataSource.LJIIL(i, i2, iIntValue, arrayList));
        } else {
            ILogger.DefaultImpls.e$default(C0OEQ.LIZJ(), "loadRange response.replayCards is null or empty", null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S0301000_14 aLambdaS35S0301000_14, Object obj) {
        boolean z;
        ECScrollProductCardResponse eCScrollProductCardResponse = (ECScrollProductCardResponse) obj;
        List<Long> pageTimestamp = eCScrollProductCardResponse.getPageTimestamp();
        if (pageTimestamp != null && !pageTimestamp.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ((ECScrollProductCardDataSource) aLambdaS35S0301000_14.l2).LJ.lv(eCScrollProductCardResponse.getPageTimestamp());
            if (eCScrollProductCardResponse.getCount() > 0) {
                ((ECScrollProductCardDataSource) aLambdaS35S0301000_14.l2).LJ.CI0(eCScrollProductCardResponse.getCount());
                List<ECScrollProductCardData> replayCards = eCScrollProductCardResponse.getReplayCards();
                if (replayCards != null && !replayCards.isEmpty()) {
                    ((ECScrollProductCardDataSource) aLambdaS35S0301000_14.l2).LJ.nc(NetState.SUCCESS);
                    PositionalDataSource.LoadInitialCallback loadInitialCallback = (PositionalDataSource.LoadInitialCallback) aLambdaS35S0301000_14.l0;
                    ECScrollProductCardDataSource eCScrollProductCardDataSource = (ECScrollProductCardDataSource) aLambdaS35S0301000_14.l2;
                    List<ECScrollProductCardData> replayCards2 = eCScrollProductCardResponse.getReplayCards();
                    ECScrollProductCardDataSource eCScrollProductCardDataSource2 = (ECScrollProductCardDataSource) aLambdaS35S0301000_14.l2;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(replayCards2, 10));
                    Iterator<T> it = replayCards2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(C620840OGp.LIZ((ECScrollProductCardData) it.next(), eCScrollProductCardDataSource2.LIZLLL.LJ, eCScrollProductCardResponse.getServerTime()));
                    }
                    int i = aLambdaS35S0301000_14.i3;
                    int i2 = ((PositionalDataSource.LoadInitialParams) aLambdaS35S0301000_14.l1).pageSize;
                    int count = eCScrollProductCardResponse.getCount();
                    eCScrollProductCardDataSource.getClass();
                    loadInitialCallback.onResult(ECScrollProductCardDataSource.LJIIL(i, i2, count, arrayList), ((PositionalDataSource.LoadInitialParams) aLambdaS35S0301000_14.l1).LIZ, eCScrollProductCardResponse.getCount());
                    InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(C620920OGx.LIZ);
                    if (interfaceC338530D8u != null) {
                        interfaceC338530D8u.LIZ("request_end");
                    }
                } else {
                    ((ECScrollProductCardDataSource) aLambdaS35S0301000_14.l2).LJ.nc(NetState.REPLAY_CARDS_EMPTY);
                    ILogger.DefaultImpls.e$default(C0OEQ.LIZJ(), "loadInitial response.replayCards is null or empty", null, 2, null);
                }
            } else {
                ((ECScrollProductCardDataSource) aLambdaS35S0301000_14.l2).LJ.nc(NetState.COUNT_EMPTY);
                ECLogService.ECLogger eCLoggerLIZJ = C0OEQ.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadInitial response.count: ");
                sb.append(eCScrollProductCardResponse.getCount());
                sb.append(" is not expect");
                ILogger.DefaultImpls.e$default(eCLoggerLIZJ, StringBuilderCache.release(sb), null, 2, null);
            }
        } else {
            ((ECScrollProductCardDataSource) aLambdaS35S0301000_14.l2).LJ.nc(NetState.PAGE_TIMESTAMP_EMPTY);
            ILogger.DefaultImpls.e$default(C0OEQ.LIZJ(), "loadInitial page_timestamp is null or empty", null, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS35S0301000_14 r129, java.lang.Object r130) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS35S0301000_14.invoke$3(kotlin.jvm.internal.ALambdaS35S0301000_14, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS35S0301000_14(PositionalDataSource.LoadRangeCallback loadRangeCallback, PositionalDataSource.LoadRangeCallback<C620830OGo> loadRangeCallback2, ECScrollProductCardDataSource eCScrollProductCardDataSource, int i, PositionalDataSource.LoadRangeParams loadRangeParams) {
        super(1);
        this.$t = loadRangeParams;
        this.l0 = loadRangeCallback;
        this.l2 = loadRangeCallback2;
        this.i3 = eCScrollProductCardDataSource;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS35S0301000_14(ECMallFeed eCMallFeed, ECMallFeed eCMallFeed2, List<ECExposureDataVO> list, int i, Map<String, ? extends Object> map) {
        super(1);
        this.$t = map;
        this.l2 = eCMallFeed;
        this.l0 = eCMallFeed2;
        this.i3 = list;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS35S0301000_14(ECScrollProductCardDataSource eCScrollProductCardDataSource, ECScrollProductCardDataSource eCScrollProductCardDataSource2, PositionalDataSource.LoadInitialCallback<C620830OGo> loadInitialCallback, int i, PositionalDataSource.LoadInitialParams loadInitialParams) {
        super(1);
        this.$t = loadInitialParams;
        this.l2 = eCScrollProductCardDataSource;
        this.l0 = eCScrollProductCardDataSource2;
        this.i3 = loadInitialCallback;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0301000_14(int i, HomepageChunkedCallback homepageChunkedCallback, HomePageDTO homePageDTO, ECHybridNetworkVO eCHybridNetworkVO, int i2) {
        super(1);
        this.$t = i2;
        this.i3 = i;
        this.l2 = homepageChunkedCallback;
        this.l0 = homePageDTO;
        this.l1 = eCHybridNetworkVO;
    }
}
