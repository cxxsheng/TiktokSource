package kotlin.jvm.internal;

import X.C13HO;
import X.C1673720tXz;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.SimilarAdInfo;
import com.ss.android.ugc.aweme.feed.model.SimilarAdModel;
import com.ss.android.ugc.aweme.feed.model.ad.AsyncAdInfo;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.IPreloader;
import com.ss.android.ugc.aweme.video.preload.PreloadType;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ALambdaS16S0400100_40 extends Lambda implements Function0 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S0400100_40 aLambdaS16S0400100_40) {
        String uri;
        if (((DVideoPreloadManager) aLambdaS16S0400100_40.l3).LIZLLL.LJI((SimVideoUrlModel) aLambdaS16S0400100_40.l1, Math.max(aLambdaS16S0400100_40.j4, 0L), (PreloadType) aLambdaS16S0400100_40.l2, (IPreloader.TaskConfig) aLambdaS16S0400100_40.l0)) {
            ConcurrentHashMap<String, Long> concurrentHashMap = ((DVideoPreloadManager) aLambdaS16S0400100_40.l3).LJFF;
            SimVideoUrlModel simVideoUrlModel = (SimVideoUrlModel) aLambdaS16S0400100_40.l1;
            if (simVideoUrlModel == null || (uri = simVideoUrlModel.getUri()) == null) {
                uri = "";
            }
            concurrentHashMap.put(uri, 0L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S0400100_40 aLambdaS16S0400100_40) throws JSONException {
        QArchLiveData<Pair<String, JSONObject>> qArchLiveData;
        JSONObject jSONObject;
        QArchLiveData<Pair<Long, SimilarAdModel>> qArchLiveData2;
        SimilarAdInfo similarAdInfo;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) aLambdaS16S0400100_40.l0);
        if (awemeRawAdLIZIZ != null && (similarAdInfo = awemeRawAdLIZIZ.getSimilarAdInfo()) != null) {
            similarAdInfo.setSimilarAdModel((SimilarAdModel) aLambdaS16S0400100_40.l2);
        }
        AsyncAdInfo asyncAdInfo = ((Aweme) aLambdaS16S0400100_40.l0).getAsyncAdInfo();
        if (asyncAdInfo != null) {
            asyncAdInfo.setAsyncGetAdTs(aLambdaS16S0400100_40.j4);
        }
        C13HO c13ho = (C13HO) aLambdaS16S0400100_40.l3;
        if (c13ho != null && (qArchLiveData2 = c13ho.c) != null) {
            Long lValueOf = Long.valueOf(aLambdaS16S0400100_40.j4);
            SimilarAdModel similarAdModel = (SimilarAdModel) aLambdaS16S0400100_40.l2;
            if (similarAdModel == null) {
                similarAdModel = new SimilarAdModel(null, null, null);
            }
            qArchLiveData2.setValue(new Pair<>(lValueOf, similarAdModel));
        }
        C1673720tXz c1673720tXz = (C1673720tXz) aLambdaS16S0400100_40.l1;
        if (c1673720tXz != null && (qArchLiveData = c1673720tXz.c) != null) {
            JSONObject jSONObject2 = new JSONObject();
            SimilarAdModel similarAdModel2 = (SimilarAdModel) aLambdaS16S0400100_40.l2;
            if (similarAdModel2 == null || (jSONObject = similarAdModel2.getMaterials()) == null) {
                jSONObject = new JSONObject();
            }
            jSONObject2.put("data", jSONObject);
            qArchLiveData.setValue(new Pair<>("similarAdDataUpdate", jSONObject2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0400100_40(long j, DVideoPreloadManager dVideoPreloadManager, SimVideoUrlModel simVideoUrlModel, PreloadType preloadType, IPreloader.TaskConfig taskConfig, int i) {
        super(0);
        this.$t = i;
        this.j4 = j;
        this.l3 = dVideoPreloadManager;
        this.l1 = simVideoUrlModel;
        this.l2 = preloadType;
        this.l0 = taskConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0400100_40(Aweme aweme, SimilarAdModel similarAdModel, long j, C13HO c13ho, C1673720tXz c1673720tXz, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l2 = similarAdModel;
        this.j4 = j;
        this.l3 = c13ho;
        this.l1 = c1673720tXz;
    }
}
