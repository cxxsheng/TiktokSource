package com.bytedance.ies.ugc.aweme.photos.service;

import X.C1659230tAc;
import X.C1664870tJi;
import X.C1664940tJp;
import X.InterfaceC1664930tJo;
import android.graphics.Bitmap;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;

/* loaded from: classes28.dex */
public interface IPhotoColorService {
    boolean LIZ(C1664940tJp c1664940tJp, String str, C1664870tJi c1664870tJi, InterfaceC1664930tJo interfaceC1664930tJo);

    C1659230tAc LIZIZ(Aweme aweme, String str);

    C1659230tAc LIZJ(Aweme aweme, Integer num);

    void LIZLLL(View view, C1659230tAc c1659230tAc);

    int LJ(float f, int i, int i2);

    void LJFF(Aweme aweme, Integer num);

    boolean LJI(Bitmap bitmap, String str, C1664870tJi c1664870tJi, InterfaceC1664930tJo interfaceC1664930tJo);

    boolean LJII(C1664870tJi c1664870tJi);

    boolean LJIIIIZZ(CommonHorizonParams commonHorizonParams);
}
