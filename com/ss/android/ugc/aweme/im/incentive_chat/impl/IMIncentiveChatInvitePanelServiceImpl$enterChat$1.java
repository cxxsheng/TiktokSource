package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C0LKR;
import X.C1835810xlQ;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.service.IImConversationService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class IMIncentiveChatInvitePanelServiceImpl$enterChat$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Function1<C1835810xlQ, Unit> $callback;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $convId;
    public final /* synthetic */ boolean $isHalfMode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IMIncentiveChatInvitePanelServiceImpl$enterChat$1(boolean z, Context context, String str, Function1<? super C1835810xlQ, Unit> function1) {
        super(0);
        this.$isHalfMode = z;
        this.$context = context;
        this.$convId = str;
        this.$callback = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
        Context mainActivity;
        if (this.$isHalfMode) {
            mainActivity = ActivityStack.getMainActivity();
        } else {
            mainActivity = this.$context;
        }
        IIMInternalService iIMInternalService = IMInternalProxy.get();
        IImConversationService conversationService = iIMInternalService.getConversationService();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        c0lkr.LIZLLL = this.$convId;
        c0lkr.LJI = "reflow";
        c0lkr.LJII = "incentive_chat_return_popup";
        if (iIMInternalService.getExperimentService().LJIJJLI()) {
            c0lkr.LJIIIZ.put("params_for_activity", "2025mango");
        }
        if (this.$isHalfMode) {
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra.setNeedHalfScreen(true);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("use_context_in_half", 1);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            businessExtra.setExtraJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            c0lkr.LJIIIIZZ = businessExtra;
        }
        conversationService.LJIILL(mainActivity, c0lkr.LIZ(), this.$callback);
        return Unit.INSTANCE;
    }
}
