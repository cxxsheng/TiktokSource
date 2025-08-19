package com.bytedance.android.livesdk.message.model;

import X.AbstractC2445109bK;
import X.C09O2;
import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.model.IEffectUtilImageInfo;
import com.bytedance.android.livesdk.gift.model.IEffectUtilTextInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.AssetEffectUtilMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class AssetEffectUtilMessage extends AbstractC2445109bK implements FlexModel.Delegated<IAssetEffectUtilMessage>, IAssetEffectUtilMessage {
    public static final C09O2 Companion = new C09O2();
    public static final InterfaceC21248117ym<AssetEffectUtilMessage> META;
    public static final InterfaceC21252217zR meta_asset_id;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_dress_id;
    public static final InterfaceC21252217zR meta_finish_self_schema;
    public static final InterfaceC21252217zR meta_images;
    public static final InterfaceC21252217zR meta_piece_values;
    public static final InterfaceC21252217zR meta_price;
    public static final InterfaceC21252217zR meta_priority;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_text_heitht;
    public static final InterfaceC21252217zR meta_text_width;
    public static final InterfaceC21252217zR meta_texts;
    public static final InterfaceC21252217zR meta_tracking;

    @SerializedName("asset_id")
    public long _assetId;

    @SerializedName("dress_id")
    public String _dressId;

    @SerializedName("finish_self_schema")
    public String _finishSelfSchema;

    @SerializedName("images")
    public List<? extends IEffectUtilImageInfo> _imageList;

    @SerializedName("price")
    public long _price;

    @SerializedName("priority")
    public long _priority;

    @SerializedName("text")
    public Text _text;

    @SerializedName("text_heitht")
    public long _textHeight;

    @SerializedName("texts")
    public List<? extends IEffectUtilTextInfo> _textList;

    @SerializedName("piece_values")
    public Map<String, ? extends TextPiece> _textPieceOverrides;

    @SerializedName("text_width")
    public long _textWidth;

    @SerializedName("tracking")
    public String _tracking;
    public final transient FlexModelDelegate<IAssetEffectUtilMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage
    public long getAssetId() {
        return this._assetId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage
    public String getDressId() {
        return this._dressId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage
    public String getFinishSelfSchema() {
        return this._finishSelfSchema;
    }

    public IGiftIMPriority getGiftIMPriority() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage
    public List<IEffectUtilImageInfo> getImageList() {
        return this._imageList;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage
    public long getPrice() {
        return this._price;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage
    public long getPriority() {
        return this._priority;
    }

    public String getPriorityInfo() {
        return "";
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage
    public Text getText() {
        return this._text;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage
    public long getTextHeight() {
        return this._textHeight;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage
    public List<IEffectUtilTextInfo> getTextList() {
        return this._textList;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage
    public Map<String, TextPiece> getTextPieceOverrides() {
        return this._textPieceOverrides;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage
    public long getTextWidth() {
        return this._textWidth;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage
    public String getTracking() {
        return this._tracking;
    }

    public final long get_assetId() {
        return this._assetId;
    }

    public final String get_dressId() {
        return this._dressId;
    }

    public final String get_finishSelfSchema() {
        return this._finishSelfSchema;
    }

    public final List<IEffectUtilImageInfo> get_imageList() {
        return this._imageList;
    }

    public final long get_price() {
        return this._price;
    }

    public final long get_priority() {
        return this._priority;
    }

    public final Text get_text() {
        return this._text;
    }

    public final long get_textHeight() {
        return this._textHeight;
    }

    public final List<IEffectUtilTextInfo> get_textList() {
        return this._textList;
    }

    public final Map<String, TextPiece> get_textPieceOverrides() {
        return this._textPieceOverrides;
    }

    public final long get_textWidth() {
        return this._textWidth;
    }

    public final String get_tracking() {
        return this._tracking;
    }

    public boolean isLocal() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage
    public boolean isLocalExt() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage
    public void setAssetId(long j) {
        this._assetId = j;
    }

    public void setDressId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._dressId = str;
    }

    public void setFinishSelfSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._finishSelfSchema = str;
    }

    public void setImageList(List<? extends IEffectUtilImageInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this._imageList = list;
    }

    public void setPrice(long j) {
        this._price = j;
    }

    public void setPriority(long j) {
        this._priority = j;
    }

    public void setText(Text text) {
        this._text = text;
    }

    public void setTextHeight(long j) {
        this._textHeight = j;
    }

    public void setTextList(List<? extends IEffectUtilTextInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this._textList = list;
    }

    public void setTextPieceOverrides(Map<String, ? extends TextPiece> map) {
        this._textPieceOverrides = map;
    }

    public void setTextWidth(long j) {
        this._textWidth = j;
    }

    public void setTracking(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._tracking = str;
    }

    public final void set_assetId(long j) {
        this._assetId = j;
    }

    public final void set_dressId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._dressId = value;
    }

    public final void set_finishSelfSchema(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._finishSelfSchema = value;
    }

    public final void set_imageList(List<? extends IEffectUtilImageInfo> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._imageList = value;
    }

    public final void set_price(long j) {
        this._price = j;
    }

    public final void set_priority(long j) {
        this._priority = j;
    }

    public final void set_text(Text text) {
        this._text = text;
    }

    public final void set_textHeight(long j) {
        this._textHeight = j;
    }

    public final void set_textList(List<? extends IEffectUtilTextInfo> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._textList = value;
    }

    public final void set_textPieceOverrides(Map<String, ? extends TextPiece> map) {
        this._textPieceOverrides = map;
    }

    public final void set_textWidth(long j) {
        this._textWidth = j;
    }

    public final void set_tracking(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._tracking = value;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IAssetEffectUtilMessage> getDelegate() {
        return this.delegate;
    }

    public AssetEffectUtilMessage() {
        this.type = MessageType.ASSET_EFFECT_UTIL_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IAssetEffectUtilMessage.class, this);
        this._imageList = new ArrayList();
        this._textList = new ArrayList();
        this._tracking = "";
        this._dressId = "";
        this._finishSelfSchema = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("asset_id", 2, c0a2z, null);
        meta_asset_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("priority", 3, c0a2z, null);
        meta_priority = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("images", 10, new C1607280rop(new C21247617yh("webcast.im.EffectUtilImageInfo")), AFLambdaS301S0000000_5.get$arr$(1304));
        meta_images = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("texts", 20, new C1607280rop(new C21247617yh("webcast.im.EffectUtilTextInfo")), AFLambdaS301S0000000_5.get$arr$(1307));
        meta_texts = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("price", 4, c0a2z, null);
        meta_price = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("text", 5, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1306));
        meta_text = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("text_width", 6, c0a2z, null);
        meta_text_width = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("text_heitht", 7, c0a2z, null);
        meta_text_heitht = c21247917yk8;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("tracking", 8, c260390A2g, null);
        meta_tracking = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("dress_id", 9, c260390A2g, null);
        meta_dress_id = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("finish_self_schema", 21, c260390A2g, null);
        meta_finish_self_schema = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("piece_values", 22, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.TextPiece")), AFLambdaS301S0000000_5.get$arr$(1305));
        meta_piece_values = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1303));
        meta_common = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2, c21247917yk9, c21247917yk12, c21247917yk4, c21247917yk13, c21247917yk7, c21247917yk5, c21247917yk11, c21247917yk8, c21247917yk6, c21247917yk10};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AssetEffectUtilMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AssetEffectUtilMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247817yj(AssetEffectUtilMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAssetEffectUtilMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAssetEffectUtilMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AssetEffectUtilMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.ASSET_EFFECT_UTIL_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IAssetEffectUtilMessage.class, this);
        this._imageList = new ArrayList();
        this._textList = new ArrayList();
        this._tracking = "";
        this._dressId = "";
        this._finishSelfSchema = "";
        getDelegate().getDataNode().initWith(reader, META);
        if (this._textPieceOverrides == null) {
            this._textPieceOverrides = new LinkedHashMap();
        }
    }
}
