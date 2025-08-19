package kotlin.jvm.internal;

import X.C0BY4;
import X.C0BYG;
import X.C0C07;
import X.C0C58;
import X.C0CB7;
import X.C12M5;
import X.C289910BHu;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListPresenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListType;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public class ALambdaS0S1120000_6 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1120000_6 aLambdaS0S1120000_6, Object obj) {
        PlayerInfoListData playerInfoListData;
        int size;
        C12M5 c12m5 = (C12M5) obj;
        BaseTalkApplyListPresenter baseTalkApplyListPresenter = (BaseTalkApplyListPresenter) aLambdaS0S1120000_6.l1;
        long modifyTimeInNano = 0;
        if (!aLambdaS0S1120000_6.z3) {
            List<ILinkPlayerInfoBridge> playerInfo = ((PlayerInfoListData) c12m5.LIZJ).getPlayerInfo();
            if (playerInfo == null) {
                playerInfo = CollectionsKt__CollectionsKt.emptyList();
            }
            baseTalkApplyListPresenter.getClass();
            if (playerInfo != null && (size = playerInfo.size()) > 0) {
                modifyTimeInNano = playerInfo.get(size - 1).getModifyTimeInNano();
            }
        }
        baseTalkApplyListPresenter.LIZLLL = modifyTimeInNano;
        if (c12m5 != null && (playerInfoListData = (PlayerInfoListData) c12m5.LIZJ) != null) {
            BaseTalkApplyListPresenter baseTalkApplyListPresenter2 = (BaseTalkApplyListPresenter) aLambdaS0S1120000_6.l1;
            String str = aLambdaS0S1120000_6.s0;
            boolean z = aLambdaS0S1120000_6.z2;
            C0C58.LJIIL().LJJJIL = playerInfoListData.getNow();
            baseTalkApplyListPresenter2.LJ = playerInfoListData.getHasMore();
            if (playerInfoListData.getSortStrategy() != 71 && playerInfoListData.getSortStrategy() != 41) {
                PluginProperty<Integer> pluginProperty = C0C07.LLJJJJJIL;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, 40);
            } else {
                PluginProperty<Integer> pluginProperty2 = C0C07.LLJJJJJIL;
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, 41);
            }
            C0BYG c0byg = (C0BYG) baseTalkApplyListPresenter2.LIZIZ;
            if (c0byg != null) {
                List<ILinkPlayerInfoBridge> playerInfo2 = playerInfoListData.getPlayerInfo();
                if (playerInfo2 == null) {
                    playerInfo2 = CollectionsKt__CollectionsKt.emptyList();
                }
                long totalCount = playerInfoListData.getTotalCount();
                boolean z2 = baseTalkApplyListPresenter2.LJ;
                String nextCursor = playerInfoListData.getNextCursor();
                if (nextCursor == null) {
                    nextCursor = "";
                }
                c0byg.wV(playerInfo2, totalCount, z2, nextCursor, str, playerInfoListData.getShowPaidLinkGuide(), WaitingListType.NORMAL.ordinal(), false, z);
            }
            C0BYG c0byg2 = (C0BYG) baseTalkApplyListPresenter2.LIZIZ;
            if (c0byg2 != null) {
                c0byg2.uV(playerInfoListData.getHasPreApply());
            }
            C0CB7.LJJJJZ(playerInfoListData.getTotalCount(), false, true);
        }
        ((BaseTalkApplyListPresenter) aLambdaS0S1120000_6.l1).LJFF = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1120000_6 aLambdaS0S1120000_6, Object obj) {
        PlayerInfoListData playerInfoListData;
        List<ILinkPlayerInfoBridge> listEmptyList;
        int size;
        PlayerInfoListData playerInfoListData2;
        C12M5 c12m5 = (C12M5) obj;
        com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter baseTalkApplyListPresenter = (com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter) aLambdaS0S1120000_6.l1;
        long modifyTimeInNano = 0;
        if (!aLambdaS0S1120000_6.z3) {
            if (c12m5 == null || (playerInfoListData2 = (PlayerInfoListData) c12m5.LIZJ) == null || (listEmptyList = playerInfoListData2.getPlayerInfo()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            baseTalkApplyListPresenter.getClass();
            if (listEmptyList != null && (size = listEmptyList.size()) > 0) {
                modifyTimeInNano = listEmptyList.get(size - 1).getModifyTimeInNano();
            }
        }
        baseTalkApplyListPresenter.LIZLLL = modifyTimeInNano;
        if (c12m5 != null && (playerInfoListData = (PlayerInfoListData) c12m5.LIZJ) != null) {
            com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter baseTalkApplyListPresenter2 = (com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter) aLambdaS0S1120000_6.l1;
            String str = aLambdaS0S1120000_6.s0;
            boolean z = aLambdaS0S1120000_6.z2;
            C0C58.LJIIL().LJJJIL = playerInfoListData.getNow();
            baseTalkApplyListPresenter2.LJ = playerInfoListData.getHasMore();
            if (playerInfoListData.getSortStrategy() != 71 && playerInfoListData.getSortStrategy() != 41) {
                if (playerInfoListData.getSortStrategy() == 42) {
                    PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, 42);
                } else {
                    PluginProperty<Integer> pluginProperty2 = LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE;
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, 40);
                }
            } else {
                PluginProperty<Integer> pluginProperty3 = LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE;
                pluginProperty3.getClass();
                C289910BHu.LJ(pluginProperty3, 41);
            }
            C0BY4 c0by4 = (C0BY4) baseTalkApplyListPresenter2.LIZIZ;
            if (c0by4 != null) {
                List<ILinkPlayerInfoBridge> playerInfo = playerInfoListData.getPlayerInfo();
                if (playerInfo == null) {
                    playerInfo = CollectionsKt__CollectionsKt.emptyList();
                }
                long totalCount = playerInfoListData.getTotalCount();
                boolean z2 = baseTalkApplyListPresenter2.LJ;
                String nextCursor = playerInfoListData.getNextCursor();
                if (nextCursor == null) {
                    nextCursor = "";
                }
                c0by4.th(playerInfo, totalCount, z2, nextCursor, str, playerInfoListData.getShowPaidLinkGuide(), WaitingListType.NORMAL.ordinal(), false, z);
            }
            C0BY4 c0by42 = (C0BY4) baseTalkApplyListPresenter2.LIZIZ;
            if (c0by42 != null) {
                c0by42.Ig(playerInfoListData.getHasPreApply());
            }
            C0CB7.LJJJJZ(playerInfoListData.getTotalCount(), false, true);
        }
        ((com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter) aLambdaS0S1120000_6.l1).LJFF = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1120000_6(BaseTalkApplyListPresenter baseTalkApplyListPresenter, boolean z, String str, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseTalkApplyListPresenter;
        this.z3 = z;
        this.s0 = str;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1120000_6(com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter baseTalkApplyListPresenter, boolean z, String str, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseTalkApplyListPresenter;
        this.z3 = z;
        this.s0 = str;
        this.z2 = z2;
    }
}
