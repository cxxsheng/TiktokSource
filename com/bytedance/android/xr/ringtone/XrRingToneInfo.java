package com.bytedance.android.xr.ringtone;

import X.C0MPA;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1814930xDk;
import X.C1816950xH0;
import X.C1822560xQ3;
import X.C20437114rG;
import X.C501290JeW;
import X.InterfaceC1813100xAn;
import X.InterfaceC1813980xCD;
import X.InterfaceC1815200xEB;
import X.InterfaceC557060LmH;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.ab.XrEnableToneRingExp;
import com.bytedance.android.xr.business.ab.XrEnableToneRingNoticeExp;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.xrsdk_api.model.RingToneInfoData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ClickNoticePiece;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextNoticePiece;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.IMNoticeLocalInsertUtil;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.XrMobRingToneNoticeType;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes31.dex */
public final class XrRingToneInfo implements InterfaceC1813980xCD {
    public final XrRoomInfo a;
    public RingToneInfoData b;
    public RingToneInfoData c;
    public final Set<InterfaceC1813100xAn> d;
    public boolean e;

    @Override // X.InterfaceC1813980xCD
    public final void LJ(RoomState fromState, RoomState toState, Object obj) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
    }

    public final String LIZ() {
        Long lValueOf;
        Music musicBase;
        RingToneInfoData ringToneInfoData = this.b;
        if (ringToneInfoData != null && (musicBase = ringToneInfoData.getMusicBase()) != null) {
            lValueOf = Long.valueOf(musicBase.getId());
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    public final RingToneInfoData LIZIZ() {
        RingToneInfoData ringToneInfoData;
        if (!XrEnableToneRingExp.LIZ()) {
            return null;
        }
        if (this.a.LJJIFFI()) {
            ringToneInfoData = this.c;
        } else {
            if (this.a.LJJIIZ()) {
                ringToneInfoData = this.b;
            }
            return null;
        }
        if (ringToneInfoData != null) {
            if (!ringToneInfoData.isValid()) {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrRingToneManager", "getPlayMusic failed ->music status invalid", 1);
                return null;
            }
            return ringToneInfoData;
        }
        return null;
    }

    public final void LJI() {
        if (this.e) {
            return;
        }
        this.e = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "chat_call_detail");
        eventMapBuilderNewBuilder.appendParam("media_type", this.a.LJIJJ().getValue());
        String strLJFF = C1816950xH0.LJFF(this.a);
        if (strLJFF == null) {
            strLJFF = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", strLJFF);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("call_ringtone_banner_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.ringtone.XrRingToneInfo", "com.bytedance.android.xr.ringtone.XrRingToneInfo", "tryMobTipsShow", "()V", "0");
    }

    public XrRingToneInfo(XrRoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.a = roomInfo;
        this.d = new LinkedHashSet();
    }

    public final void LJIIIIZZ(RingToneInfoData ringtoneInfo) {
        Intrinsics.checkNotNullParameter(ringtoneInfo, "ringtoneInfo");
        if (!XrEnableToneRingExp.LIZ() || this.b != null) {
            return;
        }
        if (!ringtoneInfo.isValid()) {
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrRingToneManager", "updateRingtoneInfoIfNeed failed ->music status invalid", 1);
        } else {
            ringtoneInfo.setMy(false);
            this.b = ringtoneInfo;
        }
    }

    public final void LJII(boolean z) {
        RingToneInfoData ringToneInfoData = this.b;
        if (ringToneInfoData == null || ringToneInfoData.isDigg() == z) {
            return;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRingToneDiggState, digg = ");
        sb.append(z);
        xrRtcLogger.LJI("XrRingToneManager", StringBuilderCache.release(sb));
        ringToneInfoData.setDigg(z);
        Iterator<InterfaceC1813100xAn> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LJIJI(z);
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C501290JeW(CoroutineExceptionHandler.Key)), null, new XrRingToneInfo$updateRingToneDiggState$3(this, z, null), 2, null);
    }

    public final void LIZLLL(String str) throws Resources.NotFoundException {
        Conversation conversationLJII;
        boolean z;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSystemMessage, conversationId = ");
        sb.append(str);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrRingToneUtils", StringBuilderCache.release(sb), 1);
        if (str == null || (conversationLJII = C1723450uqC.LIZ().LJII(str)) == null || !conversationLJII.isSingleChat()) {
            return;
        }
        String noticeType = XrMobRingToneNoticeType.COLD_START.getValue();
        XrRingToneManager.LIZ.getClass();
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        if (((Number) XrEnableToneRingNoticeExp.LIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            InterfaceC1815200xEB interfaceC1815200xEBLIZJ = XrRingToneManager.LIZJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_tips_cnt");
            sb2.append(noticeType);
            if (interfaceC1815200xEBLIZJ.getInt(StringBuilderCache.release(sb2), 0) < 3) {
                InterfaceC1815200xEB interfaceC1815200xEBLIZJ2 = XrRingToneManager.LIZJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("key_tips_con_pre");
                sb3.append(noticeType);
                sb3.append(str);
                if (interfaceC1815200xEBLIZJ2.getInt(StringBuilderCache.release(sb3), 0) >= 1) {
                    return;
                }
            } else {
                return;
            }
        }
        Resources resources = C1740710vI2.LIZJ().getResources();
        IMNoticeLocalInsertUtil iMNoticeLocalInsertUtil = IMNoticeLocalInsertUtil.LIZ;
        String string = resources.getString(R.string.__res_0x7f11bb2f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = resources.getString(R.string.__res_0x7f11bb30);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        SystemContent systemContentClientSetTipsSystemContent = iMNoticeLocalInsertUtil.clientSetTipsSystemContent(268, null, CollectionsKt__CollectionsKt.mutableListOf(new TextNoticePiece(string, true), new ClickNoticePiece(string2, 39, "sendSystemMessage", MapsKt__MapsKt.mapOf(TuplesKt.to("media_type", C1816950xH0.LIZLLL(this.a)), TuplesKt.to("notice_type", noticeType), TuplesKt.to("to_user_id", ConversationExtKt.LJIL(conversationLJII))), true)));
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(conversationLJII);
        builderLIZ.content(GsonUtil.LJIIJJI(systemContentClientSetTipsSystemContent));
        builderLIZ.msgType(1);
        Message messageBuild = builderLIZ.build();
        messageBuild.setMsgStatus(5);
        CommonExtKt.addMessage(messageBuild, null);
        XrRingToneManager.LIZ(noticeType, str);
    }

    public static void LIZJ(XrRingToneInfo xrRingToneInfo, InterfaceC1813100xAn callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        xrRingToneInfo.d.add(callback);
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJFF(XrRoomInfo roomInfo, RoomState fromState, RoomState toState, Object obj) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        RoomState.Companion.getClass();
        if (C1814930xDk.LIZIZ(toState)) {
            boolean zLJJIIZ = roomInfo.LJJIIZ();
            boolean zLJJIFFI = roomInfo.LJJIFFI();
            String conversationId = roomInfo.LJI.getConversationId();
            RingToneInfoData ringToneInfoData = this.b;
            roomInfo.LJJJJJ(this);
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new XrRingToneInfo$onStateChanged$1(zLJJIIZ, ringToneInfoData, this, conversationId, zLJJIFFI, null), 2, null);
        }
    }
}
