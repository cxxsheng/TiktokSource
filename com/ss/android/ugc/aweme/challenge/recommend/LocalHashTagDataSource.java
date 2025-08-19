package com.ss.android.ugc.aweme.challenge.recommend;

import X.C0U4P;
import X.C18QV;
import X.C18QW;
import X.C18QY;
import X.C2201991Azy;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.challenge.recommend.LocalHashTagDataSource;
import com.ss.android.ugc.aweme.challenge.recommend.LocalHashTagProvider;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LocalHashTagDataSource implements C0U4P {
    public static final Lazy<LocalHashTagProvider> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(285));
    public final int LIZ = 20;
    public final int LIZIZ = 10;
    public final IAccountService LIZJ;
    public final Lazy LIZLLL;

    public LocalHashTagDataSource() {
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(iAccountServiceLIZLLL, "getService(...)");
        this.LIZJ = iAccountServiceLIZLLL;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(125));
        iAccountServiceLIZLLL.addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.18QZ
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                this.a.getClass();
                return "LocalHashTagDataSource";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                LocalHashTagDataSource localHashTagDataSource = this.a;
                localHashTagDataSource.getClass();
                if (i != 1) {
                    if (i != 2) {
                        return;
                    } else {
                        return;
                    }
                }
                Lazy<LocalHashTagProvider> lazy = LocalHashTagDataSource.LJ;
                LocalHashTagProvider localHashTagProviderLIZ = C18QY.LIZ();
                C18QV c18qv = new C18QV("FAKE_USER", null);
                localHashTagProviderLIZ.getClass();
                String strLIZ = c18qv.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                localHashTagProviderLIZ.LIZLLL(strLIZ, new ArrayList());
                localHashTagDataSource.LIZJ();
            }
        });
        LIZJ();
    }

    public final String LIZIZ() {
        IAccountUserService iAccountUserServiceUserService = this.LIZJ.userService();
        if (iAccountUserServiceUserService.isLogin() && !TextUtils.isEmpty(iAccountUserServiceUserService.getCurUserId())) {
            String curUserId = iAccountUserServiceUserService.getCurUserId();
            Intrinsics.checkNotNull(curUserId);
            return curUserId;
        }
        return "FAKE_USER";
    }

    public final void LIZJ() {
        List<C18QW> list;
        String str = "";
        if (C18QY.LIZ().LIZ(new C18QV(LIZIZ(), null)).isEmpty()) {
            try {
                String strLIZJ = C2201991Azy.LJ().LIZJ("hash_tag_history", "");
                Intrinsics.checkNotNullExpressionValue(strLIZJ, "get(...)");
                if (!TextUtils.isEmpty(strLIZJ)) {
                    List<Pair> list2 = (List) ((Gson) this.LIZLLL.getValue()).fromJson(strLIZJ, new TypeToken<List<? extends Pair<String, List<? extends C18QW>>>>() { // from class: X.18Qa
                    }.getType());
                    if (list2 != null && (r11 = list2.iterator()) != null) {
                        for (Pair pair : list2) {
                            if (pair != null && (list = (List) pair.second) != null && (r8 = list.iterator()) != null) {
                                for (C18QW c18qw : list) {
                                    if (c18qw != null) {
                                        C18QY.LIZ().LJ(new C18QV((String) pair.first, Boolean.TRUE), new C18QW(c18qw.LIZ(), true));
                                    }
                                }
                            }
                        }
                        C2201991Azy.LJ().LJIIIIZZ("hash_tag_history", "");
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.rec2.loc66", "upgfsp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        LocalHashTagProvider localHashTagProviderLIZ = C18QY.LIZ();
        C18QV c18qv = new C18QV(LIZIZ(), null);
        localHashTagProviderLIZ.getClass();
        String strLIZ = c18qv.LIZ();
        if (strLIZ != null) {
            str = strLIZ;
        }
        if (localHashTagProviderLIZ.LIZIZ().isEmpty()) {
            localHashTagProviderLIZ.LIZJ();
        }
        if (!localHashTagProviderLIZ.LIZIZ().keySet().contains(str)) {
            localHashTagProviderLIZ.LIZIZ().put(str, new ArrayList());
        }
        List<C18QW> list3 = localHashTagProviderLIZ.LIZIZ().get(str);
        Intrinsics.checkNotNull(list3);
        localHashTagProviderLIZ.LIZLLL(str, list3);
        LocalHashTagProvider localHashTagProviderLIZ2 = C18QY.LIZ();
        if (localHashTagProviderLIZ2.LIZIZ().isEmpty()) {
            localHashTagProviderLIZ2.LIZJ();
        }
        if (localHashTagProviderLIZ2.LIZIZ().keySet().size() > this.LIZIZ) {
            LocalHashTagProvider localHashTagProviderLIZ3 = C18QY.LIZ();
            if (localHashTagProviderLIZ3.LIZIZ().isEmpty()) {
                localHashTagProviderLIZ3.LIZJ();
            }
            if (!localHashTagProviderLIZ3.LIZIZ().isEmpty()) {
                localHashTagProviderLIZ3.LIZIZ().remove(localHashTagProviderLIZ3.LIZIZ().entrySet().iterator().next().getKey());
            }
        }
    }

    @Override // X.C0U4P
    public final List<Challenge> LIZ(Boolean bool) {
        List<C18QW> listLIZ = C18QY.LIZ().LIZ(new C18QV(LIZIZ(), bool));
        ArrayList arrayList = new ArrayList();
        for (C18QW c18qw : listLIZ) {
            Challenge challenge = new Challenge();
            challenge.setChallengeName(c18qw.LIZ());
            arrayList.add(challenge);
        }
        return arrayList;
    }
}
