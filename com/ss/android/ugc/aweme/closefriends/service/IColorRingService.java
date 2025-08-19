package com.ss.android.ugc.aweme.closefriends.service;

import X.C1760210vnU;
import X.C1788930wXo;
import X.C967290bAa;
import X.C967300bAb;
import X.InterfaceC1406230maY;
import X.InterfaceC1759500vmL;
import X.InterfaceC1788980wXt;
import X.InterfaceC1853100yDJ;
import android.view.ViewStub;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene;
import com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import java.util.List;

/* loaded from: classes31.dex */
public interface IColorRingService {
    int LIZ(String str);

    InterfaceC1759500vmL LIZIZ(ViewStub viewStub, boolean z, int i, boolean z2);

    void LIZJ(InterfaceC1788980wXt interfaceC1788980wXt);

    void LIZLLL(String str, String str2);

    void LJ(List<C967300bAb> list, C967290bAa c967290bAa);

    boolean LJFF(String str);

    PublishCallback LJI();

    void LJII(String str);

    boolean LJIIIIZZ();

    void LJIIIZ(String str, String str2);

    int LJIIJ(ColorRingScene colorRingScene, SkylightColorRingInfo skylightColorRingInfo);

    void LJIIJJI();

    InterfaceC1853100yDJ LJIIL(LifecycleOwner lifecycleOwner, ColorRingScene colorRingScene);

    C1760210vnU LJIILIIL(String str);

    void LJIILJJIL(InterfaceC1788980wXt interfaceC1788980wXt);

    C1760210vnU LJIILL(String str);

    List<C1788930wXo> LJIILLIIL();

    String LJIIZILJ();

    InterfaceC1406230maY getMobService();
}
