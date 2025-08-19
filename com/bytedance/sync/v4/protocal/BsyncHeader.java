package com.bytedance.sync.v4.protocal;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
public final class BsyncHeader extends Message<BsyncHeader, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.sync.v4.protocal.Ctrl#ADAPTER", tag = 5)
    public final Ctrl ctrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String did;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 255)
    public final Map<Integer, ByteString> infos;

    @WireField(adapter = "com.bytedance.sync.v4.protocal.Platform#ADAPTER", tag = 8)
    public final Platform platform;

    @WireField(adapter = "com.bytedance.sync.v4.protocal.Reason#ADAPTER", tag = 7)
    public final Reason reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String sdk_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String uid;

    @WireField(adapter = "com.bytedance.sync.v4.protocal.Version#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final Version version;
    public static final ProtoAdapter<BsyncHeader> ADAPTER = new ProtoAdapter_BsyncHeader();
    public static final Version DEFAULT_VERSION = Version.Unknown;
    public static final Long DEFAULT_TS = 0L;
    public static final Ctrl DEFAULT_CTRL = Ctrl.Default;
    public static final Reason DEFAULT_REASON = Reason.Def;
    public static final Platform DEFAULT_PLATFORM = Platform.unknown;

    public static final class ProtoAdapter_BsyncHeader extends ProtoAdapter<BsyncHeader> {
        public final ProtoAdapter<Map<Integer, ByteString>> infos;

        public ProtoAdapter_BsyncHeader() {
            super(FieldEncoding.LENGTH_DELIMITED, BsyncHeader.class);
            this.infos = ProtoAdapter.newMapAdapter(ProtoAdapter.INT32, ProtoAdapter.BYTES);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BsyncHeader redact(BsyncHeader bsyncHeader) {
            Builder builderNewBuilder = bsyncHeader.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BsyncHeader bsyncHeader) {
            int iEncodedSizeWithTag = Version.ADAPTER.encodedSizeWithTag(1, bsyncHeader.version);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, bsyncHeader.uid) + protoAdapter.encodedSizeWithTag(3, bsyncHeader.did) + ProtoAdapter.INT64.encodedSizeWithTag(4, bsyncHeader.ts) + Ctrl.ADAPTER.encodedSizeWithTag(5, bsyncHeader.ctrl) + protoAdapter.encodedSizeWithTag(6, bsyncHeader.sdk_version) + Reason.ADAPTER.encodedSizeWithTag(7, bsyncHeader.reason) + Platform.ADAPTER.encodedSizeWithTag(8, bsyncHeader.platform) + this.infos.encodedSizeWithTag(255, bsyncHeader.infos) + bsyncHeader.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BsyncHeader decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 255) {
                        switch (iNextTag) {
                            case 1:
                                try {
                                    builder.version(Version.ADAPTER.decode(protoReader));
                                    break;
                                } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.sy.v4.protocal.BsyncHeader$ProtoAdapter_BsyncHeader", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                    builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                    break;
                                }
                            case 2:
                                builder.uid(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 3:
                                builder.did(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 4:
                                builder.ts(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 5:
                                try {
                                    builder.ctrl(Ctrl.ADAPTER.decode(protoReader));
                                    break;
                                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.sy.v4.protocal.BsyncHeader$ProtoAdapter_BsyncHeader", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                    builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                                    break;
                                }
                            case 6:
                                builder.sdk_version(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 7:
                                try {
                                    builder.reason(Reason.ADAPTER.decode(protoReader));
                                    break;
                                } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.sy.v4.protocal.BsyncHeader$ProtoAdapter_BsyncHeader", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                    builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                                    break;
                                }
                            case 8:
                                try {
                                    builder.platform(Platform.ADAPTER.decode(protoReader));
                                    break;
                                } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                                    CatcherTrace.reportThrowable(e4, "c.b.sy.v4.protocal.BsyncHeader$ProtoAdapter_BsyncHeader", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                    builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                                    break;
                                }
                            default:
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                break;
                        }
                    } else {
                        builder.infos.putAll(this.infos.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BsyncHeader bsyncHeader) {
            Version.ADAPTER.encodeWithTag(protoWriter, 1, bsyncHeader.version);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, bsyncHeader.uid);
            protoAdapter.encodeWithTag(protoWriter, 3, bsyncHeader.did);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, bsyncHeader.ts);
            Ctrl.ADAPTER.encodeWithTag(protoWriter, 5, bsyncHeader.ctrl);
            protoAdapter.encodeWithTag(protoWriter, 6, bsyncHeader.sdk_version);
            Reason.ADAPTER.encodeWithTag(protoWriter, 7, bsyncHeader.reason);
            Platform.ADAPTER.encodeWithTag(protoWriter, 8, bsyncHeader.platform);
            this.infos.encodeWithTag(protoWriter, 255, bsyncHeader.infos);
            protoWriter.writeBytes(bsyncHeader.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BsyncHeader, Builder> {
        public Ctrl ctrl;
        public String did;
        public Map<Integer, ByteString> infos = Internal.newMutableMap();
        public Platform platform;
        public Reason reason;
        public String sdk_version;
        public Long ts;
        public String uid;
        public Version version;

        @Override // com.squareup.wire.Message.Builder
        public BsyncHeader build() {
            Version version = this.version;
            if (version != null) {
                return new BsyncHeader(this.version, this.uid, this.did, this.ts, this.ctrl, this.sdk_version, this.reason, this.platform, this.infos, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(version, "version");
        }

        public Builder ctrl(Ctrl ctrl) {
            this.ctrl = ctrl;
            return this;
        }

        public Builder did(String str) {
            this.did = str;
            return this;
        }

        public Builder platform(Platform platform) {
            this.platform = platform;
            return this;
        }

        public Builder reason(Reason reason) {
            this.reason = reason;
            return this;
        }

        public Builder sdk_version(String str) {
            this.sdk_version = str;
            return this;
        }

        public Builder ts(Long l) {
            this.ts = l;
            return this;
        }

        public Builder uid(String str) {
            this.uid = str;
            return this;
        }

        public Builder version(Version version) {
            this.version = version;
            return this;
        }

        public Builder infos(Map<Integer, ByteString> map) {
            Internal.checkElementsNotNull(map);
            this.infos = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.version = this.version;
        builder.uid = this.uid;
        builder.did = this.did;
        builder.ts = this.ts;
        builder.ctrl = this.ctrl;
        builder.sdk_version = this.sdk_version;
        builder.reason = this.reason;
        builder.platform = this.platform;
        builder.infos = Internal.copyOf("infos", this.infos);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode7 = ((unknownFields().hashCode() * 37) + this.version.hashCode()) * 37;
            String str = this.uid;
            int iHashCode8 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode7 + iHashCode) * 37;
            String str2 = this.did;
            if (str2 != null) {
                iHashCode2 = str2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.ts;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Ctrl ctrl = this.ctrl;
            if (ctrl != null) {
                iHashCode4 = ctrl.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str3 = this.sdk_version;
            if (str3 != null) {
                iHashCode5 = str3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Reason reason = this.reason;
            if (reason != null) {
                iHashCode6 = reason.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Platform platform = this.platform;
            if (platform != null) {
                iHashCode8 = platform.hashCode();
            }
            int iHashCode9 = ((i7 + iHashCode8) * 37) + this.infos.hashCode();
            this.hashCode = iHashCode9;
            return iHashCode9;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", version=");
        sb.append(this.version);
        if (this.uid != null) {
            sb.append(", uid=");
            sb.append(this.uid);
        }
        if (this.did != null) {
            sb.append(", did=");
            sb.append(this.did);
        }
        if (this.ts != null) {
            sb.append(", ts=");
            sb.append(this.ts);
        }
        if (this.ctrl != null) {
            sb.append(", ctrl=");
            sb.append(this.ctrl);
        }
        if (this.sdk_version != null) {
            sb.append(", sdk_version=");
            sb.append(this.sdk_version);
        }
        if (this.reason != null) {
            sb.append(", reason=");
            sb.append(this.reason);
        }
        if (this.platform != null) {
            sb.append(", platform=");
            sb.append(this.platform);
        }
        if (!this.infos.isEmpty()) {
            sb.append(", infos=");
            sb.append(this.infos);
        }
        sb.replace(0, 2, "BsyncHeader{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BsyncHeader)) {
            return false;
        }
        BsyncHeader bsyncHeader = (BsyncHeader) obj;
        if (unknownFields().equals(bsyncHeader.unknownFields()) && this.version.equals(bsyncHeader.version) && Internal.equals(this.uid, bsyncHeader.uid) && Internal.equals(this.did, bsyncHeader.did) && Internal.equals(this.ts, bsyncHeader.ts) && Internal.equals(this.ctrl, bsyncHeader.ctrl) && Internal.equals(this.sdk_version, bsyncHeader.sdk_version) && Internal.equals(this.reason, bsyncHeader.reason) && Internal.equals(this.platform, bsyncHeader.platform) && this.infos.equals(bsyncHeader.infos)) {
            return true;
        }
        return false;
    }

    public BsyncHeader(Version version, String str, String str2, Long l, Ctrl ctrl, String str3, Reason reason, Platform platform, Map<Integer, ByteString> map) {
        this(version, str, str2, l, ctrl, str3, reason, platform, map, ByteString.EMPTY);
    }

    public BsyncHeader(Version version, String str, String str2, Long l, Ctrl ctrl, String str3, Reason reason, Platform platform, Map<Integer, ByteString> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.version = version;
        this.uid = str;
        this.did = str2;
        this.ts = l;
        this.ctrl = ctrl;
        this.sdk_version = str3;
        this.reason = reason;
        this.platform = platform;
        this.infos = Internal.immutableCopyOf("infos", map);
    }
}
