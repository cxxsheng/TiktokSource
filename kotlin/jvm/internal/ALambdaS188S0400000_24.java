package kotlin.jvm.internal;

import X.C1069070dok;
import X.C1092190eQ2;
import android.app.Dialog;
import android.graphics.drawable.Drawable;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.utils.ShareQrCodeUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes18.dex */
public class ALambdaS188S0400000_24 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS188S0400000_24 aLambdaS188S0400000_24, Object obj, Object obj2, Object obj3) {
        Function0 function0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String path = (String) obj2;
        String url = (String) obj3;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!zBooleanValue) {
            ((Function1) aLambdaS188S0400000_24.l2).invoke(Boolean.FALSE);
            ((C1092190eQ2) aLambdaS188S0400000_24.l3).LIZ = 3;
            if (UGFileUtilsKt.checkPermission() && (function0 = (Function0) aLambdaS188S0400000_24.l1) != null) {
                function0.invoke();
            }
        }
        ShareQrCodeUtils shareQrCodeUtils = ShareQrCodeUtils.LIZ;
        UGPermissionsCert.LIZ.getClass();
        TokenCert tokenCert = UGPermissionsCert.LJIL;
        shareQrCodeUtils.getClass();
        ShareQrCodeUtils.LIZLLL(url, tokenCert);
        ((C1092190eQ2) aLambdaS188S0400000_24.l3).LIZ = 5;
        DuxToast.showToast(((ShareQrcodeConfig) aLambdaS188S0400000_24.l0).getContext(), "保存成功，快去分享吧～", (Drawable) null);
        ((Function1) aLambdaS188S0400000_24.l2).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS188S0400000_24 aLambdaS188S0400000_24, Object obj, Object obj2, Object obj3) {
        Dialog dialog;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String path = (String) obj2;
        String url = (String) obj3;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!zBooleanValue) {
            ((Function1) aLambdaS188S0400000_24.l2).invoke(Boolean.FALSE);
            ((C1092190eQ2) aLambdaS188S0400000_24.l3).LIZ = 3;
            if (UGFileUtilsKt.checkPermission() && (dialog = ((C1069070dok) aLambdaS188S0400000_24.l1).e) != null) {
                dialog.dismiss();
            }
        }
        ((C1092190eQ2) aLambdaS188S0400000_24.l3).LIZ = 5;
        DuxToast.showToast(((ShareQrcodeConfig) aLambdaS188S0400000_24.l0).getContext(), "保存成功，快去分享吧～", (Drawable) null);
        ((Function1) aLambdaS188S0400000_24.l2).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS188S0400000_24(Function1 function1, Function1<? super Boolean, Unit> function12, C1092190eQ2 c1092190eQ2, C1069070dok c1069070dok, ShareQrcodeConfig shareQrcodeConfig) {
        super(3);
        this.$t = shareQrcodeConfig;
        this.l2 = function1;
        this.l3 = function12;
        this.l1 = c1092190eQ2;
        this.l0 = c1069070dok;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS188S0400000_24(Function1 function1, Function1<? super Boolean, Unit> function12, C1092190eQ2 c1092190eQ2, Function0<Unit> function0, ShareQrcodeConfig shareQrcodeConfig) {
        super(3);
        this.$t = shareQrcodeConfig;
        this.l2 = function1;
        this.l3 = function12;
        this.l1 = c1092190eQ2;
        this.l0 = function0;
    }
}
