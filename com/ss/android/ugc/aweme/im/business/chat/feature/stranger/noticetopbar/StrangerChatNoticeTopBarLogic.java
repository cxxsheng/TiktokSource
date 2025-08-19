package com.ss.android.ugc.aweme.im.business.chat.feature.stranger.noticetopbar;

import X.C0FQE;
import X.C1709250uTI;
import X.C1710510uVK;
import X.C1710910uVy;
import X.C1737530vCu;
import X.C514650K0e;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.C2CMeta;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FreqScene;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class StrangerChatNoticeTopBarLogic extends PriorityLogic<C1709250uTI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1710910uVy Companion;
    public final ReadOnlyProperty businessServiceLogic$delegate;
    public final Lazy conv$delegate;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public boolean isSelfBlocked;
    public final SessionInfo sessionInfo;

    private final BaseChatBusinessServiceLogic getBusinessServiceLogic() {
        return (BaseChatBusinessServiceLogic) this.businessServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final Conversation getConv() {
        return (Conversation) this.conv$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        showOrHide(getConv());
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS392S0000000_34.get$arr$(111));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(new ALambdaS41S0010000_34(this.isSelfBlocked, 8));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0uVy] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StrangerChatNoticeTopBarLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StrangerChatNoticeTopBarLogic.class, "businessServiceLogic", "getBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/BaseChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0uVy
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MutableLiveData<InfoOtherResponse> mutableLiveData;
        MutableLiveData<C1710510uVK> mutableLiveData2;
        super.onCreate();
        ConversationInfoServiceLogic conversationInfoServiceLogic = getConversationInfoServiceLogic();
        if (conversationInfoServiceLogic != null && (mutableLiveData2 = conversationInfoServiceLogic.h) != null) {
            mutableLiveData2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514650K0e(new ALambdaS918S0100000_34(this, 432)));
        }
        BaseChatBusinessServiceLogic businessServiceLogic = getBusinessServiceLogic();
        if (businessServiceLogic != null && (mutableLiveData = businessServiceLogic.c) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514650K0e(new ALambdaS918S0100000_34(this, 433)));
        }
        showOrHide(getConv());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrangerChatNoticeTopBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.businessServiceLogic$delegate = getInjectionAware().LJI(this, BaseChatBusinessServiceLogic.class, null);
        this.conv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 344));
        this.isSelfBlocked = true;
    }

    public final void showOrHide(Conversation conversation) {
        String str;
        String scene;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (!ConversationExtKt.LLJJI(this.sessionInfo)) {
            IMLog iMLog = IMLog.LIZ;
            requestToHide();
            return;
        }
        C2CMeta c2CMeta = null;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:freq_scene");
        } else {
            str = null;
        }
        boolean zAreEqual = true;
        if (str != null && str.length() != 0) {
            try {
                FreqScene freqScene = (FreqScene) GsonUtil.LJ(FreqScene.class, str);
                if (freqScene != null) {
                    freqScene.getScene();
                    scene = freqScene.getScene();
                } else {
                    scene = null;
                }
                if (Intrinsics.areEqual(scene, "c2c")) {
                    C2CMeta c2cMeta = freqScene.getC2cMeta();
                    if (c2cMeta != null) {
                        c2CMeta = c2cMeta;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.con15", "gc2cmet1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrangerChatNoticeTopBarLogic ");
        sb.append(c2CMeta);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (c2CMeta != null && conversation != null) {
            if (c2CMeta.getNoticeFloat() || (c2CMeta.getStatus() == 3 && c2CMeta.getConfirmEndTime() < C1737530vCu.LIZJ())) {
                String strLIZ = C0FQE.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("StrangerChatNoticeTopBarLogic ");
                sb2.append(strLIZ);
                sb2.append(' ');
                sb2.append(c2CMeta.getUserId());
                IMLog.LIZ(StringBuilderCache.release(sb2));
                if (c2CMeta.getUserId() != 0) {
                    zAreEqual = Intrinsics.areEqual(strLIZ, String.valueOf(c2CMeta.getUserId()));
                }
                this.isSelfBlocked = zAreEqual;
                requestToShow();
                return;
            }
            this.isSelfBlocked = false;
            requestToHide();
            return;
        }
        requestToHide();
    }
}
