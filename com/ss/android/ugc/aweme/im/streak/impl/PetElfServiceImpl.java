package com.ss.android.ugc.aweme.im.streak.impl;

import X.AbstractC1747980vTl;
import X.C0L2F;
import X.C1495910ovC;
import X.C1495960ovH;
import X.C15NB;
import X.C15NF;
import X.C1723450uqC;
import X.C1747500vSz;
import X.C1747580vT7;
import X.C1747730vTM;
import X.C1747750vTO;
import X.C1747810vTU;
import X.C1747820vTV;
import X.C1747830vTW;
import X.C1750190vXK;
import X.C1750640vY3;
import X.C1857550yKU;
import X.C397001Zl;
import X.C970230bFK;
import X.C970240bFL;
import X.C970260bFN;
import X.InterfaceC1726040uuN;
import android.view.View;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.bridge.ImSaveBase64DataToClientAndUploadMethod;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.im.streak.pet.PetElfHostLogic;
import com.ss.android.ugc.aweme.im.streak.pet.cache.FlameAchieveCache;
import com.ss.android.ugc.aweme.im.streak.pet.common.PetElfAdaptLogic;
import com.ss.android.ugc.aweme.im.streak.pet.widget.SinglePetElfLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class PetElfServiceImpl implements InterfaceC1726040uuN {
    @Override // X.InterfaceC1726040uuN
    public final Class<? extends RipsServiceLogic> LJ() {
        return PetElfHostLogic.class;
    }

    @Override // X.InterfaceC1726040uuN
    public final List<Class<? extends IDLXBridgeMethod>> LJIIIIZZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C1495910ovC.class, C1495960ovH.class, C0L2F.class, ImSaveBase64DataToClientAndUploadMethod.class});
    }

    @Override // X.InterfaceC1726040uuN
    public final boolean LJIIJJI(Conversation conversation) {
        if (C1747500vSz.LIZIZ(conversation) != 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1726040uuN
    public final boolean LIZ(String str) {
        String strLIZIZ;
        C1747820vTV c1747820vTV;
        if (str == null) {
            return false;
        }
        C15NB c15nbLIZLLL = StreakDataRepository.LIZLLL(str);
        if (c15nbLIZLLL != null && (c1747820vTV = c15nbLIZLLL.i) != null) {
            strLIZIZ = c1747820vTV.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        return Intrinsics.areEqual(strLIZIZ, "9999");
    }

    @Override // X.InterfaceC1726040uuN
    public final boolean LIZIZ(String str) {
        C15NB c15nbLIZLLL;
        C1747820vTV c1747820vTV;
        String strLIZ;
        if (str == null || (c15nbLIZLLL = StreakDataRepository.LIZLLL(str)) == null || (c1747820vTV = c15nbLIZLLL.i) == null || (strLIZ = c1747820vTV.LIZ()) == null || Intrinsics.areEqual(strLIZ, "0")) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1726040uuN
    public final String LJII(String str) {
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        if (str == null) {
            str = "";
        }
        C15NB c15nbLIZLLL = StreakDataRepository.LIZLLL(str);
        if (c15nbLIZLLL != null) {
            return C1747830vTW.LIZ(c15nbLIZLLL);
        }
        return null;
    }

    @Override // X.InterfaceC1726040uuN
    public final List<String> LJI(String str) {
        C1747820vTV c1747820vTV;
        C1747810vTU c1747810vTU;
        Map<String, C1747750vTO> mapLIZ;
        ArrayList arrayList = null;
        if (str == null) {
            return null;
        }
        C15NB c15nbLIZLLL = StreakDataRepository.LIZLLL(str);
        if (c15nbLIZLLL != null && (c1747820vTV = c15nbLIZLLL.i) != null && (c1747810vTU = c1747820vTV.LIZ) != null && (mapLIZ = c1747810vTU.LIZ()) != null) {
            arrayList = new ArrayList(mapLIZ.size());
            Iterator<Map.Entry<String, C1747750vTO>> it = mapLIZ.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getKey());
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1726040uuN
    public final void LJIIIZ(String scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        if (Intrinsics.areEqual(scope, "all_conversation")) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setLastPetGlobalVersion(C1750190vXK.LIZ().getLastPetGlobalVersion() + 1);
        }
    }

    @Override // X.InterfaceC1726040uuN
    public final Map<String, String> LJIILIIL(String str) {
        Conversation conversationLJII;
        C15NB c15nbLIZLLL;
        if (str == null || (conversationLJII = C1723450uqC.LIZ().LJII(str)) == null || (c15nbLIZLLL = StreakDataRepository.LIZLLL(str)) == null) {
            return null;
        }
        return C397001Zl.LIZIZ(LJIILL(new C970260bFN(conversationLJII, c15nbLIZLLL)));
    }

    public static JSONObject LJIILL(C970260bFN c970260bFN) throws JSONException {
        String str;
        Long lLIZJ;
        Long lLIZIZ;
        JSONObject jSONObject = new JSONObject();
        Conversation conversation = c970260bFN.LIZ;
        String strLJIL = ConversationExtKt.LJIL(conversation);
        String strValueOf = String.valueOf(conversation.getConversationShortId());
        C970240bFL c970240bFLLJ = FlameAchieveCache.LJ(c970260bFN);
        jSONObject.put("user_id", C1857550yKU.LIZ().getUid());
        if (c970240bFLLJ != null) {
            C970230bFK c970230bFKLIZ = c970240bFLLJ.LIZ();
            if (c970230bFKLIZ != null && (lLIZIZ = c970230bFKLIZ.LIZIZ()) != null) {
                jSONObject.put("pet_type", String.valueOf(lLIZIZ.longValue()));
            }
            C970230bFK c970230bFKLIZ2 = c970240bFLLJ.LIZ();
            if (c970230bFKLIZ2 != null && (lLIZJ = c970230bFKLIZ2.LIZJ()) != null) {
                jSONObject.put("level", lLIZJ.longValue());
            }
        }
        jSONObject.put("conversation_id", conversation.getConversationId());
        jSONObject.put("conversation_short_id", strValueOf);
        jSONObject.put("to_user_id", strLJIL);
        if (conversation.isSingleChat()) {
            str = "private";
        } else {
            str = "group";
        }
        jSONObject.put("chat_type", str);
        jSONObject.put("streak_status", String.valueOf(C1750640vY3.LIZJ(c970260bFN.LIZIZ.a)));
        jSONObject.put("params_for_special", "hamlet");
        return jSONObject;
    }

    @Override // X.InterfaceC1726040uuN
    public final void LJIILJJIL(long j, Function1<? super JsonObject, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FlameAchieveCache.LIZLLL(j, callback);
    }

    @Override // X.InterfaceC1726040uuN
    public final void LJIIL(String str, Function1<? super JSONObject, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
        ALambdaS507S0200000_34 aLambdaS507S0200000_34 = new ALambdaS507S0200000_34(this, (PetElfServiceImpl) callback, (Function1<? super JSONObject, Unit>) 122);
        streakDataFinder.getClass();
        StreakDataFinder.LIZJ(str, aLambdaS507S0200000_34, false);
    }

    @Override // X.InterfaceC1726040uuN
    public final boolean LIZJ(String conversationId, boolean z) {
        String strLIZIZ;
        String strLIZIZ2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C15NB c15nbLIZLLL = StreakDataRepository.LIZLLL(conversationId);
        if (c15nbLIZLLL != null) {
            strLIZIZ = C1747830vTW.LIZIZ(c15nbLIZLLL);
        } else {
            strLIZIZ = null;
        }
        if (strLIZIZ == null) {
            return false;
        }
        if (z) {
            C1747820vTV c1747820vTV = c15nbLIZLLL.i;
            if (c1747820vTV != null) {
                strLIZIZ2 = c1747820vTV.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            if (Intrinsics.areEqual(strLIZIZ2, "9999")) {
                IMLog2.LIZ(IMModuleTag.STREAK_PET, "isHasPetInMemCache is eggState return false", null);
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC1726040uuN
    public final View LJIIJ(InjectionAware injectionAware, String conversationId) {
        Object next;
        View view;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        PetElfAdaptLogic petElfAdaptLogic = (PetElfAdaptLogic) injectionAware.LJ(PetElfHostLogic.class, null);
        if (petElfAdaptLogic != null) {
            Iterator it = ((ArrayList) petElfAdaptLogic.c).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof SinglePetElfLogic) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1747580vT7 c1747580vT7 = (C1747580vT7) next;
            if (c1747580vT7 != null) {
                SinglePetElfLogic singlePetElfLogic = (SinglePetElfLogic) c1747580vT7;
                if (!Intrinsics.areEqual(conversationId, singlePetElfLogic.c.getConversationId())) {
                    IMModuleTag iMModuleTag = IMModuleTag.PETAI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("findFloatingView but conversationId not match,conversationId=");
                    sb.append(conversationId);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                } else {
                    AbstractC1747980vTl abstractC1747980vTl = singlePetElfLogic.b.LIZIZ;
                    if (abstractC1747980vTl != null && (view = abstractC1747980vTl.LJ) != null && view.getVisibility() == 0 && view.isAttachedToWindow()) {
                        return view;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0153 A[PHI: r10
      0x0153: PHI (r10v2 com.ss.android.ugc.aweme.im.service.model.IMUser) = (r10v1 com.ss.android.ugc.aweme.im.service.model.IMUser), (r10v3 com.ss.android.ugc.aweme.im.service.model.IMUser) binds: [B:45:0x012b, B:47:0x0151] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0183  */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0vTY, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0vTZ] */
    @Override // X.InterfaceC1726040uuN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJFF(java.lang.String r26, com.bytedance.im.core.model.Conversation r27) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.impl.PetElfServiceImpl.LJFF(java.lang.String, com.bytedance.im.core.model.Conversation):java.lang.String");
    }

    @Override // X.InterfaceC1726040uuN
    public final JSONObject LIZLLL(Conversation conversation, Message message, String scene, String str) {
        C15NB c15nbLIZLLL;
        int i;
        Intrinsics.checkNotNullParameter(scene, "scene");
        String conversationId = conversation.getConversationId();
        if (conversationId == null || (c15nbLIZLLL = StreakDataRepository.LIZLLL(conversationId)) == null) {
            return null;
        }
        if (Intrinsics.areEqual(scene, "pet_elf_invite")) {
            i = 1;
        } else if (Intrinsics.areEqual(scene, "streak")) {
            i = 2;
        } else {
            i = 0;
        }
        C970260bFN c970260bFN = new C970260bFN(conversation, c15nbLIZLLL);
        Boolean bool = Boolean.FALSE;
        return C1747730vTM.LIZIZ(i, c970260bFN, message, bool, bool, str, null);
    }
}
