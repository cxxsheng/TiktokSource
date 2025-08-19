package com.ss.android.ugc.push.permission_dialog.optionalview;

import X.C0HDD;
import X.C0HZA;
import X.C0UGN;
import X.C1111090euW;
import X.C1121110fAg;
import X.C15GR;
import X.C1740710vI2;
import X.C20534415Gp;
import X.C223300mq;
import X.C916303bK;
import X.C961620b1R;
import X.InterfaceC20534015Gl;
import X.InterfaceC20534115Gm;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS246S0000000_1;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.permission.boot.GoogleCustomSysAlertDialogStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.awemepushapi.FestivalRewardInfo;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PushGuideGroups;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import com.ss.android.ugc.awemepushapi.PushGuideVideo;
import com.ss.android.ugc.awemepushapi.SettingAction;
import com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS265S0300000_42;
import kotlin.jvm.internal.ALambdaS40S0500000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes38.dex */
public final class OptionalDialogFragment extends BasePermissionDialogFragment {
    public static final C20534415Gp Companion = new Object() { // from class: X.15Gp
    };
    public C1121110fAg guideVideoPlayer;
    public View layoutContent;
    public PushGuideAdapter mAdapter;
    public CharSequence mAppDialogPushHintText;
    public RemoteImageView mPushAvatar;
    public DmtTextView mPushCancelBtn;
    public LinearLayout mPushConfirmBtn;
    public DmtTextView mPushConfirmSuperscript;
    public DmtTextView mPushConfirmText;
    public DmtTextView mPushContent;
    public DmtTextView mPushHintTitle;
    public DmtTextView mPushTitle;
    public RecyclerView mRecyclerView;
    public final Lazy mViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 615));
    public float originImFrameElevation;
    public float originLayoutShareElevation;
    public PushGuideMessage pushGuideMessage;

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public String getNotifyType() {
        return "optional";
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/push/permission_dialog/optionalview/OptionalDialogFragment";
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "OptionalDialogFragment";
    }

    private final C0UGN getMViewModel() {
        return (C0UGN) this.mViewModel$delegate.getValue();
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public void onNegativeClick() {
        InterfaceC20534015Gl interfaceC20534015GlLIZ;
        BasePermissionDialogFragment.reportDialogClose$default(this, false, 1, null);
        C15GR pushPermissionDialogAttr = getPushPermissionDialogAttr();
        if (pushPermissionDialogAttr != null && (interfaceC20534015GlLIZ = pushPermissionDialogAttr.LIZ()) != null) {
            interfaceC20534015GlLIZ.LIZ(this);
        }
        dismissAllowingStateLoss();
    }

    public final void setSelectionType() {
        String selectionType;
        PushGuideSelection pushGuideSelectionLLLLIL;
        HashMap<String, Object> dialogReportCommonData = getDialogReportCommonData();
        if (dialogReportCommonData != null) {
            PushGuideAdapter pushGuideAdapter = this.mAdapter;
            if (pushGuideAdapter == null || (pushGuideSelectionLLLLIL = pushGuideAdapter.LLLLIL()) == null || (selectionType = pushGuideSelectionLLLLIL.getSelectionType()) == null) {
                selectionType = "all";
            }
            dialogReportCommonData.put("selection_type", selectionType);
        }
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public int[] getInvisibleViewIdArrayForCustomSysDialog() {
        GoogleCustomSysAlertDialogStatus googleDialogStatus = getGoogleDialogStatus();
        if (googleDialogStatus != null && !googleDialogStatus.supportClickListener) {
            return new int[]{R.id.sb8, R.id.sb__res_0x7f0a7949, R.id.sb_, R.id.u91};
        }
        return new int[]{R.id.sb8, R.id.sb__res_0x7f0a7949, R.id.sb_};
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View view;
        BottomSheetBehavior bottomSheetBehaviorFrom;
        super.onStart();
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            View view2 = getView();
            Object parent = null;
            if (view2 != null) {
                parent = view2.getParent();
            }
            if ((parent instanceof View) && (view = (View) parent) != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(view)) != null) {
                bottomSheetBehaviorFrom.setState(3);
            }
        }
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public boolean allowCustomSysDialog() {
        String guideVideo;
        String festivalInfo;
        String str = "";
        if (C223300mq.LIZ) {
            try {
                PushGuideMessage pushGuideMessage = this.pushGuideMessage;
                if (pushGuideMessage == null || (guideVideo = pushGuideMessage.getGuideVideo()) == null) {
                    guideVideo = "";
                }
                if (GsonProtectorUtils.fromJson(GsonUtil.getGson(), guideVideo, PushGuideVideo.class) != null) {
                    C0HZA.LJI("OptionalDialogFragment", "[allowCustomSysDialog]return false because guideVideo");
                    return false;
                }
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.opt8.opt9", "allowCustomSysDialog", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            }
        }
        try {
            PushGuideMessage pushGuideMessageLIZIZ = getPushGuideParams().LIZIZ();
            if (pushGuideMessageLIZIZ != null && (festivalInfo = pushGuideMessageLIZIZ.getFestivalInfo()) != null) {
                str = festivalInfo;
            }
            if (GsonProtectorUtils.fromJson(GsonUtil.getGson(), str, FestivalRewardInfo.class) != null) {
                C0HZA.LJI("OptionalDialogFragment", "[allowCustomSysDialog]return false because festival");
                return false;
            }
            return true;
        } catch (JsonSyntaxException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.pus.per3.opt8.opt9", "allowCustomSysDialog", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return true;
        }
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public String getImageUrl() {
        List<PushGuideSelection> selections;
        List<PushGuideGroups> pushGroups;
        PushGuideGroups pushGuideGroups;
        if (this.pushGuideMessage == null) {
            this.pushGuideMessage = getPushGuideParams().LIZIZ();
        }
        PushGuideMessage pushGuideMessage = this.pushGuideMessage;
        if (pushGuideMessage != null && (selections = pushGuideMessage.getSelections()) != null) {
            for (PushGuideSelection pushGuideSelection : selections) {
                if (pushGuideSelection.getSelected() == 1 && (pushGroups = pushGuideSelection.getPushGroups()) != null && (pushGuideGroups = pushGroups.get(0)) != null) {
                    return pushGuideGroups.getAvatarUrl();
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public void onPositiveClick() {
        PushGuideSelection pushGuideSelectionLLLLIL;
        InterfaceC20534115Gm interfaceC20534115GmLIZJ;
        InterfaceC20534115Gm interfaceC20534115GmLIZJ2;
        PushGuideAdapter pushGuideAdapter = this.mAdapter;
        if (pushGuideAdapter != null && (pushGuideSelectionLLLLIL = pushGuideAdapter.LLLLIL()) != null) {
            if (Intrinsics.areEqual(getPushGuideParams().getEnterFrom(), PermissionScene.SCENE_HOMEPAGE_FOLLOW_DEPTH.getScene())) {
                C0UGN mViewModel = getMViewModel();
                List<SettingAction> settingActions = pushGuideSelectionLLLLIL.getSettingActions();
                mViewModel.getClass();
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new OptionalViewModel$setUserSettingBatch$1(settingActions, null), 3, null);
            } else {
                C0UGN mViewModel2 = getMViewModel();
                PushGuideMessage pushGuideMessage = this.pushGuideMessage;
                if (pushGuideMessage != null) {
                    pushGuideMessage.getShowReason();
                }
                Map<String, Integer> actionMapCompat = pushGuideSelectionLLLLIL.getActionMapCompat();
                mViewModel2.getClass();
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new OptionalViewModel$setUserSetting$1(actionMapCompat, null), 3, null);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String selectionType = pushGuideSelectionLLLLIL.getSelectionType();
            if (selectionType == null) {
                selectionType = "";
            }
            linkedHashMap.put("selectionType", selectionType);
            C15GR pushPermissionDialogAttr = getPushPermissionDialogAttr();
            if (pushPermissionDialogAttr != null && (interfaceC20534115GmLIZJ2 = pushPermissionDialogAttr.LIZJ()) != null) {
                interfaceC20534115GmLIZJ2.LIZIZ(this, linkedHashMap);
            }
            C15GR pushPermissionDialogAttr2 = getPushPermissionDialogAttr();
            if (pushPermissionDialogAttr2 != null && (interfaceC20534115GmLIZJ = pushPermissionDialogAttr2.LIZJ()) != null) {
                interfaceC20534115GmLIZJ.LIZ(this);
            }
            if (!getMIsCustomSysDialogFromPushSdk()) {
                tryOpenNotificationPermission();
                return;
            }
            reportPositiveBtnClick();
            if (C0HDD.LIZJ(C1740710vI2.LIZJ())) {
                reportPermissionOpen();
            }
            handlePermissionGranted();
            dismissAllowingStateLoss();
        }
    }

    /* JADX WARN: Type inference failed for: r0v35, types: [T, com.facebook.drawee.controller.AbstractDraweeController] */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, java.lang.String] */
    private final void initData() {
        List<PushGuideSelection> selections;
        String selectionTitle;
        String rightBtnText;
        String leftBtnText;
        List<PushGuideSelection> selections2;
        PushGuideGroups pushGuideGroups;
        if (this.pushGuideMessage == null) {
            this.pushGuideMessage = getPushGuideParams().LIZIZ();
        }
        PushGuideMessage pushGuideMessage = this.pushGuideMessage;
        DmtTextView dmtTextView = null;
        if (pushGuideMessage != null) {
            selections = pushGuideMessage.getSelections();
        } else {
            selections = null;
        }
        this.mAdapter = new PushGuideAdapter(selections);
        setSelectionType();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (getMIsCustomSysDialogFromPushSdk()) {
            PushGuideMessage pushGuideMessage2 = this.pushGuideMessage;
            if (pushGuideMessage2 != null && (selections2 = pushGuideMessage2.getSelections()) != null) {
                Iterator<PushGuideSelection> it = selections2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    PushGuideSelection next = it.next();
                    if (next.getSelected() == 1) {
                        List<PushGuideGroups> pushGroups = next.getPushGroups();
                        if (pushGroups == null || (pushGuideGroups = pushGroups.get(0)) == null) {
                            break;
                        }
                        ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithSource(Uri.parse(pushGuideGroups.getAvatarUrl())).build();
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
                        objectRef.element = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[initData]request url:");
                        sb.append(pushGuideGroups.getAvatarUrl());
                        C0HZA.LJI("OptionalDialogFragment", StringBuilderCache.release(sb));
                        objectRef2.element = pushGuideGroups.getAvatarUrl();
                        Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuild, (Object) null, getMRequestRequestListener());
                    }
                }
            } else {
                setMFinishImageDownload(true);
            }
        }
        PushGuideAdapter pushGuideAdapter = this.mAdapter;
        if (pushGuideAdapter != null) {
            pushGuideAdapter.c = new ALambdaS265S0300000_42(this, (OptionalDialogFragment) objectRef2, (Ref.ObjectRef<String>) objectRef, (Ref.ObjectRef<AbstractDraweeController<?, ?>>) 19);
        }
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(this.mAdapter);
        DmtTextView dmtTextView2 = this.mPushHintTitle;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPushHintTitle");
            dmtTextView2 = null;
        }
        PushGuideMessage pushGuideMessage3 = this.pushGuideMessage;
        if (pushGuideMessage3 != null) {
            selectionTitle = pushGuideMessage3.getSelectionTitle();
        } else {
            selectionTitle = null;
        }
        dmtTextView2.setText(selectionTitle);
        DmtTextView dmtTextView3 = this.mPushConfirmText;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPushConfirmText");
            dmtTextView3 = null;
        }
        PushGuideMessage pushGuideMessage4 = this.pushGuideMessage;
        if (pushGuideMessage4 != null) {
            rightBtnText = pushGuideMessage4.getRightBtnText();
        } else {
            rightBtnText = null;
        }
        dmtTextView3.setText(rightBtnText);
        DmtTextView dmtTextView4 = this.mPushCancelBtn;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPushCancelBtn");
            dmtTextView4 = null;
        }
        PushGuideMessage pushGuideMessage5 = this.pushGuideMessage;
        if (pushGuideMessage5 != null) {
            leftBtnText = pushGuideMessage5.getLeftBtnText();
        } else {
            leftBtnText = null;
        }
        dmtTextView4.setText(leftBtnText);
        DmtTextView dmtTextView5 = this.mPushCancelBtn;
        if (dmtTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPushCancelBtn");
            dmtTextView5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, new ACListenerS40S0100000_2(this, 4478));
        LinearLayout linearLayout = this.mPushConfirmBtn;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPushConfirmBtn");
            linearLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 4479));
        View view = this.layoutContent;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutContent");
            view = null;
        }
        DmtTextView dmtTextView6 = this.mPushHintTitle;
        if (dmtTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPushHintTitle");
        } else {
            dmtTextView = dmtTextView6;
        }
        applyIncentiveTask(view, dmtTextView);
    }

    private final void initView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.layoutContent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u95);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mPushTitle = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u8n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mPushContent = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u7__res_0x7f0a8ae6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.mPushAvatar = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u8__res_0x7f0a8b0e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.mPushHintTitle = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u91);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.mRecyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.mPushCancelBtn = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb__res_0x7f0a7949);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.mPushConfirmBtn = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb__res_0x7f0a794b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.mPushConfirmText = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.mPushConfirmSuperscript = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        LinearLayout linearLayout = this.mPushConfirmBtn;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPushConfirmBtn");
            linearLayout = null;
        }
        int i = C916303bK.LIZ;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(linearLayout, new ATListenerS246S0000000_1(0));
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public void setViewToAppDialogView(View originAppDialogView) {
        Intrinsics.checkNotNullParameter(originAppDialogView, "originAppDialogView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setViewToAppDialogView]sysDialogStyle:");
        sb.append(getPushGuideParams().LJJJJI());
        C0HZA.LJI("OptionalDialogFragment", StringBuilderCache.release(sb));
        super.setViewToAppDialogView(originAppDialogView);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.u8__res_0x7f0a8b0e);
        CharSequence charSequence = this.mAppDialogPushHintText;
        if (charSequence != null) {
            textView.setText(charSequence);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.scd).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.xtw).setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.u91);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getResources().getDimension(R.dimen.__res_0x7f070991);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.ohf).setElevation(this.originLayoutShareElevation);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.k8d).setElevation(this.originImFrameElevation);
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public void setViewToCustomDialogView(View originAppDialogView) {
        Intrinsics.checkNotNullParameter(originAppDialogView, "originAppDialogView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setViewToCustomDialogView]sysDialogStyle:");
        sb.append(getPushGuideParams().LJJJJI());
        C0HZA.LJI("OptionalDialogFragment", StringBuilderCache.release(sb));
        super.setViewToCustomDialogView(originAppDialogView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.ohf).setBackgroundResource(R.drawable.__res_0x7f0851c5);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.u8__res_0x7f0a8b0e);
        this.mAppDialogPushHintText = textView.getText();
        CharSequence mCustomSysDialogTitle = getMCustomSysDialogTitle();
        if (mCustomSysDialogTitle == null) {
            mCustomSysDialogTitle = this.mAppDialogPushHintText;
        }
        textView.setText(mCustomSysDialogTitle);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.scd);
        textView2.setText(getPushGuideParams().getContent());
        textView2.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.xtw).setVisibility(0);
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.u91).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.ohf);
        this.originLayoutShareElevation = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getElevation();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setElevation(0.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.k8d);
        this.originImFrameElevation = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getElevation();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setElevation(0.0f);
    }

    private final void initGuideVideo(View view) {
        String guideVideo;
        float fFloatValue;
        float fFloatValue2;
        int iFloatValue;
        int iFloatValue2;
        try {
            PushGuideMessage pushGuideMessage = this.pushGuideMessage;
            if (pushGuideMessage == null || (guideVideo = pushGuideMessage.getGuideVideo()) == null) {
                guideVideo = "";
            }
            PushGuideVideo pushGuideVideo = (PushGuideVideo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), guideVideo, PushGuideVideo.class);
            if (pushGuideVideo != null) {
                initGuideNotice(view, false);
                FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oc1);
                this.guideVideoPlayer = new C1121110fAg();
                DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cuv);
                RotatingDrawable rotatingDrawable = new RotatingDrawable(ContextCompat.getDrawable(requireContext(), R.drawable.__res_0x7f0816c3));
                duxButton.setVisibility(0);
                duxButton.setIcon(rotatingDrawable);
                rotatingDrawable.start();
                C1121110fAg c1121110fAg = this.guideVideoPlayer;
                if (c1121110fAg != null) {
                    frameLayout.setVisibility(0);
                    ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    Float videoWidth = pushGuideVideo.getVideoWidth();
                    if (videoWidth != null) {
                        iFloatValue = (int) videoWidth.floatValue();
                    } else {
                        iFloatValue = OpenOptimizeTakePhotoMaxW.OPTION_W;
                    }
                    layoutParams.width = iFloatValue;
                    ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                    Float videoHeight = pushGuideVideo.getVideoHeight();
                    if (videoHeight != null) {
                        iFloatValue2 = (int) videoHeight.floatValue();
                    } else {
                        iFloatValue2 = 360;
                    }
                    layoutParams2.height = iFloatValue2;
                    c1121110fAg.LIZJ = frameLayout;
                }
                C1121110fAg c1121110fAg2 = this.guideVideoPlayer;
                if (c1121110fAg2 != null) {
                    c1121110fAg2.LIZIZ = pushGuideVideo.getVideoFileName();
                }
                C1121110fAg c1121110fAg3 = this.guideVideoPlayer;
                if (c1121110fAg3 != null) {
                    String videoUrl = pushGuideVideo.getVideoUrl();
                    if (videoUrl == null) {
                        videoUrl = "guideResource" + System.currentTimeMillis();
                    }
                    Intrinsics.checkNotNullParameter(videoUrl, "<set-?>");
                    c1121110fAg3.LIZ = videoUrl;
                }
                C1121110fAg c1121110fAg4 = this.guideVideoPlayer;
                if (c1121110fAg4 != null) {
                    c1121110fAg4.LJI = new ALambdaS40S0500000_42(rotatingDrawable, duxButton, frameLayout, this, view, 7);
                }
                C1121110fAg c1121110fAg5 = this.guideVideoPlayer;
                if (c1121110fAg5 != null) {
                    Lifecycle lifecycle = getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                    Float videoWidth2 = pushGuideVideo.getVideoWidth();
                    if (videoWidth2 != null) {
                        fFloatValue = videoWidth2.floatValue();
                    } else {
                        fFloatValue = 720.0f;
                    }
                    Float videoHeight2 = pushGuideVideo.getVideoHeight();
                    if (videoHeight2 != null) {
                        fFloatValue2 = videoHeight2.floatValue();
                    } else {
                        fFloatValue2 = 360.0f;
                    }
                    c1121110fAg5.LIZ(lifecycle, new C961620b1R(fFloatValue, fFloatValue2));
                    return;
                }
                return;
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.opt8.opt9", "inguvi", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse guide video error ");
            sb.append(e.getMessage());
            CrashlyticsWrapper.log(6, "OptionalDialogFragment", StringBuilderCache.release(sb));
        }
        initGuideNotice(view, true);
    }

    public final void initGuideNotice(View view, boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.id.ohf));
        arrayList.add(Integer.valueOf(R.id.k8d));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, ((Number) it.next()).intValue()).setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        View mAppDialogView = getMAppDialogView();
        if (mAppDialogView != null) {
            initView(mAppDialogView);
            view = mAppDialogView;
        } else {
            initView(view);
        }
        initData();
        if (!C223300mq.LIZ && !getPushGuideParams().LJJJ()) {
            initGuideNotice(view, true);
        } else {
            initGuideVideo(view);
        }
        super.onViewCreated(view, bundle);
    }

    private final void applyIncentiveTask(View view, TextView textView) {
        String festivalInfo;
        try {
            PushGuideMessage pushGuideMessage = this.pushGuideMessage;
            if (pushGuideMessage == null || (festivalInfo = pushGuideMessage.getFestivalInfo()) == null) {
                festivalInfo = "";
            }
            FestivalRewardInfo festivalRewardInfo = (FestivalRewardInfo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), festivalInfo, FestivalRewardInfo.class);
            if (festivalRewardInfo != null) {
                String incentiveBackground = festivalRewardInfo.getIncentiveBackground();
                if (incentiveBackground != null) {
                    C1111090euW.LIZ(incentiveBackground, new ALambdaS938S0100000_1(view, 31));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ohf).setElevation(2.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k8d).setElevation(2.0f);
                String title = festivalRewardInfo.getTitle();
                if (title != null) {
                    textView.setText(getTitleSpannableString(title, festivalRewardInfo.getHighlightText(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061668)));
                }
                String incentiveIcon = festivalRewardInfo.getIncentiveIcon();
                if (incentiveIcon != null) {
                    C1111090euW.LIZ(incentiveIcon, new ALambdaS974S0100000_37(textView, 45));
                }
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.opt8.opt9", "app1incta", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse festival info error ");
            sb.append(e.getMessage());
            CrashlyticsWrapper.log(6, "OptionalDialogFragment", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2c24, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View viewInitFakeSysDialogView = initFakeSysDialogView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (viewInitFakeSysDialogView != null) {
            return viewInitFakeSysDialogView;
        }
        setMIsCustomSysDialogFromPushSdk(false);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
