package com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye;

import X.C1710510uVK;
import X.C1857930yL6;
import X.C20541415Jh;
import X.C20541515Ji;
import X.C2287008qv;
import X.C559630LqQ;
import X.InterfaceC20541915Jm;
import Y.ACallableS429S0100000_42;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMEnterGroupSendUserActionEnable;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UnderAgeDialogServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes38.dex */
public final class SkyEyeBarLogic extends PriorityLogic<C1857930yL6> implements InterfaceC20541915Jm {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public final ReadOnlyProperty dialogServiceLogic$delegate;
    public boolean isInHalfChatMode;
    public boolean isInResume;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public boolean canBlockCheck() {
        return false;
    }

    @Override // X.InterfaceC20541915Jm
    public boolean inHalfChatMode() {
        return this.isInHalfChatMode;
    }

    @Override // X.InterfaceC20541915Jm
    public boolean isInResumed() {
        return this.isInResume;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        initInDefault();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onPause() {
        super.onPause();
        this.isInResume = false;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        this.isInResume = true;
    }

    private final void checkForEnterChat() {
        Task.call(new ACallableS429S0100000_42(this, 10), Task.UI_THREAD_EXECUTOR);
    }

    private final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final UnderAgeDialogServiceLogic getDialogServiceLogic() {
        return (UnderAgeDialogServiceLogic) this.dialogServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // X.InterfaceC20541915Jm
    public Activity getActivity() {
        return (Activity) getInjectionAware().get(Activity.class, null);
    }

    public final void handleOnDismiss() {
        C20541415Jh.LIZ.getClass();
        C20541415Jh.LIZ();
        requestToHide();
    }

    @Override // X.InterfaceC20541915Jm
    public boolean hasShowUnderAgeSafeTipsDialog() {
        UnderAgeDialogServiceLogic dialogServiceLogic = getDialogServiceLogic();
        if (dialogServiceLogic != null) {
            return dialogServiceLogic.f;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        postState(AFLambdaS394S0000000_36.get$arr$(50));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        postState(AFLambdaS394S0000000_36.get$arr$(51));
    }

    @Override // X.InterfaceC20541915Jm
    public Lifecycle getLifecycle() {
        Lifecycle lifecycle = ((Fragment) getInjectionAware().get(Fragment.class, null)).getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SkyEyeBarLogic.class, "dialogServiceLogic", "getDialogServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/UnderAgeDialogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SkyEyeBarLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    private final void initInDefault() {
        ConversationInfoServiceLogic conversationInfoServiceLogic;
        MutableLiveData<C1710510uVK> mutableLiveData;
        MutableLiveData<C1710510uVK> mutableLiveData2;
        checkForEnterChat();
        ConversationInfoServiceLogic conversationInfoServiceLogic2 = getConversationInfoServiceLogic();
        if (conversationInfoServiceLogic2 != null && (mutableLiveData2 = conversationInfoServiceLogic2.h) != null) {
            mutableLiveData2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2287008qv(new ALambdaS926S0100000_42(this, 246)));
        }
        if (((Boolean) IMEnterGroupSendUserActionEnable.LIZ.getValue()).booleanValue() && (conversationInfoServiceLogic = getConversationInfoServiceLogic()) != null && (mutableLiveData = conversationInfoServiceLogic.g) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2287008qv(new ALambdaS926S0100000_42(this, 247)));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onHidden(boolean z) {
        super.onHidden(z);
        if (z) {
            handleOnDismiss();
        }
    }

    public final void processConversationUpdate(C1710510uVK c1710510uVK) {
        int i;
        Conversation conversation = c1710510uVK.LIZ;
        if (conversation == null) {
            return;
        }
        UpdateConversationInfo updateConversationInfo = c1710510uVK.LIZIZ;
        if (updateConversationInfo != null) {
            i = updateConversationInfo.LJ;
        } else {
            i = 0;
        }
        if (TextUtils.equals(conversation.getConversationId(), this.sessionInfo.getConversationId())) {
            if ((i == 5 || i == 20) && !tryHandleSkyEyeSecurityProblem(conversation, this) && checkPriorityState() == -1) {
                IMLog.i("skyEye init to hide");
                requestToHide();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyEyeBarLogic(InjectionAware injectionAware) {
        boolean zBooleanValue;
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.dialogServiceLogic$delegate = getInjectionAware().LJI(this, UnderAgeDialogServiceLogic.class, null);
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "halfMode");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.isInHalfChatMode = zBooleanValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20541915Jm
    public boolean tryShowSkyEyeChatBar(C20541515Ji configInfo) {
        C20541515Ji c20541515Ji;
        ImSecurityInterventionConfig imSecurityInterventionConfig;
        Intrinsics.checkNotNullParameter(configInfo, "configInfo");
        Integer numLJIIJ = configInfo.LIZ.LJIIJ();
        if (numLJIIJ != null && numLJIIJ.intValue() == 4) {
            C1857930yL6 c1857930yL6 = (C1857930yL6) getState();
            Integer numLJI = null;
            if (c1857930yL6 != null && c1857930yL6.c != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("skyEye config exist ");
                C1857930yL6 c1857930yL62 = (C1857930yL6) getState();
                if (c1857930yL62 != null && (c20541515Ji = c1857930yL62.c) != null && (imSecurityInterventionConfig = c20541515Ji.LIZ) != null) {
                    numLJI = imSecurityInterventionConfig.LJI();
                }
                sb.append(numLJI);
                C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                return false;
            }
            postState(new ALambdaS920S0100000_36(configInfo, 130)).LIZ(new ALambdaS973S0100000_36(this, 9));
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("skyEye hide for noticeType: ");
        sb2.append(configInfo.LIZ.LJIIJ());
        C559630LqQ.LJFF(StringBuilderCache.release(sb2), false, false, false, 14);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0419  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean tryHandleSkyEyeSecurityProblem(final com.bytedance.im.core.model.Conversation r52, final X.InterfaceC20541915Jm r53) {
        /*
            Method dump skipped, instructions count: 2005
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarLogic.tryHandleSkyEyeSecurityProblem(com.bytedance.im.core.model.Conversation, X.15Jm):boolean");
    }
}
