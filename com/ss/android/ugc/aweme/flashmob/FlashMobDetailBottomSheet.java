package com.ss.android.ugc.aweme.flashmob;

import X.AbstractC1335630kkg;
import X.C05VE;
import X.C098S;
import X.C0XNL;
import X.C1056630dUg;
import X.C1068940doX;
import X.C1170704bG;
import X.C1335620kkf;
import X.C1335640kkh;
import X.C1338250kou;
import X.C1338260kov;
import X.C1338340kp3;
import X.C1379405Lh;
import X.C1690690tzM;
import X.C1892540zEv;
import X.C21629419e5;
import X.C216900lo;
import X.C831970Wdc;
import X.C840160Wqp;
import X.C846703Ck;
import X.C853520XTn;
import X.InterfaceC1335730kkq;
import X.InterfaceC1335740kkr;
import X.InterfaceC1338150kok;
import X.InterfaceC2209508eQ;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.titlebar.DuxNormalTitleBar;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DeleteItemParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.CurPlayVideoRecord;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobMobHelper;
import com.ss.android.ugc.aweme.sticker.flash.detail.FlashMobDetailViewModel;
import com.ss.android.ugc.aweme.sticker.flashmob.FlashMobTypeExtraData;
import com.ss.android.ugc.aweme.trends.ab.FlashMobDetailBottomSheetPadUiFix;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS251S0300000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class FlashMobDetailBottomSheet extends AbsFlashMobDetailBottomSheet {
    public C1335620kkf awemeListAdapter;
    public String cid;
    public FlashMobDetailCommonData commonMobData;
    public float curPanelOffset;
    public InterfaceC1335740kkr detailModel;
    public Dialog dialogSelf;
    public CompositeDisposable disposes;
    public FlashMobDetailHeaderHolder headerViewHolder;
    public InteractStickerParams interactStickerParams;
    public InteractStickerStruct interactStickerStruct;
    public InterfaceC2209508eQ onCommentTransYStartListener;
    public Function1<? super View, Unit> onCreateFlashMob;
    public Function1<? super View, Unit> onJoinFlashMob;
    public OnShowHeightChangeListener onShowHeightChangeListener;
    public long showTimeStamp = System.currentTimeMillis();
    public final Lazy panelHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 256));
    public final Lazy dragHeaderHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 253));
    public final Lazy listView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 258));
    public final Lazy loadingView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 259));
    public final Lazy bottomLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 251));
    public final Lazy joinButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 254));
    public final Lazy createButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 252));
    public final InterfaceC1335730kkq closeFlashMobDetailCallback = new InterfaceC1335730kkq() { // from class: X.0kp4
    };
    public final Lazy feedAndSheetBridge$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 257));

    public static void android_widget_LinearLayout_fork_by_sceneContext_setId(LinearLayout linearLayout, int i) {
        linearLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.ss.android.ugc.aweme.flashmob.FlashMobDetailBottomSheet.configBottomLayoutActivityStyle()");
    }

    public static void com_bytedance_ies_dmt_ui_widget_DmtTextView_fork_by_sceneContext_setId(DmtTextView dmtTextView, int i) {
        dmtTextView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(dmtTextView, "com.ss.android.ugc.aweme.flashmob.FlashMobDetailBottomSheet.configBottomLayoutActivityStyle()");
    }

    public static void com_bytedance_lighten_loader_SmartImageView_fork_by_sceneContext_setId(SmartImageView smartImageView, int i) {
        smartImageView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(smartImageView, "com.ss.android.ugc.aweme.flashmob.FlashMobDetailBottomSheet.configRedPacketBackground()");
    }

    @Override // com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet
    public FlashMobDetailCommonData getCommonMobData() {
        return this.commonMobData;
    }

    @Override // com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet
    public InterfaceC1335740kkr getDetailModel() {
        return this.detailModel;
    }

    @Override // com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet
    public CompositeDisposable getDisposes() {
        return this.disposes;
    }

    @Override // com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet
    public InteractStickerParams getInteractStickerParams() {
        return this.interactStickerParams;
    }

    @Override // com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet
    public Function1<View, Unit> getOnCreateFlashMob() {
        return this.onCreateFlashMob;
    }

    @Override // com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet
    public Function1<View, Unit> getOnJoinFlashMob() {
        return this.onJoinFlashMob;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    private final LinearLayout getBottomLayout() {
        return (LinearLayout) this.bottomLayout$delegate.getValue();
    }

    private final DmtTextView getCreateButton() {
        return (DmtTextView) this.createButton$delegate.getValue();
    }

    private final C846703Ck getFeedAndSheetBridge() {
        return (C846703Ck) this.feedAndSheetBridge$delegate.getValue();
    }

    private final DmtTextView getJoinButton() {
        return (DmtTextView) this.joinButton$delegate.getValue();
    }

    private final C05VE getListView() {
        return (C05VE) this.listView$delegate.getValue();
    }

    private final C1379405Lh getLoadingView() {
        return (C1379405Lh) this.loadingView$delegate.getValue();
    }

    private final void hideUI() {
        View view;
        FlashMobDetailHeaderHolder flashMobDetailHeaderHolder = this.headerViewHolder;
        if (flashMobDetailHeaderHolder != null && (view = flashMobDetailHeaderHolder.itemView) != null) {
            view.setVisibility(4);
        }
        mobPanelStayDuration();
    }

    public final FlashMobDetailViewModel getDetailModelImpl$follow_shot_impl_release() {
        InterfaceC1335740kkr detailModel = getDetailModel();
        if (detailModel instanceof FlashMobDetailViewModel) {
            return (FlashMobDetailViewModel) detailModel;
        }
        return null;
    }

    public final int getDragHeaderHeight() {
        return ((Number) this.dragHeaderHeight$delegate.getValue()).intValue();
    }

    public final int getPanelHeight() {
        return ((Number) this.panelHeight$delegate.getValue()).intValue();
    }

    private final void handleStatusBarColor() {
        Window window;
        Window window2;
        Dialog dialog = this.dialogSelf;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            Dialog dialog2 = this.dialogSelf;
            if (dialog2 != null) {
                window2 = dialog2.getWindow();
            } else {
                window2 = null;
            }
            C853520XTn.LJFF(window2);
            C853520XTn.LJIIIIZZ(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(window.getContext(), R.color.BGPrimary));
            C853520XTn.LJIIJ(window, true);
        }
    }

    private final boolean needFeedVideoScale() {
        Boolean boolValueOf;
        if (ABManager.getInstance().getBooleanValue(true, "flash_mob_panel_feed_scale", 31744, false)) {
            FlashMobDetailCommonData commonMobData = getCommonMobData();
            if (commonMobData != null) {
                boolValueOf = Boolean.valueOf(commonMobData.isFullPage());
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZ(boolValueOf)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Dialog dialog;
        Window window;
        FlashMobDetailCommonData commonMobData;
        super.onStop();
        if ((needFeedVideoScale() || ((commonMobData = getCommonMobData()) != null && commonMobData.isFullPage())) && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f12033d);
        }
    }

    private final void checkResumePlayWhenDismiss() {
        String enterFrom;
        FlashMobDetailCommonData commonMobData = getCommonMobData();
        if (commonMobData != null && commonMobData.isFullPage()) {
            if (C216900lo.LIZ) {
                C846703Ck feedAndSheetBridge = getFeedAndSheetBridge();
                if (feedAndSheetBridge != null) {
                    FlashMobDetailCommonData commonMobData2 = getCommonMobData();
                    if (commonMobData2 == null || (enterFrom = commonMobData2.getEnterFrom()) == null) {
                        enterFrom = "";
                    }
                    feedAndSheetBridge.a = false;
                    feedAndSheetBridge.b.setValue(TuplesKt.to(enterFrom, Boolean.FALSE));
                    return;
                }
                return;
            }
            FlashMobDetailCommonData commonMobData3 = getCommonMobData();
            if (commonMobData3 != null && commonMobData3.isPlaying()) {
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
            }
        }
    }

    private final void mobPanelStayDuration() {
        String authorUid;
        String enterFrom;
        Integer awemeType;
        String relationTag;
        String text;
        Long creatorUid;
        String id;
        boolean zIsFromPublishCard;
        String videoId = CurPlayVideoRecord.INSTANCE.getVideoId();
        FlashMobDetailCommonData commonMobData = getCommonMobData();
        String activityMobJson = null;
        if (commonMobData != null) {
            authorUid = commonMobData.getAuthorUid();
        } else {
            authorUid = null;
        }
        FlashMobDetailCommonData commonMobData2 = getCommonMobData();
        if (commonMobData2 != null) {
            enterFrom = commonMobData2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        FlashMobDetailCommonData commonMobData3 = getCommonMobData();
        if (commonMobData3 != null) {
            awemeType = commonMobData3.getAwemeType();
        } else {
            awemeType = null;
        }
        FlashMobDetailCommonData commonMobData4 = getCommonMobData();
        if (commonMobData4 != null) {
            relationTag = commonMobData4.getRelationTag();
        } else {
            relationTag = null;
        }
        FlashMobDetailCommonData commonMobData5 = getCommonMobData();
        if (commonMobData5 != null) {
            text = commonMobData5.getText();
        } else {
            text = null;
        }
        FlashMobDetailCommonData commonMobData6 = getCommonMobData();
        if (commonMobData6 != null) {
            creatorUid = commonMobData6.getCreatorUid();
        } else {
            creatorUid = null;
        }
        FlashMobDetailCommonData commonMobData7 = getCommonMobData();
        if (commonMobData7 != null) {
            id = commonMobData7.getId();
        } else {
            id = null;
        }
        FlashMobDetailCommonData commonMobData8 = getCommonMobData();
        if (commonMobData8 != null) {
            zIsFromPublishCard = commonMobData8.isFromPublishCard();
        } else {
            zIsFromPublishCard = false;
        }
        FlashMobDetailCommonData commonMobData9 = getCommonMobData();
        if (commonMobData9 != null) {
            activityMobJson = commonMobData9.getActivityMobJson();
        }
        FlashMobMobHelper.LIZ("flash_mob_detail_duration", videoId, authorUid, enterFrom, awemeType, relationTag, text, creatorUid, id, zIsFromPublishCard, activityMobJson, new ALambdaS912S0100000_28(this, 137));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        ViewParent parent;
        ViewGroup viewGroup;
        ViewParent parent2;
        Window window;
        ViewParent parent3;
        ViewParent parent4;
        ViewParent parent5;
        ViewParent parent6;
        super.onStart();
        View view = getView();
        ViewGroup viewGroup2 = null;
        if (view != null && (parent5 = view.getParent()) != null && (parent6 = parent5.getParent()) != null) {
            parent = parent6.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        configRedPacketBackground(viewGroup);
        View view2 = getView();
        if (view2 != null && (parent3 = view2.getParent()) != null && (parent4 = parent3.getParent()) != null) {
            parent2 = parent4.getParent();
        } else {
            parent2 = null;
        }
        if (parent2 instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) parent2;
        }
        configBackground(viewGroup2);
        FlashMobDetailCommonData commonMobData = getCommonMobData();
        if (commonMobData != null && commonMobData.isFullPage()) {
            handleStatusBarColor();
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setWindowAnimations(R.style.__res_0x7f12033d);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet
    public void showUI() {
        View view;
        String configTitle;
        FlashMobInfoStruct flashMobInfoStruct;
        long j;
        FlashMobInfoStruct flashMobInfoStruct2;
        FlashMobDetailHeaderHolder flashMobDetailHeaderHolder = this.headerViewHolder;
        if (flashMobDetailHeaderHolder != null) {
            LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
            FlashMobDetailCommonData commonMobData = getCommonMobData();
            String configTitle2 = null;
            if (commonMobData != null) {
                configTitle = commonMobData.getConfigTitle();
            } else {
                configTitle = null;
            }
            if (loaderUtil.isNotNullOrEmpty(configTitle)) {
                FlashMobDetailCommonData commonMobData2 = getCommonMobData();
                if (commonMobData2 != null) {
                    configTitle2 = commonMobData2.getConfigTitle();
                }
            } else {
                InteractStickerStruct interactStickerStruct = this.interactStickerStruct;
                if (interactStickerStruct != null && (flashMobInfoStruct = interactStickerStruct.flashMobInfo) != null) {
                    configTitle2 = flashMobInfoStruct.text;
                }
            }
            InteractStickerStruct interactStickerStruct2 = this.interactStickerStruct;
            if (interactStickerStruct2 != null && (flashMobInfoStruct2 = interactStickerStruct2.flashMobInfo) != null) {
                j = flashMobInfoStruct2.count;
            } else {
                j = 0;
            }
            getInteractStickerParams();
            flashMobDetailHeaderHolder.h2(configTitle2, j, getCommonMobData());
        }
        FlashMobDetailHeaderHolder flashMobDetailHeaderHolder2 = this.headerViewHolder;
        if (flashMobDetailHeaderHolder2 != null && (view = flashMobDetailHeaderHolder2.itemView) != null) {
            view.setVisibility(0);
        }
        this.showTimeStamp = System.currentTimeMillis();
    }

    public FlashMobDetailBottomSheet() {
        setNavBarColor(Integer.valueOf(ViewCompat.MEASURED_STATE_MASK));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initFeedVideoScale() {
        /*
            r4 = this;
            X.0kp2 r0 = new X.0kp2
            r0.<init>()
            r4.setAnimConfig(r0)
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            r2 = 0
            if (r0 == 0) goto L4f
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L4f
            com.ss.android.ugc.aweme.feed.services.ICommonFeedService r0 = com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl.LJJJ()
            java.lang.Object r1 = r0.tryGetCurVideoItemParams(r1)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            if (r0 == 0) goto L93
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r1
            if (r1 == 0) goto L93
            X.0tB6 r0 = r1.mFeedContext
            if (r0 == 0) goto L93
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r1 = r0.getCurrentViewHolderP()
            if (r1 == 0) goto L93
            java.lang.Class<com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate> r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate.class
            X.07gt r1 = r1.getDelegateP(r0)
            com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate r1 = (com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate) r1
            if (r1 == 0) goto L94
            X.08eQ r0 = r1.getOnCommentTransYStartListener(r2)
        L3d:
            r4.onCommentTransYStartListener = r0
            if (r1 == 0) goto L4d
            r0 = 158(0x9e, float:2.21E-43)
            kotlin.jvm.internal.AFLambdaS403S0000000_44 r0 = kotlin.jvm.internal.AFLambdaS403S0000000_44.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS403S0000000_44 r0 = (kotlin.jvm.internal.AFLambdaS403S0000000_44) r0
            com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener r2 = r1.getOnShowHeightChangeListener(r0)
        L4d:
            r4.onShowHeightChangeListener = r2
        L4f:
            X.08eQ r3 = r4.onCommentTransYStartListener
            if (r3 == 0) goto L5d
            int r0 = r4.getPanelHeight()
            float r2 = (float) r0
            r1 = 0
            r0 = 0
            r3.LIZIZ(r2, r1, r0)
        L5d:
            X.0wDM r2 = X.C1776250wDM.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[FlashMobDetailBottomSheet.kt initFeedVideoScale] flash detail, video scale，处理视频缩放, 打开面板 视频缩小，panelHeight="
            r1.append(r0)
            int r0 = r4.getPanelHeight()
            r1.append(r0)
            java.lang.String r0 = ", ScreenHeight="
            r1.append(r0)
            android.content.Context r0 = r4.getContext()
            int r0 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getFullScreenHeight(r0)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.d(r2, r0)
            X.0kow r0 = new X.0kow
            r0.<init>()
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            r4.setBottomSheetCallbacks(r0)
            return
        L93:
            r1 = r2
        L94:
            r0 = r2
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flashmob.FlashMobDetailBottomSheet.initFeedVideoScale():void");
    }

    @Override // com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet
    public void setCommonMobData(FlashMobDetailCommonData flashMobDetailCommonData) {
        this.commonMobData = flashMobDetailCommonData;
    }

    @Override // com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet
    public void setDetailModel(InterfaceC1335740kkr interfaceC1335740kkr) {
        this.detailModel = interfaceC1335740kkr;
    }

    public final void setDetailModelImpl$follow_shot_impl_release(FlashMobDetailViewModel flashMobDetailViewModel) {
        setDetailModel(flashMobDetailViewModel);
    }

    @Override // com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet
    public void setDisposes(CompositeDisposable compositeDisposable) {
        this.disposes = compositeDisposable;
    }

    @Override // com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet
    public void setInteractStickerParams(InteractStickerParams interactStickerParams) {
        this.interactStickerParams = interactStickerParams;
    }

    @Override // com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet
    public void setOnCreateFlashMob(Function1<? super View, Unit> function1) {
        this.onCreateFlashMob = function1;
    }

    @Override // com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet
    public void setOnJoinFlashMob(Function1<? super View, Unit> function1) {
        this.onJoinFlashMob = function1;
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        this.dialogSelf = dialogOnCreateDialog;
        return dialogOnCreateDialog;
    }

    private final void configBackground(ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ehu)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(getResources().getDrawable(R.drawable.__res_0x7f081f53));
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        InterfaceC1338150kok interfaceC1338150kok;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        InteractStickerParams interactStickerParams = getInteractStickerParams();
        if (interactStickerParams != null && (interfaceC1338150kok = interactStickerParams.LJIIZILJ) != null) {
            interfaceC1338150kok.LIZ();
        }
        checkResumePlayWhenDismiss();
    }

    public static final boolean onCreate$checkCallbackDataValid(FlashMobDetailBottomSheet flashMobDetailBottomSheet) {
        C1338250kou c1338250kou = AbsFlashMobDetailBottomSheet.Companion;
        Object[] objArr = {flashMobDetailBottomSheet.getOnJoinFlashMob(), flashMobDetailBottomSheet.getOnCreateFlashMob(), flashMobDetailBottomSheet.getDetailModelImpl$follow_shot_impl_release(), flashMobDetailBottomSheet.getDisposes(), flashMobDetailBottomSheet.getInteractStickerParams()};
        c1338250kou.getClass();
        int i = 0;
        while (objArr[i] != null) {
            i++;
            if (i >= 5) {
                return true;
            }
        }
        return false;
    }

    @Subscribe
    public final void onMainActivityNewIntent(C1056630dUg event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intent intent = event.LIZ;
        if (intent != null && intent.hasExtra("multi_publish_id")) {
            try {
                dismissAllowingStateLoss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fla1.fla30", "omaiacneint2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        FlashMobInfoStruct flashMobInfoStruct;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        InteractStickerStruct interactStickerStruct = this.interactStickerStruct;
        if (interactStickerStruct != null) {
            flashMobInfoStruct = interactStickerStruct.flashMobInfo;
        } else {
            flashMobInfoStruct = null;
        }
        outState.putSerializable("flash_mob_sticker_info", flashMobInfoStruct);
        outState.putSerializable("enter_flash_mob_common_mob_data", getCommonMobData());
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(this.cid)) {
            outState.putSerializable("flash_mob_creation_id", this.cid);
        }
    }

    private final void configRedPacketBackground(ViewGroup viewGroup) {
        FlashMobInfoStruct flashMobInfoStruct;
        ViewGroup viewGroup2;
        InteractStickerStruct interactStickerStruct = this.interactStickerStruct;
        if (interactStickerStruct != null && (flashMobInfoStruct = interactStickerStruct.flashMobInfo) != null && flashMobInfoStruct.type == 1) {
            if (viewGroup != null) {
                viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ehu);
            } else {
                viewGroup2 = null;
            }
            SmartImageView smartImageView = new SmartImageView(getContext());
            com_bytedance_lighten_loader_SmartImageView_fork_by_sceneContext_setId(smartImageView, R.id.i_t_res_0x7f0a3f4a);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, UnitUtils.dp2px(90.0d));
            CircleOptions.Builder builder = new CircleOptions.Builder();
            builder.LJFF = new C1892540zEv(UtilsKt.LIZ(12.0f), UtilsKt.LIZ(12.0f), 0.0f, 0.0f);
            builder.build();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C1338340kp3.LIZ().getStickerPanelBg());
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
            if (viewGroup2 != null) {
                viewGroup2.addView(smartImageView, 0);
            }
        }
    }

    @Subscribe
    public final void onDeleteAwemeEvent(C21629419e5 event) {
        String aid;
        FlashMobDetailViewModel flashMobDetailViewModel;
        MutableLiveData<AbstractC1335630kkg> mutableLiveDataAl1;
        String aid2;
        List<FlashMobItem> value;
        String aid3;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 2) {
            Object aid4 = event.LIZIZ;
            if (aid4 instanceof Aweme) {
                Intrinsics.checkNotNull(aid4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                aid4 = ((Aweme) aid4).getAid();
            } else if (aid4 instanceof DeleteItemParam) {
                Intrinsics.checkNotNull(aid4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.DeleteItemParam");
                aid4 = ((DeleteItemParam) aid4).LIZJ().getAid();
            } else if (!(aid4 instanceof String)) {
                return;
            } else {
                Intrinsics.checkNotNull(aid4, "null cannot be cast to non-null type kotlin.String");
            }
            if (aid4 != null) {
                FlashMobDetailCommonData commonMobData = getCommonMobData();
                if (commonMobData != null) {
                    aid = commonMobData.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid4, aid)) {
                    dismissAllowingStateLoss();
                    return;
                }
                FlashMobDetailViewModel detailModelImpl$follow_shot_impl_release = getDetailModelImpl$follow_shot_impl_release();
                if (detailModelImpl$follow_shot_impl_release != null && (value = detailModelImpl$follow_shot_impl_release.Yk1().getValue()) != null) {
                    Iterator<FlashMobItem> it = value.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Aweme aweme = it.next().getAweme();
                        if (aweme != null) {
                            aid3 = aweme.getAid();
                        } else {
                            aid3 = null;
                        }
                        if (Intrinsics.areEqual(aid3, aid4)) {
                            it.remove();
                            break;
                        }
                    }
                    detailModelImpl$follow_shot_impl_release.Yk1().setValue(value);
                    if (value.isEmpty()) {
                        detailModelImpl$follow_shot_impl_release.al1().setValue(C1335640kkh.LIZ);
                    }
                }
                C1335620kkf c1335620kkf = this.awemeListAdapter;
                if (c1335620kkf == null) {
                    return;
                }
                Iterator<FlashMobItem> it2 = c1335620kkf.g.iterator();
                while (it2.hasNext()) {
                    FlashMobItem next = it2.next();
                    Aweme aweme2 = next.getAweme();
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (Intrinsics.areEqual(aid2, aid4)) {
                        c1335620kkf.g.remove(next);
                        c1335620kkf.notifyDataSetChanged();
                    }
                }
                if (!c1335620kkf.g.isEmpty() || (flashMobDetailViewModel = c1335620kkf.b) == null || (mutableLiveDataAl1 = flashMobDetailViewModel.al1()) == null) {
                    return;
                }
                mutableLiveDataAl1.setValue(C1335640kkh.LIZ);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        InteractStickerStruct interactStickerStruct;
        Serializable serializable2;
        FlashMobDetailCommonData flashMobDetailCommonData;
        String string;
        boolean z;
        boolean z2;
        boolean zBooleanValue;
        Boolean backgroundDimEnable;
        CompositeDisposable compositeDisposable;
        InterfaceC1335740kkr interfaceC1335740kkr;
        Function1<? super View, Unit> function1;
        Function1<? super View, Unit> function12;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        InteractStickerParams interactStickerParams = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("flash_mob_sticker_info");
        } else {
            serializable = null;
        }
        if (serializable instanceof InteractStickerStruct) {
            interactStickerStruct = (InteractStickerStruct) serializable;
        } else {
            interactStickerStruct = null;
        }
        this.interactStickerStruct = interactStickerStruct;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable2 = arguments2.getSerializable("enter_flash_mob_common_mob_data");
        } else {
            serializable2 = null;
        }
        if (serializable2 instanceof FlashMobDetailCommonData) {
            flashMobDetailCommonData = (FlashMobDetailCommonData) serializable2;
        } else {
            flashMobDetailCommonData = null;
        }
        setCommonMobData(flashMobDetailCommonData);
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string = arguments3.getString("flash_mob_creation_id");
        } else {
            string = null;
        }
        this.cid = string;
        if (((Boolean) FlashMobDetailBottomSheetPadUiFix.LIZ.getValue()).booleanValue() && (IPadCommonServiceDelegate.INSTANCE.isPad() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice())) {
            z = true;
        } else {
            z = false;
        }
        FlashMobDetailCommonData commonMobData = getCommonMobData();
        if (commonMobData != null && commonMobData.isFullPage()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && !z) {
            setFitsSystemWindows(true);
            setAdaptNavBarColor(true);
            setBackgroundDimEnable(false);
            setClipTopCorner(false);
            setMaxPanelHeight(getPanelHeight());
            setStyleId(R.style.__res_0x7f1207b1);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C840160Wqp c840160Wqp = new C840160Wqp(contextRequireContext);
            c840160Wqp.setForceSupportSwipeToClose(false);
            DuxNormalTitleBar duxNormalTitleBar = c840160Wqp.LJII;
            duxNormalTitleBar.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxNormalTitleBar.getContext(), R.color.BGPrimary));
            duxNormalTitleBar.LIZLLL(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxNormalTitleBar.getStartBtn(), new ACListenerS40S0100000_2(this, 2204));
            setPanelHeader(c840160Wqp);
        } else {
            setMaxPanelHeight(getPanelHeight());
            setUseToneBg(true);
            setAdaptNavBarColor(true);
            FlashMobDetailCommonData commonMobData2 = getCommonMobData();
            if (commonMobData2 != null && (backgroundDimEnable = commonMobData2.getBackgroundDimEnable()) != null) {
                zBooleanValue = backgroundDimEnable.booleanValue();
            } else {
                zBooleanValue = false;
            }
            setBackgroundDimEnable(zBooleanValue);
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            setPanelHeader(new C831970Wdc(contextRequireContext2, false));
        }
        if (needFeedVideoScale()) {
            initFeedVideoScale();
        }
        String cid = this.cid;
        if (cid != null && cid.length() != 0) {
            if (onCreate$checkCallbackDataValid(this)) {
                C1338250kou c1338250kou = AbsFlashMobDetailBottomSheet.Companion;
                C1338260kov c1338260kov = new C1338260kov(getOnJoinFlashMob(), getOnCreateFlashMob(), getDetailModelImpl$follow_shot_impl_release(), getDisposes(), getInteractStickerParams());
                c1338250kou.getClass();
                Intrinsics.checkNotNullParameter(cid, "cid");
                AbsFlashMobDetailBottomSheet.callbackRef.put(cid, c1338260kov);
                return;
            }
            AbsFlashMobDetailBottomSheet.Companion.getClass();
            Intrinsics.checkNotNullParameter(cid, "cid");
            C1338260kov c1338260kov2 = AbsFlashMobDetailBottomSheet.callbackRef.get(cid);
            if (getOnJoinFlashMob() == null) {
                if (c1338260kov2 != null) {
                    function12 = c1338260kov2.LIZ;
                } else {
                    function12 = null;
                }
                setOnJoinFlashMob(function12);
            }
            if (getOnCreateFlashMob() == null) {
                if (c1338260kov2 != null) {
                    function1 = c1338260kov2.LIZIZ;
                } else {
                    function1 = null;
                }
                setOnCreateFlashMob(function1);
            }
            if (getDetailModelImpl$follow_shot_impl_release() == null) {
                if (c1338260kov2 != null) {
                    interfaceC1335740kkr = c1338260kov2.LIZJ;
                } else {
                    interfaceC1335740kkr = null;
                }
                setDetailModel(interfaceC1335740kkr);
                FlashMobDetailViewModel detailModelImpl$follow_shot_impl_release = getDetailModelImpl$follow_shot_impl_release();
                if (detailModelImpl$follow_shot_impl_release != null) {
                    detailModelImpl$follow_shot_impl_release.bl1(getDisposes(), false, true);
                }
            }
            if (getDisposes() == null) {
                if (c1338260kov2 != null) {
                    compositeDisposable = c1338260kov2.LIZLLL;
                } else {
                    compositeDisposable = null;
                }
                setDisposes(compositeDisposable);
            }
            if (getInteractStickerParams() != null) {
                return;
            }
            if (c1338260kov2 != null) {
                interactStickerParams = c1338260kov2.LJ;
            }
            setInteractStickerParams(interactStickerParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet
    public void updateFlashStructAndShowUI(InteractStickerStruct interactStickerStruct) {
        String str;
        String str2;
        String str3;
        String str4;
        if (interactStickerStruct == null) {
            return;
        }
        InteractStickerStruct interactStickerStruct2 = this.interactStickerStruct;
        if (interactStickerStruct2 != null) {
            interactStickerStruct2.flashMobInfo = interactStickerStruct.flashMobInfo;
        }
        FlashMobDetailViewModel detailModelImpl$follow_shot_impl_release = getDetailModelImpl$follow_shot_impl_release();
        FlashMobDetailCommonData flashMobDetailCommonDataCopy = null;
        Long lValueOf = null;
        if (detailModelImpl$follow_shot_impl_release != null) {
            FlashMobInfoStruct flashMobInfoStruct = interactStickerStruct.flashMobInfo;
            if (flashMobInfoStruct != null) {
                str4 = flashMobInfoStruct.id;
            } else {
                str4 = null;
            }
            detailModelImpl$follow_shot_impl_release.c = str4;
        }
        FlashMobDetailHeaderHolder flashMobDetailHeaderHolder = this.headerViewHolder;
        if (flashMobDetailHeaderHolder != null) {
            FlashMobInfoStruct flashMobInfoStruct2 = interactStickerStruct.flashMobInfo;
            if (flashMobInfoStruct2 != null) {
                str3 = flashMobInfoStruct2.id;
            } else {
                str3 = null;
            }
            FlashMobInfoStruct flashMobInfoStruct3 = flashMobDetailHeaderHolder.c.LIZ;
            if (flashMobInfoStruct3 != null) {
                flashMobInfoStruct3.id = str3;
            }
        }
        FlashMobDetailCommonData commonMobData = getCommonMobData();
        if (commonMobData != null) {
            FlashMobInfoStruct flashMobInfoStruct4 = interactStickerStruct.flashMobInfo;
            if (flashMobInfoStruct4 != null) {
                str = flashMobInfoStruct4.id;
            } else {
                str = null;
            }
            if (flashMobInfoStruct4 != null) {
                str2 = flashMobInfoStruct4.text;
                lValueOf = Long.valueOf(flashMobInfoStruct4.creatorUid);
            } else {
                str2 = null;
            }
            flashMobDetailCommonDataCopy = commonMobData.copy(str, commonMobData.groupId, commonMobData.authorUid, commonMobData.awemeType, commonMobData.relationTag, str2, commonMobData.type, lValueOf, commonMobData.activityVideoType, commonMobData.shootWay, commonMobData.isFromPublishCard, commonMobData.aid, commonMobData.enterFrom, commonMobData.needInsertAweme, commonMobData.needInsertAwemeIds, commonMobData.defaultInsertVideoSource, commonMobData.isMemeFlash, commonMobData.enterMethod, commonMobData.detailPageOnlyTitle, commonMobData.musicId, commonMobData.stickerId, commonMobData.activityMobJson, commonMobData.activityFeedJson, commonMobData.backgroundDimEnable, commonMobData.configTitle, commonMobData.configRightButtonText, commonMobData.configRightButtonSchema, commonMobData.configRightButtonIconUrl, commonMobData.configRightButtonIconDrawableRes, commonMobData.isFullPage, commonMobData.isPlaying, commonMobData.withCollectButton, commonMobData.isCollected, commonMobData.fromCollectCell, commonMobData.itemTrendsType);
        }
        setCommonMobData(flashMobDetailCommonDataCopy);
        FlashMobDetailViewModel detailModelImpl$follow_shot_impl_release2 = getDetailModelImpl$follow_shot_impl_release();
        if (detailModelImpl$follow_shot_impl_release2 != null) {
            detailModelImpl$follow_shot_impl_release2.bl1(getDisposes(), false, true);
        }
        showUI();
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void configBottomLayoutNewStyle(android.widget.FrameLayout r20) {
        /*
            Method dump skipped, instructions count: 825
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flashmob.FlashMobDetailBottomSheet.configBottomLayoutNewStyle(android.widget.FrameLayout):void");
    }

    private final void configBottomLayoutActivityStyle(final FrameLayout frameLayout, final FlashMobTypeExtraData flashMobTypeExtraData) {
        int iDp2px = UnitUtils.dp2px(24.0d);
        LinearLayout bottomLayout = getBottomLayout();
        android_widget_LinearLayout_fork_by_sceneContext_setId(bottomLayout, R.id.i_u_res_0x7f0a3f4b);
        bottomLayout.setOrientation(0);
        bottomLayout.setBackgroundColor(0);
        bottomLayout.setPadding(0, (int) UtilsKt.LIZ(15.0f), 0, (int) UtilsKt.LIZ(15.0f));
        DmtTextView dmtTextView = new DmtTextView(requireContext());
        dmtTextView.setGravity(17);
        dmtTextView.setTextSize(15.0f);
        dmtTextView.setTypeface(Typeface.create("PingFangSC-Medium", 1));
        dmtTextView.setText(flashMobTypeExtraData.LIZIZ());
        com_bytedance_ies_dmt_ui_widget_DmtTextView_fork_by_sceneContext_setId(dmtTextView, R.id.i_v_res_0x7f0a3f4c);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.ConstTextInverse));
        final LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f081f55);
        linearLayout.addView(dmtTextView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.flashmob.FlashMobDetailBottomSheet$configBottomLayoutActivityStyle$linearLayout$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, FlashMobDetailBottomSheet$configBottomLayoutActivityStyle$linearLayout$1$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(FlashMobDetailBottomSheet$configBottomLayoutActivityStyle$linearLayout$1$1 flashMobDetailBottomSheet$configBottomLayoutActivityStyle$linearLayout$1$1, View view) {
                String simpleName;
                FlashMobDetailBottomSheet flashMobDetailBottomSheet = flashMobDetailBottomSheet$configBottomLayoutActivityStyle$linearLayout$1$1.a;
                FrameLayout frameLayout2 = frameLayout;
                LinearLayout linearLayout2 = linearLayout;
                flashMobDetailBottomSheet.onBottomItemClick(frameLayout2, linearLayout2, new ALambdaS251S0300000_28(flashMobTypeExtraData, flashMobDetailBottomSheet, linearLayout2, 5));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(flashMobDetailBottomSheet$configBottomLayoutActivityStyle$linearLayout$1$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fla1.FlashMobDetailBottomSheet$configBottomLayoutActivityStyle$linearLayout$1$1", "com_ss_android_ugc_aweme_flashmob_FlashMobDetailBottomSheet$configBottomLayoutActivityStyle$linearLayout$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        linearLayout.setPadding(iDp2px, 0, iDp2px, 0);
        C1068940doX.LIZ(linearLayout);
        LinearLayout bottomLayout2 = getBottomLayout();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, UnitUtils.dp2px(50.0d));
        layoutParams.weight = 1.0f;
        layoutParams.gravity = 17;
        layoutParams.leftMargin = (int) UtilsKt.LIZ(8.0f);
        layoutParams.rightMargin = (int) UtilsKt.LIZ(4.0f);
        bottomLayout2.addView(linearLayout, layoutParams);
        View bottomLayout3 = getBottomLayout();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = (int) UtilsKt.LIZ(40.0f);
        frameLayout.addView(bottomLayout3, layoutParams2);
        IExternalService.Companion.asyncSpi(null).execute(new ALambdaS501S0200000_28(this, flashMobTypeExtraData, 25));
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int iRoundToInt;
        C846703Ck feedAndSheetBridge;
        String enterFrom;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1379405Lh loadingView = getLoadingView();
        int panelHeight = getPanelHeight();
        FlashMobDetailCommonData commonMobData = getCommonMobData();
        if (commonMobData != null && commonMobData.isFullPage()) {
            iRoundToInt = (int) UIUtils.dip2Px(loadingView.getContext(), 44.0f);
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(loadingView.getContext().getResources().getDimension(getDragHeaderHeight()));
        }
        loadingView.setTargetHeight(panelHeight - iRoundToInt);
        FlashMobDetailViewModel detailModelImpl$follow_shot_impl_release = getDetailModelImpl$follow_shot_impl_release();
        CompositeDisposable disposes = getDisposes();
        if (detailModelImpl$follow_shot_impl_release != null) {
            MutableLiveData<AbstractC1335630kkg> mutableLiveDataAl1 = detailModelImpl$follow_shot_impl_release.al1();
            if (mutableLiveDataAl1 != null) {
                Object context = loadingView.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveDataAl1.observe((LifecycleOwner) context, new C1170704bG(new ALambdaS912S0100000_28(loadingView, 141)));
            }
            MutableLiveData<List<FlashMobItem>> mutableLiveDataYk1 = detailModelImpl$follow_shot_impl_release.Yk1();
            if (mutableLiveDataYk1 != null) {
                Object context2 = loadingView.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveDataYk1.observe((LifecycleOwner) context2, new C1170704bG(new ALambdaS912S0100000_28(loadingView, 142)));
            }
        }
        DmtTextView dmtTextView = loadingView.d;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryButton");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS17S0200000_3(detailModelImpl$follow_shot_impl_release, disposes, 70));
        FlashMobDetailCommonData commonMobData2 = getCommonMobData();
        if (commonMobData2 != null && commonMobData2.isFullPage() && C216900lo.LIZ && (feedAndSheetBridge = getFeedAndSheetBridge()) != null) {
            FlashMobDetailCommonData commonMobData3 = getCommonMobData();
            if (commonMobData3 == null || (enterFrom = commonMobData3.getEnterFrom()) == null) {
                enterFrom = "";
            }
            feedAndSheetBridge.a = true;
            feedAndSheetBridge.b.setValue(TuplesKt.to(enterFrom, Boolean.TRUE));
        }
    }

    public final void onBottomItemClick(View view, View view2, Function1<? super View, Unit> function1) {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        if (function1 != null) {
            function1.invoke(view2);
        }
        mobPanelStayDuration();
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0161  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.widget.FrameLayout onCreateView(android.view.LayoutInflater r17, android.view.ViewGroup r18, android.os.Bundle r19) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flashmob.FlashMobDetailBottomSheet.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.widget.FrameLayout");
    }
}
