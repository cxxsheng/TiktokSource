package com.ss.android.ugc.aweme.bullet.bridge.im;

import X.AbstractC1506330pC0;
import X.C1720750ulq;
import X.C1848980y6f;
import X.InterfaceC537170KvI;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.group.api.exp.ImJoinGroupReportToastSettings;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URLDecoder;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class OpenConversationMethod extends AbstractC1506330pC0 {
    public final String a;
    public final HashMap<String, InterfaceC537170KvI> b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenConversationMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openConversation";
        this.b = new HashMap<>();
    }

    @Subscribe
    public final void onSelectedChatMsg(C1720750ulq event) throws JSONException {
        InterfaceC537170KvI interfaceC537170KvI;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZJ;
        if (!TextUtils.isEmpty(str) && this.b.containsKey(str) && (interfaceC537170KvI = (InterfaceC537170KvI) TypeIntrinsics.asMutableMap(this.b).remove(str)) != null && !TextUtils.isEmpty(event.LIZIZ)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("msgList", event.LIZIZ);
            if (IMExtensionsKt.isNonNullOrEmpty(event.LIZ)) {
                try {
                    jSONObject.putOpt("rootMsg", event.LIZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.i.ope123", "osel1cha3ms", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Call ");
            sb.append(this.a);
            sb.append(" success");
            interfaceC537170KvI.onSuccess(jSONObject, 1, StringBuilderCache.release(sb));
        }
        HashMap<String, InterfaceC537170KvI> map = this.b;
        if (map == null || map.isEmpty()) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        IMUser iMUser;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        AFLambdaS394S0000000_36 aFLambdaS394S0000000_36 = null;
        if ((context instanceof Activity) && context != null) {
            String strOptString = params.optString(MiPushMessage.KEY_EXTRA);
            if (strOptString != null && strOptString.length() != 0) {
                JSONObject jSONObject = new JSONObject(URLDecoder.decode(strOptString, "utf-8"));
                String strOptString2 = jSONObject.optString("conversation_id");
                String strOptString3 = jSONObject.optString("uid");
                String strOptString4 = jSONObject.optString("nickname");
                if ((strOptString2 == null || strOptString2.length() == 0) && !TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(strOptString4)) {
                    strOptString2 = IMProxy.get().getConversationService().LJIJJ(strOptString3);
                    iMUser = new IMUser();
                    iMUser.setUid(strOptString3);
                    iMUser.setNickName(strOptString4);
                    iMUser.setFake(true);
                } else {
                    iMUser = null;
                }
                if (strOptString2 != null && strOptString2.length() != 0) {
                    this.b.put(strOptString2, iReturn);
                }
                C1848980y6f c1848980y6f = (C1848980y6f) ImJoinGroupReportToastSettings.LIZIZ.getValue();
                if (c1848980y6f == null) {
                    c1848980y6f = ImJoinGroupReportToastSettings.LIZ;
                }
                if (c1848980y6f.LIZ()) {
                    aFLambdaS394S0000000_36 = AFLambdaS394S0000000_36.get$arr$(33);
                }
                EventBusWrapper.register(this);
                IExternalConversationService conversationService = IMProxy.get().getConversationService();
                String strOptString5 = params.optString("msgList");
                Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                String strOptString6 = params.optString("rootMsg");
                Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                conversationService.LJIIIIZZ(context, strOptString2, iMUser, strOptString5, strOptString6, aFLambdaS394S0000000_36);
                return;
            }
            iReturn.onFailed(-1, "Missing extra field");
            return;
        }
        iReturn.onFailed(-2, "Context of jsb is invalid");
    }
}
