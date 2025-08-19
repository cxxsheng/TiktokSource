package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.long_press_panel.ILPPConfigSceneExtension;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

@ABKey("lpp_function_config")
/* loaded from: classes18.dex */
public final class LPPFunctionConfig {

    @Group(isDefault = true, value = "线上对照")
    public static final LPPFunctionConfigData LIZ = new LPPFunctionConfigData(0, new String[0]);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LPPFunctionConfig$lppAllConfigSceneExtensionList$2) new Function0<List<String>>() { // from class: com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfig$lppAllConfigSceneExtensionList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<String> invoke() {
            ArrayList arrayList = new ArrayList();
            ServiceManager.get();
            Set<ILPPConfigSceneExtension> setCom_ss_android_ugc_aweme_feed_long_press_panel_ILPPConfigSceneExtension = MonsterSingleTon.com_ss_android_ugc_aweme_feed_long_press_panel_ILPPConfigSceneExtension(true);
            Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_long_press_panel_ILPPConfigSceneExtension, "getServices(...)");
            for (ILPPConfigSceneExtension iLPPConfigSceneExtension : setCom_ss_android_ugc_aweme_feed_long_press_panel_ILPPConfigSceneExtension) {
                if (!iLPPConfigSceneExtension.LIZ().isEmpty()) {
                    arrayList.addAll(iLPPConfigSceneExtension.LIZ());
                }
            }
            return arrayList;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(423));

    public static final class LPPFunctionConfigData {

        @SerializedName("lpp_function_config_scene_list")
        public final String[] lppFunctionConfigSceneList;

        @SerializedName("lpp_function_config_style")
        public final int lppFunctionConfigStyle;

        public final LPPFunctionConfigData copy(int i, String[] lppFunctionConfigSceneList) {
            Intrinsics.checkNotNullParameter(lppFunctionConfigSceneList, "lppFunctionConfigSceneList");
            return new LPPFunctionConfigData(i, lppFunctionConfigSceneList);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LPPFunctionConfigData)) {
                return false;
            }
            LPPFunctionConfigData lPPFunctionConfigData = (LPPFunctionConfigData) obj;
            return this.lppFunctionConfigStyle == lPPFunctionConfigData.lppFunctionConfigStyle && Intrinsics.areEqual(this.lppFunctionConfigSceneList, lPPFunctionConfigData.lppFunctionConfigSceneList);
        }

        public int hashCode() {
            return (this.lppFunctionConfigStyle * 31) + Arrays.hashCode(this.lppFunctionConfigSceneList);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LPPFunctionConfigData(lppFunctionConfigStyle=");
            sb.append(this.lppFunctionConfigStyle);
            sb.append(", lppFunctionConfigSceneList=");
            sb.append(Arrays.toString(this.lppFunctionConfigSceneList));
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String[] getLppFunctionConfigSceneList() {
            return this.lppFunctionConfigSceneList;
        }

        public final int getLppFunctionConfigStyle() {
            return this.lppFunctionConfigStyle;
        }

        public LPPFunctionConfigData() {
            this(0, new String[0]);
        }

        public LPPFunctionConfigData(int i, String[] lppFunctionConfigSceneList) {
            Intrinsics.checkNotNullParameter(lppFunctionConfigSceneList, "lppFunctionConfigSceneList");
            this.lppFunctionConfigStyle = i;
            this.lppFunctionConfigSceneList = lppFunctionConfigSceneList;
        }
    }

    public static boolean LIZIZ() {
        if (!ArraysKt___ArraysKt.contains(((LPPFunctionConfigData) LIZJ.getValue()).getLppFunctionConfigSceneList(), "default") && !((List) LIZIZ.getValue()).contains("default") && !LPPFunctionConfigV2.LIZIZ()) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(String enterFromWithSubScene) {
        boolean z;
        Intrinsics.checkNotNullParameter(enterFromWithSubScene, "enterFromWithSubScene");
        Lazy lazy = LIZJ;
        if (((LPPFunctionConfigData) lazy.getValue()).getLppFunctionConfigStyle() != 0 && ArraysKt___ArraysKt.contains(((LPPFunctionConfigData) lazy.getValue()).getLppFunctionConfigSceneList(), "common")) {
            z = true;
        } else {
            z = false;
        }
        if (!z && ((((LPPFunctionConfigData) lazy.getValue()).getLppFunctionConfigStyle() == 0 || !ArraysKt___ArraysKt.contains(((LPPFunctionConfigData) lazy.getValue()).getLppFunctionConfigSceneList(), enterFromWithSubScene)) && !ArraysKt___ArraysKt.contains(((LPPFunctionConfigData) lazy.getValue()).getLppFunctionConfigSceneList(), "default"))) {
            Lazy lazy2 = LIZIZ;
            if (!((List) lazy2.getValue()).contains(enterFromWithSubScene) && !((List) lazy2.getValue()).contains("default") && !LPPFunctionConfigV2.LIZ(enterFromWithSubScene)) {
                return false;
            }
        }
        return true;
    }
}
