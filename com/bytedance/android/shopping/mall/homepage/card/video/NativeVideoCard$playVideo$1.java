package com.bytedance.android.shopping.mall.homepage.card.video;

import X.C589700Mxp;
import X.C591690N2m;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardData;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class NativeVideoCard$playVideo$1 extends FunctionReferenceImpl implements Function2<String, Map<String, ? extends Object>, Unit> {
    public NativeVideoCard$playVideo$1(Object obj) {
        super(2, obj, NativeVideoCard.class, "onVideoStateChange", "onVideoStateChange(Ljava/lang/String;Ljava/util/Map;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke2(str, map);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, Map<String, ? extends Object> p1) {
        Function0<Unit> function0;
        VideoCardData.Video video;
        String itemId;
        String str;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        NativeVideoCard nativeVideoCard = (NativeVideoCard) this.receiver;
        nativeVideoCard.getClass();
        String str2 = "";
        switch (p0.hashCode()) {
            case -1581427716:
                p0.equals("onProgressChange");
                break;
            case -1433717972:
                if (p0.equals("onCompleted")) {
                    nativeVideoCard.D2();
                    C591690N2m.LJ(nativeVideoCard, "video_window_show_finish");
                    nativeVideoCard.onVideoComplete();
                    break;
                }
                break;
            case -1349867671:
                if (p0.equals("onError")) {
                    nativeVideoCard.D2();
                    Object objLJ = C589700Mxp.LJ("", "message", p1);
                    if ((objLJ instanceof String) && (str = (String) objLJ) != null) {
                        str2 = str;
                    }
                    C591690N2m.LIZJ(nativeVideoCard, 2, -1, str2, 0, 8);
                    break;
                }
                break;
            case -1138330660:
                if (p0.equals("onFirstFrame")) {
                    nativeVideoCard.V0 = System.currentTimeMillis();
                    C591690N2m.LIZJ(nativeVideoCard, 1, 0, null, 0, 14);
                    break;
                }
                break;
            case -1013054029:
                if (p0.equals("onPlay")) {
                    C591690N2m.LJ(nativeVideoCard, "video_window_show_start");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                    linkedHashMap.put("ecom_type", UGCMonitor.TYPE_VIDEO);
                    VideoCardData videoCardData = nativeVideoCard.W;
                    if (videoCardData != null && (video = videoCardData.getVideo()) != null && (itemId = video.getItemId()) != null) {
                        str2 = itemId;
                    }
                    linkedHashMap.put("group_id", str2);
                    C591690N2m.LIZ(linkedHashMap, nativeVideoCard);
                    ToolsKt.LJIJJLI(nativeVideoCard, "ecom_card_auto_play", null, linkedHashMap, null);
                    break;
                }
                break;
            case 1676109405:
                if (p0.equals("onCompleteLoaded") && (function0 = nativeVideoCard.x) != null) {
                    function0.invoke();
                    break;
                }
                break;
        }
    }
}
