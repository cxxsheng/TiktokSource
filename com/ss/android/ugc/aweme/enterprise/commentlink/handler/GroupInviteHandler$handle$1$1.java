package com.ss.android.ugc.aweme.enterprise.commentlink.handler;

import X.C0LKR;
import android.content.Context;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.LinkData;
import com.ss.android.ugc.aweme.enterprise.commentlink.model.InvitedGroupInfo;
import com.ss.android.ugc.aweme.enterprise.commentlink.model.TargetGroup;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMChatExt;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.im.service.service.IExternalGroupService;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.commentlink.handler.GroupInviteHandler$handle$1$1", f = "GroupInviteHandler.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class GroupInviteHandler$handle$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $it;
    public int label;
    public final /* synthetic */ GroupInviteHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupInviteHandler$handle$1$1(GroupInviteHandler groupInviteHandler, String str, Continuation<? super GroupInviteHandler$handle$1$1> continuation) {
        super(2, continuation);
        this.this$0 = groupInviteHandler;
        this.$it = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupInviteHandler$handle$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        boolean z;
        String str;
        Long l;
        String str2;
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Long l2 = null;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
            } else {
                ResultKt.throwOnFailure(objWithContext);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                GroupInviteHandler$handle$1$1$invitedGroupInfo$1 groupInviteHandler$handle$1$1$invitedGroupInfo$1 = new GroupInviteHandler$handle$1$1$invitedGroupInfo$1(this.this$0, this.$it, null);
                this.label = 1;
                objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, groupInviteHandler$handle$1$1$invitedGroupInfo$1, this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            InvitedGroupInfo invitedGroupInfo = (InvitedGroupInfo) objWithContext;
            if (invitedGroupInfo.getNoValidGroups()) {
                DmtToast.makeNeutralToast(this.this$0.LIZ, R.string.__res_0x7f112bc5, 0).show();
                return Unit.INSTANCE;
            }
            TargetGroup targetGroup = invitedGroupInfo.getTargetGroup();
            if (targetGroup != null) {
                String groupId = targetGroup.getGroupId();
                if (groupId != null && groupId.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && targetGroup.getSource() != null) {
                    if (targetGroup.isInGroup()) {
                        IMChatExt iMChatExt = new IMChatExt();
                        GroupInviteHandler groupInviteHandler = this.this$0;
                        iMChatExt.objectId = groupInviteHandler.LJFF;
                        JSONObject jSONObject = new JSONObject();
                        LinkData linkData = groupInviteHandler.LIZLLL;
                        if (linkData != null) {
                            l = linkData.componentId;
                        } else {
                            l = null;
                        }
                        JSONObject jSONObjectPut = jSONObject.put("component_id", String.valueOf(l));
                        LinkData linkData2 = groupInviteHandler.LIZLLL;
                        if (linkData2 != null) {
                            str2 = linkData2.saiyanLinkName;
                        } else {
                            str2 = null;
                        }
                        iMChatExt.adExtraData = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut.put("component_name", str2));
                        IExternalConversationService conversationService = IMProxy.get().getConversationService();
                        Context context = this.this$0.LIZ;
                        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                        c0lkr.LIZLLL = targetGroup.getGroupId();
                        c0lkr.LJI = "video_comment_link";
                        c0lkr.LJII = "comment_link";
                        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                        businessExtra.setChatExt(iMChatExt);
                        c0lkr.LJIIIIZZ = businessExtra;
                        conversationService.LJIILL(context, c0lkr.LIZ(), null);
                    } else {
                        IExternalGroupService groupService = IMProxy.get().getGroupService();
                        Context context2 = this.this$0.LIZ;
                        String groupId2 = targetGroup.getGroupId();
                        int iIntValue = targetGroup.getSource().intValue();
                        Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("item_id", this.this$0.LJFF));
                        Pair[] pairArr = new Pair[3];
                        pairArr[0] = TuplesKt.to("video_id", this.this$0.LJFF);
                        LinkData linkData3 = this.this$0.LIZLLL;
                        if (linkData3 != null) {
                            l2 = linkData3.componentId;
                        }
                        pairArr[1] = TuplesKt.to("component_id", String.valueOf(l2));
                        LinkData linkData4 = this.this$0.LIZLLL;
                        if (linkData4 == null || (str = linkData4.saiyanLinkName) == null) {
                            str = "";
                        }
                        pairArr[2] = TuplesKt.to("component_name", str);
                        Map<String, String> mapMapOf2 = MapsKt__MapsKt.mapOf(pairArr);
                        GroupInviteHandler groupInviteHandler2 = this.this$0;
                        groupService.LJJIJIIJIL(context2, groupId2, iIntValue, mapMapOf, mapMapOf2, groupInviteHandler2.LJI, "click_enterprise_comment_group_link", groupInviteHandler2.LJIIIZ);
                    }
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.com124.ha.GroupInviteHandler$handle$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get invited group info failed, error message: ");
            sb.append(e.getMessage());
            String message = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(message, "message");
            return Unit.INSTANCE;
        }
    }
}
