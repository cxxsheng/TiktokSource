package com.ss.android.ugc.aweme.discover.tabguide;

import X.C1180550giY;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class TabImageViewModel extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final NextLiveData<Map<String, C1180550giY>> a = new NextLiveData<>();
    public final Map<String, ImageGuide> b;
    public final Map<String, String> c;
    public final Lazy d;

    public TabImageViewModel() {
        Map<String, ImageGuide> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.b = mapSynchronizedMap;
        Map<String, String> mapSynchronizedMap2 = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap2, "synchronizedMap(...)");
        this.c = mapSynchronizedMap2;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(226));
        try {
            String string = ((Keva) TabGuideHelper.LJ.getValue()).getString("tab_image_info", "");
            Intrinsics.checkNotNull(string);
            if (string.length() != 0) {
                Map<String, C1180550giY> map = (Map) ((Gson) TabGuideHelper.LIZJ.getValue()).fromJson(string, new TypeToken<Map<String, ? extends C1180550giY>>() { // from class: X.0giW
                }.getType());
                if (map != null) {
                    Iterator<Map.Entry<String, C1180550giY>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        it.next().getValue().LJIIJJI = false;
                    }
                    this.a.postValue(map);
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.tab6.tab15", "gtabimi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
