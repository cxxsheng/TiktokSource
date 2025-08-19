package kotlin.jvm.internal;

import O.O;
import X.AbstractC1673700tXx;
import X.AbstractC535490Ksa;
import X.AbstractRunnableC1494860otV;
import X.C1355210lGG;
import X.C146D;
import X.C1542390q8A;
import X.InterfaceC1673490tXc;
import X.InterfaceC535500Ksb;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchResult;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.feed.ad3dvideo.IAdFeed3dVideoService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CommerceConfigData;
import com.ss.android.ugc.aweme.feed.model.ConfigDataLikeEgg;
import com.ss.android.ugc.aweme.feed.model.LynxResourcePreload;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class AFLambdaS444S0000000_31 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(5);
    public final int $t;

    public static AFLambdaS444S0000000_31 get$arr$(int i) {
        AFLambdaS444S0000000_31 aFLambdaS444S0000000_31 = (AFLambdaS444S0000000_31) arr$.get(i);
        if (aFLambdaS444S0000000_31 != null) {
            return aFLambdaS444S0000000_31;
        }
        arr$.compareAndSet(i, null, new AFLambdaS444S0000000_31(i));
        return (AFLambdaS444S0000000_31) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS444S0000000_31(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS444S0000000_31 aFLambdaS444S0000000_31, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((DMTJsBridge.BridgeAccess) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS444S0000000_31 aFLambdaS444S0000000_31, Object obj, Object obj2) {
        return Integer.valueOf(((AbstractRunnableC1494860otV) obj).b - ((AbstractRunnableC1494860otV) obj2).b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS444S0000000_31 aFLambdaS444S0000000_31, Object obj, Object obj2) {
        PrefetchResult v = (PrefetchResult) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(v, "v");
        return Boolean.valueOf(v.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS444S0000000_31 aFLambdaS444S0000000_31, Object obj, Object obj2) {
        AbstractC535490Ksa abstractC535490Ksa;
        View v = (View) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        if (C1355210lGG.LIZ(str)) {
            InterfaceC535500Ksb interfaceC535500Ksb = C1542390q8A.LIZ.LIZ().LIZLLL;
            if ((interfaceC535500Ksb instanceof AbstractC535490Ksa) && (abstractC535490Ksa = (AbstractC535490Ksa) interfaceC535500Ksb) != null) {
                if (str == null) {
                    str = "";
                }
                abstractC535490Ksa.LIZ(v, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS444S0000000_31 aFLambdaS444S0000000_31, Object obj, Object obj2) {
        Aweme aweme;
        final C146D provider = (C146D) obj;
        final InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(provider.getAweme());
        if ((awemeRawAdLIZIZ == null || awemeRawAdLIZIZ.getLynxResourcePreload() == null) && ((aweme = provider.getAweme()) == null || aweme.getCommerceConfigDataList() == null)) {
            return null;
        }
        return new AbstractC1673700tXx(provider, lokiProvider) { // from class: X.0qvs
            @Override // X.AbstractC1673700tXx
            public final boolean LJJLIIIJJIZ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                return true;
            }

            public final String LJJLIIIJLLLLLLLZ() {
                Context context;
                Aweme aweme2;
                C146D c146d = this.a;
                if (c146d != null && (context = c146d.getContext()) != null) {
                    C146D c146d2 = this.a;
                    if (c146d2 != null) {
                        aweme2 = c146d2.getAweme();
                    } else {
                        aweme2 = null;
                    }
                    if (CommonAdDataBaseUtils.LJJJ(aweme2)) {
                        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath();
                        Intrinsics.checkNotNull(absolutePath);
                        return absolutePath;
                    }
                    String absolutePath2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath();
                    Intrinsics.checkNotNull(absolutePath2);
                    return absolutePath2;
                }
                return "";
            }

            @Override // X.AbstractC1673700tXx
            public final void LJJLIIIJJI(InterfaceC21510018zv lokiComponent) throws JSONException {
                LynxResourcePreload lynxResourcePreload;
                List<UrlModel> alphaVideoUrls;
                List<? extends UrlModel> resourceUrls;
                String strLIZLLL;
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Aweme aweme2 = this.a.getAweme();
                if (aweme2 != null) {
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                    if (awemeRawAdLIZIZ2 != null) {
                        lynxResourcePreload = awemeRawAdLIZIZ2.getLynxResourcePreload();
                    } else {
                        lynxResourcePreload = null;
                    }
                    JSONArray jSONArray = new JSONArray();
                    if (lynxResourcePreload != null) {
                        List<UrlModel> alphaVideoUrls2 = lynxResourcePreload.getAlphaVideoUrls();
                        if (alphaVideoUrls2 != null) {
                            for (UrlModel urlModel : alphaVideoUrls2) {
                                IAdFeed3dVideoService.LIZ.getClass();
                                IAdFeed3dVideoService iAdFeed3dVideoServiceLIZ = IAdFeed3dVideoService.Companion.LIZ();
                                if (iAdFeed3dVideoServiceLIZ != null && (strLIZLLL = iAdFeed3dVideoServiceLIZ.LIZLLL(urlModel.getUrlList())) != null && new File(strLIZLLL).exists()) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("uri", urlModel.getUri());
                                    jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strLIZLLL);
                                    jSONArray.put(jSONObject);
                                }
                            }
                        }
                        List<UrlModel> resourceUrls2 = lynxResourcePreload.getResourceUrls();
                        if (resourceUrls2 != null) {
                            for (UrlModel urlModel2 : resourceUrls2) {
                                StringBuilder sb = new StringBuilder();
                                sb.append(LJJLIIIJLLLLLLLZ());
                                sb.append("/transition/image/");
                                String uri = urlModel2.getUri();
                                if (uri == null) {
                                    uri = aweme2.getAid();
                                }
                                sb.append(uri);
                                String string = sb.toString();
                                if (new File(string).exists() && string != null) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("uri", urlModel2.getUri());
                                    jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, string);
                                    jSONArray.put(jSONObject2);
                                }
                            }
                        }
                    }
                    try {
                        List<CommerceConfigData> commerceConfigDataList = aweme2.getCommerceConfigDataList();
                        if (commerceConfigDataList != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj3 : commerceConfigDataList) {
                                if (((CommerceConfigData) obj3).getType() == 25) {
                                    arrayList.add(obj3);
                                }
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                String data = ((CommerceConfigData) it.next()).getData();
                                if (data != null) {
                                    ConfigDataLikeEgg configDataLikeEgg = (ConfigDataLikeEgg) GsonUtil.fromJson(data, ConfigDataLikeEgg.class);
                                    LynxResourcePreload lynxResourcePreload2 = configDataLikeEgg.getLynxResourcePreload();
                                    if (lynxResourcePreload2 != null) {
                                        alphaVideoUrls = lynxResourcePreload2.getAlphaVideoUrls();
                                    } else {
                                        alphaVideoUrls = null;
                                    }
                                    LJJLIIIJL(alphaVideoUrls, jSONArray);
                                    LynxResourcePreload lynxResourcePreload3 = configDataLikeEgg.getLynxResourcePreload();
                                    if (lynxResourcePreload3 != null) {
                                        resourceUrls = lynxResourcePreload3.getResourceUrls();
                                    } else {
                                        resourceUrls = null;
                                    }
                                    LJJLIIIJLJLI(resourceUrls, jSONArray, aweme2.getAid());
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.con2.ResourcePreloadSubLokiController", "getPreloadResourcePaths", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (jSONArray.length() != 0) {
                        AdALogHelper.LIZIZ("BaseAdFeedComponent", "向loki的globalProps中加入的路径: " + jSONArray);
                        lokiComponent.setGlobalProps(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("preload_resource", jSONArray)));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider, lokiProvider);
                Intrinsics.checkNotNullParameter(provider, "provider");
                Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
            }

            public static void LJJLIIIJL(List list, JSONArray jSONArray) throws JSONException {
                String strLIZLLL;
                if (list != null) {
                    try {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            UrlModel urlModel = (UrlModel) it.next();
                            IAdFeed3dVideoService.LIZ.getClass();
                            IAdFeed3dVideoService iAdFeed3dVideoServiceLIZ = IAdFeed3dVideoService.Companion.LIZ();
                            if (iAdFeed3dVideoServiceLIZ != null && (strLIZLLL = iAdFeed3dVideoServiceLIZ.LIZLLL(urlModel.getUrlList())) != null && new File(strLIZLLL).exists()) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("uri", urlModel.getUri());
                                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strLIZLLL);
                                jSONArray.put(jSONObject);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.con2.ResourcePreloadSubLokiController", "addAlphaVideoUrlsData", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }

            public final void LJJLIIIJLJLI(List<? extends UrlModel> list, JSONArray jSONArray, String str) throws JSONException {
                if (list != null) {
                    try {
                        for (UrlModel urlModel : list) {
                            new StringBuilder();
                            String strLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
                            String uri = urlModel.getUri();
                            if (uri == null) {
                                uri = str;
                            }
                            String strC = O.C(strLJJLIIIJLLLLLLLZ, "/transition/image/", uri);
                            if (new File(strC).exists() && strC != null) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("uri", urlModel.getUri());
                                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strC);
                                jSONArray.put(jSONObject);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.con2.ResourcePreloadSubLokiController", "addResourceUrlsData", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        };
    }
}
