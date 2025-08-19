package com.ss.android.ugc.aweme.profile.cardentry;

import X.AbstractC1022380cbR;
import X.C098S;
import X.C10TZ;
import X.C10U2;
import X.C10WB;
import X.C1115700f1x;
import X.C112J;
import X.C19408010pf;
import X.C19512111Fk;
import X.C549160LYx;
import X.C856600XcF;
import android.animation.AnimatorSet;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesServiceV3;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileState;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class CardEntryDiamondGuideTask extends AbstractC1022380cbR {
    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        ProfileState profileStateLJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ == null || (profileStateLJFF = myProfileGuideWidgetLIZJ.LJFF()) == null || !profileStateLJFF.getUserVisibleHint()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(3300)) {
            return true;
        }
        DiamondCardEntryUtils.LIZ.getClass();
        return !DiamondCardEntryUtils.LIZJ();
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        ProfileViewModel profileViewModelLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(3300)) {
            C549160LYx.LIZ(this, true);
            return;
        }
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ != null && (profileViewModelLIZ = myProfileGuideWidgetLIZJ.LIZ()) != null) {
            profileViewModelLIZ.Zk1(new ALambdaS511S0200000_38(context, this, 104));
        } else {
            C549160LYx.LIZ(this, false);
        }
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        ProfileBubbleManager profileBubbleManager;
        Boolean boolValueOf;
        C10U2 c10u2LIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        C10TZ c10tz = C10WB.LIZIZ(context).f;
        Boolean boolValueOf2 = null;
        if (c10tz != null) {
            profileBubbleManager = c10tz.q;
        } else {
            profileBubbleManager = null;
        }
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        C10TZ c10tz2 = C10WB.LIZIZ(context).f;
        if (fragmentActivityLIZJ != null && c10tz2 != null) {
            MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
            if (myProfileGuideWidgetLIZJ != null) {
                boolValueOf = Boolean.valueOf(myProfileGuideWidgetLIZJ.LJIILIIL());
            } else {
                boolValueOf = null;
            }
            if (!C098S.LIZIZ(boolValueOf)) {
                if (profileBubbleManager != null) {
                    boolValueOf2 = Boolean.valueOf(profileBubbleManager.LIZIZ);
                }
                if (!C098S.LIZIZ(boolValueOf2) && C19512111Fk.LIZIZ.isInMainPageProfile(fragmentActivityLIZJ) && profileBubbleManager != null && (c10u2LIZJ = profileBubbleManager.LIZJ()) != null && !c10u2LIZJ.LJI && !c10u2LIZJ.LJIIIIZZ) {
                    if (c10tz2.a && AccountProxyService.userService().getCurUser().cardEntriesInfoV3 != null) {
                        PandaCardEntriesServiceV3 pandaCardEntriesServiceV3 = (PandaCardEntriesServiceV3) c10tz2.LIZLLL(PandaCardEntriesServiceV3.class);
                        if (pandaCardEntriesServiceV3 != null) {
                            CardEntriesScrollView cardEntriesScrollView = pandaCardEntriesServiceV3.f;
                            DiamondCardEntryUtils.LIZ.getClass();
                            AnimatorSet animatorSetLIZIZ = DiamondCardEntryUtils.LIZIZ(cardEntriesScrollView, wrapper);
                            if (animatorSetLIZIZ != null && cardEntriesScrollView != null) {
                                pandaCardEntriesServiceV3.f11805m = wrapper;
                                pandaCardEntriesServiceV3.l = animatorSetLIZIZ;
                                TimonTransmit.android_view_View_postDelayed(cardEntriesScrollView, pandaCardEntriesServiceV3.o, 500L);
                                return;
                            }
                            wrapper.LIZJ();
                            return;
                        }
                        wrapper.LIZJ();
                        return;
                    }
                    C19408010pf c19408010pf = (C19408010pf) c10tz2.LIZLLL(C19408010pf.class);
                    if (c19408010pf != null) {
                        CardEntriesScrollView cardEntriesScrollView2 = c19408010pf.f;
                        DiamondCardEntryUtils.LIZ.getClass();
                        AnimatorSet animatorSetLIZIZ2 = DiamondCardEntryUtils.LIZIZ(cardEntriesScrollView2, wrapper);
                        if (animatorSetLIZIZ2 != null && cardEntriesScrollView2 != null) {
                            c19408010pf.f3955m = wrapper;
                            c19408010pf.l = animatorSetLIZIZ2;
                            TimonTransmit.android_view_View_postDelayed(cardEntriesScrollView2, c19408010pf.r, 500L);
                            return;
                        }
                        wrapper.LIZJ();
                        return;
                    }
                    wrapper.LIZJ();
                    return;
                }
            }
        }
        wrapper.LIZJ();
    }
}
