package com.ss.android.ugc.aweme.ad.comment.fragment;

import X.C1064590dhW;
import X.C1066080djv;
import X.C1261570ipE;
import X.C20792416Hv;
import X.C20792516Hw;
import X.C2234781CSb;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS61S0100000_24;
import Y.AObjectS162S0100000_24;
import Y.ASListenerS8S0200000_24;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.ComponentActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.photodraweeview.OnPageSelectedListener;
import com.bytedance.photodraweeview.transition.TransitionListener;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.photodraweeview.transition.TransitionPhotoDraweeView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.DiggResultModel;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.FeedBackModel;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.User;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdPhotoViewerDialog extends Dialog implements OnPageSelectedListener, ByteXGenericLifecycleObserver {
    public final FeedBackModel comment;
    public final String commentText;
    public int currentPos;
    public final int foldSize;
    public final Fragment fragment;
    public final boolean isAppend;
    public final Lazy ivDigg$delegate;
    public final List<String> list;
    public final Observer<DiggResultModel> observer;
    public OrientationHelper orientationHelper;
    public final Lazy pager$delegate;
    public final Function1<String, Unit> sendLogFunction;
    public final String strNumFormat;
    public final C20792416Hv transitionAdapter;
    public final Lazy tvDigg$delegate;
    public final Lazy tvIndicator$delegate;
    public final int tvWidth;
    public final C1066080djv viewModel;

    public void com_ss_android_ugc_aweme_ad_comment_fragment_AdPhotoViewerDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_ad_comment_fragment_AdPhotoViewerDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_ad_comment_fragment_AdPhotoViewerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_ad_comment_fragment_AdPhotoViewerDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_ad_comment_fragment_AdPhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_ad_comment_fragment_AdPhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_ad_comment_fragment_AdPhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final FeedBackModel getComment() {
        return this.comment;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final List<String> getList() {
        return this.list;
    }

    public final Function1<String, Unit> getSendLogFunction() {
        return this.sendLogFunction;
    }

    public final boolean isAppend() {
        return this.isAppend;
    }

    private final ImageView getIvDigg() {
        return (ImageView) this.ivDigg$delegate.getValue();
    }

    private final RecyclerView getPager() {
        return (RecyclerView) this.pager$delegate.getValue();
    }

    private final DuxTextView getTvDigg() {
        return (DuxTextView) this.tvDigg$delegate.getValue();
    }

    private final DuxTextView getTvIndicator() {
        return (DuxTextView) this.tvIndicator$delegate.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        if (isShowing()) {
            dismiss();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        this.viewModel.e.removeObserver(this.observer);
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        super.dismiss();
    }

    public final void updatePosUI() {
        DuxTextView tvIndicator = getTvIndicator();
        if (tvIndicator != null) {
            String str = String.format(Locale.getDefault(), this.strNumFormat, Arrays.copyOf(new Object[]{Integer.valueOf(this.currentPos + 1), Integer.valueOf(this.list.size())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            tvIndicator.setText(str);
        }
    }

    private final void initView() {
        RecyclerView pager = getPager();
        Intrinsics.checkNotNullExpressionValue(pager, "<get-pager>(...)");
        initPager(pager);
        getPager().scrollToPosition(this.currentPos);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.iv_back), new ACListenerS40S0100000_2(this, 1361));
        ImageView ivDigg = getIvDigg();
        if (ivDigg != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ivDigg, new ACListenerS61S0100000_24(this, 8));
        }
        View viewFindViewById = findViewById(R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        int i = this.tvWidth;
        int i2 = this.foldSize;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        new C2234781CSb((AppCompatTextView) viewFindViewById, i, i2, context, R.color.__res_0x7f060096).LIZJ(this.commentText);
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public void onPageUnselected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageUnselected(this, i);
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public void onPageSelected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageSelected(this, i);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_ad_comment_fragment_AdPhotoViewerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_ad_comment_fragment_AdPhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AdPhotoViewerDialog adPhotoViewerDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(adPhotoViewerDialog, false);
        }
        adPhotoViewerDialog.com_ss_android_ugc_aweme_ad_comment_fragment_AdPhotoViewerDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_ad_comment_fragment_AdPhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AdPhotoViewerDialog adPhotoViewerDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(adPhotoViewerDialog, true);
        }
        adPhotoViewerDialog.com_ss_android_ugc_aweme_ad_comment_fragment_AdPhotoViewerDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_ad_comment_fragment_AdPhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AdPhotoViewerDialog adPhotoViewerDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(adPhotoViewerDialog, false);
        }
        adPhotoViewerDialog.com_ss_android_ugc_aweme_ad_comment_fragment_AdPhotoViewerDialog__onStop$___twin___();
    }

    private final void initAdapter(RecyclerView recyclerView) {
        recyclerView.setAdapter(this.transitionAdapter);
        setInternalTransitionListener(new TransitionListener() { // from class: X.0eBP
            @Override // com.bytedance.photodraweeview.transition.TransitionListener
            public final void onTransitionChanged(int i, float f) {
            }

            @Override // com.bytedance.photodraweeview.transition.TransitionListener
            public final void onTransitionEnd(int i) {
            }

            @Override // com.bytedance.photodraweeview.transition.TransitionListener
            public final void onTransitionBegin(int i) {
                if (i == 2) {
                    this.a.dismiss();
                }
            }
        });
    }

    public final void show(int i) {
        if (!isShowing()) {
            this.currentPos = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        }
    }

    public final void handleDiggResult(DiggResultModel diggResultModel) {
        if (Intrinsics.areEqual(diggResultModel.getCode(), GeckoXAdapter.INVALID_BUCKET_ID)) {
            DuxToast.showText(getContext(), "网络异常，请稍后重试");
            return;
        }
        FeedBackModel feedBackModel = diggResultModel.getFeedBackModel();
        if (feedBackModel == null) {
            return;
        }
        updateDigg(feedBackModel);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window == null) {
            return;
        }
        setContentView(R.layout.__res_0x7f0d0707);
        window.setLayout(-1, -1);
        window.setBackgroundDrawable(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
        initView();
        updateDigg(this.comment);
        updatePosUI();
        this.viewModel.e.observe(this.fragment, this.observer);
    }

    private final void initPager(RecyclerView recyclerView) {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        try {
            new PagerSnapHelper().attachToRecyclerView(recyclerView);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.com4.fra.adp6", "inpag1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        recyclerView.addOnScrollListener(new ASListenerS8S0200000_24(recyclerView, this, 0));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        this.orientationHelper = OrientationHelper.createHorizontalHelper(recyclerView.getLayoutManager());
        initAdapter(recyclerView);
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    private final void updateDigg(FeedBackModel feedBackModel) {
        if (feedBackModel.getId() != this.comment.getId()) {
            return;
        }
        DuxTextView tvDigg = getTvDigg();
        if (tvDigg != null) {
            if (feedBackModel.getUserDigged()) {
                tvDigg.setTextColor(-119723);
            } else {
                tvDigg.setTextColor(-419430401);
            }
            tvDigg.setText(CommentDisplayHelper.getDisplayCount(Long.valueOf(feedBackModel.getDiggCount())));
        }
        ImageView ivDigg = getIvDigg();
        if (ivDigg != null) {
            if (feedBackModel.getUserDigged()) {
                ivDigg.setColorFilter(-119723);
                ivDigg.setAlpha(1.0f);
                ivDigg.setImageResource(R.drawable.__res_0x7f082cfb);
            } else {
                ivDigg.setImageResource(R.drawable.__res_0x7f082cfb);
                ivDigg.setColorFilter(-1);
                ivDigg.setAlpha(0.9f);
            }
        }
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public void onPageSelected(int i, boolean z) {
        OnPageSelectedListener.DefaultImpls.onPageSelected(this, i, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.16Hv] */
    public AdPhotoViewerDialog(final Context context, Fragment fragment, List<String> list, FeedBackModel comment, boolean z, Function1<? super String, Unit> function1) {
        String nickName;
        String feedBackDetail;
        FeedBackModel appendFeedback;
        super(context, R.style.__res_0x7f1205de);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.fragment = fragment;
        this.list = list;
        this.comment = comment;
        this.isAppend = z;
        this.sendLogFunction = function1;
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragment);
        Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
        this.viewModel = C1064590dhW.LIZ(viewModelProviderOf);
        this.foldSize = 2;
        this.strNumFormat = "%s/%s";
        this.pager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 176));
        this.tvIndicator$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 178));
        this.ivDigg$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 175));
        this.tvDigg$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 177));
        this.observer = new AObjectS162S0100000_24(this, 9);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        User user = comment.getUser();
        if (user != null) {
            nickName = user.getNickName();
        } else {
            nickName = null;
        }
        sb.append(nickName);
        sb.append((char) 65306);
        if (!z ? (feedBackDetail = comment.getFeedBackDetail()) == null : !((appendFeedback = comment.getAppendFeedback()) != null && (feedBackDetail = appendFeedback.getFeedBackDetail()) != null)) {
            feedBackDetail = "此用户未填写评价内容";
        }
        sb.append(feedBackDetail);
        this.commentText = StringBuilderCache.release(sb);
        this.tvWidth = UIUtils.getScreenWidth(context) - UnitUtils.dp2px(66.0d);
        this.transitionAdapter = new TransitionPagerAdapter<C20792516Hw>() { // from class: X.16Hv
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.k.getList().size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C20792516Hw(new TransitionPhotoDraweeView(context, null, 6, 0));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C20792516Hw holder = (C20792516Hw) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TransitionPhotoDraweeView transitionPhotoDraweeView = holder.a;
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(this.k.getList().get(i));
                transitionPhotoDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                holder.getTransitionLayout().setMaxDragTransitionFactor(3.0f);
                holder.a.setMaxScaleFactor(2.0f);
            }
        };
    }
}
