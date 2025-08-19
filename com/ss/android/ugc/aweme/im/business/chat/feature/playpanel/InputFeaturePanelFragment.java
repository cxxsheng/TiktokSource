package com.ss.android.ugc.aweme.im.business.chat.feature.playpanel;

import X.C1729830v0U;
import X.C1729840v0V;
import X.C1734700v8L;
import X.C470940ISb;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.common.utils.UExKt;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.playpanel.InputFeaturePanelFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.ImNestedCoordinatorLayout;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS1019S0100000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class InputFeaturePanelFragment extends ImHintDialogFragment {
    public static final C1734700v8L Companion = new Object() { // from class: X.0v8L
    };
    public View container;
    public InputPanelParams inputPanelParams;
    public InputFeaturePanelItemAdapter listAdapter;
    public SessionInfo sessionInfo;
    public int bottomState = 4;
    public final int panelHeight = (int) UExKt.dp(512);

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/chat/feature/playpanel/InputFeaturePanelFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "InputFeaturePanelFragment";
    }

    public final InputPanelParams getInputPanelParams() {
        return this.inputPanelParams;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        NotificationManager.LIZ().LJJJJLI();
    }

    public final void initEvent() {
        InputPanelParams inputPanelParams = this.inputPanelParams;
        if (inputPanelParams != null) {
            List<C1729830v0U> data = FeaturePanelDataManager.LIZ.LIZ(inputPanelParams, true);
            if (data == null) {
                data = CollectionsKt__CollectionsKt.emptyList();
            }
            InputFeaturePanelItemAdapter inputFeaturePanelItemAdapter = this.listAdapter;
            if (inputFeaturePanelItemAdapter != null) {
                Intrinsics.checkNotNullParameter(data, "data");
                ((ArrayList) inputFeaturePanelItemAdapter.c).clear();
                ((ArrayList) inputFeaturePanelItemAdapter.c).addAll(data);
                inputFeaturePanelItemAdapter.notifyDataSetChanged();
            }
        }
    }

    public final void refreshData() {
        List<C1729830v0U> listLIZ;
        InputPanelParams inputPanelParams = this.inputPanelParams;
        if (inputPanelParams != null && (listLIZ = FeaturePanelDataManager.LIZ.LIZ(inputPanelParams, false)) != null) {
            Iterator<C1729830v0U> it = listLIZ.iterator();
            while (it.hasNext()) {
                it.next().LJIILIIL = true;
            }
            InputFeaturePanelItemAdapter inputFeaturePanelItemAdapter = this.listAdapter;
            if (inputFeaturePanelItemAdapter != null) {
                ((ArrayList) inputFeaturePanelItemAdapter.c).clear();
                ((ArrayList) inputFeaturePanelItemAdapter.c).addAll(listLIZ);
                inputFeaturePanelItemAdapter.notifyDataSetChanged();
            }
        }
    }

    public final void setInputPanelParams(InputPanelParams inputPanelParams) {
        this.inputPanelParams = inputPanelParams;
    }

    public final void setSessionInfo(SessionInfo sessionInfo) {
        this.sessionInfo = sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onNetDataChange(C1729840v0V event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C470940ISb.LIZIZ(new Runnable() { // from class: X.0v8M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.refreshData();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        View view = this.container;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = this.panelHeight;
            View view2 = this.container;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0vFa
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                ViewParent parent;
                this.a.onDialogShow();
                View view = null;
                if ((dialogInterface instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialogInterface) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                    final InputFeaturePanelFragment inputFeaturePanelFragment = this.a;
                    Object parent2 = viewFindViewById.getParent();
                    if (parent2 instanceof CoordinatorLayout) {
                        view = (View) parent2;
                    }
                    inputFeaturePanelFragment.container = viewFindViewById;
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    if (bottomSheetBehaviorFrom != null) {
                        bottomSheetBehaviorFrom.setPeekHeight(inputFeaturePanelFragment.panelHeight);
                        bottomSheetBehaviorFrom.setState(3);
                        bottomSheetBehaviorFrom.setSkipCollapsed(true);
                        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0vFd
                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View p0, float f) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                            }

                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View p0, int i) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                                InputFeaturePanelFragment inputFeaturePanelFragment2 = inputFeaturePanelFragment;
                                inputFeaturePanelFragment2.bottomState = i;
                                if (i == 5) {
                                    inputFeaturePanelFragment2.dismiss();
                                }
                            }
                        });
                    }
                    if (view != null && (parent = view.getParent()) != null) {
                        parent.requestLayout();
                    }
                }
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.gravity = 80;
        }
        return dialogOnCreateDialog;
    }

    private final void initView(View view) {
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ti1);
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 1, false));
        InputFeaturePanelItemAdapter inputFeaturePanelItemAdapter = new InputFeaturePanelItemAdapter(this.sessionInfo, new ALambdaS865S0100000_34(this, 319));
        this.listAdapter = inputFeaturePanelItemAdapter;
        recyclerView.setAdapter(inputFeaturePanelItemAdapter);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0hp8
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view2, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view2);
                if (childAdapterPosition != 0) {
                    outRect.top = (int) UExKt.dp(8);
                }
                if (childAdapterPosition == state.getItemCount() - 1) {
                    outRect.bottom = (int) UExKt.dp(34);
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ti3);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = this.panelHeight;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
        ImNestedCoordinatorLayout imNestedCoordinatorLayout = (ImNestedCoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ti2);
        if (imNestedCoordinatorLayout != null) {
            imNestedCoordinatorLayout.setNeedInterceptScroll(new ALambdaS1019S0100000_34(this, 0));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        initEvent();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(requireActivity()), R.layout.__res_0x7f0d1828, viewGroup, false);
    }
}
