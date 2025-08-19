package org.eclipse.mat.hprof;

import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.eclipse.mat.SnapshotException;
import org.eclipse.mat.collect.HashMapLongObject;
import org.eclipse.mat.hprof.AbstractParser;
import org.eclipse.mat.parser.io.PositionInputStream;
import org.eclipse.mat.parser.model.ClassImpl;
import org.eclipse.mat.snapshot.model.Field;
import org.eclipse.mat.snapshot.model.FieldDescriptor;
import org.eclipse.mat.snapshot.model.IPrimitiveArray;
import org.eclipse.mat.util.IProgressListener;
import org.eclipse.mat.util.MessageUtil;
import org.eclipse.mat.util.SimpleMonitor;

/* loaded from: classes49.dex */
public class Pass1Parser extends AbstractParser {
    public static final Pattern PATTERN_OBJ_ARRAY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(\\[+)L(.*);$");
    public static final Pattern PATTERN_PRIMITIVE_ARRAY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(\\[+)(.)$");
    public IHprofParserHandler handler;
    public SimpleMonitor.Listener monitor;
    public HashMapLongObject<String> class2name = new HashMapLongObject<>();
    public HashMapLongObject<Long> thread2id = new HashMapLongObject<>();
    public HashMapLongObject<StackFrame> id2frame = new HashMapLongObject<>();
    public HashMapLongObject<StackTrace> serNum2stackTrace = new HashMapLongObject<>();
    public HashMapLongObject<Long> classSerNum2id = new HashMapLongObject<>();
    public HashMapLongObject<List<JavaLocal>> thread2locals = new HashMapLongObject<>();

    public static class JavaLocal {
        public final int lineNumber;
        public final long objectId;
        public final int type;

        public int getType() {
            return this.type;
        }

        public JavaLocal(long j, int i, int i2) {
            this.objectId = j;
            this.lineNumber = i;
            this.type = i2;
        }
    }

    public class StackTrace {
        public final long[] frameIds;
        public final long threadSerialNr;

        public String toString() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.frameIds) {
                StackFrame stackFrame = Pass1Parser.this.id2frame.get(j);
                if (stackFrame != null) {
                    sb.append(stackFrame);
                    sb.append("\r\n");
                }
            }
            return sb.toString();
        }

        public StackTrace(long j, long j2, long[] jArr) {
            this.threadSerialNr = j2;
            this.frameIds = jArr;
        }
    }

    private void readLoadClass() {
        long unsignedInt = readUnsignedInt();
        long id = readID();
        this.in.skipBytes(4);
        this.class2name.put(id, getStringConstant(readID()).replace('/', '.'));
        this.classSerNum2id.put(unsignedInt, Long.valueOf(id));
    }

    public class StackFrame {
        public final long classSerNum;
        public final long frameId;
        public final int lineNr;
        public final String method;
        public final String methodSignature;
        public final String sourceFile;

        public String toString() {
            String str;
            String strRelease;
            Long l = Pass1Parser.this.classSerNum2id.get(this.classSerNum);
            if (l == null) {
                str = "<UNKNOWN CLASS>";
            } else {
                str = Pass1Parser.this.class2name.get(l.longValue());
            }
            int i = this.lineNr;
            if (i > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("(");
                sb.append(this.sourceFile);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(String.valueOf(this.lineNr));
                sb.append(")");
                strRelease = StringBuilderCache.release(sb);
            } else if (i != 0 && i != -1) {
                if (i == -2) {
                    strRelease = "(Compiled method)";
                } else if (i == -3) {
                    strRelease = "(Native Method)";
                } else {
                    strRelease = "";
                }
            } else {
                strRelease = "(Unknown Source)";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("  at ");
            sb2.append(str);
            sb2.append(".");
            sb2.append(this.method);
            sb2.append(this.methodSignature);
            sb2.append(" ");
            sb2.append(strRelease);
            return StringBuilderCache.release(sb2);
        }

        public StackFrame(long j, int i, String str, String str2, String str3, long j2) {
            this.frameId = j;
            this.lineNr = i;
            this.method = str;
            this.methodSignature = str2;
            this.sourceFile = str3;
            this.classSerNum = j2;
        }
    }

    private void dumpThreads() throws Throwable {
        PrintWriter printWriter;
        HashMapLongObject<StackTrace> hashMapLongObject = this.serNum2stackTrace;
        if (hashMapLongObject != null && hashMapLongObject.size() > 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.handler.getSnapshotInfo().getPrefix());
            sb.append("threads");
            String strRelease = StringBuilderCache.release(sb);
            PrintWriter printWriter2 = null;
            try {
                try {
                    try {
                        printWriter = new PrintWriter(new FileWriter(strRelease));
                    } catch (IOException e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (printWriter2 == null) {
                        throw th;
                    }
                }
                try {
                    Iterator<StackTrace> itValues = this.serNum2stackTrace.values();
                    while (itValues.hasNext()) {
                        StackTrace next = itValues.next();
                        Long l = this.thread2id.get(next.threadSerialNr);
                        if (l != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("0x");
                            sb2.append(Long.toHexString(l.longValue()));
                            String strRelease2 = StringBuilderCache.release(sb2);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Thread ");
                            sb3.append(strRelease2);
                            printWriter.println(StringBuilderCache.release(sb3));
                            printWriter.println(next);
                            printWriter.println("  locals:");
                            List<JavaLocal> list = this.thread2locals.get(next.threadSerialNr);
                            if (list != null) {
                                for (JavaLocal javaLocal : list) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("    objecId=0x");
                                    sb4.append(Long.toHexString(javaLocal.objectId));
                                    sb4.append(", line=");
                                    sb4.append(javaLocal.lineNumber);
                                    printWriter.println(StringBuilderCache.release(sb4));
                                }
                            }
                            printWriter.println();
                        }
                    }
                    printWriter.flush();
                    this.monitor.sendUserMessage(IProgressListener.Severity.INFO, MessageUtil.format(Messages.Pass1Parser_Info_WroteThreadsTo, strRelease), null);
                    printWriter.close();
                } catch (IOException e2) {
                    e = e2;
                    printWriter2 = printWriter;
                    this.monitor.sendUserMessage(IProgressListener.Severity.WARNING, MessageUtil.format(Messages.Pass1Parser_Error_WritingThreadsInformation, new Object[0]), e);
                    if (printWriter2 != null) {
                        printWriter2.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    printWriter2 = printWriter;
                    try {
                        printWriter2.close();
                        throw th;
                    } catch (Exception unused) {
                        throw th;
                    }
                }
            } catch (Exception unused2) {
            }
        }
    }

    private void readInstanceDump(long j) throws IOException {
        this.handler.reportInstance(readID(), j);
        this.in.skipBytes(this.idSize + 4);
        this.in.skipBytes(this.in.readInt());
    }

    private void readString(long j) throws IOException {
        long id = readID();
        byte[] bArr = new byte[(int) (j - this.idSize)];
        this.in.readFully(bArr);
        this.handler.getConstantPool().put(id, new String(bArr));
    }

    private String getStringConstant(long j) {
        if (j == 0) {
            return "";
        }
        String str = this.handler.getConstantPool().get(j);
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Messages.Pass1Parser_Error_UnresolvedName);
            sb.append(Long.toHexString(j));
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    private void readGCThreadObject(int i) throws IOException {
        long id = readID();
        this.thread2id.put(this.in.readInt(), Long.valueOf(id));
        this.handler.addGCRoot(id, 0L, i);
        this.in.skipBytes(4);
    }

    private void readObjectArrayDump(long j) throws IOException {
        this.handler.reportInstance(readID(), j);
        this.in.skipBytes(4);
        int i = this.in.readInt();
        long id = readID();
        if (this.handler.lookupClass(id) == null) {
            this.handler.reportRequiredObjectArray(id);
        }
        this.in.skipBytes(i * this.idSize);
    }

    private void readPrimitiveArrayNoDataDump(long j) throws SnapshotException, IOException {
        this.handler.reportInstance(readID(), j);
        this.in.skipBytes(4);
        this.in.readInt();
        byte b = this.in.readByte();
        if (b >= 4 && b <= 11) {
            if (this.handler.lookupClassByName(IPrimitiveArray.TYPE[b], true) == null) {
                this.handler.reportRequiredPrimitiveArray(b);
                return;
            }
            return;
        }
        throw new SnapshotException(Messages.Pass1Parser_Error_IllegalType);
    }

    private void readStackFrame(long j) {
        long id = readID();
        long id2 = readID();
        long id3 = readID();
        long id4 = readID();
        this.id2frame.put(id, new StackFrame(id, this.in.readInt(), getStringConstant(id2), getStringConstant(id3), getStringConstant(id4), readUnsignedInt()));
    }

    private void readStackTrace(long j) {
        long unsignedInt = readUnsignedInt();
        long unsignedInt2 = readUnsignedInt();
        long unsignedInt3 = readUnsignedInt();
        long[] jArr = new long[(int) unsignedInt3];
        for (int i = 0; i < unsignedInt3; i++) {
            jArr[i] = readID();
        }
        this.serNum2stackTrace.put(unsignedInt, new StackTrace(unsignedInt, unsignedInt2, jArr));
    }

    private void readPrimitiveArrayDump(long j) throws SnapshotException, IOException {
        this.handler.reportInstance(readID(), j);
        this.in.skipBytes(4);
        int i = this.in.readInt();
        byte b = this.in.readByte();
        if (b >= 4 && b <= 11) {
            if (this.handler.lookupClassByName(IPrimitiveArray.TYPE[b], true) == null) {
                this.handler.reportRequiredPrimitiveArray(b);
            }
            this.in.skipBytes(IPrimitiveArray.ELEMENT_SIZE[b] * i);
            return;
        }
        throw new SnapshotException(Messages.Pass1Parser_Error_IllegalType);
    }

    private void readClassDump(long j) throws IOException {
        long id = readID();
        this.in.skipBytes(4);
        long id2 = readID();
        long id3 = readID();
        this.in.skipBytes((this.idSize * 4) + 4);
        int unsignedShort = this.in.readUnsignedShort();
        for (int i = 0; i < unsignedShort; i++) {
            this.in.skipBytes(2);
            skipValue();
        }
        int unsignedShort2 = this.in.readUnsignedShort();
        Field[] fieldArr = new Field[unsignedShort2];
        for (int i2 = 0; i2 < unsignedShort2; i2++) {
            String stringConstant = getStringConstant(readID());
            byte b = this.in.readByte();
            fieldArr[i2] = new Field(stringConstant, b, readValue(null, b));
        }
        int unsignedShort3 = this.in.readUnsignedShort();
        FieldDescriptor[] fieldDescriptorArr = new FieldDescriptor[unsignedShort3];
        for (int i3 = 0; i3 < unsignedShort3; i3++) {
            fieldDescriptorArr[i3] = new FieldDescriptor(getStringConstant(readID()), this.in.readByte());
        }
        String strRelease = this.class2name.get(id);
        if (strRelease == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown-name@0x");
            sb.append(Long.toHexString(id));
            strRelease = StringBuilderCache.release(sb);
        }
        if (strRelease.charAt(0) == '[') {
            Matcher matcher = PATTERN_OBJ_ARRAY.matcher(strRelease);
            if (matcher.matches()) {
                int length = matcher.group(1).length();
                strRelease = matcher.group(2);
                for (int i4 = 0; i4 < length; i4++) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("[]");
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
            Matcher matcher2 = PATTERN_PRIMITIVE_ARRAY.matcher(strRelease);
            if (matcher2.matches()) {
                int length2 = matcher2.group(1).length() - 1;
                char cCharAt = matcher2.group(2).charAt(0);
                int i5 = 0;
                while (true) {
                    byte[] bArr = IPrimitiveArray.SIGNATURES;
                    if (i5 < bArr.length) {
                        if (bArr[i5] == ((byte) cCharAt)) {
                            strRelease = IPrimitiveArray.TYPE[i5];
                            break;
                        }
                        i5++;
                    } else {
                        strRelease = "unknown[]";
                        break;
                    }
                }
                for (int i6 = 0; i6 < length2; i6++) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("[]");
                    strRelease = StringBuilderCache.release(sb3);
                }
            }
        }
        this.handler.addClass(new ClassImpl(id, strRelease, id2, id3, fieldArr, fieldDescriptorArr), j);
    }

    private void readDumpSegments(long j) throws SnapshotException, IOException {
        long jPosition = this.in.position();
        long j2 = j + jPosition;
        while (jPosition < j2) {
            long j3 = jPosition / 1000;
            if (this.monitor.getWorkDone() < j3) {
                if (!this.monitor.isProbablyCanceled()) {
                    this.monitor.totalWorkDone(j3);
                } else {
                    throw new IProgressListener.OperationCanceledException();
                }
            }
            int unsignedByte = this.in.readUnsignedByte();
            if (unsignedByte != 144) {
                if (unsignedByte != 195) {
                    if (unsignedByte != 254) {
                        if (unsignedByte != 255) {
                            switch (unsignedByte) {
                                case 1:
                                    readGC(128, this.idSize);
                                    break;
                                case 2:
                                    readGCWithThreadContext(4, true);
                                    break;
                                case 3:
                                    readGCWithThreadContext(64, true);
                                    break;
                                case 4:
                                    readGCWithThreadContext(128, false);
                                    break;
                                case 5:
                                    readGC(2, 0);
                                    break;
                                case 6:
                                    readGC(16, 4);
                                    break;
                                case 7:
                                    readGC(32, 0);
                                    break;
                                case 8:
                                    readGCThreadObject(256);
                                    break;
                                default:
                                    switch (unsignedByte) {
                                        case 32:
                                            readClassDump(jPosition);
                                            break;
                                        case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                            readInstanceDump(jPosition);
                                            break;
                                        case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                                            readObjectArrayDump(jPosition);
                                            break;
                                        case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                                            readPrimitiveArrayDump(jPosition);
                                            break;
                                        default:
                                            switch (unsignedByte) {
                                                case 137:
                                                    readGC(1, 0);
                                                    break;
                                                case 138:
                                                    readGC(1, 0);
                                                    break;
                                                case 139:
                                                    readGC(1, 0);
                                                    break;
                                                case 140:
                                                    readGC(1, 0);
                                                    break;
                                                case 141:
                                                    readGC(1, 0);
                                                    break;
                                                case 142:
                                                    readGC(1, 8);
                                                    break;
                                                default:
                                                    throw new SnapshotException(MessageUtil.format(Messages.Pass1Parser_Error_InvalidHeapDumpFile, Integer.valueOf(unsignedByte), Long.valueOf(jPosition)));
                                            }
                                    }
                            }
                        } else {
                            readGC(1, 0);
                        }
                    } else {
                        this.in.skipBytes(this.idSize + 4);
                    }
                } else {
                    readPrimitiveArrayNoDataDump(jPosition);
                }
            } else {
                readGC(1, 0);
            }
            jPosition = this.in.position();
        }
    }

    public void read(File file) {
        this.in = new PositionInputStream(new BufferedInputStream(new FileInputStream(file)));
        int iDetermineDumpNumber = determineDumpNumber();
        try {
            AbstractParser.Version version = AbstractParser.readVersion(this.in);
            this.version = version;
            this.handler.addProperty(IHprofParserHandler.VERSION, version.toString());
            int i = this.in.readInt();
            this.idSize = i;
            int i2 = 4;
            if (i != 4 && i != 8) {
                throw new SnapshotException(Messages.Pass1Parser_Error_SupportedDumps);
            }
            this.handler.addProperty("ID_SIZE", String.valueOf(i));
            this.handler.addProperty("CREATION_DATE", String.valueOf(this.in.readLong()));
            long length = file.length();
            long jPosition = this.in.position();
            int i3 = 0;
            while (jPosition < length) {
                if (!this.monitor.isProbablyCanceled()) {
                    this.monitor.totalWorkDone(jPosition / 1000);
                    int unsignedByte = this.in.readUnsignedByte();
                    this.in.skipBytes(i2);
                    long unsignedInt = readUnsignedInt();
                    if (unsignedInt >= 0) {
                        if ((jPosition + unsignedInt) - 9 > length) {
                            this.monitor.sendUserMessage(IProgressListener.Severity.WARNING, MessageUtil.format(Messages.Pass1Parser_Error_invalidHPROFFile, Long.valueOf(unsignedInt), Long.valueOf((length - jPosition) - 9)), null);
                        }
                        if (unsignedByte != 1) {
                            if (unsignedByte != 2) {
                                if (unsignedByte != 4) {
                                    if (unsignedByte != 5) {
                                        if (unsignedByte != 12 && unsignedByte != 28) {
                                            if (unsignedByte == 44) {
                                                i3++;
                                            }
                                            this.in.skipBytes(unsignedInt);
                                        } else {
                                            if (iDetermineDumpNumber == i3) {
                                                readDumpSegments(unsignedInt);
                                            } else {
                                                this.in.skipBytes(unsignedInt);
                                            }
                                            if (unsignedByte == 12) {
                                                i3++;
                                            }
                                        }
                                    } else {
                                        readStackTrace(unsignedInt);
                                    }
                                } else {
                                    readStackFrame(unsignedInt);
                                }
                            } else {
                                readLoadClass();
                            }
                        } else {
                            readString(unsignedInt);
                        }
                        jPosition = this.in.position();
                        i2 = 4;
                    } else {
                        throw new SnapshotException(MessageUtil.format(Messages.Pass1Parser_Error_IllegalRecordLength, Long.valueOf(this.in.position())));
                    }
                } else {
                    throw new IProgressListener.OperationCanceledException();
                }
            }
            if (i3 > iDetermineDumpNumber) {
                if (i3 > 1) {
                    this.monitor.sendUserMessage(IProgressListener.Severity.INFO, MessageUtil.format(Messages.Pass1Parser_Info_UsingDumpIndex, Integer.valueOf(i3), file.getName(), Integer.valueOf(iDetermineDumpNumber)), null);
                }
                if (this.serNum2stackTrace.size() > 0) {
                    dumpThreads();
                    return;
                }
                return;
            }
            throw new SnapshotException(MessageUtil.format(Messages.Pass1Parser_Error_NoHeapDumpIndexFound, Integer.valueOf(i3), file.getName(), Integer.valueOf(iDetermineDumpNumber)));
        } finally {
            try {
                this.in.close();
            } catch (IOException unused) {
            }
        }
    }

    private void readGC(int i, int i2) {
        this.handler.addGCRoot(readID(), 0L, i);
        if (i2 > 0) {
            this.in.skipBytes(i2);
        }
    }

    public Pass1Parser(IHprofParserHandler iHprofParserHandler, SimpleMonitor.Listener listener) {
        this.handler = iHprofParserHandler;
        this.monitor = listener;
    }

    private void readGCWithThreadContext(int i, boolean z) throws IOException {
        long id = readID();
        long j = this.in.readInt();
        Long l = this.thread2id.get(j);
        if (l != null) {
            this.handler.addGCRoot(id, l.longValue(), i);
        } else {
            this.handler.addGCRoot(id, 0L, i);
        }
        if (z) {
            int i2 = this.in.readInt();
            List<JavaLocal> arrayList = this.thread2locals.get(j);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.thread2locals.put(j, arrayList);
            }
            arrayList.add(new JavaLocal(id, i2, i));
        }
    }
}
