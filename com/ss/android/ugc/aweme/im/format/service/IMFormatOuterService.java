package com.ss.android.ugc.aweme.im.format.service;

import X.C1707730uQq;
import com.bytedance.android.format.service.IFormatSDKService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.service.IIMFormatOutService;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class IMFormatOuterService implements IIMFormatOutService {
    public static volatile IMFormatOuterService LIZ;

    public static IMFormatOuterService LIZJ() {
        if (LIZ == null) {
            synchronized (IMFormatOuterService.class) {
                if (LIZ == null) {
                    LIZ = new IMFormatOuterService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMFormatOutService
    public final Pair<Boolean, String> LIZIZ(long j) {
        boolean zAreEqual;
        Unit unit;
        Object next;
        SessionInfo sessionInfo;
        RipsChatRoomFragment ripsChatRoomFragment;
        SessionInfo sessionInfo2;
        String conversationId = "";
        Map<String, WeakReference<RipsChatRoomFragment>> map = RipsChatRoomFragment.q;
        Iterator it = ((LinkedHashMap) RipsChatRoomFragment.q).values().iterator();
        while (true) {
            zAreEqual = false;
            unit = null;
            if (it.hasNext()) {
                next = it.next();
                RipsChatRoomFragment ripsChatRoomFragment2 = (RipsChatRoomFragment) ((Reference) next).get();
                if (ripsChatRoomFragment2 != null && (sessionInfo2 = ripsChatRoomFragment2.getSessionInfo()) != null && sessionInfo2.isFormatChat()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Reference reference = (Reference) next;
        if (reference != null && (ripsChatRoomFragment = (RipsChatRoomFragment) reference.get()) != null) {
            sessionInfo = ripsChatRoomFragment.getSessionInfo();
        } else {
            sessionInfo = null;
        }
        if (!(sessionInfo instanceof SingleSessionInfo)) {
            sessionInfo = null;
        }
        if (sessionInfo != null) {
            try {
                String extraJson = sessionInfo.getExtraJson();
                if (extraJson != null) {
                    String strOptString = new JSONObject(extraJson).optString("format_bot_id", "");
                    if (StringExtKt.isNotNullOrEmpty(strOptString) && strOptString != null) {
                        zAreEqual = Intrinsics.areEqual(strOptString, String.valueOf(j));
                        conversationId = sessionInfo.getConversationId();
                        unit = Unit.INSTANCE;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.se.imf9", "isroexi1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(unit);
        return new Pair<>(Boolean.valueOf(zAreEqual), conversationId);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMFormatOutService
    public final void LIZ(String query, String conversationId, String messageMethod, String enterFrom) {
        ILive live;
        IFormatSDKService formatSDKService;
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (formatSDKService = live.getFormatSDKService()) != null && formatSDKService.useNativeProfile()) {
            EventBusWrapper.post(new C1707730uQq(query, conversationId, messageMethod, enterFrom));
        }
    }
}
