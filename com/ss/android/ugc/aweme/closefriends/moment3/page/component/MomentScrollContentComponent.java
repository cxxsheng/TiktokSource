package com.ss.android.ugc.aweme.closefriends.moment3.page.component;

import X.AbstractC1403370mVw;
import X.C1301500jrd;
import X.C1405340mZ7;
import X.C508250Jpk;
import X.C983003m5;
import X.InterfaceC1404330mXU;
import X.InterfaceC1404340mXV;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentFloorScrollViewV3;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentScrollContentComponent;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentScrollContentComponent extends AbstractC1403370mVw {
    public MomentFloorScrollViewV3 e;
    public MomentPageFloorViewModel f;
    public MomentPageFloorFloorType g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentScrollContentComponent(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
    }

    public static String LLII(MomentPageFloorFloorType momentPageFloorFloorType) {
        int i;
        if (momentPageFloorFloorType != null && (i = C1301500jrd.LIZIZ[momentPageFloorFloorType.ordinal()]) != -1) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return "moment_aggregate_feed_page";
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return "moment_feed_page";
            }
            return "camera";
        }
        return "moment_direct_enter";
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        MomentPageFloorViewModel momentPageFloorViewModel;
        C983003m5<MomentPageFloorFloorType> c983003m5;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ViewModelProvider viewModelProviderLJJJJLL = LJJJJLL();
        if (viewModelProviderLJJJJLL != null) {
            momentPageFloorViewModel = (MomentPageFloorViewModel) viewModelProviderLJJJJLL.get(MomentPageFloorViewModel.class);
        } else {
            momentPageFloorViewModel = null;
        }
        this.f = momentPageFloorViewModel;
        if (momentPageFloorViewModel != null && (c983003m5 = momentPageFloorViewModel.i) != null) {
            c983003m5.observe(lifecycleOwner, new C508250Jpk(new Function1<MomentPageFloorFloorType, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentScrollContentComponent$observeVM$1
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:89:0x01b3  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType r29) {
                    /*
                        Method dump skipped, instructions count: 998
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentScrollContentComponent$observeVM$1.invoke(java.lang.Object):java.lang.Object");
                }
            }), true);
        }
    }

    public final String LLIFFJFJJ(MomentPageFloorFloorType momentPageFloorFloorType) {
        int i;
        if (momentPageFloorFloorType != null && (i = C1301500jrd.LIZIZ[momentPageFloorFloorType.ordinal()]) != -1) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return "moment_aggregate_feed_page";
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return "moment_feed_page";
            }
            return "camera_page";
        }
        String enterFrom = LJIIJ().getEnterFrom();
        Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
        return enterFrom;
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        MomentFloorScrollViewV3 momentFloorScrollViewV3 = (MomentFloorScrollViewV3) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zkp);
        this.e = momentFloorScrollViewV3;
        if (momentFloorScrollViewV3 != null) {
            momentFloorScrollViewV3.setScrollEnableListener(new InterfaceC1404340mXV() { // from class: X.0mWF
                @Override // X.InterfaceC1404340mXV
                public final boolean LIZIZ() {
                    MomentPageStage momentPageStage;
                    if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL()) {
                        return false;
                    }
                    IMomentCameraStageViewModel iMomentCameraStageViewModelLJ = this.LIZ.LJIIIIZZ().LIZJ().LJ();
                    if (iMomentCameraStageViewModelLJ != null && (momentPageStage = ((NowCameraStageViewModel) iMomentCameraStageViewModelLJ).d) != null && (momentPageStage == MomentPageStage.EDIT_TEXT_STICKER || momentPageStage == MomentPageStage.PUBLISH || momentPageStage == MomentPageStage.NOTES_PUBLISH)) {
                        return false;
                    }
                    this.LIZ.LJIIIIZZ().LIZJ().getClass();
                    return true;
                }

                @Override // X.InterfaceC1404340mXV
                public final boolean LIZ(C409920FvX c409920FvX) {
                    InterfaceC1403590mWI interfaceC1403590mWISL0 = this.LIZ.LJIILIIL().sL0();
                    if (interfaceC1403590mWISL0 != null) {
                        return interfaceC1403590mWISL0.r7(c409920FvX);
                    }
                    return false;
                }
            });
        }
        MomentFloorScrollViewV3 momentFloorScrollViewV32 = this.e;
        if (momentFloorScrollViewV32 != null) {
            momentFloorScrollViewV32.setOnPageChangeListener(new InterfaceC1404330mXU() { // from class: X.0mWL
                public Integer LIZ;
                public Integer LIZIZ;

                @Override // X.InterfaceC1404330mXU
                public final void LIZIZ(int i) {
                    MomentPageFloorViewModel momentPageFloorViewModel = this.LIZJ.f;
                    if (momentPageFloorViewModel != null) {
                        momentPageFloorViewModel.f.setValue(Integer.valueOf(i));
                    }
                }

                @Override // X.InterfaceC1404330mXU
                public final void onScrollStateChanged(int i) {
                    IMomentPageFloorViewModel.ScrollState state;
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                return;
                            } else {
                                state = IMomentPageFloorViewModel.ScrollState.SCROLL_STATE_SETTLING;
                            }
                        } else {
                            state = IMomentPageFloorViewModel.ScrollState.SCROLL_STATE_DRAGGING;
                        }
                    } else {
                        state = IMomentPageFloorViewModel.ScrollState.SCROLL_STATE_IDLE;
                    }
                    MomentPageFloorViewModel momentPageFloorViewModel = this.LIZJ.f;
                    if (momentPageFloorViewModel != null) {
                        Intrinsics.checkNotNullParameter(state, "state");
                        momentPageFloorViewModel.c.setValue(state);
                    }
                }

                @Override // X.InterfaceC1404330mXU
                public final void LIZ(int i) {
                    boolean z;
                    Integer num = this.LIZ;
                    if (num != null && num.intValue() == i) {
                        return;
                    }
                    this.LIZ = Integer.valueOf(i);
                    MomentPageFloorViewModel momentPageFloorViewModel = this.LIZJ.f;
                    if (momentPageFloorViewModel != null) {
                        momentPageFloorViewModel.b.setValue(Integer.valueOf(i));
                    }
                    MomentScrollContentComponent momentScrollContentComponent = this.LIZJ;
                    MomentFloorScrollViewV3 momentFloorScrollViewV33 = momentScrollContentComponent.e;
                    if (momentFloorScrollViewV33 != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(momentFloorScrollViewV33) < momentFloorScrollViewV33.i / 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean z2 = !z;
                    MomentPageFloorViewModel momentPageFloorViewModel2 = momentScrollContentComponent.f;
                    if (momentPageFloorViewModel2 != null && !Intrinsics.areEqual(momentPageFloorViewModel2.g.getValue(), Boolean.valueOf(z2))) {
                        momentPageFloorViewModel2.g.setValue(Boolean.valueOf(z2));
                    }
                }

                @Override // X.InterfaceC1404330mXU
                public final void onPageSelected(int i) {
                    boolean z = true;
                    if (i != -1) {
                        if (i != 0) {
                            return;
                        }
                        MomentPageFloorViewModel momentPageFloorViewModel = this.LIZJ.f;
                        if (momentPageFloorViewModel != null) {
                            IMomentPageFloorViewModel.FLOOR floor = IMomentPageFloorViewModel.FLOOR.PAGE_SEC_FLOOR;
                            Intrinsics.checkNotNullParameter(floor, "floor");
                            momentPageFloorViewModel.d.LIZ(floor);
                            if (!Intrinsics.areEqual((Object) momentPageFloorViewModel.g.getValue(), (Object) true)) {
                                momentPageFloorViewModel.g.setValue(true);
                            }
                        }
                    } else {
                        MomentPageFloorViewModel momentPageFloorViewModel2 = this.LIZJ.f;
                        if (momentPageFloorViewModel2 != null) {
                            IMomentPageFloorViewModel.FLOOR floor2 = IMomentPageFloorViewModel.FLOOR.PAGE_FIRST_FLOOR;
                            Intrinsics.checkNotNullParameter(floor2, "floor");
                            momentPageFloorViewModel2.d.LIZ(floor2);
                            if (floor2 != IMomentPageFloorViewModel.FLOOR.PAGE_SEC_FLOOR) {
                                z = false;
                            }
                            if (!Intrinsics.areEqual(momentPageFloorViewModel2.g.getValue(), Boolean.valueOf(z))) {
                                momentPageFloorViewModel2.g.setValue(Boolean.valueOf(z));
                            }
                        }
                    }
                    Integer num = this.LIZIZ;
                    if (num != null && num.intValue() == i) {
                        return;
                    }
                    this.LIZIZ = Integer.valueOf(i);
                    this.LIZJ.getClass();
                    MomentUtilsInnerKt.LJIILIIL();
                    IMProxy.get().getShareService().LJJLIIIJL();
                }
            });
        }
    }
}
