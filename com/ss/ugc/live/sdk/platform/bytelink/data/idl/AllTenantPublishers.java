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
public final class AllTenantPublishers extends AndroidMessage<AllTenantPublishers, Builder> {
    public static final ProtoAdapter<AllTenantPublishers> ADAPTER;
    public static final Parcelable.Creator<AllTenantPublishers> CREATOR;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.ss.ugc.live.sdk.msg.TenantPublishers#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final Map<String, TenantPublishers> tenant_publishers_map;

    public static final class Builder extends Message.Builder<AllTenantPublishers, Builder> {
        public Map<String, TenantPublishers> tenant_publishers_map = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public AllTenantPublishers build() {
            return new AllTenantPublishers(this.tenant_publishers_map, buildUnknownFields());
        }

        public Builder tenant_publishers_map(Map<String, TenantPublishers> map) {
            Internal.checkElementsNotNull(map);
            this.tenant_publishers_map = map;
            return this;
        }
    }

    static {
        ProtoAdapter_AllTenantPublishers protoAdapter_AllTenantPublishers = new ProtoAdapter_AllTenantPublishers();
        ADAPTER = protoAdapter_AllTenantPublishers;
        CREATOR = AndroidMessage.newCreator(protoAdapter_AllTenantPublishers);
    }

    public static final class ProtoAdapter_AllTenantPublishers extends ProtoAdapter<AllTenantPublishers> {
        public final ProtoAdapter<Map<String, TenantPublishers>> tenant_publishers_map;

        public ProtoAdapter_AllTenantPublishers() {
            super(FieldEncoding.LENGTH_DELIMITED, AllTenantPublishers.class);
            this.tenant_publishers_map = ProtoAdapter.newMapAdapter(ProtoAdapter.STRING, TenantPublishers.ADAPTER);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AllTenantPublishers allTenantPublishers) {
            return this.tenant_publishers_map.encodedSizeWithTag(1, allTenantPublishers.tenant_publishers_map) + allTenantPublishers.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public AllTenantPublishers redact(AllTenantPublishers allTenantPublishers) {
            Builder builderNewBuilder = allTenantPublishers.newBuilder();
            Internal.redactElements(builderNewBuilder.tenant_publishers_map, TenantPublishers.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AllTenantPublishers decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.tenant_publishers_map.putAll(this.tenant_publishers_map.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AllTenantPublishers allTenantPublishers) {
            this.tenant_publishers_map.encodeWithTag(protoWriter, 1, allTenantPublishers.tenant_publishers_map);
            protoWriter.writeBytes(allTenantPublishers.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.tenant_publishers_map.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tenant_publishers_map = Internal.copyOf("tenant_publishers_map", this.tenant_publishers_map);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Map<String, TenantPublishers> map = this.tenant_publishers_map;
        if (map != null && !map.isEmpty()) {
            sb.append(", tenant_publishers_map=");
            sb.append(this.tenant_publishers_map);
        }
        sb.replace(0, 2, "AllTenantPublishers{");
        sb.append('}');
        return sb.toString();
    }

    public AllTenantPublishers(Map<String, TenantPublishers> map) {
        this(map, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AllTenantPublishers)) {
            return false;
        }
        AllTenantPublishers allTenantPublishers = (AllTenantPublishers) obj;
        if (unknownFields().equals(allTenantPublishers.unknownFields()) && this.tenant_publishers_map.equals(allTenantPublishers.tenant_publishers_map)) {
            return true;
        }
        return false;
    }

    public AllTenantPublishers(Map<String, TenantPublishers> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tenant_publishers_map = Internal.immutableCopyOf("tenant_publishers_map", map);
    }
}
