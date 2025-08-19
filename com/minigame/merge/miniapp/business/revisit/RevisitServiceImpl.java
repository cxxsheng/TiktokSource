package com.minigame.merge.miniapp.business.revisit;

import X.C0JBQ;
import X.C472780IZd;
import X.C484670Iso;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.revisit.RevisitService;
import com.minigame.merge.miniapp.revisit.RevisitGuideDialog;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RevisitServiceImpl extends RevisitService {
    public static final C0JBQ Companion = new Object() { // from class: X.0JBQ
    };

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.revisit.RevisitService
    public Chain<String> showRevisitGuide() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        Chain map = chainCreate.map(new ALambdaS948S0100000_11(this, 351));
        map.runOnCPU();
        return map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevisitServiceImpl(C484670Iso appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.revisit.RevisitService
    public void preload(Context context) {
        final String strOptString;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        RevisitGuideDialog.Companion.getClass();
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MGL_REVISIT_GUIDE_VIEW_CONFIG.toString());
        if (jSONObjectLIZIZ != null && (jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject("api_revisit")) != null) {
            strOptString = jSONObjectOptJSONObject.optString("image_url");
        } else {
            strOptString = null;
        }
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        final ImageView imageView = new ImageView(context);
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(strOptString);
        bdpLoadImageOptions.placeholder(new ColorDrawable(0));
        bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0JBP
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onSuccess() {
                this.LIZ.setSPreloadImage(strOptString);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("revisit window: preload: succeed. ");
                sb.append(imageView.hashCode());
                BdpLogger.d("RevisitServiceImpl", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onFail(Exception exc) {
                this.LIZ.setSPreloadImage(null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("revisit window: preload: failed. ");
                sb.append(imageView.hashCode());
                BdpLogger.d("RevisitServiceImpl", StringBuilderCache.release(sb));
            }
        });
        bdpLoadImageOptions.into(imageView);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(context, bdpLoadImageOptions);
    }
}
