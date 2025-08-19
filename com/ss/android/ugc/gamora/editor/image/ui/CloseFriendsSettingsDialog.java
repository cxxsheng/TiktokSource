package com.ss.android.ugc.gamora.editor.image.ui;

import O.O;
import X.C0S78;
import X.C0TDB;
import X.C1395270mIs;
import X.C1FTD;
import X.C1FTH;
import X.C1FTI;
import X.C2268221DjV;
import X.C534990Krm;
import X.C747830TFa;
import X.C748930TJg;
import X.C762700TpB;
import X.InterfaceC679930Qey;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.FamiliarCloseFriendsServiceImpl;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS1014S0100000_29;
import kotlin.jvm.internal.ALambdaS189S1100000_13;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CloseFriendsSettingsDialog extends BottomSheetDialogFragment {
    public static final C1FTH Companion = new Object() { // from class: X.1FTH
    };
    public final C1FTI bottomBtnItemData;
    public int friendCount;
    public final AtomicBoolean hasFriendListRefreshCompleted;
    public final Lazy isAllowedRecommend$delegate;
    public final Lazy mBottomBtn$delegate;
    public final Lazy mCloseFriendContain$delegate;
    public final Lazy mCloseFriendContainer$delegate;
    public final Lazy mCloseFriendSelector$delegate;
    public final Lazy mFriendContainer$delegate;
    public final Lazy mFriendSelector$delegate;
    public InterfaceC679930Qey mLoadingDialog;
    public final Lazy mPublicContainer$delegate;
    public final Lazy mPublicSelector$delegate;
    public final Lazy mPublicThickDivider$delegate;
    public final Lazy mPublicThinDivider$delegate;
    public final Lazy mPublishTextView$delegate;
    public final Lazy mStoryTTLContainer$delegate;
    public final Lazy mStoryTTLItemRadio1$delegate;
    public final Lazy mStoryTTLItemRadio2$delegate;
    public final Lazy mStoryTTLItemRadio3$delegate;
    public final Lazy mStoryTTLItemSelector$delegate;
    public final Lazy mStoryTTLRaGroup$delegate;
    public final Lazy mTtlItemTitle$delegate;
    public final VideoPublishEditModel model;
    public final View.OnClickListener onClickListener;
    public final Function0<Unit> refreshQuickPublishBtnAction;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d027e;
    }

    public final C1FTI getBottomBtnItemData() {
        return null;
    }

    public final VideoPublishEditModel getModel() {
        return this.model;
    }

    public final Function0<Unit> getRefreshQuickPublishBtnAction() {
        return this.refreshQuickPublishBtnAction;
    }

    private final TextView getMBottomBtn() {
        return (TextView) this.mBottomBtn$delegate.getValue();
    }

    private final View getMCloseFriendContain() {
        return (View) this.mCloseFriendContain$delegate.getValue();
    }

    private final View getMCloseFriendContainer() {
        return (View) this.mCloseFriendContainer$delegate.getValue();
    }

    private final View getMCloseFriendSelector() {
        return (View) this.mCloseFriendSelector$delegate.getValue();
    }

    private final View getMFriendContainer() {
        return (View) this.mFriendContainer$delegate.getValue();
    }

    private final View getMFriendSelector() {
        return (View) this.mFriendSelector$delegate.getValue();
    }

    private final View getMPublicContainer() {
        return (View) this.mPublicContainer$delegate.getValue();
    }

    private final View getMPublicSelector() {
        return (View) this.mPublicSelector$delegate.getValue();
    }

    private final View getMPublicThickDivider() {
        return (View) this.mPublicThickDivider$delegate.getValue();
    }

    private final View getMPublicThinDivider() {
        return (View) this.mPublicThinDivider$delegate.getValue();
    }

    private final TextView getMPublishTextView() {
        return (TextView) this.mPublishTextView$delegate.getValue();
    }

    private final TextView getMTtlItemTitle() {
        return (TextView) this.mTtlItemTitle$delegate.getValue();
    }

    private final boolean isAllowedRecommend() {
        return ((Boolean) this.isAllowedRecommend$delegate.getValue()).booleanValue();
    }

    public final View getMStoryTTLContainer() {
        return (View) this.mStoryTTLContainer$delegate.getValue();
    }

    public final RadioButton getMStoryTTLItemRadio1() {
        return (RadioButton) this.mStoryTTLItemRadio1$delegate.getValue();
    }

    public final RadioButton getMStoryTTLItemRadio2() {
        return (RadioButton) this.mStoryTTLItemRadio2$delegate.getValue();
    }

    public final RadioButton getMStoryTTLItemRadio3() {
        return (RadioButton) this.mStoryTTLItemRadio3$delegate.getValue();
    }

    public final View getMStoryTTLItemSelector() {
        return (View) this.mStoryTTLItemSelector$delegate.getValue();
    }

    public final RadioGroup getMStoryTTLRaGroup() {
        return (RadioGroup) this.mStoryTTLRaGroup$delegate.getValue();
    }

    private final void initCheckBoxComponent() {
        View mPublicThinDivider = getMPublicThinDivider();
        if (mPublicThinDivider != null) {
            mPublicThinDivider.setVisibility(8);
        }
        View mPublicThickDivider = getMPublicThickDivider();
        if (mPublicThickDivider != null) {
            mPublicThickDivider.setVisibility(0);
        }
        refreshSelector();
    }

    private final void initStoryTTLComponent() {
        C2268221DjV.LIZ().LJ().LIZ();
        getMStoryTTLContainer().setVisibility(8);
    }

    private final void refreshFriendListAndObserver() {
        FamiliarCloseFriendsServiceImpl.LJIJ().LJIILIIL(this, new ALambdaS1014S0100000_29(this, 9));
        FamiliarCloseFriendsServiceImpl.LJIJ().LJIIL(this);
    }

    private final void showCloseFriendGuide() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        FamiliarCloseFriendsServiceImpl.LJIJ();
        Intrinsics.checkNotNull(activity.getSupportFragmentManager());
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View view;
        super.onStart();
        View view2 = getView();
        Object parent = null;
        if (view2 != null) {
            parent = view2.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            view.setBackgroundColor(0);
        }
    }

    private final String buildCloseFriendContentDesc() {
        int i;
        new StringBuilder();
        String strLIZ = C534990Krm.LIZ(R.string.__res_0x7f1164aa);
        View mCloseFriendSelector = getMCloseFriendSelector();
        if (mCloseFriendSelector != null && mCloseFriendSelector.getVisibility() == 0) {
            i = R.string.__res_0x7f118c75;
        } else {
            i = R.string.__res_0x7f118c76;
        }
        String strC = O.C(strLIZ, C534990Krm.LIZ(i));
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }

    private final String buildFriendContentDesc() {
        int i;
        new StringBuilder();
        String strLIZ = C534990Krm.LIZ(R.string.__res_0x7f1164b0);
        View mFriendSelector = getMFriendSelector();
        if (mFriendSelector != null && mFriendSelector.getVisibility() == 0) {
            i = R.string.__res_0x7f118c75;
        } else {
            i = R.string.__res_0x7f118c76;
        }
        String strC = O.C(strLIZ, C534990Krm.LIZ(i));
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }

    private final String buildPublicContentDesc() {
        CharSequence text;
        int i;
        new StringBuilder();
        TextView mPublishTextView = getMPublishTextView();
        if (mPublishTextView != null) {
            text = mPublishTextView.getText();
        } else {
            text = null;
        }
        String strValueOf = String.valueOf(text);
        View mPublicSelector = getMPublicSelector();
        if (mPublicSelector != null && mPublicSelector.getVisibility() == 0) {
            i = R.string.__res_0x7f118c75;
        } else {
            i = R.string.__res_0x7f118c76;
        }
        String strC = O.C(strValueOf, C534990Krm.LIZ(i));
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }

    public final void choosePublic() {
        C747830TFa.LIZ(0);
        VideoPublishEditModel videoPublishEditModel = this.model;
        EditPermissionModel editPermissionModel = videoPublishEditModel.getEditPermissionModel();
        if (editPermissionModel != null) {
            C0TDB.LJIIL(new C1FTD(AwemePermissionModifierTag.EDIT_PAGE_STORY_DIALOG_TO_REMOVE, C0TDB.LJIILIIL(videoPublishEditModel).LIZ, null), editPermissionModel);
        }
        QuickStoryModel quickStoryModel = this.model.getQuickStoryModel();
        if (quickStoryModel != null) {
            quickStoryModel.setNeedUseStoryPermission(false);
        }
        refreshSelector();
        this.refreshQuickPublishBtnAction.invoke();
    }

    public final void handlerCloseFriendCheckClick() throws NumberFormatException {
        int iLIZIZ = FamiliarCloseFriendsServiceImpl.LJIJ().LIZIZ();
        if (this.friendCount == 0) {
            makeErrorToastAndDismiss(C534990Krm.LIZ(R.string.__res_0x7f116818));
        } else if (iLIZIZ == 0) {
            showCloseFriendGuide();
        } else {
            chooseCloseFriend();
        }
    }

    public final void onCloseFriendClick() throws NumberFormatException {
        String string;
        if (!this.hasFriendListRefreshCompleted.compareAndSet(true, true)) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            Context context2 = getContext();
            if (context2 != null) {
                string = context2.getString(R.string.__res_0x7f11854f);
            } else {
                string = null;
            }
            creativeStyleProgressBuilder.LIZ.LIZJ = string;
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1401, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
            this.mLoadingDialog = interfaceC679930QeyLIZ;
            return;
        }
        handlerCloseFriendCheckClick();
    }

    private final void chooseCloseFriend() throws NumberFormatException {
        C747830TFa.LIZ(5);
        VideoPublishEditModel videoPublishEditModel = this.model;
        EditPermissionModel editPermissionModel = videoPublishEditModel.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        C748930TJg.LJIIJ(5, new C1FTD(AwemePermissionModifierTag.EDIT_PAGE_STORY_DIALOG_TO_REMOVE, C0TDB.LJIILIIL(videoPublishEditModel).LIZ, null), editPermissionModel);
        EditPermissionModel editPermissionModel2 = this.model.getEditPermissionModel();
        if (editPermissionModel2 != null) {
            editPermissionModel2.setDuetType(ProfileManager.VERSION);
        }
        EditPermissionModel editPermissionModel3 = this.model.getEditPermissionModel();
        if (editPermissionModel3 != null) {
            editPermissionModel3.setShareToDailyType(ProfileManager.VERSION);
        }
        QuickStoryModel quickStoryModel = this.model.getQuickStoryModel();
        if (quickStoryModel != null) {
            quickStoryModel.setNeedUseStoryPermission(false);
        }
        refreshSelector();
        this.refreshQuickPublishBtnAction.invoke();
    }

    private final void initView() {
        if (getMBottomBtn() == null) {
            TextView mTtlItemTitle = getMTtlItemTitle();
            if (mTtlItemTitle != null) {
                mTtlItemTitle.setText(BrandService.INSTANCE.getString(R.string.__res_0x7f112eb3));
            }
            if (isAllowedRecommend()) {
                TextView mPublishTextView = getMPublishTextView();
                if (mPublishTextView != null) {
                    mPublishTextView.setText(C534990Krm.LIZ(R.string.__res_0x7f1171bf));
                    return;
                }
                return;
            }
            TextView mPublishTextView2 = getMPublishTextView();
            if (mPublishTextView2 == null) {
                return;
            }
            mPublishTextView2.setText(C534990Krm.LIZ(R.string.__res_0x7f1171be));
            return;
        }
        throw null;
    }

    public final void chooseFriend() throws NumberFormatException {
        C747830TFa.LIZ(2);
        VideoPublishEditModel videoPublishEditModel = this.model;
        EditPermissionModel editPermissionModel = videoPublishEditModel.getEditPermissionModel();
        if (editPermissionModel != null) {
            C0TDB.LJIIJJI(new C1FTD(AwemePermissionModifierTag.EDIT_PAGE_STORY_DIALOG_TO_REMOVE, C0TDB.LJIILIIL(videoPublishEditModel).LIZ, null), editPermissionModel);
        }
        EditPermissionModel editPermissionModel2 = this.model.getEditPermissionModel();
        if (editPermissionModel2 != null) {
            editPermissionModel2.setDuetType(ProfileManager.VERSION);
        }
        EditPermissionModel editPermissionModel3 = this.model.getEditPermissionModel();
        if (editPermissionModel3 != null) {
            editPermissionModel3.setShareToDailyType(ProfileManager.VERSION);
        }
        QuickStoryModel quickStoryModel = this.model.getQuickStoryModel();
        if (quickStoryModel != null) {
            quickStoryModel.setNeedUseStoryPermission(false);
        }
        refreshSelector();
        this.refreshQuickPublishBtnAction.invoke();
    }

    private final void refreshSelector() {
        if (C762700TpB.LIZ(this.model)) {
            View mPublicSelector = getMPublicSelector();
            if (mPublicSelector != null) {
                mPublicSelector.setVisibility(8);
            }
            View mFriendSelector = getMFriendSelector();
            if (mFriendSelector != null) {
                mFriendSelector.setVisibility(8);
            }
            View mCloseFriendSelector = getMCloseFriendSelector();
            if (mCloseFriendSelector != null) {
                mCloseFriendSelector.setVisibility(0);
            }
        } else if (C762700TpB.LIZIZ(this.model)) {
            View mPublicSelector2 = getMPublicSelector();
            if (mPublicSelector2 != null) {
                mPublicSelector2.setVisibility(8);
            }
            View mFriendSelector2 = getMFriendSelector();
            if (mFriendSelector2 != null) {
                mFriendSelector2.setVisibility(0);
            }
            View mCloseFriendSelector2 = getMCloseFriendSelector();
            if (mCloseFriendSelector2 != null) {
                mCloseFriendSelector2.setVisibility(8);
            }
        } else {
            View mPublicSelector3 = getMPublicSelector();
            if (mPublicSelector3 != null) {
                mPublicSelector3.setVisibility(0);
            }
            View mFriendSelector3 = getMFriendSelector();
            if (mFriendSelector3 != null) {
                mFriendSelector3.setVisibility(8);
            }
            View mCloseFriendSelector3 = getMCloseFriendSelector();
            if (mCloseFriendSelector3 != null) {
                mCloseFriendSelector3.setVisibility(8);
            }
        }
        View mFriendContainer = getMFriendContainer();
        if (mFriendContainer != null) {
            mFriendContainer.setContentDescription(buildFriendContentDesc());
        }
        View mCloseFriendContainer = getMCloseFriendContainer();
        if (mCloseFriendContainer != null) {
            mCloseFriendContainer.setContentDescription(buildCloseFriendContentDesc());
        }
        View mPublicContainer = getMPublicContainer();
        if (mPublicContainer != null) {
            mPublicContainer.setContentDescription(buildPublicContentDesc());
        }
    }

    public final String buildStoryTTLRadioGroupContentDesc(RadioGroup radioGroup) {
        new StringBuilder();
        String strC = O.C(BrandService.INSTANCE.getString(R.string.__res_0x7f112eb3), "已选中", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(radioGroup, radioGroup.getCheckedRadioButtonId()).getContentDescription().toString());
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }

    public final void makeErrorToastAndDismiss(String str) {
        if (isAdded()) {
            if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                C1395270mIs.LIZJ(0L, new ALambdaS189S1100000_13(this, str, 13));
            } else {
                CreativeStyleToastFactory.LIZJ(getActivity(), str);
                dismissAllowingStateLoss();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View viewFindViewById;
        String string;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            Context context = viewFindViewById.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f110bdc);
            } else {
                string = null;
            }
            viewFindViewById.setContentDescription(string);
            viewFindViewById.setImportantForAccessibility(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 4424));
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        setStyle(1, R.style.__res_0x7f120ccc);
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            int screenHeight = UIUtils.getScreenHeight(window.getContext()) - UIUtils.getStatusBarHeight(window.getContext());
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setSoftInputMode(16);
        }
        return dialogOnCreateDialog;
    }

    public final View bindView(int i, Function0<Unit> function0) {
        View view = getView();
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(function0, 4423));
            }
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initStoryTTLComponent();
        initCheckBoxComponent();
        refreshFriendListAndObserver();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
    }

    private final void initRatioItem(RadioButton radioButton, Pair<Integer, String> pair, C0S78 c0s78) {
        pair.getFirst().intValue();
        c0s78.LIZ();
        radioButton.setTag(pair.getFirst());
        radioButton.setText(pair.getSecond());
        radioButton.setContentDescription(pair.getSecond());
    }

    public CloseFriendsSettingsDialog(C1FTI bottomBtnItemData, VideoPublishEditModel model, Function0<Unit> refreshQuickPublishBtnAction) {
        Intrinsics.checkNotNullParameter(bottomBtnItemData, "bottomBtnItemData");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(refreshQuickPublishBtnAction, "refreshQuickPublishBtnAction");
        this.model = model;
        this.refreshQuickPublishBtnAction = refreshQuickPublishBtnAction;
        this.isAllowedRecommend$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(369));
        this.mPublishTextView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 403));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.mPublicContainer$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 399));
        this.mFriendContainer$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 397));
        this.mTtlItemTitle$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 410));
        this.mCloseFriendContainer$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 395));
        this.mPublicThinDivider$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 402));
        this.mPublicThickDivider$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 401));
        this.mPublicSelector$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 400));
        this.mFriendSelector$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 398));
        this.mCloseFriendSelector$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 396));
        this.mBottomBtn$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 393));
        this.mStoryTTLItemSelector$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 408));
        this.mStoryTTLItemRadio1$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 405));
        this.mStoryTTLItemRadio2$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 406));
        this.mStoryTTLItemRadio3$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 407));
        this.mStoryTTLRaGroup$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 409));
        this.mStoryTTLContainer$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 404));
        this.mCloseFriendContain$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 394));
        this.hasFriendListRefreshCompleted = new AtomicBoolean(false);
        this.onClickListener = new ACListenerS50S0100000_13(this, 250);
    }
}
