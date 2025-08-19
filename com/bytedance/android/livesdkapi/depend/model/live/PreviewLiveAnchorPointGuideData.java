package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C0AFB;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.PreviewExposeData.FeedLiveIdeaGuide")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PreviewLiveAnchorPointGuideData extends FlexModelBase<IPreviewAnchorPointGuideData> implements IPreviewAnchorPointGuideData, InterfaceC2508409lX, C07WH {
    public static final C0AFB Companion = new C0AFB();
    public static final InterfaceC21248117ym<PreviewLiveAnchorPointGuideData> META;
    public static final InterfaceC21252217zR meta_disappear_time_interval;
    public static final InterfaceC21252217zR meta_is_recall;
    public static final InterfaceC21252217zR meta_latest_live_record;
    public static final InterfaceC21252217zR meta_show_time_interval;

    @SerializedName("disappear_time_interval")
    public final Long disappearTimeInterval;

    @SerializedName("is_recall")
    public final Boolean isRecall;

    @SerializedName("latest_live_record")
    public final Long latestLiveRecord;

    @SerializedName("show_time_interval")
    public final Long showTimeInterval;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewLiveAnchorPointGuideData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewAnchorPointGuideData
    public Long getDisappearTimeInterval() {
        return (Long) getDataNode().get(meta_disappear_time_interval, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewAnchorPointGuideData
    public Long getLatestLiveRecord() {
        return (Long) getDataNode().get(meta_latest_live_record, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewAnchorPointGuideData
    public Long getShowTimeInterval() {
        return (Long) getDataNode().get(meta_show_time_interval, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewAnchorPointGuideData
    public Boolean isRecall() {
        return (Boolean) getDataNode().get(meta_is_recall, null);
    }

    public PreviewLiveAnchorPointGuideData() {
        super(IPreviewAnchorPointGuideData.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("is_recall", 1, C260360A2d.LIZJ, null);
        meta_is_recall = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("latest_live_record", 2, c0a2z, null);
        meta_latest_live_record = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("show_time_interval", 3, c0a2z, null);
        meta_show_time_interval = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("disappear_time_interval", 4, c0a2z, null);
        meta_disappear_time_interval = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk4, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreviewLiveAnchorPointGuideData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData.FeedLiveIdeaGuide");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(PreviewLiveAnchorPointGuideData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
