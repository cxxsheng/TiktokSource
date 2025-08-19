package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog;

import X.C0FRX;
import X.C1723450uqC;
import X.C1837340xnt;
import X.C394400FRr;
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
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.GroupAssistantAISummaryConfigModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.IMGroupAssistantAISummarySettings;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel;
import com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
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
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.json.JSONException;

/* loaded from: classes54.dex */
public final class GroupAIAssistantSummaryDialog extends BaseBottomDialogFragment {
    public static final C0FRX Companion = new C0FRX();
    public final Lazy conShortId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 226));
    public Map<String, String> mobMap;
    public SwitchCompat summarySwitch;
    public TextView tvAction;
    public TextView tvSubTitle;
    public TextView tvTitle;
    public GroupAIManageViewModel viewModel;

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public int layoutResource() {
        return R.layout.__res_0x7f0d188d;
    }

    public final long getConShortId() {
        return ((Number) this.conShortId$delegate.getValue()).longValue();
    }

    private final void initListener() {
        SwitchCompat switchCompat = this.summarySwitch;
        if (switchCompat != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, switchCompat, new ALambdaS892S0100000_8(this, 217));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initData() {
        Map<String, String> mapLIZIZ;
        Bundle arguments = getArguments();
        if (arguments != null) {
            mapLIZIZ = C1837340xnt.LIZIZ(arguments, "mob_map");
        } else {
            mapLIZIZ = null;
        }
        this.mobMap = mapLIZIZ;
        TextView textView = this.tvTitle;
        if (textView != null) {
            String title = ((GroupAssistantAISummaryConfigModel) IMGroupAssistantAISummarySettings.LIZIZ.getValue()).getTitle();
            if (title == null) {
                title = C817760Vvn.LJFF(R.string.__res_0x7f114092);
                Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
            }
            textView.setText(title);
        }
        TextView textView2 = this.tvSubTitle;
        if (textView2 != null) {
            String subTitle = ((GroupAssistantAISummaryConfigModel) IMGroupAssistantAISummarySettings.LIZIZ.getValue()).getSubTitle();
            if (subTitle == null) {
                subTitle = C817760Vvn.LJFF(R.string.__res_0x7f114093);
                Intrinsics.checkNotNullExpressionValue(subTitle, "getString(...)");
            }
            textView2.setText(subTitle);
        }
        TextView textView3 = this.tvAction;
        if (textView3 != null) {
            String action = ((GroupAssistantAISummaryConfigModel) IMGroupAssistantAISummarySettings.LIZIZ.getValue()).getAction();
            if (action == null) {
                action = C817760Vvn.LJFF(R.string.__res_0x7f114092);
                Intrinsics.checkNotNullExpressionValue(action, "getString(...)");
            }
            textView3.setText(action);
        }
        SwitchCompat switchCompat = this.summarySwitch;
        if (switchCompat != null) {
            String convId = String.valueOf(getConShortId());
            Intrinsics.checkNotNullParameter(convId, "convId");
            switchCompat.setChecked(C397460FbR.LIZJ(convId, "a:group_assistant_summary_switch"));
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

    public final Job openSummarySwitch(boolean z) {
        return BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(z, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.tv_title);
        this.tvSubTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yb6);
        this.tvAction = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1lv_res_0x7f0ab39c);
        this.summarySwitch = (SwitchCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.zi8);
        initListener();
    }

    public final void reportSummarySwitchClick(final boolean z) {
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
        new GroupBaseEvent<C394400FRr>(conversationLJI, str, str2, z) { // from class: X.0FRr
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantSummaryDialog$openSummarySwitch$1", f = "GroupAIAssistantSummaryDialog.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantSummaryDialog$openSummarySwitch$1, reason: invalid class name */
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
            return GroupAIAssistantSummaryDialog.this.new AnonymousClass1(this.$enable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException, NumberFormatException {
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
                long conShortId = GroupAIAssistantSummaryDialog.this.getConShortId();
                boolean z = this.$enable;
                this.label = 1;
                obj = C397460FbR.LJFF("a:group_assistant_summary_switch", z, conShortId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GroupAIAssistantSummaryDialog.this.getConShortId());
            sb.append("#updateAISwitch to ");
            sb.append(this.$enable);
            sb.append(": ");
            sb.append(zBooleanValue);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (zBooleanValue) {
                GroupAIManageViewModel groupAIManageViewModel = GroupAIAssistantSummaryDialog.this.viewModel;
                if (groupAIManageViewModel != null) {
                    groupAIManageViewModel.al1(this.$enable);
                }
            } else {
                SwitchCompat switchCompat = GroupAIAssistantSummaryDialog.this.summarySwitch;
                if (switchCompat != null) {
                    switchCompat.setChecked(!this.$enable);
                }
            }
            GroupAIAssistantSummaryDialog.this.reportSummarySwitchClick(this.$enable);
            return Unit.INSTANCE;
        }
    }
}
