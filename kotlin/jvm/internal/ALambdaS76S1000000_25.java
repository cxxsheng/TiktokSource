package kotlin.jvm.internal;

import X.C1105500elV;
import X.C1139710feg;
import X.C1143520fkp;
import X.C1144230fly;
import X.InterfaceC1121460fBF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.downloadlib.utils.OpenAppUtils;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconDataBuilder;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.TipsDataBuilder;
import com.ss.android.ugc.aweme.link.ShortenData;
import com.ss.android.ugc.aweme.link.ShortenModelByPost;
import com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeTaskConfData;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes19.dex */
public class ALambdaS76S1000000_25 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS76S1000000_25 aLambdaS76S1000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S1000000_25(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS76S1000000_25 aLambdaS76S1000000_25, Object obj) throws JSONException {
        String target = (String) obj;
        Intrinsics.checkNotNullParameter(target, "target");
        C1105500elV.LIZ(aLambdaS76S1000000_25.s0, target);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS76S1000000_25 aLambdaS76S1000000_25, Object obj) {
        OpenAppUtils.tryOpenByUrl(aLambdaS76S1000000_25.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS76S1000000_25 aLambdaS76S1000000_25, Object obj) {
        InterfaceC1121460fBF it = (InterfaceC1121460fBF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = aLambdaS76S1000000_25.s0;
        if (str == null || Intrinsics.areEqual(str, it.LJI())) {
            it.LJIIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS76S1000000_25 aLambdaS76S1000000_25, Object obj) {
        TipsDataBuilder TipsData = (TipsDataBuilder) obj;
        Intrinsics.checkNotNullParameter(TipsData, "$this$TipsData");
        TipsData.setContent(aLambdaS76S1000000_25.s0);
        TipsData.setDuration(Long.MAX_VALUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS76S1000000_25 aLambdaS76S1000000_25, Object obj) {
        AbsSocialCampaignTask it = (AbsSocialCampaignTask) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(aLambdaS76S1000000_25.s0, it.a.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS76S1000000_25 aLambdaS76S1000000_25, Object obj) {
        final C1139710feg data = (C1139710feg) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        final String str = aLambdaS76S1000000_25.s0;
        return Observable.create(new ObservableOnSubscribe() { // from class: X.0feU
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C1127530fL2> emitter) {
                boolean z;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                if (data.LIZLLL() && data.LIZ() != null) {
                    String str2 = str;
                    PayTributeTaskConfData payTributeTaskConfDataLIZ = data.LIZ();
                    Intrinsics.checkNotNull(payTributeTaskConfDataLIZ);
                    emitter.onNext(new C1127530fL2(str2, payTributeTaskConfDataLIZ));
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getTimerTaskConfWrapper e -- no:");
                sb.append(data.LIZIZ());
                sb.append(" tips:");
                sb.append(data.LIZJ());
                sb.append(" dataNull:");
                if (data.LIZ() == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                emitter.onError(new Throwable(StringBuilderCache.release(sb)));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS76S1000000_25 aLambdaS76S1000000_25, Object obj) {
        ALog.d("LynxSchemaUtils", "load lynx plugin success");
        C1144230fly.LIZJ("success", aLambdaS76S1000000_25.s0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS76S1000000_25 aLambdaS76S1000000_25, Object obj) {
        IconDataBuilder IconData = (IconDataBuilder) obj;
        Intrinsics.checkNotNullParameter(IconData, "$this$IconData");
        IconData.LIZJ = C1143520fkp.LIZ();
        IconData.LIZLLL = false;
        IconData.setHeight(58.0f);
        IconData.setWidth(67.5f);
        IconData.LJIIIIZZ = 5.5f;
        IconData.LJ = aLambdaS76S1000000_25.s0;
        IconData.LJIIIZ = AFLambdaS353S0000000_1.get$arr$(297);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS76S1000000_25 aLambdaS76S1000000_25, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("加载CDN图片 ");
        sb.append(aLambdaS76S1000000_25.s0);
        sb.append(" 失败");
        ALog.d("UserCouponDialog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS76S1000000_25 aLambdaS76S1000000_25, Object obj) {
        String short_url;
        ShortenModelByPost it = (ShortenModelByPost) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<ShortenData> data = it.getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        ShortenData shortenData = (ShortenData) CollectionsKt___CollectionsKt.getOrNull(data, 0);
        if (shortenData == null || (short_url = shortenData.getShort_url()) == null) {
            return aLambdaS76S1000000_25.s0;
        }
        return short_url;
    }
}
