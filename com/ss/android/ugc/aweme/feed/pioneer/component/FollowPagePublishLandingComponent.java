package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.C039G;
import X.C03I7;
import X.C0O4K;
import X.C140P;
import X.C20206113v6;
import X.C20234613zh;
import X.C21629419e5;
import X.C2397141Ilx;
import X.C782120UfP;
import X.C782130UfQ;
import X.InterfaceC1657860t8P;
import X.InterfaceC1666790tMo;
import X.InterfaceC20137713k4;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutNotesLandingStyleAB;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.feed.pioneer.impl.FollowFeedDataContextImpl;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishPreviewEvent;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes36.dex */
public final class FollowPagePublishLandingComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection e;
    public InterfaceC1657860t8P d;

    static {
        ArrayList arrayList = new ArrayList(2);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, FollowPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowPagePublishLandingComponent";
    }

    public final InterfaceC20137713k4 LJIIZILJ() {
        C140P c140p = (C140P) LJIIJ(C140P.class);
        if (c140p != null) {
            return c140p.gZ0();
        }
        return null;
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onPublishPreviewEvent(PublishPreviewEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.getAweme();
        if (aweme == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("followPage receive PublishPreviewEvent aweme: ");
        sb.append(aweme.getAid());
        C03I7.LIZ(StringBuilderCache.release(sb));
        if (FamiliarTabService.INSTANCE.getLandingService().isLandingFamiliarTab()) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [T, kotlin.Unit] */
    @Subscribe
    public final void onVideoPublishEvent(C21629419e5 event) {
        C20206113v6 c20206113v6LIZJ;
        C20234613zh c20234613zhLIZIZ;
        IFeedViewHolder curFeedViewHolder;
        VideoItemParams videoItemParams;
        InterfaceC1666790tMo interfaceC1666790tMo;
        DmtStatusView dmtStatusViewLIZ;
        FollowFeedDataContextImpl dataContext;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("follow page onVideoPublishEvent aid: ");
        Object obj = event.LIZIZ;
        String aid = null;
        if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        sb.append(" previewId:");
        sb.append(event.LJJI);
        C03I7.LIZ(StringBuilderCache.release(sb));
        if (event.LIZ == 15) {
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            Object obj2 = event.LIZIZ;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
            Aweme awemeLLIIIZ = iAwemeServiceLJIJI.LLIIIZ((Aweme) obj2);
            if (awemeLLIIIZ == null) {
                return;
            }
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.LIZ(awemeLLIIIZ) || !C2397141Ilx.LIZIZ.LJIIL()) {
                return;
            }
            String aid2 = awemeLLIIIZ.getAid();
            FragmentActivity fragmentActivityLJIILIIL = LJIILIIL();
            if (fragmentActivityLJIILIIL != null && aid2 != null) {
                User curUser = AccountProxyService.userService().getCurUser();
                CommentService.LIZ.getClass();
                if (CommentServiceImpl.LLLL().LJJIJ(curUser)) {
                    C782130UfQ.b.getClass();
                    C782120UfP.LIZ(fragmentActivityLJIILIIL).a = aid2;
                }
            }
            int duration = 0;
            if (HangoutNotesLandingStyleAB.INSTANCE.getEnable() && AwemeUtilKt.isFromNotes(awemeLLIIIZ) && !privacyPermissionService.LIZ(awemeLLIIIZ) && !privacyPermissionService.LJIIJJI(awemeLLIIIZ) && privacyPermissionService.LJFF(awemeLLIIIZ) && !privacyPermissionService.LJJJJLI(awemeLLIIIZ)) {
                return;
            }
            FollowFeed followFeed = new FollowFeed();
            followFeed.setFeedType(1);
            followFeed.setAweme(awemeLLIIIZ);
            if (!FamiliarTabService.INSTANCE.getLandingService().isLandingFamiliarTab()) {
                InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ = LJIIZILJ();
                if (interfaceC20137713k4LJIIZILJ != null && (dataContext = interfaceC20137713k4LJIIZILJ.getDataContext()) != null) {
                    dataContext.LJI(followFeed);
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
            InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ2 = LJIIZILJ();
            if (interfaceC20137713k4LJIIZILJ2 != null && (dmtStatusViewLIZ = interfaceC20137713k4LJIIZILJ2.LIZ()) != null) {
                dmtStatusViewLIZ.reset();
            }
            Video video = awemeLLIIIZ.getVideo();
            if (video != null) {
                duration = video.getDuration();
            }
            if (duration > 5000 || awemeLLIIIZ.getAwemeType() == 68) {
                String aid3 = awemeLLIIIZ.getAid();
                InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ3 = LJIIZILJ();
                if (interfaceC20137713k4LJIIZILJ3 != null && (c20206113v6LIZJ = interfaceC20137713k4LJIIZILJ3.LIZJ()) != null && (c20234613zhLIZIZ = c20206113v6LIZJ.LIZIZ()) != null && (curFeedViewHolder = c20234613zhLIZIZ.getCurFeedViewHolder()) != null && (videoItemParams = curFeedViewHolder.getVideoItemParams()) != null && (interfaceC1666790tMo = videoItemParams.commonVideoDelegate) != null) {
                    interfaceC1666790tMo.LJIIIIZZ(aid3);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        if (i == 101) {
            Fragment fragment = this.b;
            if (fragment != null) {
                this.d = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment, fragment, "homepage_follow");
                EventBusWrapper.register(this);
                return;
            }
            return;
        }
        if (i == 102) {
            EventBusWrapper.unregister(this);
        }
    }
}
