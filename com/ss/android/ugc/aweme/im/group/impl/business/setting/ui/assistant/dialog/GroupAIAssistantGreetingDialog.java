package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog;

import X.C0FF8;
import X.C0FRY;
import X.C0FXC;
import X.C1723450uqC;
import X.C394380FRp;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.GroupAssistantAIGreetingConfigModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.IMGroupAssistantAIGreetingSettings;
import com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes54.dex */
public final class GroupAIAssistantGreetingDialog extends GroupAIAssistantBaseDialog {
    public static final C0FRY Companion = new C0FRY();
    public final Lazy mobMap$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 223));
    public final Lazy convShortId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 222));

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantBaseDialog
    public String getGroupAISettingKey() {
        return "a:ai_w_msg";
    }

    private final Map<String, String> getMobMap() {
        return (Map) this.mobMap$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantBaseDialog
    public GroupAssistantAIGreetingConfigModel getConfigModel() {
        IMGroupAssistantAIGreetingSettings.LIZ.getClass();
        return (GroupAssistantAIGreetingConfigModel) IMGroupAssistantAIGreetingSettings.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantBaseDialog
    public long getConvShortId() {
        return ((Number) this.convShortId$delegate.getValue()).longValue();
    }

    private final Job bindGreetingContent(View view) {
        return BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(view, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantBaseDialog
    public View replacedHeadView(FrameLayout container) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        container.setPadding(0, 0, 0, 0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d188a, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        bindGreetingContent(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantBaseDialog
    public void onSwitchChange(final boolean z) {
        final String str;
        super.onSwitchChange(z);
        final Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(getConvShortId()));
        Map<String, String> mobMap = getMobMap();
        final String str2 = null;
        if (mobMap != null) {
            str = mobMap.get("enter_from");
        } else {
            str = null;
        }
        Map<String, String> mobMap2 = getMobMap();
        if (mobMap2 != null) {
            str2 = mobMap2.get("enter_method");
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        new GroupBaseEvent<C394380FRp>(conversationLJI, str, str2, z) { // from class: X.0FRp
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantGreetingDialog$bindGreetingContent$1", f = "GroupAIAssistantGreetingDialog.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantGreetingDialog$bindGreetingContent$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ View $this_bindGreetingContent;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_bindGreetingContent = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupAIAssistantGreetingDialog.this.new AnonymousClass1(this.$this_bindGreetingContent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String string;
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
                Bundle arguments = GroupAIAssistantGreetingDialog.this.getArguments();
                if (arguments != null && (string = arguments.getString("uid")) != null) {
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = string;
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "GroupAIAssistantGreetingDialog-bindGreetingContent";
                    this.label = 1;
                    obj = IMUserRepository.LJIJJLI(userRequestParam, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            IMUser iMUser = (IMUser) obj;
            if (iMUser == null) {
                return Unit.INSTANCE;
            }
            ImFrescoHelper.LIZ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.$this_bindGreetingContent, R.id.avatar_iv), C0FXC.LIZIZ(iMUser), "ImFrescoHelper.bindAvatar1");
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.$this_bindGreetingContent, R.id._2c9_res_0x7f0ab88a);
            if (textView != null) {
                textView.setText(GroupAIAssistantGreetingDialog.this.getConfigModel().getGreetingText());
            }
            return Unit.INSTANCE;
        }
    }
}
