package com.ss.android.ugc.aweme.property;

import X.C409750FvG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("annual_activity_template_list")
/* loaded from: classes2.dex */
public final class AnnualActivityTemplateConfig {
    public static final Map<String, String> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(ProfileManager.VERSION, "7433071780664705078"), TuplesKt.to("2", "7433071890115067954"), TuplesKt.to("3", "7433072074454728754"), TuplesKt.to("4", "7433072110215364643"), TuplesKt.to("5", "7433072175445180454"), TuplesKt.to("6", "7433072262737035305"), TuplesKt.to("7", "7433072343049568296"), TuplesKt.to("8", "7433073288739291162"), TuplesKt.to(GeckoXAdapter.DEFAULT_BUCKET_ID, "7433072515489988634"), TuplesKt.to("10", "7433072596318421033"));

    @Group(isDefault = true, value = "默认")
    public static final C409750FvG LIZ = new C409750FvG(LIZIZ);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(432));

    public static String LIZ(int i) {
        Object next;
        Map<String, String> mapLIZ = ((C409750FvG) LIZJ.getValue()).LIZ();
        if (mapLIZ == null || mapLIZ.isEmpty()) {
            mapLIZ = LIZIZ;
        }
        if (mapLIZ.containsKey(String.valueOf(i))) {
            return mapLIZ.get(String.valueOf(i));
        }
        Iterator<T> it = mapLIZ.entrySet().iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                String str = (String) ((Map.Entry) next).getKey();
                do {
                    Object next2 = it.next();
                    String str2 = (String) ((Map.Entry) next2).getKey();
                    if (str.compareTo(str2) < 0) {
                        next = next2;
                        str = str2;
                    }
                } while (it.hasNext());
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return null;
        }
        return (String) entry.getValue();
    }
}
