package com.ss.android.ugc.aweme.following.qa;

import X.AbstractC1681100tjt;
import X.AnonymousClass0434;
import X.C05M1;
import X.C05VC;
import X.C1214150hak;
import X.C1681060tjp;
import X.C1681130tjw;
import X.C19353610gt;
import X.C831970Wdc;
import X.InterfaceC1512505pI;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS32S0300000_33;
import Y.ACListenerS4S0300000_2;
import Y.AObjectS170S0100000_33;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.following.model.QuestionInfo;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerDetailViewModel;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.publish.event.VideoPublishEvent;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.NavigationBarUtil;
import com.ss.ugc.aweme.QaCommentStruct;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class QuestionAnswerDetailBottomSheet extends DuxBasicPanelFragment {
    public static final C1681060tjp Companion = new C1681060tjp();
    public Dialog dialogSelf;
    public CompositeDisposable disposes;
    public String enterFrom;
    public QuestionAnswerDetailHeaderHolder headerView;
    public InteractStickerParams interactStickerParams;
    public String outerAwemeGid;
    public String outerAwemeUid;
    public boolean questionDisappear;
    public QuestionInfo questionInfo;
    public final Lazy panelHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 460));
    public final Lazy listView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 264));
    public final Lazy listAdapter$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(125));
    public final Lazy loadingView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 265));
    public final Lazy replyButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 461));
    public final Lazy askButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 457));
    public final Lazy buttonLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 458));
    public final Lazy detailModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 459));

    @JvmStatic
    public static final QuestionAnswerDetailBottomSheet newInstance(QuestionInfo questionInfo, String str, String str2, String str3) {
        Companion.getClass();
        return C1681060tjp.LIZ(questionInfo, str, str2, str3);
    }

    public final CompositeDisposable getDisposes() {
        return this.disposes;
    }

    public final InteractStickerParams getInteractStickerParams() {
        return this.interactStickerParams;
    }

    public final boolean getQuestionDisappear() {
        return this.questionDisappear;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBusWrapper.unregister(this);
        super.onDestroy();
    }

    private final LinearLayout getAskButton() {
        return (LinearLayout) this.askButton$delegate.getValue();
    }

    private final LinearLayout getReplyButton() {
        return (LinearLayout) this.replyButton$delegate.getValue();
    }

    public final LinearLayout getButtonLayout() {
        return (LinearLayout) this.buttonLayout$delegate.getValue();
    }

    public final QuestionAnswerDetailViewModel getDetailModel() {
        return (QuestionAnswerDetailViewModel) this.detailModel$delegate.getValue();
    }

    public final QuestionAnswerDetailRVAdapter getListAdapter() {
        return (QuestionAnswerDetailRVAdapter) this.listAdapter$delegate.getValue();
    }

    public final C05VC getListView() {
        return (C05VC) this.listView$delegate.getValue();
    }

    public final C05M1 getLoadingView() {
        return (C05M1) this.loadingView$delegate.getValue();
    }

    public final int getPanelHeight() {
        return ((Number) this.panelHeight$delegate.getValue()).intValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        Window window2;
        super.onStart();
        Dialog dialog = this.dialogSelf;
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            NavigationBarUtil.navigationBarDark(window2);
        }
        Dialog dialog2 = this.dialogSelf;
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
    }

    private final Drawable getReplyButtonBg() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f060156));
        return new RippleDrawable(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f06016b)), gradientDrawable, null);
    }

    private final void initVM() {
        LiveData liveData;
        MutableLiveData<AbstractC1681100tjt> mutableLiveDataZk1;
        QuestionAnswerDetailViewModel detailModel = getDetailModel();
        if (detailModel != null && (mutableLiveDataZk1 = detailModel.Zk1()) != null) {
            mutableLiveDataZk1.observe(this, new AObjectS170S0100000_33(this, 237));
        }
        QuestionAnswerDetailViewModel detailModel2 = getDetailModel();
        if (detailModel2 != null && (liveData = (LiveData) detailModel2.f.getValue()) != null) {
            liveData.observe(this, new AnonymousClass0434(new ALambdaS917S0100000_33(this, 310)));
        }
    }

    public final void setDisposes(CompositeDisposable compositeDisposable) {
        this.disposes = compositeDisposable;
    }

    public final void setInteractStickerParams(InteractStickerParams interactStickerParams) {
        this.interactStickerParams = interactStickerParams;
    }

    public final void setQuestionDisappear(boolean z) {
        this.questionDisappear = z;
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        this.dialogSelf = dialogOnCreateDialog;
        return dialogOnCreateDialog;
    }

    @Subscribe
    public final void onEvent(VideoPublishEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString("enter_from", this.enterFrom);
        outState.putSerializable("sticker_info", this.questionInfo);
        outState.putSerializable("outer_aweme_gid", this.outerAwemeGid);
        outState.putSerializable("outer_aweme_uid", this.outerAwemeUid);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        QuestionInfo questionInfo;
        String string;
        String string2;
        QuestionInfo questionInfo2;
        boolean z;
        super.onCreate(bundle);
        C19353610gt.LIZ(1114129, "wenda_detail");
        Bundle arguments = getArguments();
        String string3 = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("sticker_info");
        } else {
            serializable = null;
        }
        if (serializable instanceof QuestionInfo) {
            questionInfo = (QuestionInfo) serializable;
        } else {
            questionInfo = null;
        }
        this.questionInfo = questionInfo;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string = arguments2.getString("enter_from");
        } else {
            string = null;
        }
        this.enterFrom = string;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string2 = arguments3.getString("outer_aweme_gid");
        } else {
            string2 = null;
        }
        this.outerAwemeGid = string2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            string3 = arguments4.getString("outer_aweme_uid");
        }
        this.outerAwemeUid = string3;
        QuestionInfo questionInfo3 = this.questionInfo;
        if (questionInfo3 != null) {
            QuestionAnswerDetailViewModel detailModel = getDetailModel();
            if (detailModel != null) {
                detailModel.d = questionInfo3.getQuestionId();
            }
            QuestionAnswerDetailViewModel detailModel2 = getDetailModel();
            if (detailModel2 != null) {
                detailModel2.e = questionInfo3.getQuestionType();
            }
            QuestionAnswerDetailViewModel detailModel3 = getDetailModel();
            if (detailModel3 != null) {
                detailModel3.c = questionInfo3.getExtraData();
            }
        }
        QuestionInfo questionInfo4 = this.questionInfo;
        if ((questionInfo4 != null && questionInfo4.getQuestionType() == 0) || ((questionInfo2 = this.questionInfo) != null && questionInfo2.canSee())) {
            z = false;
        } else {
            z = true;
        }
        this.questionDisappear = z;
        setMaxPanelHeight(getPanelHeight());
        setUseToneBg(true);
        setAdaptNavBarColor(true);
        setBackgroundDimEnable(true);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        setPanelHeader(new C831970Wdc(contextRequireContext, false));
        EventBusWrapper.register(this);
    }

    private final void configBottomButton(FrameLayout frameLayout) {
        LinearLayout buttonLayout = getButtonLayout();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.BGReverse));
        buttonLayout.setBackground(gradientDrawable);
        LinearLayout askButton = getAskButton();
        DmtTextView dmtTextView = new DmtTextView(askButton.getContext());
        dmtTextView.setGravity(17);
        dmtTextView.setTextSize(15.0f);
        dmtTextView.getPaint().setFakeBoldText(true);
        dmtTextView.setText("去提问");
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.TextReverse));
        int iDp2px = UnitUtils.dp2px(24.0d);
        askButton.addView(dmtTextView);
        askButton.setGravity(17);
        askButton.setPadding(iDp2px, 0, iDp2px, 0);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.BGInputReverse));
        askButton.setBackground(gradientDrawable2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(askButton, new ACListenerS4S0300000_2(askButton, askButton, this, 96));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, UnitUtils.dp2px(44.0d));
        layoutParams.weight = 1.0f;
        layoutParams.gravity = 81;
        layoutParams.setMarginStart(UnitUtils.dp2px(8.0d));
        layoutParams.setMarginEnd(UnitUtils.dp2px(8.0d));
        layoutParams.bottomMargin = UnitUtils.dp2px(20.0d);
        buttonLayout.addView(askButton, layoutParams);
        LinearLayout replyButton = getReplyButton();
        DmtTextView dmtTextView2 = new DmtTextView(replyButton.getContext());
        dmtTextView2.setGravity(17);
        dmtTextView2.setTextSize(15.0f);
        dmtTextView2.getPaint().setFakeBoldText(true);
        dmtTextView2.setText(dmtTextView2.getContext().getString(R.string.__res_0x7f11324f));
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.ConstTextInverse));
        int iDp2px2 = UnitUtils.dp2px(24.0d);
        replyButton.addView(dmtTextView2);
        replyButton.setGravity(17);
        replyButton.setPadding(iDp2px2, 0, iDp2px2, 0);
        replyButton.setBackground(getReplyButtonBg());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(replyButton, new ACListenerS32S0300000_33(replyButton, replyButton, this, 0));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, UnitUtils.dp2px(44.0d));
        layoutParams2.weight = 1.0f;
        layoutParams2.gravity = 81;
        layoutParams2.setMarginStart(UnitUtils.dp2px(8.0d));
        layoutParams2.setMarginEnd(UnitUtils.dp2px(8.0d));
        layoutParams2.bottomMargin = UnitUtils.dp2px(20.0d);
        buttonLayout.addView(replyButton, layoutParams2);
        View buttonLayout2 = getButtonLayout();
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, UnitUtils.dp2px(72.0d));
        layoutParams3.gravity = 80;
        frameLayout.addView(buttonLayout2, layoutParams3);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String questionId;
        String questionAuthorId;
        String questionId2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Map<String, String> logExtra = null;
        if (this.questionDisappear) {
            C1681130tjw.LIZJ(1, null, -3, null, null);
            return;
        }
        C05M1 loadingView = getLoadingView();
        loadingView.setTargetHeight(getPanelHeight() - MathKt__MathJVMKt.roundToInt(view.getContext().getResources().getDimension(R.dimen.__res_0x7f070079)));
        QuestionAnswerDetailViewModel detailModel = getDetailModel();
        CompositeDisposable compositeDisposable = this.disposes;
        DmtTextView dmtTextView = loadingView.c;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryButton");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS16S0200000_2(detailModel, compositeDisposable, 570));
        initVM();
        String str = this.outerAwemeGid;
        String str2 = this.outerAwemeUid;
        QuestionInfo questionInfo = this.questionInfo;
        if (questionInfo != null) {
            questionId = questionInfo.getQuestionId();
        } else {
            questionId = null;
        }
        QuestionInfo questionInfo2 = this.questionInfo;
        if (questionInfo2 != null) {
            questionAuthorId = questionInfo2.getQuestionAuthorId();
        } else {
            questionAuthorId = null;
        }
        QuestionInfo questionInfo3 = this.questionInfo;
        if (questionInfo3 != null) {
            questionId2 = questionInfo3.getQuestionId();
        } else {
            questionId2 = null;
        }
        QuestionInfo questionInfo4 = this.questionInfo;
        if (questionInfo4 != null) {
            numValueOf = Integer.valueOf(questionInfo4.getQuestionType());
        } else {
            numValueOf = null;
        }
        String str3 = this.enterFrom;
        QuestionInfo questionInfo5 = this.questionInfo;
        if (questionInfo5 != null) {
            logExtra = questionInfo5.getLogExtra();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from_group_id", str);
        eventMapBuilderNewBuilder.appendParam("from_author_id", str2);
        eventMapBuilderNewBuilder.appendParam("wenda_id", questionId2);
        eventMapBuilderNewBuilder.appendParam("wenda_type", numValueOf);
        eventMapBuilderNewBuilder.appendParam("reply_comment_id", questionId);
        eventMapBuilderNewBuilder.appendParam("reply_user_id", questionAuthorId);
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        if (logExtra != null) {
            for (Map.Entry<String, String> entry : logExtra.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_wenda_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.qa.QuestionAnswerMobHelper", "com.ss.android.ugc.aweme.following.qa.QuestionAnswerMobHelper", "mobQaCommentDetailShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;)V", "0");
        C19353610gt.LIZJ("wenda_detail").LJIIZILJ();
        QuestionAnswerDetailViewModel detailModel2 = getDetailModel();
        if (detailModel2 != null) {
            detailModel2.al1(this.disposes, true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public FrameLayout onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String questionText;
        String authorName;
        QaCommentStruct questionComment;
        QaCommentStruct questionComment2;
        QaCommentStruct questionComment3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FrameLayout frameLayout = new FrameLayout(requireContext());
        if (viewGroup != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.ConstTextInverse));
            viewGroup.setBackground(gradientDrawable);
        }
        if (this.questionDisappear) {
            final Context context = frameLayout.getContext();
            LinearLayout linearLayout = new LinearLayout(context) { // from class: X.0432
                @Override // android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.qa.QuestionAnswerDetailBottomSheet$onCreateView$1$2", "com_ss_android_ugc_aweme_following_qa_QuestionAnswerDetailBottomSheet$onCreateView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // android.widget.LinearLayout, android.view.View
                public final void onMeasure(int i, int i2) {
                    super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.a.getPanelHeight() - MathKt__MathJVMKt.roundToInt(getContext().getResources().getDimension(R.dimen.__res_0x7f070079)), 1073741824));
                }
            };
            linearLayout.setOrientation(1);
            linearLayout.setGravity(17);
            ImageView imageView = new ImageView(linearLayout.getContext());
            imageView.setBackground(ContextCompat.getDrawable(imageView.getContext(), R.drawable.__res_0x7f082025));
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            linearLayout.addView(imageView, new FrameLayout.LayoutParams(UnitUtils.dp2px(80.0d), UnitUtils.dp2px(80.0d)));
            DmtTextView dmtTextView = new DmtTextView(linearLayout.getContext());
            dmtTextView.getPaint().setFakeBoldText(true);
            dmtTextView.setGravity(17);
            dmtTextView.setTextSize(17.0f);
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.TextReverse));
            dmtTextView.setText(R.string.__res_0x7f11324d);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = UnitUtils.dp2px(16.0d);
            layoutParams.bottomMargin = UnitUtils.dp2px(6.0d);
            linearLayout.addView(dmtTextView, layoutParams);
            DmtTextView dmtTextView2 = new DmtTextView(linearLayout.getContext());
            dmtTextView2.setGravity(17);
            dmtTextView2.setTextSize(14.0f);
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.TextReverse3));
            dmtTextView2.setText(R.string.__res_0x7f11226e);
            linearLayout.addView(dmtTextView2);
            frameLayout.addView(linearLayout);
        } else {
            final Context context2 = frameLayout.getContext();
            LinearLayout linearLayout2 = new LinearLayout(context2) { // from class: X.0433
                @Override // android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.qa.QuestionAnswerDetailBottomSheet$onCreateView$1$4", "com_ss_android_ugc_aweme_following_qa_QuestionAnswerDetailBottomSheet$onCreateView$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // android.widget.LinearLayout, android.view.View
                public final void onMeasure(int i, int i2) {
                    super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.a.getPanelHeight() - MathKt__MathJVMKt.roundToInt(getContext().getResources().getDimension(R.dimen.__res_0x7f070079)), 1073741824));
                }
            };
            linearLayout2.setOrientation(1);
            Context context3 = linearLayout2.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            QuestionAnswerDetailHeaderHolder questionAnswerDetailHeaderHolder = new QuestionAnswerDetailHeaderHolder(context3);
            Context context4 = linearLayout2.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            QuestionInfo questionInfo = this.questionInfo;
            String questionId = null;
            if (questionInfo != null) {
                questionText = questionInfo.getQuestionText();
                authorName = questionInfo.getQuestionAuthorNickname();
            } else {
                questionText = null;
                authorName = null;
            }
            questionAnswerDetailHeaderHolder.a.setText(questionText);
            if ((questionText == null || StringsKt__StringsKt.isBlank(questionText)) && questionInfo != null && (questionComment = questionInfo.getQuestionComment()) != null && questionComment.commentSticker != null) {
                questionAnswerDetailHeaderHolder.a.setText(context4.getString(R.string.__res_0x7f113252));
            }
            EmojiViewHelper.checkEmoji(questionAnswerDetailHeaderHolder.a);
            if (questionInfo != null && (questionComment3 = questionInfo.getQuestionComment()) != null && questionComment3.commentDeleted) {
                questionAnswerDetailHeaderHolder.f.setVisibility(8);
                C1214150hak.LJFF(questionAnswerDetailHeaderHolder.a, UnitUtils.dp2px(16.0d));
            }
            if (authorName != null && !StringsKt__StringsKt.isBlank(authorName)) {
                DmtTextView dmtTextView3 = questionAnswerDetailHeaderHolder.b;
                Intrinsics.checkNotNullParameter(authorName, "authorName");
                PopViewManager.LIZ.getClass();
                SpannableString spannableString = new SpannableString(PopViewManager.LIZJ().getResources().getString(R.string.__res_0x7f113253, authorName));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 3, authorName.length() + 3, 33);
                dmtTextView3.setText(spannableString);
            }
            this.headerView = questionAnswerDetailHeaderHolder;
            linearLayout2.addView(questionAnswerDetailHeaderHolder.itemView);
            final C05VC listView = getListView();
            QuestionAnswerDetailRVAdapter listAdapter = getListAdapter();
            QuestionInfo questionInfo2 = this.questionInfo;
            if (questionInfo2 != null) {
                questionId = questionInfo2.getQuestionId();
            }
            listAdapter.y = questionId;
            listAdapter.x = new ALambdaS506S0200000_33(this, listView, 29);
            listAdapter.o = new InterfaceC1512505pI() { // from class: X.0tjr
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    QuestionAnswerDetailViewModel detailModel = this.a.getDetailModel();
                    if (detailModel != null) {
                        detailModel.al1(this.a.getDisposes(), false);
                    }
                }
            };
            listView.setAdapter(getListAdapter());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(listView.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0tk1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    C19353610gt.LIZJ("wenda_detail").LIZLLL();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(getViewTreeObserver(), this);
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
            listView.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.0tjq
                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public final void onChildViewDetachedFromWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public final void onChildViewAttachedToWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    C19353610gt.LIZJ("wenda_detail").LJIILJJIL();
                    removeOnChildAttachStateChangeListener(this);
                }
            });
            FpsMonitorFactory.Companion.create("wenda_detail").startRecyclerView(listView);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
            layoutParams2.weight = 1.0f;
            layoutParams2.bottomMargin = UnitUtils.dp2px(72.0d);
            linearLayout2.addView(listView, layoutParams2);
            frameLayout.addView(linearLayout2);
            frameLayout.addView(getLoadingView());
            QuestionInfo questionInfo3 = this.questionInfo;
            if (questionInfo3 == null || (questionComment2 = questionInfo3.getQuestionComment()) == null || !questionComment2.commentDeleted) {
                configBottomButton(frameLayout);
            }
        }
        if (viewGroup != null) {
            viewGroup.addView(frameLayout);
        }
        return frameLayout;
    }
}
