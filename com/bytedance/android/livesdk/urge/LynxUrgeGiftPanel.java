package com.bytedance.android.livesdk.urge;

import X.C1472005il;
import X.C2359291HGy;
import X.C647380PKr;
import Y.AConsumerS130S0100000_43;
import Y.ADListenerS723S0100000_43;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LynxUrgeGiftPanel extends UrgeGiftPanel {
    public String scheme = "";

    private final String getLynxScheme() {
        return this.scheme;
    }

    @Override // com.bytedance.android.livesdk.urge.UrgeGiftPanel, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C647380PKr.class).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS899S0100000_15(this, 731), 218)), getCd());
    }

    public final void setLynxScheme(String scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        this.scheme = scheme;
    }

    @Override // com.bytedance.android.livesdk.urge.UrgeGiftPanel, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        if (bundle != null && (string = bundle.getString("scheme")) != null) {
            this.scheme = string;
        }
    }

    @Override // com.bytedance.android.livesdk.urge.UrgeGiftPanel, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString("scheme", this.scheme);
    }

    private final void showLynxUrgeGiftPanel(Context context) {
        String str;
        String lynxScheme = getLynxScheme();
        if (TextUtils.isEmpty(lynxScheme)) {
            return;
        }
        if (!isPanelShowLogged()) {
            setPanelShowLogged(true);
            String userId = getUserId();
            String toUserId = getToUserId();
            boolean isReward = getIsReward();
            Intrinsics.checkNotNullParameter(userId, "userId");
            Intrinsics.checkNotNullParameter(toUserId, "toUserId");
            Pair[] pairArr = new Pair[4];
            userId.toString();
            pairArr[0] = TuplesKt.to("user_id", userId);
            toUserId.toString();
            pairArr[1] = TuplesKt.to("anchor_id", toUserId);
            pairArr[2] = TuplesKt.to("author_id", toUserId);
            if (isReward) {
                str = "rewarded";
            } else {
                str = "unrewarded";
            }
            pairArr[3] = TuplesKt.to("button_status", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_update_reward_panel_show", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
        }
        try {
            String toUserId2 = getToUserId();
            toUserId2.toString();
            String userId2 = getUserId();
            userId2.toString();
            Uri uriBuild = Uri.parse(C1472005il.LIZIZ(lynxScheme, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, getTitle()), TuplesKt.to("sec_anchor_id", getToUserSecId()), TuplesKt.to("anchor_id", toUserId2), TuplesKt.to("user_id", userId2)))).buildUpon().build();
            IBrowserService iBrowserService = (IBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
            Intrinsics.checkNotNull(uriBuild);
            iBrowserService.showHybridDialogWithListener(context, uriBuild, new CommonLifecycle() { // from class: X.17xE
                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final boolean onFallback(int i, String errorMessage) {
                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                    return false;
                }
            }, new ADListenerS723S0100000_43(this, 2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.urg3.lyn130", "slyurggipan", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showLynxUrgeGiftPanel error");
            sb.append(e.getMessage());
            ALogger.e("LynxUrgeGiftPanel", StringBuilderCache.release(sb));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context == null) {
            return null;
        }
        showLynxUrgeGiftPanel(context);
        return null;
    }
}
