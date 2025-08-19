package com.bytedance.android.shopping.data.api;

import X.C0D1J;
import X.C349720Dgd;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.model.order.UltimateBuySingleSkuParams;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuSchemaModel;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.shopping.api.sku.ISkuStandardCallBack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public interface IECSkuYataService {
    C349720Dgd LIZ(FragmentManager fragmentManager, SkuParams skuParams, IBtmModel iBtmModel, ISkuLiveService iSkuLiveService, Function2 function2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, SkuSchemaModel skuSchemaModel, Function0 function0);

    String LIZIZ(SkuParams skuParams, int i);

    C0D1J LIZJ(String str);

    boolean LIZLLL(String str);

    void LJ(Uri uri, ISkuStandardCallBack iSkuStandardCallBack, String str, boolean z);

    boolean checkUltimateBuyValidate(int i, int i2, int i3);

    String diffSkuByParams(SkuParams skuParams);

    String diffSkuByUri(Uri uri);

    boolean enableSkuYataPanel(int i);

    String generateForUltimateSingleSkuParams(String str, UltimateBuySingleSkuParams ultimateBuySingleSkuParams, Function0<Unit> function0);

    void generateForUltimateSingleSkuParams(IOrderSchema iOrderSchema, UltimateBuySingleSkuParams ultimateBuySingleSkuParams, Function0<Unit> function0);

    void handleSkuSchemaRouter(Context context, Uri uri, boolean z, ISkuStandardCallBack iSkuStandardCallBack);

    Object showUltimateBuyPanelMultiSku(FragmentManager fragmentManager, SkuParams skuParams, IBtmModel iBtmModel, Object obj, Function1<? super String, Unit> function1, Function1<? super SkuShowAndDismissState, Unit> function12, Function1<? super SkuProductDetailInfo, Unit> function13, int i);

    boolean showUltimateBuyPanelSingleSku(FragmentManager fragmentManager, Uri uri, int i, int i2, String str);

    boolean showUltimateBuyPanelSingleSku(FragmentManager fragmentManager, IOrderSchema iOrderSchema, int i, int i2, String str);

    public static final class DefaultImpls {
        public static void generateForUltimateSingleSkuParams(IECSkuYataService iECSkuYataService, IOrderSchema orderSchema, UltimateBuySingleSkuParams ultimateBuySingleSkuParams, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
            Intrinsics.checkNotNullParameter(ultimateBuySingleSkuParams, "ultimateBuySingleSkuParams");
        }

        public static void handleSkuSchemaRouter(IECSkuYataService iECSkuYataService, Context context, Uri uri, boolean z, ISkuStandardCallBack iSkuStandardCallBack) {
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public static boolean showUltimateBuyPanelSingleSku(IECSkuYataService iECSkuYataService, FragmentManager fragmentManager, IOrderSchema orderSchema, int i, int i2, String str) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void generateForUltimateSingleSkuParams$default(IECSkuYataService iECSkuYataService, IOrderSchema iOrderSchema, UltimateBuySingleSkuParams ultimateBuySingleSkuParams, Function0 function0, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    function0 = null;
                }
                iECSkuYataService.generateForUltimateSingleSkuParams(iOrderSchema, ultimateBuySingleSkuParams, (Function0<Unit>) function0);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateForUltimateSingleSkuParams");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String generateForUltimateSingleSkuParams$default(IECSkuYataService iECSkuYataService, String str, UltimateBuySingleSkuParams ultimateBuySingleSkuParams, Function0 function0, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    function0 = null;
                }
                return iECSkuYataService.generateForUltimateSingleSkuParams(str, ultimateBuySingleSkuParams, (Function0<Unit>) function0);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateForUltimateSingleSkuParams");
        }

        public static /* synthetic */ void handleSkuSchemaRouter$default(IECSkuYataService iECSkuYataService, Context context, Uri uri, boolean z, ISkuStandardCallBack iSkuStandardCallBack, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    iSkuStandardCallBack = null;
                }
                iECSkuYataService.handleSkuSchemaRouter(context, uri, z, iSkuStandardCallBack);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleSkuSchemaRouter");
        }
    }
}
