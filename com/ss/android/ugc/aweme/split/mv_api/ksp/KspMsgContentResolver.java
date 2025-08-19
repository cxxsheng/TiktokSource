package com.ss.android.ugc.aweme.split.mv_api.ksp;

import X.C0MK4;
import X.C0MK5;
import X.C0MK7;
import X.C0MK8;
import X.C0MKB;
import X.C0MKC;
import X.C0MKD;
import X.C0MKE;
import X.C0MKF;
import X.C0MKG;
import X.C0MKH;
import X.C0MKI;
import X.C0MKJ;
import X.C0MKK;
import X.C0MKL;
import X.C0MKM;
import X.C0MKV;
import X.C0MLE;
import X.C0MLU;
import X.C0MMT;
import X.C0MN0;
import X.C0MNC;
import X.C0MNU;
import X.C0MO8;
import X.C0MON;
import X.C0MP3;
import X.C0MP4;
import X.C0MS4;
import X.C0MS5;
import X.C0MS7;
import X.C0MS8;
import X.C0MT2;
import X.C0MT3;
import X.C0MT4;
import X.C0MT5;
import X.C0MT6;
import X.C0MT7;
import X.C0MT8;
import X.C0MT9;
import X.C0MTA;
import X.C0MTB;
import X.C0MTC;
import X.C0MTF;
import X.C0MTI;
import X.C0MTJ;
import X.C0MTK;
import X.C0MTL;
import X.C0MTO;
import X.C0MTR;
import X.C0MTS;
import X.C0MTT;
import X.C0MTW;
import X.C0MTZ;
import X.C0MU0;
import X.C0MU1;
import X.C0MU7;
import X.C0MU8;
import X.C0MU9;
import X.C0MUA;
import X.C0MUJ;
import X.C0MUM;
import X.C0MUN;
import X.C0MUO;
import X.C0MUR;
import X.C0MUS;
import X.C0MUT;
import X.C0MUU;
import X.C0MUV;
import X.C0MUW;
import X.C0MUX;
import X.C0MUY;
import X.C0MV6;
import X.C0MV9;
import X.C0MVC;
import X.C0MVV;
import X.C0MX6;
import X.C0MXD;
import X.C0MXE;
import X.C0MXR;
import X.C0MY0;
import X.C0MYE;
import X.C0MYF;
import X.C0MYG;
import X.C1703790uKU;
import X.C1730500v1Z;
import X.C1730850v28;
import X.C570770MKa;
import X.C570860MKj;
import X.C570910MKo;
import X.C570990MKw;
import X.C571000MKx;
import X.C571010MKy;
import X.C571020MKz;
import X.C571140MLl;
import X.C571210MLs;
import X.C571220MLt;
import X.C571340MMf;
import X.C571350MMg;
import X.C571470MMs;
import X.C571480MMt;
import X.C571540MMz;
import X.C571550MNa;
import X.C571650MNk;
import X.C571730MNs;
import X.C571820MOb;
import X.C571860MOf;
import X.C571980MOr;
import X.C572990MSo;
import X.C573000MSp;
import X.C573130MTc;
import X.C573140MTd;
import X.C573150MTe;
import X.C573160MTf;
import X.C573170MTg;
import X.C573210MTk;
import X.C573260MTp;
import X.C573300MTt;
import X.C573310MTu;
import X.C573320MTv;
import X.C573360MTz;
import X.C573380MUb;
import X.C573420MUf;
import X.C573430MUg;
import X.C573440MUh;
import X.C573510MUo;
import X.C573520MUp;
import X.C573610MUy;
import X.C573630MVa;
import X.C573640MVb;
import X.C573740MVl;
import X.C573750MVm;
import X.C573980MWj;
import X.C573990MWk;
import X.C574330MXs;
import X.C574340MXt;
import X.C574430MYc;
import X.C574600MYt;
import X.C574610MYu;
import X.C574650MYy;
import X.C575170MaO;
import X.C581360MkN;
import X.InterfaceC573180MTh;
import com.bytedance.crash.Ensure;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.NewYearCelebrateContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.coupon.model.ShareEnterPriseCouponContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.OfficialIdentityInfoContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.dynamic.model.IMDynamicCardContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.model.GroupMuteGuideContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.model.JoinFansGroupContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.model.FeedVoipShareContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.onecard.model.ImOneCardViewContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.sayhello.PromptCreateFansGroupContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.setmanager.SetManagerContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.SubscribeContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.update.VideoUpdateTipsContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.urge.UrgeLeaveContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.welcomewords.WelcomeWordsCardContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.model.VideoRedEnvelopeNewYearContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.model.XPlanHandContent;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioContent;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioNewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChatWallpaperCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CollectCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommandShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentPageReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommonLinkCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommonRedEnvelopeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CreatorBatchManagementInviteFansContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangePictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupAnnouncementContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupQuestionInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HotspotCommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveAdvancedNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveChannelShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveFansGroupOwnerInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ModularNoticeReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RecommendGroupInviteCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SetUpGroupInvitePasswordContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareChallengeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCollectsContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCompilationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCouponContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareEmojiResourceContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareFansCouponContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodWindowContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodWindowV3Content;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLocationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMusicContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePlayletContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiRankContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareRankingListContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareStickerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareTemplateContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareTrendsContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareVsLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebFromThirdContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StickerEmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.XPlanCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.XPlanOeVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.thread.ThreadRootMessageDividerContent;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.split.mv_lib.msg.IMsgContentCollect;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class KspMsgContentResolver {
    public static final KspMsgContentResolver LIZ = new KspMsgContentResolver();
    public static final Map<Integer, Function2<Message, Boolean, Object>> LIZIZ = new LinkedHashMap();
    public static final Map<Integer, List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>>> LIZJ;
    public static final Map<Class<?>, Class<?>> LIZLLL;
    public static final Map<Integer, Class<?>> LJ;
    public static final List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>> LJFF;
    public static final List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>> LJI;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZJ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LIZLLL = linkedHashMap2;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LJ = linkedHashMap3;
        new LinkedHashMap();
        new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        LJFF = arrayList;
        ArrayList arrayList2 = new ArrayList();
        LJI = arrayList2;
        Message message = C0MXR.LIZJ;
        Message messageLIZ = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ, "<get-stubMessage>(...)");
        arrayList.add(TuplesKt.to(new C0MT5(messageLIZ), AFLambdaS426S0000000_13.get$arr$(164)));
        linkedHashMap2.put(C0MT5.class, SystemContent.class);
        linkedHashMap3.put(1, SystemContent.class);
        Message messageLIZ2 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ2, "<get-stubMessage>(...)");
        arrayList.add(TuplesKt.to(new C0MNU(messageLIZ2), AFLambdaS426S0000000_13.get$arr$(CameraPositionSearchWaitTime.DEFAULT)));
        linkedHashMap2.put(C0MNU.class, BaseContent.class);
        Message messageLIZ3 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ3, "<get-stubMessage>(...)");
        arrayList.add(TuplesKt.to(new C0MKV(messageLIZ3), AFLambdaS426S0000000_13.get$arr$(211)));
        linkedHashMap2.put(C0MKV.class, SystemContent.class);
        linkedHashMap3.put(1, SystemContent.class);
        Message messageLIZ4 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ4, "<get-stubMessage>(...)");
        arrayList.add(TuplesKt.to(new C573360MTz(messageLIZ4), AFLambdaS426S0000000_13.get$arr$(222)));
        linkedHashMap2.put(C573360MTz.class, SystemContent.class);
        Message messageLIZ5 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ5, "<get-stubMessage>(...)");
        arrayList.add(TuplesKt.to(new C574430MYc(messageLIZ5), AFLambdaS426S0000000_13.get$arr$(233)));
        linkedHashMap2.put(C574430MYc.class, TextContent.class);
        Message messageLIZ6 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ6, "<get-stubMessage>(...)");
        arrayList.add(TuplesKt.to(new C0MS7(messageLIZ6), AFLambdaS426S0000000_13.get$arr$(244)));
        linkedHashMap2.put(C0MS7.class, BaseContent.class);
        Message messageLIZ7 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ7, "<get-stubMessage>(...)");
        arrayList.add(TuplesKt.to(new C0MTA(messageLIZ7), AFLambdaS426S0000000_13.get$arr$(255)));
        linkedHashMap2.put(C0MTA.class, TextContent.class);
        Message messageLIZ8 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ8, "<get-stubMessage>(...)");
        arrayList.add(TuplesKt.to(new C0MS8(messageLIZ8), AFLambdaS426S0000000_13.get$arr$(266)));
        linkedHashMap2.put(C0MS8.class, BaseContent.class);
        Message messageLIZ9 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ9, "<get-stubMessage>(...)");
        arrayList.add(TuplesKt.to(new C581360MkN(messageLIZ9), AFLambdaS426S0000000_13.get$arr$(277)));
        linkedHashMap2.put(C581360MkN.class, SystemContent.class);
        linkedHashMap3.put(1, SystemContent.class);
        Message messageLIZ10 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ10, "<get-stubMessage>(...)");
        arrayList.add(TuplesKt.to(new C571820MOb(messageLIZ10), AFLambdaS426S0000000_13.get$arr$(64)));
        linkedHashMap2.put(C571820MOb.class, SystemContent.class);
        linkedHashMap3.put(1, SystemContent.class);
        Message messageLIZ11 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ11, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C575170MaO(messageLIZ11), AFLambdaS426S0000000_13.get$arr$(75)));
        if (linkedHashMap.get(155) == null) {
            linkedHashMap.put(155, new ArrayList());
        }
        List list = (List) linkedHashMap.get(155);
        if (list != null) {
            Message messageLIZ12 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ12, "<get-stubMessage>(...)");
            list.add(TuplesKt.to(new C575170MaO(messageLIZ12), AFLambdaS426S0000000_13.get$arr$(86)));
        }
        linkedHashMap2.put(C575170MaO.class, AIPlogMsgContent.class);
        linkedHashMap3.put(155, AIPlogMsgContent.class);
        Message messageLIZ13 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ13, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MUJ(messageLIZ13), AFLambdaS426S0000000_13.get$arr$(97)));
        if (linkedHashMap.get(183) == null) {
            linkedHashMap.put(183, new ArrayList());
        }
        List list2 = (List) linkedHashMap.get(183);
        if (list2 != null) {
            Message messageLIZ14 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ14, "<get-stubMessage>(...)");
            list2.add(TuplesKt.to(new C0MUJ(messageLIZ14), AFLambdaS426S0000000_13.get$arr$(108)));
        }
        linkedHashMap2.put(C0MUJ.class, ShareTemplateContent.class);
        linkedHashMap3.put(183, ShareTemplateContent.class);
        Message messageLIZ15 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ15, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MT2(messageLIZ15), AFLambdaS426S0000000_13.get$arr$(119)));
        if (linkedHashMap.get(166) == null) {
            linkedHashMap.put(166, new ArrayList());
        }
        List list3 = (List) linkedHashMap.get(166);
        if (list3 != null) {
            Message messageLIZ16 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ16, "<get-stubMessage>(...)");
            list3.add(TuplesKt.to(new C0MT2(messageLIZ16), AFLambdaS426S0000000_13.get$arr$(130)));
        }
        linkedHashMap2.put(C0MT2.class, FacialGuessContent.class);
        linkedHashMap3.put(166, FacialGuessContent.class);
        Message messageLIZ17 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ17, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MT3(messageLIZ17), AFLambdaS426S0000000_13.get$arr$(141)));
        if (linkedHashMap.get(166) == null) {
            linkedHashMap.put(166, new ArrayList());
        }
        List list4 = (List) linkedHashMap.get(166);
        if (list4 != null) {
            Message messageLIZ18 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ18, "<get-stubMessage>(...)");
            list4.add(TuplesKt.to(new C0MT3(messageLIZ18), AFLambdaS426S0000000_13.get$arr$(152)));
        }
        linkedHashMap2.put(C0MT3.class, FacialGuessContent.class);
        linkedHashMap3.put(166, FacialGuessContent.class);
        Message messageLIZ19 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ19, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MT4(messageLIZ19), AFLambdaS426S0000000_13.get$arr$(163)));
        if (linkedHashMap.get(166) == null) {
            linkedHashMap.put(166, new ArrayList());
        }
        List list5 = (List) linkedHashMap.get(166);
        if (list5 != null) {
            Message messageLIZ20 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ20, "<get-stubMessage>(...)");
            list5.add(TuplesKt.to(new C0MT4(messageLIZ20), AFLambdaS426S0000000_13.get$arr$(175)));
        }
        linkedHashMap2.put(C0MT4.class, FacialGuessContent.class);
        linkedHashMap3.put(166, FacialGuessContent.class);
        Message messageLIZ21 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ21, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MUA(messageLIZ21), AFLambdaS426S0000000_13.get$arr$(186)));
        if (linkedHashMap.get(-3) == null) {
            linkedHashMap.put(-3, new ArrayList());
        }
        List list6 = (List) linkedHashMap.get(-3);
        if (list6 != null) {
            Message messageLIZ22 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ22, "<get-stubMessage>(...)");
            list6.add(TuplesKt.to(new C0MUA(messageLIZ22), AFLambdaS426S0000000_13.get$arr$(192)));
        }
        linkedHashMap2.put(C0MUA.class, BaseContent.class);
        linkedHashMap3.put(-3, BaseContent.class);
        Message messageLIZ23 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ23, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MUS(messageLIZ23), AFLambdaS426S0000000_13.get$arr$(193)));
        if (linkedHashMap.get(7) == null) {
            linkedHashMap.put(7, new ArrayList());
        }
        List list7 = (List) linkedHashMap.get(7);
        if (list7 != null) {
            Message messageLIZ24 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ24, "<get-stubMessage>(...)");
            list7.add(TuplesKt.to(new C0MUS(messageLIZ24), AFLambdaS426S0000000_13.get$arr$(194)));
        }
        linkedHashMap2.put(C0MUS.class, TextContent.class);
        linkedHashMap3.put(7, TextContent.class);
        Message messageLIZ25 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ25, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MT6(messageLIZ25), AFLambdaS426S0000000_13.get$arr$(195)));
        if (linkedHashMap.get(7) == null) {
            linkedHashMap.put(7, new ArrayList());
        }
        List list8 = (List) linkedHashMap.get(7);
        if (list8 != null) {
            Message messageLIZ26 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ26, "<get-stubMessage>(...)");
            list8.add(TuplesKt.to(new C0MT6(messageLIZ26), AFLambdaS426S0000000_13.get$arr$(196)));
        }
        linkedHashMap2.put(C0MT6.class, TextContent.class);
        linkedHashMap3.put(7, TextContent.class);
        Message messageLIZ27 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ27, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MV6(messageLIZ27), AFLambdaS426S0000000_13.get$arr$(197)));
        if (linkedHashMap.get(7) == null) {
            linkedHashMap.put(7, new ArrayList());
        }
        List list9 = (List) linkedHashMap.get(7);
        if (list9 != null) {
            Message messageLIZ28 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ28, "<get-stubMessage>(...)");
            list9.add(TuplesKt.to(new C0MV6(messageLIZ28), AFLambdaS426S0000000_13.get$arr$(198)));
        }
        linkedHashMap2.put(C0MV6.class, TextContent.class);
        linkedHashMap3.put(7, TextContent.class);
        Message messageLIZ29 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ29, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MUT(messageLIZ29), AFLambdaS426S0000000_13.get$arr$(199)));
        if (linkedHashMap.get(7) == null) {
            linkedHashMap.put(7, new ArrayList());
        }
        List list10 = (List) linkedHashMap.get(7);
        if (list10 != null) {
            Message messageLIZ30 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ30, "<get-stubMessage>(...)");
            list10.add(TuplesKt.to(new C0MUT(messageLIZ30), AFLambdaS426S0000000_13.get$arr$(201)));
        }
        linkedHashMap2.put(C0MUT.class, TextContent.class);
        linkedHashMap3.put(7, TextContent.class);
        Message messageLIZ31 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ31, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C1730500v1Z(messageLIZ31), AFLambdaS426S0000000_13.get$arr$(202)));
        if (linkedHashMap.get(110) == null) {
            linkedHashMap.put(110, new ArrayList());
        }
        List list11 = (List) linkedHashMap.get(110);
        if (list11 != null) {
            Message messageLIZ32 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ32, "<get-stubMessage>(...)");
            list11.add(TuplesKt.to(new C1730500v1Z(messageLIZ32), AFLambdaS426S0000000_13.get$arr$(203)));
        }
        linkedHashMap2.put(C1730500v1Z.class, ImBulletViewContent.class);
        linkedHashMap3.put(110, ImBulletViewContent.class);
        Message messageLIZ33 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ33, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MO8(messageLIZ33), AFLambdaS426S0000000_13.get$arr$(204)));
        if (linkedHashMap.get(73) == null) {
            linkedHashMap.put(73, new ArrayList());
        }
        List list12 = (List) linkedHashMap.get(73);
        if (list12 != null) {
            Message messageLIZ34 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ34, "<get-stubMessage>(...)");
            list12.add(TuplesKt.to(new C0MO8(messageLIZ34), AFLambdaS426S0000000_13.get$arr$(205)));
        }
        if (linkedHashMap.get(1017) == null) {
            linkedHashMap.put(1017, new ArrayList());
        }
        List list13 = (List) linkedHashMap.get(1017);
        if (list13 != null) {
            Message messageLIZ35 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ35, "<get-stubMessage>(...)");
            list13.add(TuplesKt.to(new C0MO8(messageLIZ35), AFLambdaS426S0000000_13.get$arr$(206)));
        }
        linkedHashMap2.put(C0MO8.class, ChatCallContent.class);
        linkedHashMap3.put(73, ChatCallContent.class);
        linkedHashMap3.put(1017, ChatCallContent.class);
        Message messageLIZ36 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ36, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MKI(messageLIZ36), AFLambdaS426S0000000_13.get$arr$(207)));
        if (linkedHashMap.get(19) == null) {
            linkedHashMap.put(19, new ArrayList());
        }
        List list14 = (List) linkedHashMap.get(19);
        if (list14 != null) {
            Message messageLIZ37 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ37, "<get-stubMessage>(...)");
            list14.add(TuplesKt.to(new C0MKI(messageLIZ37), AFLambdaS426S0000000_13.get$arr$(208)));
        }
        linkedHashMap2.put(C0MKI.class, ShareChallengeContent.class);
        linkedHashMap3.put(19, ShareChallengeContent.class);
        Message messageLIZ38 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ38, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MK7(messageLIZ38), AFLambdaS426S0000000_13.get$arr$(209)));
        if (linkedHashMap.get(19) == null) {
            linkedHashMap.put(19, new ArrayList());
        }
        List list15 = (List) linkedHashMap.get(19);
        if (list15 != null) {
            Message messageLIZ39 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ39, "<get-stubMessage>(...)");
            list15.add(TuplesKt.to(new C0MK7(messageLIZ39), AFLambdaS426S0000000_13.get$arr$(210)));
        }
        linkedHashMap2.put(C0MK7.class, ShareChallengeContent.class);
        linkedHashMap3.put(19, ShareChallengeContent.class);
        Message messageLIZ40 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ40, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MU9(messageLIZ40), AFLambdaS426S0000000_13.get$arr$(212)));
        if (linkedHashMap.get(118) == null) {
            linkedHashMap.put(118, new ArrayList());
        }
        List list16 = (List) linkedHashMap.get(118);
        if (list16 != null) {
            Message messageLIZ41 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ41, "<get-stubMessage>(...)");
            list16.add(TuplesKt.to(new C0MU9(messageLIZ41), AFLambdaS426S0000000_13.get$arr$(213)));
        }
        linkedHashMap2.put(C0MU9.class, ExchangeAnswerContent.class);
        linkedHashMap3.put(118, ExchangeAnswerContent.class);
        Message messageLIZ42 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ42, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C571550MNa(messageLIZ42), AFLambdaS426S0000000_13.get$arr$(214)));
        if (linkedHashMap.get(105) == null) {
            linkedHashMap.put(105, new ArrayList());
        }
        List list17 = (List) linkedHashMap.get(105);
        if (list17 != null) {
            Message messageLIZ43 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ43, "<get-stubMessage>(...)");
            list17.add(TuplesKt.to(new C571550MNa(messageLIZ43), AFLambdaS426S0000000_13.get$arr$(215)));
        }
        linkedHashMap2.put(C571550MNa.class, CommentShareContent.class);
        linkedHashMap3.put(105, CommentShareContent.class);
        Message messageLIZ44 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ44, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C571650MNk(messageLIZ44), AFLambdaS426S0000000_13.get$arr$(216)));
        if (linkedHashMap.get(120) == null) {
            linkedHashMap.put(120, new ArrayList());
        }
        List list18 = (List) linkedHashMap.get(120);
        if (list18 != null) {
            Message messageLIZ45 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ45, "<get-stubMessage>(...)");
            list18.add(TuplesKt.to(new C571650MNk(messageLIZ45), AFLambdaS426S0000000_13.get$arr$(217)));
        }
        linkedHashMap2.put(C571650MNk.class, HotspotCommentShareContent.class);
        linkedHashMap3.put(120, HotspotCommentShareContent.class);
        Message messageLIZ46 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ46, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MN0(messageLIZ46), AFLambdaS426S0000000_13.get$arr$(218)));
        if (linkedHashMap.get(71) == null) {
            linkedHashMap.put(71, new ArrayList());
        }
        List list19 = (List) linkedHashMap.get(71);
        if (list19 != null) {
            Message messageLIZ47 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ47, "<get-stubMessage>(...)");
            list19.add(TuplesKt.to(new C0MN0(messageLIZ47), AFLambdaS426S0000000_13.get$arr$(219)));
        }
        linkedHashMap2.put(C0MN0.class, ShareCompilationContent.class);
        linkedHashMap3.put(71, ShareCompilationContent.class);
        Message messageLIZ48 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ48, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C571540MMz(messageLIZ48), AFLambdaS426S0000000_13.get$arr$(220)));
        if (linkedHashMap.get(71) == null) {
            linkedHashMap.put(71, new ArrayList());
        }
        List list20 = (List) linkedHashMap.get(71);
        if (list20 != null) {
            Message messageLIZ49 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ49, "<get-stubMessage>(...)");
            list20.add(TuplesKt.to(new C571540MMz(messageLIZ49), AFLambdaS426S0000000_13.get$arr$(221)));
        }
        linkedHashMap2.put(C571540MMz.class, ShareCompilationContent.class);
        linkedHashMap3.put(71, ShareCompilationContent.class);
        Message messageLIZ50 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ50, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C571470MMs(messageLIZ50), AFLambdaS426S0000000_13.get$arr$(223)));
        if (linkedHashMap.get(86) == null) {
            linkedHashMap.put(86, new ArrayList());
        }
        List list21 = (List) linkedHashMap.get(86);
        if (list21 != null) {
            Message messageLIZ51 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ51, "<get-stubMessage>(...)");
            list21.add(TuplesKt.to(new C571470MMs(messageLIZ51), AFLambdaS426S0000000_13.get$arr$(224)));
        }
        linkedHashMap2.put(C571470MMs.class, SharePlayletContent.class);
        linkedHashMap3.put(86, SharePlayletContent.class);
        Message messageLIZ52 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ52, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C571480MMt(messageLIZ52), AFLambdaS426S0000000_13.get$arr$(225)));
        if (linkedHashMap.get(86) == null) {
            linkedHashMap.put(86, new ArrayList());
        }
        List list22 = (List) linkedHashMap.get(86);
        if (list22 != null) {
            Message messageLIZ53 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ53, "<get-stubMessage>(...)");
            list22.add(TuplesKt.to(new C571480MMt(messageLIZ53), AFLambdaS426S0000000_13.get$arr$(226)));
        }
        linkedHashMap2.put(C571480MMt.class, SharePlayletContent.class);
        linkedHashMap3.put(86, SharePlayletContent.class);
        Message messageLIZ54 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ54, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C573430MUg(messageLIZ54), AFLambdaS426S0000000_13.get$arr$(227)));
        if (linkedHashMap.get(94) == null) {
            linkedHashMap.put(94, new ArrayList());
        }
        List list23 = (List) linkedHashMap.get(94);
        if (list23 != null) {
            Message messageLIZ55 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ55, "<get-stubMessage>(...)");
            list23.add(TuplesKt.to(new C573430MUg(messageLIZ55), AFLambdaS426S0000000_13.get$arr$(228)));
        }
        linkedHashMap2.put(C573430MUg.class, ShareEnterPriseCouponContent.class);
        linkedHashMap3.put(94, ShareEnterPriseCouponContent.class);
        Message messageLIZ56 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ56, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C573440MUh(messageLIZ56), AFLambdaS426S0000000_13.get$arr$(229)));
        if (linkedHashMap.get(80) == null) {
            linkedHashMap.put(80, new ArrayList());
        }
        List list24 = (List) linkedHashMap.get(80);
        if (list24 != null) {
            Message messageLIZ57 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ57, "<get-stubMessage>(...)");
            list24.add(TuplesKt.to(new C573440MUh(messageLIZ57), AFLambdaS426S0000000_13.get$arr$(230)));
        }
        linkedHashMap2.put(C573440MUh.class, ShareFansCouponContent.class);
        linkedHashMap3.put(80, ShareFansCouponContent.class);
        Message messageLIZ58 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ58, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MUR(messageLIZ58), AFLambdaS426S0000000_13.get$arr$(231)));
        if (linkedHashMap.get(7) == null) {
            linkedHashMap.put(7, new ArrayList());
        }
        List list25 = (List) linkedHashMap.get(7);
        if (list25 != null) {
            Message messageLIZ59 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ59, "<get-stubMessage>(...)");
            list25.add(TuplesKt.to(new C0MUR(messageLIZ59), AFLambdaS426S0000000_13.get$arr$(232)));
        }
        linkedHashMap2.put(C0MUR.class, TextContent.class);
        linkedHashMap3.put(7, TextContent.class);
        Message messageLIZ60 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ60, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MKB(messageLIZ60), AFLambdaS426S0000000_13.get$arr$(234)));
        if (linkedHashMap.get(103) == null) {
            linkedHashMap.put(103, new ArrayList());
        }
        List list26 = (List) linkedHashMap.get(103);
        if (list26 != null) {
            Message messageLIZ61 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ61, "<get-stubMessage>(...)");
            list26.add(TuplesKt.to(new C0MKB(messageLIZ61), AFLambdaS426S0000000_13.get$arr$(235)));
        }
        linkedHashMap2.put(C0MKB.class, OfficialIdentityInfoContent.class);
        linkedHashMap3.put(103, OfficialIdentityInfoContent.class);
        Message messageLIZ62 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ62, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MON(messageLIZ62), AFLambdaS426S0000000_13.get$arr$(236)));
        if (linkedHashMap.get(103) == null) {
            linkedHashMap.put(103, new ArrayList());
        }
        List list27 = (List) linkedHashMap.get(103);
        if (list27 != null) {
            Message messageLIZ63 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ63, "<get-stubMessage>(...)");
            list27.add(TuplesKt.to(new C0MON(messageLIZ63), AFLambdaS426S0000000_13.get$arr$(237)));
        }
        linkedHashMap2.put(C0MON.class, OfficialIdentityInfoContent.class);
        linkedHashMap3.put(103, OfficialIdentityInfoContent.class);
        Message messageLIZ64 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ64, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C1703790uKU(messageLIZ64), AFLambdaS426S0000000_13.get$arr$(238)));
        if (linkedHashMap.get(100) == null) {
            linkedHashMap.put(100, new ArrayList());
        }
        List list28 = (List) linkedHashMap.get(100);
        if (list28 != null) {
            Message messageLIZ65 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ65, "<get-stubMessage>(...)");
            list28.add(TuplesKt.to(new C1703790uKU(messageLIZ65), AFLambdaS426S0000000_13.get$arr$(239)));
        }
        linkedHashMap2.put(C1703790uKU.class, IMDynamicCardContent.class);
        linkedHashMap3.put(100, IMDynamicCardContent.class);
        Message messageLIZ66 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ66, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C1730850v28(messageLIZ66), AFLambdaS426S0000000_13.get$arr$(ReportExperiment.MASK_REPORT)));
        if (linkedHashMap.get(5) == null) {
            linkedHashMap.put(5, new ArrayList());
        }
        List list29 = (List) linkedHashMap.get(5);
        if (list29 != null) {
            Message messageLIZ67 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ67, "<get-stubMessage>(...)");
            list29.add(TuplesKt.to(new C1730850v28(messageLIZ67), AFLambdaS426S0000000_13.get$arr$(241)));
        }
        linkedHashMap2.put(C1730850v28.class, EmojiContent.class);
        linkedHashMap3.put(5, EmojiContent.class);
        Message messageLIZ68 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ68, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C573990MWk(messageLIZ68), AFLambdaS426S0000000_13.get$arr$(242)));
        if (linkedHashMap.get(5) == null) {
            linkedHashMap.put(5, new ArrayList());
        }
        List list30 = (List) linkedHashMap.get(5);
        if (list30 != null) {
            Message messageLIZ69 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ69, "<get-stubMessage>(...)");
            list30.add(TuplesKt.to(new C573990MWk(messageLIZ69), AFLambdaS426S0000000_13.get$arr$(243)));
        }
        linkedHashMap2.put(C573990MWk.class, EmojiContent.class);
        linkedHashMap3.put(5, EmojiContent.class);
        Message messageLIZ70 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ70, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MP4(messageLIZ70), AFLambdaS426S0000000_13.get$arr$(245)));
        if (linkedHashMap.get(1011) == null) {
            linkedHashMap.put(1011, new ArrayList());
        }
        List list31 = (List) linkedHashMap.get(1011);
        if (list31 != null) {
            Message messageLIZ71 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ71, "<get-stubMessage>(...)");
            list31.add(TuplesKt.to(new C0MP4(messageLIZ71), AFLambdaS426S0000000_13.get$arr$(246)));
        }
        if (linkedHashMap.get(1002) == null) {
            linkedHashMap.put(1002, new ArrayList());
        }
        List list32 = (List) linkedHashMap.get(1002);
        if (list32 != null) {
            Message messageLIZ72 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ72, "<get-stubMessage>(...)");
            list32.add(TuplesKt.to(new C0MP4(messageLIZ72), AFLambdaS426S0000000_13.get$arr$(247)));
        }
        if (linkedHashMap.get(9997) == null) {
            linkedHashMap.put(9997, new ArrayList());
        }
        List list33 = (List) linkedHashMap.get(9997);
        if (list33 != null) {
            Message messageLIZ73 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ73, "<get-stubMessage>(...)");
            list33.add(TuplesKt.to(new C0MP4(messageLIZ73), AFLambdaS426S0000000_13.get$arr$(248)));
        }
        if (linkedHashMap.get(1010) == null) {
            linkedHashMap.put(1010, new ArrayList());
        }
        List list34 = (List) linkedHashMap.get(1010);
        if (list34 != null) {
            Message messageLIZ74 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ74, "<get-stubMessage>(...)");
            list34.add(TuplesKt.to(new C0MP4(messageLIZ74), AFLambdaS426S0000000_13.get$arr$(249)));
        }
        linkedHashMap2.put(C0MP4.class, SayHelloContent.class);
        linkedHashMap3.put(1011, SayHelloContent.class);
        linkedHashMap3.put(1002, SayHelloContent.class);
        linkedHashMap3.put(9997, SayHelloContent.class);
        linkedHashMap3.put(1010, SayHelloContent.class);
        Message messageLIZ75 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ75, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MXD(messageLIZ75), AFLambdaS426S0000000_13.get$arr$(250)));
        if (linkedHashMap.get(1001) == null) {
            linkedHashMap.put(1001, new ArrayList());
        }
        List list35 = (List) linkedHashMap.get(1001);
        if (list35 != null) {
            Message messageLIZ76 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ76, "<get-stubMessage>(...)");
            list35.add(TuplesKt.to(new C0MXD(messageLIZ76), AFLambdaS426S0000000_13.get$arr$(251)));
        }
        linkedHashMap2.put(C0MXD.class, GroupNoticeContent.class);
        linkedHashMap3.put(1001, GroupNoticeContent.class);
        Message messageLIZ77 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ77, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MXE(messageLIZ77), AFLambdaS426S0000000_13.get$arr$(252)));
        if (linkedHashMap.get(1001) == null) {
            linkedHashMap.put(1001, new ArrayList());
        }
        List list36 = (List) linkedHashMap.get(1001);
        if (list36 != null) {
            Message messageLIZ78 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ78, "<get-stubMessage>(...)");
            list36.add(TuplesKt.to(new C0MXE(messageLIZ78), AFLambdaS426S0000000_13.get$arr$(253)));
        }
        linkedHashMap2.put(C0MXE.class, GroupNoticeContent.class);
        linkedHashMap3.put(1001, GroupNoticeContent.class);
        Message messageLIZ79 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ79, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MUM(messageLIZ79), AFLambdaS426S0000000_13.get$arr$(254)));
        if (linkedHashMap.get(142) == null) {
            linkedHashMap.put(142, new ArrayList());
        }
        List list37 = (List) linkedHashMap.get(142);
        if (list37 != null) {
            Message messageLIZ80 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ80, "<get-stubMessage>(...)");
            list37.add(TuplesKt.to(new C0MUM(messageLIZ80), AFLambdaS426S0000000_13.get$arr$(256)));
        }
        linkedHashMap2.put(C0MUM.class, CollectCardContent.class);
        linkedHashMap3.put(142, CollectCardContent.class);
        Message messageLIZ81 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ81, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MUN(messageLIZ81), AFLambdaS426S0000000_13.get$arr$(257)));
        if (linkedHashMap.get(142) == null) {
            linkedHashMap.put(142, new ArrayList());
        }
        List list38 = (List) linkedHashMap.get(142);
        if (list38 != null) {
            Message messageLIZ82 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ82, "<get-stubMessage>(...)");
            list38.add(TuplesKt.to(new C0MUN(messageLIZ82), AFLambdaS426S0000000_13.get$arr$(258)));
        }
        linkedHashMap2.put(C0MUN.class, CollectCardContent.class);
        linkedHashMap3.put(142, CollectCardContent.class);
        Message messageLIZ83 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ83, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MUO(messageLIZ83), AFLambdaS426S0000000_13.get$arr$(259)));
        if (linkedHashMap.get(142) == null) {
            linkedHashMap.put(142, new ArrayList());
        }
        List list39 = (List) linkedHashMap.get(142);
        if (list39 != null) {
            Message message2 = C0MXR.LIZJ;
            Message messageLIZ84 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ84, "<get-stubMessage>(...)");
            list39.add(TuplesKt.to(new C0MUO(messageLIZ84), AFLambdaS426S0000000_13.get$arr$(260)));
        }
        linkedHashMap2.put(C0MUO.class, CollectCardContent.class);
        linkedHashMap3.put(142, CollectCardContent.class);
        Message message3 = C0MXR.LIZJ;
        Message messageLIZ85 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ85, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MU8(messageLIZ85), AFLambdaS426S0000000_13.get$arr$(261)));
        if (linkedHashMap.get(90) == null) {
            linkedHashMap.put(90, new ArrayList());
        }
        List list40 = (List) linkedHashMap.get(90);
        if (list40 != null) {
            Message messageLIZ86 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ86, "<get-stubMessage>(...)");
            list40.add(TuplesKt.to(new C0MU8(messageLIZ86), AFLambdaS426S0000000_13.get$arr$(262)));
        }
        linkedHashMap2.put(C0MU8.class, FeedVoipShareContent.class);
        linkedHashMap3.put(90, FeedVoipShareContent.class);
        Message messageLIZ87 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ87, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MLE(messageLIZ87), AFLambdaS426S0000000_13.get$arr$(263)));
        if (linkedHashMap.get(502) == null) {
            linkedHashMap.put(502, new ArrayList());
        }
        List list41 = (List) linkedHashMap.get(502);
        if (list41 != null) {
            Message messageLIZ88 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ88, "<get-stubMessage>(...)");
            list41.add(TuplesKt.to(new C0MLE(messageLIZ88), AFLambdaS426S0000000_13.get$arr$(264)));
        }
        linkedHashMap2.put(C0MLE.class, ShareLocationContent.class);
        linkedHashMap3.put(502, ShareLocationContent.class);
        Message messageLIZ89 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ89, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C571210MLs(messageLIZ89), AFLambdaS426S0000000_13.get$arr$(265)));
        if (linkedHashMap.get(91) == null) {
            linkedHashMap.put(91, new ArrayList());
        }
        List list42 = (List) linkedHashMap.get(91);
        if (list42 != null) {
            Message messageLIZ90 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ90, "<get-stubMessage>(...)");
            list42.add(TuplesKt.to(new C571210MLs(messageLIZ90), AFLambdaS426S0000000_13.get$arr$(267)));
        }
        linkedHashMap2.put(C571210MLs.class, StoryPictureContent.class);
        linkedHashMap3.put(91, StoryPictureContent.class);
        Message messageLIZ91 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ91, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C571220MLt(messageLIZ91), AFLambdaS426S0000000_13.get$arr$(268)));
        if (linkedHashMap.get(92) == null) {
            linkedHashMap.put(92, new ArrayList());
        }
        List list43 = (List) linkedHashMap.get(92);
        if (list43 != null) {
            Message messageLIZ92 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ92, "<get-stubMessage>(...)");
            list43.add(TuplesKt.to(new C571220MLt(messageLIZ92), AFLambdaS426S0000000_13.get$arr$(269)));
        }
        linkedHashMap2.put(C571220MLt.class, StoryVideoContent.class);
        linkedHashMap3.put(92, StoryVideoContent.class);
        Message messageLIZ93 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ93, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MKL(messageLIZ93), AFLambdaS426S0000000_13.get$arr$(270)));
        if (linkedHashMap.get(22) == null) {
            linkedHashMap.put(22, new ArrayList());
        }
        List list44 = (List) linkedHashMap.get(22);
        if (list44 != null) {
            Message messageLIZ94 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ94, "<get-stubMessage>(...)");
            list44.add(TuplesKt.to(new C0MKL(messageLIZ94), AFLambdaS426S0000000_13.get$arr$(271)));
        }
        linkedHashMap2.put(C0MKL.class, ShareMusicContent.class);
        linkedHashMap3.put(22, ShareMusicContent.class);
        Message messageLIZ95 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ95, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MKK(messageLIZ95), AFLambdaS426S0000000_13.get$arr$(272)));
        if (linkedHashMap.get(22) == null) {
            linkedHashMap.put(22, new ArrayList());
        }
        List list45 = (List) linkedHashMap.get(22);
        if (list45 != null) {
            Message messageLIZ96 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ96, "<get-stubMessage>(...)");
            list45.add(TuplesKt.to(new C0MKK(messageLIZ96), AFLambdaS426S0000000_13.get$arr$(273)));
        }
        linkedHashMap2.put(C0MKK.class, ShareMusicContent.class);
        linkedHashMap3.put(22, ShareMusicContent.class);
        Message messageLIZ97 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ97, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MX6(messageLIZ97), AFLambdaS426S0000000_13.get$arr$(274)));
        if (linkedHashMap.get(88) == null) {
            linkedHashMap.put(88, new ArrayList());
        }
        List list46 = (List) linkedHashMap.get(88);
        if (list46 != null) {
            Message messageLIZ98 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ98, "<get-stubMessage>(...)");
            list46.add(TuplesKt.to(new C0MX6(messageLIZ98), AFLambdaS426S0000000_13.get$arr$(275)));
        }
        linkedHashMap2.put(C0MX6.class, ImOneCardViewContent.class);
        linkedHashMap3.put(88, ImOneCardViewContent.class);
        Message messageLIZ99 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ99, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MKJ(messageLIZ99), AFLambdaS426S0000000_13.get$arr$(276)));
        if (linkedHashMap.get(20) == null) {
            linkedHashMap.put(20, new ArrayList());
        }
        List list47 = (List) linkedHashMap.get(20);
        if (list47 != null) {
            Message messageLIZ100 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ100, "<get-stubMessage>(...)");
            list47.add(TuplesKt.to(new C0MKJ(messageLIZ100), AFLambdaS426S0000000_13.get$arr$(54)));
        }
        linkedHashMap2.put(C0MKJ.class, SharePoiContent.class);
        linkedHashMap3.put(20, SharePoiContent.class);
        Message messageLIZ101 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ101, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MK8(messageLIZ101), AFLambdaS426S0000000_13.get$arr$(55)));
        if (linkedHashMap.get(20) == null) {
            linkedHashMap.put(20, new ArrayList());
        }
        List list48 = (List) linkedHashMap.get(20);
        if (list48 != null) {
            Message messageLIZ102 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ102, "<get-stubMessage>(...)");
            list48.add(TuplesKt.to(new C0MK8(messageLIZ102), AFLambdaS426S0000000_13.get$arr$(56)));
        }
        linkedHashMap2.put(C0MK8.class, SharePoiContent.class);
        linkedHashMap3.put(20, SharePoiContent.class);
        Message messageLIZ103 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ103, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C570910MKo(messageLIZ103), AFLambdaS426S0000000_13.get$arr$(57)));
        if (linkedHashMap.get(Integer.valueOf(BuildConfig.VERSION_CODE)) == null) {
            linkedHashMap.put(Integer.valueOf(BuildConfig.VERSION_CODE), new ArrayList());
        }
        List list49 = (List) linkedHashMap.get(Integer.valueOf(BuildConfig.VERSION_CODE));
        if (list49 != null) {
            Message messageLIZ104 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ104, "<get-stubMessage>(...)");
            list49.add(TuplesKt.to(new C570910MKo(messageLIZ104), AFLambdaS426S0000000_13.get$arr$(58)));
        }
        linkedHashMap2.put(C570910MKo.class, SetManagerContent.class);
        linkedHashMap3.put(Integer.valueOf(BuildConfig.VERSION_CODE), SetManagerContent.class);
        Message messageLIZ105 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ105, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C573260MTp(messageLIZ105), AFLambdaS426S0000000_13.get$arr$(59)));
        if (linkedHashMap.get(112) == null) {
            linkedHashMap.put(112, new ArrayList());
        }
        List list50 = (List) linkedHashMap.get(112);
        if (list50 != null) {
            Message messageLIZ106 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ106, "<get-stubMessage>(...)");
            list50.add(TuplesKt.to(new C573260MTp(messageLIZ106), AFLambdaS426S0000000_13.get$arr$(60)));
        }
        linkedHashMap2.put(C573260MTp.class, ShareEmojiResourceContent.class);
        linkedHashMap3.put(112, ShareEmojiResourceContent.class);
        Message messageLIZ107 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ107, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C573610MUy(messageLIZ107), AFLambdaS426S0000000_13.get$arr$(61)));
        if (linkedHashMap.get(136) == null) {
            linkedHashMap.put(136, new ArrayList());
        }
        List list51 = (List) linkedHashMap.get(136);
        if (list51 != null) {
            Message messageLIZ108 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ108, "<get-stubMessage>(...)");
            list51.add(TuplesKt.to(new C573610MUy(messageLIZ108), AFLambdaS426S0000000_13.get$arr$(62)));
        }
        linkedHashMap2.put(C573610MUy.class, ShareMergeContent.class);
        linkedHashMap3.put(136, ShareMergeContent.class);
        Message messageLIZ109 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ109, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C571350MMg(messageLIZ109), AFLambdaS426S0000000_13.get$arr$(63)));
        if (linkedHashMap.get(25) == null) {
            linkedHashMap.put(25, new ArrayList());
        }
        List list52 = (List) linkedHashMap.get(25);
        if (list52 != null) {
            Message messageLIZ110 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ110, "<get-stubMessage>(...)");
            list52.add(TuplesKt.to(new C571350MMg(messageLIZ110), AFLambdaS426S0000000_13.get$arr$(65)));
        }
        linkedHashMap2.put(C571350MMg.class, ShareUserContent.class);
        linkedHashMap3.put(25, ShareUserContent.class);
        Message messageLIZ111 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ111, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C571340MMf(messageLIZ111), AFLambdaS426S0000000_13.get$arr$(66)));
        if (linkedHashMap.get(25) == null) {
            linkedHashMap.put(25, new ArrayList());
        }
        List list53 = (List) linkedHashMap.get(25);
        if (list53 != null) {
            Message messageLIZ112 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ112, "<get-stubMessage>(...)");
            list53.add(TuplesKt.to(new C571340MMf(messageLIZ112), AFLambdaS426S0000000_13.get$arr$(67)));
        }
        linkedHashMap2.put(C571340MMf.class, ShareUserContent.class);
        linkedHashMap3.put(25, ShareUserContent.class);
        Message messageLIZ113 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ113, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C574340MXt(messageLIZ113), AFLambdaS426S0000000_13.get$arr$(68)));
        if (linkedHashMap.get(72) == null) {
            linkedHashMap.put(72, new ArrayList());
        }
        List list54 = (List) linkedHashMap.get(72);
        if (list54 != null) {
            Message messageLIZ114 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ114, "<get-stubMessage>(...)");
            list54.add(TuplesKt.to(new C574340MXt(messageLIZ114), AFLambdaS426S0000000_13.get$arr$(69)));
        }
        linkedHashMap2.put(C574340MXt.class, ShareStickerContent.class);
        linkedHashMap3.put(72, ShareStickerContent.class);
        Message messageLIZ115 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ115, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C574330MXs(messageLIZ115), AFLambdaS426S0000000_13.get$arr$(70)));
        if (linkedHashMap.get(72) == null) {
            linkedHashMap.put(72, new ArrayList());
        }
        List list55 = (List) linkedHashMap.get(72);
        if (list55 != null) {
            Message messageLIZ116 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ116, "<get-stubMessage>(...)");
            list55.add(TuplesKt.to(new C574330MXs(messageLIZ116), AFLambdaS426S0000000_13.get$arr$(71)));
        }
        linkedHashMap2.put(C574330MXs.class, ShareStickerContent.class);
        linkedHashMap3.put(72, ShareStickerContent.class);
        Message messageLIZ117 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ117, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MKM(messageLIZ117), AFLambdaS426S0000000_13.get$arr$(72)));
        if (linkedHashMap.get(27) == null) {
            linkedHashMap.put(27, new ArrayList());
        }
        List list56 = (List) linkedHashMap.get(27);
        if (list56 != null) {
            Message messageLIZ118 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ118, "<get-stubMessage>(...)");
            list56.add(TuplesKt.to(new C0MKM(messageLIZ118), AFLambdaS426S0000000_13.get$arr$(73)));
        }
        linkedHashMap2.put(C0MKM.class, StoryPictureContent.class);
        linkedHashMap3.put(27, StoryPictureContent.class);
        Message messageLIZ119 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ119, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C574650MYy(messageLIZ119), AFLambdaS426S0000000_13.get$arr$(74)));
        if (linkedHashMap.get(30) == null) {
            linkedHashMap.put(30, new ArrayList());
        }
        List list57 = (List) linkedHashMap.get(30);
        if (list57 != null) {
            Message messageLIZ120 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ120, "<get-stubMessage>(...)");
            list57.add(TuplesKt.to(new C574650MYy(messageLIZ120), AFLambdaS426S0000000_13.get$arr$(76)));
        }
        linkedHashMap2.put(C574650MYy.class, StoryVideoContent.class);
        linkedHashMap3.put(30, StoryVideoContent.class);
        Message messageLIZ121 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ121, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MS4(messageLIZ121), AFLambdaS426S0000000_13.get$arr$(77)));
        if (linkedHashMap.get(111) == null) {
            linkedHashMap.put(111, new ArrayList());
        }
        List list58 = (List) linkedHashMap.get(111);
        if (list58 != null) {
            Message messageLIZ122 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ122, "<get-stubMessage>(...)");
            list58.add(TuplesKt.to(new C0MS4(messageLIZ122), AFLambdaS426S0000000_13.get$arr$(78)));
        }
        linkedHashMap2.put(C0MS4.class, ExchangePictureContent.class);
        linkedHashMap3.put(111, ExchangePictureContent.class);
        Message messageLIZ123 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ123, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MS5(messageLIZ123), AFLambdaS426S0000000_13.get$arr$(79)));
        if (linkedHashMap.get(111) == null) {
            linkedHashMap.put(111, new ArrayList());
        }
        List list59 = (List) linkedHashMap.get(111);
        if (list59 != null) {
            Message messageLIZ124 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ124, "<get-stubMessage>(...)");
            list59.add(TuplesKt.to(new C0MS5(messageLIZ124), AFLambdaS426S0000000_13.get$arr$(80)));
        }
        linkedHashMap2.put(C0MS5.class, ExchangePictureContent.class);
        linkedHashMap3.put(111, ExchangePictureContent.class);
        Message messageLIZ125 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ125, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C572990MSo(messageLIZ125), AFLambdaS426S0000000_13.get$arr$(81)));
        if (linkedHashMap.get(116) == null) {
            linkedHashMap.put(116, new ArrayList());
        }
        List list60 = (List) linkedHashMap.get(116);
        if (list60 != null) {
            Message messageLIZ126 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ126, "<get-stubMessage>(...)");
            list60.add(TuplesKt.to(new C572990MSo(messageLIZ126), AFLambdaS426S0000000_13.get$arr$(82)));
        }
        linkedHashMap2.put(C572990MSo.class, ExchangeVideoContent.class);
        linkedHashMap3.put(116, ExchangeVideoContent.class);
        Message messageLIZ127 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ127, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C573000MSp(messageLIZ127), AFLambdaS426S0000000_13.get$arr$(83)));
        if (linkedHashMap.get(116) == null) {
            linkedHashMap.put(116, new ArrayList());
        }
        List list61 = (List) linkedHashMap.get(116);
        if (list61 != null) {
            Message messageLIZ128 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ128, "<get-stubMessage>(...)");
            list61.add(TuplesKt.to(new C573000MSp(messageLIZ128), AFLambdaS426S0000000_13.get$arr$(84)));
        }
        linkedHashMap2.put(C573000MSp.class, ExchangeVideoContent.class);
        linkedHashMap3.put(116, ExchangeVideoContent.class);
        Message messageLIZ129 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ129, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MT7(messageLIZ129), AFLambdaS426S0000000_13.get$arr$(85)));
        if (linkedHashMap.get(7) == null) {
            linkedHashMap.put(7, new ArrayList());
        }
        List list62 = (List) linkedHashMap.get(7);
        if (list62 != null) {
            Message messageLIZ130 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ130, "<get-stubMessage>(...)");
            list62.add(TuplesKt.to(new C0MT7(messageLIZ130), AFLambdaS426S0000000_13.get$arr$(87)));
        }
        linkedHashMap2.put(C0MT7.class, TextContent.class);
        linkedHashMap3.put(7, TextContent.class);
        Message messageLIZ131 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ131, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MT8(messageLIZ131), AFLambdaS426S0000000_13.get$arr$(88)));
        if (linkedHashMap.get(7) == null) {
            linkedHashMap.put(7, new ArrayList());
        }
        List list63 = (List) linkedHashMap.get(7);
        if (list63 != null) {
            Message messageLIZ132 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ132, "<get-stubMessage>(...)");
            list63.add(TuplesKt.to(new C0MT8(messageLIZ132), AFLambdaS426S0000000_13.get$arr$(89)));
        }
        linkedHashMap2.put(C0MT8.class, TextContent.class);
        linkedHashMap3.put(7, TextContent.class);
        Message messageLIZ133 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ133, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C573630MVa(messageLIZ133), AFLambdaS426S0000000_13.get$arr$(90)));
        if (linkedHashMap.get(83) == null) {
            linkedHashMap.put(83, new ArrayList());
        }
        List list64 = (List) linkedHashMap.get(83);
        if (list64 != null) {
            Message messageLIZ134 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ134, "<get-stubMessage>(...)");
            list64.add(TuplesKt.to(new C573630MVa(messageLIZ134), AFLambdaS426S0000000_13.get$arr$(91)));
        }
        linkedHashMap2.put(C573630MVa.class, RefContent.class);
        linkedHashMap3.put(83, RefContent.class);
        Message messageLIZ135 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ135, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C573750MVm(messageLIZ135), AFLambdaS426S0000000_13.get$arr$(92)));
        if (linkedHashMap.get(7) == null) {
            linkedHashMap.put(7, new ArrayList());
        }
        List list65 = (List) linkedHashMap.get(7);
        if (list65 != null) {
            Message messageLIZ136 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ136, "<get-stubMessage>(...)");
            list65.add(TuplesKt.to(new C573750MVm(messageLIZ136), AFLambdaS426S0000000_13.get$arr$(93)));
        }
        if (linkedHashMap.get(52) == null) {
            linkedHashMap.put(52, new ArrayList());
        }
        List list66 = (List) linkedHashMap.get(52);
        if (list66 != null) {
            Message messageLIZ137 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ137, "<get-stubMessage>(...)");
            list66.add(TuplesKt.to(new C573750MVm(messageLIZ137), AFLambdaS426S0000000_13.get$arr$(94)));
        }
        linkedHashMap2.put(C573750MVm.class, TextContent.class);
        linkedHashMap3.put(7, TextContent.class);
        linkedHashMap3.put(52, TextContent.class);
        Message messageLIZ138 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ138, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C571140MLl(messageLIZ138), AFLambdaS426S0000000_13.get$arr$(95)));
        if (linkedHashMap.get(7) == null) {
            linkedHashMap.put(7, new ArrayList());
        }
        List list67 = (List) linkedHashMap.get(7);
        if (list67 != null) {
            Message messageLIZ139 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ139, "<get-stubMessage>(...)");
            list67.add(TuplesKt.to(new C571140MLl(messageLIZ139), AFLambdaS426S0000000_13.get$arr$(96)));
        }
        linkedHashMap2.put(C571140MLl.class, TextContent.class);
        linkedHashMap3.put(7, TextContent.class);
        Message messageLIZ140 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ140, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MT9(messageLIZ140), AFLambdaS426S0000000_13.get$arr$(98)));
        if (linkedHashMap.get(104) == null) {
            linkedHashMap.put(104, new ArrayList());
        }
        List list68 = (List) linkedHashMap.get(104);
        if (list68 != null) {
            Message messageLIZ141 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ141, "<get-stubMessage>(...)");
            list68.add(TuplesKt.to(new C0MT9(messageLIZ141), AFLambdaS426S0000000_13.get$arr$(99)));
        }
        linkedHashMap2.put(C0MT9.class, TextContent.class);
        linkedHashMap3.put(104, TextContent.class);
        Message messageLIZ142 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ142, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C573740MVl(messageLIZ142), AFLambdaS426S0000000_13.get$arr$(100)));
        if (linkedHashMap.get(7) == null) {
            linkedHashMap.put(7, new ArrayList());
        }
        List list69 = (List) linkedHashMap.get(7);
        if (list69 != null) {
            Message messageLIZ143 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ143, "<get-stubMessage>(...)");
            list69.add(TuplesKt.to(new C573740MVl(messageLIZ143), AFLambdaS426S0000000_13.get$arr$(101)));
        }
        linkedHashMap2.put(C573740MVl.class, TextContent.class);
        linkedHashMap3.put(7, TextContent.class);
        Message messageLIZ144 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ144, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MUU(messageLIZ144), AFLambdaS426S0000000_13.get$arr$(102)));
        if (linkedHashMap.get(109) == null) {
            linkedHashMap.put(109, new ArrayList());
        }
        List list70 = (List) linkedHashMap.get(109);
        if (list70 != null) {
            Message messageLIZ145 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ145, "<get-stubMessage>(...)");
            list70.add(TuplesKt.to(new C0MUU(messageLIZ145), AFLambdaS426S0000000_13.get$arr$(103)));
        }
        if (linkedHashMap.get(501) == null) {
            linkedHashMap.put(501, new ArrayList());
        }
        List list71 = (List) linkedHashMap.get(501);
        if (list71 != null) {
            Message messageLIZ146 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ146, "<get-stubMessage>(...)");
            list71.add(TuplesKt.to(new C0MUU(messageLIZ146), AFLambdaS426S0000000_13.get$arr$(104)));
        }
        if (linkedHashMap.get(17) == null) {
            linkedHashMap.put(17, new ArrayList());
        }
        List list72 = (List) linkedHashMap.get(17);
        if (list72 != null) {
            Message messageLIZ147 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ147, "<get-stubMessage>(...)");
            list72.add(TuplesKt.to(new C0MUU(messageLIZ147), AFLambdaS426S0000000_13.get$arr$(105)));
        }
        linkedHashMap2.put(C0MUU.class, AudioContent.class);
        linkedHashMap3.put(109, AudioContent.class);
        linkedHashMap3.put(501, AudioContent.class);
        linkedHashMap3.put(17, AudioContent.class);
        Message messageLIZ148 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ148, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C570990MKw(messageLIZ148), AFLambdaS426S0000000_13.get$arr$(106)));
        if (linkedHashMap.get(26) == null) {
            linkedHashMap.put(26, new ArrayList());
        }
        List list73 = (List) linkedHashMap.get(26);
        if (list73 != null) {
            Message messageLIZ149 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ149, "<get-stubMessage>(...)");
            list73.add(TuplesKt.to(new C570990MKw(messageLIZ149), AFLambdaS426S0000000_13.get$arr$(107)));
        }
        linkedHashMap2.put(C570990MKw.class, ShareWebContent.class);
        linkedHashMap3.put(26, ShareWebContent.class);
        Message messageLIZ150 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ150, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C571000MKx(messageLIZ150), AFLambdaS426S0000000_13.get$arr$(109)));
        if (linkedHashMap.get(26) == null) {
            linkedHashMap.put(26, new ArrayList());
        }
        List list74 = (List) linkedHashMap.get(26);
        if (list74 != null) {
            Message messageLIZ151 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ151, "<get-stubMessage>(...)");
            list74.add(TuplesKt.to(new C571000MKx(messageLIZ151), AFLambdaS426S0000000_13.get$arr$(110)));
        }
        linkedHashMap2.put(C571000MKx.class, ShareWebContent.class);
        linkedHashMap3.put(26, ShareWebContent.class);
        Message messageLIZ152 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ152, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C571010MKy(messageLIZ152), AFLambdaS426S0000000_13.get$arr$(111)));
        if (linkedHashMap.get(26) == null) {
            linkedHashMap.put(26, new ArrayList());
        }
        List list75 = (List) linkedHashMap.get(26);
        if (list75 != null) {
            Message messageLIZ153 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ153, "<get-stubMessage>(...)");
            list75.add(TuplesKt.to(new C571010MKy(messageLIZ153), AFLambdaS426S0000000_13.get$arr$(112)));
        }
        linkedHashMap2.put(C571010MKy.class, ShareWebContent.class);
        linkedHashMap3.put(26, ShareWebContent.class);
        Message messageLIZ154 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ154, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C571020MKz(messageLIZ154), AFLambdaS426S0000000_13.get$arr$(113)));
        if (linkedHashMap.get(26) == null) {
            linkedHashMap.put(26, new ArrayList());
        }
        List list76 = (List) linkedHashMap.get(26);
        if (list76 != null) {
            Message messageLIZ155 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ155, "<get-stubMessage>(...)");
            list76.add(TuplesKt.to(new C571020MKz(messageLIZ155), AFLambdaS426S0000000_13.get$arr$(114)));
        }
        linkedHashMap2.put(C571020MKz.class, ShareWebContent.class);
        linkedHashMap3.put(26, ShareWebContent.class);
        Message messageLIZ156 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ156, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C573150MTe(messageLIZ156), AFLambdaS426S0000000_13.get$arr$(115)));
        if (linkedHashMap.get(32) == null) {
            linkedHashMap.put(32, new ArrayList());
        }
        List list77 = (List) linkedHashMap.get(32);
        if (list77 != null) {
            Message messageLIZ157 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ157, "<get-stubMessage>(...)");
            list77.add(TuplesKt.to(new C573150MTe(messageLIZ157), AFLambdaS426S0000000_13.get$arr$(116)));
        }
        linkedHashMap2.put(C573150MTe.class, StoryReplyContent.class);
        linkedHashMap3.put(32, StoryReplyContent.class);
        Message messageLIZ158 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ158, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C573130MTc(messageLIZ158), AFLambdaS426S0000000_13.get$arr$(117)));
        if (linkedHashMap.get(35) == null) {
            linkedHashMap.put(35, new ArrayList());
        }
        List list78 = (List) linkedHashMap.get(35);
        if (list78 != null) {
            Message messageLIZ159 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ159, "<get-stubMessage>(...)");
            list78.add(TuplesKt.to(new C573130MTc(messageLIZ159), AFLambdaS426S0000000_13.get$arr$(118)));
        }
        linkedHashMap2.put(C573130MTc.class, CommonRedEnvelopeContent.class);
        linkedHashMap3.put(35, CommonRedEnvelopeContent.class);
        Message messageLIZ160 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ160, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C573160MTf(messageLIZ160), AFLambdaS426S0000000_13.get$arr$(120)));
        if (linkedHashMap.get(38) == null) {
            linkedHashMap.put(38, new ArrayList());
        }
        List list79 = (List) linkedHashMap.get(38);
        if (list79 != null) {
            Message messageLIZ161 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ161, "<get-stubMessage>(...)");
            list79.add(TuplesKt.to(new C573160MTf(messageLIZ161), AFLambdaS426S0000000_13.get$arr$(BuildConfig.VERSION_CODE)));
        }
        linkedHashMap2.put(C573160MTf.class, VideoRedEnvelopeNewYearContent.class);
        linkedHashMap3.put(38, VideoRedEnvelopeNewYearContent.class);
        Message messageLIZ162 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ162, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C573140MTd(messageLIZ162), AFLambdaS426S0000000_13.get$arr$(122)));
        if (linkedHashMap.get(36) == null) {
            linkedHashMap.put(36, new ArrayList());
        }
        List list80 = (List) linkedHashMap.get(36);
        if (list80 != null) {
            Message messageLIZ163 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ163, "<get-stubMessage>(...)");
            list80.add(TuplesKt.to(new C573140MTd(messageLIZ163), AFLambdaS426S0000000_13.get$arr$(123)));
        }
        linkedHashMap2.put(C573140MTd.class, CommonRedEnvelopeContent.class);
        linkedHashMap3.put(36, CommonRedEnvelopeContent.class);
        Message messageLIZ164 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ164, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C573640MVb(messageLIZ164), AFLambdaS426S0000000_13.get$arr$(124)));
        if (linkedHashMap.get(503) == null) {
            linkedHashMap.put(503, new ArrayList());
        }
        List list81 = (List) linkedHashMap.get(503);
        if (list81 != null) {
            Message messageLIZ165 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ165, "<get-stubMessage>(...)");
            list81.add(TuplesKt.to(new C573640MVb(messageLIZ165), AFLambdaS426S0000000_13.get$arr$(125)));
        }
        linkedHashMap2.put(C573640MVb.class, XPlanHandContent.class);
        linkedHashMap3.put(503, XPlanHandContent.class);
        Message messageLIZ166 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ166, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C0MU1(messageLIZ166), AFLambdaS426S0000000_13.get$arr$(126)));
        if (linkedHashMap.get(509) == null) {
            linkedHashMap.put(509, new ArrayList());
        }
        List list82 = (List) linkedHashMap.get(509);
        if (list82 != null) {
            Message messageLIZ167 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ167, "<get-stubMessage>(...)");
            list82.add(TuplesKt.to(new C0MU1(messageLIZ167), AFLambdaS426S0000000_13.get$arr$(NitaOptAB.OPEN_ALL)));
        }
        linkedHashMap2.put(C0MU1.class, SystemContent.class);
        linkedHashMap3.put(509, SystemContent.class);
        Message messageLIZ168 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ168, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C574600MYt(messageLIZ168), AFLambdaS426S0000000_13.get$arr$(128)));
        if (linkedHashMap.get(509) == null) {
            linkedHashMap.put(509, new ArrayList());
        }
        List list83 = (List) linkedHashMap.get(509);
        if (list83 != null) {
            Message messageLIZ169 = C573170MTg.LIZ();
            Intrinsics.checkNotNullExpressionValue(messageLIZ169, "<get-stubMessage>(...)");
            list83.add(TuplesKt.to(new C574600MYt(messageLIZ169), AFLambdaS426S0000000_13.get$arr$(129)));
        }
        linkedHashMap2.put(C574600MYt.class, XPlanOeVideoContent.class);
        linkedHashMap3.put(509, XPlanOeVideoContent.class);
        Message messageLIZ170 = C573170MTg.LIZ();
        Intrinsics.checkNotNullExpressionValue(messageLIZ170, "<get-stubMessage>(...)");
        arrayList2.add(TuplesKt.to(new C574610MYu(messageLIZ170), AFLambdaS426S0000000_13.get$arr$(131)));
        linkedHashMap2.put(C574610MYu.class, XPlanCardContent.class);
        linkedHashMap2.put(C0MTB.class, ThreadRootMessageDividerContent.class);
        linkedHashMap3.put(9980, ThreadRootMessageDividerContent.class);
        Map<Integer, Function2<Message, Boolean, Object>> map = LIZIZ;
        map.put(9980, AFLambdaS426S0000000_13.get$arr$(132));
        Map<Class<?>, Class<?>> map2 = LIZLLL;
        map2.put(C571860MOf.class, GroupChainsContent.class);
        Map<Integer, Class<?>> map3 = LJ;
        map3.put(152, GroupChainsContent.class);
        map.put(152, AFLambdaS426S0000000_13.get$arr$(133));
        map2.put(C570770MKa.class, CommonLinkCardContent.class);
        map3.put(107, CommonLinkCardContent.class);
        map.put(107, AFLambdaS426S0000000_13.get$arr$(134));
        map2.put(C573210MTk.class, FansGroupMileStoneContent.class);
        map3.put(9992, FansGroupMileStoneContent.class);
        map.put(9992, AFLambdaS426S0000000_13.get$arr$(135));
        map2.put(C0MTC.class, NewYearCelebrateContent.class);
        map3.put(9988, NewYearCelebrateContent.class);
        map.put(9988, AFLambdaS426S0000000_13.get$arr$(136));
        map2.put(C571980MOr.class, ChapterShareContent.class);
        map3.put(154, ChapterShareContent.class);
        map.put(154, AFLambdaS426S0000000_13.get$arr$(137));
        map2.put(C0MKF.class, ChatWallpaperCardContent.class);
        map3.put(115, ChatWallpaperCardContent.class);
        map.put(115, AFLambdaS426S0000000_13.get$arr$(138));
        map2.put(C0MLU.class, ShareCloseFriendContent.class);
        map3.put(108, ShareCloseFriendContent.class);
        map.put(108, AFLambdaS426S0000000_13.get$arr$(139));
        map2.put(C0MKG.class, ShareCollectsContent.class);
        map3.put(102, ShareCollectsContent.class);
        map.put(102, AFLambdaS426S0000000_13.get$arr$(140));
        map2.put(C0MK4.class, CommandShareContent.class);
        map3.put(13, CommandShareContent.class);
        map.put(13, AFLambdaS426S0000000_13.get$arr$(142));
        map2.put(C0MK5.class, CommentContent.class);
        map3.put(16, CommentContent.class);
        map.put(16, AFLambdaS426S0000000_13.get$arr$(143));
        map2.put(C571730MNs.class, CommentPageReplyContent.class);
        map3.put(167, CommentPageReplyContent.class);
        map.put(167, AFLambdaS426S0000000_13.get$arr$(144));
        map2.put(C0MKC.class, ShareCouponContent.class);
        map3.put(28, ShareCouponContent.class);
        map.put(28, AFLambdaS426S0000000_13.get$arr$(145));
        map2.put(C573980MWj.class, StickerEmojiContent.class);
        map3.put(51, StickerEmojiContent.class);
        map.put(51, AFLambdaS426S0000000_13.get$arr$(146));
        map2.put(C0MV9.class, ShareGoodWindowV3Content.class);
        map3.put(64, ShareGoodWindowV3Content.class);
        map.put(64, AFLambdaS426S0000000_13.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        map2.put(C0MVV.class, ShareGoodContent.class);
        map3.put(61, ShareGoodContent.class);
        map.put(61, AFLambdaS426S0000000_13.get$arr$(148));
        map2.put(C0MVC.class, ShareGoodWindowContent.class);
        map3.put(62, ShareGoodWindowContent.class);
        map.put(62, AFLambdaS426S0000000_13.get$arr$(149));
        map2.put(C0MMT.class, CreatorBatchManagementInviteFansContent.class);
        map3.put(99, CreatorBatchManagementInviteFansContent.class);
        map.put(99, AFLambdaS426S0000000_13.get$arr$(150));
        map2.put(C573520MUp.class, SetUpGroupInvitePasswordContent.class);
        map3.put(9995, SetUpGroupInvitePasswordContent.class);
        map.put(9995, AFLambdaS426S0000000_13.get$arr$(151));
        map2.put(C0MTF.class, GroupAnnouncementContent.class);
        map3.put(1004, GroupAnnouncementContent.class);
        map.put(1004, AFLambdaS426S0000000_13.get$arr$(153));
        map2.put(C0MTI.class, GroupMuteGuideContent.class);
        map3.put(1012, GroupMuteGuideContent.class);
        map.put(1012, AFLambdaS426S0000000_13.get$arr$(154));
        map2.put(C573510MUo.class, SetUpGroupInvitePasswordContent.class);
        map3.put(1008, SetUpGroupInvitePasswordContent.class);
        map.put(1008, AFLambdaS426S0000000_13.get$arr$(155));
        map2.put(C0MTJ.class, GroupQuestionInviteContent.class);
        map3.put(143, GroupQuestionInviteContent.class);
        map.put(143, AFLambdaS426S0000000_13.get$arr$(156));
        map2.put(C0MTK.class, JoinFansGroupContent.class);
        map3.put(9996, JoinFansGroupContent.class);
        map.put(9996, AFLambdaS426S0000000_13.get$arr$(157));
        map2.put(C0MTL.class, LiveAdvancedNoticeContent.class);
        map3.put(84, LiveAdvancedNoticeContent.class);
        map.put(84, AFLambdaS426S0000000_13.get$arr$(158));
        map2.put(C0MTO.class, LiveFansGroupOwnerInviteContent.class);
        map3.put(9998, LiveFansGroupOwnerInviteContent.class);
        map.put(9998, AFLambdaS426S0000000_13.get$arr$(159));
        map2.put(C0MTR.class, RecommendGroupInviteCardContent.class);
        map3.put(1030, RecommendGroupInviteCardContent.class);
        map.put(1030, AFLambdaS426S0000000_13.get$arr$(BalanceExecutionNormalLow.ID));
        map2.put(C573380MUb.class, GroupInviteContent.class);
        map3.put(58, GroupInviteContent.class);
        map.put(58, AFLambdaS426S0000000_13.get$arr$(161));
        map2.put(C573300MTt.class, LiveChannelShareContent.class);
        map3.put(106, LiveChannelShareContent.class);
        map.put(106, AFLambdaS426S0000000_13.get$arr$(162));
        map2.put(C0MTS.class, ModularNoticeReplyContent.class);
        map3.put(134, ModularNoticeReplyContent.class);
        map.put(134, AFLambdaS426S0000000_13.get$arr$(165));
        map2.put(C573310MTu.class, ImOneCardViewContent.class);
        map3.put(9984, ImOneCardViewContent.class);
        map.put(9984, AFLambdaS426S0000000_13.get$arr$(166));
        map2.put(C573320MTv.class, SharePoiRankContent.class);
        map3.put(63, SharePoiRankContent.class);
        map.put(63, AFLambdaS426S0000000_13.get$arr$(167));
        map2.put(C0MKH.class, ShareRankingListContent.class);
        map3.put(18, ShareRankingListContent.class);
        map3.put(23, ShareRankingListContent.class);
        map.put(18, AFLambdaS426S0000000_13.get$arr$(168));
        map.put(23, AFLambdaS426S0000000_13.get$arr$(169));
        map2.put(C0MTT.class, PromptCreateFansGroupContent.class);
        map3.put(9985, PromptCreateFansGroupContent.class);
        map.put(9985, AFLambdaS426S0000000_13.get$arr$(170));
        map2.put(C0MP3.class, SayHelloContent.class);
        map3.put(15, SayHelloContent.class);
        map.put(15, AFLambdaS426S0000000_13.get$arr$(171));
        map2.put(C0MYE.class, ShareAwemeContent.class);
        map3.put(168, ShareAwemeContent.class);
        map.put(168, AFLambdaS426S0000000_13.get$arr$(172));
        map2.put(C0MKD.class, OnlyPictureContent.class);
        map3.put(2, OnlyPictureContent.class);
        map.put(2, AFLambdaS426S0000000_13.get$arr$(173));
        map2.put(C0MYF.class, ShareAwemeContent.class);
        map3.put(8, ShareAwemeContent.class);
        map.put(8, AFLambdaS426S0000000_13.get$arr$(174));
        map2.put(C0MU7.class, ShareLongVideoContent.class);
        map3.put(117, ShareLongVideoContent.class);
        map.put(117, AFLambdaS426S0000000_13.get$arr$(176));
        map2.put(C0MYG.class, SharePhotosContent.class);
        map3.put(77, SharePhotosContent.class);
        map.put(77, AFLambdaS426S0000000_13.get$arr$(177));
        map2.put(C0MKE.class, SharePictureContent.class);
        map3.put(12, SharePictureContent.class);
        map.put(12, AFLambdaS426S0000000_13.get$arr$(178));
        map2.put(C0MTW.class, SubscribeContent.class);
        map3.put(81, SubscribeContent.class);
        map.put(81, AFLambdaS426S0000000_13.get$arr$(179));
        map2.put(C0MU0.class, SystemContent.class);
        map3.put(1, SystemContent.class);
        map3.put(1006, SystemContent.class);
        map.put(1, AFLambdaS426S0000000_13.get$arr$(180));
        map.put(1006, AFLambdaS426S0000000_13.get$arr$(181));
        map2.put(C0MUY.class, ShareTrendsContent.class);
        map3.put(182, ShareTrendsContent.class);
        map.put(182, AFLambdaS426S0000000_13.get$arr$(182));
        map2.put(C570860MKj.class, VideoUpdateTipsContent.class);
        map3.put(14, VideoUpdateTipsContent.class);
        map.put(14, AFLambdaS426S0000000_13.get$arr$(183));
        map2.put(C573420MUf.class, UrgeLeaveContent.class);
        map3.put(85, UrgeLeaveContent.class);
        Map<Integer, Function2<Message, Boolean, Object>> map4 = LIZIZ;
        map4.put(85, AFLambdaS426S0000000_13.get$arr$(184));
        Map<Class<?>, Class<?>> map5 = LIZLLL;
        map5.put(C0MUX.class, AudioContent.class);
        Map<Integer, Class<?>> map6 = LJ;
        map6.put(17, AudioContent.class);
        map4.put(17, AFLambdaS426S0000000_13.get$arr$(185));
        map5.put(C0MUV.class, EncryptAudioContent.class);
        map6.put(501, EncryptAudioContent.class);
        map4.put(501, AFLambdaS426S0000000_13.get$arr$(187));
        map5.put(C0MUW.class, EncryptAudioNewContent.class);
        map6.put(109, EncryptAudioNewContent.class);
        map4.put(109, AFLambdaS426S0000000_13.get$arr$(188));
        map5.put(C0MY0.class, ShareVsLiveContent.class);
        map6.put(76, ShareVsLiveContent.class);
        map4.put(76, AFLambdaS426S0000000_13.get$arr$(189));
        map5.put(C0MNC.class, ShareWebFromThirdContent.class);
        map6.put(60, ShareWebFromThirdContent.class);
        map4.put(60, AFLambdaS426S0000000_13.get$arr$(com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE));
        map5.put(C0MTZ.class, WelcomeWordsCardContent.class);
        map6.put(9990, WelcomeWordsCardContent.class);
        map4.put(9990, AFLambdaS426S0000000_13.get$arr$(191));
        ServiceManager.get();
        Set<IMsgContentCollect> setCom_ss_android_ugc_aweme_split_mv_lib_msg_IMsgContentCollect = MonsterSingleTon.com_ss_android_ugc_aweme_split_mv_lib_msg_IMsgContentCollect(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_split_mv_lib_msg_IMsgContentCollect, "getServices(...)");
        for (IMsgContentCollect iMsgContentCollect : setCom_ss_android_ugc_aweme_split_mv_lib_msg_IMsgContentCollect) {
            for (Map.Entry<Integer, List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>>> entry : iMsgContentCollect.LIZLLL().entrySet()) {
                int iIntValue = entry.getKey().intValue();
                List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>> value = entry.getValue();
                LinkedHashMap linkedHashMap4 = (LinkedHashMap) LIZJ;
                List arrayList3 = (List) linkedHashMap4.get(Integer.valueOf(iIntValue));
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap4.put(Integer.valueOf(iIntValue), arrayList3);
                }
                arrayList3.addAll(value);
            }
            LIZIZ.putAll(iMsgContentCollect.LIZ());
            LIZLLL.putAll(iMsgContentCollect.LIZIZ());
            LJ.putAll(iMsgContentCollect.getContentMap());
            ((ArrayList) LJFF).addAll(iMsgContentCollect.LIZJ());
            ((ArrayList) LJI).addAll(iMsgContentCollect.LJ());
        }
    }

    public static Object LIZ(Message msg, boolean z) {
        int i;
        Object objInvoke;
        boolean z2;
        Object objInvoke2;
        Object objInvoke3;
        Intrinsics.checkNotNullParameter(msg, "msg");
        List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>> interceptors = LJFF;
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Iterator it = ((ArrayList) interceptors).iterator();
        while (true) {
            i = 0;
            objInvoke = null;
            if (it.hasNext()) {
                Pair pair = (Pair) it.next();
                if (((InterfaceC573180MTh) pair.getFirst()).LIZ(msg)) {
                    objInvoke2 = ((Function2) pair.getSecond()).invoke(msg, Boolean.valueOf(z));
                    z2 = true;
                    break;
                }
            } else {
                z2 = false;
                objInvoke2 = null;
                break;
            }
        }
        Pair pair2 = new Pair(Boolean.valueOf(z2), objInvoke2);
        boolean zBooleanValue = ((Boolean) pair2.getFirst()).booleanValue();
        Object second = pair2.getSecond();
        if (zBooleanValue) {
            return second;
        }
        Function2 function2 = (Function2) ((LinkedHashMap) LIZIZ).get(Integer.valueOf(msg.getMsgType()));
        if (function2 != null) {
            objInvoke3 = function2.invoke(msg, Boolean.valueOf(z));
            if (objInvoke3 != null) {
                return objInvoke3;
            }
        } else {
            objInvoke3 = null;
        }
        Map<Integer, List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>>> map = LIZJ;
        if (map != null) {
            List<Pair> list = (List) ((LinkedHashMap) map).get(Integer.valueOf(msg.getMsgType()));
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                boolean z3 = false;
                for (Pair pair3 : list) {
                    if (((InterfaceC573180MTh) pair3.getFirst()).LIZ(msg)) {
                        if (arrayList.isEmpty()) {
                            objInvoke = ((Function2) pair3.getSecond()).invoke(msg, Boolean.valueOf(z));
                            z3 = true;
                        }
                        arrayList.add(pair3.getFirst());
                    }
                }
                if (arrayList.size() > 1) {
                    StringBuilder sb = new StringBuilder();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        String canonicalName = next.getClass().getCanonicalName();
                        canonicalName.toString();
                        sb.append(canonicalName);
                        if (i != arrayList.size() - 1) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(" can resolve this message => ");
                            sb2.append(msg);
                            sb2.append(", detail info: ");
                            sb.append(StringBuilderCache.release(sb2));
                        }
                        i = i2;
                    }
                    Ensure.ensureNotReachHere(sb.toString());
                }
                return new Pair(Boolean.valueOf(z3), objInvoke).getSecond();
            }
            return objInvoke3;
        }
        return objInvoke3;
    }
}
