package com.bytedance.crash.crash;

import X.AbstractC1265860iw9;
import X.C1252350iaM;
import X.C1263980it7;
import X.C1264300itd;
import X.C1264940iuf;
import X.C1264990iuk;
import X.C1265250ivA;
import X.C1265280ivD;
import X.C1265330ivI;
import X.C1265350ivK;
import X.C1265370ivM;
import X.C1265380ivN;
import X.C1265400ivP;
import X.C1265410ivQ;
import X.C1265440ivT;
import X.C1265480ivX;
import X.C1265600ivj;
import X.C1268740j0n;
import X.InterfaceC1264110itK;
import Y.AComparatorS80S0000000_27;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.dumper.MemoryInfo;
import com.bytedance.crash.dumper.Scraps;
import com.bytedance.crash.entity.CrashBody;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public abstract class CrashSummary implements Comparable {
    public final long mCrashTime;
    public final CrashType mCrashType;
    public final File mDirectory;
    public final int mPid;
    public final String mProcessName;
    public String mStackTrace;
    public final long mStartTime;
    public final String mThreadName;
    public final int mTid;
    public final long sAppStartUpTime;

    public abstract void appendSpecialFilter(JSONObject jSONObject);

    public abstract void assemblySpecialCrashBody(CrashBody crashBody, Header header);

    public JSONObject getOriginalBody(JSONObject jSONObject) {
        return jSONObject;
    }

    public abstract String loadStackTrace();

    public long getCrashTime() {
        return this.mCrashTime;
    }

    public CrashType getCrashType() {
        return this.mCrashType;
    }

    public int getPid() {
        return this.mPid;
    }

    public String getProcessName() {
        return this.mProcessName;
    }

    public String getStackTrace() {
        return this.mStackTrace;
    }

    public long getStartTime() {
        return this.mStartTime;
    }

    public String getThreadName() {
        return this.mThreadName;
    }

    public int getTid() {
        return this.mTid;
    }

    private void deleteDirectory() throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete directory=");
        sb.append(this.mDirectory.getAbsolutePath());
        StringBuilderCache.release(sb);
        C1265480ivX.LJ(this.mDirectory);
        if (this.mDirectory.exists()) {
            C1265480ivX.LIZLLL(this.mDirectory, "upload_state.inf");
        }
    }

    public List<File> getAttachmentFileList() {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = this.mDirectory.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                String name = file.getName();
                if (!name.endsWith(".summary") && !name.endsWith(".json") && !name.endsWith(".inf")) {
                    arrayList.add(file);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean checkIfNeedUpload() throws java.io.IOException {
        /*
            r9 = this;
            java.io.File r8 = new java.io.File
            java.io.File r1 = r9.mDirectory
            java.lang.String r0 = "upload_state.inf"
            r8.<init>(r1, r0)
            boolean r0 = r8.exists()
            r7 = 1
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "checkIfNeedUpload"
            java.lang.String r1 = "c.b.cr.cr.CrashSummary"
            r3 = 0
            if (r0 == 0) goto L50
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L28
            r0.<init>(r8)     // Catch: java.lang.Exception -> L28
            int r2 = r0.read()     // Catch: java.lang.Exception -> L28
            r0.close()     // Catch: java.lang.Exception -> L26
            goto L2d
        L26:
            r0 = move-exception
            goto L2a
        L28:
            r0 = move-exception
            r2 = 0
        L2a:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r4, r5, r6)
        L2d:
            r0 = 2
            if (r2 < 0) goto L4d
            if (r2 < r0) goto L4e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "upload failed, retry count is"
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r0 = "."
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>()
            X.C1263980it7.LIZJ(r1, r0)
        L4d:
            return r3
        L4e:
            int r3 = r2 + 1
        L50:
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> L5c
            r0.<init>(r8)     // Catch: java.lang.Exception -> L5c
            r0.write(r3)     // Catch: java.lang.Exception -> L5c
            r0.close()     // Catch: java.lang.Exception -> L5c
            return r7
        L5c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r4, r5, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.crash.crash.CrashSummary.checkIfNeedUpload():boolean");
    }

    public Header assemblyCrashHeader(C1265600ivj c1265600ivj) {
        return Header.createCrashHeader(c1265600ivj, this.mStartTime, this.mCrashTime, this.mCrashType, this.mPid, this.mDirectory);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        long j = this.mCrashTime - ((CrashSummary) obj).mCrashTime;
        if (j > 0) {
            return -1;
        }
        if (j < 0) {
            return 1;
        }
        return 0;
    }

    private void setInnerAid(JSONObject jSONObject) throws JSONException {
        String strValueOf;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("filters");
        if (jSONObjectOptJSONObject != null) {
            strValueOf = String.valueOf(jSONObjectOptJSONObject.opt("aid"));
        } else {
            strValueOf = "";
        }
        C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "aid", strValueOf);
        C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject, "aid", 2010);
    }

    public static CrashSummary loadFromDirectory(File file) {
        String strLJFF;
        boolean z;
        boolean z2;
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: X.0ixP
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str) {
                return str.endsWith(".summary");
            }
        });
        if (fileArrListFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            NativeCrashSummary nativeCrashSummaryLoad = NativeCrashSummary.load(file2);
            if (nativeCrashSummaryLoad != null) {
                arrayList.add(nativeCrashSummaryLoad);
            }
            String str = C1265330ivI.c;
            if (file2.getName().equals(C1265330ivI.c) && (strLJFF = C1265480ivX.LJFF(file2)) != null) {
                try {
                    Matcher matcher = C1265330ivI.d.matcher(strLJFF);
                    if (matcher.find() && matcher.groupCount() == 10) {
                        String strGroup = matcher.group(10);
                        if (!TextUtils.isEmpty(strGroup)) {
                            long j = Long.parseLong(matcher.group(1));
                            long j2 = Long.parseLong(matcher.group(2));
                            long j3 = Long.parseLong(matcher.group(3));
                            String strGroup2 = matcher.group(4);
                            String strGroup3 = matcher.group(5);
                            int i = Integer.parseInt(matcher.group(6));
                            int i2 = Integer.parseInt(matcher.group(7));
                            if (Integer.parseInt(matcher.group(8)) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (Integer.parseInt(matcher.group(9)) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            arrayList.add(new C1265330ivI(file2.getParentFile(), j, j2, j3, strGroup2, strGroup3, i, i2, z, strGroup, z2));
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.cr.JavaCrashSummary", "lo", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LIZJ("NPTH_JAVA_SUMMARY", th);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Collections.sort(arrayList, new AComparatorS80S0000000_27(6));
        return (CrashSummary) arrayList.get(0);
    }

    public CrashBody assemblyCrashBody(C1265600ivj c1265600ivj) throws JSONException, IOException {
        Header headerCreateCrashHeader = Header.createCrashHeader(c1265600ivj, this.mStartTime, this.mCrashTime, this.mCrashType, this.mPid, this.mDirectory);
        CrashBody crashBody = new CrashBody();
        try {
            crashBody.put("pid", Integer.valueOf(this.mPid));
            crashBody.put("tid", Integer.valueOf(this.mTid));
            crashBody.put("crash_time", Long.valueOf(this.mCrashTime));
            crashBody.put("crash_thread_name", this.mThreadName);
            crashBody.put("process_name", this.mProcessName);
            crashBody.put("app_start_time", Long.valueOf(this.mStartTime));
            crashBody.put("app_start_up_time", Long.valueOf(this.sAppStartUpTime));
            crashBody.put("jiffy", Long.valueOf(headerCreateCrashHeader.getJiffy()));
            crashBody.put("has_dump", "true");
            C1265410ivQ.LJIIIZ(crashBody.getJson(), "business", C1264990iuk.LJII);
            crashBody.put("data", this.mStackTrace);
            crashBody.put("crash_md5", C1264300itd.LIZ(this.mStackTrace));
            int i = C1265440ivT.LJIIIZ;
            if (i == 1) {
                if (C1265440ivT.LJIILIIL) {
                    i = 2;
                } else {
                    i = 1;
                }
            }
            crashBody.put("launch_mode", Integer.valueOf(i));
            crashBody.put("launch_time", Long.valueOf(C1265440ivT.LJIIJ));
            crashBody.put("session_id", headerCreateCrashHeader.getJson().opt("session_id"));
            loadCrashInfo(crashBody.getJson(), headerCreateCrashHeader.getJson(), this.mDirectory);
            C1265250ivA.LIZ(headerCreateCrashHeader.getJson(), crashBody.getJson(), this.mDirectory);
            assemblyCrashBodyAfterFilter(crashBody.getJson(), this.mDirectory);
            assemblySpecialCrashBody(crashBody, headerCreateCrashHeader);
            appendSpecialFilter(crashBody.getJson());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.cr.CrashSummary", "assemblyCrashBody", "java/lang/Throwable", ProfileManager.VERSION);
            C1263980it7.LIZLLL(th);
        }
        crashBody.setHeader(headerCreateCrashHeader);
        return crashBody;
    }

    public static void assemblyCrashBodyAfterFilter(JSONObject jSONObject, File file) {
        BufferedReader bufferedReader;
        String line;
        NativeBridge.LJJJ(file.getAbsolutePath());
        File file2 = new File(file, "maps_size.txt");
        if (file2.exists()) {
            try {
                bufferedReader = new BufferedReader(new FileReader(file2));
                line = bufferedReader.readLine();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.dumper.MemoryInfo", "packTaggedMapsSize", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (line != null) {
                String[] strArrSplit = line.trim().split(" ");
                if (strArrSplit.length >= 2) {
                    JSONArray jSONArray = new JSONArray();
                    while (true) {
                        String line2 = bufferedReader.readLine();
                        if (line2 == null) {
                            break;
                        }
                        String[] strArrSplit2 = line2.trim().split(" ");
                        if (strArrSplit2.length == strArrSplit.length) {
                            JSONObject jSONObject2 = new JSONObject();
                            for (int i = 0; i < strArrSplit.length; i++) {
                                jSONObject2.put(strArrSplit[i], strArrSplit2[i]);
                            }
                            jSONArray.put(jSONObject2);
                        }
                    }
                    bufferedReader.close();
                    jSONObject.put("tagged_maps_size", jSONArray);
                    FileUtils.deleteFile(file2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052 A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:23:0x0056, B:19:0x003e, B:21:0x0052), top: B:37:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003e A[EXC_TOP_SPLITTER, PHI: r4
      0x003e: PHI (r4v10 org.json.JSONObject) = (r4v0 org.json.JSONObject), (r4v3 org.json.JSONObject), (r4v3 org.json.JSONObject) binds: [B:7:0x001f, B:16:0x0038, B:17:0x003a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean upload(X.C1265600ivj r11, org.json.JSONObject r12) {
        /*
            r10 = this;
            boolean r0 = r10.checkIfNeedUpload()
            r2 = 0
            if (r0 != 0) goto Lb
            r10.deleteDirectory()
            return r2
        Lb:
            java.io.File r3 = new java.io.File
            java.io.File r1 = r10.mDirectory
            java.lang.String r0 = "upload.json"
            r3.<init>(r1, r0)
            java.lang.String r0 = X.C1265480ivX.LJFF(r3)
            java.lang.String r7 = "1"
            java.lang.String r6 = "up"
            java.lang.String r5 = "c.b.cr.cr.CrashSummary"
            r4 = 0
            if (r0 == 0) goto L3e
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch: org.json.JSONException -> L2f
            r8.<init>(r0)     // Catch: org.json.JSONException -> L2f
            java.lang.String r0 = "header"
            org.json.JSONObject r4 = r8.optJSONObject(r0)     // Catch: org.json.JSONException -> L2d
            goto L36
        L2d:
            r1 = move-exception
            goto L31
        L2f:
            r1 = move-exception
            r8 = r4
        L31:
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)
        L36:
            r1 = r4
            r4 = r8
            if (r4 == 0) goto L3e
            if (r1 == 0) goto L3e
            r0 = 0
            goto L56
        L3e:
            com.bytedance.crash.entity.CrashBody r0 = r10.assemblyCrashBody(r11)     // Catch: java.lang.Throwable -> L85
            org.json.JSONObject r4 = r0.getJson()     // Catch: java.lang.Throwable -> L85
            org.json.JSONObject r1 = r0.getHeaderJson()     // Catch: java.lang.Throwable -> L85
            java.lang.String r0 = "filters"
            org.json.JSONObject r0 = X.C1265410ivQ.LJ(r0, r4)     // Catch: java.lang.Throwable -> L85
            if (r12 == 0) goto L55
            X.C1265410ivQ.LIZLLL(r0, r12)     // Catch: java.lang.Throwable -> L85
        L55:
            r0 = 1
        L56:
            boolean r9 = r10.beforeUpload(r11, r4)     // Catch: java.lang.Throwable -> L85
            if (r9 != 0) goto L91
            java.lang.String r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r4)     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L65
            X.C1265480ivX.LJI(r3, r8)     // Catch: java.lang.Throwable -> L83
        L65:
            com.bytedance.crash.CrashType r0 = r10.mCrashType     // Catch: java.lang.Throwable -> L83
            java.lang.String r3 = com.bytedance.crash.upload.UploaderUrl.getUrlByCrashTypeAndHeader(r0, r1)     // Catch: java.lang.Throwable -> L83
            com.bytedance.crash.CrashType r0 = r10.mCrashType     // Catch: java.lang.Throwable -> L83
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L83
            com.bytedance.crash.CrashType r0 = r10.mCrashType     // Catch: java.lang.Throwable -> L83
            java.lang.String r1 = r0.getName()     // Catch: java.lang.Throwable -> L83
            java.util.List r0 = r10.getAttachmentFileList()     // Catch: java.lang.Throwable -> L83
            X.0IPV r0 = com.bytedance.crash.upload.CrashUploader.uploadCrashLogWithAttachment(r1, r3, r8, r0)     // Catch: java.lang.Throwable -> L83
            boolean r2 = r0.LIZ()     // Catch: java.lang.Throwable -> L83
            goto L91
        L83:
            r1 = move-exception
            goto L86
        L85:
            r1 = move-exception
        L86:
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)
            java.lang.String r0 = "upload exception"
            X.C1263980it7.LIZJ(r0, r1)
            r9 = 0
        L91:
            r10.afterUpload(r4, r2, r9)
            java.io.File r0 = r10.mDirectory
            r0.getAbsolutePath()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.crash.crash.CrashSummary.upload(X.0ivj, org.json.JSONObject):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean beforeUpload(X.C1265600ivj r18, org.json.JSONObject r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 805
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.crash.crash.CrashSummary.beforeUpload(X.0ivj, org.json.JSONObject):boolean");
    }

    private void afterUpload(JSONObject jSONObject, boolean z, boolean z2) {
        if (!z) {
            if (!z2) {
                return;
            }
        } else {
            try {
                C1264940iuf.LIZLLL(this.mProcessName, this.mStartTime, this.mCrashTime, this.mCrashType);
                AbstractC1265860iw9.LIZIZ(this.mCrashType, jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.cr.CrashSummary", "afterUpload", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        deleteDirectory();
        File file = C1265280ivD.LJIIIIZZ;
        if (file != null) {
            FileUtils.deleteFile(file);
        }
    }

    public void loadCrashInfo(JSONObject jSONObject, JSONObject jSONObject2, File file) throws JSONException, IOException, NumberFormatException {
        InterfaceC1264110itK bodyDumper;
        MemoryInfo.LIZIZ(jSONObject, file);
        C1268740j0n.LIZLLL(file, jSONObject);
        C1265370ivM.LJ(jSONObject, file);
        C1265400ivP.LIZJ(jSONObject, file);
        C1252350iaM.LJIIIZ(jSONObject, file);
        C1265440ivT.LJI(file, jSONObject);
        String strLJFF = C1265480ivX.LJFF(new File(file, "all_thread_stacks.json"));
        if (strLJFF != null) {
            try {
                C1265410ivQ.LIZLLL(jSONObject, new JSONObject(strLJFF));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.dumper.JavaStack", "pushAllStackTo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        Scraps.pushTo(jSONObject, file);
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor != null && (bodyDumper = appMonitor.getBodyDumper()) != null) {
            ((C1265380ivN) bodyDumper).LIZLLL(jSONObject, jSONObject2, file);
        }
        C1265350ivK.LIZJ(jSONObject, file);
    }

    public CrashSummary(File file, CrashType crashType, long j, long j2, long j3, String str, String str2, int i, int i2) {
        this.mDirectory = file;
        this.mCrashType = crashType;
        this.mStartTime = j;
        this.sAppStartUpTime = j2;
        this.mCrashTime = j3;
        this.mProcessName = str;
        this.mThreadName = str2;
        this.mPid = i;
        this.mTid = i2;
    }
}
