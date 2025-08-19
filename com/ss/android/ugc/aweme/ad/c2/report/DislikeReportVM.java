package com.ss.android.ugc.aweme.ad.c2.report;

import X.C21540819Br;
import Y.AConsumerS131S0100000_44;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.report.FeedReportApi;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class DislikeReportVM extends ViewModel {
    public final IRetrofit a;
    public final FeedReportApi b;
    public final ArrayList<Disposable> c;

    public DislikeReportVM() {
        IRetrofit iRetrofitBuild = RetrofitFactoryExtKt.createRetrofitBuilder("https://i.snssdk.com").build();
        this.a = iRetrofitBuild;
        Object objCreate = iRetrofitBuild.create(FeedReportApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.b = (FeedReportApi) objCreate;
        this.c = new ArrayList<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Yk1(C21540819Br reportParams, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        Context applicationContext = reportParams.LIZ;
        if (applicationContext == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (!NetworkUtils.isNetworkAvailable(applicationContext)) {
            Context context = reportParams.LIZ;
            if (context != null) {
                DuxToast.showText(context, R.string.__res_0x7f11134a);
                return;
            }
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = "aweme";
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "aweme_lite";
        }
        String str = (String) callScope.getCallResult().value;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("report_from", reportParams.LIZLLL);
        jSONObject.put("report_type_id", reportParams.LIZIZ.LIZIZ);
        jSONObject.put("report_type_name", reportParams.LIZIZ.LIZ);
        jSONObject.put(MiPushMessage.KEY_EXTRA, reportParams.LJ);
        jSONObject.put("item_id", reportParams.LIZJ.getAid());
        jSONObject.put("group_id", reportParams.LIZJ.getGroupId());
        jSONObject.put("report_entrance", reportParams.LJFF);
        jSONObject.put("report_position", reportParams.LJI);
        this.c.add(this.b.report(str, jSONObject).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS888S0100000_4(function0, (Function0<Unit>) 126), 12), new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(reportParams, 37), 12)));
    }
}
