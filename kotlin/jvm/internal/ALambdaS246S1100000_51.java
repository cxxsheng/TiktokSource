package kotlin.jvm.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.anchorv4.components.ScreenCaptureManager;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.json.JSONException;

/* loaded from: classes48.dex */
public class ALambdaS246S1100000_51 extends Lambda implements Function3 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS246S1100000_51(ScreenCaptureManager screenCaptureManager, String str, int i) {
        super(3);
        this.$t = i;
        this.l1 = screenCaptureManager;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS246S1100000_51 aLambdaS246S1100000_51, Object obj, Object obj2, Object obj3) throws JSONException {
        String screenShotWithQr;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String path = (String) obj2;
        Bundle responseBundle = (Bundle) obj3;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(responseBundle, "responseBundle");
        if (zBooleanValue && AnchorV3ParamKt.isNotNullOrEmpty(path)) {
            ScreenCaptureManager screenCaptureManager = (ScreenCaptureManager) aLambdaS246S1100000_51.l1;
            String string = responseBundle.getString("share_id", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            CommonMeta commonMetaBl1 = ((ScreenCaptureManager) aLambdaS246S1100000_51.l1).LIZIZ.bl1();
            if (commonMetaBl1 == null || (screenShotWithQr = commonMetaBl1.getScreenShotWithQr()) == null) {
                screenShotWithQr = "0";
            }
            if (!screenCaptureManager.LJIIIIZZ(path, string, screenShotWithQr)) {
                ScreenCaptureManager screenCaptureManager2 = (ScreenCaptureManager) aLambdaS246S1100000_51.l1;
                String string2 = responseBundle.getString("share_id", "");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                screenCaptureManager2.LJII(path, string2, true);
            }
        } else {
            ((ScreenCaptureManager) aLambdaS246S1100000_51.l1).LJII(aLambdaS246S1100000_51.s0, "", false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS246S1100000_51 aLambdaS246S1100000_51, Object obj, Object obj2, Object obj3) throws JSONException {
        String screenShotWithQr;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String path = (String) obj2;
        Bundle responseBundle = (Bundle) obj3;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(responseBundle, "responseBundle");
        FragmentActivity fragmentActivity = null;
        if (zBooleanValue && AnchorV3ParamKt.isNotNullOrEmpty(path)) {
            IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
            ScreenCaptureManager screenCaptureManager = (ScreenCaptureManager) aLambdaS246S1100000_51.l1;
            Context context = screenCaptureManager.LIZ;
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            }
            String string = responseBundle.getString("share_id", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strLIZJ = screenCaptureManager.LIZJ(string);
            CommonMeta commonMetaBl1 = ((ScreenCaptureManager) aLambdaS246S1100000_51.l1).LIZIZ.bl1();
            if (commonMetaBl1 == null || (screenShotWithQr = commonMetaBl1.getScreenShotWithQr()) == null) {
                screenShotWithQr = "0";
            }
            iEShoppingHostService.productDetailShotFilePathNotify(fragmentActivity, path, strLIZJ, screenShotWithQr);
        } else {
            IEShoppingHostService iEShoppingHostService2 = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
            Context context2 = ((ScreenCaptureManager) aLambdaS246S1100000_51.l1).LIZ;
            if (context2 instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context2;
            }
            IEShoppingHostService.DefaultImpls.productDetailShotFilePathNotify$default(iEShoppingHostService2, fragmentActivity, aLambdaS246S1100000_51.s0, null, null, 12, null);
        }
        return Unit.INSTANCE;
    }
}
