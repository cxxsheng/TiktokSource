package kotlin.jvm.internal;

import X.C10CF;
import X.C10CG;
import X.C10CJ;
import X.C1281390jLC;
import X.C192424109r;
import X.C192426109t;
import X.C19244810Ap;
import X.C19342210f3;
import X.C19342310f4;
import X.C19348710g6;
import X.C556160Lkp;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.bean.episode.EpisodeInfo;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarUser;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.userservice.api.SyncConfig;
import com.ss.ugc.aweme.SeriesStatusStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes33.dex */
public class ALambdaS157S0400000_38 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS157S0400000_38 aLambdaS157S0400000_38) throws Throwable {
        ((PandaHeaderAvatarUser) aLambdaS157S0400000_38.l3).LJLJJLL((C19348710g6) aLambdaS157S0400000_38.l2, (User) aLambdaS157S0400000_38.l1, (C1281390jLC) aLambdaS157S0400000_38.l0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS157S0400000_38 aLambdaS157S0400000_38) throws Throwable {
        ((PandaHeaderAvatarUser) aLambdaS157S0400000_38.l3).LJLJJLL((C19348710g6) aLambdaS157S0400000_38.l2, (User) aLambdaS157S0400000_38.l1, (C1281390jLC) aLambdaS157S0400000_38.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS157S0400000_38 aLambdaS157S0400000_38) {
        IUserService iUserService = C556160Lkp.LIZ;
        FollowStatus followStatus = new FollowStatus(((User) aLambdaS157S0400000_38.l3).getUid(), ((User) aLambdaS157S0400000_38.l3).getFollowStatus());
        User user = (User) aLambdaS157S0400000_38.l3;
        SyncConfig syncConfig = (SyncConfig) aLambdaS157S0400000_38.l1;
        C19342310f4 c19342310f4 = (C19342310f4) aLambdaS157S0400000_38.l0;
        Integer num = (Integer) aLambdaS157S0400000_38.l2;
        String secUid = user.getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        followStatus.setSecUserId(secUid);
        if (syncConfig.getFollowerStatusTrust()) {
            followStatus.setFollowerStatus(user.getFollowerStatus());
        } else {
            C19342210f3<Integer> c19342210f3 = c19342310f4.LJIIIZ;
            if (c19342210f3.LIZIZ) {
                Integer value = c19342210f3.LIZ;
                Intrinsics.checkNotNullExpressionValue(value, "value");
                followStatus.setFollowerStatus(value.intValue());
            }
        }
        followStatus.setFromScene(syncConfig.getSyncScene());
        Intrinsics.checkNotNull(num);
        followStatus.setLastFollowStatus(num.intValue());
        iUserService.LJJII(followStatus);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS157S0400000_38 aLambdaS157S0400000_38) {
        boolean z;
        C10CG c10cg;
        SeriesStructV2 seriesStructV2;
        SeriesStatusStruct seriesStatusStruct;
        Aweme aweme;
        Episode episode;
        DuxImageView duxImageView = (DuxImageView) aLambdaS157S0400000_38.l1;
        C192426109t c192426109t = (C192426109t) aLambdaS157S0400000_38.l3;
        C19244810Ap c19244810Ap = (C19244810Ap) aLambdaS157S0400000_38.l2;
        C192424109r c192424109r = (C192424109r) aLambdaS157S0400000_38.l0;
        if (duxImageView != null) {
            C19244810Ap c19244810Ap2 = c192426109t.LIZ;
            if (c19244810Ap2.LJIIIZ) {
                duxImageView.setImageResource(R.drawable.__res_0x7f084b38);
                C10CF.LIZIZ(false, c192424109r.LJ, c192424109r.LJFF, c192424109r.LJI, c19244810Ap);
                DuxToast.showText(duxImageView.getContext(), duxImageView.getResources().getString(R.string.__res_0x7f111589));
                z = false;
            } else {
                C10CJ c10cj = c192424109r.LJ;
                C10CJ c10cj2 = c192424109r.LJFF;
                String str = c192424109r.LJI;
                z = true;
                C10CF.LIZIZ(true, c10cj, c10cj2, str, c19244810Ap);
                duxImageView.setImageResource(R.drawable.__res_0x7f084b3a);
                DuxToast.showText(duxImageView.getContext(), duxImageView.getResources().getString(R.string.__res_0x7f1115ca));
            }
            c19244810Ap2.LJIIIZ = z;
            duxImageView.setVisibility(0);
            C19244810Ap card = c192426109t.LIZ;
            Intrinsics.checkNotNullParameter(card, "card");
            int iLJII = card.LJII();
            if (iLJII == PadChannelCardDataType.EPISODE.getValue()) {
                Object objLIZJ = card.LIZJ();
                if ((objLIZJ instanceof EpisodeInfo) && (episode = (Episode) objLIZJ) != null) {
                    episode.collected = card.LJIIIZ;
                }
            } else if (iLJII == PadChannelCardDataType.AWEME.getValue()) {
                Object objLIZJ2 = card.LIZJ();
                if ((objLIZJ2 instanceof Aweme) && (aweme = (Aweme) objLIZJ2) != null) {
                    aweme.setCollectStatus(card.LJIIIZ ? 1 : 0);
                }
            } else if (iLJII == PadChannelCardDataType.SERIES.getValue()) {
                Object objLIZJ3 = card.LIZJ();
                if ((objLIZJ3 instanceof SeriesStructV2) && (seriesStructV2 = (SeriesStructV2) objLIZJ3) != null && (seriesStatusStruct = seriesStructV2.status) != null) {
                    seriesStatusStruct.isCollected = card.LJIIIZ ? 1 : 0;
                }
            } else if (iLJII == PadChannelCardDataType.LONG_VIDEO.getValue()) {
                Object objLIZJ4 = card.LIZJ();
                if ((objLIZJ4 instanceof C10CG) && (c10cg = (C10CG) objLIZJ4) != null) {
                    c10cg.LJIJ(card.LJIIIZ ? 1 : 0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S0400000_38(PandaHeaderAvatarUser pandaHeaderAvatarUser, C19348710g6 c19348710g6, User user, C1281390jLC c1281390jLC, int i) {
        super(0);
        this.$t = i;
        this.l3 = pandaHeaderAvatarUser;
        this.l2 = c19348710g6;
        this.l1 = user;
        this.l0 = c1281390jLC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S0400000_38(DuxImageView duxImageView, C192426109t c192426109t, C19244810Ap c19244810Ap, C192424109r c192424109r, int i) {
        super(0);
        this.$t = i;
        this.l1 = duxImageView;
        this.l3 = c192426109t;
        this.l2 = c19244810Ap;
        this.l0 = c192424109r;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S0400000_38(User user, SyncConfig syncConfig, C19342310f4 c19342310f4, Integer num, int i) {
        super(0);
        this.$t = i;
        this.l3 = user;
        this.l1 = syncConfig;
        this.l0 = c19342310f4;
        this.l2 = num;
    }
}
