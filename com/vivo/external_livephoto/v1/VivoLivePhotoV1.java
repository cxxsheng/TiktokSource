package com.vivo.external_livephoto.v1;

import X.C1789750wZ8;
import X.C21693619oR;
import X.C2177281A2x;
import X.C2177291A2y;
import X.InterfaceC1789740wZ7;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.FileUtils;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.vivo.external_livephoto.LivePhotoConstants;
import com.vivo.external_livephoto.utils.MotionPhotoUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes41.dex */
public class VivoLivePhotoV1 implements InterfaceC1789740wZ7 {
    public static final String TAG = "VivoLivePhotoV1";
    public final Context mContext;
    public String mRootPath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath();

    /* renamed from: com_vivo_external_livephoto_v1_VivoLivePhotoV1_-209944437_android_content_ContentResolver_update, reason: not valid java name */
    public static int m1109x9d8f62fb(ContentResolver contentResolver, Uri uri, ContentValues contentValues, Bundle bundle) {
        if (HeliosOptimize.shouldSkip(240018, contentResolver)) {
            return contentResolver.update(uri, contentValues, bundle);
        }
        Object[] objArr = {uri, contentValues, bundle};
        if (HeliosOptimize.shouldSkip(240018, contentResolver, objArr)) {
            return contentResolver.update(uri, contentValues, bundle);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Landroid/content/ContentValues;Landroid/os/Bundle;)I");
        extraInfo.setHashTokenValue(-209944437);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240018, "android/content/ContentResolver", "update", contentResolver, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver.update(uri, contentValues, bundle);
    }

    public /* bridge */ /* synthetic */ int encode(String str, String str2, Uri uri, Uri uri2, long j) {
        return -1;
    }

    @Override // X.InterfaceC1789740wZ7
    public /* bridge */ /* synthetic */ int encode(String str, String str2, InputStream inputStream, InputStream inputStream2, long j) {
        return -1;
    }

    public String exportImage(Uri uri, String str, String str2) {
        return "";
    }

    public C2177281A2x getVideoPlayerInfo(String str, FileInputStream fileInputStream) {
        return null;
    }

    public boolean isLivePhotoHasValidPath(Uri uri) {
        return true;
    }

    private String getLivePhotoHashCode() {
        return String.format("%-28s", String.valueOf(System.currentTimeMillis())).replace(' ', '0');
    }

    @Override // X.InterfaceC1789740wZ7
    public boolean isDeviceSupportLivePhoto() {
        System.currentTimeMillis();
        int i = MotionPhotoUtils.SUPPORT;
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        return ((HashSet) InterfaceC1789740wZ7.LIZ).contains(MotionPhotoUtils.PRODUCT);
    }

    static {
        Set<String> set = InterfaceC1789740wZ7.LIZ;
        ((HashSet) set).add("PD2323");
        ((HashSet) set).add("PD2334");
        ((HashSet) set).add("PD2344");
        ((HashSet) set).add("PD2241");
        ((HashSet) set).add("PD2242");
        ((HashSet) set).add("PD2227");
        ((HashSet) set).add("PD2309");
        ((HashSet) set).add("PD2324");
        ((HashSet) set).add("PD2324HA");
        ((HashSet) set).add("PD2359");
        ((HashSet) set).add("PD2366");
        ((HashSet) set).add("PD2303");
        ((HashSet) set).add("PD2337");
        ((HashSet) set).add("PD2307");
        ((HashSet) set).add("PD2329");
        ((HashSet) set).add("PD2362");
        ((HashSet) set).add("PD2364");
        ((HashSet) set).add("PD2406");
        ((HashSet) set).add("PD2429");
        ((HashSet) set).add("PD2430");
        ((HashSet) set).add("PD2405");
        ((HashSet) set).add("PD2415");
        ((HashSet) set).add("PD2419");
        ((HashSet) set).add("PD2266");
        ((HashSet) set).add("PD2338");
        ((HashSet) set).add("PD2339");
        ((HashSet) set).add("PD2339FA");
        ((HashSet) set).add("PD2403");
    }

    private String queryLivePhoto(String str) {
        return (String) C21693619oR.LIZJ(str);
    }

    public VivoLivePhotoV1(Context context) {
        this.mContext = context;
    }

    @Override // X.InterfaceC1789740wZ7
    public boolean isLivePhoto(String str) {
        System.currentTimeMillis();
        String strQueryLivePhoto = queryLivePhoto(str);
        int i = MotionPhotoUtils.SUPPORT;
        return !TextUtils.isEmpty(strQueryLivePhoto);
    }

    @Override // X.InterfaceC1789740wZ7
    public boolean isLivePhoto(Uri uri) throws Throwable {
        System.currentTimeMillis();
        C2177291A2y c2177291A2yQueryLivePhoto = MotionPhotoUtils.queryLivePhoto(this.mContext, uri);
        if (c2177291A2yQueryLivePhoto != null && !TextUtils.isEmpty(c2177291A2yQueryLivePhoto.LIZJ)) {
            return true;
        }
        return false;
    }

    public boolean isLivePhotoHasValidPath(String str) {
        C1789750wZ8 c1789750wZ8Decode;
        if (!isLivePhoto(str) || (c1789750wZ8Decode = decode(str)) == null || TextUtils.isEmpty(c1789750wZ8Decode.LIZ) || TextUtils.isEmpty(c1789750wZ8Decode.LIZIZ)) {
            return false;
        }
        return true;
    }

    public C1789750wZ8 decode(Uri uri) throws Throwable {
        C2177291A2y c2177291A2yQueryVideoByHash;
        System.currentTimeMillis();
        C2177291A2y c2177291A2yQueryLivePhoto = MotionPhotoUtils.queryLivePhoto(this.mContext, uri);
        if (c2177291A2yQueryLivePhoto == null || TextUtils.isEmpty(c2177291A2yQueryLivePhoto.LIZJ) || (c2177291A2yQueryVideoByHash = queryVideoByHash(c2177291A2yQueryLivePhoto.LIZJ)) == null) {
            return null;
        }
        C1789750wZ8 c1789750wZ8 = new C1789750wZ8();
        c1789750wZ8.LIZ = c2177291A2yQueryLivePhoto.LIZIZ;
        c1789750wZ8.LIZIZ = c2177291A2yQueryVideoByHash.LIZIZ;
        return c1789750wZ8;
    }

    public boolean isSupportMimeType(String str) {
        String lowerCase = str.trim().toLowerCase();
        if (!LivePhotoConstants.Mime.MP4.value().equals(lowerCase) && !LivePhotoConstants.Mime.JPEG.value().equals(lowerCase)) {
            return false;
        }
        return true;
    }

    public C1789750wZ8 decode(String str) {
        C2177291A2y c2177291A2yQueryVideoByHash;
        System.currentTimeMillis();
        String str2 = (String) C21693619oR.LIZJ(str);
        if (TextUtils.isEmpty(str2) || (c2177291A2yQueryVideoByHash = queryVideoByHash(str2)) == null) {
            return null;
        }
        C1789750wZ8 c1789750wZ8 = new C1789750wZ8();
        c1789750wZ8.LIZ = str;
        c1789750wZ8.LIZIZ = c2177291A2yQueryVideoByHash.LIZIZ;
        int i = MotionPhotoUtils.SUPPORT;
        return c1789750wZ8;
    }

    public List<String> queryLivePhoto(ContentResolver contentResolver) {
        Object objValueOf;
        ArrayList arrayList = new ArrayList();
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        try {
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "live_photo", "_data"}, "live_photo is not null AND live_photo != 0 ", null, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryLivePhotoVideo2 cursor.getCount = ");
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                objValueOf = "Null";
            } else {
                objValueOf = Integer.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount());
            }
            sb.append(objValueOf);
            sb.append(" videos: ");
            sb.append(arrayList);
            StringBuilderCache.release(sb);
        } catch (Exception unused) {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
            }
        } catch (Throwable th) {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            throw th;
        }
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
            return arrayList;
        }
        while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(0);
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(1);
            arrayList.add(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(2));
        }
        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
        return arrayList;
    }

    public HashMap<String, String> queryLivePhotoVideo(ContentResolver contentResolver) {
        Object objValueOf;
        HashMap<String, String> map = new HashMap<>();
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        try {
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "live_photo", "_data"}, "live_photo is not null AND live_photo != 0 AND live_photo NOT LIKE 'compress_video%' AND live_photo NOT LIKE 'slim_video%'", null, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryLivePhotoVideo cursor.getCount = ");
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                objValueOf = "Null";
            } else {
                objValueOf = Integer.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount());
            }
            sb.append(objValueOf);
            StringBuilderCache.release(sb);
        } catch (Exception unused) {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
            }
        } catch (Throwable th) {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            throw th;
        }
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
            return map;
        }
        while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(0);
            map.put(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(1), cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(2));
        }
        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
        return map;
    }

    public C2177291A2y queryVideoByHash(String str) throws Throwable {
        Cursor cursor = null;
        try {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.mContext.getContentResolver(), MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "owner_package_name"}, "live_photo =?", new String[]{str}, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                        C2177291A2y c2177291A2y = new C2177291A2y();
                        c2177291A2y.LIZ = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(0);
                        c2177291A2y.LIZIZ = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(1);
                        c2177291A2y.LIZJ = str;
                        c2177291A2y.LIZLLL = str;
                        MotionPhotoUtils.closeSilently(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
                        return c2177291A2y;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                    MotionPhotoUtils.closeSilently(cursor);
                    throw th;
                }
            }
            MotionPhotoUtils.closeSilently(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void updateMediaStore(Uri uri, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("live_photo", str);
        m1109x9d8f62fb(this.mContext.getContentResolver(), uri, contentValues, null);
    }

    private void writeHashCode(String str, OutputStream outputStream, boolean z) throws IOException {
        HashMap map = new HashMap();
        map.put("com.android.camera.livephoto", str);
        C21693619oR.LIZIZ(outputStream, map, z);
    }

    @Override // X.InterfaceC1789740wZ7
    public C1789750wZ8 decode(String str, String str2, String str3) {
        return copyLivePhotoToDes(decode(str), str2, str3);
    }

    @Override // X.InterfaceC1789740wZ7
    public C1789750wZ8 decode(Uri uri, String str, String str2) {
        return copyLivePhotoToDes(decode(uri), str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.Closeable, java.io.FileInputStream, java.io.InputStream] */
    private C1789750wZ8 copyLivePhotoToDes(C1789750wZ8 c1789750wZ8, String str, String str2) throws Throwable {
        OutputStream outputStream;
        OutputStream outputStream2;
        ?? fileInputStream;
        OutputStream outputStreamNewOutputStream = null;
        if (c1789750wZ8 == null) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(c1789750wZ8.LIZIZ);
        } catch (FileNotFoundException | IOException unused) {
            outputStream2 = null;
        } catch (Throwable th) {
            th = th;
            outputStream = null;
        }
        try {
            outputStreamNewOutputStream = Files.newOutputStream(new File(str, str2).toPath(), new OpenOption[0]);
            FileUtils.copy((InputStream) fileInputStream, outputStreamNewOutputStream);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(File.separator);
            sb.append(str2);
            c1789750wZ8.LIZIZ = StringBuilderCache.release(sb);
            MotionPhotoUtils.closeSilently(fileInputStream);
            MotionPhotoUtils.closeSilently(outputStreamNewOutputStream);
            return c1789750wZ8;
        } catch (FileNotFoundException | IOException unused2) {
            outputStream2 = outputStreamNewOutputStream;
            outputStreamNewOutputStream = fileInputStream;
            MotionPhotoUtils.closeSilently(outputStreamNewOutputStream);
            MotionPhotoUtils.closeSilently(outputStream2);
            return c1789750wZ8;
        } catch (Throwable th2) {
            th = th2;
            outputStream = outputStreamNewOutputStream;
            outputStreamNewOutputStream = fileInputStream;
            MotionPhotoUtils.closeSilently(outputStreamNewOutputStream);
            MotionPhotoUtils.closeSilently(outputStream);
            throw th;
        }
    }

    private Uri insertMediaToDatabase(String str, Uri uri, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", str);
        int iIndexOf = str.indexOf(this.mRootPath);
        int iLastIndexOf = str.lastIndexOf("/");
        int length = iIndexOf + this.mRootPath.length() + 1;
        int i = iLastIndexOf + 1;
        contentValues.put("relative_path", str.substring(length, i));
        contentValues.put("_display_name", str.substring(i));
        contentValues.put("live_photo", str2);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(this.mContext.getContentResolver(), uri, contentValues);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String exportImage(String str, String str2, String str3) throws Throwable {
        OutputStream outputStream;
        OutputStream outputStream2;
        InputStream inputStreamNewInputStream;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(File.separator);
        sb.append(str3);
        sb.append(LivePhotoConstants.Suffix.JPEG.value());
        String strRelease = StringBuilderCache.release(sb);
        try {
            long jLJ = C21693619oR.LJ(str);
            long length = new File(str).length();
            OutputStream outputStreamNewOutputStream = null;
            try {
                inputStreamNewInputStream = Files.newInputStream(FileSystems.getDefault().getPath(str, new String[0]), new OpenOption[0]);
            } catch (IOException unused) {
                outputStream2 = null;
            } catch (Throwable th) {
                th = th;
                outputStream = null;
            }
            try {
                outputStreamNewOutputStream = Files.newOutputStream(FileSystems.getDefault().getPath(strRelease, new String[0]), StandardOpenOption.CREATE);
                MotionPhotoUtils.copyStream(inputStreamNewInputStream, outputStreamNewOutputStream, length - jLJ);
                MotionPhotoUtils.closeSilently(inputStreamNewInputStream);
                MotionPhotoUtils.closeSilently(outputStreamNewOutputStream);
                return strRelease;
            } catch (IOException unused2) {
                outputStream2 = outputStreamNewOutputStream;
                outputStreamNewOutputStream = inputStreamNewInputStream;
                MotionPhotoUtils.closeSilently(outputStreamNewOutputStream);
                MotionPhotoUtils.closeSilently(outputStream2);
                return str;
            } catch (Throwable th2) {
                th = th2;
                outputStream = outputStreamNewOutputStream;
                outputStreamNewOutputStream = inputStreamNewInputStream;
                MotionPhotoUtils.closeSilently(outputStreamNewOutputStream);
                MotionPhotoUtils.closeSilently(outputStream);
                throw th;
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public int encode(String str, String str2, Uri uri, Uri uri2) throws Throwable {
        System.currentTimeMillis();
        int iEncode = encode(str, str2, this.mContext.getContentResolver().openInputStream(uri), this.mContext.getContentResolver().openInputStream(uri2));
        int i = MotionPhotoUtils.SUPPORT;
        return iEncode;
    }

    private void notifyMediaChange(Uri[] uriArr, File file, String str, File file2) {
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(Uri.fromFile(file));
        this.mContext.sendBroadcast(intent);
        Intent intent2 = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent2.setData(Uri.fromFile(file2));
        this.mContext.sendBroadcast(intent2);
    }

    public int encode(String str, String str2, InputStream inputStream, InputStream inputStream2) throws Throwable {
        OutputStream outputStream;
        OutputStream outputStream2;
        System.currentTimeMillis();
        Uri[] uriArr = new Uri[2];
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(LivePhotoConstants.Suffix.JPEG.value());
        File file = new File(str, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str2);
        sb2.append(LivePhotoConstants.Suffix.MP4.value());
        File file2 = new File(str, StringBuilderCache.release(sb2));
        String livePhotoHashCode = getLivePhotoHashCode();
        OutputStream outputStreamNewOutputStream = null;
        try {
            OutputStream outputStreamNewOutputStream2 = Files.newOutputStream(file.toPath(), new OpenOption[0]);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    outputStreamNewOutputStream2.write(bArr, 0, i);
                }
                outputStreamNewOutputStream2.flush();
                Map<String, Object> mapLIZLLL = C21693619oR.LIZLLL(file.getAbsolutePath());
                mapLIZLLL.put("com.android.camera.livephoto", livePhotoHashCode);
                C21693619oR.LIZ(file.getAbsolutePath(), mapLIZLLL, false);
                outputStreamNewOutputStream = Files.newOutputStream(file2.toPath(), new OpenOption[0]);
                while (true) {
                    int i2 = inputStream2.read(bArr);
                    if (i2 != -1) {
                        outputStreamNewOutputStream.write(bArr, 0, i2);
                    } else {
                        outputStreamNewOutputStream.flush();
                        Map<String, Object> mapLIZLLL2 = C21693619oR.LIZLLL(file2.getAbsolutePath());
                        mapLIZLLL2.put("com.android.camera.livephoto", livePhotoHashCode);
                        C21693619oR.LIZ(file2.getAbsolutePath(), mapLIZLLL2, true);
                        notifyMediaChange(uriArr, file, livePhotoHashCode, file2);
                        MotionPhotoUtils.closeSilently(outputStreamNewOutputStream2);
                        MotionPhotoUtils.closeSilently(outputStreamNewOutputStream);
                        return 0;
                    }
                }
            } catch (Exception unused) {
                outputStream2 = outputStreamNewOutputStream;
                outputStreamNewOutputStream = outputStreamNewOutputStream2;
                MotionPhotoUtils.closeSilently(outputStreamNewOutputStream);
                MotionPhotoUtils.closeSilently(outputStream2);
                return -1;
            } catch (Throwable th) {
                th = th;
                outputStream = outputStreamNewOutputStream;
                outputStreamNewOutputStream = outputStreamNewOutputStream2;
                MotionPhotoUtils.closeSilently(outputStreamNewOutputStream);
                MotionPhotoUtils.closeSilently(outputStream);
                throw th;
            }
        } catch (Exception unused2) {
            outputStream2 = null;
        } catch (Throwable th2) {
            th = th2;
            outputStream = null;
        }
    }
}
