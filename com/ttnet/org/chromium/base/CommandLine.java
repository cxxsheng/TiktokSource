package com.ttnet.org.chromium.base;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public abstract class CommandLine {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final AtomicReference<CommandLine> sCommandLine = new AtomicReference<>();

    public interface Natives {
        void appendSwitch(String str);

        void appendSwitchWithValue(String str, String str2);

        void appendSwitchesAndArguments(String[] strArr);

        String getSwitchValue(String str);

        String[] getSwitchesFlattened();

        boolean hasSwitch(String str);

        void init(String[] strArr);

        void removeSwitch(String str);
    }

    public abstract void appendSwitch(String str);

    public abstract void appendSwitchWithValue(String str, String str2);

    public abstract void appendSwitchesAndArguments(String[] strArr);

    public void destroy() {
    }

    public abstract String[] getCommandLineArguments();

    public abstract String getSwitchValue(String str);

    public abstract Map getSwitches();

    public abstract boolean hasSwitch(String str);

    public boolean isNativeImplementation() {
        return false;
    }

    public abstract void removeSwitch(String str);

    public static class JavaCommandLine extends CommandLine {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public ArrayList<String> mArgs;
        public int mArgsBegin;
        public HashMap<String, String> mSwitches;

        @Override // com.ttnet.org.chromium.base.CommandLine
        public Map<String, String> getSwitches() {
            return new HashMap(this.mSwitches);
        }

        @Override // com.ttnet.org.chromium.base.CommandLine
        public String[] getCommandLineArguments() {
            ArrayList<String> arrayList = this.mArgs;
            return (String[]) arrayList.toArray(new String[arrayList.size()]);
        }

        @Override // com.ttnet.org.chromium.base.CommandLine
        public void appendSwitch(String str) {
            appendSwitchWithValue(str, null);
        }

        @Override // com.ttnet.org.chromium.base.CommandLine
        public void appendSwitchesAndArguments(String[] strArr) {
            appendSwitchesInternal(strArr, 0);
        }

        @Override // com.ttnet.org.chromium.base.CommandLine
        public boolean hasSwitch(String str) {
            return this.mSwitches.containsKey(str);
        }

        @Override // com.ttnet.org.chromium.base.CommandLine
        public String getSwitchValue(String str) {
            String str2 = this.mSwitches.get(str);
            if (str2 == null || str2.isEmpty()) {
                return null;
            }
            return str2;
        }

        public JavaCommandLine(String[] strArr) {
            String str;
            super();
            this.mSwitches = new HashMap<>();
            ArrayList<String> arrayList = new ArrayList<>();
            this.mArgs = arrayList;
            this.mArgsBegin = 1;
            if (strArr != null && strArr.length != 0 && (str = strArr[0]) != null) {
                arrayList.add(str);
                appendSwitchesInternal(strArr, 1);
            } else {
                arrayList.add("");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0047  */
        @Override // com.ttnet.org.chromium.base.CommandLine
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void removeSwitch(java.lang.String r6) {
            /*
                r5 = this;
                java.util.HashMap<java.lang.String, java.lang.String> r0 = r5.mSwitches
                r0.remove(r6)
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "--"
                r1.append(r0)
                r1.append(r6)
                java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                int r0 = r5.mArgsBegin
                int r3 = r0 + (-1)
            L19:
                if (r3 <= 0) goto L55
                java.util.ArrayList<java.lang.String> r0 = r5.mArgs
                java.lang.Object r0 = r0.get(r3)
                java.lang.String r0 = (java.lang.String) r0
                boolean r0 = r0.equals(r4)
                if (r0 != 0) goto L47
                java.util.ArrayList<java.lang.String> r0 = r5.mArgs
                java.lang.Object r2 = r0.get(r3)
                java.lang.String r2 = (java.lang.String) r2
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                r1.append(r4)
                java.lang.String r0 = "="
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                boolean r0 = r2.startsWith(r0)
                if (r0 == 0) goto L52
            L47:
                int r0 = r5.mArgsBegin
                int r0 = r0 + (-1)
                r5.mArgsBegin = r0
                java.util.ArrayList<java.lang.String> r0 = r5.mArgs
                r0.remove(r3)
            L52:
                int r3 = r3 + (-1)
                goto L19
            L55:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ttnet.org.chromium.base.CommandLine.JavaCommandLine.removeSwitch(java.lang.String):void");
        }

        private void appendSwitchesInternal(String[] strArr, int i) {
            String str;
            boolean z = true;
            for (String str2 : strArr) {
                if (i > 0) {
                    i--;
                } else {
                    if (str2.equals("--")) {
                        z = false;
                    } else if (z && str2.startsWith("--")) {
                        String[] strArrSplit = str2.split("=", 2);
                        if (strArrSplit.length > 1) {
                            str = strArrSplit[1];
                        } else {
                            str = null;
                        }
                        appendSwitchWithValue(strArrSplit[0].substring(2), str);
                    }
                    this.mArgs.add(str2);
                }
            }
        }

        @Override // com.ttnet.org.chromium.base.CommandLine
        public void appendSwitchWithValue(String str, String str2) {
            String str3;
            HashMap<String, String> map = this.mSwitches;
            if (str2 == null) {
                str3 = "";
            } else {
                str3 = str2;
            }
            map.put(str, str3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("--");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (str2 != null && !str2.isEmpty()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("=");
                sb2.append(str2);
                strRelease = StringBuilderCache.release(sb2);
            }
            ArrayList<String> arrayList = this.mArgs;
            int i = this.mArgsBegin;
            this.mArgsBegin = i + 1;
            arrayList.add(i, strRelease);
        }
    }

    public static class NativeCommandLine extends CommandLine {
        public static final /* synthetic */ boolean $assertionsDisabled = false;

        @Override // com.ttnet.org.chromium.base.CommandLine
        public String[] getCommandLineArguments() {
            return null;
        }

        @Override // com.ttnet.org.chromium.base.CommandLine
        public boolean isNativeImplementation() {
            return true;
        }

        @Override // com.ttnet.org.chromium.base.CommandLine
        public void destroy() {
            throw new IllegalStateException("Can't destroy native command line after startup");
        }

        @Override // com.ttnet.org.chromium.base.CommandLine
        public Map<String, String> getSwitches() {
            HashMap map = new HashMap();
            String[] switchesFlattened = CommandLineJni.get().getSwitchesFlattened();
            for (int i = 0; i < switchesFlattened.length; i += 2) {
                map.put(switchesFlattened[i], switchesFlattened[i + 1]);
            }
            return map;
        }

        @Override // com.ttnet.org.chromium.base.CommandLine
        public void appendSwitch(String str) {
            CommandLineJni.get().appendSwitch(str);
        }

        @Override // com.ttnet.org.chromium.base.CommandLine
        public void appendSwitchesAndArguments(String[] strArr) {
            CommandLineJni.get().appendSwitchesAndArguments(strArr);
        }

        @Override // com.ttnet.org.chromium.base.CommandLine
        public void removeSwitch(String str) {
            CommandLineJni.get().removeSwitch(str);
        }

        public NativeCommandLine(String[] strArr) {
            super();
            CommandLineJni.get().init(strArr);
        }

        @Override // com.ttnet.org.chromium.base.CommandLine
        public String getSwitchValue(String str) {
            return CommandLineJni.get().getSwitchValue(str);
        }

        @Override // com.ttnet.org.chromium.base.CommandLine
        public boolean hasSwitch(String str) {
            return CommandLineJni.get().hasSwitch(str);
        }

        @Override // com.ttnet.org.chromium.base.CommandLine
        public void appendSwitchWithValue(String str, String str2) {
            Natives natives = CommandLineJni.get();
            if (str2 == null) {
                str2 = "";
            }
            natives.appendSwitchWithValue(str, str2);
        }
    }

    public CommandLine() {
    }

    public static void reset() {
        setInstance(null);
    }

    public static void enableNativeProxy() {
        sCommandLine.set(new NativeCommandLine(getJavaSwitchesOrNull()));
    }

    public static CommandLine getInstance() {
        return sCommandLine.get();
    }

    public static boolean isInitialized() {
        if (sCommandLine.get() != null) {
            return true;
        }
        return false;
    }

    public static String[] getJavaSwitchesOrNull() {
        CommandLine commandLine = sCommandLine.get();
        if (commandLine != null) {
            return commandLine.getCommandLineArguments();
        }
        return null;
    }

    public static void setInstanceForTesting(CommandLine commandLine) {
        setInstance(commandLine);
    }

    public static void init(String[] strArr) {
        setInstance(new JavaCommandLine(strArr));
    }

    public static void initFromFile(String str) throws IOException {
        String[] strArr;
        char[] fileAsUtf8 = readFileAsUtf8(str);
        if (fileAsUtf8 == null) {
            strArr = null;
        } else {
            strArr = tokenizeQuotedArguments(fileAsUtf8);
        }
        init(strArr);
    }

    public static void setInstance(CommandLine commandLine) {
        CommandLine andSet = sCommandLine.getAndSet(commandLine);
        if (andSet != null) {
            andSet.destroy();
        }
    }

    public static char[] readFileAsUtf8(String str) throws IOException {
        File file = new File(str);
        try {
            FileReader fileReader = new FileReader(file);
            try {
                char[] cArr = new char[(int) file.length()];
                char[] cArrCopyOfRange = Arrays.copyOfRange(cArr, 0, fileReader.read(cArr));
                fileReader.close();
                return cArrCopyOfRange;
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static String[] tokenizeQuotedArguments(char[] cArr) {
        if (cArr.length <= 65536) {
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = null;
            char c = 0;
            for (char c2 : cArr) {
                if ((c != 0 || (c2 != '\'' && c2 != '\"')) && c2 != c) {
                    if (c == 0 && Character.isWhitespace(c2)) {
                        if (sb != null) {
                            arrayList.add(sb.toString());
                            sb = null;
                        }
                    } else {
                        if (sb == null) {
                            sb = new StringBuilder();
                        }
                        sb.append(c2);
                    }
                } else if (sb != null && sb.length() > 0 && sb.charAt(sb.length() - 1) == '\\') {
                    sb.setCharAt(sb.length() - 1, c2);
                } else if (c == 0) {
                    c = c2;
                } else {
                    c = 0;
                }
            }
            if (sb != null) {
                arrayList.add(sb.toString());
            }
            return (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Flags file too big: ");
        sb2.append(cArr.length);
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    public String getSwitchValue(String str, String str2) {
        String switchValue = getSwitchValue(str);
        if (!TextUtils.isEmpty(switchValue)) {
            return switchValue;
        }
        return str2;
    }
}
