package com.vivo.external_livephoto.v2;

import X.C1789750wZ8;
import X.C21693619oR;
import X.C21742519wK;
import X.C21742619wL;
import X.C2177211A2q;
import X.C2177221A2r;
import X.C2177241A2t;
import X.C2177251A2u;
import X.C2177281A2x;
import X.C2177291A2y;
import android.content.Context;
import android.net.Uri;
import android.os.FileUtils;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.vivo.external_livephoto.LivePhotoConstants;
import com.vivo.external_livephoto.utils.MotionPhotoUtils;
import com.vivo.external_livephoto.v1.VivoLivePhotoV1;
import com.vivo.media.common.ErrorCode;
import com.vivo.media.common.motionphoto.MotionPhotoMetadata;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.InvalidParameterException;
import java.util.HashMap;

/* loaded from: classes41.dex */
public class VivoLivePhotoV2 extends VivoLivePhotoV1 {
    public static final String TAG = "VivoLivePhotoV2";

    public VivoLivePhotoV2(Context context) {
        super(context);
    }

    @Override // com.vivo.external_livephoto.v1.VivoLivePhotoV1
    public boolean isLivePhotoHasValidPath(String str) {
        String str2 = (String) C21693619oR.LIZJ(str);
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str2.startsWith("motionphoto")) {
            return isLivePhoto(str);
        }
        return super.isLivePhotoHasValidPath(str);
    }

    @Override // com.vivo.external_livephoto.v1.VivoLivePhotoV1
    public boolean isLivePhotoHasValidPath(Uri uri) throws Throwable {
        C2177291A2y c2177291A2yQueryLivePhoto = MotionPhotoUtils.queryLivePhoto(this.mContext, uri);
        if (c2177291A2yQueryLivePhoto != null && !TextUtils.isEmpty(c2177291A2yQueryLivePhoto.LIZJ)) {
            String str = c2177291A2yQueryLivePhoto.LIZIZ;
            if (c2177291A2yQueryLivePhoto.LIZJ.startsWith("motionphoto")) {
                return isLivePhoto(str);
            }
            return super.isLivePhotoHasValidPath(str);
        }
        return false;
    }

    @Override // com.vivo.external_livephoto.v1.VivoLivePhotoV1
    public C2177281A2x getVideoPlayerInfo(String str, FileInputStream fileInputStream) throws Throwable {
        String str2 = (String) C21693619oR.LIZJ(str);
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (str2.startsWith("motionphoto")) {
            MotionPhotoMetadata motionPhotoMetadataLIZ = C2177241A2t.LIZ(str);
            if (motionPhotoMetadataLIZ == null || motionPhotoMetadataLIZ.e <= 0 || motionPhotoMetadataLIZ.d < 0) {
                return null;
            }
            C2177281A2x c2177281A2x = new C2177281A2x();
            c2177281A2x.LIZ = new FileInputStream(str);
            c2177281A2x.LIZIZ = motionPhotoMetadataLIZ.d;
            c2177281A2x.LIZJ = motionPhotoMetadataLIZ.e;
            return c2177281A2x;
        }
        C2177291A2y c2177291A2yQueryVideoByHash = queryVideoByHash(str2);
        if (c2177291A2yQueryVideoByHash == null) {
            return null;
        }
        FileInputStream fileInputStream2 = new FileInputStream(c2177291A2yQueryVideoByHash.LIZIZ);
        C2177281A2x c2177281A2x2 = new C2177281A2x();
        c2177281A2x2.LIZ = fileInputStream2;
        c2177281A2x2.LIZJ = fileInputStream2.available();
        return c2177281A2x2;
    }

    @Override // com.vivo.external_livephoto.v1.VivoLivePhotoV1, X.InterfaceC1789740wZ7
    public C1789750wZ8 decode(String str, String str2, String str3) {
        String str4 = (String) C21693619oR.LIZJ(str);
        if (TextUtils.isEmpty(str4)) {
            return null;
        }
        if (str4.startsWith("motionphoto")) {
            return getLivePhotoFromImage(str, str2, str3);
        }
        return super.decode(str, str2, str3);
    }

    private C1789750wZ8 getLivePhotoFromImage(String str, String str2, String str3) throws Throwable {
        System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(File.separator);
        sb.append(str3);
        String strRelease = StringBuilderCache.release(sb);
        C1789750wZ8 c1789750wZ8 = new C1789750wZ8();
        MotionPhotoUtils.exportVideo(str, strRelease, c1789750wZ8);
        c1789750wZ8.LIZ = str;
        c1789750wZ8.LIZIZ = strRelease;
        return c1789750wZ8;
    }

    @Override // com.vivo.external_livephoto.v1.VivoLivePhotoV1, X.InterfaceC1789740wZ7
    public C1789750wZ8 decode(Uri uri, String str, String str2) throws Throwable {
        C2177291A2y c2177291A2yQueryLivePhoto = MotionPhotoUtils.queryLivePhoto(this.mContext, uri);
        if (c2177291A2yQueryLivePhoto != null && !TextUtils.isEmpty(c2177291A2yQueryLivePhoto.LIZJ)) {
            if (c2177291A2yQueryLivePhoto.LIZJ.startsWith("motionphoto")) {
                return getLivePhotoFromImage(c2177291A2yQueryLivePhoto.LIZIZ, str, str2);
            }
            return super.decode(uri, str, str2);
        }
        return null;
    }

    @Override // com.vivo.external_livephoto.v1.VivoLivePhotoV1
    public String exportImage(String str, String str2, String str3) throws Throwable {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(File.separator);
        sb.append(str3);
        sb.append(LivePhotoConstants.Suffix.JPEG.value());
        String strRelease = StringBuilderCache.release(sb);
        String str4 = (String) C21693619oR.LIZJ(str);
        if (TextUtils.isEmpty(str4)) {
            return null;
        }
        if (str4.startsWith("motionphoto")) {
            MotionPhotoUtils.exportImage(str, strRelease);
            C2177211A2q.LIZ(strRelease);
            return strRelease;
        }
        return super.exportImage(str, str2, str3);
    }

    @Override // com.vivo.external_livephoto.v1.VivoLivePhotoV1
    public String exportImage(Uri uri, String str, String str2) throws Throwable {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(File.separator);
        sb.append(str2);
        sb.append(LivePhotoConstants.Suffix.JPEG.value());
        String strRelease = StringBuilderCache.release(sb);
        C2177291A2y c2177291A2yQueryLivePhoto = MotionPhotoUtils.queryLivePhoto(this.mContext, uri);
        if (c2177291A2yQueryLivePhoto != null && !TextUtils.isEmpty(c2177291A2yQueryLivePhoto.LIZJ)) {
            String str3 = c2177291A2yQueryLivePhoto.LIZIZ;
            if (c2177291A2yQueryLivePhoto.LIZJ.startsWith("motionphoto")) {
                MotionPhotoUtils.exportImage(str3, strRelease);
                C2177211A2q.LIZ(strRelease);
                return strRelease;
            }
            return super.exportImage(str3, str, str2);
        }
        return null;
    }

    @Override // com.vivo.external_livephoto.v1.VivoLivePhotoV1
    public int encode(String str, String str2, Uri uri, Uri uri2, long j) {
        if (MotionPhotoUtils.VERSION >= 1) {
            System.currentTimeMillis();
            int iEncode = encode(str, str2, this.mContext.getContentResolver().openInputStream(uri), this.mContext.getContentResolver().openInputStream(uri2), j);
            Context context = this.mContext;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(LivePhotoConstants.Suffix.JPEG.value());
            MotionPhotoUtils.notifyMediaChange(context, new File(str, StringBuilderCache.release(sb)));
            return iEncode;
        }
        return super.encode(str, str2, uri, uri2);
    }

    @Override // com.vivo.external_livephoto.v1.VivoLivePhotoV1, X.InterfaceC1789740wZ7
    public int encode(String str, String str2, InputStream inputStream, InputStream inputStream2, long j) {
        ErrorCode errorCodeLIZ;
        File fileCreateTempFile;
        C2177221A2r c2177221A2r;
        if (MotionPhotoUtils.VERSION >= 1) {
            System.currentTimeMillis();
            Context context = this.mContext;
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(File.separator);
            sb.append(str2);
            sb.append(LivePhotoConstants.Suffix.JPEG.value());
            String strRelease = StringBuilderCache.release(sb);
            HashMap map = new HashMap();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("motionphoto000");
            sb2.append(MotionPhotoUtils.VERSION);
            map.put("com.android.camera.livephoto", String.format("%-28s", StringBuilderCache.release(sb2)).replace(' ', '0'));
            try {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("temp_");
                sb3.append(System.currentTimeMillis());
                fileCreateTempFile = File.createTempFile(StringBuilderCache.release(sb3), ".mp4");
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                FileUtils.copy(inputStream2, fileOutputStream);
                fileCreateTempFile.length();
                C21693619oR.LIZIZ(fileOutputStream, map, true);
                fileOutputStream.close();
                c2177221A2r = new C2177221A2r();
                boolean z = C21742519wK.LIZ;
                c2177221A2r.LIZIZ = true;
                c2177221A2r.LIZJ = j;
                c2177221A2r.LJIIIIZZ = fileCreateTempFile.length();
                c2177221A2r.LIZJ(new FileInputStream(fileCreateTempFile));
                c2177221A2r.LIZIZ(fileInputStream);
            } catch (Exception unused) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(null);
                errorCodeLIZ = ErrorCode.FAIL;
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(null);
                throw th;
            }
            if (strRelease != null) {
                c2177221A2r.LIZ = strRelease;
                c2177221A2r.LJ = "image/jpeg";
                c2177221A2r.LIZLLL = "video/mp4";
                c2177221A2r.LJII = false;
                int i = MotionPhotoUtils.VERSION;
                if (i > 0) {
                    c2177221A2r.LJIIIZ = i;
                }
                c2177221A2r.LJIIJ = C2177251A2u.LIZ(context.getPackageName());
                errorCodeLIZ = c2177221A2r.LIZ();
                C21742619wL.LIZ(c2177221A2r.LJIIJJI);
                C21742619wL.LIZ(c2177221A2r.LJIIL);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileCreateTempFile);
                int i2 = MotionPhotoUtils.SUPPORT;
                Context context2 = this.mContext;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(str2);
                sb4.append(LivePhotoConstants.Suffix.JPEG.value());
                MotionPhotoUtils.notifyMediaChange(context2, new File(str, StringBuilderCache.release(sb4)));
                return errorCodeLIZ.ordinal();
            }
            throw new InvalidParameterException("outputPath is null");
        }
        return super.encode(str, str2, inputStream, inputStream2);
    }
}
