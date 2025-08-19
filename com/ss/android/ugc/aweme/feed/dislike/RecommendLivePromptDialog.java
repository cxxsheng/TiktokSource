package com.ss.android.ugc.aweme.feed.dislike;

import X.C0ZUU;
import X.C1621630sBy;
import X.C1794806tj;
import X.C1805206vP;
import X.C915890Zpg;
import Y.ACListenerS41S0100000_3;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsDialogListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RecommendLivePromptDialog extends BottomSheetDialogFragment {
    public static final String RECOMMEND_TO_FRIENDS_CONTENT_URI;
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public ILiveRecommendToFriendsDialogListener listener;
    public C1794806tj params;
    public static final C1805206vP Companion = new Object() { // from class: X.06vP
    };
    public static final int SAMPLE_PICTURE_MARGIN = C915890Zpg.LIZIZ(20);

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.compositeDisposable.dispose();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06vP] */
    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/live_recommend_to_friends_dialog_content.webp");
        RECOMMEND_TO_FRIENDS_CONTENT_URI = StringBuilderCache.release(sb);
    }

    private final void logShow() {
        String str;
        String str2;
        String str3;
        Long lValueOf;
        String str4;
        String str5;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1794806tj c1794806tj = this.params;
        String str6 = null;
        if (c1794806tj != null) {
            str = c1794806tj.LIZJ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
        C1794806tj c1794806tj2 = this.params;
        if (c1794806tj2 != null) {
            str2 = c1794806tj2.LIZLLL;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        C1794806tj c1794806tj3 = this.params;
        if (c1794806tj3 != null) {
            str3 = c1794806tj3.LIZ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", str3);
        C1794806tj c1794806tj4 = this.params;
        if (c1794806tj4 != null) {
            lValueOf = Long.valueOf(c1794806tj4.LIZIZ);
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
        C1794806tj c1794806tj5 = this.params;
        if (c1794806tj5 != null) {
            str4 = c1794806tj5.LJFF;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("request_id", str4);
        C1794806tj c1794806tj6 = this.params;
        if (c1794806tj6 != null) {
            str6 = c1794806tj6.LJ;
        }
        eventMapBuilderNewBuilder.appendParam("is_fans", str6);
        C1794806tj c1794806tj7 = this.params;
        if (c1794806tj7 != null && c1794806tj7.LJII) {
            str5 = "more_function";
        } else {
            str5 = "long_press";
        }
        eventMapBuilderNewBuilder.appendParam("share_platform", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_follower_share_guide_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.dislike.RecommendLivePromptDialog", "com.ss.android.ugc.aweme.feed.dislike.RecommendLivePromptDialog", "logShow", "()V", "0");
    }

    public final void logClick() {
        String str;
        String str2;
        String str3;
        Long lValueOf;
        String str4;
        String str5;
        String str6;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1794806tj c1794806tj = this.params;
        String str7 = null;
        if (c1794806tj != null) {
            str = c1794806tj.LIZJ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
        C1794806tj c1794806tj2 = this.params;
        if (c1794806tj2 != null) {
            str2 = c1794806tj2.LIZLLL;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        C1794806tj c1794806tj3 = this.params;
        if (c1794806tj3 != null) {
            str3 = c1794806tj3.LIZ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", str3);
        C1794806tj c1794806tj4 = this.params;
        if (c1794806tj4 != null) {
            lValueOf = Long.valueOf(c1794806tj4.LIZIZ);
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
        C1794806tj c1794806tj5 = this.params;
        if (c1794806tj5 != null) {
            str4 = c1794806tj5.LJFF;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("request_id", str4);
        C1794806tj c1794806tj6 = this.params;
        if (c1794806tj6 != null) {
            str5 = c1794806tj6.LJ;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_fans", str5);
        C1794806tj c1794806tj7 = this.params;
        if (c1794806tj7 != null && c1794806tj7.LJII) {
            str6 = "more_function";
        } else {
            str6 = "long_press";
        }
        eventMapBuilderNewBuilder.appendParam("share_platform", str6);
        C1794806tj c1794806tj8 = this.params;
        if (c1794806tj8 != null) {
            str7 = c1794806tj8.LJI;
        }
        eventMapBuilderNewBuilder.appendParam("action_type", str7);
        eventMapBuilderNewBuilder.appendParam("status", "shared");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_follower_share", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.dislike.RecommendLivePromptDialog", "com.ss.android.ugc.aweme.feed.dislike.RecommendLivePromptDialog", "logClick", "()V", "0");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12093d);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        ILiveRecommendToFriendsDialogListener iLiveRecommendToFriendsDialogListener = this.listener;
        if (iLiveRecommendToFriendsDialogListener != null) {
            iLiveRecommendToFriendsDialogListener.onDismiss();
        }
    }

    public final void showNow(FragmentManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        showNow(manager, "ShareFansPromptDialog");
    }

    private final void configShareButton(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u4h);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS41S0100000_3(this, 326));
        }
    }

    private final AbstractDraweeController<Object, Object> getSamplePictureController(SmartImageView smartImageView) {
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(RECOMMEND_TO_FRIENDS_CONTENT_URI);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(smartImageView.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        return pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        }
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        dialogOnCreateDialog.setCancelable(true);
        return dialogOnCreateDialog;
    }

    private final void configSamplePicture(View view) {
        int iLJJI;
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u4g);
        if (smartImageView != null) {
            if (C0ZUU.LIZ()) {
                iLJJI = (int) C915890Zpg.LIZ(375);
            } else {
                iLJJI = C1621630sBy.LJJI();
            }
            int i = iLJJI - (SAMPLE_PICTURE_MARGIN * 2);
            int i2 = i / 2;
            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
                layoutParams.height = i2;
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
            smartImageView.setController(getSamplePictureController(smartImageView));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void adaptPad(android.view.View r6) {
        /*
            r5 = this;
            boolean r0 = X.C0ZUU.LIZ()
            if (r0 == 0) goto L77
            android.app.Dialog r0 = r5.getDialog()
            r4 = 0
            if (r0 == 0) goto L7a
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L7a
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
            if (r1 == 0) goto L7a
            r0 = 2131370403(0x7f0a21a3, float:1.8360812E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r3 == 0) goto L7b
            android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
        L26:
            boolean r0 = r1 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams
            if (r0 == 0) goto L3d
            androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams) r1
            if (r1 == 0) goto L3d
            r0 = 375(0x177, float:5.25E-43)
            float r0 = (float) r0
            float r0 = X.C915890Zpg.LIZ(r0)
            int r0 = (int) r0
            r1.width = r0
            r0 = 8388613(0x800005, float:1.175495E-38)
            r1.gravity = r0
        L3d:
            if (r6 == 0) goto L78
            android.view.ViewGroup$LayoutParams r2 = r6.getLayoutParams()
        L43:
            boolean r0 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L5d
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            if (r2 == 0) goto L5d
            r0 = 20
            float r1 = (float) r0
            float r0 = X.C915890Zpg.LIZ(r1)
            int r0 = (int) r0
            r2.setMarginEnd(r0)
            float r0 = X.C915890Zpg.LIZ(r1)
            int r0 = (int) r0
            r2.bottomMargin = r0
        L5d:
            if (r3 == 0) goto L62
            r3.setBackground(r4)
        L62:
            if (r6 == 0) goto L77
            r0 = 2131387546(0x7f0a649a, float:1.8395582E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            if (r1 == 0) goto L77
            r0 = 2131247870(0x7f0842fe, float:1.8112285E38)
            android.graphics.drawable.Drawable r0 = X.C1621630sBy.LJIIJJI(r0)
            r1.setBackground(r0)
        L77:
            return
        L78:
            r2 = r4
            goto L43
        L7a:
            r3 = r4
        L7b:
            r1 = r4
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.dislike.RecommendLivePromptDialog.adaptPad(android.view.View):void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        adaptPad(view);
        configSamplePicture(view);
        configShareButton(view);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        super.showNow(manager, str);
        ILiveRecommendToFriendsDialogListener iLiveRecommendToFriendsDialogListener = this.listener;
        if (iLiveRecommendToFriendsDialogListener != null) {
            iLiveRecommendToFriendsDialogListener.onShow();
        }
        logShow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d21fa, viewGroup, false);
    }
}
