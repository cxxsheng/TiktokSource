package com.bytedance.pia.core.setting;

import X.C029N;
import X.C1GAW;
import X.C1GBK;
import X.C2332141GAn;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class Config {
    public static final Config LJI = new Config(SetsKt__SetsKt.emptySet(), "", "", false);
    public static final Config LJII = new Config(SetsKt__SetsKt.setOf((Object[]) new String[]{"prefetch", "nsr", "snapshot", "cache", "streaming", "preload"}), "", "", false);

    @SerializedName("features")
    public final Set<String> LIZ;

    @SerializedName("version")
    public final String LIZIZ;

    @SerializedName("streaming")
    public final String LIZJ;

    @SerializedName("isMocked")
    public final boolean LIZLLL;

    @GsonUtils.Exclude
    public final Lazy LJ;

    @GsonUtils.Exclude
    public Set<String> LJFF;

    public final Set<String> LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public Config() {
        this(SetsKt__SetsKt.emptySet(), "", "", false);
    }

    public final boolean LJI() {
        if (this.LIZIZ.length() > 0) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        return LIZ().contains("nsr");
    }

    public final boolean LJIIIIZZ() {
        return LIZ().contains("snapshot");
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(GsonUtils.LIZIZ(), this);
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(this)");
        return json;
    }

    public final boolean LJIIIZ() {
        if (!LIZ().contains("streaming") || this.LIZJ.length() <= 0) {
            return false;
        }
        return true;
    }

    public final Set<String> LIZ() {
        Set<String> set = this.LJFF;
        if (set != null && !set.isEmpty()) {
            Set set2 = (Set) this.LJ.getValue();
            Set<String> set3 = this.LJFF;
            Intrinsics.checkNotNull(set3);
            return SetsKt___SetsKt.minus(set2, (Iterable) set3);
        }
        return (Set) this.LJ.getValue();
    }

    @JvmStatic
    public static final Config LIZIZ(Uri uri) {
        Object objCreateFailure;
        JsonObject asJsonObject;
        Set set;
        String asString;
        String str;
        String asString2;
        if (uri != null) {
            if (uri.getBooleanQueryParameter("_pia_", false) || !uri.getBooleanQueryParameter("__pia_manifest__", false)) {
                Lazy<Settings> lazy = Settings.LJJIII;
                if (!Settings.LJJIIJZLJL) {
                    return LJII;
                }
            }
            Config configLIZIZ = C2332141GAn.LIZ.LIZIZ(uri);
            if (configLIZIZ != null) {
                return configLIZIZ;
            }
            C1GAW.LIZ.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (uri.getBooleanQueryParameter("_pia_", false)) {
                String strLJ = C029N.LJ(uri, null);
                if (CollectionsKt___CollectionsKt.contains(C1GAW.LJIIJJI, strLJ)) {
                    return new Config(SetsKt__SetsKt.setOf((Object[]) new String[]{"nsr", "prefetch", "snapshot", "cache"}), "", "", false);
                }
                Keva keva = C1GAW.LIZIZ;
                if (keva != null && keva.contains(strLJ)) {
                    Keva keva2 = C1GAW.LIZIZ;
                    if (keva2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("settings");
                        keva2 = null;
                    }
                    String string = keva2.getString(strLJ, "");
                    if (string != null && string.length() != 0) {
                        try {
                            asJsonObject = GsonUtils.LIZIZ.parse(string).getAsJsonObject();
                            set = (Set) GsonUtils.LIZIZ().fromJson(asJsonObject.get("features"), Set.class);
                            asString = asJsonObject.get("version").getAsString();
                            str = C1GAW.LJIIJ;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.pi.co.set.SettingService", "pro12", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (str != null && !Intrinsics.areEqual(str, asString)) {
                            return null;
                        }
                        JsonElement jsonElement = asJsonObject.get("manifestVersion");
                        if (jsonElement == null || !jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isString()) {
                            asString2 = "";
                        } else {
                            asString2 = jsonElement.getAsString();
                            if (asString2 == null) {
                                asString2 = "";
                            }
                        }
                        Intrinsics.checkNotNull(set, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                        objCreateFailure = new Config(set, asString2, "", false);
                        Result.m1866constructorimpl(objCreateFailure);
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
                            Config config = (Config) objCreateFailure;
                            C1GBK.LJI(6, "[PIASettings] Finish create setting. Cost Time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + ". (URL: " + uri + ", pageSetting: " + config + ')', null);
                            return config;
                        }
                    }
                }
            }
        }
        return null;
    }

    public Config(Set<String> expectedFeatures, String version, String streaming, boolean z) {
        Intrinsics.checkNotNullParameter(expectedFeatures, "expectedFeatures");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(streaming, "streaming");
        this.LIZ = expectedFeatures;
        this.LIZIZ = version;
        this.LIZJ = streaming;
        this.LIZLLL = z;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 115));
    }
}
