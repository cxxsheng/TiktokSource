package com.ss.android.ugc.push.permission_dialog.unionview;

import X.C0HDD;
import X.C1111090euW;
import X.C15GR;
import X.C1740710vI2;
import X.C460020Hu9;
import X.InterfaceC20534015Gl;
import X.InterfaceC20534115Gm;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller;
import com.ss.android.ugc.push.permission_dialog.modelview.PushNoticeAction;
import com.ss.android.ugc.push.permission_dialog.modelview.UnSelectGuideModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS618S0200000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes38.dex */
public final class UnselectUnionDialogFragment extends GoogleUnionDialogFragment {
    public final String TAG = "UnselectUnionDialogFragment";
    public UnSelectGuideModel guideModel;

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.BaseUnionDialogFragment
    public String getNotifyType() {
        return "default";
    }

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.GoogleUnionDialogFragment, com.ss.android.ugc.push.permission_dialog.unionview.BaseUnionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/push/permission_dialog/unionview/UnselectUnionDialogFragment";
    }

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.GoogleUnionDialogFragment, com.ss.android.ugc.push.permission_dialog.unionview.BaseUnionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "UnselectUnionDialogFragment";
    }

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.BaseUnionDialogFragment
    public void handlePermissionGranted() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.GoogleUnionDialogFragment
    public int getLayoutResource() {
        this.guideModel = (UnSelectGuideModel) getPushGuideParams().LJJIIJ(UnSelectGuideModel.class);
        return R.layout.__res_0x7f0d2c21;
    }

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.BaseUnionDialogFragment
    public void onNegativeClick() {
        InterfaceC20534015Gl interfaceC20534015GlLIZ;
        BaseUnionDialogFragment.reportDialogClose$default(this, false, 1, null);
        C15GR pushPermissionDialogAttr = getPushPermissionDialogAttr();
        if (pushPermissionDialogAttr != null && (interfaceC20534015GlLIZ = pushPermissionDialogAttr.LIZ()) != null) {
            interfaceC20534015GlLIZ.LIZ(this);
        }
        dismissAllowingStateLoss();
    }

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.BaseUnionDialogFragment
    public void onPositiveClick() {
        InterfaceC20534115Gm interfaceC20534115GmLIZJ;
        C15GR pushPermissionDialogAttr = getPushPermissionDialogAttr();
        if (pushPermissionDialogAttr != null && (interfaceC20534115GmLIZJ = pushPermissionDialogAttr.LIZJ()) != null) {
            interfaceC20534115GmLIZJ.LIZ(this);
        }
        reportPositiveBtnClick();
        if (C0HDD.LIZJ(C1740710vI2.LIZJ())) {
            reportPermissionOpen();
        }
        handlePermissionGranted();
        dismissAllowingStateLoss();
    }

    @DebugMetadata(c = "com.ss.android.ugc.push.permission_dialog.unionview.UnselectUnionDialogFragment$handlePermissionGranted$1", f = "UnselectUnionDialogFragment.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.push.permission_dialog.unionview.UnselectUnionDialogFragment$handlePermissionGranted$1, reason: invalid class name */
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

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.GoogleUnionDialogFragment
    public void setViewToCustomDialogView(View originAppDialogView) {
        Intrinsics.checkNotNullParameter(originAppDialogView, "originAppDialogView");
        if (getPushGuideParams().LJJJLL()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.lal).setBackgroundColor(0);
            return;
        }
        if (Intrinsics.areEqual(getPushGuideParams().LJJJJI(), ProfileManager.VERSION)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.n_w_res_0x7f0a5fbc).setBackgroundResource(R.drawable.__res_0x7f0851c2);
        } else {
            if (!Intrinsics.areEqual(getPushGuideParams().LJJJJI(), "2")) {
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.lal);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(new BitmapDrawable(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getResources(), C460020Hu9.LIZJ((int) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getResources().getDimension(R.dimen.__res_0x7f070990), BitmapFactory.decodeResource(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getResources(), R.drawable.__res_0x7f0851ac))));
        }
    }

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.GoogleUnionDialogFragment
    public void initCustomView(View rootView) {
        String title;
        String text;
        String pushTitle;
        PushNoticeAction pushAction;
        String imageUrl;
        PushNoticeAction pushAction2;
        PushNoticeAction pushAction3;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.sce);
        UnSelectGuideModel unSelectGuideModel = this.guideModel;
        String pushContent = null;
        if (unSelectGuideModel != null) {
            title = unSelectGuideModel.getTitle();
        } else {
            title = null;
        }
        textView.setText(title);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.scc);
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
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u95);
        UnSelectGuideModel unSelectGuideModel3 = this.guideModel;
        if (unSelectGuideModel3 != null && (pushAction3 = unSelectGuideModel3.getPushAction()) != null) {
            pushTitle = pushAction3.getPushTitle();
        } else {
            pushTitle = null;
        }
        textView3.setText(pushTitle);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u8n);
        UnSelectGuideModel unSelectGuideModel4 = this.guideModel;
        if (unSelectGuideModel4 != null && (pushAction2 = unSelectGuideModel4.getPushAction()) != null) {
            pushContent = pushAction2.getPushContent();
        }
        textView4.setText(pushContent);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u7__res_0x7f0a8ae6);
        UnSelectGuideModel unSelectGuideModel5 = this.guideModel;
        if (unSelectGuideModel5 != null && (pushAction = unSelectGuideModel5.getPushAction()) != null && (imageUrl = pushAction.getImageUrl()) != null) {
            C1111090euW.LIZ(imageUrl, new ALambdaS618S0200000_42(imageView, this, 9));
        }
    }
}
