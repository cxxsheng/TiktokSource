package com.ss.android.ugc.aweme.memories.component.data;

import O.O;
import X.C0XNL;
import X.C1346470l2A;
import X.C1346490l2C;
import X.C1346500l2D;
import X.C1346510l2E;
import X.C1387210m5s;
import X.C1387290m60;
import X.C2268221DjV;
import X.C703150RbK;
import X.ViewOnTouchListenerC1302204wT;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.memories.component.data.MemoriesPlaceHolderView;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl;
import com.ss.android.ugc.aweme.memories.ui.widget.LineProgressBar;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.UIConfig;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.random.Random;

/* loaded from: classes24.dex */
public final class MemoriesPlaceHolderView extends ConstraintLayout {
    public final ViewGroup a;
    public MutableStateContainer b;
    public C1346500l2D c;
    public StatusType d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11221m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final ColorDrawable q;
    public int r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public C1387210m5s f11222t;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes22.dex */
    public static final class StatusType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StatusType[] $VALUES;
        public static final StatusType DEFAULT;
        public static final StatusType DOWNLOAD;
        public static final StatusType EMPTY;
        public static final StatusType IMAGE_DOWNLOAD_FAIL;
        public static final StatusType NET_ERROR;
        public static final StatusType REQUEST_PERMISSION;
        public static final StatusType VIDEO_DOWNLOAD_FAIL;
        public final int btnText;
        public final int icon;
        public final int title;

        public static EnumEntries<StatusType> getEntries() {
            return $ENTRIES;
        }

        public final int getBtnText() {
            return this.btnText;
        }

        public final int getIcon() {
            return this.icon;
        }

        public final int getTitle() {
            return this.title;
        }

        public static StatusType[] values() {
            return (StatusType[]) $VALUES.clone();
        }

        static {
            StatusType statusType = new StatusType("DEFAULT", 0, -1, -1, -1);
            DEFAULT = statusType;
            StatusType statusType2 = new StatusType("EMPTY", 1, R.drawable.__res_0x7f084599, R.string.__res_0x7f11579b, R.string.__res_0x7f11579a);
            EMPTY = statusType2;
            StatusType statusType3 = new StatusType("NET_ERROR", 2, R.drawable.__res_0x7f084598, R.string.__res_0x7f11579c, R.string.__res_0x7f111532);
            NET_ERROR = statusType3;
            StatusType statusType4 = new StatusType("REQUEST_PERMISSION", 3, -1, -1, -1);
            REQUEST_PERMISSION = statusType4;
            StatusType statusType5 = new StatusType("DOWNLOAD", 4, -1, -1, -1);
            DOWNLOAD = statusType5;
            StatusType statusType6 = new StatusType("IMAGE_DOWNLOAD_FAIL", 5, -1, -1, -1);
            IMAGE_DOWNLOAD_FAIL = statusType6;
            StatusType statusType7 = new StatusType("VIDEO_DOWNLOAD_FAIL", 6, -1, -1, -1);
            VIDEO_DOWNLOAD_FAIL = statusType7;
            StatusType[] statusTypeArr = {statusType, statusType2, statusType3, statusType4, statusType5, statusType6, statusType7};
            $VALUES = statusTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusTypeArr);
        }

        public static StatusType valueOf(String str) {
            return (StatusType) Enum.valueOf(StatusType.class, str);
        }

        public StatusType(String str, int i, int i2, int i3, int i4) {
            this.icon = i2;
            this.title = i3;
            this.btnText = i4;
        }
    }

    private final Button getAuthorityPermissionBtn() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Button) value;
    }

    private final TextView getErrorBtn() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final ImageView getErrorIcon() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final TextView getErrorTitle() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final ImageView getImageLoadFail() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final LottieAnimationView getLoadingView() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LottieAnimationView) value;
    }

    private final SmartImageView getPermissionIv() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    private final LineProgressBar getProgressBar() {
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LineProgressBar) value;
    }

    private final TextView getProgressText() {
        Object value = this.p.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getSecondaryText() {
        Object value = this.f11221m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final ViewGroup getLoadingProgressContainer() {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup getRequestPermissionContainer() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.com3.dat.MemoriesPlaceHolderView", "com_ss_android_ugc_aweme_memories_component_data_MemoriesPlaceHolderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void E1(StatusType statusType) {
        String string;
        this.d = statusType;
        switch (C1346490l2C.LIZ[statusType.ordinal()]) {
            case 1:
                this.a.setBackground(this.q);
                getLoadingView().setVisibility(0);
                getLoadingView().playAnimation();
                getLoadingProgressContainer().setVisibility(8);
                C1387210m5s c1387210m5s = this.f11222t;
                if (c1387210m5s != null) {
                    c1387210m5s.LIZ();
                }
                H1(1, true);
                getImageLoadFail().setVisibility(8);
                getErrorIcon().setVisibility(8);
                getErrorTitle().setVisibility(8);
                getErrorBtn().setVisibility(8);
                getRequestPermissionContainer().setVisibility(8);
                return;
            case 2:
            case 3:
                this.a.setBackground(this.q);
                getLoadingView().setVisibility(8);
                getLoadingView().cancelAnimation();
                getLoadingProgressContainer().setVisibility(8);
                C1387210m5s c1387210m5s2 = this.f11222t;
                if (c1387210m5s2 != null) {
                    c1387210m5s2.LIZ();
                }
                H1(1, true);
                getImageLoadFail().setVisibility(8);
                getErrorIcon().setVisibility(0);
                getErrorTitle().setVisibility(0);
                getErrorBtn().setVisibility(0);
                getErrorIcon().setImageResource(statusType.getIcon());
                UIConfig ui = MemoriesDataCenter.LJII.getUi();
                if (ui != null) {
                    string = ui.getPlayerEmptyText();
                } else {
                    string = null;
                }
                TextView errorTitle = getErrorTitle();
                if (string == null) {
                    string = getContext().getString(statusType.getTitle(), "往年今日");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                errorTitle.setText(string);
                getErrorBtn().setText(statusType.getBtnText());
                getRequestPermissionContainer().setVisibility(8);
                return;
            case 4:
                this.a.setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f080cfa));
                getLoadingView().setVisibility(8);
                getLoadingView().cancelAnimation();
                getLoadingProgressContainer().setVisibility(8);
                C1387210m5s c1387210m5s3 = this.f11222t;
                if (c1387210m5s3 != null) {
                    c1387210m5s3.LIZ();
                }
                H1(1, true);
                getImageLoadFail().setVisibility(8);
                getErrorIcon().setVisibility(8);
                getErrorTitle().setVisibility(8);
                getErrorBtn().setVisibility(8);
                getRequestPermissionContainer().setVisibility(0);
                return;
            case 5:
                this.a.setBackground(this.q);
                getLoadingView().setVisibility(8);
                getLoadingView().playAnimation();
                getLoadingProgressContainer().setVisibility(8);
                C1387210m5s c1387210m5s4 = this.f11222t;
                if (c1387210m5s4 != null) {
                    c1387210m5s4.LIZ();
                }
                H1(1, true);
                getImageLoadFail().setVisibility(8);
                getErrorIcon().setVisibility(8);
                getErrorTitle().setVisibility(8);
                getErrorBtn().setVisibility(8);
                getRequestPermissionContainer().setVisibility(8);
                return;
            case 6:
                this.a.setBackground(this.q);
                getLoadingView().setVisibility(8);
                getLoadingView().playAnimation();
                getLoadingProgressContainer().setVisibility(8);
                C1387210m5s c1387210m5s5 = this.f11222t;
                if (c1387210m5s5 != null) {
                    c1387210m5s5.LIZ();
                }
                H1(1, true);
                getImageLoadFail().setVisibility(0);
                getErrorIcon().setVisibility(8);
                getErrorTitle().setVisibility(8);
                getErrorBtn().setVisibility(8);
                getRequestPermissionContainer().setVisibility(8);
                return;
            case 7:
                this.a.setBackground(this.q);
                getLoadingView().setVisibility(8);
                getLoadingView().playAnimation();
                getLoadingProgressContainer().setVisibility(8);
                C1387210m5s c1387210m5s6 = this.f11222t;
                if (c1387210m5s6 != null) {
                    c1387210m5s6.LIZ();
                }
                H1(1, true);
                getImageLoadFail().setVisibility(8);
                getErrorIcon().setVisibility(8);
                getErrorTitle().setVisibility(8);
                getErrorBtn().setVisibility(8);
                getRequestPermissionContainer().setVisibility(8);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void H1(int i, boolean z) {
        if (i >= this.r || z) {
            this.r = i;
            TextView progressText = getProgressText();
            new StringBuilder();
            String string = getContext().getString(R.string.__res_0x7f1157a7);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(i);
            sb.append('%');
            String strC = O.C(string, StringBuilderCache.release(sb));
            Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
            progressText.setText(strC);
            getProgressBar().setDrawPercentProgress(i / 100.0f);
        }
    }

    public final void D1(LifecycleOwner lifecycleOwner, MutableStateContainer<C1346510l2E> state, C1346500l2D action) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        this.b = state;
        this.c = action;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getErrorBtn(), new ViewOnTouchListenerC1302204wT(100L));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getErrorBtn(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.memories.component.data.MemoriesPlaceHolderView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, MemoriesPlaceHolderView$initView$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(MemoriesPlaceHolderView$initView$1 memoriesPlaceHolderView$initView$1, View view) {
                Function1<Pair<? extends MemoriesPlaceHolderView.StatusType, ? extends View>, Unit> function1;
                int i = C1346470l2A.LIZ[memoriesPlaceHolderView$initView$1.a.d.ordinal()];
                String simpleName = null;
                if (i != 1) {
                    if (i == 2) {
                        MemoriesPlaceHolderView memoriesPlaceHolderView = memoriesPlaceHolderView$initView$1.a;
                        C1346500l2D c1346500l2D = memoriesPlaceHolderView.c;
                        if (c1346500l2D != null && (function1 = c1346500l2D.LIZ) != null) {
                            function1.invoke(new Pair<>(MemoriesPlaceHolderView.StatusType.DEFAULT, memoriesPlaceHolderView));
                        }
                        final MemoriesPlaceHolderView memoriesPlaceHolderView2 = memoriesPlaceHolderView$initView$1.a;
                        IMemoriesDataService.DefaultImpls.loadMoreMemories$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService(), 0, new IMemoryLoadCallback() { // from class: X.0l2B
                            @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
                            public final void onResult(List<? extends Memory> result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                            }

                            @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
                            public final void onEmpty() {
                                MemoriesPlaceHolderView memoriesPlaceHolderView3;
                                C1346500l2D c1346500l2D2;
                                Function1<Pair<? extends MemoriesPlaceHolderView.StatusType, ? extends View>, Unit> function12;
                                List<Aweme> list = MemoriesDataCenter.LIZ;
                                if (((ArrayList) MemoriesDataCenter.LIZ).isEmpty() && (c1346500l2D2 = (memoriesPlaceHolderView3 = memoriesPlaceHolderView2).c) != null && (function12 = c1346500l2D2.LIZ) != null) {
                                    function12.invoke(new Pair<>(MemoriesPlaceHolderView.StatusType.EMPTY, memoriesPlaceHolderView3));
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
                            public final void onError(Throwable e) {
                                Function1<Pair<? extends MemoriesPlaceHolderView.StatusType, ? extends View>, Unit> function12;
                                Intrinsics.checkNotNullParameter(e, "e");
                                MemoriesPlaceHolderView memoriesPlaceHolderView3 = memoriesPlaceHolderView2;
                                C1346500l2D c1346500l2D2 = memoriesPlaceHolderView3.c;
                                if (c1346500l2D2 != null && (function12 = c1346500l2D2.LIZ) != null) {
                                    function12.invoke(new Pair<>(MemoriesPlaceHolderView.StatusType.NET_ERROR, memoriesPlaceHolderView3));
                                }
                            }
                        }, 1, (Object) null);
                    }
                } else {
                    IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
                    Context context = memoriesPlaceHolderView$initView$1.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Activity activityLIZJ = C703150RbK.LIZJ(context);
                    if (activityLIZJ != null) {
                        iComposerServiceComposerService.startCamera(activityLIZJ, CreationDslKt.camera(AFLambdaS386S0000000_28.get$arr$(81)), (EditorComposer) null, (PublishComposer) null, CreationDslKt.bizData(AFLambdaS386S0000000_28.get$arr$(82)), (DataConfig) null, (FeatureConfig) null, (FlowConfig) null, (AlbumComposer) null, (Callback) null);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(memoriesPlaceHolderView$initView$1.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.com3.dat.MemoriesPlaceHolderView$initView$1", "com_ss_android_ugc_aweme_memories_component_data_MemoriesPlaceHolderView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        final TextView secondaryText = getSecondaryText();
        SpannableString spannableString = new SpannableString(secondaryText.getText());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0gOe
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#20D5EC"));
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                SmartRouter.buildRoute(secondaryText.getContext(), "https://api.amemv.com/magic/eco/runtime/release/6555c05f79a3f505e16cfc29?should_full_screen=1&hide_nav_bar=1&auto_play_bgm=1&container_bg_color=%23fcfcfc&loading_bg_color=%23fcfcfc&loading_duration=1000&awe_falcon=sh&_pia_=1&appType=douyin&magic_page_no=1").open();
            }
        }, spannableString.length() - 4, spannableString.length(), 33);
        secondaryText.setMovementMethod(LinkMovementMethod.getInstance());
        secondaryText.setText(spannableString, TextView.BufferType.SPANNABLE);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getAuthorityPermissionBtn(), new ViewOnTouchListenerC1302204wT(100L));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getAuthorityPermissionBtn(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.memories.component.data.MemoriesPlaceHolderView$initView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, MemoriesPlaceHolderView$initView$3.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(MemoriesPlaceHolderView$initView$3 memoriesPlaceHolderView$initView$3, View view) {
                FragmentActivity fragmentActivity;
                memoriesPlaceHolderView$initView$3.getClass();
                Lazy<Keva> lazy = LocalMemoryHelperImpl.LIZLLL;
                LocalMemoryHelperImpl localMemoryHelperImplLIZ = C1387290m60.LIZ();
                localMemoryHelperImplLIZ.setLocalMemoryAuthority(true);
                String simpleName = null;
                ILocalMemoryHelper.DefaultImpls.setUserLocalMemoryAuthority$default(localMemoryHelperImplLIZ, true, null, 2, null);
                Context context = memoriesPlaceHolderView$initView$3.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Activity activityLIZJ = C703150RbK.LIZJ(context);
                if ((activityLIZJ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZJ) != null) {
                    localMemoryHelperImplLIZ.LIZ(fragmentActivity, new ALambdaS502S0200000_29(memoriesPlaceHolderView$initView$3.a, localMemoryHelperImplLIZ, 46));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(memoriesPlaceHolderView$initView$3.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.com3.dat.MemoriesPlaceHolderView$initView$3", "com_ss_android_ugc_aweme_memories_component_data_MemoriesPlaceHolderView$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (this.s) {
            C2268221DjV.LIZ().LJJLIIIJLJLI().zoomViewGroup(getRequestPermissionContainer(), true, false);
            C2268221DjV.LIZ().LJJLIIIJLJLI().zoomViewGroup(getLoadingProgressContainer(), true, false);
        }
        MutableStateContainer mutableStateContainer = this.b;
        if (mutableStateContainer != null) {
            mutableStateContainer.get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.component.data.MemoriesPlaceHolderView$initObserver$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C1346510l2E) obj).LIZ;
                }
            }).observe(lifecycleOwner, Lifecycle.State.STARTED, new ALambdaS913S0100000_29(this, 410));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesPlaceHolderView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = StatusType.DEFAULT;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2474, this, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qp__res_0x7f0a6ee4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = viewGroup;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qpn).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lg0).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qpo).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qpm).setVisibility(8);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 519));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 517));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 518));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 516));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 521));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 525));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 522));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 515));
        this.f11221m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 526));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 520));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 523));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 524));
        this.q = new ColorDrawable(ViewCompat.MEASURED_STATE_MASK);
        this.r = Random.Default.nextInt(10);
        this.s = C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode();
    }
}
