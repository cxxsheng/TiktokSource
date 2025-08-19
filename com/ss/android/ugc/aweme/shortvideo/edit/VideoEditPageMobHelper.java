package com.ss.android.ugc.aweme.shortvideo.edit;

import X.C0GYL;
import X.C0S82;
import X.C0SFV;
import X.C0SX1;
import X.C0T4C;
import X.C0T5S;
import X.C0T61;
import X.C0T70;
import X.C0TRM;
import X.C1289670jYY;
import X.C1371380lgL;
import X.C2237981Cbp;
import X.C2268221DjV;
import X.C524340Kab;
import X.C677710QbO;
import X.C701330RWe;
import X.C704590Rde;
import X.C711530Roq;
import X.C733610SjM;
import X.C759160TjT;
import X.InterfaceC714950RuM;
import X.InterfaceC716300RwX;
import X.InterfaceC716520Rwt;
import X.InterfaceC737870SqE;
import X.InterfaceC738050SqW;
import X.InterfaceC744940T3x;
import Y.AConsumerS104S0100000_17;
import Y.AFunctionS450S0100000_17;
import android.content.Intent;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.common.base.Optional;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.beauty.BeautyInfoBuriedPoint;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyBuriedInfo;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.manager.VEImageBufferManager;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.utils.InfiniMobUtils;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.vesdk.VEUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.creative.SearchParams;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import com.ss.ugc.aweme.poi.POIModel;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS114S0101000_9;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.ALambdaS12S1210000_17;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS15S1001000_17;
import kotlin.jvm.internal.ALambdaS15S1101000_9;
import kotlin.jvm.internal.ALambdaS15S1110000_17;
import kotlin.jvm.internal.ALambdaS19S2200000_16;
import kotlin.jvm.internal.ALambdaS1S1120000_17;
import kotlin.jvm.internal.ALambdaS33S2100000_9;
import kotlin.jvm.internal.ALambdaS37S2100000_16;
import kotlin.jvm.internal.ALambdaS38S0100100_9;
import kotlin.jvm.internal.ALambdaS38S2100000_17;
import kotlin.jvm.internal.ALambdaS3S1102000_9;
import kotlin.jvm.internal.ALambdaS48S1300000_16;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS49S1300000_17;
import kotlin.jvm.internal.ALambdaS4S0112000_16;
import kotlin.jvm.internal.ALambdaS4S1111000_17;
import kotlin.jvm.internal.ALambdaS4S2101000_9;
import kotlin.jvm.internal.ALambdaS7S0220000_17;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.ALambdaS88S0110000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS8S0120000_17;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.ALambdaS9S0101100_9;
import kotlin.jvm.internal.ALambdaS9S2300000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class VideoEditPageMobHelper {
    public static InterfaceC744940T3x LIZ;

    public static final String LJIIJJI(int i, int i2) {
        if (i != 0) {
            if (i == 1) {
                if (i2 == 0) {
                    return "single_video";
                }
            } else if (i != 0) {
                if (i > 1) {
                    if (i2 == 0) {
                        return UGCMonitor.TYPE_VIDEO;
                    }
                } else if (i < 1) {
                    return "";
                }
            }
            return i2 >= 1 ? "mix" : "";
        }
        if (i2 == 1) {
            return "single_photo";
        }
        return i2 > 1 ? UGCMonitor.TYPE_PHOTO : "";
    }

    /* JADX WARN: Can't wrap try/catch for region: R(271:0|2|(1:4)(1:77)|5|(1:7)(1:76)|8|(1:10)(1:75)|11|(1:13)(1:74)|14|(1:16)(1:73)|17|(1:19)(1:72)|20|(1:22)(2:42|(5:(1:59)(1:71)|60|(1:70)(1:66)|67|(1:69))(2:50|(1:57)(1:56)))|23|(1:27)|28|(1:41)(1:32)|33|(1:35)(1:40)|36|(2:39|37)|1013|78|(2:80|(1:82))(1:94)|83|(1:85)|86|(2:88|(19:90|(2:93|91)|1014|95|(2:98|96)|1015|99|(2:102|100)|1016|103|(2:106|104)|1017|107|(2:110|108)|1018|111|(2:114|112)|1019|122))(4:115|(1:117)(1:121)|118|(1:120))|123|(1:127)|128|(1:132)|133|(1:343)(1:137)|138|(4:140|(1:142)(1:342)|143|(3:145|(1:147)(1:341)|148))|149|(1:151)|152|(1:154)(1:340)|155|(8:157|(1:159)(2:327|(2:329|(3:330|(1:332)|333)))|160|(1:162)(3:336|(1:338)|339)|163|(1:165)(2:318|(2:320|(3:321|(1:323)|324)))|166|(1:168)(1:339))(0)|169|(1:171)(1:317)|172|(1:174)(1:316)|175|(1:181)|182|(3:184|(1:186)(1:315)|187)|188|(1:190)(1:314)|191|(3:193|(1:195)(1:313)|196)|197|(1:199)|200|(1:312)(1:204)|205|(7:207|(1:209)(1:311)|210|(1:212)(1:310)|213|(1:215)|216)|217|(1:309)(1:221)|222|(4:228|(1:230)(1:308)|231|(4:233|(1:235)(1:307)|236|(1:240)))|241|(1:243)(1:306)|244|(3:246|(1:248)|249)|250|(7:256|(1:260)|261|(1:265)|266|(1:270)|271)|272|(1:278)|279|(1:285)|286|(1:292)|293|(4:295|(3:297|(4:300|(1:1023)(5:1021|302|(1:304)|305|1024)|1022|298)|1020)|344|(1:346))|347|(2:703|(1:708)(1:707))(1:351)|352|(1:354)|355|(1:357)|358|(1:360)(1:702)|361|(3:363|(1:365)(1:701)|366)|367|(1:371)|372|(1:374)|375|(1:377)|378|(5:380|(1:382)|383|(1:385)(1:700)|386)|387|(1:389)|390|(1:392)(2:694|(1:696)(170:697|(0)|394|(1:693)(1:398)|399|(1:401)|402|(5:404|(1:406)(1:689)|407|(1:409)(1:688)|410)|411|(1:413)|414|(1:416)|417|(1:419)(1:687)|420|(5:424|(1:686)(1:430)|431|(1:433)(1:685)|434)|435|(4:437|(1:441)|442|(3:444|(1:446)|447))|448|(1:450)|451|(1:455)|456|(7:458|(1:460)|461|(1:463)|464|(1:466)(2:679|(1:681)(2:682|(1:684)(2:1007|1008)))|467)|468|(15:470|(1:472)(1:678)|473|(1:475)(1:677)|476|(1:478)(1:676)|479|(1:675)(1:483)|484|(1:674)(1:488)|489|(1:491)(1:673)|492|(1:494)(1:672)|495)|496|(7:498|(1:500)(1:671)|501|(1:503)(1:670)|504|(1:506)(1:669)|507)|508|(6:513|(1:515)|516|(1:668)(1:520)|521|(1:523))|524|(1:526)|527|(2:529|(2:531|(2:667|539)(5:533|(1:535)(1:666)|536|(1:538)(0)|539))(0))|540|(1:552)|553|(1:555)|556|(1:558)|559|(1:561)|562|(1:564)|565|(3:567|(1:569)|570)|571|(1:573)|574|(1:576)(2:663|(1:665))|577|(1:579)(1:662)|580|(4:582|(1:584)|585|(1:587))(1:661)|588|(1:590)|591|(4:593|(1:597)|598|(1:600))|601|(1:603)|604|(2:606|(1:608))|609|(1:611)|612|(1:614)(1:660)|615|(1:658)(1:623)|624|(7:628|(1:630)|631|(1:633)(1:657)|634|(1:640)|641)|642|(1:644)|645|(3:647|(1:649)(1:656)|650)|651|(1:653)(1:655)|654|1009|709|(1:720)(3:717|(3:719|1011|721)|722)|723|728|(2:820|(1:826)(1:825))(6:740|(1:742)(1:819)|743|(1:745)(1:818)|746|(1:748)(0))|749|(1:817)(1:753)|(1:755)(1:816)|756|(1:758)(1:815)|759|(1:761)|762|(1:764)|765|(2:767|(1:769))|770|(1:772)|773|(1:777)|778|(1:782)|783|(1:787)|788|(1:814)(1:792)|793|(1:797)|798|(1:800)|801|(1:803)|804|(1:806)(2:811|(1:813))|807|(2:810|808)|1025|827|(3:831|(1:835)|836)|837|(1:843)|844|(1:955)|848|(1:852)|853|(1:857)|858|(1:862)|863|(1:865)(1:954)|866|(1:953)(1:870)|871|(1:952)(1:875)|876|(5:886|(1:951)(1:892)|893|(1:950)(1:899)|900)|901|(1:949)(1:905)|906|(1:948)(1:910)|911|(1:947)(1:915)|916|(1:918)(1:946)|919|(1:921)(1:945)|922|(1:924)(1:944)|925|(1:931)|932|(3:940|(2:943|941)|1026)|956|(3:966|(2:969|967)|1027)|970|(2:973|971)|1028|974|(3:978|(2:981|979)|1029)|982|(1:987)|988|(3:990|(2:993|991)|1030)|994|(1:998)|999|(1:1001)|1002|(1:1004)|1005|1006))|393|394|(2:396|693)(2:690|693)|399|(0)|402|(0)|411|(0)|414|(0)|417|(0)(0)|420|(3:422|424|(5:426|686|431|(0)(0)|434)(0))|435|(0)|448|(0)|451|(2:453|455)|456|(0)|468|(0)|496|(0)|508|(4:513|(0)|516|(4:518|668|521|(0))(0))|524|(0)|527|(0)|540|(6:542|544|546|548|550|552)|553|(0)|556|(0)|559|(0)|562|(0)|565|(0)|571|(0)|574|(0)(0)|577|(0)(0)|580|(0)(0)|588|(0)|591|(0)|601|(0)|604|(0)|609|(0)|612|(0)(0)|615|(2:617|659)(1:659)|624|(7:626|628|(0)|631|(0)(0)|634|(3:636|640|641)(0))|642|(0)|645|(0)|651|(0)(0)|654|1009|709|(3:711|720|723)(0)|728|(4:730|820|(1:823)|826)(0)|749|(2:751|817)(0)|(0)(0)|756|(0)(0)|759|(0)|762|(0)|765|(0)|770|(0)|773|(2:775|777)|778|(2:780|782)|783|(2:785|787)|788|(2:790|814)(0)|793|(2:795|797)|798|(0)|801|(0)|804|(0)(0)|807|(1:808)|1025|827|(3:829|831|(3:833|835|836)(0))|837|(3:839|841|843)|844|(2:846|955)(0)|848|(2:850|852)(0)|853|(2:855|857)|858|(2:860|862)|863|(0)(0)|866|(2:868|953)(0)|871|(2:873|952)(0)|876|(6:878|880|882|884|886|(4:888|951|893|(3:895|950|900)(0))(0))|901|(2:903|949)(0)|906|(2:908|948)(0)|911|(2:913|947)(0)|916|(0)(0)|919|(0)(0)|922|(0)(0)|925|(3:927|929|931)|932|(6:934|936|938|940|(1:941)|1026)|956|(7:958|960|962|964|966|(1:967)|1027)|970|(1:971)|1028|974|(4:976|978|(1:979)|1029)|982|(2:984|987)|988|(0)|994|(2:996|998)|999|(0)|1002|(0)|1005|1006|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:724:0x1132, code lost:
    
        r7 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:1001:0x1763  */
    /* JADX WARN: Removed duplicated region for block: B:1004:0x1772  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x08b0  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0a24  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0a5c  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0a84  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0a8f  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0a98  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0adc  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0af5  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0b29  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0b64  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0ba5  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0c33  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x0c90  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0cac  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0cf1  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0cfc  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0d8c  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0d9d  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0db0  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x0dc3  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0dd6  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0dfe  */
    /* JADX WARN: Removed duplicated region for block: B:576:0x0e30  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x0e41  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x0e5a  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0e8e  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0e9b  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0ed5  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0eec  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0f18  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0f2f  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x0f87  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x0f99  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x0fbc  */
    /* JADX WARN: Removed duplicated region for block: B:644:0x0fd0  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x0fec  */
    /* JADX WARN: Removed duplicated region for block: B:653:0x1009  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x1018  */
    /* JADX WARN: Removed duplicated region for block: B:657:0x1020  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x102c  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x102f  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x1036  */
    /* JADX WARN: Removed duplicated region for block: B:663:0x1039  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x1053  */
    /* JADX WARN: Removed duplicated region for block: B:668:0x1056  */
    /* JADX WARN: Removed duplicated region for block: B:685:0x1092  */
    /* JADX WARN: Removed duplicated region for block: B:686:0x1096  */
    /* JADX WARN: Removed duplicated region for block: B:687:0x1099  */
    /* JADX WARN: Removed duplicated region for block: B:720:0x1114  */
    /* JADX WARN: Removed duplicated region for block: B:730:0x115b  */
    /* JADX WARN: Removed duplicated region for block: B:751:0x11b1  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x11c1  */
    /* JADX WARN: Removed duplicated region for block: B:758:0x11e5  */
    /* JADX WARN: Removed duplicated region for block: B:761:0x11f1  */
    /* JADX WARN: Removed duplicated region for block: B:764:0x11fe  */
    /* JADX WARN: Removed duplicated region for block: B:767:0x1261  */
    /* JADX WARN: Removed duplicated region for block: B:772:0x127d  */
    /* JADX WARN: Removed duplicated region for block: B:775:0x128e  */
    /* JADX WARN: Removed duplicated region for block: B:780:0x12a6  */
    /* JADX WARN: Removed duplicated region for block: B:785:0x12c0  */
    /* JADX WARN: Removed duplicated region for block: B:790:0x12d5  */
    /* JADX WARN: Removed duplicated region for block: B:795:0x12fd  */
    /* JADX WARN: Removed duplicated region for block: B:800:0x1316  */
    /* JADX WARN: Removed duplicated region for block: B:803:0x1349  */
    /* JADX WARN: Removed duplicated region for block: B:806:0x135f  */
    /* JADX WARN: Removed duplicated region for block: B:810:0x137d A[LOOP:8: B:808:0x1377->B:810:0x137d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:811:0x1389  */
    /* JADX WARN: Removed duplicated region for block: B:814:0x13a8  */
    /* JADX WARN: Removed duplicated region for block: B:815:0x13ab  */
    /* JADX WARN: Removed duplicated region for block: B:816:0x13af  */
    /* JADX WARN: Removed duplicated region for block: B:817:0x13b3  */
    /* JADX WARN: Removed duplicated region for block: B:820:0x13bf  */
    /* JADX WARN: Removed duplicated region for block: B:825:0x13cd  */
    /* JADX WARN: Removed duplicated region for block: B:829:0x13e1  */
    /* JADX WARN: Removed duplicated region for block: B:835:0x13f3  */
    /* JADX WARN: Removed duplicated region for block: B:839:0x1400  */
    /* JADX WARN: Removed duplicated region for block: B:846:0x141a  */
    /* JADX WARN: Removed duplicated region for block: B:850:0x142c  */
    /* JADX WARN: Removed duplicated region for block: B:852:0x1432  */
    /* JADX WARN: Removed duplicated region for block: B:855:0x1459  */
    /* JADX WARN: Removed duplicated region for block: B:860:0x1473  */
    /* JADX WARN: Removed duplicated region for block: B:865:0x14ca  */
    /* JADX WARN: Removed duplicated region for block: B:868:0x14d7  */
    /* JADX WARN: Removed duplicated region for block: B:873:0x14ea  */
    /* JADX WARN: Removed duplicated region for block: B:878:0x14fd  */
    /* JADX WARN: Removed duplicated region for block: B:903:0x1558  */
    /* JADX WARN: Removed duplicated region for block: B:908:0x156b  */
    /* JADX WARN: Removed duplicated region for block: B:913:0x157e  */
    /* JADX WARN: Removed duplicated region for block: B:918:0x1591  */
    /* JADX WARN: Removed duplicated region for block: B:921:0x159e  */
    /* JADX WARN: Removed duplicated region for block: B:924:0x15a6  */
    /* JADX WARN: Removed duplicated region for block: B:927:0x15ac  */
    /* JADX WARN: Removed duplicated region for block: B:934:0x15c3  */
    /* JADX WARN: Removed duplicated region for block: B:943:0x15df A[LOOP:9: B:941:0x15d9->B:943:0x15df, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:944:0x15f5  */
    /* JADX WARN: Removed duplicated region for block: B:945:0x15f7  */
    /* JADX WARN: Removed duplicated region for block: B:946:0x15f9  */
    /* JADX WARN: Removed duplicated region for block: B:947:0x15fb  */
    /* JADX WARN: Removed duplicated region for block: B:948:0x15fd  */
    /* JADX WARN: Removed duplicated region for block: B:949:0x1600  */
    /* JADX WARN: Removed duplicated region for block: B:950:0x1603  */
    /* JADX WARN: Removed duplicated region for block: B:951:0x1606  */
    /* JADX WARN: Removed duplicated region for block: B:952:0x1609  */
    /* JADX WARN: Removed duplicated region for block: B:953:0x160c  */
    /* JADX WARN: Removed duplicated region for block: B:954:0x160f  */
    /* JADX WARN: Removed duplicated region for block: B:955:0x1612  */
    /* JADX WARN: Removed duplicated region for block: B:958:0x161c  */
    /* JADX WARN: Removed duplicated region for block: B:969:0x1642 A[LOOP:10: B:967:0x163c->B:969:0x1642, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:973:0x166e A[LOOP:11: B:971:0x1668->B:973:0x166e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:976:0x168e  */
    /* JADX WARN: Removed duplicated region for block: B:981:0x16a4 A[LOOP:12: B:979:0x169e->B:981:0x16a4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:984:0x16c9  */
    /* JADX WARN: Removed duplicated region for block: B:990:0x16e5  */
    /* JADX WARN: Removed duplicated region for block: B:996:0x1722  */
    /* JADX WARN: Type inference failed for: r4v354, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJLIIIJLLLLLLLZ(int r32, X.InterfaceC744940T3x r33, android.content.Intent r34, com.ss.android.vesdk.VEUtils.VEVideoFileInfo r35, java.lang.String r36, X.C0SFV r37) {
        /*
            Method dump skipped, instructions count: 6044
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper.LJJLIIIJLLLLLLLZ(int, X.0T3x, android.content.Intent, com.ss.android.vesdk.VEUtils$VEVideoFileInfo, java.lang.String, X.0SFV):void");
    }

    public static final void LJJIJL() {
        CreativeMonitorExperiment.LJII("click_download_icon", AFLambdaS365S0000000_12.get$arr$(691));
    }

    public static final void LJJJJL() {
        Intrinsics.checkNotNullParameter(null, "model");
        CreativeMonitorExperiment.LJII("click_subtitle_menu", new ALambdaS901S0100000_17((EditInfoStickerConfigure) null, 126));
    }

    public static final void LJJLI() {
        Intrinsics.checkNotNullParameter(null, "configure");
        Intrinsics.checkNotNullParameter(null, "stickerId");
        CreativeMonitorExperiment.LJII("prop_pin", new ALambdaS15S1110000_17((EditInfoStickerConfigure) null, (String) null, false, 2));
    }

    public static final void LLIIIJ(InterfaceC744940T3x interfaceC744940T3x) {
        LIZ = interfaceC744940T3x;
    }

    public static final String LJII(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return VideoPublishEditModelExtKt.LJIJJ(model);
    }

    public static final String LJIIIIZZ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return VideoPublishEditModelExtKt.LJIL(model);
    }

    public static final String LJIIJ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return LJIIIZ(model);
    }

    public static final void LJIJJLI(IEditDataDelegate data) {
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJFF("click_text_font_entrance", C0T61.LJ(data), new ALambdaS902S0100000_18(data, 94));
    }

    public static final void LJJI(EditInfoStickerConfigure configure) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        CreativeMonitorExperiment.LJII("prop_auto", new ALambdaS142S1100000_17(configure, "1230232", 11));
    }

    public static final void LJJIII(C524340Kab mobParam) {
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        CreativeMonitorExperiment.LJII("begin_to_download", new ALambdaS896S0100000_12(mobParam, 817));
    }

    public static final void LJJIJ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_voice_modify", new ALambdaS893S0100000_9(model, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    }

    public static final void LJJIJIIJI(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_quality_improve", new ALambdaS900S0100000_16(model, 471));
    }

    public static final void LJJIJIIJIL(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("change_music", new ALambdaS900S0100000_16(model, 472));
    }

    public static final void LJJJI(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_effect_entrance", new ALambdaS900S0100000_16(model, 473));
    }

    public static final void LJJJIL(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_modify_entrance", new ALambdaS900S0100000_16(model, 474));
    }

    public static final void LJJJJIZL(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("video_edit_redpacket_click", new ALambdaS901S0100000_17(model, 125));
    }

    public static final void LJJJJJ(CreationData model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("video_edit_redpacket_click", new ALambdaS901S0100000_17(model, 124));
    }

    public static final void LJJJLIIL(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_volume_entrance", new ALambdaS900S0100000_16(model, 475));
    }

    public static final void LJJJLL(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("edit_volumn", new ALambdaS893S0100000_9(model, 515));
    }

    public static final void LJJJLZIJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("edit_volumn", new ALambdaS893S0100000_9(creationData, 516));
    }

    public static final void LJJLIIJ(C1371380lgL textFontStyleData) {
        Intrinsics.checkNotNullParameter(textFontStyleData, "textFontStyleData");
        CreativeMonitorExperiment.LJII("text_font_state_click", new ALambdaS902S0100000_18(textFontStyleData, 95));
    }

    public static final void LJJZ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("camera_photo_slide_popup_show", new ALambdaS893S0100000_9(model, 518));
    }

    public static final void LJLI(BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        CreativeMonitorExperiment.LJII("prop_move", new ALambdaS901S0100000_17(sticker, 129));
    }

    public static final void LJLJJLL(BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        CreativeMonitorExperiment.LJII("prop_pin", new ALambdaS901S0100000_17(sticker, 130));
    }

    public static final void LLF(EditInfoStickerConfigure configure) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        CreativeMonitorExperiment.LJII("text_duration_adjust", new ALambdaS902S0100000_18(configure, 96));
    }

    public static final void LLFF(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("text_delete", new ALambdaS135S1100000_9(model, "drag", 36));
    }

    public static final void LLI(BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        CreativeMonitorExperiment.LJII("prop_time_set", new ALambdaS901S0100000_17(sticker, 131));
    }

    public static final String LJIIIZ(BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        if (ArraysKt___ArraysKt.contains(new String[]{"comment_album_panel", "comment_publish_card", "comment_picture"}, baseShortVideoContext.getEditReportModel().getEnterFrom())) {
            return baseShortVideoContext.getEditReportModel().getEnterFrom();
        }
        if (BaseShortVideoContext.isIsFromStrongGuideBubble()) {
            return "fast_shoot_bubble_show";
        }
        return "video_edit_page";
    }

    public static final void LJJIIJ(BaseSticker sticker) {
        String str;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (sticker.LJJLI() != 2 && !ADVEditorExtKt.LJFF(sticker)) {
            str = "prop_more_click";
        } else {
            str = "text_more_click";
        }
        CreativeMonitorExperiment.LJII(str, new ALambdaS901S0100000_17(sticker, 123));
    }

    @Deprecated(message = "（待删除）生活服务评价场景需要的埋点")
    public static final void LJJLIIIJL(VideoPublishEditModel model) {
        String poiId;
        Intrinsics.checkNotNullParameter(model, "model");
        POIModel pOIModel = model.getPOIModel();
        String poiBackendType = null;
        if (pOIModel != null) {
            poiId = pOIModel.getPoiId();
        } else {
            poiId = null;
        }
        POIModel pOIModel2 = model.getPOIModel();
        if (pOIModel2 != null) {
            poiBackendType = pOIModel2.getPoiBackendType();
        }
        CreativeMonitorExperiment.LJII("comment_pic_edit_show", new ALambdaS37S2100000_16(model, poiId, poiBackendType, 1));
    }

    public static final void LJLJJL(VideoPublishEditModel model) {
        List<ImageEditBean> imageAlbumItems;
        Intrinsics.checkNotNullParameter(model, "model");
        ImageAlbumData imageAlbumData = model.getImageAlbumData();
        if (imageAlbumData != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null) {
            CreativeMonitorExperiment.LJII("pic_edit_finish", new ALambdaS121S0101000_17(model, imageAlbumItems.size(), 6));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJJJ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r8) {
        /*
            java.lang.String r0 = "model"
            r4 = r8
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel r0 = r4.getEditMusicModel()
            java.lang.String r0 = r0.getUploadPath()
            java.lang.String r1 = r4.mBachUploadPath
            r7 = 1
            r2 = 0
            if (r0 == 0) goto L1a
            int r0 = r0.length()
            if (r0 != 0) goto L84
        L1a:
            if (r1 == 0) goto L22
            int r0 = r1.length()
            if (r0 != 0) goto L84
        L22:
            r5 = 0
        L23:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel r0 = r4.getEditMusicModel()
            com.ss.android.ugc.aweme.music.model.Music r0 = r0.getSingleSongMusic()
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel r0 = r4.getEditMusicModel()
            com.ss.android.ugc.aweme.music.model.Music r0 = r0.getSingleSongMergedMusic()
            if (r0 == 0) goto L82
            X.0RXo r0 = X.C701690RXo.LJ()
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r0.LIZ
            r3 = 0
            if (r0 == 0) goto L80
            java.lang.String r1 = r0.mid
        L42:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel r0 = r4.getEditMusicModel()
            com.ss.android.ugc.aweme.music.model.Music r0 = r0.getSingleSongMergedMusic()
            if (r0 == 0) goto L50
            java.lang.String r3 = r0.getMid()
        L50:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 == 0) goto L82
            r6 = 1
        L57:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel r0 = r4.getEditMusicModel()
            com.ss.android.ugc.aweme.music.model.Music r0 = r0.getSingleSongMusic()
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel r0 = r4.getEditMusicModel()
            com.ss.android.ugc.aweme.music.model.Music r0 = r0.getSingleSongMergedMusic()
            if (r0 == 0) goto L7e
        L6b:
            kotlin.jvm.internal.ALambdaS4S0112000_16 r3 = new kotlin.jvm.internal.ALambdaS4S0112000_16
            r8 = 2
            r3.<init>(r4, r5, r6, r7, r8)
            java.lang.String r0 = "click_music_entrance"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r3)
            kotlin.Pair[] r1 = new kotlin.Pair[r2]
            java.lang.String r0 = "music_panel_show"
            X.C2311121FRr.LIZJ(r0, r4, r1)
            return
        L7e:
            r7 = 0
            goto L6b
        L80:
            r1 = r3
            goto L42
        L82:
            r6 = 0
            goto L57
        L84:
            r5 = 1
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper.LJJJJ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x028b A[LOOP:1: B:77:0x0285->B:79:0x028b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02d8 A[LOOP:2: B:93:0x02d2->B:95:0x02d8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJZZIII(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r12) {
        /*
            Method dump skipped, instructions count: 783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper.LJJZZIII(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03f5 A[LOOP:1: B:141:0x03ef->B:143:0x03f5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0444 A[LOOP:2: B:157:0x043e->B:159:0x0444, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0467  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJLL(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r14) {
        /*
            Method dump skipped, instructions count: 1152
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper.LJJLL(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0415 A[LOOP:1: B:125:0x040f->B:127:0x0415, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0462 A[LOOP:2: B:141:0x045c->B:143:0x0462, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0480  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LLIFFJFJJ(X.C0SA7 r14) {
        /*
            Method dump skipped, instructions count: 1164
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper.LLIFFJFJJ(X.0SA7):void");
    }

    public static final String LJIIL(String str, boolean z) {
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
            return String.valueOf(str);
        }
        if (z) {
            return "text_mode";
        }
        return "general_mode";
    }

    public static final void LJIILJJIL(BaseSticker sticker, String adjustMethod) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(adjustMethod, "adjustMethod");
        CreativeMonitorExperiment.LJII("prop_adjust", new ALambdaS142S1100000_17(sticker, adjustMethod, 9));
    }

    public static final void LJIILL(BaseSticker sticker, String adjustMethod) {
        String str;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(adjustMethod, "adjustMethod");
        if (sticker instanceof C733610SjM) {
            str = "prop_adjust";
        } else {
            str = "text_adjust";
        }
        CreativeMonitorExperiment.LJII(str, new ALambdaS142S1100000_17(sticker, adjustMethod, 10));
    }

    public static final void LJIILLIIL(boolean z, IEditDataDelegate data) {
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII("cancel_text_reading", new ALambdaS87S0110000_17(z, data, 3));
    }

    public static final void LJIIZILJ(ADVEditorTextStickerEditorApi.HideEditorFrom from, IEditDataDelegate data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(from, "from");
        CreativeMonitorExperiment.LJFF("text_complete", C0T61.LJ(data), new ALambdaS490S0200000_17(from, data, 69));
    }

    public static final void LJIJ(boolean z, IEditDataDelegate data) {
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII("change_text_keyboard_tab", new ALambdaS88S0110000_18(z, data, 1));
    }

    public static final void LJIJJ(ADVEditorTextStickerEditorApi.ShowEditorFrom showEditorFrom, IEditDataDelegate data) {
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII("click_text_entrance", new ALambdaS490S0200000_17(showEditorFrom, data, 70));
    }

    public static final void LJIL(boolean z, IEditDataDelegate data) {
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII("change_text_style_tab", new ALambdaS88S0110000_18(z, data, 2));
    }

    public static final void LJJ(IEditDataDelegate data, ADVEditorTextStickerAbilityApi.CopyStickerFrom from) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(from, "from");
        CreativeMonitorExperiment.LJII("text_copy", new ALambdaS490S0200000_17(data, from, 71));
    }

    public static final void LJJIFFI(IEditDataDelegate editData, String probId) {
        Intrinsics.checkNotNullParameter(editData, "editData");
        Intrinsics.checkNotNullParameter(probId, "probId");
        CreativeMonitorExperiment.LJII("prop_auto", new ALambdaS142S1100000_17(editData, probId, 12));
    }

    public static final void LJJIIZI(int i, String selectSrc) {
        Intrinsics.checkNotNullParameter(selectSrc, "selectSrc");
        CreativeMonitorExperiment.LJII("choose_download_path", new ALambdaS15S1001000_17(selectSrc, i, 0));
    }

    public static final void LJJIJIL(VideoPublishEditModel model, String contentType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("download_end", new ALambdaS15S1101000_9(contentType, 68, model, 2));
    }

    public static final void LJJIL(VideoPublishEditModel model, String contentType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("download_start", new ALambdaS15S1101000_9(contentType, 68, model, 3));
    }

    public static void LJJJ(IEditDataDelegate editData, Integer num) {
        Intrinsics.checkNotNullParameter(editData, "editData");
        CreativeMonitorExperiment.LJII("edit_music", new ALambdaS49S1300000_17(editData, (Integer) null, num, "lyricsticker", 0));
    }

    public static final void LJJJJLI(VideoPublishEditModel model, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_photo_tag_entrance", new ALambdaS4S2101000_9(model, "shoot_icon", VideoPublishEditModelExtKt.LJIL(model), i, 1));
    }

    public static final void LJJJJLL(VideoPublishEditModel model, String enterMethod) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("click_text_entrance", new ALambdaS141S1100000_16(model, enterMethod, 23));
    }

    public static final void LJJJJZI(IEditDataDelegate model, String enterMethod) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("click_text_entrance", new ALambdaS142S1100000_17(model, enterMethod, 13));
    }

    public static final void LJJL(VideoPublishEditModel editModel, String backMethod) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(backMethod, "backMethod");
        CreativeMonitorExperiment.LJII("close_video_edit_page", new ALambdaS141S1100000_16(editModel, backMethod, 24));
    }

    public static final void LJJLIIIJILLIZJL(VideoPublishEditModel model, String type) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(type, "type");
        CreativeMonitorExperiment.LJII("function_toast_show", new ALambdaS141S1100000_16(model, type, 25));
    }

    public static final void LJJLIL(long j, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("image_cover_compile_time", new ALambdaS38S0100100_9(model, j, 2));
    }

    public static final void LJL(EditInfoStickerConfigure configure, boolean z) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        CreativeMonitorExperiment.LJII("prop_more_click", new ALambdaS88S0110000_18(configure, z, 3));
    }

    public static final void LJLJLJ(EditInfoStickerConfigure configure, String probId) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(probId, "probId");
        CreativeMonitorExperiment.LJII("prop_pin_cancel", new ALambdaS142S1100000_17(probId, configure, 14));
    }

    public static final void LJLLILLLL(EditInfoStickerConfigure configure, String stickerType) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        CreativeMonitorExperiment.LJII("click_delete_element", new ALambdaS142S1100000_17(configure, stickerType, 15));
    }

    public static final void LJLLLL(EditInfoStickerConfigure configure, String stickerType) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        CreativeMonitorExperiment.LJII("click_list_element", new ALambdaS142S1100000_17(configure, stickerType, 16));
    }

    public static final void LJZI(EditInfoStickerConfigure configure, boolean z) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        CreativeMonitorExperiment.LJII("text_timeset_cancel", new ALambdaS88S0110000_18(configure, z, 4));
    }

    public static final void LJZL(EditInfoStickerConfigure configure, boolean z) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        CreativeMonitorExperiment.LJII("text_timeset_confirm", new ALambdaS88S0110000_18(configure, z, 5));
    }

    public static final void LL(VideoPublishEditModel model, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("text_delete", new ALambdaS33S2100000_9(model, "click_icon", str, 17));
    }

    public static final void LLD(EditInfoStickerConfigure model, String enterMethod) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("text_delete", new ALambdaS142S1100000_17(model, enterMethod, 17));
    }

    public static final void LLIIIILZ(int i, VideoPublishEditModel mModel) {
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        CreativeMonitorExperiment.LJII("draft_return_sheet_show", new ALambdaS114S0101000_9(mModel, i, 12));
    }

    public static final void LIZ(EventMapBuilder eventMapBuilder, InterfaceC744940T3x interfaceC744940T3x) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (interfaceC744940T3x == null) {
            return;
        }
        eventMapBuilder.appendParam("content_type", interfaceC744940T3x.getContentType());
        eventMapBuilder.appendParam("content_source", interfaceC744940T3x.getContentSource());
        eventMapBuilder.appendParam("is_multi_content", interfaceC744940T3x.LIZ());
    }

    public static final void LIZJ(String str, EventMapBuilder eventMapBuilder) {
        if (Intrinsics.areEqual(str, "2023_618_fission")) {
            eventMapBuilder.appendParam("activity_name", "assist_publish_23618");
        } else if (Intrinsics.areEqual(str, "product_detail_fission")) {
            eventMapBuilder.appendParam("activity_name", "assist_publish_normal");
        } else {
            eventMapBuilder.appendParam("shoot_enter_from", str);
        }
    }

    public static final void LJI(EventMapBuilder builder, InterfaceC744940T3x provider) {
        String str;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (provider.isImageEditMode() && provider.Jl() != 0) {
            int iJl = provider.Jl();
            builder.appendParam("shoot_way", provider.getEditReportModel().getShootWay());
            builder.appendParam("content_type", provider.getContentType());
            if (iJl > 1) {
                str = UGCMonitor.TYPE_PHOTO;
            } else {
                str = "none";
            }
            builder.appendParam("mix_type", str);
        }
    }

    public static final void LJJIJLIJ(final VideoPublishEditModel model, final boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ(model);
        final int iIntValue = pairLJJLIIIJ.getFirst().intValue();
        final int iIntValue2 = pairLJJLIIIJ.getSecond().intValue();
        CreativeMonitorExperiment.LJII("click_download_icon", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper$mobClickDownloadIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String strLJIIIIZZ;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", "video_edit_page");
                creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("entrance", model.getEditReportModel().getShootEntrance());
                creativeMobEvent.appendParam("edit_page_icon", ProfileManager.VERSION);
                int i = 1;
                if (iIntValue + iIntValue2 <= 1) {
                    i = 0;
                }
                creativeMobEvent.appendParam("is_multi_content", i);
                if (z) {
                    strLJIIIIZZ = "multi_photo";
                } else {
                    strLJIIIIZZ = VideoEditPageMobHelper.LJIIIIZZ(model);
                }
                creativeMobEvent.appendParam("content_type", strLJIIIIZZ);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJ(String str, EventMapBuilder eventMapBuilder) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            eventMapBuilder.appendParam("mp_id", jSONObject.optString("mp_id", ""));
            eventMapBuilder.appendParam("mp_name", jSONObject.optString("mp_name", ""));
            eventMapBuilder.appendParam("_param_for_special", "micro_game");
            eventMapBuilder.appendParam("launch_from", jSONObject.optString("launch_from", ""));
            eventMapBuilder.appendParam("location", jSONObject.optString("location", ""));
            eventMapBuilder.appendParam(Scene.SCENE_SERVICE, jSONObject.optString(Scene.SCENE_SERVICE, ""));
            eventMapBuilder.appendParam("bdp_log", jSONObject.optString("bdp_log", ""));
            Result.m1866constructorimpl(eventMapBuilder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.vid48", "apmicgapfacmj", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void LIZIZ(EventMapBuilder eventMapBuilder, IEditDataDelegate iEditDataDelegate) {
        String str;
        eventMapBuilder.appendParam("enter_from", "clip_edit_page");
        eventMapBuilder.appendParam("creation_id", iEditDataDelegate.getShortVideoContext().getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", iEditDataDelegate.getShortVideoContext().getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("content_type", iEditDataDelegate.getMobData().getContentType());
        eventMapBuilder.appendParam("content_source", iEditDataDelegate.getMobData().getContentSource());
        Pair<Integer, Integer> pairLIZJ = iEditDataDelegate.getMobData().LIZJ();
        if (pairLIZJ == null) {
            pairLIZJ = new Pair<>(0, 0);
        }
        int iIntValue = pairLIZJ.getFirst().intValue();
        int iIntValue2 = pairLIZJ.getSecond().intValue();
        int i = 1;
        if (iIntValue + iIntValue2 <= 1) {
            i = 0;
        }
        eventMapBuilder.appendParam("is_multi_content", i);
        eventMapBuilder.appendParam("mix_type", C677710QbO.LIZ(iIntValue, iIntValue2, 0));
        if (iEditDataDelegate.getShortVideoContext().getEditReportModel().getRealFromDraft()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilder.appendParam("is_draft", str);
        eventMapBuilder.appendParam("is_sync_page", AdvancedEditMobHelperKt.LIZ);
    }

    public static final void LIZLLL(EventMapBuilder eventMapBuilder, InterfaceC744940T3x model) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        List<PixelRequireMaterial> pixelMaterialEditInfo;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        Intrinsics.checkNotNullParameter(model, "model");
        PixelPlasticModel pixelPlasticModelIl = model.Il();
        int i6 = 0;
        if (pixelPlasticModelIl != null && (pixelMaterialEditInfo = pixelPlasticModelIl.getPixelMaterialEditInfo()) != null) {
            int i7 = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            for (PixelRequireMaterial pixelRequireMaterial : pixelMaterialEditInfo) {
                if (pixelRequireMaterial.getMob().isHighLight()) {
                    if (pixelRequireMaterial.getMob().isImage()) {
                        i7++;
                    } else {
                        i3++;
                    }
                    if (pixelRequireMaterial.getMob().getIfMaterialNoface()) {
                        i6 = 1;
                        i5 = 1;
                    } else {
                        i6 = 1;
                    }
                } else {
                    i5 = 1;
                }
                if (pixelRequireMaterial.getMob().isSlotEdit()) {
                    i4 = 1;
                }
                if (pixelRequireMaterial.getMob().isHighLightoot()) {
                    i2 = 1;
                }
            }
            i = i6;
            i6 = i7;
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        eventMapBuilder.appendParam("highlight_pic_cnt", i6);
        eventMapBuilder.appendParam("highlight_video_cnt", i3);
        eventMapBuilder.appendParam("is_slot_edit", i4);
        eventMapBuilder.appendParam("if_material_noface", i5);
        eventMapBuilder.appendParam("is_highlight", i);
        eventMapBuilder.appendParam("is_highlight_oot", i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LJJZZI(VideoPublishEditModel mModel, DraftSaveFrom draftSaveFrom) {
        int i;
        String imprPosition;
        Object creationMode;
        String str;
        Map<String, String> map;
        CreationModel creationModel;
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(draftSaveFrom, "draftSaveFrom");
        Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ(mModel);
        int iIntValue = pairLJJLIIIJ.getFirst().intValue();
        int iIntValue2 = pairLJJLIIIJ.getSecond().intValue();
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", mModel.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("draft_id", mModel.getEditReportModel().getDraftId());
        eventMapBuilderNewBuilder.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(mModel));
        eventMapBuilderNewBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(mModel));
        eventMapBuilderNewBuilder.appendParam("last_group_id", mModel.getEditContextModel().getLastGroupId());
        eventMapBuilderNewBuilder.appendParam("shoot_way", mModel.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilderNewBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
        int i2 = iIntValue + iIntValue2;
        int iAreEqual = 0;
        if (i2 > 1) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_multi_content", i);
        C0T4C.LJFF(mModel, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("prop_list", mModel.getStickers());
        eventMapBuilderNewBuilder.appendParam("music_selected_from", mModel.getMusicOrigin());
        C0T70.LIZIZ(eventMapBuilderNewBuilder, "enter_method", mModel.getEditReportModel().getEnterMethod(), Intrinsics.areEqual(mModel.getEditReportModel().getEnterMethod(), "re_edit_after_delete"));
        C0GYL c0gyl = DraftSaveFrom.Companion;
        int uniqueCode = draftSaveFrom.getUniqueCode();
        c0gyl.getClass();
        eventMapBuilderNewBuilder.appendParam("save_draft_method", C0GYL.LIZ(uniqueCode));
        VideoPublishEditModelExtKt.LJLLLL(mModel, eventMapBuilderNewBuilder);
        if (mModel.getEditMusicModel().isPropPageMusic() && !TextUtils.isEmpty(mModel.getMusicPath())) {
            eventMapBuilderNewBuilder.appendParam("is_prop_page_music", 1);
        }
        if (!TextUtils.isEmpty(mModel.getEditMusicModel().getSimilarMusicId()) && Intrinsics.areEqual(mModel.musicId, mModel.getEditMusicModel().getSimilarMusicId())) {
            eventMapBuilderNewBuilder.appendParam("is_similar_music", 1);
        } else {
            eventMapBuilderNewBuilder.appendParam("is_similar_music", 0);
        }
        MobUtilsKt.LJJIIZ(mModel, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("prop_selected_from", mModel.getPropSelectFrom());
        Integer numValueOf = null;
        C0TRM.LJIILLIIL(null, eventMapBuilderNewBuilder);
        C0TRM.LJIILJJIL(mModel.getEditReportModel().getActivityMobJson(), eventMapBuilderNewBuilder);
        StickerInfo stickerInfo = mModel.getStickerInfo();
        String str2 = "";
        if (stickerInfo == null || (imprPosition = stickerInfo.getImprPosition()) == null) {
            imprPosition = "";
        }
        eventMapBuilderNewBuilder.appendParam("prop_impr_position", imprPosition);
        String str3 = mModel.mStickerTabTypes;
        if (str3 != null) {
            str2 = str3;
        }
        eventMapBuilderNewBuilder.appendParam("tab_type", str2);
        SearchParams searchParams = mModel.getEditReportModel().getSearchParams();
        if (searchParams != null) {
            eventMapBuilderNewBuilder.appendParam("search_params", searchParams);
        }
        MobUtilsKt.LJIIIIZZ(mModel.getPropCardPosition(), mModel.getEditReportModel().getShootWay(), eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("tab_name", VideoPublishEditModelExtKt.LJJJLZIJ(mModel));
        LIZJ(mModel.getEditReportModel().getShootEnterFrom(), eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("plus_icon_type", mModel.plusIconType);
        eventMapBuilderNewBuilder.appendParam("shoot_enter_from", mModel.getEditReportModel().getShootEnterFrom());
        EditReportModel editReportModel = mModel.getEditReportModel();
        String str4 = "0";
        if (editReportModel == null || (creationModel = editReportModel.getCreationModel()) == null || (creationMode = creationModel.getCreationMode()) == null) {
            creationMode = "0";
        }
        eventMapBuilderNewBuilder.appendParam("creation_mode", creationMode);
        SlideImageTemplateModel slideImageTemplateModel = mModel.getSlideImageTemplateModel();
        if (slideImageTemplateModel != null) {
            eventMapBuilderNewBuilder.appendParam("retouch_id", slideImageTemplateModel.getTemplateId());
        }
        MobUtilsKt.LJJIJIIJI(eventMapBuilderNewBuilder, mModel.getSlideGenericTemplateModel(), false);
        MobUtilsKt.LIZ(eventMapBuilderNewBuilder, mModel.getEditPageSlideEffectMobModel());
        eventMapBuilderNewBuilder.appendParam("lv_previous", mModel.getLvPreviousByUpload());
        C0TRM.LJIILL(mModel.getEditReportModel().getMusicPublishFrom(), eventMapBuilderNewBuilder);
        for (Map.Entry<String, String> entry : mModel.getEditReportModel().getPassthoughMobParams().entrySet()) {
            eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
        }
        AVMusic aVMusic = mModel.music;
        if (aVMusic != null) {
            numValueOf = Integer.valueOf(aVMusic.getPresenterDuration());
        }
        eventMapBuilderNewBuilder.appendParam("music_duration", numValueOf);
        eventMapBuilderNewBuilder.appendParam("music_edited_from", mModel.getEditMusicModel().getEditMusicFrom());
        if (!mModel.hasEditStickerTime()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_time_set", str);
        eventMapBuilderNewBuilder.appendParam("time_sticker_cnt", mModel.editInfoStickerCount());
        eventMapBuilderNewBuilder.appendParam("time_text_sticker_cnt", mModel.editTextStickerCount());
        EditOriginTextModel originTextModel = mModel.getOriginTextModel();
        if (originTextModel != null && Intrinsics.areEqual(originTextModel.isAiText(), Boolean.TRUE)) {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_text_to_photo", str4);
        EditOriginTextModel originTextModel2 = mModel.getOriginTextModel();
        if (originTextModel2 != null) {
            iAreEqual = Intrinsics.areEqual(originTextModel2.isAiText(), Boolean.TRUE);
        }
        eventMapBuilderNewBuilder.appendParam("is_text_to_photo", iAreEqual);
        Map<String, Map<String, String>> presetTrackParamsForEvents = mModel.getEditReportModel().getPresetTrackParamsForEvents();
        if (presetTrackParamsForEvents != null && (map = presetTrackParamsForEvents.get("save_draft")) != null) {
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry2.getKey(), entry2.getValue());
            }
        }
        CreativeMonitorExperiment.LJII("save_draft", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper$mobImagesSaveDraft$5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                return Unit.INSTANCE;
            }
        });
        CreativeMonitorExperiment.LJII("prop_save_draft", new ALambdaS893S0100000_9(mModel, 519));
    }

    public static final void LJIILIIL(int i, int i2, InterfaceC737870SqE shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII("add_hashtag_at_sticker", new ALambdaS3S1102000_9("auto", i, i2, shortVideoContext, 0));
    }

    public static final void LJJIIJZLJL(VideoPublishEditModel model, int i, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("camera_multi_photo_slide", new ALambdaS4S0112000_16(model, model.getImageAlbumData().getImageAlbumItems().size(), i, z, 1));
    }

    public static final void LJJJJJL(VideoPublishEditModel model, String modMethod, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(modMethod, "modMethod");
        CreativeMonitorExperiment.LJII("click_auto_subtitle", new ALambdaS15S1110000_17(model, modMethod, z, 1));
    }

    public static final void LJJJZ(VideoPublishEditModel model, Integer num, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("adjust_filter_complete", new ALambdaS98S1200000_16(model, num, str, 6));
    }

    public static final void LJJLJ(VideoPublishEditModel model, int i, long j) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (i <= 0) {
            return;
        }
        CreativeMonitorExperiment.LJII("image_text_sticker_compile_time", new ALambdaS9S0101100_9(model, i, j, 0));
    }

    public static final void LJLJL(EditInfoStickerConfigure configure, String probId, boolean z) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(probId, "probId");
        CreativeMonitorExperiment.LJII("prop_pin_confirm", new ALambdaS15S1110000_17(probId, configure, z, 3));
    }

    public static final void LJLL(EditInfoStickerConfigure configure, String stickerType, boolean z) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        CreativeMonitorExperiment.LJII("prop_duration_adjust", new ALambdaS15S1110000_17(configure, z, stickerType, 4));
    }

    public static final void LJLLI(EditInfoStickerConfigure configure, String stickerType, String btnType) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        CreativeMonitorExperiment.LJII("click_duration_button", new ALambdaS38S2100000_17(configure, stickerType, btnType, 2));
    }

    public static final void LJLLL(EditInfoStickerConfigure configure, String stickerType, String state) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        Intrinsics.checkNotNullParameter(state, "state");
        CreativeMonitorExperiment.LJII("click_preview_element", new ALambdaS38S2100000_17(configure, stickerType, state, 3));
    }

    public static final void LJLLLLLL(EditInfoStickerConfigure configure, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        CreativeMonitorExperiment.LJII("prop_timeset_cancel", new ALambdaS8S0120000_17(configure, z, z2, 0));
    }

    public static final void LJLZ(EditInfoStickerConfigure configure, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        CreativeMonitorExperiment.LJII("prop_timeset_confirm", new ALambdaS8S0120000_17(configure, z, z2, 1));
    }

    public static final void LLFII(VideoPublishEditModel model, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("text_time_set", new ALambdaS8S0120000_17(model, z, z2, 2));
    }

    public static final void LLFZ(IEditDataDelegate data, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII("text_time_set", new ALambdaS8S0120000_17(data, z, z2, 3));
    }

    public static final void LLII(CreationData model, int i, String toStatus) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        CreativeMonitorExperiment.LJII("video_edit_play_pause", new ALambdaS15S1101000_9(model, toStatus, i, 4));
    }

    public static final void LLIIII(VideoPublishEditModel mModel, int i, String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        CreativeMonitorExperiment.LJII("draft_return_sheet_click", new ALambdaS15S1101000_9(mModel, clickType, i, 5));
    }

    public static final void LJIJI(C2237981Cbp c2237981Cbp, boolean z, boolean z2, IEditDataDelegate data) {
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII("save_text_reading", new ALambdaS7S0220000_17(c2237981Cbp, z, z2, data, 0));
    }

    public static final void LJJII(boolean z, boolean z2, String tabName, IEditDataDelegate data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("click_tone_tab", new ALambdaS1S1120000_17(z, z2, tabName, data, 0));
    }

    public static final void LJJIZ(VideoPublishEditModel model, Integer num, Integer num2, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("edit_music", new ALambdaS48S1300000_16(model, num, num2, str, 0));
    }

    public static final void LJJLIIIJJIZ(String propId, EditInfoStickerConfigure configure, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(propId, "propId");
        CreativeMonitorExperiment.LJII("prop_timeset_cancel", new ALambdaS1S1120000_17(propId, configure, z, z2, 1));
    }

    public static final void LJJLJLI(EditInfoStickerConfigure configure, boolean z, String stickerId, int i) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        CreativeMonitorExperiment.LJII("prop_adjust", new ALambdaS4S1111000_17(configure, z, stickerId, i, 0));
    }

    public static final void LJLLJ(VideoPublishEditModel model, String str, String str2, Integer num) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("select_filter", new ALambdaS19S2200000_16(model, str, str2, num, 1));
    }

    public static final void LJJJJI(boolean z, String category, String propId, VideoPublishEditModel model) {
        String str;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(propId, "propId");
        Intrinsics.checkNotNullParameter(model, "model");
        if (z) {
            str = "prop_click";
        } else {
            str = "prop_delete";
        }
        CreativeMonitorExperiment.LJII(str, new ALambdaS33S2100000_9(category, model, propId, 16));
    }

    public static final void LJJLIIIIJ(EditInfoStickerConfigure configure, boolean z, String probId, StickerMobParams stickerMobParams) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(probId, "probId");
        Boolean boolValueOf2 = null;
        if (stickerMobParams != null) {
            boolValueOf = Boolean.valueOf(stickerMobParams.getInPixelTemplate());
        } else {
            boolValueOf = null;
        }
        if (C759160TjT.LIZLLL(boolValueOf)) {
            if (stickerMobParams != null) {
                boolValueOf2 = Boolean.valueOf(stickerMobParams.isClearTemplate());
            }
            if (C759160TjT.LIZLLL(boolValueOf2)) {
                return;
            }
        }
        CreativeMonitorExperiment.LJII("prop_delete", new ALambdaS12S1210000_17(configure, z, probId, stickerMobParams, 1));
    }

    public static void LLFFF(IEditDataDelegate editData, String enterMethod, String str, int i) {
        String str2 = str;
        if ((i & 4) != 0) {
            str2 = null;
        }
        Intrinsics.checkNotNullParameter(editData, "editData");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("text_delete", new ALambdaS9S2300000_17(editData.getShortVideoContext(), enterMethod, editData, str2, (InterfaceC738050SqW) null, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.ss.android.ugc.aweme.app.event.EventMapBuilder] */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static EventMapBuilder LJFF(EditInfoStickerConfigure configure, boolean z, boolean z2, int i) {
        String str;
        ?? r4 = z;
        if ((i & 2) != 0) {
            r4 = 0;
        }
        ?? r5 = z2;
        if ((i & 4) != 0) {
            r5 = 0;
        }
        Intrinsics.checkNotNullParameter(configure, "configure");
        ?? NewBuilder = EventMapBuilder.newBuilder();
        NewBuilder.appendParam("creation_id", configure.LIZ);
        NewBuilder.appendParam("shoot_way", configure.LIZJ);
        NewBuilder.appendParam("content_type", configure.LIZLLL);
        NewBuilder.appendParam("content_source", configure.LJFF);
        NewBuilder.appendParam("enter_from", "video_edit_page");
        NewBuilder.appendParam("is_diy_prop", r4);
        NewBuilder.appendParam("is_text_reading", r5);
        if (configure.LJIJ) {
            str = "text_mode";
        } else {
            str = "general_mode";
        }
        NewBuilder.appendParam("text_type", str);
        NewBuilder.appendParam("is_multi_content", configure.LJ);
        return NewBuilder;
    }

    public static final void LJJJJZ(final CreationData model, final String enterMethod, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C711530Roq mediaCount = model.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        final int iIntValue = ((Number) pair.getFirst()).intValue();
        final int iIntValue2 = ((Number) pair.getSecond()).intValue();
        CreativeMonitorExperiment.LJII("click_text_entrance", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper$mobClickTextSticker$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", model.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("enter_method", enterMethod);
                creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("entrance", model.getEditReportModel().getShootEntrance());
                creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(model));
                creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(model));
                if (z) {
                    str = "clip_edit_page";
                } else {
                    str = "video_edit_page";
                }
                creativeMobEvent.appendParam("enter_from", str);
                creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(model));
                creativeMobEvent.appendParam("pic_cnt", iIntValue2);
                creativeMobEvent.appendParam("video_cnt", iIntValue);
                ShareToStoryModel shareToStoryModel = model.getShareToStoryModel();
                if (shareToStoryModel != null && Intrinsics.areEqual(shareToStoryModel.isQuickShareToEditPage(), Boolean.TRUE)) {
                    creativeMobEvent.appendParam("fast_share_enter_source", "caption");
                }
                creativeMobEvent.appendParam("is_new_text_template", z2 ? 1 : 0);
                EditReportModel editReportModel = model.getEditReportModel();
                Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
                MobUtilsKt.LJJIJL(creativeMobEvent, editReportModel, CreationReviewerExtKt.LJJIL(model));
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJJLIIIJJI(final VideoPublishEditModel model, final InterfaceC716300RwX interfaceC716300RwX, final float f, final String nextAction) {
        final C0T5S value;
        MutableLiveData<C0T5S> performanceInfo;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(nextAction, "nextAction");
        if (interfaceC716300RwX != null && (performanceInfo = interfaceC716300RwX.getPerformanceInfo()) != null) {
            value = performanceInfo.getValue();
        } else {
            value = null;
        }
        Observable.just(model).observeOn(Schedulers.io()).map(new AFunctionS450S0100000_17(new ALambdaS901S0100000_17(model, NitaOptAB.OPEN_ALL), 1)).subscribe(new AConsumerS104S0100000_17(new Function1<Optional<VEUtils.VEVideoFileInfo>, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper$mobEditPreview$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.String] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Optional<VEUtils.VEVideoFileInfo> optional) {
                InterfaceC714950RuM interfaceC714950RuMPY0;
                final VideoPublishEditModel videoPublishEditModel = model;
                InterfaceC716520Rwt interfaceC716520Rwt = interfaceC716300RwX;
                final float f2 = f;
                final String str = nextAction;
                final VEUtils.VEVideoFileInfo vEVideoFileInfoOrNull = optional.orNull();
                final C0T5S c0t5s = value;
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                if (interfaceC716520Rwt != null && (interfaceC714950RuMPY0 = interfaceC716520Rwt.pY0()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(interfaceC714950RuMPY0.getPreviewWidth());
                    sb.append('*');
                    sb.append(interfaceC714950RuMPY0.getPreviewHeight());
                    objectRef.element = StringBuilderCache.release(sb);
                }
                CreativeMonitorExperiment.LJII("tool_performance_edit_preview", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper$mobEditPreview$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        int i;
                        int modeChosen;
                        List<EditVideoSegment> videoList;
                        String str2;
                        int i2;
                        Object objValueOf;
                        int i3;
                        Object objValueOf2;
                        List<EditVideoSegment> videoList2;
                        long end;
                        long start;
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        VEUtils.VEVideoFileInfo vEVideoFileInfo = vEVideoFileInfoOrNull;
                        if (vEVideoFileInfo != null) {
                            i = vEVideoFileInfo.fps;
                        } else {
                            i = 0;
                        }
                        creativeMobEvent.appendParam("file_fps", i);
                        creativeMobEvent.appendParam("creation_id", videoPublishEditModel.getEditContextModel().getCreationId());
                        creativeMobEvent.appendParam("shoot_way", videoPublishEditModel.getEditReportModel().getShootWay());
                        creativeMobEvent.appendParam("play_fps", Float.valueOf(f2));
                        creativeMobEvent.appendParam("next_action", str);
                        creativeMobEvent.appendParam("beautify_used", BeautyInfoBuriedPoint.LIZLLL(BeautyInfoBuriedPoint.LIZLLL));
                        creativeMobEvent.appendParam("beautify_info", BeautyInfoBuriedPoint.LJI(BeautyInfoBuriedPoint.LIZLLL));
                        ComposerBeautyBuriedInfo composerBeautyBuriedInfo = BeautyInfoBuriedPoint.LIZLLL;
                        if (composerBeautyBuriedInfo != null) {
                            modeChosen = composerBeautyBuriedInfo.getModeChosen();
                        } else {
                            modeChosen = 0;
                        }
                        creativeMobEvent.appendParam("is_composer", modeChosen);
                        creativeMobEvent.appendParam("preview_resolution", objectRef.element);
                        VideoPublishEditModel videoPublishEditModel2 = videoPublishEditModel;
                        long duration = 0;
                        if (videoPublishEditModel2.isFastImport()) {
                            EditPreviewInfo previewInfo = videoPublishEditModel2.getPreviewInfo();
                            if (previewInfo != null && (videoList2 = previewInfo.getVideoList()) != null) {
                                long jMax = 0;
                                for (EditVideoSegment editVideoSegment : videoList2) {
                                    VideoCutInfo videoCutInfo = editVideoSegment.getVideoCutInfo();
                                    if (videoCutInfo != null) {
                                        end = videoCutInfo.getEnd();
                                    } else {
                                        end = 0;
                                    }
                                    VideoCutInfo videoCutInfo2 = editVideoSegment.getVideoCutInfo();
                                    if (videoCutInfo2 != null) {
                                        start = videoCutInfo2.getStart();
                                    } else {
                                        start = 0;
                                    }
                                    jMax += Math.max(0L, end - start);
                                }
                                duration = jMax;
                            }
                        } else {
                            EditPreviewInfo previewInfo2 = videoPublishEditModel2.getPreviewInfo();
                            if (previewInfo2 != null && (videoList = previewInfo2.getVideoList()) != null) {
                                Iterator<T> it = videoList.iterator();
                                while (it.hasNext()) {
                                    duration += ((EditVideoSegment) it.next()).getVideoFileInfo().getDuration();
                                }
                            }
                        }
                        creativeMobEvent.appendParam("duration", String.valueOf(duration));
                        creativeMobEvent.appendParam("filter_id_list", VideoPublishEditModel.translateNullFilter(videoPublishEditModel.mCurFilterIds));
                        if (C704590Rde.LIZIZ()) {
                            str2 = ProfileManager.VERSION;
                        } else {
                            str2 = "0";
                        }
                        creativeMobEvent.appendParam("is_hardcode", str2);
                        creativeMobEvent.appendParam("video_quality", C704590Rde.LJIIIZ());
                        creativeMobEvent.appendParam("bitrate", Float.valueOf(C704590Rde.LJIIIIZZ()));
                        VEUtils.VEVideoFileInfo vEVideoFileInfo2 = vEVideoFileInfoOrNull;
                        if (vEVideoFileInfo2 != null) {
                            i2 = vEVideoFileInfo2.bitrate;
                        } else {
                            i2 = 0;
                        }
                        creativeMobEvent.appendParam("file_bitrate", i2);
                        creativeMobEvent.appendParam("resolution", videoPublishEditModel.getVideoResolution());
                        creativeMobEvent.appendParam("content_type", VideoEditPageMobHelper.LJIIIIZZ(videoPublishEditModel));
                        creativeMobEvent.appendParam("content_source", VideoEditPageMobHelper.LJII(videoPublishEditModel));
                        creativeMobEvent.appendParam("prop_list", videoPublishEditModel.getStickers());
                        creativeMobEvent.appendParam("is_infini", 0);
                        C0T5S c0t5s2 = c0t5s;
                        int i4 = -1;
                        if (c0t5s2 != null) {
                            objValueOf = Float.valueOf(c0t5s2.LIZ);
                        } else {
                            objValueOf = -1;
                        }
                        creativeMobEvent.appendParam("fps", objValueOf);
                        C0T5S c0t5s3 = c0t5s;
                        if (c0t5s3 != null) {
                            i3 = c0t5s3.LIZIZ;
                        } else {
                            i3 = -1;
                        }
                        creativeMobEvent.appendParam("lag_count", i3);
                        C0T5S c0t5s4 = c0t5s;
                        if (c0t5s4 != null) {
                            objValueOf2 = Float.valueOf(c0t5s4.LIZLLL);
                        } else {
                            objValueOf2 = -1;
                        }
                        creativeMobEvent.appendParam("lag_total_duration", objValueOf2);
                        C0T5S c0t5s5 = c0t5s;
                        if (c0t5s5 != null) {
                            i4 = c0t5s5.LIZJ;
                        }
                        creativeMobEvent.appendParam("serious_lag_count", i4);
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        }, 7));
    }

    public static final void LJLIL(final boolean z, final boolean z2, String str, final IEditDataDelegate editData) {
        Intrinsics.checkNotNullParameter(editData, "editData");
        final String strLJIIL = LJIIL(str, editData.LJLLILLLL().LJJI());
        final InterfaceC737870SqE shortVideoContext = editData.getShortVideoContext();
        Pair<Integer, Integer> pairLIZJ = editData.getMobData().LIZJ();
        if (pairLIZJ == null) {
            pairLIZJ = new Pair<>(0, 0);
        }
        final int iIntValue = pairLIZJ.getFirst().intValue();
        final int iIntValue2 = pairLIZJ.getSecond().intValue();
        CreativeMonitorExperiment.LJII("tone_cancel", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper$mobOnToneCancel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str2;
                String str3;
                int i;
                FlashMobInfoStruct flashMobInfoStruct;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_source", editData.getMobData().getContentSource());
                creativeMobEvent.appendParam("content_type", editData.getMobData().getContentType());
                creativeMobEvent.appendParam("creation_id", shortVideoContext.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("text_type", strLJIIL);
                if (TextUtils.equals(strLJIIL, "flash_mob_mode")) {
                    InteractStickerStruct flashMobStruct = editData.getShortVideoContext().getEditReportModel().getFlashMobStruct();
                    if (flashMobStruct != null && (flashMobInfoStruct = flashMobStruct.flashMobInfo) != null && flashMobInfoStruct.isJoinMode()) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    creativeMobEvent.appendParam("is_initiator", i ^ 1);
                }
                if (z) {
                    str2 = "clip_edit_page";
                } else {
                    str2 = "video_edit_page";
                }
                creativeMobEvent.appendParam("enter_from", str2);
                VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
                creativeMobEvent.appendParam("is_change_tone", z2 ? 1 : 0);
                creativeMobEvent.appendParam("mix_type", C677710QbO.LIZ(iIntValue, iIntValue2, 0));
                if (editData.getShortVideoContext().getEditReportModel().getRealFromDraft()) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                creativeMobEvent.appendParam("is_draft", str3);
                creativeMobEvent.appendParam("is_sync_page", AdvancedEditMobHelperKt.LIZ);
                creativeMobEvent.appendParam("is_multi_content", editData.getMobData().LIZ());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJZ(ShortVideoContext model, String toolType, String str, int i) {
        if ((i & 4) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(toolType, "toolType");
        if (C701330RWe.LJJJJI(model)) {
            final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", model.getEditReportModel().getEnterFrom());
            eventMapBuilderNewBuilder.appendParam("enter_method", model.getEditReportModel().getEnterMethod());
            eventMapBuilderNewBuilder.appendParam("shoot_way", model.getEditReportModel().getShootWay());
            eventMapBuilderNewBuilder.appendParam("tool_type", toolType);
            MobUtilsKt.LJJIJIL(eventMapBuilderNewBuilder, model.U6);
            MobUtilsKt.LJJJ(eventMapBuilderNewBuilder, model);
            if (str != null) {
                eventMapBuilderNewBuilder.appendParam("to_status", str);
            }
            CreativeMonitorExperiment.LJII("shoot_tool_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper$mobShootToolClick$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static final void LJJIIZ(CreationData data, int i, boolean z, String enterMethod) {
        String enterFrom;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        InfiniMobUtils.Companion.EventBuilder eventBuilderLIZ = InfiniMobUtils.Companion.LIZ(data);
        eventBuilderLIZ.LJIIIIZZ();
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(eventBuilderLIZ.LIZIZ);
        if (ArraysKt___ArraysKt.contains(new String[]{"comment_album_panel", "comment_picture", "comment_publish_card", "comment_shoot_page", "comment_shoot_page_upload"}, data.getEditReportModel().getEnterFrom())) {
            enterFrom = data.getEditReportModel().getEnterFrom();
        } else {
            enterFrom = "video_edit_page";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("shoot_way", data.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("content_type", CreationReviewerExtKt.LJJIL(data));
        eventMapBuilderNewBuilder.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(data));
        eventMapBuilderNewBuilder.appendParam("creation_id", data.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("pic_location", i);
        eventMapBuilderNewBuilder.appendParam("material_location", i);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_auto", str);
        eventMapBuilderNewBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(data));
        CreativeMonitorExperiment.LJII("camera_multi_photo_slide", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper$mobCameraMultiPhotoSlide$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJJLIIIJ(boolean z, String failureReason, String elapsedTime, VideoPublishEditModel mModel) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        Intrinsics.checkNotNullParameter(elapsedTime, "elapsedTime");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilderNewBuilder.appendParam("status", !z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("fail_reason", failureReason);
        eventMapBuilderNewBuilder.appendParam("duration", elapsedTime);
        eventMapBuilderNewBuilder.appendParam("save_local_creation_type", mModel.getSaveLocalModel().getSaveLocalCreationType());
        eventMapBuilderNewBuilder.appendParam("save_local_type", mModel.getSaveLocalModel().getSaveLocalType());
        eventMapBuilderNewBuilder.appendParam("has_edit", mModel.getSaveLocalModel().getHasEdit());
        if (mModel.getSaveLocalModel().getCreationDuration() != null) {
            eventMapBuilderNewBuilder.appendParam("creation_duration", mModel.getSaveLocalModel().getCreationDuration());
        }
        if (Intrinsics.areEqual(mModel.getSaveLocalModel().getHasEdit(), C0S82.LIZ)) {
            eventMapBuilderNewBuilder.appendParam("edit_operations", mModel.getSaveLocalModel().getEditOperations());
        }
        Long lValueOf2 = null;
        if (mModel.getSaveLocalModel().getStartLoadingTime() != null && mModel.getSaveLocalModel().getEndCheckPermissionTime() != null) {
            Long startLoadingTime = mModel.getSaveLocalModel().getStartLoadingTime();
            if (startLoadingTime != null) {
                long jLongValue = startLoadingTime.longValue();
                Long endCheckPermissionTime = mModel.getSaveLocalModel().getEndCheckPermissionTime();
                Intrinsics.checkNotNull(endCheckPermissionTime);
                lValueOf = Long.valueOf(jLongValue - endCheckPermissionTime.longValue());
            } else {
                lValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("check_permission_to_loading_duration", String.valueOf(lValueOf));
        }
        if (mModel.getSaveLocalModel().getStartDownloadTime() != null && mModel.getSaveLocalModel().getStartLoadingTime() != null) {
            Long startDownloadTime = mModel.getSaveLocalModel().getStartDownloadTime();
            if (startDownloadTime != null) {
                long jLongValue2 = startDownloadTime.longValue();
                Long startLoadingTime2 = mModel.getSaveLocalModel().getStartLoadingTime();
                Intrinsics.checkNotNull(startLoadingTime2);
                lValueOf2 = Long.valueOf(jLongValue2 - startLoadingTime2.longValue());
            }
            eventMapBuilderNewBuilder.appendParam("loading_to_mission_start_duration", String.valueOf(lValueOf2));
        }
        if (z) {
            if (mModel.getSaveLocalModel().getCompileDuration() != null) {
                eventMapBuilderNewBuilder.appendParam("compile_duration", mModel.getSaveLocalModel().getCompileDuration());
            }
            if (mModel.getSaveLocalModel().getCopyFileDuration() != null) {
                eventMapBuilderNewBuilder.appendParam("copy_file_duration", mModel.getSaveLocalModel().getCopyFileDuration());
            }
        }
        CreativeMonitorExperiment.LJII("download_status", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper$mobDownloadStatus$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJLJLLL(final String probId, final EditInfoStickerConfigure configure, final C0SX1 c0sx1, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(probId, "probId");
        CreativeMonitorExperiment.LJII("prop_time_set", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper$mobProbTimeSetEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                String str2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("prop_id", probId);
                creativeMobEvent.appendParam("creation_id", configure.LIZ);
                if (c0sx1 == null) {
                    str = "click";
                } else {
                    str = "change";
                }
                creativeMobEvent.appendParam("method", str);
                creativeMobEvent.appendParam("draft_id", configure.LIZIZ);
                creativeMobEvent.appendParam("content_type", configure.LIZLLL);
                creativeMobEvent.appendParam("content_source", configure.LJFF);
                creativeMobEvent.appendParam("shoot_way", configure.LIZJ);
                if (z) {
                    str2 = "edit_post_page";
                } else {
                    str2 = "video_edit_page";
                }
                creativeMobEvent.appendParam("enter_from", str2);
                creativeMobEvent.appendParam("is_diy_prop", z2 ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJLIIL(final IEditDataDelegate editData, final C2237981Cbp c2237981Cbp, final String tabName, final String enterTabMethod, String str) {
        Intrinsics.checkNotNullParameter(editData, "editData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(enterTabMethod, "enterTabMethod");
        final InterfaceC737870SqE shortVideoContext = editData.getShortVideoContext();
        final String strLJIIL = LJIIL(str, editData.LJLLILLLL().LJJI());
        CreativeMonitorExperiment.LJII("text_reading_complete", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper$mobOnTextReadingComplete$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String strLIZ;
                FlashMobInfoStruct flashMobInfoStruct;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_source", editData.getMobData().getContentSource());
                creativeMobEvent.appendParam("content_type", editData.getMobData().getContentType());
                creativeMobEvent.appendParam("creation_id", shortVideoContext.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("text_type", strLJIIL);
                C2237981Cbp c2237981Cbp2 = c2237981Cbp;
                String str2 = null;
                if (c2237981Cbp2 != null) {
                    strLIZ = c2237981Cbp2.LIZ();
                } else {
                    strLIZ = null;
                }
                creativeMobEvent.appendParam("tone_id", strLIZ);
                C2237981Cbp c2237981Cbp3 = c2237981Cbp;
                if (c2237981Cbp3 != null) {
                    str2 = c2237981Cbp3.LIZ;
                }
                creativeMobEvent.appendParam("tone_name", str2);
                creativeMobEvent.appendParam("tab_name", tabName);
                creativeMobEvent.appendParam("enter_tab_method", enterTabMethod);
                if (TextUtils.equals(strLJIIL, "flash_mob_mode")) {
                    InteractStickerStruct flashMobStruct = editData.getShortVideoContext().getEditReportModel().getFlashMobStruct();
                    int i = 0;
                    if (flashMobStruct != null && (flashMobInfoStruct = flashMobStruct.flashMobInfo) != null && flashMobInfoStruct.isJoinMode()) {
                        i = 1;
                    }
                    creativeMobEvent.appendParam("is_initiator", i ^ 1);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJJLIIIJLJLI(int i, VideoPublishEditModel model, Intent intent, VEUtils.VEVideoFileInfo vEVideoFileInfo, String str, C0SFV c0sfv) {
        Intrinsics.checkNotNullParameter(model, "model");
        LJJLIIIJLLLLLLLZ(i, C2268221DjV.LIZ().LJJIIJ().LJJJI(model, null), intent, vEVideoFileInfo, str, c0sfv);
    }

    public static final void LJLJJI(final IEditDataDelegate editData, final boolean z, final String str, final String str2, final String tabName, final String enterTabMethod) {
        Intrinsics.checkNotNullParameter(editData, "editData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(enterTabMethod, "enterTabMethod");
        final InterfaceC737870SqE shortVideoContext = editData.getShortVideoContext();
        Pair<Integer, Integer> pairLIZJ = editData.getMobData().LIZJ();
        if (pairLIZJ == null) {
            pairLIZJ = new Pair<>(0, 0);
        }
        final int iIntValue = pairLIZJ.getFirst().intValue();
        final int iIntValue2 = pairLIZJ.getSecond().intValue();
        CreativeMonitorExperiment.LJII("tone_collect_cancel", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper$mobOnToneCollectCancel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str3;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_source", editData.getMobData().getContentSource());
                creativeMobEvent.appendParam("content_type", editData.getMobData().getContentType());
                creativeMobEvent.appendParam("creation_id", shortVideoContext.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("tone_id", str);
                creativeMobEvent.appendParam("tone_name", str2);
                creativeMobEvent.appendParam("is_selected", !z ? 1 : 0);
                creativeMobEvent.appendParam("tab_name", tabName);
                creativeMobEvent.appendParam("enter_tab_method", enterTabMethod);
                creativeMobEvent.appendParam("mix_type", C677710QbO.LIZ(iIntValue, iIntValue2, 0));
                if (editData.getShortVideoContext().getEditReportModel().getRealFromDraft()) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                creativeMobEvent.appendParam("is_draft", str3);
                creativeMobEvent.appendParam("is_sync_page", AdvancedEditMobHelperKt.LIZ);
                creativeMobEvent.appendParam("is_multi_content", editData.getMobData().LIZ());
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJLIIIL(final IEditDataDelegate editData, final int i, final String enterMethod, final String tabName, final String enterTabMethod, String str, final Integer num) {
        Intrinsics.checkNotNullParameter(editData, "editData");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(enterTabMethod, "enterTabMethod");
        final InterfaceC737870SqE shortVideoContext = editData.getShortVideoContext();
        final String strLJIIL = LJIIL(str, editData.LJLLILLLL().LJJI());
        CreativeMonitorExperiment.LJII("text_reading_panel_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper$mobOnTextReadPanelShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", "video_edit_page");
                creativeMobEvent.appendParam("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_source", editData.getMobData().getContentSource());
                creativeMobEvent.appendParam("content_type", editData.getMobData().getContentType());
                creativeMobEvent.appendParam("creation_id", shortVideoContext.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("text_type", strLJIIL);
                creativeMobEvent.appendParam("tab_name", tabName);
                creativeMobEvent.appendParam("enter_tab_method", enterTabMethod);
                creativeMobEvent.appendParam("time_consume", i);
                creativeMobEvent.appendParam("enter_method", enterMethod);
                creativeMobEvent.appendParam("self_tone_cnt", num);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJLJI(final IEditDataDelegate editData, final boolean z, final String str, final String str2, final String tabName, final String enterTabMethod, final boolean z2, final boolean z3) {
        Intrinsics.checkNotNullParameter(editData, "editData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(enterTabMethod, "enterTabMethod");
        final InterfaceC737870SqE shortVideoContext = editData.getShortVideoContext();
        CreativeMonitorExperiment.LJII("tone_collect", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper$mobOnToneCollect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str3;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_source", editData.getMobData().getContentSource());
                creativeMobEvent.appendParam("content_type", editData.getMobData().getContentType());
                creativeMobEvent.appendParam("creation_id", shortVideoContext.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("tone_id", str);
                creativeMobEvent.appendParam("tone_name", str2);
                creativeMobEvent.appendParam("is_selected", !z ? 1 : 0);
                creativeMobEvent.appendParam("tab_name", tabName);
                creativeMobEvent.appendParam("enter_tab_method", enterTabMethod);
                if (z2) {
                    str3 = "clip_edit_page";
                } else {
                    str3 = "video_edit_page";
                }
                creativeMobEvent.appendParam("enter_from", str3);
                VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
                creativeMobEvent.appendParam("is_change_tone", z3 ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJLILLLLZI(final IEditDataDelegate editData, final boolean z, final String str, final String str2, final String tabName, final String enterTabMethod, String str3, final boolean z2, final boolean z3, final Boolean bool) {
        Intrinsics.checkNotNullParameter(editData, "editData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(enterTabMethod, "enterTabMethod");
        final InterfaceC737870SqE shortVideoContext = editData.getShortVideoContext();
        Pair<Integer, Integer> pairLIZJ = editData.getMobData().LIZJ();
        if (pairLIZJ == null) {
            pairLIZJ = new Pair<>(0, 0);
        }
        final int iIntValue = pairLIZJ.getFirst().intValue();
        final int iIntValue2 = pairLIZJ.getSecond().intValue();
        final String strLJIIL = LJIIL(str3, editData.LJLLILLLL().LJJI());
        CreativeMonitorExperiment.LJFF("tone_click", C0T61.LJ(editData), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper$mobOnToneClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str4;
                String str5;
                int i;
                FlashMobInfoStruct flashMobInfoStruct;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_source", editData.getMobData().getContentSource());
                creativeMobEvent.appendParam("content_type", editData.getMobData().getContentType());
                creativeMobEvent.appendParam("creation_id", shortVideoContext.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("text_type", strLJIIL);
                creativeMobEvent.appendParam("tone_id", str);
                creativeMobEvent.appendParam("tone_name", str2);
                creativeMobEvent.appendParam("is_select", !z ? 1 : 0);
                creativeMobEvent.appendParam("is_selected", !z ? 1 : 0);
                creativeMobEvent.appendParam("tab_name", tabName);
                creativeMobEvent.appendParam("enter_tab_method", enterTabMethod);
                VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
                creativeMobEvent.appendParam("is_change_tone", z3 ? 1 : 0);
                if (z2) {
                    str4 = "clip_edit_page";
                } else {
                    str4 = "video_edit_page";
                }
                creativeMobEvent.appendParam("enter_from", str4);
                if (TextUtils.equals(strLJIIL, "flash_mob_mode")) {
                    InteractStickerStruct flashMobStruct = editData.getShortVideoContext().getEditReportModel().getFlashMobStruct();
                    if (flashMobStruct != null && (flashMobInfoStruct = flashMobStruct.flashMobInfo) != null && flashMobInfoStruct.isJoinMode()) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    creativeMobEvent.appendParam("is_initiator", i ^ 1);
                }
                creativeMobEvent.appendParam("mix_type", C677710QbO.LIZ(iIntValue, iIntValue2, 0));
                boolean realFromDraft = editData.getShortVideoContext().getEditReportModel().getRealFromDraft();
                String str6 = ProfileManager.VERSION;
                if (!realFromDraft) {
                    str5 = "0";
                } else {
                    str5 = ProfileManager.VERSION;
                }
                creativeMobEvent.appendParam("is_draft", str5);
                creativeMobEvent.appendParam("is_sync_page", AdvancedEditMobHelperKt.LIZ);
                creativeMobEvent.appendParam("is_multi_content", editData.getMobData().LIZ());
                if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    str6 = "0";
                }
                creativeMobEvent.appendParam("is_self_tone", str6);
                return Unit.INSTANCE;
            }
        });
    }
}
