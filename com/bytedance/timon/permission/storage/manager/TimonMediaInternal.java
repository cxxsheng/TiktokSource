package com.bytedance.timon.permission.storage.manager;

import X.C0HE6;
import X.C538160Kwt;
import X.C538250Kx2;
import X.C538300Kx7;
import X.C538310Kx8;
import X.C538320Kx9;
import X.C538330KxA;
import X.C538350KxC;
import X.C538380KxF;
import X.C538400KxH;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.provider.MediaStore;
import bytedance.io.BdMediaFileSystem;
import bytedance.io.BdMediaItem;
import bytedance.util.BdFileUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.MediaPickType;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS132S0400000_12;
import kotlin.jvm.internal.ALambdaS286S0300000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TimonMediaInternal {
    public static final TimonMediaInternal LIZIZ = new TimonMediaInternal();
    public static final C538380KxF LIZ = new TimonMediaCallback<Unit>() { // from class: X.0KxF
        @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
        public final /* bridge */ /* synthetic */ void LIZ(int i, Unit unit, String str) {
        }
    };

    public final TimonMediaCallback<Unit> getNO_OP_CALLBACK$permission_keeper_storage_release() {
        return LIZ;
    }

    public final void takeAudio(Activity activity, TimonMedia.ExtraInfo extraInfo, TimonMediaCallback<Intent> timonMediaCallback) {
        extraInfo.LJFF = 310006;
        C538320Kx9 c538320Kx9 = new C538320Kx9(timonMediaCallback, extraInfo);
        C538400KxH.LIZ(activity, extraInfo, new String[]{"android.permission.RECORD_AUDIO"}, c538320Kx9, new ALambdaS537S0200000_12(activity, c538320Kx9, 16));
    }

    public final String convertUriToPath(Activity activity, Uri uri, TimonMedia.ExtraInfo extraInfo) {
        extraInfo.LJFF = 310012;
        if (!C538400KxH.LJ(activity) && !C538400KxH.LIZJ(activity, new String[]{"android.permission.READ_EXTERNAL_STORAGE"})) {
            extraInfo.LJI.put("success", "0");
            return null;
        }
        String strConvertUriToPath = BdFileUtils.convertUriToPath(activity, uri);
        if (strConvertUriToPath == null) {
            extraInfo.LJI.put("success", ProfileManager.VERSION);
        } else {
            extraInfo.LJI.put("success", "2");
        }
        TimonMediaManager.LIZJ.LIZ(extraInfo.LJFF, extraInfo.LJIIIIZZ, extraInfo.LJI);
        return strConvertUriToPath;
    }

    public final void insertAlbumFallback$permission_keeper_storage_release(Activity activity, C538250Kx2 c538250Kx2, TimonMedia.ExtraInfo extraInfo, TimonMediaCallback<Uri> timonMediaCallback) {
        extraInfo.LJFF = 310015;
        C538320Kx9 c538320Kx9 = new C538320Kx9(timonMediaCallback, extraInfo);
        C538400KxH.LIZ(activity, extraInfo, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, c538320Kx9, new ALambdaS132S0400000_12(activity, c538250Kx2, extraInfo, c538320Kx9, 4));
    }

    public final void takePhoto(Activity activity, Intent intent, TimonMedia.ExtraInfo extraInfo, TimonMediaCallback<Intent> timonMediaCallback) {
        extraInfo.LJFF = 310004;
        C538320Kx9 c538320Kx9 = new C538320Kx9(timonMediaCallback, extraInfo);
        C538400KxH.LIZ(activity, extraInfo, new String[]{"android.permission.CAMERA"}, c538320Kx9, new ALambdaS286S0300000_12(activity, intent, c538320Kx9, 4));
    }

    public final void takeVideo(Activity activity, Intent intent, TimonMedia.ExtraInfo extraInfo, TimonMediaCallback<Intent> timonMediaCallback) {
        extraInfo.LJFF = 310005;
        C538320Kx9 c538320Kx9 = new C538320Kx9(timonMediaCallback, extraInfo);
        C538400KxH.LIZ(activity, extraInfo, new String[]{"android.permission.CAMERA"}, c538320Kx9, new ALambdaS286S0300000_12(activity, intent, c538320Kx9, 5));
    }

    public final void insertAlbum$permission_keeper_storage_release(Activity activity, C538250Kx2 c538250Kx2, TimonMedia.ExtraInfo extraInfo, TimonMediaCallback<Uri> timonMediaCallback) {
        extraInfo.LJFF = 310002;
        C538320Kx9 c538320Kx9 = new C538320Kx9(timonMediaCallback, extraInfo);
        if (C538400KxH.LJ(activity)) {
            C538160Kwt.LIZ(activity, c538250Kx2, extraInfo, c538320Kx9);
        } else {
            C538400KxH.LIZ(activity, extraInfo, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, c538320Kx9, new ALambdaS132S0400000_12(activity, c538250Kx2, extraInfo, c538320Kx9, 3));
        }
    }

    public final void getLatestPictures$permission_keeper_storage_release(Activity activity, final int i, final TimonMedia.ExtraInfo extraInfo, TimonMediaCallback<List<Uri>> timonMediaCallback) {
        extraInfo.LJFF = 310010;
        extraInfo.LJI.put("query_count", String.valueOf(i));
        final C538320Kx9 c538320Kx9 = new C538320Kx9(timonMediaCallback, extraInfo);
        Uri queryUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkExpressionValueIsNotNull(queryUri, "queryUri");
        query$permission_keeper_storage_release(activity, queryUri, new String[]{"_id", "date_added"}, null, null, "date_added DESC", i, 0, null, new TimonMedia.ExtraInfo(extraInfo.LJIIIIZZ, extraInfo.LJIIIZ, extraInfo.LJIIJ, extraInfo.LJIIJJI, extraInfo.LJIIL), new TimonMediaCallback<Cursor>() { // from class: X.0Kx6
            @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
            public final void LIZ(int i2, Cursor cursor, String str) {
                Cursor cursor2 = cursor;
                Throwable th = null;
                if (i2 == ResultCode.RESULT_OK.getValue()) {
                    int i3 = i;
                    ArrayList arrayList = new ArrayList();
                    if (cursor2 != null) {
                        for (int i4 = 0; i4 < i3; i4++) {
                            try {
                                if (!cursor2.moveToNext()) {
                                    break;
                                }
                                Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, cursor2.getLong(cursor2.getColumnIndexOrThrow("_id")));
                                Intrinsics.checkExpressionValueIsNotNull(uriWithAppendedId, "ContentUris.withAppended…NAL_CONTENT_URI, imageId)");
                                arrayList.add(uriWithAppendedId);
                            } finally {
                            }
                        }
                        CloseableKt.closeFinally(cursor2, null);
                    }
                    extraInfo.LJI.put("result_count", String.valueOf(arrayList.size()));
                    c538320Kx9.LIZ(ResultCode.RESULT_OK.getValue(), arrayList, null);
                    return;
                }
                c538320Kx9.LIZ(ResultCode.Unknown.getValue(), null, str);
            }
        });
    }

    public final void getNewFiles$permission_keeper_storage_release(final Activity activity, final File file, final int i, final boolean z, TimonMedia.ExtraInfo extraInfo, final TimonMediaCallback<List<File>> timonMediaCallback) {
        C538400KxH.LIZ(activity, extraInfo, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, timonMediaCallback, new Function0<Unit>() { // from class: com.bytedance.timon.permission.storage.manager.TimonMediaInternal$getNewFiles$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
            /* JADX WARN: Type inference failed for: r11v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Iterable] */
            /* JADX WARN: Type inference failed for: r11v2, types: [java.util.ArrayList] */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    r15 = this;
                    java.io.File r6 = r2
                    r5 = 0
                    if (r6 != 0) goto L19
                    java.lang.String r0 = android.os.Environment.DIRECTORY_DCIM
                    java.io.File r1 = android.os.Environment.getExternalStoragePublicDirectory(r0)
                    X.0KtD r0 = new java.io.FileFilter() { // from class: X.0KtD
                        static {
                            /*
                                X.0KtD r0 = new X.0KtD
                                r0.<init>()
                                
                                // error: 0x0005: SPUT (r0 I:X.0KtD) X.0KtD.LIZ X.0KtD
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C535880KtD.<clinit>():void");
                        }

                        {
                            /*
                                r0 = this;
                                r0.<init>()
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C535880KtD.<init>():void");
                        }

                        @Override // java.io.FileFilter
                        public final boolean accept(java.io.File r3) {
                            /*
                                r2 = this;
                                java.lang.String r0 = "it"
                                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r0)
                                java.lang.String r1 = r3.getName()
                                java.lang.String r0 = "Camera"
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                return r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C535880KtD.accept(java.io.File):boolean");
                        }
                    }
                    java.io.File[] r0 = r1.listFiles(r0)
                    if (r0 == 0) goto L5b
                    java.lang.Object r6 = kotlin.collections.ArraysKt.first(r0)
                    java.io.File r6 = (java.io.File) r6
                L19:
                    android.app.Activity r3 = r3
                    int r9 = r4
                    boolean r2 = r5
                    java.lang.String r0 = "timon_latest_media"
                    r1 = 0
                    android.content.SharedPreferences r7 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r3, r0, r1)
                    if (r2 == 0) goto L5d
                    if (r6 == 0) goto L59
                    java.lang.String r0 = r6.getPath()
                L2e:
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    r2 = 0
                    long r13 = r7.getLong(r0, r2)
                    if (r6 == 0) goto Lbc
                    java.io.File[] r12 = r6.listFiles()
                    if (r12 == 0) goto Lbc
                    java.util.ArrayList r11 = new java.util.ArrayList
                    r11.<init>()
                    int r10 = r12.length
                    r8 = 0
                L47:
                    if (r8 >= r10) goto L6b
                    r4 = r12[r8]
                    long r2 = r4.lastModified()
                    int r0 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
                    if (r0 <= 0) goto L56
                    r11.add(r4)
                L56:
                    int r8 = r8 + 1
                    goto L47
                L59:
                    r0 = r5
                    goto L2e
                L5b:
                    r6 = r5
                    goto L19
                L5d:
                    if (r6 == 0) goto Lbc
                    java.io.File[] r0 = r6.listFiles()
                    if (r0 == 0) goto Lbc
                    java.util.List r11 = kotlin.collections.ArraysKt.asList(r0)
                    if (r11 == 0) goto Lbc
                L6b:
                    X.02QG r0 = new X.02QG
                    r0.<init>()
                    java.util.List r0 = kotlin.collections.CollectionsKt.sortedWith(r11, r0)
                    if (r0 == 0) goto Lbc
                    java.util.List r4 = kotlin.collections.CollectionsKt.take(r0, r9)
                    if (r4 == 0) goto Lbc
                L7c:
                    boolean r0 = r4.isEmpty()
                    r0 = r0 ^ 1
                    if (r0 == 0) goto Lac
                    java.lang.String r0 = "sp"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, r0)
                    android.content.SharedPreferences$Editor r3 = r7.edit()
                    java.lang.String r0 = "editor"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r0)
                    if (r6 == 0) goto Lba
                    java.lang.String r0 = r6.getPath()
                L98:
                    java.lang.String r2 = java.lang.String.valueOf(r0)
                    java.lang.Object r0 = r4.get(r1)
                    java.io.File r0 = (java.io.File) r0
                    long r0 = r0.lastModified()
                    r3.putLong(r2, r0)
                    r3.apply()
                Lac:
                    com.bytedance.timon.permission.storage.callback.TimonMediaCallback r1 = r6
                    com.bytedance.timon.permission.storage.constant.ResultCode r0 = com.bytedance.timon.permission.storage.constant.ResultCode.RESULT_OK
                    int r0 = r0.getValue()
                    r1.LIZ(r0, r4, r5)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                Lba:
                    r0 = r5
                    goto L98
                Lbc:
                    java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
                    goto L7c
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.permission.storage.manager.TimonMediaInternal$getNewFiles$1.invoke():java.lang.Object");
            }
        });
    }

    public final void pickMedia$permission_keeper_storage_release(Activity activity, MediaPickType mediaPickType, boolean z, Intent intent, TimonMedia.ExtraInfo extraInfo, TimonMediaCallback<Intent> timonMediaCallback) {
        String str;
        extraInfo.LJFF = 310003;
        Map<String, String> map = extraInfo.LJI;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("multi", str);
        extraInfo.LJI.put("media_type", String.valueOf(mediaPickType.ordinal()));
        Map<String, String> map2 = extraInfo.LJI;
        if (intent == null) {
            str2 = "0";
        }
        map2.put("custom_intent", str2);
        C538320Kx9 c538320Kx9 = new C538320Kx9(timonMediaCallback, extraInfo);
        C538310Kx8 c538310Kx8 = new C538310Kx8();
        c538310Kx8.LIZ = activity;
        c538310Kx8.LIZIZ = mediaPickType;
        c538310Kx8.LIZJ = z;
        c538310Kx8.LIZLLL = intent;
        c538310Kx8.LJ = c538320Kx9;
        C538300Kx7 c538300Kx7 = new C538300Kx7(c538310Kx8);
        if (intent != null) {
            C538400KxH.LIZ(activity, extraInfo, C538400KxH.LIZIZ(activity, mediaPickType), c538320Kx9, new ALambdaS843S0100000_12(c538300Kx7, 33));
        } else {
            c538300Kx7.LIZ();
        }
    }

    public final void query$permission_keeper_storage_release(final Activity activity, final Uri uri, final String[] strArr, final Bundle bundle, final CancellationSignal cancellationSignal, final TimonMedia.ExtraInfo extraInfo, TimonMediaCallback<Cursor> timonMediaCallback) {
        extraInfo.LJFF = 310007;
        Map<String, String> map = extraInfo.LJI;
        String authority = uri.getAuthority();
        if (authority == null) {
            authority = "";
        }
        map.put("authority", authority);
        final C538320Kx9 c538320Kx9 = new C538320Kx9(timonMediaCallback, extraInfo);
        C538400KxH.LIZ(activity, extraInfo, C538400KxH.LIZIZ(activity, C538330KxA.LIZ(uri)), c538320Kx9, new Function0<Unit>() { // from class: com.bytedance.timon.permission.storage.manager.TimonMediaInternal$query$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String string;
                Cursor cursorLIZIZ;
                Activity activity2 = activity;
                Uri uri2 = uri;
                String[] strArr2 = strArr;
                Bundle bundle2 = bundle;
                CancellationSignal cancellationSignal2 = cancellationSignal;
                String str = extraInfo.LJIIIIZZ;
                C538320Kx9 c538320Kx92 = c538320Kx9;
                if (Build.VERSION.SDK_INT >= 26) {
                    ContentResolver contentResolver = activity2.getContentResolver();
                    Intrinsics.checkExpressionValueIsNotNull(contentResolver, "context.contentResolver");
                    cursorLIZIZ = C0HE6.LIZ(contentResolver, uri2, strArr2, bundle2, cancellationSignal2, str);
                } else {
                    ContentResolver contentResolver2 = activity2.getContentResolver();
                    Intrinsics.checkExpressionValueIsNotNull(contentResolver2, "context.contentResolver");
                    String string2 = bundle2.getString("android:query-arg-sql-selection");
                    String[] stringArray = bundle2.getStringArray("android:query-arg-sql-selection-args");
                    StringBuilder sb = new StringBuilder();
                    String string3 = bundle2.getString("android:query-arg-sql-sort-order");
                    if (string3 != null) {
                        sb.append(string3);
                        int i = bundle2.getInt("android:query-arg-limit");
                        if (i > 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(" LIMIT ");
                            sb2.append(i);
                            sb.append(StringBuilderCache.release(sb2));
                            int i2 = bundle2.getInt("android:query-arg-offset");
                            if (i2 > 0) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(" OFFSET ");
                                sb3.append(i2);
                                sb.append(StringBuilderCache.release(sb3));
                            }
                        }
                        string = sb.toString();
                    } else {
                        string = null;
                    }
                    cursorLIZIZ = C0HE6.LIZIZ(contentResolver2, uri2, strArr2, str, stringArray, string2, cancellationSignal2, string);
                }
                c538320Kx92.LIZ(ResultCode.RESULT_OK.getValue(), cursorLIZIZ, null);
                return Unit.INSTANCE;
            }
        });
    }

    public final void queryMedia$permission_keeper_storage_release(final Activity activity, final MediaPickType mediaPickType, final String str, final String[] strArr, final String str2, final int i, final int i2, TimonMedia.ExtraInfo extraInfo, TimonMediaCallback<List<BdMediaItem>> timonMediaCallback) {
        extraInfo.LJFF = 310009;
        extraInfo.LJI.put("media_type", String.valueOf(mediaPickType.ordinal()));
        final C538320Kx9 c538320Kx9 = new C538320Kx9(timonMediaCallback, extraInfo);
        C538400KxH.LIZ(activity, extraInfo, C538400KxH.LIZIZ(activity, mediaPickType), c538320Kx9, new Function0<Unit>() { // from class: com.bytedance.timon.permission.storage.manager.TimonMediaInternal$queryMedia$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                List<BdMediaItem> images;
                int i3 = C538350KxC.LIZ[mediaPickType.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                if (i3 == 5) {
                                    List<BdMediaItem> images2 = BdMediaFileSystem.getImages(activity, str, strArr, str2, i, i2);
                                    Intrinsics.checkExpressionValueIsNotNull(images2, "BdMediaFileSystem.getIma…sortOrder, limit, offset)");
                                    List<BdMediaItem> videos = BdMediaFileSystem.getVideos(activity, str, strArr, str2, i, i2);
                                    Intrinsics.checkExpressionValueIsNotNull(videos, "BdMediaFileSystem.getVid…sortOrder, limit, offset)");
                                    List listPlus = CollectionsKt___CollectionsKt.plus((Collection) images2, (Iterable) videos);
                                    List<BdMediaItem> listLJII = BdMediaFileSystem.LJII(activity, str, strArr, str2, i, i2);
                                    Intrinsics.checkExpressionValueIsNotNull(listLJII, "BdMediaFileSystem.getMus…sortOrder, limit, offset)");
                                    images = CollectionsKt___CollectionsKt.plus((Collection) listPlus, (Iterable) listLJII);
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                List<BdMediaItem> images3 = BdMediaFileSystem.getImages(activity, str, strArr, str2, i, i2);
                                Intrinsics.checkExpressionValueIsNotNull(images3, "BdMediaFileSystem.getIma…sortOrder, limit, offset)");
                                List<BdMediaItem> videos2 = BdMediaFileSystem.getVideos(activity, str, strArr, str2, i, i2);
                                Intrinsics.checkExpressionValueIsNotNull(videos2, "BdMediaFileSystem.getVid…sortOrder, limit, offset)");
                                images = CollectionsKt___CollectionsKt.plus((Collection) images3, (Iterable) videos2);
                            }
                        } else {
                            images = BdMediaFileSystem.LJII(activity, str, strArr, str2, i, i2);
                        }
                    } else {
                        images = BdMediaFileSystem.getVideos(activity, str, strArr, str2, i, i2);
                    }
                } else {
                    images = BdMediaFileSystem.getImages(activity, str, strArr, str2, i, i2);
                }
                c538320Kx9.LIZ(ResultCode.RESULT_OK.getValue(), images, null);
                return Unit.INSTANCE;
            }
        });
    }

    public final void query$permission_keeper_storage_release(final Activity activity, final Uri uri, final String[] strArr, final String str, final String[] strArr2, final String str2, final int i, final int i2, final CancellationSignal cancellationSignal, final TimonMedia.ExtraInfo extraInfo, TimonMediaCallback<Cursor> timonMediaCallback) {
        extraInfo.LJFF = 310007;
        Map<String, String> map = extraInfo.LJI;
        String authority = uri.getAuthority();
        if (authority == null) {
            authority = "";
        }
        map.put("authority", authority);
        final C538320Kx9 c538320Kx9 = new C538320Kx9(timonMediaCallback, extraInfo);
        C538400KxH.LIZ(activity, extraInfo, C538400KxH.LIZIZ(activity, C538330KxA.LIZ(uri)), c538320Kx9, new Function0<Unit>() { // from class: com.bytedance.timon.permission.storage.manager.TimonMediaInternal$query$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Cursor cursorLIZIZ;
                Activity activity2 = activity;
                Uri uri2 = uri;
                String[] strArr3 = strArr;
                String str3 = str;
                String[] strArr4 = strArr2;
                String strRelease = str2;
                int i3 = i;
                int i4 = i2;
                CancellationSignal cancellationSignal2 = cancellationSignal;
                String str4 = extraInfo.LJIIIIZZ;
                C538320Kx9 c538320Kx92 = c538320Kx9;
                if (Build.VERSION.SDK_INT >= 30) {
                    ContentResolver contentResolver = activity2.getContentResolver();
                    Intrinsics.checkExpressionValueIsNotNull(contentResolver, "context.contentResolver");
                    Bundle bundle = new Bundle();
                    if (i3 > 0) {
                        bundle.putInt("android:query-arg-limit", i3);
                    }
                    bundle.putInt("android:query-arg-offset", i4);
                    if (strRelease != null && strRelease.length() != 0) {
                        bundle.putString("android:query-arg-sql-sort-order", strRelease);
                    }
                    bundle.putString("android:query-arg-sql-selection", str3);
                    bundle.putStringArray("android:query-arg-sql-selection-args", strArr4);
                    cursorLIZIZ = C0HE6.LIZ(contentResolver, uri2, strArr3, bundle, cancellationSignal2, str4);
                } else {
                    if (i3 != -1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append(" LIMIT ");
                        sb.append(i3);
                        sb.append(" OFFSET ");
                        sb.append(i4);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    ContentResolver contentResolver2 = activity2.getContentResolver();
                    Intrinsics.checkExpressionValueIsNotNull(contentResolver2, "context.contentResolver");
                    cursorLIZIZ = C0HE6.LIZIZ(contentResolver2, uri2, strArr3, str4, strArr4, str3, cancellationSignal2, strRelease);
                }
                c538320Kx92.LIZ(ResultCode.RESULT_OK.getValue(), cursorLIZIZ, null);
                return Unit.INSTANCE;
            }
        });
    }
}
