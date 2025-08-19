package com.bytedance.android.shopping.api.host;

import X.C601320NbT;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ec.model.ECShopShareQrCodeInfo;
import com.bytedance.android.ec.model.ECUrlModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface IECShareHostService {
    void beginMetric(String str, String str2);

    void clearShareAnchorV3Good();

    void createDurationMonitor(String str, String str2);

    void endMetric(String str, String str2);

    void endMetricWhenNetError(String str, String str2);

    void getFirstFriendHeadImage(Function2<? super Boolean, ? super String, Unit> function2);

    void getGoodQrScreenShotBitmap(Context context, Bundle bundle, Bitmap bitmap, Function3<? super Boolean, ? super String, ? super Bundle, Unit> function3);

    boolean isShareEnable();

    void openGoodsJSBPanel(JSONObject jSONObject, IECSendJsEventCallBack iECSendJsEventCallBack, View view);

    void openJsbPanel(JSONObject jSONObject, IECSendJsEventCallBack iECSendJsEventCallBack);

    void openShopSharePanel(boolean z, boolean z2, Activity activity, View view, String str, String str2, ECUrlModel eCUrlModel, String str3, String str4, String str5, ECShopShareQrCodeInfo eCShopShareQrCodeInfo, C601320NbT c601320NbT);

    void reportAnchorV4ShareClick(Object obj, String str, String str2, Boolean bool);

    void reportECShareClick(Object obj, String str, String str2);

    void reportECShareSuccess(String str, String str2, String str3, String str4, String str5);

    void shareAnchorV3Good(Bundle bundle, Activity activity, View view, Function0<Unit> function0);

    void shareGoodWindow(Activity activity, View view, String str, String str2, ECUrlModel eCUrlModel, String str3);

    void shareGoodWindowComplete();

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void shareAnchorV3Good$default(IECShareHostService iECShareHostService, Bundle bundle, Activity activity, View view, Function0 function0, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    function0 = null;
                }
                iECShareHostService.shareAnchorV3Good(bundle, activity, view, function0);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shareAnchorV3Good");
        }
    }
}
