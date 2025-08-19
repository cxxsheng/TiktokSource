package com.ss.android.ugc.aweme.im.business.chat.msgcell.utils;

import X.C0MRP;
import X.C1747110vSM;
import X.C581150Mk2;
import android.view.View;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationExp;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TextGuideNoticeClickSpan extends C0MRP {
    public static void LIZIZ(boolean z) {
        if (z) {
            ThreadPoolHelper.getScheduledExecutor().submit(new Runnable() { // from class: X.0vT3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HashMap map = new HashMap();
                    map.put("show_reason", "first_send_message");
                    map.put("guide_type", "text");
                    map.put("event_type", "open");
                    map.put("enter_from", "chat");
                    C1866710yZG.LJFF("out_app_notify_guide", map);
                }
            });
            PushGuideManager.LJII(PushGuideManager.LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("receive_push_range", 3), TuplesKt.to("social_friend_only_push", 1)));
        }
    }

    @Override // X.C0MRP
    public final void LIZ(View widget, SystemContent.Key key) {
        final String str;
        final String str2;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(key, "key");
        ClickUtils.LIZ.getClass();
        if (NoDoubleClickUtils.isDoubleClick(widget)) {
            return;
        }
        ThreadPoolHelper.getScheduledExecutor().submit(new Runnable() { // from class: X.0vT4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                HashMap map = new HashMap();
                map.put("show_reason", "first_send_message");
                map.put("guide_type", "text");
                map.put("event_type", "click");
                map.put("enter_from", "chat");
                C1866710yZG.LJFF("out_app_notify_guide", map);
            }
        });
        if (C581150Mk2.LIZ) {
            Map<String, String> extra = key.getExtra();
            final String str3 = null;
            if (extra != null) {
                str = extra.get("text_notice");
                str2 = extra.get("group_id");
                str3 = extra.get("rule_id");
            } else {
                str = null;
                str2 = null;
            }
            PushGuideManager.LIZ.getClass();
            PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("text_notice");
            if (pushGuideLJIIJ != null) {
                pushGuideLJIIJ.LJ();
            }
            if (ImPushGuideUnificationExp.LIZIZ().getNotice_use_psort()) {
                C1747110vSM c1747110vSM = new C1747110vSM();
                AFLambdaS365S0000000_12.get$arr$(346);
                c1747110vSM.LIZ = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.utils.TextGuideNoticeClickSpan$onUserClick$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        String str4 = str;
                        if (str4 != null && str4.length() != 0) {
                            PlatformAbility.LIZIZ.getInnerPush().LJIILLIIL(str, MapsKt__MapsKt.hashMapOf(TuplesKt.to("show_reason", "first_send_message"), TuplesKt.to("group_id", str2), TuplesKt.to("rule_id", str3)), new ALambdaS896S0100000_12(this, 383));
                        } else {
                            PlatformAbility.LIZIZ.getInnerPush().LJIIJ(new ALambdaS896S0100000_12(this, 382));
                        }
                        return Unit.INSTANCE;
                    }
                };
                DefaultIMOpenPushService.LJIILIIL().LJIIIIZZ(c1747110vSM);
                return;
            }
            C1747110vSM c1747110vSM2 = new C1747110vSM();
            AFLambdaS365S0000000_12.get$arr$(347);
            c1747110vSM2.LIZ = new ALambdaS865S0100000_34(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID);
            DefaultIMOpenPushService.LJIILIIL().LJIIIIZZ(c1747110vSM2);
            return;
        }
        PushGuideManager.LIZ.getClass();
        PushGuide pushGuideLJIIJ2 = PushGuideManager.LJIIJ("text_notice");
        if (pushGuideLJIIJ2 != null) {
            pushGuideLJIIJ2.LJ();
        }
        C1747110vSM c1747110vSM3 = new C1747110vSM();
        AFLambdaS365S0000000_12.get$arr$(348);
        c1747110vSM3.LIZ = new ALambdaS865S0100000_34(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE);
        DefaultIMOpenPushService.LJIILIIL().LJIIIIZZ(c1747110vSM3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextGuideNoticeClickSpan(int i, String uid, String secUid) {
        super(i, uid, secUid);
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
    }
}
