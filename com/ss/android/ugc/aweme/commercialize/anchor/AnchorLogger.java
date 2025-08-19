package com.ss.android.ugc.aweme.commercialize.anchor;

import X.C20846016b1;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes18.dex */
public final class AnchorLogger implements IAnchorLogger {
    public static volatile AnchorLogger LIZ;

    public static AnchorLogger LIZLLL() {
        if (LIZ == null) {
            synchronized (AnchorLogger.class) {
                if (LIZ == null) {
                    LIZ = new AnchorLogger();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorLogger
    public final void LIZIZ() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("request_anchor_list", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.commercialize.anchor.AnchorLogger", "com.ss.android.ugc.aweme.commercialize.anchor.AnchorLogger", "logRequestAnchorList", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorLogger
    public final void LIZJ() {
        List<AnchorPublishStruct> anchorList = C20846016b1.LIZIZ.getAnchorList();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = anchorList.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((AnchorPublishStruct) it.next()).getType()));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("anchor_type", arrayList.toString());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("user_anchor_type", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.anchor.AnchorLogger", "com.ss.android.ugc.aweme.commercialize.anchor.AnchorLogger", "logUserAnchorType", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorLogger
    public final void LIZ(List<AnchorPublishStruct> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((AnchorPublishStruct) it.next()).getType()));
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("anchor_type", arrayList.toString());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_list_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.anchor.AnchorLogger", "com.ss.android.ugc.aweme.commercialize.anchor.AnchorLogger", "logAnchorListSuccess", "(Ljava/util/List;)V", "0");
    }
}
