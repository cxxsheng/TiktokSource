package com.ss.android.ugc.aweme.commercialize.profile.impl;

import X.C19354010gx;
import X.C19354110gy;
import X.InterfaceC19407610pb;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.IAdProfileService;
import com.ss.android.ugc.aweme.commercialize.profile.impl.experiment.ProfileAdBottomStyleAB;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AdProfileServiceImpl implements IAdProfileService {
    public static volatile AdProfileServiceImpl LIZ;

    public static AdProfileServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (AdProfileServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdProfileServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.10gy] */
    @Override // com.ss.android.ugc.aweme.commercialize.IAdProfileService
    public final C19354110gy LIZIZ() {
        return new InterfaceC19407610pb() { // from class: X.10gy
            @Override // X.InterfaceC19407610pb
            public final /* synthetic */ boolean LJIIIIZZ() {
                return false;
            }

            @Override // X.InterfaceC19407610pb
            public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
                if (iProfileCardEntryView != null) {
                    iProfileCardEntryView.LIZJ(c19408410pj);
                }
                return new InterfaceC19408910po() { // from class: X.10rL
                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                        return null;
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                        iProfileCardEntryView2.LIZJ(c19408410pj2);
                    }

                    @Override // X.InterfaceC19408910po
                    public final boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                        Object obj;
                        Map<String, Object> map;
                        Object obj2 = null;
                        if (c19408410pj2 != null && (map = c19408410pj2.LJ) != null) {
                            obj = map.get("PARAM_IS_MY_PROFILE");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof Boolean) {
                            obj2 = obj;
                        }
                        if (Intrinsics.areEqual(obj2, Boolean.TRUE)) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("target_step", 0);
                            eventMapBuilderNewBuilder.appendParam("dou_plus_medium", "comm_func");
                            eventMapBuilderNewBuilder.appendParam("dou_plus_entrance_type", 1);
                            eventMapBuilderNewBuilder.appendParam("dou_plus_entrance_level", 1);
                            eventMapBuilderNewBuilder.appendParam("dou_plus_referer", "personal_homepage");
                            eventMapBuilderNewBuilder.appendParam("dou_plus_serving_type", "my_group");
                            eventMapBuilderNewBuilder.appendParam("dou_plus_order_type", "undefine");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_dou_plus", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.profile.impl.DouPlusCardEntryService", "com.ss.android.ugc.aweme.commercialize.profile.impl.DouPlusCardEntryService$initCardEntry$1", "onCardClick", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Lcom/ss/android/ugc/aweme/profile/cardentry/IProfileCardEntryView;Landroidx/fragment/app/FragmentActivity;)Z", "0");
                        }
                        return false;
                    }

                    @Override // X.InterfaceC19408910po
                    public final void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                        Object obj;
                        Map<String, Object> map;
                        if (z) {
                            Object obj2 = null;
                            if (c19408410pj2 != null && (map = c19408410pj2.LJ) != null) {
                                obj = map.get("PARAM_IS_MY_PROFILE");
                            } else {
                                obj = null;
                            }
                            if (obj instanceof Boolean) {
                                obj2 = obj;
                            }
                            if (Intrinsics.areEqual(obj2, Boolean.TRUE)) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("target_step", 0);
                                eventMapBuilderNewBuilder.appendParam("dou_plus_medium", "comm_func");
                                eventMapBuilderNewBuilder.appendParam("dou_plus_entrance_type", 1);
                                eventMapBuilderNewBuilder.appendParam("dou_plus_entrance_level", 1);
                                eventMapBuilderNewBuilder.appendParam("dou_plus_referer", "personal_homepage");
                                eventMapBuilderNewBuilder.appendParam("dou_plus_serving_type", "my_group");
                                eventMapBuilderNewBuilder.appendParam("dou_plus_order_type", "undefine");
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_dou_plus", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.profile.impl.DouPlusCardEntryService", "com.ss.android.ugc.aweme.commercialize.profile.impl.DouPlusCardEntryService$initCardEntry$1", "visibleChangeOnScroll", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Lcom/ss/android/ugc/aweme/profile/cardentry/IProfileCardEntryView;Z)V", "0");
                            }
                        }
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdProfileService
    public final ProfileAdBottomLayout LIZ(C19354010gx params) {
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        ViewStub viewStub = params.LJ;
        if (viewStub != null) {
            if (!params.LJFF && !((Boolean) ProfileAdBottomStyleAB.LIZ.getValue()).booleanValue()) {
                i = R.layout.__res_0x7f0d2a1d;
            } else {
                i = R.layout.__res_0x7f0d2a1e;
            }
            viewStub.setLayoutResource(i);
            View viewInflate = viewStub.inflate();
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
            return new ProfileAdBottomLayout((LinearLayout) viewInflate);
        }
        return null;
    }
}
