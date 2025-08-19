package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload;

import O.O;
import X.C0MGV;
import X.C1740710vI2;
import X.C1744560vOF;
import X.C1744840vOh;
import X.C1744940vOr;
import X.C19905212nf;
import X.C21442418p1;
import X.C21442718p4;
import X.C21443618pD;
import X.C21444418pL;
import X.C21445418pV;
import X.C558610Lom;
import X.C558620Lon;
import X.C559630LqQ;
import X.InterfaceC21443718pE;
import X.InterfaceC21443818pF;
import X.InterfaceC21444218pJ;
import X.InterfaceC558310LoI;
import X.InterfaceC558370LoO;
import X.InterfaceC579760Mhn;
import X.InterfaceC972210bIW;
import Y.AConsumerS131S0100000_44;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.abtest.IMPicUploadPreHeatExp;
import com.ss.android.ugc.aweme.im.abtest.ImBDUploadConfigSetting;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController$internalBDImageUpload$1;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImageUploadFlowOpt;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedFileItem;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.bduploader.BDExternalFileReader;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderListener;
import com.ss.bduploader.BDMediaDataReader;
import com.ss.bduploader.BDObjectInfo;
import com.ss.bduploader.BDObjectUploader;
import com.ss.bduploader.BDObjectUploaderListener;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import com.ss.bduploader.UploadEventManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class BDUploadController extends C21444418pL {
    public final ConcurrentHashMap<Long, BDVideoUploader> LIZLLL = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Long, BDObjectUploader> LJ = new ConcurrentHashMap<>();
    public final LinkedHashSet<BDImageUploader> LIZ = new LinkedHashSet<>();
    public final LinkedHashSet<InterfaceC21443718pE> LIZIZ = new LinkedHashSet<>();
    public final LinkedHashSet<BDVideoUploader> LIZJ = new LinkedHashSet<>();

    public static void LJII() {
        JSONArray jSONArrayPopAllEvents = UploadEventManager.instance.popAllEvents();
        if (jSONArrayPopAllEvents != null) {
            int length = jSONArrayPopAllEvents.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayPopAllEvents, i);
                    if (jSONObject != null) {
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(jSONObject.get("event").toString(), jSONObject, "com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController", "com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController", "uploadLogReport", "()V", "0");
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.ttu.bdu3", "uplr", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public final void LJ(BDVideoUploader bDVideoUploader) {
        LinkedHashSet<BDVideoUploader> linkedHashSet = this.LIZJ;
        if (linkedHashSet != null) {
            linkedHashSet.remove(bDVideoUploader);
        }
        LJII();
        bDVideoUploader.close();
    }

    public final void LJFF(String localPath, int i, InterfaceC558310LoI interfaceC558310LoI) {
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        C1744840vOh c1744840vOh = new C1744840vOh(null, 28);
        if (C1744560vOF.LIZ()) {
            LJIIJ(localPath, c1744840vOh, i, false, interfaceC558310LoI, 0, null);
        } else {
            LJIIJ(localPath, c1744840vOh, i, false, interfaceC558310LoI, 0, null);
        }
    }

    public final void LIZJ(long j, String fileUri, UploadConfigV2 uploadConfigV2, final InterfaceC579760Mhn interfaceC579760Mhn) {
        Object objCreateFailure;
        Pair pair;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("internalUploadFile localPath=");
        sb.append(fileUri);
        sb.append(" uploadCallback=");
        sb.append(interfaceC579760Mhn);
        sb.append(" uploadFileConfig=");
        sb.append(uploadConfigV2);
        IMLog.i("BDUploadController", StringBuilderCache.release(sb));
        Intrinsics.checkNotNullParameter(fileUri, "fileUri");
        String str = "";
        if (uploadConfigV2 == null) {
            pair = new Pair(null, new Pair(-15L, ""));
        } else {
            try {
                BDObjectUploader bDObjectUploader = new BDObjectUploader();
                C21442718p4 c21442718p4LIZIZ = ImBDUploadConfigSetting.LIZ().LIZIZ();
                if (c21442718p4LIZIZ == null) {
                    c21442718p4LIZIZ = new C21442718p4("vas-lf-x.douyin.com", 2, 1, 40, 1048576, 524288, 2, 30, 6, 40, 10000, 1, 1, 0);
                }
                final Uri uri = Uri.parse(fileUri);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                bDObjectUploader.setMediaDataReader(new BDMediaDataReader(uri) { // from class: X.0IF2
                    public final long LIZ;
                    public final BufferedInputStream LIZIZ;

                    @Override // com.ss.bduploader.BDMediaDataReader
                    public final int open(int i) {
                        if (this.LIZIZ != null) {
                            return 1;
                        }
                        return -1;
                    }

                    @Override // com.ss.bduploader.BDMediaDataReader
                    public final int close(int i) {
                        Object objCreateFailure2;
                        try {
                            BufferedInputStream bufferedInputStream = this.LIZIZ;
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                                objCreateFailure2 = Unit.INSTANCE;
                            } else {
                                objCreateFailure2 = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.ttu.fil27", "clo", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                        if (thM1869exceptionOrNullimpl != null) {
                            IMLog.LIZLLL("FileUploadReaderImpl", "failed to close input steam", thM1869exceptionOrNullimpl);
                            return 0;
                        }
                        return 0;
                    }

                    {
                        Object objCreateFailure2;
                        String scheme;
                        long statSize;
                        Intrinsics.checkNotNullParameter(uri, "fileUri");
                        try {
                            scheme = uri.getScheme();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.ttu.fil27", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (scheme != null) {
                            int iHashCode = scheme.hashCode();
                            if (iHashCode != 3143036) {
                                if (iHashCode == 951530617 && scheme.equals(MiPushMessage.KEY_CONTENT)) {
                                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = C1740710vI2.LIZJ().getContentResolver().openFileDescriptor(uri, "r");
                                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                                        statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                                    } else {
                                        statSize = 0;
                                    }
                                    this.LIZ = statSize;
                                    this.LIZIZ = new BufferedInputStream(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptorOpenFileDescriptor));
                                    objCreateFailure2 = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure2);
                                }
                            } else if (scheme.equals("file")) {
                                File file = new File(uri.getPath());
                                this.LIZ = file.length();
                                this.LIZIZ = new BufferedInputStream(new FileInputStream(file));
                                objCreateFailure2 = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure2);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                            if (thM1869exceptionOrNullimpl != null) {
                                IMLog.LIZLLL("FileUploadReaderImpl", "failed to init reader", thM1869exceptionOrNullimpl);
                                return;
                            }
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("unsupport uri:");
                        sb2.append(uri);
                        throw new RuntimeException(StringBuilderCache.release(sb2));
                    }

                    @Override // com.ss.bduploader.BDMediaDataReader
                    public final long getValue(int i, int i2) {
                        if (i2 == 0) {
                            return this.LIZ;
                        }
                        return 0L;
                    }

                    @Override // com.ss.bduploader.BDMediaDataReader
                    public final int read(int i, long j2, byte[] bArr, int i2) {
                        Object objCreateFailure2;
                        int i3;
                        try {
                            if (j2 > this.LIZ) {
                                i3 = 0;
                            } else {
                                BufferedInputStream bufferedInputStream = this.LIZIZ;
                                if (bufferedInputStream != null) {
                                    i3 = bufferedInputStream.read(bArr);
                                } else {
                                    i3 = -1;
                                }
                            }
                            objCreateFailure2 = Integer.valueOf(i3);
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.ttu.fil27", "rea", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                        if (thM1869exceptionOrNullimpl != null) {
                            IMLog.LIZLLL("FileUploadReaderImpl", "failed to read file", thM1869exceptionOrNullimpl);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure2)) {
                            objCreateFailure2 = -1;
                        }
                        return ((Number) objCreateFailure2).intValue();
                    }
                }, 1);
                bDObjectUploader.setUploadDomain(c21442718p4LIZIZ.LIZIZ());
                bDObjectUploader.setTopAccessKey(uploadConfigV2.accessKey);
                bDObjectUploader.setTopSecretKey(uploadConfigV2.secretKey);
                bDObjectUploader.setTopSessionToken(uploadConfigV2.sessionToken);
                bDObjectUploader.setSpaceName(uploadConfigV2.spaceName);
                bDObjectUploader.setSliceRetryCount(c21442718p4LIZIZ.LJII());
                bDObjectUploader.setFileRetryCount(c21442718p4LIZIZ.LIZJ());
                bDObjectUploader.setRWTimeout(c21442718p4LIZIZ.LJI());
                bDObjectUploader.setSliceSize(c21442718p4LIZIZ.LJIIIIZZ());
                bDObjectUploader.setSliceThreshold(c21442718p4LIZIZ.LJIIIZ());
                bDObjectUploader.setSocketNum(c21442718p4LIZIZ.LJIIJ());
                bDObjectUploader.setMaxFailTime(c21442718p4LIZIZ.LJFF());
                bDObjectUploader.setTranTimeOutUnit(c21442718p4LIZIZ.LJIIJJI());
                bDObjectUploader.setEnableHttps(c21442718p4LIZIZ.LIZLLL());
                bDObjectUploader.setNetworkType(403, c21442718p4LIZIZ.LJ());
                bDObjectUploader.setNetworkType(404, c21442718p4LIZIZ.LIZ());
                bDObjectUploader.setServerParameter(C21445418pV.LIZIZ());
                bDObjectUploader.setEnableCommitUpload(true);
                bDObjectUploader.setEnableGcmEnc(true);
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                if (platformAbility.getLocalTest().enablePpe()) {
                    TreeMap<String, Object> treeMap = new TreeMap<>();
                    String ppeLane = platformAbility.getLocalTest().getPpeLane();
                    if (ppeLane != null) {
                        str = ppeLane;
                    }
                    treeMap.put("x-tt-env", str);
                    treeMap.put("x-use-ppe", ProfileManager.VERSION);
                    bDObjectUploader.setCustomHttpHeaders(treeMap);
                }
                objCreateFailure = new Pair(bDObjectUploader, null);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.ttu.bdu4", "gbdobupl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C559630LqQ.LJI(thM1869exceptionOrNullimpl, false, false, 12);
                objCreateFailure = new Pair(null, new Pair(-31L, Log.getStackTraceString(thM1869exceptionOrNullimpl)));
            }
            pair = (Pair) objCreateFailure;
        }
        final BDObjectUploader bDObjectUploader2 = (BDObjectUploader) pair.getFirst();
        Pair pair2 = (Pair) pair.getSecond();
        if (bDObjectUploader2 == null) {
            if (pair2 != null) {
                C558610Lom c558610Lom = new C558610Lom(3);
                c558610Lom.LIZ(((Number) pair2.getFirst()).longValue());
                String str2 = (String) pair2.getSecond();
                C558620Lon c558620Lon = c558610Lom.LIZ;
                c558620Lon.LIZJ = str2;
                c558620Lon.LIZLLL = "internalBDVideoUpload";
                interfaceC579760Mhn.LIZJ(c558620Lon);
                return;
            }
            C558610Lom c558610Lom2 = new C558610Lom(3);
            c558610Lom2.LIZ(-17L);
            C558620Lon c558620Lon2 = c558610Lom2.LIZ;
            c558620Lon2.LIZLLL = "internalBDVideoUpload";
            interfaceC579760Mhn.LIZJ(c558620Lon2);
            return;
        }
        bDObjectUploader2.setListener(new BDObjectUploaderListener() { // from class: X.18p6
            @Override // com.ss.bduploader.BDObjectUploaderListener
            public final void onLog(int i, int i2, String s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // com.ss.bduploader.BDObjectUploaderListener
            public final int objectUploadCheckNetState(int i, int i2) {
                return NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ()) ? 1 : 0;
            }

            @Override // com.ss.bduploader.BDObjectUploaderListener
            public final void onNotify(int i, long j2, BDObjectInfo bDObjectInfo) {
                Object objCreateFailure2;
                long j3;
                if (i != 1) {
                    if (i != 3) {
                        if (i != 6) {
                            if (i == 7) {
                                InterfaceC579760Mhn interfaceC579760Mhn2 = interfaceC579760Mhn;
                                C558610Lom c558610Lom3 = new C558610Lom(3);
                                if (bDObjectInfo != null) {
                                    j3 = bDObjectInfo.mErrorCode;
                                } else {
                                    j3 = 0;
                                }
                                c558610Lom3.LIZ(j3);
                                C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                                c558620Lon3.LIZJ = "upload failed";
                                c558620Lon3.LIZLLL = "uploadFile_MsgIsFail";
                                interfaceC579760Mhn2.LIZJ(c558620Lon3);
                                bDObjectUploader2.close();
                                return;
                            }
                            return;
                        }
                        String str3 = null;
                        try {
                            Intrinsics.checkNotNull(bDObjectInfo);
                            JSONObject jSONObject = new JSONObject(bDObjectInfo.mEncryptionMeta);
                            String strOptString = jSONObject.optString("SecretKey");
                            if (StringsKt__StringsKt.isBlank(strOptString)) {
                                strOptString = null;
                            }
                            Intrinsics.checkNotNull(strOptString);
                            String strOptString2 = jSONObject.optString("Uri");
                            if (StringsKt__StringsKt.isBlank(strOptString2)) {
                                strOptString2 = null;
                            }
                            Intrinsics.checkNotNull(strOptString2);
                            objCreateFailure2 = new EncryptedFileItem(strOptString, strOptString2, System.currentTimeMillis());
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.ttu.BDUploadController$internalBDObjectUpload$1", "ono", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure2)) {
                            objCreateFailure2 = null;
                        }
                        EncryptedFileItem encryptedFileItem = (EncryptedFileItem) objCreateFailure2;
                        if (encryptedFileItem == null) {
                            InterfaceC579760Mhn interfaceC579760Mhn3 = interfaceC579760Mhn;
                            C558610Lom c558610Lom4 = new C558610Lom(3);
                            c558610Lom4.LIZ(-18L);
                            C558620Lon c558620Lon4 = c558610Lom4.LIZ;
                            c558620Lon4.LIZLLL = "internalBDObjectUpload";
                            interfaceC579760Mhn3.LIZJ(c558620Lon4);
                            if (bDObjectInfo != null) {
                                str3 = bDObjectInfo.mEncryptionMeta;
                            }
                            IMLog.i(O.C("File upload complete but failed to parse meta info: ", str3));
                        } else {
                            interfaceC579760Mhn.LJIILLIIL(encryptedFileItem);
                        }
                        bDObjectUploader2.close();
                        return;
                    }
                    interfaceC579760Mhn.onCancel();
                    bDObjectUploader2.close();
                    return;
                }
                interfaceC579760Mhn.LIZIZ(j2 / 100);
            }
        });
        this.LJ.put(Long.valueOf(j), bDObjectUploader2);
        bDObjectUploader2.start();
    }

    public final void LJI(List localPathList, int i, C1744840vOh uploadTypeConfig, C1744940vOr imageExtData, InterfaceC21443818pF interfaceC21443818pF) {
        Intrinsics.checkNotNullParameter(localPathList, "localPathList");
        Intrinsics.checkNotNullParameter(uploadTypeConfig, "uploadTypeConfig");
        Intrinsics.checkNotNullParameter(imageExtData, "imageExtData");
        LJIIIZ(this, localPathList, uploadTypeConfig, i, false, interfaceC21443818pF, 0);
    }

    public final void LJIIIIZZ(final String str, boolean z, final boolean z2, final C0MGV c0mgv, final int i) {
        C21443618pD.LIZ(2, 3, z).subscribe(new AConsumerS131S0100000_44((Function1) new Function1<UploadAuthKeyConfigV2, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController$uploadVideo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UploadAuthKeyConfigV2 uploadAuthKeyConfigV2) {
                UploadAuthKeyConfigV2 uploadAuthKeyConfigV22 = uploadAuthKeyConfigV2;
                try {
                    UploadManager uploadManagerLIZJ = UploadManager.LIZJ();
                    String str2 = str;
                    uploadManagerLIZJ.getClass();
                    long jLIZIZ = UploadManager.LIZIZ(str2);
                    if (jLIZIZ != 0) {
                        C0MGV c0mgv2 = c0mgv;
                        if (c0mgv2 != null) {
                            C558610Lom c558610Lom = new C558610Lom(3);
                            c558610Lom.LIZ(jLIZIZ);
                            C558620Lon c558620Lon = c558610Lom.LIZ;
                            c558620Lon.LIZLLL = "uploadVideo";
                            c0mgv2.LIZJ(c558620Lon);
                        }
                    } else if (uploadAuthKeyConfigV22 != null && uploadAuthKeyConfigV22.getPublicImageConfig() != null) {
                        BDUploadController bDUploadController = this;
                        String str3 = str;
                        UploadConfigV2 publicImageConfig = uploadAuthKeyConfigV22.getPublicImageConfig();
                        Intrinsics.checkNotNull(publicImageConfig);
                        bDUploadController.LIZLLL(str3, publicImageConfig, c0mgv, i, z2);
                    } else {
                        C0MGV c0mgv3 = c0mgv;
                        if (c0mgv3 != null) {
                            C558610Lom c558610Lom2 = new C558610Lom(3);
                            c558610Lom2.LIZ(-15L);
                            C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                            c558620Lon2.LIZLLL = "uploadVideo";
                            c0mgv3.LIZJ(c558620Lon2);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.ttu.BDUploadController$uploadVideo$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    C0MGV c0mgv4 = c0mgv;
                    if (c0mgv4 != null) {
                        C558610Lom c558610Lom3 = new C558610Lom(3);
                        c558610Lom3.LIZ(-1L);
                        c558610Lom3.LIZIZ(e);
                        C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                        c558620Lon3.LIZLLL = "uploadVideo_after_auth";
                        c0mgv4.LIZJ(c558620Lon3);
                    }
                    C559630LqQ.LJI(e, false, false, 12);
                }
                return Unit.INSTANCE;
            }
        }, 51), new AConsumerS131S0100000_44((Function1) new ALambdaS897S0100000_13(c0mgv, 439), 51));
    }

    public final void LIZLLL(final String str, UploadConfigV2 uploadConfigV2, final C0MGV c0mgv, final int i, final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("internalUploadVideo localPath=");
        sb.append(str);
        sb.append(" uploadCallback=");
        sb.append(c0mgv);
        sb.append(" uploadImageConfig=");
        sb.append(uploadConfigV2);
        IMLog.i("BDUploadController", StringBuilderCache.release(sb));
        Pair<BDVideoUploader, Pair<Long, String>> pairLIZIZ = C21442418p1.LIZIZ(uploadConfigV2, str, z);
        final BDVideoUploader first = pairLIZIZ.getFirst();
        Pair<Long, String> second = pairLIZIZ.getSecond();
        if (first == null) {
            if (second != null) {
                if (c0mgv != null) {
                    C558610Lom c558610Lom = new C558610Lom(3);
                    c558610Lom.LIZ(second.getFirst().longValue());
                    String second2 = second.getSecond();
                    C558620Lon c558620Lon = c558610Lom.LIZ;
                    c558620Lon.LIZJ = second2;
                    c558620Lon.LIZLLL = "internalBDVideoUpload";
                    c0mgv.LIZJ(c558620Lon);
                    return;
                }
                return;
            }
            if (c0mgv == null) {
                return;
            }
            C558610Lom c558610Lom2 = new C558610Lom(3);
            c558610Lom2.LIZ(-17L);
            C558620Lon c558620Lon2 = c558610Lom2.LIZ;
            c558620Lon2.LIZLLL = "internalBDVideoUpload";
            c0mgv.LIZJ(c558620Lon2);
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        first.setListener(new BDVideoUploaderListener() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController$internalBDVideoUpload$1
            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final String getStringFromExtern(int i2) {
                return null;
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final void onLog(int i2, int i3, String s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final void onUploadVideoStage(int i2, long j) {
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final int videoUploadCheckNetState(int i2, int i3) {
                return com.ss.android.ugc.aweme.utils.NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ()) ? 1 : 0;
            }

            /* JADX WARN: Removed duplicated region for block: B:39:0x013b  */
            @Override // com.ss.bduploader.BDVideoUploaderListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onNotify(int r19, long r20, com.ss.bduploader.BDVideoInfo r22) {
                /*
                    Method dump skipped, instructions count: 358
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController$internalBDVideoUpload$1.onNotify(int, long, com.ss.bduploader.BDVideoInfo):void");
            }
        });
        LinkedHashSet<BDVideoUploader> linkedHashSet = this.LIZJ;
        if (linkedHashSet != null) {
            linkedHashSet.add(first);
        }
        first.start();
    }

    /* JADX WARN: Failed to calculate best type for var: r16v0 ??
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:156)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:133)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:238)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
     */
    /* JADX WARN: Failed to calculate best type for var: r16v0 ??
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:145)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:123)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:101)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    /* JADX WARN: Failed to calculate best type for var: r17v0 ??
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:156)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:133)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:238)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
     */
    /* JADX WARN: Failed to calculate best type for var: r17v0 ??
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:145)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:123)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:101)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    /* JADX WARN: Multi-variable type inference failed. Error: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:70)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:116)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
     */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0193: MOVE (r1 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY]) (LINE:84345235), block:B:54:0x0193 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x0195: MOVE (r0 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY]) (LINE:84345237), block:B:54:0x0193 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0170: IF  (r8 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:50:0x0184 (LINE:84345200), block:B:48:0x0170 */
    public final void LIZIZ(BDVideoUploader bDVideoUploader, C0MGV c0mgv, BDVideoInfo bDVideoInfo, String str, boolean z) {
        InterfaceC558370LoO interfaceC558370LoO;
        BDVideoUploader bDVideoUploader2;
        BDUploadController bDUploadController;
        String asString;
        String asString2;
        String asString3;
        String asString4;
        if (bDVideoInfo == null) {
            IMLog.e("BDUploadController", "bdVideoInfo is null");
            return;
        }
        try {
            try {
                EncryptedVideoContent encryptedVideoContent = new EncryptedVideoContent();
                if (z) {
                    encryptedVideoContent.setVid(bDVideoInfo.mVideoId);
                    encryptedVideoContent.setNewEncrypt(1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("vid-");
                    sb.append(encryptedVideoContent.getVid());
                    encryptedVideoContent.setTosKey(StringBuilderCache.release(sb));
                    JsonObject jsonObject = (JsonObject) GsonUtil.LJ(JsonObject.class, bDVideoInfo.mEncryptionMeta);
                    if (jsonObject != null) {
                        JsonElement jsonElement = jsonObject.get("SecretKey");
                        String asString5 = null;
                        if (jsonElement != null) {
                            asString = jsonElement.getAsString();
                        } else {
                            asString = null;
                        }
                        encryptedVideoContent.setSecretKey(asString);
                        JsonObject jsonObject2 = (JsonObject) GsonUtil.LJ(JsonObject.class, bDVideoInfo.mVideoMediaInfo);
                        if (jsonObject2 != null) {
                            JsonElement jsonElement2 = jsonObject2.get("Md5");
                            if (jsonElement2 != null) {
                                asString4 = jsonElement2.getAsString();
                            } else {
                                asString4 = null;
                            }
                            encryptedVideoContent.setSourceMD5(asString4);
                        }
                        JsonObject asJsonObject = jsonObject.get("Extra").getAsJsonObject();
                        EncryptUrlModel encryptUrlModel = new EncryptUrlModel();
                        JsonElement jsonElement3 = asJsonObject.get("thumb_md5");
                        if (jsonElement3 != null) {
                            asString2 = jsonElement3.getAsString();
                        } else {
                            asString2 = null;
                        }
                        encryptUrlModel.setMd5(asString2);
                        JsonElement jsonElement4 = asJsonObject.get("thumb_uri");
                        if (jsonElement4 != null) {
                            asString3 = jsonElement4.getAsString();
                        } else {
                            asString3 = null;
                        }
                        encryptUrlModel.setOid(asString3);
                        JsonElement jsonElement5 = asJsonObject.get("thumb_secret");
                        if (jsonElement5 != null) {
                            asString5 = jsonElement5.getAsString();
                        }
                        encryptUrlModel.setSkey(asString5);
                        if (c0mgv != null) {
                            c0mgv.LJIIZILJ(str, encryptedVideoContent, encryptUrlModel);
                        }
                    } else if (c0mgv != null) {
                        C558610Lom c558610Lom = new C558610Lom(3);
                        c558610Lom.LIZ(-1L);
                        c558610Lom.LIZIZ(new NullPointerException("encryptionMeta null"));
                        C558620Lon c558620Lon = c558610Lom.LIZ;
                        c558620Lon.LIZLLL = "MsgIsComplete";
                        c0mgv.LIZJ(c558620Lon);
                    }
                } else {
                    JsonObject jsonObject3 = (JsonObject) GsonUtil.LJ(JsonObject.class, bDVideoInfo.mEncryptionMeta);
                    if (jsonObject3 == null) {
                        if (c0mgv != null) {
                            C558610Lom c558610Lom2 = new C558610Lom(3);
                            c558610Lom2.LIZ(-1L);
                            c558610Lom2.LIZIZ(new NullPointerException("encryptionMeta null"));
                            C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                            c558620Lon2.LIZLLL = "MsgIsComplete";
                            c0mgv.LIZJ(c558620Lon2);
                        }
                    } else {
                        encryptedVideoContent.setTosKey(bDVideoInfo.mTosKey);
                        encryptedVideoContent.setNewEncrypt(0);
                        encryptedVideoContent.setSecretKey(jsonObject3.get("SecretKey").getAsString());
                        encryptedVideoContent.setSourceMD5(jsonObject3.get("SourceMd5").getAsString());
                        JsonObject asJsonObject2 = jsonObject3.get("Extra").getAsJsonObject();
                        EncryptUrlModel encryptUrlModel2 = new EncryptUrlModel();
                        encryptUrlModel2.setOid(asJsonObject2.get("thumb_uri").getAsString());
                        encryptUrlModel2.setMd5(asJsonObject2.get("thumb_md5").getAsString());
                        encryptUrlModel2.setSkey(asJsonObject2.get("thumb_secret").getAsString());
                        if (c0mgv != null) {
                            c0mgv.LJIIZILJ(str, encryptedVideoContent, encryptUrlModel2);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.ttu.bdu3", "hviusu", "java/lang/Exception", ProfileManager.VERSION);
                if (interfaceC558370LoO != null) {
                    C558610Lom c558610Lom3 = new C558610Lom(3);
                    c558610Lom3.LIZ(-1L);
                    c558610Lom3.LIZIZ(e);
                    C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                    c558620Lon3.LIZLLL = "MsgIsComplete";
                    interfaceC558370LoO.LIZJ(c558620Lon3);
                }
                C559630LqQ.LJI(e, false, false, 12);
            }
            LJ(bDVideoUploader);
        } catch (Throwable th) {
            bDUploadController.LJ(bDVideoUploader2);
            throw th;
        }
    }

    public final void LIZ(final long j, boolean z, final boolean z2, final InterfaceC21444218pJ interfaceC21444218pJ, final C0MGV c0mgv, final int i) {
        C21443618pD.LIZ(2, 3, z).subscribe(new AConsumerS131S0100000_44((Function1) new Function1<UploadAuthKeyConfigV2, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController$compileUploadVideo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UploadAuthKeyConfigV2 uploadAuthKeyConfigV2) {
                UploadConfigV2 publicImageConfig;
                UploadAuthKeyConfigV2 uploadAuthKeyConfigV22 = uploadAuthKeyConfigV2;
                if (uploadAuthKeyConfigV22 != null) {
                    try {
                        publicImageConfig = uploadAuthKeyConfigV22.getPublicImageConfig();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.ttu.BDUploadController$compileUploadVideo$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        C0MGV c0mgv2 = c0mgv;
                        if (c0mgv2 != null) {
                            C558610Lom c558610Lom = new C558610Lom(3);
                            c558610Lom.LIZ(-1L);
                            c558610Lom.LIZIZ(e);
                            C558620Lon c558620Lon = c558610Lom.LIZ;
                            c558620Lon.LIZLLL = "uploadVideo_after_auth";
                            c0mgv2.LIZJ(c558620Lon);
                        }
                        C559630LqQ.LJI(e, false, false, 12);
                    }
                } else {
                    publicImageConfig = null;
                }
                if (publicImageConfig == null) {
                    C0MGV c0mgv3 = c0mgv;
                    if (c0mgv3 != null) {
                        C558610Lom c558610Lom2 = new C558610Lom(3);
                        c558610Lom2.LIZ(-15L);
                        C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                        c558620Lon2.LIZLLL = "uploadVideo";
                        c0mgv3.LIZJ(c558620Lon2);
                    }
                } else {
                    Pair<BDVideoUploader, Pair<Long, String>> pairLIZIZ = C21442418p1.LIZIZ(publicImageConfig, "", z2);
                    final BDVideoUploader first = pairLIZIZ.getFirst();
                    Pair<Long, String> second = pairLIZIZ.getSecond();
                    if (first == null) {
                        if (second != null) {
                            C0MGV c0mgv4 = c0mgv;
                            if (c0mgv4 != null) {
                                C558610Lom c558610Lom3 = new C558610Lom(3);
                                c558610Lom3.LIZ(second.getFirst().longValue());
                                String second2 = second.getSecond();
                                C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                                c558620Lon3.LIZJ = second2;
                                c558620Lon3.LIZLLL = "uploadVideo";
                                c0mgv4.LIZJ(c558620Lon3);
                            }
                        } else {
                            C0MGV c0mgv5 = c0mgv;
                            if (c0mgv5 != null) {
                                C558610Lom c558610Lom4 = new C558610Lom(3);
                                c558610Lom4.LIZ(-17L);
                                C558620Lon c558620Lon4 = c558610Lom4.LIZ;
                                c558620Lon4.LIZLLL = "uploadVideo";
                                c0mgv5.LIZJ(c558620Lon4);
                            }
                        }
                    } else {
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        final C0MGV c0mgv6 = c0mgv;
                        final BDUploadController bDUploadController = this;
                        final InterfaceC21444218pJ interfaceC21444218pJ2 = interfaceC21444218pJ;
                        final boolean z3 = z2;
                        final long j2 = j;
                        final int i2 = i;
                        first.setListener(new BDVideoUploaderListener() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController$compileUploadVideo$1.1
                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final String getStringFromExtern(int i3) {
                                return null;
                            }

                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final void onLog(int i3, int i4, String s) {
                                Intrinsics.checkNotNullParameter(s, "s");
                            }

                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final void onUploadVideoStage(int i3, long j3) {
                            }

                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final int videoUploadCheckNetState(int i3, int i4) {
                                return com.ss.android.ugc.aweme.utils.NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ()) ? 1 : 0;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:39:0x0169  */
                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onNotify(int r21, long r22, com.ss.bduploader.BDVideoInfo r24) {
                                /*
                                    Method dump skipped, instructions count: 408
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController$compileUploadVideo$1.AnonymousClass1.onNotify(int, long, com.ss.bduploader.BDVideoInfo):void");
                            }
                        });
                        final InterfaceC21444218pJ interfaceC21444218pJ3 = interfaceC21444218pJ;
                        first.setExternFileReader(new BDExternalFileReader() { // from class: X.18pI
                            @Override // com.ss.bduploader.BDExternalFileReader
                            public final long getCrc32ByOffset(long j3, int i3) {
                                return 0L;
                            }

                            @Override // com.ss.bduploader.BDExternalFileReader
                            public final void cancel() {
                                interfaceC21444218pJ3.cancel();
                            }

                            @Override // com.ss.bduploader.BDExternalFileReader
                            public final long getValue(int i3) {
                                return interfaceC21444218pJ3.getValue(i3);
                            }

                            @Override // com.ss.bduploader.BDExternalFileReader
                            public final int readSlice(int i3, byte[] bArr, int i4) {
                                return interfaceC21444218pJ3.readSlice(i3, bArr, i4);
                            }

                            @Override // com.ss.bduploader.BDExternalFileReader
                            public final int readSliceByOffset(long j3, byte[] bArr, int i3, int i4) {
                                return interfaceC21444218pJ3.readSliceByOffset(j3, bArr, i3, i4);
                            }
                        });
                        this.LIZLLL.put(Long.valueOf(j), first);
                        first.start();
                    }
                }
                return Unit.INSTANCE;
            }
        }, 51), new AConsumerS131S0100000_44((Function1) new ALambdaS897S0100000_13(c0mgv, 437), 51));
    }

    public static void LJIIIZ(final BDUploadController bDUploadController, final List list, final C1744840vOh c1744840vOh, final int i, boolean z, final InterfaceC21443818pF interfaceC21443818pF, final int i2) {
        final C1744940vOr c1744940vOr = null;
        bDUploadController.getClass();
        C21443618pD.LIZ(c1744840vOh.LIZ(), 3, z).subscribe(new AConsumerS131S0100000_44((Function1) new Function1<UploadAuthKeyConfigV2, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController$uploadWithBDImageListUploader$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UploadAuthKeyConfigV2 uploadAuthKeyConfigV2) {
                UploadConfigV2 uploadImageConfig;
                UploadAuthKeyConfigV2 uploadAuthKeyConfigV22 = uploadAuthKeyConfigV2;
                final BDUploadController bDUploadController2 = this.this$0;
                final List<String> list2 = list;
                final C1744840vOh c1744840vOh2 = c1744840vOh;
                final int i3 = i;
                final InterfaceC21443818pF interfaceC21443818pF2 = interfaceC21443818pF;
                final int i4 = i2;
                C1744940vOr c1744940vOr2 = c1744940vOr;
                bDUploadController2.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("internalBDImageListUpload localPath=");
                sb.append(list2);
                sb.append(" uploadType=");
                sb.append(c1744840vOh2.LIZ());
                sb.append(" actionType=");
                sb.append(i3);
                sb.append(" uploadCallback=");
                sb.append(interfaceC21443818pF2);
                sb.append(" configV2=");
                sb.append(uploadAuthKeyConfigV22);
                IMLog.i("BDUploadController", StringBuilderCache.release(sb));
                if (uploadAuthKeyConfigV22 != null) {
                    uploadImageConfig = uploadAuthKeyConfigV22.getUploadImageConfig(i3);
                } else {
                    uploadImageConfig = null;
                }
                if (uploadImageConfig == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("internalBDImageListUpload configV2 is null, actionType = ");
                    sb2.append(i3);
                    IMLog.e("BDUploadController", StringBuilderCache.release(sb2));
                    if (interfaceC21443818pF2 != null) {
                        C558610Lom c558610Lom = new C558610Lom(3);
                        c558610Lom.LIZ(-15L);
                        C558620Lon c558620Lon = c558610Lom.LIZ;
                        c558620Lon.LIZLLL = "internalBDImageUpload";
                        interfaceC21443818pF2.LIZJ(c558620Lon);
                    }
                } else {
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String str = (String) it.next();
                            UploadManager.LIZJ().getClass();
                            long jLIZIZ = UploadManager.LIZIZ(str);
                            if (jLIZIZ != 0) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("internalBDImageListUpload localPathList check error, errorCode = ");
                                sb3.append(jLIZIZ);
                                IMLog.e("BDUploadController", StringBuilderCache.release(sb3));
                                if (interfaceC21443818pF2 != null) {
                                    C558610Lom c558610Lom2 = new C558610Lom(3);
                                    c558610Lom2.LIZ(jLIZIZ);
                                    C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                                    c558620Lon2.LIZLLL = "internalBDImageUpload";
                                    c558620Lon2.LIZJ = str;
                                    interfaceC21443818pF2.LIZJ(c558620Lon2);
                                }
                            }
                        } else {
                            IMModuleTag iMModuleTag = IMModuleTag.RECOGNIZE_SENSE;
                            IMLog2.LJIIJ(iMModuleTag, "get uploader", null);
                            UploadConfigV2 uploadImageConfig2 = uploadAuthKeyConfigV22.getUploadImageConfig(i3);
                            Intrinsics.checkNotNullExpressionValue(uploadImageConfig2, "getUploadImageConfig(...)");
                            Pair<BDImageUploader, Pair<Long, String>> pairLIZ = C21442418p1.LIZ(c1744840vOh2, uploadImageConfig2, uploadAuthKeyConfigV22.getEncryptActionType(i3), null, c1744940vOr2);
                            final BDImageUploader first = pairLIZ.getFirst();
                            Pair<Long, String> second = pairLIZ.getSecond();
                            if (first != null) {
                                first.setFilePath(list2.size(), (String[]) list2.toArray(new String[0]));
                                first.setMaxConcurrentFileNum(list2.size());
                                first.setListener(new BDImageUploaderListener() { // from class: X.18p5
                                    @Override // com.ss.bduploader.BDImageUploaderListener
                                    public final void onLog(int i5, int i6, String str2) {
                                    }

                                    @Override // com.ss.bduploader.BDImageUploaderListener
                                    public final int imageUploadCheckNetState(int i5, int i6) {
                                        return com.ss.android.ugc.aweme.utils.NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ()) ? 1 : 0;
                                    }

                                    @Override // com.ss.bduploader.BDImageUploaderListener
                                    public final void onNotify(int i5, long j, BDImageInfo bDImageInfo) throws JSONException {
                                        if (i5 != 0) {
                                            if (i5 != 1) {
                                                if (i5 != 6) {
                                                    if (i5 != 7) {
                                                        if (i5 == 124) {
                                                            JSONObject jSONObject = new JSONObject();
                                                            jSONObject.put("media_type", "pic");
                                                            jSONObject.put("use_pre_heat", j);
                                                            C1866710yZG.LJI("im_media_pre_heat", jSONObject);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    if (bDImageInfo == null) {
                                                        IMLog.e("BDUploadController", "MsgIsSingleImageFail bdImageInfo is null");
                                                        InterfaceC21443818pF interfaceC21443818pF3 = interfaceC21443818pF2;
                                                        if (interfaceC21443818pF3 != null) {
                                                            C558610Lom c558610Lom3 = new C558610Lom(3);
                                                            c558610Lom3.LIZ(-18L);
                                                            C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                                                            c558620Lon3.LIZLLL = "MsgIsSingleImageFail";
                                                            interfaceC21443818pF3.LIZJ(c558620Lon3);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    UploadManager uploadManagerLIZJ = UploadManager.LIZJ();
                                                    long j2 = bDImageInfo.mErrorCode;
                                                    uploadManagerLIZJ.getClass();
                                                    if (UploadManager.LIZ(j2) && i4 < 2) {
                                                        StringBuilder sb4 = StringBuilderCache.get();
                                                        sb4.append("MsgIsSingleImageFail retryCount = ");
                                                        sb4.append(i4);
                                                        sb4.append(", errorCode = ");
                                                        sb4.append(bDImageInfo.mErrorCode);
                                                        IMLog.e("BDUploadController", StringBuilderCache.release(sb4));
                                                        BDUploadController.LJIIIZ(bDUploadController2, list2, c1744840vOh2, i3, true, interfaceC21443818pF2, i4 + 1);
                                                        return;
                                                    }
                                                    StringBuilder sb5 = StringBuilderCache.get();
                                                    sb5.append("MsgIsSingleImageFail errorCode = ");
                                                    sb5.append(bDImageInfo.mErrorCode);
                                                    sb5.append(", errorMsg = ");
                                                    sb5.append(bDImageInfo.mErrorMsg);
                                                    IMLog.e("BDUploadController", StringBuilderCache.release(sb5));
                                                    InterfaceC21443818pF interfaceC21443818pF4 = interfaceC21443818pF2;
                                                    if (interfaceC21443818pF4 == null) {
                                                        return;
                                                    }
                                                    C558610Lom c558610Lom4 = new C558610Lom(3);
                                                    c558610Lom4.LIZ(bDImageInfo.mErrorCode);
                                                    String str2 = bDImageInfo.mErrorMsg;
                                                    C558620Lon c558620Lon4 = c558610Lom4.LIZ;
                                                    c558620Lon4.LIZJ = str2;
                                                    c558620Lon4.LIZLLL = "MsgIsSingleImageFail";
                                                    interfaceC21443818pF4.LIZJ(c558620Lon4);
                                                    return;
                                                }
                                                if (bDImageInfo == null) {
                                                    IMLog.e("BDUploadController", "MsgIsSingleImageComplete bdImageInfo is null");
                                                    InterfaceC21443818pF interfaceC21443818pF5 = interfaceC21443818pF2;
                                                    if (interfaceC21443818pF5 != null) {
                                                        C558610Lom c558610Lom5 = new C558610Lom(3);
                                                        c558610Lom5.LIZ(-18L);
                                                        C558620Lon c558620Lon5 = c558610Lom5.LIZ;
                                                        c558620Lon5.LIZLLL = "MsgIsSingleImageComplete";
                                                        interfaceC21443818pF5.LIZJ(c558620Lon5);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                int i6 = i3;
                                                if (i6 == 0) {
                                                    UrlModel urlModel = new UrlModel();
                                                    urlModel.setUri(bDImageInfo.mImageTosKey);
                                                    InterfaceC21443818pF interfaceC21443818pF6 = interfaceC21443818pF2;
                                                    if (interfaceC21443818pF6 != null) {
                                                        int i7 = bDImageInfo.mFileIndex;
                                                        interfaceC21443818pF6.LJIJI(i7, urlModel, list2.get(i7));
                                                    }
                                                    IMLog.i("BDUploadController", "MsgIsSingleImageComplete onComplete type original");
                                                    return;
                                                }
                                                if (i6 != 1) {
                                                    return;
                                                }
                                                EncryptUrlModel encryptUrlModel = new EncryptUrlModel();
                                                try {
                                                    encryptUrlModel.setOid(bDImageInfo.mImageTosKey);
                                                    JsonObject jsonObject = (JsonObject) GsonUtil.LJ(JsonObject.class, bDImageInfo.mEncryptionMeta);
                                                    if (jsonObject == null) {
                                                        StringBuilder sb6 = StringBuilderCache.get();
                                                        sb6.append("MsgIsSingleImageComplete encryptionMeta is null, mEncryptionMeta = ");
                                                        sb6.append(bDImageInfo.mEncryptionMeta);
                                                        IMLog.e("BDUploadController", StringBuilderCache.release(sb6));
                                                        InterfaceC21443818pF interfaceC21443818pF7 = interfaceC21443818pF2;
                                                        if (interfaceC21443818pF7 == null) {
                                                            return;
                                                        }
                                                        C558610Lom c558610Lom6 = new C558610Lom(3);
                                                        c558610Lom6.LIZ(-1L);
                                                        c558610Lom6.LIZIZ(new NullPointerException("encryptionMeta null"));
                                                        C558620Lon c558620Lon6 = c558610Lom6.LIZ;
                                                        c558620Lon6.LIZLLL = "MsgIsSingleImageComplete";
                                                        interfaceC21443818pF7.LIZJ(c558620Lon6);
                                                        return;
                                                    }
                                                    encryptUrlModel.setMd5(jsonObject.get("SourceMd5").getAsString());
                                                    encryptUrlModel.setSkey(jsonObject.get("SecretKey").getAsString());
                                                    encryptUrlModel.setSize(C1900090zR6.LJIIIIZZ(list2.get(bDImageInfo.mFileIndex)));
                                                    InterfaceC21443818pF interfaceC21443818pF8 = interfaceC21443818pF2;
                                                    if (interfaceC21443818pF8 != null) {
                                                        int i8 = bDImageInfo.mFileIndex;
                                                        interfaceC21443818pF8.LJIJI(i8, encryptUrlModel, list2.get(i8));
                                                    }
                                                    StringBuilder sb7 = StringBuilderCache.get();
                                                    sb7.append("MsgIsSingleImageComplete onComplete type encrypt， fileIndex = ");
                                                    sb7.append(bDImageInfo.mFileIndex);
                                                    sb7.append(", localPath = ");
                                                    sb7.append(list2.size());
                                                    IMLog.i("BDUploadController", StringBuilderCache.release(sb7));
                                                    return;
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.ttu.BDUploadController$internalBDImageListUpload$2", "ono", "java/lang/Exception", ProfileManager.VERSION);
                                                    StringBuilder sb8 = StringBuilderCache.get();
                                                    sb8.append("MsgIsSingleImageComplete exception, ");
                                                    sb8.append(e.getMessage());
                                                    IMLog.e("BDUploadController", StringBuilderCache.release(sb8));
                                                    InterfaceC21443818pF interfaceC21443818pF9 = interfaceC21443818pF2;
                                                    if (interfaceC21443818pF9 != null) {
                                                        C558610Lom c558610Lom7 = new C558610Lom(3);
                                                        c558610Lom7.LIZ(-1L);
                                                        c558610Lom7.LIZIZ(e);
                                                        C558620Lon c558620Lon7 = c558610Lom7.LIZ;
                                                        c558620Lon7.LIZLLL = "MsgIsSingleImageComplete";
                                                        interfaceC21443818pF9.LIZJ(c558620Lon7);
                                                    }
                                                    C559630LqQ.LJI(e, false, false, 14);
                                                    return;
                                                }
                                            }
                                            double d = (j * 1.0f) / 100.0d;
                                            InterfaceC21443818pF interfaceC21443818pF10 = interfaceC21443818pF2;
                                            if (interfaceC21443818pF10 == null) {
                                                return;
                                            }
                                            interfaceC21443818pF10.LIZIZ(d);
                                            return;
                                        }
                                        IMLog.LIZIZ("BDUploadController", "TTImageUploader.MsgIsComplete");
                                        IMLog.i("BDUploadController", "MsgIsComplete");
                                        InterfaceC21443818pF interfaceC21443818pF11 = interfaceC21443818pF2;
                                        if (interfaceC21443818pF11 != null) {
                                            interfaceC21443818pF11.LJFF();
                                        }
                                        BDUploadController bDUploadController3 = bDUploadController2;
                                        BDImageUploader bDImageUploader = first;
                                        LinkedHashSet<BDImageUploader> linkedHashSet = bDUploadController3.LIZ;
                                        if (linkedHashSet != null) {
                                            linkedHashSet.remove(bDImageUploader);
                                        }
                                        BDUploadController.LJII();
                                        bDImageUploader.close();
                                    }
                                });
                                LinkedHashSet<BDImageUploader> linkedHashSet = bDUploadController2.LIZ;
                                if (linkedHashSet != null) {
                                    linkedHashSet.add(first);
                                }
                                if (((C19905212nf) IMPicUploadPreHeatExp.LIZIZ.getValue()).LIZ()) {
                                    first.setPreheatUploader(3);
                                }
                                IMLog2.LJIIJ(iMModuleTag, "start upload", null);
                                IMLog.i("BDUploadController", "internalBDImageListUpload start upload");
                                first.start();
                            } else {
                                IMLog.e("BDUploadController", "internalBDImageListUpload uploader is null");
                                if (second != null) {
                                    if (interfaceC21443818pF2 != null) {
                                        C558610Lom c558610Lom3 = new C558610Lom(3);
                                        c558610Lom3.LIZ(second.getFirst().longValue());
                                        String second2 = second.getSecond();
                                        C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                                        c558620Lon3.LIZJ = second2;
                                        c558620Lon3.LIZLLL = "internalBDImageUpload";
                                        interfaceC21443818pF2.LIZJ(c558620Lon3);
                                    }
                                } else if (interfaceC21443818pF2 != null) {
                                    C558610Lom c558610Lom4 = new C558610Lom(3);
                                    c558610Lom4.LIZ(-17L);
                                    C558620Lon c558620Lon4 = c558610Lom4.LIZ;
                                    c558620Lon4.LIZLLL = "internalBDImageUpload";
                                    interfaceC21443818pF2.LIZJ(c558620Lon4);
                                }
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, 51), new AConsumerS131S0100000_44((Function1) new ALambdaS897S0100000_13(interfaceC21443818pF, 440), 51));
    }

    public final void LJIIJ(final String str, final C1744840vOh c1744840vOh, final int i, boolean z, final InterfaceC558310LoI interfaceC558310LoI, final int i2, final C1744940vOr c1744940vOr) {
        C21443618pD.LIZ(c1744840vOh.LIZ(), 3, z).subscribe(new AConsumerS131S0100000_44((Function1) new Function1<UploadAuthKeyConfigV2, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController$uploadWithBDImageUploader$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r12v0, types: [com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController$internalBDImageUpload$1] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UploadAuthKeyConfigV2 uploadAuthKeyConfigV2) {
                UploadConfigV2 uploadImageConfig;
                Pair pair;
                UploadAuthKeyConfigV2 configV2 = uploadAuthKeyConfigV2;
                final BDUploadController bDUploadController = this.this$0;
                final String str2 = str;
                final C1744840vOh c1744840vOh2 = c1744840vOh;
                final int i3 = i;
                final InterfaceC558310LoI interfaceC558310LoI2 = interfaceC558310LoI;
                final int i4 = i2;
                C1744940vOr c1744940vOr2 = c1744940vOr;
                bDUploadController.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("internalBDImageUpload localPath=");
                sb.append(str2);
                sb.append(" uploadType=");
                sb.append(c1744840vOh2.LIZ());
                sb.append(" actionType=");
                sb.append(i3);
                sb.append(" uploadCallback=");
                sb.append(interfaceC558310LoI2);
                sb.append(" configV2=");
                sb.append(configV2);
                IMLog.i("BDUploadController", StringBuilderCache.release(sb));
                InterfaceC21443718pE interfaceC21443718pE = null;
                if (configV2 != null) {
                    uploadImageConfig = configV2.getUploadImageConfig(i3);
                } else {
                    uploadImageConfig = null;
                }
                if (uploadImageConfig == null) {
                    if (interfaceC558310LoI2 != null) {
                        C558610Lom c558610Lom = new C558610Lom(3);
                        c558610Lom.LIZ(-15L);
                        C558620Lon c558620Lon = c558610Lom.LIZ;
                        c558620Lon.LIZLLL = "internalBDImageUpload";
                        interfaceC558310LoI2.LIZJ(c558620Lon);
                    }
                } else {
                    UploadManager.LIZJ().getClass();
                    long jLIZIZ = UploadManager.LIZIZ(str2);
                    if (jLIZIZ != 0) {
                        if (interfaceC558310LoI2 != null) {
                            C558610Lom c558610Lom2 = new C558610Lom(3);
                            c558610Lom2.LIZ(jLIZIZ);
                            C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                            c558620Lon2.LIZLLL = "internalBDImageUpload";
                            c558620Lon2.LIZJ = str2;
                            interfaceC558310LoI2.LIZJ(c558620Lon2);
                        }
                    } else {
                        InterfaceC21443718pE.LIZ.getClass();
                        Intrinsics.checkNotNullParameter(configV2, "configV2");
                        UploadConfigV2 publicImageConfigV2 = configV2.getPublicImageConfigV2();
                        if (((Boolean) ABImageUploadFlowOpt.LIZ.getValue()).booleanValue() && str2 != null && publicImageConfigV2 != null && i3 == 1) {
                            IMLog.i("createUploader: DirectPictureUploader");
                            pair = new Pair(new DirectPictureUploader(str2, publicImageConfigV2, c1744840vOh2, c1744940vOr2), null);
                        } else {
                            IMLog.i("createUploader: BDPictureUploader");
                            UploadConfigV2 uploadImageConfig2 = configV2.getUploadImageConfig(i3);
                            Intrinsics.checkNotNullExpressionValue(uploadImageConfig2, "getUploadImageConfig(...)");
                            Pair<BDImageUploader, Pair<Long, String>> pairLIZ = C21442418p1.LIZ(c1744840vOh2, uploadImageConfig2, configV2.getEncryptActionType(i3), str2, c1744940vOr2);
                            BDImageUploader first = pairLIZ.getFirst();
                            if (first != null) {
                                interfaceC21443718pE = new InterfaceC21443718pE(first) { // from class: X.18on
                                    public final BDImageUploader LIZIZ;

                                    @Override // X.InterfaceC21443718pE
                                    public final void LIZ() {
                                        this.LIZIZ.setPreheatUploader(3);
                                    }

                                    @Override // X.InterfaceC21443718pE
                                    public final void close() {
                                        this.LIZIZ.close();
                                    }

                                    @Override // X.InterfaceC21443718pE
                                    public final void start() {
                                        this.LIZIZ.start();
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(first, "bdImageUploader");
                                        this.LIZIZ = first;
                                    }

                                    @Override // X.InterfaceC21443718pE
                                    public final void LIZIZ(final BDUploadController$internalBDImageUpload$1 listener) {
                                        Intrinsics.checkNotNullParameter(listener, "listener");
                                        this.LIZIZ.setListener(new BDImageUploaderListener() { // from class: X.18ol
                                            @Override // com.ss.bduploader.BDImageUploaderListener
                                            public final int imageUploadCheckNetState(int i5, int i6) {
                                                return listener.LIZJ();
                                            }

                                            @Override // com.ss.bduploader.BDImageUploaderListener
                                            public final void onLog(int i5, int i6, String info) {
                                                Intrinsics.checkNotNullParameter(info, "info");
                                                listener.LIZ();
                                            }

                                            @Override // com.ss.bduploader.BDImageUploaderListener
                                            public final void onNotify(int i5, long j, BDImageInfo bDImageInfo) {
                                                String str3;
                                                int i6;
                                                long j2;
                                                String str4;
                                                String str5;
                                                InterfaceC972210bIW interfaceC972210bIW = listener;
                                                String str6 = null;
                                                if (bDImageInfo != null) {
                                                    str3 = bDImageInfo.mImageTosKey;
                                                    i6 = bDImageInfo.mFileIndex;
                                                } else {
                                                    str3 = null;
                                                    i6 = -1;
                                                }
                                                long j3 = 0;
                                                if (bDImageInfo != null) {
                                                    j2 = bDImageInfo.mProgress;
                                                    j3 = bDImageInfo.mErrorCode;
                                                } else {
                                                    j2 = 0;
                                                }
                                                if (bDImageInfo != null) {
                                                    str6 = bDImageInfo.mErrorMsg;
                                                    str4 = bDImageInfo.mMetaInfo;
                                                    str5 = bDImageInfo.mEncryptionMeta;
                                                } else {
                                                    str4 = null;
                                                    str5 = null;
                                                }
                                                interfaceC972210bIW.LIZIZ(i5, j, new C972220bIX(i6, str3, str6, str4, j2, j3, str5));
                                            }
                                        });
                                    }
                                };
                            }
                            pair = new Pair(interfaceC21443718pE, pairLIZ.getSecond());
                        }
                        final InterfaceC21443718pE interfaceC21443718pE2 = (InterfaceC21443718pE) pair.getFirst();
                        Pair pair2 = (Pair) pair.getSecond();
                        if (interfaceC21443718pE2 == 0) {
                            if (pair2 != null) {
                                if (interfaceC558310LoI2 != null) {
                                    C558610Lom c558610Lom3 = new C558610Lom(3);
                                    c558610Lom3.LIZ(((Number) pair2.getFirst()).longValue());
                                    String str3 = (String) pair2.getSecond();
                                    C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                                    c558620Lon3.LIZJ = str3;
                                    c558620Lon3.LIZLLL = "internalBDImageUpload";
                                    interfaceC558310LoI2.LIZJ(c558620Lon3);
                                }
                            } else if (interfaceC558310LoI2 != null) {
                                C558610Lom c558610Lom4 = new C558610Lom(3);
                                c558610Lom4.LIZ(-17L);
                                C558620Lon c558620Lon4 = c558610Lom4.LIZ;
                                c558620Lon4.LIZLLL = "internalBDImageUpload";
                                interfaceC558310LoI2.LIZJ(c558620Lon4);
                            }
                        } else {
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            interfaceC21443718pE2.LIZIZ(new InterfaceC972210bIW() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController$internalBDImageUpload$1
                                @Override // X.InterfaceC972210bIW
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC972210bIW
                                public final int LIZJ() {
                                    return com.ss.android.ugc.aweme.utils.NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ()) ? 1 : 0;
                                }

                                /* JADX WARN: Removed duplicated region for block: B:75:0x01d2  */
                                @Override // X.InterfaceC972210bIW
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void LIZIZ(int r19, long r20, X.C972220bIX r22) throws org.json.JSONException {
                                    /*
                                        Method dump skipped, instructions count: 561
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController$internalBDImageUpload$1.LIZIZ(int, long, X.0bIX):void");
                                }
                            });
                            HashSet hashSet = bDUploadController.LIZIZ;
                            if (hashSet != null) {
                                hashSet.add(interfaceC21443718pE2);
                            }
                            if (((C19905212nf) IMPicUploadPreHeatExp.LIZIZ.getValue()).LIZ()) {
                                interfaceC21443718pE2.LIZ();
                            }
                            interfaceC21443718pE2.start();
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, 51), new AConsumerS131S0100000_44((Function1) new ALambdaS897S0100000_13(interfaceC558310LoI, 441), 51));
    }
}
