package com.bytedance.bdp.appbase.base.network;

import com.bytedance.bdp.appbase.base.network.BdpMultipart;
import com.bytedance.bdp.serviceapi.defaults.network.BdpMediaType;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes21.dex */
public final class BdpMultipartBody extends BdpRequestBody {
    public final String LIZ;
    public final BdpMediaType LIZIZ;
    public final BdpMediaType LIZJ;
    public final List<Part> LIZLLL;
    public long LJ = -1;
    public static final BdpMediaType MIXED = BdpMediaType.parse("multipart/mixed");
    public static final BdpMediaType ALTERNATIVE = BdpMediaType.parse("multipart/alternative");
    public static final BdpMediaType DIGEST = BdpMediaType.parse("multipart/digest");
    public static final BdpMediaType PARALLEL = BdpMediaType.parse("multipart/parallel");
    public static final BdpMediaType FORM = BdpMediaType.parse("multipart/form-data");
    public static final byte[] LJFF = {58, 32};
    public static final byte[] LJI = {13, 10};
    public static final byte[] LJII = {45, 45};

    public String boundary() {
        return this.LIZ;
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpRequestBody
    public BdpMediaType contentType() {
        return this.LIZJ;
    }

    public List<Part> parts() {
        return this.LIZLLL;
    }

    public BdpMediaType type() {
        return this.LIZIZ;
    }

    public int size() {
        return this.LIZLLL.size();
    }

    public static final class Builder {
        public final String LIZ;
        public final List<Part> LIZIZ;
        public BdpMediaType LIZJ;

        public Builder() {
            this(UUID.randomUUID().toString());
        }

        public BdpMultipartBody build() {
            if (!((ArrayList) this.LIZIZ).isEmpty()) {
                return new BdpMultipartBody(this.LIZ, this.LIZJ, this.LIZIZ);
            }
            throw new IllegalStateException("Multipart body must have at least one part.");
        }

        public Builder(String str) {
            this.LIZIZ = new ArrayList();
            this.LIZJ = BdpMultipartBody.MIXED;
            this.LIZ = str;
        }

        public Builder addPart(Part part) {
            if (part != null) {
                ((ArrayList) this.LIZIZ).add(part);
                return this;
            }
            throw new NullPointerException("part == null");
        }

        public Builder setType(BdpMediaType bdpMediaType) {
            if (bdpMediaType != null) {
                if (bdpMediaType.type().equals("multipart")) {
                    this.LIZJ = bdpMediaType;
                    return this;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("multipart != ");
                sb.append(bdpMediaType);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            throw new NullPointerException("type == null");
        }

        public Builder addFormDataPart(String str, String str2) {
            addPart(Part.createFormData(str, str2));
            return this;
        }

        public Builder addFormDataPart(String str, String str2, BdpRequestBody bdpRequestBody) {
            addPart(Part.createFormData(str, str2, bdpRequestBody));
            return this;
        }
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpRequestBody
    public long contentLength() {
        long j = this.LJ;
        if (j != -1) {
            return j;
        }
        long length = toBytes().length;
        this.LJ = length;
        return length;
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpRequestBody
    public byte[] toBytes() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (Part part : this.LIZLLL) {
            BdpHeaders bdpHeaders = part.LIZ;
            BdpRequestBody bdpRequestBody = part.LIZIZ;
            byteArrayOutputStream.write(LJII);
            byteArrayOutputStream.write(this.LIZ.getBytes());
            byteArrayOutputStream.write(LJI);
            if (bdpHeaders != null) {
                for (int i = 0; i < bdpHeaders.size(); i++) {
                    byteArrayOutputStream.write(bdpHeaders.name(i).getBytes());
                    byteArrayOutputStream.write(LJFF);
                    byteArrayOutputStream.write(bdpHeaders.value(i).getBytes());
                    byteArrayOutputStream.write(LJI);
                }
            }
            BdpMediaType bdpMediaTypeContentType = bdpRequestBody.contentType();
            if (bdpMediaTypeContentType != null) {
                byteArrayOutputStream.write("Content-Type: ".getBytes());
                byteArrayOutputStream.write(bdpMediaTypeContentType.toString().getBytes());
                byteArrayOutputStream.write(LJI);
            }
            long jContentLength = bdpRequestBody.contentLength();
            if (jContentLength != -1) {
                byteArrayOutputStream.write("Content-Length: ".getBytes());
                byteArrayOutputStream.write(Long.toString(jContentLength).getBytes());
                byteArrayOutputStream.write(LJI);
            }
            byte[] bArr = LJI;
            byteArrayOutputStream.write(bArr);
            byteArrayOutputStream.write(bdpRequestBody.toBytes());
            byteArrayOutputStream.write(bArr);
        }
        byte[] bArr2 = LJII;
        byteArrayOutputStream.write(bArr2);
        byteArrayOutputStream.write(this.LIZ.getBytes());
        byteArrayOutputStream.write(bArr2);
        byteArrayOutputStream.write(LJI);
        return byteArrayOutputStream.toByteArray();
    }

    public static final class Part {
        public final BdpHeaders LIZ;
        public final BdpRequestBody LIZIZ;

        public static Part create(BdpRequestBody bdpRequestBody) {
            return create(null, bdpRequestBody);
        }

        public Part(BdpHeaders bdpHeaders, BdpRequestBody bdpRequestBody) {
            this.LIZ = bdpHeaders;
            this.LIZIZ = bdpRequestBody;
        }

        public static Part createFormData(String str, String str2) {
            return createFormData(str, null, BdpRequestBody.create((BdpMediaType) null, str2));
        }

        public static Part create(BdpHeaders bdpHeaders, BdpRequestBody bdpRequestBody) {
            if (bdpRequestBody != null) {
                if (bdpHeaders != null) {
                    if (bdpHeaders.get("Content-Type") == null) {
                        if (bdpHeaders.get("Content-Length") != null) {
                            throw new IllegalArgumentException("Unexpected header: Content-Length");
                        }
                    } else {
                        throw new IllegalArgumentException("Unexpected header: Content-Type");
                    }
                }
                return new Part(bdpHeaders, bdpRequestBody);
            }
            throw new NullPointerException("body == null");
        }

        public static Part createFormData(String str, String str2, BdpRequestBody bdpRequestBody) {
            if (str != null) {
                StringBuilder sb = new StringBuilder("form-data; name=");
                BdpMultipartBody.LIZ(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    BdpMultipartBody.LIZ(sb, str2);
                }
                return create(BdpHeaders.of("Content-Disposition", sb.toString()), bdpRequestBody);
            }
            throw new NullPointerException("name == null");
        }
    }

    public Part part(int i) {
        return this.LIZLLL.get(i);
    }

    public static BdpMultipartBody create(BdpMultipart bdpMultipart) {
        Builder builder = new Builder();
        builder.setType(BdpMediaType.parse("multipart/form-data"));
        for (Map.Entry<String, String> entry : bdpMultipart.getStringPartMap().entrySet()) {
            builder.addFormDataPart(entry.getKey(), entry.getValue());
        }
        List<String> filePartNames = bdpMultipart.getFilePartNames();
        List<BdpMultipart.FilePart> fileParts = bdpMultipart.getFileParts();
        for (int i = 0; i < filePartNames.size(); i++) {
            String str = filePartNames.get(i);
            BdpMultipart.FilePart filePart = fileParts.get(i);
            builder.addFormDataPart(str, filePart.getFile().getName(), BdpRequestBody.create(BdpMediaType.parse(filePart.getMimeType()), filePart.getFile()));
        }
        return builder.build();
    }

    public static void LIZ(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\n') {
                if (cCharAt != '\r') {
                    if (cCharAt != '\"') {
                        sb.append(cCharAt);
                    } else {
                        sb.append("%22");
                    }
                } else {
                    sb.append("%0D");
                }
            } else {
                sb.append("%0A");
            }
        }
        sb.append('\"');
    }

    public BdpMultipartBody(String str, BdpMediaType bdpMediaType, List<Part> list) {
        this.LIZ = str;
        this.LIZIZ = bdpMediaType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(bdpMediaType);
        sb.append("; boundary=");
        sb.append(str);
        this.LIZJ = BdpMediaType.parse(StringBuilderCache.release(sb));
        this.LIZLLL = list;
    }
}
