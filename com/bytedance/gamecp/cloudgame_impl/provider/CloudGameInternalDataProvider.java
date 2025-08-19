package com.bytedance.gamecp.cloudgame_impl.provider;

import X.AnonymousClass1258;
import X.C0X5B;
import X.C124Y;
import X.C124Z;
import X.C129V;
import X.C12BW;
import X.C19613511hi;
import X.C197372123z;
import X.InterfaceC197421125w;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.BootConfigResponse;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CloudGameInternalDataProvider implements C129V, C12BW {
    public static final C19613511hi U;
    public static final /* synthetic */ KProperty<Object>[] V;
    public static String W;

    /* renamed from: X, reason: collision with root package name */
    public static String f7542X;
    public final C124Y A;
    public final C124Y B;
    public final C124Z C;
    public final C124Z D;
    public final C124Y E;
    public final C124Y F;
    public final C124Y G;
    public final C124Y H;
    public final C124Y I;

    /* renamed from: J, reason: collision with root package name */
    public final C124Y f7543J;
    public final C124Y K;
    public final C124Y L;
    public final C124Y M;
    public final C124Y N;

    /* renamed from: O, reason: collision with root package name */
    public final C124Y f7544O;
    public final C124Y P;
    public final C124Y Q;
    public final C124Y R;
    public final C124Y S;
    public final C124Y T;
    public CloudGameStartParam b;
    public BootConfigResponse c;
    public AnonymousClass1258 d;
    public final C124Y f;
    public final C124Y g;
    public final C124Y h;
    public final C124Y i;
    public final C124Y j;
    public final C124Y k;
    public final C124Y l;

    /* renamed from: m, reason: collision with root package name */
    public final C124Y f7545m;
    public final C124Y n;
    public final C124Y o;
    public final C124Y p;
    public final C124Y q;
    public final C124Y r;
    public final C124Y s;

    /* renamed from: t, reason: collision with root package name */
    public final C124Y f7546t;
    public final C124Y u;
    public final C124Y v;
    public final C124Y w;
    public final C124Y x;
    public final C124Y y;
    public final C124Y z;
    public final /* synthetic */ C0X5B a = new C0X5B();
    public final C124Y e = new C124Y(new ALambdaS870S0100000_39(this, 287), AFLambdaS337S0000000_39.get$arr$(248), true);

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.a.autoDispose(disposable);
    }

    @Override // X.C129V
    public final void onRemove() {
    }

    public final String LIZIZ() {
        return (String) this.F.LIZ(this, V[30]);
    }

    public final String LIZJ() {
        return (String) this.M.LIZ(this, V[37]);
    }

    public final Integer LIZLLL() {
        return (Integer) this.P.LIZ(this, V[40]);
    }

    public final String LJFF() {
        return (String) this.H.LIZ(this, V[32]);
    }

    public final String LJI() {
        return (String) this.g.LIZ(this, V[3]);
    }

    public final String LJII() {
        return (String) this.I.LIZ(this, V[33]);
    }

    public final String LJIIIIZZ() {
        return (String) this.x.LIZ(this, V[22]);
    }

    public final String LJIIIZ() {
        return (String) this.e.LIZ(this, V[0]);
    }

    public final String LJIIJ() {
        return (String) this.h.LIZ(this, V[5]);
    }

    public final Integer LJIIJJI() {
        return (Integer) this.T.LIZ(this, V[44]);
    }

    public final Integer LJIIL() {
        return (Integer) this.S.LIZ(this, V[43]);
    }

    public final String LJIILIIL() {
        return (String) this.E.LIZ(this, V[29]);
    }

    public final Integer LJIILJJIL() {
        return (Integer) this.f.LIZ(this, V[2]);
    }

    public final String LJIILL() {
        return (String) this.f7543J.LIZ(this, V[34]);
    }

    public final String LJIILLIIL() {
        return (String) this.f7546t.LIZ(this, V[18]);
    }

    public final String LJIIZILJ() {
        return (String) this.l.LIZ(this, V[10]);
    }

    public final Integer LJIJ() {
        return (Integer) this.Q.LIZ(this, V[41]);
    }

    public final String LJIJI() {
        return (String) this.i.LIZ(this, V[6]);
    }

    public final String LJIJJ() {
        return (String) this.u.LIZ(this, V[19]);
    }

    public final Integer LJIL() {
        return (Integer) this.G.LIZ(this, V[31]);
    }

    public final String LJJ() {
        return (String) this.f7544O.LIZ(this, V[39]);
    }

    public final String LJ() throws JSONException {
        long jLongValue;
        Long longOrNull;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_ad", LJIL());
            jSONObject.put("ad_id", LIZIZ());
            jSONObject.put("ad_source_type", LIZLLL());
            jSONObject.put("stock_type", LJIJ());
            jSONObject.put("original_system_origin", LJIIL());
            jSONObject.put("if_dou", LJIIJJI());
            C124Y c124y = this.K;
            KProperty<?>[] kPropertyArr = V;
            jSONObject.put("ad_tag", c124y.LIZ(this, kPropertyArr[35]));
            String strLJII = LJII();
            if (strLJII != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJII)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            jSONObject.put("creative_id", jLongValue);
            jSONObject.put("click_track_url_list", this.N.LIZ(this, kPropertyArr[38]));
            jSONObject.put("log_extra", LIZJ());
            jSONObject.put("download_url", this.L.LIZ(this, kPropertyArr[36]));
            jSONObject.put("cg_business_enter_from", LJIIIZ());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.pro4.clo88", "gadtra19ex", "org/json/JSONException", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "enterFrom", "getEnterFrom()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "gpEnterFrom", "getGpEnterFrom()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "promoteScene", "getPromoteScene()Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "cloudGameId", "getCloudGameId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "cloudGameIcon", "getCloudGameIcon()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "gameName", "getGameName()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "unifiedGameId", "getUnifiedGameId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "cgGameId", "getCgGameId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "gamePackageName", "getGamePackageName()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "initLogId", "getInitLogId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "startType", "getStartType()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "accessMode", "getAccessMode()Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "tradeMode", "getTradeMode()Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "expectFps", "getExpectFps()Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "expectResolution", "getExpectResolution()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "clientKey", "getClientKey()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "isTxGame", "isTxGame()Ljava/lang/Boolean;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "isFreeGame", "isFreeGame()Ljava/lang/Boolean;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "roomId", "getRoomId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "videoId", "getVideoId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "anchorId", "getAnchorId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "authorId", "getAuthorId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "creatorId", "getCreatorId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl23);
        PropertyReference1Impl propertyReference1Impl24 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "userId", "getUserId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl24);
        PropertyReference1Impl propertyReference1Impl25 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "bizMode", "getBizMode()Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl25);
        PropertyReference1Impl propertyReference1Impl26 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "clickIdNature", "getClickIdNature()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl26);
        PropertyReference1Impl propertyReference1Impl27 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "isNewLaunch", "isNewLaunch()Ljava/lang/Boolean;", 0);
        Reflection.property1(propertyReference1Impl27);
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CloudGameInternalDataProvider.class, "sdkOpenId", "getSdkOpenId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(CloudGameInternalDataProvider.class, "passportUid", "getPassportUid()Ljava/lang/Long;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl28 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "promoteInstanceId", "getPromoteInstanceId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl28);
        PropertyReference1Impl propertyReference1Impl29 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "adId", "getAdId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl29);
        PropertyReference1Impl propertyReference1Impl30 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "isAds", "isAds()Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl30);
        PropertyReference1Impl propertyReference1Impl31 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "clickId", "getClickId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl31);
        PropertyReference1Impl propertyReference1Impl32 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "creativeId", "getCreativeId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl32);
        PropertyReference1Impl propertyReference1Impl33 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "requestId", "getRequestId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl33);
        PropertyReference1Impl propertyReference1Impl34 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "adTag", "getAdTag()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl34);
        PropertyReference1Impl propertyReference1Impl35 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "adDownloadUrl", "getAdDownloadUrl()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl35);
        PropertyReference1Impl propertyReference1Impl36 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "adLogExtra", "getAdLogExtra()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl36);
        PropertyReference1Impl propertyReference1Impl37 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "adClickTrackUrlList", "getAdClickTrackUrlList()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl37);
        PropertyReference1Impl propertyReference1Impl38 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "isOtherChannel", "isOtherChannel()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl38);
        PropertyReference1Impl propertyReference1Impl39 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "adSourceType", "getAdSourceType()Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl39);
        PropertyReference1Impl propertyReference1Impl40 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "stockType", "getStockType()Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl40);
        PropertyReference1Impl propertyReference1Impl41 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "isFromAd", "isFromAd()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl41);
        PropertyReference1Impl propertyReference1Impl42 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "originalSystemOrigin", "getOriginalSystemOrigin()Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl42);
        PropertyReference1Impl propertyReference1Impl43 = new PropertyReference1Impl(CloudGameInternalDataProvider.class, "ifDou", "getIfDou()Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl43);
        V = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23, propertyReference1Impl24, propertyReference1Impl25, propertyReference1Impl26, propertyReference1Impl27, mutablePropertyReference1Impl, mutablePropertyReference1Impl2, propertyReference1Impl28, propertyReference1Impl29, propertyReference1Impl30, propertyReference1Impl31, propertyReference1Impl32, propertyReference1Impl33, propertyReference1Impl34, propertyReference1Impl35, propertyReference1Impl36, propertyReference1Impl37, propertyReference1Impl38, propertyReference1Impl39, propertyReference1Impl40, propertyReference1Impl41, propertyReference1Impl42, propertyReference1Impl43};
        U = new C19613511hi();
    }

    public CloudGameInternalDataProvider() {
        C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 292), new ALambdaS870S0100000_39(this, 293));
        this.f = C197372123z.LIZIZ(this, new ALambdaS870S0100000_39(this, 310));
        this.g = C197372123z.LIZIZ(this, new ALambdaS870S0100000_39(this, 283));
        C197372123z.LIZIZ(this, new ALambdaS870S0100000_39(this, 282));
        this.h = C197372123z.LIZIZ(this, new ALambdaS870S0100000_39(this, 290));
        this.i = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 320), new ALambdaS870S0100000_39(this, 321));
        this.j = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 275), new ALambdaS870S0100000_39(this, 276));
        this.k = C197372123z.LIZ(this, null, new ALambdaS870S0100000_39(this, 291));
        C197372123z.LIZ(this, null, new ALambdaS870S0100000_39(this, 296));
        this.l = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 315), new ALambdaS870S0100000_39(this, 316));
        this.f7545m = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 259), null);
        this.n = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 319), null);
        this.o = C197372123z.LIZ(this, null, new ALambdaS870S0100000_39(this, 288));
        this.p = C197372123z.LIZ(this, null, new ALambdaS870S0100000_39(this, 289));
        this.q = C197372123z.LIZ(this, null, new ALambdaS870S0100000_39(this, 281));
        this.r = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 305), null);
        this.s = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 299), null);
        this.f7546t = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 313), new ALambdaS870S0100000_39(this, 314));
        this.u = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 322), new ALambdaS870S0100000_39(this, 323));
        this.v = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 269), new ALambdaS870S0100000_39(this, 270));
        this.w = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 271), new ALambdaS870S0100000_39(this, 272));
        this.x = C197372123z.LIZ(this, null, new ALambdaS870S0100000_39(this, 286));
        this.y = C197372123z.LIZ(this, AFLambdaS322S0000000_24.get$arr$(8), null);
        this.z = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 273), new ALambdaS870S0100000_39(this, 274));
        this.A = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 279), new ALambdaS870S0100000_39(this, 280));
        this.B = C197372123z.LIZ(this, null, new ALambdaS870S0100000_39(this, 302));
        this.C = new C124Z();
        this.D = new C124Z();
        this.E = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 308), new ALambdaS870S0100000_39(this, 309));
        this.F = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 262), new ALambdaS870S0100000_39(this, 263));
        this.G = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 297), new ALambdaS870S0100000_39(this, 298));
        this.H = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 277), new ALambdaS870S0100000_39(this, 278));
        this.I = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 284), new ALambdaS870S0100000_39(this, 285));
        this.f7543J = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 311), new ALambdaS870S0100000_39(this, 312));
        this.K = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 268), null);
        this.L = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 261), null);
        this.M = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 264), new ALambdaS870S0100000_39(this, 265));
        this.N = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 260), null);
        this.f7544O = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 303), new ALambdaS870S0100000_39(this, 304));
        this.P = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 266), new ALambdaS870S0100000_39(this, 267));
        this.Q = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 317), new ALambdaS870S0100000_39(this, 318));
        this.R = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 300), new ALambdaS870S0100000_39(this, 301));
        this.S = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 306), new ALambdaS870S0100000_39(this, 307));
        this.T = C197372123z.LIZ(this, new ALambdaS870S0100000_39(this, 294), new ALambdaS870S0100000_39(this, 295));
    }

    @Override // X.C129V
    public final void LIZ(InterfaceC197421125w runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
    }

    public static void LJIJJLI(CloudGameInternalDataProvider cloudGameInternalDataProvider, CloudGameStartParam cloudGameStartParam, BootConfigResponse bootConfigResponse, AnonymousClass1258 anonymousClass1258, int i) {
        if ((i & 1) != 0) {
            cloudGameStartParam = null;
        }
        if ((i & 2) != 0) {
            bootConfigResponse = null;
        }
        if ((i & 4) != 0) {
            anonymousClass1258 = null;
        }
        if (bootConfigResponse != null) {
            cloudGameInternalDataProvider.c = bootConfigResponse;
        }
        if (cloudGameStartParam != null) {
            cloudGameInternalDataProvider.b = cloudGameStartParam;
        }
        if (anonymousClass1258 != null) {
            cloudGameInternalDataProvider.d = anonymousClass1258;
        }
    }
}
