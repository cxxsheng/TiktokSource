package com.ss.android.ugc.aweme.im.business.chat.root.preload.loader;

import X.AbstractC1712730uYu;
import X.C0FF8;
import X.C1866710yZG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ConversationCellSmartPredictHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.ChatEarlyPreloadParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS49S2100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SingleChatUserInfoPreloader extends AbstractC1712730uYu {
    public static final SingleChatUserInfoPreloader LIZIZ = new SingleChatUserInfoPreloader();
    public static final Map<String, Boolean> LIZJ = new LinkedHashMap();
    public static final Map<String, IMUser> LIZLLL = new LinkedHashMap();
    public static final Map<String, Function1<IMUser, Unit>> LJ = new LinkedHashMap();

    @Override // X.AbstractC1712730uYu
    public final boolean LJIIIIZZ() {
        return ConvCellSmartPredictConfig.LIZIZ();
    }

    @Override // X.AbstractC1712730uYu
    public final void LIZJ() {
        super.LIZJ();
        ((LinkedHashMap) LIZJ).clear();
        ((LinkedHashMap) LIZLLL).clear();
        ((LinkedHashMap) LJ).clear();
    }

    @JvmStatic
    public static final boolean LJIIIZ(String str) {
        if (str != null && str.length() != 0) {
            return Intrinsics.areEqual(((LinkedHashMap) LIZJ).get(str), Boolean.TRUE);
        }
        IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
        IMModuleTag iMModuleTag2 = ImPreloadHelper.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conversationId=");
        sb.append(str);
        IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb));
        return false;
    }

    @Override // X.AbstractC1712730uYu
    public final void LIZLLL(ChatEarlyPreloadParam p, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        LJIIJJI(p.getSessionId(), p.getChatType(), p.getImUser(), preloadScene);
    }

    @Override // X.AbstractC1712730uYu
    public final void LJFF(SessionInfo sessionInfo, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        LJIIJJI(sessionInfo.getConversationId(), sessionInfo.getChatType(), sessionInfo.getSingleChatFromUser(), preloadScene);
    }

    @Override // X.AbstractC1712730uYu
    public final void LJI(int i, String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        super.LJI(i, cid);
        LIZJ.remove(cid);
        LIZLLL.remove(cid);
        LJ.remove(cid);
    }

    public static void LJIIJ(String str, boolean z) {
        if (z) {
            C1866710yZG.LJFF("im_chat_user_prefetch", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("success", ProfileManager.VERSION)));
        } else {
            C1866710yZG.LJFF("im_chat_user_prefetch", MapsKt__MapsKt.mapOf(TuplesKt.to("success", "0"), TuplesKt.to("failure_reason", str)));
        }
    }

    @JvmStatic
    public static final void LJIIL(String conversationId, Function1<? super IMUser, Unit> callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = ((LinkedHashMap) LIZLLL).get(conversationId);
        if (obj != 0) {
            callback.invoke(obj);
            LJ.remove(conversationId);
        } else {
            LJ.put(conversationId, callback);
        }
    }

    @Override // X.AbstractC1712730uYu
    public final boolean LIZ(String cid, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        if (ConversationCellSmartPredictHelper.LIZ(cid)) {
            LIZJ.remove(cid);
            LIZLLL.remove(cid);
            LJ.remove(cid);
            return true;
        }
        super.LIZ(cid, preloadScene);
        return false;
    }

    public final void LJIIJJI(String str, int i, IMUser iMUser, PreloadScene preloadScene) {
        String secUid;
        String str2;
        if (i != 0) {
            IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("skipped in non single chat (");
            sb.append(i);
            sb.append(')');
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        if (str != null && str.length() != 0) {
            if (iMUser == null) {
                LJIIJ("param_user_null", false);
                return;
            }
            String uid = iMUser.getUid();
            if ((uid == null || uid.length() == 0) && ((secUid = iMUser.getSecUid()) == null || secUid.length() == 0)) {
                LJIIJ("param_user_id_null", false);
                return;
            }
            LIZJ.put(str, Boolean.TRUE);
            if (preloadScene == PreloadScene.SMART_PREDICT) {
                str2 = "im_conv_smart_predict_preload";
            } else {
                str2 = "im_conv_start_preload";
            }
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = iMUser.getUid();
            c0ff8.LIZ.LIZIZ = iMUser.getSecUid();
            c0ff8.LIZ.LJ = "SingleChatUserInfoPreloader-preload";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS49S2100000_34(str2, iMUser, str, 2));
            return;
        }
        LJIIJ("conversationId_empty", false);
    }
}
