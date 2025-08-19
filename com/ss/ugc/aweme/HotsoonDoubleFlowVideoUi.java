package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class HotsoonDoubleFlowVideoUi extends Message<HotsoonDoubleFlowVideoUi, Builder> {
    public static final ProtoAdapter<HotsoonDoubleFlowVideoUi> ADAPTER = new ProtoAdapter_HotsoonDoubleFlowVideoUi();
    public static final long serialVersionUID = 0;

    @SerializedName("card_corner_radius")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int cardCornerRadius;

    @SerializedName("horizontal_divider_width")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int horizontalDividerWidth;

    @SerializedName("vertical_inside_divider_width")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int verticalInsideDividerWidth;

    @SerializedName("vertical_outside_divider_width")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int verticalOutsideDividerWidth;

    public static final class ProtoAdapter_HotsoonDoubleFlowVideoUi extends ProtoAdapter<HotsoonDoubleFlowVideoUi> {
        public ProtoAdapter_HotsoonDoubleFlowVideoUi() {
            super(FieldEncoding.LENGTH_DELIMITED, HotsoonDoubleFlowVideoUi.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HotsoonDoubleFlowVideoUi hotsoonDoubleFlowVideoUi) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(hotsoonDoubleFlowVideoUi.horizontalDividerWidth)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(hotsoonDoubleFlowVideoUi.verticalOutsideDividerWidth)) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(hotsoonDoubleFlowVideoUi.verticalInsideDividerWidth)) + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(hotsoonDoubleFlowVideoUi.cardCornerRadius)) + hotsoonDoubleFlowVideoUi.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HotsoonDoubleFlowVideoUi decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.card_corner_radius(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.vertical_inside_divider_width(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.vertical_outside_divider_width(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.horizontal_divider_width(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, HotsoonDoubleFlowVideoUi hotsoonDoubleFlowVideoUi) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(hotsoonDoubleFlowVideoUi.horizontalDividerWidth));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(hotsoonDoubleFlowVideoUi.verticalOutsideDividerWidth));
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(hotsoonDoubleFlowVideoUi.verticalInsideDividerWidth));
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(hotsoonDoubleFlowVideoUi.cardCornerRadius));
            protoWriter.writeBytes(hotsoonDoubleFlowVideoUi.unknownFields());
        }
    }

    public HotsoonDoubleFlowVideoUi() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.horizontal_divider_width = this.horizontalDividerWidth;
        builder.vertical_outside_divider_width = this.verticalOutsideDividerWidth;
        builder.vertical_inside_divider_width = this.verticalInsideDividerWidth;
        builder.card_corner_radius = this.cardCornerRadius;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<HotsoonDoubleFlowVideoUi, Builder> {
        public int card_corner_radius;
        public int horizontal_divider_width;
        public int vertical_inside_divider_width;
        public int vertical_outside_divider_width;

        @Override // com.squareup.wire.Message.Builder
        public HotsoonDoubleFlowVideoUi build() {
            return new HotsoonDoubleFlowVideoUi(Integer.valueOf(this.horizontal_divider_width), Integer.valueOf(this.vertical_outside_divider_width), Integer.valueOf(this.vertical_inside_divider_width), Integer.valueOf(this.card_corner_radius), buildUnknownFields());
        }

        public Builder card_corner_radius(Integer num) {
            if (num == null) {
                return this;
            }
            this.card_corner_radius = num.intValue();
            return this;
        }

        public Builder horizontal_divider_width(Integer num) {
            if (num == null) {
                return this;
            }
            this.horizontal_divider_width = num.intValue();
            return this;
        }

        public Builder vertical_inside_divider_width(Integer num) {
            if (num == null) {
                return this;
            }
            this.vertical_inside_divider_width = num.intValue();
            return this;
        }

        public Builder vertical_outside_divider_width(Integer num) {
            if (num == null) {
                return this;
            }
            this.vertical_outside_divider_width = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.horizontalDividerWidth), Integer.valueOf(this.verticalOutsideDividerWidth), Integer.valueOf(this.verticalInsideDividerWidth), Integer.valueOf(this.cardCornerRadius));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", horizontal_divider_width=");
        sb.append(this.horizontalDividerWidth);
        sb.append(", vertical_outside_divider_width=");
        sb.append(this.verticalOutsideDividerWidth);
        sb.append(", vertical_inside_divider_width=");
        sb.append(this.verticalInsideDividerWidth);
        sb.append(", card_corner_radius=");
        sb.append(this.cardCornerRadius);
        sb.replace(0, 2, "HotsoonDoubleFlowVideoUi{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HotsoonDoubleFlowVideoUi)) {
            return false;
        }
        HotsoonDoubleFlowVideoUi hotsoonDoubleFlowVideoUi = (HotsoonDoubleFlowVideoUi) obj;
        if (unknownFields().equals(hotsoonDoubleFlowVideoUi.unknownFields()) && Internal.equals(Integer.valueOf(this.horizontalDividerWidth), Integer.valueOf(hotsoonDoubleFlowVideoUi.horizontalDividerWidth)) && Internal.equals(Integer.valueOf(this.verticalOutsideDividerWidth), Integer.valueOf(hotsoonDoubleFlowVideoUi.verticalOutsideDividerWidth)) && Internal.equals(Integer.valueOf(this.verticalInsideDividerWidth), Integer.valueOf(hotsoonDoubleFlowVideoUi.verticalInsideDividerWidth)) && Internal.equals(Integer.valueOf(this.cardCornerRadius), Integer.valueOf(hotsoonDoubleFlowVideoUi.cardCornerRadius))) {
            return true;
        }
        return false;
    }

    public HotsoonDoubleFlowVideoUi(Integer num, Integer num2, Integer num3, Integer num4) {
        this(num, num2, num3, num4, ByteString.EMPTY);
    }

    public HotsoonDoubleFlowVideoUi(Integer num, Integer num2, Integer num3, Integer num4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.horizontalDividerWidth = num.intValue();
        this.verticalOutsideDividerWidth = num2.intValue();
        this.verticalInsideDividerWidth = num3.intValue();
        this.cardCornerRadius = num4.intValue();
    }
}
