package kotlin.jvm.internal;

import X.C1342130kvA;
import X.C1342220kvJ;
import X.C1893040zFj;
import X.C2268221DjV;
import X.C417520GIp;
import X.C676260QXt;
import X.C677850Qbc;
import X.C765500Tth;
import X.RunnableC417530GIq;
import Y.ACallableS2S1000000_9;
import android.content.Context;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.image_template.api.ImageTemplateDetailAPi;
import com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic$preloadMaterial$1$1$1;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.movie.api.MovieDetailAPi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ALambdaS107S1000000_9 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return this.s0;
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS107S1000000_9 aLambdaS107S1000000_9) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("data", aLambdaS107S1000000_9.s0);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS107S1000000_9 aLambdaS107S1000000_9) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("data", aLambdaS107S1000000_9.s0);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS107S1000000_9 aLambdaS107S1000000_9) {
        Task.callInBackground(new ACallableS2S1000000_9(aLambdaS107S1000000_9.s0, 8));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS107S1000000_9 aLambdaS107S1000000_9) {
        C1893040zFj.LJFF(11, aLambdaS107S1000000_9.s0, new File(aLambdaS107S1000000_9.s0).getName(), false, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS107S1000000_9 aLambdaS107S1000000_9) {
        C1893040zFj.LJFF(10, aLambdaS107S1000000_9.s0, new File(aLambdaS107S1000000_9.s0).getName(), true, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS107S1000000_9 aLambdaS107S1000000_9) {
        ALambdaS110S1000000_12 aLambdaS110S1000000_12 = new ALambdaS110S1000000_12(aLambdaS107S1000000_9.s0, 5);
        TransmitHandler transmitHandler = C417520GIp.LIZ;
        C417520GIp.LIZ.postDelayed(new RunnableC417530GIq(aLambdaS110S1000000_12), PageSessionHandleDelay.DEFAULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS107S1000000_9 aLambdaS107S1000000_9) throws ExecutionException, InterruptedException {
        String str = ImageTemplateDetailAPi.LIZ;
        String imageTempId = aLambdaS107S1000000_9.s0;
        Intrinsics.checkNotNullParameter(imageTempId, "imageTempId");
        C1342220kvJ c1342220kvJ = ((ImageTemplateDetailAPi.ImageTempDetail) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(ImageTemplateDetailAPi.LIZ, null).create(ImageTemplateDetailAPi.ImageTempDetail.class)).getImageTempDetail(imageTempId).get();
        Intrinsics.checkNotNull(c1342220kvJ);
        return c1342220kvJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS107S1000000_9 aLambdaS107S1000000_9) {
        Effect effectFindEffectById = C2268221DjV.LIZ().LJJJJLI().findEffectById(aLambdaS107S1000000_9.s0);
        if (effectFindEffectById != null) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new RecordInspireBottomPresenterLogic$preloadMaterial$1$1$1(effectFindEffectById, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS107S1000000_9 aLambdaS107S1000000_9) throws ExecutionException, InterruptedException {
        String str = MovieDetailAPi.LIZ;
        String mvId = aLambdaS107S1000000_9.s0;
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        C1342130kvA c1342130kvA = ((MovieDetailAPi.MvDetail) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(MovieDetailAPi.LIZ, null).create(MovieDetailAPi.MvDetail.class)).getMvDetail(mvId).get();
        Intrinsics.checkNotNull(c1342130kvA);
        return c1342130kvA;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS107S1000000_9 aLambdaS107S1000000_9) {
        if (ActivityStack.getTopActivity() != null) {
            String str = aLambdaS107S1000000_9.s0;
            Context contextLIZIZ = C765500Tth.LIZIZ();
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = str;
            C676260QXt c676260QXt = new C676260QXt(0, 0.0d, 7);
            c676260QXt.LIZ = 17;
            c677850Qbc.LIZ.LIZJ = c676260QXt;
            CreativeStyleToastFactory.LIZ(contextLIZIZ, c677850Qbc).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S1000000_9(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
