package com.ss.android.ugc.aweme.feed.recommend.list.view;

import X.AnonymousClass0110;
import X.AnonymousClass1164;
import X.C03XQ;
import X.C06S9;
import X.C08CP;
import X.C0UY4;
import X.C1050920dLT;
import X.C1077650e2a;
import X.C10W7;
import X.C1351460lAD;
import X.C1677660teL;
import X.C19447010vx;
import X.C19447210vz;
import X.C19447510w2;
import X.C19447710w4;
import X.C19450610wX;
import X.C1D0T;
import X.C1D1Y;
import X.C1D2C;
import X.C1D35;
import X.C1D36;
import X.C1D3A;
import X.C20276514Fk;
import X.C21629419e5;
import X.C2253261D1d;
import X.C2253531D2e;
import X.C2253591D2k;
import X.C2253611D2m;
import X.C2253621D2n;
import X.C2253641D2p;
import X.C2253691D2u;
import X.C2397761Imx;
import X.C3181015c;
import X.C547230LRm;
import X.C556160Lkp;
import X.C964150b5W;
import Y.ACListenerS41S0100000_3;
import Y.AObjectS183S0100000_48;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bytekn.foundation.concurrent.lock.AtomicBoolean;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.experiment.DailyWeeklyAndRecommendGuideTagShowConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelExtra;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.recommend.event.UpdateSource;
import com.ss.android.ugc.aweme.feed.recommend.list.model.FamiliarRecommendUserListResponse;
import com.ss.android.ugc.aweme.feed.recommend.list.view.FamiliarRecommendUsersDialog;
import com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptUtils;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendLabelInfoUtils;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.FriendRecommendInfoStruct;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import com.ss.ugc.aweme.LabelCandidate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS263S0300000_40;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class FamiliarRecommendUsersDialog extends BottomSheetDialogFragment implements C1D35 {
    public static final C2253611D2m Companion = new C2253611D2m();
    public Aweme awemeInner;
    public boolean callCancel;
    public Fragment gridStyleFragment;
    public boolean hasSetPeekHeight;
    public boolean isInitiated;
    public C19447210vz jxBrandExposeHelper;
    public int lastCount;
    public DmtStatusView.Builder statusViewBuilder;
    public IUserActiveViewModel userActiveStatusViewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy titleView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 138));
    public final Lazy statusView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 136));
    public final Lazy recyclerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 135));
    public final Lazy recommendBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 132));
    public final Lazy recommendBtnContent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 133));
    public final Lazy recommendBtnIcon$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 134));
    public final Lazy dialogAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 251));
    public final C2253621D2n usersPresenter = new C2253621D2n();
    public String awemeAid = "";
    public String previousPage = "";
    public String enterFrom = "friends_like_list";
    public String enterMethod = "";
    public String tabName = "";
    public final double peekHeight = ScreenUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext()) * 0.73d;
    public final Lazy subTitleView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 137));
    public final Lazy privacySetting$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 131));
    public final C03XQ listener = new C03XQ("FriendLikeUsersDialog", new ALambdaS932S0100000_48(this, 118));
    public final AtomicBoolean hasBtnMobbed = new AtomicBoolean(false);

    @JvmStatic
    public static final boolean isShowing(Context context) {
        Companion.getClass();
        return C2253611D2m.LIZ(context);
    }

    @JvmStatic
    public static final void show(Context context, Aweme aweme, String str, String str2, String str3, String str4) {
        Companion.getClass();
        C2253611D2m.LIZIZ(context, aweme, str, str2, str3, str4);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // X.C1D35
    public void onLoadLikeUserLoading() {
        getStatusView().showLoading();
    }

    private final C19447510w2 getDialogAdapter() {
        return (C19447510w2) this.dialogAdapter$delegate.getValue();
    }

    private final View getEmptyView() {
        DmtTextView statusTextView = getStatusTextView();
        statusTextView.setMovementMethod(LinkMovementMethod.getInstance());
        return statusTextView;
    }

    private final DmtTextView getPrivacySetting() {
        return (DmtTextView) this.privacySetting$delegate.getValue();
    }

    private final LinearLayout getRecommendBtn() {
        return (LinearLayout) this.recommendBtn$delegate.getValue();
    }

    private final DmtTextView getRecommendBtnContent() {
        return (DmtTextView) this.recommendBtnContent$delegate.getValue();
    }

    private final AppCompatImageView getRecommendBtnIcon() {
        return (AppCompatImageView) this.recommendBtnIcon$delegate.getValue();
    }

    private final CharSequence getRecommendCountText() {
        if (isUseJxRecommendText()) {
            return getJxRecommendText();
        }
        return getRecommendText();
    }

    private final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView$delegate.getValue();
    }

    private final int getSelfRecommendInt() {
        return C2253641D2p.LIZIZ.LJJIJL(this.awemeInner) ? 1 : 0;
    }

    private final DmtStatusView getStatusView() {
        return (DmtStatusView) this.statusView$delegate.getValue();
    }

    private final DmtTextView getSubTitleView() {
        return (DmtTextView) this.subTitleView$delegate.getValue();
    }

    private final DmtTextView getTitleView() {
        return (DmtTextView) this.titleView$delegate.getValue();
    }

    private final void unbindPresenter() {
        C2253621D2n c2253621D2n = this.usersPresenter;
        if (c2253621D2n.LIZ != null) {
            c2253621D2n.LIZ = null;
        }
        if (c2253621D2n.LIZIZ != null) {
            c2253621D2n.LIZIZ = null;
        }
    }

    private final void updateDialogTitle() {
        getTitleView().setText(getTitleString());
    }

    private final void bindPresenter() {
        C2253621D2n c2253621D2n = this.usersPresenter;
        C1D36 c1d36 = new C1D36(c2253621D2n);
        c2253621D2n.getClass();
        c2253621D2n.LIZ = c1d36;
        C2253621D2n c2253621D2n2 = this.usersPresenter;
        c2253621D2n2.getClass();
        c2253621D2n2.LIZIZ = this;
        doRefresh(UpdateSource.BIND_PRESENTER);
    }

    private final View getErrorView() {
        DmtTextView statusTextView = getStatusTextView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(statusTextView, new ACListenerS41S0100000_3(this, 327));
        statusTextView.setText(R.string.load_status_click_retry);
        return statusTextView;
    }

    private final void initUserActiveViewModel() {
        IUserActiveViewModel iUserActiveViewModelLIZJ;
        IImUserActiveService userActiveStatusService;
        if (this.userActiveStatusViewModel == null) {
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
                iUserActiveViewModelLIZJ = userActiveStatusService.LIZJ(getActivity(), UserActiveFetchScene.SHARE_PULL);
            } else {
                iUserActiveViewModelLIZJ = null;
            }
            this.userActiveStatusViewModel = iUserActiveViewModelLIZJ;
        }
    }

    private final void resetStatus() {
        DmtStatusView.Builder builder = this.statusViewBuilder;
        if (builder != null) {
            DmtStatusView.Builder builder2 = null;
            builder.setEmptyView(getEmptyView());
            DmtStatusView statusView = getStatusView();
            DmtStatusView.Builder builder3 = this.statusViewBuilder;
            if (builder3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusViewBuilder");
            } else {
                builder2 = builder3;
            }
            statusView.setBuilder(builder2);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.hasSetPeekHeight = false;
        triggerCleanMode(false);
        unbindPresenter();
        unRegisterWatcher();
        EventBusWrapper.unregister(this);
        _$_clearFindViewByIdCache();
        AccountProxyService.userService().removeUserChangeListener(this.listener);
    }

    private final DmtTextView getStatusTextView() {
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3);
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
        dmtTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        return dmtTextView;
    }

    private final boolean isUseJxRecommendText() {
        LabelCandidate feedLabelCandidate;
        RelationDynamicLabel relationLabel;
        List<RelationLabelUser> userList;
        if (!((C0UY4) DailyWeeklyAndRecommendGuideTagShowConfig.LIZIZ.getValue()).LIZ()) {
            return false;
        }
        Aweme aweme = this.awemeInner;
        if (aweme != null) {
            feedLabelCandidate = aweme.getFeedLabelCandidate();
        } else {
            feedLabelCandidate = null;
        }
        if (!C20276514Fk.LIZIZ(feedLabelCandidate) || FamiliarRecommendLabelInfoUtils.LJI(this.awemeInner, false)) {
            return false;
        }
        Aweme aweme2 = this.awemeInner;
        if (aweme2 != null && (relationLabel = aweme2.getRelationLabel()) != null && (userList = relationLabel.getUserList()) != null && userList.size() > 1) {
            return false;
        }
        return true;
    }

    private final void unRegisterWatcher() {
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LIZIZ(new AObjectS183S0100000_48(this, 28));
        iUserService.LJI(new AObjectS183S0100000_48(this, 29));
        iUserService.LJIILLIIL(new AObjectS183S0100000_48(this, 30));
        iUserService.LJIILJJIL(new AObjectS183S0100000_48(this, 31));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        int i;
        View view;
        super.onStart();
        if (!PadCustomViewServiceImpl.LIZIZ().LJI() && (view = getView()) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0jut
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Window window;
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        window.setWindowAnimations(R.style.bottom_dialog_anim);
                    }
                }
            }, 50L);
        }
        if (!this.hasSetPeekHeight) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                i = arguments.getInt("usersCount");
            } else {
                i = 0;
            }
            setPeekHeight(i);
            this.hasSetPeekHeight = true;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        if (!this.callCancel) {
            try {
                Dialog dialog = getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.lis.v.FamiliarRecommendUsersDialog", "osto", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        super.onStop();
    }

    private final String getRecommendText() {
        Long lValueOf;
        AwemeStatistics statistics;
        Aweme aweme = this.awemeInner;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            lValueOf = Long.valueOf(statistics.recommendCount);
        } else {
            lValueOf = null;
        }
        long jLongValue = 0;
        if (lValueOf != null && lValueOf.longValue() == 0) {
            lValueOf = Long.valueOf(getExpectCount());
        }
        C1077650e2a c1077650e2a = C1077650e2a.LIZ;
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        }
        String strLIZIZ = C1077650e2a.LIZIZ(c1077650e2a, jLongValue, "0", true, false, false, 24);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("共 ");
        sb.append(strLIZIZ);
        sb.append(" 人推荐");
        return StringBuilderCache.release(sb);
    }

    private final void initParams() {
        String string;
        int i;
        String string2;
        String string3;
        String string4;
        String string5;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("awemeAid")) == null) {
            string = "";
        }
        this.awemeAid = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i = arguments2.getInt("usersCount");
        } else {
            i = 0;
        }
        this.lastCount = i;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string2 = arguments3.getString("enterFrom")) == null) {
            string2 = this.enterFrom;
        }
        this.enterFrom = string2;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string3 = arguments4.getString("enterMethod")) == null) {
            string3 = this.enterMethod;
        }
        this.enterMethod = string3;
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (string4 = arguments5.getString("previousPage")) == null) {
            string4 = this.previousPage;
        }
        this.previousPage = string4;
        Bundle arguments6 = getArguments();
        if (arguments6 != null && (string5 = arguments6.getString("tabName")) != null) {
            str = string5;
        }
        this.tabName = str;
    }

    private final void registerWatcher() {
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(C08CP.LIZ(new ALambdaS924S0100000_40(this, 111)), new AObjectS183S0100000_48(this, 24));
        iUserService.LJIJI(C08CP.LIZ(new ALambdaS924S0100000_40(this, 112)), new AObjectS183S0100000_48(this, 25));
        iUserService.LJFF(C08CP.LIZ(new ALambdaS924S0100000_40(this, 113)), new AObjectS183S0100000_48(this, 26));
        iUserService.LJJIIJ(C08CP.LIZ(new ALambdaS924S0100000_40(this, 114)), new AObjectS183S0100000_48(this, 27));
    }

    private final void tryToAdaptDarkMode() {
        if (!C3181015c.LIZ()) {
            return;
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._01h_res_0x7f0aafcd);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setBackgroundResource(R.drawable.__res_0x7f081d19);
        }
        DmtTextView titleView = getTitleView();
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        titleView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        DmtTextView subTitleView = getSubTitleView();
        Context context2 = getContext();
        if (context2 == null) {
            context2 = AppContextManager.INSTANCE.getApplicationContext();
        }
        subTitleView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060198));
        DmtTextView privacySetting = getPrivacySetting();
        if (privacySetting != null) {
            Context context3 = getContext();
            if (context3 == null) {
                context3 = AppContextManager.INSTANCE.getApplicationContext();
            }
            privacySetting.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.__res_0x7f060198));
        }
    }

    public final void onShow() {
        Dialog dialog;
        View viewFindViewById;
        if (AnonymousClass0110.LIZ() && (dialog = getDialog()) != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            Context context = getContext();
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060121));
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            gradientDrawable.setCornerRadii(new float[]{fRoundToInt, fRoundToInt, fRoundToInt, fRoundToInt, 0.0f, 0.0f, 0.0f, 0.0f});
            viewFindViewById.setBackground(gradientDrawable);
        }
    }

    public final void updateRecommendBtnStatus() {
        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
        boolean zLJJLIIIJ = c2253641D2p.LJJLIIIJ(this.awemeInner, this.enterFrom);
        C2253531D2e c2253531D2e = new C2253531D2e();
        c2253531D2e.LIZ = this.awemeInner;
        c2253531D2e.LIZIZ = this.previousPage;
        c2253531D2e.LIZJ = "show";
        c2253531D2e.LIZLLL = "friends_like_list";
        c2253531D2e.LJ = zLJJLIIIJ ? 1 : 0;
        c2253531D2e.LJFF = this.tabName;
        Aweme aweme = this.awemeInner;
        if (!FamiliarRecommendLabelInfoUtils.LJII(aweme) && !FamiliarRecommendLabelInfoUtils.LJIIIIZZ(aweme)) {
            if (!this.hasBtnMobbed.getValue()) {
                c2253641D2p.LJIIJ(c2253531D2e);
                this.hasBtnMobbed.setValue(true);
            }
            changeBtnStatus(false);
            return;
        }
        if (!this.hasBtnMobbed.getValue()) {
            c2253641D2p.LJJIJIIJIL(c2253531D2e);
            this.hasBtnMobbed.setValue(true);
        }
        changeBtnStatus(true);
    }

    private final int getExpectCount() {
        RelationDynamicLabel relationLabel;
        List<RelationLabelUser> userList;
        FriendRecommendInfoStruct friendRecommendInfoStruct;
        List<FriendRecommendLabelUserStruct> list;
        boolean zLJJIL = C2253641D2p.LIZIZ.LJJIL(this.awemeInner);
        Set<String> set = FRPostscriptUtils.LIZ;
        int size = 0;
        if (FRPostscriptUtils.LJI(this.awemeInner)) {
            Aweme aweme = this.awemeInner;
            if (aweme != null && (friendRecommendInfoStruct = aweme.friendRecommendInfo) != null && (list = friendRecommendInfoStruct.labelUserList) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    ConcurrentHashMap<String, FamiliarRecommendUserListResponse> concurrentHashMap = C2253591D2k.a;
                    if (C2253591D2k.LIZIZ(((FriendRecommendLabelUserStruct) obj).user)) {
                        arrayList.add(obj);
                    }
                }
                size = arrayList.size();
            }
            return size + (zLJJIL ? 1 : 0);
        }
        Aweme aweme2 = this.awemeInner;
        if (aweme2 != null && (relationLabel = aweme2.getRelationLabel()) != null && (userList = relationLabel.getUserList()) != null && (!(userList instanceof Collection) || !userList.isEmpty())) {
            size = 0;
            for (RelationLabelUser relationLabelUser : userList) {
                if (!Intrinsics.areEqual(String.valueOf(relationLabelUser.getUid()), AccountProxyService.userService().getCurUserId()) && C2253591D2k.LIZIZ(relationLabelUser) && (size = size + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return size;
    }

    private final String getTitleString() {
        Integer numValueOf;
        RelationDynamicLabel relationLabel;
        List<RelationLabelUser> userList;
        Aweme aweme = this.awemeInner;
        if (aweme != null && (relationLabel = aweme.getRelationLabel()) != null && (userList = relationLabel.getUserList()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : userList) {
                RelationLabelUser relationLabelUser = (RelationLabelUser) obj;
                if (!Intrinsics.areEqual(String.valueOf(relationLabelUser.getUid()), AccountProxyService.userService().getCurUserId()) && C2253591D2k.LIZIZ(relationLabelUser)) {
                    arrayList.add(obj);
                }
            }
            numValueOf = Integer.valueOf(arrayList.size());
        } else {
            numValueOf = null;
        }
        if (!FamiliarRecommendLabelInfoUtils.LJIIIZ(this.awemeInner)) {
            if (numValueOf != null && numValueOf.intValue() == 0) {
                return "你推荐了视频";
            }
            if (!FamiliarRecommendLabelInfoUtils.LJIIIIZZ(this.awemeInner) && !FamiliarRecommendLabelInfoUtils.LJII(this.awemeInner)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(numValueOf);
                sb.append(" 个关注的人推荐");
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("你和 ");
            sb2.append(numValueOf);
            sb2.append(" 个关注的人推荐");
            return StringBuilderCache.release(sb2);
        }
        return "你推荐了视频";
    }

    private final void initNewStyleView() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Context context = getContext();
        if (context == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getTitleView().getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = UIUtils.INSTANCE.dp2px(context, 12.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getTitleView(), marginLayoutParams);
        }
        getSubTitleView().setVisibility(0);
        getSubTitleView().setText(getRecommendCountText());
        bindSubTitleListener(getSubTitleView());
        DmtTextView privacySetting = getPrivacySetting();
        if (privacySetting != null) {
            privacySetting.setVisibility(0);
        }
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context);
        if (fragmentActivityTryAsFragmentActivity == null) {
            return;
        }
        PushSettings pushSettingsCache = C2397761Imx.LIZIZ.getPushSettingsCache();
        if (pushSettingsCache != null) {
            initPrivacySetting(pushSettingsCache.LLLZLL());
        }
        MutableLiveData<Integer> mutableLiveDataLJIJ = AnonymousClass1164.LIZIZ.LJIIJJI().LJIJ();
        if (mutableLiveDataLJIJ != null) {
            mutableLiveDataLJIJ.observe(fragmentActivityTryAsFragmentActivity, new C06S9(new ALambdaS912S0100000_28(this, 131)));
        }
        FamiliarRecommendMobUtils.LJIILIIL(this.previousPage, "friend_recommend_list", "show");
        LinearLayout recommendBtn = getRecommendBtn();
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) getRecommendBtnContent().getText());
        sb.append(",按钮");
        recommendBtn.setContentDescription(StringBuilderCache.release(sb));
        ViewExtensionFunctionsKt.onDebounceClick(500L, getRecommendBtn(), new ALambdaS932S0100000_48(this, 117));
        getRecommendBtn().setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence getJxRecommendText() {
        /*
            r14 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r14.awemeInner
            r11 = 0
            r10 = 1
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r0.getStatistics()
            if (r0 == 0) goto L47
            long r0 = r0.recommendCount
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            long r3 = r5.longValue()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L47
            long r7 = r5.longValue()
        L20:
            X.0e2a r6 = X.C1077650e2a.LIZ
            java.lang.String r9 = "0"
            r13 = 24
            r12 = r11
            java.lang.String r2 = X.C1077650e2a.LIZIZ(r6, r7, r9, r10, r11, r12, r13)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "共 "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " 人推荐此 "
            r1.append(r0)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.content.Context r3 = r14.getContext()
            if (r3 != 0) goto L4d
            return r7
        L47:
            int r0 = r14.getExpectCount()
            long r7 = (long) r0
            goto L20
        L4d:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r14.awemeInner
            if (r0 != 0) goto L52
            return r7
        L52:
            com.ss.ugc.aweme.LabelCandidate r0 = r0.getFeedLabelCandidate()
            if (r0 == 0) goto Lf2
            boolean r0 = X.C20276514Fk.LIZ(r0)
            if (r0 != r10) goto Lf2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = X.C243700q8.LIZ()
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L72:
            android.text.SpannableString r5 = new android.text.SpannableString
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r7)
            r0.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r5.<init>(r0)
            boolean r0 = X.C3181015c.LIZ()
            if (r0 == 0) goto Lee
            r2 = 2131100288(0x7f060280, float:1.7812953E38)
        L8e:
            android.text.style.ForegroundColorSpan r9 = new android.text.style.ForegroundColorSpan
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r3, r2)
            r9.<init>(r0)
            int r8 = r7.length()
            int r1 = r7.length()
            int r0 = r6.length()
            int r1 = r1 + r0
            r4 = 33
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(r5, r9, r8, r1, r4)
            r0 = 11
            float r8 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r10, r8, r0)
            int r1 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r10, r8, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            android.graphics.drawable.Drawable r0 = X.C1225270hsg.LIZ(r3, r1, r0, r2)
            if (r0 == 0) goto Led
            android.text.style.ImageSpan r3 = new android.text.style.ImageSpan
            r3.<init>(r0, r10)
            int r2 = r7.length()
            int r0 = r6.length()
            int r2 = r2 + r0
            int r2 = r2 - r10
            int r1 = r7.length()
            int r0 = r6.length()
            int r1 = r1 + r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(r5, r3, r2, r1, r4)
        Led:
            return r5
        Lee:
            r2 = 2131100148(0x7f0601f4, float:1.781267E38)
            goto L8e
        Lf2:
            java.lang.String r6 = "每周精选内容 "
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.recommend.list.view.FamiliarRecommendUsersDialog.getJxRecommendText():java.lang.CharSequence");
    }

    private final void initViews() {
        String str;
        LabelCandidate feedLabelCandidate;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        DmtTextView titleView = getTitleView();
        titleView.setText(getTitleString());
        Context context = titleView.getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        titleView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
        DmtStatusView.Builder builder = null;
        if (AnonymousClass0110.LIZ()) {
            ViewGroup.LayoutParams layoutParams = getRecommendBtn().getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 29, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            getRecommendBtn().requestLayout();
            Aweme aweme = this.awemeInner;
            if (aweme != null) {
                Fragment fragmentLIZ = C2253261D1d.LIZ(new ALambdaS879S0100000_48(this, 130), new C1D2C(aweme, this.enterFrom, this.tabName, this.previousPage));
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(R.id.l4, fragmentLIZ);
                fragmentTransactionBeginTransaction.commit();
                this.gridStyleFragment = fragmentLIZ;
            }
        } else {
            RecyclerView recyclerView = getRecyclerView();
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            if (C19447010vx.LIZ()) {
                recyclerView.setItemAnimator(null);
            }
            recyclerView.setItemAnimator(null);
            Context context2 = recyclerView.getContext();
            if (context2 == null) {
                context2 = AppContextManager.INSTANCE.getApplicationContext();
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextReverse3);
            C19447510w2 dialogAdapter = getDialogAdapter();
            dialogAdapter.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            dialogAdapter.c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            dialogAdapter.LLLLLILLIL("");
            String previousPage = this.previousPage;
            Intrinsics.checkNotNullParameter(previousPage, "previousPage");
            dialogAdapter.z = previousPage;
            dialogAdapter.A = "friends_like_list";
            dialogAdapter.G = this.tabName;
            dialogAdapter.D = this.awemeInner;
            recyclerView.setAdapter(dialogAdapter);
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setColorMode(0);
        builderCreateDefaultBuilder.setEmptyView(getEmptyView());
        builderCreateDefaultBuilder.setErrorView(getErrorView());
        this.statusViewBuilder = builderCreateDefaultBuilder;
        DmtStatusView statusView = getStatusView();
        DmtStatusView.Builder builder2 = this.statusViewBuilder;
        if (builder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusViewBuilder");
        } else {
            builder = builder2;
        }
        statusView.setBuilder(builder);
        triggerCleanMode(true);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.v9__res_0x7f0a9185)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setContentDescription("关闭，按钮；双击关闭浮窗");
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setImportantForAccessibility(1);
        }
        getRecommendBtnContent().setText("推荐给朋友");
        initNewStyleView();
        if (JXBrandExposeServiceImpl.LJ().isEnable() && isUseJxRecommendText()) {
            Aweme aweme2 = this.awemeInner;
            if (aweme2 != null && (feedLabelCandidate = aweme2.getFeedLabelCandidate()) != null && C20276514Fk.LIZ(feedLabelCandidate)) {
                str = "daily_select";
            } else {
                str = "weekly_select";
            }
            C19447210vz c19447210vz = new C19447210vz(this.awemeInner, str, this.previousPage);
            this.jxBrandExposeHelper = c19447210vz;
            c19447210vz.LIZIZ();
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1D2x
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FamiliarRecommendUsersDialog familiarRecommendUsersDialog = this.a;
                        C19447210vz c19447210vz2 = familiarRecommendUsersDialog.jxBrandExposeHelper;
                        if (c19447210vz2 != null) {
                            familiarRecommendUsersDialog.getLifecycle().addObserver(c19447210vz2);
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.AbstractCollection, java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.AbstractCollection, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.ArrayList] */
    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        RelationDynamicLabel relationLabel;
        RelationLabelExtra extra;
        List<FriendRecommendLabelUserStruct> listLJJLIIIJLLLLLLLZ;
        ?? arrayList;
        Long lValueOf;
        List<FriendRecommendLabelUserStruct> listLJJLIIIJLLLLLLLZ2;
        Long lValueOf2;
        RelationLabelUser relationLabelUser;
        super.onResume();
        Set<String> set = FRPostscriptUtils.LIZ;
        if (FRPostscriptUtils.LJI(this.awemeInner)) {
            if (!isDataValid(this.awemeInner)) {
                triggerCleanMode(false);
                dismissAllowingStateLoss();
            }
        } else {
            Aweme aweme = this.awemeInner;
            if (aweme != null && (relationLabel = aweme.getRelationLabel()) != null && (extra = relationLabel.getExtra()) != null && extra.getCount() == 0 && !FamiliarRecommendLabelInfoUtils.LJIIIIZZ(this.awemeInner)) {
                triggerCleanMode(false);
                dismissAllowingStateLoss();
            }
        }
        ConcurrentHashMap<String, FamiliarRecommendUserListResponse> concurrentHashMap = C2253591D2k.a;
        Aweme aweme2 = this.awemeInner;
        Collection collection = getDialogAdapter().mItems;
        String aid = this.awemeAid;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (collection != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
            Iterator it = collection.iterator();
            while (true) {
                Long lValueOf3 = null;
                if (!it.hasNext()) {
                    break;
                }
                FriendRecommendLabelUserStruct friendRecommendLabelUserStruct = ((C19447710w4) it.next()).LIZIZ;
                if (friendRecommendLabelUserStruct != null && (relationLabelUser = friendRecommendLabelUserStruct.user) != null) {
                    lValueOf3 = Long.valueOf(relationLabelUser.getUid());
                }
                arrayList2.add(lValueOf3);
            }
            ?? arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (!Intrinsics.areEqual(String.valueOf(next), AccountProxyService.userService().getCurUserId())) {
                    arrayList3.add(next);
                }
            }
            Set<String> set2 = FRPostscriptUtils.LIZ;
            boolean zLJI = FRPostscriptUtils.LJI(aweme2);
            ConcurrentHashMap<String, FamiliarRecommendUserListResponse> concurrentHashMap2 = C2253591D2k.a;
            if (zLJI) {
                FamiliarRecommendUserListResponse familiarRecommendUserListResponse = C2253591D2k.a.get(aid);
                if (familiarRecommendUserListResponse != null && (listLJJLIIIJLLLLLLLZ2 = familiarRecommendUserListResponse.LJJLIIIJLLLLLLLZ()) != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj : listLJJLIIIJLLLLLLLZ2) {
                        FriendRecommendLabelUserStruct friendRecommendLabelUserStruct2 = (FriendRecommendLabelUserStruct) obj;
                        if (C2253591D2k.LIZIZ(friendRecommendLabelUserStruct2.user)) {
                            Set<String> set3 = FRPostscriptUtils.LIZ;
                            if (!FRPostscriptUtils.LJII(friendRecommendLabelUserStruct2)) {
                                arrayList4.add(obj);
                            }
                        }
                    }
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        RelationLabelUser relationLabelUser2 = ((FriendRecommendLabelUserStruct) it3.next()).user;
                        if (relationLabelUser2 != null) {
                            lValueOf2 = Long.valueOf(relationLabelUser2.getUid());
                        } else {
                            lValueOf2 = null;
                        }
                        arrayList.add(lValueOf2);
                    }
                    if (arrayList3.containsAll(arrayList) && arrayList.containsAll(arrayList3)) {
                        return;
                    }
                }
            } else {
                FamiliarRecommendUserListResponse familiarRecommendUserListResponse2 = C2253591D2k.a.get(aid);
                if (familiarRecommendUserListResponse2 != null && (listLJJLIIIJLLLLLLLZ = familiarRecommendUserListResponse2.LJJLIIIJLLLLLLLZ()) != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj2 : listLJJLIIIJLLLLLLLZ) {
                        if (C2253591D2k.LIZIZ(((FriendRecommendLabelUserStruct) obj2).user)) {
                            arrayList5.add(obj2);
                        }
                    }
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10));
                    Iterator it4 = arrayList5.iterator();
                    while (it4.hasNext()) {
                        RelationLabelUser relationLabelUser3 = ((FriendRecommendLabelUserStruct) it4.next()).user;
                        if (relationLabelUser3 != null) {
                            lValueOf = Long.valueOf(relationLabelUser3.getUid());
                        } else {
                            lValueOf = null;
                        }
                        arrayList.add(lValueOf);
                    }
                    if (arrayList3.containsAll(arrayList)) {
                        return;
                    }
                }
            }
            C19447510w2 dialogAdapter = getDialogAdapter();
            dialogAdapter.setShowFooter(true);
            dialogAdapter.clearData();
            ((HashSet) dialogAdapter.E).clear();
            doRefresh(UpdateSource.ON_RESUME);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.callCancel = true;
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120793);
    }

    public final void setAweme(Aweme aweme) {
        this.awemeInner = aweme;
        C2253641D2p.LIZIZ.LJIILLIIL(aweme, this.enterFrom);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        IUserActiveViewModel iUserActiveViewModel = this.userActiveStatusViewModel;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.LLILZIL(z);
        }
    }

    private final boolean isDataValid(Aweme aweme) {
        RelationDynamicLabel relationLabel;
        if (aweme != null && (relationLabel = aweme.getRelationLabel()) != null && relationLabel.getType() == 75) {
            Set<String> set = FRPostscriptUtils.LIZ;
            if (FRPostscriptUtils.LIZLLL(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void triggerCleanMode(boolean z) {
        int iHashCode;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        EventBusWrapper.post(new C1351460lAD(z, 1, 8, iHashCode));
    }

    public final void onReMarkNameChanged(C10W7 c10w7) {
        String aid;
        if (TextUtils.isEmpty(c10w7.LIZ)) {
            return;
        }
        ConcurrentHashMap<String, FamiliarRecommendUserListResponse> concurrentHashMap = C2253591D2k.a;
        String str = c10w7.LIZ;
        Aweme aweme = this.awemeInner;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        C2253591D2k.LIZJ(str, aid, c10w7.LIZJ);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(32);
        }
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1D38
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onShow();
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        IUserActiveViewModel iUserActiveViewModel = this.userActiveStatusViewModel;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.Dz0();
        }
        C19447210vz c19447210vz = this.jxBrandExposeHelper;
        if (c19447210vz != null) {
            getLifecycle().removeObserver(c19447210vz);
        }
        C19447210vz c19447210vz2 = this.jxBrandExposeHelper;
        if (c19447210vz2 != null) {
            c19447210vz2.LIZ(false);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFamiliarSelfRecommendStatusChangeEvent(C19450610wX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.equals(event.LIZ, this.awemeAid) || Intrinsics.areEqual(event.LIZJ, "recommend_bar_request_failed")) {
            return;
        }
        if (!isDataValid(this.awemeInner)) {
            triggerCleanMode(false);
            dismissAllowingStateLoss();
        } else {
            doRefresh(UpdateSource.SELF_RECOMMEND_CHANGED);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFriendLikeUsersListUpdateEvent(C2253691D2u event) {
        C1D0T c1d0t;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.equals(event.LIZ, this.awemeAid)) {
            return;
        }
        if (!isDataValid(this.awemeInner)) {
            triggerCleanMode(false);
            dismissAllowingStateLoss();
            return;
        }
        updateDialogTitle();
        Fragment fragment = this.gridStyleFragment;
        if (fragment == null || (c1d0t = (C1D0T) C1D1Y.LIZIZ.LIZ(C1D0T.class, fragment)) == null) {
            return;
        }
        c1d0t.LLILZLL();
    }

    public final void onMarkFriendChanged(C964150b5W c964150b5W) {
        boolean z;
        String str = c964150b5W.LIZ;
        if (str == null) {
            return;
        }
        ConcurrentHashMap<String, FamiliarRecommendUserListResponse> concurrentHashMap = C2253591D2k.a;
        boolean z2 = true;
        if (c964150b5W.LIZIZ != 2) {
            z = true;
        } else {
            z = false;
        }
        C2253591D2k.LIZ(str);
        C1D3A c1d3a = C2253591D2k.b.get(str);
        if (c1d3a != null) {
            c1d3a.LIZJ = z;
        }
        doRefresh(UpdateSource.MARK_FRIEND_CHANGED);
        if (c964150b5W.LIZIZ == 2) {
            z2 = false;
        }
        C2253591D2k.LIZLLL(this.awemeInner, str, z2);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C21629419e5 event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ != 2) {
            return;
        }
        String str = (String) event.LIZIZ;
        Aweme aweme = this.awemeInner;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid)) {
            triggerCleanMode(false);
            dismissAllowingStateLoss();
        }
    }

    private final void bindSubTitleListener(View view) {
        Context context;
        Aweme aweme = this.awemeInner;
        if (aweme == null || (context = view.getContext()) == null) {
            return;
        }
        if (!isUseJxRecommendText()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
        } else if (((C0UY4) DailyWeeklyAndRecommendGuideTagShowConfig.LIZIZ.getValue()).LIZ()) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view, new ALambdaS263S0300000_40(aweme, context, this, 9));
            ViewExtensionsKt.LIZIZ(view, view.getMeasuredWidth(), UtilityKotlinExtentionsKt.LJIIJ(30), false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setPeekHeight(int r5) {
        /*
            r4 = this;
            android.view.View r0 = r4.getView()
            r3 = 0
            if (r0 == 0) goto L50
            android.view.ViewParent r1 = r0.getParent()
        Lb:
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto L4e
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L4e
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
        L17:
            boolean r0 = r2 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams
            if (r0 == 0) goto L4b
            androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams r2 = (androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams) r2
            if (r2 == 0) goto L4c
            androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior r1 = r2.getBehavior()
        L23:
            boolean r0 = r1 instanceof com.google.android.material.bottomsheet.BottomSheetBehavior
            if (r0 == 0) goto L2a
            r3 = r1
            com.google.android.material.bottomsheet.BottomSheetBehavior r3 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r3
        L2a:
            boolean r0 = X.AnonymousClass0110.LIZ()
            if (r0 == 0) goto L37
            if (r3 == 0) goto L36
            r0 = 1
            r3.setFitToContents(r0)
        L36:
            return
        L37:
            boolean r0 = X.C19447010vx.LIZ()
            if (r0 != 0) goto L36
            int r0 = r4.getPeekHeight(r5)
            if (r3 == 0) goto L46
            r3.setPeekHeight(r0)
        L46:
            if (r2 == 0) goto L36
            r2.height = r0
            return
        L4b:
            r2 = r3
        L4c:
            r1 = r3
            goto L23
        L4e:
            r2 = r3
            goto L17
        L50:
            r1 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.recommend.list.view.FamiliarRecommendUsersDialog.setPeekHeight(int):void");
    }

    public final void initPrivacySetting(int i) {
        String str;
        final Context context = getContext();
        if (context == null) {
            return;
        }
        if (i == 0) {
            str = "你的推荐仅互相关注的人可见";
        } else {
            str = "你的推荐仅粉丝可见";
        }
        if (C2253641D2p.LIZIZ.LJJJLIIL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(' ');
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("设置");
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.10wo
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    if (NoDoubleClickUtils.isDoubleClick(widget)) {
                        return;
                    }
                    FamiliarRecommendMobUtils.LJIILIIL(this.a.previousPage, "friend_recommend_list", "click");
                    AnonymousClass1164.LIZIZ.LJIIJJI().LJIJI(context, this.a.previousPage);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    if (C3181015c.LIZ()) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060280);
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f4);
                    }
                    ds.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    ds.setUnderlineText(false);
                }
            }, strRelease.length(), strRelease.length() + 2, 33);
            DmtTextView privacySetting = getPrivacySetting();
            if (privacySetting != null) {
                privacySetting.setText(spannableString);
                privacySetting.setMovementMethod(LinkMovementMethod.getInstance());
                privacySetting.setHighlightColor(0);
                return;
            }
            return;
        }
        DmtTextView privacySetting2 = getPrivacySetting();
        if (privacySetting2 != null) {
            privacySetting2.setText(str);
        }
    }

    public final void onBlockUser(C1050920dLT c1050920dLT) {
        boolean z;
        ConcurrentHashMap<String, FamiliarRecommendUserListResponse> concurrentHashMap = C2253591D2k.a;
        String uid = c1050920dLT.LIZ;
        boolean z2 = true;
        if (c1050920dLT.LIZJ == 0) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(uid, "uid");
        C2253591D2k.LIZ(uid);
        C1D3A c1d3a = C2253591D2k.b.get(uid);
        if (c1d3a != null) {
            c1d3a.LIZIZ = z;
        }
        doRefresh(UpdateSource.FOLLOW_STATUS_CHANGED);
        String str = c1050920dLT.LIZ;
        if (c1050920dLT.LIZJ != 0) {
            z2 = false;
        }
        C2253591D2k.LIZLLL(this.awemeInner, str, z2);
        if (!isDataValid(this.awemeInner)) {
            triggerCleanMode(false);
            dismissAllowingStateLoss();
        }
    }

    public final void onFollowStateChanged(FollowStatus followStatus) {
        boolean z;
        String userId = followStatus.getUserId();
        boolean z2 = true;
        if (userId != null && userId.length() != 0) {
            ConcurrentHashMap<String, FamiliarRecommendUserListResponse> concurrentHashMap = C2253591D2k.a;
            String userId2 = followStatus.getUserId();
            Intrinsics.checkNotNullExpressionValue(userId2, "getUserId(...)");
            if (followStatus.getFollowStatus() == 2 || (followStatus.getFollowerStatus() == 1 && followStatus.getFollowStatus() == 1)) {
                z = true;
            } else {
                z = false;
            }
            C2253591D2k.LIZ(userId2);
            C1D3A c1d3a = C2253591D2k.b.get(userId2);
            if (c1d3a != null) {
                c1d3a.LIZ = z;
            }
            doRefresh(UpdateSource.FOLLOW_STATUS_CHANGED);
            String userId3 = followStatus.getUserId();
            Intrinsics.checkNotNullExpressionValue(userId3, "getUserId(...)");
            if (followStatus.getFollowStatus() != 2) {
                z2 = false;
            }
            C2253591D2k.LIZLLL(this.awemeInner, userId3, z2);
            if (!isDataValid(this.awemeInner)) {
                triggerCleanMode(false);
                dismissAllowingStateLoss();
            }
        }
    }

    @Override // X.C1D35
    public void onLoadLikeUserEmpty(int i) {
        if (C2253641D2p.LIZIZ.LJJIL(this.awemeInner)) {
            onLoadLikeUserResult(new ArrayList(), i);
            return;
        }
        FamiliarRecommendMobUtils.LIZLLL(i, 0, this.awemeInner, this.previousPage, this.tabName, this.enterMethod, getDialogAdapter().LLLLZLL());
        C19447510w2 dialogAdapter = getDialogAdapter();
        dialogAdapter.setShowFooter(true);
        dialogAdapter.clearData();
        ((HashSet) dialogAdapter.E).clear();
        getStatusView().showEmpty();
        updateDialogTitle();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubmitPostscriptEvent(C547230LRm event) {
        FriendRecommendInfoStruct friendRecommendInfoStruct;
        FriendRecommendInfoStruct friendRecommendInfoStruct2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.equals(event.LIZIZ.LIZ, this.awemeAid)) {
            return;
        }
        if (event.LIZ) {
            Aweme aweme = this.awemeInner;
            if (aweme != null && aweme.friendRecommendInfo == null && aweme != null) {
                aweme.friendRecommendInfo = new FriendRecommendInfoStruct();
            }
            Aweme aweme2 = this.awemeInner;
            if (aweme2 != null && (friendRecommendInfoStruct2 = aweme2.friendRecommendInfo) != null) {
                Set<String> set = FRPostscriptUtils.LIZ;
                FriendRecommendLabelUserStruct friendRecommendLabelUserStructLIZ = FRPostscriptUtils.LIZ(friendRecommendInfoStruct2.primaryLabelUser);
                friendRecommendLabelUserStructLIZ.recommendPostscript = event.LIZIZ.LIZIZ;
                friendRecommendInfoStruct2.primaryLabelUser = friendRecommendLabelUserStructLIZ;
            }
        } else {
            Aweme aweme3 = this.awemeInner;
            if (aweme3 != null && (friendRecommendInfoStruct = aweme3.friendRecommendInfo) != null) {
                friendRecommendInfoStruct.primaryLabelUser = null;
            }
        }
        doRefresh(UpdateSource.SUBMIT_POSTSCRIPT);
    }

    private final void changeBtnStatus(boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (z) {
            if (C3181015c.LIZ()) {
                getRecommendBtn().setBackground(AppCompatResources.getDrawable(context, R.drawable.__res_0x7f081e90));
                getRecommendBtnContent().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            } else {
                getRecommendBtn().setBackground(AppCompatResources.getDrawable(context, R.drawable.__res_0x7f081e8f));
                getRecommendBtnContent().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601ae));
            }
            getRecommendBtnContent().setText("取消推荐");
            getRecommendBtnIcon().setVisibility(8);
            return;
        }
        getRecommendBtn().setBackground(AppCompatResources.getDrawable(context, R.drawable.__res_0x7f081e8e));
        getRecommendBtnContent().setText("推荐");
        getRecommendBtnContent().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        getRecommendBtnIcon().setVisibility(0);
    }

    private final int getPeekHeight(int i) {
        Number numberValueOf;
        int iDip2Px = (int) UIUtils.dip2Px(50.0f);
        DmtTextView titleView = getTitleView();
        CharSequence text = titleView.getText();
        TextPaint paint = titleView.getPaint();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        int height = new StaticLayout(text, paint, UIUtils.getScreenWidth(appContextManager.getApplicationContext()), Layout.Alignment.ALIGN_CENTER, titleView.getLineSpacingMultiplier(), titleView.getLineSpacingExtra(), titleView.getIncludeFontPadding()).getHeight();
        DmtTextView subTitleView = getSubTitleView();
        int height2 = new StaticLayout(subTitleView.getText(), subTitleView.getPaint(), UIUtils.getScreenWidth(appContextManager.getApplicationContext()), Layout.Alignment.ALIGN_CENTER, subTitleView.getLineSpacingMultiplier(), subTitleView.getLineSpacingExtra(), subTitleView.getIncludeFontPadding()).getHeight();
        Number numberValueOf2 = 0;
        if (getRecommendBtn().getVisibility() == 0) {
            numberValueOf = Float.valueOf(UIUtils.dip2Px(41.0f));
        } else {
            numberValueOf = numberValueOf2;
        }
        int iIntValue = numberValueOf.intValue();
        DmtTextView privacySetting = getPrivacySetting();
        if (privacySetting != null && privacySetting.getVisibility() == 0) {
            numberValueOf2 = Float.valueOf(UIUtils.dip2Px(64.0f));
        }
        return Math.min(iDip2Px + height + height2 + (i * ((int) UIUtils.dip2Px(72.0f))) + numberValueOf2.intValue() + iIntValue, (int) this.peekHeight);
    }

    public final void doRefresh(UpdateSource source) {
        ArrayList arrayList;
        String string;
        getSubTitleView().setText(getRecommendCountText());
        bindSubTitleListener(getSubTitleView());
        resetStatus();
        C2253621D2n c2253621D2n = this.usersPresenter;
        String awemeAid = this.awemeAid;
        c2253621D2n.getClass();
        Intrinsics.checkNotNullParameter(awemeAid, "awemeAid");
        Intrinsics.checkNotNullParameter(source, "source");
        C1D36 c1d36 = c2253621D2n.LIZ;
        if (c1d36 != null && c1d36.LIZIZ) {
            return;
        }
        c2253621D2n.LIZJ.clear();
        C1D35 c1d35 = c2253621D2n.LIZIZ;
        if (c1d35 != null) {
            c1d35.onLoadLikeUserLoading();
        }
        C1D36 c1d362 = c2253621D2n.LIZ;
        if (c1d362 == null) {
            return;
        }
        c1d362.LIZIZ = true;
        FamiliarRecommendUserListResponse familiarRecommendUserListResponseLJFF = C2253591D2k.LJFF(awemeAid);
        if (familiarRecommendUserListResponseLJFF == null) {
            return;
        }
        c1d362.LIZIZ = false;
        c1d362.LIZ.LIZ(familiarRecommendUserListResponseLJFF);
        if (!Intrinsics.areEqual(familiarRecommendUserListResponseLJFF.f, Boolean.TRUE)) {
            return;
        }
        StringBuilder sb = new StringBuilder("handleLikeUsersData-\"");
        sb.append(awemeAid);
        sb.append(' ');
        List<FriendRecommendLabelUserStruct> listLJJLIIIJLLLLLLLZ = familiarRecommendUserListResponseLJFF.LJJLIIIJLLLLLLLZ();
        List mutableList = null;
        if (listLJJLIIIJLLLLLLLZ != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLIIIJLLLLLLLZ, 10));
            Iterator<T> it = listLJJLIIIJLLLLLLLZ.iterator();
            while (it.hasNext()) {
                RelationLabelUser relationLabelUser = ((FriendRecommendLabelUserStruct) it.next()).user;
                if (relationLabelUser != null) {
                    string = Long.valueOf(relationLabelUser.getUid()).toString();
                } else {
                    string = null;
                }
                arrayList.add(string);
            }
        } else {
            arrayList = null;
        }
        sb.append(arrayList);
        sb.append(' ');
        sb.append(familiarRecommendUserListResponseLJFF.LJJLIIIJLJLI());
        sb.append(' ');
        sb.append(source);
        sb.append('\"');
        C1677660teL.LIZ("FriendLikeUsersListUpdateEvent", sb.toString());
        List<FriendRecommendLabelUserStruct> listLJJLIIIJLLLLLLLZ2 = familiarRecommendUserListResponseLJFF.LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (FriendRecommendLabelUserStruct friendRecommendLabelUserStruct : listLJJLIIIJLLLLLLLZ2) {
                Set<String> set = FRPostscriptUtils.LIZ;
                User userLJFF = FRPostscriptUtils.LJFF(friendRecommendLabelUserStruct);
                if (userLJFF != null) {
                    arrayList2.add(userLJFF);
                }
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        }
        EventBusWrapper.post(new C2253691D2u(awemeAid, mutableList, familiarRecommendUserListResponseLJFF.LJJLIIIJLJLI(), source));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.isInitiated = true;
        initParams();
        initUserActiveViewModel();
        initViews();
        tryToAdaptDarkMode();
        bindPresenter();
        registerWatcher();
        EventBusWrapper.register(this);
        AccountProxyService.userService().addUserChangeListener(this.listener);
    }

    @Override // X.C1D35
    public void onLoadLikeUserResult(List<C19447710w4> list, int i) {
        ArrayList arrayList;
        RelationLabelUser relationLabelUser;
        C1D0T c1d0t;
        Intrinsics.checkNotNullParameter(list, "list");
        if (AnonymousClass0110.LIZ()) {
            Fragment fragment = this.gridStyleFragment;
            if (fragment != null && (c1d0t = (C1D0T) C1D1Y.LIZIZ.LIZ(C1D0T.class, fragment)) != null) {
                c1d0t.LLILZLL();
            }
        } else {
            if (getRecyclerView().getVisibility() != 0) {
                getRecyclerView().setVisibility(0);
            }
            C19447510w2 dialogAdapter = getDialogAdapter();
            Aweme aweme = this.awemeInner;
            if (aweme != null) {
                Set<String> set = FRPostscriptUtils.LIZ;
                List listLJ = FRPostscriptUtils.LJ(aweme, true);
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
                Iterator it = ((ArrayList) listLJ).iterator();
                while (it.hasNext()) {
                    arrayList.add(new C19447710w4(1000, (FriendRecommendLabelUserStruct) it.next(), 4));
                }
            } else {
                arrayList = null;
            }
            dialogAdapter.setData(arrayList);
            IUserActiveViewModel iUserActiveViewModel = this.userActiveStatusViewModel;
            if (iUserActiveViewModel != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    FriendRecommendLabelUserStruct friendRecommendLabelUserStruct = ((C19447710w4) it2.next()).LIZIZ;
                    if (friendRecommendLabelUserStruct != null) {
                        relationLabelUser = friendRecommendLabelUserStruct.user;
                    } else {
                        relationLabelUser = null;
                    }
                    arrayList2.add(relationLabelUser);
                }
                iUserActiveViewModel.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2), UserActiveFetchScene.SHARE_PULL, 0);
            }
            getDialogAdapter().LLLLLILLIL("");
            getDialogAdapter().LLLLLJLJLL(LinkMovementMethod.getInstance());
            getDialogAdapter().LLLLLLLLLL();
        }
        getStatusView().reset();
        int selfRecommendInt = getSelfRecommendInt() + i;
        updateDialogTitle();
        updateRecommendBtnStatus();
        if (!AnonymousClass0110.LIZ() && this.lastCount < selfRecommendInt) {
            getRecyclerView().smoothScrollToPosition(0);
            setPeekHeight(selfRecommendInt);
        }
        this.lastCount = selfRecommendInt;
        FamiliarRecommendMobUtils.LIZLLL(i, list.size(), this.awemeInner, this.previousPage, this.tabName, this.enterMethod, getDialogAdapter().LLLLZLL());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (AnonymousClass0110.LIZ()) {
            i = R.layout.__res_0x7f0d1039;
        } else {
            i = R.layout.__res_0x7f0d1038;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
    }
}
