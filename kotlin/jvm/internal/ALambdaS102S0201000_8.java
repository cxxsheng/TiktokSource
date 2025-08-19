package kotlin.jvm.internal;

import X.C371930EbM;
import X.C923870a2Y;
import X.C928820aAX;
import X.InterfaceC384360EvP;
import X.InterfaceC384440EvX;
import com.bytedance.kmp.live.bean.LabelInfo;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.bean.feed.RoomFeedData;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.vm.SkyLightOftenWatchViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import com.bytedance.kmp.live.util.LiveKMPWrapperKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes54.dex */
public class ALambdaS102S0201000_8 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS102S0201000_8 aLambdaS102S0201000_8) {
        LiveKMPWrapperKt.LIZ(new ALambdaS102S0201000_8((SkyLightOftenWatchViewModel) aLambdaS102S0201000_8.l1, aLambdaS102S0201000_8.i2, (FeedItem) aLambdaS102S0201000_8.l0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS102S0201000_8 aLambdaS102S0201000_8) {
        InterfaceC384360EvP interfaceC384360EvP;
        String string;
        LabelInfo labelInfo;
        LabelInfo labelInfo2;
        InterfaceC384440EvX interfaceC384440EvX;
        LiveTabSkylightEnvironment liveTabSkylightEnvironment = ((SkyLightOftenWatchViewModel) aLambdaS102S0201000_8.l1).LIZ.LIZIZ;
        if (liveTabSkylightEnvironment != null && (interfaceC384440EvX = liveTabSkylightEnvironment.LIZJ) != null) {
            interfaceC384440EvX.LIZJ(1);
        }
        SkyLightOftenWatchViewModel skyLightOftenWatchViewModel = (SkyLightOftenWatchViewModel) aLambdaS102S0201000_8.l1;
        int i = aLambdaS102S0201000_8.i2;
        FeedItem feedItem = (FeedItem) aLambdaS102S0201000_8.l0;
        skyLightOftenWatchViewModel.getClass();
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        Room room = feedItem.LIZJ;
        if (room != null) {
            HashMap map = new HashMap();
            map.put("module_name", "live_cover");
            map.put("order", String.valueOf(i));
            map.put("anchor_id", String.valueOf(room.LJFF));
            LabelInfo labelInfo3 = room.LJIIIIZZ;
            Long lValueOf = null;
            if (labelInfo3 != null) {
                lValueOf = Long.valueOf(labelInfo3.LIZJ);
            }
            map.put("tag_type", String.valueOf(lValueOf));
            RoomFeedData roomFeedData = room.LJIILJJIL;
            if (roomFeedData != null && (labelInfo2 = roomFeedData.LIZ) != null) {
                Long lValueOf2 = Long.valueOf(labelInfo2.LIZJ);
                if (lValueOf2.longValue() >= 0) {
                    map.put("sub_tag_type", String.valueOf(lValueOf2.longValue()));
                }
            }
            KMPLiveTabMobHelper.LJIIJ("livesdk_tab_module_click", map);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Room room2 = feedItem.LIZJ;
            if (room2 != null) {
                LabelInfo labelInfo4 = room2.LJIIIIZZ;
                if (labelInfo4 != null) {
                    Long lValueOf3 = Long.valueOf(labelInfo4.LIZJ);
                    if (lValueOf3.longValue() >= 0) {
                        linkedHashMap.put("live_tab_skylight_tag_type", String.valueOf(lValueOf3.longValue()));
                    }
                }
                RoomFeedData roomFeedData2 = room2.LJIILJJIL;
                if (roomFeedData2 != null && (labelInfo = roomFeedData2.LIZ) != null) {
                    Long lValueOf4 = Long.valueOf(labelInfo.LIZJ);
                    if (lValueOf4.longValue() >= 0) {
                        linkedHashMap.put("live_tab_skylight_sub_tag_type", String.valueOf(lValueOf4.longValue()));
                    }
                }
                String str = KMPLiveTabMobHelper.LJ;
                if (str.length() > 0) {
                    linkedHashMap.put("sub_tab_unique_label_pre_enter_from", str);
                }
                String str2 = KMPLiveTabMobHelper.LIZLLL;
                if (str2.length() > 0) {
                    linkedHashMap.put("sub_tab_unique_label_pre_enter_from_tag", str2);
                }
                String str3 = KMPLiveTabMobHelper.LIZJ;
                if (str3.length() > 0) {
                    linkedHashMap.put("live_tab_tablive_feed_guide_scene", str3);
                }
            }
            String str4 = feedItem.LIZIZ;
            String strValueOf = String.valueOf(room.LIZ);
            String strValueOf2 = String.valueOf(room.LJFF);
            String str5 = room.LJI;
            if (str5 == null) {
                str5 = "";
            }
            C928820aAX c928820aAX = new C928820aAX(str4, strValueOf, strValueOf2, str5, new C923870a2Y(C371930EbM.LIZ(room), C371930EbM.LIZIZ(room), 4), String.valueOf(room.LJFF), linkedHashMap, 272);
            List<FeedItem> list = skyLightOftenWatchViewModel.LJIIIIZZ.getValue().LIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Room room3 = ((FeedItem) it.next()).LIZJ;
                if (room3 != null && (string = Long.valueOf(room3.LIZ).toString()) != null) {
                    arrayList.add(string);
                }
            }
            c928820aAX.LJ = (String[]) arrayList.toArray(new String[0]);
            LiveTabSkylightEnvironment liveTabSkylightEnvironment2 = skyLightOftenWatchViewModel.LJFF.LIZIZ;
            if (liveTabSkylightEnvironment2 != null && (interfaceC384360EvP = liveTabSkylightEnvironment2.LIZIZ) != null) {
                interfaceC384360EvP.LIZLLL(c928820aAX);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0201000_8(SkyLightOftenWatchViewModel skyLightOftenWatchViewModel, int i, FeedItem feedItem, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = skyLightOftenWatchViewModel;
        this.i2 = i;
        this.l0 = feedItem;
    }
}
