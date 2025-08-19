package com.ss.android.ugc.aweme.im.streak.pet;

import X.C15NF;
import X.C1747580vT7;
import X.C1747590vT8;
import X.C1748100vTx;
import X.C1748590vUk;
import X.C1748600vUl;
import Y.ACallableS30S1200000_34;
import bolts.Task;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMPetElfPageCollectionSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.im.streak.experiment.IMPetAnrOpt;
import com.ss.android.ugc.aweme.im.streak.pet.util.ChatRoomStreakDataCache;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PetElfCacheLogic extends C1747580vT7 {
    public final SessionInfo b;
    public final C1747590vT8 c;

    @Override // X.C1747580vT7, X.InterfaceC1738350vEE
    public final void onCreate() {
        ChatRoomStreakDataCache.LIZ(this.b.getConversationId());
    }

    @Override // X.C1747580vT7
    public final void LIZIZ() {
        C1748600vUl.LJFF(C1748600vUl.LIZ, "PetElfCacheLogic observeUpdate", this.b.getConversationId(), 4);
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        StreakDataRepository.LJIIIIZZ(this.b.getConversationId(), this.c, true);
        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
        String conversationId = this.b.getConversationId();
        boolean zLIZ = IMPetAnrOpt.LIZ();
        ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(this, 867);
        streakDataFinder.getClass();
        StreakDataFinder.LIZJ(conversationId, aLambdaS918S0100000_34, zLIZ);
    }

    @Override // X.C1747580vT7
    public final void onDestroy() {
        String conversationId = this.b.getConversationId();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ChatRoomStreakDataCache.LIZ.remove(conversationId);
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        StreakDataRepository.LJIIJJI(this.b.getConversationId(), this.c);
        C1748590vUk.LJIIJJI = "";
        C1748590vUk.LJIIJ = "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0vT8] */
    public PetElfCacheLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.b = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.c = new C15NF() { // from class: X.0vT8
            @Override // X.C15NF
            public final void LIZ(String conversationId, C15NB data) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(data, "data");
                if (Intrinsics.areEqual(conversationId, this.LIZ.b.getConversationId())) {
                    C1748600vUl.LJFF(C1748600vUl.LIZ, "PetElfCacheLogic onDataUpdate", conversationId, 4);
                    Task.callInBackground(new ACallableS30S1200000_34(data, this.LIZ, conversationId, 7));
                }
            }
        };
    }

    public static void LJ(Conversation conversation, String str) {
        PlatformAbility.LIZIZ.getHunter().LIZLLL(str);
        IMModuleTag iMModuleTag = IMModuleTag.STREAK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh ttt preloadGecko success positionIDStr");
        sb.append(str);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        IMLog2.LJIIJ(iMModuleTag, C1748100vTx.LIZ(null, "dara_fetch", String.valueOf(conversation.getConversationShortId()), null, "PetElfCacheLogic.kt", "fetchGeckoResource", "拉取Gecko 资源", 19), null);
    }

    public static void LJFF(Conversation conversation, String str) {
        if (str == null) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.STREAK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, C1748100vTx.LIZ(StringBuilderCache.release(sb), "dara_fetch", String.valueOf(conversation.getConversationShortId()), null, "PetElfCacheLogic.kt", "preloadBulletResource", "预加载 schema 资源", 18), null);
        if (IMPetElfPageCollectionSetting.LIZ().LJI()) {
            PreloadV2.LIZ.getClass();
            PreloadV2.LJFF(str, "default_bid");
        }
        PlatformAbility.LIZIZ.getHunter().LIZJ(str, null, null);
    }
}
