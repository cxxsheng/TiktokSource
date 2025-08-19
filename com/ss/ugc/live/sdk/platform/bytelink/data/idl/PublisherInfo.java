package com.ss.ugc.live.sdk.platform.bytelink.data.idl;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class PublisherInfo extends AndroidMessage<PublisherInfo, Builder> {
    public static final ProtoAdapter<PublisherInfo> ADAPTER;
    public static final Parcelable.Creator<PublisherInfo> CREATOR;
    public static final Long DEFAULT_CLIENT_VISIBLE_ROOM_ID;
    public static final Integer DEFAULT_DISTRIBUTION_SCENE;
    public static final Long DEFAULT_FEED_TIME_MS;
    public static final Long DEFAULT_USER_ID;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long client_visible_room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer distribution_scene;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 100)
    public final Map<String, String> extra_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long feed_time_ms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String publisher_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long user_id;

    public static final class ProtoAdapter_PublisherInfo extends ProtoAdapter<PublisherInfo> {
        public final ProtoAdapter<Map<String, String>> extra_info;

        public ProtoAdapter_PublisherInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, PublisherInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.extra_info = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public PublisherInfo redact(PublisherInfo publisherInfo) {
            Builder builderNewBuilder = publisherInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PublisherInfo publisherInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, publisherInfo.publisher_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, publisherInfo.user_id) + ProtoAdapter.INT32.encodedSizeWithTag(3, publisherInfo.distribution_scene) + protoAdapter.encodedSizeWithTag(4, publisherInfo.feed_time_ms) + protoAdapter.encodedSizeWithTag(5, publisherInfo.client_visible_room_id) + this.extra_info.encodedSizeWithTag(100, publisherInfo.extra_info) + publisherInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PublisherInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        if (iNextTag != 100) {
                                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                        } else {
                                            builder.extra_info.putAll(this.extra_info.decode(protoReader));
                                        }
                                    } else {
                                        builder.client_visible_room_id(ProtoAdapter.INT64.decode(protoReader));
                                    }
                                } else {
                                    builder.feed_time_ms(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.distribution_scene(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.publisher_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PublisherInfo publisherInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, publisherInfo.publisher_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, publisherInfo.user_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, publisherInfo.distribution_scene);
            protoAdapter.encodeWithTag(protoWriter, 4, publisherInfo.feed_time_ms);
            protoAdapter.encodeWithTag(protoWriter, 5, publisherInfo.client_visible_room_id);
            this.extra_info.encodeWithTag(protoWriter, 100, publisherInfo.extra_info);
            protoWriter.writeBytes(publisherInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<PublisherInfo, Builder> {
        public String publisher_id = "";
        public Long user_id = 0L;
        public Integer distribution_scene = 0;
        public Long feed_time_ms = 0L;
        public Long client_visible_room_id = 0L;
        public Map<String, String> extra_info = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public PublisherInfo build() {
            return new PublisherInfo(this.publisher_id, this.user_id, this.distribution_scene, this.feed_time_ms, this.client_visible_room_id, this.extra_info, buildUnknownFields());
        }

        public Builder client_visible_room_id(Long l) {
            this.client_visible_room_id = l;
            return this;
        }

        public Builder distribution_scene(Integer num) {
            this.distribution_scene = num;
            return this;
        }

        public Builder feed_time_ms(Long l) {
            this.feed_time_ms = l;
            return this;
        }

        public Builder publisher_id(String str) {
            this.publisher_id = str;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
            return this;
        }

        public Builder extra_info(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.extra_info = map;
            return this;
        }
    }

    static {
        ProtoAdapter_PublisherInfo protoAdapter_PublisherInfo = new ProtoAdapter_PublisherInfo();
        ADAPTER = protoAdapter_PublisherInfo;
        CREATOR = AndroidMessage.newCreator(protoAdapter_PublisherInfo);
        DEFAULT_USER_ID = 0L;
        DEFAULT_DISTRIBUTION_SCENE = 0;
        DEFAULT_FEED_TIME_MS = 0L;
        DEFAULT_CLIENT_VISIBLE_ROOM_ID = 0L;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.publisher_id = this.publisher_id;
        builder.user_id = this.user_id;
        builder.distribution_scene = this.distribution_scene;
        builder.feed_time_ms = this.feed_time_ms;
        builder.client_visible_room_id = this.client_visible_room_id;
        builder.extra_info = Internal.copyOf("extra_info", this.extra_info);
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
            int iHashCode5 = unknownFields().hashCode() * 37;
            String str = this.publisher_id;
            int iHashCode6 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Long l = this.user_id;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.distribution_scene;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.feed_time_ms;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l3 = this.client_visible_room_id;
            if (l3 != null) {
                iHashCode6 = l3.hashCode();
            }
            int iHashCode7 = ((i5 + iHashCode6) * 37) + this.extra_info.hashCode();
            this.hashCode = iHashCode7;
            return iHashCode7;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.publisher_id != null) {
            sb.append(", publisher_id=");
            sb.append(this.publisher_id);
        }
        if (this.user_id != null) {
            sb.append(", user_id=");
            sb.append(this.user_id);
        }
        if (this.distribution_scene != null) {
            sb.append(", distribution_scene=");
            sb.append(this.distribution_scene);
        }
        if (this.feed_time_ms != null) {
            sb.append(", feed_time_ms=");
            sb.append(this.feed_time_ms);
        }
        if (this.client_visible_room_id != null) {
            sb.append(", client_visible_room_id=");
            sb.append(this.client_visible_room_id);
        }
        Map<String, String> map = this.extra_info;
        if (map != null && !map.isEmpty()) {
            sb.append(", extra_info=");
            sb.append(this.extra_info);
        }
        sb.replace(0, 2, "PublisherInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PublisherInfo)) {
            return false;
        }
        PublisherInfo publisherInfo = (PublisherInfo) obj;
        if (unknownFields().equals(publisherInfo.unknownFields()) && Internal.equals(this.publisher_id, publisherInfo.publisher_id) && Internal.equals(this.user_id, publisherInfo.user_id) && Internal.equals(this.distribution_scene, publisherInfo.distribution_scene) && Internal.equals(this.feed_time_ms, publisherInfo.feed_time_ms) && Internal.equals(this.client_visible_room_id, publisherInfo.client_visible_room_id) && this.extra_info.equals(publisherInfo.extra_info)) {
            return true;
        }
        return false;
    }

    public PublisherInfo(String str, Long l, Integer num, Long l2, Long l3, Map<String, String> map) {
        this(str, l, num, l2, l3, map, ByteString.EMPTY);
    }

    public PublisherInfo(String str, Long l, Integer num, Long l2, Long l3, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.publisher_id = str;
        this.user_id = l;
        this.distribution_scene = num;
        this.feed_time_ms = l2;
        this.client_visible_room_id = l3;
        this.extra_info = Internal.immutableCopyOf("extra_info", map);
    }
}
