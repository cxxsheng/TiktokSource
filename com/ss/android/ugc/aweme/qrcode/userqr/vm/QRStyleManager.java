package com.ss.android.ugc.aweme.qrcode.userqr.vm;

import X.C0G0B;
import X.C0LXS;
import X.C0LXU;
import X.C0LXV;
import X.C0LXW;
import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.qrcode.data.AiQRCodeStruct;
import com.ss.android.ugc.aweme.qrcode.data.AvatarInfo;
import com.ss.android.ugc.aweme.qrcode.data.MyQRCodeInfo;
import com.ss.android.ugc.aweme.qrcode.data.QRNetApi;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleModel;
import com.ss.android.ugc.aweme.qrcode.data.QrNetRepo;
import com.ss.android.ugc.aweme.qrcode.experiments.EnableAigcQRExperiments;
import com.ss.android.ugc.aweme.qrcode.experiments.QRCodeTemplateConfig;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes6.dex */
public final class QRStyleManager {
    public static final /* synthetic */ int LIZ = 0;

    public static AvatarInfo LIZLLL(UrlModel urlModel) {
        String uri;
        AvatarInfo avatarInfoLIZ = C0LXU.LIZ();
        if (avatarInfoLIZ != null) {
            String uri2 = null;
            if (urlModel != null) {
                uri = urlModel.getUri();
            } else {
                uri = null;
            }
            UrlModel avatarThumb = avatarInfoLIZ.getAvatarThumb();
            if (avatarThumb != null) {
                uri2 = avatarThumb.getUri();
            }
            if (Intrinsics.areEqual(uri, uri2)) {
                avatarInfoLIZ.setAvatarThumb(urlModel);
                return avatarInfoLIZ;
            }
        }
        AvatarInfo avatarInfo = new AvatarInfo();
        avatarInfo.setAvatarThumb(urlModel);
        return avatarInfo;
    }

    public static void LJ(QRStyleModel style) {
        Intrinsics.checkNotNullParameter(style, "style");
        String id = style.getId();
        Keva kevaLIZLLL = C0LXU.LIZLLL();
        if (id == null) {
            id = "";
        }
        kevaLIZLLL.storeString("select_qr_template", id);
        if (style.isAigc()) {
            AiQRCodeStruct aigcQR = style.getAigcQR();
            MyQRCodeInfo myQRCodeInfoLIZIZ = C0LXU.LIZIZ();
            if (myQRCodeInfoLIZIZ != null) {
                myQRCodeInfoLIZIZ.setAigcCode(aigcQR);
                C0LXU.LIZLLL().storeString("my_qr_model", FormatExtensionKtKt.toJSONString(myQRCodeInfoLIZIZ));
            }
        }
    }

    public static Observable LIZIZ(QRStyleModel bean) {
        String uri;
        UrlModel qrImageModel;
        Intrinsics.checkNotNullParameter(bean, "bean");
        AiQRCodeStruct aigcQR = bean.getAigcQR();
        if (aigcQR == null || (qrImageModel = aigcQR.getQrImageModel()) == null || (uri = qrImageModel.getUri()) == null) {
            uri = "";
        }
        if (bean.isAigc() && uri.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteAigcCode, ");
            sb.append(uri);
            RelationLog.i("qr_log", StringBuilderCache.release(sb));
            QrNetRepo.LIZ.getClass();
            Observable observableDoOnError = ((QRNetApi) QrNetRepo.LIZIZ.getValue()).deleteAigcCode(uri).map(new AFunctionS446S0100000_13(AFLambdaS367S0000000_13.get$arr$(191), 33)).doOnError(new AConsumerS100S0100000_13((Function1) AFLambdaS360S0000000_8.get$arr$(286), 98));
            Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
            return C0G0B.LIZ(observableDoOnError);
        }
        Observable observableError = Observable.error(new RuntimeException("not aigc or url empty"));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }

    public static List LIZJ(C0LXS myQR) {
        String bgColor;
        String bgColor2;
        QRCodeTemplateConfig[] qRCodeTemplateConfigArr;
        String qrColor;
        Intrinsics.checkNotNullParameter(myQR, "myQR");
        ArrayList arrayList = new ArrayList();
        QRStyleModel.Companion.getClass();
        QRCodeTemplateConfig qRCodeTemplateConfig = new QRCodeTemplateConfig();
        String str = "";
        qRCodeTemplateConfig.setTemplateImageUrl("");
        qRCodeTemplateConfig.setTemplateContentMode(0);
        AvatarInfo avatarInfo = myQR.LIZLLL;
        if (avatarInfo == null || (bgColor = avatarInfo.getBgColor()) == null) {
            bgColor = "";
        }
        qRCodeTemplateConfig.setTemplateStartColor(bgColor);
        AvatarInfo avatarInfo2 = myQR.LIZLLL;
        if (avatarInfo2 == null || (bgColor2 = avatarInfo2.getBgColor()) == null) {
            bgColor2 = "";
        }
        qRCodeTemplateConfig.setTemplateEndColor(bgColor2);
        AvatarInfo avatarInfo3 = myQR.LIZLLL;
        if (avatarInfo3 != null && (qrColor = avatarInfo3.getQrColor()) != null) {
            str = qrColor;
        }
        qRCodeTemplateConfig.setTemplateQRCodeColor(str);
        qRCodeTemplateConfig.setTemplateTrackEvent("default");
        QRStyleModel qRStyleModel = new QRStyleModel("origin");
        qRStyleModel.setOriginQRUrl(myQR.LIZJ);
        qRStyleModel.setTemplate(qRCodeTemplateConfig);
        arrayList.add(qRStyleModel);
        QRCodeTemplateConfig[] qRCodeTemplateConfigArr2 = C0LXW.LIZ;
        try {
            qRCodeTemplateConfigArr = (QRCodeTemplateConfig[]) SettingsManager.getInstance().getValueSafely("qr_code_style_template", QRCodeTemplateConfig[].class, null);
            if (qRCodeTemplateConfigArr == null) {
                qRCodeTemplateConfigArr = C0LXW.LIZ;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.exp4.qrc11", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            qRCodeTemplateConfigArr = C0LXW.LIZ;
        }
        ArrayList arrayList2 = new ArrayList(qRCodeTemplateConfigArr.length);
        for (QRCodeTemplateConfig template : qRCodeTemplateConfigArr) {
            QRStyleModel.Companion.getClass();
            Intrinsics.checkNotNullParameter(template, "template");
            QRStyleModel qRStyleModel2 = new QRStyleModel("template");
            qRStyleModel2.setOriginQRUrl(myQR.LIZJ);
            qRStyleModel2.setTemplate(template);
            arrayList2.add(qRStyleModel2);
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public static void LJI(C0LXS myQR) {
        boolean z;
        String id;
        Intrinsics.checkNotNullParameter(myQR, "myQR");
        if (myQR.LIZ != null && EnableAigcQRExperiments.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateQRCacheWhenMyQRLoaded, isUseAigc=");
        sb.append(z);
        sb.append(", aiUri=");
        AiQRCodeStruct aiQRCodeStruct = myQR.LIZ;
        if (aiQRCodeStruct != null) {
            id = aiQRCodeStruct.getId();
        } else {
            id = null;
        }
        sb.append(id);
        RelationLog.i("qr_log", StringBuilderCache.release(sb));
        MyQRCodeInfo myQRCodeInfo = new MyQRCodeInfo();
        myQRCodeInfo.setAigcCode(myQR.LIZ);
        myQRCodeInfo.setOriginCodeUrl(myQR.LIZJ);
        C0LXU.LIZLLL().storeString("my_qr_model", FormatExtensionKtKt.toJSONString(myQRCodeInfo));
        String str = "";
        if (z) {
            C0LXV c0lxv = QRStyleModel.Companion;
            AiQRCodeStruct aiQRCodeStruct2 = myQR.LIZ;
            c0lxv.getClass();
            String id2 = C0LXV.LIZ(aiQRCodeStruct2).getId();
            Keva kevaLIZLLL = C0LXU.LIZLLL();
            if (id2 != null) {
                str = id2;
            }
            kevaLIZLLL.storeString("select_qr_template", str);
            return;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(C0LXU.LJ(), "aigc", false, 2, null)) {
            return;
        }
        C0LXU.LIZLLL().storeString("select_qr_template", "");
    }

    public static void LJFF(UrlModel urlModel, Function1 function1) {
        if (urlModel == null) {
            C0LXU.LIZLLL().erase("avatar_info");
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new QRStyleManager$updateAvatarCacheColor$1(urlModel, function1, null), 2, null);
        }
    }

    public static Observable LIZ(QRStyleModel bean, String from) {
        Pair pair;
        UrlModel qrImageModel;
        String uri;
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(from, "from");
        String str = "";
        if (bean.isAigc()) {
            AiQRCodeStruct aigcQR = bean.getAigcQR();
            if (aigcQR != null && (qrImageModel = aigcQR.getQrImageModel()) != null && (uri = qrImageModel.getUri()) != null) {
                str = uri;
            }
            pair = TuplesKt.to(0, str);
        } else {
            pair = TuplesKt.to(1, "");
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        String str2 = (String) pair.getSecond();
        if (iIntValue == 0 && str2.length() == 0) {
            Observable observableError = Observable.error(new RuntimeException("aigc url empty"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeQR, type=");
        sb.append(iIntValue);
        sb.append(", uri=");
        sb.append(str2);
        RelationLog.i("qr_log", StringBuilderCache.release(sb));
        QrNetRepo.LIZ.getClass();
        Observable map = C0G0B.LIZ(((QRNetApi) QrNetRepo.LIZIZ.getValue()).codeMark(iIntValue, str2)).doOnNext(new AConsumerS100S0100000_13((Function1) new ALambdaS138S1100000_13(bean, from, 28), 98)).doOnError(new AConsumerS100S0100000_13((Function1) AFLambdaS360S0000000_8.get$arr$(285), 98)).map(new AFunctionS446S0100000_13(AFLambdaS367S0000000_13.get$arr$(BuildConfig.VERSION_CODE), 33));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
