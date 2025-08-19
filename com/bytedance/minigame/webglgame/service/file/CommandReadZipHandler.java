package com.bytedance.minigame.webglgame.service.file;

import X.C19819012Zl;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadZipEntryEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CommandReadZipHandler {
    public static final CommandReadZipHandler INSTANCE = new CommandReadZipHandler();

    @JvmStatic
    public static final ReadZipEntryEntity.Result handle(BdpAppContext appContext, ReadZipEntryEntity.Request request) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.filePath;
        String str2 = request.encoding;
        boolean z = request.readAllEntries;
        JSONArray jSONArray = request.entries;
        PathService pathService = (PathService) appContext.getService(PathService.class);
        if (!MglPathUtil.LIZIZ(str)) {
            return new ReadZipEntryEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new ReadZipEntryEntity.Result(ResultType.FAIL);
        }
        if (!pathService.isReadable(finalCanonicalFile)) {
            return new ReadZipEntryEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        ((PkgSources) appContext.getService(PkgSources.class)).syncExtractFile(str);
        if (!finalCanonicalFile.exists()) {
            return new ReadZipEntryEntity.Result(ResultType.NO_SUCH_FILE);
        }
        if (!finalCanonicalFile.isFile()) {
            return new ReadZipEntryEntity.Result(ResultType.NOT_FILE);
        }
        try {
            CommandReadZipHandler commandReadZipHandler = INSTANCE;
            String absolutePath = finalCanonicalFile.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "zipFile.absolutePath");
            return commandReadZipHandler.readZipEntries(absolutePath, str2, jSONArray, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.fil.com35", "h", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("CommandReadZipHandler", e);
            ReadZipEntryEntity.Result result = new ReadZipEntryEntity.Result(ResultType.FAIL);
            result.setThrowable(e);
            return result;
        }
    }

    private final void readAllZipEntries(ZipFile zipFile, String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            try {
                if (!zipEntryNextElement.isDirectory()) {
                    zipEntryNextElement.getName();
                    readBytesFromZipEntry(zipFile, zipEntryNextElement, str, jSONObject);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.fil.com35", "reaalzent6", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("CommandReadZipHandler", e);
                if (0 != 0) {
                    jSONObject2.put((String) null, "readZipEntry:fail unzip entry fail");
                }
            }
        }
    }

    private final void readBytesFromZipEntry(ZipFile zipFile, ZipEntry zipEntry, String str, JSONObject jSONObject) throws JSONException, IOException {
        String name = zipEntry.getName();
        JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "errMsgs");
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        Intrinsics.checkNotNullExpressionValue(inputStream, "zipFile.getInputStream(entry)");
        byte[] bytes = ByteStreamsKt.readBytes(inputStream);
        if (str != null) {
            jSONObject.put(name, C19819012Zl.LIZIZ(bytes, str));
        } else {
            jSONObject.put(name, bytes);
        }
        jSONObject2.put(name, "readZipEntry:ok");
    }

    private final void readSpecifiedZipEntries(ZipFile zipFile, JSONArray jSONArray, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        String str;
        if (jSONArray == null) {
            return;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                Object obj = jSONArray.get(i);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject3 = (JSONObject) obj;
                String string = JSONObjectProtectorUtils.getString(jSONObject3, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                if (string == null) {
                    str = "";
                } else {
                    str = string;
                }
                Object objOpt = jSONObject3.opt("encoding");
                ZipEntry entry = zipFile.getEntry(str);
                if (entry != null && !entry.isDirectory()) {
                    readBytesFromZipEntry(zipFile, entry, (String) objOpt, jSONObject);
                } else {
                    jSONObject2.put(str, "readZipEntry:fail unzip entry fail");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.fil.com35", "reaspe2zent6", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("CommandReadZipHandler", e);
                if (0 != 0) {
                    jSONObject2.put((String) null, "readZipEntry:fail unzip entry fail");
                }
            }
        }
    }

    private final ReadZipEntryEntity.Result readZipEntries(String str, String str2, JSONArray jSONArray, boolean z) throws Throwable {
        ZipFile zipFile;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("errMsgs", jSONObject2);
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(str);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            if (zipFile2 != null) {
            }
            throw th;
        }
        try {
            if (z) {
                readAllZipEntries(zipFile, str2, jSONObject, jSONObject2);
            } else {
                readSpecifiedZipEntries(zipFile, jSONArray, jSONObject, jSONObject2);
            }
            try {
                zipFile.close();
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.web4.se.fil.com35", "reazent6", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("CommandReadZipHandler", e2);
            }
            return new ReadZipEntryEntity.Result(ResultType.SUCCESS, jSONObject);
        } catch (Exception e3) {
            e = e3;
            zipFile2 = zipFile;
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.fil.com35", "reazent6", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("CommandReadZipHandler", e);
            ReadZipEntryEntity.Result result = new ReadZipEntryEntity.Result(ResultType.UNZIP_OPEN_FILE_FAIL);
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                    return result;
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.mi.web4.se.fil.com35", "reazent6", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e("CommandReadZipHandler", e4);
                    return result;
                }
            }
            return result;
        } catch (Throwable th2) {
            th = th2;
            zipFile2 = zipFile;
            try {
                zipFile2.close();
                throw th;
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.web4.se.fil.com35", "reazent6", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("CommandReadZipHandler", e5);
                throw th;
            }
        }
    }
}
