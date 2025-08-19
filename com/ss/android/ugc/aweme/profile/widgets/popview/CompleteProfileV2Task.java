package com.ss.android.ugc.aweme.profile.widgets.popview;

import X.AbstractC19824012aZ;
import X.C08RA;
import X.C10WB;
import X.C1115700f1x;
import X.C112J;
import X.C2215608fP;
import X.C2215708fQ;
import X.C549160LYx;
import X.InterfaceC1451305fQ;
import Y.ACListenerS18S0200000_4;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.jedi.ext.adapter.ExtensionsKt;
import com.bytedance.keva.Keva;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.ui.NoticeView;
import com.ss.android.ugc.aweme.profile.api.ProfileApi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileState;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class CompleteProfileV2Task extends AbstractC19824012aZ<View> {
    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(1700)) {
            return true;
        }
        return C10WB.LIZ();
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        ProfileViewModel profileViewModelLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(1700)) {
            C549160LYx.LIZ(this, true);
            return;
        }
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ != null && (profileViewModelLIZ = myProfileGuideWidgetLIZJ.LIZ()) != null) {
            profileViewModelLIZ.Yk1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.profile.widgets.popview.CompleteProfileV2Task.runAsyncTask.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ProfileState) obj).isPostGuideShow();
                }
            }, new ALambdaS922S0100000_38(this, 792));
        }
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(1700)) {
            return true;
        }
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ == null) {
            return false;
        }
        ProfileState profileState = myProfileGuideWidgetLIZJ.LJFF();
        Intrinsics.checkNotNullParameter(profileState, "profileState");
        if (Intrinsics.areEqual(profileState.getFrom(), "from_main") && Intrinsics.areEqual(profileState.isPostGuideShow(), Boolean.FALSE) && ProfileApi.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        int i;
        String strValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        final MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ != null) {
            final NoticeView noticeViewLIZIZ = myProfileGuideWidgetLIZJ.LIZIZ();
            if (noticeViewLIZIZ != null) {
                noticeViewLIZIZ.setIconImage(R.drawable.__res_0x7f085092);
                User curUser = AccountProxyService.userService().getCurUser();
                Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
                noticeViewLIZIZ.setIconImage(R.drawable.__res_0x7f085092);
                if (curUser.getProfilePv() > 0) {
                    FragmentActivity fragmentActivityActivityFinder = ExtensionsKt.activityFinder(myProfileGuideWidgetLIZJ);
                    Object[] objArr = new Object[1];
                    if (curUser.getProfilePv() > 99) {
                        strValueOf = "99+";
                    } else {
                        strValueOf = String.valueOf(curUser.getProfilePv());
                    }
                    objArr[0] = strValueOf;
                    String string = fragmentActivityActivityFinder.getString(R.string.__res_0x7f1166d4, objArr);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = ExtensionsKt.activityFinder(myProfileGuideWidgetLIZJ).getString(R.string.__res_0x7f111dd0);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, string2, 0, false, 6, (Object) null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                    spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.08fN
                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint ds) {
                            Intrinsics.checkNotNullParameter(ds, "ds");
                            MyProfileGuideWidget myProfileGuideWidget = myProfileGuideWidgetLIZJ;
                            myProfileGuideWidget.getClass();
                            ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(ExtensionsKt.activityFinder(myProfileGuideWidget).getResources(), R.color.__res_0x7f0601c3));
                            ds.setUnderlineText(false);
                        }

                        @Override // android.text.style.ClickableSpan
                        public final void onClick(View widget) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            noticeViewLIZIZ.setVisibility(8);
                            MyProfileGuideWidget myProfileGuideWidget = myProfileGuideWidgetLIZJ;
                            myProfileGuideWidget.getClass();
                            SmartRouter.buildRoute(ExtensionsKt.activityFinder(myProfileGuideWidget), "aweme://profile_edit").open();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_method", "info_bar");
                            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_profile", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget", "com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget$showCompleteProfileV2ShowPV$1", "onClick", "(Landroid/view/View;)V", "0");
                        }
                    }, iIndexOf$default, string2.length() + iIndexOf$default, 17);
                    noticeViewLIZIZ.setTitleText(spannableStringBuilder);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(noticeViewLIZIZ, R.id.tv_title);
                    if (textView != null) {
                        textView.setMovementMethod(LinkMovementMethod.getInstance());
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(noticeViewLIZIZ, R.id.vx1);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClickable(false);
                    }
                    noticeViewLIZIZ.setOnInternalClickListener(new InterfaceC1451305fQ() { // from class: X.08fR
                        @Override // X.InterfaceC1451305fQ
                        public final void onItemClick() {
                        }

                        @Override // X.InterfaceC1451305fQ
                        public final void onCloseClick() {
                            noticeViewLIZIZ.setVisibility(8);
                            Keva.getRepo("keva_repo_profile_component").storeBoolean(C08RA.LIZ("profile_page_complete_profile_guide_bar_has_click_close"), true);
                        }
                    });
                } else {
                    FragmentActivity fragmentActivityActivityFinder2 = ExtensionsKt.activityFinder(myProfileGuideWidgetLIZJ);
                    float profileCompletion = curUser.getProfileCompletion() * 100;
                    if (!curUser.avatarUpdateReminder()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    new C2215608fP(noticeViewLIZIZ, fragmentActivityActivityFinder2, new C2215708fQ(profileCompletion, i), new ACListenerS18S0200000_4(noticeViewLIZIZ, myProfileGuideWidgetLIZJ, 312));
                }
                noticeViewLIZIZ.setVisibility(0);
                Keva repo = Keva.getRepo("keva_repo_profile_component");
                repo.storeInt(C08RA.LIZ("profile_page_complete_profile_guide_bar_show_times"), repo.getInt(C08RA.LIZ("profile_page_complete_profile_guide_bar_show_times"), 0) + 1);
                repo.storeLong(C08RA.LIZ("profile_page_complete_profile_guide_bar_last_show_time"), System.currentTimeMillis());
            }
            return myProfileGuideWidgetLIZJ.LIZIZ();
        }
        return null;
    }
}
