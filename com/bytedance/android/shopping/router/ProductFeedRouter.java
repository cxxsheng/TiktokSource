package com.bytedance.android.shopping.router;

import X.C0DQM;
import X.C400501aK;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.router.IECRouter;
import com.bytedance.android.shopping.feed.view.ECLoadingDialog;
import com.bytedance.android.shopping.inflow.common.data.repo.InFeedCardRepository;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.product.starter.ProductFeedParams;
import com.bytedance.android.shopping.router.ProductFeedRouter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class ProductFeedRouter implements IECRouter {
    public boolean LIZ;
    public ECLoadingDialog LIZIZ;
    public final TransmitHandler LIZJ;

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final String schema() {
        return "ec_mixed_feed_list";
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean supportDeepLink() {
        return IECRouter.DefaultImpls.supportDeepLink(this);
    }

    public ProductFeedRouter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ProductFeedRouter_<init>_handler");
        this.LIZJ = transmitHandler;
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean open(final Context context, Uri uri, boolean z) throws JSONException {
        HashMap<String, Object> map;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (this.LIZ) {
            return false;
        }
        this.LIZ = true;
        this.LIZJ.postDelayed(new Runnable() { // from class: X.0DPD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ProductFeedRouter productFeedRouter = this.a;
                if (productFeedRouter.LIZ) {
                    ECLoadingDialog eCLoadingDialog = new ECLoadingDialog(context, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCLoadingDialog);
                    productFeedRouter.LIZIZ = eCLoadingDialog;
                }
            }
        }, 1000L);
        ProductFeedParams productFeedParams = new ProductFeedParams(uri);
        String productId = productFeedParams.getProductId();
        String eSceneId = productFeedParams.getESceneId();
        Map<String, String> tracker = productFeedParams.getTracker();
        String metaParam = productFeedParams.getMetaParam();
        String queryParameter = productFeedParams.getOpenUri().getQueryParameter("rec_pass_params");
        if (queryParameter != null) {
            map = C400501aK.LIZ(queryParameter);
        } else {
            map = new HashMap<>();
        }
        InFeedParams inFeedParams = new InFeedParams(0, 0, 1, 0, productId, eSceneId, null, tracker, metaParam, map, null, null, null, null, null, null, null, null, null, null, productFeedParams.getSourceBtmToken());
        InFeedCardRepository inFeedCardRepositoryLIZLLL = C0DQM.LIZLLL(inFeedParams);
        inFeedCardRepositoryLIZLLL.LJJIFFI(new ALambdaS230S0300000_7(this, context, inFeedParams, 27));
        inFeedCardRepositoryLIZLLL.LJJI(false);
        return true;
    }
}
