package com.ss.android.ugc.aweme.feed.service;

import X.C01YG;
import X.C0CZG;
import X.C0JXV;
import X.C1003860c7Z;
import X.C1004420c8T;
import X.C1005610cAO;
import X.C15JE;
import X.C1BSY;
import X.C20015813Dd;
import X.C20332214aL;
import X.C20332314aM;
import X.C2244551CmQ;
import X.C823780WDd;
import X.C984160bbn;
import X.InterfaceC1001910c4Q;
import X.InterfaceC1003750c7O;
import X.InterfaceC1005780cAf;
import X.InterfaceC1005790cAg;
import X.InterfaceC1006670cC6;
import X.InterfaceC1178070geY;
import X.InterfaceC1489620ol3;
import X.InterfaceC1917900ztp;
import X.InterfaceC20545415Kv;
import X.InterfaceC20802916Lw;
import X.InterfaceC5831029a;
import X.InterfaceC979440bUB;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.struct.RSState;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.basic.component.MPFPoiSameCityComponent;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.BubbleAutoRefreshFeedInfo;
import com.ss.android.ugc.aweme.feed.struct.FeedShopPoiMessageStruct;
import com.ss.android.ugc.aweme.feed.struct.LifeMallMessageStruct;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.feed.utils.INearbyVideoMobHelper;
import com.ss.android.ugc.aweme.fence.NearbyFenceResponse;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.nearby.INearbyDataProvider;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.poi.bean.PoiSameCityActiveResponse;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.ugc.aweme.GuideSceneInfo;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public interface INearbyService {
    QIPresenter LIZ();

    void LIZJ(String str, Aweme aweme, int i);

    Map<String, String> LIZLLL();

    boolean LJ();

    String LJFF();

    Class<?> LJI();

    void LJII(Aweme aweme);

    Object LJIIIIZZ();

    boolean LJIIIZ(Aweme aweme);

    View LJIIJ(Activity activity);

    void LJIIJJI(String str);

    InterfaceC979440bUB LJIIL();

    void LJIILIIL(Activity activity, C0CZG c0czg, C15JE c15je);

    int LJIILJJIL(String str);

    C1004420c8T LJIILL(FragmentActivity fragmentActivity);

    LegoTask LJIILLIIL();

    boolean LJIIZILJ();

    void LJIJ(int i, String str, String str2);

    String LJIJI();

    void LJIJJ(RSState rSState, String str, Map<String, String> map);

    INearbyVideoMobHelper LJIJJLI();

    void LJIL(NearbyFenceResponse nearbyFenceResponse);

    void LJJ(NearbyPageType nearbyPageType, int i, BubbleAutoRefreshFeedInfo bubbleAutoRefreshFeedInfo);

    void LJJI(Aweme aweme, String str);

    void LJJIFFI(Aweme aweme, String str);

    Object LJJII();

    LegoTask LJJIII();

    boolean LJJIIJ(NearbyPageType nearbyPageType);

    String LJJIIJZLJL();

    void LJJIIZ(long j);

    LegoTask LJJIIZI();

    Map<String, String> LJJIJ(String str);

    Object LJJIJIIJI(NearbyPageType nearbyPageType, boolean z);

    boolean LJJIJIIJIL();

    View LJJIJIL(FragmentActivity fragmentActivity, Rect rect);

    boolean LJJIJL();

    int LJJIJLIJ(NearbyPageType nearbyPageType);

    boolean LJJIL();

    void LJJIZ();

    void LJJJ(String str);

    void LJJJI(String str, String str2, NearbySyncData nearbySyncData);

    int LJJJIL();

    void LJJJJ(String str);

    void LJJJJI(FragmentActivity fragmentActivity, String str, String str2, int i);

    void LJJJJIZL(String str, String str2, Map<String, String> map);

    InterfaceC1178070geY LJJJJJ(String str);

    void LJJJJJL(Context context);

    LegoTask LJJJJL();

    void LJJJJLI(String str);

    void LJJJJLL(String str, String str2, NearbyBubbleStruct nearbyBubbleStruct, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, NearbyPageType nearbyPageType);

    LegoRequest LJJJJZ(C2244551CmQ<?, ?> c2244551CmQ);

    void LJJJJZI();

    void LJJJLIIL(long j, boolean z, boolean z2);

    List<IInterceptor> LJJJLL();

    void LJJJLZIJ(Context context);

    void LJJJZ(String str);

    LegoTask LJJL(FragmentActivity fragmentActivity);

    long LJJLI(String str);

    boolean LJJLIIIIJ(Aweme aweme);

    boolean LJJLIIIJ(Fragment fragment);

    String LJJLIIIJILLIZJL(String str);

    InterfaceC1489620ol3 LJJLIIIJJI();

    boolean LJJLIIIJJIZ(Fragment fragment);

    void LJJLIIIJL(NearbySyncData nearbySyncData, String str);

    boolean LJJLIIIJLJLI();

    List<BaseComponent<? extends ViewModel>> LJJLIIIJLLLLLLLZ();

    void LJJLIIJ(FragmentActivity fragmentActivity, NearbyPageType nearbyPageType);

    void LJJLIL(String str, int i, Integer num, Integer num2, String str2, int i2);

    Dialog LJJLJ(Context context, LongPressDialogConfig longPressDialogConfig, List<C823780WDd> list);

    void LJJLJLI(int i, String str);

    long LJJLL(String str);

    boolean LJJZ(String str);

    boolean LJJZZI(Aweme aweme);

    List<Object> LJJZZIII(String str);

    boolean LJL(String str);

    void LJLI(String str);

    void LJLIIIL(NearbyPageType nearbyPageType, String str);

    int LJLIIL(String str);

    boolean LJLIL();

    boolean LJLILLLLZI();

    BaseComponent<? extends ViewModel> LJLJI();

    void LJLJJI(LifeNoticeStruct lifeNoticeStruct, NearbySyncData nearbySyncData);

    String LJLJJL(NearbyPageType nearbyPageType);

    void LJLJJLL(InterfaceC1003750c7O interfaceC1003750c7O);

    boolean LJLJL();

    void LJLJLJ(List<String> list);

    AbsGlobalNitaView LJLJLLL();

    void LJLL(C1005610cAO c1005610cAO);

    void LJLLI(LifecycleOwner lifecycleOwner, Observer<NearbyFeedStyle> observer);

    void LJLLILLLL(String str);

    void LJLLJ(Map<String, String> map, Function1<? super C01YG, Unit> function1);

    void LJLLL(NearbyPageType nearbyPageType);

    Map LJLLLL(Aweme aweme, String str, String str2);

    NearbyFragmentType LJLLLLLL(String str);

    LegoTask LJLZ();

    void LJZ();

    LegoTask LJZI();

    InterfaceC1178070geY LJZL(String str, InterfaceC1001910c4Q interfaceC1001910c4Q);

    void LL(FragmentActivity fragmentActivity);

    void LLD(NearbySyncData nearbySyncData, String str);

    void LLF(int i, NearbyPageType nearbyPageType);

    long LLFF();

    boolean LLFFF();

    LegoTask LLFII();

    void LLFZ(SmartImageView smartImageView, String str, String str2);

    void LLI(String str);

    void LLIFFJFJJ(String str);

    void LLII();

    boolean LLIIII();

    int LLIIIILZ();

    boolean LLIIIJ(Aweme aweme, String str);

    void LLIIIL(C1005610cAO c1005610cAO);

    void LLIIIZ();

    void LLIIJI(C20332214aL c20332214aL);

    void LLIIJLIL(Activity activity, Intent intent);

    boolean LLIIL(Aweme aweme, String str);

    InterfaceC5831029a LLIILII();

    boolean LLIILZL(Aweme aweme);

    void LLIIZ(NearbyPageType nearbyPageType);

    void LLIL(String str, Aweme aweme, int i);

    boolean LLILII(Aweme aweme);

    void LLILIL(boolean z, String str, Aweme aweme, Integer num, boolean z2);

    C20015813Dd LLILL();

    Map LLILLIZIL(NearbyPageType nearbyPageType, String str);

    AbsGlobalNitaView LLILLJJLI();

    void LLILLL(Activity activity);

    boolean LLILZ();

    boolean LLILZIL(int i, String str);

    void LLILZLL(InterfaceC1005790cAg<FeedShopPoiMessageStruct> interfaceC1005790cAg);

    InterfaceC20802916Lw LLIZ();

    void LLIZLLLIL(InterfaceC1005790cAg<LifeMallMessageStruct> interfaceC1005790cAg);

    void LLJ(int i, String str, String str2, boolean z);

    void LLJI(byte[] bArr, NearbySyncData nearbySyncData);

    NearbyFragmentType LLJIJIL();

    C0JXV LLJILJIL();

    String LLJILJILJ();

    Fragment LLJILLL();

    boolean LLJJ(Fragment fragment);

    NearbyFragmentType LLJJI(NearbyPageType nearbyPageType);

    int LLJJIII(Aweme aweme);

    List<IBridgeMethod> LLJJIJI(ContextProviderFactory contextProviderFactory);

    boolean LLJJIJIIJIL(Fragment fragment);

    void LLJJIJIL(String str, boolean z);

    void LLJJJ(InterfaceC1005790cAg<FeedShopPoiMessageStruct> interfaceC1005790cAg);

    void LLJJJIL(long j, String str, boolean z);

    boolean LLJJJJ();

    String LLJJJJJIL(String str);

    LegoTask LLJJJJLIIL();

    void LLJJL(String str);

    C2244551CmQ LLJJLIIIJLLLLLLLZ(MPFPoiSameCityComponent mPFPoiSameCityComponent);

    List<LegoTask> LLJL();

    boolean LLJLIL();

    void LLJLILLLLZIIL(LocationResult locationResult);

    InterfaceC1917900ztp LLJLL();

    boolean LLJLLIL(String str);

    void LLJLLL(int i, FragmentActivity fragmentActivity, Aweme aweme, String str, String str2);

    boolean LLJZ(Fragment fragment);

    InterfaceC1005780cAf LLJZIJLIL();

    void LLL(InterfaceC1005790cAg<LifeMallMessageStruct> interfaceC1005790cAg);

    void LLLF(Context context, int i, String str, String str2);

    C1003860c7Z LLLFF(NearbyPageType nearbyPageType);

    boolean LLLFFI();

    int LLLFZ(Aweme aweme);

    Fragment LLLI();

    void LLLII(Aweme aweme, String str, String str2);

    boolean LLLIIII();

    JSONObject LLLIIIIL(Aweme aweme, String str);

    void LLLIIIL(C20332314aM c20332314aM);

    List<BaseComponent<? extends ViewModel>> LLLIIL();

    void LLLIILIL(Context context, String str);

    Map<String, String> LLLIL();

    Object LLLILZ();

    boolean LLLILZJ();

    void LLLILZLLLI(String str);

    void LLLIZZ();

    void LLLJ(String str);

    boolean LLLJIL();

    void LLLJL();

    InterfaceC20545415Kv LLLL(String str);

    void LLLLII(C984160bbn c984160bbn);

    boolean LLLLIIIILLL(Aweme aweme);

    void LLLLIIL();

    void LLLLIILL();

    void LLLLIILLL(FragmentActivity fragmentActivity, String str);

    boolean LLLLIL(Fragment fragment, NearbyPageType nearbyPageType);

    LegoTask LLLLILI();

    boolean LLLLJ();

    C1BSY LLLLJI();

    void LLLLL(Context context);

    LegoTask LLLLLIL();

    InterfaceC1006670cC6 LLLLLILLIL();

    void LLLLLJIL(int i, String str, String str2);

    void LLLLLJLJLL(int i, String str);

    void LLLLLL(PoiSameCityActiveResponse poiSameCityActiveResponse);

    String LLLLLLIL();

    void LLLLLLJ(GuideSceneInfo guideSceneInfo);

    void LLLLLLL(NearbyBubbleStruct nearbyBubbleStruct);

    String LLLLLLLLL();

    boolean LLLLLLLLLL();

    void LLLLLLLZIL(String str, String str2, NearbySyncData nearbySyncData);

    void LLLLLLZ(NearbyFeedStyle nearbyFeedStyle);

    String getCurrentCityCode();

    List<Object> getLynxBehaviors();

    INearbyDataProvider getNearbyDataProvider();

    long getPollingInterval();

    boolean z7();
}
