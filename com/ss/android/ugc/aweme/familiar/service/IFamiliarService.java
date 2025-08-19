package com.ss.android.ugc.aweme.familiar.service;

import X.AnonymousClass1190;
import X.C0W5Y;
import X.C19362110iG;
import X.C540060Kzx;
import X.InterfaceC1256900ihh;
import X.InterfaceC1678410tfY;
import X.InterfaceC19335410dx;
import X.InterfaceC19375910kU;
import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.router.interceptor.IInterceptor;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.util.List;

/* loaded from: classes44.dex */
public interface IFamiliarService {
    void LIZ(SocialFamiliarSettingData socialFamiliarSettingData);

    List<BaseComponent<ViewModel>> LIZIZ();

    List<BaseComponent<ViewModel>> LIZJ();

    void LIZLLL(GsonBuilder gsonBuilder);

    List<BaseComponent<ViewModel>> LJ();

    List<IInterceptor> LJFF();

    boolean LJI(Aweme aweme, String str);

    InterfaceC19375910kU LJII(C19362110iG c19362110iG);

    void LJIIIIZZ();

    int[] LJIIIZ(Bitmap bitmap, boolean z);

    C0W5Y LJIIJ();

    InterfaceC1678410tfY LJIIJJI();

    void LJIIL();

    InterfaceC1256900ihh LJIILIIL();

    int LJIILJJIL(Bitmap bitmap, Rect rect, boolean z);

    InterfaceC19335410dx LJIILL();

    AnonymousClass1190 LJIILLIIL();

    BottomSheetDialog LJIIZILJ(C540060Kzx c540060Kzx);

    Object getPushSettingCallback();

    void preloadView(FragmentActivity fragmentActivity);
}
