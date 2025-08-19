package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

@ABKey("lpp_function_reverse_config")
/* loaded from: classes18.dex */
public final class LPPFunctionReverseConfig {

    @Group(isDefault = true, value = "线上对照")
    public static final LPPFunctionReverseConfigData LIZ = new LPPFunctionReverseConfigData(new String[0], new String[0]);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(426));

    public static final class LPPFunctionReverseConfigData {

        @SerializedName("function_list")
        public final String[] functionList;

        @SerializedName("scene_list")
        public final String[] sceneList;

        public final LPPFunctionReverseConfigData copy(String[] sceneList, String[] functionList) {
            Intrinsics.checkNotNullParameter(sceneList, "sceneList");
            Intrinsics.checkNotNullParameter(functionList, "functionList");
            return new LPPFunctionReverseConfigData(sceneList, functionList);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LPPFunctionReverseConfigData)) {
                return false;
            }
            LPPFunctionReverseConfigData lPPFunctionReverseConfigData = (LPPFunctionReverseConfigData) obj;
            return Intrinsics.areEqual(this.sceneList, lPPFunctionReverseConfigData.sceneList) && Intrinsics.areEqual(this.functionList, lPPFunctionReverseConfigData.functionList);
        }

        public int hashCode() {
            return (Arrays.hashCode(this.sceneList) * 31) + Arrays.hashCode(this.functionList);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LPPFunctionReverseConfigData(sceneList=");
            sb.append(Arrays.toString(this.sceneList));
            sb.append(", functionList=");
            sb.append(Arrays.toString(this.functionList));
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String[] getFunctionList() {
            return this.functionList;
        }

        public final String[] getSceneList() {
            return this.sceneList;
        }

        public LPPFunctionReverseConfigData() {
            this(new String[0], new String[0]);
        }

        public LPPFunctionReverseConfigData(String[] sceneList, String[] functionList) {
            Intrinsics.checkNotNullParameter(sceneList, "sceneList");
            Intrinsics.checkNotNullParameter(functionList, "functionList");
            this.sceneList = sceneList;
            this.functionList = functionList;
        }
    }
}
