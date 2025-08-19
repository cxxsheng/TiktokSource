package com.ss.android.ugc.aweme.memories.player.component.holders;

import O.O;
import X.C0SZ2;
import X.C0XNL;
import X.C1346460l29;
import X.C1346520l2F;
import X.C1387210m5s;
import X.C2268221DjV;
import X.C427150GiE;
import X.C703150RbK;
import X.ViewOnTouchListenerC1302204wT;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder;
import com.ss.android.ugc.aweme.memories.player.model.MemoriesFeedParams;
import com.ss.android.ugc.aweme.memories.ui.widget.LineProgressBar;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.port.ViewZoomUtils;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.UIConfig;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes24.dex */
public final class LoadingPlaceHolder extends BaseFeedViewHolder {
    public final VideoViewHolderProducerParams h;
    public PlaceholderAweme i;
    public final View j;
    public StatusType k;
    public StatusType l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f11230m;
    public final TextView n;
    public final TextView o;
    public final LottieAnimationView p;
    public final ViewGroup q;
    public final ViewGroup r;
    public final LineProgressBar s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f11231t;
    public final ColorDrawable u;
    public int v;
    public C1387210m5s w;

    @Override // X.InterfaceC1654930t3g
    public final void doAdaptation() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        return -2000;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPause() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResume() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes22.dex */
    public static final class StatusType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StatusType[] $VALUES;
        public static final StatusType DEFAULT;
        public static final StatusType EMPTY;
        public static final StatusType NET_ERROR;
        public static final StatusType REQUEST_PERMISSION;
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
            StatusType[] statusTypeArr = {statusType, statusType2, statusType3, statusType4};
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

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return this.h.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        Context context = this.h.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.Aweme r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            boolean r1 = r3 instanceof com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme
            r0 = 0
            if (r1 == 0) goto L3a
            com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme r3 = (com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme) r3
        La:
            r2.i = r3
            com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder$StatusType r0 = r2.k
            r2.l = r0
            if (r3 == 0) goto L37
            com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme$StatusType r0 = r3.getType()
            if (r0 == 0) goto L37
            int[] r1 = X.C1346520l2F.LIZIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L34
            r0 = 2
            if (r1 == r0) goto L31
            r0 = 3
            if (r1 != r0) goto L37
            com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder$StatusType r0 = com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder.StatusType.REQUEST_PERMISSION
        L2b:
            r2.k = r0
            r2.LJIILIIL(r0)
            return
        L31:
            com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder$StatusType r0 = com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder.StatusType.NET_ERROR
            goto L2b
        L34:
            com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder$StatusType r0 = com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder.StatusType.EMPTY
            goto L2b
        L37:
            com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder$StatusType r0 = com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder.StatusType.DEFAULT
            goto L2b
        L3a:
            r3 = r0
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder.bind(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        Mob mob;
        MemoriesFeedParams memoriesFeedParams;
        if (this.k == StatusType.REQUEST_PERMISSION) {
            FeedParam feedParamP = this.h.LIZLLL.getFeedParamP();
            LaunchConfig launchConfig = null;
            if ((feedParamP instanceof MemoriesFeedParams) && (memoriesFeedParams = (MemoriesFeedParams) feedParamP) != null) {
                launchConfig = memoriesFeedParams.getLaunchConfig();
            }
            if (launchConfig != null && ((mob = launchConfig.getMob()) == null || mob.getMobTitle() == null)) {
                launchConfig.getScene();
            }
            MemoriesPlayerMob.LJII("agreement_card", launchConfig);
        }
    }

    public LoadingPlaceHolder(VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.h = params;
        View view = params.LIZ;
        this.j = view;
        StatusType statusType = StatusType.DEFAULT;
        this.k = statusType;
        this.l = statusType;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qpn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f11230m = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qpo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.n = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qpm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.o = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qp9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.p = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dr4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.q = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m9o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.clm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2my_res_0x7f0aba15);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        final TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dp4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.r = viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.progress_bar);
        LineProgressBar lineProgressBar = (LineProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        lineProgressBar.setProgressColor(-1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "apply(...)");
        this.s = lineProgressBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3en_res_0x7f0abf13);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.f11231t = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        this.u = new ColorDrawable(ViewCompat.MEASURED_STATE_MASK);
        this.v = Random.Default.nextInt(10);
        boolean zIsFontScaleMode = C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode();
        LJIILIIL(this.k);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView, new ViewOnTouchListenerC1302204wT(100L));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view2) {
                int i = C1346460l29.LIZ[LoadingPlaceHolder.this.k.ordinal()];
                String simpleName = null;
                if (i != 1) {
                    if (i == 2) {
                        LoadingPlaceHolder.this.LJIILIIL(StatusType.DEFAULT);
                        final LoadingPlaceHolder loadingPlaceHolder = LoadingPlaceHolder.this;
                        IMemoriesDataService.DefaultImpls.loadMoreMemories$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService(), 0, new WeakReference(new IMemoryLoadCallback() { // from class: X.0l2G
                            @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
                            public final void onResult(List<? extends Memory> result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                            }

                            @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
                            public final void onEmpty() {
                                List<Aweme> list = MemoriesDataCenter.LIZ;
                                if (((ArrayList) MemoriesDataCenter.LIZ).isEmpty()) {
                                    LoadingPlaceHolder loadingPlaceHolder2 = loadingPlaceHolder;
                                    PlaceholderAweme placeholderAweme = loadingPlaceHolder2.i;
                                    if (placeholderAweme != null) {
                                        placeholderAweme.setType(PlaceholderAweme.StatusType.EMPTY);
                                    } else {
                                        placeholderAweme = null;
                                    }
                                    loadingPlaceHolder2.bind(placeholderAweme);
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
                            public final void onError(Throwable e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                LoadingPlaceHolder loadingPlaceHolder2 = loadingPlaceHolder;
                                PlaceholderAweme placeholderAweme = loadingPlaceHolder2.i;
                                if (placeholderAweme != null) {
                                    placeholderAweme.setType(PlaceholderAweme.StatusType.NET_ERROR);
                                } else {
                                    placeholderAweme = null;
                                }
                                loadingPlaceHolder2.bind(placeholderAweme);
                            }
                        }), 1, (Object) null);
                    }
                } else {
                    IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
                    Activity activityLIZJ = C703150RbK.LIZJ(LoadingPlaceHolder.this.getContext());
                    if (activityLIZJ != null) {
                        IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, activityLIZJ, CreationDslKt.camera(AFLambdaS386S0000000_28.get$arr$(83)), null, null, CreationDslKt.bizData(new ALambdaS912S0100000_28(LoadingPlaceHolder.this, 229)), null, null, null, 224, null);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.pl.com3.hol1.LoadingPlaceHolder$1", "com_ss_android_ugc_aweme_memories_player_component_holders_LoadingPlaceHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        SpannableString spannableString = new SpannableString(textView2.getText());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0gOf
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#20D5EC"));
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                SmartRouter.buildRoute(textView2.getContext(), "https://api.amemv.com/magic/eco/runtime/release/6555c05f79a3f505e16cfc29?should_full_screen=1&hide_nav_bar=1&auto_play_bgm=1&container_bg_color=%23fcfcfc&loading_bg_color=%23fcfcfc&loading_duration=1000&awe_falcon=sh&_pia_=1&appType=douyin&magic_page_no=1").open();
            }
        }, spannableString.length() - 4, spannableString.length(), 33);
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        textView2.setText(spannableString, TextView.BufferType.SPANNABLE);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ViewOnTouchListenerC1302204wT(100L));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass3.class.getName());
                    LIZ(this, view2);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0036 A[PHI: r3
              0x0036: PHI (r3v4 androidx.fragment.app.FragmentActivity) = (r3v1 androidx.fragment.app.FragmentActivity), (r3v5 androidx.fragment.app.FragmentActivity) binds: [B:9:0x0034, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder.AnonymousClass3 r6, android.view.View r7) {
                /*
                    r6.getClass()
                    kotlin.Lazy<com.bytedance.keva.Keva> r0 = com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl.LIZLLL
                    com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl r5 = X.C1387290m60.LIZ()
                    r1 = 1
                    r5.setLocalMemoryAuthority(r1)
                    r4 = 0
                    r0 = 2
                    com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper.DefaultImpls.setUserLocalMemoryAuthority$default(r5, r1, r4, r0, r4)
                    com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder r0 = com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder.this
                    com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r0.h
                    X.0tB6 r0 = r0.LIZLLL
                    androidx.fragment.app.Fragment r0 = r0.getFragmentP()
                    if (r0 == 0) goto L24
                    androidx.fragment.app.FragmentActivity r3 = r0.getActivity()
                    if (r3 != 0) goto L36
                L24:
                    com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder r0 = com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder.this
                    android.content.Context r0 = r0.getContext()
                    android.app.Activity r3 = X.C703150RbK.LIZJ(r0)
                    boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
                    if (r0 == 0) goto L42
                    androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
                    if (r3 == 0) goto L42
                L36:
                    com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder r2 = com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder.this
                    kotlin.jvm.internal.ALambdaS502S0200000_29 r1 = new kotlin.jvm.internal.ALambdaS502S0200000_29
                    r0 = 49
                    r1.<init>(r5, r2, r0)
                    r5.LIZ(r3, r1)
                L42:
                    X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L8e
                    boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L8e
                    if (r0 == 0) goto L9a
                    X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L8e
                    boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L8e
                    if (r0 == 0) goto L9a
                    java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L8e
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L8e
                    r2.<init>()     // Catch: java.lang.Exception -> L8e
                    long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L8e
                    r2.append(r0)     // Catch: java.lang.Exception -> L8e
                    java.lang.String r0 = ",2,"
                    r2.append(r0)     // Catch: java.lang.Exception -> L8e
                    java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> L8e
                    r2.append(r0)     // Catch: java.lang.Exception -> L8e
                    r1 = 44
                    r2.append(r1)     // Catch: java.lang.Exception -> L8e
                    if (r7 == 0) goto L7b
                    java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> L8e
                    java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> L8e
                L7b:
                    r2.append(r4)     // Catch: java.lang.Exception -> L8e
                    r2.append(r1)     // Catch: java.lang.Exception -> L8e
                    r2.append(r3)     // Catch: java.lang.Exception -> L8e
                    java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L8e
                    X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L8e
                    r0.LIZ(r1)     // Catch: java.lang.Exception -> L8e
                    return
                L8e:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.mem1.pl.com3.hol1.LoadingPlaceHolder$3"
                    java.lang.String r2 = "com_ss_android_ugc_aweme_memories_player_component_holders_LoadingPlaceHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                L9a:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder.AnonymousClass3.LIZ(com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder$3, android.view.View):void");
            }
        });
        if (zIsFontScaleMode) {
            ViewZoomUtils viewZoomUtils = ViewZoomUtils.LIZ;
            ViewZoomUtils.LIZJ(1.0f, 1.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, true, false);
            C2268221DjV.LIZ().LJJLIIIJLJLI().zoomViewGroup(viewGroup, true, false);
            textView2.setPadding(C427150GiE.LIZ(20.0d), 0, C427150GiE.LIZ(20.0d), 0);
            C2268221DjV.LIZ().LJJLIIIJLJLI().zoomViewGroup(viewGroup2, true, false);
        }
    }

    public final void LJIILIIL(StatusType statusType) {
        LifecycleOwner lifecycleOwner;
        MemoriesFeedParams memoriesFeedParams;
        LaunchConfig launchConfig;
        UIConfig ui;
        this.k = statusType;
        int i = C1346520l2F.LIZ[statusType.ordinal()];
        String string = null;
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 4) {
                    this.j.setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f080cfa));
                    this.p.setVisibility(8);
                    this.p.cancelAnimation();
                    this.r.setVisibility(8);
                    C1387210m5s c1387210m5s = this.w;
                    if (c1387210m5s != null) {
                        c1387210m5s.LIZ();
                    }
                    LJIILJJIL(1, true);
                    this.f11230m.setVisibility(8);
                    this.n.setVisibility(8);
                    this.o.setVisibility(8);
                    this.q.setVisibility(0);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            this.j.setBackground(this.u);
            this.p.setVisibility(8);
            this.p.cancelAnimation();
            this.r.setVisibility(8);
            C1387210m5s c1387210m5s2 = this.w;
            if (c1387210m5s2 != null) {
                c1387210m5s2.LIZ();
            }
            LJIILJJIL(1, true);
            this.f11230m.setVisibility(0);
            this.n.setVisibility(0);
            this.o.setVisibility(0);
            this.f11230m.setImageResource(statusType.getIcon());
            FeedParam feedParamP = this.h.LIZLLL.getFeedParamP();
            if ((feedParamP instanceof MemoriesFeedParams) && (memoriesFeedParams = (MemoriesFeedParams) feedParamP) != null && (launchConfig = memoriesFeedParams.getLaunchConfig()) != null && (ui = launchConfig.getUi()) != null) {
                string = ui.getPlayerEmptyText();
            }
            TextView textView = this.n;
            if (string == null) {
                string = this.h.LIZ.getContext().getString(statusType.getTitle(), "往年今日");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView.setText(string);
            this.o.setText(statusType.getBtnText());
            this.q.setVisibility(8);
            return;
        }
        if (this.l == StatusType.REQUEST_PERMISSION) {
            this.j.setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f080cfa));
            if (this.w == null) {
                Activity activityP = this.h.LIZLLL.getActivityP();
                if (!(activityP instanceof FragmentActivity) || (lifecycleOwner = (ComponentActivity) activityP) == null) {
                    lifecycleOwner = this.h.LJ;
                }
                C1387210m5s c1387210m5s3 = new C1387210m5s(lifecycleOwner);
                c1387210m5s3.LJFF = new C0SZ2() { // from class: X.0m5u
                    @Override // X.C0SZ2
                    public final void LIZ() {
                        int i2 = this.LIZ.v;
                        Random.Default r2 = Random.Default;
                        this.LIZ.LJIILJJIL(RangesKt___RangesKt.coerceAtMost(i2 + r2.nextInt(5), r2.nextInt(90, 98)), false);
                    }
                };
                this.w = c1387210m5s3;
            }
            C1387210m5s c1387210m5s4 = this.w;
            Intrinsics.checkNotNull(c1387210m5s4);
            if (!c1387210m5s4.LJ.get()) {
                c1387210m5s4.LJ.set(true);
                c1387210m5s4.LIZJ.post(c1387210m5s4.LIZLLL);
            }
            this.p.setVisibility(8);
            this.p.cancelAnimation();
            this.r.setVisibility(0);
        } else {
            this.j.setBackground(this.u);
            this.p.setVisibility(0);
            this.p.playAnimation();
            this.r.setVisibility(8);
        }
        this.f11230m.setVisibility(8);
        this.n.setVisibility(8);
        this.o.setVisibility(8);
        this.q.setVisibility(8);
    }

    public final void LJIILJJIL(int i, boolean z) {
        if (i >= this.v || z) {
            this.v = i;
            TextView textView = this.f11231t;
            new StringBuilder();
            String string = getContext().getString(R.string.__res_0x7f1157a7);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(i);
            sb.append('%');
            String strC = O.C(string, StringBuilderCache.release(sb));
            Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
            textView.setText(strC);
            this.s.setDrawPercentProgress(i / 100.0f);
        }
    }
}
