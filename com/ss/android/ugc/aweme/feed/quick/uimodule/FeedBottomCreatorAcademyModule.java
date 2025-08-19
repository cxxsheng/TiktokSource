package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1214360hb5;
import X.C1214390hb8;
import X.C21577819Px;
import X.C807760Vff;
import X.C818840VxX;
import X.InterfaceC1214540hbN;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomCreatorAcademyModule;
import com.ss.android.ugc.aweme.feelgood.serviceimpl.FeelGoodServiceImpl;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class FeedBottomCreatorAcademyModule extends FeedBottomBaseModule {
    public boolean d;
    public C807760Vff e;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomCreatorAcademyModule";
    }

    static {
        new Object() { // from class: X.0hb4
        };
    }

    public FeedBottomCreatorAcademyModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C807760Vff c807760Vff = new C807760Vff();
        this.e = c807760Vff;
        return c807760Vff;
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJJIL;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) throws JSONException {
        String curUserId;
        String nickname;
        User curUser;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(eventType, "academy") && !this.d) {
            this.d = true;
            FeelGoodServiceImpl.LIZIZ().LIZ();
            String serverDeviceId = TeaAgent.getServerDeviceId();
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null) {
                curUserId = iAccountUserServiceUserService.getCurUserId();
            } else {
                curUserId = null;
            }
            IAccountUserService iAccountUserServiceUserService2 = AccountProxyService.userService();
            if (iAccountUserServiceUserService2 == null || (curUser = iAccountUserServiceUserService2.getCurUser()) == null || (nickname = curUser.getNickname()) == null) {
                nickname = "";
            }
            C1214390hb8 c1214390hb8 = new C1214390hb8("fa641fc3760c1b2e4b1696d64f94af551d69bb65", serverDeviceId, curUserId, nickname, String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()));
            C1214360hb5 c1214360hb5 = C818840VxX.LIZ;
            c1214360hb5.LIZIZ = c1214390hb8;
            c1214360hb5.LIZJ("Enter_academy_video_play", MapsKt__MapsKt.emptyMap(), new InterfaceC1214540hbN() { // from class: X.0hb3
                @Override // X.InterfaceC1214540hbN
                public final void onFail() {
                }

                @Override // X.InterfaceC1214540hbN
                public final void LIZ(C1214500hbJ c1214500hbJ) {
                    C1214490hbI c1214490hbI;
                    List<String> list;
                    if (c1214500hbJ != null && (c1214490hbI = c1214500hbJ.LIZJ) != null && (list = c1214490hbI.LIZ) != null && !list.isEmpty()) {
                        String str = list.get(0);
                        if (str == null) {
                            str = "";
                        }
                        if (!Intrinsics.areEqual(str, "")) {
                            C807760Vff c807760Vff = this.LIZ.e;
                            if (c807760Vff != null) {
                                c807760Vff.s = str;
                            }
                            this.LIZ.getUiManager().setVisibility(FeedBottomCreatorAcademyModule.class, 0);
                        }
                    }
                }
            });
            return 8;
        }
        return 8;
    }
}
