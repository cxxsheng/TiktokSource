package kotlin.jvm.internal;

import O.O;
import X.AbstractC431950Gpy;
import X.C1379050lsi;
import X.C1379280lt5;
import X.C1379300lt7;
import X.C1379310lt8;
import X.C1379320lt9;
import X.C1379600ltb;
import X.C1379610ltc;
import X.C1379620ltd;
import X.C1380200luZ;
import X.C1380230luc;
import X.C1380400lut;
import X.C1380440lux;
import X.C1380450luy;
import X.C1380810lvY;
import X.C418520GMl;
import X.C739390Ssg;
import X.InterfaceC1379040lsh;
import X.InterfaceC1379250lt2;
import X.InterfaceC1379550ltW;
import X.InterfaceC1379660lth;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.CustomStickerImageModel;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.SearchStickerListAdapter;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.IMStickerListView;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerItem;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.IMStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.SearchStickerRecyclerViewAdapter;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS23S0401000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS9S0501000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public class ALambdaS66S0301000_29 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0301000_29(MyStickerRecyclerViewContainer myStickerRecyclerViewContainer, int i, InfoStickerItem infoStickerItem, C1379600ltb c1379600ltb, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = myStickerRecyclerViewContainer;
        this.i3 = i;
        this.l0 = infoStickerItem;
        this.l2 = c1379600ltb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0301000_29(SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter, int i, InfoStickerEffect infoStickerEffect, SearchStickerRecyclerViewAdapter.ThirdStickerViewHolder thirdStickerViewHolder, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = searchStickerRecyclerViewAdapter;
        this.i3 = i;
        this.l0 = infoStickerEffect;
        this.l2 = thirdStickerViewHolder;
    }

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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS66S0301000_29 aLambdaS66S0301000_29) {
        ((SearchStickerListAdapter) aLambdaS66S0301000_29.l1).a.invoke((C1380200luZ) aLambdaS66S0301000_29.l0, Integer.valueOf(aLambdaS66S0301000_29.i3), new ALambdaS554S0200000_29((SearchStickerListAdapter.ThirdStickerViewHolder) aLambdaS66S0301000_29.l2, (C1380200luZ) aLambdaS66S0301000_29.l0, 109));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS66S0301000_29 aLambdaS66S0301000_29) {
        ((MyStickerListView) aLambdaS66S0301000_29.l1).getUiAction().LJIIIIZZ.invoke((CustomSticker) aLambdaS66S0301000_29.l0, Boolean.FALSE, Integer.valueOf(aLambdaS66S0301000_29.i3), Integer.valueOf(((C1380440lux) aLambdaS66S0301000_29.l2).getAdapterPosition()), new ALambdaS554S0200000_29((C1380440lux) aLambdaS66S0301000_29.l2, (CustomSticker) aLambdaS66S0301000_29.l0, 115));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS66S0301000_29 aLambdaS66S0301000_29) {
        ((MyStickerListView) aLambdaS66S0301000_29.l1).getUiAction().LJIIIIZZ.invoke((CustomSticker) aLambdaS66S0301000_29.l0, Boolean.TRUE, Integer.valueOf(aLambdaS66S0301000_29.i3), Integer.valueOf(((C1380450luy) aLambdaS66S0301000_29.l2).getAdapterPosition()), new ALambdaS554S0200000_29((C1380450luy) aLambdaS66S0301000_29.l2, (CustomSticker) aLambdaS66S0301000_29.l0, 116));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS66S0301000_29 aLambdaS66S0301000_29) {
        ((MyStickerListView) aLambdaS66S0301000_29.l1).getUiAction().LJIIIZ.invoke((C1380230luc) aLambdaS66S0301000_29.l0, Boolean.TRUE, Integer.valueOf(aLambdaS66S0301000_29.i3), new ALambdaS554S0200000_29((C1380400lut) aLambdaS66S0301000_29.l2, (C1380230luc) aLambdaS66S0301000_29.l0, 117));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS66S0301000_29 aLambdaS66S0301000_29) {
        ((MyStickerListView) aLambdaS66S0301000_29.l1).getUiAction().LJIIIZ.invoke((C1380230luc) aLambdaS66S0301000_29.l0, Boolean.FALSE, Integer.valueOf(aLambdaS66S0301000_29.i3), new ALambdaS554S0200000_29((C1380400lut) aLambdaS66S0301000_29.l2, (C1380230luc) aLambdaS66S0301000_29.l0, 118));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS66S0301000_29 aLambdaS66S0301000_29) {
        String str;
        Function6<CustomSticker, Integer, Integer, String, String, Function0<Unit>, Unit> function6 = ((IMStickerListView) aLambdaS66S0301000_29.l1).b.LIZIZ;
        CustomSticker customSticker = (CustomSticker) aLambdaS66S0301000_29.l0;
        Integer numValueOf = Integer.valueOf(aLambdaS66S0301000_29.i3);
        Integer numValueOf2 = Integer.valueOf(((C1379280lt5) aLambdaS66S0301000_29.l2).getAdapterPosition());
        C1379050lsi category = ((IMStickerListView) aLambdaS66S0301000_29.l1).getCategory();
        String string = null;
        if (category != null) {
            str = category.LIZIZ;
        } else {
            str = null;
        }
        C1379050lsi category2 = ((IMStickerListView) aLambdaS66S0301000_29.l1).getCategory();
        if (category2 != null) {
            string = Long.valueOf(category2.LIZ).toString();
        }
        function6.invoke(customSticker, numValueOf, numValueOf2, str, string, new ALambdaS554S0200000_29((C1379280lt5) aLambdaS66S0301000_29.l2, (CustomSticker) aLambdaS66S0301000_29.l0, 110));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS66S0301000_29 aLambdaS66S0301000_29) {
        EditStickerPanelMobHelperKt.LJII(((SearchStickerRecyclerViewAdapter) aLambdaS66S0301000_29.l1).b, "search", LiveAudienceAvatarConfig.DEFAULT, "search", ((InfoStickerEffect) aLambdaS66S0301000_29.l0).getId(), true, aLambdaS66S0301000_29.i3, null, null, false);
        if (!NetworkUtils.isNetworkAvailable(((SearchStickerRecyclerViewAdapter.ThirdStickerViewHolder) aLambdaS66S0301000_29.l2).c.getContext())) {
            CreativeStyleToastFactory.LIZJ(((SearchStickerRecyclerViewAdapter.ThirdStickerViewHolder) aLambdaS66S0301000_29.l2).c.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
        } else {
            ((SearchStickerRecyclerViewAdapter.ThirdStickerViewHolder) aLambdaS66S0301000_29.l2).b.setVisibility(0);
            ((SearchStickerRecyclerViewAdapter.ThirdStickerViewHolder) aLambdaS66S0301000_29.l2).b.setProgress(0);
            C1379310lt8 c1379310lt8 = new C1379310lt8();
            InfoStickerEffect infoStickerEffect = (InfoStickerEffect) aLambdaS66S0301000_29.l0;
            c1379310lt8.LIZ = "search";
            c1379310lt8.LIZ(infoStickerEffect.getId());
            C1379300lt7.LJ(c1379310lt8);
            InterfaceC1379250lt2 interfaceC1379250lt2LIZ = ((SearchStickerRecyclerViewAdapter) aLambdaS66S0301000_29.l1).a.LIZ();
            final InfoStickerEffect infoStickerEffect2 = (InfoStickerEffect) aLambdaS66S0301000_29.l0;
            final SearchStickerRecyclerViewAdapter.ThirdStickerViewHolder thirdStickerViewHolder = (SearchStickerRecyclerViewAdapter.ThirdStickerViewHolder) aLambdaS66S0301000_29.l2;
            final SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter = (SearchStickerRecyclerViewAdapter) aLambdaS66S0301000_29.l1;
            final int i = aLambdaS66S0301000_29.i3;
            interfaceC1379250lt2LIZ.xc(new InterfaceC1379040lsh() { // from class: X.0ltm
                @Override // X.InterfaceC1379040lsh
                public final void onProgress(int i2) {
                    thirdStickerViewHolder.b.setProgress(i2);
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(InfoStickerEffect infoStickerEffect3) {
                    InfoStickerEffect response = infoStickerEffect3;
                    Intrinsics.checkNotNullParameter(response, "response");
                    thirdStickerViewHolder.b.setVisibility(4);
                    InterfaceC1379800ltv interfaceC1379800ltv = searchStickerRecyclerViewAdapter.c;
                    if (interfaceC1379800ltv != null) {
                        InfoStickerItem infoStickerItem = new InfoStickerItem();
                        infoStickerItem.setInfoStickerEffect(response);
                        interfaceC1379800ltv.LIZIZ(infoStickerItem);
                    }
                    InterfaceC1379800ltv interfaceC1379800ltv2 = searchStickerRecyclerViewAdapter.c;
                    if (interfaceC1379800ltv2 != null) {
                        StickerMobParams.Companion.getClass();
                        StickerMobParams stickerMobParamsLIZIZ = C1379810ltw.LIZIZ();
                        SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter2 = searchStickerRecyclerViewAdapter;
                        int i2 = i;
                        String creationId = searchStickerRecyclerViewAdapter2.b.getEditContextModel().getCreationId();
                        String str = "";
                        if (creationId == null) {
                            creationId = "";
                        }
                        stickerMobParamsLIZIZ.setCreationId(creationId);
                        stickerMobParamsLIZIZ.setStickerType(LiveAudienceAvatarConfig.DEFAULT);
                        stickerMobParamsLIZIZ.setPropId(response.getSticker().getId());
                        stickerMobParamsLIZIZ.setPanelPosition(i2);
                        String shootWay = searchStickerRecyclerViewAdapter2.b.getEditReportModel().getShootWay();
                        if (shootWay != null) {
                            str = shootWay;
                        }
                        stickerMobParamsLIZIZ.setShootWay(str);
                        stickerMobParamsLIZIZ.setTabName("search");
                        interfaceC1379800ltv2.LIZLLL(response, stickerMobParamsLIZIZ);
                    }
                    searchStickerRecyclerViewAdapter.a.we(true);
                    C1379300lt7.LJFF(infoStickerEffect2.getId());
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(InfoStickerEffect infoStickerEffect3, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    thirdStickerViewHolder.b.setVisibility(4);
                    thirdStickerViewHolder.b.setVisibility(4);
                    CreativeStyleToastFactory.LIZJ(thirdStickerViewHolder.c.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
                    String id = infoStickerEffect2.getId();
                    int i2 = exception.LIZ;
                    String str = exception.LIZIZ;
                    if (str == null) {
                        str = "";
                    }
                    C1379300lt7.LIZ(i2, id, str);
                }
            }, infoStickerEffect2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS66S0301000_29 aLambdaS66S0301000_29) {
        String str;
        String string;
        String str2;
        String url;
        String url2;
        String url3;
        List listSplit$default;
        String str3;
        List listSplit$default2;
        String str4;
        C1379310lt8 c1379310lt8 = new C1379310lt8();
        IMStickerRecyclerViewContainer iMStickerRecyclerViewContainer = (IMStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1;
        CustomSticker customSticker = (CustomSticker) aLambdaS66S0301000_29.l0;
        C1379050lsi category = iMStickerRecyclerViewContainer.getCategory();
        String str5 = "";
        if (category == null || (str = category.LIZIZ) == null) {
            str = "";
        }
        c1379310lt8.LIZ = str;
        c1379310lt8.LIZ(customSticker.getId());
        C1379300lt7.LJ(c1379310lt8);
        IMStickerRecyclerViewContainer iMStickerRecyclerViewContainer2 = (IMStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1;
        InterfaceC1379550ltW interfaceC1379550ltW = iMStickerRecyclerViewContainer2.d;
        C1379050lsi category2 = iMStickerRecyclerViewContainer2.getCategory();
        if (category2 != null && (str4 = category2.LIZIZ) != null) {
            str5 = str4;
        }
        int adapterPosition = ((C1379320lt9) aLambdaS66S0301000_29.l2).getAdapterPosition() - 1;
        String id = ((CustomSticker) aLambdaS66S0301000_29.l0).getId();
        C1379050lsi category3 = ((IMStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1).getCategory();
        String url4 = null;
        if (category3 != null) {
            string = Long.valueOf(category3.LIZ).toString();
        } else {
            string = null;
        }
        EditStickerPanelMobHelperKt.LJII(interfaceC1379550ltW, str5, "custom", "custom", id, false, adapterPosition, string, "custom_add", true);
        if (!NetworkUtils.isNetworkAvailable(((C1379320lt9) aLambdaS66S0301000_29.l2).a.getContext())) {
            CreativeStyleToastFactory.LIZJ(((C1379320lt9) aLambdaS66S0301000_29.l2).a.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
        } else {
            ((C1379320lt9) aLambdaS66S0301000_29.l2).c.setVisibility(0);
            ((C1379320lt9) aLambdaS66S0301000_29.l2).c.setProgress(0);
            final File fileLIZLLL = ((IMStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1).c.LIZLLL().LIZLLL(DraftResourceType.STICKER);
            CustomStickerImageModel sticker = ((CustomSticker) aLambdaS66S0301000_29.l0).getSticker();
            if (sticker == null || (url3 = sticker.getUrl()) == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) url3, new String[]{"?"}, false, 0, 6, (Object) null)) == null || (str3 = (String) CollectionsKt___CollectionsKt.first(listSplit$default)) == null || (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"."}, false, 0, 6, (Object) null)) == null || (str2 = (String) CollectionsKt___CollectionsKt.last(listSplit$default2)) == null) {
                str2 = "png";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append('.');
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            CustomStickerImageModel sticker2 = ((CustomSticker) aLambdaS66S0301000_29.l0).getSticker();
            if (sticker2 != null) {
                url = sticker2.getUrl();
            } else {
                url = null;
            }
            sb2.append(Md5Utils.hexDigest(url));
            sb2.append(strRelease);
            final String strRelease2 = StringBuilderCache.release(sb2);
            InterfaceC1379660lth interfaceC1379660lth = ((IMStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1).c;
            CustomStickerImageModel sticker3 = ((CustomSticker) aLambdaS66S0301000_29.l0).getSticker();
            if (sticker3 != null) {
                url2 = sticker3.getUrl();
            } else {
                url2 = null;
            }
            interfaceC1379660lth.LIZJ(url2);
            DownloadTask downloadTaskWith = BaseDownloader.with(((C1379320lt9) aLambdaS66S0301000_29.l2).a.getContext());
            CustomStickerImageModel sticker4 = ((CustomSticker) aLambdaS66S0301000_29.l0).getSticker();
            if (sticker4 != null) {
                url4 = sticker4.getUrl();
            }
            downloadTaskWith.url(url4);
            downloadTaskWith.ignoreDataVerify(true);
            downloadTaskWith.savePath(fileLIZLLL.getAbsolutePath());
            downloadTaskWith.monitorScene("sticker_resource_1");
            downloadTaskWith.name(strRelease2);
            final CustomSticker customSticker2 = (CustomSticker) aLambdaS66S0301000_29.l0;
            final IMStickerRecyclerViewContainer iMStickerRecyclerViewContainer3 = (IMStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1;
            final C1379320lt9 c1379320lt9 = (C1379320lt9) aLambdaS66S0301000_29.l2;
            final int i = aLambdaS66S0301000_29.i3;
            downloadTaskWith.subThreadListener(new AbstractC431950Gpy() { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.ui.IMStickerRecyclerViewContainer$IMStickerViewHolder$bindCustomSticker$1$task$1
                @Override // X.AbstractC431950Gpy, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onProgress(DownloadInfo downloadInfo) {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS554S0200000_29(c1379320lt9, downloadInfo, 129));
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    String url5;
                    String url6;
                    String string2;
                    String string3;
                    String url7;
                    String string4;
                    C1379300lt7.LJFF(customSticker2.getId());
                    File file = new File(fileLIZLLL, strRelease2);
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file.getAbsolutePath(), options);
                    CustomStickerImageModel sticker5 = customSticker2.getSticker();
                    if (sticker5 != null) {
                        sticker5.setWidth(options.outWidth);
                    }
                    CustomStickerImageModel sticker6 = customSticker2.getSticker();
                    if (sticker6 != null) {
                        sticker6.setHeight(options.outHeight);
                    }
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS9S0501000_29(c1379320lt9, iMStickerRecyclerViewContainer3, downloadInfo, customSticker2, file, i, 1));
                    InfoStickerItem infoStickerItem = new InfoStickerItem();
                    CustomSticker customSticker3 = customSticker2;
                    infoStickerItem.setEffectId(customSticker3.getId());
                    CustomStickerImageModel sticker7 = customSticker3.getSticker();
                    if (sticker7 == null || (url5 = sticker7.getUrl()) == null) {
                        url5 = "";
                    }
                    infoStickerItem.setIconUrl(url5);
                    infoStickerItem.setName(customSticker3.getAuthorName());
                    infoStickerItem.setIMSticker(true);
                    InfoStickerEffect infoStickerEffect = new InfoStickerEffect();
                    String id2 = customSticker3.getId();
                    String title = customSticker3.getTitle();
                    CustomStickerImageModel thumbnail = customSticker3.getThumbnail();
                    String string5 = null;
                    if (thumbnail != null) {
                        url6 = thumbnail.getUrl();
                    } else {
                        url6 = null;
                    }
                    CustomStickerImageModel thumbnail2 = customSticker3.getThumbnail();
                    if (thumbnail2 != null) {
                        string2 = Integer.valueOf(thumbnail2.getWidth()).toString();
                    } else {
                        string2 = null;
                    }
                    CustomStickerImageModel thumbnail3 = customSticker3.getThumbnail();
                    if (thumbnail3 != null) {
                        string3 = Integer.valueOf(thumbnail3.getHeight()).toString();
                    } else {
                        string3 = null;
                    }
                    ProviderEffect.StickerBean stickerBean = new ProviderEffect.StickerBean(url6, string2, string3, null);
                    CustomStickerImageModel sticker8 = customSticker3.getSticker();
                    if (sticker8 != null) {
                        url7 = sticker8.getUrl();
                    } else {
                        url7 = null;
                    }
                    CustomStickerImageModel sticker9 = customSticker3.getSticker();
                    if (sticker9 != null) {
                        string4 = Integer.valueOf(sticker9.getWidth()).toString();
                    } else {
                        string4 = null;
                    }
                    CustomStickerImageModel sticker10 = customSticker3.getSticker();
                    if (sticker10 != null) {
                        string5 = Integer.valueOf(sticker10.getHeight()).toString();
                    }
                    infoStickerEffect.setSticker(new ProviderEffect(id2, title, null, stickerBean, new ProviderEffect.StickerBean(url7, string4, string5, null), null, null, null, null));
                    infoStickerItem.setInfoStickerEffect(infoStickerEffect);
                    iMStickerRecyclerViewContainer3.getStickerClickListener().LIZIZ(infoStickerItem);
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    C1379300lt7.LIZIZ(customSticker2.getId());
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS860S0100000_29(c1379320lt9, 1221));
                }
            });
            downloadTaskWith.download();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS66S0301000_29 aLambdaS66S0301000_29) {
        String str;
        String url;
        String url2;
        List listSplit$default;
        C1379310lt8 c1379310lt8 = new C1379310lt8();
        CustomSticker customSticker = (CustomSticker) aLambdaS66S0301000_29.l0;
        c1379310lt8.LIZ = "我的";
        c1379310lt8.LIZ(customSticker.getId());
        C1379300lt7.LJ(c1379310lt8);
        EditStickerPanelMobHelperKt.LJII(((MyStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1).c, "我的", "custom", "custom", ((CustomSticker) aLambdaS66S0301000_29.l0).getId(), false, ((C1379610ltc) aLambdaS66S0301000_29.l2).getAdapterPosition() - 1, "我的", "custom_add", ((CustomSticker) aLambdaS66S0301000_29.l0).isIM());
        if (!NetworkUtils.isNetworkAvailable(((C1379610ltc) aLambdaS66S0301000_29.l2).a.getContext())) {
            CreativeStyleToastFactory.LIZJ(((C1379610ltc) aLambdaS66S0301000_29.l2).a.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
        } else {
            ((C1379610ltc) aLambdaS66S0301000_29.l2).c.setVisibility(0);
            ((C1379610ltc) aLambdaS66S0301000_29.l2).c.setProgress(0);
            final File fileLIZLLL = ((MyStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1).b.LIZLLL().LIZLLL(DraftResourceType.STICKER);
            CustomStickerImageModel sticker = ((CustomSticker) aLambdaS66S0301000_29.l0).getSticker();
            if (sticker == null || (url2 = sticker.getUrl()) == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) url2, new String[]{"="}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt___CollectionsKt.last(listSplit$default)) == null) {
                str = ".png";
            }
            StringBuilder sb = StringBuilderCache.get();
            CustomStickerImageModel sticker2 = ((CustomSticker) aLambdaS66S0301000_29.l0).getSticker();
            String url3 = null;
            if (sticker2 != null) {
                url = sticker2.getUrl();
            } else {
                url = null;
            }
            sb.append(Md5Utils.hexDigest(url));
            sb.append(str);
            final String strRelease = StringBuilderCache.release(sb);
            DownloadTask downloadTaskWith = BaseDownloader.with(((C1379610ltc) aLambdaS66S0301000_29.l2).a.getContext());
            CustomStickerImageModel sticker3 = ((CustomSticker) aLambdaS66S0301000_29.l0).getSticker();
            if (sticker3 != null) {
                url3 = sticker3.getUrl();
            }
            downloadTaskWith.url(url3);
            downloadTaskWith.ignoreDataVerify(true);
            downloadTaskWith.savePath(fileLIZLLL.getAbsolutePath());
            downloadTaskWith.monitorScene("sticker_resource_1");
            downloadTaskWith.name(strRelease);
            final CustomSticker customSticker2 = (CustomSticker) aLambdaS66S0301000_29.l0;
            final C1379610ltc c1379610ltc = (C1379610ltc) aLambdaS66S0301000_29.l2;
            final MyStickerRecyclerViewContainer myStickerRecyclerViewContainer = (MyStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1;
            final int i = aLambdaS66S0301000_29.i3;
            downloadTaskWith.subThreadListener(new AbstractC431950Gpy() { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer$CustomStickerViewHolder$bindCustomSticker$2$task$1
                @Override // X.AbstractC431950Gpy, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onProgress(DownloadInfo downloadInfo) {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS554S0200000_29(c1379610ltc, downloadInfo, 132));
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    C1379300lt7.LJFF(customSticker2.getId());
                    File file = new File(fileLIZLLL, strRelease);
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file.getAbsolutePath(), options);
                    CustomStickerImageModel sticker4 = customSticker2.getSticker();
                    if (sticker4 != null) {
                        sticker4.setWidth(options.outWidth);
                    }
                    CustomStickerImageModel sticker5 = customSticker2.getSticker();
                    if (sticker5 != null) {
                        sticker5.setHeight(options.outHeight);
                    }
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS23S0401000_29(c1379610ltc, myStickerRecyclerViewContainer, customSticker2, file, i, 0));
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    C1379300lt7.LIZIZ(customSticker2.getId());
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS860S0100000_29(c1379610ltc, 1226));
                }
            });
            downloadTaskWith.download();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS66S0301000_29 aLambdaS66S0301000_29) {
        String str;
        String url;
        String url2;
        List listSplit$default;
        C1379310lt8 c1379310lt8 = new C1379310lt8();
        CustomSticker customSticker = (CustomSticker) aLambdaS66S0301000_29.l0;
        c1379310lt8.LIZ = "我的";
        c1379310lt8.LIZ(customSticker.getId());
        C1379300lt7.LJ(c1379310lt8);
        EditStickerPanelMobHelperKt.LJII(((MyStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1).c, "我的", "custom", "custom", ((CustomSticker) aLambdaS66S0301000_29.l0).getId(), false, ((C1379620ltd) aLambdaS66S0301000_29.l2).getAdapterPosition() - 1, "我的", "custom_add", ((CustomSticker) aLambdaS66S0301000_29.l0).isIM());
        if (!NetworkUtils.isNetworkAvailable(((C1379620ltd) aLambdaS66S0301000_29.l2).a.getContext())) {
            CreativeStyleToastFactory.LIZJ(((C1379620ltd) aLambdaS66S0301000_29.l2).a.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
        } else {
            ((C1379620ltd) aLambdaS66S0301000_29.l2).c.setVisibility(0);
            ((C1379620ltd) aLambdaS66S0301000_29.l2).c.setProgress(0);
            final File fileLIZLLL = ((MyStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1).b.LIZLLL().LIZLLL(DraftResourceType.STICKER);
            CustomStickerImageModel sticker = ((CustomSticker) aLambdaS66S0301000_29.l0).getSticker();
            if (sticker == null || (url2 = sticker.getUrl()) == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) url2, new String[]{"="}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt___CollectionsKt.last(listSplit$default)) == null) {
                str = ".png";
            }
            StringBuilder sb = StringBuilderCache.get();
            CustomStickerImageModel sticker2 = ((CustomSticker) aLambdaS66S0301000_29.l0).getSticker();
            String url3 = null;
            if (sticker2 != null) {
                url = sticker2.getUrl();
            } else {
                url = null;
            }
            sb.append(Md5Utils.hexDigest(url));
            sb.append(str);
            final String strRelease = StringBuilderCache.release(sb);
            DownloadTask downloadTaskWith = BaseDownloader.with(((C1379620ltd) aLambdaS66S0301000_29.l2).a.getContext());
            CustomStickerImageModel sticker3 = ((CustomSticker) aLambdaS66S0301000_29.l0).getSticker();
            if (sticker3 != null) {
                url3 = sticker3.getUrl();
            }
            downloadTaskWith.url(url3);
            downloadTaskWith.ignoreDataVerify(true);
            downloadTaskWith.savePath(fileLIZLLL.getAbsolutePath());
            downloadTaskWith.monitorScene("sticker_resource_1");
            downloadTaskWith.name(strRelease);
            final CustomSticker customSticker2 = (CustomSticker) aLambdaS66S0301000_29.l0;
            final MyStickerRecyclerViewContainer myStickerRecyclerViewContainer = (MyStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1;
            final C1379620ltd c1379620ltd = (C1379620ltd) aLambdaS66S0301000_29.l2;
            final int i = aLambdaS66S0301000_29.i3;
            downloadTaskWith.subThreadListener(new AbstractC431950Gpy() { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer$IMStickerViewHolder$bindCustomSticker$1$task$1
                @Override // X.AbstractC431950Gpy, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onProgress(DownloadInfo downloadInfo) {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS554S0200000_29(c1379620ltd, downloadInfo, 133));
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    String url4;
                    String url5;
                    String string;
                    String string2;
                    String url6;
                    String string3;
                    C1379300lt7.LJFF(customSticker2.getId());
                    File file = new File(fileLIZLLL, strRelease);
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file.getAbsolutePath(), options);
                    CustomStickerImageModel sticker4 = customSticker2.getSticker();
                    if (sticker4 != null) {
                        sticker4.setWidth(options.outWidth);
                    }
                    CustomStickerImageModel sticker5 = customSticker2.getSticker();
                    if (sticker5 != null) {
                        sticker5.setHeight(options.outHeight);
                    }
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS23S0401000_29(c1379620ltd, myStickerRecyclerViewContainer, customSticker2, file, i, 1));
                    InfoStickerItem infoStickerItem = new InfoStickerItem();
                    CustomSticker customSticker3 = customSticker2;
                    infoStickerItem.setEffectId(customSticker3.getId());
                    CustomStickerImageModel sticker6 = customSticker3.getSticker();
                    if (sticker6 == null || (url4 = sticker6.getUrl()) == null) {
                        url4 = "";
                    }
                    infoStickerItem.setIconUrl(url4);
                    infoStickerItem.setIMSticker(true);
                    InfoStickerEffect infoStickerEffect = new InfoStickerEffect();
                    String id = customSticker3.getId();
                    String title = customSticker3.getTitle();
                    CustomStickerImageModel thumbnail = customSticker3.getThumbnail();
                    String string4 = null;
                    if (thumbnail != null) {
                        url5 = thumbnail.getUrl();
                    } else {
                        url5 = null;
                    }
                    CustomStickerImageModel thumbnail2 = customSticker3.getThumbnail();
                    if (thumbnail2 != null) {
                        string = Integer.valueOf(thumbnail2.getWidth()).toString();
                    } else {
                        string = null;
                    }
                    CustomStickerImageModel thumbnail3 = customSticker3.getThumbnail();
                    if (thumbnail3 != null) {
                        string2 = Integer.valueOf(thumbnail3.getHeight()).toString();
                    } else {
                        string2 = null;
                    }
                    ProviderEffect.StickerBean stickerBean = new ProviderEffect.StickerBean(url5, string, string2, null);
                    CustomStickerImageModel sticker7 = customSticker3.getSticker();
                    if (sticker7 != null) {
                        url6 = sticker7.getUrl();
                    } else {
                        url6 = null;
                    }
                    CustomStickerImageModel sticker8 = customSticker3.getSticker();
                    if (sticker8 != null) {
                        string3 = Integer.valueOf(sticker8.getWidth()).toString();
                    } else {
                        string3 = null;
                    }
                    CustomStickerImageModel sticker9 = customSticker3.getSticker();
                    if (sticker9 != null) {
                        string4 = Integer.valueOf(sticker9.getHeight()).toString();
                    }
                    infoStickerEffect.setSticker(new ProviderEffect(id, title, null, stickerBean, new ProviderEffect.StickerBean(url6, string3, string4, null), null, null, null, null));
                    infoStickerItem.setInfoStickerEffect(infoStickerEffect);
                    myStickerRecyclerViewContainer.getStickerClickListener().LIZIZ(infoStickerItem);
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    C1379300lt7.LIZIZ(customSticker2.getId());
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS860S0100000_29(c1379620ltd, 1227));
                }
            });
            downloadTaskWith.download();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS66S0301000_29 aLambdaS66S0301000_29) throws NumberFormatException {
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
        C1379310lt8 c1379310lt8 = new C1379310lt8();
        InfoStickerItem infoStickerItem = (InfoStickerItem) aLambdaS66S0301000_29.l0;
        c1379310lt8.LIZ = "我的";
        c1379310lt8.LIZ(infoStickerItem.getEffectId());
        C1379300lt7.LJ(c1379310lt8);
        EditStickerPanelMobHelperKt.LJII(((MyStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1).c, "我的", LiveAudienceAvatarConfig.DEFAULT, "other", ((InfoStickerItem) aLambdaS66S0301000_29.l0).getEffectId(), false, aLambdaS66S0301000_29.i3, "我的", "recent_use", ((InfoStickerItem) aLambdaS66S0301000_29.l0).isIMSticker());
        if (!NetworkUtils.isNetworkAvailable(((C1379600ltb) aLambdaS66S0301000_29.l2).a.getContext())) {
            CreativeStyleToastFactory.LIZJ(((C1379600ltb) aLambdaS66S0301000_29.l2).a.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
        } else {
            int i2 = 0;
            ((C1379600ltb) aLambdaS66S0301000_29.l2).c.setVisibility(0);
            ((C1379600ltb) aLambdaS66S0301000_29.l2).c.setProgress(0);
            C1380810lvY.LIZ(new ALambdaS913S0100000_29((C1379600ltb) aLambdaS66S0301000_29.l2, 1172), AFLambdaS327S0000000_29.get$arr$(760));
            ToolsLogUtil.d(C418520GMl.LIZIZ, "MyStickerRecyclerViewContainer.kt, bindLokiSticker, sticker load, 我的面板");
            if (((InfoStickerItem) aLambdaS66S0301000_29.l0).isIMSticker()) {
                final CustomSticker customSticker = new CustomSticker();
                InfoStickerItem infoStickerItem2 = (InfoStickerItem) aLambdaS66S0301000_29.l0;
                customSticker.setId(infoStickerItem2.getEffectId());
                customSticker.setExtra("IM");
                customSticker.setAuthorName(infoStickerItem2.getName());
                CustomStickerImageModel customStickerImageModel = new CustomStickerImageModel();
                InfoStickerEffect infoStickerEffect = infoStickerItem2.getInfoStickerEffect();
                if (infoStickerEffect == null || (sticker3 = infoStickerEffect.getSticker()) == null || (sticker_info3 = sticker3.getSticker_info()) == null || (url = sticker_info3.getUrl()) == null) {
                    url = "";
                }
                customStickerImageModel.setUrl(url);
                InfoStickerEffect infoStickerEffect2 = infoStickerItem2.getInfoStickerEffect();
                if (infoStickerEffect2 != null && (sticker2 = infoStickerEffect2.getSticker()) != null && (sticker_info2 = sticker2.getSticker_info()) != null && (width = sticker_info2.getWidth()) != null) {
                    i = Integer.parseInt(width);
                } else {
                    i = 0;
                }
                customStickerImageModel.setWidth(i);
                InfoStickerEffect infoStickerEffect3 = infoStickerItem2.getInfoStickerEffect();
                if (infoStickerEffect3 != null && (sticker = infoStickerEffect3.getSticker()) != null && (sticker_info = sticker.getSticker_info()) != null && (height = sticker_info.getHeight()) != null) {
                    i2 = Integer.parseInt(height);
                }
                customStickerImageModel.setHeight(i2);
                customSticker.setSticker(customStickerImageModel);
                final File fileLIZLLL = ((MyStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1).b.LIZLLL().LIZLLL(DraftResourceType.STICKER);
                CustomStickerImageModel sticker4 = customSticker.getSticker();
                if (sticker4 == null || (url3 = sticker4.getUrl()) == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) url3, new String[]{"?"}, false, 0, 6, (Object) null)) == null || (str2 = (String) CollectionsKt___CollectionsKt.first(listSplit$default)) == null || (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"."}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt___CollectionsKt.last(listSplit$default2)) == null) {
                    str = "png";
                }
                String strConcat = ".".concat(str);
                new StringBuilder();
                CustomStickerImageModel sticker5 = customSticker.getSticker();
                String url4 = null;
                if (sticker5 != null) {
                    url2 = sticker5.getUrl();
                } else {
                    url2 = null;
                }
                final String strC = O.C(Md5Utils.hexDigest(url2), strConcat);
                DownloadTask downloadTaskWith = BaseDownloader.with(((C1379600ltb) aLambdaS66S0301000_29.l2).a.getContext());
                CustomStickerImageModel sticker6 = customSticker.getSticker();
                if (sticker6 != null) {
                    url4 = sticker6.getUrl();
                }
                downloadTaskWith.url(url4);
                downloadTaskWith.ignoreDataVerify(true);
                downloadTaskWith.savePath(fileLIZLLL.getAbsolutePath());
                downloadTaskWith.monitorScene("sticker_resource_1");
                downloadTaskWith.name(strC);
                final C1379600ltb c1379600ltb = (C1379600ltb) aLambdaS66S0301000_29.l2;
                final MyStickerRecyclerViewContainer myStickerRecyclerViewContainer = (MyStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1;
                final InfoStickerItem infoStickerItem3 = (InfoStickerItem) aLambdaS66S0301000_29.l0;
                final int i3 = aLambdaS66S0301000_29.i3;
                downloadTaskWith.subThreadListener(new AbstractC431950Gpy() { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer$LruStickerViewHolder$bindLokiSticker$1$task$1
                    @Override // X.AbstractC431950Gpy, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onProgress(DownloadInfo downloadInfo) {
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS554S0200000_29(c1379600ltb, downloadInfo, 134));
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        C1379300lt7.LJFF(customSticker.getId());
                        File file = new File(fileLIZLLL, strC);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file.getAbsolutePath(), options);
                        CustomStickerImageModel sticker7 = customSticker.getSticker();
                        if (sticker7 != null) {
                            sticker7.setWidth(options.outWidth);
                        }
                        CustomStickerImageModel sticker8 = customSticker.getSticker();
                        if (sticker8 != null) {
                            sticker8.setHeight(options.outHeight);
                        }
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS9S0501000_29(c1379600ltb, myStickerRecyclerViewContainer, customSticker, file, infoStickerItem3, i3, 3));
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                        C1379300lt7.LIZIZ(customSticker.getId());
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS860S0100000_29(c1379600ltb, 1228));
                    }
                });
                downloadTaskWith.download();
            } else {
                InterfaceC1379250lt2 interfaceC1379250lt2 = ((MyStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1).a;
                String effectId = ((InfoStickerItem) aLambdaS66S0301000_29.l0).getEffectId();
                final C1379600ltb c1379600ltb2 = (C1379600ltb) aLambdaS66S0301000_29.l2;
                final MyStickerRecyclerViewContainer myStickerRecyclerViewContainer2 = (MyStickerRecyclerViewContainer) aLambdaS66S0301000_29.l1;
                final InfoStickerItem infoStickerItem4 = (InfoStickerItem) aLambdaS66S0301000_29.l0;
                final int i4 = aLambdaS66S0301000_29.i3;
                interfaceC1379250lt2.li(effectId, new IFetchEffectListener() { // from class: X.0ltl
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect) {
                        String designer_nickname;
                        Effect loki_effect;
                        Effect effect2 = effect;
                        c1379600ltb2.c.setProgress(100);
                        c1379600ltb2.c.setVisibility(4);
                        if (effect2 != null) {
                            InfoStickerItem infoStickerItem5 = infoStickerItem4;
                            MyStickerRecyclerViewContainer myStickerRecyclerViewContainer3 = myStickerRecyclerViewContainer2;
                            int i5 = i4;
                            String designer_nickname2 = effect2.getDesigner_nickname();
                            if (designer_nickname2 == null || designer_nickname2.length() == 0) {
                                InfoStickerEffect infoStickerEffect4 = infoStickerItem5.getInfoStickerEffect();
                                if (infoStickerEffect4 != null && (loki_effect = infoStickerEffect4.getLoki_effect()) != null) {
                                    designer_nickname = loki_effect.getDesigner_nickname();
                                } else {
                                    designer_nickname = null;
                                }
                                effect2.setDesigner_nickname(designer_nickname);
                            }
                            InterfaceC1379660lth interfaceC1379660lth = myStickerRecyclerViewContainer3.b;
                            StickerMobParams.Companion.getClass();
                            StickerMobParams stickerMobParamsLIZ = C1379810ltw.LIZ(false);
                            String creationId = myStickerRecyclerViewContainer3.c.getEditContextModel().getCreationId();
                            String str3 = "";
                            if (creationId == null) {
                                creationId = "";
                            }
                            stickerMobParamsLIZ.setCreationId(creationId);
                            stickerMobParamsLIZ.setStickerType("recent_use");
                            stickerMobParamsLIZ.setTabId("我的");
                            stickerMobParamsLIZ.setPropId(infoStickerItem5.getEffectId());
                            stickerMobParamsLIZ.setPanelPosition(i5);
                            String shootWay = myStickerRecyclerViewContainer3.c.getEditReportModel().getShootWay();
                            if (shootWay != null) {
                                str3 = shootWay;
                            }
                            stickerMobParamsLIZ.setShootWay(str3);
                            stickerMobParamsLIZ.setContentType(myStickerRecyclerViewContainer3.c.getContentType());
                            stickerMobParamsLIZ.setContentSource(myStickerRecyclerViewContainer3.c.getContentSource());
                            stickerMobParamsLIZ.setMultiContent(myStickerRecyclerViewContainer3.c.LIZ());
                            interfaceC1379660lth.LIZIZ(effect2, stickerMobParamsLIZ);
                        }
                        myStickerRecyclerViewContainer2.b.we(true);
                        C1379300lt7.LJFF(infoStickerItem4.getEffectId());
                        myStickerRecyclerViewContainer2.getStickerClickListener().LIZIZ(infoStickerItem4);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect, com.ss.android.ugc.effectmanager.common.task.ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        c1379600ltb2.c.setVisibility(4);
                        CreativeStyleToastFactory.LIZJ(c1379600ltb2.a.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
                        String effectId2 = infoStickerItem4.getEffectId();
                        int errorCode = e.getErrorCode();
                        String msg = e.getMsg();
                        if (msg == null) {
                            msg = "";
                        }
                        C1379300lt7.LIZ(errorCode, effectId2, msg);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0301000_29(MyStickerListView myStickerListView, CustomSticker customSticker, int i, C1380440lux c1380440lux, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = myStickerListView;
        this.l0 = customSticker;
        this.i3 = i;
        this.l2 = c1380440lux;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0301000_29(MyStickerListView myStickerListView, C1380230luc c1380230luc, int i, C1380400lut c1380400lut, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = myStickerListView;
        this.l0 = c1380230luc;
        this.i3 = i;
        this.l2 = c1380400lut;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0301000_29(MyStickerListView myStickerListView, CustomSticker customSticker, int i, C1380450luy c1380450luy, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = myStickerListView;
        this.l0 = customSticker;
        this.i3 = i;
        this.l2 = c1380450luy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0301000_29(IMStickerListView iMStickerListView, CustomSticker customSticker, int i, C1379280lt5 c1379280lt5, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = iMStickerListView;
        this.l0 = customSticker;
        this.i3 = i;
        this.l2 = c1379280lt5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0301000_29(SearchStickerListAdapter searchStickerListAdapter, C1380200luZ c1380200luZ, int i, SearchStickerListAdapter.ThirdStickerViewHolder thirdStickerViewHolder, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = searchStickerListAdapter;
        this.l0 = c1380200luZ;
        this.i3 = i;
        this.l2 = thirdStickerViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0301000_29(MyStickerRecyclerViewContainer myStickerRecyclerViewContainer, C1379610ltc c1379610ltc, CustomSticker customSticker, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = myStickerRecyclerViewContainer;
        this.l2 = c1379610ltc;
        this.l0 = customSticker;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0301000_29(MyStickerRecyclerViewContainer myStickerRecyclerViewContainer, C1379620ltd c1379620ltd, CustomSticker customSticker, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = myStickerRecyclerViewContainer;
        this.l2 = c1379620ltd;
        this.l0 = customSticker;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0301000_29(IMStickerRecyclerViewContainer iMStickerRecyclerViewContainer, C1379320lt9 c1379320lt9, CustomSticker customSticker, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = iMStickerRecyclerViewContainer;
        this.l2 = c1379320lt9;
        this.l0 = customSticker;
        this.i3 = i;
    }
}
