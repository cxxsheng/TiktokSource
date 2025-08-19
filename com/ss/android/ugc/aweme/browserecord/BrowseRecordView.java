package com.ss.android.ugc.aweme.browserecord;

import X.AbstractC550300LbN;
import X.AnonymousClass1164;
import X.C03G9;
import X.C03WM;
import X.C05CB;
import X.C098S;
import X.C0G0D;
import X.C0XZE;
import X.C114A;
import X.C114B;
import X.C1318760kJT;
import X.C14HE;
import X.C154100bg;
import X.C1655810t56;
import X.C19362310iI;
import X.C19452010wl;
import X.C19512111Fk;
import X.C19895612m7;
import X.C1HGI;
import X.C21629419e5;
import X.C21629519e6;
import X.C2236241CXr;
import X.C2264141Dcv;
import X.C2264171Dcy;
import X.C2264311DdC;
import X.C2319041FjH;
import X.C2396821IlR;
import X.C318780CUv;
import X.C407650Frs;
import X.C415090G9g;
import X.C547910LUc;
import X.C920003bv;
import X.InterfaceC1036180cxh;
import X.InterfaceC1053180dP7;
import X.InterfaceC1383690m0C;
import X.InterfaceC1402090mTs;
import X.InterfaceC2264241Dd5;
import X.InterfaceC550250LbI;
import Y.AConsumerS128S0100000_41;
import Y.AObjectS151S0100000_13;
import Y.AObjectS157S0100000_19;
import Y.AObjectS183S0100000_48;
import Y.AObserverS249S0100000_19;
import Y.ATListenerS652S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.OneShotPreDrawListener;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.textswitcher.DuxTextSwitcher;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.event.CommentPageStateEvent;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.BroseRecordBottomAlphaAnimatorSetting;
import com.ss.android.ugc.aweme.experiment.BrowseNoneEntranceSetting;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.CommentBrowseRecordListParams;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.ui.GroupedAvatars;
import com.ss.android.ugc.aweme.interaction.api.barrage.BarrageAndBottomBarAdaptLargeFontExp;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.event.WeakPostRefreshType;
import com.ss.android.ugc.aweme.profile.interfaces.WeakItemDataType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.videoanalyzeentrance.PostReachModuleManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.BottomToolBar;
import com.ss.ugc.aweme.CoverTopLeftCorner;
import com.ss.ugc.aweme.CreatorDiagnoseSturct;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class BrowseRecordView extends AbstractC550300LbN implements C114B, View.OnClickListener {
    public TextView A;
    public View B;
    public View C;
    public View D;
    public View E;
    public RelativeLayout F;
    public RelativeLayout G;
    public GroupedAvatars H;
    public final Lazy H0;
    public ImageView I;

    /* renamed from: J, reason: collision with root package name */
    public TextView f8768J;
    public DuxImageView K;
    public SmartImageView L;
    public final long L0;
    public TextView M;
    public DuxImageView N;

    /* renamed from: O, reason: collision with root package name */
    public FrameLayout f8769O;
    public View P;
    public ViewPropertyAnimator P0;
    public Integer Q;
    public final PostReachModuleManager R;
    public ToolbarRecordState S;
    public ToolbarShowState T;
    public String U;
    public final int V;
    public ViewPropertyAnimator V0;
    public Long W;

    /* renamed from: X, reason: collision with root package name */
    public BrowseState f8770X;

    /* renamed from: Y, reason: collision with root package name */
    public String f8771Y;
    public boolean Z;
    public Disposable b1;
    public final AccelerateDecelerateInterpolator g1;
    public boolean p1;
    public GroupedAvatars q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f8772t;
    public TextView u;
    public String u1;
    public DuxTextSwitcher v;
    public boolean v1;
    public TextView w;
    public TextView x;
    public boolean x1;
    public TextView y;
    public boolean y1;
    public TextView z;

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.C114B
    public final void onLoadMoreFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.C114B
    public final void onLoadingMore() {
    }

    @Override // X.C114B
    public final void setBrowseRecordListListener(C114A c114a) {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class BrowseState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BrowseState[] $VALUES;
        public static final BrowseState DISABLE;
        public static final BrowseState ENABLE;

        public static EnumEntries<BrowseState> getEntries() {
            return $ENTRIES;
        }

        public static BrowseState[] values() {
            return (BrowseState[]) $VALUES.clone();
        }

        static {
            BrowseState browseState = new BrowseState("ENABLE", 0);
            ENABLE = browseState;
            BrowseState browseState2 = new BrowseState("DISABLE", 1);
            DISABLE = browseState2;
            BrowseState[] browseStateArr = {browseState, browseState2};
            $VALUES = browseStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(browseStateArr);
        }

        public static BrowseState valueOf(String str) {
            return (BrowseState) Enum.valueOf(BrowseState.class, str);
        }

        public BrowseState(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ToolbarRecordState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ToolbarRecordState[] $VALUES;
        public static final ToolbarRecordState DISABLE;
        public static final ToolbarRecordState ENABLE;

        public static EnumEntries<ToolbarRecordState> getEntries() {
            return $ENTRIES;
        }

        public static ToolbarRecordState[] values() {
            return (ToolbarRecordState[]) $VALUES.clone();
        }

        public final String isOverdue() {
            if (this == DISABLE) {
                return "more_than_30days";
            }
            return "";
        }

        static {
            ToolbarRecordState toolbarRecordState = new ToolbarRecordState("ENABLE", 0);
            ENABLE = toolbarRecordState;
            ToolbarRecordState toolbarRecordState2 = new ToolbarRecordState("DISABLE", 1);
            DISABLE = toolbarRecordState2;
            ToolbarRecordState[] toolbarRecordStateArr = {toolbarRecordState, toolbarRecordState2};
            $VALUES = toolbarRecordStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(toolbarRecordStateArr);
        }

        public static ToolbarRecordState valueOf(String str) {
            return (ToolbarRecordState) Enum.valueOf(ToolbarRecordState.class, str);
        }

        public ToolbarRecordState(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ToolbarShowState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ToolbarShowState[] $VALUES;
        public static final ToolbarShowState HIDE_ALL;
        public static final ToolbarShowState SHOW_ALL;
        public static final ToolbarShowState SHOW_BROWSE_COUNT_ONLY;
        public static final ToolbarShowState SHOW_POST_REACH_MODULE_ONLY;

        public static EnumEntries<ToolbarShowState> getEntries() {
            return $ENTRIES;
        }

        public static ToolbarShowState[] values() {
            return (ToolbarShowState[]) $VALUES.clone();
        }

        public final boolean isShowBrowseCount() {
            if (this != SHOW_ALL && this != SHOW_BROWSE_COUNT_ONLY) {
                return false;
            }
            return true;
        }

        static {
            ToolbarShowState toolbarShowState = new ToolbarShowState("SHOW_ALL", 0);
            SHOW_ALL = toolbarShowState;
            ToolbarShowState toolbarShowState2 = new ToolbarShowState("SHOW_BROWSE_COUNT_ONLY", 1);
            SHOW_BROWSE_COUNT_ONLY = toolbarShowState2;
            ToolbarShowState toolbarShowState3 = new ToolbarShowState("SHOW_POST_REACH_MODULE_ONLY", 2);
            SHOW_POST_REACH_MODULE_ONLY = toolbarShowState3;
            ToolbarShowState toolbarShowState4 = new ToolbarShowState("HIDE_ALL", 3);
            HIDE_ALL = toolbarShowState4;
            ToolbarShowState[] toolbarShowStateArr = {toolbarShowState, toolbarShowState2, toolbarShowState3, toolbarShowState4};
            $VALUES = toolbarShowStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(toolbarShowStateArr);
        }

        public static ToolbarShowState valueOf(String str) {
            return (ToolbarShowState) Enum.valueOf(ToolbarShowState.class, str);
        }

        public ToolbarShowState(String str, int i) {
        }
    }

    @Override // X.AbstractC550300LbN
    public final boolean LJIIZILJ() {
        return !((Boolean) BroseRecordBottomAlphaAnimatorSetting.LIZ.getValue()).booleanValue();
    }

    public final String LJJIJIIJI() {
        String eventType;
        FeedParam feedParam = this.o;
        if (feedParam == null || (eventType = feedParam.getEventType()) == null) {
            return "";
        }
        return eventType;
    }

    public final InterfaceC1402090mTs LJJIJIIJIL() {
        return (InterfaceC1402090mTs) this.H0.getValue();
    }

    public final boolean LJJJ() {
        if (!LJJJJ()) {
            boolean z = C2236241CXr.LIZ;
            if (C2236241CXr.LIZIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJIJL() {
        FrameLayout frameLayout;
        if (this.S == ToolbarRecordState.ENABLE && (frameLayout = this.f8769O) != null) {
            ViewExtensionsKt.makeGone(frameLayout);
        }
        SmartImageView smartImageView = this.L;
        if (smartImageView != null) {
            ViewExtensionsKt.makeGone(smartImageView);
        }
        TextView textView = this.M;
        if (textView != null) {
            ViewExtensionFunctionsKt.setMargin(textView, 0, 0, 0, 0);
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
        FragmentActivity fragmentActivityLJIILIIL;
        FragmentManager supportFragmentManager;
        PostReachModuleManager postReachModuleManager = this.R;
        if (postReachModuleManager != null) {
            postReachModuleManager.LJII();
        }
        EventBusWrapper.unregister(this);
        PostReachModuleManager postReachModuleManager2 = this.R;
        if (postReachModuleManager2 != null) {
            postReachModuleManager2.LIZIZ = null;
        }
        Disposable disposable = this.b1;
        if (disposable != null) {
            disposable.dispose();
        }
        FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = this.l;
        if (fragmentLifecycleCallbacks != null && (fragmentActivityLJIILIIL = LJIILIIL(this.d)) != null && (supportFragmentManager = fragmentActivityLJIILIIL.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks(fragmentLifecycleCallbacks);
        }
    }

    public final void LJJIII() {
        ViewPropertyAnimator viewPropertyAnimator = this.V0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.P0;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
        }
        ViewPropertyAnimator duration = LJIILJJIL().animate().setInterpolator(this.g1).alpha(1.0f).setDuration(150L);
        this.V0 = duration;
        if (duration != null) {
            duration.start();
        }
    }

    public final boolean LJJJJ() {
        if (ABManager.getInstance().getBooleanValue(true, "story_24_detail_bottom_bar_ui_opt", 31744, false)) {
            if (C21629519e6.LJJJZ(this.a) || C21629519e6.LJIJI(this.a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJJJIZL() {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout frameLayout = this.f8769O;
        if (frameLayout != null) {
            ViewExtensionsKt.LJIIIIZZ(frameLayout);
        }
        SmartImageView smartImageView = this.L;
        if (smartImageView != null) {
            ViewExtensionsKt.LJIIIIZZ(smartImageView);
        }
        TextView textView = this.M;
        if (textView != null) {
            ViewExtensionFunctionsKt.setMargin(textView, (int) UtilityKotlinExtentionsKt.getDp(4), 0, 0, 0);
        }
        GroupedAvatars groupedAvatars = this.H;
        if (groupedAvatars != null && (layoutParams = groupedAvatars.getLayoutParams()) != null) {
            layoutParams.width = -2;
            GroupedAvatars groupedAvatars2 = this.H;
            if (groupedAvatars2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(groupedAvatars2, layoutParams);
            }
        }
    }

    public final void LJJJJL() {
        String eventType;
        FeedParam feedParam = this.o;
        boolean z = false;
        if (feedParam != null && feedParam.isMyProfile()) {
            z = true;
        }
        View view = null;
        if (z) {
            FeedParam feedParam2 = this.o;
            if (feedParam2 != null) {
                eventType = feedParam2.getEventType();
            } else {
                eventType = null;
            }
            Intrinsics.areEqual(eventType, "privacy_album");
        }
        View view2 = this.B;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMore");
        } else {
            view = view2;
        }
        view.setVisibility(8);
    }

    @Override // X.C114B
    public final void onLoading() {
        long j;
        LJJIJIIJIL().ZA();
        if (LJIIZILJ()) {
            boolean z = this.f1653m;
            ViewPropertyAnimator viewPropertyAnimator = this.V0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimator2 = this.P0;
            if (viewPropertyAnimator2 != null) {
                viewPropertyAnimator2.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimatorAlpha = LJIILJJIL().animate().setInterpolator(this.g1).alpha(0.0f);
            if (z) {
                j = 0;
            } else {
                j = 150;
            }
            ViewPropertyAnimator duration = viewPropertyAnimatorAlpha.setDuration(j);
            this.P0 = duration;
            if (duration != null) {
                duration.start();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL() {
        /*
            r7 = this;
            android.widget.RelativeLayout r0 = r7.G
            r6 = 0
            if (r0 == 0) goto L14
            boolean r0 = com.bytedance.dux.tools.ViewExtensionsKt.isVisibile(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        Ld:
            boolean r0 = X.C098S.LIZ(r0)
            if (r0 == 0) goto L16
            return
        L14:
            r0 = r6
            goto Ld
        L16:
            android.widget.TextView r3 = r7.M
            if (r3 == 0) goto L93
            com.ss.android.ugc.aweme.profile.IProfileService r0 = com.ss.android.ugc.aweme.profile.ProfileServiceImpl.LIZ()
            X.0XZE r1 = r0.getProfileLargeFontModeUtil()
            android.text.TextPaint r2 = r3.getPaint()
            java.lang.CharSequence r0 = r3.getText()
            java.lang.String r0 = r0.toString()
            float r5 = r2.measureText(r0)
            android.widget.RelativeLayout r0 = r7.G
            r2 = 0
            if (r0 == 0) goto L98
            int r0 = r0.getWidth()
            if (r0 != 0) goto L98
            int[] r0 = r7.LJJIIZI()
            java.lang.Integer r0 = kotlin.collections.ArraysKt.getOrNull(r0, r2)
            if (r0 == 0) goto La1
            int r3 = r0.intValue()
        L4b:
            android.widget.RelativeLayout r0 = r7.G
            if (r0 == 0) goto L96
            int r4 = r0.getPaddingStart()
        L53:
            android.widget.RelativeLayout r0 = r7.G
            if (r0 == 0) goto L5b
            int r2 = r0.getPaddingEnd()
        L5b:
            int r4 = r4 + r2
            r0 = 16
            int r0 = r1.LJ(r0)
            float r2 = (float) r0
            r0 = 4
            float r0 = com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt.getDp(r0)
            float r2 = r2 + r0
            com.bytedance.dux.image.DuxImageView r0 = r7.N
            if (r0 == 0) goto L75
            boolean r0 = com.bytedance.dux.tools.ViewExtensionsKt.isVisibile(r0)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
        L75:
            boolean r0 = X.C098S.LIZIZ(r6)
            if (r0 == 0) goto L94
            r0 = 12
            int r0 = r1.LJ(r0)
            float r1 = (float) r0
            r0 = 2
            float r0 = com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt.getDp(r0)
            float r1 = r1 + r0
        L88:
            float r1 = r1 + r5
            float r1 = r1 + r2
            int r3 = r3 - r4
            float r0 = (float) r3
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L93
            r7.LJJIJL()
        L93:
            return
        L94:
            r1 = 0
            goto L88
        L96:
            r4 = 0
            goto L53
        L98:
            android.widget.RelativeLayout r0 = r7.G
            if (r0 == 0) goto La1
            int r3 = r0.getWidth()
            goto L4b
        La1:
            r3 = 0
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.browserecord.BrowseRecordView.LJJIIJZLJL():void");
    }

    public final int[] LJJIIZI() {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        int marginStart;
        View view = this.E;
        if (view != null) {
            Integer numValueOf = Integer.valueOf(view.getWidth());
            if (numValueOf.intValue() > 0) {
                Integer numValueOf2 = null;
                if (1 != 0) {
                    int iIntValue = numValueOf.intValue();
                    RelativeLayout relativeLayout = this.F;
                    if (relativeLayout != null) {
                        boolValueOf = Boolean.valueOf(ViewExtensionsKt.isVisibile(relativeLayout));
                    } else {
                        boolValueOf = null;
                    }
                    boolean zLIZIZ = C098S.LIZIZ(boolValueOf);
                    RelativeLayout relativeLayout2 = this.G;
                    if (relativeLayout2 != null) {
                        boolValueOf2 = Boolean.valueOf(ViewExtensionsKt.isVisibile(relativeLayout2));
                    } else {
                        boolValueOf2 = null;
                    }
                    boolean zLIZIZ2 = C098S.LIZIZ(boolValueOf2);
                    if (zLIZIZ) {
                        if (zLIZIZ2) {
                            RelativeLayout relativeLayout3 = this.G;
                            if (relativeLayout3 != null) {
                                ViewGroup.LayoutParams layoutParams = relativeLayout3.getLayoutParams();
                                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                    marginStart = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams);
                                } else {
                                    marginStart = 0;
                                }
                                numValueOf2 = Integer.valueOf(marginStart);
                            }
                            int iLJI = (iIntValue - C0G0D.LJI(numValueOf2)) / 2;
                            return new int[]{iLJI, iLJI};
                        }
                        return new int[]{iIntValue, 0};
                    }
                    if (zLIZIZ2) {
                        return new int[]{0, iIntValue};
                    }
                    return new int[]{0, 0};
                }
            }
        }
        return new int[]{0, 0};
    }

    public final void LJJJJLI() {
        SocialFamiliarSettingData socialFamiliarSettingData;
        GroupedAvatars groupedAvatars;
        Activity activity;
        float f;
        if (!this.y1) {
            MomentService momentService = MomentService.INSTANCE;
            if (momentService.LJIIL()) {
                CommentService.LIZ.getClass();
                if (CommentServiceImpl.LLLL().LLJZ(this.d) || (socialFamiliarSettingData = C2264311DdC.LIZIZ.LJIIJJI().get()) == null || !Intrinsics.areEqual(socialFamiliarSettingData.isStoryVisitListBubbleShown(), Boolean.FALSE) || !C21629519e6.LJJJZ(this.a) || (groupedAvatars = this.H) == null) {
                    return;
                }
                Context context = this.d;
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    String strLJJJJJ = momentService.LJJJJJ();
                    DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                    builder.setUseDefaultView(true);
                    builder.setAutoDismissDelayMillis(5000L);
                    builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.BGReverse));
                    builder.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.TextReverse);
                    builder.setNeedArrow(true);
                    builder.setBubbleText(strLJJJJJ);
                    builder.setTextSize(14.0f);
                    builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.1Dd7
                        @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                        public final void clickBubble() {
                            this.LIZ.LJJJJI();
                        }
                    });
                    InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: com.ss.android.ugc.aweme.browserecord.BrowseRecordView$tryToShowStoryPermissionGuideBubble$2
                        @Override // X.InterfaceC1036180cxh
                        public final void bubbleShow() {
                            TrackerAttributionWrapper.LIZLLL("story_visit_history_guide_show", "com.ss.android.ugc.aweme.browserecord.BrowseRecordView", "com.ss.android.ugc.aweme.browserecord.BrowseRecordView$tryToShowStoryPermissionGuideBubble$2", "bubbleShow", "()V", "0");
                            C2264311DdC.LIZIZ.LJIIJJI().LIZIZ(AFLambdaS396S0000000_38.get$arr$(114));
                            C19362310iI.LIZIZ.LJIILL().LIZ(new C03WM(34, null)).subscribe();
                        }
                    };
                    builder.getClass();
                    builder.LJIJJLI = interfaceC1036180cxh;
                    DuxPopover duxPopoverBuild = builder.build();
                    duxPopoverBuild.setEnableAutoDismiss(true);
                    Rect rect = new Rect();
                    duxPopoverBuild.LJII(groupedAvatars, 48, true, rect);
                    float dp = UtilityKotlinExtentionsKt.getDp(8) - DuxPopoverLayout.C;
                    float f2 = rect.left;
                    if (f2 < dp) {
                        f = dp - f2;
                    } else {
                        f = 0.0f;
                    }
                    this.y1 = true;
                    duxPopoverBuild.show(groupedAvatars, 48, true, -f, (int) f, -((int) UtilityKotlinExtentionsKt.getDp(6)));
                }
            }
        }
    }

    public final void LJJJJI() {
        String str;
        Aweme aweme;
        AwemeStatistics statistics;
        ICommentListPageContainer iCommentListPageContainer;
        Integer numValueOf;
        String str2;
        if (this.a == null) {
            return;
        }
        if (C2319041FjH.LIZIZ.LJIIJ() && this.x1) {
            return;
        }
        if (LJJIJIIJIL().jr()) {
            str = "expire";
        } else if (LJJIJIIJIL().s2() && (aweme = this.a) != null && (statistics = aweme.getStatistics()) != null && statistics.getPlayCount() > 0) {
            str = "no_visible_viewer";
        } else if (LJJIJIIJIL().isEnabled()) {
            str = "with_viewer";
        } else {
            str = "no_viewer";
        }
        this.f8771Y = str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIJIIJI());
        eventMapBuilderNewBuilder.appendParam("status", this.f8771Y);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_video_play_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.browserecord.BrowseRecordView", "com.ss.android.ugc.aweme.browserecord.BrowseRecordView", "mobBrowseRecodeClick", "()V", "0");
        if (!LJJIJIIJIL().isLoading() && !LJJIJIIJIL().s2()) {
            if (LJJIJIIJIL().jr()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onBrowseRecordClick() mViewModel.isExpired(): ");
                sb.append(LJJIJIIJIL().jr());
                LJJJIL(StringBuilderCache.release(sb));
                Aweme mAweme = this.a;
                Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
                if (LJJIZ(mAweme)) {
                    str2 = String.format(BrandService.INSTANCE.getString(R.string.__res_0x7f116279), Arrays.copyOf(new Object[]{30L}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                } else {
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11b791);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    str2 = String.format(string, Arrays.copyOf(new Object[]{30L}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                }
                Context applicationContext = this.d;
                if (applicationContext == null) {
                    applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                }
                DmtToast.makeNeutralToast(applicationContext, str2).show();
                return;
            }
            if (this.S == ToolbarRecordState.DISABLE) {
                Context context = this.d;
                if (context == null) {
                    return;
                }
                String string2 = context.getString(R.string.__res_0x7f112419);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str3 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(this.V)}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                DuxToast.showText(context, str3);
                return;
            }
            if (C2396821IlR.LIZIZ.LJIIIZ()) {
                ActivityResultCaller activityResultCallerLJIIL = IPadMultiScreenDelegate.INSTANCE.LJIIL(LJIILIIL(this.d));
                if ((activityResultCallerLJIIL instanceof ICommentListPageContainer) && (iCommentListPageContainer = (ICommentListPageContainer) activityResultCallerLJIIL) != null) {
                    CommentService.LIZ.getClass();
                    InterfaceC1053180dP7 interfaceC1053180dP7 = (InterfaceC1053180dP7) CommentServiceImpl.LLLL().LLLILZJ(InterfaceC1053180dP7.class, iCommentListPageContainer.Ry());
                    if (interfaceC1053180dP7 != null && (numValueOf = Integer.valueOf(interfaceC1053180dP7.Hg())) != null && numValueOf.intValue() == 3) {
                        CommentService.LIZ.getClass();
                        CommentServiceImpl.LLLL().LJJLL(this.d);
                        return;
                    }
                }
            }
            C21629419e5 c21629419e5 = new C21629419e5(54, new CommentBrowseRecordListParams(this.a, this.f8771Y, null));
            c21629419e5.LJIIL = "click_comment_icon";
            this.i.onInternalEvent(c21629419e5);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onBrowseRecordClick() mViewModel.isLoading():");
        sb2.append(LJJIJIIJIL().isLoading());
        sb2.append(" mViewModel.isDisabled():");
        sb2.append(LJJIJIIJIL().s2());
        LJJJIL(StringBuilderCache.release(sb2));
    }

    public final void LJJJIL(String str) {
        CrashlyticsWrapper.log(3, "BrowseRecordView", str);
    }

    public static boolean LJJIL(Aweme aweme) {
        if (C21629519e6.LJJJJLL(aweme) && C21629519e6.LJIJI(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LJJIZ(Aweme aweme) {
        if (C21629519e6.LJJJJLL(aweme) && C21629519e6.LJJJZ(aweme)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJJLI(int i) {
        this.n = i;
        this.v1 = true;
        PostReachModuleManager postReachModuleManager = this.R;
        if (postReachModuleManager != null) {
            postReachModuleManager.LJII();
        }
    }

    public final long LJJIIZ(String str) {
        Long lQ91 = LJJIJIIJIL().q91(str);
        if (lQ91 != null) {
            return lQ91.longValue();
        }
        return 0L;
    }

    public final String LJJIJIL(Aweme aweme) {
        String typeDesc;
        if (this.T == ToolbarShowState.SHOW_BROWSE_COUNT_ONLY) {
            return "only_play_data";
        }
        Set<String> set = PostReachModuleManager.LJ;
        BottomToolBar bottomToolBarLIZ = C2264171Dcy.LIZ(aweme, this.i);
        if (bottomToolBarLIZ != null && (typeDesc = bottomToolBarLIZ.getTypeDesc()) != null) {
            return typeDesc;
        }
        return "";
    }

    public final boolean LJJJI(String str) {
        if (str != null && str.length() != 0 && StringsKt__StringNumberConversionsKt.toLongOrNull(str) != null && str.length() > 3) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJII(view, this);
        } else {
            OperateMonitor.onClick(view, BrowseRecordView.class.getName());
            LJJII(view, this);
        }
    }

    @Subscribe
    public final void onCommentPageStateEvent(CommentPageStateEvent event) {
        GroupedAvatars groupedAvatars;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f8770X == BrowseState.ENABLE && event.LIZ == 12 && event.LIZIZ == this.d.hashCode() && (groupedAvatars = this.H) != null) {
            TimonTransmit.android_view_View_postDelayed(groupedAvatars, new Runnable() { // from class: X.1Dd2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJJJLI();
                }
            }, 300L);
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        long playCount;
        String aid;
        AwemeStatistics statistics;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i == 13 || i == 14) {
            Aweme aweme = this.a;
            if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                playCount = statistics.getPlayCount();
            } else {
                playCount = 0;
            }
            Aweme aweme2 = this.a;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            LJJJJZI(playCount, LJJIIZ(aid));
        }
    }

    @Override // X.C114B
    public final void onRefreshFailed(Throwable throwable) {
        long playCount;
        long playCount2;
        String aid;
        AwemeStatistics statistics;
        AwemeStatistics statistics2;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (this.f1653m) {
            this.f1653m = false;
        }
        LJIILL().setAlpha(1.0f);
        LJIILJJIL().setAlpha(1.0f);
        LJJJIL("onRefreshFailed()");
        LJJIJIIJIL().FZ();
        this.Z = true;
        Aweme aweme = this.a;
        if (aweme != null && (statistics2 = aweme.getStatistics()) != null) {
            playCount = statistics2.getPlayCount();
        } else {
            playCount = 0;
        }
        LJJIFFI(this, playCount, false, false, false, 0L, 14);
        Aweme aweme2 = this.a;
        if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
            playCount2 = statistics.getPlayCount();
        } else {
            playCount2 = 0;
        }
        Aweme aweme3 = this.a;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        LJJJJZI(playCount2, LJJIIZ(aid));
        if (LJIIZILJ()) {
            LJJIII();
        }
    }

    @Subscribe
    public final void onVideoAnalyzeContainerDisplayEvent(C318780CUv event) throws JSONException {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, this.a.getAid())) {
            String aid = null;
            if (this.S != ToolbarRecordState.ENABLE) {
                PostReachModuleManager postReachModuleManager = this.R;
                if (postReachModuleManager != null) {
                    Aweme aweme = this.a;
                    Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
                    boolValueOf = Boolean.valueOf(postReachModuleManager.LIZLLL(aweme));
                } else {
                    boolValueOf = null;
                }
                if (!C098S.LIZIZ(boolValueOf)) {
                    return;
                }
            }
            PostReachModuleManager postReachModuleManager2 = this.R;
            if (postReachModuleManager2 != null) {
                FragmentActivity fragmentActivityLJIILIIL = LJIILIIL(this.d);
                Aweme aweme2 = this.a;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                }
                long jLJJIIZ = LJJIIZ(aid);
                Aweme aweme3 = this.a;
                Set<String> set = PostReachModuleManager.LJ;
                postReachModuleManager2.LJFF(fragmentActivityLJIILIIL, jLJJIIZ, aweme3, null);
            }
        }
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJ(LifecycleOwner owner) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(owner, "owner");
        C547910LUc viewModel = this.i.getViewModel();
        viewModel.c.observe(owner, new AObjectS183S0100000_48(this, 1));
        viewModel.d.observe(owner, new AObjectS157S0100000_19(this, 36));
        viewModel.i.observe(owner, new AObjectS151S0100000_13(this, 12));
        viewModel.f.observe(owner, new C03G9(new ALambdaS932S0100000_48(this, 44)));
        BaseListFragmentPanel baseListFragmentPanelD8 = this.i.D8();
        if (baseListFragmentPanelD8 != null && (fragment = baseListFragmentPanelD8.getFragment()) != null && C2319041FjH.LIZIZ.LJIIJ()) {
            ((C1655810t56) ViewModelProviders.of(fragment).get(C1655810t56.class)).Q.observe(fragment, new AObserverS249S0100000_19(this, 9));
        }
        this.i.getViewModel().n.observe(owner, new C03G9(new ALambdaS932S0100000_48(this, 45)));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onWeakPostRefreshEvent(C415090G9g event) {
        List<C407650Frs> list;
        C407650Frs c407650Frs;
        long playCount;
        long diggCount;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == WeakPostRefreshType.JSB_REFRESH && (list = event.LIZ) != null && (!list.isEmpty()) && (c407650Frs = list.get(0)) != null) {
            final Aweme aweme = c407650Frs.LIZ;
            if (!Intrinsics.areEqual(aweme.getAid(), this.a.getAid())) {
                return;
            }
            InterfaceC2264241Dd5 profileWeakPostAbility = C19512111Fk.LIZIZ.getProfileWeakPostAbility();
            if (profileWeakPostAbility.LIZ(c407650Frs.LIZIZ, WeakItemDataType.ALL)) {
                final BaseListFragmentPanel baseListFragmentPanelD8 = this.i.D8();
                if (baseListFragmentPanelD8 != null) {
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    booleanRef.element = baseListFragmentPanelD8.feedPlayerContext().LJIJ();
                    final boolean z = !baseListFragmentPanelD8.feedPlayerContext().LJIIJ().isMute();
                    FeedPlayerContext feedPlayerContext = baseListFragmentPanelD8.feedPlayerContext();
                    Fragment mFragment = this.f;
                    Intrinsics.checkNotNullExpressionValue(mFragment, "mFragment");
                    feedPlayerContext.observer(mFragment, new FeedPlayContextObserver() { // from class: X.0mNr
                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                        public final long getFeedPlayerContextFlags() {
                            return FeedPlayContextObserver.FLAG_RenderFirstFrame;
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void LI(FeedPausePlayParam feedPausePlayParam) {
                            FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                            FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void Na(FeedResumePlayParam feedResumePlayParam) {
                            FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                            FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void eN(FeedPlayingParam feedPlayingParam) {
                            FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                            FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                            FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                            FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                            FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                            FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                            FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                            FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void wm(FeedResumeParam feedResumeParam) {
                            FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void yF(boolean z2) {
                            FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void I1(FeedTryPreRenderParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void In(FeedPlayReadyParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void Ks(FeedSeekStartParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void OG(FeedPlayReadyParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void PJ(FeedSeekEndParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void SL(FeedSubtitleInfoParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void a4(FeedPlayStopParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void yD(FeedResumePlayParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void j9(FeedFirstFrameParam param) {
                            IFeedViewHolder iFeedViewHolderLJIIL;
                            C09DR c09drLJ;
                            Intrinsics.checkNotNullParameter(param, "param");
                            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                            if (booleanRef.element) {
                                baseListFragmentPanelD8.feedPlayerContext().LJJIJIL(aweme, true);
                                baseListFragmentPanelD8.feedPlayerContext().LJ().LIZ();
                                if (z && (iFeedViewHolderLJIIL = ((PlayerControllerV2) baseListFragmentPanelD8.feedPlayerContext().LIZIZ.mPlayerController).LJIIL()) != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
                                    c09drLJ.unMute();
                                }
                                booleanRef.element = false;
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void Xu(FeedPlayProgressParam param, String str, boolean z2) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }
                    });
                    ((PlayerControllerV2) baseListFragmentPanelD8.feedPlayerContext().LIZIZ.mPlayerController).LJJII();
                    aweme.playProgress = this.a.playProgress;
                    baseListFragmentPanelD8.replaceItemForce(aweme, this.n);
                    return;
                }
                return;
            }
            if (profileWeakPostAbility.LIZ(c407650Frs.LIZIZ, WeakItemDataType.RECORD)) {
                this.a.setDesc(aweme.getDesc());
                AwemeStatistics statistics = this.a.getStatistics();
                if (statistics != null) {
                    AwemeStatistics statistics2 = aweme.getStatistics();
                    if (statistics2 != null) {
                        playCount = statistics2.getPlayCount();
                    } else {
                        playCount = statistics.getPlayCount();
                    }
                    statistics.setPlayCount(playCount);
                    AwemeStatistics statistics3 = aweme.getStatistics();
                    if (statistics3 != null) {
                        diggCount = statistics3.getDiggCount();
                    } else {
                        diggCount = statistics.getDiggCount();
                    }
                    statistics.setDiggCount(diggCount);
                }
            }
            if (profileWeakPostAbility.LIZ(c407650Frs.LIZIZ, WeakItemDataType.POST_REACH)) {
                profileWeakPostAbility.LIZJ(this.a, aweme);
                Aweme aweme2 = this.a;
                aweme2.postReachModule = aweme.postReachModule;
                aweme2.creatorDiagnose = aweme.creatorDiagnose;
            }
            this.i.HH(this.a, false);
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bgi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.q = (GroupedAvatars) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_w_res_0x7f0a5f94);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bfo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.f8772t = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cbf);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e3u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.u = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.v = (DuxTextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cbg);
        this.w = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cbh);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e3__res_0x7f0a2528);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.x = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e3z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        Intrinsics.checkNotNullParameter(textView2, "<set-?>");
        this.y = textView2;
        this.z = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yt__res_0x7f0aa1fb);
        this.A = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yuf);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x1e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.B = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.C = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aln);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cbe);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_0_res_0x7f0a1313);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12.setVisibility(0);
        }
        this.P = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.up9);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.udw);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13.setVisibility(0);
        this.E = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.udu);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, this);
        this.F = relativeLayout;
        this.f8769O = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vnr);
        this.H = (GroupedAvatars) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vnt);
        this.I = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vnq);
        this.f8768J = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vns);
        this.K = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.udr);
        RelativeLayout relativeLayout2 = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.udv);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout2, this);
        this.G = relativeLayout2;
        this.L = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.udx);
        this.M = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.udy);
        this.N = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.udt);
        C0XZE profileLargeFontModeUtil = ProfileServiceImpl.LIZ().getProfileLargeFontModeUtil();
        GroupedAvatars groupedAvatars = this.H;
        if (groupedAvatars != null) {
            groupedAvatars.LIZJ(profileLargeFontModeUtil.LJ(16), UtilityKotlinExtentionsKt.getDpInt(12));
        }
        profileLargeFontModeUtil.LIZLLL(16, this.I);
        TextView textView3 = this.f8768J;
        if (textView3 != null) {
            textView3.setTextSize(0, profileLargeFontModeUtil.LJ(14));
        }
        profileLargeFontModeUtil.LIZLLL(16, this.L);
        TextView textView4 = this.M;
        if (textView4 != null) {
            textView4.setTextSize(0, profileLargeFontModeUtil.LJ(14));
        }
        profileLargeFontModeUtil.LIZLLL(12, this.K);
        profileLargeFontModeUtil.LIZLLL(12, this.N);
        View view2 = this.r;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarsLayout");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, this);
        TextView textView5 = this.u;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBrowseRecordContent");
            textView5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, this);
        ViewGroup viewGroup = this.f8772t;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, this);
        }
        View view3 = this.B;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMore");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, this);
        ATListenerS652S0100000_48 aTListenerS652S0100000_48 = new ATListenerS652S0100000_48(this, 1);
        C05CB c05cb = new C05CB(0.75f, 0L);
        C05CB c05cb2 = new C05CB(0.75f, 0L);
        C05CB c05cb3 = new C05CB(0.75f, 0L);
        View view4 = this.r;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarsLayout");
            view4 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view4, aTListenerS652S0100000_48);
        TextView textView6 = this.x;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDiggContent");
            textView6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, this);
        TextView textView7 = this.y;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCommentContent");
            textView7 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView7, this);
        TextView textView8 = this.x;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDiggContent");
            textView8 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView8, c05cb);
        TextView textView9 = this.y;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCommentContent");
            textView9 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView9, c05cb3);
        TextView textView10 = this.u;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBrowseRecordContent");
            textView10 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView10, aTListenerS652S0100000_48);
        View view5 = this.B;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMore");
            view5 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view5, c05cb2);
        View view6 = this.r;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarsLayout");
            view6 = null;
        }
        view6.setVisibility(0);
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        View viewLJIILL = LJIILL();
        View view7 = this.C;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDivider");
            view7 = null;
        }
        c14he.getClass();
        C14HE.LIZIZ(viewLJIILL, view7, null);
        this.l = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0VtM
            public int a;

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDetached(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentDetached(fm, f);
                int i2 = this.a - 1;
                this.a = i2;
                if (i2 == 0) {
                    FamiliarFeedService.INSTANCE.getFamiliarStoryService().LIZLLL(false);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentAttached(FragmentManager fm, Fragment f, Context context) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(context, "context");
                super.onFragmentAttached(fm, f, context);
                this.a++;
            }
        };
        if (BarrageAndBottomBarAdaptLargeFontExp.LIZ()) {
            C19452010wl c19452010wl = C19452010wl.LIZIZ;
            InterfaceC1383690m0C interfaceC1383690m0CLIZIZ = c19452010wl.LIZIZ();
            View view8 = this.s;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAvatarNone");
                view8 = null;
            }
            LargeFontRule largeFontRule = LargeFontRule.MAX_130;
            interfaceC1383690m0CLIZIZ.LIZLLL(view8, 24, 24, largeFontRule);
            Integer numLIZJ = c19452010wl.LIZIZ().LIZJ(Integer.valueOf((int) UtilityKotlinExtentionsKt.getDp(24)), largeFontRule);
            int iIntValue2 = -1;
            if (numLIZJ != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                iIntValue = -1;
            }
            Integer numLIZJ2 = c19452010wl.LIZIZ().LIZJ(Integer.valueOf((int) UtilityKotlinExtentionsKt.getDp(17)), largeFontRule);
            if (numLIZJ2 != null) {
                iIntValue2 = numLIZJ2.intValue();
            }
            if (iIntValue > 0 && iIntValue2 > 0) {
                GroupedAvatars groupedAvatars2 = this.q;
                if (groupedAvatars2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatars");
                    groupedAvatars2 = null;
                }
                groupedAvatars2.LIZJ(iIntValue, iIntValue2);
            }
            InterfaceC1383690m0C interfaceC1383690m0CLIZIZ2 = c19452010wl.LIZIZ();
            TextView textView11 = this.u;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBrowseRecordContent");
                textView11 = null;
            }
            interfaceC1383690m0CLIZIZ2.LIZIZ(textView11, 15, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(this.v, 15, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(this.w, 15, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(null, 15, largeFontRule);
            InterfaceC1383690m0C interfaceC1383690m0CLIZIZ3 = c19452010wl.LIZIZ();
            TextView textView12 = this.x;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDiggContent");
                textView12 = null;
            }
            interfaceC1383690m0CLIZIZ3.LIZIZ(textView12, 15, largeFontRule);
            InterfaceC1383690m0C interfaceC1383690m0CLIZIZ4 = c19452010wl.LIZIZ();
            TextView textView13 = this.y;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCommentContent");
                textView13 = null;
            }
            interfaceC1383690m0CLIZIZ4.LIZIZ(textView13, 15, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(this.z, 15, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(this.A, 15, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(null, 20, 20, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(null, 14, largeFontRule);
        }
    }

    public final boolean LJJIJLIJ(long j, long j2) {
        Aweme mAweme = this.a;
        Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
        if (!LJJIZ(mAweme)) {
            Aweme mAweme2 = this.a;
            Intrinsics.checkNotNullExpressionValue(mAweme2, "mAweme");
            if (!LJJIL(mAweme2)) {
                if (j <= 0) {
                    return true;
                }
                return false;
            }
        }
        if (j2 <= 0) {
            return true;
        }
        return false;
    }

    public final long LJJJJJL(long j, long j2) {
        Aweme mAweme = this.a;
        Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
        if (!LJJIZ(mAweme)) {
            Aweme mAweme2 = this.a;
            Intrinsics.checkNotNullExpressionValue(mAweme2, "mAweme");
            if (!LJJIL(mAweme2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("shouldChangePlayCount is return playCount: ");
                sb.append(j);
                LJJJIL(StringBuilderCache.release(sb));
                return j;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("shouldChangePlayCount is 24Story and should return playUvCount: ");
        sb2.append(j2);
        LJJJIL(StringBuilderCache.release(sb2));
        return j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrowseRecordView(View view, InterfaceC550250LbI managerContext) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        this.S = ToolbarRecordState.ENABLE;
        this.T = ToolbarShowState.HIDE_ALL;
        this.U = "";
        this.V = 30;
        this.R = new PostReachModuleManager(managerContext);
        this.f8770X = BrowseState.DISABLE;
        this.H0 = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(view, this, 18));
        this.L0 = TimeUnit.DAYS.toSeconds(30L);
        this.g1 = new AccelerateDecelerateInterpolator();
        this.u1 = "";
    }

    public final void LJJJJLL(long j, long j2) throws JSONException {
        String aid;
        int i;
        if (LJJIJLIJ(j, j2) && ((Boolean) BrowseNoneEntranceSetting.LIZ.getValue()).booleanValue()) {
            TextView textView = this.u;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBrowseRecordContent");
                textView = null;
            }
            ViewExtensionsKt.makeGone(textView);
            DuxTextSwitcher duxTextSwitcher = this.v;
            if (duxTextSwitcher != null) {
                ViewExtensionsKt.makeGone(duxTextSwitcher);
            }
            TextView textView2 = this.w;
            if (textView2 != null) {
                ViewExtensionsKt.makeGone(textView2);
            }
        } else {
            Lazy lazy = BrowseRecordSwitchHelper.LIZ;
            Intrinsics.checkNotNullExpressionValue(this.a, "getAweme(...)");
            this.i.LJJIL().isFromPostList();
            int i2 = C154100bg.LIZ;
            TextView textView3 = this.u;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBrowseRecordContent");
                textView3 = null;
            }
            ViewExtensionsKt.LJIIIIZZ(textView3);
            DuxTextSwitcher duxTextSwitcher2 = this.v;
            if (duxTextSwitcher2 != null) {
                ViewExtensionsKt.makeGone(duxTextSwitcher2);
            }
            TextView textView4 = this.w;
            if (textView4 != null) {
                ViewExtensionsKt.makeGone(textView4);
            }
        }
        TextView textView5 = this.u;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBrowseRecordContent");
            textView5 = null;
        }
        textView5.setText(LJJIJ(j, j2, false));
        Aweme aweme = this.a;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        if (!Intrinsics.areEqual(this.u1, aid)) {
            boolean zLJJIJLIJ = LJJIJLIJ(j, j2);
            JSONObject jSONObject = new JSONObject();
            if (zLJJIJLIJ) {
                i = 0;
            } else {
                i = 1;
            }
            try {
                jSONObject.put("browse_record_list_count", i);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bro3.bro16", "mocousta", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            ApmAgent.monitorEvent("aweme_browse_record_list_count_monitor", jSONObject, null, null);
            this.u1 = aid;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBrowseCount playCount ");
        sb.append(j);
        sb.append(" aid ");
        sb.append(aid);
        LJJJIL(StringBuilderCache.release(sb));
    }

    public final void LJJJJZ(long j, long j2) {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        int i = C2264141Dcv.LIZ[this.T.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    RelativeLayout relativeLayout = this.F;
                    if (relativeLayout != null) {
                        relativeLayout.setVisibility(0);
                    }
                    RelativeLayout relativeLayout2 = this.F;
                    if (relativeLayout2 != null) {
                        relativeLayout2.setGravity(8388611);
                    }
                }
            } else {
                RelativeLayout relativeLayout3 = this.F;
                if (relativeLayout3 != null) {
                    relativeLayout3.setVisibility(8);
                }
            }
        } else {
            RelativeLayout relativeLayout4 = this.F;
            if (relativeLayout4 != null) {
                relativeLayout4.setVisibility(0);
            }
            if (this.S == ToolbarRecordState.ENABLE) {
                RelativeLayout relativeLayout5 = this.F;
                if (relativeLayout5 != null) {
                    relativeLayout5.setGravity(1);
                }
            } else {
                RelativeLayout relativeLayout6 = this.F;
                if (relativeLayout6 != null) {
                    relativeLayout6.setGravity(8388611);
                }
            }
        }
        if (LJJJ() && this.T == ToolbarShowState.SHOW_ALL && this.S == ToolbarRecordState.ENABLE) {
            RelativeLayout relativeLayout7 = this.F;
            if (relativeLayout7 != null) {
                relativeLayout7.setPadding(UtilityKotlinExtentionsKt.getDpInt(2), 0, UtilityKotlinExtentionsKt.getDpInt(2), 0);
            }
            TextView textView = this.f8768J;
            if (textView != null) {
                textView.setGravity(17);
            }
        } else {
            RelativeLayout relativeLayout8 = this.F;
            if (relativeLayout8 != null) {
                relativeLayout8.setPadding(UtilityKotlinExtentionsKt.getDpInt(8), 0, UtilityKotlinExtentionsKt.getDpInt(8), 0);
            }
            TextView textView2 = this.f8768J;
            if (textView2 != null) {
                textView2.setGravity(8388611);
            }
        }
        ViewGroup.LayoutParams layoutParams3 = null;
        if ((LJJJ() && this.T == ToolbarShowState.SHOW_BROWSE_COUNT_ONLY) || (!LJJJJ() && C2236241CXr.LIZJ)) {
            DuxImageView duxImageView = this.K;
            if (duxImageView != null) {
                duxImageView.setVisibility(0);
            }
            RelativeLayout relativeLayout9 = this.F;
            if (relativeLayout9 != null) {
                relativeLayout9.setGravity(8388611);
            }
            TextView textView3 = this.f8768J;
            if (textView3 != null) {
                layoutParams3 = textView3.getLayoutParams();
            }
            if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.addRule(16, R.id.udr);
            }
        } else {
            DuxImageView duxImageView2 = this.K;
            if (duxImageView2 != null) {
                duxImageView2.setVisibility(8);
            }
            TextView textView4 = this.f8768J;
            if (textView4 != null) {
                layoutParams3 = textView4.getLayoutParams();
            }
            if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                layoutParams.removeRule(16);
            }
        }
        if (this.S == ToolbarRecordState.ENABLE) {
            ImageView imageView = this.I;
            if (imageView != null) {
                imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"), PorterDuff.Mode.SRC_IN);
            }
            TextView textView5 = this.f8768J;
            if (textView5 != null) {
                textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f060095));
            }
        } else {
            GroupedAvatars groupedAvatars = this.H;
            if (groupedAvatars != null) {
                groupedAvatars.setVisibility(8);
            }
            ImageView imageView2 = this.I;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
                imageView2.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f060097), PorterDuff.Mode.SRC_IN);
            }
            TextView textView6 = this.f8768J;
            if (textView6 != null) {
                textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f060097));
            }
            DuxImageView duxImageView3 = this.K;
            if (duxImageView3 != null) {
                ViewExtensionsKt.makeGone(duxImageView3);
            }
        }
        TextView textView7 = this.f8768J;
        if (textView7 != null) {
            textView7.setText(LJJIJ(j, j2, true));
        }
        if (!LJJJJ() && C2236241CXr.LIZ) {
            if (this.T != ToolbarShowState.SHOW_ALL) {
                LJJJJIZL();
                return;
            }
            final TextView textView8 = this.f8768J;
            if (textView8 == null) {
                return;
            }
            OneShotPreDrawListener.add(textView8, new Runnable() { // from class: X.1Dcn
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:57:0x010c  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws java.lang.NumberFormatException {
                    /*
                        Method dump skipped, instructions count: 420
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2264061Dcn.run():void");
                }
            });
        }
    }

    public final void LJJJJZI(long j, long j2) {
        Aweme aweme;
        String aid;
        PostReachModuleManager postReachModuleManager;
        RelativeLayout relativeLayout;
        String aid2;
        CreatorDiagnoseSturct creatorDiagnoseSturct;
        String title;
        LJJJJLL(j, j2);
        C21629519e6.LJJIIJ(this.a);
        TextView textView = this.x;
        String aid3 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDiggContent");
            textView = null;
        }
        textView.setVisibility(8);
        TextView textView2 = this.z;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.y;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCommentContent");
            textView3 = null;
        }
        textView3.setVisibility(8);
        TextView textView4 = this.A;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        LJJJJL();
        PostReachModuleManager postReachModuleManager2 = this.R;
        if (postReachModuleManager2 != null) {
            FeedParam feedParam = this.o;
            Aweme mAweme = this.a;
            Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
            if (feedParam != null) {
                Integer numValueOf = Integer.valueOf(feedParam.getShowingCoverTopLeftCorner());
                if (numValueOf.intValue() > 0) {
                    numValueOf.intValue();
                    postReachModuleManager2.LIZJ = true;
                    CoverTopLeftCorner coverTopLeftCorner = C19512111Fk.LIZIZ.getCoverTopLeftCorner(mAweme);
                    if (coverTopLeftCorner != null) {
                        title = coverTopLeftCorner.getTitle();
                    } else {
                        title = null;
                    }
                    postReachModuleManager2.LIZLLL = title;
                }
            }
        }
        Aweme mAweme2 = this.a;
        Intrinsics.checkNotNullExpressionValue(mAweme2, "mAweme");
        LJJJLL(this, mAweme2, j, 4);
        FeedParam feedParam2 = this.o;
        if (feedParam2 != null && feedParam2.getShowingCoverTopLeftCorner() == 1) {
            Aweme aweme2 = this.a;
            if (aweme2 != null && (relativeLayout = this.G) != null) {
                String aid4 = aweme2.getAid();
                FeedParam feedParam3 = this.o;
                if (feedParam3 != null) {
                    aid2 = feedParam3.getAid();
                } else {
                    aid2 = null;
                }
                if (TextUtils.equals(aid4, aid2) && (creatorDiagnoseSturct = this.a.creatorDiagnose) != null) {
                    relativeLayout.performClick();
                    LJJIJIIJIL().Qs0(this.a.getAid(), creatorDiagnoseSturct);
                    creatorDiagnoseSturct.setOutsideDesc(null);
                    FeedParam feedParam4 = this.o;
                    if (feedParam4 != null) {
                        feedParam4.setShowingCoverTopLeftCorner(0);
                    }
                    String aid5 = this.a.getAid();
                    if (aid5 != null) {
                        EventBusWrapper.post(new C19895612m7(aid5, false));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        FeedParam feedParam5 = this.o;
        if (feedParam5 == null || feedParam5.getShowingCoverTopLeftCorner() != 2 || (aweme = this.a) == null) {
            return;
        }
        String aid6 = aweme.getAid();
        FeedParam feedParam6 = this.o;
        if (feedParam6 != null) {
            aid = feedParam6.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.equals(aid6, aid)) {
            return;
        }
        Set<String> set = PostReachModuleManager.LJ;
        if (C2264171Dcy.LIZ(this.a, this.i) == null) {
            return;
        }
        BottomToolBar bottomToolBarLIZ = C2264171Dcy.LIZ(this.a, this.i);
        if (bottomToolBarLIZ != null && bottomToolBarLIZ.getPopupType() == 1 && (postReachModuleManager = this.R) != null) {
            FragmentActivity fragmentActivityLJIILIIL = LJIILIIL(this.d);
            Aweme aweme3 = this.a;
            if (aweme3 != null) {
                aid3 = aweme3.getAid();
            }
            postReachModuleManager.LJFF(fragmentActivityLJIILIIL, LJJIIZ(aid3), this.a, this.o);
        }
        FeedParam feedParam7 = this.o;
        if (feedParam7 != null) {
            feedParam7.setShowingCoverTopLeftCorner(0);
        }
        String aid7 = this.a.getAid();
        if (aid7 == null) {
            return;
        }
        EventBusWrapper.post(new C19895612m7(aid7, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJII(android.view.View r17, com.ss.android.ugc.aweme.browserecord.BrowseRecordView r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 789
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.browserecord.BrowseRecordView.LJJII(android.view.View, com.ss.android.ugc.aweme.browserecord.BrowseRecordView):void");
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJJ(int i, float f, int i2) {
        if (!LJJIJIIJIL().isLoading() && this.n != -1 && this.Z) {
            ViewPropertyAnimator viewPropertyAnimator = this.V0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimator2 = this.P0;
            if (viewPropertyAnimator2 != null) {
                viewPropertyAnimator2.cancel();
            }
            if (!this.v1) {
                super.LJIJJ(i, f, i2);
            }
        }
    }

    public final String LJJIJ(long j, long j2, boolean z) {
        Aweme mAweme = this.a;
        Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
        if (!LJJIZ(mAweme)) {
            Aweme mAweme2 = this.a;
            Intrinsics.checkNotNullExpressionValue(mAweme2, "mAweme");
            if (!LJJIL(mAweme2)) {
                if (z) {
                    String string = this.d.getString(R.string.__res_0x7f11241f);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{C1HGI.LIZIZ(LJJJJJL(j, j2))}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    return str;
                }
                String string2 = this.d.getString(R.string.__res_0x7f11678a);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{C1HGI.LIZ(LJJJJJL(j, j2))}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return str2;
            }
        }
        String str3 = String.format(FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIJJLI(), Arrays.copyOf(new Object[]{C1HGI.LIZ(LJJJJJL(j, j2))}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }

    public final void LJJIIJ(long j, long j2, long j3, List list) throws NumberFormatException {
        boolean z;
        boolean z2;
        long j4;
        AwemeStatistics statistics;
        long j5;
        String aid;
        int paddingTop;
        Integer numValueOf;
        long j6;
        UrlModel avatarThumb;
        String uid;
        int paddingBottom;
        long j7;
        UrlModel avatarThumb2;
        String uid2;
        LJIILL().setAlpha(1.0f);
        LJIILJJIL().setAlpha(1.0f);
        int paddingBottom2 = 0;
        if (j > this.L0) {
            z = true;
        } else {
            z = false;
        }
        Aweme aweme = this.a;
        boolean z3 = ((FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && C21629519e6.LJIJI(aweme) && MomentService.INSTANCE.LJJJJZI(aweme)) || MomentService.INSTANCE.LJIIL()) ? false : !AnonymousClass1164.LIZIZ.LJIILLIIL().LIZ();
        if (list != null && !list.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z && !z2) {
            if (z3) {
                LJJIFFI(this, j2, false, true, false, j3, 10);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bindCompleteBrowseCount visitor count ");
                sb.append(list.size());
                sb.append(" aid ");
                Aweme aweme2 = this.a;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                sb.append(aid);
                LJJJIL(StringBuilderCache.release(sb));
                this.f8770X = BrowseState.ENABLE;
                LJJIJIIJIL().ZQ0();
                GroupedAvatars groupedAvatars = this.q;
                TextView textView = null;
                if (groupedAvatars == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatars");
                    groupedAvatars = null;
                }
                groupedAvatars.setVisibility(0);
                View view = this.s;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatarNone");
                    view = null;
                }
                view.setVisibility(8);
                GroupedAvatars groupedAvatars2 = this.q;
                if (groupedAvatars2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatars");
                    groupedAvatars2 = null;
                }
                List<BrowseItem> listTake = CollectionsKt___CollectionsKt.take(list, 3);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
                for (BrowseItem browseItem : listTake) {
                    RelationLabelUser relationLabelUser = new RelationLabelUser();
                    User user = browseItem.getUser();
                    if (user != null && (uid2 = user.getUid()) != null) {
                        j7 = Long.parseLong(uid2);
                    } else {
                        j7 = 0;
                    }
                    relationLabelUser.setUid(j7);
                    User user2 = browseItem.getUser();
                    if (user2 != null) {
                        avatarThumb2 = user2.getAvatarThumb();
                    } else {
                        avatarThumb2 = null;
                    }
                    relationLabelUser.setAvatarLarger(avatarThumb2);
                    arrayList.add(relationLabelUser);
                }
                groupedAvatars2.LIZ(arrayList);
                GroupedAvatars groupedAvatars3 = this.H;
                if (groupedAvatars3 != null) {
                    groupedAvatars3.setVisibility(0);
                }
                ImageView imageView = this.I;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (LJJJJ()) {
                    GroupedAvatars groupedAvatars4 = this.H;
                    if (groupedAvatars4 != null) {
                        groupedAvatars4.LIZJ(ProfileServiceImpl.LIZ().getProfileLargeFontModeUtil().LJ(24), UtilityKotlinExtentionsKt.getDpInt(17));
                    }
                    RelativeLayout relativeLayout = this.F;
                    if (relativeLayout != null) {
                        int paddingTop2 = relativeLayout.getPaddingTop();
                        RelativeLayout relativeLayout2 = this.F;
                        if (relativeLayout2 != null) {
                            paddingBottom = relativeLayout2.getPaddingBottom();
                        } else {
                            paddingBottom = 0;
                        }
                        relativeLayout.setPadding(0, paddingTop2, 0, paddingBottom);
                    }
                    TextView textView2 = this.f8768J;
                    if (textView2 != null) {
                        ViewExtensionFunctionsKt.setMargin(textView2, UtilityKotlinExtentionsKt.getDpInt(2), -1, -1, -1);
                    }
                    GroupedAvatars groupedAvatars5 = this.H;
                    if (groupedAvatars5 != null) {
                        TimonTransmit.android_view_View_post(groupedAvatars5, new Runnable() { // from class: X.1Dd3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LJJJJLI();
                            }
                        });
                    }
                } else {
                    GroupedAvatars groupedAvatars6 = this.H;
                    if (groupedAvatars6 != null) {
                        groupedAvatars6.LIZJ(ProfileServiceImpl.LIZ().getProfileLargeFontModeUtil().LJ(16), UtilityKotlinExtentionsKt.getDpInt(12));
                    }
                    RelativeLayout relativeLayout3 = this.F;
                    if (relativeLayout3 != null) {
                        int dpInt = UtilityKotlinExtentionsKt.getDpInt(8);
                        RelativeLayout relativeLayout4 = this.F;
                        if (relativeLayout4 != null) {
                            paddingTop = relativeLayout4.getPaddingTop();
                        } else {
                            paddingTop = 0;
                        }
                        int dpInt2 = UtilityKotlinExtentionsKt.getDpInt(8);
                        RelativeLayout relativeLayout5 = this.F;
                        if (relativeLayout5 != null) {
                            paddingBottom2 = relativeLayout5.getPaddingBottom();
                        }
                        relativeLayout3.setPadding(dpInt, paddingTop, dpInt2, paddingBottom2);
                    }
                    TextView textView3 = this.f8768J;
                    if (textView3 != null) {
                        ViewExtensionFunctionsKt.setMargin(textView3, 0, -1, -1, -1);
                    }
                }
                GroupedAvatars groupedAvatars7 = this.H;
                if (groupedAvatars7 != null) {
                    List<BrowseItem> listTake2 = CollectionsKt___CollectionsKt.take(list, 3);
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake2, 10));
                    for (BrowseItem browseItem2 : listTake2) {
                        RelationLabelUser relationLabelUser2 = new RelationLabelUser();
                        User user3 = browseItem2.getUser();
                        if (user3 != null && (uid = user3.getUid()) != null) {
                            j6 = Long.parseLong(uid);
                        } else {
                            j6 = 0;
                        }
                        relationLabelUser2.setUid(j6);
                        User user4 = browseItem2.getUser();
                        if (user4 != null) {
                            avatarThumb = user4.getAvatarThumb();
                        } else {
                            avatarThumb = null;
                        }
                        relationLabelUser2.setAvatarLarger(avatarThumb);
                        arrayList2.add(relationLabelUser2);
                    }
                    numValueOf = Integer.valueOf(groupedAvatars7.LIZ(arrayList2));
                } else {
                    numValueOf = null;
                }
                this.Q = numValueOf;
                TextView textView4 = this.u;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBrowseRecordContent");
                    textView4 = null;
                }
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f060095));
                TextView textView5 = this.w;
                if (textView5 != null) {
                    textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f060095));
                }
                FeedParam feedParam = this.o;
                if (feedParam != null && feedParam.isStory() && feedParam.getNoticeType() == 95 && !this.p1) {
                    TextView textView6 = this.u;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mBrowseRecordContent");
                    } else {
                        textView = textView6;
                    }
                    textView.performClick();
                    this.p1 = true;
                }
            }
        } else {
            LJJIFFI(this, j2, z, false, z2, j3, 4);
        }
        this.Z = true;
        Aweme aweme3 = this.a;
        if (aweme3 != null && (statistics = aweme3.getStatistics()) != null) {
            j4 = 0;
            if (j2 < 0) {
                j5 = 0;
            } else {
                j5 = j2;
            }
            statistics.setPlayCount(j5);
        } else {
            j4 = 0;
        }
        this.W = Long.valueOf(j);
        if (j2 >= j4) {
            j4 = j2;
        }
        LJJJJZI(j4, j3);
        if (LJIIZILJ()) {
            LJJIII();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJLL(com.ss.android.ugc.aweme.browserecord.BrowseRecordView r14, com.ss.android.ugc.aweme.feed.model.Aweme r15, long r16, int r18) {
        /*
            Method dump skipped, instructions count: 1479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.browserecord.BrowseRecordView.LJJJLL(com.ss.android.ugc.aweme.browserecord.BrowseRecordView, com.ss.android.ugc.aweme.feed.model.Aweme, long, int):void");
    }

    @Override // X.C114B
    public final void onLoadMoreResult(List<BrowseItem> list, boolean z, boolean z2, long j, long j2, String str) throws JSONException {
        AwemeStatistics statistics;
        Intrinsics.checkNotNullParameter(list, "list");
        if (!LJJIJLIJ(j, j2)) {
            Aweme aweme = this.a;
            if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                statistics.setPlayCount(j);
            }
            LJJJJLL(j, j2);
            LJJJJZ(j, j2);
            C21629519e6.LJJIIJ(this.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [android.view.View] */
    public static void LJJIFFI(final BrowseRecordView browseRecordView, long j, boolean z, boolean z2, boolean z3, long j2, int i) {
        String aid;
        GroupedAvatars groupedAvatars;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        if (z) {
            browseRecordView.LJJIJIIJIL().KW0();
        } else if (z2) {
            browseRecordView.LJJIJIIJIL().ZQ0();
        } else if (z3) {
            browseRecordView.LJJIJIIJIL().J91();
        } else {
            browseRecordView.LJJIJIIJIL().FZ();
        }
        TextView textView = null;
        if (browseRecordView.LJJIJLIJ(j, j2) && ((Boolean) BrowseNoneEntranceSetting.LIZ.getValue()).booleanValue()) {
            GroupedAvatars groupedAvatars2 = browseRecordView.q;
            if (groupedAvatars2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAvatars");
                groupedAvatars2 = null;
            }
            groupedAvatars2.setVisibility(8);
            View view = browseRecordView.s;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAvatarNone");
                view = null;
            }
            view.setVisibility(8);
        } else {
            GroupedAvatars groupedAvatars3 = browseRecordView.q;
            if (groupedAvatars3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAvatars");
                groupedAvatars3 = null;
            }
            groupedAvatars3.setVisibility(8);
            View view2 = browseRecordView.s;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAvatarNone");
                view2 = null;
            }
            view2.setVisibility(0);
        }
        GroupedAvatars groupedAvatars4 = browseRecordView.H;
        if (groupedAvatars4 != null) {
            groupedAvatars4.setVisibility(8);
        }
        ImageView imageView = browseRecordView.I;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (!z2 ? z || !z3 : z) {
            browseRecordView.f8770X = BrowseState.DISABLE;
            TextView textView2 = browseRecordView.u;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBrowseRecordContent");
                textView2 = null;
            }
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(browseRecordView.d, R.color.__res_0x7f060097));
            browseRecordView.getClass();
            TextView textView3 = browseRecordView.w;
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(browseRecordView.d, R.color.__res_0x7f060097));
            }
            ?? r0 = browseRecordView.s;
            if (r0 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("mAvatarNone");
            } else {
                textView = r0;
            }
            textView.setAlpha(0.5f);
        } else {
            browseRecordView.f8770X = BrowseState.ENABLE;
            View view3 = browseRecordView.s;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAvatarNone");
                view3 = null;
            }
            view3.setAlpha(1.0f);
            TextView textView4 = browseRecordView.u;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBrowseRecordContent");
            } else {
                textView = textView4;
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(browseRecordView.d, R.color.__res_0x7f060095));
            browseRecordView.getClass();
            TextView textView5 = browseRecordView.w;
            if (textView5 != null) {
                textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(browseRecordView.d, R.color.__res_0x7f060095));
            }
        }
        if (z3 && j2 > 0 && !z && !z2 && (groupedAvatars = browseRecordView.H) != null) {
            TimonTransmit.android_view_View_post(groupedAvatars, new Runnable() { // from class: X.1Dd4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJJJLI();
                }
            });
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindDefaultBrowseCount expired ");
        sb.append(z);
        sb.append(" playcount ");
        sb.append(j);
        sb.append(" aid ");
        Aweme aweme = browseRecordView.a;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        sb.append(aid);
        browseRecordView.LJJJIL(StringBuilderCache.release(sb));
    }

    @Override // X.C114B
    public final void onRefreshResult(String str, final List<BrowseItem> list, final long j, boolean z, boolean z2, final long j2, final long j3, int i, Integer num) throws NumberFormatException {
        String aid;
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.f1653m) {
            this.f1653m = false;
        }
        Aweme aweme = this.a;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(str, aid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRefreshResult aid:");
            sb.append(str);
            sb.append(" != mAweme?.aid:");
            Aweme aweme2 = this.a;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            sb.append(aid2);
            LJJJIL(StringBuilderCache.release(sb));
            return;
        }
        if (z2) {
            this.b1 = Observable.timer(150L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new Function1<Long, Unit>() { // from class: com.ss.android.ugc.aweme.browserecord.BrowseRecordView.onRefreshResult.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Long l) throws NumberFormatException {
                    BrowseRecordView.this.LJJIIJ(j, j2, j3, list);
                    return Unit.INSTANCE;
                }
            }, 14));
        } else {
            LJJIIJ(j, j2, j3, list);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onRefreshResult isFromCache:");
        sb2.append(z2);
        sb2.append(" list:");
        sb2.append(list.size());
        sb2.append(" expireTime ");
        sb2.append(j);
        LJJJIL(StringBuilderCache.release(sb2));
    }
}
