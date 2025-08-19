package com.ss.android.ugc.aweme.qrcode;

import X.AnonymousClass1160;
import X.C194870115t;
import X.C20714415ut;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import io.reactivex.Observable;
import java.io.File;

/* loaded from: classes33.dex */
public interface IRelationQRCodeService {
    String LIZ();

    String LIZIZ();

    boolean LIZJ();

    boolean LIZLLL();

    void LJ(Context context);

    AnonymousClass1160 LJFF(C194870115t c194870115t);

    void LJI(Context context, UrlModel urlModel, C20714415ut c20714415ut);

    Drawable LJII(FragmentActivity fragmentActivity);

    Observable<File> getQrCodeForAIGC();

    int getSendAigcMsgArg2();
}
