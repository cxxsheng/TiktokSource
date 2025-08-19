package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.MotionEventCompat;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class EntertainmentProductStruct extends Message<EntertainmentProductStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("biz")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public int biz;

    @SerializedName("button_info")
    @WireField(adapter = "com.ss.ugc.aweme.BuyButtonStruct#ADAPTER", tag = 10)
    public BuyButtonStruct buttonInfo;

    @SerializedName("buy_panel_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public String buyPanelSchema;

    @SerializedName("buy_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String buySchema;

    @SerializedName("cover_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel coverUrl;

    @SerializedName("feed_buy_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 19)
    public String feedBuySchema;

    @SerializedName("has_re_purchase")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public int hasRePurchase;

    @SerializedName("has_recharge_card_balance")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MotionEventCompat.AXIS_LTRIGGER)
    public int hasRechargeCardBalance;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 9)
    public UrlModel icon;

    @SerializedName("is_charge_video_origin")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = MotionEventCompat.AXIS_GAS)
    public boolean isChargeVideoOrigin;

    @SerializedName("is_personal_strategy_content")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public boolean isPersonalStrategyContent;

    @SerializedName("market_info")
    @WireField(adapter = "com.ss.ugc.aweme.MarketingInfo#ADAPTER", tag = 7)
    public MarketingInfo marketInfo;

    @SerializedName("price_info")
    @WireField(adapter = "com.ss.ugc.aweme.ProductPriceInfo#ADAPTER", tag = 5)
    public ProductPriceInfo priceInfo;

    @SerializedName("product_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long productId;

    @SerializedName("product_id_str")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public String productIdStr;

    @SerializedName("sales")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long sales;

    @SerializedName("sku_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public long skuId;

    @SerializedName("sku_id_str")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public String skuIdStr;

    @SerializedName("sub_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public List<String> subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String title;

    @SerializedName("trade_pass_through")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public String tradePassThrough;

    @SerializedName("watch_period")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public int watchPeriod;
    public static final Parcelable.Creator<EntertainmentProductStruct> CREATOR = new C445510HSg(EntertainmentProductStruct.class);
    public static final ProtoAdapter<EntertainmentProductStruct> ADAPTER = new ProtoAdapter_EntertainmentProductStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.productId);
        parcel.writeString(this.title);
        parcel.writeStringList(this.subTitle);
        parcel.writeParcelable(this.coverUrl, i);
        parcel.writeParcelable(this.priceInfo, i);
        parcel.writeLong(this.sales);
        parcel.writeParcelable(this.marketInfo, i);
        parcel.writeString(this.buySchema);
        parcel.writeParcelable(this.icon, i);
        parcel.writeParcelable(this.buttonInfo, i);
        parcel.writeInt(this.biz);
        parcel.writeLong(this.skuId);
        parcel.writeInt(this.watchPeriod);
        parcel.writeString(this.productIdStr);
        parcel.writeString(this.skuIdStr);
        parcel.writeInt(this.hasRePurchase);
        parcel.writeInt(this.hasRechargeCardBalance);
        parcel.writeString(this.buyPanelSchema);
        parcel.writeString(this.feedBuySchema);
        parcel.writeByte(this.isPersonalStrategyContent ? (byte) 1 : (byte) 0);
        parcel.writeString(this.tradePassThrough);
        parcel.writeByte(this.isChargeVideoOrigin ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_EntertainmentProductStruct extends ProtoAdapter<EntertainmentProductStruct> {
        public ProtoAdapter_EntertainmentProductStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, EntertainmentProductStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntertainmentProductStruct entertainmentProductStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Long.valueOf(entertainmentProductStruct.productId));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, entertainmentProductStruct.title) + protoAdapter2.asRepeated().encodedSizeWithTag(3, entertainmentProductStruct.subTitle);
            ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(4, entertainmentProductStruct.coverUrl) + ProductPriceInfo.ADAPTER.encodedSizeWithTag(5, entertainmentProductStruct.priceInfo) + protoAdapter.encodedSizeWithTag(6, Long.valueOf(entertainmentProductStruct.sales)) + MarketingInfo.ADAPTER.encodedSizeWithTag(7, entertainmentProductStruct.marketInfo) + protoAdapter2.encodedSizeWithTag(8, entertainmentProductStruct.buySchema) + protoAdapter3.encodedSizeWithTag(9, entertainmentProductStruct.icon) + BuyButtonStruct.ADAPTER.encodedSizeWithTag(10, entertainmentProductStruct.buttonInfo);
            ProtoAdapter<Integer> protoAdapter4 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag4 = iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(11, Integer.valueOf(entertainmentProductStruct.biz)) + protoAdapter.encodedSizeWithTag(12, Long.valueOf(entertainmentProductStruct.skuId)) + protoAdapter4.encodedSizeWithTag(13, Integer.valueOf(entertainmentProductStruct.watchPeriod)) + protoAdapter2.encodedSizeWithTag(14, entertainmentProductStruct.productIdStr) + protoAdapter2.encodedSizeWithTag(15, entertainmentProductStruct.skuIdStr) + protoAdapter4.encodedSizeWithTag(16, Integer.valueOf(entertainmentProductStruct.hasRePurchase)) + protoAdapter4.encodedSizeWithTag(17, Integer.valueOf(entertainmentProductStruct.hasRechargeCardBalance)) + protoAdapter2.encodedSizeWithTag(18, entertainmentProductStruct.buyPanelSchema) + protoAdapter2.encodedSizeWithTag(19, entertainmentProductStruct.feedBuySchema);
            ProtoAdapter<Boolean> protoAdapter5 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag4 + protoAdapter5.encodedSizeWithTag(20, Boolean.valueOf(entertainmentProductStruct.isPersonalStrategyContent)) + protoAdapter2.encodedSizeWithTag(21, entertainmentProductStruct.tradePassThrough) + protoAdapter5.encodedSizeWithTag(22, Boolean.valueOf(entertainmentProductStruct.isChargeVideoOrigin)) + entertainmentProductStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntertainmentProductStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.product_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.sub_title.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.cover_url(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.price_info(ProductPriceInfo.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.sales(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.market_info(MarketingInfo.ADAPTER.decode(protoReader));
                            break;
                        case 8:
                            builder.buy_schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 10:
                            builder.button_info(BuyButtonStruct.ADAPTER.decode(protoReader));
                            break;
                        case 11:
                            builder.biz(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 12:
                            builder.sku_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 13:
                            builder.watch_period(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 14:
                            builder.product_id_str(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 15:
                            builder.sku_id_str(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 16:
                            builder.has_re_purchase(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.has_recharge_card_balance(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 18:
                            builder.buy_panel_schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 19:
                            builder.feed_buy_schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 20:
                            builder.is_personal_strategy_content(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 21:
                            builder.trade_pass_through(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GAS /* 22 */:
                            builder.is_charge_video_origin(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EntertainmentProductStruct entertainmentProductStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(entertainmentProductStruct.productId));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, entertainmentProductStruct.title);
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 3, entertainmentProductStruct.subTitle);
            ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
            protoAdapter3.encodeWithTag(protoWriter, 4, entertainmentProductStruct.coverUrl);
            ProductPriceInfo.ADAPTER.encodeWithTag(protoWriter, 5, entertainmentProductStruct.priceInfo);
            protoAdapter.encodeWithTag(protoWriter, 6, Long.valueOf(entertainmentProductStruct.sales));
            MarketingInfo.ADAPTER.encodeWithTag(protoWriter, 7, entertainmentProductStruct.marketInfo);
            protoAdapter2.encodeWithTag(protoWriter, 8, entertainmentProductStruct.buySchema);
            protoAdapter3.encodeWithTag(protoWriter, 9, entertainmentProductStruct.icon);
            BuyButtonStruct.ADAPTER.encodeWithTag(protoWriter, 10, entertainmentProductStruct.buttonInfo);
            ProtoAdapter<Integer> protoAdapter4 = ProtoAdapter.INT32;
            protoAdapter4.encodeWithTag(protoWriter, 11, Integer.valueOf(entertainmentProductStruct.biz));
            protoAdapter.encodeWithTag(protoWriter, 12, Long.valueOf(entertainmentProductStruct.skuId));
            protoAdapter4.encodeWithTag(protoWriter, 13, Integer.valueOf(entertainmentProductStruct.watchPeriod));
            protoAdapter2.encodeWithTag(protoWriter, 14, entertainmentProductStruct.productIdStr);
            protoAdapter2.encodeWithTag(protoWriter, 15, entertainmentProductStruct.skuIdStr);
            protoAdapter4.encodeWithTag(protoWriter, 16, Integer.valueOf(entertainmentProductStruct.hasRePurchase));
            protoAdapter4.encodeWithTag(protoWriter, 17, Integer.valueOf(entertainmentProductStruct.hasRechargeCardBalance));
            protoAdapter2.encodeWithTag(protoWriter, 18, entertainmentProductStruct.buyPanelSchema);
            protoAdapter2.encodeWithTag(protoWriter, 19, entertainmentProductStruct.feedBuySchema);
            ProtoAdapter<Boolean> protoAdapter5 = ProtoAdapter.BOOL;
            protoAdapter5.encodeWithTag(protoWriter, 20, Boolean.valueOf(entertainmentProductStruct.isPersonalStrategyContent));
            protoAdapter2.encodeWithTag(protoWriter, 21, entertainmentProductStruct.tradePassThrough);
            protoAdapter5.encodeWithTag(protoWriter, 22, Boolean.valueOf(entertainmentProductStruct.isChargeVideoOrigin));
            protoWriter.writeBytes(entertainmentProductStruct.unknownFields());
        }
    }

    public EntertainmentProductStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EntertainmentProductStruct, Builder> {
        public int biz;
        public BuyButtonStruct button_info;
        public String buy_panel_schema;
        public String buy_schema;
        public UrlModel cover_url;
        public String feed_buy_schema;
        public int has_re_purchase;
        public int has_recharge_card_balance;
        public UrlModel icon;
        public boolean is_charge_video_origin;
        public boolean is_personal_strategy_content;
        public MarketingInfo market_info;
        public ProductPriceInfo price_info;
        public long product_id;
        public String product_id_str;
        public long sales;
        public long sku_id;
        public String sku_id_str;
        public List<String> sub_title = Internal.newMutableList();
        public String title;
        public String trade_pass_through;
        public int watch_period;

        @Override // com.squareup.wire.Message.Builder
        public EntertainmentProductStruct build() {
            return new EntertainmentProductStruct(this, buildUnknownFields());
        }

        public Builder button_info(BuyButtonStruct buyButtonStruct) {
            this.button_info = buyButtonStruct;
            return this;
        }

        public Builder buy_panel_schema(String str) {
            this.buy_panel_schema = str;
            return this;
        }

        public Builder buy_schema(String str) {
            this.buy_schema = str;
            return this;
        }

        public Builder cover_url(UrlModel urlModel) {
            this.cover_url = urlModel;
            return this;
        }

        public Builder feed_buy_schema(String str) {
            this.feed_buy_schema = str;
            return this;
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder market_info(MarketingInfo marketingInfo) {
            this.market_info = marketingInfo;
            return this;
        }

        public Builder price_info(ProductPriceInfo productPriceInfo) {
            this.price_info = productPriceInfo;
            return this;
        }

        public Builder product_id_str(String str) {
            this.product_id_str = str;
            return this;
        }

        public Builder sku_id_str(String str) {
            this.sku_id_str = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder trade_pass_through(String str) {
            this.trade_pass_through = str;
            return this;
        }

        public Builder sub_title(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.sub_title = list;
            return this;
        }

        public Builder biz(Integer num) {
            if (num == null) {
                return this;
            }
            this.biz = num.intValue();
            return this;
        }

        public Builder has_re_purchase(Integer num) {
            if (num == null) {
                return this;
            }
            this.has_re_purchase = num.intValue();
            return this;
        }

        public Builder has_recharge_card_balance(Integer num) {
            if (num == null) {
                return this;
            }
            this.has_recharge_card_balance = num.intValue();
            return this;
        }

        public Builder is_charge_video_origin(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_charge_video_origin = bool.booleanValue();
            return this;
        }

        public Builder is_personal_strategy_content(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_personal_strategy_content = bool.booleanValue();
            return this;
        }

        public Builder product_id(Long l) {
            if (l == null) {
                return this;
            }
            this.product_id = l.longValue();
            return this;
        }

        public Builder sales(Long l) {
            if (l == null) {
                return this;
            }
            this.sales = l.longValue();
            return this;
        }

        public Builder sku_id(Long l) {
            if (l == null) {
                return this;
            }
            this.sku_id = l.longValue();
            return this;
        }

        public Builder watch_period(Integer num) {
            if (num == null) {
                return this;
            }
            this.watch_period = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.product_id = this.productId;
        builder.title = this.title;
        builder.sub_title = Internal.copyOf("subTitle", this.subTitle);
        builder.cover_url = this.coverUrl;
        builder.price_info = this.priceInfo;
        builder.sales = this.sales;
        builder.market_info = this.marketInfo;
        builder.buy_schema = this.buySchema;
        builder.icon = this.icon;
        builder.button_info = this.buttonInfo;
        builder.biz = this.biz;
        builder.sku_id = this.skuId;
        builder.watch_period = this.watchPeriod;
        builder.product_id_str = this.productIdStr;
        builder.sku_id_str = this.skuIdStr;
        builder.has_re_purchase = this.hasRePurchase;
        builder.has_recharge_card_balance = this.hasRechargeCardBalance;
        builder.buy_panel_schema = this.buyPanelSchema;
        builder.feed_buy_schema = this.feedBuySchema;
        builder.is_personal_strategy_content = this.isPersonalStrategyContent;
        builder.trade_pass_through = this.tradePassThrough;
        builder.is_charge_video_origin = this.isChargeVideoOrigin;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.productId), this.title, this.subTitle, this.coverUrl, this.priceInfo, Long.valueOf(this.sales), this.marketInfo, this.buySchema, this.icon, this.buttonInfo, Integer.valueOf(this.biz), Long.valueOf(this.skuId), Integer.valueOf(this.watchPeriod), this.productIdStr, this.skuIdStr, Integer.valueOf(this.hasRePurchase), Integer.valueOf(this.hasRechargeCardBalance), this.buyPanelSchema, this.feedBuySchema, Boolean.valueOf(this.isPersonalStrategyContent), this.tradePassThrough, Boolean.valueOf(this.isChargeVideoOrigin));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", product_id=");
        sb.append(this.productId);
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        List<String> list = this.subTitle;
        if (list != null && !list.isEmpty()) {
            sb.append(", sub_title=");
            sb.append(this.subTitle);
        }
        if (this.coverUrl != null) {
            sb.append(", cover_url=");
            sb.append(this.coverUrl);
        }
        if (this.priceInfo != null) {
            sb.append(", price_info=");
            sb.append(this.priceInfo);
        }
        sb.append(", sales=");
        sb.append(this.sales);
        if (this.marketInfo != null) {
            sb.append(", market_info=");
            sb.append(this.marketInfo);
        }
        if (this.buySchema != null) {
            sb.append(", buy_schema=");
            sb.append(this.buySchema);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.buttonInfo != null) {
            sb.append(", button_info=");
            sb.append(this.buttonInfo);
        }
        sb.append(", biz=");
        sb.append(this.biz);
        sb.append(", sku_id=");
        sb.append(this.skuId);
        sb.append(", watch_period=");
        sb.append(this.watchPeriod);
        if (this.productIdStr != null) {
            sb.append(", product_id_str=");
            sb.append(this.productIdStr);
        }
        if (this.skuIdStr != null) {
            sb.append(", sku_id_str=");
            sb.append(this.skuIdStr);
        }
        sb.append(", has_re_purchase=");
        sb.append(this.hasRePurchase);
        sb.append(", has_recharge_card_balance=");
        sb.append(this.hasRechargeCardBalance);
        if (this.buyPanelSchema != null) {
            sb.append(", buy_panel_schema=");
            sb.append(this.buyPanelSchema);
        }
        if (this.feedBuySchema != null) {
            sb.append(", feed_buy_schema=");
            sb.append(this.feedBuySchema);
        }
        sb.append(", is_personal_strategy_content=");
        sb.append(this.isPersonalStrategyContent);
        if (this.tradePassThrough != null) {
            sb.append(", trade_pass_through=");
            sb.append(this.tradePassThrough);
        }
        sb.append(", is_charge_video_origin=");
        sb.append(this.isChargeVideoOrigin);
        sb.replace(0, 2, "EntertainmentProductStruct{");
        sb.append('}');
        return sb.toString();
    }

    public EntertainmentProductStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.productId = parcel.readLong();
        this.title = parcel.readString();
        this.subTitle = parcel.createStringArrayList();
        this.coverUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.priceInfo = (ProductPriceInfo) parcel.readParcelable(ProductPriceInfo.class.getClassLoader());
        this.sales = parcel.readLong();
        this.marketInfo = (MarketingInfo) parcel.readParcelable(MarketingInfo.class.getClassLoader());
        this.buySchema = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.buttonInfo = (BuyButtonStruct) parcel.readParcelable(BuyButtonStruct.class.getClassLoader());
        this.biz = parcel.readInt();
        this.skuId = parcel.readLong();
        this.watchPeriod = parcel.readInt();
        this.productIdStr = parcel.readString();
        this.skuIdStr = parcel.readString();
        this.hasRePurchase = parcel.readInt();
        this.hasRechargeCardBalance = parcel.readInt();
        this.buyPanelSchema = parcel.readString();
        this.feedBuySchema = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isPersonalStrategyContent = z;
        this.tradePassThrough = parcel.readString();
        this.isChargeVideoOrigin = parcel.readByte() != 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntertainmentProductStruct)) {
            return false;
        }
        EntertainmentProductStruct entertainmentProductStruct = (EntertainmentProductStruct) obj;
        if (unknownFields().equals(entertainmentProductStruct.unknownFields()) && Internal.equals(Long.valueOf(this.productId), Long.valueOf(entertainmentProductStruct.productId)) && Internal.equals(this.title, entertainmentProductStruct.title) && Internal.equals(this.subTitle, entertainmentProductStruct.subTitle) && Internal.equals(this.coverUrl, entertainmentProductStruct.coverUrl) && Internal.equals(this.priceInfo, entertainmentProductStruct.priceInfo) && Internal.equals(Long.valueOf(this.sales), Long.valueOf(entertainmentProductStruct.sales)) && Internal.equals(this.marketInfo, entertainmentProductStruct.marketInfo) && Internal.equals(this.buySchema, entertainmentProductStruct.buySchema) && Internal.equals(this.icon, entertainmentProductStruct.icon) && Internal.equals(this.buttonInfo, entertainmentProductStruct.buttonInfo) && Internal.equals(Integer.valueOf(this.biz), Integer.valueOf(entertainmentProductStruct.biz)) && Internal.equals(Long.valueOf(this.skuId), Long.valueOf(entertainmentProductStruct.skuId)) && Internal.equals(Integer.valueOf(this.watchPeriod), Integer.valueOf(entertainmentProductStruct.watchPeriod)) && Internal.equals(this.productIdStr, entertainmentProductStruct.productIdStr) && Internal.equals(this.skuIdStr, entertainmentProductStruct.skuIdStr) && Internal.equals(Integer.valueOf(this.hasRePurchase), Integer.valueOf(entertainmentProductStruct.hasRePurchase)) && Internal.equals(Integer.valueOf(this.hasRechargeCardBalance), Integer.valueOf(entertainmentProductStruct.hasRechargeCardBalance)) && Internal.equals(this.buyPanelSchema, entertainmentProductStruct.buyPanelSchema) && Internal.equals(this.feedBuySchema, entertainmentProductStruct.feedBuySchema) && Internal.equals(Boolean.valueOf(this.isPersonalStrategyContent), Boolean.valueOf(entertainmentProductStruct.isPersonalStrategyContent)) && Internal.equals(this.tradePassThrough, entertainmentProductStruct.tradePassThrough) && Internal.equals(Boolean.valueOf(this.isChargeVideoOrigin), Boolean.valueOf(entertainmentProductStruct.isChargeVideoOrigin))) {
            return true;
        }
        return false;
    }

    public EntertainmentProductStruct(Builder builder, ByteString byteString) {
        super(ADAPTER, byteString);
        this.productId = builder.product_id;
        this.title = builder.title;
        this.subTitle = Internal.immutableCopyOf("subTitle", builder.sub_title);
        this.coverUrl = builder.cover_url;
        this.priceInfo = builder.price_info;
        this.sales = builder.sales;
        this.marketInfo = builder.market_info;
        this.buySchema = builder.buy_schema;
        this.icon = builder.icon;
        this.buttonInfo = builder.button_info;
        this.biz = builder.biz;
        this.skuId = builder.sku_id;
        this.watchPeriod = builder.watch_period;
        this.productIdStr = builder.product_id_str;
        this.skuIdStr = builder.sku_id_str;
        this.hasRePurchase = builder.has_re_purchase;
        this.hasRechargeCardBalance = builder.has_recharge_card_balance;
        this.buyPanelSchema = builder.buy_panel_schema;
        this.feedBuySchema = builder.feed_buy_schema;
        this.isPersonalStrategyContent = builder.is_personal_strategy_content;
        this.tradePassThrough = builder.trade_pass_through;
        this.isChargeVideoOrigin = builder.is_charge_video_origin;
    }
}
