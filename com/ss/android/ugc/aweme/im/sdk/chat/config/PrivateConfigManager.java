package com.ss.android.ugc.aweme.im.sdk.chat.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes44.dex */
public final class PrivateConfigManager {
    public static final Map<Integer, IPrivateConfig> LIZ = new LinkedHashMap();

    public static boolean LIZIZ(SessionInfo sessionInfo) {
        return LIZ(sessionInfo, PrivateConfigManager$supportAlbumChannelShow$1.INSTANCE);
    }

    public static boolean LIZJ(SessionInfo sessionInfo) {
        return LIZ(sessionInfo, PrivateConfigManager$supportCallChannelsShow$1.INSTANCE);
    }

    public static boolean LJ(IMConsultSessionInfo iMConsultSessionInfo) {
        return LIZ(iMConsultSessionInfo, PrivateConfigManager$supportConsultPhraseStrip$1.INSTANCE);
    }

    public static boolean LJI(SessionInfo sessionInfo) {
        return LIZ(sessionInfo, PrivateConfigManager$supportEnterpriseMarketingTools$1.INSTANCE);
    }

    public static boolean LJII(SessionInfo sessionInfo) {
        return LIZ(sessionInfo, PrivateConfigManager$supportHideSendStatus$1.INSTANCE);
    }

    public static boolean LJIIIIZZ(SessionInfo sessionInfo) {
        return LIZ(sessionInfo, PrivateConfigManager$supportLikeInternal$1.INSTANCE);
    }

    public static boolean LJIIIZ(SessionInfo sessionInfo) {
        return LIZ(sessionInfo, PrivateConfigManager$supportLocationChannelShow$1.INSTANCE);
    }

    public static boolean LJIIJ(SessionInfo sessionInfo) {
        return LIZ(sessionInfo, PrivateConfigManager$supportMyFavoriteAwemeShow$1.INSTANCE);
    }

    public static boolean LJIIL(SessionInfo sessionInfo) {
        return LIZ(sessionInfo, PrivateConfigManager$supportPlayGameKTVFeedShare$1.INSTANCE);
    }

    public static boolean LJIILIIL(SessionInfo sessionInfo) {
        return LIZ(sessionInfo, PrivateConfigManager$supportRedPacketChannelShow$1.INSTANCE);
    }

    public static boolean LJIILJJIL(SessionInfo sessionInfo) {
        return LIZ(sessionInfo, PrivateConfigManager$supportRedirectTrafficExp$1.INSTANCE);
    }

    public static boolean LJIILL(SessionInfo sessionInfo) {
        return LIZ(sessionInfo, PrivateConfigManager$supportShowFollowBar$1.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZLLL(SessionInfo sessionInfo) {
        PrivateConfigManager$supportCameraChannelShow$1 privateConfigManager$supportCameraChannelShow$1 = PrivateConfigManager$supportCameraChannelShow$1.INSTANCE;
        if (sessionInfo != null) {
            Object obj = ((LinkedHashMap) LIZ).get(Integer.valueOf(sessionInfo.getChatType()));
            if (obj != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" isCameraEnable chatType = ");
                sb.append(sessionInfo.getChatType());
                sb.append(" config = ");
                sb.append(obj);
                IMLog.i(StringBuilderCache.release(sb));
                return ((Boolean) privateConfigManager$supportCameraChannelShow$1.invoke((IPrivateConfig) obj, sessionInfo)).booleanValue();
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ(SessionInfo sessionInfo, FunctionReferenceImpl functionReferenceImpl) {
        if (sessionInfo == null) {
            return false;
        }
        Object obj = ((LinkedHashMap) LIZ).get(Integer.valueOf(sessionInfo.getChatType()));
        if (obj == null) {
            return false;
        }
        return ((Boolean) ((Function1) functionReferenceImpl).invoke(obj)).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJFF(SessionInfo sessionInfo, IMUser iMUser) {
        if (iMUser == null || !IMUserExtKt.LJIIIIZZ(iMUser)) {
            return false;
        }
        PrivateConfigManager$supportCustomServiceAutoReply$1 privateConfigManager$supportCustomServiceAutoReply$1 = PrivateConfigManager$supportCustomServiceAutoReply$1.INSTANCE;
        if (sessionInfo == null) {
            return false;
        }
        Object obj = ((LinkedHashMap) LIZ).get(Integer.valueOf(sessionInfo.getChatType()));
        if (obj == null || !((Boolean) privateConfigManager$supportCustomServiceAutoReply$1.invoke((IPrivateConfig) obj, (Long) 6L)).booleanValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJIILLIIL(int i, SessionInfo sessionInfo) {
        PrivateConfigManager$supportShowSafeDialog$1 privateConfigManager$supportShowSafeDialog$1 = PrivateConfigManager$supportShowSafeDialog$1.INSTANCE;
        if (sessionInfo != null) {
            Object obj = ((LinkedHashMap) LIZ).get(Integer.valueOf(sessionInfo.getChatType()));
            if (obj != null) {
                return ((Boolean) privateConfigManager$supportShowSafeDialog$1.invoke((IPrivateConfig) obj, Integer.valueOf(i))).booleanValue();
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJIIJJI(SessionInfo sessionInfo, IMUser iMUser) {
        Set<? extends Long> setInvoke;
        if (iMUser == null || sessionInfo == null) {
            return false;
        }
        PrivateConfigManager$supportOperatorSceneNotice$conversationSupportRoles$1 privateConfigManager$supportOperatorSceneNotice$conversationSupportRoles$1 = PrivateConfigManager$supportOperatorSceneNotice$conversationSupportRoles$1.INSTANCE;
        Object obj = ((LinkedHashMap) LIZ).get(Integer.valueOf(sessionInfo.getChatType()));
        if (obj == null) {
            setInvoke = SetsKt__SetsKt.emptySet();
        } else {
            setInvoke = privateConfigManager$supportOperatorSceneNotice$conversationSupportRoles$1.invoke((IPrivateConfig) obj);
        }
        Long[] lArr = {5L, 12L, 13L, 14L};
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            Long l = lArr[i];
            if (setInvoke.contains(Long.valueOf(l.longValue()))) {
                arrayList.add(l);
            }
            i++;
        } while (i < 4);
        HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(arrayList);
        List<Long> roleIds = iMUser.getRoleIds();
        if (roleIds == null) {
            return false;
        }
        Iterator<T> it = roleIds.iterator();
        while (it.hasNext()) {
            if (hashSet.contains(Long.valueOf(((Number) it.next()).longValue()))) {
                return true;
            }
        }
        return false;
    }
}
