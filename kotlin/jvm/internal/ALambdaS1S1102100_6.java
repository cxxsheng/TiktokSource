package kotlin.jvm.internal;

import X.C0C9D;
import X.C0CB5;
import X.C0CB7;
import X.C12M5;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomAnchorWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.anchor.RealTimeChorusAnchorWidget;
import com.bytedance.android.livesdk.message.model.ReplyType;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ALambdaS1S1102100_6 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public long j4;
    public Object l1;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1102100_6 aLambdaS1S1102100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((C0CB5) aLambdaS1S1102100_6.l1).f1439m = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS1S1102100_6.i2;
        int i2 = aLambdaS1S1102100_6.i3;
        String str = aLambdaS1S1102100_6.s0;
        if (str == null) {
            str = "";
        }
        long j = aLambdaS1S1102100_6.j4;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLLJ(i, i2, 0, str, j, th);
        ExceptionUtils.handleException(((C0CB5) aLambdaS1S1102100_6.l1).context, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S1102100_6 aLambdaS1S1102100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((KtvRoomAnchorWidget) aLambdaS1S1102100_6.l1).V1 = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS1S1102100_6.i2;
        int i2 = aLambdaS1S1102100_6.i3;
        String str = aLambdaS1S1102100_6.s0;
        if (str == null) {
            str = "";
        }
        long j = aLambdaS1S1102100_6.j4;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLLJ(i, i2, 0, str, j, th);
        ExceptionUtils.handleException(((KtvRoomAnchorWidget) aLambdaS1S1102100_6.l1).context, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S1102100_6 aLambdaS1S1102100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((RealTimeChorusAnchorWidget) aLambdaS1S1102100_6.l1).b2 = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS1S1102100_6.i2;
        int i2 = aLambdaS1S1102100_6.i3;
        String str = aLambdaS1S1102100_6.s0;
        if (str == null) {
            str = "";
        }
        long j = aLambdaS1S1102100_6.j4;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLLJ(i, i2, 0, str, j, th);
        ExceptionUtils.handleException(((RealTimeChorusAnchorWidget) aLambdaS1S1102100_6.l1).context, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1102100_6 aLambdaS1S1102100_6, Object obj) throws JSONException {
        IAudienceLinkReplyResult iAudienceLinkReplyResult;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null && (iAudienceLinkReplyResult = (IAudienceLinkReplyResult) c12m5.LIZJ) != null) {
            int i = aLambdaS1S1102100_6.i3;
            GuestLinkManager guestLinkManager = (GuestLinkManager) aLambdaS1S1102100_6.l1;
            String str = aLambdaS1S1102100_6.s0;
            long j = aLambdaS1S1102100_6.j4;
            int i2 = aLambdaS1S1102100_6.i2;
            if (i == ReplyType.Agree.ordinal()) {
                if (TextUtils.isEmpty(iAudienceLinkReplyResult.getLinkMicIdStr())) {
                    guestLinkManager.b.setInteractId(String.valueOf(iAudienceLinkReplyResult.getLinkMicId()));
                } else {
                    guestLinkManager.b.setInteractId(iAudienceLinkReplyResult.getLinkMicIdStr());
                }
                guestLinkManager.b.LIZJ(iAudienceLinkReplyResult.getRtcExtInfo());
                guestLinkManager.b.LJ(iAudienceLinkReplyResult.getConfluenceType());
                if (iAudienceLinkReplyResult.getAnchorLinkMicIdStr() != null) {
                    guestLinkManager.b.LJFF(iAudienceLinkReplyResult.getAnchorLinkMicIdStr());
                }
            }
            C0CB7.LJIJJLI(i, System.currentTimeMillis() - j, str);
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJJJ(str, i, i2, c12m5, j);
            Iterator<C0C9D> it = guestLinkManager.e.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C0C9D next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.e(iAudienceLinkReplyResult, i);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1102100_6(RealTimeChorusAnchorWidget realTimeChorusAnchorWidget, int i, int i2, String str, long j, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = realTimeChorusAnchorWidget;
        this.i2 = i;
        this.i3 = i2;
        this.s0 = str;
        this.j4 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1102100_6(KtvRoomAnchorWidget ktvRoomAnchorWidget, int i, int i2, String str, long j, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = ktvRoomAnchorWidget;
        this.i2 = i;
        this.i3 = i2;
        this.s0 = str;
        this.j4 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1102100_6(C0CB5 c0cb5, int i, int i2, String str, long j, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = c0cb5;
        this.i2 = i;
        this.i3 = i2;
        this.s0 = str;
        this.j4 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1102100_6(int i, GuestLinkManager guestLinkManager, String str, long j, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.i3 = i;
        this.l1 = guestLinkManager;
        this.s0 = str;
        this.j4 = j;
        this.i2 = i2;
    }
}
