package com.bytedance.android.livesdkapi.depend.model.broadcast;

import X.C1445180nbN;
import X.C2352311Gvq;
import X.InterfaceC1453760npD;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.HashMap;

/* loaded from: classes48.dex */
public interface ILivePreviewContainer {
    void LJJLJ(HashMap<String, String> map);

    void LLII(int i, Sticker sticker);

    void LLIIII(int i);

    InterfaceC1453760npD M8(boolean z);

    void bD(C1445180nbN c1445180nbN);

    Fragment getFragment();

    void i8(C2352311Gvq c2352311Gvq);

    void onHideFragment();

    void onShowFragment();

    void setBundle(Bundle bundle);
}
