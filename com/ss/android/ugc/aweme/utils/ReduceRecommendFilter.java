package com.ss.android.ugc.aweme.utils;

import X.C10W6;
import X.C19362310iI;
import X.C2253641D2p;
import X.InterfaceC1024670cf8;
import X.InterfaceC1921550zzi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ReduceRecommendFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ReduceRecommendFilter implements InterfaceC1024670cf8 {
    public static final ReduceRecommendFilter LIZ = new ReduceRecommendFilter();
    public static boolean LIZIZ;

    @Override // X.InterfaceC1024670cf8
    public final boolean getEnable() {
        return LIZIZ;
    }

    @Override // X.InterfaceC1024670cf8
    public final void LIZIZ() {
        EventBusWrapper.post(new Object() { // from class: X.1070
        });
        LIZIZ = true;
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.106z
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "ReduceRecommendFilter";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                ReduceRecommendFilter.LIZIZ = false;
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                ReduceRecommendFilter.LIZIZ = false;
            }
        });
    }

    @Override // X.InterfaceC1024670cf8
    public final void LIZ(List<Aweme> list) {
        if (list != null && !list.isEmpty() && LIZIZ) {
            Iterator<Aweme> it = list.iterator();
            while (it.hasNext()) {
                if (LIZLLL(it.next())) {
                    it.remove();
                }
            }
        }
    }

    @Override // X.InterfaceC1024670cf8
    public final void LIZJ(InterfaceC1921550zzi interfaceC1921550zzi) {
        Integer size;
        if (!LIZIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start filterFeedList ");
        if (interfaceC1921550zzi != null) {
            size = interfaceC1921550zzi.size();
        } else {
            size = null;
        }
        sb.append(size);
        StringBuilderCache.release(sb);
        if (interfaceC1921550zzi != null) {
            interfaceC1921550zzi.LJJIL(AFLambdaS425S0000000_12.get$arr$(37));
        }
    }

    @Override // X.InterfaceC1024670cf8
    public final List<Aweme> check(List<? extends Aweme> list) {
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (LIZLLL((Aweme) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static boolean LIZLLL(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (((aweme.getAuthor() != null && C10W6.LJIL(aweme.getAuthor())) || !aweme.isFamiliar() || C10W6.LJIIL(aweme) || C2253641D2p.LIZIZ.LJJJJJ(aweme)) && !RelationService.INSTANCE.isRecUserBigCard(aweme) && (!C19362310iI.LIZIZ.LJIIIIZZ() || !aweme.showAddMateBtn || C10W6.LJIIL(aweme))) {
            return false;
        }
        return true;
    }
}
