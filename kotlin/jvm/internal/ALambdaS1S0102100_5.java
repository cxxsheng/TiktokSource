package kotlin.jvm.internal;

import X.C0AZ6;
import X.C12M5;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse;
import com.bytedance.android.live.liveinteract.voicechat.emoji.panel.InteractEmojiPanelPresenter;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes51.dex */
public class ALambdaS1S0102100_5 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
    public long j3;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0102100_5 aLambdaS1S0102100_5, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS1S0102100_5.i2;
        int i2 = aLambdaS1S0102100_5.i1;
        long j = aLambdaS1S0102100_5.j3;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIIJ(i, 2, i2, j, c12m5);
        C0AZ6 viewInterface = ((InteractEmojiPanelPresenter) aLambdaS1S0102100_5.l0).getViewInterface();
        if (viewInterface != null) {
            FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance((FlexModel) c12m5.LIZJ);
            Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse");
            viewInterface.onGetInteractEmojiListSuccess((ITalkRoomEmojiListResponse) flexOriginInstance);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0102100_5 aLambdaS1S0102100_5, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS1S0102100_5.i2;
        int i2 = aLambdaS1S0102100_5.i1;
        long j = aLambdaS1S0102100_5.j3;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIII(i, 2, i2, j, th);
        C0AZ6 viewInterface = ((InteractEmojiPanelPresenter) aLambdaS1S0102100_5.l0).getViewInterface();
        if (viewInterface != null) {
            Intrinsics.checkNotNull(th);
            viewInterface.onGetInteractEmojiListFailed(th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0102100_5(int i, int i2, long j, InteractEmojiPanelPresenter interactEmojiPanelPresenter, int i3) {
        super(1);
        this.$t = i3;
        this.i2 = i;
        this.i1 = i2;
        this.j3 = j;
        this.l0 = interactEmojiPanelPresenter;
    }
}
