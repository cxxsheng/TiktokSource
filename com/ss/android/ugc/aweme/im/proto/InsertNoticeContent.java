package com.ss.android.ugc.aweme.im.proto;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class InsertNoticeContent extends AndroidMessage<InsertNoticeContent, Builder> {
    public static final ProtoAdapter<InsertNoticeContent> ADAPTER;
    public static final Parcelable.Creator<InsertNoticeContent> CREATOR;
    public static final Integer DEFAULT_AWETYPE;
    public static final Integer DEFAULT_EXIT_STRATEGY;
    public static final Integer DEFAULT_PRE_CHECK_MSG_COUNT;
    public static final Integer DEFAULT_SHOW_POSITION;
    public static final Integer DEFAULT_SHOW_TIMES;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer aweType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer exit_strategy;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer pre_check_msg_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer show_position;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer show_times;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.proto.TipsTemplate#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<TipsTemplate> template;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public final String tips;

    public static final class ProtoAdapter_InsertNoticeContent extends ProtoAdapter<InsertNoticeContent> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_InsertNoticeContent() {
            super(FieldEncoding.LENGTH_DELIMITED, InsertNoticeContent.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public InsertNoticeContent redact(InsertNoticeContent insertNoticeContent) {
            Builder builderNewBuilder = insertNoticeContent.newBuilder();
            Internal.redactElements(builderNewBuilder.template, TipsTemplate.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(InsertNoticeContent insertNoticeContent) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, insertNoticeContent.tips) + TipsTemplate.ADAPTER.asRepeated().encodedSizeWithTag(2, insertNoticeContent.template);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, insertNoticeContent.aweType) + protoAdapter.encodedSizeWithTag(4, insertNoticeContent.show_position) + protoAdapter.encodedSizeWithTag(5, insertNoticeContent.exit_strategy) + protoAdapter.encodedSizeWithTag(6, insertNoticeContent.show_times) + this.ext.encodedSizeWithTag(7, insertNoticeContent.ext) + protoAdapter.encodedSizeWithTag(8, insertNoticeContent.pre_check_msg_count) + insertNoticeContent.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public InsertNoticeContent decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.tips(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.template.add(TipsTemplate.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.aweType(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.show_position(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.exit_strategy(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.show_times(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        case 8:
                            builder.pre_check_msg_count(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, InsertNoticeContent insertNoticeContent) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, insertNoticeContent.tips);
            TipsTemplate.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, insertNoticeContent.template);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 3, insertNoticeContent.aweType);
            protoAdapter.encodeWithTag(protoWriter, 4, insertNoticeContent.show_position);
            protoAdapter.encodeWithTag(protoWriter, 5, insertNoticeContent.exit_strategy);
            protoAdapter.encodeWithTag(protoWriter, 6, insertNoticeContent.show_times);
            this.ext.encodeWithTag(protoWriter, 7, insertNoticeContent.ext);
            protoAdapter.encodeWithTag(protoWriter, 8, insertNoticeContent.pre_check_msg_count);
            protoWriter.writeBytes(insertNoticeContent.unknownFields());
        }
    }

    static {
        ProtoAdapter_InsertNoticeContent protoAdapter_InsertNoticeContent = new ProtoAdapter_InsertNoticeContent();
        ADAPTER = protoAdapter_InsertNoticeContent;
        CREATOR = AndroidMessage.newCreator(protoAdapter_InsertNoticeContent);
        DEFAULT_AWETYPE = 0;
        DEFAULT_SHOW_POSITION = 0;
        DEFAULT_EXIT_STRATEGY = 0;
        DEFAULT_SHOW_TIMES = 0;
        DEFAULT_PRE_CHECK_MSG_COUNT = 0;
    }

    public static final class Builder extends Message.Builder<InsertNoticeContent, Builder> {
        public Integer aweType;
        public Integer exit_strategy;
        public Integer pre_check_msg_count;
        public Integer show_position;
        public Integer show_times;
        public String tips;
        public List<TipsTemplate> template = Internal.newMutableList();
        public Map<String, String> ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public InsertNoticeContent build() {
            String str = this.tips;
            if (str != null) {
                return new InsertNoticeContent(this.tips, this.template, this.aweType, this.show_position, this.exit_strategy, this.show_times, this.ext, this.pre_check_msg_count, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "tips");
        }

        public Builder aweType(Integer num) {
            this.aweType = num;
            return this;
        }

        public Builder exit_strategy(Integer num) {
            this.exit_strategy = num;
            return this;
        }

        public Builder pre_check_msg_count(Integer num) {
            this.pre_check_msg_count = num;
            return this;
        }

        public Builder show_position(Integer num) {
            this.show_position = num;
            return this;
        }

        public Builder show_times(Integer num) {
            this.show_times = num;
            return this;
        }

        public Builder tips(String str) {
            this.tips = str;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder template(List<TipsTemplate> list) {
            Internal.checkElementsNotNull(list);
            this.template = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tips = this.tips;
        builder.template = Internal.copyOf("template", this.template);
        builder.aweType = this.aweType;
        builder.show_position = this.show_position;
        builder.exit_strategy = this.exit_strategy;
        builder.show_times = this.show_times;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.pre_check_msg_count = this.pre_check_msg_count;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = ((((unknownFields().hashCode() * 37) + this.tips.hashCode()) * 37) + this.template.hashCode()) * 37;
            Integer num = this.aweType;
            int iHashCode6 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Integer num2 = this.show_position;
            if (num2 != null) {
                iHashCode2 = num2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num3 = this.exit_strategy;
            if (num3 != null) {
                iHashCode3 = num3.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Integer num4 = this.show_times;
            if (num4 != null) {
                iHashCode4 = num4.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int iHashCode7 = (((i4 + iHashCode4) * 37) + this.ext.hashCode()) * 37;
            Integer num5 = this.pre_check_msg_count;
            if (num5 != null) {
                iHashCode6 = num5.hashCode();
            }
            int i5 = iHashCode7 + iHashCode6;
            this.hashCode = i5;
            return i5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", tips=");
        sb.append(this.tips);
        if (!this.template.isEmpty()) {
            sb.append(", template=");
            sb.append(this.template);
        }
        if (this.aweType != null) {
            sb.append(", aweType=");
            sb.append(this.aweType);
        }
        if (this.show_position != null) {
            sb.append(", show_position=");
            sb.append(this.show_position);
        }
        if (this.exit_strategy != null) {
            sb.append(", exit_strategy=");
            sb.append(this.exit_strategy);
        }
        if (this.show_times != null) {
            sb.append(", show_times=");
            sb.append(this.show_times);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.pre_check_msg_count != null) {
            sb.append(", pre_check_msg_count=");
            sb.append(this.pre_check_msg_count);
        }
        sb.replace(0, 2, "InsertNoticeContent{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InsertNoticeContent)) {
            return false;
        }
        InsertNoticeContent insertNoticeContent = (InsertNoticeContent) obj;
        if (unknownFields().equals(insertNoticeContent.unknownFields()) && this.tips.equals(insertNoticeContent.tips) && this.template.equals(insertNoticeContent.template) && Internal.equals(this.aweType, insertNoticeContent.aweType) && Internal.equals(this.show_position, insertNoticeContent.show_position) && Internal.equals(this.exit_strategy, insertNoticeContent.exit_strategy) && Internal.equals(this.show_times, insertNoticeContent.show_times) && this.ext.equals(insertNoticeContent.ext) && Internal.equals(this.pre_check_msg_count, insertNoticeContent.pre_check_msg_count)) {
            return true;
        }
        return false;
    }

    public InsertNoticeContent(String str, List<TipsTemplate> list, Integer num, Integer num2, Integer num3, Integer num4, Map<String, String> map, Integer num5) {
        this(str, list, num, num2, num3, num4, map, num5, ByteString.EMPTY);
    }

    public InsertNoticeContent(String str, List<TipsTemplate> list, Integer num, Integer num2, Integer num3, Integer num4, Map<String, String> map, Integer num5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tips = str;
        this.template = Internal.immutableCopyOf("template", list);
        this.aweType = num;
        this.show_position = num2;
        this.exit_strategy = num3;
        this.show_times = num4;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.pre_check_msg_count = num5;
    }
}
