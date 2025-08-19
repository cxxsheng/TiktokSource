package kotlin.jvm.internal;

import X.AbstractC533250Koy;
import X.C09E0;
import X.C1007400cDH;
import X.C1009520cGh;
import X.C1G59;
import X.C835530WjM;
import X.C970110bF8;
import X.C970260bFN;
import X.C970550bFq;
import X.C976360bPD;
import X.C977820bRZ;
import X.C978200bSB;
import X.C978280bSJ;
import X.C978310bSM;
import X.C978320bSN;
import X.C978410bSW;
import X.C978920bTL;
import X.C979050bTY;
import X.C979100bTd;
import X.C980830bWQ;
import X.InterfaceC1024300ceX;
import X.InterfaceC1024320ceZ;
import android.content.Context;
import android.os.SystemClock;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.RoomInfoStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2InnerPushResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.card.C2CardCoverBottomTagView;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyFeedColdCacheManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LiveCommentProductPresenter;
import com.ss.android.ugc.aweme.bizmodule.common.innerpush.model.GrouponInnerPushStruct;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedCacheBaseManager;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.streak.pet.cache.FlameAchieveCache;
import com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.MsgPullApi;
import com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.PoiFeedCardShortLinkRequest;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler;
import com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler$handleBurningManResponse$1;
import com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler$handleGroupInfoResponse$1;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader;
import com.ss.ugc.aweme.ImSocialBaseData;
import com.ss.ugc.aweme.ImSocialRequestType;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import com.ss.ugc.aweme.RandomGroupMemberInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes17.dex */
public class ALambdaS50S0100100_23 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS50S0100100_23 aLambdaS50S0100100_23, Object obj) {
        ((NearbyFeedColdCacheManager) aLambdaS50S0100100_23.l0).LJI().storeLong("nearby_device_last_full_feed_fmp", aLambdaS50S0100100_23.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS50S0100100_23 aLambdaS50S0100100_23, Object obj) {
        ((Boolean) obj).booleanValue();
        ((Function1) aLambdaS50S0100100_23.l0).invoke(FlameAchieveCache.LIZJ(aLambdaS50S0100100_23.j1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS50S0100100_23 aLambdaS50S0100100_23, Object obj) {
        C970110bF8 it = (C970110bF8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMSocialEffectMessageHandler iMSocialEffectMessageHandler = (IMSocialEffectMessageHandler) aLambdaS50S0100100_23.l0;
        ImSocialRequestType imSocialRequestType = ImSocialRequestType.PrivateSpark;
        long j = aLambdaS50S0100100_23.j1;
        iMSocialEffectMessageHandler.getClass();
        AFLambdaS381S0000000_23 aFLambdaS381S0000000_23 = AFLambdaS381S0000000_23.get$arr$(266);
        AFLambdaS321S0000000_23.get$arr$(853);
        iMSocialEffectMessageHandler.LJIILIIL(imSocialRequestType, j, it, aFLambdaS381S0000000_23);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS50S0100100_23 aLambdaS50S0100100_23, Object obj) {
        InterfaceC1024320ceZ interfaceC1024320ceZ;
        InterfaceC1024300ceX interfaceC1024300ceXLJII = ((FamiliarFeedCacheBaseManager) aLambdaS50S0100100_23.l0).LJII();
        if ((interfaceC1024300ceXLJII instanceof InterfaceC1024320ceZ) && (interfaceC1024320ceZ = (InterfaceC1024320ceZ) interfaceC1024300ceXLJII) != null) {
            if (interfaceC1024320ceZ.LJ(aLambdaS50S0100100_23.j1, ((FamiliarFeedCacheBaseManager) aLambdaS50S0100100_23.l0).b)) {
                ((FamiliarFeedCacheBaseManager) aLambdaS50S0100100_23.l0).LJJIIZ(" download success by video skip custom download");
                InterfaceC1024300ceX interfaceC1024300ceXLJII2 = ((FamiliarFeedCacheBaseManager) aLambdaS50S0100100_23.l0).LJII();
                if (interfaceC1024300ceXLJII2 != null) {
                    interfaceC1024300ceXLJII2.LJFF();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS50S0100100_23 aLambdaS50S0100100_23, Object obj) {
        C970260bFN c970260bFN = (C970260bFN) obj;
        if (c970260bFN == null) {
            ((Function1) aLambdaS50S0100100_23.l0).invoke(null);
        } else {
            FlameAchieveCache.LJIIJ(c970260bFN, true, false, new ALambdaS50S0100100_23((Function1) aLambdaS50S0100100_23.l0, (Function1<? super JsonObject, Unit>) aLambdaS50S0100100_23.j1, 4), 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS50S0100100_23 aLambdaS50S0100100_23, Object obj) {
        Throwable e = (Throwable) obj;
        MsgPullApi.Companion companion = MsgPullApi.LIZ;
        Intrinsics.checkNotNull(e);
        companion.getClass();
        Intrinsics.checkNotNullParameter(e, "e");
        MsgPullApi.MsgPullResponse msgPullResponse = new MsgPullApi.MsgPullResponse(-1, e.toString(), null);
        C1007400cDH c1007400cDH = PoiFeedCardShortLinkRequest.LIZ;
        PoiFeedCardShortLinkRequest.LJFF(aLambdaS50S0100100_23.j1, ((Ref.LongRef) aLambdaS50S0100100_23.l0).element, msgPullResponse, msgPullResponse.getData());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS50S0100100_23 aLambdaS50S0100100_23, Object obj) {
        C970110bF8 it = (C970110bF8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMSocialEffectMessageHandler iMSocialEffectMessageHandler = (IMSocialEffectMessageHandler) aLambdaS50S0100100_23.l0;
        ImSocialRequestType imSocialRequestType = ImSocialRequestType.RelationshipInfo;
        long j = aLambdaS50S0100100_23.j1;
        iMSocialEffectMessageHandler.getClass();
        AFLambdaS381S0000000_23 aFLambdaS381S0000000_23 = AFLambdaS381S0000000_23.get$arr$(265);
        AFLambdaS321S0000000_23.get$arr$(852);
        iMSocialEffectMessageHandler.LJIILIIL(imSocialRequestType, j, it, aFLambdaS381S0000000_23);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS50S0100100_23 aLambdaS50S0100100_23, Object obj) {
        C970110bF8 it = (C970110bF8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMSocialEffectMessageHandler iMSocialEffectMessageHandler = (IMSocialEffectMessageHandler) aLambdaS50S0100100_23.l0;
        ImSocialRequestType imSocialRequestType = ImSocialRequestType.GroupSpark;
        long j = aLambdaS50S0100100_23.j1;
        iMSocialEffectMessageHandler.getClass();
        AFLambdaS381S0000000_23 aFLambdaS381S0000000_23 = AFLambdaS381S0000000_23.get$arr$(266);
        AFLambdaS321S0000000_23.get$arr$(853);
        iMSocialEffectMessageHandler.LJIILIIL(imSocialRequestType, j, it, aFLambdaS381S0000000_23);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS50S0100100_23 aLambdaS50S0100100_23, Object obj) {
        C970110bF8 it = (C970110bF8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMSocialEffectMessageHandler iMSocialEffectMessageHandler = (IMSocialEffectMessageHandler) aLambdaS50S0100100_23.l0;
        ImSocialRequestType imSocialRequestType = ImSocialRequestType.BurningMan;
        long j = aLambdaS50S0100100_23.j1;
        iMSocialEffectMessageHandler.getClass();
        if (!it.LIZIZ()) {
            C970550bFq c970550bFq = C970550bFq.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(imSocialRequestType.name());
            sb.append(" get data failed!");
            C1G59.LJI(c970550bFq, StringBuilderCache.release(sb));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(IMSocialEffectMessageHandler.LJII(imSocialRequestType.getValue(), 1, null));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            AbstractC533250Koy.LJFF(iMSocialEffectMessageHandler, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, false, 9);
        } else {
            BuildersKt__Builders_commonKt.launch$default(iMSocialEffectMessageHandler.LJIIJJI(), null, null, new IMSocialEffectMessageHandler$handleBurningManResponse$1(it, imSocialRequestType, iMSocialEffectMessageHandler, j, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS50S0100100_23 aLambdaS50S0100100_23, Object obj) {
        C970110bF8 it = (C970110bF8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMSocialEffectMessageHandler iMSocialEffectMessageHandler = (IMSocialEffectMessageHandler) aLambdaS50S0100100_23.l0;
        ImSocialRequestType imSocialRequestType = ImSocialRequestType.GroupInfo;
        long j = aLambdaS50S0100100_23.j1;
        iMSocialEffectMessageHandler.getClass();
        if (!it.LIZIZ()) {
            C970550bFq c970550bFq = C970550bFq.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(imSocialRequestType.name());
            sb.append(" get data failed!");
            C1G59.LJI(c970550bFq, StringBuilderCache.release(sb));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(IMSocialEffectMessageHandler.LJII(imSocialRequestType.getValue(), 1, null));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            AbstractC533250Koy.LJFF(iMSocialEffectMessageHandler, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, false, 9);
        } else {
            BuildersKt__Builders_commonKt.launch$default(iMSocialEffectMessageHandler.LJIIJJI(), null, null, new IMSocialEffectMessageHandler$handleGroupInfoResponse$1(it, imSocialRequestType, iMSocialEffectMessageHandler, j, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS50S0100100_23 aLambdaS50S0100100_23, Object obj) {
        C977820bRZ c977820bRZYk1;
        C979100bTd c979100bTd;
        ((C978410bSW) aLambdaS50S0100100_23.l0).f2760m = 0;
        GrouponInnerPushStruct grouponInnerPushStructLJJLIIIJLJLI = ((NearbyC2InnerPushResponse) obj).LJJLIIIJLJLI();
        if (grouponInnerPushStructLJJLIIIJLJLI != null) {
            C978410bSW c978410bSW = (C978410bSW) aLambdaS50S0100100_23.l0;
            long jUptimeMillis = SystemClock.uptimeMillis() - aLambdaS50S0100100_23.j1;
            c978410bSW.getClass();
            C978320bSN.LIZIZ(c978410bSW.e, c978410bSW.j, "trigger", grouponInnerPushStructLJJLIIIJLJLI.getModuleType(), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_duration", String.valueOf(jUptimeMillis))));
            if (c978410bSW.i) {
                C978320bSN.LIZ(c978410bSW.e, c978410bSW.j, "trigger", grouponInnerPushStructLJJLIIIJLJLI.getModuleType(), "after_request_has_action");
            } else if (C980830bWQ.LIZJ(c978410bSW.e) && c978410bSW.g) {
                C978200bSB c978200bSB = new C978200bSB();
                C978310bSM c978310bSM = new C978310bSM(grouponInnerPushStructLJJLIIIJLJLI);
                c978310bSM.LIZIZ = c978410bSW.j;
                c978200bSB.LJIIJJI = c978310bSM;
                TriggerType triggerType = TriggerType.Immediately;
                if (triggerType != null) {
                    c978200bSB.LIZJ = triggerType;
                }
                C978280bSJ c978280bSJ = new C978280bSJ(c978200bSB);
                if (C978920bTL.LIZJ(c978410bSW.c)) {
                    C979050bTY c979050bTYLIZ = C976360bPD.LIZ(c978410bSW.c);
                    if (c979050bTYLIZ != null && (c979100bTd = (c977820bRZYk1 = c979050bTYLIZ.Yk1(c978280bSJ)).LIZ) != null) {
                        c979100bTd.LIZ(c977820bRZYk1.LIZIZ);
                    }
                } else {
                    C978320bSN.LIZ(c978410bSW.e, c978410bSW.j, "trigger", grouponInnerPushStructLJJLIIIJLJLI.getModuleType(), "after_request_fragment_invalid");
                }
            } else {
                C978320bSN.LIZ(c978410bSW.e, c978410bSW.j, "trigger", grouponInnerPushStructLJJLIIIJLJLI.getModuleType(), "after_request_not_in_groupon_tab");
            }
        } else {
            C978410bSW c978410bSW2 = (C978410bSW) aLambdaS50S0100100_23.l0;
            C978320bSN.LIZ(c978410bSW2.e, c978410bSW2.j, "request", "groupon_no_action_inner_push", "no_data");
        }
        ((C978410bSW) aLambdaS50S0100100_23.l0).o = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS50S0100100_23 aLambdaS50S0100100_23, Object obj) {
        RandomGroupMemberInfo randomGroupMemberInfo;
        EffectUGCDownloader effectUGCDownloaderInvoke;
        C970110bF8 it = (C970110bF8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMSocialEffectMessageHandler iMSocialEffectMessageHandler = (IMSocialEffectMessageHandler) aLambdaS50S0100100_23.l0;
        ImSocialRequestType imSocialRequestType = ImSocialRequestType.RandomGroupMember;
        long j = aLambdaS50S0100100_23.j1;
        iMSocialEffectMessageHandler.getClass();
        C970550bFq c970550bFq = C970550bFq.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleRandomGroupMemberResponse isSuc ");
        sb.append(it.LIZIZ());
        ToolsLogUtil.e(c970550bFq, StringBuilderCache.release(sb));
        if (it.LIZIZ()) {
            ImSocialBaseData imSocialBaseDataLIZ = it.LIZ(imSocialRequestType);
            if ((imSocialBaseDataLIZ instanceof RandomGroupMemberInfo) && (randomGroupMemberInfo = (RandomGroupMemberInfo) imSocialBaseDataLIZ) != null) {
                Integer numValueOf = Integer.valueOf(randomGroupMemberInfo.getGroupMemberCount());
                List<String> randomUidList = randomGroupMemberInfo.getRandomUidList();
                if (randomUidList != null && !randomUidList.isEmpty() && (effectUGCDownloaderInvoke = iMSocialEffectMessageHandler.LJI.invoke()) != null) {
                    effectUGCDownloaderInvoke.LJ(randomUidList, new ALambdaS5S0400100_23(iMSocialEffectMessageHandler, (IMSocialEffectMessageHandler) randomUidList, (List<String>) j, (long) imSocialRequestType, (ImSocialRequestType) numValueOf, (Integer) 0), AFLambdaS422S0000000_9.get$arr$(56));
                }
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(imSocialRequestType.name());
            sb2.append(" get data failed!");
            ToolsLogUtil.e(c970550bFq, StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS50S0100100_23 aLambdaS50S0100100_23, Object obj) {
        NearbyVideoAttribute nearbyVideoAttribute;
        NearbyVideoAttribute nearbyVideoAttribute2;
        NearbyVideoAttribute.NearbyTags nearbyTags;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct;
        NearbyVideoAttribute.GrouponTextStruct grouponTextStruct;
        Aweme aweme;
        NearbyVideoAttribute nearbyVideoAttribute3;
        RoomInfoStruct roomInfoStruct = (RoomInfoStruct) ((Map) obj).get(String.valueOf(aLambdaS50S0100100_23.j1));
        if (roomInfoStruct != null) {
            NearbyC2LiveCommentProductPresenter nearbyC2LiveCommentProductPresenter = (NearbyC2LiveCommentProductPresenter) aLambdaS50S0100100_23.l0;
            nearbyC2LiveCommentProductPresenter.getClass();
            List<NearbyVideoAttribute.GrouponBottomTag> tags = roomInfoStruct.getTags();
            if (tags != null && !tags.isEmpty()) {
                NearbyC2CardData nearbyC2CardData = nearbyC2LiveCommentProductPresenter.f;
                String str = null;
                if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null && (nearbyVideoAttribute3 = aweme.nearbyVideoAttribute) != null) {
                    nearbyVideoAttribute3.grouponBottomTagList = roomInfoStruct.getTags();
                }
                C2CardCoverBottomTagView c2CardCoverBottomTagView = nearbyC2LiveCommentProductPresenter.n;
                if (c2CardCoverBottomTagView != null) {
                    List<NearbyVideoAttribute.GrouponBottomTag> tags2 = roomInfoStruct.getTags();
                    Intrinsics.checkNotNullParameter(tags2, "tags");
                    c2CardCoverBottomTagView.a = tags2;
                    if (c2CardCoverBottomTagView.d == null) {
                        Context context = c2CardCoverBottomTagView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C835530WjM c835530WjM = new C835530WjM(context);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
                        layoutParams.weight = 1.0f;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c835530WjM, layoutParams);
                        c2CardCoverBottomTagView.d = c835530WjM;
                        c2CardCoverBottomTagView.addView(c835530WjM);
                    }
                    C835530WjM c835530WjM2 = c2CardCoverBottomTagView.d;
                    if (c835530WjM2 != null) {
                        c835530WjM2.LIZ(tags2);
                    }
                    Aweme aweme2 = c2CardCoverBottomTagView.c;
                    if (aweme2 != null && (nearbyVideoAttribute = aweme2.nearbyVideoAttribute) != null && nearbyVideoAttribute.hasAdTag) {
                        if (c2CardCoverBottomTagView.e == null) {
                            DuxTextView duxTextViewLIZJ = c2CardCoverBottomTagView.LIZJ();
                            c2CardCoverBottomTagView.e = duxTextViewLIZJ;
                            c2CardCoverBottomTagView.addView(duxTextViewLIZJ);
                        }
                        TextView textView = c2CardCoverBottomTagView.e;
                        if (textView != null) {
                            Aweme aweme3 = c2CardCoverBottomTagView.c;
                            if (aweme3 != null && (nearbyVideoAttribute2 = aweme3.nearbyVideoAttribute) != null && (nearbyTags = nearbyVideoAttribute2.grouponBottomRightTag) != null && (grouponTagStruct = nearbyTags.e) != null && (grouponTextStruct = grouponTagStruct.b) != null) {
                                str = grouponTextStruct.a;
                            }
                            if (!C1009520cGh.LIZ(str)) {
                                str = "广告";
                            }
                            textView.setText(str);
                        }
                    } else {
                        TextView textView2 = c2CardCoverBottomTagView.e;
                        if (textView2 != null) {
                            ViewExtensionsKt.makeGone(textView2);
                        }
                    }
                    c2CardCoverBottomTagView.LIZLLL();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS50S0100100_23 aLambdaS50S0100100_23, Object obj) {
        MsgPullApi.MsgPullResponse msgPullResponse = (MsgPullApi.MsgPullResponse) obj;
        ((Ref.LongRef) aLambdaS50S0100100_23.l0).element = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryToPull...responseTime=");
        sb.append(((Ref.LongRef) aLambdaS50S0100100_23.l0).element);
        sb.append(", usedTime=");
        sb.append(((Ref.LongRef) aLambdaS50S0100100_23.l0).element - aLambdaS50S0100100_23.j1);
        sb.append("ms");
        CrashlyticsWrapper.log("NearbyMsgPullManager", StringBuilderCache.release(sb));
        C1007400cDH c1007400cDH = PoiFeedCardShortLinkRequest.LIZ;
        LifeNoticeStruct data = msgPullResponse.getData();
        long j = aLambdaS50S0100100_23.j1;
        long j2 = ((Ref.LongRef) aLambdaS50S0100100_23.l0).element;
        NearbySyncData nearbySyncData = new NearbySyncData(0L, j, j2, j2);
        nearbySyncData.setLinkType("pull");
        if (data == null) {
            PoiFeedCardShortLinkRequest.LIZ.LIZ.storeBoolean("hasEnteredPoi", PoiFeedCardShortLinkRequest.LIZIZ(data));
        } else if (data.getNoticeType() == 7) {
            try {
                Object objFromJson = C09E0.LIZ().fromJson(data.getRawData(), new TypeToken<ArrayList<LifeNoticeStruct>>() { // from class: X.0cDF
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                ArrayList arrayList = (ArrayList) objFromJson;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    LifeNoticeStruct lifeNoticeStruct = (LifeNoticeStruct) it.next();
                    CrashlyticsWrapper.log(4, "NearbyMsgPullManager", "processing notice type in list: " + lifeNoticeStruct.getNoticeType());
                    lifeNoticeStruct.setNearbyGeneralBubbleSource("alien_card");
                    NearbyServiceImpl.LIZIZ().LJLJJI(lifeNoticeStruct, nearbySyncData);
                }
                Iterator it2 = arrayList.iterator();
                boolean z = false;
                while (it2.hasNext()) {
                    if (PoiFeedCardShortLinkRequest.LIZIZ((LifeNoticeStruct) it2.next())) {
                        z = true;
                    }
                }
                PoiFeedCardShortLinkRequest.LIZ.LIZ.storeBoolean("hasEnteredPoi", z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.p.fee73.poi164", "papulres", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "NearbyMsgPullManager", "handle message list error.");
            }
        } else {
            data.setNearbyGeneralBubbleSource("alien_card");
            NearbyServiceImpl.LIZIZ().LJLJJI(data, nearbySyncData);
            PoiFeedCardShortLinkRequest.LIZ.LIZ.storeBoolean("hasEnteredPoi", PoiFeedCardShortLinkRequest.LIZIZ(data));
        }
        C1007400cDH c1007400cDH2 = PoiFeedCardShortLinkRequest.LIZ;
        long j3 = aLambdaS50S0100100_23.j1;
        long j4 = ((Ref.LongRef) aLambdaS50S0100100_23.l0).element;
        Intrinsics.checkNotNull(msgPullResponse);
        PoiFeedCardShortLinkRequest.LJFF(j3, j4, msgPullResponse, msgPullResponse.getData());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0100100_23(C978410bSW c978410bSW, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c978410bSW;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0100100_23(FamiliarFeedCacheBaseManager familiarFeedCacheBaseManager, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = familiarFeedCacheBaseManager;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0100100_23(NearbyFeedColdCacheManager nearbyFeedColdCacheManager, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = nearbyFeedColdCacheManager;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0100100_23(Ref.LongRef longRef, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = longRef;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0100100_23(IMSocialEffectMessageHandler iMSocialEffectMessageHandler, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = iMSocialEffectMessageHandler;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS50S0100100_23) (LINE:50790400) kotlin.jvm.internal.ALambdaS50S0100100_23.$t int, block:B:2:0x0000 */
    public ALambdaS50S0100100_23(Function1 function1, Function1<? super JsonObject, Unit> function12, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function1;
        this.j1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0100100_23(long j, Ref.LongRef longRef, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0100100_23(long j, NearbyC2LiveCommentProductPresenter nearbyC2LiveCommentProductPresenter, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = nearbyC2LiveCommentProductPresenter;
    }
}
