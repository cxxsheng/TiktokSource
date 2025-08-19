package com.ss.android.ugc.aweme.account.business.experiment;

import X.C0VYZ;
import X.C3133013g;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.text.StringsKt__StringsKt;

@ABKey("bind_phone_guide_settings")
/* loaded from: classes13.dex */
public final class GuideBindPhoneExperiment {

    @Group(isDefault = true, value = "默认")
    public static final C0VYZ LIZ = new C0VYZ(-1, 30, 5, 30, 5, "根据相关法律法规要求，为防止账号和内容丢失，请绑定手机号码后再使用", MapsKt__MapsKt.mapOf(TuplesKt.to("/aweme/v1/comment/publish/", UGCMonitor.EVENT_COMMENT), TuplesKt.to("/webcast/room/chat/", "livecomment"), TuplesKt.to("/aweme/v1/create/aweme/", "contribute"), TuplesKt.to("/aweme/v2/douplus/order/create/", "dou+")));
    public static final Lazy LIZIZ;

    static {
        new C0VYZ(0, 30L, 5L, 30L, 5L, "根据相关法律法规要求，为防止账号和内容丢失，请绑定手机号码后再使用", MapsKt__MapsKt.mapOf(TuplesKt.to("/aweme/v1/comment/publish/", UGCMonitor.EVENT_COMMENT), TuplesKt.to("/webcast/room/chat/", "livecomment"), TuplesKt.to("/aweme/v1/create/aweme/", "contribute"), TuplesKt.to("/aweme/v2/douplus/order/create/", "dou+")));
        new C0VYZ(1, 30L, 5L, 30L, 5L, "根据相关法律、法规及政策要求，未绑定手机号将无法正常使用账号功能", MapsKt__MapsKt.mapOf(TuplesKt.to("/aweme/v1/comment/publish/", UGCMonitor.EVENT_COMMENT), TuplesKt.to("/webcast/room/chat/", "livecomment"), TuplesKt.to("/aweme/v1/create/aweme/", "contribute"), TuplesKt.to("/aweme/v2/douplus/order/create/", "dou+")));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(211));
    }

    public static boolean LIZ(String str) {
        if (str != null && str.length() != 0) {
            Iterator<T> it = C3133013g.LIZIZ.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (StringsKt__StringsKt.contains$default((CharSequence) next, (CharSequence) str, false, 2, (Object) null)) {
                    if (next != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
