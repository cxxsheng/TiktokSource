package com.ss.android.ugc.aweme.profile.widgets.popview;

import X.AbstractC19824012aZ;
import X.C05MP;
import X.C10WB;
import X.C1115700f1x;
import X.C112J;
import X.C1218250hhM;
import X.C1490390omI;
import X.C14HE;
import X.C19500711Ba;
import X.C19500911Bc;
import X.C19501111Be;
import X.C2386431INi;
import X.C549160LYx;
import X.C828910WWw;
import X.C920003bv;
import android.content.Context;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.api.ProfileTipActionType;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.ProfileBottomTipView;
import com.ss.android.ugc.aweme.profile.ui.ProfileTipManager;
import com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideState;
import com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideViewModel;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileState;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class ProfileTipTask extends AbstractC19824012aZ<View> {
    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ != null) {
            MyProfileGuideState myProfileGuideStateLJ = myProfileGuideWidgetLIZJ.LJ();
            if (myProfileGuideStateLJ != null) {
                if (myProfileGuideStateLJ.getHasProfileTip() != null) {
                    LJFF(myProfileGuideWidgetLIZJ.LJ());
                    return;
                } else if (myProfileGuideWidgetLIZJ == null) {
                    return;
                }
            }
            MyProfileGuideViewModel myProfileGuideViewModelLJI = myProfileGuideWidgetLIZJ.LJI();
            if (myProfileGuideViewModelLJI == null) {
                return;
            }
            myProfileGuideViewModelLJI.Yk1(new ALambdaS922S0100000_38(this, 796));
        }
    }

    public final void LJFF(MyProfileGuideState myProfileGuideState) {
        boolean z;
        List<C19500911Bc> profileTip = myProfileGuideState.getProfileTip();
        if ((profileTip instanceof Collection) && profileTip.isEmpty()) {
            z = false;
        } else {
            for (C19500911Bc c19500911Bc : profileTip) {
                if (c19500911Bc != null && c19500911Bc.LIZJ() == 100) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        Boolean hasProfileTip = myProfileGuideState.getHasProfileTip();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(hasProfileTip, bool) && z) {
            C549160LYx.LIZ(this, true);
        } else {
            if (!Intrinsics.areEqual(myProfileGuideState.getHasProfileTip(), Boolean.FALSE) && (!Intrinsics.areEqual(myProfileGuideState.getHasProfileTip(), bool) || z)) {
                return;
            }
            C549160LYx.LIZ(this, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = true;
        if (C1115700f1x.LIZ(1550)) {
            return true;
        }
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ == null) {
            return false;
        }
        ProfileTipManager profileTipManager = myProfileGuideWidgetLIZJ.e;
        ProfileState state = myProfileGuideWidgetLIZJ.LJFF();
        profileTipManager.getClass();
        Intrinsics.checkNotNullParameter(state, "state");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (!Intrinsics.areEqual(state.getFrom(), "from_main") || !Intrinsics.areEqual(state.isPostGuideShow(), Boolean.FALSE)) {
                z = false;
            }
            callResult.value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Object next;
        JSONObject jSONObject;
        Spanned spannedLIZ;
        Integer numValueOf;
        Integer numValueOf2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ != null) {
            final ProfileBottomTipView profileBottomTipViewLJIIJJI = myProfileGuideWidgetLIZJ.LJIIJJI();
            Iterator<T> it = myProfileGuideWidgetLIZJ.LJ().getProfileTip().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C19500911Bc c19500911Bc = (C19500911Bc) next;
                    if (c19500911Bc != null && c19500911Bc.LIZJ() == 100) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C19500911Bc c19500911Bc2 = (C19500911Bc) next;
            final ProfileTipManager profileTipManager = myProfileGuideWidgetLIZJ.e;
            myProfileGuideWidgetLIZJ.LJFF().getEnterFrom();
            profileTipManager.getClass();
            if (profileBottomTipViewLJIIJJI != null && c19500911Bc2 != null && c19500911Bc2.LIZIZ() != null) {
                final C19500711Ba c19500711BaLIZIZ = c19500911Bc2.LIZIZ();
                final boolean z = !TextUtils.isEmpty(c19500711BaLIZIZ.LJI());
                final String strLIZJ = c19500911Bc2.LIZIZ().LIZJ();
                try {
                    if (c19500911Bc2.LIZIZ().LIZLLL() == null) {
                        jSONObject = new JSONObject();
                    } else {
                        jSONObject = JsonUtilKt.toJsonObject(c19500911Bc2.LIZIZ().LIZLLL());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.pro220", "sprobottip1", "java/lang/Exception", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
                if (TiktokSkinHelper.isNightMode()) {
                    spannedLIZ = C1218250hhM.LIZ(c19500711BaLIZIZ.LIZ(), null);
                    profileBottomTipViewLJIIJJI.setIconImage(c19500711BaLIZIZ.LJ());
                } else {
                    spannedLIZ = C1218250hhM.LIZ(c19500711BaLIZIZ.LIZIZ(), null);
                    profileBottomTipViewLJIIJJI.setIconImage(c19500711BaLIZIZ.LJFF());
                }
                profileBottomTipViewLJIIJJI.setTipContent(spannedLIZ);
                Spanned spanned = spannedLIZ;
                final Spanned spanned2 = spannedLIZ;
                final JSONObject jSONObject2 = jSONObject;
                final int i = z ? 1 : 0;
                profileBottomTipViewLJIIJJI.setClickListener(new C05MP() { // from class: X.11BZ
                    @Override // X.C05MP
                    public final void onCloseClick() {
                        Integer numValueOf3;
                        C828910WWw.LIZIZ(profileBottomTipViewLJIIJJI);
                        ProfileTipManager profileTipManager2 = profileTipManager;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                        String uid = AccountProxyService.userService().getCurUser().getUid();
                        C19501111Be c19501111BeLJII = c19500711BaLIZIZ.LJII();
                        Integer numValueOf4 = null;
                        if (c19501111BeLJII != null) {
                            numValueOf3 = Integer.valueOf(c19501111BeLJII.LIZJ());
                        } else {
                            numValueOf3 = null;
                        }
                        String string = spanned2.toString();
                        int i2 = i;
                        profileTipManager2.getClass();
                        ProfileTipManager.LIZ(eventMapBuilderNewBuilder, uid, numValueOf3, string, i2);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_bottomtips_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileTipManager", "com.ss.android.ugc.aweme.profile.ui.ProfileTipManager$showProfileBottomTip$1$1", "onCloseClick", "()V", "0");
                        String str = strLIZJ;
                        ProfileTipManager profileTipManager3 = profileTipManager;
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage");
                        String uid2 = AccountProxyService.userService().getCurUser().getUid();
                        C19501111Be c19501111BeLJII2 = c19500711BaLIZIZ.LJII();
                        if (c19501111BeLJII2 != null) {
                            numValueOf4 = Integer.valueOf(c19501111BeLJII2.LIZJ());
                        }
                        String string2 = spanned2.toString();
                        int i3 = i;
                        profileTipManager3.getClass();
                        ProfileTipManager.LIZ(eventMapBuilderNewBuilder2, uid2, numValueOf4, string2, i3);
                        C1490390omI.LIZ(eventMapBuilderNewBuilder2, jSONObject2);
                        eventMapBuilderNewBuilder2.appendParam("event_type", 2);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileTipManager", "com.ss.android.ugc.aweme.profile.ui.ProfileTipManager$showProfileBottomTip$1$1", "onCloseClick", "()V", "0");
                    }

                    @Override // X.C05MP
                    public final void onItemClick() {
                        Integer numValueOf3;
                        if (z) {
                            SmartRouter.buildRoute(profileBottomTipViewLJIIJJI.getContext(), c19500711BaLIZIZ.LJI()).open();
                            C828910WWw.LIZIZ(profileBottomTipViewLJIIJJI);
                        }
                        ProfileTipManager profileTipManager2 = profileTipManager;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                        String uid = AccountProxyService.userService().getCurUser().getUid();
                        C19501111Be c19501111BeLJII = c19500711BaLIZIZ.LJII();
                        Integer numValueOf4 = null;
                        if (c19501111BeLJII != null) {
                            numValueOf3 = Integer.valueOf(c19501111BeLJII.LIZJ());
                        } else {
                            numValueOf3 = null;
                        }
                        String string = spanned2.toString();
                        int i2 = i;
                        profileTipManager2.getClass();
                        ProfileTipManager.LIZ(eventMapBuilderNewBuilder, uid, numValueOf3, string, i2);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_bottomtips_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileTipManager", "com.ss.android.ugc.aweme.profile.ui.ProfileTipManager$showProfileBottomTip$1$1", "onItemClick", "()V", "0");
                        String str = strLIZJ;
                        ProfileTipManager profileTipManager3 = profileTipManager;
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage");
                        String uid2 = AccountProxyService.userService().getCurUser().getUid();
                        C19501111Be c19501111BeLJII2 = c19500711BaLIZIZ.LJII();
                        if (c19501111BeLJII2 != null) {
                            numValueOf4 = Integer.valueOf(c19501111BeLJII2.LIZJ());
                        }
                        String string2 = spanned2.toString();
                        int i3 = i;
                        profileTipManager3.getClass();
                        ProfileTipManager.LIZ(eventMapBuilderNewBuilder2, uid2, numValueOf4, string2, i3);
                        C1490390omI.LIZ(eventMapBuilderNewBuilder2, jSONObject2);
                        eventMapBuilderNewBuilder2.appendParam("event_type", 3);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileTipManager", "com.ss.android.ugc.aweme.profile.ui.ProfileTipManager$showProfileBottomTip$1$1", "onItemClick", "()V", "0");
                    }
                });
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                eventMapBuilderNewBuilder.appendParam("enter_method", "bottomtips_click");
                String uid = AccountProxyService.userService().getCurUser().getUid();
                C19501111Be c19501111BeLJII = c19500711BaLIZIZ.LJII();
                if (c19501111BeLJII != null) {
                    numValueOf = Integer.valueOf(c19501111BeLJII.LIZJ());
                } else {
                    numValueOf = null;
                }
                ProfileTipManager.LIZ(eventMapBuilderNewBuilder, uid, numValueOf, spanned.toString(), z ? 1 : 0);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_bottomtips_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileTipManager", "com.ss.android.ugc.aweme.profile.ui.ProfileTipManager", "showProfileBottomTip", "(Lcom/ss/android/ugc/aweme/profile/ui/ProfileBottomTipView;Lcom/ss/android/ugc/aweme/profile/api/ProfileTip;Ljava/lang/String;)V", "0");
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage");
                eventMapBuilderNewBuilder2.appendParam("enter_method", "bottomtips_click");
                String uid2 = AccountProxyService.userService().getCurUser().getUid();
                C19501111Be c19501111BeLJII2 = c19500711BaLIZIZ.LJII();
                if (c19501111BeLJII2 != null) {
                    numValueOf2 = Integer.valueOf(c19501111BeLJII2.LIZJ());
                } else {
                    numValueOf2 = null;
                }
                ProfileTipManager.LIZ(eventMapBuilderNewBuilder2, uid2, numValueOf2, spanned.toString(), z ? 1 : 0);
                C1490390omI.LIZ(eventMapBuilderNewBuilder2, jSONObject);
                eventMapBuilderNewBuilder2.appendParam("event_type", 1);
                TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZJ, eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileTipManager", "com.ss.android.ugc.aweme.profile.ui.ProfileTipManager", "showProfileBottomTip", "(Lcom/ss/android/ugc/aweme/profile/ui/ProfileBottomTipView;Lcom/ss/android/ugc/aweme/profile/api/ProfileTip;Ljava/lang/String;)V", "0");
                ViewGroup.LayoutParams layoutParams = profileBottomTipViewLJIIJJI.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    int i2 = C14HE.LJIIL;
                    C14HE c14he = C920003bv.LIZ;
                    Context context2 = profileBottomTipViewLJIIJJI.getContext();
                    c14he.getClass();
                    marginLayoutParams.bottomMargin = C14HE.LJFF(context2) + PandaViewUtils.LJIIL(4.0f);
                }
                C2386431INi.LIZ(profileBottomTipViewLJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(profileBottomTipViewLJIIJJI.getContext(), R.color.__res_0x7f06012a), PandaViewUtils.LJIIL(12.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(profileBottomTipViewLJIIJJI.getContext(), R.color.__res_0x7f06000c), PandaViewUtils.LJIIL(8.0f), PandaViewUtils.LJIIL(0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(profileBottomTipViewLJIIJJI.getContext(), R.color.LineReverse2));
                profileTipManager.LIZIZ(c19500911Bc2.LIZJ(), c19500711BaLIZIZ.LJII(), ProfileTipActionType.ACTION_SHOW, 0L);
                C828910WWw.LIZ(profileBottomTipViewLJIIJJI);
            }
            return myProfileGuideWidgetLIZJ.LJIIJJI();
        }
        return null;
    }
}
