package kotlin.jvm.internal;

import X.C0CHP;
import X.C0CKT;
import X.C0Q4F;
import X.C315680CIx;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.MultiLinkFeedStoreData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS93S0100100_6 extends Lambda implements Function2 {
    public final int $t;
    public long j1;
    public Object l0;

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
    public ALambdaS93S0100100_6(long j, C0CHP c0chp, int i) {
        super(2);
        this.$t = i;
        this.j1 = j;
        this.l0 = c0chp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S0100100_6(long j, LinkUserInfoCenterV2 linkUserInfoCenterV2, int i) {
        super(2);
        this.$t = i;
        this.j1 = j;
        this.l0 = linkUserInfoCenterV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS93S0100100_6 aLambdaS93S0100100_6, Object obj, Object obj2) throws JSONException {
        MultiLinkFeedStoreData multiLinkFeedStoreData = (MultiLinkFeedStoreData) obj;
        if (multiLinkFeedStoreData != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS93S0100100_6.j1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getFeedViewStoreData with valid MultiLinkFeedStoreData, spendTime = ");
            sb.append(jCurrentTimeMillis);
            sb.append(", data = ");
            sb.append(multiLinkFeedStoreData.getResponseData());
            C0Q4F.LIZLLL("LinkUserInfoCenterV2", StringBuilderCache.release(sb));
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jCurrentTimeMillis);
            C0CKT.LJIJJ(LinkMonitorData.PreBackendSpendTimeMonitorData, jSONObject, 0, null, false, 28);
            ((LinkUserInfoCenterV2) aLambdaS93S0100100_6.l0).LJIIJJI(multiLinkFeedStoreData.getResponseData(), "enter_backend");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS93S0100100_6 aLambdaS93S0100100_6, Object obj, Object obj2) {
        C315680CIx c315680CIx = (C315680CIx) obj;
        if (c315680CIx != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getFeedViewStoreData with valid MultiLinkFeedStoreDataV2, spendTime = ");
            sb.append(System.currentTimeMillis() - aLambdaS93S0100100_6.j1);
            sb.append(", data = ");
            sb.append(c315680CIx.LIZIZ.size());
            C0Q4F.LIZLLL("LinkUserCenterHandler", StringBuilderCache.release(sb));
            ((C0CHP) aLambdaS93S0100100_6.l0).g.LJIIJ(CollectionsKt___CollectionsKt.toMutableList((Collection) c315680CIx.LIZIZ));
        }
        return Unit.INSTANCE;
    }
}
