package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog;

import X.C0FXC;
import X.C1362860lSb;
import X.C1723450uqC;
import X.C1837340xnt;
import X.C394230FRa;
import X.C394390FRq;
import X.C397460FbR;
import X.C817760Vvn;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.GroupAssistantAIGrowthConfigModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.IMGroupAssistantAIGrowthSettings;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel;
import com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.exview.ImAvatarImageView;
import java.io.Serializable;
import java.util.Map;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;

/* loaded from: classes54.dex */
public final class GroupAIAssistantGrowthDialog extends BaseBottomDialogFragment {
    public static final C394230FRa Companion = new C394230FRa();
    public IMUser aiAssistant;
    public final Lazy conShortId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 224));
    public SwitchCompat growthSwitch;
    public Map<String, String> mobMap;
    public ImAvatarImageView sivAvatar;
    public TextView tvAction;
    public TextView tvSubTitle;
    public TextView tvTitle;
    public TextView tvUseGuide;
    public GroupAIManageViewModel viewModel;

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public int layoutResource() {
        return R.layout.__res_0x7f0d188b;
    }

    public final long getConShortId() {
        return ((Number) this.conShortId$delegate.getValue()).longValue();
    }

    private final void initListener() {
        TextView textView = this.tvUseGuide;
        if (textView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, textView, AFLambdaS360S0000000_8.get$arr$(199));
        }
        SwitchCompat switchCompat = this.growthSwitch;
        if (switchCompat != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, switchCompat, new ALambdaS892S0100000_8(this, 214));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initData() {
        Serializable serializable;
        IMUser iMUser;
        Bundle arguments = getArguments();
        Map<String, String> mapLIZIZ = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("ai_assistant");
        } else {
            serializable = null;
        }
        if (serializable instanceof IMUser) {
            iMUser = (IMUser) serializable;
        } else {
            iMUser = null;
        }
        this.aiAssistant = iMUser;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            mapLIZIZ = C1837340xnt.LIZIZ(arguments2, "mob_map");
        }
        this.mobMap = mapLIZIZ;
        TextView textView = this.tvTitle;
        if (textView != null) {
            String title = ((GroupAssistantAIGrowthConfigModel) IMGroupAssistantAIGrowthSettings.LIZIZ.getValue()).getTitle();
            if (title == null) {
                title = C817760Vvn.LJFF(R.string.__res_0x7f11407f);
                Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
            }
            textView.setText(title);
        }
        TextView textView2 = this.tvSubTitle;
        if (textView2 != null) {
            String subTitle = ((GroupAssistantAIGrowthConfigModel) IMGroupAssistantAIGrowthSettings.LIZIZ.getValue()).getSubTitle();
            if (subTitle == null) {
                subTitle = C817760Vvn.LJFF(R.string.__res_0x7f114080);
                Intrinsics.checkNotNullExpressionValue(subTitle, "getString(...)");
            }
            textView2.setText(subTitle);
        }
        TextView textView3 = this.tvAction;
        if (textView3 != null) {
            String action = ((GroupAssistantAIGrowthConfigModel) IMGroupAssistantAIGrowthSettings.LIZIZ.getValue()).getAction();
            if (action == null) {
                action = C817760Vvn.LJFF(R.string.__res_0x7f11407f);
                Intrinsics.checkNotNullExpressionValue(action, "getString(...)");
            }
            textView3.setText(action);
        }
        TextView textView4 = this.tvUseGuide;
        if (textView4 != null) {
            String linkText = ((GroupAssistantAIGrowthConfigModel) IMGroupAssistantAIGrowthSettings.LIZIZ.getValue()).getLinkText();
            if (linkText == null) {
                linkText = C817760Vvn.LJFF(R.string.__res_0x7f114081);
                Intrinsics.checkNotNullExpressionValue(linkText, "getString(...)");
            }
            textView4.setText(linkText);
        }
        C1362860lSb.LIZJ(this.tvUseGuide);
        ImFrescoHelper.LIZ(this.sivAvatar, C0FXC.LIZIZ(this.aiAssistant), "ImFrescoHelper.bindAvatar1");
        SwitchCompat switchCompat = this.growthSwitch;
        if (switchCompat != null) {
            switchCompat.setChecked(C397460FbR.LIZLLL());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        FragmentActivity fragmentActivity;
        super.onCreate(bundle);
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            this.viewModel = (GroupAIManageViewModel) ViewModelProviders.of(fragmentActivity).get(GroupAIManageViewModel.class);
        }
    }

    public final Job setGrowthSwitch(boolean z) {
        return BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(z, null), 3, null);
    }

    public final void reportOptSwitchClick(final boolean z) {
        final String str;
        final Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(getConShortId()));
        Map<String, String> map = this.mobMap;
        final String str2 = null;
        if (map != null) {
            str = map.get("enter_from");
        } else {
            str = null;
        }
        Map<String, String> map2 = this.mobMap;
        if (map2 != null) {
            str2 = map2.get("enter_method");
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        new GroupBaseEvent<C394390FRq>(conversationLJI, str, str2, z) { // from class: X.0FRq
            @Override // com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent
            public final GroupBaseEvent LJIIJJI() {
                return this;
            }

            {
                String str3;
                Intrinsics.checkNotNullParameter(str, "enterFrom");
                Intrinsics.checkNotNullParameter(str2, "enterMethod");
                if (z) {
                    str3 = "on";
                } else {
                    str3 = "off";
                }
                LJI("status", str3);
            }
        }.report();
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.tv_title);
        this.tvSubTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yb6);
        this.tvAction = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1lv_res_0x7f0ab39c);
        this.tvUseGuide = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._3ik_res_0x7f0abfb1);
        this.growthSwitch = (SwitchCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.j_8_res_0x7f0a45f5);
        this.sivAvatar = (ImAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ygb);
        initListener();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantGrowthDialog$setGrowthSwitch$1", f = "GroupAIAssistantGrowthDialog.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantGrowthDialog$setGrowthSwitch$1, reason: invalid class name */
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
            return GroupAIAssistantGrowthDialog.this.new AnonymousClass1(this.$enable, continuation);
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
                ExecutorCoroutineDispatcher executorCoroutineDispatcherLJ = ImThreadManager.LJ();
                GroupAIAssistantGrowthDialog$setGrowthSwitch$1$success$1 groupAIAssistantGrowthDialog$setGrowthSwitch$1$success$1 = new GroupAIAssistantGrowthDialog$setGrowthSwitch$1$success$1(this.$enable, null);
                this.label = 1;
                obj = BuildersKt.withContext(executorCoroutineDispatcherLJ, groupAIAssistantGrowthDialog$setGrowthSwitch$1$success$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GroupAIAssistantGrowthDialog.this.getConShortId());
            sb.append("#setGrowthSwitch to ");
            sb.append(this.$enable);
            sb.append(": ");
            sb.append(zBooleanValue);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (zBooleanValue) {
                GroupAIManageViewModel groupAIManageViewModel = GroupAIAssistantGrowthDialog.this.viewModel;
                if (groupAIManageViewModel != null) {
                    groupAIManageViewModel.b.postValue(Boolean.valueOf(this.$enable));
                }
            } else {
                SwitchCompat switchCompat = GroupAIAssistantGrowthDialog.this.growthSwitch;
                if (switchCompat != null) {
                    switchCompat.setChecked(!this.$enable);
                }
            }
            GroupAIAssistantGrowthDialog.this.reportOptSwitchClick(this.$enable);
            return Unit.INSTANCE;
        }
    }
}
