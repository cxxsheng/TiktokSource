package com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage;

import X.C1030590cog;
import X.C1033760ctn;
import X.C1051920dN5;
import X.C1690690tzM;
import X.C2236808ip;
import X.C508880Jql;
import X.InterfaceC1051350dMA;
import X.InterfaceC1056080dTn;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.BravoComment;
import com.ss.android.ugc.aweme.comment.api.bravo.ICommentController;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommentConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CommentListConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CompatConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ExtConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.FastEmojiConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ImagesPreviewConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.InputAreaConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.WordCountConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.ImagePageConfig;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.btm.BtmPointConst;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.view.CmtTopActionButtonsImageView;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.view.TopView;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.viewmodel.CmtDialogViewModel;
import com.ss.android.ugc.aweme.experiment.CommentMultiImageCountSetting;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CmtDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1030590cog Companion = new Object() { // from class: X.0cog
    };
    public CmtTopActionButtonsImageView closeIcon;
    public InterfaceC1056080dTn commentList;
    public C1033760ctn data;
    public TextView header;
    public FrameLayout markCommentContainer;
    public TopView topView;
    public boolean videoIsPlay;
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 432));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/markanchor/page/cmtpage/CmtDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CmtDialogFragment";
    }

    public final CmtDialogViewModel getViewModel() {
        return (CmtDialogViewModel) this.viewModel$delegate.getValue();
    }

    private final void initObserve() {
        getViewModel().h.observe(this, new C508880Jql(new ALambdaS908S0100000_24(this, 362)));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        this.videoIsPlay = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        super.onResume();
    }

    private final void initBottomSheet() {
        AppCompatDialog appCompatDialog;
        View viewFindViewById;
        Dialog dialog = getDialog();
        if (!(dialog instanceof BottomSheetDialog) || (appCompatDialog = (AppCompatDialog) dialog) == null || (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) == null) {
            return;
        }
        viewFindViewById.setBackgroundColor(0);
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
        bottomSheetBehaviorFrom.setSkipCollapsed(true);
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0ctS
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("CmtDialogFragment");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("newState = ");
                sb.append(i);
                eCLoggerTag.d(StringBuilderCache.release(sb));
                if (i == 5) {
                    this.LIZ.safeDismiss(false);
                }
            }
        });
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        layoutParams.height = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
    }

    private final void initVM() {
        Long l;
        Long l2;
        Map<String, String> linkedHashMap;
        Map<String, String> map;
        CmtDialogViewModel viewModel = getViewModel();
        C1033760ctn c1033760ctn = this.data;
        String str = null;
        if (c1033760ctn != null) {
            l = c1033760ctn.LIZ;
        } else {
            l = null;
        }
        viewModel.a = l;
        CmtDialogViewModel viewModel2 = getViewModel();
        C1033760ctn c1033760ctn2 = this.data;
        if (c1033760ctn2 != null) {
            l2 = c1033760ctn2.LIZJ;
        } else {
            l2 = null;
        }
        viewModel2.b = l2;
        CmtDialogViewModel viewModel3 = getViewModel();
        C1033760ctn c1033760ctn3 = this.data;
        if (c1033760ctn3 != null) {
            str = c1033760ctn3.LJFF;
        }
        viewModel3.c = str;
        CmtDialogViewModel viewModel4 = getViewModel();
        C1033760ctn c1033760ctn4 = this.data;
        if (c1033760ctn4 == null || (map = c1033760ctn4.LJII) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        viewModel4.e = linkedHashMap;
    }

    private final InterfaceC1056080dTn getCommentListFragment() {
        String str;
        String string;
        long jLongValue;
        List listEmptyList;
        Long l;
        ICommentController iCommentControllerCreateCommentController = BravoComment.Companion.get().createCommentController();
        C1033760ctn c1033760ctn = this.data;
        if (c1033760ctn == null || (str = c1033760ctn.LIZIZ) == null) {
            str = "177";
        }
        Long l2 = getViewModel().a;
        if (l2 == null || (string = l2.toString()) == null) {
            string = "";
        }
        String str2 = null;
        String string2 = null;
        BravoConfig bravoConfig = new BravoConfig(str, string, "product_market_anchor_page", null, new C1051920dN5(getViewModel().a, null), null, null, 104);
        C1033760ctn c1033760ctn2 = this.data;
        if (c1033760ctn2 != null && (l = c1033760ctn2.LJ) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        CommentListScene commentListScene = CommentListScene.PRODUCT_EVALUATION;
        C1033760ctn c1033760ctn3 = this.data;
        if (c1033760ctn3 != null) {
            str2 = c1033760ctn3.LIZLLL;
        }
        if (str2 == null || str2.length() == 0 || (listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(str2)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        CommentListConfig commentListConfig = new CommentListConfig(null, false, false, true, false, listEmptyList, true, false, false, false, false, false, false, CollectionsKt__CollectionsKt.mutableListOf("copy", "delete", "report"), null, 0, false, null, null, null, null, null, null, 0, getViewModel(), 33533335);
        CommentPublishScene commentPublishScene = CommentPublishScene.MARK_ANCHOR_COMMENT;
        FastEmojiConfig fastEmojiConfig = new FastEmojiConfig(CollectionsKt__CollectionsKt.emptyList(), false);
        ExtConfig extConfig = new ExtConfig(false, false, false, true, false, null);
        InputAreaConfig inputAreaConfig = new InputAreaConfig(true, null, -1, null);
        Context context = getContext();
        if (context != null) {
            string2 = context.getString(R.string.__res_0x7f112992);
        }
        inputAreaConfig.setHintText(string2);
        CommentListFragment commentListFragmentLIZJ = iCommentControllerCreateCommentController.LIZJ(bravoConfig, new BravoCommentConfig(commentListScene, jLongValue, null, commentListConfig, new BravoInputConfig(commentPublishScene, null, inputAreaConfig, null, fastEmojiConfig, extConfig, new WordCountConfig(true, 0, false), new ImagesPreviewConfig(CommentMultiImageCountSetting.LIZ()), null, null, null, null, true, null, new CompatConfig(null, true, null, null, 32)), new ImagePageConfig(false, false, false, false, new ArrayList(), null), new InterfaceC1051350dMA() { // from class: X.0csx
            @Override // X.InterfaceC1051350dMA
            public final InterfaceC1051350dMA SE() {
                return null;
            }

            @Override // X.InterfaceC1051350dMA
            public final ITrackContext mh() {
                return null;
            }

            @Override // X.InterfaceC1051350dMA
            public final InterfaceC1051350dMA referrerTrackNode() {
                return null;
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x008b  */
            @Override // X.InterfaceC1051350dMA
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void nh(X.C03B7 r6, java.lang.String r7) {
                /*
                    r5 = this;
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "eventName"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
                    java.lang.String r0 = "CmtDialogFragment"
                    com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r2 = r1.tag(r0)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "eventName = "
                    r1.append(r0)
                    r1.append(r7)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.d(r0)
                    com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.CmtDialogFragment r0 = r5.a
                    X.0ctn r0 = r0.data
                    if (r0 == 0) goto L32
                    java.util.Map<java.lang.String, java.lang.String> r0 = r0.LJII
                    if (r0 == 0) goto L32
                    X.C03B7.LJ(r6, r0)
                L32:
                    java.lang.String r1 = "comment_source_label_show"
                    java.lang.String r0 = "comment_source_label_click"
                    java.lang.String[] r0 = new java.lang.String[]{r1, r0}
                    java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                    boolean r0 = r0.contains(r7)
                    if (r0 == 0) goto L93
                    com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.CmtDialogFragment r0 = r5.a
                    com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.viewmodel.CmtDialogViewModel r3 = r0.getViewModel()
                    com.ss.android.ugc.aweme.commerce.sdk.markanchor.btm.BtmPointConst r2 = com.ss.android.ugc.aweme.commerce.sdk.markanchor.btm.BtmPointConst.CMT_TO_OTHER_PAGE
                    java.lang.String r1 = r2.getBtm()
                    com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.CmtDialogFragment r0 = r5.a
                    android.view.View r0 = r0.getView()
                    r3.getClass()
                    java.util.Map r0 = com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.viewmodel.CmtDialogViewModel.Yk1(r1, r0)
                    X.C03B7.LJ(r6, r0)
                    java.lang.String r4 = "comment_source_label_source_btm_token"
                    com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.CmtDialogFragment r0 = r5.a
                    com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.viewmodel.CmtDialogViewModel r1 = r0.getViewModel()
                    java.lang.String r3 = r2.getBtm()
                    com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.CmtDialogFragment r0 = r5.a
                    android.view.View r0 = r0.getView()
                    r1.getClass()
                    if (r3 == 0) goto L8b
                    if (r0 == 0) goto L8b
                    com.bytedance.android.btm.api.BtmSDK r2 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
                    com.bytedance.android.btm.api.model.PageFinder r1 = com.bytedance.android.btm.api.model.PageFinder.via(r0)
                    java.lang.String r0 = "via(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    r0 = 0
                    java.lang.String r2 = r2.createJumpSourceBtmToken(r3, r1, r0)
                    if (r2 != 0) goto L8d
                L8b:
                    java.lang.String r2 = ""
                L8d:
                    r1 = 0
                    java.lang.String r0 = "default"
                    r6.LIZJ(r2, r4, r1, r0)
                L93:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1033240csx.nh(X.03B7, java.lang.String):void");
            }
        }, null, null, null, 1924));
        this.commentList = commentListFragmentLIZJ;
        return commentListFragmentLIZJ;
    }

    public final CmtDialogFragment setCmtDialogFragmentVO(C1033760ctn data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        return this;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ECLogService.INSTANCE.tag("CmtDialogFragment").d("onDismiss");
        if (this.videoIsPlay) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
        }
        super.onDismiss(dialog);
    }

    public final void safeDismiss(boolean z) {
        Map<String, String> map;
        if (z) {
            CmtDialogViewModel viewModel = getViewModel();
            C1033760ctn c1033760ctn = this.data;
            if (c1033760ctn != null) {
                map = c1033760ctn.LJII;
            } else {
                map = null;
            }
            viewModel.Zk1(getView(), "mark_anchor_comment_detail_close_click", BtmPointConst.CMT_CLOSE.getBtm(), map);
        }
        try {
            dismissAllowingStateLoss();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.pag.cmtpage.CmtDialogFragment", "safdis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void addCommentList(final View view) {
        final Fragment fragment;
        try {
            Object commentListFragment = getCommentListFragment();
            if ((commentListFragment instanceof Fragment) && (fragment = (Fragment) commentListFragment) != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.add(R.id.qh4, fragment, "commentFragment");
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                getChildFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0Lxg
                    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                    public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
                        boolean z;
                        ViewGroup viewGroup;
                        Intrinsics.checkNotNullParameter(fm, "fm");
                        Intrinsics.checkNotNullParameter(f, "f");
                        Intrinsics.checkNotNullParameter(v, "v");
                        super.onFragmentViewCreated(fm, f, v, bundle);
                        if (Intrinsics.areEqual(f, fragment)) {
                            CommentService.LIZ.getClass();
                            ViewGroup viewGroupLLJILJIL = CommentServiceImpl.LLLL().LLJILJIL(fragment);
                            if (viewGroupLLJILJIL != null) {
                                View view2 = view;
                                Object parent = viewGroupLLJILJIL.getParent();
                                if (parent != null && ((z = parent instanceof ViewGroup))) {
                                    ViewGroup viewGroup2 = (ViewGroup) parent;
                                    if (viewGroup2 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewGroupLLJILJIL);
                                    }
                                    if (z && (viewGroup = (ViewGroup) parent) != null) {
                                        FrameLayout frameLayout = new FrameLayout(((View) parent).getContext());
                                        int measuredHeight = viewGroupLLJILJIL.getMeasuredHeight();
                                        if (measuredHeight == 0) {
                                            measuredHeight = C047S.LIZ(56);
                                        }
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, measuredHeight));
                                        viewGroup.addView(frameLayout);
                                    }
                                }
                                ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.d_1_res_0x7f0a1fef);
                                if (viewGroup3 != null) {
                                    viewGroup3.addView(viewGroupLLJILJIL);
                                }
                            }
                            this.getChildFragmentManager().unregisterFragmentLifecycleCallbacks(this);
                        }
                    }
                }, true);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.pag.cmtpage.CmtDialogFragment", "addCommentList", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        Long l;
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1206d2);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        String btm = BtmPointConst.CMT_PAGE.getBtm();
        C1033760ctn c1033760ctn = this.data;
        if (c1033760ctn != null) {
            str = c1033760ctn.LJI;
        } else {
            str = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, btm, str);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((Fragment) this);
        BcmParams bcmParams = new BcmParams();
        C1033760ctn c1033760ctn2 = this.data;
        if (c1033760ctn2 != null && (l = c1033760ctn2.LIZ) != null) {
            bcmParams.put("spu_id", l.longValue());
        }
        btmSDK.setBcmPageParams(pageFinderVia, bcmParams, false);
        initVM();
        initObserve();
    }

    public final String formatSpuCommentCount(long j) {
        Object objCreateFailure;
        try {
            if (j >= 100000000) {
                objCreateFailure = "讨论·" + new DecimalFormat("#.#").format(j / 1.0E8d) + "亿人";
            } else if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                objCreateFailure = "讨论·" + j + (char) 20154;
            } else {
                objCreateFailure = "讨论·" + new DecimalFormat("#.#").format(j / 10000.0d) + "万人";
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.pag.cmtpage.CmtDialogFragment", "formatSpuCommentCount", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str == null) {
            return "讨论";
        }
        return str;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Map linkedHashMap;
        String string;
        String str;
        Long l;
        Map<String, String> map;
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initBottomSheet();
        this.header = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ib1);
        this.topView = (TopView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.top_view);
        this.markCommentContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qh4);
        CmtTopActionButtonsImageView cmtTopActionButtonsImageView = (CmtTopActionButtonsImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cy4);
        this.closeIcon = cmtTopActionButtonsImageView;
        if (cmtTopActionButtonsImageView != null) {
            C2236808ip.LIZ(cmtTopActionButtonsImageView, new ALambdaS908S0100000_24(this, 363));
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(0.5f);
            window.setLayout(-1, -2);
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.setWindowAnimations(R.style.__res_0x7f1206ce);
            window.setStatusBarColor(0);
        }
        addCommentList(view);
        CmtDialogViewModel viewModel = getViewModel();
        C1033760ctn c1033760ctn = this.data;
        if (c1033760ctn == null || (map = c1033760ctn.LJII) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        C1033760ctn c1033760ctn2 = this.data;
        String str2 = "";
        if (c1033760ctn2 == null || (l = c1033760ctn2.LIZJ) == null || (string = l.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("select_aggregated_id", string);
        C1033760ctn c1033760ctn3 = this.data;
        if (c1033760ctn3 != null && (str = c1033760ctn3.LIZLLL) != null) {
            str2 = str;
        }
        linkedHashMap.put("focus_comment_id", str2);
        viewModel.Zk1(getView(), "mark_anchor_comment_page_show", BtmPointConst.CMT_PAGE.getBtm(), linkedHashMap);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0792, viewGroup, false);
    }
}
