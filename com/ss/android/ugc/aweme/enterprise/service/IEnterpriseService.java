package com.ss.android.ugc.aweme.enterprise.service;

import X.C10QG;
import X.C10QJ;
import X.C10QM;
import X.C1350460l8b;
import X.C1554630qRu;
import X.C1919040zvf;
import X.C194847114w;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewStub;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.commerce.EnterpriseCommonToast;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingTabFragment;
import com.ss.android.ugc.aweme.enterprise.verifytag.EnterpriseVerifyTagModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public interface IEnterpriseService {
    boolean LIZ(User user, String str);

    boolean LIZIZ(User user);

    String LIZJ(User user);

    boolean LIZLLL(User user);

    boolean LJ(User user, String str);

    boolean LJFF(String str);

    boolean LJI(Context context, String str);

    void LJII(Context context, String str, String str2, HashMap<String, String> map);

    boolean LJIIIIZZ(User user);

    void LJIIIZ(String str);

    boolean LJIIJ(User user);

    C194847114w LJIIJJI(User user, boolean z);

    ServiceRatingTabFragment LJIIL(Aweme aweme);

    String LJIILIIL(String str, Map<String, String> map);

    boolean LJIILJJIL();

    C10QG LJIILL();

    boolean LJIILLIIL(Context context, User user, int i, Function0<Unit> function0);

    List<IBridgeMethod> LJIIZILJ(ContextProviderFactory contextProviderFactory);

    C10QM LJIJ();

    String LJIJI(int i, String str, JSONObject jSONObject);

    EnterpriseCommonToast LJIJJ();

    boolean LJIJJLI();

    void LJIL();

    boolean LJJ(int i);

    boolean LJJI();

    boolean LJJIFFI();

    C10QJ LJJII();

    boolean LJJIII();

    void LJJIIJ(int i, int i2);

    void LJJIIJZLJL(Context context, String str, C1554630qRu c1554630qRu);

    void LJJIIZ(Activity activity, List<? extends OfflineInfo.Phone> list, String str, String str2, String str3, HashMap<String, Object> map, BtmItem btmItem);

    DuxPopupNotice LJJIIZI(FragmentActivity fragmentActivity, User user);

    HashMap<String, String> LJJIJ(User user);

    void LJJIJIIJI(Context context, String str, C1554630qRu c1554630qRu);

    void LJJIJIIJIL();

    void LJJIJIL();

    boolean LJJIJL(int i);

    void LJJIJLIJ(String str);

    void LJJIL(Context context, int i, Bundle bundle, BtmItem btmItem);

    C1919040zvf LJJIZ(User user);

    void LJJJ(Activity activity, String str, String str2, String str3, String str4, JSONObject jSONObject, boolean z, boolean z2, Function1<? super String, Unit> function1, Function0<Unit> function0, String str5);

    String LJJJI(String str);

    void LJJJIL();

    void LJJJJ(Context context, String str, Function1<? super String, Unit> function1);

    void LJJJJI(Activity activity, List list, String str, HashMap map);

    void LJJJJIZL();

    C1350460l8b LJJJJJ(String str, String str2);

    EnterpriseVerifyTagModule LJJJJJL(ViewStub viewStub);

    void LJJJJL(DMTJsBridge dMTJsBridge, WeakReference<Context> weakReference);

    boolean LJJJJLI(int i);

    boolean isEnterpriseVerified(User user);

    boolean startAdsAppActivity(Context context, String str);
}
