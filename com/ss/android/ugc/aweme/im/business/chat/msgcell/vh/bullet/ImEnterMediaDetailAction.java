package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet;

import X.AbstractC574950Ma2;
import X.ActivityC1738430vEM;
import X.C0MPJ;
import X.C1712170uY0;
import X.C1732430v4g;
import X.C1732450v4i;
import X.C1745320vPT;
import X.C1754270vdu;
import X.C1847680y4Z;
import X.C559630LqQ;
import X.C574940Ma1;
import X.C574970Ma4;
import X.C579310Mh4;
import X.InterfaceC1732470v4k;
import X.InterfaceC1738540vEX;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.root.HalfChatDialogFragment;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeSession;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes6.dex */
public final class ImEnterMediaDetailAction implements IRouteAction {
    public static final C574970Ma4 Companion = new Object() { // from class: X.0Ma4
    };

    public final void logVideoPlayFailed(Boolean bool, String str, Message message) {
        String str2;
        String strLIZ;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            str2 = "chat_half";
        } else {
            str2 = "chat";
        }
        C1847680y4Z c1847680y4Z = C1847680y4Z.LIZIZ;
        if (message != null) {
            strLIZ = C1712170uY0.LIZ(message);
        } else {
            strLIZ = null;
        }
        c1847680y4Z.LJIIJJI(str2, "ImEnterMediaDetailAction", strLIZ, message, bool2, str, "");
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v48, types: [T, java.lang.Boolean] */
    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        FragmentActivity fragmentActivity;
        SessionInfo sessionInfoLJJIZ;
        HalfChatDialogFragment halfChatDialogFragment;
        InterfaceC1738540vEX halfChatRoomFragment;
        Long longOrNull;
        boolean z;
        Message originMsg;
        Long lValueOf;
        ShareMergeSession shareMergeSession;
        String asString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url=");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        if (str == null) {
            return null;
        }
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) validTopActivity;
            } else {
                fragmentActivity = null;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("activity=");
        sb2.append(fragmentActivity);
        sb2.append(", context=");
        sb2.append(context);
        IMLog.i(StringBuilderCache.release(sb2));
        if (fragmentActivity == null) {
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (fragmentActivity instanceof ActivityC1738430vEM) {
            objectRef.element = Boolean.FALSE;
            sessionInfoLJJIZ = ((ActivityC1738430vEM) fragmentActivity).f;
        } else {
            Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("half_chat_dialog_fragment");
            if (!(fragmentFindFragmentByTag instanceof HalfChatDialogFragment) || (halfChatDialogFragment = (HalfChatDialogFragment) fragmentFindFragmentByTag) == null || (halfChatRoomFragment = halfChatDialogFragment.getHalfChatRoomFragment()) == null || (sessionInfoLJJIZ = halfChatRoomFragment.u8()) == null) {
                C579310Mh4.LIZJ().getClass();
                sessionInfoLJJIZ = C1754270vdu.LIZIZ().LJJIZ(fragmentActivity, false, false);
            }
            objectRef.element = Boolean.TRUE;
        }
        if (sessionInfoLJJIZ == null) {
            IMLog.LIZJ("sessionInfo=null");
            return null;
        }
        Uri uri = Uri.parse(str);
        JsonObject jsonObject = (JsonObject) GsonUtil.LJII(JsonObject.class, uri.getQueryParameter("extra_params"));
        Bundle bundle2 = new Bundle();
        if (jsonObject != null) {
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                if (entry != null && entry.getKey() != null && entry.getValue() != null) {
                    String key = entry.getKey();
                    try {
                        asString = entry.getValue().getAsString();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.vh.bul.ime5", "op", "java/lang/Throwable", ProfileManager.VERSION);
                        C559630LqQ.LJI(th, false, false, 14);
                        asString = "";
                    }
                    bundle2.putString(key, asString);
                }
            }
        }
        String queryParameter = uri.getQueryParameter("message_id");
        if (queryParameter != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter);
        } else {
            longOrNull = null;
        }
        String queryParameter2 = uri.getQueryParameter("is_single");
        if (queryParameter2 != null && Integer.parseInt(queryParameter2) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (longOrNull == null) {
            IMLog.LIZJ("msgIdLong=null");
            return null;
        }
        C574940Ma1 c574940Ma1 = new C574940Ma1(this, objectRef, fragmentActivity, sessionInfoLJJIZ, z, bundle2);
        if (sessionInfoLJJIZ.isShareMerge()) {
            if ((sessionInfoLJJIZ instanceof ShareMergeSession) && (shareMergeSession = (ShareMergeSession) sessionInfoLJJIZ) != null) {
                originMsg = shareMergeSession.getOriginMsg();
            } else {
                originMsg = null;
            }
            AbstractC574950Ma2 abstractC574950Ma2LIZ = C0MPJ.LIZ(originMsg);
            String originConversationId = ((ShareMergeSession) sessionInfoLJJIZ).getOriginConversationId();
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(longOrNull);
            if (originMsg != null) {
                lValueOf = Long.valueOf(originMsg.getMsgId());
            } else {
                lValueOf = null;
            }
            abstractC574950Ma2LIZ.LIZJ(originConversationId, listListOf, c574940Ma1, lValueOf);
            return null;
        }
        C1745320vPT.LIZ().LJ(CollectionsKt__CollectionsJVMKt.listOf(longOrNull), "ImEnterMediaDetailAction.open", c574940Ma1);
        return null;
    }

    public final void goToDetailFeed(Context context, final Message message, String str, SessionInfo sessionInfo, boolean z, Bundle bundle, final Boolean bool) {
        List listMutableListOf;
        AdapterController adapterController = (AdapterController) InjectionViewModelKt.LIZIZ(context, "DelegateAdapter");
        if (adapterController == null || (listMutableListOf = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(message);
        }
        C1732450v4i c1732450v4i = new C1732450v4i();
        c1732450v4i.LIZJ = new InterfaceC1732470v4k() { // from class: X.0Ma3
            @Override // X.InterfaceC1732470v4k
            public final void onFailed(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.LIZ.logVideoPlayFailed(bool, reason, message);
            }
        };
        C1732430v4g.LIZLLL(null, context, message, str, z, null, sessionInfo, listMutableListOf, bundle, false, false, c1732450v4i, null);
    }
}
