package com.ss.android.ugc.aweme.profile.widgets;

import X.C11F0;
import X.C11F4;
import X.C11F5;
import X.C14HE;
import X.C19400110oO;
import X.C19403110os;
import X.C19511011Ez;
import X.C414900G8n;
import X.C856600XcF;
import X.C920003bv;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.ext.adapter.ExtensionsKt;
import com.bytedance.jedi.ext.widget.WidgetLifecycleAwareLazy;
import com.bytedance.lighten.core.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.ui.NoticeView;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.ui.widget.NoticeButtonView;
import com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideState;
import com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideViewModel;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileState;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.ALambdaS975S0100000_38;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public class BaseMyProfileGuideWidget extends ProfileWidget {
    public C19511011Ez c;
    public final WidgetLifecycleAwareLazy d;

    @Override // com.ss.android.ugc.aweme.profile.widgets.ProfileWidget, com.bytedance.widget.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.widget.Widget
    public final void onPause() {
        super.onPause();
    }

    @Override // com.bytedance.widget.Widget
    public final void onResume() {
        super.onResume();
        LJIIIZ();
    }

    public final MyProfileGuideState LJ() {
        return (MyProfileGuideState) JediView.DefaultImpls.withState(this, LJI(), BaseMyProfileGuideWidget$getProfileGuideState$1.INSTANCE);
    }

    public final ProfileState LJFF() {
        return (ProfileState) JediView.DefaultImpls.withState(this, LIZ(), BaseMyProfileGuideWidget$getProfileState$1.INSTANCE);
    }

    public final MyProfileGuideViewModel LJI() {
        return (MyProfileGuideViewModel) this.d.getValue();
    }

    public final NoticeView LIZIZ() {
        View contentView = getContentView();
        Intrinsics.checkNotNull(contentView);
        return (NoticeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._4on_res_0x7f0ac6f6);
    }

    public final NoticeButtonView LIZLLL() {
        View contentView = getContentView();
        Intrinsics.checkNotNull(contentView);
        return (NoticeButtonView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._4qe_res_0x7f0ac73e);
    }

    @Override // com.bytedance.widget.Widget
    public void onDestroy() {
        Activity currentActivity;
        super.onDestroy();
        C19511011Ez c19511011Ez = this.c;
        if (c19511011Ez != null) {
            if (c19511011Ez.LIZIZ && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null && (currentActivity instanceof AbsBulletContainerActivity) && !currentActivity.isFinishing()) {
                c19511011Ez.LIZIZ = false;
                currentActivity.finish();
            }
            Disposable disposable = c19511011Ez.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            c19511011Ez.LIZJ = null;
        }
        this.c = null;
        C414900G8n.LIZ().LIZ = null;
        EventBusWrapper.unregister(this);
    }

    public final void LJIIIZ() {
        boolean z;
        NoticeButtonView noticeButtonViewLIZLLL;
        NoticeButtonView noticeButtonViewLIZLLL2;
        NoticeButtonView noticeButtonViewLIZLLL3 = LIZLLL();
        if (noticeButtonViewLIZLLL3 != null && noticeButtonViewLIZLLL3.getVisibility() == 0) {
            C11F0 c11f0LIZ = C11F0.LIZ();
            if (c11f0LIZ.LIZJ.getInt("show_bar_time", 0) >= c11f0LIZ.LIZIZ) {
                z = true;
            } else {
                z = false;
            }
            if (z && (noticeButtonViewLIZLLL2 = LIZLLL()) != null) {
                noticeButtonViewLIZLLL2.setVisibility(8);
            }
            C11F0 c11f0LIZ2 = C11F0.LIZ();
            c11f0LIZ2.LIZJ.storeInt("show_bar_time", c11f0LIZ2.LIZJ.getInt("show_bar_time", 0) + 1);
            C11F0 c11f0LIZ3 = C11F0.LIZ();
            if (c11f0LIZ3.LIZJ.getInt("show_bar_time", 0) >= c11f0LIZ3.LIZIZ && (noticeButtonViewLIZLLL = LIZLLL()) != null) {
                noticeButtonViewLIZLLL.setVisibility(8);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.widgets.ProfileWidget, com.bytedance.widget.Widget
    public void onCreate() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        super.onCreate();
        EventBusWrapper.register(this);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LIZ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.profile.widgets.BaseMyProfileGuideWidget.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileState) obj).isPostAwemeEmpty();
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.profile.widgets.BaseMyProfileGuideWidget.onCreate.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileState) obj).getLoadAvatar();
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.profile.widgets.BaseMyProfileGuideWidget.onCreate.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileState) obj).getFrom();
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.profile.widgets.BaseMyProfileGuideWidget.onCreate.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileState) obj).getCurrentDownloadSetting();
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.profile.widgets.BaseMyProfileGuideWidget.onCreate.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileState) obj).getHasEntered();
            }
        }, null, new Function6<IdentitySubscriber, Boolean, Async<? extends Pair<? extends UrlModel, ? extends ImageInfo>>, String, Integer, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.profile.widgets.BaseMyProfileGuideWidget.onCreate.6
            {
                super(6);
            }

            /* renamed from: com.ss.android.ugc.aweme.profile.widgets.BaseMyProfileGuideWidget$onCreate$6$1, reason: invalid class name */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<MyProfileGuideState, MyProfileGuideState> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1, FunctoolsKt.class, "identity", "identity(Ljava/lang/Object;)Ljava/lang/Object;", 1);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final MyProfileGuideState invoke2(MyProfileGuideState p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    return p0;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ MyProfileGuideState invoke(MyProfileGuideState myProfileGuideState) {
                    MyProfileGuideState myProfileGuideState2 = myProfileGuideState;
                    invoke2(myProfileGuideState2);
                    return myProfileGuideState2;
                }
            }

            @Override // kotlin.jvm.functions.Function6
            public /* bridge */ /* synthetic */ Unit invoke(IdentitySubscriber identitySubscriber, Boolean bool, Async<? extends Pair<? extends UrlModel, ? extends ImageInfo>> async, String str, Integer num, Boolean bool2) {
                IdentitySubscriber selectSubscribe = identitySubscriber;
                Boolean bool3 = bool;
                Async<? extends Pair<? extends UrlModel, ? extends ImageInfo>> loadAvatar = async;
                String str2 = str;
                Integer num2 = num;
                Boolean bool4 = bool2;
                Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
                Intrinsics.checkNotNullParameter(loadAvatar, "loadAvatar");
                if (!((MyProfileGuideState) selectSubscribe.withState(BaseMyProfileGuideWidget.this.LJI(), AnonymousClass1.INSTANCE)).getHasGuideShowed() && Intrinsics.areEqual(str2, "from_main")) {
                    MyProfileGuideViewModel myProfileGuideViewModelLJI = BaseMyProfileGuideWidget.this.LJI();
                    ALambdaS937S0100000_53 aLambdaS937S0100000_53 = new ALambdaS937S0100000_53(bool3, 88);
                    myProfileGuideViewModelLJI.getClass();
                    myProfileGuideViewModelLJI.setState(aLambdaS937S0100000_53);
                    MyProfileGuideViewModel myProfileGuideViewModelLJI2 = BaseMyProfileGuideWidget.this.LJI();
                    ALambdaS937S0100000_53 aLambdaS937S0100000_532 = new ALambdaS937S0100000_53(loadAvatar, (Async<? extends Pair<? extends UrlModel, ? extends ImageInfo>>) 89);
                    myProfileGuideViewModelLJI2.getClass();
                    myProfileGuideViewModelLJI2.setState(aLambdaS937S0100000_532);
                    MyProfileGuideViewModel myProfileGuideViewModelLJI3 = BaseMyProfileGuideWidget.this.LJI();
                    ALambdaS937S0100000_53 aLambdaS937S0100000_533 = new ALambdaS937S0100000_53(num2, 90);
                    myProfileGuideViewModelLJI3.getClass();
                    myProfileGuideViewModelLJI3.setState(aLambdaS937S0100000_533);
                    MyProfileGuideViewModel myProfileGuideViewModelLJI4 = BaseMyProfileGuideWidget.this.LJI();
                    ALambdaS937S0100000_53 aLambdaS937S0100000_534 = new ALambdaS937S0100000_53(bool4, 91);
                    myProfileGuideViewModelLJI4.getClass();
                    myProfileGuideViewModelLJI4.setState(aLambdaS937S0100000_534);
                }
                return Unit.INSTANCE;
            }
        }, 32, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LIZ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.profile.widgets.BaseMyProfileGuideWidget.onCreate.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileState) obj).getSwitchToFavoriteTab();
            }
        }, null, new ALambdaS975S0100000_38(this, 26), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LIZ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.profile.widgets.BaseMyProfileGuideWidget.onCreate.9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileState) obj).getOnHiddenChanged());
            }
        }, null, new ALambdaS975S0100000_38(this, 25), 2, null);
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        FragmentActivity fragmentActivityActivityFinder = ExtensionsKt.activityFinder(this);
        c14he.getClass();
        int iLJ = C14HE.LJ(fragmentActivityActivityFinder);
        NoticeView noticeViewLIZIZ = LIZIZ();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (noticeViewLIZIZ != null) {
            layoutParams = noticeViewLIZIZ.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams2.bottomMargin = iLJ;
        }
        NoticeButtonView noticeButtonViewLIZLLL = LIZLLL();
        if (noticeButtonViewLIZLLL != null) {
            layoutParams2 = noticeButtonViewLIZLLL.getLayoutParams();
        }
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.bottomMargin = iLJ;
        }
    }

    @Subscribe
    public final void onDialogDismiss(C19403110os onDialogDismissEvent) {
        Intrinsics.checkNotNullParameter(onDialogDismissEvent, "onDialogDismissEvent");
        LJI().Zk1(AFLambdaS413S0000000_53.get$arr$(316));
    }

    @Subscribe
    public final void onI18nRecommendUserDialogDissmissEvent(C11F4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJI().Zk1(AFLambdaS413S0000000_53.get$arr$(317));
    }

    public BaseMyProfileGuideWidget(ViewGroup contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        setContentView(contentView);
        this.c = new C19511011Ez();
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MyProfileGuideViewModel.class);
        ALambdaS532S0200000_7 aLambdaS532S0200000_7 = new ALambdaS532S0200000_7(this, orCreateKotlinClass, 210);
        this.d = new WidgetLifecycleAwareLazy(this, aLambdaS532S0200000_7, new ALambdaS128S0400000_7(this, aLambdaS532S0200000_7, orCreateKotlinClass, AFLambdaS396S0000000_38.get$arr$(431), 39));
    }

    public final void LJIIIIZZ(C856600XcF c856600XcF) {
        C11F5 surveyData = ((MyProfileGuideState) JediView.DefaultImpls.withState(this, LJI(), BaseMyProfileGuideWidget$showSurveyData$data$1.INSTANCE)).getSurveyData();
        C19511011Ez c19511011Ez = this.c;
        Intrinsics.checkNotNull(c19511011Ez);
        c19511011Ez.LIZ = surveyData;
        if (c856600XcF == null) {
            C19511011Ez c19511011Ez2 = this.c;
            Intrinsics.checkNotNull(c19511011Ez2);
            c19511011Ez2.LIZ();
        } else {
            C19511011Ez c19511011Ez3 = this.c;
            Intrinsics.checkNotNull(c19511011Ez3);
            c19511011Ez3.getClass();
            c19511011Ez3.LJ = c856600XcF;
            c19511011Ez3.LIZ();
        }
    }

    public final void LJII(boolean z) {
        if (z) {
            LJI().Zk1(AFLambdaS413S0000000_53.get$arr$(320));
            return;
        }
        if (HomepageCommonService.LJII().LJIJJLI()) {
            return;
        }
        if (!((MyProfileGuideState) JediView.DefaultImpls.withState(this, LJI(), BaseMyProfileGuideWidget$showFavoritePrivacyDialogWithConflictCheck$shouldShow$1.INSTANCE)).getHasGuideShowed() && ((MyProfileGuideState) JediView.DefaultImpls.withState(this, LJI(), BaseMyProfileGuideWidget$showFavoritePrivacyDialogWithConflictCheck$shouldShow$2.INSTANCE)).getHasGuideShowed()) {
            return;
        }
        FragmentActivity fragmentActivityActivityFinder = ExtensionsKt.activityFinder(this);
        FragmentManager supportFragmentManager = null;
        if ((fragmentActivityActivityFinder instanceof FragmentActivity) && fragmentActivityActivityFinder != null) {
            supportFragmentManager = fragmentActivityActivityFinder.getSupportFragmentManager();
        }
        Bundle bundle = new Bundle();
        bundle.putString("show_type", "show_type_like_privacy_information");
        bundle.putString("enter_from", "personal_homepage");
        bundle.putString("enter_method", "enter_homepage_guide");
        C19400110oO.LIZLLL(supportFragmentManager, bundle);
    }
}
