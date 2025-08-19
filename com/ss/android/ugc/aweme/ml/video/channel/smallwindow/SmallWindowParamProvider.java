package com.ss.android.ugc.aweme.ml.video.channel.smallwindow;

import X.C0YXE;
import X.C1686390tsQ;
import X.InterfaceC1685070tqI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SmallWindowParamProvider implements InterfaceC1685070tqI {
    public final Lazy LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC1685070tqI
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1685070tqI
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC1685070tqI
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC1685070tqI
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1685070tqI
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC1685070tqI
    public final Map<String, Object> onReportVideoPlayEvent() {
        return null;
    }

    @Override // X.InterfaceC1685070tqI
    public final Map<String, Object> onReportVideoPlayFinishEvent() {
        return null;
    }

    @Override // X.InterfaceC1685070tqI
    public final Map<String, Object> onReportVideoPlayTimeEvent() {
        QArchLiveData<Boolean> qArchLiveData;
        Boolean value;
        String str;
        QArchLiveData<Boolean> qArchLiveData2;
        QArchLiveData<Boolean> qArchLiveData3;
        QArchLiveData<Boolean> qArchLiveData4;
        QArchLiveData<Long> qArchLiveData5;
        Long value2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0YXE c0yxe = (C0YXE) this.LIZ.getValue();
        if (c0yxe != null && (qArchLiveData5 = c0yxe.l) != null && (value2 = qArchLiveData5.getValue()) != null) {
            linkedHashMap.put("duration", Integer.valueOf((int) (System.currentTimeMillis() - value2.longValue())));
        }
        C1686390tsQ c1686390tsQ = (C1686390tsQ) this.LIZIZ.getValue();
        if (c1686390tsQ != null && (qArchLiveData = c1686390tsQ.h) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
            C1686390tsQ c1686390tsQ2 = (C1686390tsQ) this.LIZIZ.getValue();
            if (c1686390tsQ2 != null && (qArchLiveData4 = c1686390tsQ2.d) != null) {
                value = qArchLiveData4.getValue();
            } else {
                value = null;
            }
            if (Intrinsics.areEqual(value, Boolean.TRUE)) {
                str = "auto_switch_to_page";
            } else {
                str = "switch_to_page";
            }
            linkedHashMap.put("small_window_enter_method", str);
            C1686390tsQ c1686390tsQ3 = (C1686390tsQ) this.LIZIZ.getValue();
            if (c1686390tsQ3 != null && (qArchLiveData3 = c1686390tsQ3.h) != null) {
                qArchLiveData3.setValue(Boolean.FALSE);
            }
            C1686390tsQ c1686390tsQ4 = (C1686390tsQ) this.LIZIZ.getValue();
            if (c1686390tsQ4 != null && (qArchLiveData2 = c1686390tsQ4.d) != null) {
                qArchLiveData2.setValue(null);
            }
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1685070tqI
    public final Map<String, Object> commonParams() {
        Aweme aweme;
        String str;
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData2;
        MLChannelPlayableCardModel value;
        C0YXE c0yxe = (C0YXE) this.LIZ.getValue();
        Boolean value2 = null;
        if (c0yxe != null && (qArchLiveData2 = c0yxe.d) != null && (value = qArchLiveData2.getValue()) != null) {
            aweme = value.a;
        } else {
            aweme = null;
        }
        Map<String, String> mapLJFF = MLVideoCommonMobExtentionsKt.LJFF(aweme, "homepage_mediumvideo");
        C1686390tsQ c1686390tsQ = (C1686390tsQ) this.LIZIZ.getValue();
        if (c1686390tsQ != null && (qArchLiveData = c1686390tsQ.d) != null) {
            value2 = qArchLiveData.getValue();
        }
        Pair[] pairArr = new Pair[15];
        LinkedHashMap linkedHashMap = (LinkedHashMap) mapLJFF;
        pairArr[0] = TuplesKt.to("enter_from", linkedHashMap.get("enter_from"));
        pairArr[1] = TuplesKt.to("enter_method", "feed_auto");
        pairArr[2] = TuplesKt.to("is_medium_video_page", linkedHashMap.get("is_medium_video_page"));
        pairArr[3] = TuplesKt.to("is_small_window", ProfileManager.VERSION);
        if (Intrinsics.areEqual(value2, Boolean.TRUE)) {
            str = "auto_switch_to_page";
        } else {
            str = "switch_to_page";
        }
        pairArr[4] = TuplesKt.to("small_window_enter_method", str);
        pairArr[5] = TuplesKt.to("aweme_type", linkedHashMap.get("aweme_type"));
        pairArr[6] = TuplesKt.to("group_id", linkedHashMap.get("group_id"));
        pairArr[7] = TuplesKt.to("author_id", linkedHashMap.get("author_id"));
        pairArr[8] = TuplesKt.to("action_type", "auto");
        pairArr[9] = TuplesKt.to("data_type", linkedHashMap.get("data_type"));
        pairArr[10] = TuplesKt.to("id", linkedHashMap.get("id"));
        pairArr[11] = TuplesKt.to("recommend_type", linkedHashMap.get("recommend_type"));
        pairArr[12] = TuplesKt.to("item_duration", linkedHashMap.get("item_duration"));
        pairArr[13] = TuplesKt.to("card_type", linkedHashMap.get("card_type"));
        pairArr[14] = TuplesKt.to("item_screen_mode", linkedHashMap.get("item_screen_mode"));
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public SmallWindowParamProvider(QContext qContext) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(qContext, 798));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(qContext, 797));
    }
}
