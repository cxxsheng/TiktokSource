package kotlin.jvm.internal;

import X.C12MR;
import X.C1707790uQw;
import X.C1707820uQz;
import X.C1707830uR0;
import X.C1711350uWg;
import X.InterfaceC1162204Zt;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerDescriptionCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerDescriptionState;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatSwitchChatModeLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatMonitorData;
import com.ss.android.ugc.aweme.im.format.model.FormatChatMode;
import com.ss.android.ugc.aweme.im.format.model.SwitchSource;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ALambdaS19S0410000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S0410000_34 aLambdaS19S0410000_34, Object obj) {
        String signature;
        StrangerDescriptionState setState = (StrangerDescriptionState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        IMUser iMUser = (IMUser) aLambdaS19S0410000_34.l0;
        if (iMUser != null) {
            signature = iMUser.getSignature();
        } else {
            signature = null;
        }
        return setState.copy(signature, ((StrangerDescriptionCellLogic) aLambdaS19S0410000_34.l3).getImUserStatus((IMUser) aLambdaS19S0410000_34.l0), ((StrangerDescriptionCellLogic) aLambdaS19S0410000_34.l3).getTagInfo((IMUser) aLambdaS19S0410000_34.l0, aLambdaS19S0410000_34.z4), (Drawable) aLambdaS19S0410000_34.l1, Integer.valueOf(((Ref.IntRef) aLambdaS19S0410000_34.l2).element));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS19S0410000_34 r7, java.lang.Object r8) {
        /*
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r2 = r8.booleanValue()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkShowChatCallEntrance result: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "RtcChatCallHelper"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0, r1)
            if (r2 == 0) goto L81
            java.lang.Object r0 = r7.l3
            com.bytedance.im.core.model.Member r0 = (com.bytedance.im.core.model.Member) r0
            long r2 = r0.getUid()
            boolean r0 = X.C1299250jo0.LIZ()
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r7.l1
            com.bytedance.im.core.model.Conversation r0 = (com.bytedance.im.core.model.Conversation) r0
            boolean r0 = r0.isGroupChat()
            if (r0 != 0) goto L7f
            com.ss.android.ugc.aweme.im.internal.IAccessService r0 = X.C1754270vdu.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getProxy()
            r5 = 1
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.im.service.IIMXRtcProxy r4 = r0.getXrtcProxy()
            if (r4 == 0) goto L7f
            java.lang.Object r0 = r7.l1
            com.bytedance.im.core.model.Conversation r0 = (com.bytedance.im.core.model.Conversation) r0
            java.lang.String r1 = r0.getConversationId()
            java.lang.String r0 = "getConversationId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Long r1 = kotlin.text.StringsKt.toLongOrNull(r1)
            java.lang.String r0 = "BulletMsgBlockStatusManager"
            boolean r0 = r4.LJIJ(r2, r1, r0)
            if (r0 != r5) goto L7f
            r6 = 1
        L60:
            com.ss.android.ugc.aweme.im.internal.ILegacyService r1 = X.C1754270vdu.LJFF()
            java.lang.Object r2 = r7.l0
            android.content.Context r2 = (android.content.Context) r2
            android.app.Activity r2 = (android.app.Activity) r2
            java.lang.Object r3 = r7.l2
            com.ss.android.ugc.aweme.im.service.model.IMUser r3 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r3
            java.lang.Object r0 = r7.l1
            com.bytedance.im.core.model.Conversation r0 = (com.bytedance.im.core.model.Conversation) r0
            boolean r4 = r0.isStranger()
            boolean r5 = r7.z4
            r7 = 1
            r1.LJJIIZI(r2, r3, r4, r5, r6, r7)
        L7c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7f:
            r6 = 0
            goto L60
        L81:
            com.ss.android.ugc.aweme.im.internal.ILegacyService r1 = X.C1754270vdu.LJFF()
            java.lang.Object r2 = r7.l0
            android.content.Context r2 = (android.content.Context) r2
            android.app.Activity r2 = (android.app.Activity) r2
            java.lang.Object r3 = r7.l2
            com.ss.android.ugc.aweme.im.service.model.IMUser r3 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r3
            java.lang.Object r0 = r7.l1
            com.bytedance.im.core.model.Conversation r0 = (com.bytedance.im.core.model.Conversation) r0
            boolean r4 = r0.isStranger()
            boolean r5 = r7.z4
            r6 = 0
            r7 = 1
            r1.LJJIIZI(r2, r3, r4, r5, r6, r7)
            goto L7c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS19S0410000_34.invoke$0(kotlin.jvm.internal.ALambdaS19S0410000_34, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS19S0410000_34 aLambdaS19S0410000_34, Object obj) {
        InterfaceC1162204Zt<FormatChatMode> interfaceC1162204ZtEl1;
        C1707790uQw c1707790uQw = C1707790uQw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((FormatSwitchChatModeLogic) aLambdaS19S0410000_34.l3);
        sb.append(" api switch to ");
        sb.append(((FormatChatMode) aLambdaS19S0410000_34.l2).name());
        sb.append(" source");
        sb.append((SwitchSource) aLambdaS19S0410000_34.l1);
        sb.append(" return 0");
        c1707790uQw.LIZ(StringBuilderCache.release(sb));
        ((FormatSwitchChatModeLogic) aLambdaS19S0410000_34.l3).getClass();
        FormatSwitchChatModeLogic formatSwitchChatModeLogic = (FormatSwitchChatModeLogic) aLambdaS19S0410000_34.l3;
        String str = ((C12MR) obj).logId;
        FormatChatMode formatChatMode = (FormatChatMode) aLambdaS19S0410000_34.l2;
        SwitchSource switchSource = (SwitchSource) aLambdaS19S0410000_34.l1;
        formatSwitchChatModeLogic.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("to_mode", formatChatMode.name());
            jSONObject.put("logid", str);
            jSONObject.put("request_source", switchSource.getType());
            ILiveOuterService iLiveOuterService = C1707820uQz.LIZ;
            C1707820uQz.LJII(FormatMonitorData.SwitchMode, new C1707830uR0((String) null, jSONObject, 6));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.ch.sin.log1.for57", "moapisu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (!aLambdaS19S0410000_34.z4) {
            C1711350uWg c1711350uWg = (C1711350uWg) aLambdaS19S0410000_34.l0;
            if (c1711350uWg != null && (interfaceC1162204ZtEl1 = c1711350uWg.el1()) != null) {
                interfaceC1162204ZtEl1.setValue((FormatChatMode) aLambdaS19S0410000_34.l2);
            }
            HashMap map = new HashMap();
            map.put("to_status", "open");
            FormatSwitchChatModeLogic formatSwitchChatModeLogic2 = (FormatSwitchChatModeLogic) aLambdaS19S0410000_34.l3;
            FormatLoggerServiceLogic formatLoggerServiceLogic = (FormatLoggerServiceLogic) formatSwitchChatModeLogic2.e.getValue(formatSwitchChatModeLogic2, FormatSwitchChatModeLogic.g[1]);
            if (formatLoggerServiceLogic != null) {
                formatLoggerServiceLogic.LJIJ("format_switch_voice_audition", map);
            }
            ((FormatSwitchChatModeLogic) aLambdaS19S0410000_34.l3).c.postValue((FormatChatMode) aLambdaS19S0410000_34.l2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0410000_34(IMUser iMUser, StrangerDescriptionCellLogic strangerDescriptionCellLogic, boolean z, Drawable drawable, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = iMUser;
        this.l3 = strangerDescriptionCellLogic;
        this.z4 = z;
        this.l1 = drawable;
        this.l2 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0410000_34(FormatSwitchChatModeLogic formatSwitchChatModeLogic, FormatChatMode formatChatMode, SwitchSource switchSource, boolean z, C1711350uWg c1711350uWg, int i) {
        super(1);
        this.$t = i;
        this.l3 = formatSwitchChatModeLogic;
        this.l2 = formatChatMode;
        this.l1 = switchSource;
        this.z4 = z;
        this.l0 = c1711350uWg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0410000_34(Member member, Conversation conversation, Context context, IMUser iMUser, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l3 = member;
        this.l1 = conversation;
        this.l0 = context;
        this.l2 = iMUser;
        this.z4 = z;
    }
}
