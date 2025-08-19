package com.squareup.wire;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.wire.Message;
import com.squareup.wire.Message.Builder;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;

/* loaded from: classes21.dex */
public abstract class Message<M extends Message<M, B>, B extends Builder<M, B>> implements Serializable, Parcelable {
    public static final Parcelable.Creator<Message> CREATOR = new C445510HSg(Message.class);
    public static final long serialVersionUID = 0;
    public final transient ProtoAdapter<M> adapter;
    public transient int cachedSerializedSize;
    public transient int hashCode;
    public final transient ByteString unknownFields;

    public Message(Parcel parcel) {
    }

    public int describeContents() {
        return 0;
    }

    public final byte[] encode() {
        return com_squareup_wire_Message_com_ss_android_ugc_aweme_lancet_PluginPackageManagerLancet_encode(this);
    }

    public abstract Builder<M, B> newBuilder();

    public void writeToParcel(Parcel parcel, int i) {
    }

    public final ProtoAdapter<M> adapter() {
        return this.adapter;
    }

    public final byte[] com_squareup_wire_Message__encode$___twin___() {
        return this.adapter.encode(this);
    }

    public String toString() {
        return this.adapter.toString(this);
    }

    public final ByteString unknownFields() {
        ByteString byteString = this.unknownFields;
        if (byteString == null) {
            return ByteString.EMPTY;
        }
        return byteString;
    }

    public final M withoutUnknownFields() {
        Builder<M, B> builderNewBuilder = newBuilder();
        builderNewBuilder.clearUnknownFields();
        return (M) builderNewBuilder.build();
    }

    public final Object writeReplace() {
        return new MessageSerializedForm(encode(), getClass());
    }

    public static abstract class Builder<M extends Message<M, B>, B extends Builder<M, B>> {
        public transient Buffer unknownFieldsBuffer;
        public transient ByteString unknownFieldsByteString = ByteString.EMPTY;
        public transient ProtoWriter unknownFieldsWriter;

        public abstract M build();

        public final ByteString buildUnknownFields() {
            Buffer buffer = this.unknownFieldsBuffer;
            if (buffer != null) {
                this.unknownFieldsByteString = buffer.readByteString();
                this.unknownFieldsBuffer = null;
                this.unknownFieldsWriter = null;
            }
            return this.unknownFieldsByteString;
        }

        public final Builder<M, B> clearUnknownFields() {
            this.unknownFieldsByteString = ByteString.EMPTY;
            Buffer buffer = this.unknownFieldsBuffer;
            if (buffer != null) {
                buffer.clear();
                this.unknownFieldsBuffer = null;
            }
            this.unknownFieldsWriter = null;
            return this;
        }

        private void prepareForNewUnknownFields() {
            if (this.unknownFieldsBuffer == null) {
                Buffer buffer = new Buffer();
                this.unknownFieldsBuffer = buffer;
                ProtoWriter protoWriter = new ProtoWriter(buffer);
                this.unknownFieldsWriter = protoWriter;
                try {
                    protoWriter.writeBytes(this.unknownFieldsByteString);
                    this.unknownFieldsByteString = ByteString.EMPTY;
                } catch (IOException unused) {
                    throw new AssertionError();
                }
            }
        }

        public final Builder<M, B> addUnknownFields(ByteString byteString) {
            if (byteString.size() > 0) {
                prepareForNewUnknownFields();
                try {
                    this.unknownFieldsWriter.writeBytes(byteString);
                    return this;
                } catch (IOException unused) {
                    throw new AssertionError();
                }
            }
            return this;
        }

        public final Builder<M, B> addUnknownField(int i, FieldEncoding fieldEncoding, Object obj) {
            prepareForNewUnknownFields();
            try {
                fieldEncoding.rawProtoAdapter().encodeWithTag(this.unknownFieldsWriter, i, obj);
                return this;
            } catch (IOException unused) {
                throw new AssertionError();
            }
        }
    }

    public static byte[] com_squareup_wire_Message_com_ss_android_ugc_aweme_lancet_PluginPackageManagerLancet_encode(Message message) {
        if (message.adapter == null) {
            return new byte[0];
        }
        return message.com_squareup_wire_Message__encode$___twin___();
    }

    public final void encode(BufferedSink bufferedSink) {
        this.adapter.encode(bufferedSink, (BufferedSink) this);
    }

    public final void encode(OutputStream outputStream) {
        this.adapter.encode(outputStream, (OutputStream) this);
    }

    public Message(ProtoAdapter<M> protoAdapter, ByteString byteString) {
        if (protoAdapter != null) {
            if (byteString != null) {
                this.adapter = protoAdapter;
                this.unknownFields = byteString;
                return;
            }
            throw new NullPointerException("unknownFields == null");
        }
        throw new NullPointerException("adapter == null");
    }
}
