package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload;

import X.C1744840vOh;
import X.C1744940vOr;
import X.C1900090zR6;
import X.C19905212nf;
import X.C21443618pD;
import X.C525130Kbs;
import X.C558610Lom;
import X.C558620Lon;
import X.C559630LqQ;
import X.InterfaceC1746620vRZ;
import X.InterfaceC558310LoI;
import X.InterfaceC558330LoK;
import X.InterfaceC579760Mhn;
import Y.AConsumerS131S0100000_44;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.IMPicUploadPreHeatExp;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class UploadManager {
    public static volatile UploadManager LIZIZ;
    public final BDUploadController LIZ = new BDUploadController();

    public static boolean LIZ(long j) {
        return j == 10401 || j == 10402 || j == 10403 || j == 10408 || j == 100026 || j == 100028 || j == 0;
    }

    public static UploadManager LIZJ() {
        if (LIZIZ == null) {
            synchronized (UploadManager.class) {
                if (LIZIZ == null) {
                    LIZIZ = new UploadManager();
                }
            }
        }
        return LIZIZ;
    }

    public UploadManager() {
        if (((C19905212nf) IMPicUploadPreHeatExp.LIZIZ.getValue()).LIZ()) {
            PlatformAbility.LIZIZ.getAvTools().initBDUploadSDKConfigDir();
        }
    }

    public final void LIZLLL() {
        if (((C19905212nf) IMPicUploadPreHeatExp.LIZIZ.getValue()).LIZ()) {
            BDUploadController bDUploadController = this.LIZ;
            bDUploadController.getClass();
            C21443618pD.LIZ(3, 3, false).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(bDUploadController, 141), 51), new AConsumerS131S0100000_44((Function1) AFLambdaS356S0000000_4.get$arr$(353), 51));
        }
    }

    public static long LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return -6L;
        }
        if (!C1900090zR6.LIZIZ(str)) {
            return -7L;
        }
        return 0L;
    }

    public final void LJ(String localPath, final InterfaceC1746620vRZ interfaceC1746620vRZ) {
        BDUploadController bDUploadController = this.LIZ;
        InterfaceC558310LoI interfaceC558310LoI = new InterfaceC558310LoI() { // from class: X.0vRa
            @Override // X.InterfaceC558310LoI
            public final /* synthetic */ void LIZ() {
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
                InterfaceC1746620vRZ interfaceC1746620vRZ2 = interfaceC1746620vRZ;
                if (interfaceC1746620vRZ2 != null) {
                    interfaceC1746620vRZ2.LIZIZ(d);
                }
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon) {
                InterfaceC1746620vRZ interfaceC1746620vRZ2 = interfaceC1746620vRZ;
                if (interfaceC1746620vRZ2 != null) {
                    interfaceC1746620vRZ2.LIZJ(c558620Lon);
                }
            }

            @Override // X.InterfaceC558310LoI
            public final void LJ(UrlModel urlModel, String str) {
                InterfaceC1746620vRZ interfaceC1746620vRZ2 = interfaceC1746620vRZ;
                if (interfaceC1746620vRZ2 != null) {
                    if (urlModel instanceof EncryptUrlModel) {
                        interfaceC1746620vRZ2.LJIIJJI((EncryptUrlModel) urlModel, str);
                        return;
                    }
                    C558610Lom c558610Lom = new C558610Lom(3);
                    c558610Lom.LIZ(-14L);
                    C558620Lon c558620Lon = c558610Lom.LIZ;
                    c558620Lon.LIZLLL = "uploadAudio";
                    interfaceC1746620vRZ2.LIZJ(c558620Lon);
                }
            }
        };
        bDUploadController.getClass();
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        bDUploadController.LJIIJ(localPath, new C1744840vOh(1, 15), 1, false, interfaceC558310LoI, 0, null);
    }

    public final void LJFF(final long j, final String fileUri, final FileMessageSender.Uploader callback) {
        final BDUploadController bDUploadController = this.LIZ;
        bDUploadController.getClass();
        Intrinsics.checkNotNullParameter(fileUri, "fileUri");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C21443618pD.LIZ(9, 3, false).subscribe(new AConsumerS131S0100000_44((Function1) new Function1<UploadAuthKeyConfigV2, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController$uploadFile$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UploadAuthKeyConfigV2 uploadAuthKeyConfigV2) {
                UploadAuthKeyConfigV2 uploadAuthKeyConfigV22 = uploadAuthKeyConfigV2;
                try {
                    UploadManager uploadManagerLIZJ = UploadManager.LIZJ();
                    String str = fileUri;
                    uploadManagerLIZJ.getClass();
                    long jLIZIZ = UploadManager.LIZIZ(str);
                    if (jLIZIZ != 0) {
                        InterfaceC579760Mhn interfaceC579760Mhn = callback;
                        C558610Lom c558610Lom = new C558610Lom(3);
                        c558610Lom.LIZ(jLIZIZ);
                        C558620Lon c558620Lon = c558610Lom.LIZ;
                        c558620Lon.LIZLLL = "uploadFile";
                        interfaceC579760Mhn.LIZJ(c558620Lon);
                    } else if (uploadAuthKeyConfigV22 != null && uploadAuthKeyConfigV22.getPublicFileConfig() != null) {
                        BDUploadController bDUploadController2 = bDUploadController;
                        long j2 = j;
                        String str2 = fileUri;
                        UploadConfigV2 publicFileConfig = uploadAuthKeyConfigV22.getPublicFileConfig();
                        Intrinsics.checkNotNull(publicFileConfig);
                        bDUploadController2.LIZJ(j2, str2, publicFileConfig, callback);
                    } else {
                        InterfaceC579760Mhn interfaceC579760Mhn2 = callback;
                        C558610Lom c558610Lom2 = new C558610Lom(3);
                        c558610Lom2.LIZ(-15L);
                        C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                        c558620Lon2.LIZLLL = "uploadFile";
                        interfaceC579760Mhn2.LIZJ(c558620Lon2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.ttu.BDUploadController$uploadFile$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    InterfaceC579760Mhn interfaceC579760Mhn3 = callback;
                    C558610Lom c558610Lom3 = new C558610Lom(3);
                    c558610Lom3.LIZ(-1L);
                    c558610Lom3.LIZIZ(e);
                    C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                    c558620Lon3.LIZLLL = "uploadFile_after_auth";
                    interfaceC579760Mhn3.LIZJ(c558620Lon3);
                    C559630LqQ.LJI(e, false, false, 12);
                }
                return Unit.INSTANCE;
            }
        }, 51), new AConsumerS131S0100000_44((Function1) new ALambdaS897S0100000_13(callback, 438), 51));
    }

    public final void LJIIIIZZ(String str, final int i, final int i2, final InterfaceC558330LoK interfaceC558330LoK, final String str2) {
        this.LIZ.LJFF(str, i, new InterfaceC558310LoI() { // from class: X.0LoP
            public final /* synthetic */ boolean c = false;

            @Override // X.InterfaceC558310LoI
            public final /* synthetic */ void LIZ() {
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
                InterfaceC558330LoK interfaceC558330LoK2 = interfaceC558330LoK;
                if (interfaceC558330LoK2 != null) {
                    interfaceC558330LoK2.LIZIZ(d);
                }
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon) {
                InterfaceC558330LoK interfaceC558330LoK2 = interfaceC558330LoK;
                if (interfaceC558330LoK2 != null) {
                    interfaceC558330LoK2.LIZJ(c558620Lon);
                }
            }

            @Override // X.InterfaceC558310LoI
            public final void LJ(UrlModel urlModel, String str3) {
                int i3 = i;
                if (i3 == 0) {
                    ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
                    C525130Kbs.LJ(1, urlModel, Boolean.valueOf(this.c), str2);
                } else if (i3 == 1) {
                    ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap2 = C525130Kbs.LIZ;
                    String str4 = str2;
                    C525130Kbs.LJ(i2, urlModel, Boolean.valueOf(this.c), str4);
                }
                InterfaceC558330LoK interfaceC558330LoK2 = interfaceC558330LoK;
                if (interfaceC558330LoK2 != null) {
                    interfaceC558330LoK2.LJIILL(urlModel, str3, true);
                }
            }
        });
    }

    public final void LJI(String str, int i, int i2, InterfaceC558330LoK interfaceC558330LoK, String str2, boolean z, boolean z2) {
        LJII(str, i, i2, interfaceC558330LoK, str2, z, z2, new C1744840vOh(), new C1744940vOr());
    }

    public final void LJII(final String localPath, final int i, final int i2, final InterfaceC558330LoK interfaceC558330LoK, final String str, final boolean z, final boolean z2, C1744840vOh uploadTypeConfig, C1744940vOr imageExtData) {
        ImResCacheModel imResCacheModelLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImageUpLoad] before upload, path = ");
        sb.append(localPath);
        sb.append(" origin path = ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        if (C1900090zR6.LIZ(localPath)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[ImageUpLoad] before upload file exist, and it size = ");
            sb2.append(C1900090zR6.LJIIJJI(localPath));
            IMLog.i(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("uploadImage isSendVideoCheckPic ");
        sb3.append(z2);
        sb3.append(" localPath ");
        sb3.append(localPath);
        IMLog.i("UploadManager-im-media", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("uploadImage originPath ");
        sb4.append(str);
        sb4.append(" isSendRaw ");
        sb4.append(z);
        IMLog.i("UploadManager-im-media", StringBuilderCache.release(sb4));
        if (z2 && (imResCacheModelLIZJ = C525130Kbs.LIZJ(i2, null, localPath)) != null && imResCacheModelLIZJ.isValid()) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("getCache In DB Success imResCacheModel=");
            sb5.append(imResCacheModelLIZJ);
            IMLog.i("UploadManager-im-media", StringBuilderCache.release(sb5));
            if (interfaceC558330LoK != null) {
                interfaceC558330LoK.LJIILL(imResCacheModelLIZJ.getImageContent(), localPath, false);
                return;
            }
            return;
        }
        BDUploadController bDUploadController = this.LIZ;
        InterfaceC558310LoI interfaceC558310LoI = new InterfaceC558310LoI() { // from class: X.18p9
            @Override // X.InterfaceC558310LoI
            public final void LIZ() {
                IMLog.i("UploadManager-im-media", "uploadImage onRetry");
                InterfaceC558330LoK interfaceC558330LoK2 = interfaceC558330LoK;
                if (interfaceC558330LoK2 != null && (interfaceC558330LoK2 instanceof InterfaceC1745180vPF)) {
                    ((InterfaceC1745180vPF) interfaceC558330LoK2).LIZ();
                }
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
                InterfaceC558330LoK interfaceC558330LoK2 = interfaceC558330LoK;
                if (interfaceC558330LoK2 != null) {
                    interfaceC558330LoK2.LIZIZ(d);
                }
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("uploadImage onError");
                sb6.append(c558620Lon);
                IMLog.i("UploadManager-im-media", StringBuilderCache.release(sb6));
                InterfaceC558330LoK interfaceC558330LoK2 = interfaceC558330LoK;
                if (interfaceC558330LoK2 != null) {
                    interfaceC558330LoK2.LIZJ(c558620Lon);
                }
            }

            @Override // X.InterfaceC558310LoI
            public final void LJ(UrlModel urlModel, String str2) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("uploadImage originPath ");
                sb6.append(str);
                sb6.append(" uploadPath ");
                sb6.append(str2);
                sb6.append(" urlModel ");
                sb6.append(urlModel);
                sb6.append(" actionType ");
                sb6.append(i);
                sb6.append(" saveType ");
                sb6.append(i2);
                IMLog.i("UploadManager-im-media", StringBuilderCache.release(sb6));
                int i3 = i;
                if (i3 == 0) {
                    if (z2) {
                        ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
                        C525130Kbs.LJ(1, urlModel, null, localPath);
                    } else {
                        ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap2 = C525130Kbs.LIZ;
                        C525130Kbs.LJ(1, urlModel, Boolean.valueOf(z), str);
                    }
                } else if (i3 == 1) {
                    ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap3 = C525130Kbs.LIZ;
                    String str3 = str;
                    C525130Kbs.LJ(i2, urlModel, Boolean.valueOf(z), str3);
                }
                InterfaceC558330LoK interfaceC558330LoK2 = interfaceC558330LoK;
                if (interfaceC558330LoK2 != null) {
                    interfaceC558330LoK2.LJIILL(urlModel, str2, true);
                }
            }
        };
        bDUploadController.getClass();
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(uploadTypeConfig, "uploadTypeConfig");
        Intrinsics.checkNotNullParameter(imageExtData, "imageExtData");
        bDUploadController.LJIIJ(localPath, uploadTypeConfig, i, false, interfaceC558310LoI, 0, imageExtData);
    }
}
