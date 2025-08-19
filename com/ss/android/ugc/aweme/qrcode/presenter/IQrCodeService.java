package com.ss.android.ugc.aweme.qrcode.presenter;

import X.C10876047b;
import X.C21327418Rp;
import X.InterfaceC20714515uu;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.qrcode.data.ImplicitCodeParserResp;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.aweme.qrcode.preprocess.GetCodeDataProcessStrategy$doProcessInter$1$implicitCodeParserResp$1;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public interface IQrCodeService {
    void LIZ(Context context, String str, boolean z);

    ImplicitCodeParserResp LIZIZ(String str, String str2, GetCodeDataProcessStrategy$doProcessInter$1$implicitCodeParserResp$1 getCodeDataProcessStrategy$doProcessInter$1$implicitCodeParserResp$1);

    void LIZJ(Context context, String str, C21327418Rp c21327418Rp, boolean z, Function1 function1);

    int LIZLLL(String str);

    void LJ(UrlModel urlModel, InterfaceC20714515uu interfaceC20714515uu, Context context);

    boolean LJFF(ScanResult scanResult);

    C10876047b LJI(Context context, float f, float f2, float f3, float f4);

    Class<? extends Activity> LJII();

    List<Object> LJIIIIZZ();

    int LJIIIZ();

    @Deprecated(message = "for tempt usage")
    void LJIIJ(Activity activity);

    void openQRCodeScanActivity(Context context, boolean z);

    void openQRCodeScanActivity(Context context, boolean z, int i);
}
