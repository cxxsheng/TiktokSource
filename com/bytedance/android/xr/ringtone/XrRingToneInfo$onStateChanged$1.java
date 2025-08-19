package com.bytedance.android.xr.ringtone;

import X.C0MPA;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1822560xQ3;
import X.C20437114rG;
import X.InterfaceC1815200xEB;
import X.InterfaceC557060LmH;
import android.content.res.Resources;
import com.bytedance.android.xr.business.ab.XrEnableToneRingNoticeExp;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.RingToneInfoData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ClickNoticePiece;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextNoticePiece;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.IMNoticeLocalInsertUtil;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.XrMobRingToneNoticeType;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.android.xr.ringtone.XrRingToneInfo$onStateChanged$1", f = "XrRingToneInfo.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class XrRingToneInfo$onStateChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ boolean $isCallee;
    public final /* synthetic */ boolean $isHost;
    public final /* synthetic */ RingToneInfoData $tempRingToneInfo;
    public int label;
    public final /* synthetic */ XrRingToneInfo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrRingToneInfo$onStateChanged$1(boolean z, RingToneInfoData ringToneInfoData, XrRingToneInfo xrRingToneInfo, String str, boolean z2, Continuation<? super XrRingToneInfo$onStateChanged$1> continuation) {
        super(2, continuation);
        this.$isHost = z;
        this.$tempRingToneInfo = ringToneInfoData;
        this.this$0 = xrRingToneInfo;
        this.$conversationId = str;
        this.$isCallee = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XrRingToneInfo$onStateChanged$1(this.$isHost, this.$tempRingToneInfo, this.this$0, this.$conversationId, this.$isCallee, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        RingToneInfoData ringToneInfoData;
        Music musicBase;
        Music musicBase2;
        String musicName;
        Conversation conversationLJII;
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
            this.label = 1;
            if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        XrRingToneManager.LIZ.getClass();
        if (XrRingToneManager.LIZIZ() > 0) {
            return Unit.INSTANCE;
        }
        if (this.$isHost) {
            if (this.$tempRingToneInfo == null) {
                this.this$0.LIZLLL(this.$conversationId);
            } else {
                XrRingToneInfo xrRingToneInfo = this.this$0;
                String str = this.$conversationId;
                xrRingToneInfo.getClass();
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendSystemMessage, conversationId = ");
                sb.append(str);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrRingToneUtils", StringBuilderCache.release(sb), 1);
                if (str != null && (ringToneInfoData = xrRingToneInfo.b) != null && (musicBase = ringToneInfoData.getMusicBase()) != null) {
                    long id = musicBase.getId();
                    RingToneInfoData ringToneInfoData2 = xrRingToneInfo.b;
                    if (ringToneInfoData2 != null && (musicBase2 = ringToneInfoData2.getMusicBase()) != null && (musicName = musicBase2.getMusicName()) != null && (conversationLJII = C1723450uqC.LIZ().LJII(str)) != null && conversationLJII.isSingleChat()) {
                        String value = XrMobRingToneNoticeType.TUID_SET.getValue();
                        if (((Number) XrEnableToneRingNoticeExp.LIZ.getValue()).intValue() <= 0) {
                            InterfaceC1815200xEB interfaceC1815200xEBLIZJ = XrRingToneManager.LIZJ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("key_tips_con_pre");
                            sb2.append(str);
                            long j = interfaceC1815200xEBLIZJ.getLong(StringBuilderCache.release(sb2), 0L);
                            if (j <= 0 || j != id) {
                                InterfaceC1815200xEB interfaceC1815200xEBLIZJ2 = XrRingToneManager.LIZJ();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("key_tips_con_pre");
                                sb3.append(str);
                                interfaceC1815200xEBLIZJ2.LIZ(Long.valueOf(id), StringBuilderCache.release(sb3));
                                Resources resources = C1740710vI2.LIZJ().getResources();
                                IMNoticeLocalInsertUtil iMNoticeLocalInsertUtil = IMNoticeLocalInsertUtil.LIZ;
                                String string = resources.getString(R.string.__res_0x7f11bb2e);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                SystemContent systemContentClientSetTipsSystemContent = iMNoticeLocalInsertUtil.clientSetTipsSystemContent(268, null, CollectionsKt__CollectionsKt.mutableListOf(new TextNoticePiece(string, true), new ClickNoticePiece(musicName, 39, "sendSystemMessage", MapsKt__MapsKt.mapOf(TuplesKt.to("music_id", String.valueOf(id)), TuplesKt.to("media_type", xrRingToneInfo.a.LJIJJ().getValue()), TuplesKt.to("notice_type", value), TuplesKt.to("to_user_id", ConversationExtKt.LJIL(conversationLJII))), false)));
                                InterfaceC557060LmH.LIZ.getClass();
                                C0MPA.LIZ();
                                Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                                builderLIZ.conversation(conversationLJII);
                                builderLIZ.content(GsonUtil.LJIIJJI(systemContentClientSetTipsSystemContent));
                                builderLIZ.msgType(1);
                                Message messageBuild = builderLIZ.build();
                                messageBuild.setMsgStatus(5);
                                CommonExtKt.addMessage(messageBuild, null);
                                XrRingToneManager.LIZ(value, str);
                            }
                        } else {
                            Resources resources2 = C1740710vI2.LIZJ().getResources();
                            IMNoticeLocalInsertUtil iMNoticeLocalInsertUtil2 = IMNoticeLocalInsertUtil.LIZ;
                            String string2 = resources2.getString(R.string.__res_0x7f11bb2e);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            SystemContent systemContentClientSetTipsSystemContent2 = iMNoticeLocalInsertUtil2.clientSetTipsSystemContent(268, null, CollectionsKt__CollectionsKt.mutableListOf(new TextNoticePiece(string2, true), new ClickNoticePiece(musicName, 39, "sendSystemMessage", MapsKt__MapsKt.mapOf(TuplesKt.to("music_id", String.valueOf(id)), TuplesKt.to("media_type", xrRingToneInfo.a.LJIJJ().getValue()), TuplesKt.to("notice_type", value), TuplesKt.to("to_user_id", ConversationExtKt.LJIL(conversationLJII))), false)));
                            InterfaceC557060LmH.LIZ.getClass();
                            C0MPA.LIZ();
                            Message.Builder builderLIZ2 = C20437114rG.LIZIZ.LIZ();
                            builderLIZ2.conversation(conversationLJII);
                            builderLIZ2.content(GsonUtil.LJIIJJI(systemContentClientSetTipsSystemContent2));
                            builderLIZ2.msgType(1);
                            Message messageBuild2 = builderLIZ2.build();
                            messageBuild2.setMsgStatus(5);
                            CommonExtKt.addMessage(messageBuild2, null);
                            XrRingToneManager.LIZ(value, str);
                        }
                    }
                }
            }
        } else if (this.$isCallee) {
            this.this$0.LIZLLL(this.$conversationId);
        }
        return Unit.INSTANCE;
    }
}
