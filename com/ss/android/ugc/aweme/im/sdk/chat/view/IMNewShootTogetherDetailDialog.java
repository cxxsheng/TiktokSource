package com.ss.android.ugc.aweme.im.sdk.chat.view;

import X.C0CVU;
import X.C0FDZ;
import X.C1707880uR5;
import X.C1723450uqC;
import X.C20433414qf;
import X.C555440Ljf;
import X.C558030Lnq;
import X.C559020LpR;
import X.C569790MGg;
import X.C569800MGh;
import X.C569830MGk;
import X.InterfaceC1250704oA;
import X.InterfaceC420260GTd;
import X.InterfaceC569950MGw;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS100S0100000_13;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ScaleXSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.service.IExternalSTService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.AIPortraitView;
import com.ss.android.ugc.exview.ImImageView;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS41S0100100_13;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class IMNewShootTogetherDetailDialog extends BaseBottomDialogFragment implements InterfaceC569950MGw {
    public static final C569790MGg Companion = new C569790MGg();
    public static final boolean isFoldDevice = IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
    public final int PANEL_MAX_HEIGHT;
    public InterfaceC1250704oA actionCallback;
    public AIPortraitView aiPortraitView;
    public ViewGroup bottomSheetContentView;
    public boolean clickedToJoin;
    public ImImageView closeIv;
    public DuxTextView confirmBtn;
    public View coverContainer;
    public SimpleDraweeView coverImg;
    public DuxTextView coverSlotNumTv;
    public DuxTextView coverTitleTv;
    public final int coverWidth;
    public DuxTextView descriptionTv;
    public int fromPanel;
    public DuxTextView headerTitleTv;
    public View.OnLayoutChangeListener layoutChangeListener;
    public IExternalSTService.InnerAIPhotoDetailParticipateParams params;
    public RecyclerView participantRv;
    public Triple<AiPortraitModelStruct, AiProfileModelResponse, AiPortraitModelListResponse> responseTriple;
    public ImImageView shareIv;
    public InterfaceC420260GTd statusCallback;
    public View statusContainer;
    public DuxTextView statusFailTitleTv;
    public View statusFailWarmImg;
    public DuxTextView statusHintTv;
    public View statusInProgressView;
    public String enterFrom = "";
    public String enterMethod = "";
    public final C569800MGh participantAdapter = new C569800MGh();

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public int layoutResource() {
        return R.layout.__res_0x7f0d1bb6;
    }

    public final Triple<AiPortraitModelStruct, AiProfileModelResponse, AiPortraitModelListResponse> getCacheResponseTriple() {
        return this.responseTriple;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        updateAIPortraitView();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.clickedToJoin) {
            dismissAllowingStateLoss();
        }
    }

    private final boolean needLackModel() {
        IExternalSTService.AIPhotoTaskStatus taskStatus;
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams = this.params;
        IExternalSTService.AIPhotoTaskStatus taskStatus2 = null;
        if (innerAIPhotoDetailParticipateParams != null) {
            taskStatus = innerAIPhotoDetailParticipateParams.getTaskStatus();
        } else {
            taskStatus = null;
        }
        if (taskStatus != IExternalSTService.AIPhotoTaskStatus.UNMIXED) {
            IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams2 = this.params;
            if (innerAIPhotoDetailParticipateParams2 != null) {
                taskStatus2 = innerAIPhotoDetailParticipateParams2.getTaskStatus();
            }
            if (taskStatus2 != IExternalSTService.AIPhotoTaskStatus.REFLOW) {
                return false;
            }
            return true;
        }
        return true;
    }

    private final void updateLayoutOnFoldDevice() {
        ViewGroup viewGroup;
        if (isFoldDevice && (viewGroup = this.bottomSheetContentView) != null) {
            View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.0MGi
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View v, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    AppCompatDialog appCompatDialog;
                    View viewFindViewById;
                    ViewParent parent;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    ViewGroup.LayoutParams layoutParams;
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (i == i5 && i2 == i6 && i4 == i8 && i3 == i7) {
                        return;
                    }
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null) {
                        IMNewShootTogetherDetailDialog iMNewShootTogetherDetailDialog = this.a;
                        View view = null;
                        if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                            Object parent2 = viewFindViewById.getParent();
                            if (parent2 instanceof CoordinatorLayout) {
                                view = (View) parent2;
                            }
                            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                            if (bottomSheetBehaviorFrom != null) {
                                ViewGroup viewGroup2 = iMNewShootTogetherDetailDialog.bottomSheetContentView;
                                if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.rmz)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                                    layoutParams.height = iMNewShootTogetherDetailDialog.PANEL_MAX_HEIGHT;
                                }
                                bottomSheetBehaviorFrom.setPeekHeight(iMNewShootTogetherDetailDialog.PANEL_MAX_HEIGHT);
                                bottomSheetBehaviorFrom.setState(3);
                            }
                            if (view != null && (parent = view.getParent()) != null) {
                                parent.requestLayout();
                            }
                        }
                    }
                    this.a.bindParticipantUser();
                    this.a.initCover();
                }
            };
            this.layoutChangeListener = onLayoutChangeListener;
            viewGroup.addOnLayoutChangeListener(onLayoutChangeListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        View.OnLayoutChangeListener onLayoutChangeListener;
        super.onDestroy();
        this.actionCallback = null;
        ViewGroup viewGroup = this.bottomSheetContentView;
        if (viewGroup != null && (onLayoutChangeListener = this.layoutChangeListener) != null) {
            viewGroup.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC569950MGw
    public void refreshUIByStatusChanged() throws Resources.NotFoundException {
        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshUIByStatusChanged, params=");
        sb.append(this.params);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        refreshDisplay();
    }

    public IMNewShootTogetherDetailDialog() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.PANEL_MAX_HEIGHT = (int) ((UIUtils.getScreenHeight(appContextManager.getApplicationContext()) + UIUtils.getStatusBarHeight(appContextManager.getApplicationContext())) * 0.9d);
        this.coverWidth = UIUtils.getScreenWidth(appContextManager.getApplicationContext()) - C0FDZ.LIZ(32);
    }

    private final void initShareView() {
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams = this.params;
        if (innerAIPhotoDetailParticipateParams != null && innerAIPhotoDetailParticipateParams.getSupportShare()) {
            ImImageView imImageView = this.shareIv;
            if (imImageView != null) {
                C1707880uR5.LJFF(imImageView);
            }
            ImImageView imImageView2 = this.shareIv;
            if (imImageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imImageView2, new ACListenerS40S0100000_2(this, 2681));
                return;
            }
            return;
        }
        ImImageView imImageView3 = this.shareIv;
        if (imImageView3 == null) {
            return;
        }
        C1707880uR5.LIZLLL(imImageView3);
    }

    private final void queryLoraTaskInfo() {
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams = this.params;
        if (innerAIPhotoDetailParticipateParams != null && innerAIPhotoDetailParticipateParams.getLoraTaskDetail() != null) {
            IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams2 = this.params;
            Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams2);
            if (innerAIPhotoDetailParticipateParams2.getLoraTaskDetail() instanceof IAIGCLoraService.MultiPortraitTaskDetail) {
                IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams3 = this.params;
                Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams3);
                Object loraTaskDetail = innerAIPhotoDetailParticipateParams3.getLoraTaskDetail();
                Intrinsics.checkNotNull(loraTaskDetail, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.external.IAIGCLoraService.MultiPortraitTaskDetail");
                updateParticipantsByTaskDetail$default(this, (IAIGCLoraService.MultiPortraitTaskDetail) loraTaskDetail, false, 2, null);
                return;
            }
        }
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams4 = this.params;
        if (innerAIPhotoDetailParticipateParams4 == null || innerAIPhotoDetailParticipateParams4.getLoraTaskId() == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(ImThreadManager.LJ()), null, null, new AnonymousClass1(null), 3, null);
    }

    public final void refreshDisplay() throws Resources.NotFoundException {
        int status;
        Object loraTaskDetail;
        Object loraTaskDetail2;
        IExternalSTService.AIPhotoTaskStatus taskStatus;
        initShareView();
        initCover();
        bindParticipantUser();
        initConfirmBtn();
        updateLayoutOnFoldDevice();
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams = this.params;
        if (innerAIPhotoDetailParticipateParams != null && (taskStatus = innerAIPhotoDetailParticipateParams.getTaskStatus()) != null) {
            status = taskStatus.getStatus();
        } else {
            status = 0;
        }
        IAIGCLoraService.MultiPortraitTaskDetail multiPortraitTaskDetail = null;
        updateTaskStatus(status, null);
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams2 = this.params;
        if (innerAIPhotoDetailParticipateParams2 != null && innerAIPhotoDetailParticipateParams2.getLoraTaskDetail() != null) {
            IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams3 = this.params;
            if (innerAIPhotoDetailParticipateParams3 != null) {
                loraTaskDetail = innerAIPhotoDetailParticipateParams3.getLoraTaskDetail();
            } else {
                loraTaskDetail = null;
            }
            if (loraTaskDetail instanceof IAIGCLoraService.MultiPortraitTaskDetail) {
                IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams4 = this.params;
                if (innerAIPhotoDetailParticipateParams4 != null) {
                    loraTaskDetail2 = innerAIPhotoDetailParticipateParams4.getLoraTaskDetail();
                } else {
                    loraTaskDetail2 = null;
                }
                if (loraTaskDetail2 instanceof IAIGCLoraService.MultiPortraitTaskDetail) {
                    multiPortraitTaskDetail = (IAIGCLoraService.MultiPortraitTaskDetail) loraTaskDetail2;
                }
                updateParticipantsByTaskDetail(multiPortraitTaskDetail, true);
            }
        }
    }

    private final void initConfirmBtn() throws Resources.NotFoundException {
        Drawable drawable;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        DuxTextView duxTextView;
        if (this.params == null || getContext() == null) {
            return;
        }
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams = this.params;
        Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams);
        if (innerAIPhotoDetailParticipateParams.getBtnContent().length() > 0 && (duxTextView = this.confirmBtn) != null) {
            IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams2 = this.params;
            Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams2);
            duxTextView.setText(innerAIPhotoDetailParticipateParams2.getBtnContent());
        }
        DuxTextView duxTextView2 = this.confirmBtn;
        if (duxTextView2 != null) {
            IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams3 = this.params;
            Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams3);
            if (innerAIPhotoDetailParticipateParams3.getForceDark()) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
            } else {
                IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams4 = this.params;
                Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams4);
                if (innerAIPhotoDetailParticipateParams4.isBtnPositive()) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(requireContext().getResources(), R.color.ConstTextInverse);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(requireContext().getResources(), R.color.TextPrimary);
                }
            }
            duxTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
        DuxTextView duxTextView3 = this.confirmBtn;
        if (duxTextView3 != null) {
            IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams5 = this.params;
            Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams5);
            if (innerAIPhotoDetailParticipateParams5.getForceDark()) {
                drawable = requireContext().getResources().getDrawable(R.drawable.__res_0x7f080a79);
            } else {
                IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams6 = this.params;
                Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams6);
                if (innerAIPhotoDetailParticipateParams6.isBtnPositive()) {
                    drawable = requireContext().getResources().getDrawable(R.drawable.__res_0x7f080a73);
                } else {
                    drawable = requireContext().getResources().getDrawable(R.drawable.__res_0x7f080a71);
                }
            }
            duxTextView3.setBackgroundDrawable(drawable);
        }
        DuxTextView duxTextView4 = this.confirmBtn;
        if (duxTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView4, new ACListenerS40S0100000_2(this, 2680));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateAIPortraitView() {
        /*
            r13 = this;
            com.ss.android.ugc.aweme.im.service.service.IExternalSTService$InnerAIPhotoDetailParticipateParams r0 = r13.params
            if (r0 != 0) goto L5
            return
        L5:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.getShowAiPortrait()
            if (r0 != 0) goto L16
            com.ss.android.ugc.exview.AIPortraitView r0 = r13.aiPortraitView
            if (r0 == 0) goto L15
            X.C1707880uR5.LIZLLL(r0)
        L15:
            return
        L16:
            com.ss.android.ugc.exview.AIPortraitView r0 = r13.aiPortraitView
            if (r0 == 0) goto L1d
            X.C1707880uR5.LJFF(r0)
        L1d:
            X.0MGb r0 = com.ss.android.ugc.aweme.im.sdk.chat.setting.ImShootTogetherSetting.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.setting.PhotoDetailContentConfigModel r0 = r0.LIZLLL()
            if (r0 == 0) goto L2d
            java.lang.String r2 = r0.getNoAiAvatarContent()
            if (r2 != 0) goto L2f
        L2d:
            java.lang.String r2 = "上传你的数字形象，与朋友一起合照"
        L2f:
            X.0MGb r0 = com.ss.android.ugc.aweme.im.sdk.chat.setting.ImShootTogetherSetting.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.setting.PhotoDetailContentConfigModel r0 = r0.LIZLLL()
            if (r0 == 0) goto L3f
            java.lang.String r3 = r0.getHasAiAvatarContent()
            if (r3 != 0) goto L41
        L3f:
            java.lang.String r3 = "我的 AI 形象"
        L41:
            com.ss.android.ugc.exview.AIPortraitView r0 = r13.aiPortraitView
            if (r0 == 0) goto L8b
            boolean r0 = r0.LIZ()
            r1 = 1
            r0 = r0 ^ 1
            if (r0 != r1) goto L8b
        L4e:
            r8 = 0
            if (r1 == 0) goto L75
            com.ss.android.ugc.exview.AIPortraitView r1 = r13.aiPortraitView
            if (r1 == 0) goto L75
            com.ss.android.ugc.aweme.im.service.service.IExternalSTService$InnerAIPhotoDetailParticipateParams r0 = r13.params
            if (r0 == 0) goto L5f
            java.lang.String r4 = r0.getEnterFrom()
            if (r4 != 0) goto L61
        L5f:
            java.lang.String r4 = ""
        L61:
            com.ss.android.ugc.aweme.im.service.service.IExternalSTService$InnerAIPhotoDetailParticipateParams r0 = r13.params
            if (r0 == 0) goto L89
            java.lang.String r5 = r0.getEnterMethod()
        L69:
            r0 = 328(0x148, float:4.6E-43)
            kotlin.jvm.internal.AFLambdaS310S0000000_13 r6 = kotlin.jvm.internal.AFLambdaS310S0000000_13.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS310S0000000_13 r6 = (kotlin.jvm.internal.AFLambdaS310S0000000_13) r6
            r7 = 0
            r1.LIZLLL(r2, r3, r4, r5, r6, r7)
        L75:
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.CoroutineScope r7 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog$updateAIPortraitView$2 r10 = new com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog$updateAIPortraitView$2
            r10.<init>(r3, r2, r8)
            r11 = 3
            r9 = r8
            r12 = r8
            kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)
            return
        L89:
            r5 = r8
            goto L69
        L8b:
            r1 = 0
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog.updateAIPortraitView():void");
    }

    public final void bindParticipantUser() {
        if (this.params == null) {
            return;
        }
        ArrayList<C569830MGk> arrayList = new ArrayList<>();
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams = this.params;
        Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams);
        if (innerAIPhotoDetailParticipateParams.getParticipants().isEmpty()) {
            RecyclerView recyclerView = this.participantRv;
            if (recyclerView != null) {
                C1707880uR5.LIZLLL(recyclerView);
                return;
            }
            return;
        }
        RecyclerView recyclerView2 = this.participantRv;
        if (recyclerView2 != null) {
            C1707880uR5.LJFF(recyclerView2);
        }
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams2 = this.params;
        Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams2);
        Iterator<T> it = innerAIPhotoDetailParticipateParams2.getParticipants().iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            IExternalSTService.AIPhotoUserInfoModel aIPhotoUserInfoModel = (IExternalSTService.AIPhotoUserInfoModel) it.next();
            ParticipantType participantType = ParticipantType.TYPE_USER;
            IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams3 = this.params;
            Long conShortId = null;
            if (innerAIPhotoDetailParticipateParams3 != null) {
                conShortId = innerAIPhotoDetailParticipateParams3.getConShortId();
            }
            IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams4 = this.params;
            if (innerAIPhotoDetailParticipateParams4 != null && innerAIPhotoDetailParticipateParams4.getLoraTaskId() != null) {
                z = true;
            }
            arrayList.add(new C569830MGk(participantType, conShortId, Boolean.valueOf(z), aIPhotoUserInfoModel, null, null, null));
        }
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams5 = this.params;
        Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams5);
        int slotNum = innerAIPhotoDetailParticipateParams5.getEffectModel().getSlotNum();
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams6 = this.params;
        Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams6);
        int size = slotNum - innerAIPhotoDetailParticipateParams6.getParticipants().size();
        if (size > 0 && needLackModel()) {
            arrayList.add(new C569830MGk(ParticipantType.TYPE_LACK, null, null, null, null, null, Integer.valueOf(size)));
        }
        C569800MGh c569800MGh = this.participantAdapter;
        c569800MGh.getClass();
        c569800MGh.a = arrayList;
        this.participantAdapter.c = new ALambdaS833S0100000_2(this, 292);
        this.participantAdapter.b = new ALambdaS844S0100000_13(this, 559);
        RecyclerView recyclerView3 = this.participantRv;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new LinearLayoutManager(recyclerView3.getContext(), 0, false));
            recyclerView3.setAdapter(this.participantAdapter);
            TimonTransmit.android_view_View_post(recyclerView3, new Runnable() { // from class: X.0MGm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView recyclerView4 = this.a.participantRv;
                    if (recyclerView4 != null) {
                        recyclerView4.scrollToPosition(r0.participantAdapter.getItemCount() - 1);
                    }
                }
            });
        }
    }

    public final void initCover() {
        boolean z;
        if (this.params == null) {
            return;
        }
        if (UIUtils.getScreenWidth(getContext()) / UIUtils.getScreenHeight(getContext()) > 0.8f) {
            z = true;
            View view = this.coverContainer;
            if (view != null) {
                view.setVisibility(4);
            }
            SimpleDraweeView simpleDraweeView = this.coverImg;
            if (simpleDraweeView != null) {
                TimonTransmit.android_view_View_post(simpleDraweeView, new Runnable() { // from class: X.0MGl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int height;
                        ViewGroup.LayoutParams layoutParams;
                        SimpleDraweeView simpleDraweeView2 = this.a.coverImg;
                        if (simpleDraweeView2 != null) {
                            height = simpleDraweeView2.getHeight();
                        } else {
                            height = 0;
                        }
                        View view2 = this.a.coverContainer;
                        if (view2 != null) {
                            layoutParams = view2.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.width = (height * 3) / 4;
                            }
                        } else {
                            layoutParams = null;
                        }
                        View view3 = this.a.coverContainer;
                        if (view3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                        }
                        View view4 = this.a.coverContainer;
                        if (view4 != null) {
                            view4.setVisibility(0);
                        }
                    }
                });
            }
        } else {
            z = false;
        }
        SimpleDraweeView simpleDraweeView2 = this.coverImg;
        if (simpleDraweeView2 != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView2);
            c555440Ljf.LIZ("IMNewShootTogetherDetailDialog initCover");
            c555440Ljf.LIZ.setConfig(Bitmap.Config.RGB_565);
            IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams = this.params;
            Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams);
            String coverUrl = innerAIPhotoDetailParticipateParams.getEffectModel().getCoverUrl();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = coverUrl;
            if (!z) {
                frescoLoadParams.LJFF = this.coverWidth;
            }
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams2 = this.params;
        Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams2);
        if (Intrinsics.areEqual(innerAIPhotoDetailParticipateParams2.getHideEffectTitle(), Boolean.TRUE)) {
            DuxTextView duxTextView = this.coverTitleTv;
            if (duxTextView != null) {
                C1707880uR5.LIZLLL(duxTextView);
            }
        } else {
            DuxTextView duxTextView2 = this.coverTitleTv;
            if (duxTextView2 != null) {
                C1707880uR5.LJFF(duxTextView2);
            }
            DuxTextView duxTextView3 = this.coverTitleTv;
            if (duxTextView3 != null) {
                IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams3 = this.params;
                Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams3);
                duxTextView3.setText(innerAIPhotoDetailParticipateParams3.getEffectModel().getEffectName());
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams4 = this.params;
        Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams4);
        sb.append(innerAIPhotoDetailParticipateParams4.getEffectModel().getSlotNum());
        sb.append(" 人");
        String strRelease = StringBuilderCache.release(sb);
        SpannableString spannableString = new SpannableString(strRelease);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ScaleXSpan(0.5f), strRelease.length() - 2, strRelease.length() - 1, 33);
        DuxTextView duxTextView4 = this.coverSlotNumTv;
        if (duxTextView4 != null) {
            duxTextView4.setText(spannableString);
        }
    }

    private final void asyncMixPhotoMessageStatus() {
        String loraTaskId;
        Long msgId;
        Long conShortId;
        String loraTaskId2;
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams;
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams2;
        Object loraTaskDetail;
        IAIGCLoraService.MultiPortraitTaskDetail multiPortraitTaskDetail;
        Long updateTime;
        Integer taskStatus;
        Integer slotNum;
        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detailDialog asyncMixPhoto taskId: ");
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams3 = this.params;
        String loraTaskId3 = null;
        if (innerAIPhotoDetailParticipateParams3 != null) {
            loraTaskId = innerAIPhotoDetailParticipateParams3.getLoraTaskId();
        } else {
            loraTaskId = null;
        }
        sb.append(loraTaskId);
        sb.append(" msgId: ");
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams4 = this.params;
        if (innerAIPhotoDetailParticipateParams4 != null) {
            msgId = innerAIPhotoDetailParticipateParams4.getMsgId();
        } else {
            msgId = null;
        }
        sb.append(msgId);
        sb.append(" conShortId: ");
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams5 = this.params;
        if (innerAIPhotoDetailParticipateParams5 != null) {
            conShortId = innerAIPhotoDetailParticipateParams5.getConShortId();
        } else {
            conShortId = null;
        }
        sb.append(conShortId);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams6 = this.params;
        if (innerAIPhotoDetailParticipateParams6 != null && (loraTaskId2 = innerAIPhotoDetailParticipateParams6.getLoraTaskId()) != null && loraTaskId2.length() != 0 && (innerAIPhotoDetailParticipateParams = this.params) != null && innerAIPhotoDetailParticipateParams.getMsgId() != null && (innerAIPhotoDetailParticipateParams2 = this.params) != null && innerAIPhotoDetailParticipateParams2.getConShortId() != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams7 = this.params;
                if (innerAIPhotoDetailParticipateParams7 != null) {
                    loraTaskDetail = innerAIPhotoDetailParticipateParams7.getLoraTaskDetail();
                } else {
                    loraTaskDetail = null;
                }
                if (loraTaskDetail instanceof IAIGCLoraService.MultiPortraitTaskDetail) {
                    multiPortraitTaskDetail = (IAIGCLoraService.MultiPortraitTaskDetail) loraTaskDetail;
                } else {
                    multiPortraitTaskDetail = null;
                }
                IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams8 = this.params;
                Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams8);
                Long conShortId2 = innerAIPhotoDetailParticipateParams8.getConShortId();
                Intrinsics.checkNotNull(conShortId2);
                IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams9 = this.params;
                Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams9);
                String loraTaskId4 = innerAIPhotoDetailParticipateParams9.getLoraTaskId();
                Intrinsics.checkNotNull(loraTaskId4);
                IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams10 = this.params;
                Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams10);
                Long msgId2 = innerAIPhotoDetailParticipateParams10.getMsgId();
                Intrinsics.checkNotNull(msgId2);
                if (multiPortraitTaskDetail == null) {
                    updateTime = null;
                    taskStatus = null;
                    slotNum = null;
                } else {
                    updateTime = multiPortraitTaskDetail.getUpdateTime();
                    taskStatus = multiPortraitTaskDetail.getTaskStatus();
                    slotNum = multiPortraitTaskDetail.getSlotNum();
                }
                CommonNetApiUtil.LIZ.asyncMixPhoto(conShortId2, loraTaskId4, msgId2, updateTime, taskStatus, slotNum).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS41S0100100_13(this, jCurrentTimeMillis, 4), 75), new AConsumerS100S0100000_13((Function1) new ALambdaS41S0100100_13(this, jCurrentTimeMillis, 5), 75));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.imn1", "asmixphmesta", "java/lang/Exception", ProfileManager.VERSION);
                IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("detailDialog asyncMixPhoto taskId");
                IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams11 = this.params;
                if (innerAIPhotoDetailParticipateParams11 != null) {
                    loraTaskId3 = innerAIPhotoDetailParticipateParams11.getLoraTaskId();
                }
                sb2.append(loraTaskId3);
                sb2.append(" has exception: ");
                sb2.append(e.getMessage());
                sb2.append(' ');
                IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            }
        }
    }

    public final void setIActionCallback(InterfaceC1250704oA interfaceC1250704oA) {
        this.actionCallback = interfaceC1250704oA;
    }

    public final void setStatusUpdateCallback(InterfaceC420260GTd interfaceC420260GTd) {
        this.statusCallback = interfaceC420260GTd;
    }

    public final void setInnerParams(IExternalSTService.InnerAIPhotoDetailParticipateParams innerParams) {
        Intrinsics.checkNotNullParameter(innerParams, "innerParams");
        this.params = innerParams;
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        PlatformAbility.LIZIZ.getPad().LJIILL(this);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        InterfaceC1250704oA interfaceC1250704oA = this.actionCallback;
        if (interfaceC1250704oA != null) {
            interfaceC1250704oA.LIZIZ();
        }
    }

    private final void initDialogHeight(final View view) {
        View viewFindViewById;
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            if (bottomSheetBehaviorFrom != null) {
                bottomSheetBehaviorFrom.setState(3);
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Lly
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        bottomSheetBehaviorFrom.setPeekHeight(view.getMeasuredHeight());
                    }
                });
            }
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.height = this.PANEL_MAX_HEIGHT;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0CVU event) {
        Long conShortId;
        Intrinsics.checkNotNullParameter(event, "event");
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams = this.params;
        if (innerAIPhotoDetailParticipateParams != null) {
            conShortId = innerAIPhotoDetailParticipateParams.getConShortId();
        } else {
            conShortId = null;
        }
        Conversation conversationLJI = c20433414qfLIZ.LJI(conShortId);
        if (conversationLJI != null && Intrinsics.areEqual(event.LIZ, conversationLJI.getConversationId())) {
            IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMShootTogetherDetailDialog CloseSTDetailPageEvent dismissAllowingStateLoss, event=");
            sb.append(event);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            dismissAllowingStateLoss();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog$queryLoraTaskInfo$1", f = "IMNewShootTogetherDetailDialog.kt", i = {}, l = {433, 434}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog$queryLoraTaskInfo$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IMNewShootTogetherDetailDialog.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String string;
            String string2;
            Long msgId;
            Long conShortId;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                IAIGCLoraService iAIGCLoraServiceAigcLoraService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcLoraService();
                IAIGCLoraService.Business business = IAIGCLoraService.Business.IM_GROUP_CHAT;
                IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams = IMNewShootTogetherDetailDialog.this.params;
                Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams);
                String loraTaskId = innerAIPhotoDetailParticipateParams.getLoraTaskId();
                Intrinsics.checkNotNull(loraTaskId);
                IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams2 = IMNewShootTogetherDetailDialog.this.params;
                if (innerAIPhotoDetailParticipateParams2 != null && (conShortId = innerAIPhotoDetailParticipateParams2.getConShortId()) != null) {
                    string = conShortId.toString();
                } else {
                    string = null;
                }
                IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams3 = IMNewShootTogetherDetailDialog.this.params;
                if (innerAIPhotoDetailParticipateParams3 != null && (msgId = innerAIPhotoDetailParticipateParams3.getMsgId()) != null) {
                    string2 = msgId.toString();
                } else {
                    string2 = null;
                }
                this.label = 1;
                obj = iAIGCLoraServiceAigcLoraService.getMultiPortraitTask(business, loraTaskId, string, string2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C02821 c02821 = new C02821(IMNewShootTogetherDetailDialog.this, (IAIGCLoraService.MultiPortraitTaskDetail) obj, null);
            this.label = 2;
            if (BuildersKt.withContext(main, c02821, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog$queryLoraTaskInfo$1$1", f = "IMNewShootTogetherDetailDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog$queryLoraTaskInfo$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ IAIGCLoraService.MultiPortraitTaskDetail $taskDetail;
            public int label;
            public final /* synthetic */ IMNewShootTogetherDetailDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02821(IMNewShootTogetherDetailDialog iMNewShootTogetherDetailDialog, IAIGCLoraService.MultiPortraitTaskDetail multiPortraitTaskDetail, Continuation<? super C02821> continuation) {
                super(2, continuation);
                this.this$0 = iMNewShootTogetherDetailDialog;
                this.$taskDetail = multiPortraitTaskDetail;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02821(this.this$0, this.$taskDetail, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IAIGCLoraService.MultiPortraitTaskDetail multiPortraitTaskDetail;
                String loraTaskId;
                InterfaceC420260GTd interfaceC420260GTd;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    String loraTaskId2 = null;
                    if (this.this$0.params != null && (multiPortraitTaskDetail = this.$taskDetail) != null) {
                        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
                        Integer numLJIIZILJ = ShootTogetherHelper.LJIIZILJ(multiPortraitTaskDetail.getTaskStatus());
                        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams = this.this$0.params;
                        if (innerAIPhotoDetailParticipateParams != null) {
                            innerAIPhotoDetailParticipateParams.setLoraTaskDetail(this.$taskDetail);
                        }
                        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("detailDialog queryLoraTaskInfo taskId: ");
                        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams2 = this.this$0.params;
                        if (innerAIPhotoDetailParticipateParams2 != null) {
                            loraTaskId = innerAIPhotoDetailParticipateParams2.getLoraTaskId();
                        } else {
                            loraTaskId = null;
                        }
                        sb.append(loraTaskId);
                        sb.append(" taskStatus: ");
                        sb.append(this.$taskDetail.getTaskStatus());
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                        if (numLJIIZILJ != null && ((interfaceC420260GTd = this.this$0.statusCallback) == null || !interfaceC420260GTd.LIZ(numLJIIZILJ.intValue(), this.this$0))) {
                            IMNewShootTogetherDetailDialog.updateParticipantsByTaskDetail$default(this.this$0, this.$taskDetail, false, 2, null);
                        }
                    } else {
                        IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("detailDialog queryLoraTaskInfo taskId: ");
                        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams3 = this.this$0.params;
                        if (innerAIPhotoDetailParticipateParams3 != null) {
                            loraTaskId2 = innerAIPhotoDetailParticipateParams3.getLoraTaskId();
                        }
                        sb2.append(loraTaskId2);
                        sb2.append(" taskDetail null");
                        IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C558030Lnq event) {
        Long conShortId;
        Intrinsics.checkNotNullParameter(event, "event");
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams = this.params;
        if (innerAIPhotoDetailParticipateParams != null) {
            conShortId = innerAIPhotoDetailParticipateParams.getConShortId();
        } else {
            conShortId = null;
        }
        Conversation conversationLJI = c20433414qfLIZ.LJI(conShortId);
        if (conversationLJI != null && Intrinsics.areEqual(event.LIZ, conversationLJI.getConversationId())) {
            IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMShootTogetherDetailDialog dismissAllowingStateLoss, event=");
            sb.append(event);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            dismissAllowingStateLoss();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog$updateAIPortraitView$2", f = "IMNewShootTogetherDetailDialog.kt", i = {}, l = {379}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog$updateAIPortraitView$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $hasAvatarContent;
        public final /* synthetic */ String $noAvatarContent;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$hasAvatarContent = str;
            this.$noAvatarContent = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IMNewShootTogetherDetailDialog.this.new AnonymousClass2(this.$hasAvatarContent, this.$noAvatarContent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:47:0x00ea  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x013b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instructions count: 479
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initView(View contentV) throws Resources.NotFoundException {
        String title;
        IExternalSTService.AIPhotoTaskStatus taskStatus;
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams;
        String description;
        String description2;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        Intrinsics.checkNotNullParameter(contentV, "contentV");
        int status = 0;
        this.clickedToJoin = false;
        if (this.params == null) {
            IMLog2.LIZJ(IMModuleTag.SHOOT_TOGETHER, "IMNewShootTogetherDetailDialog, initView, params null");
            dismissAllowingStateLoss();
            return;
        }
        initDialogHeight(contentV);
        this.closeIv = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentV, R.id.r8z);
        this.shareIv = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentV, R.id.r84);
        this.headerTitleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentV, R.id.r82);
        this.descriptionTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentV, R.id.r81);
        this.aiPortraitView = (AIPortraitView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentV, R.id.r83);
        this.coverImg = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentV, R.id.r87);
        this.coverContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentV, R.id.r88);
        this.coverTitleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentV, R.id.r80);
        this.coverSlotNumTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentV, R.id.r86);
        this.participantRv = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentV, R.id.r89);
        this.confirmBtn = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentV, R.id.r85);
        this.statusContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentV, R.id.r8__res_0x7f0a782c);
        this.statusInProgressView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentV, R.id.r8_);
        this.statusFailWarmImg = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentV, R.id.r9a);
        this.statusFailTitleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentV, R.id.r8__res_0x7f0a782e);
        this.statusHintTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentV, R.id.r8__res_0x7f0a782f);
        ImImageView imImageView = this.closeIv;
        if (imImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imImageView, new ACListenerS16S0200000_2(imImageView, this, 698));
        }
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams2 = this.params;
        if (innerAIPhotoDetailParticipateParams2 != null) {
            title = innerAIPhotoDetailParticipateParams2.getTitle();
        } else {
            title = null;
        }
        if (title != null && title.length() != 0 && (duxTextView2 = this.headerTitleTv) != null) {
            IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams3 = this.params;
            Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams3);
            duxTextView2.setText(innerAIPhotoDetailParticipateParams3.getTitle());
        }
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams4 = this.params;
        if (innerAIPhotoDetailParticipateParams4 != null && innerAIPhotoDetailParticipateParams4.getForceDark() && (duxTextView = this.headerTitleTv) != null) {
            duxTextView.setTextColor(-1);
        }
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams5 = this.params;
        if (innerAIPhotoDetailParticipateParams5 != null && !innerAIPhotoDetailParticipateParams5.getShowAiPortrait() && (innerAIPhotoDetailParticipateParams = this.params) != null && (description = innerAIPhotoDetailParticipateParams.getDescription()) != null && description.length() != 0) {
            DuxTextView duxTextView3 = this.descriptionTv;
            if (duxTextView3 != null) {
                IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams6 = this.params;
                if (innerAIPhotoDetailParticipateParams6 != null) {
                    description2 = innerAIPhotoDetailParticipateParams6.getDescription();
                } else {
                    description2 = null;
                }
                duxTextView3.setText(description2);
            }
            DuxTextView duxTextView4 = this.descriptionTv;
            if (duxTextView4 != null) {
                C1707880uR5.LJFF(duxTextView4);
            }
        }
        initShareView();
        initCover();
        bindParticipantUser();
        initConfirmBtn();
        updateLayoutOnFoldDevice();
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams7 = this.params;
        if (innerAIPhotoDetailParticipateParams7 != null && (taskStatus = innerAIPhotoDetailParticipateParams7.getTaskStatus()) != null) {
            status = taskStatus.getStatus();
        }
        updateTaskStatus(status, null);
        queryLoraTaskInfo();
        mob("show", "");
    }

    public final void mob(String str, String str2) {
        Long conShortId;
        boolean zIsGroupChat;
        boolean zBooleanValue;
        if (this.params == null) {
            return;
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams = this.params;
        String conversationId = null;
        if (innerAIPhotoDetailParticipateParams != null) {
            conShortId = innerAIPhotoDetailParticipateParams.getConShortId();
        } else {
            conShortId = null;
        }
        Conversation conversationLJI = c20433414qfLIZ.LJI(conShortId);
        if (conversationLJI != null) {
            conversationId = conversationLJI.getConversationId();
            zIsGroupChat = conversationLJI.isGroupChat();
        } else {
            zIsGroupChat = false;
        }
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams2 = this.params;
        Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams2);
        Boolean boolIsSponsor = innerAIPhotoDetailParticipateParams2.isSponsor();
        if (boolIsSponsor != null) {
            zBooleanValue = boolIsSponsor.booleanValue();
        } else {
            zBooleanValue = false;
        }
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams3 = this.params;
        Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams3);
        int size = innerAIPhotoDetailParticipateParams3.getParticipants().size();
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams4 = this.params;
        Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams4);
        int status = innerAIPhotoDetailParticipateParams4.getTaskStatus().getStatus();
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams5 = this.params;
        Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams5);
        String enterFrom = innerAIPhotoDetailParticipateParams5.getEnterFrom();
        IExternalSTService.InnerAIPhotoDetailParticipateParams innerAIPhotoDetailParticipateParams6 = this.params;
        Intrinsics.checkNotNull(innerAIPhotoDetailParticipateParams6);
        C559020LpR.LJ(conversationId, zIsGroupChat, zBooleanValue, size, status, enterFrom, innerAIPhotoDetailParticipateParams6.getEnterMethod(), str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateParticipantsByTaskDetail(com.ss.android.ugc.aweme.services.external.IAIGCLoraService.MultiPortraitTaskDetail r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog.updateParticipantsByTaskDetail(com.ss.android.ugc.aweme.services.external.IAIGCLoraService$MultiPortraitTaskDetail, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x01f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateTaskStatus(int r8, com.ss.android.ugc.aweme.services.external.IAIGCLoraService.MultiPortraitTaskDetail r9) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog.updateTaskStatus(int, com.ss.android.ugc.aweme.services.external.IAIGCLoraService$MultiPortraitTaskDetail):void");
    }

    public static /* synthetic */ void updateParticipantsByTaskDetail$default(IMNewShootTogetherDetailDialog iMNewShootTogetherDetailDialog, IAIGCLoraService.MultiPortraitTaskDetail multiPortraitTaskDetail, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        iMNewShootTogetherDetailDialog.updateParticipantsByTaskDetail(multiPortraitTaskDetail, z);
    }
}
