package com.ss.android.ugc.aweme.homed;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.service.IPoiHomedService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class PoiHomedService implements IPoiHomedService {
    public static volatile PoiHomedService LIZ;

    public static PoiHomedService LIZIZ() {
        if (LIZ == null) {
            synchronized (PoiHomedService.class) {
                if (LIZ == null) {
                    LIZ = new PoiHomedService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiHomedService
    public final void LIZ(Aweme aweme, Object builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (aweme != null) {
            try {
                String extra = aweme.getExtra();
                if (extra != null && !StringsKt__StringsKt.isBlank(extra)) {
                    Intrinsics.checkNotNull(aweme);
                    String extra2 = aweme.getExtra();
                    Intrinsics.checkNotNull(extra2);
                    if (Intrinsics.areEqual(new JSONObject(extra2).optString("is_from_homed_poi"), ProfileManager.VERSION)) {
                        if (builder instanceof EventMapBuilder) {
                            ((EventMapBuilder) builder).appendParam("page_name", "page_poi_case_detail");
                            ((EventMapBuilder) builder).appendParam("element_type", "be_null");
                            ((EventMapBuilder) builder).appendParam("position", "be_null");
                            ((EventMapBuilder) builder).appendParam("extra_params", "be_null");
                            return;
                        }
                        if (TypeIntrinsics.isMutableMap(builder)) {
                            if (!TypeIntrinsics.isMutableMap(builder)) {
                                builder = null;
                            }
                            Map map = (Map) builder;
                            if (map != null) {
                                map.put("page_name", "page_poi_case_detail");
                                map.put("element_type", "be_null");
                                map.put("position", "be_null");
                                map.put("extra_params", "be_null");
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hom49.poi194", "apsllpar22hom2poi", "java/lang/Exception", ProfileManager.VERSION);
                Ensure.ensureNotReachHere(e, "shishuo.erus's Exception, parse extra failed.");
            }
        }
    }
}
