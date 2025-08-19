package com.ss.android.ugc.aweme.longvideo.panel;

import X.C08OO;
import X.C08OS;
import X.C2202108dE;
import X.C2240608jR;
import X.C2240708jS;
import X.C2241308jY;
import X.C2297908sg;
import X.C2314108vI;
import X.InterfaceC2204508dc;
import X.InterfaceC23475091q;
import Y.ACListenerS40S0100000_2;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideo.panel.PadLongVideoResolutionDialogPanel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PadLongVideoResolutionDialogPanel extends DialogFragment implements InterfaceC2204508dc {
    public InterfaceC23475091q activityVM;
    public final C08OO adapter;
    public C2240708jS fragmentVM;
    public final C08OS lifeCycleObserver;
    public int mLastOrientation;
    public DialogInterface.OnDismissListener onClickListener;
    public final C2314108vI panelParams;
    public final VideoItemParams videoItemParams;
    public static final C2241308jY Companion = new Object() { // from class: X.08jY
    };
    public static final int COLOR_SELECTED = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
    public static final int COLOR_UNSELECTED = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");

    @Override // X.InterfaceC2204508dc
    public void dismissSafe() {
        dismissAllowingStateLoss();
    }

    public final C2314108vI getPanelParams() {
        return this.panelParams;
    }

    public final VideoItemParams getVideoItemParams() {
        return this.videoItemParams;
    }

    private final void initDialogWindow() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(true);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
    }

    private final void updateSelectedItem() {
        String first;
        QLiveData<Pair<String, Boolean>> currentResolution;
        Pair<String, Boolean> value;
        List<String> list = this.adapter.a;
        InterfaceC23475091q interfaceC23475091q = this.activityVM;
        if (interfaceC23475091q != null && (currentResolution = interfaceC23475091q.getCurrentResolution()) != null && (value = currentResolution.getValue()) != null) {
            first = value.getFirst();
        } else {
            first = null;
        }
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) list, first);
        C08OO c08oo = this.adapter;
        int i = c08oo.b;
        c08oo.b = iIndexOf;
        c08oo.notifyItemChanged(i);
        c08oo.notifyItemChanged(c08oo.b);
    }

    private final void bindViewModel() {
        QLiveData<List<String>> qLiveData;
        List<String> value;
        QLiveData<List<String>> qLiveData2;
        List<String> value2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("supportedResolutions=");
        C2240708jS c2240708jS = this.fragmentVM;
        String strJoinToString$default = null;
        if (c2240708jS != null && (qLiveData2 = c2240708jS.a) != null && (value2 = qLiveData2.getValue()) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(value2, null, null, null, 0, null, null, 63, null);
        }
        sb.append(strJoinToString$default);
        ALog.i("LongVideoResolutionVM", StringBuilderCache.release(sb));
        C2240708jS c2240708jS2 = this.fragmentVM;
        if (c2240708jS2 != null && (qLiveData = c2240708jS2.a) != null && (value = qLiveData.getValue()) != null && !value.isEmpty()) {
            bindViewModel$realBind(this);
        } else {
            ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.08jX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PadLongVideoResolutionDialogPanel.bindViewModel$realBind(this.a);
                }
            });
        }
    }

    @Override // X.InterfaceC2204508dc
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.onClickListener = onDismissListener;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.Theme.Black.NoTitleBar.Fullscreen);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogInterface.OnDismissListener onDismissListener = this.onClickListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    private final void bindRv(View view) {
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.v5c);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(this.adapter);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (this.mLastOrientation != newConfig.orientation) {
            dismissAllowingStateLoss();
        }
    }

    @Override // X.InterfaceC2204508dc
    public void show(FragmentManager fragmentManager) {
        if (fragmentManager == null || isAdded()) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(this, "PadLongVideoResolutionDialogPanel");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private final void initView(View view) {
        onBind(view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3088));
        View view2 = (View) view.getParent();
        if (view2 != null) {
            view2.setBackground(null);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.al_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        C2297908sg.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS888S0100000_4(this, 533));
    }

    public final void onBind(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.fragmentVM = C2240608jR.LIZ(this.videoItemParams.feedItemFragment);
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.activityVM = C2202108dE.LIZ((FragmentActivity) context, this.videoItemParams.getEventType());
        bindRv(rootView);
        bindViewModel();
    }

    public static final void bindViewModel$realBind(PadLongVideoResolutionDialogPanel padLongVideoResolutionDialogPanel) {
        String strJoinToString$default;
        QLiveData<List<String>> qLiveData;
        List<String> value;
        QLiveData<List<String>> qLiveData2;
        List<String> value2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realBind supportedResolutions=");
        C2240708jS c2240708jS = padLongVideoResolutionDialogPanel.fragmentVM;
        if (c2240708jS != null && (qLiveData2 = c2240708jS.a) != null && (value2 = qLiveData2.getValue()) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(value2, null, null, null, 0, null, null, 63, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        ALog.i("LongVideoResolutionVM", StringBuilderCache.release(sb));
        C2240708jS c2240708jS2 = padLongVideoResolutionDialogPanel.fragmentVM;
        if (c2240708jS2 != null && (qLiveData = c2240708jS2.a) != null && (value = qLiveData.getValue()) != null) {
            ((ArrayList) padLongVideoResolutionDialogPanel.adapter.a).clear();
            ((ArrayList) padLongVideoResolutionDialogPanel.adapter.a).addAll(value);
            padLongVideoResolutionDialogPanel.updateSelectedItem();
            padLongVideoResolutionDialogPanel.adapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.08OS] */
    public PadLongVideoResolutionDialogPanel(C2314108vI panelParams, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.panelParams = panelParams;
        this.videoItemParams = videoItemParams;
        this.mLastOrientation = 2;
        this.lifeCycleObserver = new ByteXGenericLifecycleObserver() { // from class: X.08OS
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.dismissAllowingStateLoss();
            }
        };
        this.adapter = new C08OO(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this.lifeCycleObserver);
        }
        initView(view);
        initDialogWindow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d2c91, viewGroup, false);
    }
}
