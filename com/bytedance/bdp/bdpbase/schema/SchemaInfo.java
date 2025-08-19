package com.bytedance.bdp.bdpbase.schema;

import O.O;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.core.BdpBaseHostSettingsService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.hostapp.BdpHostAppInfoService;
import com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService;
import com.bytedance.bdp.bdpbase.service.schema.BdpSchemaEncodeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.coremedia.iso.boxes.MetaBox;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URLDecoder;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SchemaInfo implements Parcelable {
    public String A;
    public String B;
    public final Lazy C;
    public final Lazy C1;
    public String D;
    public final String E;
    public final Lazy F;
    public JSONObject G;
    public String H;
    public String H0;
    public final Lazy H1;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f7435J;
    public String K;
    public String L;
    public final Lazy L0;
    public String M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public String f7436O;
    public String P;
    public final Lazy P0;
    public String Q;
    public String R;
    public String S;
    public String T;
    public JSONObject U;
    public JSONObject V;
    public String V0;
    public String W;

    /* renamed from: X, reason: collision with root package name */
    public String f7437X;

    /* renamed from: Y, reason: collision with root package name */
    public String f7438Y;
    public String Z;
    public final String a;
    public final Host b;
    public String b1;
    public String c;
    public final Lazy d;
    public final int defaultTechType;
    public String e;
    public JSONObject f;
    public JSONObject g;
    public String g1;
    public String h;
    public JSONObject i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f7439m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public String p1;
    public final Lazy q;
    public int r;
    public JSONObject s;

    /* renamed from: t, reason: collision with root package name */
    public JSONObject f7440t;
    public JSONObject u;
    public String u1;
    public final Uri uri;
    public JSONObject v;
    public String v1;
    public String w;
    public String x;
    public boolean x1;
    public final Lazy y;
    public Boolean y1;
    public final Lazy z;
    public static final Companion Companion = new Companion();
    public static final JSONObject L1 = new JSONObject();
    public static final Set<String> SCHEMA_BUILDER_EXTRA_FIELDS = SetsKt__SetsKt.setOf((Object[]) new String[]{"start_page", "token", "version_type", "version", Scene.SCENE_SERVICE, Constants.APP_ID, "bdp_log", "url", "bdpsum", MiPushMessage.KEY_EXTRA, "uniq_id"});
    public static final RenamedLruCache<String, SchemaInfo> sSchemaLruCache = new RenamedLruCache<>(50);
    public static final Parcelable.Creator<SchemaInfo> CREATOR = new Parcelable.Creator<SchemaInfo>() { // from class: com.bytedance.bdp.bdpbase.schema.SchemaInfo$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SchemaInfo[] newArray(int i) {
            return new SchemaInfo[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SchemaInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SchemaInfo(parcel);
        }
    };
    public static final HashSet<String> LYNX_APP_ID_SET = SetsKt__SetsKt.hashSetOf("ttc9b5bf08568f9ab2", "tt28f55e48b7ce0cb6");
    public static final HashSet<String> UC_APP_SET = SetsKt__SetsKt.hashSetOf("tta8e5de5837cfcdb1", "tt9a4aecf7057074ae", "tt9ef0e84d01caffc2", "tte11397ae7e29bfb9", "ttc3efb5525cd59c67", "tt55e42359cade21b0", "tt8061f6dc1f5a2fab", "tt73ae0513ec84350a", "ttb74dc1f028767642", "tt474e31f3d875864e", "tt548f2232cbb4a42c", "tt657413c9fa4f9510", "ttd234a4894d0f218f", "tt65ab1316fa9095bf", "tt75ac0311ea9785b9", "tt25a7531aba9cd5af", "tt35b84305aa83c5b1", "tt45b43309da8fb5b6", "tt8107f7ba1e3c4b0a", "ttb9b7cf0a268c7f27", "ttb74dc1f028767642", "tt474e31f3d875864e", "tt1a0a6cb78531ce0e", "tt700406b9ef3fa3d5", "tt525e24e3cd657323", "tt63ad1510fc87250e", "tt04af72129b94a6af", "ttbb93cd2e24a9c0c0", "ttecd19a6c73eacef7", "ttc1a2b71f5e99ea67", "tt28f25e4fb7c90776", "ttc10db7b05e361b9a", "ttc181b73c5eba1ad6", "tt41883735deb36a55", "tt76fb0046e9c0cd15", "tt49c73f7ad6ed1466");

    @JvmStatic
    public static final SchemaInfo parse(String str) {
        return Companion.parse(str);
    }

    @JvmStatic
    public static final SchemaInfo parseFromUriWithoutCheck(Uri uri) {
        return Companion.parseFromUriWithoutCheck(uri);
    }

    @JvmStatic
    public static final SchemaInfo parseWithException(String str) {
        return Companion.parseWithException(str);
    }

    @JvmStatic
    public static final String updateScene(String str) {
        Companion.updateScene(str);
        return str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void setBubbleKey(String str) {
    }

    public enum Animation {
        VERTICAL("vertical"),
        LEVEL("level");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        Animation(String str) {
            this.value = str;
        }
    }

    public enum BdpsumCheckResult {
        NORMAL(LiveAudienceAvatarConfig.DEFAULT),
        NONE("none"),
        ERROR("error");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        BdpsumCheckResult(String str) {
            this.value = str;
        }
    }

    public static final class Companion {
        public final HashSet<String> getLYNX_APP_ID_SET$bdp_base_release() {
            return SchemaInfo.LYNX_APP_ID_SET;
        }

        public final HashSet<String> getUC_APP_SET$bdp_base_release() {
            return SchemaInfo.UC_APP_SET;
        }

        public final LinkedHashMap<String, String> toParamMap(Uri uri) {
            String encodedQuery;
            if (uri == null || (encodedQuery = uri.getEncodedQuery()) == null) {
                return null;
            }
            return toParamMap(encodedQuery);
        }

        public final JSONObject parseJsonObject(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                Intrinsics.checkNotNull(str);
                return new JSONObject(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.sc.sch9", "pajob", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }

        public final String toEscapeString(JSONObject jSONObject) {
            if (jSONObject == null) {
                return "";
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString()");
            return StringsKt__StringsJVMKt.replace$default(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "\\/", "/", false, 4, (Object) null);
        }

        @JvmStatic
        public final SchemaInfo parse(String str) {
            if (str != null && str.length() != 0) {
                RenamedLruCache<String, SchemaInfo> renamedLruCache = SchemaInfo.sSchemaLruCache;
                SchemaInfo schemaInfoBuild = renamedLruCache.get(str);
                if (schemaInfoBuild == null) {
                    synchronized (renamedLruCache) {
                        schemaInfoBuild = renamedLruCache.get(str);
                        if (schemaInfoBuild != null || (schemaInfoBuild = new Builder(str).build()) != null) {
                            renamedLruCache.put(str, schemaInfoBuild);
                        }
                    }
                }
                return schemaInfoBuild;
            }
            return null;
        }

        @JvmStatic
        public final SchemaInfo parseFromUriWithoutCheck(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            String queryParameter = uri.getQueryParameter(Scene.SCENE_SERVICE);
            if (queryParameter != null && queryParameter.length() > 0) {
                updateScene(queryParameter);
                if (!Intrinsics.areEqual(queryParameter, queryParameter)) {
                    return new Builder(uri.buildUpon().appendQueryParameter(Scene.SCENE_SERVICE, queryParameter).build()).build();
                }
            }
            return new SchemaInfo(uri);
        }

        @JvmStatic
        public final SchemaInfo parseWithException(String str) throws Exception {
            if (str != null && str.length() != 0) {
                RenamedLruCache<String, SchemaInfo> renamedLruCache = SchemaInfo.sSchemaLruCache;
                SchemaInfo schemaInfoBuildWithException = renamedLruCache.get(str);
                if (schemaInfoBuildWithException == null) {
                    synchronized (renamedLruCache) {
                        schemaInfoBuildWithException = renamedLruCache.get(str);
                        if (schemaInfoBuildWithException != null || (schemaInfoBuildWithException = new Builder(str).buildWithException()) != null) {
                            renamedLruCache.put(str, schemaInfoBuildWithException);
                        }
                    }
                }
                Intrinsics.checkNotNull(schemaInfoBuildWithException);
                return schemaInfoBuildWithException;
            }
            throw new Exception("schema is null");
        }

        public final long toSafeLong(String str) throws NumberFormatException {
            long j = 0;
            if (str != null) {
                try {
                    j = Long.parseLong(str);
                    return j;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp.sc.sch9", "tsaflon", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("SchemaInfo", e);
                }
            }
            return j;
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
        @JvmStatic
        public final String updateScene(String originScene) {
            Intrinsics.checkNotNullParameter(originScene, "originScene");
            if (((BdpHostAppInfoService) BdpManager.getInst().getService(BdpHostAppInfoService.class)).isDyBasedApp()) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
            return originScene;
        }

        public final LinkedHashMap<String, String> toParamMap(String str) {
            boolean z;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return null;
            }
            try {
                LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
                for (String str2 : new Regex("&").split(str, 0)) {
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str2, "=", 0, false, 6, (Object) null);
                    if (iIndexOf$default >= 0) {
                        String strSubstring = str2.substring(0, iIndexOf$default);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        String key = URLDecoder.decode(strSubstring, "UTF-8");
                        String strSubstring2 = str2.substring(iIndexOf$default + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        String value = URLDecoder.decode(strSubstring2, "UTF-8");
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        Intrinsics.checkNotNullExpressionValue(value, "value");
                        linkedHashMap.put(key, value);
                    } else {
                        String key2 = URLDecoder.decode(str2, "UTF-8");
                        Intrinsics.checkNotNullExpressionValue(key2, "key");
                        linkedHashMap.put(key2, "");
                    }
                }
                return linkedHashMap;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.bdp.sc.sch9", "tparma", "java/lang/Throwable", ProfileManager.VERSION);
                AppBrandLogger.e("SchemaInfo", th);
                return null;
            }
        }
    }

    public enum Host {
        MICROAPP("microapp"),
        MICROGAME("microgame");

        public static final Companion Companion = new Companion();
        public final String value;

        public final String getValue() {
            return this.value;
        }

        public static final class Companion {
            public final Host from(String str) {
                for (Host host : Host.values()) {
                    if (StringsKt__StringsJVMKt.equals(host.getValue(), str, true)) {
                        return host;
                    }
                }
                return null;
            }

            public final Host from(String str, Host defaultHost) {
                Intrinsics.checkNotNullParameter(defaultHost, "defaultHost");
                Host hostFrom = from(str);
                if (hostFrom != null) {
                    return hostFrom;
                }
                return defaultHost;
            }
        }

        Host(String str) {
            this.value = str;
        }
    }

    public enum LaunchFromCheckResult {
        INNER("inner"),
        OUTER("outer"),
        BOTH("both"),
        NEITHER("neither");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        LaunchFromCheckResult(String str) {
            this.value = str;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LaunchMode {
        public static final /* synthetic */ LaunchMode[] $VALUES;
        public static final Companion Companion;
        public static final LaunchMode HOST_STACK;
        public final String mode = "hostStack";

        public static LaunchMode valueOf(String str) {
            return (LaunchMode) Enum.valueOf(LaunchMode.class, str);
        }

        public static LaunchMode[] values() {
            return (LaunchMode[]) $VALUES.clone();
        }

        public final String getMode() {
            return this.mode;
        }

        static {
            LaunchMode launchMode = new LaunchMode();
            HOST_STACK = launchMode;
            $VALUES = new LaunchMode[]{launchMode};
            Companion = new Companion();
        }

        public static final class Companion {
            public final LaunchMode from(String str) {
                for (LaunchMode launchMode : LaunchMode.values()) {
                    if (StringsKt__StringsJVMKt.equals(launchMode.getMode(), str, true)) {
                        return launchMode;
                    }
                }
                return null;
            }
        }
    }

    public enum LocationCheckResult {
        INNER("inner"),
        OUTER("outer"),
        BOTH("both"),
        NEITHER("neither");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        LocationCheckResult(String str) {
            this.value = str;
        }
    }

    public enum SceneCheckResult {
        NORMAL(LiveAudienceAvatarConfig.DEFAULT),
        NONE("none"),
        DEFAULT("0"),
        DOUYIN_PREFIX("02"),
        HUOSOON_PREFIX("23"),
        DOUYINLITE_PREFIX("10");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        SceneCheckResult(String str) {
            this.value = str;
        }
    }

    public enum TTidCheckResult {
        INNER("inner"),
        OUTER("outer"),
        BOTH("both"),
        NEITHER("neither");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        TTidCheckResult(String str) {
            this.value = str;
        }
    }

    public final Boolean getFirstPageIsAnnie() {
        return this.y1;
    }

    public final Host getHost() {
        return this.b;
    }

    public final int getPrefetchType() {
        return this.r;
    }

    public final String getProtocol() {
        return this.a;
    }

    public final boolean isPushDebug() {
        return this.x1;
    }

    public final Uri toUri() {
        return this.uri;
    }

    public int hashCode() {
        return this.uri.hashCode();
    }

    public final boolean getAnnieEnablePrefetch() {
        return ((Boolean) this.F.getValue()).booleanValue();
    }

    public final long getBdpMiniAppVersion() {
        return ((Number) this.L0.getValue()).longValue();
    }

    public final LaunchMode getLaunchMode() {
        return (LaunchMode) this.p.getValue();
    }

    public final String getLynxSchemaForTest() {
        String str = this.E;
        if (str != "UNINITIALIZED_STRING" && str != null) {
            return str;
        }
        return getCustomField("lynx_schema");
    }

    public final String getMpType() {
        return (String) this.z.getValue();
    }

    public final String getRenderType() {
        return (String) this.q.getValue();
    }

    public final String getShareTicket() {
        return (String) this.o.getValue();
    }

    public final Map<String, String> getStartPageQuery() {
        return (Map) this.C.getValue();
    }

    public final String getSubScene() {
        return (String) this.n.getValue();
    }

    public final int getTechType() {
        return ((Number) this.y.getValue()).intValue();
    }

    public final VersionType getVersionType() {
        return (VersionType) this.d.getValue();
    }

    public final boolean isAnnieApp() {
        return Intrinsics.areEqual(getRenderType(), "annie");
    }

    public final boolean isAudit() {
        if (getVersionType() == VersionType.audit) {
            return true;
        }
        return false;
    }

    public final boolean isGame() {
        if (this.b == Host.MICROGAME) {
            return true;
        }
        return false;
    }

    public final boolean isLiveInteractTool() {
        return Intrinsics.areEqual("2", getShellTechType());
    }

    public final boolean isLocalDev() {
        if (getVersionType() == VersionType.local_dev) {
            return true;
        }
        return false;
    }

    public final boolean isLocalTest() {
        if (getVersionType() != VersionType.current) {
            return true;
        }
        return false;
    }

    public final boolean isPreviewVersion() {
        if (getVersionType() == VersionType.preview) {
            return true;
        }
        return false;
    }

    public final String testToSchema() {
        String string = this.uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        return string;
    }

    public String toString() {
        String string = this.uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        return string;
    }

    public static final class Builder {
        public final LinkedHashMap<String, String> LIZ;
        public String LIZIZ;
        public Host LIZJ;
        public JSONObject LIZLLL;
        public JSONObject LJ;
        public JSONObject LJFF;
        public String LJI;

        public Builder() {
            this.LIZ = new LinkedHashMap<>();
            this.LIZIZ = "sslocal";
            this.LIZJ = Host.MICROAPP;
            this.LIZLLL = null;
            this.LJ = null;
            this.LJFF = null;
            this.LJI = null;
        }

        public final SchemaInfo build() {
            try {
                return buildWithException();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.sc.sch26", "bu", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }

        public final SchemaInfo buildWithException() throws JSONException {
            String str;
            BdpBaseGameService bdpBaseGameService;
            JSONObject jSONObjectCreateInteractionGameConfig;
            BdpBaseGameService bdpBaseGameService2;
            String str2;
            String str3;
            String str4;
            if (this.LIZLLL == null && (str4 = this.LIZ.get("bdp_log")) != null) {
                try {
                    this.LIZLLL = new JSONObject(str4);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp.sc.sch26", "buildWithException", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            if (this.LJ == null && (str3 = this.LIZ.get("url")) != null) {
                try {
                    this.LJ = new JSONObject(str3);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.bd.bdp.sc.sch26", "buildWithException", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            if (this.LJFF == null && (str2 = this.LIZ.get(MiPushMessage.KEY_EXTRA)) != null) {
                try {
                    this.LJFF = new JSONObject(str2);
                } catch (JSONException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.bd.bdp.sc.sch26", "buildWithException", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            if (this.LIZIZ.length() == 0) {
                this.LIZIZ = "sslocal";
            }
            String str5 = this.LIZ.get(Constants.APP_ID);
            if (!TextUtils.isEmpty(str5)) {
                Intrinsics.checkNotNull(str5);
                StringsKt__StringsJVMKt.startsWith$default(str5, "tt", false, 2, null);
            }
            String str6 = this.LJI;
            if (str6 == null || str6.length() == 0) {
                BdpSchemaEncodeService bdpSchemaEncodeService = (BdpSchemaEncodeService) BdpManager.getInst().getService(BdpSchemaEncodeService.class);
                if (str5 == null) {
                    str = "";
                } else {
                    str = str5;
                }
                this.LJI = bdpSchemaEncodeService.generateUniqId(str);
            }
            String str7 = this.LIZ.get("start_page");
            Host host = this.LIZJ;
            Host host2 = Host.MICROGAME;
            if (host == host2) {
                str7 = null;
            } else if (str7 == null || StringsKt__StringsJVMKt.startsWith$default(str7, "/", false, 2, null)) {
            }
            VersionType versionTypeFrom = VersionType.Companion.from(this.LIZ.get("version_type"));
            if (versionTypeFrom == null) {
                versionTypeFrom = VersionType.current;
            }
            String str8 = this.LIZ.get("version");
            if (TextUtils.isEmpty(str8)) {
                str8 = "v2";
            }
            String str9 = this.LIZ.get(Scene.SCENE_SERVICE);
            if (TextUtils.isEmpty(str9)) {
                str9 = "0";
            }
            if (versionTypeFrom != VersionType.preview && versionTypeFrom != VersionType.local_dev) {
                this.LIZ.remove("inspect");
            }
            String str10 = this.LIZ.get("token");
            JSONObject jSONObject = this.LIZLLL;
            if (jSONObject != null) {
                Intrinsics.checkNotNull(jSONObject);
                String strOptString = jSONObject.optString("launch_from");
                if (strOptString != null) {
                    strOptString.length();
                }
            }
            if (this.LIZJ == host2 && (bdpBaseGameService = (BdpBaseGameService) BdpManager.getInst().getService(BdpBaseGameService.class)) != null && (jSONObjectCreateInteractionGameConfig = bdpBaseGameService.createInteractionGameConfig(str5)) != null) {
                if (this.LIZLLL == null) {
                    this.LIZLLL = new JSONObject();
                }
                if (jSONObjectCreateInteractionGameConfig.optInt("use_interactive_sdk") == 1 && (bdpBaseGameService2 = (BdpBaseGameService) BdpManager.getInst().getService(BdpBaseGameService.class)) != null) {
                    bdpBaseGameService2.registerInteractionGame(str5);
                }
                JSONObject jSONObject2 = this.LIZLLL;
                if (jSONObject2 != null) {
                    jSONObject2.putOpt("_key_interactive", jSONObjectCreateInteractionGameConfig);
                }
            }
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(this.LIZIZ).authority(this.LIZJ.getValue()).appendQueryParameter(Constants.APP_ID, str5);
            JSONObject jSONObject3 = this.LIZLLL;
            if (jSONObject3 != null) {
                builderAppendQueryParameter.appendQueryParameter("bdp_log", SchemaInfo.Companion.toEscapeString(jSONObject3));
            }
            JSONObject jSONObject4 = this.LJ;
            if (jSONObject4 != null) {
                builderAppendQueryParameter.appendQueryParameter("url", SchemaInfo.Companion.toEscapeString(jSONObject4));
            }
            JSONObject jSONObject5 = this.LJFF;
            if (jSONObject5 != null) {
                builderAppendQueryParameter.appendQueryParameter(MiPushMessage.KEY_EXTRA, SchemaInfo.Companion.toEscapeString(jSONObject5));
            }
            String str11 = this.LJI;
            if (str11 != null) {
                builderAppendQueryParameter.appendQueryParameter("uniq_id", str11);
            }
            Set<String> set = SchemaInfo.SCHEMA_BUILDER_EXTRA_FIELDS;
            for (Map.Entry<String, String> entry : this.LIZ.entrySet()) {
                if (!set.contains(entry.getKey())) {
                    builderAppendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
                }
            }
            builderAppendQueryParameter.appendQueryParameter(Scene.SCENE_SERVICE, str9);
            if (str10 != null && str10.length() > 0) {
                builderAppendQueryParameter.appendQueryParameter("token", str10);
            }
            if (str7 != null) {
                builderAppendQueryParameter.appendQueryParameter("start_page", str7);
            }
            builderAppendQueryParameter.appendQueryParameter("version", str8);
            builderAppendQueryParameter.appendQueryParameter("version_type", versionTypeFrom.name());
            SchemaChecker schemaChecker = SchemaChecker.INSTANCE;
            String string = builderAppendQueryParameter.toString();
            Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
            builderAppendQueryParameter.appendQueryParameter("bdpsum", schemaChecker.genBdpSum$bdp_base_release(string));
            Uri uriBuild = builderAppendQueryParameter.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "builder.build()");
            SchemaInfo schemaInfo = new SchemaInfo(uriBuild);
            if (((BdpBaseHostSettingsService) BdpManager.getInst().getService(BdpBaseHostSettingsService.class)).closeOpt()) {
                ((BdpBaseHostSettingsService) BdpManager.getInst().getService(BdpBaseHostSettingsService.class)).getSettingJson("schema_encode_config");
            }
            return schemaInfo;
        }

        public final Builder host(Host host) {
            Intrinsics.checkNotNullParameter(host, "host");
            this.LIZJ = host;
            return this;
        }

        public final Builder protocol(String protocol) {
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            this.LIZIZ = protocol;
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(SchemaInfo schemaInfo) {
            this(schemaInfo.uri);
            Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        }

        public final Builder appId(String appId) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            this.LIZ.put(Constants.APP_ID, appId);
            return this;
        }

        public final Builder bdpLog(JSONObject value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.LIZLLL = value;
            return this;
        }

        public final Builder bdpLogBizLocation(String bizLocation) {
            Intrinsics.checkNotNullParameter(bizLocation, "bizLocation");
            bdpLogField("biz_location", bizLocation);
            return this;
        }

        public final Builder bdpLogEntranceForm(String entranceForm) {
            Intrinsics.checkNotNullParameter(entranceForm, "entranceForm");
            bdpLogField("entrance_form", entranceForm);
            return this;
        }

        public final Builder bdpLogLaunchFrom(String launchFrom) {
            Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
            bdpLogField("launch_from", launchFrom);
            return this;
        }

        public final Builder bdpLogLocation(String location) {
            Intrinsics.checkNotNullParameter(location, "location");
            bdpLogField("location", location);
            return this;
        }

        public final Builder devToken(String devToken) {
            Intrinsics.checkNotNullParameter(devToken, "devToken");
            this.LIZ.put("dev_token", devToken);
            return this;
        }

        public final Builder enterFrom(String enterfrom) {
            Intrinsics.checkNotNullParameter(enterfrom, "enterfrom");
            this.LIZ.put("enter_from", enterfrom);
            return this;
        }

        public final Builder enterMethod(String entermethod) {
            Intrinsics.checkNotNullParameter(entermethod, "entermethod");
            this.LIZ.put("enter_method", entermethod);
            return this;
        }

        public final Builder fallbackUrl(String fallbackUrl) {
            Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
            this.LIZ.put("fallback_url", fallbackUrl);
            return this;
        }

        public final Builder scene(String scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            LinkedHashMap<String, String> linkedHashMap = this.LIZ;
            SchemaInfo.Companion.updateScene(scene);
            linkedHashMap.put(Scene.SCENE_SERVICE, scene);
            return this;
        }

        @Deprecated(message = "startPageAndQuery代替，保证query的key/value都会encode")
        public final Builder startPage(String startPage) {
            Intrinsics.checkNotNullParameter(startPage, "startPage");
            this.LIZ.put("start_page", startPage);
            return this;
        }

        public final Builder token(String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            this.LIZ.put("token", token);
            return this;
        }

        public final Builder urlInfo(JSONObject value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.LJ = value;
            return this;
        }

        public final Builder urlInfoTag(String appTag) throws JSONException {
            Intrinsics.checkNotNullParameter(appTag, "appTag");
            urlInfoField("tag", appTag);
            return this;
        }

        public final Builder urlInfoVersion(String appVersion) throws JSONException {
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            urlInfoField("version", appVersion);
            return this;
        }

        public final Builder inspect(JSONObject inspect) {
            Intrinsics.checkNotNullParameter(inspect, "inspect");
            this.LIZ.put("inspect", SchemaInfo.Companion.toEscapeString(inspect));
            return this;
        }

        public final Builder launchMode(LaunchMode launchMode) {
            Intrinsics.checkNotNullParameter(launchMode, "launchMode");
            this.LIZ.put("launch_mode", launchMode.getMode());
            return this;
        }

        public final Builder meta(JSONObject meta) {
            Intrinsics.checkNotNullParameter(meta, "meta");
            this.LIZ.put(MetaBox.TYPE, SchemaInfo.Companion.toEscapeString(meta));
            return this;
        }

        public final Builder query(JSONObject query) {
            Intrinsics.checkNotNullParameter(query, "query");
            this.LIZ.put("query", SchemaInfo.Companion.toEscapeString(query));
            return this;
        }

        public final Builder refererInfo(JSONObject refererInfo) {
            Intrinsics.checkNotNullParameter(refererInfo, "refererInfo");
            this.LIZ.put("referer_info", SchemaInfo.Companion.toEscapeString(refererInfo));
            return this;
        }

        public final Builder removeBdpLogField(String key) {
            JSONObject jSONObject;
            Intrinsics.checkNotNullParameter(key, "key");
            if (key.length() > 0 && (jSONObject = this.LIZLLL) != null) {
                jSONObject.remove(key);
            }
            return this;
        }

        public final Builder removeCustomField(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (key.length() > 0) {
                if (Intrinsics.areEqual(key, "bdp_log")) {
                    this.LIZLLL = null;
                }
                this.LIZ.remove(key);
            }
            return this;
        }

        public final Builder versionType(VersionType versionType) {
            Intrinsics.checkNotNullParameter(versionType, "versionType");
            this.LIZ.put("version_type", versionType.name());
            return this;
        }

        public Builder(String str) {
            String authority;
            JSONObject jsonObject;
            JSONObject jsonObject2;
            String scheme;
            String str2 = "";
            Uri uri = Uri.parse(str == null ? "" : str);
            Companion companion = SchemaInfo.Companion;
            LinkedHashMap<String, String> paramMap = companion.toParamMap(uri);
            paramMap = paramMap == null ? new LinkedHashMap<>() : paramMap;
            this.LIZ = paramMap;
            this.LIZIZ = (uri == null || (scheme = uri.getScheme()) == null) ? "sslocal" : scheme;
            Host.Companion companion2 = Host.Companion;
            if (uri != null) {
                authority = uri.getAuthority();
            } else {
                authority = null;
            }
            Host hostFrom = companion2.from(authority);
            this.LIZJ = hostFrom == null ? Host.MICROAPP : hostFrom;
            String str3 = paramMap.get("bdp_log");
            if (str3 != null) {
                jsonObject = companion.parseJsonObject(str3);
            } else {
                jsonObject = null;
            }
            this.LIZLLL = jsonObject;
            String str4 = paramMap.get("url");
            if (str4 != null) {
                jsonObject2 = companion.parseJsonObject(str4);
            } else {
                jsonObject2 = null;
            }
            this.LJ = jsonObject2;
            String str5 = paramMap.get(MiPushMessage.KEY_EXTRA);
            this.LJFF = str5 != null ? companion.parseJsonObject(str5) : null;
            this.LJI = paramMap.get("uniq_id");
            String str6 = paramMap.get(Scene.SCENE_SERVICE);
            if (str6 != null) {
                companion.updateScene(str6);
                str2 = str6;
            }
            if (str2.length() > 0) {
                paramMap.put(Scene.SCENE_SERVICE, str2);
            }
        }

        public Builder(Uri uri) {
            String authority;
            JSONObject jsonObject;
            JSONObject jsonObject2;
            String scheme;
            Companion companion = SchemaInfo.Companion;
            LinkedHashMap<String, String> paramMap = companion.toParamMap(uri);
            paramMap = paramMap == null ? new LinkedHashMap<>() : paramMap;
            this.LIZ = paramMap;
            this.LIZIZ = (uri == null || (scheme = uri.getScheme()) == null) ? "sslocal" : scheme;
            Host.Companion companion2 = Host.Companion;
            if (uri != null) {
                authority = uri.getAuthority();
            } else {
                authority = null;
            }
            Host hostFrom = companion2.from(authority);
            this.LIZJ = hostFrom == null ? Host.MICROAPP : hostFrom;
            String str = paramMap.get("bdp_log");
            if (str != null) {
                jsonObject = companion.parseJsonObject(str);
            } else {
                jsonObject = null;
            }
            this.LIZLLL = jsonObject;
            String str2 = paramMap.get("url");
            if (str2 != null) {
                jsonObject2 = companion.parseJsonObject(str2);
            } else {
                jsonObject2 = null;
            }
            this.LJ = jsonObject2;
            String str3 = paramMap.get(MiPushMessage.KEY_EXTRA);
            this.LJFF = str3 != null ? new JSONObject(str3) : null;
            this.LJI = paramMap.get("uniq_id");
            String str4 = paramMap.get(Scene.SCENE_SERVICE);
            if (str4 != null) {
                companion.updateScene(str4);
            } else {
                str4 = "";
            }
            if (str4.length() > 0) {
                paramMap.put(Scene.SCENE_SERVICE, str4);
            }
        }

        public final Builder customField(String key, String rawValue) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            this.LIZ.put(key, rawValue);
            return this;
        }

        public final Builder bdpLogField(String key, JSONObject value) throws JSONException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            JSONObject jSONObject = this.LIZLLL;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put(key, value);
            this.LIZLLL = jSONObject;
            return this;
        }

        public final Builder customField(String key, JSONObject rawValue) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            this.LIZ.put(key, SchemaInfo.Companion.toEscapeString(rawValue));
            return this;
        }

        public final Builder extraField(String key, String value) throws JSONException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            JSONObject jSONObject = this.LJFF;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put(key, value);
            this.LJFF = jSONObject;
            return this;
        }

        public final Builder urlInfoField(String key, String value) throws JSONException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            JSONObject jSONObject = this.LJ;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put(key, value);
            this.LJ = jSONObject;
            return this;
        }

        public final Builder bdpLogField(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            JSONObject jSONObject = this.LIZLLL;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put(key, value);
            this.LIZLLL = jSONObject;
            return this;
        }

        public final Builder customField(String key, boolean z) {
            Intrinsics.checkNotNullParameter(key, "key");
            LinkedHashMap<String, String> linkedHashMap = this.LIZ;
            String strValueOf = String.valueOf(z);
            Intrinsics.checkNotNullExpressionValue(strValueOf, "valueOf(rawValue)");
            linkedHashMap.put(key, strValueOf);
            return this;
        }

        public final Builder extraField(String key, JSONObject value) throws JSONException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            JSONObject jSONObject = this.LJFF;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put(key, value);
            this.LJFF = jSONObject;
            return this;
        }

        public final Builder bdpLogField(String key, long j) {
            Intrinsics.checkNotNullParameter(key, "key");
            JSONObject jSONObject = this.LIZLLL;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put(key, j);
            this.LIZLLL = jSONObject;
            return this;
        }

        public final Builder startPageAndQuery(String startPagePath, JSONObject startPageQuery) {
            Intrinsics.checkNotNullParameter(startPagePath, "startPagePath");
            Intrinsics.checkNotNullParameter(startPageQuery, "startPageQuery");
            StringBuilder sb = new StringBuilder(startPagePath);
            Iterator<String> itKeys = startPageQuery.keys();
            int i = -1;
            while (itKeys.hasNext()) {
                i++;
                String next = itKeys.next();
                String strOptString = startPageQuery.optString(next, "");
                if (i == 0 && !StringsKt__StringsKt.contains$default((CharSequence) sb, (CharSequence) "?", false, 2, (Object) null)) {
                    sb.append("?");
                } else {
                    sb.append("&");
                }
                sb.append(Uri.encode(next));
                sb.append("=");
                sb.append(Uri.encode(strOptString));
            }
            LinkedHashMap<String, String> linkedHashMap = this.LIZ;
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "startPage.toString()");
            linkedHashMap.put("start_page", string);
            return this;
        }

        public final Builder bdpLogField(String key, int i) {
            Intrinsics.checkNotNullParameter(key, "key");
            JSONObject jSONObject = this.LIZLLL;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put(key, i);
            this.LIZLLL = jSONObject;
            return this;
        }

        public final Builder startPageAndQuery(String startPagePath, Map<String, String> startPageQuery) {
            Intrinsics.checkNotNullParameter(startPagePath, "startPagePath");
            Intrinsics.checkNotNullParameter(startPageQuery, "startPageQuery");
            StringBuilder sb = new StringBuilder(startPagePath);
            int i = 0;
            for (Object obj : startPageQuery.entrySet()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Map.Entry entry = (Map.Entry) obj;
                if (i == 0 && !StringsKt__StringsKt.contains$default((CharSequence) sb, (CharSequence) "?", false, 2, (Object) null)) {
                    sb.append("?");
                } else {
                    sb.append("&");
                }
                sb.append(Uri.encode((String) entry.getKey()));
                sb.append("=");
                sb.append(Uri.encode((String) entry.getValue()));
                i = i2;
            }
            LinkedHashMap<String, String> linkedHashMap = this.LIZ;
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "startPage.toString()");
            linkedHashMap.put("start_page", string);
            return this;
        }
    }

    public final String getAnimation() {
        String str = this.w;
        if (str == "UNINITIALIZED_STRING" || str == null) {
            String customField = getCustomField("animation");
            this.w = customField;
            return customField;
        }
        return str;
    }

    public final String getAppId() {
        String str = this.c;
        if (str == "UNINITIALIZED_STRING" || str == null) {
            String strValueOf = String.valueOf(getCustomField(Constants.APP_ID));
            this.c = strValueOf;
            return strValueOf;
        }
        return str;
    }

    public final String getAppTag() {
        boolean z;
        String str = this.Q;
        if (str != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        String strOptString = null;
        if (!z || str == null) {
            JSONObject urlInfo = getUrlInfo();
            if (urlInfo != null) {
                strOptString = urlInfo.optString("tag", null);
            }
            this.Q = strOptString;
            return strOptString;
        }
        return str;
    }

    public final String getAppVersion() {
        boolean z;
        String str = this.P;
        if (str != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        String strOptString = null;
        if (!z || str == null) {
            JSONObject urlInfo = getUrlInfo();
            if (urlInfo != null) {
                strOptString = urlInfo.optString("version", null);
            }
            this.P = strOptString;
            return strOptString;
        }
        return str;
    }

    public final JSONObject getBdpLog() {
        JSONObject jSONObject = this.f7440t;
        if (jSONObject == L1 || jSONObject == null) {
            JSONObject jsonObject = Companion.parseJsonObject(getCustomField("bdp_log"));
            this.f7440t = jsonObject;
            return jsonObject;
        }
        return jSONObject;
    }

    public final String getBdpTimelineData() {
        String str = this.f7439m;
        if (str == "UNINITIALIZED_STRING" || str == null) {
            String strValueOf = String.valueOf(getCustomField("bdp_timeline"));
            this.f7439m = strValueOf;
            return strValueOf;
        }
        return str;
    }

    public final String getBubbleKey() {
        String strOptString;
        JSONObject bdpLog = getBdpLog();
        if (bdpLog == null || (strOptString = bdpLog.optString("badge_key")) == null) {
            return "";
        }
        return strOptString;
    }

    public final String getChooseType() {
        String str = this.l;
        if (str == "UNINITIALIZED_STRING" || str == null) {
            String strValueOf = String.valueOf(getCustomField("choose_type"));
            this.l = strValueOf;
            return strValueOf;
        }
        return str;
    }

    public final String getEnterFrom() {
        boolean z;
        String customField = this.W;
        if (customField != "microgame_enter_from") {
            z = true;
        } else {
            z = false;
        }
        if (!z || customField == null) {
            customField = getCustomField("enter_from");
            if (customField == null) {
                return null;
            }
            this.W = customField;
        }
        return customField;
    }

    public final String getEnterMethod() {
        boolean z;
        String customField = this.f7437X;
        if (customField != "microgame_enter_method") {
            z = true;
        } else {
            z = false;
        }
        if (!z || customField == null) {
            customField = getCustomField("enter_method");
            if (customField == null) {
                return null;
            }
            this.f7437X = customField;
        }
        return customField;
    }

    public final JSONObject getExtra() {
        JSONObject jSONObject = this.v;
        if (jSONObject == L1 || jSONObject == null) {
            JSONObject jsonObject = Companion.parseJsonObject(getCustomField(MiPushMessage.KEY_EXTRA));
            this.v = jsonObject;
            return jsonObject;
        }
        return jSONObject;
    }

    public final JSONObject getExtraInfo() {
        boolean z;
        JSONObject jSONObject = this.g;
        if (jSONObject != L1) {
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObjectOptJSONObject = null;
        if (!z || jSONObject == null) {
            JSONObject ideConfig = getIdeConfig();
            if (ideConfig != null) {
                jSONObjectOptJSONObject = ideConfig.optJSONObject("extra_info");
            }
            this.g = jSONObjectOptJSONObject;
            return jSONObjectOptJSONObject;
        }
        return jSONObject;
    }

    public final String getFallbackUrl() {
        String str = this.f7435J;
        if (str == "UNINITIALIZED_STRING" || str == null) {
            String customField = getCustomField("fallback_url");
            this.f7435J = customField;
            return customField;
        }
        return str;
    }

    public final String getGameType() {
        boolean z;
        String customField = this.f7438Y;
        if (customField != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        if (!z || customField == null) {
            customField = getCustomField("game_type");
            if (customField == null) {
                return null;
            }
            this.f7438Y = customField;
        }
        return customField;
    }

    public final JSONObject getIdeConfig() {
        JSONObject jSONObject = this.f;
        if (jSONObject == L1 || jSONObject == null) {
            JSONObject jsonObject = Companion.parseJsonObject(getCustomField("ide_config"));
            this.f = jsonObject;
            return jsonObject;
        }
        return jSONObject;
    }

    public final JSONObject getInspect() {
        JSONObject jSONObject = this.U;
        if (jSONObject == L1 || jSONObject == null) {
            JSONObject jsonObject = Companion.parseJsonObject(getCustomField("inspect"));
            this.U = jsonObject;
            return jsonObject;
        }
        return jSONObject;
    }

    public final JSONObject getMeta() {
        JSONObject jSONObject = this.i;
        if (jSONObject == L1 || jSONObject == null) {
            JSONObject jsonObject = Companion.parseJsonObject(getCustomField(MetaBox.TYPE));
            this.i = jsonObject;
            return jsonObject;
        }
        return jSONObject;
    }

    public final String getPackageToken() {
        boolean z;
        String str = this.h;
        if (str != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        String strOptString = null;
        if (!z || str == null) {
            JSONObject extraInfo = getExtraInfo();
            if (extraInfo != null) {
                strOptString = extraInfo.optString("packages_token", null);
            }
            this.h = strOptString;
            return strOptString;
        }
        return str;
    }

    public final JSONObject getQuery() {
        JSONObject jSONObject = this.G;
        if (jSONObject == L1 || jSONObject == null) {
            JSONObject jsonObject = Companion.parseJsonObject(getCustomField("query"));
            this.G = jsonObject;
            return jsonObject;
        }
        return jSONObject;
    }

    public final JSONObject getRefererInfo() {
        JSONObject jSONObject = this.s;
        if (jSONObject == L1 || jSONObject == null) {
            JSONObject jsonObject = Companion.parseJsonObject(getCustomField("referer_info"));
            this.s = jsonObject;
            return jsonObject;
        }
        return jSONObject;
    }

    public final boolean getSandboxMode() {
        boolean zOptBoolean;
        JSONObject ideConfig = getIdeConfig();
        if (ideConfig != null) {
            zOptBoolean = ideConfig.optBoolean("is_sandbox");
        } else {
            zOptBoolean = false;
        }
        boolean booleanCustomField = getBooleanCustomField("sandbox_mode");
        if (!zOptBoolean && !booleanCustomField) {
            return false;
        }
        return true;
    }

    public final String getScene() {
        String str = this.j;
        if (str == "UNINITIALIZED_STRING" || str == null) {
            String strValueOf = String.valueOf(getCustomField(Scene.SCENE_SERVICE));
            this.j = strValueOf;
            return strValueOf;
        }
        return str;
    }

    public final String getShellTechType() {
        String str = this.x;
        if (str == "UNINITIALIZED_STRING" || str == null) {
            String customField = getCustomField("shelled_tech_type");
            this.x = customField;
            return customField;
        }
        return str;
    }

    public final String getStartPage() {
        String str = this.A;
        if (str == "UNINITIALIZED_STRING" || str == null) {
            String customField = getCustomField("start_page");
            this.A = customField;
            return customField;
        }
        return str;
    }

    public final String getToken() {
        String str = this.e;
        if (str == "UNINITIALIZED_STRING" || str == null) {
            String customField = getCustomField("token");
            this.e = customField;
            return customField;
        }
        return str;
    }

    public final String getTtid() {
        boolean z;
        String strOptString = this.g1;
        if (strOptString != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        if (!z || strOptString == null) {
            JSONObject bdpLog = getBdpLog();
            if (bdpLog == null || (strOptString = bdpLog.optString("ttid")) == null) {
                return null;
            }
            this.g1 = strOptString;
        }
        return strOptString;
    }

    public final String getUniqId() {
        String str = this.p1;
        if (str == "UNINITIALIZED_STRING" || str == null) {
            String strValueOf = String.valueOf(getCustomField("uniq_id"));
            this.p1 = strValueOf;
            return strValueOf;
        }
        return str;
    }

    public final JSONObject getUrlInfo() {
        JSONObject jSONObject = this.u;
        if (jSONObject == L1 || jSONObject == null) {
            JSONObject jsonObject = Companion.parseJsonObject(getCustomField("url"));
            this.u = jsonObject;
            return jsonObject;
        }
        return jSONObject;
    }

    public final String getVideoSource() {
        String str = this.k;
        if (str == "UNINITIALIZED_STRING" || str == null) {
            String strValueOf = String.valueOf(getCustomField("video_source"));
            this.k = strValueOf;
            return strValueOf;
        }
        return str;
    }

    public final String getXPluginId() {
        String str = this.u1;
        if (str == "UNINITIALIZED_STRING" || str == null) {
            String customField = getCustomField("plugin_id");
            this.u1 = customField;
            return customField;
        }
        return str;
    }

    public final String getXPluginVersionType() {
        String str = this.v1;
        if (str == "UNINITIALIZED_STRING" || str == null) {
            String customField = getCustomField("plugin_version_type");
            this.v1 = customField;
            return customField;
        }
        return str;
    }

    public final boolean isNormalGame() {
        if (isGame() && getTechType() == 2) {
            return true;
        }
        return false;
    }

    public final boolean isUnityGame() {
        if (isGame() && getTechType() == 7) {
            return true;
        }
        return false;
    }

    public final String getAnchorId() {
        String strOptString = this.H0;
        if (!(!Intrinsics.areEqual(strOptString, "UNINITIALIZED_STRING")) || strOptString == null) {
            JSONObject bdpLog = getBdpLog();
            if (bdpLog == null || (strOptString = bdpLog.optString("anchor_id")) == null) {
                return null;
            }
            this.H0 = strOptString;
        }
        return strOptString;
    }

    public final String getAuthorId() {
        String strOptString = this.Z;
        if (!(!Intrinsics.areEqual(strOptString, "UNINITIALIZED_STRING")) || strOptString == null) {
            JSONObject bdpLog = getBdpLog();
            if (bdpLog == null || (strOptString = bdpLog.optString("author_id")) == null) {
                return null;
            }
            this.Z = strOptString;
        }
        return strOptString;
    }

    public final String getAwemeId() {
        boolean z;
        String customField = this.K;
        if (customField != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        if (!z || customField == null) {
            JSONObject bdpLog = getBdpLog();
            if ((bdpLog == null || (customField = bdpLog.optString("group_id")) == null || customField.length() == 0) && (customField = getCustomField("group_id")) == null) {
                customField = "";
            }
            this.K = customField;
        }
        return customField;
    }

    public final String getBizLocation() {
        boolean z;
        String str = this.T;
        if (str != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        String strOptString = null;
        if (!z || str == null) {
            JSONObject bdpLog = getBdpLog();
            if (bdpLog != null) {
                strOptString = bdpLog.optString("biz_location");
            }
            String strValueOf = String.valueOf(strOptString);
            this.T = strValueOf;
            return strValueOf;
        }
        return str;
    }

    public final String getDevToken() {
        boolean z;
        String strReplace = this.V0;
        if (strReplace != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        if (!z || strReplace == null) {
            String customField = getCustomField("dev_token");
            if (customField == null || (strReplace = StringsKt__StringsJVMKt.replace(customField, "\"", "", true)) == null) {
                return null;
            }
            this.V0 = strReplace;
        }
        return strReplace;
    }

    public final String getEnterFromMerge() {
        boolean z;
        String customField = this.N;
        if (customField != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        if (!z || customField == null) {
            JSONObject bdpLog = getBdpLog();
            if ((bdpLog == null || (customField = bdpLog.optString("enter_from_merge")) == null || customField.length() == 0) && (customField = getCustomField("enter_from_merge")) == null) {
                customField = "";
            }
            this.N = customField;
        }
        return customField;
    }

    public final String getEnterPosition() {
        boolean z;
        String customField = this.f7436O;
        if (customField != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        if (!z || customField == null) {
            JSONObject bdpLog = getBdpLog();
            if ((bdpLog == null || (customField = bdpLog.optString("enter_position")) == null || customField.length() == 0) && (customField = getCustomField("enter_position")) == null) {
                customField = "";
            }
            this.f7436O = customField;
        }
        return customField;
    }

    public final String getEntranceForm() {
        boolean z;
        String customField = this.M;
        if (customField != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        if (!z || customField == null) {
            JSONObject bdpLog = getBdpLog();
            if ((bdpLog == null || (customField = bdpLog.optString("entrance_form")) == null || customField.length() == 0) && (customField = getCustomField("entrance_form")) == null) {
                customField = "";
            }
            this.M = customField;
        }
        return customField;
    }

    public final String getLaunchFrom() {
        boolean z;
        String customField = this.L;
        if (customField != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        if (!z || customField == null) {
            JSONObject bdpLog = getBdpLog();
            if ((bdpLog == null || (customField = bdpLog.optString("launch_from")) == null || customField.length() == 0) && (customField = getCustomField("launch_from")) == null) {
                customField = "";
            }
            this.L = customField;
        }
        return customField;
    }

    public final String getLifeOrderId() {
        String strOptString = this.b1;
        if (!(!Intrinsics.areEqual(strOptString, "UNINITIALIZED_STRING")) || strOptString == null) {
            JSONObject bdpLog = getBdpLog();
            if (bdpLog == null || (strOptString = bdpLog.optString("life_order_id")) == null) {
                return null;
            }
            this.b1 = strOptString;
        }
        return strOptString;
    }

    public final String getLocation() {
        boolean z;
        String customField = this.S;
        if (customField != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        if (!z || customField == null) {
            JSONObject bdpLog = getBdpLog();
            if ((bdpLog == null || (customField = bdpLog.optString("location")) == null || customField.length() == 0) && (customField = getCustomField("location")) == null) {
                customField = "";
            }
            this.S = customField;
        }
        return customField;
    }

    public final String getStartPagePath() {
        boolean z;
        List<String> listSplit;
        String str = this.B;
        if (str != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        String str2 = null;
        if (!z || str == null) {
            String startPage = getStartPage();
            if (startPage != null && (listSplit = new Regex("\\?").split(startPage, 0)) != null) {
                str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit, 0);
            }
            this.B = str2;
            return str2;
        }
        return str;
    }

    public final String getStartPageQueryEncodedString() {
        boolean z;
        List<String> listSplit;
        String str = this.D;
        if (str != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        String str2 = null;
        if (!z || str == null) {
            String startPage = getStartPage();
            if (startPage != null && (listSplit = new Regex("\\?").split(startPage, 0)) != null) {
                str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit, 1);
            }
            this.D = str2;
            return str2;
        }
        return str;
    }

    public final String isOuter() {
        boolean z;
        String customField = this.R;
        if (customField != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        if (!z || customField == null) {
            JSONObject bdpLog = getBdpLog();
            if ((bdpLog == null || (customField = bdpLog.optString("is_outer")) == null || customField.length() == 0) && (customField = getCustomField("is_outer")) == null) {
                customField = "";
            }
            this.R = customField;
        }
        return customField;
    }

    public final String toSchema() {
        if (((Boolean) this.C1.getValue()).booleanValue()) {
            return (String) this.H1.getValue();
        }
        String string = this.uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        return string;
    }

    public final JSONObject getAdParams() {
        boolean z;
        JSONObject jSONObject = this.V;
        if (jSONObject != L1) {
            z = true;
        } else {
            z = false;
        }
        JSONObject jsonObject = null;
        if (!z) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            try {
                if (this.b == Host.MICROGAME) {
                    JSONObject query = getQuery();
                    if (query != null) {
                        jsonObject = query.optJSONObject("ad_params");
                    }
                } else {
                    String startPage = getStartPage();
                    if (!TextUtils.isEmpty(startPage)) {
                        SchemaChecker schemaChecker = SchemaChecker.INSTANCE;
                        Intrinsics.checkNotNull(startPage);
                        if (!schemaChecker.isNormalUri(startPage)) {
                            startPage = O.C("temp://", startPage);
                        }
                        String queryParameter = Uri.parse(startPage).getQueryParameter("ad_params");
                        if (!TextUtils.isEmpty(queryParameter)) {
                            jsonObject = Companion.parseJsonObject(queryParameter);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.sc.SchemaInfo", "generateAdParams", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("SchemaInfo", e);
            }
            this.V = jsonObject;
            return jsonObject;
        }
        return jSONObject;
    }

    public final String getOrit() {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        String str = this.I;
        String str2 = null;
        if (!(!Intrinsics.areEqual(str, "UNINITIALIZED_STRING")) || str == null) {
            JSONObject query = getQuery();
            if (query != null && (strOptString = query.optString("ad_params")) != null) {
                if (!TextUtils.isEmpty(strOptString)) {
                    JSONObject jsonObject = Companion.parseJsonObject(URLDecoder.decode(strOptString, "UTF-8"));
                    if (jsonObject != null && (jSONObjectOptJSONObject = jsonObject.optJSONObject("log_extra")) != null) {
                        strOptString = jSONObjectOptJSONObject.optString("orit");
                        str2 = strOptString;
                    }
                } else {
                    str2 = strOptString;
                }
            }
            this.I = str2;
            return str2;
        }
        return str;
    }

    public final String getRit() {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        String str = this.H;
        String str2 = null;
        if (!(!Intrinsics.areEqual(str, "UNINITIALIZED_STRING")) || str == null) {
            JSONObject query = getQuery();
            if (query != null && (strOptString = query.optString("ad_params")) != null) {
                if (!TextUtils.isEmpty(strOptString)) {
                    JSONObject jsonObject = Companion.parseJsonObject(URLDecoder.decode(strOptString, "UTF-8"));
                    if (jsonObject != null && (jSONObjectOptJSONObject = jsonObject.optJSONObject("log_extra")) != null) {
                        strOptString = jSONObjectOptJSONObject.optString("rit");
                        str2 = strOptString;
                    }
                } else {
                    str2 = strOptString;
                }
            }
            this.H = str2;
            return str2;
        }
        return str;
    }

    public final void setFirstPageIsAnnie(Boolean bool) {
        this.y1 = bool;
    }

    public final void setPrefetchType(int i) {
        this.r = i;
    }

    public final void setPushDebug(boolean z) {
        this.x1 = z;
    }

    public final void setTtid(String str) {
        this.g1 = str;
    }

    public final void setXPluginId(String str) {
        this.u1 = str;
    }

    public final void setXPluginVersionType(String str) {
        this.v1 = str;
    }

    public final void setEnterFromMerge(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.N = str;
    }

    public final void setEnterPosition(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f7436O = str;
    }

    public final void setEntranceForm(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.M = str;
    }

    public final JSONObject getJsonObjectCustomField(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Companion.parseJsonObject(getCustomField(key));
    }

    public enum VersionType {
        current,
        latest,
        audit,
        preview,
        local_dev,
        gray;

        public static final Companion Companion = new Companion();

        public static final class Companion {
            public final VersionType from(String str) {
                for (VersionType versionType : VersionType.values()) {
                    if (StringsKt__StringsJVMKt.equals(versionType.name(), str, true)) {
                        return versionType;
                    }
                }
                return null;
            }

            public final VersionType from(String str, VersionType defaultType) {
                Intrinsics.checkNotNullParameter(defaultType, "defaultType");
                VersionType versionTypeFrom = from(str);
                if (versionTypeFrom != null) {
                    return versionTypeFrom;
                }
                return defaultType;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SchemaInfo(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(Uri.class.getClassLoader());
        Intrinsics.checkNotNull(parcelable);
        this((Uri) parcelable);
    }

    public boolean equals(Object obj) {
        if (Intrinsics.areEqual(obj, this)) {
            return true;
        }
        if (obj instanceof SchemaInfo) {
            return Intrinsics.areEqual(this.uri, ((SchemaInfo) obj).uri);
        }
        return false;
    }

    public final boolean getBooleanCustomField(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String customField = getCustomField(key);
        if (customField == null) {
            return false;
        }
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = customField.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual("false", lowerCase) || Intrinsics.areEqual("0", lowerCase)) {
            return false;
        }
        return true;
    }

    public final String getCustomField(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (((Map) this.P0.getValue()).containsKey(key)) {
            return (String) ((Map) this.P0.getValue()).get(key);
        }
        try {
            String queryParameter = this.uri.getQueryParameter(key);
            ((Map) this.P0.getValue()).put(key, queryParameter);
            return queryParameter;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.sc.SchemaInfo", "gcusfie", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("SchemaInfo", e);
            return null;
        }
    }

    public SchemaInfo(Uri uri) {
        String scheme;
        this.uri = uri;
        if (TextUtils.isEmpty(uri.getScheme())) {
            scheme = "sslocal";
        } else {
            scheme = uri.getScheme();
            Intrinsics.checkNotNull(scheme);
            Intrinsics.checkNotNullExpressionValue(scheme, "{\n        uri.scheme!!\n    }");
        }
        this.a = scheme;
        Host hostFrom = Host.Companion.from(uri.getHost());
        hostFrom = hostFrom == null ? Host.MICROAPP : hostFrom;
        this.b = hostFrom;
        this.c = "UNINITIALIZED_STRING";
        ALambdaS842S0100000_11 aLambdaS842S0100000_11 = new ALambdaS842S0100000_11(this, 285);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) aLambdaS842S0100000_11);
        this.e = "UNINITIALIZED_STRING";
        JSONObject jSONObject = L1;
        this.f = jSONObject;
        this.g = jSONObject;
        this.h = "UNINITIALIZED_STRING";
        this.i = jSONObject;
        this.j = "UNINITIALIZED_STRING";
        this.k = "UNINITIALIZED_STRING";
        this.l = "UNINITIALIZED_STRING";
        this.f7439m = "UNINITIALIZED_STRING";
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 282));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 280));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 277));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 279));
        int i = 2;
        this.r = 2;
        this.s = jSONObject;
        this.f7440t = jSONObject;
        this.u = jSONObject;
        this.v = jSONObject;
        this.w = "UNINITIALIZED_STRING";
        this.x = "UNINITIALIZED_STRING";
        if (Host.MICROGAME != hostFrom) {
            if (Host.MICROAPP == hostFrom) {
                i = 1;
            } else {
                i = 0;
            }
        }
        this.defaultTechType = i;
        this.y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 283));
        this.z = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 278));
        this.A = "UNINITIALIZED_STRING";
        this.B = "UNINITIALIZED_STRING";
        this.C = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 281));
        this.D = "UNINITIALIZED_STRING";
        this.E = "UNINITIALIZED_STRING";
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 275));
        this.G = jSONObject;
        this.H = "UNINITIALIZED_STRING";
        this.I = "UNINITIALIZED_STRING";
        this.f7435J = "UNINITIALIZED_STRING";
        this.K = "UNINITIALIZED_STRING";
        this.L = "UNINITIALIZED_STRING";
        this.M = "UNINITIALIZED_STRING";
        this.N = "UNINITIALIZED_STRING";
        this.f7436O = "UNINITIALIZED_STRING";
        this.P = "UNINITIALIZED_STRING";
        this.Q = "UNINITIALIZED_STRING";
        this.R = "UNINITIALIZED_STRING";
        this.S = "UNINITIALIZED_STRING";
        this.T = "UNINITIALIZED_STRING";
        this.U = jSONObject;
        this.V = jSONObject;
        this.W = "microgame_enter_from";
        this.f7437X = "microgame_enter_method";
        this.f7438Y = "UNINITIALIZED_STRING";
        this.Z = "UNINITIALIZED_STRING";
        this.H0 = "UNINITIALIZED_STRING";
        this.L0 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 276));
        this.P0 = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(101));
        this.V0 = "UNINITIALIZED_STRING";
        this.b1 = "UNINITIALIZED_STRING";
        this.g1 = "UNINITIALIZED_STRING";
        this.p1 = "UNINITIALIZED_STRING";
        this.u1 = "UNINITIALIZED_STRING";
        this.v1 = "UNINITIALIZED_STRING";
        this.C1 = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(228));
        this.H1 = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 284));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(this.uri, i);
    }

    public final String getCustomField(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        String customField = getCustomField(key);
        if (customField != null) {
            return customField;
        }
        return str;
    }
}
