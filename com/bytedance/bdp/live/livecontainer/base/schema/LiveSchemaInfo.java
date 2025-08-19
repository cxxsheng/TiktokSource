package com.bytedance.bdp.live.livecontainer.base.schema;

import X.C1469730oEy;
import X.C2220231BoI;
import X.C2220271BoM;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.collection.RenamedLruCache;
import com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaChecker;
import com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URLDecoder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class LiveSchemaInfo implements Parcelable {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 81));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 77));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 75));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 87));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 86));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 80));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 83));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 79));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 82));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 76));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 85));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 84));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7446m = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 124));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, String>>() { // from class: com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo$startPageQuery$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, String> invoke() {
            boolean z;
            String str = (String) this.this$0.o.getValue();
            if (str != null) {
                LiveSchemaInfo.Companion.getClass();
                if (str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    try {
                        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
                        for (String str2 : new Regex("&").split(str, 0)) {
                            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str2, "=", 0, false, 6, (Object) null);
                            if (iIndexOf$default >= 0) {
                                if (str2 != null) {
                                    String strSubstring = str2.substring(0, iIndexOf$default);
                                    Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    String key = URLDecoder.decode(strSubstring, "UTF-8");
                                    String strSubstring2 = str2.substring(iIndexOf$default + 1);
                                    Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                                    String value = URLDecoder.decode(strSubstring2, "UTF-8");
                                    Intrinsics.checkExpressionValueIsNotNull(key, "key");
                                    Intrinsics.checkExpressionValueIsNotNull(value, "value");
                                    linkedHashMap.put(key, value);
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                                }
                            } else {
                                String key2 = URLDecoder.decode(str2, "UTF-8");
                                Intrinsics.checkExpressionValueIsNotNull(key2, "key");
                                linkedHashMap.put(key2, "");
                            }
                        }
                        return linkedHashMap;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.bd.l.livecontainer.ba.sc.liv713", "tparma", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
            return null;
        }
    });
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 125));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 78));
    public final Uri q;
    public static final Companion Companion = new Companion();
    public static final RenamedLruCache<String, LiveSchemaInfo> r = new RenamedLruCache<>(50);
    public static final Parcelable.Creator<LiveSchemaInfo> CREATOR = new Parcelable.Creator<LiveSchemaInfo>() { // from class: X.1Beg
        @Override // android.os.Parcelable.Creator
        public final LiveSchemaInfo[] newArray(int i) {
            return new LiveSchemaInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LiveSchemaInfo createFromParcel(Parcel parcel) {
            Parcelable parcelable = parcel.readParcelable(Uri.class.getClassLoader());
            if (parcelable == null) {
                Intrinsics.throwNpe();
            }
            return new LiveSchemaInfo((Uri) parcelable);
        }
    };

    /* loaded from: classes25.dex */
    public enum VersionType {
        current,
        latest,
        audit,
        preview,
        local_dev;

        public static final C1469730oEy Companion = new Object() { // from class: X.0oEy
        };
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getAppId() {
        return (String) this.c.getValue();
    }

    public final String getVersionType() {
        return (String) this.d.getValue();
    }

    /* loaded from: classes13.dex */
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

    public enum Host {
        MICROAPP("microapp"),
        MICROGAME("microgame");

        public static final C2220231BoI Companion = new Object() { // from class: X.1BoI
        };
        public final String value;

        public final String getValue() {
            return this.value;
        }

        Host(String str) {
            this.value = str;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LaunchMode {
        public static final /* synthetic */ LaunchMode[] $VALUES;
        public static final C2220271BoM Companion;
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

        /* JADX WARN: Type inference failed for: r0v2, types: [X.1BoM] */
        static {
            LaunchMode launchMode = new LaunchMode();
            HOST_STACK = launchMode;
            $VALUES = new LaunchMode[]{launchMode};
            Companion = new Object() { // from class: X.1BoM
            };
        }
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        String string = this.q.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "uri.toString()");
        return string;
    }

    public static JSONObject LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (str == null) {
                Intrinsics.throwNpe();
            }
            return new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.l.livecontainer.ba.sc.liv257", "pajob", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (Intrinsics.areEqual(obj, this)) {
            return true;
        }
        if (obj instanceof LiveSchemaInfo) {
            return Intrinsics.areEqual(this.q, ((LiveSchemaInfo) obj).q);
        }
        return false;
    }

    public final String getCustomField(String str) {
        try {
            return this.q.getQueryParameter(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.l.livecontainer.ba.sc.liv257", "gcusfie", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("SchemaInfo", e);
            return null;
        }
    }

    public static final class Companion {
        /* JADX WARN: Type inference failed for: r0v11, types: [X.1BoH] */
        @JvmStatic
        public final LiveSchemaInfo parse(final String str) {
            if (str != null && str.length() != 0) {
                RenamedLruCache<String, LiveSchemaInfo> renamedLruCache = LiveSchemaInfo.r;
                LiveSchemaInfo liveSchemaInfoLIZ = renamedLruCache.get(str);
                if (liveSchemaInfoLIZ == null) {
                    synchronized (renamedLruCache) {
                        liveSchemaInfoLIZ = renamedLruCache.get(str);
                        if (liveSchemaInfoLIZ != null || (liveSchemaInfoLIZ = new Object(str) { // from class: X.1BoH
                            public final LinkedHashMap<String, String> LIZ;
                            public final String LIZIZ;
                            public final LiveSchemaInfo.Host LIZJ;

                            public final LiveSchemaInfo LIZ() {
                                if (TextUtils.isEmpty(this.LIZ.get(Constants.APP_ID))) {
                                    return null;
                                }
                                if (TextUtils.isEmpty(this.LIZ.get("version"))) {
                                    this.LIZ.put("version", "v2");
                                }
                                if (TextUtils.isEmpty(this.LIZ.get("version_type"))) {
                                    this.LIZ.put("version_type", LiveSchemaInfo.VersionType.current.name());
                                }
                                if (TextUtils.isEmpty(this.LIZ.get(Scene.SCENE_SERVICE))) {
                                    this.LIZ.put(Scene.SCENE_SERVICE, "0");
                                }
                                this.LIZ.remove("bdpsum");
                                try {
                                    Uri.Builder builderAuthority = new Uri.Builder().scheme(this.LIZIZ).authority(this.LIZJ.getValue());
                                    for (Map.Entry<String, String> entry : this.LIZ.entrySet()) {
                                        builderAuthority.appendQueryParameter(entry.getKey(), entry.getValue());
                                    }
                                    LiveSchemaChecker liveSchemaChecker = LiveSchemaChecker.INSTANCE;
                                    String string = builderAuthority.toString();
                                    Intrinsics.checkExpressionValueIsNotNull(string, "builder.toString()");
                                    liveSchemaChecker.getClass();
                                    builderAuthority.appendQueryParameter("bdpsum", LiveSchemaChecker.LIZ(string));
                                    Uri uriBuild = builderAuthority.build();
                                    Intrinsics.checkExpressionValueIsNotNull(uriBuild, "builder.build()");
                                    return new LiveSchemaInfo(uriBuild);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bd.l.livecontainer.ba.sc.liv643", "bu", "java/lang/Exception", ProfileManager.VERSION);
                                    AppBrandLogger.e("SchemaInfo", e);
                                    return null;
                                }
                            }

                            {
                                LiveSchemaInfo.Host host;
                                LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
                                this.LIZ = linkedHashMap;
                                this.LIZIZ = "sslocal";
                                this.LIZJ = LiveSchemaInfo.Host.MICROAPP;
                                Uri uri = Uri.parse(str);
                                Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
                                for (String key : uri.getQueryParameterNames()) {
                                    String queryParameter = uri.getQueryParameter(key);
                                    if (queryParameter != null) {
                                        Intrinsics.checkExpressionValueIsNotNull(key, "key");
                                        linkedHashMap.put(key, queryParameter);
                                    }
                                }
                                String scheme = uri.getScheme();
                                this.LIZIZ = scheme != null ? scheme : "sslocal";
                                C2220231BoI c2220231BoI = LiveSchemaInfo.Host.Companion;
                                String authority = uri.getAuthority();
                                c2220231BoI.getClass();
                                LiveSchemaInfo.Host[] hostArrValues = LiveSchemaInfo.Host.values();
                                int length = hostArrValues.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        host = hostArrValues[i];
                                        if (StringsKt__StringsJVMKt.equals(host.getValue(), authority, true)) {
                                            break;
                                        } else {
                                            i++;
                                        }
                                    } else {
                                        host = LiveSchemaInfo.Host.MICROAPP;
                                        break;
                                    }
                                }
                                this.LIZJ = host;
                            }
                        }.LIZ()) != null) {
                            renamedLruCache.put(str, liveSchemaInfoLIZ);
                        }
                    }
                }
                return liveSchemaInfoLIZ;
            }
            return null;
        }
    }

    public LiveSchemaInfo(Uri uri) {
        this.q = uri;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.q, i);
    }
}
