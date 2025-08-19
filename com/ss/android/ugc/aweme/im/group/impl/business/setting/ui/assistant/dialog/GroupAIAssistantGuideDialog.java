package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog;

import X.C0FSL;
import X.C1362860lSb;
import X.C1723450uqC;
import X.C395280FVb;
import X.C397460FbR;
import X.C817760Vvn;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.MaxHeightScrollView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.GroupAssistantAIConfigModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.IMGroupAssistantAIGuideSettings;
import com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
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
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes54.dex */
public final class GroupAIAssistantGuideDialog extends BaseBottomDialogFragment {
    public static final C395280FVb Companion = new Object() { // from class: X.0FVb
    };
    public final Lazy conShortId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 225));
    public ImageView ivClose;
    public SmartImageView ivTopImg;
    public TextView tvAction;
    public TextView tvSubTitle;
    public TextView tvTitle;
    public TextView tvUseGuide;

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public int layoutResource() {
        return R.layout.__res_0x7f0d188c;
    }

    public final long getConShortId() {
        return ((Number) this.conShortId$delegate.getValue()).longValue();
    }

    public final Job openAISwitch() {
        return BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final void reportOpenClick() {
        final Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(getConShortId()));
        new GroupBaseEvent<C0FSL>(conversationLJI) { // from class: X.0FSL
            @Override // com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent
            public final GroupBaseEvent LJIIJJI() {
                return this;
            }
        }.report();
    }

    private final void initListener() {
        ImageView imageView = this.ivClose;
        if (imageView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, imageView, new ALambdaS892S0100000_8(this, 215));
        }
        TextView textView = this.tvAction;
        if (textView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, textView, new ALambdaS892S0100000_8(this, 216));
        }
        TextView textView2 = this.tvUseGuide;
        if (textView2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, textView2, AFLambdaS360S0000000_8.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initData() {
        String imgLight;
        SmartImageView smartImageView = this.ivTopImg;
        if (smartImageView != null) {
            GroupAssistantAIConfigModel groupAssistantAIConfigModel = IMGroupAssistantAIGuideSettings.LIZ;
            if (!TiktokSkinHelper.isNightMode() ? (imgLight = IMGroupAssistantAIGuideSettings.LIZ().getImgLight()) == null : (imgLight = IMGroupAssistantAIGuideSettings.LIZ().getImgDark()) == null) {
                imgLight = "";
            }
            smartImageView.setImageURI(imgLight);
        }
        TextView textView = this.tvTitle;
        if (textView != null) {
            String title = IMGroupAssistantAIGuideSettings.LIZ().getTitle();
            if (title == null) {
                title = C817760Vvn.LJFF(R.string.__res_0x7f114083);
                Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
            }
            textView.setText(title);
        }
        TextView textView2 = this.tvSubTitle;
        if (textView2 != null) {
            String subTitle = IMGroupAssistantAIGuideSettings.LIZ().getSubTitle();
            if (subTitle == null) {
                subTitle = C817760Vvn.LJFF(R.string.__res_0x7f114082);
                Intrinsics.checkNotNullExpressionValue(subTitle, "getString(...)");
            }
            textView2.setText(subTitle);
        }
        TextView textView3 = this.tvAction;
        if (textView3 != null) {
            String action = IMGroupAssistantAIGuideSettings.LIZ().getAction();
            if (action == null) {
                action = C817760Vvn.LJFF(R.string.__res_0x7f11420c);
                Intrinsics.checkNotNullExpressionValue(action, "getString(...)");
            }
            textView3.setText(action);
        }
        TextView textView4 = this.tvUseGuide;
        if (textView4 != null) {
            String linkText = IMGroupAssistantAIGuideSettings.LIZ().getLinkText();
            if (linkText == null) {
                linkText = C817760Vvn.LJFF(R.string.__res_0x7f114094);
                Intrinsics.checkNotNullExpressionValue(linkText, "getString(...)");
            }
            textView4.setText(linkText);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.ivTopImg = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.nqn);
        this.ivClose = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.iv_close);
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.tv_title);
        this.tvSubTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yb6);
        this.tvAction = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1lv_res_0x7f0ab39c);
        this.tvUseGuide = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._3ix_res_0x7f0abfbe);
        TextView textView = this.tvAction;
        if (textView != null) {
            C1362860lSb.LIZJ(textView);
        }
        MaxHeightScrollView maxHeightScrollView = (MaxHeightScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.sxi);
        if (maxHeightScrollView != null) {
            maxHeightScrollView.setMaxHeight((int) (ScreenUtils.getScreenHeight(getContext()) * 0.9d));
        }
        initListener();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantGuideDialog$openAISwitch$1", f = "GroupAIAssistantGuideDialog.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantGuideDialog$openAISwitch$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupAIAssistantGuideDialog.this.new AnonymousClass1(continuation);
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
                long conShortId = GroupAIAssistantGuideDialog.this.getConShortId();
                this.label = 1;
                obj = C397460FbR.LJ(true, conShortId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GroupAIAssistantGuideDialog.this.getConShortId());
            sb.append("#updateAISwitch to true: ");
            sb.append(zBooleanValue);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (zBooleanValue) {
                GroupAIAssistantGuideDialog.this.dismiss();
            } else {
                FragmentActivity activity = GroupAIAssistantGuideDialog.this.getActivity();
                if (activity != null) {
                    GroupAIAssistantGuideDialog groupAIAssistantGuideDialog = GroupAIAssistantGuideDialog.this;
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    String string = groupAIAssistantGuideDialog.getString(R.string.__res_0x7f11408e);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    duxToastV2.LJFF(activity, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
                }
            }
            return Unit.INSTANCE;
        }
    }
}
