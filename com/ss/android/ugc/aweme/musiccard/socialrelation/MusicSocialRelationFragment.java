package com.ss.android.ugc.aweme.musiccard.socialrelation;

import X.AbstractC2194971Aoe;
import X.C12PS;
import X.C12Y1;
import X.C2194901AoX;
import X.C2196161AqZ;
import X.C2196451Ar2;
import X.C2196531ArA;
import X.C510330Jt6;
import X.C963250b44;
import X.InterfaceC1512505pI;
import Y.AObjectS182S0100000_46;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelperKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.dsp.DspLargeFontUtils;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDErrorView;
import com.ss.android.ugc.aweme.external.ShowFeedDiversionBottomBarScene;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniluna.playlist.MiniLunaQueueName;
import com.ss.android.ugc.aweme.musiccard.MusicCardPlaylistPage;
import com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment;
import com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel;
import com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType;
import com.ss.android.ugc.aweme.musiccard.socialrelation.MusicSocialRelationFragment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.settings.MusicSocialRelationBottomButtonConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class MusicSocialRelationFragment extends BaseMusicCardPlaylistFragment {
    public static final C2196451Ar2 Companion = new C2196451Ar2();
    public final Lazy backgroundListener$delegate;
    public final Lazy diversionScene$delegate;
    public final C2196531ArA eventParams;
    public DuxTextView maskTextView;
    public final AObjectS182S0100000_46 playListUpdateObserver;
    public final MiniLunaQueueName queueName;
    public final ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene;
    public SocialRelationInfo socialRelationInfo;
    public final MusicCardExtensionDialogItemType songItemType;

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public double getPageHeightRatio() {
        return 0.6d;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/musiccard/socialrelation/MusicSocialRelationFragment";
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MusicSocialRelationFragment";
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public C2196531ArA getEventParams() {
        return this.eventParams;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment
    public MiniLunaQueueName getQueueName() {
        return this.queueName;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public ShowFeedDiversionBottomBarScene getShowFeedDiversionBottomBarScene() {
        return this.showFeedDiversionBottomBarScene;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment
    public MusicCardExtensionDialogItemType getSongItemType() {
        return this.songItemType;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public C12PS getBackgroundListener() {
        return (C12PS) this.backgroundListener$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public GuideUseLunaScene getDiversionScene() {
        return (GuideUseLunaScene) this.diversionScene$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public C12Y1 getGuideUseLunaDialogDownLoadButtonConfig() {
        return new C12Y1(MusicSocialRelationBottomButtonConfig.LIZ(), MusicSocialRelationBottomButtonConfig.LIZ(), 12);
    }

    private final void initGradientMaskView() {
        String str;
        int[] iArr = new int[2];
        iArr[1] = 0;
        SocialRelationInfo socialRelationInfo = this.socialRelationInfo;
        if (socialRelationInfo != null) {
            str = socialRelationInfo.d;
        } else {
            str = null;
        }
        iArr[0] = C963250b44.LIZ(str, "#EDFEF6");
        showGradientMaskView(iArr);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public String getPlayerTitle() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        SocialRelationInfo socialRelationInfo = this.socialRelationInfo;
        if (socialRelationInfo != null) {
            str = socialRelationInfo.a;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" 喜欢的音乐");
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void initData() {
        SocialRelationInfo socialRelationInfo;
        super.initData();
        Bundle arguments = getArguments();
        if (arguments != null && (socialRelationInfo = (SocialRelationInfo) arguments.getParcelable(SocialRelationInfo.class.getSimpleName())) != null) {
            this.socialRelationInfo = socialRelationInfo;
        }
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void initViewModel() {
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) C2194901AoX.class);
        ((C2194901AoX) viewModel).v = this.socialRelationInfo;
        setViewModel((AbstractC2194971Aoe) viewModel);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        BaseMusicCardPlaylistViewModel baseMusicCardPlaylistViewModel;
        AbstractC2194971Aoe viewModel = getViewModel();
        if ((viewModel instanceof BaseMusicCardPlaylistViewModel) && (baseMusicCardPlaylistViewModel = (BaseMusicCardPlaylistViewModel) viewModel) != null) {
            baseMusicCardPlaylistViewModel.s.removeObserver(this.playListUpdateObserver);
        }
        super.onDestroy();
    }

    private final void addMaskView() {
        ViewGroup viewGroup;
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            int id = recyclerView.getId();
            View viewGenerateMaskView = generateMaskView();
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, -2);
            layoutParams.bottomToBottom = id;
            layoutParams.leftToLeft = id;
            layoutParams.rightToRight = id;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGenerateMaskView, layoutParams);
            View container = getContainer();
            if ((container instanceof ConstraintLayout) && (viewGroup = (ViewGroup) container) != null) {
                viewGroup.addView(viewGenerateMaskView);
            }
        }
    }

    private final View generateMaskView() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2431, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._36g_res_0x7f0ac37a);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.04hF
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1207804hF.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1207804hF viewOnClickListenerC1207804hF, View view) {
                    String simpleName;
                    viewOnClickListenerC1207804hF.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1207804hF.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mus4.soc7.MusicSocialRelationFragment$generateMaskView$1$1", "com_ss_android_ugc_aweme_musiccard_socialrelation_MusicSocialRelationFragment$generateMaskView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        this.maskTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2nw_res_0x7f0aba3c);
        updateMaskText();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "apply(...)");
        return viewInflate;
    }

    private final void updateMaskText() {
        long songCount;
        BaseMusicCardPlaylistViewModel baseMusicCardPlaylistViewModel;
        SongListInfo songListInfo;
        DuxTextView duxTextView = this.maskTextView;
        if (duxTextView != null) {
            Context context = duxTextView.getContext();
            String string = null;
            if (context != null) {
                Object[] objArr = new Object[1];
                AbstractC2194971Aoe viewModel = getViewModel();
                if ((viewModel instanceof C2194901AoX) && (baseMusicCardPlaylistViewModel = (BaseMusicCardPlaylistViewModel) viewModel) != null && (songListInfo = baseMusicCardPlaylistViewModel.o) != null) {
                    songCount = songListInfo.getSongCount();
                } else {
                    songCount = 0;
                }
                objArr[0] = Long.valueOf(songCount);
                string = context.getString(R.string.__res_0x7f11576a, objArr);
            }
            duxTextView.setText(string);
        }
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public C2196161AqZ createAdapter() {
        C2196161AqZ c2196161AqZ = new C2196161AqZ(this) { // from class: X.1Aqa
            public final C05C6 y;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "interaction");
                this.y = this;
            }

            @Override // X.C2196161AqZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (i == MusicCardExtensionDialogItemType.TYPE_MUSIC_SOCIAL_RELATION_HEAD.getValue()) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2447, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C2196191Aqc(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                if (i == MusicCardExtensionDialogItemType.ITEM_SOCIAL_RELATION_MUSIC.getValue()) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2433, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                    return new C2194371Ang(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.y);
                }
                return super.onCreateBasicViewHolder(parent, i);
            }

            @Override // X.C2196161AqZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                MusicSocialRelationFragment.SocialRelationInfo socialRelationInfo;
                Object objCreateFailure;
                ViewTreeObserver.OnPreDrawListener onPreDrawListener;
                Object objCreateFailure2;
                C2195261Ap7 itemData = (C2195261Ap7) this.mItems.get(i);
                if ((viewHolder instanceof C2196191Aqc) && (itemData instanceof C2195351ApG)) {
                    C2196191Aqc c2196191Aqc = (C2196191Aqc) viewHolder;
                    c2196191Aqc.getClass();
                    Intrinsics.checkNotNullParameter(itemData, "itemData");
                    Object obj = itemData.LIZIZ;
                    if ((obj instanceof MusicSocialRelationFragment.SocialRelationInfo) && (socialRelationInfo = (MusicSocialRelationFragment.SocialRelationInfo) obj) != null) {
                        SmartImageView smartImageView = c2196191Aqc.a;
                        if (smartImageView != null) {
                            smartImageView.setImageURI(socialRelationInfo.b);
                        }
                        List textList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{socialRelationInfo.a, "喜欢的音乐"});
                        TextView textView = c2196191Aqc.b;
                        if (textView != null) {
                            WeakReference<ViewTreeObserver.OnPreDrawListener> weakReference = c2196191Aqc.c;
                            if (weakReference != null && (onPreDrawListener = weakReference.get()) != null) {
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(textView.getViewTreeObserver(), onPreDrawListener);
                                    objCreateFailure2 = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure2);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mus4.soc7.vie.MusicCardSocialRelationHeadHolder", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure2 = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure2);
                                }
                                Result.m1865boximpl(objCreateFailure2);
                            }
                            try {
                                ViewTreeObserver viewTreeObserver = textView.getViewTreeObserver();
                                float f = DspLargeFontUtils.LIZIZ;
                                FontMode fontMode = FontMode.LargeFont115;
                                int iCoerceAtMost = (int) (24 * RangesKt___RangesKt.coerceAtMost(f, fontMode.getFontScale()));
                                int iCoerceAtMost2 = (int) (20 * RangesKt___RangesKt.coerceAtMost(f, fontMode.getFontScale()));
                                Intrinsics.checkNotNullParameter(textList, "textList");
                                textView.setMaxLines(1);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                if (Build.VERSION.SDK_INT >= 26 && iCoerceAtMost > 0 && iCoerceAtMost > iCoerceAtMost2) {
                                    textView.setAutoSizeTextTypeUniformWithConfiguration(iCoerceAtMost2, iCoerceAtMost, 2, 1);
                                }
                                ViewTreeObserverOnPreDrawListenerC1077080e1f viewTreeObserverOnPreDrawListenerC1077080e1f = new ViewTreeObserverOnPreDrawListenerC1077080e1f(textView, textList, 0);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(textView.getViewTreeObserver(), viewTreeObserverOnPreDrawListenerC1077080e1f);
                                c2196191Aqc.c = new WeakReference<>(viewTreeObserverOnPreDrawListenerC1077080e1f);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, viewTreeObserverOnPreDrawListenerC1077080e1f);
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mus4.soc7.vie.MusicCardSocialRelationHeadHolder", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Result.m1865boximpl(objCreateFailure);
                        }
                        TextView textView2 = c2196191Aqc.b;
                        if (textView2 != null) {
                            textView2.setText(CollectionsKt___CollectionsKt.joinToString$default(textList, "", null, null, 0, null, null, 62, null));
                        }
                        ImageView imageView = c2196191Aqc.d;
                        if (imageView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: X.08Sn
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ViewEventTracker.onViewClick(view);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view);
                                    } else {
                                        OperateMonitor.onClick(view, ViewOnClickListenerC2162608Sn.class.getName());
                                        LIZ(this, view);
                                    }
                                }

                                public static void LIZ(ViewOnClickListenerC2162608Sn viewOnClickListenerC2162608Sn, View view) {
                                    String simpleName;
                                    viewOnClickListenerC2162608Sn.getClass();
                                    Activity activityLIZJ = C2189431Afi.LIZJ(view);
                                    if (activityLIZJ != null) {
                                        DuxPopover.Builder builder = new DuxPopover.Builder(activityLIZJ);
                                        builder.setUseDefaultView(true);
                                        builder.setNeedArrow(true);
                                        builder.setBubbleText("只有已公开的红心歌单才会被展示");
                                        DuxPopover duxPopoverBuild = builder.build();
                                        Intrinsics.checkNotNull(view);
                                        PopoverHelperKt.showPopoverSmartly(duxPopoverBuild, view, 48, true, 0.0f, 0, 0, false);
                                    }
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(System.currentTimeMillis());
                                            sb.append(",2,");
                                            sb.append(viewOnClickListenerC2162608Sn.toString());
                                            sb.append(',');
                                            if (view == null) {
                                                simpleName = null;
                                            } else {
                                                simpleName = view.getClass().getSimpleName();
                                            }
                                            sb.append(simpleName);
                                            sb.append(',');
                                            sb.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mus4.soc7.vie.MusicCardSocialRelationHeadHolder$bind$2", "com_ss_android_ugc_aweme_musiccard_socialrelation_viewholder_MusicCardSocialRelationHeadHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                }
                super.onBindBasicViewHolder(viewHolder, i);
            }
        };
        c2196161AqZ.o = new InterfaceC1512505pI() { // from class: X.1ArS
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                AbstractC2194971Aoe viewModel = this.a.getViewModel();
                if (viewModel != null) {
                    viewModel.loadMore();
                }
            }
        };
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060192);
        c2196161AqZ.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        c2196161AqZ.c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setAdapter(c2196161AqZ);
        }
        return c2196161AqZ;
    }

    public final HashMap<String, String> getLinkExtraParams() {
        String str;
        BaseMusicCardPlaylistViewModel baseMusicCardPlaylistViewModel;
        SongListInfo songListInfo;
        SongListOwnerInfo ownerInfo;
        String secUid;
        HashMap<String, String> map = new HashMap<>();
        SocialRelationInfo socialRelationInfo = this.socialRelationInfo;
        String str2 = "";
        if (socialRelationInfo == null || (str = socialRelationInfo.c) == null) {
            str = "";
        }
        map.put("force_insert_anchor_type", str);
        AbstractC2194971Aoe viewModel = getViewModel();
        if ((viewModel instanceof BaseMusicCardPlaylistViewModel) && (baseMusicCardPlaylistViewModel = (BaseMusicCardPlaylistViewModel) viewModel) != null && (songListInfo = baseMusicCardPlaylistViewModel.o) != null && (ownerInfo = songListInfo.getOwnerInfo()) != null && (secUid = ownerInfo.getSecUid()) != null) {
            str2 = secUid;
        }
        map.put("social_anchor_secuid", str2);
        return map;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public HashMap<String, String> getToLunaEventParams() {
        String str;
        String str2;
        String str3;
        HashMap<String, String> map = new HashMap<>();
        MusicCardExtensionDialogContext pageContext = getPageContext();
        if (pageContext != null && (str3 = pageContext.f9595m) != null) {
            map.put("from_action", str3);
        }
        SocialRelationInfo socialRelationInfo = this.socialRelationInfo;
        if (socialRelationInfo != null && (str = socialRelationInfo.c) != null) {
            if (Intrinsics.areEqual(str, "highvalue_follow_like")) {
                str2 = "high_value_relation";
            } else {
                str2 = "mutual_friend";
            }
            map.put("relation_type", str2);
            if (getDiversionScene() == GuideUseLunaScene.MINI_MUSIC_SOCIAL_RELATION) {
                map.put("dsp_type", "mini");
            }
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void observeLiveData() {
        BaseMusicCardPlaylistViewModel baseMusicCardPlaylistViewModel;
        BaseMusicCardPlaylistViewModel baseMusicCardPlaylistViewModel2;
        super.observeLiveData();
        AbstractC2194971Aoe viewModel = getViewModel();
        if ((viewModel instanceof C2194901AoX) && (baseMusicCardPlaylistViewModel2 = (BaseMusicCardPlaylistViewModel) viewModel) != null) {
            baseMusicCardPlaylistViewModel2.r.observe(this, new C510330Jt6(new ALambdaS930S0100000_46(this, 688)));
        }
        AbstractC2194971Aoe viewModel2 = getViewModel();
        if ((viewModel2 instanceof BaseMusicCardPlaylistViewModel) && (baseMusicCardPlaylistViewModel = (BaseMusicCardPlaylistViewModel) viewModel2) != null) {
            baseMusicCardPlaylistViewModel.s.observeForever(this.playListUpdateObserver);
        }
    }

    public MusicSocialRelationFragment() {
        String page = MusicCardPlaylistPage.PAGE_FEED_FRIEND_PLAYLIST.getPage();
        EnterMiniMethod.Companion.getClass();
        this.eventParams = new C2196531ArA(page, EnterMiniMethod.FEED_FRIEND_PLAYLIST);
        this.queueName = MiniLunaQueueName.FEED_FRIEND_PLAYLIST;
        this.backgroundListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 931));
        this.diversionScene$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 932));
        this.showFeedDiversionBottomBarScene = ShowFeedDiversionBottomBarScene.FEED_SOCIAL_RELATION_PLAYLIST;
        this.songItemType = MusicCardExtensionDialogItemType.ITEM_SOCIAL_RELATION_MUSIC;
        this.playListUpdateObserver = new AObjectS182S0100000_46(this, 180);
        setEnableListScroll(false);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void handleLoadMoreStateChange(boolean z) {
        C2196161AqZ adapter;
        super.handleLoadMoreStateChange(z);
        if (!z && (adapter = getAdapter()) != null) {
            adapter.setShowFooter(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment
    public void updateUICheckFakeData(boolean z) {
        super.updateUICheckFakeData(z);
        if (!z) {
            addMaskView();
        }
    }

    private final void adaptForLargeFont(View view) {
        ViewGroup viewGroup;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            Lazy lazy = com.ss.android.ugc.aweme.ui.DspLargeFontUtils.LIZ;
            com.ss.android.ugc.aweme.ui.DspLargeFontUtils.LIZ(viewGroup, getComplianceView());
        }
        MDErrorView errorView = getErrorView();
        if (errorView != null) {
            errorView.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        initGradientMaskView();
        View diversionAreaPlaceholder = getDiversionAreaPlaceholder();
        if (diversionAreaPlaceholder != null) {
            diversionAreaPlaceholder.setVisibility(8);
        }
        setDiversionAreaPlaceholder(null);
        adaptForLargeFont(view);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistFragment, com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void onDiversion(boolean z) {
        C2196451Ar2 c2196451Ar2 = Companion;
        MusicCardExtensionDialogContext pageContext = getPageContext();
        GuideUseLunaScene diversionScene = getDiversionScene();
        HashMap<String, String> linkExtraParams = getLinkExtraParams();
        c2196451Ar2.getClass();
        C2196451Ar2.LIZ(null, pageContext, z, diversionScene, linkExtraParams);
    }

    public static final class SocialRelationInfo implements Parcelable {
        public static final Parcelable.Creator<SocialRelationInfo> CREATOR = new Parcelable.Creator<SocialRelationInfo>() { // from class: X.1ArE
            @Override // android.os.Parcelable.Creator
            public final MusicSocialRelationFragment.SocialRelationInfo[] newArray(int i) {
                return new MusicSocialRelationFragment.SocialRelationInfo[i];
            }

            @Override // android.os.Parcelable.Creator
            public final MusicSocialRelationFragment.SocialRelationInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MusicSocialRelationFragment.SocialRelationInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }
        };
        public final String a;
        public final String b;
        public final String c;
        public final String d;

        public final Object[] LIZ() {
            return new Object[]{this.a, this.b, this.c, this.d};
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SocialRelationInfo) {
                return CheckNpe.checkEqual(((SocialRelationInfo) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("MusicSocialRelationFragment$SocialRelationInfo:%s,%s,%s,%s", LIZ());
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.a);
            dest.writeString(this.b);
            dest.writeString(this.c);
            dest.writeString(this.d);
        }

        public SocialRelationInfo(String friendsName, String friendsAvatar, String forceInsertAnchorType, String maskColor) {
            Intrinsics.checkNotNullParameter(friendsName, "friendsName");
            Intrinsics.checkNotNullParameter(friendsAvatar, "friendsAvatar");
            Intrinsics.checkNotNullParameter(forceInsertAnchorType, "forceInsertAnchorType");
            Intrinsics.checkNotNullParameter(maskColor, "maskColor");
            this.a = friendsName;
            this.b = friendsAvatar;
            this.c = forceInsertAnchorType;
            this.d = maskColor;
        }
    }
}
