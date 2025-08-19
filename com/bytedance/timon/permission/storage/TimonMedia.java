package com.bytedance.timon.permission.storage;

import X.C538250Kx2;
import X.C538320Kx9;
import X.C538400KxH;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import androidx.core.content.ContextCompat;
import bytedance.io.BdMediaItem;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.MediaPickType;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.bytedance.timon.permission.storage.manager.TimonMediaInternal;
import com.bytedance.timon.permission.storage.manager.TimonMediaManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;

/* loaded from: classes5.dex */
public final class TimonMedia {
    public static final TimonMedia INSTANCE = new TimonMedia();

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, String str, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, strArr, (String) null, (String[]) null, (String) null, -1, 0, (CancellationSignal) null, str, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, String str, String str2, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, strArr, str, (String[]) null, (String) null, -1, 0, (CancellationSignal) null, str2, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, String str, String[] strArr2, String str2, int i, int i2, String str3, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, strArr, str, strArr2, str2, i, i2, (CancellationSignal) null, str3, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, String str, String[] strArr2, String str2, int i, String str3, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, strArr, str, strArr2, str2, i, 0, (CancellationSignal) null, str3, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, String str, String[] strArr2, String str2, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, strArr, str, strArr2, (String) null, -1, 0, (CancellationSignal) null, str2, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, String str, String[] strArr2, String str2, String str3, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, strArr, str, strArr2, str2, -1, 0, (CancellationSignal) null, str3, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, String str, String[] strArr2, String str2, int i, int i2, CancellationSignal cancellationSignal, String str3, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, strArr, str, strArr2, str2, i, i2, cancellationSignal, new ExtraInfo(str3, true, false, null, false), timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, ExtraInfo extraInfo, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, strArr, (String) null, (String[]) null, (String) null, -1, 0, (CancellationSignal) null, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, String str, ExtraInfo extraInfo, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, strArr, str, (String[]) null, (String) null, -1, 0, (CancellationSignal) null, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, String str, String[] strArr2, ExtraInfo extraInfo, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, strArr, str, strArr2, (String) null, -1, 0, (CancellationSignal) null, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, String str, String[] strArr2, String str2, int i, int i2, ExtraInfo extraInfo, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, strArr, str, strArr2, str2, i, i2, (CancellationSignal) null, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, String str, String[] strArr2, String str2, int i, ExtraInfo extraInfo, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, strArr, str, strArr2, str2, i, 0, (CancellationSignal) null, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, String str, String[] strArr2, String str2, ExtraInfo extraInfo, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, strArr, str, strArr2, str2, -1, 0, (CancellationSignal) null, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void queryMedia(Activity activity, MediaPickType mediaPickType, String str, TimonMediaCallback<List<BdMediaItem>> timonMediaCallback) {
        queryMedia(activity, mediaPickType, (String) null, (String[]) null, (String) null, -1, -1, str, timonMediaCallback);
    }

    @JvmStatic
    public static final void queryMedia(Activity activity, String str, TimonMediaCallback<List<BdMediaItem>> timonMediaCallback) {
        queryMedia(activity, MediaPickType.TYPE_IMAGE, (String) null, (String[]) null, (String) null, -1, -1, str, timonMediaCallback);
    }

    @JvmStatic
    public static final void queryMedia(Activity activity, ExtraInfo extraInfo, TimonMediaCallback<List<BdMediaItem>> timonMediaCallback) {
        queryMedia(activity, MediaPickType.TYPE_IMAGE, (String) null, (String[]) null, (String) null, -1, -1, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void queryMedia(Activity activity, MediaPickType mediaPickType, ExtraInfo extraInfo, TimonMediaCallback<List<BdMediaItem>> timonMediaCallback) {
        queryMedia(activity, mediaPickType, (String) null, (String[]) null, (String) null, -1, -1, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void queryMedia(Activity activity, MediaPickType mediaPickType, String str, ExtraInfo extraInfo, TimonMediaCallback<List<BdMediaItem>> timonMediaCallback) {
        queryMedia(activity, mediaPickType, str, (String[]) null, (String) null, -1, -1, extraInfo, timonMediaCallback);
    }

    public final boolean checkWriteMediaPermission$permission_keeper_storage_release(Context context) {
        TimonMediaManager.LIZJ.LIZ(310017, null, MapsKt__MapsKt.emptyMap());
        if (ContextCompat.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        if (androidx.core.content.ContextCompat.checkSelfPermission(r5, "android.permission.READ_MEDIA_AUDIO") == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        return com.bytedance.timon.permission.storage.constant.MediaPermissionResult.FULL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        if (androidx.core.content.ContextCompat.checkSelfPermission(r5, "android.permission.READ_MEDIA_VIDEO") == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        if (androidx.core.content.ContextCompat.checkSelfPermission(r5, "android.permission.READ_MEDIA_IMAGES") == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        if (r2 < 34) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        if (androidx.core.content.ContextCompat.checkSelfPermission(r5, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        return com.bytedance.timon.permission.storage.constant.MediaPermissionResult.USER_SELECT;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.timon.permission.storage.constant.MediaPermissionResult checkReadMediaPermission(android.content.Context r5, com.bytedance.timon.permission.storage.constant.TimonMediaType r6) {
        /*
            r4 = this;
            X.0KxE r3 = com.bytedance.timon.permission.storage.manager.TimonMediaManager.LIZJ
            java.util.Map r2 = kotlin.collections.MapsKt.emptyMap()
            r1 = 0
            r0 = 310016(0x4bb00, float:4.34425E-40)
            r3.LIZ(r0, r1, r2)
            int r2 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r2 < r0) goto L56
            int[] r1 = X.C538230Kx0.LIZ
            int r0 = r6.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L38
            r0 = 2
            if (r1 == r0) goto L2f
            r0 = 3
            if (r1 != r0) goto L41
            java.lang.String r0 = "android.permission.READ_MEDIA_AUDIO"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r5, r0)
            if (r0 != 0) goto L47
        L2c:
            com.bytedance.timon.permission.storage.constant.MediaPermissionResult r0 = com.bytedance.timon.permission.storage.constant.MediaPermissionResult.FULL
            return r0
        L2f:
            java.lang.String r0 = "android.permission.READ_MEDIA_VIDEO"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r5, r0)
            if (r0 != 0) goto L47
            goto L2c
        L38:
            java.lang.String r0 = "android.permission.READ_MEDIA_IMAGES"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r5, r0)
            if (r0 != 0) goto L47
            goto L2c
        L41:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L47:
            r0 = 34
            if (r2 < r0) goto L56
            java.lang.String r0 = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r5, r0)
            if (r0 != 0) goto L56
            com.bytedance.timon.permission.storage.constant.MediaPermissionResult r0 = com.bytedance.timon.permission.storage.constant.MediaPermissionResult.USER_SELECT
            return r0
        L56:
            java.lang.String r0 = "android.permission.READ_EXTERNAL_STORAGE"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r5, r0)
            if (r0 != 0) goto L61
            com.bytedance.timon.permission.storage.constant.MediaPermissionResult r0 = com.bytedance.timon.permission.storage.constant.MediaPermissionResult.FULL
            return r0
        L61:
            com.bytedance.timon.permission.storage.constant.MediaPermissionResult r0 = com.bytedance.timon.permission.storage.constant.MediaPermissionResult.NONE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.permission.storage.TimonMedia.checkReadMediaPermission(android.content.Context, com.bytedance.timon.permission.storage.constant.TimonMediaType):com.bytedance.timon.permission.storage.constant.MediaPermissionResult");
    }

    @JvmStatic
    public static final String convertUriToPath(Activity activity, Uri uri, ExtraInfo extraInfo) {
        return TimonMediaInternal.LIZIZ.convertUriToPath(activity, uri, extraInfo);
    }

    @JvmStatic
    public static final void takeAudio$permission_keeper_storage_release(Activity activity, ExtraInfo extraInfo, TimonMediaCallback<Intent> timonMediaCallback) {
        TimonMediaInternal.LIZIZ.takeAudio(activity, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final String convertUriToPath(Activity activity, Uri uri, String str) {
        return convertUriToPath(activity, uri, new ExtraInfo(str, true, false, null, false));
    }

    @JvmStatic
    public static final void takeAudio(Activity activity, String str, TimonMediaCallback<Intent> timonMediaCallback) {
        takeAudio$permission_keeper_storage_release(activity, new ExtraInfo(str, false, false, null, true), timonMediaCallback);
    }

    @JvmStatic
    public static final void takePhoto(Activity activity, String str, TimonMediaCallback<Intent> timonMediaCallback) {
        takePhoto(activity, new ExtraInfo(str, true, false, null, false), timonMediaCallback);
    }

    @JvmStatic
    public static final void takeVideo(Activity activity, String str, TimonMediaCallback<Intent> timonMediaCallback) {
        takeVideo(activity, new ExtraInfo(str, true, false, null, false), timonMediaCallback);
    }

    @JvmStatic
    public static final void withWritePermission(Activity activity, String str, Function0<Unit> function0) {
        withWritePermission(activity, str, TimonMediaInternal.LIZIZ.getNO_OP_CALLBACK$permission_keeper_storage_release(), function0);
    }

    @JvmStatic
    public static final void pickMedia(Activity activity, String str, TimonMediaCallback<Intent> timonMediaCallback) {
        pickMedia(activity, MediaPickType.TYPE_IMAGE, false, str, timonMediaCallback);
    }

    @JvmStatic
    public static final void takePhoto(Activity activity, ExtraInfo extraInfo, TimonMediaCallback<Intent> timonMediaCallback) {
        TimonMediaInternal.LIZIZ.takePhoto(activity, null, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void takeVideo(Activity activity, ExtraInfo extraInfo, TimonMediaCallback<Intent> timonMediaCallback) {
        TimonMediaInternal.LIZIZ.takeVideo(activity, null, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void withWritePermission(Activity activity, ExtraInfo extraInfo, Function0<Unit> function0) {
        withWritePermission(activity, extraInfo, TimonMediaInternal.LIZIZ.getNO_OP_CALLBACK$permission_keeper_storage_release(), function0);
    }

    @JvmStatic
    public static final void pickMedia(Activity activity, ExtraInfo extraInfo, TimonMediaCallback<Intent> timonMediaCallback) {
        pickMedia(activity, MediaPickType.TYPE_IMAGE, false, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void insertAlbum(Activity activity, C538250Kx2 c538250Kx2, ExtraInfo extraInfo, TimonMediaCallback<Uri> timonMediaCallback) {
        TimonMediaInternal.LIZIZ.insertAlbum$permission_keeper_storage_release(activity, c538250Kx2, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void pickMedia(Activity activity, MediaPickType mediaPickType, ExtraInfo extraInfo, TimonMediaCallback<Intent> timonMediaCallback) {
        pickMedia(activity, mediaPickType, false, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void takePhoto(Activity activity, Intent intent, ExtraInfo extraInfo, TimonMediaCallback<Intent> timonMediaCallback) {
        TimonMediaInternal.LIZIZ.takePhoto(activity, intent, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void takeVideo(Activity activity, Intent intent, ExtraInfo extraInfo, TimonMediaCallback<Intent> timonMediaCallback) {
        TimonMediaInternal.LIZIZ.takeVideo(activity, intent, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void getLatestPictures(Activity activity, int i, String str, TimonMediaCallback<List<Uri>> timonMediaCallback) {
        getLatestPictures(activity, i, new ExtraInfo(str, true, false, null, false), timonMediaCallback);
    }

    @JvmStatic
    public static final void insertAlbum(Activity activity, C538250Kx2 c538250Kx2, String str, TimonMediaCallback<Uri> timonMediaCallback) {
        insertAlbum(activity, c538250Kx2, new ExtraInfo(str, true, false, null, false), timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String str, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, (String[]) null, (String) null, (String[]) null, (String) null, -1, 0, (CancellationSignal) null, str, timonMediaCallback);
    }

    @JvmStatic
    public static final void withWritePermission(Activity activity, String str, TimonMediaCallback<Unit> timonMediaCallback, Function0<Unit> function0) {
        withWritePermission(activity, new ExtraInfo(str, true, false, null, false), timonMediaCallback, function0);
    }

    @JvmStatic
    public static final void getLatestPictures(Activity activity, int i, ExtraInfo extraInfo, TimonMediaCallback<List<Uri>> timonMediaCallback) {
        if (i <= 0) {
            timonMediaCallback.LIZ(ResultCode.ArgumentError.getValue(), null, null);
        }
        TimonMediaInternal.LIZIZ.getLatestPictures$permission_keeper_storage_release(activity, i, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void pickMedia(Activity activity, MediaPickType mediaPickType, String str, TimonMediaCallback<Intent> timonMediaCallback) {
        pickMedia(activity, mediaPickType, false, str, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, ExtraInfo extraInfo, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, (String[]) null, (String) null, (String[]) null, (String) null, -1, 0, (CancellationSignal) null, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void takePhoto(Activity activity, Intent intent, String str, TimonMediaCallback<Intent> timonMediaCallback) {
        takePhoto(activity, intent, new ExtraInfo(str, true, false, null, false), timonMediaCallback);
    }

    @JvmStatic
    public static final void takeVideo(Activity activity, Intent intent, String str, TimonMediaCallback<Intent> timonMediaCallback) {
        takeVideo(activity, intent, new ExtraInfo(str, true, false, null, false), timonMediaCallback);
    }

    @JvmStatic
    public static final void withReadPermission(Activity activity, ExtraInfo extraInfo, MediaPickType mediaPickType, Function0<Unit> function0) {
        withReadPermission(activity, extraInfo, mediaPickType, TimonMediaInternal.LIZIZ.getNO_OP_CALLBACK$permission_keeper_storage_release(), function0);
    }

    @JvmStatic
    public static final void withReadPermission(Activity activity, String str, MediaPickType mediaPickType, Function0<Unit> function0) {
        withReadPermission(activity, str, mediaPickType, TimonMediaInternal.LIZIZ.getNO_OP_CALLBACK$permission_keeper_storage_release(), function0);
    }

    @JvmStatic
    public static final void withWritePermission(Activity activity, ExtraInfo extraInfo, TimonMediaCallback<Unit> timonMediaCallback, Function0<Unit> function0) {
        extraInfo.LJFF = 310013;
        C538320Kx9 c538320Kx9 = new C538320Kx9(timonMediaCallback, extraInfo);
        if (C538400KxH.LJ(activity)) {
            function0.invoke();
            c538320Kx9.LIZ(ResultCode.RESULT_OK.getValue(), null, null);
        } else {
            C538400KxH.LIZ(activity, extraInfo, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, c538320Kx9, new ALambdaS537S0200000_12(function0, c538320Kx9, 15));
        }
    }

    @JvmStatic
    public static final void pickMedia(Activity activity, MediaPickType mediaPickType, boolean z, String str, TimonMediaCallback<Intent> timonMediaCallback) {
        pickMedia(activity, mediaPickType, z, new ExtraInfo(str, true, false, null, false), timonMediaCallback);
    }

    @JvmStatic
    public static final void withReadPermission(Activity activity, String str, MediaPickType mediaPickType, TimonMediaCallback<Unit> timonMediaCallback, Function0<Unit> function0) {
        withReadPermission(activity, new ExtraInfo(str, true, false, null, false), mediaPickType, timonMediaCallback, function0);
    }

    public static final class ExtraInfo {
        public boolean LIZLLL;
        public int LJFF;
        public final String LJIIIIZZ;
        public final boolean LJIIIZ;
        public final boolean LJIIJ;
        public final String LJIIJJI;
        public final boolean LJIIL;
        public final Function1<? super String[], Unit> LIZ = AFLambdaS365S0000000_12.get$arr$(116);
        public Function3<? super Boolean, ? super String[], ? super String[], Unit> LIZIZ = (TimonMedia$ExtraInfo$onPermissionResult$1) new Function3<Boolean, String[], String[], Unit>() { // from class: com.bytedance.timon.permission.storage.TimonMedia$ExtraInfo$onPermissionResult$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String[] strArr, String[] strArr2) {
                bool.booleanValue();
                return Unit.INSTANCE;
            }
        };
        public final Function1<? super String[], Unit> LIZJ = AFLambdaS365S0000000_12.get$arr$(115);
        public final boolean LJ = true;
        public final Map<String, String> LJI = new LinkedHashMap();
        public boolean LJII = true;

        public final Object[] LIZ() {
            return new Object[]{this.LJIIIIZZ, Boolean.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), this.LJIIJJI, Boolean.valueOf(this.LJIIL)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ExtraInfo) {
                return CheckNpe.checkEqual(((ExtraInfo) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("TimonMedia$ExtraInfo:%s,%s,%s,%s,%s", LIZ());
        }

        public ExtraInfo(String str, boolean z, boolean z2, String str2, boolean z3) {
            this.LJIIIIZZ = str;
            this.LJIIIZ = z;
            this.LJIIJ = z2;
            this.LJIIJJI = str2;
            this.LJIIL = z3;
        }
    }

    @JvmStatic
    public static final void withReadPermission(Activity activity, ExtraInfo extraInfo, MediaPickType mediaPickType, TimonMediaCallback<Unit> timonMediaCallback, Function0<Unit> function0) {
        extraInfo.LJFF = 310014;
        C538320Kx9 c538320Kx9 = new C538320Kx9(timonMediaCallback, extraInfo);
        C538400KxH.LIZ(activity, extraInfo, C538400KxH.LIZIZ(activity, mediaPickType), c538320Kx9, new ALambdaS537S0200000_12(function0, c538320Kx9, 14));
    }

    @JvmStatic
    public static final void pickMedia(Activity activity, MediaPickType mediaPickType, boolean z, ExtraInfo extraInfo, TimonMediaCallback<Intent> timonMediaCallback) {
        TimonMediaInternal.LIZIZ.pickMedia$permission_keeper_storage_release(activity, mediaPickType, z, null, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, Bundle bundle, String str, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, (String[]) null, bundle, (CancellationSignal) null, str, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, Bundle bundle, ExtraInfo extraInfo, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, (String[]) null, bundle, (CancellationSignal) null, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void queryMedia(Activity activity, MediaPickType mediaPickType, String str, String str2, TimonMediaCallback<List<BdMediaItem>> timonMediaCallback) {
        queryMedia(activity, mediaPickType, str, (String[]) null, (String) null, -1, -1, str2, timonMediaCallback);
    }

    @JvmStatic
    public static final void getNewFiles(Activity activity, File file, int i, boolean z, String str, TimonMediaCallback<List<File>> timonMediaCallback) {
        if (i <= 0) {
            timonMediaCallback.LIZ(ResultCode.ArgumentError.getValue(), null, null);
        }
        getNewFiles(activity, file, i, z, new ExtraInfo(str, true, false, null, false), timonMediaCallback);
    }

    @JvmStatic
    public static final void getNewFiles(Activity activity, File file, int i, boolean z, ExtraInfo extraInfo, TimonMediaCallback<List<File>> timonMediaCallback) {
        if (i <= 0) {
            timonMediaCallback.LIZ(ResultCode.ArgumentError.getValue(), null, null);
        }
        TimonMediaInternal.LIZIZ.getNewFiles$permission_keeper_storage_release(activity, file, i, z, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, Bundle bundle, ExtraInfo extraInfo, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, strArr, bundle, (CancellationSignal) null, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, Bundle bundle, String str, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, strArr, bundle, (CancellationSignal) null, str, timonMediaCallback);
    }

    @JvmStatic
    public static final void queryMedia(Activity activity, MediaPickType mediaPickType, String str, String[] strArr, String str2, TimonMediaCallback<List<BdMediaItem>> timonMediaCallback) {
        queryMedia(activity, mediaPickType, str, strArr, (String) null, -1, -1, str2, timonMediaCallback);
    }

    @JvmStatic
    public static final void queryMedia(Activity activity, MediaPickType mediaPickType, String str, String[] strArr, ExtraInfo extraInfo, TimonMediaCallback<List<BdMediaItem>> timonMediaCallback) {
        queryMedia(activity, mediaPickType, str, strArr, (String) null, -1, -1, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void queryMedia(Activity activity, MediaPickType mediaPickType, String str, String[] strArr, String str2, ExtraInfo extraInfo, TimonMediaCallback<List<BdMediaItem>> timonMediaCallback) {
        queryMedia(activity, mediaPickType, str, strArr, str2, -1, -1, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void queryMedia(Activity activity, MediaPickType mediaPickType, String str, String[] strArr, String str2, String str3, TimonMediaCallback<List<BdMediaItem>> timonMediaCallback) {
        queryMedia(activity, mediaPickType, str, strArr, str2, -1, -1, str3, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal, ExtraInfo extraInfo, TimonMediaCallback<Cursor> timonMediaCallback) {
        TimonMediaInternal.LIZIZ.query$permission_keeper_storage_release(activity, uri, strArr, bundle, cancellationSignal, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal, String str, TimonMediaCallback<Cursor> timonMediaCallback) {
        query(activity, uri, strArr, bundle, cancellationSignal, new ExtraInfo(str, true, false, null, false), timonMediaCallback);
    }

    @JvmStatic
    public static final void queryMedia(Activity activity, MediaPickType mediaPickType, String str, String[] strArr, String str2, int i, ExtraInfo extraInfo, TimonMediaCallback<List<BdMediaItem>> timonMediaCallback) {
        queryMedia(activity, mediaPickType, str, strArr, str2, i, -1, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void queryMedia(Activity activity, MediaPickType mediaPickType, String str, String[] strArr, String str2, int i, String str3, TimonMediaCallback<List<BdMediaItem>> timonMediaCallback) {
        queryMedia(activity, mediaPickType, str, strArr, str2, i, -1, str3, timonMediaCallback);
    }

    @JvmStatic
    public static final void queryMedia(Activity activity, MediaPickType mediaPickType, String str, String[] strArr, String str2, int i, int i2, ExtraInfo extraInfo, TimonMediaCallback<List<BdMediaItem>> timonMediaCallback) {
        TimonMediaInternal.LIZIZ.queryMedia$permission_keeper_storage_release(activity, mediaPickType, str, strArr, str2, i, i2, extraInfo, timonMediaCallback);
    }

    @JvmStatic
    public static final void queryMedia(Activity activity, MediaPickType mediaPickType, String str, String[] strArr, String str2, int i, int i2, String str3, TimonMediaCallback<List<BdMediaItem>> timonMediaCallback) {
        queryMedia(activity, mediaPickType, str, strArr, str2, i, i2, new ExtraInfo(str3, true, false, null, false), timonMediaCallback);
    }

    @JvmStatic
    public static final void query(Activity activity, Uri uri, String[] strArr, String str, String[] strArr2, String str2, int i, int i2, CancellationSignal cancellationSignal, ExtraInfo extraInfo, TimonMediaCallback<Cursor> timonMediaCallback) {
        TimonMediaInternal.LIZIZ.query$permission_keeper_storage_release(activity, uri, strArr, str, strArr2, str2, i, i2, cancellationSignal, extraInfo, timonMediaCallback);
    }
}
