package kotlin.jvm.internal;

import X.C19670511qu;
import X.C19708111wy;
import X.C19759412Cn;
import X.C828200WUd;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.comment.edit.CommentEditorFullscreenDialog;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.StrategyFeedPlayController;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyTabAdapterV2;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GetGameFeedResponse;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyListDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes35.dex */
public class ALambdaS1S0121000_39 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public boolean z1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0121000_39 aLambdaS1S0121000_39, Object obj) {
        int size;
        Object obj2;
        Object obj3;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        View sendComment = ((CommentEditorFullscreenDialog) aLambdaS1S0121000_39.l0).getSendComment();
        Pair[] pairArr = new Pair[8];
        ArrayList<C828200WUd> arrayListZk1 = ((CommentEditorFullscreenDialog) aLambdaS1S0121000_39.l0).getViewModel().Zk1();
        if (arrayListZk1 != null) {
            size = arrayListZk1.size();
        } else {
            size = 0;
        }
        String str = ProfileManager.VERSION;
        if (size <= 0) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("if_with_picture", obj2);
        pairArr[1] = TuplesKt.to("rating", String.valueOf(((CommentEditorFullscreenDialog) aLambdaS1S0121000_39.l0).getRatingBar().getScore() * 2.0d));
        pairArr[2] = TuplesKt.to("enter_way", ((CommentEditorFullscreenDialog) aLambdaS1S0121000_39.l0).getViewModel().i);
        if (!aLambdaS1S0121000_39.z1) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("if_phone_info_shown", obj3);
        pairArr[4] = TuplesKt.to("comment_id", it);
        pairArr[5] = TuplesKt.to("keyword_count", String.valueOf(((CommentEditorFullscreenDialog) aLambdaS1S0121000_39.l0).getRvLabels().getLabelManager().LIZJ.size()));
        pairArr[6] = TuplesKt.to("text_length", String.valueOf(aLambdaS1S0121000_39.i3));
        if (!aLambdaS1S0121000_39.z2) {
            str = "0";
        }
        pairArr[7] = TuplesKt.to("is_starred_only", str);
        GamecpTracker.LJJIIJ(sendComment, "comment_write_success", MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0121000_39 aLambdaS1S0121000_39, Object obj) {
        List list;
        List<GameFeedTabInfo> list2;
        int labelSelectPosition;
        int iIntValue;
        int iIntValue2;
        GameStrategyListDialog gameStrategyListDialog;
        GamePromoteStrategyTabAdapterV2 gamePromoteStrategyTabAdapterV2;
        RecyclerView recyclerView;
        String str;
        boolean zBooleanValue;
        boolean z;
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV2;
        List<GameFeedItem> list3;
        List<GameFeedTabInfo> list4;
        C19759412Cn c19759412Cn = (C19759412Cn) obj;
        if (aLambdaS1S0121000_39.z2) {
            list = ((GetGameFeedResponse) c19759412Cn.LIZIZ).a;
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(((GameStrategyListDialog) aLambdaS1S0121000_39.l0).mFeedList);
            List<GameFeedItem> list5 = ((GetGameFeedResponse) c19759412Cn.LIZIZ).a;
            list = arrayList;
            if (list5 != null) {
                arrayList.addAll(list5);
                list = arrayList;
            }
        }
        if (aLambdaS1S0121000_39.z2 && ((list3 = ((GetGameFeedResponse) c19759412Cn.LIZIZ).a) == null || list3.size() == 0 || (list4 = ((GetGameFeedResponse) c19759412Cn.LIZIZ).e) == null || list4.size() == 0)) {
            ((GameStrategyListDialog) aLambdaS1S0121000_39.l0).showEmpty();
        } else {
            ((GameStrategyListDialog) aLambdaS1S0121000_39.l0).hideLoadingView();
        }
        GameStrategyListDialog gameStrategyListDialog2 = (GameStrategyListDialog) aLambdaS1S0121000_39.l0;
        if (!aLambdaS1S0121000_39.z1 || (list2 = ((GetGameFeedResponse) c19759412Cn.LIZIZ).e) == null) {
            list2 = gameStrategyListDialog2.mTabList;
        }
        gameStrategyListDialog2.mTabList = list2;
        if (list2.size() <= 1) {
            ConstraintLayout constraintLayout = ((GameStrategyListDialog) aLambdaS1S0121000_39.l0).mClTabView;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            RecyclerView recyclerView2 = ((GameStrategyListDialog) aLambdaS1S0121000_39.l0).mListView;
            if (recyclerView2 != null) {
                C19670511qu.LJII(0, recyclerView2);
            }
        } else {
            ConstraintLayout constraintLayout2 = ((GameStrategyListDialog) aLambdaS1S0121000_39.l0).mClTabView;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(0);
            }
            RecyclerView recyclerView3 = ((GameStrategyListDialog) aLambdaS1S0121000_39.l0).mListView;
            if (recyclerView3 != null) {
                C19670511qu.LJII(UtilityKotlinExtentionsKt.LIZJ(48), recyclerView3);
            }
        }
        GameStrategyListDialog gameStrategyListDialog3 = (GameStrategyListDialog) aLambdaS1S0121000_39.l0;
        if (aLambdaS1S0121000_39.z1) {
            labelSelectPosition = gameStrategyListDialog3.getLabelSelectPosition(gameStrategyListDialog3.mTabList);
        } else {
            labelSelectPosition = aLambdaS1S0121000_39.i3;
        }
        gameStrategyListDialog3.mCurTabPosition = labelSelectPosition;
        GameStrategyListDialog gameStrategyListDialog4 = (GameStrategyListDialog) aLambdaS1S0121000_39.l0;
        gameStrategyListDialog4.mCurTabInfo = (GameFeedTabInfo) CollectionsKt___CollectionsKt.getOrNull(gameStrategyListDialog4.mTabList, gameStrategyListDialog4.mCurTabPosition);
        GameStrategyListDialog gameStrategyListDialog5 = (GameStrategyListDialog) aLambdaS1S0121000_39.l0;
        GameFeedTabInfo gameFeedTabInfo = gameStrategyListDialog5.mCurTabInfo;
        String str2 = "";
        if (gameFeedTabInfo != null && (gamePromoteStrategyContentAdapterV2 = gameStrategyListDialog5.mContentAdapter) != null) {
            String str3 = gameFeedTabInfo.b;
            if (str3 == null) {
                str3 = "";
            }
            gamePromoteStrategyContentAdapterV2.LLLLLILLIL(gameFeedTabInfo, str3, "");
        }
        if (!aLambdaS1S0121000_39.z1) {
            GameStrategyListDialog gameStrategyListDialog6 = (GameStrategyListDialog) aLambdaS1S0121000_39.l0;
            int i = 0;
            for (Object obj2 : gameStrategyListDialog6.mTabList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                GameFeedTabInfo gameFeedTabInfo2 = (GameFeedTabInfo) obj2;
                if (i == gameStrategyListDialog6.mCurTabPosition) {
                    z = true;
                } else {
                    z = false;
                }
                gameFeedTabInfo2.c = Boolean.valueOf(z);
                i = i2;
            }
        }
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV22 = ((GameStrategyListDialog) aLambdaS1S0121000_39.l0).mContentAdapter;
        if (gamePromoteStrategyContentAdapterV22 != null) {
            Boolean bool = ((GetGameFeedResponse) c19759412Cn.LIZIZ).d;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            gamePromoteStrategyContentAdapterV22.LLLLLJIL(2, zBooleanValue);
        }
        GameStrategyListDialog gameStrategyListDialog7 = (GameStrategyListDialog) aLambdaS1S0121000_39.l0;
        Integer num = ((GetGameFeedResponse) c19759412Cn.LIZIZ).b;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = gameStrategyListDialog7.mVideoOffset;
        }
        gameStrategyListDialog7.mVideoOffset = iIntValue;
        GameStrategyListDialog gameStrategyListDialog8 = (GameStrategyListDialog) aLambdaS1S0121000_39.l0;
        Integer num2 = ((GetGameFeedResponse) c19759412Cn.LIZIZ).c;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = gameStrategyListDialog8.mLiveOffset;
        }
        gameStrategyListDialog8.mLiveOffset = iIntValue2;
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV23 = ((GameStrategyListDialog) aLambdaS1S0121000_39.l0).mContentAdapter;
        if (gamePromoteStrategyContentAdapterV23 != null) {
            C19708111wy c19708111wy = new C19708111wy(null);
            GameStrategyListDialog gameStrategyListDialog9 = (GameStrategyListDialog) aLambdaS1S0121000_39.l0;
            c19708111wy.LIZ = list;
            c19708111wy.LIZJ = Integer.valueOf(gameStrategyListDialog9.mVideoOffset);
            c19708111wy.LIZLLL = Integer.valueOf(gameStrategyListDialog9.mLiveOffset);
            c19708111wy.LJ = ((GetGameFeedResponse) c19759412Cn.LIZIZ).d;
            GameFeedTabInfo gameFeedTabInfo3 = gameStrategyListDialog9.mCurTabInfo;
            if (gameFeedTabInfo3 != null && (str = gameFeedTabInfo3.a) != null) {
                str2 = str;
            }
            c19708111wy.LJFF = str2;
            StrategyFeedPlayController strategyFeedPlayController = gamePromoteStrategyContentAdapterV23.p;
            strategyFeedPlayController.getClass();
            GameCPLogger.LIZJ("StrategyFeedPlayController", "setDetailFeedList ");
            strategyFeedPlayController.LIZLLL = c19708111wy;
        }
        if (list != null) {
            GameStrategyListDialog gameStrategyListDialog10 = (GameStrategyListDialog) aLambdaS1S0121000_39.l0;
            boolean z2 = aLambdaS1S0121000_39.z2;
            boolean z3 = aLambdaS1S0121000_39.z1;
            gameStrategyListDialog10.mFeedList = list;
            if (gameStrategyListDialog10.useNewUi && (z2 || z3)) {
                gameStrategyListDialog10.runLayoutAnimation(gameStrategyListDialog10.mListView, new ALambdaS870S0100000_39(gameStrategyListDialog10, 152));
            } else {
                GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV24 = gameStrategyListDialog10.mContentAdapter;
                if (gamePromoteStrategyContentAdapterV24 != null) {
                    gamePromoteStrategyContentAdapterV24.LLLLLIL(list);
                }
            }
        }
        if (aLambdaS1S0121000_39.z2 && (recyclerView = ((GameStrategyListDialog) aLambdaS1S0121000_39.l0).mListView) != null) {
            recyclerView.scrollToPosition(0);
        }
        if (aLambdaS1S0121000_39.z1 && (gamePromoteStrategyTabAdapterV2 = (gameStrategyListDialog = (GameStrategyListDialog) aLambdaS1S0121000_39.l0).mTabAdapter) != null) {
            gamePromoteStrategyTabAdapterV2.LLLLIL(gameStrategyListDialog.mTabList);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0121000_39(CommentEditorFullscreenDialog commentEditorFullscreenDialog, boolean z, int i, boolean z2, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = commentEditorFullscreenDialog;
        this.z1 = z;
        this.i3 = i;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0121000_39(boolean z, GameStrategyListDialog gameStrategyListDialog, boolean z2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.z2 = z;
        this.l0 = gameStrategyListDialog;
        this.z1 = z2;
        this.i3 = i;
    }
}
