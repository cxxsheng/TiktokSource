package com.ss.android.ugc.aweme.im.sdk.debug.msgmock.pic;

import X.C0IF4;
import X.C0KV1;
import X.C0KV4;
import X.C0KV7;
import X.C0KV9;
import X.C1745370vPY;
import X.C1900090zR6;
import X.C2239721Ced;
import X.C527110Kf4;
import X.C579310Mh4;
import X.InterfaceC558490Loa;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imageformat.ImageFormatChecker;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS7S2300000_12;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS9S0410000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PictureMockViewModel extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final String a = "file://";
    public final List<C2239721Ced> b = new ArrayList();

    public static void Yk1(StringBuilder sb, String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("    ");
            sb2.append(str);
            sb2.append("  ");
            sb2.append(str2);
            sb2.append(" <br />");
            sb.append(StringBuilderCache.release(sb2));
        }
    }

    public final void bl1(StoryPictureContent storyPictureContent, Message message, boolean z, Function1<? super C2239721Ced, Unit> function1) {
        List<String> originUrlList;
        EncryptUrlModel originUrl = storyPictureContent.getOriginUrl();
        final ALambdaS9S0410000_12 aLambdaS9S0410000_12 = new ALambdaS9S0410000_12(this, (PictureMockViewModel) storyPictureContent, (StoryPictureContent) message, (Message) z, (boolean) function1, (Function1<? super C2239721Ced, Unit>) 1);
        String skey = null;
        if (originUrl != null) {
            originUrlList = originUrl.getOriginUrlList();
        } else {
            originUrlList = null;
        }
        if (originUrlList != null) {
            aLambdaS9S0410000_12.invoke(Boolean.FALSE);
        } else {
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("", "large", "still", "thumb", "medium");
            if (originUrl != null) {
                originUrl.batchFetchUrlList(arrayListArrayListOf, new InterfaceC558490Loa() { // from class: X.0Lob
                    @Override // X.InterfaceC558490Loa
                    public final void onFailure(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                    }

                    @Override // X.InterfaceC558490Loa
                    public final void onSuccess(List<C408980Fu1> results) {
                        Intrinsics.checkNotNullParameter(results, "results");
                        aLambdaS9S0410000_12.invoke(Boolean.TRUE);
                    }
                });
            }
        }
        EncryptUrlModel originUrl2 = storyPictureContent.getOriginUrl();
        if (originUrl2 != null) {
            skey = originUrl2.getSkey();
        }
        UrlModel url = storyPictureContent.getUrl("thumb");
        if (url != null) {
            Zk1(url, skey, z, "thumb", new ALambdaS932S0100000_48(function1, (Function1<? super C1745370vPY, Unit>) 203));
        }
        UrlModel url2 = storyPictureContent.getUrl("medium");
        if (url2 != null) {
            Zk1(url2, skey, z, "medium", new ALambdaS932S0100000_48(function1, (Function1<? super C1745370vPY, Unit>) 204));
        }
        UrlModel url3 = storyPictureContent.getUrl("large");
        if (url3 != null) {
            Zk1(url3, skey, z, "large", new ALambdaS932S0100000_48(function1, (Function1<? super C1745370vPY, Unit>) 205));
        }
        UrlModel url4 = storyPictureContent.getUrl("");
        if (url4 != null) {
            Zk1(url4, skey, z, "", new ALambdaS932S0100000_48(function1, (Function1<? super C1745370vPY, Unit>) 206));
        }
        UrlModel url5 = storyPictureContent.getUrl("still");
        if (url5 != null) {
            Zk1(url5, skey, z, "still", new ALambdaS932S0100000_48(function1, (Function1<? super C1745370vPY, Unit>) 207));
        }
        String picturePath = storyPictureContent.getPicturePath(message);
        if (picturePath != null) {
            UrlModel urlModel = new UrlModel();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append(picturePath);
            arrayList.add(StringBuilderCache.release(sb));
            urlModel.setUrlList(arrayList);
            C2239721Ced c2239721CedAl1 = al1(urlModel, picturePath, skey, "");
            c2239721CedAl1.LJIIIZ = "local";
            function1.invoke(c2239721CedAl1);
        }
    }

    public static C2239721Ced al1(UrlModel urlModel, String str, String str2, String str3) {
        String str4;
        C2239721Ced c2239721Ced = new C2239721Ced();
        c2239721Ced.LIZLLL = str2;
        c2239721Ced.LIZ = urlModel;
        c2239721Ced.LJII = str;
        String string = "";
        if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        c2239721Ced.LJFF = ImageFormatChecker.getImageFormat(str4).getName();
        c2239721Ced.LJ = C1900090zR6.LJIIIIZZ(str);
        if (C579310Mh4.LIZ == null) {
            C579310Mh4.LIZ = new C527110Kf4();
        }
        C579310Mh4.LIZ.getClass();
        int[] iArrLIZLLL = C527110Kf4.LIZLLL(str);
        c2239721Ced.LIZIZ = iArrLIZLLL[0];
        c2239721Ced.LIZJ = iArrLIZLLL[1];
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.outWidth = 100;
        options.outHeight = 100;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
        c2239721Ced.LJIIIIZZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.hasAlpha();
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = new StringBuilder();
            try {
                Intrinsics.checkNotNull(str);
                ExifInterface exifInterface = new ExifInterface(str);
                String attribute = exifInterface.getAttribute("Orientation");
                if (attribute != null) {
                    Yk1(sb, "ORIENTATION", attribute);
                }
                String attribute2 = exifInterface.getAttribute("DateTime");
                if (attribute2 != null) {
                    Yk1(sb, "DATETIME", attribute2);
                }
                String attribute3 = exifInterface.getAttribute("Make");
                if (attribute3 != null) {
                    Yk1(sb, "MAKE", attribute3);
                }
                String attribute4 = exifInterface.getAttribute("Model");
                if (attribute4 != null) {
                    Yk1(sb, "MODEL", attribute4);
                }
                String attribute5 = exifInterface.getAttribute("Flash");
                if (attribute5 != null) {
                    Yk1(sb, "FLASH", attribute5);
                }
                String attribute6 = exifInterface.getAttribute("ImageLength");
                if (attribute6 != null) {
                    Yk1(sb, "IMAGE_LENGTH", attribute6);
                }
                String attribute7 = exifInterface.getAttribute("ImageWidth");
                if (attribute7 != null) {
                    Yk1(sb, "IMAGE_WIDTH", attribute7);
                }
                String attribute8 = exifInterface.getAttribute("GPSLatitude");
                if (attribute8 != null) {
                    Yk1(sb, "GPS_LATITUDE", attribute8);
                }
                String attribute9 = exifInterface.getAttribute("GPSLongitude");
                if (attribute9 != null) {
                    Yk1(sb, "GPS_LONGITUDE", attribute9);
                }
                String attribute10 = exifInterface.getAttribute("GPSLatitudeRef");
                if (attribute10 != null) {
                    Yk1(sb, "GPS_LATITUDE_REF", attribute10);
                }
                String attribute11 = exifInterface.getAttribute("GPSLongitudeRef");
                if (attribute11 != null) {
                    Yk1(sb, "GPS_LONGITUDE_REF", attribute11);
                }
                String attribute12 = exifInterface.getAttribute("ExposureTime");
                if (attribute12 != null) {
                    Yk1(sb, "EXPOSURE_TIME", attribute12);
                }
                String attribute13 = exifInterface.getAttribute("DateTimeDigitized");
                if (attribute13 != null) {
                    Yk1(sb, "DATETIME_DIGITIZED", attribute13);
                }
                String attribute14 = exifInterface.getAttribute("SubSecTime");
                if (attribute14 != null) {
                    Yk1(sb, "SUBSEC_TIME", attribute14);
                }
                String attribute15 = exifInterface.getAttribute("GPSAltitude");
                if (attribute15 != null) {
                    Yk1(sb, "GPS_ALTITUDE", attribute15);
                }
                String attribute16 = exifInterface.getAttribute("GPSAltitudeRef");
                if (attribute16 != null) {
                    Yk1(sb, "GPS_ALTITUDE_REF", attribute16);
                }
                String attribute17 = exifInterface.getAttribute("GPSTimeStamp");
                if (attribute17 != null) {
                    Yk1(sb, "GPS_TIMESTAMP", attribute17);
                }
                String attribute18 = exifInterface.getAttribute("GPSDateStamp");
                if (attribute18 != null) {
                    Yk1(sb, "GPS_DATESTAMP", attribute18);
                }
                String attribute19 = exifInterface.getAttribute("WhiteBalance");
                if (attribute19 != null) {
                    Yk1(sb, "WHITE_BALANCE", attribute19);
                }
                String attribute20 = exifInterface.getAttribute("FocalLength");
                if (attribute20 != null) {
                    Yk1(sb, "FOCAL_LENGTH", attribute20);
                }
                String attribute21 = exifInterface.getAttribute("GPSProcessingMethod");
                if (attribute21 != null) {
                    Yk1(sb, "GPS_PROCESSING_METHOD", attribute21);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.deb.msg5.pic18.pic19", "gexi3", "java/lang/Exception", ProfileManager.VERSION);
            }
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        c2239721Ced.LJI = string;
        c2239721Ced.LJIIIZ = str3;
        return c2239721Ced;
    }

    public final void Zk1(UrlModel urlModel, String str, boolean z, String str2, Function1<? super C2239721Ced, Unit> function1) {
        String str3;
        List<String> urlList;
        ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(function1, (Function1<? super C1745370vPY, Unit>) 202);
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null) {
            str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        } else {
            str3 = null;
        }
        final String strLJ = C0IF4.LJ(str3);
        final ALambdaS7S2300000_12 aLambdaS7S2300000_12 = new ALambdaS7S2300000_12(this, (PictureMockViewModel) urlModel, (UrlModel) str, str2, (String) aLambdaS932S0100000_48, (Function1<? super C2239721Ced, Unit>) 0);
        C0KV9 c0kv9 = new C0KV9();
        c0kv9.LIZJ = str3;
        c0kv9.LJ = null;
        c0kv9.LJFF = z;
        c0kv9.LJII = strLJ;
        c0kv9.LIZIZ = str;
        c0kv9.LJIIIIZZ = new C0KV1();
        C0KV4.LIZ(c0kv9, new C0KV7() { // from class: X.0KVB
            @Override // X.C0KV7
            public final void LIZ(String downloadUrl, String str4) {
                Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
            }

            @Override // X.C0KV7
            public final void onPause(String downloadUrl, String str4) {
                Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
            }

            @Override // X.C0KV7
            public final void onFail(String downloadUrl, String str4) {
                Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
                aLambdaS7S2300000_12.invoke(null);
            }

            @Override // X.C0KV7
            public final void onSuccess(String downloadUrl, String str4) {
                Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
                Function1<String, Unit> function12 = aLambdaS7S2300000_12;
                StringBuilder sb = StringBuilderCache.get();
                String str5 = C0KV4.LIZ;
                sb.append(C0KV4.LIZ);
                sb.append(strLJ);
                function12.invoke(StringBuilderCache.release(sb));
            }

            @Override // X.C0KV7
            public final void LIZIZ(int i, String downloadUrl, String str4) {
                Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
            }
        });
    }
}
