package kotlin.jvm.internal;

import X.C124M;
import X.C124W;
import X.C12BF;
import X.C12P2;
import X.C197347123a;
import X.C197348123b;
import X.C197349123c;
import X.C826900WPd;
import android.content.DialogInterface;
import com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.LoginFailErrorType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.download.DownloadCancelClickArea;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.LunaDownloadButton;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes35.dex */
public class ALambdaS239S1100000_39 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS239S1100000_39(LunaDownloadButton lunaDownloadButton, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = lunaDownloadButton;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS239S1100000_39(String str, String str2, Function2<? super LoginFailErrorType, ? super String, Unit> function2) {
        super(2);
        this.$t = function2;
        this.s0 = str;
        this.l1 = str2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS239S1100000_39 aLambdaS239S1100000_39, Object obj, Object obj2) {
        LoginFailErrorType error = (LoginFailErrorType) obj;
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C12BF.LIZ(aLambdaS239S1100000_39.s0);
        ((Function2) aLambdaS239S1100000_39.l1).invoke(error, msg);
        C124M c124mLIZJ = C197348123b.LIZJ(aLambdaS239S1100000_39.s0);
        if (c124mLIZJ != null) {
            c124mLIZJ.LJJIII("end_login", null, msg, Integer.valueOf(error.getErrorCode()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS239S1100000_39 aLambdaS239S1100000_39, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((LunaDownloadButton) aLambdaS239S1100000_39.l1).LJIILLIIL(DownloadCancelClickArea.CANCEL.getValue(), String.valueOf(((LunaDownloadButton) aLambdaS239S1100000_39.l1).f9593t), aLambdaS239S1100000_39.s0);
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadUtils.LJIILLIIL();
        ((LunaDownloadButton) aLambdaS239S1100000_39.l1).LJ(ILunaDownloadButton.DownloadState.READY, null);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS239S1100000_39 aLambdaS239S1100000_39, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((LunaDownloadButton) aLambdaS239S1100000_39.l1).LJIILLIIL(DownloadCancelClickArea.CONTINUE.getValue(), String.valueOf(((LunaDownloadButton) aLambdaS239S1100000_39.l1).f9593t), aLambdaS239S1100000_39.s0);
        String str = C12P2.LIZ;
        C12P2.LJI();
        ((LunaDownloadButton) aLambdaS239S1100000_39.l1).LJ(ILunaDownloadButton.DownloadState.IN_PROGRESS, C12P2.LJ(null, 3));
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS239S1100000_39 aLambdaS239S1100000_39, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C197347123a.LIZLLL("tx_login", "authorization error");
        C124M c124mLIZJ = C197348123b.LIZJ(aLambdaS239S1100000_39.s0);
        if (c124mLIZJ != null) {
            c124mLIZJ.LJJIII("open_platform_auth_result", null, msg, Integer.valueOf(iIntValue));
        }
        Function2 function2 = (Function2) aLambdaS239S1100000_39.l1;
        LoginFailErrorType loginFailErrorType = LoginFailErrorType.AUTH_CANCEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开平授权取消: ");
        sb.append(iIntValue);
        sb.append(" -> ");
        sb.append(msg);
        loginFailErrorType.setErrorMsg(StringBuilderCache.release(sb));
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f113476);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
        function2.invoke(loginFailErrorType, strLJIIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS239S1100000_39 aLambdaS239S1100000_39, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C197347123a.LIZLLL("tx_login", "revoke authorization");
        C124W c124wLIZ = C197349123c.LIZ(aLambdaS239S1100000_39.s0);
        if (c124wLIZ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("join_mode", "4");
            linkedHashMap.put("result", "refuse");
            c124wLIZ.LJL("livesdk_cg_tx_account_bind_authorize_result", linkedHashMap);
        }
        C124M c124mLIZJ = C197348123b.LIZJ(aLambdaS239S1100000_39.s0);
        if (c124mLIZJ != null) {
            c124mLIZJ.LJJIII("open_platform_auth_result", null, "auth_cancel", Integer.valueOf(iIntValue));
        }
        Function2 function2 = (Function2) aLambdaS239S1100000_39.l1;
        LoginFailErrorType loginFailErrorType = LoginFailErrorType.AUTH_CANCEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开平授权取消: ");
        sb.append(iIntValue);
        sb.append(" -> ");
        sb.append(msg);
        loginFailErrorType.setErrorMsg(StringBuilderCache.release(sb));
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f113475);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
        function2.invoke(loginFailErrorType, strLJIIJ);
        return Unit.INSTANCE;
    }
}
