package com.bytedance.minigame.nativegame;

import X.C472780IZd;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.sc.sec.SCBox;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SCBoxIniter {
    public static final SCBoxIniter INSTANCE = new SCBoxIniter();
    public static boolean defaultConfigSwitch = true;
    public static boolean isInit;
    public static SCBoxConfig settingsCache;

    public static final class SCBoxConfig {
        public String[] allowReadPaths;
        public String[] forbiddenWritePaths;
        public String[] hookPaths;

        /* renamed from: switch, reason: not valid java name */
        public final boolean f22switch;

        public final SCBoxConfig copy(boolean z, String[] strArr, String[] strArr2, String[] strArr3) {
            return new SCBoxConfig(z, strArr, strArr2, strArr3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SCBoxConfig)) {
                return false;
            }
            SCBoxConfig sCBoxConfig = (SCBoxConfig) obj;
            return this.f22switch == sCBoxConfig.f22switch && Intrinsics.areEqual(this.hookPaths, sCBoxConfig.hookPaths) && Intrinsics.areEqual(this.allowReadPaths, sCBoxConfig.allowReadPaths) && Intrinsics.areEqual(this.forbiddenWritePaths, sCBoxConfig.forbiddenWritePaths);
        }

        public int hashCode() {
            int i = (this.f22switch ? 1231 : 1237) * 31;
            String[] strArr = this.hookPaths;
            int iHashCode = (i + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
            String[] strArr2 = this.allowReadPaths;
            int iHashCode2 = (iHashCode + (strArr2 == null ? 0 : Arrays.hashCode(strArr2))) * 31;
            String[] strArr3 = this.forbiddenWritePaths;
            return iHashCode2 + (strArr3 != null ? Arrays.hashCode(strArr3) : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SCBoxConfig(switch=");
            sb.append(this.f22switch);
            sb.append(", hookPaths=");
            sb.append(Arrays.toString(this.hookPaths));
            sb.append(", allowReadPaths=");
            sb.append(Arrays.toString(this.allowReadPaths));
            sb.append(", forbiddenWritePaths=");
            sb.append(Arrays.toString(this.forbiddenWritePaths));
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String[] getAllowReadPaths() {
            return this.allowReadPaths;
        }

        public final String[] getForbiddenWritePaths() {
            return this.forbiddenWritePaths;
        }

        public final String[] getHookPaths() {
            return this.hookPaths;
        }

        public final boolean getSwitch() {
            return this.f22switch;
        }

        public final void setAllowReadPaths(String[] strArr) {
            this.allowReadPaths = strArr;
        }

        public final void setForbiddenWritePaths(String[] strArr) {
            this.forbiddenWritePaths = strArr;
        }

        public final void setHookPaths(String[] strArr) {
            this.hookPaths = strArr;
        }

        public SCBoxConfig(boolean z, String[] strArr, String[] strArr2, String[] strArr3) {
            this.f22switch = z;
            this.hookPaths = strArr;
            this.allowReadPaths = strArr2;
            this.forbiddenWritePaths = strArr3;
        }
    }

    public final boolean getConfigSwitch(String mpId) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        SCBoxConfig config = getConfig(mpId);
        if (config != null) {
            return config.getSwitch();
        }
        return defaultConfigSwitch;
    }

    private final String[] convertJsonArrayToStringArray(JSONArray jSONArray) {
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, ((IntIterator) it).nextInt()));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private final SCBoxConfig getConfig(String str) {
        String[] strArrConvertJsonArrayToStringArray;
        String[] strArrConvertJsonArrayToStringArray2;
        SCBoxConfig sCBoxConfig = settingsCache;
        if (sCBoxConfig != null) {
            return sCBoxConfig;
        }
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL("sc_native_scbox_config");
        String[] strArrConvertJsonArrayToStringArray3 = null;
        if (jSONObjectLIZLLL == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("settingJson -->");
        sb.append(jSONObjectLIZLLL);
        BdpLogger.i("ScBoxIniter", StringBuilderCache.release(sb));
        boolean zOptBoolean = jSONObjectLIZLLL.optBoolean("switch", false);
        JSONArray jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("hookPaths");
        JSONArray jSONArrayOptJSONArray2 = jSONObjectLIZLLL.optJSONArray("allowReadPaths");
        JSONArray jSONArrayOptJSONArray3 = jSONObjectLIZLLL.optJSONArray("forbiddenPaths");
        JSONObject jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject(str);
        if (jSONObjectOptJSONObject != null && (zOptBoolean = jSONObjectOptJSONObject.optBoolean("switch", false))) {
            jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("hookPaths");
            jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("allowReadPaths");
            jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("forbiddenPaths");
        }
        if (jSONArrayOptJSONArray != null) {
            strArrConvertJsonArrayToStringArray = INSTANCE.convertJsonArrayToStringArray(jSONArrayOptJSONArray);
        } else {
            strArrConvertJsonArrayToStringArray = null;
        }
        if (jSONArrayOptJSONArray2 != null) {
            strArrConvertJsonArrayToStringArray2 = INSTANCE.convertJsonArrayToStringArray(jSONArrayOptJSONArray2);
        } else {
            strArrConvertJsonArrayToStringArray2 = null;
        }
        if (jSONArrayOptJSONArray3 != null) {
            strArrConvertJsonArrayToStringArray3 = INSTANCE.convertJsonArrayToStringArray(jSONArrayOptJSONArray3);
        }
        SCBoxConfig sCBoxConfig2 = new SCBoxConfig(zOptBoolean, strArrConvertJsonArrayToStringArray, strArrConvertJsonArrayToStringArray2, strArrConvertJsonArrayToStringArray3);
        settingsCache = sCBoxConfig2;
        return sCBoxConfig2;
    }

    public final void initSCBox(Context context, String mpId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        int i = 0;
        BdpLogger.i("ScBoxIniter", "initScBox");
        if (isInit) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/StarkContainer/Unity/");
        sb.append(mpId);
        sb.append('/');
        String[] strArr = {StringBuilderCache.release(sb)};
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("/StarkContainer/_userdata/Unity/");
        sb2.append(mpId);
        sb2.append('/');
        arrayList.add(StringBuilderCache.release(sb2));
        arrayList.add("/StarkContainer/_nativeGame/native_settings.txt");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("/StarkContainer/Unity/");
        sb3.append(mpId);
        sb3.append('/');
        arrayList.add(StringBuilderCache.release(sb3));
        arrayList.add("/cache/CASESENSITIVETEST");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
            String absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "it.absolutePath");
            if (absolutePath.length() > 0) {
                String absolutePath2 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "it.absolutePath");
                arrayList.add(absolutePath2);
            }
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
            String absolutePath3 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath3, "it.absolutePath");
            if (absolutePath3.length() > 0) {
                String absolutePath4 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath4, "it.absolutePath");
                arrayList.add(absolutePath4);
            }
        }
        String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
        String[] strArr3 = {"/StarkContainer/_ucshared/"};
        SCBoxConfig sCBoxConfig = new SCBoxConfig(defaultConfigSwitch, strArr, strArr2, strArr3);
        SCBoxConfig config = getConfig(mpId);
        if (config != null) {
            String[] hookPaths = config.getHookPaths();
            if (hookPaths != null) {
                strArr = hookPaths;
            }
            config.setHookPaths(strArr);
            String[] allowReadPaths = config.getAllowReadPaths();
            if (allowReadPaths != null) {
                strArr2 = allowReadPaths;
            }
            config.setAllowReadPaths(strArr2);
            String[] forbiddenWritePaths = config.getForbiddenWritePaths();
            if (forbiddenWritePaths != null) {
                strArr3 = forbiddenWritePaths;
            }
            config.setForbiddenWritePaths(strArr3);
            sCBoxConfig = config;
        }
        if (!sCBoxConfig.getSwitch()) {
            BdpLogger.i("ScBoxIniter", "initScBox switch is false");
            return;
        }
        int iLIZ = SCBox.LIZ(DebugUtil.isLocalTest());
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("initScBox result -->");
        sb4.append(iLIZ);
        BdpLogger.i("ScBoxIniter", StringBuilderCache.release(sb4));
        String[] hookPaths2 = sCBoxConfig.getHookPaths();
        if (hookPaths2 != null && hookPaths2.length != 0) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("setHP -->");
            i = 0;
            sb5.append(ArraysKt___ArraysKt.joinToString$default(hookPaths2, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
            BdpLogger.i("ScBoxIniter", StringBuilderCache.release(sb5));
            SCBox.LIZIZ(hookPaths2);
        }
        String[] allowReadPaths2 = sCBoxConfig.getAllowReadPaths();
        if (allowReadPaths2 != null && allowReadPaths2.length != 0) {
            Object[] objArr = new Object[1];
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("setAP -->");
            i = i;
            sb6.append(ArraysKt___ArraysKt.joinToString$default(allowReadPaths2, (CharSequence) null, (CharSequence) null, (CharSequence) null, i, (CharSequence) null, (Function1) null, 63, (Object) null));
            objArr[i] = StringBuilderCache.release(sb6);
            BdpLogger.i("ScBoxIniter", objArr);
            SCBox.LIZJ(allowReadPaths2);
        }
        String[] forbiddenWritePaths2 = sCBoxConfig.getForbiddenWritePaths();
        if (forbiddenWritePaths2 != null && forbiddenWritePaths2.length != 0) {
            Object[] objArr2 = new Object[1];
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("setFP -->");
            sb7.append(ArraysKt___ArraysKt.joinToString$default(forbiddenWritePaths2, (CharSequence) null, (CharSequence) null, (CharSequence) null, i, (CharSequence) null, (Function1) null, 63, (Object) null));
            objArr2[i] = StringBuilderCache.release(sb7);
            BdpLogger.i("ScBoxIniter", objArr2);
            SCBox.LIZLLL(forbiddenWritePaths2);
        }
        isInit = true;
        Object[] objArr3 = new Object[1];
        objArr3[i] = "setPath finish";
        BdpLogger.i("ScBoxIniter", objArr3);
    }
}
