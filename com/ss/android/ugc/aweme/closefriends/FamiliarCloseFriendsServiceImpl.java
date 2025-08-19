package com.ss.android.ugc.aweme.closefriends;

import X.C03AK;
import X.C03EF;
import X.C1119820f8b;
import X.C1119910f8k;
import X.C1119940f8n;
import X.C113D;
import X.C113G;
import X.C1402590mUg;
import X.C1402610mUi;
import X.C1404970mYW;
import X.C1406180maT;
import X.C194921117s;
import X.C21629519e6;
import X.C895103Va;
import X.InterfaceC19383210lf;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsFeatureExperiment;
import com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetLegoTask;
import com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.LegoTask;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FamiliarCloseFriendsServiceImpl implements IFamiliarCloseFriendsService {
    public static volatile FamiliarCloseFriendsServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(98));

    public static FamiliarCloseFriendsServiceImpl LJIJI() {
        if (LIZIZ == null) {
            synchronized (FamiliarCloseFriendsServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FamiliarCloseFriendsServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final int LIZIZ() {
        return C194921117s.LIZIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final LegoTask LJ() {
        return new CloseFriendsWidgetLegoTask();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final Aweme LJIIIZ() {
        return C1402610mUi.LIZJ.LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final boolean LJIIJ() {
        return CloseFriendsFeatureExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final Aweme LJIIJJI() {
        return C1402590mUg.LIZJ.LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final boolean LJIIZILJ() {
        return C1119940f8n.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final boolean LJIILJJIL() {
        return C03AK.LIZ.LIZ().getBoolean("closefriends_guide_shown", false);
    }

    public static IFamiliarCloseFriendsService LJIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarCloseFriendsService.class, false);
        if (serviceFromMap != null) {
            return (IFamiliarCloseFriendsService) serviceFromMap;
        }
        return LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final Map<String, Long> LIZLLL() {
        C895103Va c895103Va = C895103Va.a;
        if (!Intrinsics.areEqual(C895103Va.b, c895103Va.LIZJ())) {
            c895103Va.LIZIZ();
        }
        return C895103Va.c;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final boolean LJII(Aweme aweme) {
        String aid;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        return Intrinsics.areEqual(aid, "moment_status_STATUS_LOADING");
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final boolean LJIIIIZZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C1119820f8b.LIZ.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final void LJIILLIIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CloseFriendsWidgetManager.LIZ.LJI(context);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final void LJIIL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InterfaceC19383210lf interfaceC19383210lfLIZLLL = C194921117s.LIZIZ.LIZLLL(fragment, 2, new C113G("video_edit_page"));
        if (interfaceC19383210lfLIZLLL != null) {
            interfaceC19383210lfLIZLLL.qp(10);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final String LJI(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        if (C21629519e6.LJIJI(aweme)) {
            return "0";
        }
        if (!aweme.isStory()) {
            return "";
        }
        if (PhotosService.LIZIZ.LJIIL(aweme)) {
            return "2";
        }
        return ProfileManager.VERSION;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final boolean LJIILL(Bundle bundle, Aweme aweme) {
        return C21629519e6.LJIJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final String LIZ(Context context, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            i = R.string.__res_0x7f112d6f;
        } else {
            i = R.string.__res_0x7f112d6e;
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final void LJIILIIL(Fragment fragment, Function3 onChangeAction) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(onChangeAction, "onChangeAction");
        InterfaceC19383210lf interfaceC19383210lfLIZLLL = C194921117s.LIZIZ.LIZLLL(fragment, 2, new C113G("video_edit_page"));
        if (interfaceC19383210lfLIZLLL != null) {
            MediatorLiveData<C113D> mediatorLiveDataQ31 = interfaceC19383210lfLIZLLL.q31();
            if (mediatorLiveDataQ31 != null) {
                mediatorLiveDataQ31.observe(fragment, new C03EF(new ALambdaS913S0100000_29(onChangeAction, 119)));
            }
            MediatorLiveData<C113D> mediatorLiveDataQ312 = interfaceC19383210lfLIZLLL.q31();
            if (mediatorLiveDataQ312 != null) {
                mediatorLiveDataQ312.removeObserver(new C03EF(AFLambdaS387S0000000_29.get$arr$(37)));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final void LIZJ(Context context, Bundle bundle, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1119910f8k.LIZ.LIZJ(context, z, "", bundle, 0);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final void LJFF(Context context, MomentPageEnterParamsBuilder enterParams, Integer num, Bundle bundle) {
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        if (((IFamiliar24StoryService) this.LIZ.getValue()).LJIL() && !Intrinsics.areEqual(enterParams.getEnterType(), "camera")) {
            C1406180maT.LIZIZ.LJFF(context, StoryFeedRouterWrapper.LIZ(enterParams));
            return;
        }
        if (((IFamiliar24StoryService) this.LIZ.getValue()).LJIL()) {
            enterParams.setStoryFeedPageParam(StoryFeedRouterWrapper.LIZ(enterParams));
        }
        C1404970mYW.LIZIZ(context, enterParams, num);
    }
}
