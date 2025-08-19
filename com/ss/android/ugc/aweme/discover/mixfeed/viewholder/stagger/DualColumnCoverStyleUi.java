package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger;

import X.AbstractC866550XsI;
import X.C0YD4;
import X.C866570XsK;
import X.C867490Xto;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.DualColumnCoverStyleExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.GeneralSearchColumnAutoPlayCardWhitelist;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchColumnAutoPlayExpForAlbum;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayer;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.settings.FtStaggerDualColumnLargeFont;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes15.dex */
public final class DualColumnCoverStyleUi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(278));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(279));

    public static Class LJFF() {
        if (!LJ() && DualColumnCoverStyleExperiment.LIZ()) {
            return C0YD4.class;
        }
        return SearchPlayer.class;
    }

    @JvmStatic
    public static final int LIZ() {
        if (LJ()) {
            if (!((Boolean) SearchColumnAutoPlayExpForAlbum.LIZ.getValue()).booleanValue()) {
                return R.layout.__res_0x7f0d30a8;
            }
            return R.layout.__res_0x7f0d30a7;
        }
        if (DualColumnCoverStyleExperiment.LIZ()) {
            return R.layout.__res_0x7f0d30a8;
        }
        return R.layout.__res_0x7f0d30a7;
    }

    public static boolean LJ() {
        String str;
        if (!GeneralSearchColumnAutoPlayCardWhitelist.LIZ(false)) {
            return false;
        }
        Lazy lazy = SearchTools.LIZ;
        FragmentActivity fragmentActivityLJIILL = SearchTools.LJIILL();
        if (!(fragmentActivityLJIILL instanceof SearchResultActivity)) {
            return false;
        }
        TabFeedModel tabFeedModelLJ = SearchTools.LJ(fragmentActivityLJIILL);
        if (tabFeedModelLJ != null) {
            str = tabFeedModelLJ.tabType;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "general")) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final float LIZLLL(float f) {
        if (Math.abs(f - 1.0f) < 0.01d) {
            return 1.0f;
        }
        if (f < 1.0f) {
            return 0.75f;
        }
        return 1.3333334f;
    }

    @JvmStatic
    public static final String LJI(Aweme aweme, SearchMixFeed searchMixFeed) {
        Integer numValueOf;
        Pair pairLIZIZ;
        Object objCreateFailure;
        String strReplace$default;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String str = null;
        if (searchMixFeed != null) {
            numValueOf = Integer.valueOf(searchMixFeed.getDoubleColumnLayoutType());
        } else {
            numValueOf = null;
        }
        Lazy<Double> lazy = SearchBaseVideoStaggerViewHolder.S;
        boolean z = true;
        if (!SearchIterationCodeSettings.LIZIZ("fix_stagger_dual_column_cover_ratio")) {
            pairLIZIZ = C867490Xto.LIZJ(aweme);
        } else {
            pairLIZIZ = C867490Xto.LIZIZ(aweme);
        }
        int iIntValue = ((Number) pairLIZIZ.getFirst()).intValue();
        int iIntValue2 = ((Number) pairLIZIZ.getSecond()).intValue();
        try {
            objCreateFailure = Float.valueOf(iIntValue / iIntValue2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.vie.sta6.vie.sea126", "whrat1bvi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Float fValueOf = Float.valueOf(1.0f);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = fValueOf;
        }
        Triple triple = new Triple(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Float.valueOf(((Number) objCreateFailure).floatValue()));
        String desc = aweme.getDesc();
        if (desc == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(desc, "\n", "", false, 4, (Object) null)) == null) {
            strReplace$default = "null";
        }
        if (!SearchIterationCodeSettings.LIZIZ("ft_stagger_dual_column")) {
            if (numValueOf == null || numValueOf.intValue() != 3) {
                z = false;
            }
            int iIntValue3 = ((Number) triple.getFirst()).intValue();
            int iIntValue4 = ((Number) triple.getSecond()).intValue();
            float fFloatValue = ((Number) triple.getThird()).floatValue();
            if (z) {
                if (Math.abs(fFloatValue - 1.0f) < 0.01d) {
                    str = "W,1:1";
                } else if (fFloatValue < 1.0f) {
                    str = "W,3:4";
                } else {
                    str = "W,4:3";
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ratioForTtLayoutType] okByFeed:");
            sb.append(z);
            sb.append(" width:");
            sb.append(iIntValue3);
            sb.append(" height:");
            sb.append(iIntValue4);
            sb.append(" ratio:");
            sb.append(fFloatValue);
            sb.append(" result:");
            sb.append(str);
            sb.append(" doubleColumnLayoutType:");
            sb.append(numValueOf);
            sb.append(" aweme:");
            sb.append(strReplace$default);
            StringBuilderCache.release(sb);
            if (str != null) {
                return str;
            }
        }
        Lazy lazy2 = DualColumnCoverStyleExperiment.LIZ;
        if (!MixMultiColumnExperiment.LIZJ && !LJ()) {
            return "H,5:8";
        }
        return "H,3:4";
    }

    public static void LIZJ(View view, Function1 originSizeFun, Function3 scaleFun) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(originSizeFun, "originSizeFun");
        Intrinsics.checkNotNullParameter(scaleFun, "scaleFun");
        AbstractC866550XsI abstractC866550XsI = (AbstractC866550XsI) LIZ.getValue();
        float f = abstractC866550XsI.LIZ;
        C866570XsK c866570XsK = C866570XsK.LIZIZ;
        if (f > 1.15f) {
            abstractC866550XsI = c866570XsK;
        }
        LIZIZ(view, abstractC866550XsI, originSizeFun, scaleFun);
    }

    public static void LIZIZ(View view, AbstractC866550XsI abstractC866550XsI, Function1 function1, Function3 function3) {
        if (!FtStaggerDualColumnLargeFont.LIZ()) {
            return;
        }
        Object tag = view.getTag(R.id.xdh);
        if (!(tag instanceof Number)) {
            tag = function1.invoke(view);
            view.setTag(R.id.xdh, tag);
        }
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type SIZE of com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.DualColumnCoverStyleUi.expandSizeInner");
        function3.invoke(view, tag, Float.valueOf(abstractC866550XsI.LIZ));
    }
}
