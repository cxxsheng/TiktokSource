package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed;

import X.C032S;
import X.C03B7;
import X.C0M32;
import X.C1709040uSx;
import X.C1723450uqC;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class IMShareFeedVideoExtendTrackExtension extends C032S {
    public static volatile IMShareFeedVideoExtendTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "play_time", "video_play_finish"});

    public static IMShareFeedVideoExtendTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (IMShareFeedVideoExtendTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new IMShareFeedVideoExtendTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        IIMAwemeIdProvider iIMAwemeIdProvider;
        Message messageLJIIL;
        String str2;
        String str3;
        String strLJIL;
        Map<String, String> localExt;
        Map<String, String> localExt2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (Intrinsics.areEqual(str, "chat") && (iIMAwemeIdProvider = C0M32.LIZ) != null && (messageLJIIL = iIMAwemeIdProvider.LJIIL(feedViewHolder.getOriginalAweme())) != null) {
            if (Intrinsics.areEqual(eventName, "video_play") || Intrinsics.areEqual(eventName, "play_time")) {
                params.LIZJ(String.valueOf(messageLJIIL.getMsgId()), "message_id", false, "default");
                if (C1709040uSx.LJIILJJIL(messageLJIIL)) {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(messageLJIIL.getConversationId());
                    String str4 = "";
                    if (conversationLJII == null || (localExt2 = conversationLJII.getLocalExt()) == null || (str2 = localExt2.get("format_owner_id")) == null) {
                        str2 = "";
                    }
                    params.LIZJ(str2, "format_owner_id", false, "default");
                    if (conversationLJII == null || (localExt = conversationLJII.getLocalExt()) == null || (str3 = localExt.get("format_id")) == null) {
                        str3 = "";
                    }
                    params.LIZJ(str3, "format_id", false, "default");
                    if (conversationLJII != null && (strLJIL = ConversationExtKt.LJIL(conversationLJII)) != null) {
                        str4 = strLJIL;
                    }
                    params.LIZJ(str4, "format_digital_human_id", false, "default");
                } else {
                    params.LIZJ(C1709040uSx.LIZ(messageLJIIL), "format_owner_id", false, "default");
                }
            }
            if (C1709040uSx.LJIILL(messageLJIIL)) {
                params.LIZJ(ProfileManager.VERSION, "is_ai_pet_msg", false, "default");
                params.LIZJ("hamlet", "params_for_special", false, "default");
            }
        }
    }
}
