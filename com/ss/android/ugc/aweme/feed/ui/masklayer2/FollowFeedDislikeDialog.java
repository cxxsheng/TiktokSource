package com.ss.android.ugc.aweme.feed.ui.masklayer2;

import X.AbstractC1083370eBo;
import X.C1091640eP9;
import X.C1092310eQE;
import X.C1092510eQY;
import X.C811450Vlc;
import X.InterfaceC945000aad;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.ui.LongPressHorizontalScrollView;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.FollowFeedDislikeDialog;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.OptionDescItemLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class FollowFeedDislikeDialog extends BottomSheetDialog implements InterfaceC945000aad {
    public static final C1091640eP9 Companion = new Object() { // from class: X.0eP9
    };
    public final String actionPage;
    public final Aweme aweme;
    public final String enterFrom;
    public final String enterMethod;
    public ActionsManager mActionsManager;
    public BottomSheetBehavior<FrameLayout> mBehavior;
    public LongPressHorizontalScrollView mHorizontalScrollView;
    public LinearLayout mOptionsItemTargetLayout;
    public LinearLayout mOptionsView;
    public View mRootView;
    public float mSlide;
    public View mTopTips;
    public boolean needNormalInit;
    public final String previousPage;
    public final String scene;
    public boolean showing;

    public final boolean getShowing() {
        return this.showing;
    }

    private final void addOptionItemView() {
        String aid;
        ArrayList arrayList = new ArrayList();
        ActionsManager actionsManager = this.mActionsManager;
        Aweme aweme = this.aweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        arrayList.addAll(actionsManager.LJIILL(aid));
        addOptionItemView(arrayList);
    }

    private final void configureBottomSheetBehavior() {
        View viewFindViewById = findViewById(R.id.ehu);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
        this.mBehavior = bottomSheetBehaviorFrom;
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.05GW
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    this.LIZ.mSlide = f;
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    View view;
                    final FollowFeedDislikeDialog followFeedDislikeDialog;
                    View view2;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i != 2) {
                        if (i == 5 && (view2 = (followFeedDislikeDialog = this.LIZ).mRootView) != null) {
                            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.05GU
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    followFeedDislikeDialog.dismiss("direct_exit");
                                }
                            });
                            return;
                        }
                        return;
                    }
                    final FollowFeedDislikeDialog followFeedDislikeDialog2 = this.LIZ;
                    float f = followFeedDislikeDialog2.mSlide;
                    if (((f <= 0.0f || f >= 0.5f) && (f >= 0.0f || f <= -0.5f)) || (view = followFeedDislikeDialog2.mRootView) == null) {
                        return;
                    }
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.05GV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            followFeedDislikeDialog2.dismiss("direct_exit");
                        }
                    });
                }
            });
        }
    }

    private final void initView() {
        ViewGroup.LayoutParams layoutParams;
        this.mRootView = findViewById(R.id.root);
        this.mOptionsView = (LinearLayout) findViewById(R.id.sov);
        this.mTopTips = findViewById(R.id._01h_res_0x7f0aafcd);
        View view = this.mRootView;
        Intrinsics.checkNotNull(view);
        C811450Vlc.LIZ(this, view, false, false);
        configureBottomSheetBehavior();
        addOptionItemView();
        View viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 2137));
            viewFindViewById.setContentDescription("关闭");
            viewFindViewById.setImportantForAccessibility(1);
        }
        View viewFindViewById2 = findViewById(R.id.ehu);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setImportantForAccessibility(1);
            viewFindViewById2.setFocusable(true);
            viewFindViewById2.setClickable(true);
            viewFindViewById2.setBackgroundResource(R.drawable.__res_0x7f0812f1);
        }
        View view2 = this.mRootView;
        if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
            layoutParams.height = UnitUtils.dp2px(160.0d);
        }
    }

    public final void setShowing(boolean z) {
        this.showing = z;
    }

    @Override // X.InterfaceC945000aad
    public void dismiss(String exitMethod) {
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        super.dismiss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!this.needNormalInit) {
            return;
        }
        setContentView(R.layout.__res_0x7f0d083b);
        initView();
    }

    private final void addOptionItemView(List<AbstractC1083370eBo> list) {
        LongPressHorizontalScrollView longPressHorizontalScrollView;
        LinearLayout linearLayout = null;
        View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d0897, (ViewGroup) null);
        if (viewInflate instanceof LongPressHorizontalScrollView) {
            longPressHorizontalScrollView = (LongPressHorizontalScrollView) viewInflate;
        } else {
            longPressHorizontalScrollView = null;
        }
        this.mHorizontalScrollView = longPressHorizontalScrollView;
        int size = list.size();
        View view = this.mTopTips;
        int i = 0;
        if (view != null) {
            view.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.mOptionsView;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout2);
            linearLayout2.addView(this.mHorizontalScrollView);
            ActionsManager actionsManager = this.mActionsManager;
            linearLayout2.indexOfChild(this.mHorizontalScrollView);
            actionsManager.getClass();
            LongPressHorizontalScrollView longPressHorizontalScrollView2 = this.mHorizontalScrollView;
            if (longPressHorizontalScrollView2 != null) {
                linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(longPressHorizontalScrollView2, R.id.wy7);
            }
            this.mOptionsItemTargetLayout = linearLayout;
            int iPx2dp = UnitUtils.px2dp(UIUtils.getScreenWidth(linearLayout2.getContext()));
            C1092310eQE.LIZ(iPx2dp, size);
            for (AbstractC1083370eBo abstractC1083370eBo : list) {
                int i2 = i + 1;
                LinearLayout.LayoutParams layoutParamsLIZIZ = C1092310eQE.LIZIZ(iPx2dp, size, i);
                if (abstractC1083370eBo instanceof C1092510eQY) {
                    Context context = linearLayout2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    insertItemIntoHorizontalScroll((C1092510eQY) abstractC1083370eBo, layoutParamsLIZIZ, context, this.mOptionsItemTargetLayout, -1);
                }
                i = i2;
            }
            linearLayout2.requestLayout();
        }
        View view2 = this.mRootView;
        if (view2 != null) {
            view2.requestLayout();
        }
    }

    @JvmStatic
    public static final FollowFeedDislikeDialog newInstance(Context context, LongPressDialogConfig config) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        return new FollowFeedDislikeDialog(context, config);
    }

    public FollowFeedDislikeDialog(Context context, LongPressDialogConfig longPressDialogConfig) {
        super(context, R.style.__res_0x7f120732);
        Aweme awemeLIZLLL = longPressDialogConfig.LIZLLL();
        this.aweme = awemeLIZLLL;
        String strLJIIIZ = longPressDialogConfig.LJIIIZ();
        strLJIIIZ = strLJIIIZ == null ? "" : strLJIIIZ;
        this.enterFrom = strLJIIIZ;
        String strLJJIIZ = longPressDialogConfig.LJJIIZ();
        strLJJIIZ = strLJJIIZ == null ? "" : strLJJIIZ;
        this.previousPage = strLJJIIZ;
        String strLJIIJ = longPressDialogConfig.LJIIJ();
        strLJIIJ = strLJIIJ == null ? "" : strLJIIJ;
        this.enterMethod = strLJIIJ;
        String strLJJIIZI = longPressDialogConfig.LJJIIZI();
        strLJJIIZI = strLJJIIZI == null ? "" : strLJJIIZI;
        this.scene = strLJJIIZI;
        String strLIZ = longPressDialogConfig.LIZ();
        String str = strLIZ != null ? strLIZ : "";
        this.actionPage = str;
        this.mActionsManager = new ActionsManager(this, awemeLIZLLL, strLJIIIZ, strLJJIIZ, strLJIIJ, context, strLJJIIZI, str, longPressDialogConfig.LJJIJIIJI(), null, null, null, 3584);
        this.needNormalInit = true;
    }

    private final void insertItemIntoHorizontalScroll(C1092510eQY c1092510eQY, LinearLayout.LayoutParams layoutParams, Context context, LinearLayout linearLayout, int i) {
        OptionDescItemLayout optionDescItemLayout = new OptionDescItemLayout(context, null, 6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(optionDescItemLayout, new ACListenerS40S0100000_2(c1092510eQY, 2138));
        optionDescItemLayout.LIZJ(c1092510eQY.a);
        optionDescItemLayout.setBackgroundResource(R.drawable.__res_0x7f0812ba);
        if (linearLayout != null) {
            linearLayout.addView(optionDescItemLayout, i, layoutParams);
        }
    }
}
