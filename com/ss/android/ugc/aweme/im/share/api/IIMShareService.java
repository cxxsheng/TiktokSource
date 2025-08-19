package com.ss.android.ugc.aweme.im.share.api;

import X.AbstractC391050FEu;
import X.C1082370eAC;
import X.C1840530xt2;
import X.C1846430y2Y;
import X.C1849180y6z;
import X.InterfaceC1066480dkZ;
import X.InterfaceC1066490dka;
import X.InterfaceC1070230dqc;
import X.InterfaceC1082490eAO;
import X.InterfaceC1090110eMg;
import X.InterfaceC498090JYm;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public interface IIMShareService {
    String LIZ(DmtTextView dmtTextView, String str, String str2, Context context);

    String LIZIZ(SharePackage sharePackage);

    InterfaceC1070230dqc LIZJ(String str, ViewGroup viewGroup, SharePackage sharePackage, Boolean bool, Boolean bool2);

    InterfaceC1066480dkZ LIZLLL(C1849180y6z c1849180y6z);

    View LJ(MutableLiveData<Boolean> mutableLiveData, MutableLiveData<Pair<String, List<IMContact>>> mutableLiveData2, C1840530xt2 c1840530xt2);

    InterfaceC1082490eAO LJFF(C1082370eAC c1082370eAC);

    void LJI();

    InterfaceC1090110eMg LJII(C1846430y2Y c1846430y2Y);

    Context LJIIIIZZ(Context context);

    void LJIIIZ(boolean z);

    void LJIIJ(SharePackage sharePackage);

    void LJIIJJI(List<? extends IMContact> list);

    InterfaceC1066490dka LJIIL();

    InterfaceC498090JYm LJIILIIL(int i, String str);

    void LJIILJJIL(String str, Function1<? super List<? extends IMContact>, Unit> function1);

    void LJIILL(String str, SharePackage sharePackage, Aweme aweme, Long l, boolean z);

    void addExternalDataSource(List<? extends AbstractC391050FEu> list);

    IMContact getSharePanelFlowContact();

    void removeExternalDataSource(List<String> list);
}
