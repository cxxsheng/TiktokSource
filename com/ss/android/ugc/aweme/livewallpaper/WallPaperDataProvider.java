package com.ss.android.ugc.aweme.livewallpaper;

import X.C0I89;
import X.C20715015uz;
import X.C2222081BrH;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.HashMap;

/* loaded from: classes43.dex */
public class WallPaperDataProvider extends ContentProvider {
    public static final String AUTHORITY;
    public static final Uri CONTENT_URI_FALL_BACK_VIDEO_PATH;
    public static final Uri CONTENT_URI_SET_WP_RESULT;
    public static final Uri CONTENT_URI_SOURCE;
    public static final Uri CONTENT_URI_VIDEO_HEIGHT;
    public static final Uri CONTENT_URI_VIDEO_PATH;
    public static final Uri CONTENT_URI_VIDEO_WIDTH;
    public Handler mHandler;
    public UriMatcher mMatcher;

    public int com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public Cursor com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.mMatcher = new UriMatcher(-1);
        String str = AUTHORITY;
        if (!TextUtils.isEmpty(str)) {
            this.mMatcher.addURI(str, "video_path", 16);
            this.mMatcher.addURI(str, "fall_back_video_path", 32);
            this.mMatcher.addURI(str, "set_wp_result", 48);
            this.mMatcher.addURI(str, "video_width", 64);
            this.mMatcher.addURI(str, "video_height", 80);
            this.mMatcher.addURI(str, "source", 96);
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WallPaperDataProvider_onCreate_mHandler");
        this.mHandler = transmitHandler;
        return false;
    }

    static {
        String str = C0I89.LIZJ;
        AUTHORITY = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("content://");
        sb.append(str);
        sb.append("/");
        sb.append("video_path");
        CONTENT_URI_VIDEO_PATH = Uri.parse(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("content://");
        sb2.append(str);
        sb2.append("/");
        sb2.append("video_width");
        CONTENT_URI_VIDEO_WIDTH = Uri.parse(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("content://");
        sb3.append(str);
        sb3.append("/");
        sb3.append("video_height");
        CONTENT_URI_VIDEO_HEIGHT = Uri.parse(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("content://");
        sb4.append(str);
        sb4.append("/");
        sb4.append("fall_back_video_path");
        CONTENT_URI_FALL_BACK_VIDEO_PATH = Uri.parse(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("content://");
        sb5.append(str);
        sb5.append("/");
        sb5.append("set_wp_result");
        CONTENT_URI_SET_WP_RESULT = Uri.parse(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("content://");
        sb6.append(str);
        sb6.append("/");
        sb6.append("source");
        CONTENT_URI_SOURCE = Uri.parse(StringBuilderCache.release(sb6));
    }

    private String getUriString(Uri uri) {
        return uri.toString();
    }

    private String getContentValueString(ContentValues contentValues) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{");
        sb.append(contentValues.toString());
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    private String getStringArrayString(String[] strArr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < strArr.length; i++) {
            sb.append(strArr[i]);
            if (i < strArr.length - 2) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    private String getCombineString(Object... objArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj instanceof Uri) {
                sb.append(getUriString((Uri) obj));
            } else if (obj instanceof String[]) {
                sb.append(getStringArrayString((String[]) obj));
            } else if (obj instanceof String) {
                sb.append(obj);
            } else if (obj instanceof ContentValues) {
                sb.append(getContentValueString((ContentValues) obj));
            }
            if (i < objArr.length - 2) {
                sb.append("---");
            }
        }
        return sb.toString();
    }

    public String com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider__getType$___twin___(Uri uri) {
        int iMatch = this.mMatcher.match(uri);
        if (iMatch != 16) {
            if (iMatch != 32) {
                if (iMatch != 64) {
                    if (iMatch != 80) {
                        if (iMatch != 96) {
                            return "";
                        }
                        return C2222081BrH.LJFF.LIZLLL.getSource();
                    }
                    return String.valueOf(C2222081BrH.LJFF.LIZLLL.getHeight());
                }
                return String.valueOf(C2222081BrH.LJFF.LIZLLL.getWidth());
            }
            return C20715015uz.LIZ();
        }
        return C2222081BrH.LJFF.LIZLLL.getVideoPath();
    }

    public static String com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(WallPaperDataProvider wallPaperDataProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, wallPaperDataProvider.getClass().getCanonicalName());
        return wallPaperDataProvider.com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider__getType$___twin___(uri);
    }

    public Uri com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider__insert$___twin___(Uri uri, final ContentValues contentValues) {
        if (contentValues != null && contentValues.size() != 0 && this.mMatcher.match(uri) == 48) {
            this.mHandler.post(new Runnable() { // from class: X.1BfO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean zBooleanValue;
                    InterfaceC2214721BfP interfaceC2214721BfP;
                    if (contentValues.getAsBoolean("result") != null) {
                        zBooleanValue = contentValues.getAsBoolean("result").booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    String asString = contentValues.getAsString("source");
                    String asString2 = contentValues.getAsString("message");
                    C2222081BrH c2222081BrH = C2222081BrH.LJFF;
                    if (((HashMap) c2222081BrH.LJ).size() != 0 && (interfaceC2214721BfP = (InterfaceC2214721BfP) ((HashMap) c2222081BrH.LJ).get(asString)) != null) {
                        interfaceC2214721BfP.onResult(zBooleanValue, asString2);
                    }
                }
            });
            return null;
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        String videoPath;
        int iMatch = this.mMatcher.match(uri);
        if (iMatch != 16) {
            if (iMatch != 32) {
                videoPath = "";
            } else {
                videoPath = C20715015uz.LIZ();
            }
        } else {
            videoPath = C2222081BrH.LJFF.LIZLLL.getVideoPath();
        }
        try {
            return ParcelFileDescriptor.open(new File(videoPath), 268435456);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.wal7", "opfi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static Uri com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(WallPaperDataProvider wallPaperDataProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, wallPaperDataProvider.getClass().getCanonicalName());
        return wallPaperDataProvider.com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(WallPaperDataProvider wallPaperDataProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, wallPaperDataProvider.getClass().getCanonicalName());
        return wallPaperDataProvider.com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(WallPaperDataProvider wallPaperDataProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, wallPaperDataProvider.getClass().getCanonicalName());
        return wallPaperDataProvider.com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(WallPaperDataProvider wallPaperDataProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, wallPaperDataProvider.getClass().getCanonicalName());
        return wallPaperDataProvider.com_ss_android_ugc_aweme_livewallpaper_WallPaperDataProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
