package com.ss.android.ugc.aweme.utils;

import X.C1363790lU6;
import X.C1532120prb;
import X.C1532150pre;
import X.C1540640q5L;
import X.InterfaceC1148280fsV;
import X.InterfaceC1363800lU7;
import X.InterfaceC1903800zX5;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.utils.GeckoLottieLoader;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS64S1300000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class GeckoLottieLoader {
    public static final GeckoLottieLoader LIZ = new GeckoLottieLoader();
    public static volatile C1540640q5L LIZIZ;
    public static volatile Forest LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes24.dex */
    public static final class FailCode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FailCode[] $VALUES;
        public static final FailCode COMPOSITION_FAIL;
        public static final FailCode FAIL_UNKNOWN;
        public static final FailCode FILE_NOT_EXIST;
        public static final FailCode INIT_FOREST_ERROR;
        public static final FailCode INIT_LOADER_ERROR;
        public static final FailCode LOAD_REMOTE_ERROR;

        public static EnumEntries<FailCode> getEntries() {
            return $ENTRIES;
        }

        public static FailCode[] values() {
            return (FailCode[]) $VALUES.clone();
        }

        static {
            FailCode failCode = new FailCode("INIT_LOADER_ERROR", 0);
            INIT_LOADER_ERROR = failCode;
            FailCode failCode2 = new FailCode("INIT_FOREST_ERROR", 1);
            INIT_FOREST_ERROR = failCode2;
            FailCode failCode3 = new FailCode("FILE_NOT_EXIST", 2);
            FILE_NOT_EXIST = failCode3;
            FailCode failCode4 = new FailCode("COMPOSITION_FAIL", 3);
            COMPOSITION_FAIL = failCode4;
            FailCode failCode5 = new FailCode("LOAD_REMOTE_ERROR", 4);
            LOAD_REMOTE_ERROR = failCode5;
            FailCode failCode6 = new FailCode("FAIL_UNKNOWN", 5);
            FAIL_UNKNOWN = failCode6;
            FailCode[] failCodeArr = {failCode, failCode2, failCode3, failCode4, failCode5, failCode6};
            $VALUES = failCodeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(failCodeArr);
        }

        public static FailCode valueOf(String str) {
            return (FailCode) Enum.valueOf(FailCode.class, str);
        }

        public FailCode(String str, int i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Forest LIZIZ() {
        Application application;
        Object objCreateFailure;
        if (LIZJ == null) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            Context applicationContext = appContextManager.getApplicationContext();
            if (!(applicationContext instanceof Application) || (application = (Application) applicationContext) == null) {
                return null;
            }
            synchronized (this) {
                try {
                    C1532150pre c1532150pre = C1532150pre.LJ;
                    String strLIZ = c1532150pre.LIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
                    c1532150pre.getClass();
                    long appId = appContextManager.getAppId();
                    String bussinessVersionName = appContextManager.getBussinessVersionName();
                    String serverDeviceId = TeaAgent.getServerDeviceId();
                    Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
                    GeckoConfig geckoConfig = new GeckoConfig(appId, strLIZ, "offlineX", bussinessVersionName, serverDeviceId, "cn", true);
                    c1532150pre.getClass();
                    String str = C1532120prb.LIZ;
                    LIZJ = new Forest(application, new ForestConfig("gecko.zijieapi.com", geckoConfig, null, 4, 0 == true ? 1 : 0));
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } finally {
                    Result.m1869exceptionOrNullimpl(objCreateFailure);
                }
                Result.m1869exceptionOrNullimpl(objCreateFailure);
            }
        }
        return LIZJ;
    }

    public final C1540640q5L LIZJ() {
        Object objCreateFailure;
        if (LIZIZ == null) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (!(applicationContext instanceof Application) || applicationContext == null) {
                return null;
            }
            synchronized (this) {
                try {
                    C1532150pre c1532150pre = C1532150pre.LJ;
                    LIZIZ = new C1540640q5L(applicationContext, new File(c1532150pre.LJFF()), c1532150pre.LIZ());
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } finally {
                    Result.m1869exceptionOrNullimpl(objCreateFailure);
                }
                Result.m1869exceptionOrNullimpl(objCreateFailure);
            }
        }
        return LIZIZ;
    }

    public static String LIZ(String str, String str2, String str3) {
        String str4;
        if (C1532150pre.LJII()) {
            str4 = "https://tosv.byted.org/obj/gecko-internal/";
        } else {
            str4 = "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str4);
        sb.append(str);
        sb.append(str2);
        sb.append('/');
        sb.append(str3);
        return StringBuilderCache.release(sb);
    }

    public static void LIZLLL(LottieAnimationView lottieAnimationView, C1363790lU6 config, InterfaceC1363800lU7 interfaceC1363800lU7) {
        Object objCreateFailure;
        String strRelease;
        C1540640q5L c1540640q5LLIZJ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start load: ");
        sb.append(config);
        StringBuilderCache.release(sb);
        try {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(config.LIZ);
            sb2.append('/');
            sb2.append(config.LIZIZ);
            strRelease = StringBuilderCache.release(sb2);
            c1540640q5LLIZJ = LIZ.LIZJ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.gec2", "lo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (c1540640q5LLIZJ == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("fail load, loader = null: ");
            sb3.append(strRelease);
            StringBuilderCache.release(sb3);
            interfaceC1363800lU7.LIZ(FailCode.INIT_LOADER_ERROR, null);
            return;
        }
        try {
            strLIZIZ = c1540640q5LLIZJ.LIZIZ(strRelease);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ut.gec2", "lo", "java/lang/Throwable", ProfileManager.VERSION);
            strLIZIZ = "";
        }
        File file = new File(strLIZIZ);
        if (file.exists()) {
            LJ(lottieAnimationView, file, config, interfaceC1363800lU7);
            objCreateFailure = Unit.INSTANCE;
        } else if (config.LJ && config.LIZJ.length() > 0 && config.LIZLLL.length() > 0) {
            LJFF(lottieAnimationView, config, interfaceC1363800lU7);
            objCreateFailure = Unit.INSTANCE;
        } else {
            interfaceC1363800lU7.LIZ(FailCode.FILE_NOT_EXIST, null);
            objCreateFailure = Unit.INSTANCE;
        }
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("fail load: ");
            sb4.append(config);
            StringBuilderCache.release(sb4);
            interfaceC1363800lU7.LIZ(FailCode.FAIL_UNKNOWN, thM1869exceptionOrNullimpl.getMessage());
        }
    }

    public static void LJFF(LottieAnimationView lottieAnimationView, C1363790lU6 c1363790lU6, InterfaceC1363800lU7 interfaceC1363800lU7) {
        Object objCreateFailure;
        Forest forestLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1363790lU6.LIZ);
        sb.append('/');
        sb.append(c1363790lU6.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start loadFromRemote: ");
        sb2.append(strRelease);
        StringBuilderCache.release(sb2);
        try {
            forestLIZIZ = LIZ.LIZIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.gec2", "lofrem1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (forestLIZIZ == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("fail loadFromRemote, forest = null: ");
            sb3.append(strRelease);
            StringBuilderCache.release(sb3);
            interfaceC1363800lU7.LIZ(FailCode.INIT_FOREST_ERROR, null);
            return;
        }
        String strLIZ = LIZ(c1363790lU6.LIZJ, c1363790lU6.LIZ, c1363790lU6.LIZIZ);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("start loadFromRemote: ");
        sb4.append(strLIZ);
        StringBuilderCache.release(sb4);
        String str = c1363790lU6.LIZ;
        String str2 = c1363790lU6.LIZIZ;
        RequestParams requestParams = new RequestParams(null, 1, null);
        requestParams.setDisableBuiltin(true);
        requestParams.setLoadRetryTimes(3);
        requestParams.setChannel(str);
        requestParams.setBundle(str2);
        objCreateFailure = forestLIZIZ.fetchResourceAsync(strLIZ, requestParams, new ALambdaS64S1300000_37(c1363790lU6, lottieAnimationView, interfaceC1363800lU7, strRelease, 6));
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("fail loadFromRemote: ");
            sb5.append(c1363790lU6);
            StringBuilderCache.release(sb5);
            interfaceC1363800lU7.LIZ(FailCode.FAIL_UNKNOWN, thM1869exceptionOrNullimpl.getMessage());
        }
    }

    public static void LJ(final LottieAnimationView lottieAnimationView, final File file, final C1363790lU6 c1363790lU6, final InterfaceC1363800lU7 interfaceC1363800lU7) {
        Object objCreateFailure;
        final String absolutePath = file.getAbsolutePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start loadFromJsonFile: ");
        sb.append(absolutePath);
        StringBuilderCache.release(sb);
        if (!file.exists()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fail load, file not exits: ");
            sb2.append(absolutePath);
            StringBuilderCache.release(sb2);
            if (interfaceC1363800lU7 != null) {
                interfaceC1363800lU7.LIZ(FailCode.FILE_NOT_EXIST, null);
                return;
            }
            return;
        }
        try {
            LottieCompositionFactory.fromJsonFileAsync(absolutePath, absolutePath, new InterfaceC1148280fsV() { // from class: X.0zX2
                @Override // com.airbnb.lottie.ImageAssetDelegate
                public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                    return null;
                }

                @Override // X.InterfaceC1148280fsV
                public final void fetchBitmapAsync(LottieImageAsset lottieImageAsset, InterfaceC1903780zX3<Bitmap> interfaceC1903780zX3) {
                    String strRelease;
                    Response responseExecute;
                    String dirName = lottieImageAsset.getDirName();
                    Intrinsics.checkNotNullExpressionValue(dirName, "getDirName(...)");
                    String separator = File.separator;
                    Intrinsics.checkNotNullExpressionValue(separator, "separator");
                    String strRemoveSuffix = StringsKt__StringsKt.removeSuffix(StringsKt__StringsKt.removePrefix(dirName, (CharSequence) separator), (CharSequence) separator);
                    String fileName = lottieImageAsset.getFileName();
                    Intrinsics.checkNotNullExpressionValue(fileName, "getFileName(...)");
                    String strRemoveSuffix2 = StringsKt__StringsKt.removeSuffix(StringsKt__StringsKt.removePrefix(fileName, (CharSequence) separator), (CharSequence) separator);
                    File parentFile = file.getParentFile();
                    String filePath = null;
                    if (parentFile != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(parentFile.getAbsolutePath());
                        sb3.append(separator);
                        sb3.append(strRemoveSuffix);
                        sb3.append(separator);
                        sb3.append(strRemoveSuffix2);
                        strRelease = StringBuilderCache.release(sb3);
                    } else {
                        strRelease = null;
                    }
                    GeckoLottieLoader geckoLottieLoader = GeckoLottieLoader.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("start fetchBitmapAsync: ");
                    sb4.append(strRelease);
                    StringBuilderCache.release(sb4);
                    if (strRelease == null) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("fail fetchBitmapAsync, jsonFileParent not exist: ");
                        sb5.append(absolutePath);
                        StringBuilderCache.release(sb5);
                        ((C1903790zX4) interfaceC1903780zX3).onFailed();
                        return;
                    }
                    if (!new File(strRelease).exists()) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("fail fetchBitmapAsync, toLoadFile not exist: ");
                        sb6.append(strRelease);
                        StringBuilderCache.release(sb6);
                        C1363790lU6 c1363790lU62 = c1363790lU6;
                        if (c1363790lU62.LIZJ.length() != 0 && c1363790lU62.LIZLLL.length() != 0) {
                            Forest forestLIZIZ = geckoLottieLoader.LIZIZ();
                            if (forestLIZIZ == null) {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("fail fetchBitmapAsync, forest = null: ");
                                sb7.append(strRelease);
                                StringBuilderCache.release(sb7);
                            } else {
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append(c1363790lU62.LIZLLL);
                                sb8.append('/');
                                sb8.append(strRemoveSuffix);
                                sb8.append('/');
                                sb8.append(strRemoveSuffix2);
                                String strRelease2 = StringBuilderCache.release(sb8);
                                String strLIZ = GeckoLottieLoader.LIZ(c1363790lU62.LIZJ, c1363790lU62.LIZ, strRelease2);
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("start fetch forest res: ");
                                sb9.append(strLIZ);
                                StringBuilderCache.release(sb9);
                                String str = c1363790lU62.LIZ;
                                RequestParams requestParams = new RequestParams(null, 1, null);
                                requestParams.setDisableBuiltin(true);
                                requestParams.setLoadRetryTimes(3);
                                requestParams.setChannel(str);
                                requestParams.setBundle(strRelease2);
                                RequestOperation requestOperationCreateSyncRequest = forestLIZIZ.createSyncRequest(strLIZ, requestParams);
                                if (requestOperationCreateSyncRequest != null) {
                                    responseExecute = requestOperationCreateSyncRequest.execute();
                                    if (responseExecute != null && responseExecute.isSucceed()) {
                                        StringBuilder sb10 = StringBuilderCache.get();
                                        sb10.append("success fetch forest res: ");
                                        sb10.append(responseExecute.getFilePath());
                                        StringBuilderCache.release(sb10);
                                        filePath = responseExecute.getFilePath();
                                        if (filePath != null && filePath.length() != 0) {
                                            strRelease = filePath;
                                        }
                                    }
                                } else {
                                    responseExecute = null;
                                }
                                StringBuilder sb11 = StringBuilderCache.get();
                                sb11.append("fail fetch forest res response = ");
                                sb11.append(responseExecute);
                                StringBuilderCache.release(sb11);
                            }
                        }
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append("fail fetchRemoteFile: ");
                        sb12.append(filePath);
                        StringBuilderCache.release(sb12);
                        ((C1903790zX4) interfaceC1903780zX3).onFailed();
                        return;
                    }
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = lottieAnimationView.getContext().getResources().getDisplayMetrics().densityDpi;
                    try {
                        StringBuilder sb13 = StringBuilderCache.get();
                        sb13.append("start decode asset: ");
                        sb13.append(strRelease);
                        StringBuilderCache.release(sb13);
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strRelease, options);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                            StringBuilder sb14 = StringBuilderCache.get();
                            sb14.append("success decode asset: ");
                            sb14.append(strRelease);
                            StringBuilderCache.release(sb14);
                            ((C1903790zX4) interfaceC1903780zX3).onSuccess(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                            return;
                        }
                        StringBuilder sb15 = StringBuilderCache.get();
                        sb15.append("fail decode asset, image = null: ");
                        sb15.append(strRelease);
                        StringBuilderCache.release(sb15);
                        ((C1903790zX4) interfaceC1903780zX3).onFailed();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.GeckoLottieLoader$loadFromJsonFile$1$1", "fetchBitmapAsync", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb16 = StringBuilderCache.get();
                        sb16.append("fail decode asset: ");
                        sb16.append(strRelease);
                        StringBuilderCache.release(sb16);
                        ((C1903790zX4) interfaceC1903780zX3).onFailed();
                    }
                }
            }, new InterfaceC1903800zX5() { // from class: X.0lU8
                @Override // X.InterfaceC1903800zX5
                public final void LIZIZ(LottieComposition lottieComposition) {
                    if (lottieComposition != null) {
                        lottieAnimationView.setComposition(lottieComposition);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("success loadFromJsonFile: ");
                        sb3.append(absolutePath);
                        StringBuilderCache.release(sb3);
                        InterfaceC1363800lU7 interfaceC1363800lU72 = interfaceC1363800lU7;
                        if (interfaceC1363800lU72 != null) {
                            interfaceC1363800lU72.onSuccess();
                        }
                    }
                }

                @Override // X.InterfaceC1903800zX5
                public final void LIZ(String str) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("fail loadFromJsonFile, onCompositionFailed: ");
                    sb3.append(absolutePath);
                    sb3.append(", msg: ");
                    sb3.append(str);
                    StringBuilderCache.release(sb3);
                    InterfaceC1363800lU7 interfaceC1363800lU72 = interfaceC1363800lU7;
                    if (interfaceC1363800lU72 != null) {
                        interfaceC1363800lU72.LIZ(GeckoLottieLoader.FailCode.COMPOSITION_FAIL, str);
                    }
                }
            });
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.gec2", "lofjfi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("fail loadFromJsonFile: ");
            sb3.append(absolutePath);
            StringBuilderCache.release(sb3);
            if (interfaceC1363800lU7 != null) {
                interfaceC1363800lU7.LIZ(FailCode.FAIL_UNKNOWN, thM1869exceptionOrNullimpl.getMessage());
            }
        }
    }
}
