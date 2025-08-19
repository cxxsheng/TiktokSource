package com.ss.android.ugc.push.permission_dialog.modelview;

import X.C0HDD;
import X.C0HZA;
import X.C1111090euW;
import X.C1121110fAg;
import X.C15GR;
import X.C168100dw;
import X.C1740710vI2;
import X.C223300mq;
import X.C773640UGh;
import X.C817760Vvn;
import X.C916303bK;
import X.C961620b1R;
import X.InterfaceC20534015Gl;
import X.InterfaceC20534115Gm;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS246S0000000_1;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.DraweeView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.awemepushapi.FestivalRewardInfo;
import com.ss.android.ugc.awemepushapi.PushGuideVideo;
import com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS40S0500000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.ALambdaS940S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes38.dex */
public final class UnSelectDialogFragment extends BasePermissionDialogFragment {
    public UnSelectGuideModel guideModel;
    public C1121110fAg guideVideoPlayer;
    public final Lazy mViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 614));

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public String getNotifyType() {
        return "default";
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/push/permission_dialog/modelview/UnSelectDialogFragment";
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "UnSelectDialogFragment";
    }

    private final C773640UGh getMViewModel() {
        return (C773640UGh) this.mViewModel$delegate.getValue();
    }

    private final int getLayoutResource() {
        this.guideModel = (UnSelectGuideModel) getPushGuideParams().LJJIIJ(UnSelectGuideModel.class);
        return R.layout.__res_0x7f0d2c2b;
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public String getImageUrl() {
        PushNoticeAction pushAction;
        UnSelectGuideModel unSelectGuideModel = this.guideModel;
        if (unSelectGuideModel != null && (pushAction = unSelectGuideModel.getPushAction()) != null) {
            return pushAction.getImageUrl();
        }
        return null;
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public int[] getInvisibleViewIdArrayForCustomSysDialog() {
        return new int[]{R.id.sb9, R.id.sb8, R.id.sb__res_0x7f0a7949, R.id.sb_};
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public void handlePermissionGranted() {
        super.handlePermissionGranted();
        if (!C168100dw.LIZ) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(null), 3, null);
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

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public boolean allowCustomSysDialog() {
        String festivalInfo;
        String guideVideo;
        String str = "";
        if (C223300mq.LIZ) {
            try {
                UnSelectGuideModel unSelectGuideModel = this.guideModel;
                if (unSelectGuideModel == null || (guideVideo = unSelectGuideModel.getGuideVideo()) == null) {
                    guideVideo = "";
                }
                if (GsonProtectorUtils.fromJson(GsonUtil.getGson(), guideVideo, PushGuideVideo.class) != null) {
                    C0HZA.LJI("UnSelectDialogFragment", "[allowCustomSysDialog]return false because guideVideo");
                    return false;
                }
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.mod8.uns3", "allowCustomSysDialog", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            }
        }
        try {
            UnSelectGuideModel unSelectGuideModel2 = (UnSelectGuideModel) getPushGuideParams().LJJIIJ(UnSelectGuideModel.class);
            if (unSelectGuideModel2 != null && (festivalInfo = unSelectGuideModel2.getFestivalInfo()) != null) {
                str = festivalInfo;
            }
            if (GsonProtectorUtils.fromJson(GsonUtil.getGson(), str, FestivalRewardInfo.class) != null) {
                C0HZA.LJI("UnSelectDialogFragment", "[allowCustomSysDialog]return false because festival");
                return false;
            }
            return true;
        } catch (JsonSyntaxException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.pus.per3.mod8.uns3", "allowCustomSysDialog", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return true;
        }
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public void onPositiveClick() {
        InterfaceC20534115Gm interfaceC20534115GmLIZJ;
        C15GR pushPermissionDialogAttr = getPushPermissionDialogAttr();
        if (pushPermissionDialogAttr != null && (interfaceC20534115GmLIZJ = pushPermissionDialogAttr.LIZJ()) != null) {
            interfaceC20534115GmLIZJ.LIZ(this);
        }
        if (!TextUtils.isEmpty(getPushGuideParams().LJIIIIZZ())) {
            C773640UGh mViewModel = getMViewModel();
            String singleScene = getPushGuideParams().LJIIIIZZ();
            String openAllSince = getPushGuideParams().LJIILIIL();
            mViewModel.getClass();
            Intrinsics.checkNotNullParameter(singleScene, "singleScene");
            Intrinsics.checkNotNullParameter(openAllSince, "openAllSince");
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new UnSelectViewModel$setUserSetting$1(openAllSince, singleScene, null), 3, null);
            reportPositiveBtnClick();
            dismissAllowingStateLoss();
            return;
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

    @DebugMetadata(c = "com.ss.android.ugc.push.permission_dialog.modelview.UnSelectDialogFragment$handlePermissionGranted$1", f = "UnSelectDialogFragment.kt", i = {}, l = {324}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.push.permission_dialog.modelview.UnSelectDialogFragment$handlePermissionGranted$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                PushPermissionDialogPuller.PushPermissionInterface pushPermissionInterface = PushPermissionDialogPuller.LIZ;
                this.label = 1;
                if (PushPermissionDialogPuller.LIZIZ(1, "receive_push_range", this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public void setViewToAppDialogView(View originAppDialogView) {
        String title;
        Intrinsics.checkNotNullParameter(originAppDialogView, "originAppDialogView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setViewToAppDialogView]sysDialogStyle:");
        sb.append(getPushGuideParams().LJJJJI());
        C0HZA.LJI("UnSelectDialogFragment", StringBuilderCache.release(sb));
        super.setViewToAppDialogView(originAppDialogView);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.sce);
        UnSelectGuideModel unSelectGuideModel = this.guideModel;
        if (unSelectGuideModel != null) {
            title = unSelectGuideModel.getTitle();
        } else {
            title = null;
        }
        textView.setText(title);
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public void setViewToCustomDialogView(View originAppDialogView) {
        Intrinsics.checkNotNullParameter(originAppDialogView, "originAppDialogView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setViewToCustomDialogView]sysDialogStyle:");
        sb.append(getPushGuideParams().LJJJJI());
        C0HZA.LJI("UnSelectDialogFragment", StringBuilderCache.release(sb));
        super.setViewToCustomDialogView(originAppDialogView);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.sce);
        CharSequence mCustomSysDialogTitle = getMCustomSysDialogTitle();
        if (mCustomSysDialogTitle == null) {
            UnSelectGuideModel unSelectGuideModel = this.guideModel;
            if (unSelectGuideModel != null) {
                mCustomSysDialogTitle = unSelectGuideModel.getTitle();
            } else {
                mCustomSysDialogTitle = null;
            }
        }
        textView.setText(mCustomSysDialogTitle);
    }

    private final void applyIncentiveTask(View view) {
        String festivalInfo;
        try {
            UnSelectGuideModel unSelectGuideModel = this.guideModel;
            if (unSelectGuideModel == null || (festivalInfo = unSelectGuideModel.getFestivalInfo()) == null) {
                festivalInfo = "";
            }
            FestivalRewardInfo festivalRewardInfo = (FestivalRewardInfo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), festivalInfo, FestivalRewardInfo.class);
            if (festivalRewardInfo != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb_).setVisibility(0);
                String incentiveBackground = festivalRewardInfo.getIncentiveBackground();
                if (incentiveBackground != null) {
                    C1111090euW.LIZ(incentiveBackground, new ALambdaS938S0100000_1(view, 30));
                }
                String title = festivalRewardInfo.getTitle();
                if (title != null) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sce)).setText(title);
                }
                String content = festivalRewardInfo.getContent();
                if (content != null) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.scc)).setText(content);
                }
                String positiveBtnText = festivalRewardInfo.getPositiveBtnText();
                if (positiveBtnText != null) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb__res_0x7f0a794b)).setText(positiveBtnText);
                }
                String incentiveIcon = festivalRewardInfo.getIncentiveIcon();
                if (incentiveIcon != null) {
                    C1111090euW.LIZ(incentiveIcon, new ALambdaS940S0100000_3(view, 36));
                }
                String negativeBtnText = festivalRewardInfo.getNegativeBtnText();
                if (negativeBtnText != null) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb8)).setText(negativeBtnText);
                }
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.mod8.uns3", "app1incta", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse festival info error ");
            sb.append(e.getMessage());
            CrashlyticsWrapper.log(6, "OptionalDialogFragment", StringBuilderCache.release(sb));
        }
    }

    private final void initView(View view) {
        String title;
        String text;
        String strLJFF;
        if (this.guideModel == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb9), new ACListenerS40S0100000_2(this, 4475));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sce);
        UnSelectGuideModel unSelectGuideModel = this.guideModel;
        String leftBtnText = null;
        if (unSelectGuideModel != null) {
            title = unSelectGuideModel.getTitle();
        } else {
            title = null;
        }
        textView.setText(title);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.scc);
        UnSelectGuideModel unSelectGuideModel2 = this.guideModel;
        if (unSelectGuideModel2 != null) {
            text = unSelectGuideModel2.getText();
        } else {
            text = null;
        }
        if (TextUtils.isEmpty(text)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(text);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb__res_0x7f0a7949);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 4476));
        int i = C916303bK.LIZ;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ATListenerS246S0000000_1(0));
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb__res_0x7f0a794b);
        UnSelectGuideModel unSelectGuideModel3 = this.guideModel;
        if (unSelectGuideModel3 == null || (strLJFF = unSelectGuideModel3.getRightBtnText()) == null) {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1163ed);
        }
        textView3.setText(strLJFF);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb8);
        UnSelectGuideModel unSelectGuideModel4 = this.guideModel;
        if (unSelectGuideModel4 != null) {
            leftBtnText = unSelectGuideModel4.getLeftBtnText();
        }
        if (TextUtils.isEmpty(leftBtnText)) {
            textView4.setVisibility(8);
        } else {
            textView4.setVisibility(0);
            textView4.setText(leftBtnText);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(this, 4477));
        if (!C223300mq.LIZ && !getPushGuideParams().LJJJ()) {
            initGuideNotice(view);
        } else {
            initGuideVideo(view);
        }
        applyIncentiveTask(view);
    }

    public final void initGuideNotice(View view) {
        String pushTitle;
        String pushContent;
        PushNoticeAction pushAction;
        String imageUrl;
        PushNoticeAction pushAction2;
        PushNoticeAction pushAction3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.id.ohf));
        arrayList.add(Integer.valueOf(R.id.k8d));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, ((Number) it.next()).intValue()).setVisibility(0);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u95);
        UnSelectGuideModel unSelectGuideModel = this.guideModel;
        if (unSelectGuideModel != null && (pushAction3 = unSelectGuideModel.getPushAction()) != null) {
            pushTitle = pushAction3.getPushTitle();
        } else {
            pushTitle = null;
        }
        textView.setText(pushTitle);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u8n);
        UnSelectGuideModel unSelectGuideModel2 = this.guideModel;
        if (unSelectGuideModel2 != null && (pushAction2 = unSelectGuideModel2.getPushAction()) != null) {
            pushContent = pushAction2.getPushContent();
        } else {
            pushContent = null;
        }
        textView2.setText(pushContent);
        DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u7__res_0x7f0a8ae6);
        UnSelectGuideModel unSelectGuideModel3 = this.guideModel;
        if (unSelectGuideModel3 != null && (pushAction = unSelectGuideModel3.getPushAction()) != null && (imageUrl = pushAction.getImageUrl()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[initGuideNotice]set img url:");
            sb.append(imageUrl);
            C0HZA.LJI("UnSelectDialogFragment", StringBuilderCache.release(sb));
            ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithSource(Uri.parse(imageUrl)).build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            if (getMIsCustomSysDialogFromPushSdk()) {
                Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuild, (Object) null, getMRequestRequestListener());
            }
        }
    }

    private final void initGuideVideo(View view) {
        String guideVideo;
        float fFloatValue;
        float fFloatValue2;
        int iFloatValue;
        int iFloatValue2;
        try {
            UnSelectGuideModel unSelectGuideModel = this.guideModel;
            if (unSelectGuideModel == null || (guideVideo = unSelectGuideModel.getGuideVideo()) == null) {
                guideVideo = "";
            }
            PushGuideVideo pushGuideVideo = (PushGuideVideo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), guideVideo, PushGuideVideo.class);
            if (pushGuideVideo != null) {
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
                        iFloatValue = 780;
                    }
                    layoutParams.width = iFloatValue;
                    ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                    Float videoHeight = pushGuideVideo.getVideoHeight();
                    if (videoHeight != null) {
                        iFloatValue2 = (int) videoHeight.floatValue();
                    } else {
                        iFloatValue2 = 420;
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
                    c1121110fAg4.LJI = new ALambdaS40S0500000_42(rotatingDrawable, duxButton, frameLayout, this, view, 6);
                }
                C1121110fAg c1121110fAg5 = this.guideVideoPlayer;
                if (c1121110fAg5 != null) {
                    Lifecycle lifecycle = getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                    Float videoWidth2 = pushGuideVideo.getVideoWidth();
                    if (videoWidth2 != null) {
                        fFloatValue = videoWidth2.floatValue();
                    } else {
                        fFloatValue = 780.0f;
                    }
                    Float videoHeight2 = pushGuideVideo.getVideoHeight();
                    if (videoHeight2 != null) {
                        fFloatValue2 = videoHeight2.floatValue();
                    } else {
                        fFloatValue2 = 420.0f;
                    }
                    c1121110fAg5.LIZ(lifecycle, new C961620b1R(fFloatValue, fFloatValue2));
                    return;
                }
                return;
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.mod8.uns3", "inguvi", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse guide video error ");
            sb.append(e.getMessage());
            CrashlyticsWrapper.log(6, "UnSelectDialogFragment", StringBuilderCache.release(sb));
        }
        initGuideNotice(view);
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutResource(), viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View viewInitFakeSysDialogView = initFakeSysDialogView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (viewInitFakeSysDialogView != null) {
            return viewInitFakeSysDialogView;
        }
        setMIsCustomSysDialogFromPushSdk(false);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
