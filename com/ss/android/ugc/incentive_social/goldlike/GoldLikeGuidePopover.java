package com.ss.android.ugc.incentive_social.goldlike;

import X.AbstractC19823812aX;
import X.C0LNW;
import X.C112J;
import X.C112K;
import X.C779860Ubl;
import X.InterfaceC1036180cxh;
import Y.AContinuationS94S1100000_20;
import android.R;
import android.app.Activity;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GoldLikeGuidePopover extends AbstractC19823812aX<DuxPopover> {
    public static final Lazy<Keva> b = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(676));
    public static Boolean c;

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        final String string;
        View viewFindViewById;
        View viewFindViewWithTag;
        String string2;
        long j;
        Intrinsics.checkNotNullParameter(context, "context");
        final Activity activityLIZJ = context.LIZJ();
        if (activityLIZJ == null) {
            activityLIZJ = AppMonitor.INSTANCE.getCurrentActivity();
        }
        GoldLikeGuidePopoverTrigger goldLikeGuidePopoverTrigger = GoldLikeGuidePopoverTrigger.LIZ;
        goldLikeGuidePopoverTrigger.getClass();
        BaseBundle baseBundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(goldLikeGuidePopoverTrigger));
        if (baseBundle != null) {
            string = baseBundle.getString("aid");
        } else {
            string = null;
        }
        if (activityLIZJ != null) {
            viewFindViewById = activityLIZJ.findViewById(R.id.content);
        } else {
            viewFindViewById = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gold_like");
        sb.append(string);
        String strRelease = StringBuilderCache.release(sb);
        if (viewFindViewById != null) {
            viewFindViewWithTag = viewFindViewById.findViewWithTag(strRelease);
        } else {
            viewFindViewWithTag = null;
        }
        if (baseBundle == null || (string2 = baseBundle.getString("text")) == null) {
            string2 = "";
        }
        if (baseBundle != null) {
            j = baseBundle.getLong("duration");
        } else {
            j = 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showPopView: activity=");
        sb2.append(activityLIZJ);
        sb2.append(", aid=");
        sb2.append(string);
        sb2.append(", tag=");
        sb2.append(strRelease);
        sb2.append(", anchorView=");
        sb2.append(viewFindViewWithTag);
        C779860Ubl.LIZJ("gold_like_popover", StringBuilderCache.release(sb2));
        if (activityLIZJ == null || viewFindViewWithTag == null || !StringUtilsKt.isNonNullOrEmpty(string2) || j <= 0) {
            return null;
        }
        DuxPopover.Builder builder = new DuxPopover.Builder(activityLIZJ);
        builder.LJI = true;
        builder.setAutoDismissDelayMillis(j);
        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
        builder.setBubbleText(string2);
        builder.setOutSideTouchable(true);
        builder.LIZ(3);
        builder.LJIJJLI = new InterfaceC1036180cxh() { // from class: X.0X1v
            @Override // X.InterfaceC1036180cxh
            public final void bubbleShow() {
                Task.delay(250L).continueWith(new AContinuationS94S1100000_20(activityLIZJ, string, 2));
            }
        };
        DuxPopover duxPopoverBuild = builder.build();
        duxPopoverBuild.show(viewFindViewWithTag, 3, true);
        return duxPopoverBuild;
    }

    public static final class Companion {
        public static void LIZ(FragmentActivity activity, final String aid, final String popoverText, final long j) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(aid, "aid");
            Intrinsics.checkNotNullParameter(popoverText, "popoverText");
            GoldLikeGuidePopoverTrigger goldLikeGuidePopoverTrigger = GoldLikeGuidePopoverTrigger.LIZ;
            goldLikeGuidePopoverTrigger.getClass();
            PopViewManager.LJIIIIZZ(activity, new String[]{C0LNW.LIZ(goldLikeGuidePopoverTrigger)}, new Function0<Object>() { // from class: com.ss.android.ugc.incentive_social.goldlike.GoldLikeGuidePopover$Companion$tryShowGuidPopover$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Bundle bundle = new Bundle();
                    String str = aid;
                    String str2 = popoverText;
                    long j2 = j;
                    bundle.putString("aid", str);
                    bundle.putString("text", str2);
                    bundle.putLong("duration", j2);
                    return bundle;
                }
            });
            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, activity, activity), goldLikeGuidePopoverTrigger);
        }
    }
}
