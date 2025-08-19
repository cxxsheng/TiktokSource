package com.ss.android.ugc.aweme.poi.service;

import X.AbstractC20743315zY;
import X.C10XS;
import X.C1187910guQ;
import X.C1532590psM;
import X.C15LU;
import X.C1913900znN;
import X.C20545915La;
import X.C20739615yx;
import X.C207643167a;
import X.C403860Fll;
import X.InterfaceC1490310omA;
import X.InterfaceC1618660s7B;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.photodraweeview.transition.TransitionPhotoDraweeView;
import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.permission.BottomBar;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.poi.bean.InAppDialogStyle;
import com.ss.android.ugc.aweme.poi.bean.PreloadConfig;
import com.ss.android.ugc.aweme.poi.model.CollectTextConfig;
import com.ss.android.ugc.aweme.poi.model.GalleryPreviewParams;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiGrouponIndirectPoiInfo;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.nearby.card.NearbyPoiDCardBgDelegateView;
import com.ss.android.ugc.aweme.poi.screenshot.PoiScreenshotType;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.aweme.poi.POIModel;
import defpackage.h2;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public interface IPoiService {

    /* loaded from: classes30.dex */
    public interface LongClickListener {
        void LIZ(TransitionPhotoDraweeView transitionPhotoDraweeView, String str, File file, int i);
    }

    boolean LIZ(String str);

    void LIZIZ(String str);

    JSONObject LIZJ(String str);

    InterfaceC1618660s7B LIZLLL(Uri uri, String str, boolean z);

    Map<String, Object> LJ(Map<String, ? extends Object> map);

    String LJFF();

    void LJI(boolean z);

    boolean LJII(PoiScreenshotType poiScreenshotType);

    void LJIIIIZZ(int i, String str, Function1<? super String, Unit> function1);

    String LJIIIZ(String str);

    void LJIIJ(String str, String str2, String str3, HashMap<String, String> map, SharePackage sharePackage, Function1<? super SharePackage, Unit> function1);

    void LJIIJJI(View view, Aweme aweme, FeedParam feedParam, SimplePoiInfoStruct simplePoiInfoStruct, PoiStruct poiStruct, HashMap<String, String> map, ViewModel viewModel);

    int LJIIL();

    boolean LJIILIIL();

    void LJIILJJIL();

    boolean LJIILL(Aweme aweme);

    void LJIILLIIL(View view, SimplePoiInfoStruct simplePoiInfoStruct, Aweme aweme);

    void LJIIZILJ(Lego.Transaction transaction);

    void LJIJ(Uri uri, Object obj);

    Boolean LJIJI(String str);

    boolean LJIJJ();

    void LJIJJLI(String str, View view, Activity activity, Aweme aweme, String str2);

    boolean LJIL();

    void LJJ(Dialog dialog);

    void LJJI(String str);

    boolean LJJIFFI();

    ArrayList<Integer> LJJII();

    void LJJIII(boolean z);

    String LJJIIJ();

    Boolean LJJIIJZLJL();

    C20739615yx LJJIIZ(Aweme aweme, Context context, String str, FeedParam feedParam);

    boolean LJJIIZI(String str, HashMap<String, String> map);

    void LJJIJ(InterfaceC1490310omA interfaceC1490310omA);

    void LJJIJIIJI();

    Fragment LJJIJIIJIL(FragmentActivity fragmentActivity, PoiBundle poiBundle, C1913900znN c1913900znN, String str);

    boolean LJJIJIL();

    boolean LJJIJL(FeedParam feedParam, String str);

    JSONObject LJJIJLIJ(String str);

    void LJJIL();

    boolean LJJIZ(Aweme aweme, String str);

    List<Class<? extends IDLXBridgeMethod>> LJJJ();

    void LJJJI(InterfaceC1490310omA interfaceC1490310omA);

    boolean LJJJIL(Aweme aweme);

    void LJJJJ(String str);

    String LJJJJI(Context context, double d, double d2, int i, double d3, double d4, int i2);

    boolean LJJJJIZL(LocationResult locationResult, PoiStruct poiStruct);

    JSONObject LJJJJJ(Intent intent);

    String LJJJJJL(Aweme aweme, String str);

    void LJJJJL(Activity activity, Cert cert, String str, C15LU c15lu, C20545915La c20545915La, Boolean bool);

    void LJJJJLI();

    NearbyPoiDCardBgDelegateView LJJJJLL();

    void LJJJJZ(String str);

    PoiGrouponIndirectPoiInfo LJJJJZI(LocationResult locationResult, PoiStruct poiStruct);

    List<IBridgeMethod> LJJJLIIL(ContextProviderFactory contextProviderFactory);

    void LJJJLL();

    void LJJJLZIJ(Fragment fragment, String str);

    boolean LJJJZ(Aweme aweme, String str);

    boolean LJJL(Aweme aweme);

    boolean LJJLI(int i, String str);

    List<Object> LJJLIIIIJ(Function1<? super Context, ? extends Object> function1);

    SimplePoiInfoStruct LJJLIIIJ(PoiStruct poiStruct);

    String LJJLIIIJILLIZJL();

    Map<String, String> LJJLIIIJJI(Uri uri);

    boolean LJJLIIIJJIZ();

    boolean LJJLIIIJL(String str);

    String LJJLIIIJLJLI(QUIModuleBusinessScene qUIModuleBusinessScene, String str);

    boolean LJJLIIIJLLLLLLLZ(String str);

    JSONObject LJJLIIJ(Map<String, String> map);

    boolean LJJLIL();

    Uri LJJLJ(String str, Aweme aweme, String str2, String str3, Map<String, String> map, Map<String, String> map2, String str4, Boolean bool);

    String LJJLJLI(HashMap<String, String> map);

    boolean LJJLL();

    boolean LJJZ(String str);

    void LJJZZI(Context context, int i, List list);

    String LJJZZIII(Context context, double d, double d2, double d3, double d4);

    void LJL(List<? extends FollowFeed> list);

    void LJLI(RemoteImageView remoteImageView, PoiStruct poiStruct);

    void LJLIIIL(View view);

    boolean LJLIIL(Aweme aweme, String str, boolean z);

    void LJLIL(String str, boolean z);

    double LJLILLLLZI(double d, double d2, double d3, double d4);

    void LJLJI(LinkedHashMap linkedHashMap, POIModel pOIModel);

    boolean LJLJJI(String str);

    TemplateBundle LJLJJL(String str);

    String LJLJJLL(String str);

    void LJLJL();

    boolean LJLJLJ();

    h2 LJLJLLL();

    String LJLL(String str, PoiStruct poiStruct);

    HashMap<String, String> LJLLI(Aweme aweme);

    void LJLLILLLL(Fragment fragment, Bundle bundle);

    C1532590psM LJLLJ();

    void LJLLL();

    void LJLLLL(Fragment fragment, Map<String, ? extends Object> map, String str, boolean z);

    void LJLLLLLL(String str);

    void LJLZ(String str, String str2, HashMap map, AwemeSharePackage awemeSharePackage);

    boolean LJZ(PoiStruct poiStruct);

    void LJZI(String str, String str2, String str3, String str4);

    void LJZL(String str);

    boolean LL(InAppDialogStyle inAppDialogStyle);

    String LLD(Context context, PoiStruct poiStruct, LocationResult locationResult);

    void LLF(String str, boolean z, boolean z2);

    void LLFF(JSONObject jSONObject);

    PoiStruct LLFFF(Object obj);

    JSONObject LLFII(Aweme aweme);

    void LLFZ(int i, Context context, List list);

    void LLI(String str);

    void LLIFFJFJJ(Object obj, Aweme aweme, FeedParam feedParam, BulletContainerView bulletContainerView);

    boolean LLII(FragmentActivity fragmentActivity, PoiBundle poiBundle, C1913900znN c1913900znN, String str);

    boolean LLIIII(LocationResult locationResult, PoiStruct poiStruct);

    BottomBar LLIIIILZ(String str, TokenCert tokenCert, String str2, String str3);

    void LLIIIJ(Fragment fragment, String str);

    @Deprecated(message = "如果使用该方法，请联系@cassie.wang")
    void LLIIIL(Activity activity, TokenCert tokenCert, C1187910guQ c1187910guQ, C20545915La c20545915La);

    String LLIIIZ(String str);

    boolean LLIIJI(Object obj);

    boolean LLIIJLIL(Aweme aweme, String str, boolean z);

    void LLIIL(Aweme aweme, Map map, Integer num, HashMap map2);

    void LLIILII(Uri uri);

    String LLIILZL(View view, String str, String str2, Map map, boolean z);

    void LLIIZ(Aweme aweme);

    String LLIL();

    MutableLiveData<Boolean> LLILII();

    boolean LLILIL();

    Map<String, Object> LLILL(IESJsBridge iESJsBridge);

    void LLILLIZIL(int i, Aweme aweme, boolean z);

    boolean LLILLJJLI(AnchorType anchorType, Aweme aweme);

    boolean LLILLL(Aweme aweme);

    String LLILZ(Context context, PoiStruct poiStruct);

    String LLILZIL();

    boolean LLILZLL();

    boolean LLIZ();

    boolean LLIZLLLIL(Aweme aweme);

    String LLJ(String str, Aweme aweme, String str2, String str3, JSONObject jSONObject, String str4, Long l, Long l2, Boolean bool);

    void LLJI();

    C10XS LLJIJIL(Activity activity, AbstractC20743315zY abstractC20743315zY, PoiBundle poiBundle, CollectTextConfig collectTextConfig, Function1 function1);

    boolean LLJILJIL();

    void LLJILJILJ(int i, String str);

    boolean LLJILLL(Activity activity);

    String LLJJ(Context context, double d);

    C207643167a LLJJI(Aweme aweme, PoiStruct poiStruct, String str, LocationResult locationResult, boolean z);

    boolean LLJJIII(String str);

    void LLJJIJI(Activity activity, PreloadConfig preloadConfig, String str, String str2, boolean z, Map<String, ? extends Object> map);

    void LLJJIJIIJIL(NearbyLifeCardStruct nearbyLifeCardStruct);

    boolean LLJJIJIL(Bundle bundle, String str, String str2);

    void LLJJJ(Bundle bundle);

    void LLJJJIL(Aweme aweme, FeedParam feedParam, BulletContainerView bulletContainerView);

    C403860Fll LLJJJJ();

    void LLJJJJJIL(Aweme aweme, Map map, Integer num, JSONObject jSONObject);

    void galleryClickToPreview(Context context, GalleryPreviewParams galleryPreviewParams);

    String generateSession(HashMap<String, String> map);

    String getLivePoiId();

    String getLivePoiName();

    void onCubeInit();

    void resetPoiMemoryPoiDetailData();
}
