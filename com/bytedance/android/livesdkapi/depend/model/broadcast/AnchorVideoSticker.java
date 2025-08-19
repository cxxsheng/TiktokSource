package com.bytedance.android.livesdkapi.depend.model.broadcast;

import X.C0AEX;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.anchor.VideoSticker")
/* loaded from: classes51.dex */
public final class AnchorVideoSticker implements InterfaceC2508409lX {
    public static final C0AEX Companion = new C0AEX();
    public static final InterfaceC21248117ym<AnchorVideoSticker> META;
    public static final InterfaceC21252217zR meta_biz_data;
    public static final InterfaceC21252217zR meta_icon_url;
    public static final InterfaceC21252217zR meta_meta_data;
    public static final InterfaceC21252217zR meta_sticker_id;
    public static final InterfaceC21252217zR meta_sticker_type_id;
    public static final InterfaceC21252217zR meta_title;

    @SerializedName("biz_data")
    public String _bizData;

    @SerializedName("icon_url")
    public String _iconUrl;

    @SerializedName("meta_data")
    public String _metaData;

    @SerializedName("sticker_id")
    public String _stickerId;

    @SerializedName("sticker_type_id")
    public Long _stickerTypeId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String _title;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorVideoSticker(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getBizData() {
        return this._bizData;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getIconUrl() {
        return this._iconUrl;
    }

    public final String getMetaData() {
        return this._metaData;
    }

    public final String getStickerId() {
        return this._stickerId;
    }

    public final Long getStickerTypeId() {
        return this._stickerTypeId;
    }

    public final String getTitle() {
        return this._title;
    }

    public final String get_bizData() {
        return this._bizData;
    }

    public final String get_iconUrl() {
        return this._iconUrl;
    }

    public final String get_metaData() {
        return this._metaData;
    }

    public final String get_stickerId() {
        return this._stickerId;
    }

    public final Long get_stickerTypeId() {
        return this._stickerTypeId;
    }

    public final String get_title() {
        return this._title;
    }

    public final void setBizData(String str) {
        this._bizData = str;
    }

    public final void setIconUrl(String str) {
        this._iconUrl = str;
    }

    public final void setMetaData(String str) {
        this._metaData = str;
    }

    public final void setStickerId(String str) {
        this._stickerId = str;
    }

    public final void setStickerTypeId(Long l) {
        this._stickerTypeId = l;
    }

    public final void setTitle(String str) {
        this._title = str;
    }

    public final void set_bizData(String str) {
        this._bizData = str;
    }

    public final void set_iconUrl(String str) {
        this._iconUrl = str;
    }

    public final void set_metaData(String str) {
        this._metaData = str;
    }

    public final void set_stickerId(String str) {
        this._stickerId = str;
    }

    public final void set_stickerTypeId(Long l) {
        this._stickerTypeId = l;
    }

    public final void set_title(String str) {
        this._title = str;
    }

    public AnchorVideoSticker() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("sticker_type_id", 1, C260330A2a.LIZJ, null);
        meta_sticker_type_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("sticker_id", 2, c260390A2g, null);
        meta_sticker_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("icon_url", 3, c260390A2g, null);
        meta_icon_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_TITLE, 5, c260390A2g, null);
        meta_title = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("biz_data", 6, c260390A2g, null);
        meta_biz_data = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("meta_data", 9, c260390A2g, null);
        meta_meta_data = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk6, c21247917yk4, c21247917yk5, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorVideoSticker.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.anchor.VideoSticker");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(AnchorVideoSticker.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
