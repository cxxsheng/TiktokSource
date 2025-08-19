package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2508309lW;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class CameraMatchInfo implements InterfaceC2508409lX {
    public static final C2508309lW Companion = new C2508309lW();
    public static final InterfaceC21248117ym<CameraMatchInfo> META;
    public static final InterfaceC21252217zR meta_content_id;
    public static final InterfaceC21252217zR meta_event_ids;
    public static final InterfaceC21252217zR meta_hide_tab_ids;
    public static final InterfaceC21252217zR meta_match_id;

    @SerializedName("content_id")
    public long _contentId;

    @SerializedName("event_ids")
    public List<Long> _eventId;

    @SerializedName("hide_tab_ids")
    public List<Long> _hideTabIds;

    @SerializedName("match_id")
    public long _matchId;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final long getContentId() {
        return this._contentId;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final List<Long> getEventId() {
        return this._eventId;
    }

    public final List<Long> getHideTabIds() {
        return this._hideTabIds;
    }

    public final long getMatchId() {
        return this._matchId;
    }

    public final long get_contentId() {
        return this._contentId;
    }

    public final List<Long> get_eventId() {
        return this._eventId;
    }

    public final List<Long> get_hideTabIds() {
        return this._hideTabIds;
    }

    public final long get_matchId() {
        return this._matchId;
    }

    public final void setContentId(long j) {
        this._contentId = j;
    }

    public final void setEventId(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this._eventId = list;
    }

    public final void setHideTabIds(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this._hideTabIds = list;
    }

    public final void setMatchId(long j) {
        this._matchId = j;
    }

    public final void set_contentId(long j) {
        this._contentId = j;
    }

    public final void set_eventId(List<Long> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._eventId = value;
    }

    public final void set_hideTabIds(List<Long> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._hideTabIds = value;
    }

    public final void set_matchId(long j) {
        this._matchId = j;
    }

    public CameraMatchInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._eventId = new ArrayList();
        this._hideTabIds = new ArrayList();
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("match_id", 1, c0a2z, null);
        meta_match_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("event_ids", 3, new C1607280rop(c0a2z), null);
        meta_event_ids = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("content_id", 2, c0a2z, null);
        meta_content_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("hide_tab_ids", 4, new C1607280rop(c0a2z), null);
        meta_hide_tab_ids = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CameraMatchInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CameraMatchInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(CameraMatchInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CameraMatchInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._eventId = new ArrayList();
        this._hideTabIds = new ArrayList();
        getDataNode().initWith(reader, META);
    }
}
