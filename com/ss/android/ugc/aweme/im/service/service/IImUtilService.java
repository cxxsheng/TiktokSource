package com.ss.android.ugc.aweme.im.service.service;

import X.C1381580lwn;
import X.C503660JiL;
import X.C904520ZTr;
import X.InterfaceC2248051Cs4;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImHandler;
import kotlin.Pair;
import kotlin.Triple;

/* loaded from: classes42.dex */
public interface IImUtilService {
    boolean LIZ(Activity activity);

    Context LIZJ(Context context);

    void LIZLLL(String str, C1381580lwn c1381580lwn);

    void LJ(byte[] bArr, String str, String str2);

    void LJFF(UrlModel urlModel, Bitmap.Config config);

    ImHandler LJI(Looper looper, C503660JiL c503660JiL);

    boolean LJII();

    ViewModelProvider LJIIIIZZ(FragmentActivity fragmentActivity);

    ImHandler LJIIIZ(Looper looper);

    Triple<Integer, Integer, String> LJIIJ(IMUser iMUser);

    void LJIIL(ImageView imageView, String str, String str2, C904520ZTr c904520ZTr);

    void LJIILIIL(String str, String str2, InterfaceC2248051Cs4 interfaceC2248051Cs4);

    boolean LJIILJJIL();

    long LJIILL();

    String LJIILLIIL(String str);

    Gson LJIIZILJ();

    String getImageFilePath(String str);

    Pair<Long, Long> getMemoryStatus();

    Activity getTopActivity();

    void refreshBulletDebugInfo(Context context);
}
