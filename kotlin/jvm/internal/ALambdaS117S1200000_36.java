package kotlin.jvm.internal;

import X.C02RQ;
import X.C1748700vUv;
import X.C1754620veT;
import X.C1817500xHt;
import X.C1822560xQ3;
import X.C1824700xTV;
import X.C1850490y96;
import X.C1854550yFe;
import X.C1858430yLu;
import X.C2080907ym;
import X.InterfaceC1817040xH9;
import X.RunnableC1811350x7y;
import android.app.Dialog;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.AvCallPanelContainer;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager$followInvitorForUid$1;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.notification.MissCallNotificationUtils;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.model.VoipMissCallInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.stranger.StrangerBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.sdk.model.UpsertSettingsExtResponse;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.StrangerBoxSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.model.SharePanelInviteAction;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.settings.IMSharePanelInviteAction;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineFolderLogic;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideEffectMobHelper;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class ALambdaS117S1200000_36 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S1200000_36(VoipMissCallInfo voipMissCallInfo, String str, C1824700xTV c1824700xTV, int i) {
        super(1);
        this.$t = i;
        this.l1 = voipMissCallInfo;
        this.s0 = str;
        this.l2 = c1824700xTV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S1200000_36(StrangerBox strangerBox, String str, TraceLog traceLog, int i) {
        super(1);
        this.$t = i;
        this.l1 = strangerBox;
        this.s0 = str;
        this.l2 = traceLog;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS117S1200000_36 aLambdaS117S1200000_36, Object obj) {
        NoticeSessionUtilsKt.runOnMain(StrangerBoxSessionInteract.f10757t, new ALambdaS163S1200000_36((StrangerBox) aLambdaS117S1200000_36.l1, aLambdaS117S1200000_36.s0, (TraceLog) aLambdaS117S1200000_36.l2, 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS117S1200000_36 aLambdaS117S1200000_36, Object obj) throws JSONException {
        C2080907ym it = (C2080907ym) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            String str = C1817500xHt.LIZ;
            C1817500xHt.LJIILJJIL(aLambdaS117S1200000_36.s0);
            C1824700xTV c1824700xTV = (C1824700xTV) aLambdaS117S1200000_36.l1;
            String str2 = aLambdaS117S1200000_36.s0;
            InterfaceC1817040xH9 interfaceC1817040xH9 = (InterfaceC1817040xH9) aLambdaS117S1200000_36.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("你已申请关注 ");
            sb.append(((C1824700xTV) aLambdaS117S1200000_36.l1).LIZLLL());
            XrFeedShareSceneManager$followInvitorForUid$1.LIZ(c1824700xTV, str2, interfaceC1817040xH9, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS117S1200000_36 aLambdaS117S1200000_36, Object obj) throws JSONException {
        C2080907ym it = (C2080907ym) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            String str = C1817500xHt.LIZ;
            C1817500xHt.LJIILJJIL(aLambdaS117S1200000_36.s0);
            C1824700xTV c1824700xTV = (C1824700xTV) aLambdaS117S1200000_36.l1;
            String str2 = aLambdaS117S1200000_36.s0;
            InterfaceC1817040xH9 interfaceC1817040xH9 = (InterfaceC1817040xH9) aLambdaS117S1200000_36.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("你已关注 ");
            sb.append(((C1824700xTV) aLambdaS117S1200000_36.l1).LIZLLL());
            XrFeedShareSceneManager$followInvitorForUid$1.LIZ(c1824700xTV, str2, interfaceC1817040xH9, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS117S1200000_36 aLambdaS117S1200000_36, Object obj) {
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS117S1200000_36.l1;
        Map<String, Map<String, SharePanelInviteAction>> map = IMSharePanelInviteAction.LIZ;
        IMGrowthAsyncExtKt.LJ(cancellableContinuation, IMSharePanelInviteAction.LIZ(aLambdaS117S1200000_36.s0, String.valueOf(((BaseResponse) obj).status_code)));
        ((Ref.ObjectRef) aLambdaS117S1200000_36.l2).element = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS117S1200000_36 aLambdaS117S1200000_36, Object obj) {
        int errorCode;
        ApiException apiException;
        Throwable th = (Throwable) obj;
        if ((th instanceof ApiServerException) && (apiException = (ApiException) th) != null) {
            errorCode = apiException.getErrorCode();
        } else {
            errorCode = -1;
        }
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS117S1200000_36.l1;
        Map<String, Map<String, SharePanelInviteAction>> map = IMSharePanelInviteAction.LIZ;
        IMGrowthAsyncExtKt.LJ(cancellableContinuation, IMSharePanelInviteAction.LIZ(aLambdaS117S1200000_36.s0, String.valueOf(errorCode)));
        ((Ref.ObjectRef) aLambdaS117S1200000_36.l2).element = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS117S1200000_36 r3, java.lang.Object r4) {
        /*
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = (com.ss.android.ugc.aweme.app.event.EventMapBuilder) r4
            java.lang.String r0 = "$this$creativeMobEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r3.l2
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper r0 = (com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.a
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.BottomBarMobHelper.LIZ(r0, r4)
            java.lang.String r1 = "category_name"
            java.lang.String r0 = r3.s0
            r4.appendParam(r1, r0)
            java.lang.Object r0 = r3.l1
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType r1 = X.C0SRQ.LJI(r0)
            if (r1 == 0) goto L57
            java.lang.Object r0 = r3.l2
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper r0 = (com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper) r0
            r0.getClass()
            java.lang.String r1 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper.LJJI(r1)
            if (r1 == 0) goto L57
        L30:
            java.lang.String r0 = "tab_name"
            r4.appendParam(r0, r1)
            java.lang.Object r2 = r3.l1
            com.ss.android.ugc.effectmanager.effect.model.Effect r2 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r2
            if (r2 == 0) goto L4d
            java.lang.String r1 = "effect_id"
            java.lang.String r0 = r2.getEffectId()
            r4.appendParam(r1, r0)
            java.lang.String r1 = "effect_name"
            java.lang.String r0 = r2.getName()
            r4.appendParam(r1, r0)
        L4d:
            java.lang.Object r0 = r3.l2
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper r0 = (com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper) r0
            r0.LJIILJJIL(r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L57:
            java.lang.String r1 = r3.s0
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS117S1200000_36.invoke$10(kotlin.jvm.internal.ALambdaS117S1200000_36, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$11(kotlin.jvm.internal.ALambdaS117S1200000_36 r3, java.lang.Object r4) {
        /*
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = (com.ss.android.ugc.aweme.app.event.EventMapBuilder) r4
            java.lang.String r0 = "$this$creativeMobEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r3.l2
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper r0 = (com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.a
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.BottomBarMobHelper.LIZ(r0, r4)
            java.lang.String r1 = "category_name"
            java.lang.String r0 = r3.s0
            r4.appendParam(r1, r0)
            java.lang.Object r0 = r3.l1
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType r1 = X.C0SRQ.LJI(r0)
            if (r1 == 0) goto L57
            java.lang.Object r0 = r3.l2
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper r0 = (com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper) r0
            r0.getClass()
            java.lang.String r1 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper.LJJI(r1)
            if (r1 == 0) goto L57
        L30:
            java.lang.String r0 = "tab_name"
            r4.appendParam(r0, r1)
            java.lang.Object r2 = r3.l1
            com.ss.android.ugc.effectmanager.effect.model.Effect r2 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r2
            if (r2 == 0) goto L4d
            java.lang.String r1 = "effect_id"
            java.lang.String r0 = r2.getEffectId()
            r4.appendParam(r1, r0)
            java.lang.String r1 = "effect_name"
            java.lang.String r0 = r2.getName()
            r4.appendParam(r1, r0)
        L4d:
            java.lang.Object r0 = r3.l2
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper r0 = (com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper) r0
            r0.LJIILJJIL(r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L57:
            java.lang.String r1 = r3.s0
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS117S1200000_36.invoke$11(kotlin.jvm.internal.ALambdaS117S1200000_36, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS117S1200000_36 aLambdaS117S1200000_36, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            MissCallNotificationUtils missCallNotificationUtils = MissCallNotificationUtils.LIZ;
            VoipMissCallInfo voipMissCallInfo = (VoipMissCallInfo) aLambdaS117S1200000_36.l1;
            String str = aLambdaS117S1200000_36.s0;
            C1824700xTV c1824700xTV = (C1824700xTV) aLambdaS117S1200000_36.l2;
            missCallNotificationUtils.getClass();
            MissCallNotificationUtils.LIZLLL(voipMissCallInfo, str, c1824700xTV);
        } else {
            ((VoipMissCallInfo) aLambdaS117S1200000_36.l1).setConversationShortId(0L);
            long jLIZJ = XrUserManager.LIZJ();
            Long uid = ((VoipMissCallInfo) aLambdaS117S1200000_36.l1).getUid();
            Intrinsics.checkNotNull(uid);
            String strLIZ = C02RQ.LIZ(jLIZJ, uid.longValue());
            MissCallNotificationUtils missCallNotificationUtils2 = MissCallNotificationUtils.LIZ;
            VoipMissCallInfo voipMissCallInfo2 = (VoipMissCallInfo) aLambdaS117S1200000_36.l1;
            C1824700xTV c1824700xTV2 = (C1824700xTV) aLambdaS117S1200000_36.l2;
            missCallNotificationUtils2.getClass();
            MissCallNotificationUtils.LIZLLL(voipMissCallInfo2, strLIZ, c1824700xTV2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS117S1200000_36 aLambdaS117S1200000_36, Object obj) {
        if (((RecommendFriendsInfo) aLambdaS117S1200000_36.l1).LIZIZ(((C1850490y96) aLambdaS117S1200000_36.l2).LIZ)) {
            ((C1850490y96) aLambdaS117S1200000_36.l2).LIZIZ(aLambdaS117S1200000_36.s0, "enter_profile");
            String strLJIILLIIL = ((RecommendFriendsInfo) aLambdaS117S1200000_36.l1).LJIILLIIL(false);
            new C1854550yFe().LJIILIIL(strLJIILLIIL, "message", "long_press_window");
            C1748700vUv.LIZ.LIZLLL(strLJIILLIIL, ((RecommendFriendsInfo) aLambdaS117S1200000_36.l1).LJIIL(), "message", null, null, "message");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS117S1200000_36 aLambdaS117S1200000_36, Object obj) {
        String str = (String) obj;
        if (str != null) {
            TopOnlineFolderLogic topOnlineFolderLogic = (TopOnlineFolderLogic) aLambdaS117S1200000_36.l2;
            topOnlineFolderLogic.cacheText = str;
            topOnlineFolderLogic.skylightRepository.LIZLLL(str);
            IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("xxxx wyh folder refreshFoldText, state");
            sb.append(((TopOnlineFolderLogic) aLambdaS117S1200000_36.l2).getState());
            sb.append(", from");
            sb.append(aLambdaS117S1200000_36.s0);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            TopOnlineFolderLogic.setFoldText$default((TopOnlineFolderLogic) aLambdaS117S1200000_36.l2, str, null, 2, null);
            Function1 function1 = (Function1) aLambdaS117S1200000_36.l1;
            if (function1 != null) {
                function1.invoke(str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS117S1200000_36 aLambdaS117S1200000_36, Object obj) throws JSONException {
        String str;
        ServerRoom serverRoom;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        QmiHandler.removeCallbacks2(((AvCallViewDelegate) aLambdaS117S1200000_36.l2).LJJJJIZL(), (Runnable) aLambdaS117S1200000_36.l1);
        Dialog dialog = ((AvCallViewDelegate) aLambdaS117S1200000_36.l2).H1;
        if (dialog != null) {
            dialog.dismiss();
        }
        if (zBooleanValue) {
            AvCallPanelContainer avCallPanelContainer = ((AvCallViewDelegate) aLambdaS117S1200000_36.l2).A;
            String roomId = null;
            if (avCallPanelContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                avCallPanelContainer = null;
            }
            avCallPanelContainer.getClass();
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallPanelContainer", "showEffectSwitchBubble. ", 1);
            TimonTransmit.android_view_View_postDelayed(avCallPanelContainer.LJIIL(), new RunnableC1811350x7y(avCallPanelContainer), 500L);
            String str2 = C1817500xHt.LIZ;
            XrRoomInfo xrRoomInfo = ((AvCallViewDelegate) aLambdaS117S1200000_36.l2).e;
            if (xrRoomInfo != null && xrRoomInfo.LJJIIZI()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            XrRoomInfo xrRoomInfo2 = ((AvCallViewDelegate) aLambdaS117S1200000_36.l2).e;
            if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null) {
                roomId = serverRoom.getRoomId();
            }
            C1817500xHt.LJIJJLI(aLambdaS117S1200000_36.s0, "", roomId, str, ProfileManager.VERSION, null, "personal", "self", 576);
        } else {
            XrToast.LIZLLL(XrToast.a, ((AvCallViewDelegate) aLambdaS117S1200000_36.l2).c, R.string.__res_0x7f11b9ec, ToastType.TYPE_NORMAL, null, 8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS117S1200000_36 aLambdaS117S1200000_36, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("panel_type", "slide_bar");
        creativeMobEvent.appendParam("shoot_way", ((EditSlideEffectMobHelper) aLambdaS117S1200000_36.l2).a.shootWay());
        creativeMobEvent.appendParam("content_type", ((EditSlideEffectMobHelper) aLambdaS117S1200000_36.l2).a.contentType());
        creativeMobEvent.appendParam("creation_id", ((EditSlideEffectMobHelper) aLambdaS117S1200000_36.l2).a.LIZLLL());
        creativeMobEvent.appendParam("enter_method", aLambdaS117S1200000_36.s0);
        creativeMobEvent.appendParam("is_minimalism", Intrinsics.areEqual(((EditSlideEffectMobHelper) aLambdaS117S1200000_36.l2).a.LJIIIZ(), Boolean.TRUE) ? 1 : 0);
        creativeMobEvent.appendParam("content_source", ((EditSlideEffectMobHelper) aLambdaS117S1200000_36.l2).a.LIZIZ());
        Boolean bool = (Boolean) aLambdaS117S1200000_36.l1;
        if (bool != null) {
            if (bool.booleanValue()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            creativeMobEvent.appendParam("is_show_chosen", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS117S1200000_36 aLambdaS117S1200000_36, Object obj) {
        Map<String, String> linkedHashMap;
        Map<String, String> ext;
        UpsertSettingsExtResponse upsertSettingsExtResponse = (UpsertSettingsExtResponse) obj;
        ConversationSettingInfo settingInfo = ((Conversation) aLambdaS117S1200000_36.l1).getSettingInfo();
        if (settingInfo == null || (ext = settingInfo.getExt()) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(ext)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        List list = (List) aLambdaS117S1200000_36.l2;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                C1858430yLu c1858430yLu = (C1858430yLu) obj2;
                if (c1858430yLu.LIZ() != null && c1858430yLu.LIZIZ() != null && !CollectionsKt___CollectionsKt.contains(upsertSettingsExtResponse.LJJLIIIJLJLI(), c1858430yLu.LIZ())) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1858430yLu c1858430yLu2 = (C1858430yLu) it.next();
                linkedHashMap.put(c1858430yLu2.LIZ(), c1858430yLu2.LIZIZ());
            }
        }
        ConversationSettingInfo settingInfo2 = ((Conversation) aLambdaS117S1200000_36.l1).getSettingInfo();
        if (settingInfo2 != null) {
            settingInfo2.setExt(linkedHashMap);
        }
        C1754620veT.LIZ(aLambdaS117S1200000_36.s0).LJJI(aLambdaS117S1200000_36.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S1200000_36(String str, C1824700xTV c1824700xTV, InterfaceC1817040xH9 interfaceC1817040xH9, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1824700xTV;
        this.l2 = interfaceC1817040xH9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS117S1200000_36(Conversation conversation, Conversation conversation2, List<C1858430yLu> list, String str) {
        super(1);
        this.$t = str;
        this.l1 = conversation;
        this.l2 = conversation2;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S1200000_36(AvCallViewDelegate avCallViewDelegate, Runnable runnable, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = avCallViewDelegate;
        this.l1 = runnable;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S1200000_36(RecommendFriendsInfo recommendFriendsInfo, C1850490y96 c1850490y96, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = recommendFriendsInfo;
        this.l2 = c1850490y96;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S1200000_36(ADVEditorEffectPanelMobHelper aDVEditorEffectPanelMobHelper, String str, Effect effect, int i) {
        super(1);
        this.$t = i;
        this.l2 = aDVEditorEffectPanelMobHelper;
        this.s0 = str;
        this.l1 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS117S1200000_36(TopOnlineFolderLogic topOnlineFolderLogic, TopOnlineFolderLogic topOnlineFolderLogic2, String str, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = topOnlineFolderLogic;
        this.s0 = topOnlineFolderLogic2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S1200000_36(EditSlideEffectMobHelper editSlideEffectMobHelper, String str, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.l2 = editSlideEffectMobHelper;
        this.s0 = str;
        this.l1 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS117S1200000_36(CancellableContinuation cancellableContinuation, CancellableContinuation<? super SharePanelInviteAction> cancellableContinuation2, String str, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = cancellableContinuation;
        this.s0 = cancellableContinuation2;
        this.l2 = str;
    }
}
