package com.ss.android.ugc.aweme.im.sdk.chat.media.mango;

import X.C1848810y6O;
import X.InterfaceC1745160vPD;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes5.dex */
public final class EffectShootRoute extends BaseActionbarRoute {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Activity activity;
        Integer intOrNull;
        Long longOrNull;
        boolean z;
        Integer intOrNull2;
        Integer intOrNull3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        try {
            MutableLiveData<EffectPanelData> mutableLiveData = EffectListStore.LIZ;
            EffectListStore.LIZJ();
            String param = getParam("sticker_id");
            String param2 = getParam("effect_type");
            String param3 = getParam("id");
            String param4 = getParam("conversation_id");
            String param5 = getParam("conversation_short_id");
            String param6 = getParam("conversation_type");
            String param7 = getParam("enter_from");
            String param8 = getParam("enter_method");
            String param9 = getParam("ug_task_id");
            String param10 = getParam("ug_task_token");
            String param11 = getParam("ug_task_group");
            String param12 = getParam("share_image_url");
            IMLog.i("mango/route/shoot, param = effectId=" + param + ", conversationId=" + param4 + ", conversationShortId=" + param5 + ", conversationType=" + param6 + ", enterFrom=" + param7 + ", enterMethod=" + param8 + ", ugTaskId=" + param9 + ", ugTaskToken=" + param10 + ",ugTaskGroup=" + param11 + ", context=" + context + ", effectType=" + param2 + ", shareImageUrl=" + param12);
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (activity != null) {
                IMLog.i("mango/route/shoot, real shoot");
                if (param3 == null) {
                    intOrNull = null;
                } else {
                    intOrNull = null;
                    EffectListStore.LIZLLL(2, param, param3, null, null);
                }
                InterfaceC1745160vPD avTools = PlatformAbility.LIZIZ.getAvTools();
                if (param5 != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(param5);
                } else {
                    longOrNull = intOrNull;
                }
                if (param6 != null) {
                    intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(param6);
                }
                boolean z2 = true;
                if (param2 != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(param2)) != null && intOrNull3.intValue() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                avTools.LJJI(activity, param4, longOrNull, intOrNull, param, z, param3, param9, param10, param11, param7, param8, param12);
                if (param2 == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(param2)) == null || intOrNull2.intValue() != 2) {
                    z2 = false;
                }
                if (!z2) {
                    C1848810y6O.LIZ(param, param8);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.med.man10.eff34", "doact", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mango/route/shoot, error = ");
            sb.append(e);
            IMLog.i(StringBuilderCache.release(sb));
        }
        return Boolean.TRUE;
    }
}
