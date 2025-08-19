package com.ss.android.ugc.aweme.im.incentive;

import X.C098S;
import X.C0FF8;
import X.C1737530vCu;
import X.C1749990vX0;
import X.C1750190vXK;
import X.C1752220vab;
import X.C1855070yGU;
import X.C1855780yHd;
import X.C1855790yHe;
import X.C1855810yHg;
import X.C1855950yHu;
import X.C193E;
import X.C2051307u0;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.im.incentive_chat.api.p026private.settings.IMShareIncentiveTaskSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMFeedShareTaskService;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.setting.IMIncentiveShareTaskSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IIMFeedShareTaskServiceImpl implements IIMFeedShareTaskService {
    public static volatile IIMFeedShareTaskServiceImpl LIZIZ;
    public Set<IMContact> LIZ = new LinkedHashSet();

    public static IIMFeedShareTaskServiceImpl LJFF() {
        if (LIZIZ == null) {
            synchronized (IIMFeedShareTaskServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new IIMFeedShareTaskServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMFeedShareTaskService
    public final void LIZJ() {
        Set<IMContact> set = this.LIZ;
        if (!set.isEmpty()) {
            this.LIZ = new LinkedHashSet();
            IMGrowthAsyncExtKt.LIZ(EmptyCoroutineContext.INSTANCE, new IIMFeedShareTaskServiceImpl$onContactsViewDetach$1(set, this, null));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMFeedShareTaskService
    public final boolean LJ() {
        Boolean boolValueOf;
        C2051307u0 c2051307u0LJII;
        C1855810yHg c1855810yHgLIZIZ = C1855790yHe.LIZIZ.LIZIZ();
        if (c1855810yHgLIZIZ != null && (c2051307u0LJII = c1855810yHgLIZIZ.LJII()) != null) {
            boolValueOf = Boolean.valueOf(c2051307u0LJII.LIZIZ());
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMFeedShareTaskService
    public final List<IMContact> LIZ() {
        Long lLIZJ;
        Integer numLIZIZ;
        C1855810yHg c1855810yHgLIZIZ = C1855790yHe.LIZIZ.LIZIZ();
        if (c1855810yHgLIZIZ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<Long> listLIZLLL = c1855810yHgLIZIZ.LIZLLL();
        if (listLIZLLL != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZLLL) {
                C1855780yHd c1855780yHd = (C1855780yHd) GsonUtil.LJII(C1855780yHd.class, C1855070yGU.LIZIZ.storage().LIZIZ(((Number) obj).longValue()));
                if (c1855780yHd != null) {
                    lLIZJ = c1855780yHd.LIZJ();
                } else {
                    lLIZJ = null;
                }
                if (C1749990vX0.LIZJ(lLIZJ) == C1752220vab.LIZ(C1737530vCu.LIZJ())) {
                    if (c1855780yHd != null) {
                        numLIZIZ = c1855780yHd.LIZIZ();
                    } else {
                        numLIZIZ = null;
                    }
                    if (C1749990vX0.LIZIZ(numLIZIZ) < IMIncentiveShareTaskSettings.LIZ().LJ()) {
                    }
                }
                arrayList.add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = String.valueOf(jLongValue);
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "IIMFeedShareTaskServiceImpl-getShareDataSourceContacts";
                IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
                if (iMUserLJIILJJIL != null) {
                    arrayList2.add(iMUserLJIILJJIL);
                }
            }
            return arrayList2;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMFeedShareTaskService
    public final void LIZLLL(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Object extra = contact.getExtra("tag");
        if (!(extra instanceof String)) {
            extra = null;
        }
        if (Intrinsics.areEqual(extra, "IncentiveShareTask")) {
            this.LIZ.add(contact);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMFeedShareTaskService
    public final C1855810yHg LIZIZ(Aweme aweme, String str) {
        C1855810yHg c1855810yHgLIZIZ;
        String str2;
        if (!AccountProxyService.get().userService().isLogin()) {
            return null;
        }
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().getFeedRecommendShareSwitch() != 0 || (c1855810yHgLIZIZ = C1855790yHe.LIZIZ.LIZIZ()) == null) {
            return null;
        }
        Lazy lazy = IMShareIncentiveTaskSettings.LIZIZ;
        List<String> listLIZIZ = ((C1855950yHu) lazy.getValue()).LIZIZ();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        if (C098S.LIZ(Boolean.valueOf(listLIZIZ.contains(str2)))) {
            IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_SHARE_TASK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pageFrom: ");
            sb.append(str);
            sb.append(", allow: ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(((C1855950yHu) lazy.getValue()).LIZIZ(), null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(233), 31, null));
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return null;
        }
        if (C193E.LIZIZ(aweme)) {
            IMLog2.LJIIJ(IMModuleTag.INCENTIVE_SHARE_TASK, "广告", null);
            return null;
        }
        if (CoCreatorUtils.LJI(aweme) != -1) {
            IMLog2.LJIIJ(IMModuleTag.INCENTIVE_SHARE_TASK, "共创", null);
            return null;
        }
        return c1855810yHgLIZIZ;
    }
}
