package kotlin.jvm.internal;

import X.C274780Aj3;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomInteractViewModel;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public class ALambdaS183S1200000_15 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS183S1200000_15 aLambdaS183S1200000_15, Object obj, Object obj2) {
        String str;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        String requestPage = aLambdaS183S1200000_15.s0;
        if (zBooleanValue) {
            str = "click_change";
        } else {
            str = "enter_page";
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        DataCenter dataCenter = ((KtvRoomInteractViewModel) aLambdaS183S1200000_15.l2).e.getDataCenter();
        MusicPanel musicPanel = (MusicPanel) aLambdaS183S1200000_15.l1;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        HashMap map = new HashMap();
        KtvLoggerHelper.LJJIFFI(dataCenter, map);
        if (musicPanel != null) {
            KtvLoggerHelper.LJJIII(musicPanel, map);
        }
        if (requestPage.length() > 0) {
            map.put("source", requestPage);
        }
        map.put("show_type", str);
        if (numValueOf != null) {
            map.put("user_mv_count", String.valueOf(numValueOf.intValue()));
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_mv_page_show", map, IRoom.class, C274780Aj3.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS183S1200000_15 aLambdaS183S1200000_15, Object obj, Object obj2) {
        String str;
        String vid = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(vid, "vid");
        String requestPage = aLambdaS183S1200000_15.s0;
        if (zBooleanValue) {
            str = "recommend";
        } else {
            str = "user";
        }
        DataCenter dataCenter = ((KtvRoomInteractViewModel) aLambdaS183S1200000_15.l2).e.getDataCenter();
        MusicPanel musicPanel = (MusicPanel) aLambdaS183S1200000_15.l1;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        HashMap map = new HashMap();
        KtvLoggerHelper.LJJIFFI(dataCenter, map);
        if (musicPanel != null) {
            KtvLoggerHelper.LJJIII(musicPanel, map);
        }
        if (requestPage.length() > 0) {
            map.put("source", requestPage);
        }
        map.put("mv_type", str);
        map.put("mv_id", vid);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_mv_preview", map, IRoom.class, C274780Aj3.class);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1200000_15(String str, KtvRoomInteractViewModel ktvRoomInteractViewModel, MusicPanel musicPanel, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l2 = ktvRoomInteractViewModel;
        this.l1 = musicPanel;
    }
}
