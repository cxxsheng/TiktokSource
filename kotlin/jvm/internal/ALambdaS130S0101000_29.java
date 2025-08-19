package kotlin.jvm.internal;

import X.C1360500lOn;
import X.C1369280lcx;
import X.C1369370ld6;
import X.C1369390ld8;
import X.C1379050lsi;
import X.C1380390lus;
import X.C19339210eZ;
import X.C556160Lkp;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.jedi.arch.JediPairEvent;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterListView;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api.EcAssetListApi$NAVIGATE;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic.MediaListState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.story.StoryFeedPageParam;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS130S0101000_29 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS130S0101000_29 aLambdaS130S0101000_29, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        FilterListView filterListView = (FilterListView) aLambdaS130S0101000_29.l0;
        RecyclerView.LayoutManager layoutManager = filterListView.LIZ.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && layoutManager != null) {
            C1360500lOn c1360500lOn = new C1360500lOn(filterListView.LIZ.getContext());
            c1360500lOn.setTargetPosition(iIntValue);
            layoutManager.startSmoothScroll(c1360500lOn);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS130S0101000_29 aLambdaS130S0101000_29, Object obj) {
        MediaListState setState = (MediaListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.previewOn, setState.stateEvent, new JediPairEvent<>(new Pair((EcAssetListApi$NAVIGATE) aLambdaS130S0101000_29.l0, Integer.valueOf(aLambdaS130S0101000_29.i1))), setState.selectCountEvent, setState.showStatus, setState.albumDeleted, setState.exitManageMode, setState.title);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS130S0101000_29 aLambdaS130S0101000_29, Object obj) {
        String uid;
        String secUid;
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IUserService iUserService = C556160Lkp.LIZ;
        User user = (User) aLambdaS130S0101000_29.l0;
        String str = "";
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        User user2 = (User) aLambdaS130S0101000_29.l0;
        if (user2 != null && (secUid = user2.getSecUid()) != null) {
            str = secUid;
        }
        return iUserService.LJIILIIL(new C19339210eZ(uid, str, 1, aLambdaS130S0101000_29.i1, "NotSeeHimPostPanel"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS130S0101000_29 aLambdaS130S0101000_29, Object obj) {
        C1369390ld8 setState = (C1369390ld8) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1369390ld8.LIZ(setState, null, null, null, null, null, null, null, null, null, new UIEvent(new C1369370ld6((C1369280lcx) aLambdaS130S0101000_29.l0, aLambdaS130S0101000_29.i1)), null, null, null, null, null, null, 130559);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS130S0101000_29 aLambdaS130S0101000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1380390lus.LIZ(setState, null, null, null, null, new UIEvent(new Pair((List) aLambdaS130S0101000_29.l0, Integer.valueOf(aLambdaS130S0101000_29.i1))), null, null, null, null, null, null, 4079);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS130S0101000_29 aLambdaS130S0101000_29, Object obj) {
        boolean zBooleanValue;
        StoryFeedPageParam build = (StoryFeedPageParam) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        String userId = ((MomentFeedPageParam) aLambdaS130S0101000_29.l0).getUserId();
        if (userId == null) {
            userId = ((MomentFeedPageParam) aLambdaS130S0101000_29.l0).getUid();
        }
        build.LIZJ = userId;
        build.LIZLLL = ((MomentFeedPageParam) aLambdaS130S0101000_29.l0).getInsertedAwemeId();
        build.setEnterFrom(((MomentFeedPageParam) aLambdaS130S0101000_29.l0).getEnterFrom());
        build.LJIILL = ((MomentFeedPageParam) aLambdaS130S0101000_29.l0).getEventType();
        build.setSource(Integer.valueOf(aLambdaS130S0101000_29.i1));
        ((MomentFeedPageParam) aLambdaS130S0101000_29.l0).getPreviousPage();
        ((MomentFeedPageParam) aLambdaS130S0101000_29.l0).getShootEnterFrom();
        Boolean boolIsFromMomentTab = ((MomentFeedPageParam) aLambdaS130S0101000_29.l0).isFromMomentTab();
        int iIntValue = 0;
        if (boolIsFromMomentTab != null) {
            zBooleanValue = boolIsFromMomentTab.booleanValue();
        } else {
            zBooleanValue = false;
        }
        build.LJ = zBooleanValue;
        build.LJFF = Long.valueOf(((MomentFeedPageParam) aLambdaS130S0101000_29.l0).getClickEntryTimeStamp());
        build.LJI = ((MomentFeedPageParam) aLambdaS130S0101000_29.l0).getCommentCid();
        build.LJIIZILJ = Integer.valueOf(((MomentFeedPageParam) aLambdaS130S0101000_29.l0).getCommentListTab());
        Integer headCount = ((MomentFeedPageParam) aLambdaS130S0101000_29.l0).getHeadCount();
        if (headCount != null) {
            iIntValue = headCount.intValue();
        }
        build.LJII = iIntValue;
        build.LJIIIIZZ = ((MomentFeedPageParam) aLambdaS130S0101000_29.l0).getCircleSource();
        build.LJIIIZ = ((MomentFeedPageParam) aLambdaS130S0101000_29.l0).getColorRingReadStatus();
        build.LJIILIIL = Integer.valueOf(((MomentFeedPageParam) aLambdaS130S0101000_29.l0).getPageType());
        build.LJIIJJI = ((MomentFeedPageParam) aLambdaS130S0101000_29.l0).isFromDiggNotice();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0101000_29(User user, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = user;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0101000_29(FilterListView filterListView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = filterListView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0101000_29(C1369280lcx c1369280lcx, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1369280lcx;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0101000_29(MomentFeedPageParam momentFeedPageParam, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = momentFeedPageParam;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S0101000_29(List list, List<C1379050lsi> list2, int i) {
        super(1);
        this.$t = i;
        this.l0 = list;
        this.i1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0101000_29(EcAssetListApi$NAVIGATE ecAssetListApi$NAVIGATE, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = ecAssetListApi$NAVIGATE;
        this.i1 = i;
    }
}
