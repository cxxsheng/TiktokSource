package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.more;

import X.C20227113yU;
import X.C20228813yl;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.a;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.a;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS263S0300000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;

/* loaded from: classes36.dex */
public final class h implements a {
    public final /* synthetic */ MiniAppLandingPageMoreFragment LIZ;

    public h(MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment) {
        this.LIZ = miniAppLandingPageMoreFragment;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [T, kotlin.jvm.internal.ALambdaS871S0100000_40] */
    @Override // com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.a
    public final void LIZ(int i, View item, LandingPageMiniAppInfo miniAppInfo) {
        C20227113yU c20227113yU;
        Integer numValueOf;
        C20228813yl next;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(miniAppInfo, "miniAppInfo");
        MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment = this.LIZ;
        miniAppLandingPageMoreFragment.getClass();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        FragmentActivity activity = miniAppLandingPageMoreFragment.getActivity();
        if (activity != null && (c20227113yU = miniAppLandingPageMoreFragment.e) != null) {
            Iterator<C20228813yl> it = c20227113yU.LIZ.iterator();
            do {
                numValueOf = null;
                if (it.hasNext()) {
                    next = it.next();
                } else {
                    return;
                }
            } while (!Intrinsics.areEqual(next.LIZIZ, miniAppInfo));
            LandingPageMiniAppInfo landingPageMiniAppInfo = next.LIZIZ;
            if (landingPageMiniAppInfo != null) {
                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                builder.setUseDefaultView(false);
                builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(miniAppLandingPageMoreFragment.getResources(), R.color.__res_0x7f06139b));
                builder.LJJIIJZLJL = true;
                builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
                a.C0321a c0321a = new a.C0321a(activity);
                if (landingPageMiniAppInfo.isCollected()) {
                    c0321a.LIZ("取消收藏", new ALambdaS263S0300000_40(landingPageMiniAppInfo, (LandingPageMiniAppInfo) miniAppLandingPageMoreFragment, (MiniAppLandingPageMoreFragment) objectRef, (Ref.ObjectRef<Function0<Unit>>) 17));
                } else {
                    c0321a.LIZ("收藏", new ALambdaS263S0300000_40(landingPageMiniAppInfo, (LandingPageMiniAppInfo) miniAppLandingPageMoreFragment, (MiniAppLandingPageMoreFragment) objectRef, (Ref.ObjectRef<Function0<Unit>>) 18));
                }
                if (i == 1001) {
                    c0321a.LIZ("删除", new ALambdaS263S0300000_40(miniAppLandingPageMoreFragment, (MiniAppLandingPageMoreFragment) landingPageMiniAppInfo, (LandingPageMiniAppInfo) objectRef, (Ref.ObjectRef<Function0<Unit>>) 19));
                }
                com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.a aVarLIZIZ = c0321a.LIZIZ();
                aVarLIZIZ.setElevation(100.0f);
                builder.setView(aVarLIZIZ);
                builder.LJFF = true;
                builder.LIZJ(UnitUtils.dp2px(114.0d));
                DuxPopover duxPopoverBuild = builder.build();
                objectRef.element = new ALambdaS871S0100000_40(duxPopoverBuild, 187);
                C20227113yU c20227113yU2 = miniAppLandingPageMoreFragment.e;
                if (c20227113yU2 != null) {
                    int size = c20227113yU2.LIZ.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size) {
                            if (Intrinsics.areEqual(landingPageMiniAppInfo, c20227113yU2.LIZ.get(i2).LIZIZ)) {
                                break;
                            } else {
                                i2++;
                            }
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    numValueOf = Integer.valueOf(i2);
                }
                IntRange intRange = new IntRange(0, 3);
                if (numValueOf != null && intRange.contains(numValueOf.intValue())) {
                    PopoverHelper.LIZ.showPopoverSmartly(duxPopoverBuild, item, 80, true, 0.0f, 0, UnitUtils.dp2px(0.0d), false);
                } else {
                    PopoverHelper.LIZ.showPopoverSmartly(duxPopoverBuild, item, 48, true, 0.0f, 0, UnitUtils.dp2px(2.0d), false);
                }
            }
        }
    }
}
