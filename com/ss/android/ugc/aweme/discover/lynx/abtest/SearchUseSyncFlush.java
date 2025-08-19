package com.ss.android.ugc.aweme.discover.lynx.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_use_sync_flush")
/* loaded from: classes13.dex */
public final class SearchUseSyncFlush {

    @Group(english = "", isDefault = true, value = "配置")
    public static final Config LIZ = new Config();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(457));

    public static final class Config implements Serializable {

        @SerializedName(Scene.SCENE_SERVICE)
        public ArrayList<String> scene = new ArrayList<>();

        public final ArrayList<String> getScene() {
            return this.scene;
        }

        public final void setScene(ArrayList<String> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
            this.scene = arrayList;
        }
    }

    public static boolean LIZ(String str) {
        if (str == null) {
            return false;
        }
        return ((Config) LIZIZ.getValue()).getScene().contains(str);
    }
}
