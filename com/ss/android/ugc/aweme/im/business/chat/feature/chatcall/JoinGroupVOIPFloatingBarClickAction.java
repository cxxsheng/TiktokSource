package com.ss.android.ugc.aweme.im.business.chat.feature.chatcall;

import X.C1722860upF;
import X.C1866710yZG;
import X.InterfaceC1722600uop;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupAVCallServiceLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class JoinGroupVOIPFloatingBarClickAction implements IRouteAction {
    public static final C1722860upF Companion = new Object() { // from class: X.0upF
    };
    public static final IMModuleTag TAG = IMModuleTag.NewFloatingBarClick;

    private final void mobForLive(String str, String str2) {
        Uri uri = Uri.parse(str2);
        logLiveEvent(str, uri.getQueryParameter("room_id"), uri.getQueryParameter("anchor_id"), uri.getQueryParameter("enter_method"), uri.getQueryParameter("enter_from_merge"), uri.getQueryParameter("chat_type"), uri.getQueryParameter("conversation_id"));
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        GroupAVCallServiceLogic groupAVCallServiceLogic;
        IMModuleTag iMModuleTag = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open: url: ");
        sb.append(str);
        sb.append(", extra: ");
        sb.append(bundle);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter("conversation_id");
                if (queryParameter != null && queryParameter.length() != 0) {
                    String enterFrom = uri.getQueryParameter("enter_from");
                    if (enterFrom != null && enterFrom.length() != 0) {
                        String clickFrom = uri.getQueryParameter("click_from");
                        if (clickFrom != null && clickFrom.length() != 0) {
                            boolean zAreEqual = Intrinsics.areEqual(uri.getQueryParameter("is_video"), ProfileManager.VERSION);
                            if (context != null && (groupAVCallServiceLogic = (GroupAVCallServiceLogic) RipsDslKt.getRipsService(context, GroupAVCallServiceLogic.class, RipsScene.ChatRoom)) != null) {
                                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                                Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
                                InterfaceC1722600uop interfaceC1722600uop = groupAVCallServiceLogic.g;
                                if (interfaceC1722600uop != null) {
                                    interfaceC1722600uop.LJ(enterFrom, clickFrom, zAreEqual);
                                }
                                mobForLive("play", str);
                                return null;
                            }
                            IMLog2.LIZJ(TAG, "open: groupAVCallServiceLogic is null");
                            return null;
                        }
                        IMLog2.LIZJ(TAG, "open: click_from is null or empty");
                        return null;
                    }
                    IMLog2.LIZJ(TAG, "open: enter_from is null or empty");
                    return null;
                }
                IMLog2.LIZJ(TAG, "open: cid is null or empty");
                return null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.chatcall.JoinGroupVOIPFloatingBarClickAction", "op", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZJ(TAG, String.valueOf(e.getMessage()));
        }
        return null;
    }

    public final void logLiveEvent(String event, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(event, "event");
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        map.put("room_id", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("anchor_id", str2);
        if (str4 == null) {
            str4 = "";
        }
        map.put("enter_from_merge", str4);
        if (str3 == null) {
            str3 = "";
        }
        map.put("enter_method", str3);
        if (str5 == null) {
            str5 = "";
        }
        map.put("chat_type", str5);
        if (str6 == null) {
            str6 = "";
        }
        map.put("conversation_id", str6);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_live_");
        sb.append(event);
        C1866710yZG.LJFF(StringBuilderCache.release(sb), map);
    }
}
