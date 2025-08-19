package com.bytedance.forest.chain.fetchers;

import X.C1530670ppG;
import X.C1530760ppP;
import X.C1530850ppY;
import X.InterfaceC1530750ppO;
import com.GlobalProxyLancet;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.pollyfill.CDNFetchDepender;
import com.bytedance.forest.pollyfill.CDNFetchDepender$fetchResourceFile$result$1;
import com.bytedance.forest.pollyfill.FetchTask;
import com.bytedance.forest.utils.MainThreadExecutor;
import com.bytedance.forest.utils.ThreadUtils;
import java.io.File;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS150S0400000_31;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class CDNFetcher extends ResourceFetcher {
    public static final C1530760ppP Companion = new Object() { // from class: X.0ppP
    };
    public static final String DIR_NAME = "rl_resource_offline";
    public static final String TAG = "CDNFetcher";
    public FetchTask fetchTask;

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void cancel() {
        FetchTask fetchTask = this.fetchTask;
        if (fetchTask != null && !fetchTask.LIZIZ) {
            fetchTask.LJI.LJIILLIIL.getNetDepender$forest_release().LIZIZ(fetchTask);
            fetchTask.LIZ();
        }
    }

    public CDNFetcher(Forest forest) {
        super(forest);
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void fetchSync(Request request, Response response) {
        C1530670ppG.LIZ(getContext$forest_release().LJI, 4, TAG, "start to fetchSync from cdn", true, null, "cdn_total_start", 16);
        getContext$forest_release().LIZIZ(null, new String[]{"cdn_total_start"});
        doFetch(request, response, new ALambdaS915S0100000_31(this, 61));
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void fetchAsync(Request request, Response response, Function1<? super Response, Unit> function1) {
        C1530670ppG.LIZ(getContext$forest_release().LJI, 4, TAG, "start to fetchAsync from cdn", true, null, "cdn_total_start", 16);
        getContext$forest_release().LIZIZ(null, new String[]{"cdn_total_start", "cdn_switch_thread_start"});
        MainThreadExecutor mainThreadExecutor = ThreadUtils.LIZ;
        ThreadUtils.LIZIZ(new ALambdaS150S0400000_31(this, request, response, function1, 0));
    }

    public final void doFetch(Request request, Response response, Function1<? super Response, Unit> function1) {
        boolean z = true;
        if (StringsKt__StringsKt.isBlank(request.getUrl())) {
            response.getErrorInfo().LIZJ(ErrorInfo.Type.CDN, 1, "CDN Url Blank");
            function1.invoke(response);
            return;
        }
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(getForest().getApplication()), DIR_NAME);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (!request.getUri$forest_release().isHierarchical()) {
            response.getErrorInfo().LIZJ(ErrorInfo.Type.CDN, 2, "cdn Url is not Hierarchical");
            function1.invoke(response);
            return;
        }
        CDNFetchDepender$fetchResourceFile$result$1 cDNFetchDepender$fetchResourceFile$result$1 = null;
        getContext$forest_release().LIZIZ(null, new String[]{"cdn_start"});
        Lazy lazy = CDNFetchDepender.LIZ;
        getForest();
        C1530850ppY context$forest_release = getContext$forest_release();
        InterfaceC1530750ppO netDepender$forest_release = request.getNetDepender$forest_release();
        ALambdaS504S0200000_31 aLambdaS504S0200000_31 = new ALambdaS504S0200000_31(response, function1, 16);
        Request request2 = response.LJIILLIIL;
        if (!request2.getOnlyLocal() && (!ThreadUtils.LIZ() || request2.isASync())) {
            z = false;
        }
        if (z && request2.getOnlyOnline()) {
            response.getErrorInfo().LIZJ(ErrorInfo.Type.CDN, 3, "only local or disable cdn cache");
            aLambdaS504S0200000_31.invoke(Boolean.FALSE);
        } else {
            cDNFetchDepender$fetchResourceFile$result$1 = new CDNFetchDepender$fetchResourceFile$result$1(aLambdaS504S0200000_31, response, request2, netDepender$forest_release, z, context$forest_release, response, context$forest_release);
            netDepender$forest_release.LIZ(response, cDNFetchDepender$fetchResourceFile$result$1, z);
        }
        this.fetchTask = cDNFetchDepender$fetchResourceFile$result$1;
    }
}
