package com.ss.android.ugc.aweme.pad_impl.profile;

import X.AbstractC1331840keZ;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType;
import com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class PadUIManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    public static final Map<Integer, PadUIConfig> LIZIZ = new LinkedHashMap();
    public static int LIZJ;
    public static String LIZLLL;
    public static String LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static boolean LJII;
    public static final List<String> LJIIIIZZ;
    public static final List<String> LJIIIZ;

    static {
        SectionInteractType sectionInteractType = SectionInteractType.PAD_CHANNEL_HEAD_STABLE_NUM;
        LJI = true;
        LJII = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add("homepage_hot");
        arrayList.add("homepage_hot_container");
        arrayList.add("homepage_follow");
        arrayList.add("homepage_home");
        arrayList.add("homepage_familiar");
        arrayList.add("homepage_pad_game");
        arrayList.add("homepage_nearby");
        arrayList.add("homepage_pad_kids_v2");
        arrayList.add("homepage_pad_hot");
        LJIIIIZZ = arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("homepage_hot");
        arrayList2.add("homepage_hot_container");
        arrayList2.add("homepage_follow");
        arrayList2.add("homepage_home");
        arrayList2.add("homepage_familiar");
        arrayList2.add("homepage_pad_game");
        arrayList2.add("homepage_nearby");
        arrayList2.add("homepage_pad_kids_v2");
        arrayList2.add("homepage_pad_hot");
        arrayList2.add("homepage_tablive");
        LJIIIZ = arrayList2;
    }

    public static boolean LIZJ() {
        boolean z;
        String strCurrentSelectTab;
        String str = LIZLLL;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String strCurrentShowTab = null;
        if (z) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentSelectTab = topTabAbility.currentSelectTab(false);
            } else {
                strCurrentSelectTab = null;
            }
            LIZLLL = strCurrentSelectTab;
        }
        String str2 = LJ;
        if (str2 == null || str2.length() == 0) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            }
            LJ = strCurrentShowTab;
        }
        if (Intrinsics.areEqual(LIZLLL, "homepage_hot_container") && !LJI) {
            return false;
        }
        if (Intrinsics.areEqual(LIZLLL, "homepage_nearby") && !LJII) {
            return false;
        }
        if (Intrinsics.areEqual(LJ, "homepage_familiar")) {
            return true;
        }
        List<String> list = LJIIIIZZ;
        if (!CollectionsKt___CollectionsKt.contains(list, LIZLLL) || !CollectionsKt___CollectionsKt.contains(list, LJ)) {
            return false;
        }
        return true;
    }

    public static int LJ(int i) {
        if (i < BreakPointClass.LJ.LIZ) {
            return 0;
        }
        if (i < BreakPointClass.LJFF.LIZ) {
            return 1;
        }
        if (i < BreakPointClass.LJII.LIZ) {
            return 2;
        }
        if (i < BreakPointClass.LJIIJ.LIZ) {
            return 3;
        }
        if (i < BreakPointClass.LJIIJJI.LIZ) {
            return 4;
        }
        return 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008a  */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.02ur] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZLLL(androidx.fragment.app.FragmentActivity r12) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager.LIZLLL(androidx.fragment.app.FragmentActivity):int");
    }

    public static void LIZ(final RecyclerView recyclerView, final RecyclerView.ItemDecoration itemDecoration) {
        if (recyclerView != null) {
            if (!recyclerView.isComputingLayout() && recyclerView.getScrollState() == 0) {
                if (recyclerView.getItemDecorationCount() > 0) {
                    for (int itemDecorationCount = recyclerView.getItemDecorationCount() - 1; -1 < itemDecorationCount; itemDecorationCount--) {
                        recyclerView.removeItemDecorationAt(itemDecorationCount);
                    }
                }
                recyclerView.addItemDecoration(itemDecoration);
                return;
            }
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.1BL5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lazy lazy = PadUIManager.LIZ;
                    PadUIManager.LIZ(recyclerView, itemDecoration);
                }
            });
        }
    }

    public static void LIZIZ(RecyclerView recyclerView, boolean z, Integer num) {
        GridLayoutManager gridLayoutManager;
        int iLJ;
        RecyclerView.Adapter adapter;
        AbstractC1331840keZ abstractC1331840keZ;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
            if (num == null) {
                DuxWindowAdaptManager.INSTANCE.getClass();
                BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                if (breakPointClassLJIIIZ == null) {
                    iLJ = -1;
                } else {
                    iLJ = LJ(breakPointClassLJIIIZ.LIZ);
                }
            } else {
                iLJ = LJ(num.intValue());
            }
            Map<Integer, PadUIConfig> map = LIZIZ;
            PadUIConfig padUIConfig = (PadUIConfig) ((LinkedHashMap) map).get(Integer.valueOf(iLJ));
            if (padUIConfig == null) {
                if (iLJ != 0 && iLJ != 1 && iLJ != 2) {
                    if (iLJ != 3) {
                        if (iLJ != 4) {
                            padUIConfig = new PadUIConfig(Integer.valueOf(DimensUtilKt.LIZIZ(2)), 5);
                        } else {
                            padUIConfig = new PadUIConfig(Integer.valueOf(DimensUtilKt.LIZIZ(2)), 5);
                        }
                    } else {
                        padUIConfig = new PadUIConfig(Integer.valueOf(DimensUtilKt.LIZIZ(1)), 4);
                    }
                } else {
                    padUIConfig = new PadUIConfig(Integer.valueOf(DimensUtilKt.LIZIZ(1)), 3);
                }
                map.put(Integer.valueOf(iLJ), padUIConfig);
            }
            Integer num2 = padUIConfig.LIZIZ;
            if (num2 != null) {
                gridLayoutManager.setSpanCount(num2.intValue());
            }
            RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
            if ((adapter2 instanceof AbstractC1331840keZ) && (abstractC1331840keZ = (AbstractC1331840keZ) adapter2) != null) {
                abstractC1331840keZ.y = gridLayoutManager.getSpanCount();
            }
            if (recyclerView.getItemDecorationCount() > 0) {
                for (int itemDecorationCount = recyclerView.getItemDecorationCount() - 1; -1 < itemDecorationCount; itemDecorationCount--) {
                    recyclerView.removeItemDecorationAt(itemDecorationCount);
                }
            }
            RecyclerView.ItemDecoration itemDecoration = (RecyclerView.ItemDecoration) padUIConfig.LIZJ.getValue();
            if (itemDecoration != null) {
                recyclerView.addItemDecoration(itemDecoration);
            }
            if (z && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
        }
    }
}
