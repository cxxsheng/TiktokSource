package kotlin.jvm.internal;

import X.InterfaceC1379550ltW;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.sticker.CustomStickerList;
import com.ss.android.ugc.aweme.sticker.CustomStickerWrapper;
import com.ss.android.ugc.aweme.sticker.IMStickerList;
import com.ss.android.ugc.aweme.sticker.IMStickerListResponse;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelMobComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS1S0210100_9 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0210100_9 aLambdaS1S0210100_9, Object obj) {
        Object objValueOf;
        ArrayList<CustomStickerWrapper> stickerList;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", "favorite_tab");
        creativeMobEvent.appendParam("shoot_way", ((StickerPanelMobComponent) aLambdaS1S0210100_9.l1).getDataProvider().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("type", aLambdaS1S0210100_9.z2 ? 1 : 0);
        creativeMobEvent.appendParam("local_time_ms", aLambdaS1S0210100_9.j3);
        if (aLambdaS1S0210100_9.z2) {
            creativeMobEvent.appendParam("emoji_type_cnt", 0);
            CustomStickerList customStickerList = (CustomStickerList) aLambdaS1S0210100_9.l0;
            if (customStickerList != null && (stickerList = customStickerList.getStickerList()) != null) {
                objValueOf = Integer.valueOf(stickerList.size());
            } else {
                objValueOf = null;
            }
            creativeMobEvent.appendParam("emoji_all_cnt", objValueOf);
            creativeMobEvent.appendParam("emoji_single_favorite_cnt", objValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S0210100_9 aLambdaS1S0210100_9, Object obj) {
        Object objValueOf;
        ArrayList<CustomStickerWrapper> stickerList;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", "favorite_tab");
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC1379550ltW) aLambdaS1S0210100_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("type", aLambdaS1S0210100_9.z2 ? 1 : 0);
        creativeMobEvent.appendParam("local_time_ms", aLambdaS1S0210100_9.j3);
        if (aLambdaS1S0210100_9.z2) {
            creativeMobEvent.appendParam("emoji_type_cnt", 0);
            CustomStickerList customStickerList = (CustomStickerList) aLambdaS1S0210100_9.l1;
            if (customStickerList != null && (stickerList = customStickerList.getStickerList()) != null) {
                objValueOf = Integer.valueOf(stickerList.size());
            } else {
                objValueOf = null;
            }
            creativeMobEvent.appendParam("emoji_all_cnt", objValueOf);
            creativeMobEvent.appendParam("emoji_single_favorite_cnt", objValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0210100_9 aLambdaS1S0210100_9, Object obj) {
        int size;
        int i;
        List<IMStickerList> data;
        int size2;
        ArrayList<CustomStickerWrapper> stickerList;
        List<IMStickerList> data2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", "im_emoji_tab");
        creativeMobEvent.appendParam("shoot_way", ((StickerPanelMobComponent) aLambdaS1S0210100_9.l1).getDataProvider().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("type", aLambdaS1S0210100_9.z2 ? 1 : 0);
        creativeMobEvent.appendParam("local_time_ms", aLambdaS1S0210100_9.j3);
        if (aLambdaS1S0210100_9.z2) {
            IMStickerListResponse iMStickerListResponse = (IMStickerListResponse) aLambdaS1S0210100_9.l0;
            if (iMStickerListResponse != null && (data2 = iMStickerListResponse.getData()) != null) {
                size = data2.size();
            } else {
                size = 0;
            }
            creativeMobEvent.appendParam("emoji_type_cnt", size);
            IMStickerListResponse iMStickerListResponse2 = (IMStickerListResponse) aLambdaS1S0210100_9.l0;
            if (iMStickerListResponse2 != null && (data = iMStickerListResponse2.getData()) != null) {
                Iterator<T> it = data.iterator();
                i = 0;
                while (it.hasNext()) {
                    CustomStickerList data3 = ((IMStickerList) it.next()).getData();
                    if (data3 != null && (stickerList = data3.getStickerList()) != null) {
                        size2 = stickerList.size();
                    } else {
                        size2 = 0;
                    }
                    i += size2;
                }
            } else {
                i = 0;
            }
            creativeMobEvent.appendParam("emoji_all_cnt", i);
            creativeMobEvent.appendParam("emoji_single_favorite_cnt", 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S0210100_9 aLambdaS1S0210100_9, Object obj) {
        int size;
        int i;
        List<IMStickerList> data;
        int size2;
        ArrayList<CustomStickerWrapper> stickerList;
        List<IMStickerList> data2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", "im_emoji_tab");
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC1379550ltW) aLambdaS1S0210100_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("type", aLambdaS1S0210100_9.z2 ? 1 : 0);
        creativeMobEvent.appendParam("local_time_ms", aLambdaS1S0210100_9.j3);
        if (aLambdaS1S0210100_9.z2) {
            IMStickerListResponse iMStickerListResponse = (IMStickerListResponse) aLambdaS1S0210100_9.l1;
            if (iMStickerListResponse != null && (data2 = iMStickerListResponse.getData()) != null) {
                size = data2.size();
            } else {
                size = 0;
            }
            creativeMobEvent.appendParam("emoji_type_cnt", size);
            IMStickerListResponse iMStickerListResponse2 = (IMStickerListResponse) aLambdaS1S0210100_9.l1;
            if (iMStickerListResponse2 != null && (data = iMStickerListResponse2.getData()) != null) {
                Iterator<T> it = data.iterator();
                i = 0;
                while (it.hasNext()) {
                    CustomStickerList data3 = ((IMStickerList) it.next()).getData();
                    if (data3 != null && (stickerList = data3.getStickerList()) != null) {
                        size2 = stickerList.size();
                    } else {
                        size2 = 0;
                    }
                    i += size2;
                }
            } else {
                i = 0;
            }
            creativeMobEvent.appendParam("emoji_all_cnt", i);
            creativeMobEvent.appendParam("emoji_single_favorite_cnt", 0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0210100_9(InterfaceC1379550ltW interfaceC1379550ltW, boolean z, long j, IMStickerListResponse iMStickerListResponse, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1379550ltW;
        this.z2 = z;
        this.j3 = j;
        this.l1 = iMStickerListResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0210100_9(StickerPanelMobComponent stickerPanelMobComponent, boolean z, long j, CustomStickerList customStickerList, int i) {
        super(1);
        this.$t = i;
        this.l1 = stickerPanelMobComponent;
        this.z2 = z;
        this.j3 = j;
        this.l0 = customStickerList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0210100_9(InterfaceC1379550ltW interfaceC1379550ltW, boolean z, long j, CustomStickerList customStickerList, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1379550ltW;
        this.z2 = z;
        this.j3 = j;
        this.l1 = customStickerList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0210100_9(StickerPanelMobComponent stickerPanelMobComponent, boolean z, long j, IMStickerListResponse iMStickerListResponse, int i) {
        super(1);
        this.$t = i;
        this.l1 = stickerPanelMobComponent;
        this.z2 = z;
        this.j3 = j;
        this.l0 = iMStickerListResponse;
    }
}
