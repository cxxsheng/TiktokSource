package com.ss.android.ugc.aweme.im.utils.message.interceptor;

import X.AbstractC1727340uwT;
import X.C1724660us9;
import X.C1727330uwS;
import X.InterfaceC1848900y6X;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SchoolAwemeParamsInterceptor extends AbstractC1727340uwT {
    public final C1724660us9 LIZ;

    public SchoolAwemeParamsInterceptor(C1724660us9 c1724660us9) {
        this.LIZ = c1724660us9;
    }

    @Override // X.AbstractC1727340uwT
    public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
        String str;
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(params, "params");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1848900y6X school = PlatformAbility.LIZIZ.getSchool();
        C1724660us9 c1724660us9 = this.LIZ;
        if (c1724660us9 == null || (str = c1724660us9.LIZ) == null) {
            str = "";
        }
        school.LIZJ(null, str, new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.im.utils.message.interceptor.SchoolAwemeParamsInterceptor$fillParams$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3) {
                String key = str2;
                String value = str3;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                try {
                    linkedHashMap.put(key, value);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ut.mes.int2.SchoolAwemeParamsInterceptor$fillParams$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
        });
        return linkedHashMap;
    }
}
