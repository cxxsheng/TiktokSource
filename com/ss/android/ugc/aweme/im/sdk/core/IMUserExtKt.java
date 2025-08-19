package com.ss.android.ugc.aweme.im.sdk.core;

import X.C01N7;
import X.C0FF8;
import X.C1723450uqC;
import X.C1748700vUv;
import X.C1754270vdu;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS4S0220000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IMUserExtKt {
    public static final boolean LJ(IMUser iMUser) {
        List<Long> roleIds;
        if (iMUser == null || (roleIds = iMUser.getRoleIds()) == null || !roleIds.contains(33L)) {
            return false;
        }
        return true;
    }

    public static final boolean LJI(IMUser iMUser) {
        List<Long> roleIds;
        boolean z = C01N7.LIZ;
        if (!C01N7.LIZ || iMUser == null || (roleIds = iMUser.getRoleIds()) == null || !roleIds.contains(47L)) {
            return false;
        }
        return true;
    }

    public static final boolean LJII(IMUser iMUser) {
        List<Long> roleIds;
        if (iMUser == null || (roleIds = iMUser.getRoleIds()) == null || !roleIds.contains(43L)) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIIIZZ(IMUser iMUser) {
        List<Long> roleIds;
        if (iMUser != null && (roleIds = iMUser.getRoleIds()) != null && roleIds.contains(6L)) {
            return true;
        }
        return false;
    }

    public static String LIZ(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (z) {
            if (str.length() != 0) {
                int length = str.length();
                char[] cArr = new char[length];
                for (int i = 0; i < length; i++) {
                    cArr[i] = 'x';
                }
                return new String(cArr);
            }
            return str;
        }
        return str;
    }

    public static final boolean LJFF(IMUser iMUser, boolean z) {
        List<Long> roleIds;
        if ((z && !C1754270vdu.LJ().isSingleFormatAdaptEnable()) || iMUser == null || !C1748700vUv.LJIIL(iMUser) || (roleIds = iMUser.getRoleIds()) == null || !roleIds.contains(34L)) {
            return false;
        }
        return true;
    }

    public static final String LIZLLL(IMUser iMUser, Conversation conversation, boolean z, boolean z2) {
        String displayName;
        if (!LJI(iMUser)) {
            return null;
        }
        if (z2) {
            String nickName = iMUser.getNickName();
            if (nickName == null) {
                return null;
            }
            return LIZ(nickName, z);
        }
        if ((conversation == null || (displayName = ConversationExtKt.LJJZZI(conversation)) == null) && (displayName = iMUser.getDisplayName()) == null) {
            displayName = "";
        }
        return LIZ(displayName, z);
    }

    public static final String LIZJ(String str, final String str2, final String str3, final boolean z, final boolean z2, final Function1<? super String, Unit> function1) {
        if (!C01N7.LIZ) {
            return null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null) {
            return LIZIZ(conversationLJII, str2, str3, z, z2, function1);
        }
        C1723450uqC.LIZ().LJIIIIZZ(str, new IRequestListener<Conversation>() { // from class: X.0JiA
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getPetAINameIfPetAI error is ");
                sb.append(iMError);
                IMLog.LIZJ(StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                Function1<String, Unit> function12;
                String strLIZIZ = IMUserExtKt.LIZIZ(conversation, str2, str3, z, z2, function1);
                if (strLIZIZ != null && (function12 = function1) != null) {
                    function12.invoke(strLIZIZ);
                }
            }
        });
        return null;
    }

    public static final String LIZIZ(Conversation conversation, String str, String str2, boolean z, boolean z2, Function1<? super String, Unit> function1) {
        if (!C01N7.LIZ) {
            return null;
        }
        if (conversation != null && !conversation.isSingleChat()) {
            return null;
        }
        if (str == null && str2 == null) {
            return null;
        }
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "getPetAINameIfPetAI";
        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam2, null);
        if (iMUserLJIILJJIL != null) {
            return LIZLLL(iMUserLJIILJJIL, conversation, z, z2);
        }
        C0FF8 c0ff82 = new C0FF8();
        UserRequestParam userRequestParam3 = c0ff82.LIZ;
        userRequestParam3.LIZ = str;
        userRequestParam3.LIZIZ = str2;
        c0ff82.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        UserRequestParam userRequestParam4 = c0ff82.LIZ;
        userRequestParam4.LJ = "getPetAINameIfPetAI";
        IMUserRepository.LJIILJJIL(userRequestParam4, new ALambdaS4S0220000_13(conversation, (Conversation) z, z2, (boolean) function1, (Function1<? super String, Unit>) 0));
        return null;
    }
}
