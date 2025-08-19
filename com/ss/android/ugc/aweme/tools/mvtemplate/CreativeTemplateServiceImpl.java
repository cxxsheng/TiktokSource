package com.ss.android.ugc.aweme.tools.mvtemplate;

import X.AbstractC422060Ga1;
import X.C0GU1;
import X.C0RK2;
import X.C0RZS;
import X.C0UBR;
import X.C2268221DjV;
import X.C368470EPy;
import X.C423010GbY;
import X.C432620Gr3;
import X.C432630Gr4;
import X.C434170GtY;
import X.C688680Qt5;
import X.C756980Tfx;
import X.C757160TgF;
import X.C770580U4n;
import X.C770690U4y;
import X.InterfaceC770570U4m;
import Y.AConsumerS105S0100000_18;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import cn.everphoto.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.settings.AlbumSupportLivePhoto;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.ImuseTemplateRequestImpl;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.imagetemplate.CreativeImageTemplateService;
import com.ss.android.ugc.aweme.tools.imagetemplate.davinci.DavinciAPI;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.OneClickFilmConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS39S0210000_9;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CreativeTemplateServiceImpl implements InterfaceC770570U4m {
    @Override // X.InterfaceC770570U4m
    public final int LJII() {
        return 0;
    }

    @Override // X.InterfaceC770570U4m
    public final String LIZIZ() {
        return C432630Gr4.LIZ(true);
    }

    @Override // X.InterfaceC770570U4m
    public final C688680Qt5 LJIIJ() {
        return new C688680Qt5();
    }

    @Override // X.InterfaceC770570U4m
    public final String cutSameFeatureBits() {
        return C423010GbY.LIZ();
    }

    @Override // X.InterfaceC770570U4m
    public final String LJIILL() {
        if (C434170GtY.LIZ()) {
            return "79.0.0";
        }
        return "40.0.0";
    }

    @Override // X.InterfaceC770570U4m
    public final C0GU1 LJIILLIIL() {
        C0RZS c0rzsLJIILLIIL = C2268221DjV.LIZ().LJIILLIIL();
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return c0rzsLJIILLIIL.createMvEffectPlatform(applicationLIZIZ);
    }

    @Override // X.InterfaceC770570U4m
    public final C770690U4y LJIIJJI(int i) {
        C2268221DjV.LIZ().LJJIJIIJI();
        return CreativeImageTemplateService.LIZ.LJ(i);
    }

    @Override // X.InterfaceC770570U4m
    public final boolean LJ(String mediaId) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        C2268221DjV.LIZ().LJJIJIIJI();
        return DavinciAPI.LIZ.LIZIZ(mediaId);
    }

    @Override // X.InterfaceC770570U4m
    public final boolean LJIILJJIL(DAVResource resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        C2268221DjV.LIZ().LJJIJIIJI();
        return DavinciAPI.LIZ.LIZ(resource);
    }

    @Override // X.InterfaceC770570U4m
    public final NewMvItem LIZLLL(TemplateResponseItem templateResponseItem, int i) {
        if (templateResponseItem != null) {
            return C757160TgF.LIZ(templateResponseItem, i);
        }
        return null;
    }

    @Override // X.InterfaceC770570U4m
    public final void LJFF(String mediaId, C770580U4n callback) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2268221DjV.LIZ().LJJIJIIJI();
        DavinciAPI.LIZ.LJ(mediaId, callback);
    }

    @Override // X.InterfaceC770570U4m
    public final Pair<Integer, Integer> LJIIIZ(int i, int i2, String str) {
        return C756980Tfx.LJ(i, i2, str);
    }

    @Override // X.InterfaceC770570U4m
    public final void LJIILIIL(DAVResource resource, MapStringString extraParams, C0UBR callback) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2268221DjV.LIZ().LJJIJIIJI();
        DavinciAPI.LIZ.LIZLLL(resource, extraParams, callback);
    }

    @Override // X.InterfaceC770570U4m
    public final void LJIIIIZZ(final Activity activity, final ShortVideoContext shortVideoContext, final String aiUploadEntrance, final Creation creation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aiUploadEntrance, "aiUploadEntrance");
        C0RK2 c0rk2 = C0RK2.LIZ;
        AbstractC422060Ga1 abstractC422060Ga1 = new AbstractC422060Ga1(activity, shortVideoContext, aiUploadEntrance, creation) { // from class: X.0Gld
            public final Activity LIZ;
            public final ShortVideoContext LIZIZ;
            public final String LIZJ;
            public final Creation LIZLLL;

            @Override // X.AbstractC422060Ga1
            public final void LIZ() {
                String shootWay;
                BizData bizData;
                BizData bizData2;
                String mvSource;
                DataConfig dataConfig;
                OneClickFilmConfig oneClickFilmConfig;
                String mvSource2;
                DataConfig dataConfig2;
                OneClickFilmConfig oneClickFilmConfig2;
                BizData bizData3;
                String enterFrom;
                String str;
                EditReportModel editReportModel;
                C681840Qi3 c681840Qi3 = new C681840Qi3(14);
                ShortVideoContext shortVideoContext2 = this.LIZIZ;
                String creationId = null;
                if (shortVideoContext2 == null || (editReportModel = shortVideoContext2.getEditReportModel()) == null || (shootWay = editReportModel.getShootWay()) == null) {
                    Creation creation2 = this.LIZLLL;
                    if (creation2 != null && (bizData = creation2.getBizData()) != null) {
                        shootWay = bizData.getShootWay();
                    } else {
                        shootWay = null;
                    }
                }
                c681840Qi3.LIZJ = shootWay;
                ShortVideoContext shortVideoContext3 = this.LIZIZ;
                if (shortVideoContext3 != null && (str = shortVideoContext3.F) != null) {
                    creationId = str;
                } else {
                    Creation creation3 = this.LIZLLL;
                    if (creation3 != null && (bizData2 = creation3.getBizData()) != null) {
                        creationId = bizData2.getCreationId();
                    }
                }
                c681840Qi3.LIZIZ = creationId;
                String str2 = "mv_page";
                c681840Qi3.LJJIFFI("mv_page");
                c681840Qi3.LIZIZ(this.LIZJ);
                c681840Qi3.LJ(3);
                c681840Qi3.LJFF(-1, 30);
                c681840Qi3.LJII(-1L, 600000L);
                c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_NUMBER);
                c681840Qi3.LJIIL(this.LIZ.getResources().getString(R.string.__res_0x7f1138f5));
                Creation creation4 = this.LIZLLL;
                if (creation4 != null && (bizData3 = creation4.getBizData()) != null && (enterFrom = bizData3.getEnterFrom()) != null) {
                    str2 = enterFrom;
                }
                c681840Qi3.LIZLLL = str2;
                Creation creation5 = this.LIZLLL;
                String str3 = "mv_tab_banner";
                if (creation5 == null || (dataConfig2 = creation5.getDataConfig()) == null || (oneClickFilmConfig2 = dataConfig2.getOneClickFilmConfig()) == null || (mvSource = oneClickFilmConfig2.getMvSource()) == null) {
                    mvSource = "mv_tab_banner";
                }
                c681840Qi3.LJFF = mvSource;
                c681840Qi3.LJJIIJZLJL(AlbumSupportLivePhoto.LIZ());
                c681840Qi3.LIZ(AlbumSupportLivePhoto.LIZ());
                Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
                bundleLIZLLL.putParcelable("key_short_video_context", this.LIZIZ);
                Creation creation6 = this.LIZLLL;
                if (creation6 != null && (dataConfig = creation6.getDataConfig()) != null && (oneClickFilmConfig = dataConfig.getOneClickFilmConfig()) != null && (mvSource2 = oneClickFilmConfig.getMvSource()) != null) {
                    str3 = mvSource2;
                }
                bundleLIZLLL.putString("mv_source", str3);
                bundleLIZLLL.putSerializable("creation", this.LIZLLL);
                C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivity(this.LIZ, bundleLIZLLL);
            }

            {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(aiUploadEntrance, "aiUploadEntrance");
                this.LIZ = activity;
                this.LIZIZ = shortVideoContext;
                this.LIZJ = aiUploadEntrance;
                this.LIZLLL = creation;
            }
        };
        c0rk2.getClass();
        abstractC422060Ga1.LIZ();
    }

    @Override // X.InterfaceC770570U4m
    public final void LJI(long j, int i, Function2<? super String, ? super String, Unit> successCallback, Function3<? super Integer, ? super String, ? super String, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        Lazy lazy = ImuseTemplateRequestImpl.LIZ;
        ImuseTemplateRequestImpl.LIZ(CollectionsKt__CollectionsJVMKt.listOf(String.valueOf(j)), i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS522S0200000_50((Function3) failCallback, (Function3<? super Integer, ? super String, ? super String, Unit>) successCallback, (Function2<? super String, ? super String, Unit>) 56), 73), new AConsumerS105S0100000_18((Function1) new ALambdaS893S0100000_9((Function3) failCallback, 1011), 73));
    }

    @Override // X.InterfaceC770570U4m
    public final void LIZJ(Context context, String mMsg, String str, String mSureBtnText, Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mMsg, "mMsg");
        Intrinsics.checkNotNullParameter(mSureBtnText, "mSureBtnText");
        C2268221DjV.LIZ().LJJIJIIJI();
        CreativeImageTemplateService.LIZ.LJIIL(context, mMsg, str, mSureBtnText, function0);
    }

    @Override // X.InterfaceC770570U4m
    public final void LJIIL(boolean z, long j, int i, boolean z2, Function2<? super String, ? super String, Unit> successCallback, final Function3<? super Integer, ? super String, ? super String, Unit> failCallback) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new C368470EPy(j, 1));
        if (z) {
            strLIZ = C432630Gr4.LIZ(true);
        } else if (C434170GtY.LIZ()) {
            strLIZ = "79.0.0";
        } else {
            strLIZ = "40.0.0";
        }
        C432620Gr3.LIZIZ(arrayListArrayListOf, i, false, strLIZ, new ALambdaS39S0210000_9(z2, (boolean) successCallback, (Function2<? super String, ? super String, Unit>) failCallback, (Function3<? super Integer, ? super String, ? super String, Unit>) 15), new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.CreativeTemplateServiceImpl$getTemplateUrl$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable e = th;
                Intrinsics.checkNotNullParameter(e, "e");
                Function3<Integer, String, String, Unit> function3 = failCallback;
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                function3.invoke(-1, message, "");
                return Unit.INSTANCE;
            }
        });
    }
}
