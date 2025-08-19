package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C0FQE;
import X.C1723450uqC;
import X.C1726060uuP;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.IMEnterChatServiceLogicDispatchOptExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupShowDialogServiceLogic extends RipsServiceLogic {
    public boolean c;
    public final AdapterController<Message> d;
    public final SessionInfo e;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        if (((Boolean) IMEnterChatServiceLogicDispatchOptExp.LIZIZ.getValue()).booleanValue()) {
            LJIILLIIL();
        } else {
            this.d.LIZLLL(new ALambdaS918S0100000_34(this, 684), false);
        }
    }

    public final void LJIILLIIL() {
        String str;
        Map<String, String> ext;
        if (this.c) {
            this.c = false;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.e.getConversationId());
            if (ConversationExtKt.LLJ(conversationLJII)) {
                if (this.e.getActionType() == 1 && !TextUtils.isEmpty(this.e.getOpenSchema())) {
                    C1726060uuP.LIZJ(this.e.getOpenSchema(), "chat_room", "smart_router");
                    return;
                }
                if (conversationLJII == null) {
                    return;
                }
                String uid = C0FQE.LIZIZ().getUid();
                String yearMonthDayStr = TimeUtils.getYearMonthDayStr(System.currentTimeMillis());
                Keva repo = Keva.getRepo("STUDENT_VERIFY_FREQ");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(conversationLJII.getConversationId());
                sb.append('_');
                sb.append(uid);
                sb.append('_');
                sb.append(yearMonthDayStr);
                boolean z = repo.getBoolean(StringBuilderCache.release(sb), false);
                ConversationSettingInfo settingInfo = conversationLJII.getSettingInfo();
                if (settingInfo != null && (ext = settingInfo.getExt()) != null) {
                    str = ext.get("is_school_verified");
                } else {
                    str = null;
                }
                if (!(!Intrinsics.areEqual(str, ProfileManager.VERSION)) || z) {
                    return;
                }
                IMExtKt.LJIIJJI((Context) getInjectionAware().get(FragmentActivity.class, null), new ALambdaS527S0200000_2(this, conversationLJII, 41), 0L);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(conversationLJII.getConversationId());
                sb2.append('_');
                sb2.append(uid);
                sb2.append('_');
                sb2.append(yearMonthDayStr);
                repo.storeBoolean(StringBuilderCache.release(sb2), true);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupShowDialogServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = true;
        this.d = (AdapterController) getInjectionAware().get(AdapterController.class, null);
        this.e = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
