package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog;

import X.C1748690vUu;
import X.C1866710yZG;
import X.C2326208xF;
import X.C2326408xH;
import X.C555440Ljf;
import X.C559630LqQ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model.WechatCALink;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model.WechatPanelData;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net.WechatWorkApi;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes45.dex */
public final class WechatWorkMasterGuideDialogFragment extends ImHintDialogFragment {
    public static final C2326208xF Companion = new C2326208xF();
    public DuxImageView close;
    public DuxTextView confirmBtn;
    public ConstraintLayout containerView;
    public View divider;
    public String extString;
    public List<WechatCALink> list;
    public WechatPanelData panelData;
    public String source;
    public DuxTextView subTitle;
    public DuxTextView title;
    public String toSecUid;
    public DuxImageView topBgIv;
    public RemoteImageView userAvatar;
    public ConstraintLayout userContainer;
    public DuxTextView userHint;
    public DuxTextView userName;
    public RemoteImageView wechatIcon;
    public DuxTextView wechatName;

    @JvmStatic
    public static final void showDialog(String str, String str2, WechatPanelData wechatPanelData, List<WechatCALink> list, String str3) {
        Companion.getClass();
        C2326208xF.LIZ(str, str2, wechatPanelData, list, str3);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/chat/feature/b2c/wechat/dialog/WechatWorkMasterGuideDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "WechatWorkMasterGuideDialogFragment";
    }

    public final DuxImageView getClose() {
        return this.close;
    }

    public final DuxTextView getConfirmBtn() {
        return this.confirmBtn;
    }

    public final View getDivider() {
        return this.divider;
    }

    public final String getExtString() {
        return this.extString;
    }

    public final List<WechatCALink> getList() {
        return this.list;
    }

    public final WechatPanelData getPanelData() {
        return this.panelData;
    }

    public final String getSource() {
        return this.source;
    }

    public final DuxTextView getSubTitle() {
        return this.subTitle;
    }

    public final DuxTextView getTitle() {
        return this.title;
    }

    public final String getToSecUid() {
        return this.toSecUid;
    }

    public final DuxImageView getTopBgIv() {
        return this.topBgIv;
    }

    public final RemoteImageView getUserAvatar() {
        return this.userAvatar;
    }

    public final ConstraintLayout getUserContainer() {
        return this.userContainer;
    }

    public final DuxTextView getUserHint() {
        return this.userHint;
    }

    public final DuxTextView getUserName() {
        return this.userName;
    }

    public final RemoteImageView getWechatIcon() {
        return this.wechatIcon;
    }

    public final DuxTextView getWechatName() {
        return this.wechatName;
    }

    public final String getEnterFrom() {
        String str = this.source;
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            return "notice";
        }
        if (Intrinsics.areEqual(str, "0")) {
            return "acb";
        }
        return "";
    }

    private final void bindData() {
        String cardAvatarUrl;
        String cardBottomIconUrl;
        String panelSubTitle;
        String panelTitle;
        String cardBottomText;
        String cardCompanyName;
        String cardStaffName;
        C555440Ljf c555440Ljf = new C555440Ljf(this.userAvatar);
        c555440Ljf.LIZ("cause_WechatWorkMasterGuideDialog");
        WechatPanelData wechatPanelData = this.panelData;
        String panelButtonText = null;
        if (wechatPanelData != null) {
            cardAvatarUrl = wechatPanelData.getCardAvatarUrl();
        } else {
            cardAvatarUrl = null;
        }
        c555440Ljf.LIZ.LIZLLL = cardAvatarUrl;
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.cornersRadius(UExKt.dp(6));
        CircleOptions circleOptionsBuild = builder.build();
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJ = circleOptionsBuild;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        DuxTextView duxTextView = this.userName;
        if (duxTextView != null) {
            WechatPanelData wechatPanelData2 = this.panelData;
            if (wechatPanelData2 != null) {
                cardStaffName = wechatPanelData2.getCardStaffName();
            } else {
                cardStaffName = null;
            }
            duxTextView.setText(cardStaffName);
        }
        DuxTextView duxTextView2 = this.userHint;
        if (duxTextView2 != null) {
            WechatPanelData wechatPanelData3 = this.panelData;
            if (wechatPanelData3 != null) {
                cardCompanyName = wechatPanelData3.getCardCompanyName();
            } else {
                cardCompanyName = null;
            }
            duxTextView2.setText(cardCompanyName);
        }
        C555440Ljf c555440Ljf2 = new C555440Ljf(this.wechatIcon);
        c555440Ljf2.LIZ("cause_WechatWorkMasterGuideDialog");
        WechatPanelData wechatPanelData4 = this.panelData;
        if (wechatPanelData4 != null) {
            cardBottomIconUrl = wechatPanelData4.getCardBottomIconUrl();
        } else {
            cardBottomIconUrl = null;
        }
        FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
        frescoLoadParams2.LIZLLL = cardBottomIconUrl;
        ImFrescoHelper.loadFresco(frescoLoadParams2);
        DuxTextView duxTextView3 = this.wechatName;
        if (duxTextView3 != null) {
            WechatPanelData wechatPanelData5 = this.panelData;
            if (wechatPanelData5 != null) {
                cardBottomText = wechatPanelData5.getCardBottomText();
            } else {
                cardBottomText = null;
            }
            duxTextView3.setText(cardBottomText);
        }
        DuxTextView duxTextView4 = this.title;
        if (duxTextView4 != null) {
            WechatPanelData wechatPanelData6 = this.panelData;
            if (wechatPanelData6 != null) {
                panelTitle = wechatPanelData6.getPanelTitle();
            } else {
                panelTitle = null;
            }
            duxTextView4.setText(panelTitle);
        }
        DuxTextView duxTextView5 = this.subTitle;
        if (duxTextView5 != null) {
            WechatPanelData wechatPanelData7 = this.panelData;
            if (wechatPanelData7 != null) {
                panelSubTitle = wechatPanelData7.getPanelSubTitle();
            } else {
                panelSubTitle = null;
            }
            duxTextView5.setText(panelSubTitle);
        }
        DuxTextView duxTextView6 = this.confirmBtn;
        if (duxTextView6 != null) {
            WechatPanelData wechatPanelData8 = this.panelData;
            if (wechatPanelData8 != null) {
                panelButtonText = wechatPanelData8.getPanelButtonText();
            }
            duxTextView6.setText(panelButtonText);
        }
        DuxTextView duxTextView7 = this.confirmBtn;
        if (duxTextView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView7, new ACListenerS18S0200000_4(duxTextView7, this, 181));
        }
        DuxImageView duxImageView = this.close;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(duxImageView, this, 620));
        }
        C1866710yZG.LJFF("action_bar_wechat_send_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", getEnterFrom())));
    }

    public final void setClose(DuxImageView duxImageView) {
        this.close = duxImageView;
    }

    public final void setConfirmBtn(DuxTextView duxTextView) {
        this.confirmBtn = duxTextView;
    }

    public final void setDivider(View view) {
        this.divider = view;
    }

    public final void setExtString(String str) {
        this.extString = str;
    }

    public final void setList(List<WechatCALink> list) {
        this.list = list;
    }

    public final void setPanelData(WechatPanelData wechatPanelData) {
        this.panelData = wechatPanelData;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setSubTitle(DuxTextView duxTextView) {
        this.subTitle = duxTextView;
    }

    public final void setTitle(DuxTextView duxTextView) {
        this.title = duxTextView;
    }

    public final void setToSecUid(String str) {
        this.toSecUid = str;
    }

    public final void setTopBgIv(DuxImageView duxImageView) {
        this.topBgIv = duxImageView;
    }

    public final void setUserAvatar(RemoteImageView remoteImageView) {
        this.userAvatar = remoteImageView;
    }

    public final void setUserContainer(ConstraintLayout constraintLayout) {
        this.userContainer = constraintLayout;
    }

    public final void setUserHint(DuxTextView duxTextView) {
        this.userHint = duxTextView;
    }

    public final void setUserName(DuxTextView duxTextView) {
        this.userName = duxTextView;
    }

    public final void setWechatIcon(RemoteImageView remoteImageView) {
        this.wechatIcon = remoteImageView;
    }

    public final void setWechatName(DuxTextView duxTextView) {
        this.wechatName = duxTextView;
    }

    public final void sendInviteCard(WechatCALink wechatCALink) {
        if (wechatCALink == null) {
            IMLog2.LJIIJ(IMModuleTag.WECHAT_WORK, "sendInviteCard wechatLink empty", null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(wechatCALink, this, null), 3, null);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterGuideDialogFragment$sendInviteCard$1", f = "WechatWorkMasterGuideDialogFragment.kt", i = {}, l = {191}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterGuideDialogFragment$sendInviteCard$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ WechatCALink $wechatLink;
        public int label;
        public final /* synthetic */ WechatWorkMasterGuideDialogFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WechatCALink wechatCALink, WechatWorkMasterGuideDialogFragment wechatWorkMasterGuideDialogFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$wechatLink = wechatCALink;
            this.this$0 = wechatWorkMasterGuideDialogFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$wechatLink, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterGuideDialogFragment$sendInviteCard$1$1", f = "WechatWorkMasterGuideDialogFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterGuideDialogFragment$sendInviteCard$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ BaseResponse $response;
            public int label;
            public final /* synthetic */ WechatWorkMasterGuideDialogFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02671(WechatWorkMasterGuideDialogFragment wechatWorkMasterGuideDialogFragment, BaseResponse baseResponse, Continuation<? super C02671> continuation) {
                super(2, continuation);
                this.this$0 = wechatWorkMasterGuideDialogFragment;
                this.$response = baseResponse;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02671(this.this$0, this.$response, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Context context = this.this$0.getContext();
                    if (context != null) {
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, this.$response.status_msg, null, null, 0, false, null, false, 252, null);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterGuideDialogFragment$sendInviteCard$1$2", f = "WechatWorkMasterGuideDialogFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterGuideDialogFragment$sendInviteCard$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Exception $e;
            public int label;
            public final /* synthetic */ WechatWorkMasterGuideDialogFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(WechatWorkMasterGuideDialogFragment wechatWorkMasterGuideDialogFragment, Exception exc, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = wechatWorkMasterGuideDialogFragment;
                this.$e = exc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$e, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Context context = this.this$0.getContext();
                    if (context != null) {
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, ((ApiServerException) this.$e).getErrorMsg(), null, null, 0, false, null, false, 252, null);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    WechatWorkApi.LIZ.getClass();
                    WechatWorkApi value = WechatWorkApi.Companion.LIZIZ.getValue();
                    String wechatId = this.$wechatLink.getWechatId();
                    if (wechatId == null) {
                        wechatId = "";
                    }
                    C2326408xH c2326408xH = new C2326408xH(wechatId, this.this$0.getToSecUid(), this.this$0.getExtString());
                    this.label = 1;
                    obj = value.sendWechatCard(c2326408xH, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                BaseResponse baseResponse = (BaseResponse) obj;
                if (baseResponse.status_code == 0) {
                    if (StringExtKt.isNotNullOrEmpty(baseResponse.status_msg)) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C02671(this.this$0, baseResponse, null), 3, null);
                    }
                } else {
                    IMModuleTag iMModuleTag = IMModuleTag.WECHAT_WORK;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendInviteCard error ");
                    sb.append(baseResponse);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.b2.wechat.di.WechatWorkMasterGuideDialogFragment$sendInviteCard$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                if (!(e instanceof ApiServerException) || !C1748690vUu.LIZ(((ApiServerException) e).getErrorMsg())) {
                    C559630LqQ.LJI(e, false, false, 14);
                } else {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(this.this$0, e, null), 3, null);
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (TiktokSkinHelper.isNightMode()) {
            ConstraintLayout constraintLayout = this.containerView;
            if (constraintLayout != null) {
                constraintLayout.setBackground(ResUtilKt.getDrawable(R.drawable.im_wechat_guide_dialog_bg_night));
            }
        } else {
            ConstraintLayout constraintLayout2 = this.containerView;
            if (constraintLayout2 != null) {
                constraintLayout2.setBackground(ResUtilKt.getDrawable(R.drawable.im_wechat_guide_dialog_bg));
            }
        }
        bindData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1b72, viewGroup, false);
        this.containerView = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.root_view);
        this.topBgIv = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0w5_res_0x7f0aaf1b);
        this.userContainer = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._30j_res_0x7f0ac28c);
        this.userAvatar = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.user_avatar);
        this.userName = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.user_name);
        this.userHint = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._30__res_0x7f0ac2a9);
        this.wechatIcon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4_z_res_0x7f0aca80);
        this.wechatName = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4_4_res_0x7f0aca85);
        this.divider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.divider);
        this.title = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
        this.subTitle = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uvg);
        this.confirmBtn = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.c_b);
        this.close = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
