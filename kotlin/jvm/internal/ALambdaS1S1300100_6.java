package kotlin.jvm.internal;

import X.C12M5;
import X.C309430Bxq;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.linksecurity.CheckAudienceLinkersResponse;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractWidget;
import com.bytedance.android.live.livepkaudience.linksecurity.LinkSecurityApi;
import com.bytedance.android.live.livepkaudience.linksecurity.LinkSecurityManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ALambdaS1S1300100_6 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1300100_6 aLambdaS1S1300100_6, Object obj) throws JSONException {
        Object next;
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int iLJ = C309430Bxq.LJ();
        long j = aLambdaS1S1300100_6.j4;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIIJ(iLJ, 1, 4, j, c12m5);
        List<ITalkRoomDynamicEmojiFlex> emojiList = ((ITalkRoomEmojiListResponse) c12m5.LIZJ).getEmojiList();
        Intrinsics.checkNotNullExpressionValue(emojiList, "getEmojiList(...)");
        Iterator<T> it = emojiList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((ITalkRoomDynamicEmojiFlex) next).getEmojiCategory() == 4) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex = (ITalkRoomDynamicEmojiFlex) next;
        if (iTalkRoomDynamicEmojiFlex != null) {
            QuickInteractWidget quickInteractWidget = (QuickInteractWidget) aLambdaS1S1300100_6.l3;
            QuickInteractTask quickInteractTask = (QuickInteractTask) aLambdaS1S1300100_6.l2;
            String str = aLambdaS1S1300100_6.s0;
            Function1 function1 = (Function1) aLambdaS1S1300100_6.l1;
            long emojiId = iTalkRoomDynamicEmojiFlex.getEmojiId();
            QuickInteractWidget.e = emojiId;
            quickInteractWidget.l3(emojiId, quickInteractTask.LIZLLL, str, function1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1300100_6 aLambdaS1S1300100_6, Object obj) {
        CheckAudienceLinkersResponse checkAudienceLinkersResponse;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null && (checkAudienceLinkersResponse = (CheckAudienceLinkersResponse) c12m5.LIZJ) != null) {
            long j = aLambdaS1S1300100_6.j4;
            String str = aLambdaS1S1300100_6.s0;
            LinkSecurityApi.VideoCaptureType videoCaptureType = (LinkSecurityApi.VideoCaptureType) aLambdaS1S1300100_6.l3;
            LinkSecurityApi.AudioCaptureType audioCaptureType = (LinkSecurityApi.AudioCaptureType) aLambdaS1S1300100_6.l1;
            LinkSecurityApi.FilterReasonID filterReasonID = (LinkSecurityApi.FilterReasonID) aLambdaS1S1300100_6.l2;
            if (checkAudienceLinkersResponse.getSleepSecond() > 1) {
                LinkSecurityManager.LIZ = checkAudienceLinkersResponse.getSleepSecond();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startCheckAudienceLinkers roomId = ");
            sb.append(j);
            sb.append(", selfUserId = ");
            sb.append(str);
            sb.append(", action = ");
            sb.append(checkAudienceLinkersResponse.getAction());
            sb.append(", videoCaptureType = ");
            sb.append(videoCaptureType);
            sb.append(", audioCaptureType = ");
            sb.append(audioCaptureType);
            sb.append(", filterReasonId = ");
            sb.append(filterReasonID);
            ALogger.e("LinkSecurityManager", StringBuilderCache.release(sb));
            if (checkAudienceLinkersResponse.getAction() != LinkSecurityManager.CheckAudienceLinkersAction.CheckAudienceLinkersAction_Silence.ordinal()) {
                checkAudienceLinkersResponse.getAction();
                LinkSecurityManager.CheckAudienceLinkersAction.CheckAudienceLinkersAction_UnSilence.ordinal();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1300100_6(long j, String str, LinkSecurityApi.VideoCaptureType videoCaptureType, LinkSecurityApi.AudioCaptureType audioCaptureType, LinkSecurityApi.FilterReasonID filterReasonID, int i) {
        super(1);
        this.$t = i;
        this.j4 = j;
        this.s0 = str;
        this.l3 = videoCaptureType;
        this.l1 = audioCaptureType;
        this.l2 = filterReasonID;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS1S1300100_6) (LINE:100925443) kotlin.jvm.internal.ALambdaS1S1300100_6.j4 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS1S1300100_6) (LINE:100925445) kotlin.jvm.internal.ALambdaS1S1300100_6.l3 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS1S1300100_6, kotlin.jvm.internal.Lambda] */
    public ALambdaS1S1300100_6(long j, long j2, QuickInteractWidget quickInteractWidget, QuickInteractTask quickInteractTask, String str, Function1<? super Integer, Unit> function1) {
        long j3;
        Object obj;
        lambda.$t = function1;
        lambda.j4 = j3;
        lambda.l3 = obj;
        lambda.l2 = quickInteractWidget;
        lambda.s0 = quickInteractTask;
        lambda.l1 = str;
        ?? lambda = new Lambda(1);
    }
}
