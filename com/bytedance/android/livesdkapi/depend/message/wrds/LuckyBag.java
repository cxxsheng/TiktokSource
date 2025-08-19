package com.bytedance.android.livesdkapi.depend.message.wrds;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C263620AEr;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.im.PreviewPromotionSyncData.LuckyBag")
/* loaded from: classes51.dex */
public final class LuckyBag implements InterfaceC2508409lX {
    public static final C263620AEr Companion = new C263620AEr();
    public static final InterfaceC21248117ym<LuckyBag> META;
    public static final InterfaceC21252217zR meta_draw_at;
    public static final InterfaceC21252217zR meta_lottery_id;
    public static final InterfaceC21252217zR meta_start_at;

    @SerializedName("draw_at")
    public Long _drawAt;

    @SerializedName("lottery_id")
    public Long _lotteryId;

    @SerializedName("start_at")
    public Long _startAt;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Long getDrawAt() {
        return this._drawAt;
    }

    public final Long getLotteryId() {
        return this._lotteryId;
    }

    public final Long getStartAt() {
        return this._startAt;
    }

    public final Long get_drawAt() {
        return this._drawAt;
    }

    public final Long get_lotteryId() {
        return this._lotteryId;
    }

    public final Long get_startAt() {
        return this._startAt;
    }

    public final void setDrawAt(Long l) {
        this._drawAt = l;
    }

    public final void setLotteryId(Long l) {
        this._lotteryId = l;
    }

    public final void setStartAt(Long l) {
        this._startAt = l;
    }

    public final void set_drawAt(Long l) {
        this._drawAt = l;
    }

    public final void set_lotteryId(Long l) {
        this._lotteryId = l;
    }

    public final void set_startAt(Long l) {
        this._startAt = l;
    }

    public LuckyBag() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._lotteryId = 0L;
        this._startAt = 0L;
        this._drawAt = 0L;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("lottery_id", 1, c0a2z, null);
        meta_lottery_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("start_at", 2, c0a2z, null);
        meta_start_at = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("draw_at", 3, c0a2z, null);
        meta_draw_at = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LuckyBag.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PreviewPromotionSyncData.LuckyBag");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(LuckyBag.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LuckyBag(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._lotteryId = 0L;
        this._startAt = 0L;
        this._drawAt = 0L;
        getDataNode().initWith(reader, META);
    }
}
