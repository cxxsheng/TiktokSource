package com.ss.android.ugc.aweme.sticker.handler;

import X.AbstractC533250Koy;
import X.C970550bFq;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.MediaUserInfo;
import com.ss.ugc.aweme.ImSocialEffectModel;
import com.ss.ugc.aweme.ImSocialRequestType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler$handleRandomGroupMemberResponse$1$1", f = "IMSocialEffectMessageHandler.kt", i = {0}, l = {646}, m = "invokeSuspend", n = {"groupMemberList"}, s = {"L$0"})
/* loaded from: classes17.dex */
public final class IMSocialEffectMessageHandler$handleRandomGroupMemberResponse$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $arg2;
    public final /* synthetic */ Integer $groupMemberCount;
    public final /* synthetic */ ImSocialRequestType $requestType;
    public final /* synthetic */ List<String> $uidList;
    public final /* synthetic */ Map<Long, MediaUserInfo> $usersMap;
    public Object L$0;
    public int label;
    public final /* synthetic */ IMSocialEffectMessageHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMSocialEffectMessageHandler$handleRandomGroupMemberResponse$1$1(IMSocialEffectMessageHandler iMSocialEffectMessageHandler, List<String> list, Map<Long, MediaUserInfo> map, long j, ImSocialRequestType imSocialRequestType, Integer num, Continuation<? super IMSocialEffectMessageHandler$handleRandomGroupMemberResponse$1$1> continuation) {
        super(2, continuation);
        this.this$0 = iMSocialEffectMessageHandler;
        this.$uidList = list;
        this.$usersMap = map;
        this.$arg2 = j;
        this.$requestType = imSocialRequestType;
        this.$groupMemberCount = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMSocialEffectMessageHandler$handleRandomGroupMemberResponse$1$1(this.this$0, this.$uidList, this.$usersMap, this.$arg2, this.$requestType, this.$groupMemberCount, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        JSONArray jSONArray;
        int iIntValue;
        int randomGroupMemberCount;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jSONArray = (JSONArray) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            jSONArray = new JSONArray();
            IMSocialEffectMessageHandler iMSocialEffectMessageHandler = this.this$0;
            List<String> list = this.$uidList;
            Map<Long, MediaUserInfo> map = this.$usersMap;
            this.L$0 = jSONArray;
            this.label = 1;
            obj = iMSocialEffectMessageHandler.LJIIIZ(list, map, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        HashMap map2 = (HashMap) obj;
        List<String> list2 = this.$uidList;
        Map<Long, MediaUserInfo> map3 = this.$usersMap;
        IMSocialEffectMessageHandler iMSocialEffectMessageHandler2 = this.this$0;
        for (String str : list2) {
            MediaUserInfo mediaUserInfo = map3.get(Boxing.boxLong(Long.parseLong(str)));
            if (mediaUserInfo != null) {
                jSONArray.put(iMSocialEffectMessageHandler2.LJIIIIZZ(mediaUserInfo, (String) map2.get(str)));
            }
        }
        IMSocialEffectMessageHandler iMSocialEffectMessageHandler3 = this.this$0;
        long j = this.$arg2;
        int value = this.$requestType.getValue();
        JSONObject jSONObject = new JSONObject();
        Integer num = this.$groupMemberCount;
        IMSocialEffectMessageHandler iMSocialEffectMessageHandler4 = this.this$0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        jSONObject.put("group_member_count", iIntValue);
        ImSocialEffectModel imSocialEffectModelLJIIL = iMSocialEffectMessageHandler4.LJIIL();
        if (imSocialEffectModelLJIIL != null) {
            randomGroupMemberCount = imSocialEffectModelLJIIL.getRandomGroupMemberCount();
        } else {
            randomGroupMemberCount = 0;
        }
        jSONObject.put("random_count", randomGroupMemberCount);
        jSONObject.put("group_member_list", jSONArray);
        iMSocialEffectMessageHandler3.getClass();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(IMSocialEffectMessageHandler.LJII(value, 0, jSONObject));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        AbstractC533250Koy.LJFF(iMSocialEffectMessageHandler3, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, false, 9);
        ToolsLogUtil.i(C970550bFq.LIZIZ, "handle group member info, requestUsersInfoByUids success!");
        return Unit.INSTANCE;
    }
}
