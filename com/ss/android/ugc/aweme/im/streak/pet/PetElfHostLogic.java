package com.ss.android.ugc.aweme.im.streak.pet;

import X.C1723450uqC;
import X.C1747500vSz;
import X.C1747580vT7;
import X.InterfaceC1728110uxi;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.pet.common.PetElfAdaptLogic;
import com.ss.android.ugc.aweme.im.streak.pet.settings.IMStreakPetSpacePendantEnable;
import com.ss.android.ugc.aweme.im.streak.pet.space.GroupPetSpaceNoticeLogic;
import com.ss.android.ugc.aweme.im.streak.pet.space.GroupPetSpaceWindowLogic;
import com.ss.android.ugc.aweme.im.streak.pet.widget.SinglePetElfLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PetElfHostLogic extends PetElfAdaptLogic {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PetElfHostLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.streak.pet.common.PetElfAdaptLogic
    public final List<C1747580vT7> LJIILLIIL(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        ArrayList arrayList = new ArrayList();
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().LIZ(SessionInfo.class, null);
        if (sessionInfo != null) {
            if (sessionInfo.isSingleChat()) {
                arrayList.add(new SinglePetElfLogic(injectionAware));
            } else if (sessionInfo.isGroupChat()) {
                ArrayList arrayList2 = new ArrayList();
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
                if (conversationLJII == null) {
                    IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET_SPACE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("add logics failed, ");
                    sb.append(sessionInfo.getConversationId());
                    sb.append(": conversation is null");
                    IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb));
                } else {
                    if (C1747500vSz.LJ(conversationLJII) && ((Boolean) IMStreakPetSpacePendantEnable.LIZ.getValue()).booleanValue()) {
                        arrayList2.add(new GroupPetSpaceWindowLogic(injectionAware));
                    } else {
                        IMModuleTag iMModuleTag2 = IMModuleTag.STREAK_PET_SPACE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("add [GroupPetSpaceWindowLogic] failed, ");
                        sb2.append(conversationLJII.getConversationId());
                        sb2.append(": accept is not enable");
                        IMLog2.LJIIL(iMModuleTag2, StringBuilderCache.release(sb2));
                    }
                    if (C1747500vSz.LJFF(conversationLJII)) {
                        arrayList2.add(new GroupPetSpaceNoticeLogic(injectionAware));
                    } else {
                        IMModuleTag iMModuleTag3 = IMModuleTag.STREAK_PET_SPACE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("add [GroupPetSpaceMsgLogic] failed, ");
                        sb3.append(conversationLJII.getConversationId());
                        sb3.append(": invite is not enable");
                        IMLog2.LJIIL(iMModuleTag3, StringBuilderCache.release(sb3));
                    }
                }
                arrayList.addAll(arrayList2);
            }
        }
        arrayList.add(new PetElfCacheLogic(injectionAware));
        return arrayList;
    }
}
