package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C1382170lxk;
import X.C1708870uSg;
import X.C1711420uWn;
import X.C1734410v7s;
import X.C1734970v8m;
import X.C1735060v8v;
import X.C3259018c;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SendLightInteractionRoute extends BaseActionbarRoute {
    public static final C1734410v7s Companion = new Object() { // from class: X.0v7s
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"conversation_id", "name"});
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return LightInteractionService.LIZIZ.LIZLLL(getParam("name"), SecUidOfIMUserManager.LIZJ(getParam("conversation_id"), "SendLightInteractionRoute-doIsSupport"));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        boolean z;
        SessionInfo sessionInfo;
        Serializable serializable;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        boolean z2 = true;
        if (C3259018c.LIZ && Intrinsics.areEqual(getParam("action_bar"), ProfileManager.VERSION)) {
            z = true;
        } else {
            z = false;
        }
        if (!C1708870uSg.LIZIZ(context) || !Intrinsics.areEqual(getParam("action_bar"), ProfileManager.VERSION)) {
            z2 = false;
        }
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        C1735060v8v c1735060v8v = new C1735060v8v();
        c1735060v8v.LIZJ(getParam("name"));
        String param = getParam("conversation_id");
        String str = "";
        if (param == null) {
            param = "";
        }
        c1735060v8v.LJ(param);
        String param2 = getParam("enter_method");
        if (param2 != null) {
            str = param2;
        }
        c1735060v8v.LJI(new C1734970v8m(str, null, null, null, "chat", false, true, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048494));
        c1735060v8v.LJIIJJI(z);
        c1735060v8v.LJIIJ(z2);
        c1735060v8v.LJII(new C1382170lxk(false, 2));
        lightInteractionService.LIZJ(c1735060v8v.LIZ());
        try {
            serializable = bundle.getSerializable("session_info");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.sc.SendLightInteractionRoute", "doact", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZJ(IMModuleTag.CHAT_ROOM, "SendLightInteractionRoute:get sessionInfo error!");
        }
        if (serializable instanceof SessionInfo) {
            sessionInfo = (SessionInfo) serializable;
        } else {
            sessionInfo = null;
        }
        C1711420uWn.LIZ(sessionInfo, getParam("source"));
        return Boolean.TRUE;
    }
}
