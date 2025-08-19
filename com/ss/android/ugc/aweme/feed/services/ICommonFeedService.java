package com.ss.android.ugc.aweme.feed.services;

import X.C0V3D;
import X.C1316900kGT;
import X.C1671020tTd;
import X.C19889912lC;
import X.C672002d1;
import X.C888003Sh;
import X.C897803Wb;
import X.C967250bAW;
import X.InterfaceC1690550tz8;
import Y.AObjectS27S0301000_19;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.cache.unconsumed.FirstUnreadCacheService;
import com.ss.android.ugc.aweme.feed.cache.unconsumed.UnConsumedFeedCacheService;
import com.ss.android.ugc.aweme.feed.cache.unconsumed.UnConsumedFeedListCacheService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.score.RecommendFeedQualityServiceImpl;
import com.ss.android.ugc.aweme.feed.widget.CollectionSuccessSnackBarManager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;

/* loaded from: classes40.dex */
public interface ICommonFeedService {
    C888003Sh LIZ();

    List<UrlModel> LIZIZ(Aweme aweme);

    void LIZJ(Observer<C0V3D> observer);

    RecommendFeedQualityServiceImpl LIZLLL();

    C897803Wb LJ();

    void LJFF(InterfaceC1690550tz8 interfaceC1690550tz8);

    UnConsumedFeedCacheService LJI();

    void LJII(int i, long j, String str, String str2, String str3);

    long LJIIIIZZ(Aweme aweme);

    UnConsumedFeedListCacheService LJIIIZ();

    CollectionSuccessSnackBarManager LJIIJ();

    void LJIIJJI();

    void LJIIL();

    C19889912lC LJIILIIL();

    void LJIILJJIL(FragmentActivity fragmentActivity, AObjectS27S0301000_19 aObjectS27S0301000_19);

    FirstUnreadCacheService LJIILL();

    void LJIILLIIL();

    float LJIIZILJ(Activity activity);

    C1316900kGT LJIJ();

    MutableLiveData LJIJJ();

    void LJIJJLI(Activity activity, QModel qModel, Aweme aweme, Object obj, String str, boolean z);

    void LJIL(InterfaceC1690550tz8 interfaceC1690550tz8);

    void LJJ();

    C967250bAW LJJI();

    CharSequence LJJIFFI(CharSequence charSequence, Aweme aweme, Context context, boolean z);

    void LJJII();

    void LJJIII(C0V3D c0v3d);

    boolean LJJIIJ(FragmentActivity fragmentActivity, String str, String str2);

    void LJJIIJZLJL(C1671020tTd c1671020tTd);

    void LJJIIZ();

    String LJJIIZI(String str, String str2, String str3, String str4, String str5, List list);

    boolean LJJIJ(Aweme aweme);

    void LJJIJIIJI();

    void LJJIJIIJIL(Context context, LongPressDialogConfig longPressDialogConfig);

    void LJJIJIL();

    boolean LJJIJL(String str);

    C672002d1 LJJIJLIJ();

    void LJJIL();

    int LJJIZ(Aweme aweme);

    void exitGuestMode();

    Object tryGetCurVideoItemParams(FragmentActivity fragmentActivity);
}
