package org.eclipse.mat.hprof;

import java.io.IOException;
import java.io.InputStream;
import org.eclipse.mat.parser.io.PositionInputStream;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.snapshot.model.IPrimitiveArray;
import org.eclipse.mat.snapshot.model.ObjectReference;
import org.eclipse.mat.util.MessageUtil;

/* loaded from: classes49.dex */
public abstract class AbstractParser {
    public int idSize;
    public PositionInputStream in;
    public Version version;

    public interface Constants {

        public interface DumpSegment {
        }

        public interface Record {
        }
    }

    public enum Version {
        JDK12BETA3("JAVA PROFILE 1.0"),
        JDK12BETA4("JAVA PROFILE 1.0.1"),
        JDK6("JAVA PROFILE 1.0.2"),
        ANDROID103("JAVA PROFILE 1.0.3");

        public String label;

        public String getLabel() {
            return this.label;
        }

        public static Version byLabel(String str) {
            for (Version version : values()) {
                if (version.label.equals(str)) {
                    return version;
                }
            }
            return null;
        }

        Version(String str) {
            this.label = str;
        }
    }

    public int determineDumpNumber() {
        String property = System.getProperty("MAT_HPROF_DUMP_NR");
        if (property == null) {
            return 0;
        }
        return Integer.parseInt(property);
    }

    public long readUnsignedInt() {
        return this.in.readInt() & 4294967295L;
    }

    public void skipValue() {
        skipValue(this.in.readByte());
    }

    public long readID() {
        if (this.idSize == 4) {
            return this.in.readInt() & 4294967295L;
        }
        return this.in.readLong();
    }

    public Object readValue(ISnapshot iSnapshot) {
        return readValue(iSnapshot, this.in.readByte());
    }

    public void skipValue(int i) {
        if (i == 2) {
            this.in.skipBytes(this.idSize);
        } else {
            this.in.skipBytes(IPrimitiveArray.ELEMENT_SIZE[i]);
        }
    }

    public static Version readVersion(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        do {
            byte b = (byte) inputStream.read();
            i++;
            if (b != 0) {
                sb.append((char) b);
            } else {
                Version versionByLabel = Version.byLabel(sb.toString());
                if (versionByLabel == null) {
                    if (i <= 13) {
                        throw new IOException(Messages.AbstractParser_Error_NotHeapDump);
                    }
                    throw new IOException(MessageUtil.format(Messages.AbstractParser_Error_UnknownHPROFVersion, sb.toString()));
                }
                if (versionByLabel != Version.JDK12BETA3) {
                    return versionByLabel;
                }
                throw new IOException(MessageUtil.format(Messages.AbstractParser_Error_UnsupportedHPROFVersion, versionByLabel.getLabel()));
            }
        } while (i < 20);
        throw new IOException(Messages.AbstractParser_Error_InvalidHPROFHeader);
    }

    public Object readValue(ISnapshot iSnapshot, int i) throws IOException {
        boolean z = false;
        switch (i) {
            case 2:
                long id = readID();
                if (id == 0) {
                    return null;
                }
                return new ObjectReference(iSnapshot, id);
            case 3:
            default:
                throw new IOException(MessageUtil.format(Messages.AbstractParser_Error_IllegalType, Integer.valueOf(i)));
            case 4:
                if (this.in.readByte() != 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                return Character.valueOf(this.in.readChar());
            case 6:
                return Float.valueOf(this.in.readFloat());
            case 7:
                return Double.valueOf(this.in.readDouble());
            case 8:
                return Byte.valueOf(this.in.readByte());
            case 9:
                return Short.valueOf(this.in.readShort());
            case 10:
                return Integer.valueOf(this.in.readInt());
            case 11:
                return Long.valueOf(this.in.readLong());
        }
    }
}
