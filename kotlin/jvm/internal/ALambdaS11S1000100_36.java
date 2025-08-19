package kotlin.jvm.internal;

import X.C1814670xDK;
import X.C1821260xNx;
import X.C1822620xQ9;
import X.C1855030yGQ;
import X.C1855070yGU;
import com.bytedance.android.xr.business.chat.presenter.XrChatMsgPresenter;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xrsdk.api.model.XrChatMsgType;
import com.bytedance.android.xrsdk.api.model.XrTextContent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ALambdaS11S1000100_36 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S1000100_36 aLambdaS11S1000100_36, Object obj) {
        final C1814670xDK c1814670xDK = (C1814670xDK) obj;
        XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
        if (xrRoomInfo != null) {
            xrRoomInfo.LJJIJLIJ = c1814670xDK;
        }
        final long j = aLambdaS11S1000100_36.j1;
        final String str = aLambdaS11S1000100_36.s0;
        C1822620xQ9.LIZLLL(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager$handleScreenUserChangeEvent$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String str2;
                XrRoomInfo xrRoomInfo2 = XrFeedShareSceneManager.b;
                if (xrRoomInfo2 != null) {
                    Intrinsics.checkNotNull(xrRoomInfo2, "null cannot be cast to non-null type com.bytedance.android.xr.group.room.XrRoomInfo");
                    XrChatMsgPresenter xrChatMsgPresenterLJIIL = xrRoomInfo2.LJIIL();
                    Long lValueOf = Long.valueOf(j);
                    String str3 = str;
                    int value = XrChatMsgType.TEXT.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    C1814670xDK c1814670xDK2 = c1814670xDK;
                    if (c1814670xDK2 != null) {
                        str2 = c1814670xDK2.LIZLLL;
                    } else {
                        str2 = null;
                    }
                    sb.append(str2);
                    sb.append("开始播放视频");
                    xrChatMsgPresenterLJIIL.LIZ(new C1821260xNx(lValueOf, str3, null, 0L, value, new XrTextContent(StringBuilderCache.release(sb)), null, 716));
                }
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S1000100_36 aLambdaS11S1000100_36, Object obj) {
        Throwable th = (Throwable) obj;
        C1855070yGU.LIZIZ.LIZIZ().LIZ("group_invite_send", null, new ALambdaS60S0100100_36(aLambdaS11S1000100_36.j1, th, 8), false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send group in_site invite fail, convShortId=");
        sb.append(aLambdaS11S1000100_36.s0);
        sb.append(" error=");
        sb.append(th.getMessage());
        IMLog.e("IncentiveChatService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS11S1000100_36 aLambdaS11S1000100_36, Object obj) {
        Throwable th = (Throwable) obj;
        C1855030yGQ.LIZ.LIZ("group_invite_send", null, new ALambdaS60S0100100_36(aLambdaS11S1000100_36.j1, th, 12), false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send group in_site invite fail, convShortId=");
        sb.append(aLambdaS11S1000100_36.s0);
        sb.append(" error=");
        sb.append(th.getMessage());
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S1000100_36(String str, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S1000100_36(long j, String str, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.s0 = str;
    }
}
