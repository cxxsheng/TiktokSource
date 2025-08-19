package com.ss.android.ugc.aweme.interaction.profilevisitor;

import X.AnonymousClass1164;
import X.C0MI7;
import X.C1310604xp;
import X.C1363380lTR;
import X.C1501905na;
import X.C19436410uF;
import X.C19512111Fk;
import X.C2008207n3;
import X.C2238321CcN;
import X.C2238331CcO;
import X.C2238341CcP;
import X.C2238401CcV;
import X.C2239431CeA;
import X.C2239441CeB;
import X.C2239501CeH;
import X.C2244551CmQ;
import X.InterfaceC1328090kYW;
import X.InterfaceC1512505pI;
import X.InterfaceC2239471CeE;
import X.InterfaceC2239481CeF;
import X.InterfaceC2239708jI;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Trace;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.interaction.api.profilevisitor.experiment.ProfileVisitorTextSetting;
import com.ss.android.ugc.aweme.interaction.profilevisitor.ProfileVisitorFragment;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.CombineStatus;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorFirstListResponse;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorListResponse;
import com.ss.android.ugc.aweme.interaction.profilevisitor.experiment.VisitorPageRemovePublishBtnExperiments;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class ProfileVisitorFragment extends AmeBaseFragment implements InterfaceC2239481CeF, InterfaceC2239471CeE, InterfaceC1512505pI {
    public static final /* synthetic */ int I = 0;
    public InterfaceC1328090kYW B;
    public String D;
    public String E;
    public C2239431CeA c;
    public C2239441CeB d;
    public int e;
    public int f;
    public C2238331CcO j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f10952m;
    public View n;
    public View o;
    public View p;
    public View q;
    public boolean r;
    public DmtStatusView.Builder s;

    /* renamed from: t, reason: collision with root package name */
    public View f10953t;
    public RecyclerView u;
    public DmtStatusView v;
    public View w;
    public boolean y;
    public boolean z;
    public String g = "";
    public String h = "";
    public final C19436410uF x = new C19436410uF(this);
    public final CompositeDisposable A = new CompositeDisposable();
    public final Lazy C = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 416));
    public final Lazy F = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(630));
    public final Lazy G = LazyKt__LazyJVMKt.lazy((ProfileVisitorFragment$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.interaction.profilevisitor.ProfileVisitorFragment$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ProfileVisitorFragment$handler$2_invoke");
            return transmitHandler;
        }
    });
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/interaction/profilevisitor/ProfileVisitorFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProfileVisitorFragment";
    }

    @Override // X.InterfaceC2239471CeE
    public final void E2() {
        RecyclerView recyclerView = this.u;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.1CeC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ProfileVisitorFragment profileVisitorFragment = this.a;
                    profileVisitorFragment.x.LLLLLLLZIL(profileVisitorFragment.u, false);
                }
            });
        }
    }

    @Override // X.InterfaceC2239481CeF
    public final void GU0() {
        DmtStatusView dmtStatusView = this.v;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(0);
        }
        DmtStatusView dmtStatusView2 = this.v;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showLoading();
        }
    }

    public final void GV() {
        if (this.r) {
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser != null) {
                C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                c19512111Fk.storeNewVisitorCount(curUser, 0);
                c19512111Fk.storeNewHtsGreetCount(curUser, 0);
            }
            boolean z = C2239501CeH.LIZ;
            C2239501CeH.LIZ = true;
            C2239501CeH.LIZIZ = 0;
        }
    }

    @Override // X.InterfaceC2239471CeE
    public final void gb0() {
        RecyclerView recyclerView = this.u;
        if (recyclerView != null && recyclerView.isComputingLayout()) {
            RecyclerView recyclerView2 = this.u;
            if (recyclerView2 != null) {
                TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.1CeD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.x.showLoadMoreLoading();
                    }
                });
                return;
            }
            return;
        }
        this.x.showLoadMoreLoading();
    }

    public final void initEvent() {
        RecyclerView recyclerView = this.u;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new C1363380lTR(getActivity()));
        }
        RecyclerView recyclerView2 = this.u;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.x);
        }
        this.x.o = this;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C2239501CeH.LIZ = false;
        IUserActiveViewModel iUserActiveViewModel = (IUserActiveViewModel) this.C.getValue();
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.Dz0();
        }
        this.A.dispose();
    }

    @Override // X.InterfaceC2239481CeF
    public final void yl() {
        InterfaceC1328090kYW interfaceC1328090kYW = this.B;
        if (interfaceC1328090kYW != null) {
            interfaceC1328090kYW.LIZ("show_list_time_stamp", null);
            interfaceC1328090kYW.LIZIZ();
        }
        DmtStatusView dmtStatusView = this.v;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(0);
        }
        DmtStatusView dmtStatusView2 = this.v;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showError(false);
        }
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C2238331CcO c2238331CcO;
        ProfileVisitorFirstListResponse profileVisitorFirstListResponse;
        ProfileVisitorFirstListResponse profileVisitorFirstListResponse2;
        C2238331CcO c2238331CcO2 = this.j;
        if ((c2238331CcO2 != null && (profileVisitorFirstListResponse2 = c2238331CcO2.LIZ) != null && profileVisitorFirstListResponse2.getHasMoreOld()) || ((c2238331CcO = this.j) != null && (profileVisitorFirstListResponse = c2238331CcO.LIZ) != null && profileVisitorFirstListResponse.getHasMoreNew())) {
            C2239431CeA c2239431CeA = this.c;
            if (c2239431CeA != null) {
                ((C2238341CcP) c2239431CeA.mModel).LJIIJJI();
                c2239431CeA.showLoading();
                return;
            }
            return;
        }
        this.x.LLLLLLLLLL();
    }

    public final void FV() {
        String strValueOf;
        String string;
        int i;
        View view = this.f10953t;
        if (view == null) {
            return;
        }
        BV(false);
        View view2 = this.o;
        if (view2 == null || view2.getVisibility() != 0) {
            wV(view);
        }
        View view3 = this.n;
        int i2 = 8;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.o;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        View view5 = this.q;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        DmtStatusView dmtStatusView = this.v;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zqe);
        if (textView != null) {
            boolean z = C2239501CeH.LIZ;
            if (C2239501CeH.LIZ || (i = C2239501CeH.LIZIZ) <= 0) {
                strValueOf = "0";
            } else if (i <= 99) {
                strValueOf = String.valueOf(i);
            } else {
                strValueOf = "99+";
            }
            if (this.f10952m > 0) {
                string = textView.getContext().getString(R.string.__res_0x7f116f49);
            } else if (!TextUtils.equals(strValueOf, "0")) {
                String string2 = textView.getContext().getString(R.string.__res_0x7f11711d);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                string = String.format(string2, Arrays.copyOf(new Object[]{strValueOf}, 1));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            } else {
                string = textView.getContext().getString(R.string.__res_0x7f11711e);
            }
            textView.setText(string);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zp9);
        String str = "";
        if (textView2 != null) {
            textView2.setVisibility(0);
            ProfileVisitorTextSetting.LIZ.getClass();
            String offHintContentOne = ProfileVisitorTextSetting.LIZ().getOffHintContentOne();
            if (offHintContentOne == null && (offHintContentOne = ProfileVisitorTextSetting.LIZIZ.getOffHintContentOne()) == null) {
                offHintContentOne = "";
            }
            textView2.setText(offHintContentOne);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zp__res_0x7f0aa7a4);
        if (textView3 != null) {
            textView3.setVisibility(0);
            ProfileVisitorTextSetting.LIZ.getClass();
            String offHintContentTwo = ProfileVisitorTextSetting.LIZ().getOffHintContentTwo();
            if (offHintContentTwo == null && (offHintContentTwo = ProfileVisitorTextSetting.LIZIZ.getOffHintContentTwo()) == null) {
                offHintContentTwo = "";
            }
            textView3.setText(offHintContentTwo);
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zp_);
        if (textView4 != null) {
            textView4.setVisibility(0);
            ProfileVisitorTextSetting.LIZ.getClass();
            String offHintContentThree = ProfileVisitorTextSetting.LIZ().getOffHintContentThree();
            if (offHintContentThree == null && (offHintContentThree = ProfileVisitorTextSetting.LIZIZ.getOffHintContentThree()) == null) {
                offHintContentThree = "";
            }
            textView4.setText(offHintContentThree);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zqc);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (this.f10952m > 0) {
                i2 = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileVisitorFragment#showNewSwitchOffView: ");
        sb.append(ProfileVisitorTextSetting.LIZ());
        C0MI7.LIZ(StringBuilderCache.release(sb));
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zp7);
        TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zqg);
        if (textView5 != null) {
            ProfileVisitorTextSetting.LIZ.getClass();
            String offActionClose = ProfileVisitorTextSetting.LIZ().getOffActionClose();
            if (offActionClose == null && (offActionClose = ProfileVisitorTextSetting.LIZIZ.getOffActionClose()) == null) {
                offActionClose = "";
            }
            textView5.setText(offActionClose);
        }
        if (textView6 != null) {
            ProfileVisitorTextSetting.LIZ.getClass();
            String offActionOpen = ProfileVisitorTextSetting.LIZ().getOffActionOpen();
            if (offActionOpen != null || (offActionOpen = ProfileVisitorTextSetting.LIZIZ.getOffActionOpen()) != null) {
                str = offActionOpen;
            }
            textView6.setText(str);
        }
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS40S0100000_2(this, 2996));
        }
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS16S0200000_2((Object) this, (Object) 0, 733));
        }
        final ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ptb);
        final ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ptc);
        final ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r9q);
        if (viewGroup != null) {
            viewGroup.setPadding(0, 0, 0, 0);
        }
        final ViewTreeObserver viewTreeObserver = viewGroup3.getViewTreeObserver();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1T
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                int iRoundToInt;
                if (!viewTreeObserver.isAlive()) {
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                int height = viewGroup.getHeight() + viewGroup2.getHeight();
                int height2 = viewGroup3.getHeight();
                if (viewGroup.getHeight() != 0 && viewGroup2.getHeight() != 0 && height2 != 0) {
                    iRoundToInt = (int) ((height2 - height) * 0.25d);
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                viewGroup.setPadding(0, iRoundToInt, 0, 0);
                String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1076960e1T.class.getName());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("predraw false ");
                sb2.append(strCheckClassName);
                Trace.beginSection(StringBuilderCache.release(sb2));
                OnPreDrawLancet.cancelCount++;
                C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("predraw false ");
                sb3.append(strCheckClassName);
                ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb3));
                if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                    OnPreDrawLancet.cancelCount = 0;
                    int i3 = OnPreDrawLancet.reportCount;
                    OnPreDrawLancet.reportCount = i3 + 1;
                    if (i3 % ReportExperiment.MASK_REPORT == 0) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("OnPreDrawLancet ");
                        sb4.append(strCheckClassName);
                        Ensure.ensureNotReachHere(StringBuilderCache.release(sb4));
                        FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                    }
                }
                Trace.endSection();
                return false;
            }
        });
    }

    public final void initView() {
        View view;
        View view2;
        View view3;
        this.r = AnonymousClass1164.LIZIZ.LJJIFFI().LIZLLL();
        if (this.f10953t == null || getContext() == null || (view = this.f10953t) == null) {
            return;
        }
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u0y);
        if (((Boolean) VisitorPageRemovePublishBtnExperiments.LIZ.getValue()).booleanValue() && (view3 = this.q) != null) {
            view3.setVisibility(8);
        }
        View view4 = this.q;
        if (view4 != null) {
            ViewExtensionFunctionsKt.setMargin(view4, 0, 0, 0, C1501905na.LIZIZ(12));
        }
        if (this.r) {
            xV(view);
        } else {
            wV(view);
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.LIZLLL(R.drawable.__res_0x7f0840be);
        ProfileVisitorTextSetting.LIZ.getClass();
        String noVisitorHintTitle = ProfileVisitorTextSetting.LIZ().getNoVisitorHintTitle();
        String str = "";
        if (noVisitorHintTitle == null && (noVisitorHintTitle = ProfileVisitorTextSetting.LIZIZ.getNoVisitorHintTitle()) == null) {
            noVisitorHintTitle = "";
        }
        builder.LJFF(noVisitorHintTitle);
        String noVisitorHintContent = ProfileVisitorTextSetting.LIZ().getNoVisitorHintContent();
        if (noVisitorHintContent != null || (noVisitorHintContent = ProfileVisitorTextSetting.LIZIZ.getNoVisitorHintContent()) != null) {
            str = noVisitorHintContent;
        }
        builder.LIZJ(str);
        builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11133f, R.string.__res_0x7f114eee, new ACListenerS65S0100000_28(this, 49));
        this.s = builderCreateDefaultBuilder;
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        this.v = dmtStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(this.s);
        }
        if (this.z && (view2 = this.f10953t) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jox);
            this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jow);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                C19512111Fk.LIZIZ.loadImageFromGeckoAsyncForProfile("profile", "visitor_func_off.png", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            View view5 = this.o;
            if (view5 != null) {
                view5.setVisibility(8);
            }
            View view6 = this.n;
            if (view6 != null) {
                view6.setVisibility(8);
            }
            DmtStatusView dmtStatusView2 = this.v;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jou);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 2995));
            }
        }
        View view7 = this.q;
        if (view7 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view7, new ALambdaS912S0100000_28(this, 179));
        }
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLLIZZ(getActivity(), CommentColorMode.MODE_LIGHT_OR_DARK);
    }

    public final void vV(List<User> list) {
        IUserActiveViewModel iUserActiveViewModel;
        if (list != null && (!list.isEmpty()) && (iUserActiveViewModel = (IUserActiveViewModel) this.C.getValue()) != null) {
            iUserActiveViewModel.l80(list, UserActiveFetchScene.VISITOR_LIST, 0);
        }
    }

    public static void CV(List list) {
        if (list != null && (!list.isEmpty())) {
            IExternalExperimentService experimentService = IMProxy.get().getExperimentService();
            List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf("light_interaction_reverse_receiver");
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String secUid = ((User) it.next()).getSecUid();
                if (secUid != null) {
                    arrayList.add(secUid);
                }
            }
            experimentService.LJJLIIIJ(listListOf, arrayList);
        }
    }

    public final void zV(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("profile_visitor_num", this.e);
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_visitor_shoot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.profilevisitor.ProfileVisitorFragment", "com.ss.android.ugc.aweme.interaction.profilevisitor.ProfileVisitorFragment", "logVisitorShootBtn", "(Ljava/lang/String;)V", "0");
    }

    public final void uV(C2238331CcO c2238331CcO) {
        List<User> newVisitorList;
        ProfileVisitorFirstListResponse profileVisitorFirstListResponse = c2238331CcO.LIZ;
        C19436410uF c19436410uF = this.x;
        List<User> oldVisitorList = null;
        if (profileVisitorFirstListResponse != null) {
            newVisitorList = profileVisitorFirstListResponse.getNewVisitorList();
        } else {
            newVisitorList = null;
        }
        List listLLLLZLLIL = c19436410uF.LLLLZLLIL(newVisitorList, c2238331CcO.LIZIZ, true);
        ArrayList arrayList = new ArrayList();
        if (!((ArrayList) listLLLLZLLIL).isEmpty()) {
            arrayList.addAll(listLLLLZLLIL);
        }
        if (profileVisitorFirstListResponse == null || !profileVisitorFirstListResponse.getHasMoreNew()) {
            C19436410uF c19436410uF2 = this.x;
            if (profileVisitorFirstListResponse != null) {
                oldVisitorList = profileVisitorFirstListResponse.getOldVisitorList();
            }
            arrayList.addAll(c19436410uF2.LLLLZLLIL(oldVisitorList, c2238331CcO.LIZJ, false));
        }
        List arrayList2 = this.x.mItems;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        arrayList2.addAll(arrayList);
    }

    public final void xV(View view) {
        View view2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zqh);
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        View view3 = this.o;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u10);
        this.u = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new WrapLinearLayoutManager(getContext()));
        }
        this.x.B = this.u;
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._01f_res_0x7f0aafcb);
        Context context = getContext();
        if (context != null && (view2 = this.w) != null) {
            view2.setPadding(0, DimensUtilKt.dp2Px(context, 6.0f), 0, DimensUtilKt.dp2Px(context, 12.0f));
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    public final void BV(boolean z) {
        String str;
        if (this.y) {
            return;
        }
        this.y = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.g);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.h);
        eventMapBuilderNewBuilder.appendParam("profile_visitor_num", this.f);
        AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
        boolean zLIZLLL = anonymousClass1164.LJJIFFI().LIZLLL();
        String str2 = ProfileManager.VERSION;
        if (!zLIZLLL) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("profile_visitor_status", str);
        eventMapBuilderNewBuilder.appendParam("notice_type", this.D);
        eventMapBuilderNewBuilder.appendParam("push_type", this.l);
        String str3 = this.E;
        if (str3 != null) {
            eventMapBuilderNewBuilder.appendParam("visitor_user_id", str3);
        }
        if (anonymousClass1164.LJJIFFI().LIZLLL()) {
            if (!z) {
                str2 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("profile_visitor_empty", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_profile_visitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.profilevisitor.ProfileVisitorFragment", "com.ss.android.ugc.aweme.interaction.profilevisitor.ProfileVisitorFragment", "mobEnterProfileVisitorPage", "(Z)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        InterfaceC1328090kYW interfaceC1328090kYW = this.B;
        if (interfaceC1328090kYW != null) {
            interfaceC1328090kYW.LIZ("fragment_on_create_start", null);
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.e = arguments.getInt("visitor_count");
            this.f = arguments.getInt("profile_visitor_num");
            String string = arguments.getString("enter_from", "profile_visitor_list");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.g = string;
            String string2 = arguments.getString("enter_method", "click");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.h = string2;
            this.z = arguments.getBoolean("profile_visitor_func_off", false);
            this.k = arguments.getString("insert_id");
            this.D = arguments.getString("notice_type");
            this.E = arguments.getString("visitor_user_id");
            this.l = arguments.getString("push_type");
            this.f10952m = arguments.getInt("hts_new_greet_count", 0);
            arguments.getBoolean("has_show_hts_greet_popup", false);
        }
        C19436410uF c19436410uF = this.x;
        String str = this.g;
        c19436410uF.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c19436410uF.y = str;
        InterfaceC1328090kYW interfaceC1328090kYW2 = this.B;
        if (interfaceC1328090kYW2 != null) {
            interfaceC1328090kYW2.LIZ("fragment_on_create_end", null);
        }
        if (!AnonymousClass1164.LIZIZ.LJJIFFI().LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ProfileVisitorFragment checkPermissionInitStatus check not valid uid = ");
            sb.append(AccountProxyService.userService().getCurUserId());
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        }
    }

    public final void wV(View view) {
        UrlModel urlModel;
        User curUser;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r9q);
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        View view2 = this.n;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.q;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        SmartAvatarBorderView smartAvatarBorderView = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zp8);
        if (smartAvatarBorderView != null) {
            smartAvatarBorderView.setBorderWidth(3);
            smartAvatarBorderView.setBorderColor(R.color.BGPrimary);
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null) {
                urlModel = curUser.avatar300x300;
            } else {
                urlModel = null;
            }
            smartAvatarBorderView.LJI(urlModel, smartAvatarBorderView.getMeasuredWidth(), smartAvatarBorderView.getMeasuredHeight(), "ProfileVisitorFragment", true);
        }
        SmartAvatarBorderView smartAvatarBorderView2 = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bc__res_0x7f0a0d60);
        SmartAvatarBorderView smartAvatarBorderView3 = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bf5);
        smartAvatarBorderView3.setBorderColor(R.color.BGPrimary);
        smartAvatarBorderView3.setActualImageResource(R.drawable.__res_0x7f08517e);
        if (smartAvatarBorderView2 != null) {
            smartAvatarBorderView2.setBorderColor(R.color.BGPrimary);
            smartAvatarBorderView2.setBorderWidth(3);
            smartAvatarBorderView2.setActualImageResource(R.drawable.__res_0x7f08517d);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "profile_visitor_list");
        eventMapBuilderNewBuilder.appendParam("profile_visitor_num", this.e);
        eventMapBuilderNewBuilder.appendParam("profile_visitor_status", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_visitor_close_list_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.profilevisitor.ProfileVisitorFragment", "com.ss.android.ugc.aweme.interaction.profilevisitor.ProfileVisitorFragment", "mobSwitchOffViewShow", "()V", "0");
    }

    /* JADX WARN: Type inference failed for: r0v77, types: [X.1CeA, X.1CmQ] */
    @Override // X.InterfaceC2239481CeF
    public final void y51(C2238331CcO profileVisitorCombineRecommendUser) {
        Integer numValueOf;
        Integer numValueOf2;
        ViewGroup.LayoutParams layoutParams;
        List<User> newVisitorList;
        List<User> oldVisitorList;
        List<User> newVisitorList2;
        AppBarLayout.LayoutParams layoutParams2;
        View view;
        Intrinsics.checkNotNullParameter(profileVisitorCombineRecommendUser, "profileVisitorCombineRecommendUser");
        InterfaceC1328090kYW interfaceC1328090kYW = this.B;
        List<User> oldVisitorList2 = null;
        if (interfaceC1328090kYW != null) {
            interfaceC1328090kYW.LIZ("show_list_time_stamp", null);
            interfaceC1328090kYW.LIZIZ();
        }
        ProfileVisitorFirstListResponse profileVisitorFirstListResponse = profileVisitorCombineRecommendUser.LIZ;
        if (profileVisitorFirstListResponse == null) {
            return;
        }
        DmtStatusView dmtStatusView = this.v;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstRequestRefreshListResult newVisitorList: ");
        List<User> newVisitorList3 = profileVisitorFirstListResponse.getNewVisitorList();
        if (newVisitorList3 != null) {
            numValueOf = Integer.valueOf(newVisitorList3.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" oldVisitorList: ");
        List<User> oldVisitorList3 = profileVisitorFirstListResponse.getOldVisitorList();
        if (oldVisitorList3 != null) {
            numValueOf2 = Integer.valueOf(oldVisitorList3.size());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(" hasMoreNew:");
        sb.append(profileVisitorFirstListResponse.getHasMoreNew());
        sb.append(" hasMoreOld:");
        sb.append(profileVisitorFirstListResponse.getHasMoreOld());
        CrashlyticsWrapper.logExcludePoorDevice(3, "ProfileVisitor", StringBuilderCache.release(sb));
        boolean z = false;
        int iIntValue = 0;
        if (!this.r) {
            Integer totalNew = profileVisitorFirstListResponse.getTotalNew();
            if (totalNew != null) {
                iIntValue = totalNew.intValue();
            }
            this.e = iIntValue;
            FV();
        } else {
            View view2 = this.n;
            if (view2 == null || view2.getVisibility() != 0) {
                View view3 = this.f10953t;
                if (view3 == null) {
                    return;
                } else {
                    xV(view3);
                }
            }
            if (!((Boolean) VisitorPageRemovePublishBtnExperiments.LIZ.getValue()).booleanValue() && (view = this.q) != null) {
                UtilityKotlinExtentionsKt.setVisibilityVisible(view);
                zV("show");
            }
            this.j = profileVisitorCombineRecommendUser;
            ProfileVisitorFirstListResponse profileVisitorFirstListResponse2 = profileVisitorCombineRecommendUser.LIZ;
            if (profileVisitorFirstListResponse2 != null) {
                ?? r0 = new C2244551CmQ<C2238341CcP, InterfaceC2239471CeE>() { // from class: X.1CeA
                    @Override // X.C2244551CmQ
                    public final void showLoading() {
                        ((InterfaceC2239471CeE) this.mView).gb0();
                    }

                    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
                    public final void onSuccess() {
                        ProfileVisitorListResponse profileVisitorListResponse;
                        ProfileVisitorListResponse profileVisitorListResponse2;
                        super.onSuccess();
                        T t2 = this.mModel;
                        List<User> visitorList = null;
                        if (((C2238341CcP) t2).c == 0) {
                            InterfaceC2239471CeE interfaceC2239471CeE = (InterfaceC2239471CeE) this.mView;
                            if (t2 != 0 && (profileVisitorListResponse2 = (ProfileVisitorListResponse) t2.getData()) != null) {
                                visitorList = profileVisitorListResponse2.getVisitorList();
                            }
                            T t3 = this.mModel;
                            interfaceC2239471CeE.TP0(((C2238341CcP) t3).e, visitorList, ((ProfileVisitorListResponse) t3.getData()).getVisitorDataMap(), ((C2238341CcP) t3).f);
                            return;
                        }
                        InterfaceC2239471CeE interfaceC2239471CeE2 = (InterfaceC2239471CeE) this.mView;
                        if (t2 != 0 && (profileVisitorListResponse = (ProfileVisitorListResponse) t2.getData()) != null) {
                            visitorList = profileVisitorListResponse.getVisitorList();
                        }
                        T t4 = this.mModel;
                        interfaceC2239471CeE2.R41(visitorList, ((ProfileVisitorListResponse) t4.getData()).getVisitorDataMap(), ((C2238341CcP) t4).e);
                    }

                    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
                    public final void onFailed(Exception exc) {
                        super.onFailed(exc);
                        CrashlyticsWrapper.logExcludePoorDevice(3, "ProfileVisitor", "ProfileVisitorPresenter onFailed()");
                        ((InterfaceC2239471CeE) this.mView).E2();
                    }
                };
                this.c = r0;
                r0.LJJ(this);
                C2239431CeA c2239431CeA = this.c;
                if (c2239431CeA != null) {
                    c2239431CeA.bindModel(new C2238341CcP(profileVisitorFirstListResponse2));
                }
            }
            RecyclerView recyclerView = this.u;
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
            View view4 = this.w;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            View view5 = this.w;
            if (view5 != null) {
                layoutParams = view5.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof AppBarLayout.LayoutParams) && (layoutParams2 = (AppBarLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.setScrollFlags(1);
            }
            RecyclerView recyclerView2 = this.u;
            if (recyclerView2 != null) {
                recyclerView2.setPadding(0, 0, 0, 0);
            }
            RecyclerView recyclerView3 = this.u;
            if (recyclerView3 != null) {
                recyclerView3.setTranslationY(0.0f);
            }
            Collection arrayList = this.x.mItems;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (!arrayList.isEmpty()) {
                List arrayList2 = this.x.mItems;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.clear();
            } else {
                this.x.mItems = new ArrayList();
            }
            this.x.resetLoadMoreState();
            C19436410uF c19436410uF = this.x;
            ProfileVisitorTextSetting.LIZ.getClass();
            String bottomEmptyHint = ProfileVisitorTextSetting.LIZ().getBottomEmptyHint();
            if (bottomEmptyHint == null && (bottomEmptyHint = ProfileVisitorTextSetting.LIZIZ.getBottomEmptyHint()) == null) {
                bottomEmptyHint = "";
            }
            c19436410uF.LLLLLIL(bottomEmptyHint);
            this.x.setShowFooter(true);
            switch (C2238401CcV.LIZ[profileVisitorCombineRecommendUser.LIZ().ordinal()]) {
                case 1:
                    yl();
                    break;
                case 2:
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "profile_visitor_list");
                    eventMapBuilderNewBuilder.appendParam("profile_visitor_status", ProfileManager.VERSION);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_visitor_open_empty_list_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.profilevisitor.ProfileVisitorFragment", "com.ss.android.ugc.aweme.interaction.profilevisitor.ProfileVisitorFragment", "mobProfileVisitorOpenEmptyShow", "()V", "0");
                    View view6 = this.n;
                    if (view6 != null) {
                        ViewExtensionsKt.makeGone(view6);
                    }
                    DmtStatusView dmtStatusView2 = this.v;
                    if (dmtStatusView2 != null) {
                        ViewExtensionsKt.LJIIIIZZ(dmtStatusView2);
                    }
                    DmtStatusView dmtStatusView3 = this.v;
                    if (dmtStatusView3 != null) {
                        dmtStatusView3.showEmpty(false);
                        break;
                    }
                    break;
                case 3:
                    uV(profileVisitorCombineRecommendUser);
                    this.x.LLLLLLLLLL();
                    break;
                case 4:
                    uV(profileVisitorCombineRecommendUser);
                    break;
                case 5:
                case 6:
                    uV(profileVisitorCombineRecommendUser);
                    this.x.LLLLLLLLLL();
                    break;
                case 7:
                case 8:
                    uV(profileVisitorCombineRecommendUser);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            this.x.notifyDataSetChanged();
            if (profileVisitorCombineRecommendUser.LIZIZ()) {
                View view7 = this.w;
                if (view7 != null) {
                    view7.setVisibility(0);
                }
            } else {
                View view8 = this.w;
                if (view8 != null) {
                    view8.setVisibility(8);
                }
            }
            if (profileVisitorCombineRecommendUser.LIZ() == CombineStatus.VISITOR_EMPTY_RECOMMEND_EMPTY) {
                z = true;
            }
            BV(z);
            ProfileVisitorFirstListResponse profileVisitorFirstListResponse3 = profileVisitorCombineRecommendUser.LIZ;
            if (profileVisitorFirstListResponse3 != null) {
                newVisitorList = profileVisitorFirstListResponse3.getNewVisitorList();
            } else {
                newVisitorList = null;
            }
            vV(newVisitorList);
            ProfileVisitorFirstListResponse profileVisitorFirstListResponse4 = profileVisitorCombineRecommendUser.LIZ;
            if (profileVisitorFirstListResponse4 != null) {
                oldVisitorList = profileVisitorFirstListResponse4.getOldVisitorList();
            } else {
                oldVisitorList = null;
            }
            vV(oldVisitorList);
            ProfileVisitorFirstListResponse profileVisitorFirstListResponse5 = profileVisitorCombineRecommendUser.LIZ;
            if (profileVisitorFirstListResponse5 != null) {
                newVisitorList2 = profileVisitorFirstListResponse5.getNewVisitorList();
            } else {
                newVisitorList2 = null;
            }
            CV(newVisitorList2);
            ProfileVisitorFirstListResponse profileVisitorFirstListResponse6 = profileVisitorCombineRecommendUser.LIZ;
            if (profileVisitorFirstListResponse6 != null) {
                oldVisitorList2 = profileVisitorFirstListResponse6.getOldVisitorList();
            }
            CV(oldVisitorList2);
        }
        GV();
    }

    public final void AV(String str, boolean z) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (z) {
            str2 = "turn_on";
        } else {
            str2 = "turn_off";
        }
        eventMapBuilderNewBuilder.appendParam("action_type", str2);
        eventMapBuilderNewBuilder.appendParam("previous_page", this.g);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_profile_visitor_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.profilevisitor.ProfileVisitorFragment", "com.ss.android.ugc.aweme.interaction.profilevisitor.ProfileVisitorFragment", "mobChangeProfileVisitorStatus", "(ZLjava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC1328090kYW interfaceC1328090kYW = this.B;
        if (interfaceC1328090kYW != null) {
            interfaceC1328090kYW.LIZ("fragment_on_view_created_start", null);
        }
        super.onViewCreated(view, bundle);
        this.f10953t = view;
        initView();
        if (this.r) {
            initEvent();
        }
        ((LiveData) this.F.getValue()).observe(getViewLifecycleOwner(), new C1310604xp(new ALambdaS932S0100000_48(this, 241)));
        InterfaceC1328090kYW interfaceC1328090kYW2 = this.B;
        if (interfaceC1328090kYW2 != null) {
            interfaceC1328090kYW2.LIZ("fragment_on_view_created_end", null);
        }
    }

    @Override // X.InterfaceC2239471CeE
    public final void R41(List list, Map map, boolean z) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadMoreOldListResult data: ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" hasMore: ");
        sb.append(z);
        CrashlyticsWrapper.logExcludePoorDevice(3, "ProfileVisitor", StringBuilderCache.release(sb));
        this.x.LLLLZIL(list, map, false);
        this.x.resetLoadMoreState();
        vV(list);
        CV(list);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        InterfaceC1328090kYW interfaceC1328090kYW = this.B;
        if (interfaceC1328090kYW != null) {
            interfaceC1328090kYW.LIZ("fragment_on_create_view_start", null);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ac7, viewGroup, false);
        InterfaceC1328090kYW interfaceC1328090kYW2 = this.B;
        if (interfaceC1328090kYW2 != null) {
            interfaceC1328090kYW2.LIZ("fragment_on_create_view_end", null);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1CeB, X.1CmQ] */
    public static void EV(ProfileVisitorFragment profileVisitorFragment, Integer num, boolean z, int i) {
        if ((i & 1) != 0) {
            num = 0;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        profileVisitorFragment.getClass();
        ?? r2 = new C2244551CmQ<C2238321CcN, InterfaceC2239481CeF>() { // from class: X.1CeB
            @Override // X.C2244551CmQ
            public final void showLoading() {
                super.showLoading();
                CrashlyticsWrapper.logExcludePoorDevice(3, "ProfileVisitor", "ProfileVisitorFirstRequestPresenter onFailed()");
                ((InterfaceC2239481CeF) this.mView).GU0();
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                super.onSuccess();
                T t2 = this.mModel;
                if (t2 != 0 && t2.getData() != null) {
                    if (((C2238331CcO) this.mModel.getData()).LIZ() == CombineStatus.VISITOR_FAILED) {
                        ((InterfaceC2239481CeF) this.mView).yl();
                        return;
                    }
                    InterfaceC2239481CeF interfaceC2239481CeF = (InterfaceC2239481CeF) this.mView;
                    Object data = this.mModel.getData();
                    Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                    interfaceC2239481CeF.y51((C2238331CcO) data);
                }
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                super.onFailed(exc);
                CrashlyticsWrapper.logExcludePoorDevice(3, "ProfileVisitor", "ProfileVisitorFirstRequestPresenter onFailed()");
                ((InterfaceC2239481CeF) this.mView).yl();
            }
        };
        profileVisitorFragment.d = r2;
        C2238321CcN c2238321CcN = new C2238321CcN();
        c2238321CcN.c = profileVisitorFragment.B;
        r2.bindModel(c2238321CcN);
        if (z) {
            C2239441CeB c2239441CeB = profileVisitorFragment.d;
            if (c2239441CeB != null) {
                c2239441CeB.LJJ((InterfaceC2239708jI) profileVisitorFragment.H.getValue());
            }
        } else {
            C2239441CeB c2239441CeB2 = profileVisitorFragment.d;
            if (c2239441CeB2 != null) {
                c2239441CeB2.LJJ(profileVisitorFragment);
            }
        }
        C2239441CeB c2239441CeB3 = profileVisitorFragment.d;
        if (c2239441CeB3 != null) {
            String str = profileVisitorFragment.k;
            ((C2238321CcN) c2239441CeB3.mModel).LJIILIIL(num, Integer.valueOf(profileVisitorFragment.f), str);
            c2239441CeB3.showLoading();
        }
    }

    @Override // X.InterfaceC2239471CeE
    public final void TP0(boolean z, List list, Map map, int i) {
        Integer numValueOf;
        List<User> oldVisitorList;
        List<User> oldVisitorList2;
        ProfileVisitorFirstListResponse profileVisitorFirstListResponse;
        ProfileVisitorFirstListResponse profileVisitorFirstListResponse2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadMoreNewListResult data: ");
        Map<String, C2008207n3> map2 = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" hasMore:");
        sb.append(z);
        sb.append(" filterCount:");
        sb.append(i);
        CrashlyticsWrapper.logExcludePoorDevice(3, "ProfileVisitor", StringBuilderCache.release(sb));
        this.x.LLLLZIL(list, map, true);
        this.x.resetLoadMoreState();
        if (!z) {
            C19436410uF c19436410uF = this.x;
            C2238331CcO c2238331CcO = this.j;
            if (c2238331CcO != null && (profileVisitorFirstListResponse2 = c2238331CcO.LIZ) != null) {
                oldVisitorList = profileVisitorFirstListResponse2.getOldVisitorList();
            } else {
                oldVisitorList = null;
            }
            c19436410uF.getClass();
            ArrayList arrayList = new ArrayList();
            if (oldVisitorList != null) {
                for (User user : oldVisitorList) {
                    if (!CollectionsKt___CollectionsKt.contains(c19436410uF.z, user.getUid())) {
                        arrayList.add(user);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                C19436410uF c19436410uF2 = this.x;
                C2238331CcO c2238331CcO2 = this.j;
                if (c2238331CcO2 != null && (profileVisitorFirstListResponse = c2238331CcO2.LIZ) != null) {
                    oldVisitorList2 = profileVisitorFirstListResponse.getOldVisitorList();
                } else {
                    oldVisitorList2 = null;
                }
                C2238331CcO c2238331CcO3 = this.j;
                if (c2238331CcO3 != null) {
                    map2 = c2238331CcO3.LIZJ;
                }
                c19436410uF2.LLLLZIL(oldVisitorList2, map2, false);
            }
        }
        vV(list);
        CV(list);
    }
}
