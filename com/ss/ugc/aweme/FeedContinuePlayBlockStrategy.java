package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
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

/* loaded from: classes37.dex */
public final class FeedContinuePlayBlockStrategy extends Message<FeedContinuePlayBlockStrategy, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("feed_continue_play_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int feedContinuePlayCount;

    @SerializedName("trans_free_episode_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int transFreeEpisodeCount;
    public static final Parcelable.Creator<FeedContinuePlayBlockStrategy> CREATOR = new C445510HSg(FeedContinuePlayBlockStrategy.class);
    public static final ProtoAdapter<FeedContinuePlayBlockStrategy> ADAPTER = new ProtoAdapter_FeedContinuePlayBlockStrategy();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.feedContinuePlayCount);
        parcel.writeInt(this.transFreeEpisodeCount);
    }

    public static final class ProtoAdapter_FeedContinuePlayBlockStrategy extends ProtoAdapter<FeedContinuePlayBlockStrategy> {
        public ProtoAdapter_FeedContinuePlayBlockStrategy() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedContinuePlayBlockStrategy.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedContinuePlayBlockStrategy feedContinuePlayBlockStrategy) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(feedContinuePlayBlockStrategy.feedContinuePlayCount)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(feedContinuePlayBlockStrategy.transFreeEpisodeCount)) + feedContinuePlayBlockStrategy.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedContinuePlayBlockStrategy decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.trans_free_episode_count(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.feed_continue_play_count(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FeedContinuePlayBlockStrategy feedContinuePlayBlockStrategy) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(feedContinuePlayBlockStrategy.feedContinuePlayCount));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(feedContinuePlayBlockStrategy.transFreeEpisodeCount));
            protoWriter.writeBytes(feedContinuePlayBlockStrategy.unknownFields());
        }
    }

    public FeedContinuePlayBlockStrategy() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedContinuePlayBlockStrategy, Builder> {
        public int feed_continue_play_count;
        public int trans_free_episode_count;

        @Override // com.squareup.wire.Message.Builder
        public FeedContinuePlayBlockStrategy build() {
            return new FeedContinuePlayBlockStrategy(Integer.valueOf(this.feed_continue_play_count), Integer.valueOf(this.trans_free_episode_count), buildUnknownFields());
        }

        public Builder feed_continue_play_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.feed_continue_play_count = num.intValue();
            return this;
        }

        public Builder trans_free_episode_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.trans_free_episode_count = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.feed_continue_play_count = this.feedContinuePlayCount;
        builder.trans_free_episode_count = this.transFreeEpisodeCount;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.feedContinuePlayCount), Integer.valueOf(this.transFreeEpisodeCount));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", feed_continue_play_count=");
        sb.append(this.feedContinuePlayCount);
        sb.append(", trans_free_episode_count=");
        sb.append(this.transFreeEpisodeCount);
        sb.replace(0, 2, "FeedContinuePlayBlockStrategy{");
        sb.append('}');
        return sb.toString();
    }

    public FeedContinuePlayBlockStrategy(Parcel parcel) {
        super(parcel);
        this.feedContinuePlayCount = parcel.readInt();
        this.transFreeEpisodeCount = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedContinuePlayBlockStrategy)) {
            return false;
        }
        FeedContinuePlayBlockStrategy feedContinuePlayBlockStrategy = (FeedContinuePlayBlockStrategy) obj;
        if (unknownFields().equals(feedContinuePlayBlockStrategy.unknownFields()) && Internal.equals(Integer.valueOf(this.feedContinuePlayCount), Integer.valueOf(feedContinuePlayBlockStrategy.feedContinuePlayCount)) && Internal.equals(Integer.valueOf(this.transFreeEpisodeCount), Integer.valueOf(feedContinuePlayBlockStrategy.transFreeEpisodeCount))) {
            return true;
        }
        return false;
    }

    public FeedContinuePlayBlockStrategy(Integer num, Integer num2) {
        this(num, num2, ByteString.EMPTY);
    }

    public FeedContinuePlayBlockStrategy(Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.feedContinuePlayCount = num.intValue();
        this.transFreeEpisodeCount = num2.intValue();
    }
}
