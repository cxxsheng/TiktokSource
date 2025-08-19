package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog;

import X.C397460FbR;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.GroupAssistantAIDialogConfigModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.json.JSONException;

/* loaded from: classes54.dex */
public abstract class GroupAIAssistantBaseDialog extends BaseBottomDialogFragment {
    public ImageView ivIcon;
    public SwitchCompat switchCompat;
    public TextView tvAction;
    public TextView tvSubTitle;
    public TextView tvTitle;

    public abstract GroupAssistantAIDialogConfigModel getConfigModel();

    public abstract long getConvShortId();

    public abstract String getGroupAISettingKey();

    public Integer getIconDrawable() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public int layoutResource() {
        return R.layout.__res_0x7f0d1888;
    }

    public void onSwitchChange(boolean z) {
    }

    public View replacedHeadView(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        return null;
    }

    private final String getAction() {
        GroupAssistantAIDialogConfigModel configModel = getConfigModel();
        if (configModel != null) {
            return configModel.getAction();
        }
        return null;
    }

    private final String getSubTitle() {
        GroupAssistantAIDialogConfigModel configModel = getConfigModel();
        if (configModel != null) {
            return configModel.getSubTitle();
        }
        return null;
    }

    private final String getTitle() {
        GroupAssistantAIDialogConfigModel configModel = getConfigModel();
        if (configModel != null) {
            return configModel.getTitle();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initData() {
        SwitchCompat switchCompat;
        Integer iconDrawable = getIconDrawable();
        if (iconDrawable != null) {
            int iIntValue = iconDrawable.intValue();
            ImageView imageView = this.ivIcon;
            if (imageView != null) {
                imageView.setImageResource(iIntValue);
            }
        }
        TextView textView = this.tvTitle;
        if (textView != null) {
            safeBind(textView, getTitle());
        }
        TextView textView2 = this.tvSubTitle;
        if (textView2 != null) {
            safeBind(textView2, getSubTitle());
        }
        TextView textView3 = this.tvAction;
        if (textView3 != null) {
            safeBind(textView3, getAction());
        }
        if (!bindSwitch(this.switchCompat) && (switchCompat = this.switchCompat) != null) {
            IMExtKt.LJI(switchCompat);
        }
    }

    public final Job updateSwitch(boolean z) {
        return BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(z, null), 3, null);
    }

    private final boolean bindSwitch(SwitchCompat switchCompat) {
        String groupAISettingKey = getGroupAISettingKey();
        if (groupAISettingKey == null || groupAISettingKey.length() == 0) {
            return false;
        }
        if (switchCompat != null) {
            switchCompat.setChecked(C397460FbR.LIZJ(String.valueOf(getConvShortId()), groupAISettingKey));
            ViewExtensionKt.LIZJ(switchCompat, new ALambdaS481S0200000_8(this, switchCompat, 75));
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initView(View rootView) {
        View viewReplacedHeadView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.ivIcon = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.iv_icon);
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.tv_title);
        this.tvSubTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yb6);
        this.tvAction = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1lv_res_0x7f0ab39c);
        this.switchCompat = (SwitchCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.etg);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.vx1);
        if (frameLayout != null && (viewReplacedHeadView = replacedHeadView(frameLayout)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            frameLayout.addView(viewReplacedHeadView);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantBaseDialog$updateSwitch$1", f = "GroupAIAssistantBaseDialog.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantBaseDialog$updateSwitch$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $enable;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$enable = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupAIAssistantBaseDialog.this.new AnonymousClass1(this.$enable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException, NumberFormatException {
            SwitchCompat switchCompat;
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
                long convShortId = GroupAIAssistantBaseDialog.this.getConvShortId();
                String groupAISettingKey = GroupAIAssistantBaseDialog.this.getGroupAISettingKey();
                if (groupAISettingKey == null) {
                    groupAISettingKey = "";
                }
                boolean z = this.$enable;
                this.label = 1;
                obj = C397460FbR.LJFF(groupAISettingKey, z, convShortId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GroupAIAssistantBaseDialog.this.getConvShortId());
            sb.append("#updateAISwitch ");
            sb.append(GroupAIAssistantBaseDialog.this.getGroupAISettingKey());
            sb.append(" to ");
            sb.append(this.$enable);
            sb.append(": ");
            sb.append(zBooleanValue);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (!zBooleanValue && (switchCompat = GroupAIAssistantBaseDialog.this.switchCompat) != null) {
                switchCompat.setChecked(!this.$enable);
            }
            GroupAIAssistantBaseDialog.this.onSwitchChange(this.$enable);
            return Unit.INSTANCE;
        }
    }

    private final void safeBind(TextView textView, String str) {
        if (textView == null) {
            return;
        }
        if (str != null && str.length() > 0) {
            IMExtKt.LJJ(textView);
            textView.setText(str);
        } else {
            IMExtKt.LJI(textView);
        }
    }
}
