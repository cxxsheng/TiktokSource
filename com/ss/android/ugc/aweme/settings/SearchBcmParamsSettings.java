package com.ss.android.ugc.aweme.settings;

import X.C776080UPr;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("ecom_search_bcm_standard")
/* loaded from: classes13.dex */
public final class SearchBcmParamsSettings {

    @Group(isDefault = true, value = "默认值")
    public static final C776080UPr LIZ = new Object() { // from class: X.0UPr

        @SerializedName("enable")
        public int LIZ = 1;

        @SerializedName("allow_list")
        public List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"search_id", "search_result_id", "list_item_id", "search_third_item_id"});

        public final List<String> LIZ() {
            return this.LIZIZ;
        }

        public final int LIZIZ() {
            return this.LIZ;
        }
    };
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final List<String> LIZLLL;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0UPr] */
    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(936));
        LIZIZ = lazy;
        boolean z = true;
        if (((C776080UPr) lazy.getValue()).LIZIZ() != 1) {
            z = false;
        }
        LIZJ = z;
        List<String> listLIZ = ((C776080UPr) lazy.getValue()).LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZLLL = listLIZ;
    }
}
