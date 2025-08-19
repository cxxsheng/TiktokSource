package com.ss.android.ugc.aweme.im.sdk.chat.media.mango;

import X.InterfaceC2256421DDh;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class EffectListDialogRoute extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mango/route/dialog, in doAction, context=");
        sb.append(context);
        sb.append(", url=");
        sb.append(url);
        IMLog.i(StringBuilderCache.release(sb));
        MutableLiveData<EffectPanelData> mutableLiveData = EffectListStore.LIZ;
        EffectListStore.LIZJ();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            final String param = getParam("conversation_id");
            final String param2 = getParam("enter_from");
            final String param3 = getParam("enter_method");
            final String param4 = getParam("ug_task_id");
            final String param5 = getParam("ug_task_token");
            final String param6 = getParam("ug_task_group");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mango/route, cid = ");
            sb2.append(param);
            IMLog.i(StringBuilderCache.release(sb2));
            EffectListDialogFragment effectListDialogFragment = new EffectListDialogFragment();
            effectListDialogFragment.setRouteDataDelegate(new InterfaceC2256421DDh() { // from class: X.1DDI
                @Override // X.InterfaceC2256421DDh
                public final boolean LIZJ() {
                    return false;
                }

                @Override // X.InterfaceC2256421DDh
                public final String LIZ() {
                    return param4;
                }

                @Override // X.InterfaceC2256421DDh
                public final String LIZIZ() {
                    return param6;
                }

                @Override // X.InterfaceC2256421DDh
                public final String LIZLLL() {
                    return param5;
                }

                @Override // X.InterfaceC2256421DDh
                public final String getCid() {
                    return param;
                }

                @Override // X.InterfaceC2256421DDh
                public final String getEnterFrom() {
                    return param2;
                }

                @Override // X.InterfaceC2256421DDh
                public final String getEnterMethod() {
                    return param3;
                }
            });
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (!supportFragmentManager.isStateSaved() && !supportFragmentManager.isDestroyed()) {
                effectListDialogFragment.show(supportFragmentManager, (String) null);
            }
        }
        return Boolean.TRUE;
    }
}
