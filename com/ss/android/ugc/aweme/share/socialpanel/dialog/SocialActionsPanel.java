package com.ss.android.ugc.aweme.share.socialpanel.dialog;

import X.C0UMS;
import X.C1072650duW;
import X.C1083510eC2;
import X.C1083830eCY;
import X.C1084000eCp;
import X.C1084050eCu;
import X.C1084080eCx;
import X.C1084110eD0;
import X.C1280360jJX;
import X.C1DE0;
import X.C20728915xE;
import X.C21629519e6;
import X.C2256591DDy;
import X.C811450Vlc;
import X.C853520XTn;
import X.InterfaceC1083810eCW;
import X.InterfaceC1084240eDD;
import X.InterfaceC2256521DDr;
import X.InterfaceC945000aad;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.LifeSpuCardStruct;
import com.ss.android.ugc.aweme.feed.service.IVideoSpeedService;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.share.socialpanel.SocialActionsPanelController;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsPanel;
import com.ss.android.ugc.aweme.share.socialpanel.viewmodel.SocialActionsPanelVM;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class SocialActionsPanel extends BottomSheetDialog implements InterfaceC1083810eCW, InterfaceC945000aad, ViewModelStoreOwner, InterfaceC2256521DDr {
    public static final C1084080eCx Companion = new C1084080eCx();
    public static final Lazy<Integer> actionBarHeight$delegate;
    public static final Lazy<Integer> marginBetweenActionBarAndMessagePanel$delegate;
    public static final int minHeight;
    public static final Lazy<Integer> topTipHeight$delegate;
    public final C1084050eCu config;
    public final Context ctx;
    public final Lazy mActiveStatusVM$delegate;
    public BottomSheetBehavior<FrameLayout> mBehavior;
    public SocialActionsContentPanel mContentPanel;
    public View mEditPanelTopShadow;
    public Rect mEditPanelVisibleRect;
    public long mEnterTime;
    public SocialActionsIMEditPanel mImEditPanel;
    public SocialActionsPanelVM mPanelVM;
    public View mRootView;
    public View mScrollBottomPadding;
    public float mSlide;
    public SocialActionsPanelController mSocialActionsPanelController;
    public View mTopTip;
    public final Lazy mVMStore$delegate;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d3380;
    }

    @JvmStatic
    public static final SocialActionsPanel newInstance(Context context, C1084050eCu c1084050eCu, int i) {
        Companion.getClass();
        return C1084080eCx.LIZ(context, c1084050eCu, i);
    }

    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        return true;
    }

    @Override // X.InterfaceC1083810eCW
    public void doDismiss() {
        dismiss();
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return getMVMStore();
    }

    private final IUserActiveViewModel getMActiveStatusVM() {
        return (IUserActiveViewModel) this.mActiveStatusVM$delegate.getValue();
    }

    private final ViewModelStore getMVMStore() {
        return (ViewModelStore) this.mVMStore$delegate.getValue();
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View view = this.mTopTip;
        if (view != null) {
            view.setVisibility(8);
        }
        this.mTopTip = null;
    }

    private final void configureBottomSheetBehavior() {
        View viewFindViewById = findViewById(R.id.ehu);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
        this.mBehavior = bottomSheetBehaviorFrom;
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0eCw
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    this.LIZ.mSlide = f;
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    View view;
                    final SocialActionsPanel socialActionsPanel;
                    View view2;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i != 2) {
                        if (i == 5 && (view2 = (socialActionsPanel = this.LIZ).mRootView) != null) {
                            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0eCy
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    socialActionsPanel.dismiss();
                                }
                            });
                            return;
                        }
                        return;
                    }
                    final SocialActionsPanel socialActionsPanel2 = this.LIZ;
                    float f = socialActionsPanel2.mSlide;
                    if (((f <= 0.0f || f >= 0.2f) && (f >= 0.0f || f >= -0.2f)) || (view = socialActionsPanel2.mRootView) == null) {
                        return;
                    }
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0eCz
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            socialActionsPanel2.dismiss();
                        }
                    });
                }
            });
        }
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.ConstTextInverse, true, new C1DE0(0.0f, 16.0f, 0.0f, 0.0f), null, false, true, false, false, true, false, 3800);
    }

    public final IUserActiveViewModel getViewModel() {
        IImUserActiveService userActiveStatusService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService();
        if (userActiveStatusService != null) {
            return userActiveStatusService.LIZJ(this.ctx, UserActiveFetchScene.LONG_PRESS_PULL);
        }
        return null;
    }

    private final void setupComponents() {
        Context context = this.ctx;
        C1084050eCu c1084050eCu = this.config;
        SocialActionsPanelVM socialActionsPanelVM = this.mPanelVM;
        if (socialActionsPanelVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPanelVM");
            socialActionsPanelVM = null;
        }
        SocialActionsContentPanel socialActionsContentPanel = this.mContentPanel;
        Intrinsics.checkNotNull(socialActionsContentPanel);
        this.mSocialActionsPanelController = new SocialActionsPanelController(context, new C1083830eCY(context, c1084050eCu, socialActionsPanelVM, socialActionsContentPanel, this.mImEditPanel), this);
    }

    static {
        Lazy<Integer> lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(601));
        topTipHeight$delegate = lazy;
        Lazy<Integer> lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(599));
        actionBarHeight$delegate = lazy2;
        Lazy<Integer> lazy3 = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(600));
        marginBetweenActionBarAndMessagePanel$delegate = lazy3;
        minHeight = lazy.getValue().intValue() + lazy2.getValue().intValue() + lazy3.getValue().intValue();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        DmtEditText editArea;
        if (NetworkUtils.isNetworkAvailable(this.ctx)) {
            SocialActionsPanelController socialActionsPanelController = this.mSocialActionsPanelController;
            if (socialActionsPanelController != null) {
                socialActionsPanelController.cancelDownload();
            }
            SocialActionsPanelController socialActionsPanelController2 = this.mSocialActionsPanelController;
            if (socialActionsPanelController2 != null) {
                socialActionsPanelController2.sendMessages();
            }
        }
        SocialActionsIMEditPanel socialActionsIMEditPanel = this.mImEditPanel;
        if (socialActionsIMEditPanel != null) {
            editArea = socialActionsIMEditPanel.getEditArea();
        } else {
            editArea = null;
        }
        KeyboardUtils.dismissKeyboard(editArea);
        IUserActiveViewModel mActiveStatusVM = getMActiveStatusVM();
        if (mActiveStatusVM != null) {
            mActiveStatusVM.onDialogDismiss();
        }
        C1084050eCu c1084050eCu = this.config;
        InterfaceC1084240eDD interfaceC1084240eDD = c1084050eCu.LJIIJ;
        if (interfaceC1084240eDD != null) {
            interfaceC1084240eDD.LIZIZ(this.ctx, c1084050eCu.LJIIL);
        }
        SocialActionsPanelController socialActionsPanelController3 = this.mSocialActionsPanelController;
        if (socialActionsPanelController3 != null) {
            socialActionsPanelController3.resetSpeedPlayStatus();
        }
        mobExit();
        getMVMStore().clear();
        C1083510eC2.LIZ = false;
        super.dismiss();
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.root);
        this.mRootView = viewFindViewById;
        if (viewFindViewById != null) {
            C811450Vlc.LIZ(this, viewFindViewById, false, false);
        }
        SocialActionsIMEditPanel socialActionsIMEditPanel = (SocialActionsIMEditPanel) findViewById(R.id.k62);
        this.mImEditPanel = socialActionsIMEditPanel;
        if (socialActionsIMEditPanel != null) {
            SocialActionsPanelVM socialActionsPanelVM = this.mPanelVM;
            if (socialActionsPanelVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPanelVM");
                socialActionsPanelVM = null;
            }
            socialActionsIMEditPanel.setViewModel(socialActionsPanelVM);
        }
        this.mEditPanelTopShadow = findViewById(R.id.k_y_res_0x7f0a4ccf);
        this.mScrollBottomPadding = findViewById(R.id.wyz);
        this.mContentPanel = (SocialActionsContentPanel) findViewById(R.id.d8q);
        this.mTopTip = findViewById(R.id._01f_res_0x7f0aafcb);
        View viewFindViewById2 = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3867));
            viewFindViewById2.setContentDescription("关闭");
            viewFindViewById2.setImportantForAccessibility(1);
        }
        View viewFindViewById3 = findViewById(R.id.ehu);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setImportantForAccessibility(1);
            viewFindViewById3.setFocusable(true);
            viewFindViewById3.setClickable(true);
            viewFindViewById3.setBackgroundResource(R.drawable.__res_0x7f085969);
        }
        setupComponents();
        SocialActionsContentPanel socialActionsContentPanel = this.mContentPanel;
        if (socialActionsContentPanel != null) {
            socialActionsContentPanel.setConfig(this.config);
        }
        configureBottomSheetBehavior();
        this.mEnterTime = System.currentTimeMillis();
    }

    private final void initViewModel() {
        C20728915xE c20728915xE;
        String str;
        Intrinsics.checkNotNullParameter(this, "owner");
        SocialActionsPanelVM socialActionsPanelVM = (SocialActionsPanelVM) new ViewModelProvider(this, new ViewModelProvider.NewInstanceFactory()).get(SocialActionsPanelVM.class);
        this.mPanelVM = socialActionsPanelVM;
        String str2 = null;
        if (socialActionsPanelVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPanelVM");
            socialActionsPanelVM = null;
        }
        Context context = this.ctx;
        C1084050eCu config = this.config;
        socialActionsPanelVM.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        socialActionsPanelVM.a = config;
        Aweme aweme = config.LIZ;
        socialActionsPanelVM.b = aweme;
        C1084000eCp c1084000eCp = new C1084000eCp();
        c1084000eCp.LJIIJJI = context;
        SharePackage sharePackage = config.LJIIL;
        c1084000eCp.LJIIIIZZ = sharePackage;
        c1084000eCp.LJIIL = aweme;
        c1084000eCp.LJIILIIL = config.LJ;
        c1084000eCp.LJIILJJIL = config.LIZIZ;
        c1084000eCp.LJIILL = config.LIZJ;
        c1084000eCp.LJIIJ = sharePackage.selectContent(new WechatChannel());
        socialActionsPanelVM.e = c1084000eCp;
        if (config.LIZLLL) {
            c20728915xE = new C20728915xE(C1280360jJX.LIZIZ(context), config.LJIIL.getExtras().getInt("page_type"), config.LJIIL, "new_share_download");
        } else {
            c20728915xE = null;
        }
        socialActionsPanelVM.c = c20728915xE;
        Aweme aweme2 = config.LIZ;
        String str3 = config.LIZIZ;
        C1084050eCu c1084050eCuZk1 = socialActionsPanelVM.Zk1();
        if (c1084050eCuZk1 != null) {
            str2 = c1084050eCuZk1.LIZJ;
        }
        if (Intrinsics.areEqual(str2, "normal_share")) {
            str = "more_button";
        } else {
            C1084050eCu c1084050eCuZk12 = socialActionsPanelVM.Zk1();
            if (c1084050eCuZk12 == null || (str = c1084050eCuZk12.LIZJ) == null) {
                str = "";
            }
        }
        ActionsManager actionsManager = new ActionsManager(this, aweme2, str3, "", str, context, null, null, null, null, null, null, 4032);
        actionsManager.w = true;
        Bundle extras = config.LJIIL.getExtras();
        if (extras != null) {
            actionsManager.n.getExtras().putAll(extras);
        }
        actionsManager.LJJJLL(config.LJIIL.getExtras().getString("from_group_id"));
        socialActionsPanelVM.d = actionsManager;
    }

    private final void mobExit() {
        String str;
        String str2;
        C1084050eCu c1084050eCu = this.config;
        Aweme aweme = c1084050eCu.LIZ;
        if (aweme != null) {
            if (Intrinsics.areEqual(c1084050eCu.LIZJ, "long_press")) {
                str = "exit_trans_layer_new";
            } else {
                str = "exit_more_button";
            }
            SocialActionsPanelVM socialActionsPanelVM = this.mPanelVM;
            Integer numValueOf = null;
            if (socialActionsPanelVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPanelVM");
                socialActionsPanelVM = null;
            }
            if (socialActionsPanelVM.r) {
                str2 = "button";
            } else {
                str2 = "direct_exit";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("enter_from", this.config.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("enter_method", this.config.LIZJ);
            SocialActionsPanelVM socialActionsPanelVM2 = this.mPanelVM;
            if (socialActionsPanelVM2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPanelVM");
                socialActionsPanelVM2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("button_cnt", socialActionsPanelVM2.k.size());
            SocialActionsPanelVM socialActionsPanelVM3 = this.mPanelVM;
            if (socialActionsPanelVM3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPanelVM");
                socialActionsPanelVM3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("button_list", CollectionsKt___CollectionsKt.toList(socialActionsPanelVM3.k));
            SocialActionsPanelController socialActionsPanelController = this.mSocialActionsPanelController;
            if (socialActionsPanelController != null) {
                numValueOf = Integer.valueOf(socialActionsPanelController.getCompletelyVisibleMsgCellCount());
            }
            eventMapBuilderNewBuilder.appendParam("cell_cnt", numValueOf);
            eventMapBuilderNewBuilder.appendParam("exit_method", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsPanel", "com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsPanel", "mobExit", "()V", "0");
            if (Intrinsics.areEqual(this.config.LIZJ, "long_press")) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("exit_method", str2);
                eventMapBuilderNewBuilder2.appendParam("duration", System.currentTimeMillis() - this.mEnterTime);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_trans_layer_all_methods", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsPanel", "com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsPanel", "mobExit", "()V", "0");
            }
        }
    }

    private final void mobEnterFromLongPress() {
        Aweme aweme;
        String pinchContentType;
        List<Long> productIdList;
        Integer spuCardTag;
        Integer productMode;
        Integer cardType;
        String poiId;
        String sortId;
        String reqId;
        Integer numValueOf;
        int length;
        if (Intrinsics.areEqual(this.config.LIZJ, "long_press") && (aweme = this.config.LIZ) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
            eventMapBuilderNewBuilder.appendParam("enter_from", this.config.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("enter_method", this.config.LIZJ);
            Integer numValueOf2 = null;
            if (C21629519e6.LJJJIL(aweme)) {
                List<ImageUrlStruct> list = aweme.images;
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("pic_cnt", numValueOf);
                String desc = aweme.getDesc();
                if (desc != null) {
                    length = desc.length();
                } else {
                    length = 0;
                }
                eventMapBuilderNewBuilder.appendParam("text_length", length);
            }
            if (aweme.isLifeSpuCard()) {
                LifeSpuCardStruct lifeSpuCard = aweme.getLifeSpuCard();
                if (lifeSpuCard != null) {
                    productIdList = lifeSpuCard.getProductIdList();
                } else {
                    productIdList = null;
                }
                eventMapBuilderNewBuilder.appendParam("product_id_list", productIdList);
                LifeSpuCardStruct lifeSpuCard2 = aweme.getLifeSpuCard();
                if (lifeSpuCard2 != null) {
                    spuCardTag = lifeSpuCard2.getSpuCardTag();
                } else {
                    spuCardTag = null;
                }
                eventMapBuilderNewBuilder.appendParam("product_tag", spuCardTag);
                LifeSpuCardStruct lifeSpuCard3 = aweme.getLifeSpuCard();
                if (lifeSpuCard3 != null) {
                    productMode = lifeSpuCard3.getProductMode();
                } else {
                    productMode = null;
                }
                eventMapBuilderNewBuilder.appendParam("product_mode", productMode);
                LifeSpuCardStruct lifeSpuCard4 = aweme.getLifeSpuCard();
                if (lifeSpuCard4 != null) {
                    cardType = lifeSpuCard4.getCardType();
                } else {
                    cardType = null;
                }
                eventMapBuilderNewBuilder.appendParam("product_card_type", cardType);
                LifeSpuCardStruct lifeSpuCard5 = aweme.getLifeSpuCard();
                if (lifeSpuCard5 != null) {
                    poiId = lifeSpuCard5.getPoiId();
                } else {
                    poiId = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
                eventMapBuilderNewBuilder.appendParam("product_card_id", aweme.getAid());
                LifeSpuCardStruct lifeSpuCard6 = aweme.getLifeSpuCard();
                if (lifeSpuCard6 != null) {
                    sortId = lifeSpuCard6.getSortId();
                } else {
                    sortId = null;
                }
                eventMapBuilderNewBuilder.appendParam("product_card_sort_id", sortId);
                LifeSpuCardStruct lifeSpuCard7 = aweme.getLifeSpuCard();
                if (lifeSpuCard7 != null) {
                    reqId = lifeSpuCard7.getReqId();
                } else {
                    reqId = null;
                }
                eventMapBuilderNewBuilder.appendParam("product_card_req_id", reqId);
            }
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            eventMapBuilderNewBuilder.appendParam("pinch_zoom", feedPinchService.isFromPinchStableView(getContext(), this.config.LIZIZ, aweme));
            if (aweme.isLifeSpuCard()) {
                pinchContentType = "product_card";
            } else {
                pinchContentType = feedPinchService.getPinchContentType(aweme);
            }
            eventMapBuilderNewBuilder.appendParam("content_type", pinchContentType);
            eventMapBuilderNewBuilder.appendParam("enter_from", this.config.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("enter_method", this.config.LIZJ);
            eventMapBuilderNewBuilder.appendParam("trigger_duration", C0UMS.LIZ());
            Bundle bundle = this.config.LJIILIIL;
            if (bundle != null) {
                numValueOf2 = Integer.valueOf(bundle.getInt("is_from_graphic_detail"));
            }
            eventMapBuilderNewBuilder.appendParam("is_from_graphic_detail", numValueOf2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_trans_layer", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsPanel", "com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsPanel", "mobEnterFromLongPress", "()V", "0");
        }
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    @Override // X.InterfaceC945000aad
    public void dismiss(String exitMethod) {
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        dismiss();
    }

    @Override // X.InterfaceC1083810eCW
    public void fetchUserActiveStatus(List<? extends IMContact> list) {
        IUserActiveViewModel mActiveStatusVM;
        if (list != null && (mActiveStatusVM = getMActiveStatusVM()) != null) {
            mActiveStatusVM.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) list), UserActiveFetchScene.LONG_PRESS_PULL, 0);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            setContentView(getLayoutId());
            Window window = getWindow();
            if (window != null) {
                C853520XTn.LJIIIIZZ(window, 0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.soc5.di.soc24", "oc", "java/lang/Exception", ProfileManager.VERSION);
            e.toString();
        }
        EventBusWrapper.post(new C1084110eD0(null));
        mobEnterFromLongPress();
        initViewModel();
        initView();
        C1083510eC2.LIZ = true;
    }

    @Override // X.InterfaceC1083810eCW
    public void onSpeedPlayItemChanged(int i) {
        if (AccountProxyService.userService().isLogin()) {
            return;
        }
        if (i == 0) {
            int iDip2Px = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 12.0f);
            IVideoSpeedService iVideoSpeedService = C1072650duW.LIZ;
            setDialogHeight(C1072650duW.LIZJ + iDip2Px);
            return;
        }
        setDialogHeight(0);
    }

    @Override // X.InterfaceC1083810eCW
    public void setDialogHeight(int i) {
        ViewGroup.LayoutParams layoutParams;
        int iCoerceAtMost = minHeight + RangesKt___RangesKt.coerceAtMost(i, (int) ((UIUtils.getScreenHeight(this.ctx) * 2) / 3.0f));
        Companion.getClass();
        int iIntValue = iCoerceAtMost - topTipHeight$delegate.getValue().intValue();
        SocialActionsContentPanel socialActionsContentPanel = this.mContentPanel;
        if (socialActionsContentPanel != null && (layoutParams = socialActionsContentPanel.getLayoutParams()) != null) {
            layoutParams.height = iIntValue;
        }
    }

    @Override // X.InterfaceC1083810eCW
    public void adjustMessagePanel(List<? extends IMContact> selectedContactList, Rect rect) {
        SocialActionsIMEditPanel socialActionsIMEditPanel;
        SocialActionsContentPanel socialActionsContentPanel;
        SocialActionsPanelRecyclerView socialActionsPanelRecyclerView;
        int i;
        Intrinsics.checkNotNullParameter(selectedContactList, "selectedContactList");
        View view = this.mEditPanelTopShadow;
        int i2 = 8;
        if (view != null) {
            if (selectedContactList.isEmpty()) {
                i = 8;
            } else {
                i = 0;
            }
            view.setVisibility(i);
        }
        View view2 = this.mScrollBottomPadding;
        if (view2 != null) {
            if (!selectedContactList.isEmpty() && C1083510eC2.LIZIZ()) {
                i2 = 0;
            }
            view2.setVisibility(i2);
        }
        if (rect != null && (socialActionsIMEditPanel = this.mImEditPanel) != null) {
            socialActionsIMEditPanel.getGlobalVisibleRect(this.mEditPanelVisibleRect);
            int i3 = rect.bottom;
            int i4 = this.mEditPanelVisibleRect.top;
            int i5 = i3 - i4;
            if (i5 > 0 && i4 != 0 && (socialActionsContentPanel = this.mContentPanel) != null && (socialActionsPanelRecyclerView = socialActionsContentPanel.c) != null) {
                socialActionsPanelRecyclerView.smoothScrollBy(0, i5);
            }
        }
    }

    public SocialActionsPanel(Context context, C1084050eCu c1084050eCu, int i) {
        super(context, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(i, true));
        this.ctx = context;
        this.config = c1084050eCu;
        this.mEditPanelVisibleRect = new Rect();
        this.mActiveStatusVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 712));
        this.mVMStore$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(602));
    }
}
