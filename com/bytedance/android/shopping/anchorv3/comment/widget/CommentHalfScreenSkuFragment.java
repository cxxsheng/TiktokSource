package com.bytedance.android.shopping.anchorv3.comment.widget;

import X.C15V6;
import X.C20560215Qn;
import X.C20562315Ri;
import Y.ACListenerS54S0200000_42;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductSkuStruct;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.sku.module.CommentSkuPanelGroupModule;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentHalfScreenSkuFragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes38.dex */
public final class CommentHalfScreenSkuFragment extends BottomSheetDialogFragment implements QViewModelOwner, SceneInterface {
    public static final C15V6 Companion = new C15V6();
    public C20562315Ri actionContext;
    public BottomSheetBehavior<FrameLayout> behavior;
    public CommentParams commentParams;
    public Function1<? super String, Unit> commentTitleChangeCB;
    public Function1<? super Map<String, String>, Unit> confirmSkuCallBack;
    public View rootView;
    public final Lazy viewModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C20560215Qn.class), new ALambdaS873S0100000_42((Function0) new ALambdaS873S0100000_42((Fragment) this, 22), 23), new ALambdaS873S0100000_42(this, 24));
    public final QUIManager uiManager = new QUIManager();
    public String productTitle = "";
    public List<PromotionProductSkuStruct> skuInfoList = new ArrayList();
    public Map<String, String> preSelectSkuInfo = new LinkedHashMap();
    public Function0<Unit> dialogDismissCB = new ALambdaS873S0100000_42(this, 20);

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv3/comment/widget/CommentHalfScreenSkuFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CommentHalfScreenSkuFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public final C20560215Qn getViewModel() {
        return (C20560215Qn) this.viewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        super.onDestroy();
        this.uiManager.unbind(CommentSkuPanelGroupModule.class);
    }

    public final void initView() {
        ImageView imageView;
        View view = this.rootView;
        if (view != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS54S0200000_42(this, imageView, 6));
        }
    }

    public final void initViewModel() {
        C20560215Qn viewModel = getViewModel();
        List<PromotionProductSkuStruct> list = this.skuInfoList;
        Map<String, String> preSelectSkuInfo = this.preSelectSkuInfo;
        Function1<? super String, Unit> function1 = this.commentTitleChangeCB;
        String str = this.productTitle;
        Function1<? super Map<String, String>, Unit> function12 = this.confirmSkuCallBack;
        CommentParams commentParams = this.commentParams;
        C20562315Ri c20562315Ri = this.actionContext;
        ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 21);
        viewModel.getClass();
        Intrinsics.checkNotNullParameter(preSelectSkuInfo, "preSelectSkuInfo");
        QLiveData<List<PromotionProductSkuStruct>> qLiveData = viewModel.b;
        if (qLiveData != null) {
            qLiveData.postValue(list);
        }
        viewModel.c.postValue(preSelectSkuInfo);
        QLiveData<String> qLiveData2 = viewModel.e;
        if (qLiveData2 != null) {
            qLiveData2.postValue(str);
        }
        viewModel.d.postValue(preSelectSkuInfo);
        viewModel.i = commentParams;
        viewModel.g = function1;
        viewModel.j = function12;
        viewModel.k = aLambdaS873S0100000_42;
        viewModel.h = c20562315Ri;
    }

    public final void setActionContext(C20562315Ri c20562315Ri) {
        this.actionContext = c20562315Ri;
    }

    public final void setCommentParams(CommentParams commentParams) {
        this.commentParams = commentParams;
    }

    public final void setCommentTitleChangeCB(Function1<? super String, Unit> function1) {
        this.commentTitleChangeCB = function1;
    }

    public final void setConfirmSkuCB(Function1<? super Map<String, String>, Unit> function1) {
        this.confirmSkuCallBack = function1;
    }

    public final void setProductTitle(String str) {
        this.productTitle = str;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initViewModel();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new BottomSheetDialog(context, R.style.__res_0x7f1206b8);
    }

    public final void setPreSelectSkuInfo(Map<String, String> preSelectSku) {
        Intrinsics.checkNotNullParameter(preSelectSku, "preSelectSku");
        Map<String, String> map = this.preSelectSkuInfo;
        map.clear();
        map.putAll(preSelectSku);
    }

    public final void setSkuInfoList(List<PromotionProductSkuStruct> skuInfo) {
        Intrinsics.checkNotNullParameter(skuInfo, "skuInfo");
        this.skuInfoList.addAll(skuInfo);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.15V7
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    Dialog dialog2 = this.a.getDialog();
                    Intrinsics.checkNotNull(dialog2, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                    AppCompatDialog appCompatDialog = (AppCompatDialog) dialog2;
                    View viewFindViewById = appCompatDialog.findViewById(R.id.ehu);
                    if (viewFindViewById != null) {
                        int screenHeight = (int) (ScreenUtils.getScreenHeight(this.a.requireContext()) * 0.73d);
                        viewFindViewById.getLayoutParams().height = screenHeight;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, viewFindViewById.getLayoutParams());
                        CommentHalfScreenSkuFragment commentHalfScreenSkuFragment = this.a;
                        final BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                        bottomSheetBehaviorFrom.setPeekHeight(screenHeight);
                        bottomSheetBehaviorFrom.setSkipCollapsed(true);
                        bottomSheetBehaviorFrom.setHideable(false);
                        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0BA1
                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View bottomSheet, float f) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            }

                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View bottomSheet, int i) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                if (i == 1) {
                                    bottomSheetBehaviorFrom.setState(3);
                                }
                            }
                        });
                        commentHalfScreenSkuFragment.behavior = bottomSheetBehaviorFrom;
                    }
                    View viewFindViewById2 = appCompatDialog.findViewById(R.id.v9__res_0x7f0a9185);
                    if (viewFindViewById2 != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewById2, new View.OnTouchListener() { // from class: X.15V8
                            @Override // android.view.View.OnTouchListener
                            public final boolean onTouch(View view, MotionEvent motionEvent) {
                                view.performClick();
                                return false;
                            }
                        });
                    }
                }
            });
        }
        this.uiManager.bind(CommentSkuPanelGroupModule.class, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0c88, viewGroup, false);
        } else {
            viewInflate = null;
        }
        this.rootView = viewInflate;
        QUIManager qUIManager = this.uiManager;
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        CommentSkuPanelGroupModule commentSkuPanelGroupModule = new CommentSkuPanelGroupModule((ViewGroup) viewInflate);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(commentSkuPanelGroupModule, contextRequireContext, this);
        return this.uiManager.rootView();
    }
}
