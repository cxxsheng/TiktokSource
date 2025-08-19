package kotlin.jvm.internal;

import O.O;
import X.AbstractC431950Gpy;
import X.C1379300lt7;
import X.C1379310lt8;
import X.C1379600ltb;
import X.C1379610ltc;
import X.C1379620ltd;
import X.C1379810ltw;
import X.C739390Ssg;
import X.InterfaceC1379040lsh;
import X.InterfaceC1379250lt2;
import X.InterfaceC1379800ltv;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.CustomStickerImageModel;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerItem;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS23S0401000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public class ALambdaS23S0401000_29 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S0401000_29 aLambdaS23S0401000_29) {
        ((C1379610ltc) aLambdaS23S0401000_29.l2).c.setVisibility(4);
        InterfaceC1379800ltv stickerClickListener = ((MyStickerRecyclerViewContainer) aLambdaS23S0401000_29.l3).getStickerClickListener();
        CustomSticker customSticker = (CustomSticker) aLambdaS23S0401000_29.l1;
        String absolutePath = ((File) aLambdaS23S0401000_29.l0).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        StickerMobParams.Companion.getClass();
        StickerMobParams stickerMobParamsLIZ = C1379810ltw.LIZ(true);
        MyStickerRecyclerViewContainer myStickerRecyclerViewContainer = (MyStickerRecyclerViewContainer) aLambdaS23S0401000_29.l3;
        CustomSticker customSticker2 = (CustomSticker) aLambdaS23S0401000_29.l1;
        int i = aLambdaS23S0401000_29.i4;
        String creationId = myStickerRecyclerViewContainer.c.getEditContextModel().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        stickerMobParamsLIZ.setCreationId(creationId);
        stickerMobParamsLIZ.setStickerType("custom");
        stickerMobParamsLIZ.setTabId("我的");
        stickerMobParamsLIZ.setPropId(customSticker2.getId());
        stickerMobParamsLIZ.setPanelPosition(i);
        String shootWay = myStickerRecyclerViewContainer.c.getEditReportModel().getShootWay();
        if (shootWay != null) {
            str = shootWay;
        }
        stickerMobParamsLIZ.setShootWay(str);
        stickerMobParamsLIZ.setContentType(myStickerRecyclerViewContainer.c.getContentType());
        stickerMobParamsLIZ.setContentSource(myStickerRecyclerViewContainer.c.getContentSource());
        stickerMobParamsLIZ.setMultiContent(myStickerRecyclerViewContainer.c.LIZ());
        stickerClickListener.LIZJ(customSticker, absolutePath, stickerMobParamsLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S0401000_29 aLambdaS23S0401000_29) {
        ((C1379620ltd) aLambdaS23S0401000_29.l2).c.setVisibility(4);
        InterfaceC1379800ltv stickerClickListener = ((MyStickerRecyclerViewContainer) aLambdaS23S0401000_29.l3).getStickerClickListener();
        CustomSticker customSticker = (CustomSticker) aLambdaS23S0401000_29.l1;
        String absolutePath = ((File) aLambdaS23S0401000_29.l0).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        StickerMobParams.Companion.getClass();
        StickerMobParams stickerMobParamsLIZ = C1379810ltw.LIZ(true);
        MyStickerRecyclerViewContainer myStickerRecyclerViewContainer = (MyStickerRecyclerViewContainer) aLambdaS23S0401000_29.l3;
        CustomSticker customSticker2 = (CustomSticker) aLambdaS23S0401000_29.l1;
        int i = aLambdaS23S0401000_29.i4;
        String creationId = myStickerRecyclerViewContainer.c.getEditContextModel().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        stickerMobParamsLIZ.setCreationId(creationId);
        stickerMobParamsLIZ.setTabName("IM");
        stickerMobParamsLIZ.setTabId("我的");
        stickerMobParamsLIZ.setStickerType("custom");
        stickerMobParamsLIZ.setPropId(customSticker2.getId());
        stickerMobParamsLIZ.setPanelPosition(i);
        String shootWay = myStickerRecyclerViewContainer.c.getEditReportModel().getShootWay();
        if (shootWay != null) {
            str = shootWay;
        }
        stickerMobParamsLIZ.setShootWay(str);
        stickerMobParamsLIZ.setContentType(myStickerRecyclerViewContainer.c.getContentType());
        stickerMobParamsLIZ.setContentSource(myStickerRecyclerViewContainer.c.getContentSource());
        stickerMobParamsLIZ.setMultiContent(myStickerRecyclerViewContainer.c.LIZ());
        stickerClickListener.LIZJ(customSticker, absolutePath, stickerMobParamsLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS23S0401000_29 aLambdaS23S0401000_29) {
        ((C1379600ltb) aLambdaS23S0401000_29.l2).c.setVisibility(4);
        InterfaceC1379800ltv stickerClickListener = ((MyStickerRecyclerViewContainer) aLambdaS23S0401000_29.l3).getStickerClickListener();
        CustomSticker customSticker = (CustomSticker) aLambdaS23S0401000_29.l0;
        String absolutePath = ((File) aLambdaS23S0401000_29.l1).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        StickerMobParams.Companion.getClass();
        StickerMobParams stickerMobParamsLIZ = C1379810ltw.LIZ(true);
        MyStickerRecyclerViewContainer myStickerRecyclerViewContainer = (MyStickerRecyclerViewContainer) aLambdaS23S0401000_29.l3;
        CustomSticker customSticker2 = (CustomSticker) aLambdaS23S0401000_29.l0;
        int i = aLambdaS23S0401000_29.i4;
        String creationId = myStickerRecyclerViewContainer.c.getEditContextModel().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        stickerMobParamsLIZ.setCreationId(creationId);
        stickerMobParamsLIZ.setTabName("IM");
        stickerMobParamsLIZ.setTabId("我的");
        stickerMobParamsLIZ.setStickerType("custom");
        stickerMobParamsLIZ.setPropId(customSticker2.getId());
        stickerMobParamsLIZ.setPanelPosition(i);
        String shootWay = myStickerRecyclerViewContainer.c.getEditReportModel().getShootWay();
        if (shootWay != null) {
            str = shootWay;
        }
        stickerMobParamsLIZ.setShootWay(str);
        stickerMobParamsLIZ.setContentType(myStickerRecyclerViewContainer.c.getContentType());
        stickerMobParamsLIZ.setContentSource(myStickerRecyclerViewContainer.c.getContentSource());
        stickerMobParamsLIZ.setMultiContent(myStickerRecyclerViewContainer.c.LIZ());
        stickerClickListener.LIZJ(customSticker, absolutePath, stickerMobParamsLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS23S0401000_29 aLambdaS23S0401000_29) throws NumberFormatException {
        String url;
        int i;
        String str;
        String url2;
        String url3;
        List listSplit$default;
        String str2;
        List listSplit$default2;
        ProviderEffect sticker;
        ProviderEffect.StickerBean sticker_info;
        String height;
        ProviderEffect sticker2;
        ProviderEffect.StickerBean sticker_info2;
        String width;
        ProviderEffect sticker3;
        ProviderEffect.StickerBean sticker_info3;
        EditStickerPanelMobHelperKt.LJII(((MyStickerRecyclerViewContainer) aLambdaS23S0401000_29.l2).c, "我的", LiveAudienceAvatarConfig.DEFAULT, "other", ((InfoStickerEffect) aLambdaS23S0401000_29.l0).getId(), false, aLambdaS23S0401000_29.i4 + 1, "我的", "recent_use", ((InfoStickerItem) aLambdaS23S0401000_29.l1).isIMSticker());
        if (!NetworkUtils.isNetworkAvailable(((C1379600ltb) aLambdaS23S0401000_29.l3).a.getContext())) {
            CreativeStyleToastFactory.LIZJ(((C1379600ltb) aLambdaS23S0401000_29.l3).a.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
        } else {
            int i2 = 0;
            ((C1379600ltb) aLambdaS23S0401000_29.l3).c.setVisibility(0);
            ((C1379600ltb) aLambdaS23S0401000_29.l3).c.setProgress(0);
            if (((InfoStickerItem) aLambdaS23S0401000_29.l1).isIMSticker()) {
                final CustomSticker customSticker = new CustomSticker();
                InfoStickerItem infoStickerItem = (InfoStickerItem) aLambdaS23S0401000_29.l1;
                customSticker.setId(infoStickerItem.getEffectId());
                customSticker.setAuthorName(infoStickerItem.getName());
                CustomStickerImageModel customStickerImageModel = new CustomStickerImageModel();
                InfoStickerEffect infoStickerEffect = infoStickerItem.getInfoStickerEffect();
                if (infoStickerEffect == null || (sticker3 = infoStickerEffect.getSticker()) == null || (sticker_info3 = sticker3.getSticker_info()) == null || (url = sticker_info3.getUrl()) == null) {
                    url = "";
                }
                customStickerImageModel.setUrl(url);
                InfoStickerEffect infoStickerEffect2 = infoStickerItem.getInfoStickerEffect();
                if (infoStickerEffect2 != null && (sticker2 = infoStickerEffect2.getSticker()) != null && (sticker_info2 = sticker2.getSticker_info()) != null && (width = sticker_info2.getWidth()) != null) {
                    i = Integer.parseInt(width);
                } else {
                    i = 0;
                }
                customStickerImageModel.setWidth(i);
                InfoStickerEffect infoStickerEffect3 = infoStickerItem.getInfoStickerEffect();
                if (infoStickerEffect3 != null && (sticker = infoStickerEffect3.getSticker()) != null && (sticker_info = sticker.getSticker_info()) != null && (height = sticker_info.getHeight()) != null) {
                    i2 = Integer.parseInt(height);
                }
                customStickerImageModel.setHeight(i2);
                customSticker.setSticker(customStickerImageModel);
                final File fileLIZLLL = ((MyStickerRecyclerViewContainer) aLambdaS23S0401000_29.l2).b.LIZLLL().LIZLLL(DraftResourceType.STICKER);
                CustomStickerImageModel sticker4 = customSticker.getSticker();
                if (sticker4 == null || (url3 = sticker4.getUrl()) == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) url3, new String[]{"?"}, false, 0, 6, (Object) null)) == null || (str2 = (String) CollectionsKt___CollectionsKt.first(listSplit$default)) == null || (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"."}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt___CollectionsKt.last(listSplit$default2)) == null) {
                    str = "png";
                }
                String strConcat = ".".concat(str);
                new StringBuilder();
                CustomStickerImageModel sticker5 = customSticker.getSticker();
                if (sticker5 != null) {
                    url2 = sticker5.getUrl();
                } else {
                    url2 = null;
                }
                final String strC = O.C(Md5Utils.hexDigest(url2), strConcat);
                DownloadTask downloadTaskWith = BaseDownloader.with(((C1379600ltb) aLambdaS23S0401000_29.l3).a.getContext());
                downloadTaskWith.url(((InfoStickerItem) aLambdaS23S0401000_29.l1).getIconUrl());
                downloadTaskWith.ignoreDataVerify(true);
                downloadTaskWith.savePath(fileLIZLLL.getAbsolutePath());
                downloadTaskWith.monitorScene("sticker_resource_1");
                downloadTaskWith.name(strC);
                final InfoStickerItem infoStickerItem2 = (InfoStickerItem) aLambdaS23S0401000_29.l1;
                final MyStickerRecyclerViewContainer myStickerRecyclerViewContainer = (MyStickerRecyclerViewContainer) aLambdaS23S0401000_29.l2;
                final C1379600ltb c1379600ltb = (C1379600ltb) aLambdaS23S0401000_29.l3;
                final int i3 = aLambdaS23S0401000_29.i4;
                downloadTaskWith.subThreadListener(new AbstractC431950Gpy() { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer$LruStickerViewHolder$bindThirdSticker$2$task$1
                    @Override // X.AbstractC431950Gpy, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onProgress(DownloadInfo downloadInfo) {
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS554S0200000_29(c1379600ltb, downloadInfo, 135));
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        String id;
                        InfoStickerEffect infoStickerEffect4 = infoStickerItem2.getInfoStickerEffect();
                        if (infoStickerEffect4 == null || (id = infoStickerEffect4.getId()) == null) {
                            id = "";
                        }
                        C1379300lt7.LJFF(id);
                        File file = new File(fileLIZLLL, strC);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file.getAbsolutePath(), options);
                        CustomStickerImageModel sticker6 = customSticker.getSticker();
                        if (sticker6 != null) {
                            sticker6.setWidth(options.outWidth);
                        }
                        CustomStickerImageModel sticker7 = customSticker.getSticker();
                        if (sticker7 != null) {
                            sticker7.setHeight(options.outHeight);
                        }
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS23S0401000_29(c1379600ltb, myStickerRecyclerViewContainer, customSticker, file, i3, 2));
                        myStickerRecyclerViewContainer.getStickerClickListener().LIZIZ(infoStickerItem2);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                        C1379300lt7.LIZIZ(customSticker.getId());
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS860S0100000_29(c1379600ltb, 1229));
                    }
                });
                downloadTaskWith.download();
            } else {
                C1379310lt8 c1379310lt8 = new C1379310lt8();
                InfoStickerEffect infoStickerEffect4 = (InfoStickerEffect) aLambdaS23S0401000_29.l0;
                c1379310lt8.LIZ = "我的";
                c1379310lt8.LIZ(infoStickerEffect4.getId());
                C1379300lt7.LJ(c1379310lt8);
                InterfaceC1379250lt2 interfaceC1379250lt2LIZ = ((MyStickerRecyclerViewContainer) aLambdaS23S0401000_29.l2).b.LIZ();
                final InfoStickerEffect infoStickerEffect5 = (InfoStickerEffect) aLambdaS23S0401000_29.l0;
                final C1379600ltb c1379600ltb2 = (C1379600ltb) aLambdaS23S0401000_29.l3;
                final MyStickerRecyclerViewContainer myStickerRecyclerViewContainer2 = (MyStickerRecyclerViewContainer) aLambdaS23S0401000_29.l2;
                final InfoStickerItem infoStickerItem3 = (InfoStickerItem) aLambdaS23S0401000_29.l1;
                final int i4 = aLambdaS23S0401000_29.i4;
                interfaceC1379250lt2LIZ.xc(new InterfaceC1379040lsh() { // from class: X.0ltk
                    @Override // X.InterfaceC1379040lsh
                    public final void onProgress(int i5) {
                        c1379600ltb2.c.setProgress(i5);
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onSuccess(InfoStickerEffect infoStickerEffect6) {
                        InfoStickerEffect response = infoStickerEffect6;
                        Intrinsics.checkNotNullParameter(response, "response");
                        c1379600ltb2.c.setVisibility(4);
                        InterfaceC1379800ltv stickerClickListener = myStickerRecyclerViewContainer2.getStickerClickListener();
                        InfoStickerItem infoStickerItem4 = new InfoStickerItem();
                        InfoStickerItem infoStickerItem5 = infoStickerItem3;
                        infoStickerItem4.setInfoStickerEffect(response);
                        infoStickerItem4.setIconUrl(infoStickerItem5.getIconUrl());
                        infoStickerItem4.setEmoji(infoStickerItem5.isEmoji());
                        infoStickerItem4.setName(infoStickerItem5.getName());
                        stickerClickListener.LIZIZ(infoStickerItem4);
                        InterfaceC1379800ltv stickerClickListener2 = myStickerRecyclerViewContainer2.getStickerClickListener();
                        StickerMobParams.Companion.getClass();
                        StickerMobParams stickerMobParamsLIZ = C1379810ltw.LIZ(false);
                        MyStickerRecyclerViewContainer myStickerRecyclerViewContainer3 = myStickerRecyclerViewContainer2;
                        int i5 = i4;
                        String creationId = myStickerRecyclerViewContainer3.c.getEditContextModel().getCreationId();
                        String str3 = "";
                        if (creationId == null) {
                            creationId = "";
                        }
                        stickerMobParamsLIZ.setCreationId(creationId);
                        stickerMobParamsLIZ.setStickerType("recent_use");
                        stickerMobParamsLIZ.setPropId(response.getSticker().getId());
                        stickerMobParamsLIZ.setTabId("我的");
                        stickerMobParamsLIZ.setPanelPosition(i5);
                        String shootWay = myStickerRecyclerViewContainer3.c.getEditReportModel().getShootWay();
                        if (shootWay != null) {
                            str3 = shootWay;
                        }
                        stickerMobParamsLIZ.setShootWay(str3);
                        stickerMobParamsLIZ.setContentType(myStickerRecyclerViewContainer3.c.getContentType());
                        stickerMobParamsLIZ.setContentSource(myStickerRecyclerViewContainer3.c.getContentSource());
                        stickerMobParamsLIZ.setMultiContent(myStickerRecyclerViewContainer3.c.LIZ());
                        stickerClickListener2.LIZLLL(response, stickerMobParamsLIZ);
                        myStickerRecyclerViewContainer2.b.we(true);
                        C1379300lt7.LJFF(infoStickerEffect5.getId());
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onFail(InfoStickerEffect infoStickerEffect6, ExceptionResult exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        c1379600ltb2.c.setVisibility(4);
                        CreativeStyleToastFactory.LIZJ(c1379600ltb2.a.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
                        String id = infoStickerEffect5.getId();
                        int i5 = exception.LIZ;
                        String str3 = exception.LIZIZ;
                        if (str3 == null) {
                            str3 = "";
                        }
                        C1379300lt7.LIZ(i5, id, str3);
                    }
                }, infoStickerEffect5);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0401000_29(C1379610ltc c1379610ltc, MyStickerRecyclerViewContainer myStickerRecyclerViewContainer, CustomSticker customSticker, File file, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = c1379610ltc;
        this.l3 = myStickerRecyclerViewContainer;
        this.l1 = customSticker;
        this.l0 = file;
        this.i4 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0401000_29(C1379600ltb c1379600ltb, MyStickerRecyclerViewContainer myStickerRecyclerViewContainer, CustomSticker customSticker, File file, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = c1379600ltb;
        this.l3 = myStickerRecyclerViewContainer;
        this.l0 = customSticker;
        this.l1 = file;
        this.i4 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0401000_29(C1379620ltd c1379620ltd, MyStickerRecyclerViewContainer myStickerRecyclerViewContainer, CustomSticker customSticker, File file, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = c1379620ltd;
        this.l3 = myStickerRecyclerViewContainer;
        this.l1 = customSticker;
        this.l0 = file;
        this.i4 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0401000_29(MyStickerRecyclerViewContainer myStickerRecyclerViewContainer, int i, InfoStickerEffect infoStickerEffect, InfoStickerItem infoStickerItem, C1379600ltb c1379600ltb, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = myStickerRecyclerViewContainer;
        this.i4 = i;
        this.l0 = infoStickerEffect;
        this.l1 = infoStickerItem;
        this.l3 = c1379600ltb;
    }
}
