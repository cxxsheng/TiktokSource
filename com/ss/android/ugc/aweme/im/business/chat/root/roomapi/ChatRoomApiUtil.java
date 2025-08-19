package com.ss.android.ugc.aweme.im.business.chat.root.roomapi;

import X.C01NR;
import X.C0UYX;
import X.C1008460cEz;
import X.C1709670uTy;
import X.C262330A9s;
import X.C405620Fob;
import X.C408040FsV;
import X.C548850LXs;
import X.C559630LqQ;
import X.C581570Mki;
import Y.AContinuationS270S0000000_34;
import Y.AContinuationS679S0100000_34;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParseException;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.poi.ShareCardResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.sharecomment.CommentShareStatusResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.ReplyFeedbackPopup;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import io.reactivex.Observable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import retrofit2.http.Body;

/* loaded from: classes29.dex */
public class ChatRoomApiUtil {
    public static final ChatRoomApi LIZ = (ChatRoomApi) PlatformAbility.LIZIZ.getNetwork().LIZ(ChatRoomApi.class, Constants.LIZ);

    public static Observable<ReplyFeedbackPopup> replyFeedPopup(@Body C408040FsV c408040FsV) {
        return LIZ.replyFeedPopup(c408040FsV);
    }

    public static Observable<BaseResponse> setMessageExt(@Body C405620Fob c405620Fob) {
        return LIZ.setMessageExt(c405620Fob);
    }

    public static void LIZIZ(Callback<List<Emoji>> callback) {
        if (PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON()) {
            return;
        }
        Task.whenAny(Arrays.asList(LIZ.fetchGreetEmoji().continueWith(new AContinuationS270S0000000_34(0)), Task.delay(1000L).continueWith(new AContinuationS270S0000000_34(1)))).continueWith(new AContinuationS679S0100000_34((Callback) callback, 19), Task.UI_THREAD_EXECUTOR);
    }

    public static Map<String, Map<String, Integer>> LIZLLL(IMUser iMUser) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        String strValueOf = String.valueOf(51L);
        if (iMUser == null) {
            map2.put(strValueOf, 0);
        } else if (iMUser.getRoleIds() != null && !iMUser.getRoleIds().isEmpty() && iMUser.getRoleIds().contains(51L)) {
            map2.put(strValueOf, 1);
        } else {
            map2.put(strValueOf, 2);
        }
        try {
            map.put("user_role_info_map", map2);
            return map;
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.roomapi.cha6", "gserusrol1i", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            C559630LqQ.LIZJ(e);
            return null;
        }
    }

    public static String LJFF(IMUser iMUser) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (iMUser == null) {
            map2.put("commerce_role", "0");
        } else if (iMUser.isEnterprise()) {
            map2.put("commerce_role", ProfileManager.VERSION);
        } else {
            map2.put("commerce_role", "2");
        }
        try {
            map.put("user_role_info_map", GsonUtil.LJIIJJI(map2));
            return GsonUtil.LJIIJJI(map);
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.roomapi.cha6", "gusrol1i", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            C559630LqQ.LIZJ(e);
            return "";
        }
    }

    public static Observable<CommentShareStatusResponse> LIZJ(long j, List<String> list) {
        String strLJIIJJI = GsonUtil.LJIIJJI(list);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"comment_id_list\":");
        sb.append(strLJIIJJI);
        sb.append("}");
        return LIZ.getCommentStatusInfo(j, StringBuilderCache.release(sb));
    }

    public static Observable<ShareCardResponse> LJ(long j, Map<Integer, C0UYX> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"dynamic_ids\":");
        sb.append(GsonUtil.LJIIJJI(map));
        sb.append("}");
        return LIZ.getShareCardInfo(j, StringBuilderCache.release(sb));
    }

    public static void LIZ(String str, Callback callback) {
        if (PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON()) {
            return;
        }
        LIZ.fetchFastReplyGreetEmoji("", str).continueWith(new AContinuationS679S0100000_34(callback, 25), Task.UI_THREAD_EXECUTOR);
    }

    public static Observable LJII(Long l, boolean z, String str, String str2) {
        int i;
        long jLongValue;
        ChatRoomApi chatRoomApi = LIZ;
        if (z) {
            i = 2;
        } else {
            i = 3;
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        return chatRoomApi.modifySmartAssistant(new C581570Mki(i, str, null, new C262330A9s(jLongValue, str2)));
    }

    public static void LJI(final WeakHandler weakHandler, final Conversation conversation, final IMUser iMUser, final C01NR c01nr, final C1709670uTy c1709670uTy, final String str, final boolean z, final int i, final C548850LXs c548850LXs, final Map map) {
        C1008460cEz.LIZIZ().LIZ(weakHandler, new Callable() { // from class: X.0upz
            public final /* synthetic */ int k = 10;

            /* JADX WARN: Removed duplicated region for block: B:22:0x009b  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x009c  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00c5 A[Catch: ExecutionException -> 0x0146, TryCatch #3 {ExecutionException -> 0x0146, blocks: (B:5:0x002f, B:7:0x004a, B:9:0x0062, B:13:0x0072, B:18:0x0081, B:24:0x00a0, B:25:0x00a8, B:27:0x00c5, B:28:0x00c9, B:30:0x00d3, B:31:0x00d7, B:20:0x008b, B:15:0x0078, B:11:0x0068), top: B:49:0x002f, inners: #1, #2, #4 }] */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00d3 A[Catch: ExecutionException -> 0x0146, TryCatch #3 {ExecutionException -> 0x0146, blocks: (B:5:0x002f, B:7:0x004a, B:9:0x0062, B:13:0x0072, B:18:0x0081, B:24:0x00a0, B:25:0x00a8, B:27:0x00c5, B:28:0x00c9, B:30:0x00d3, B:31:0x00d7, B:20:0x008b, B:15:0x0078, B:11:0x0068), top: B:49:0x002f, inners: #1, #2, #4 }] */
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 344
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC1723320upz.call():java.lang.Object");
            }
        }, 6);
    }
}
