package kotlin.jvm.internal;

import X.C0FXM;
import X.C1382170lxk;
import X.C1734970v8m;
import X.C1735060v8v;
import X.C1737590vD0;
import X.C1744320vNr;
import X.C1749990vX0;
import X.C2177331A3c;
import X.C346670Dbi;
import X.C346680Dbj;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleBotInfo;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleManageUtils;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.RecommendAIDoubleInfo;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.RecommendAIDoubleListResponse;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService;
import com.ss.android.ugc.aweme.im.service.service.ILightInteractionService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInnerPushWidgetNB;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS3S3300000_48 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S3300000_48 aLambdaS3S3300000_48, Object obj) {
        C0FXM c0fxmLIZ = AIDoubleManageUtils.LIZ(aLambdaS3S3300000_48.s1, aLambdaS3S3300000_48.s2, aLambdaS3S3300000_48.s0);
        if (c0fxmLIZ != null) {
            ((Function1) aLambdaS3S3300000_48.l3).invoke(c0fxmLIZ);
            IMLog2.LJIIJ(IMModuleTag.GROUP_AI, "error, but use cache", null);
        } else {
            ((Function1) aLambdaS3S3300000_48.l3).invoke(null);
            IMLog2.LJIIJ(IMModuleTag.GROUP_AI, "cache data null", null);
        }
        ((C1744320vNr) aLambdaS3S3300000_48.l5).LIZIZ("empty response", (HashMap) aLambdaS3S3300000_48.l4, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S3300000_48 aLambdaS3S3300000_48, Object obj) {
        int iIntValue;
        boolean zBooleanValue;
        String nextCursor;
        Integer statusCode;
        Integer statusCode2;
        Integer statusCode3;
        Integer statusCode4;
        List<AIDoubleBotInfo> botLists;
        String strLIZ;
        RecommendAIDoubleInfo aidouble_list;
        List<AIDoubleBotInfo> botLists2;
        long jLongValue;
        RecommendAIDoubleInfo aidouble_list2;
        RecommendAIDoubleInfo aidouble_list3;
        Boolean hasNext;
        Integer statusCode5;
        RecommendAIDoubleListResponse recommendAIDoubleListResponse = (RecommendAIDoubleListResponse) obj;
        ((C1744320vNr) aLambdaS3S3300000_48.l5).LIZ();
        C0FXM c0fxm = new C0FXM();
        String str = aLambdaS3S3300000_48.s0;
        if (recommendAIDoubleListResponse != null && (statusCode5 = recommendAIDoubleListResponse.getStatusCode()) != null) {
            iIntValue = statusCode5.intValue();
        } else {
            iIntValue = -1;
        }
        c0fxm.LIZ = iIntValue;
        if (recommendAIDoubleListResponse != null && (aidouble_list3 = recommendAIDoubleListResponse.getAidouble_list()) != null && (hasNext = aidouble_list3.getHasNext()) != null) {
            zBooleanValue = hasNext.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c0fxm.LIZIZ = zBooleanValue;
        if (recommendAIDoubleListResponse == null || (aidouble_list2 = recommendAIDoubleListResponse.getAidouble_list()) == null || (nextCursor = aidouble_list2.getNextCursor()) == null) {
            nextCursor = "";
        }
        c0fxm.LIZJ = nextCursor;
        ArrayList arrayList = new ArrayList();
        Integer statusCode6 = null;
        if (recommendAIDoubleListResponse != null && (aidouble_list = recommendAIDoubleListResponse.getAidouble_list()) != null && (botLists2 = aidouble_list.getBotLists()) != null) {
            for (AIDoubleBotInfo aIDoubleBotInfo : botLists2) {
                Long botId = aIDoubleBotInfo.getBotId();
                if (botId != null) {
                    jLongValue = botId.longValue();
                } else {
                    jLongValue = 0;
                }
                AIDoubleShowModel aIDoubleShowModel = new AIDoubleShowModel(jLongValue, String.valueOf(aIDoubleBotInfo.getCreatorSecUid()), String.valueOf(aIDoubleBotInfo.getDisplayName()), String.valueOf(aIDoubleBotInfo.getBotSignature()), true, aIDoubleBotInfo.getAvatarSmall());
                if (AIDoubleManageUtils.LJ(C1749990vX0.LJ(aIDoubleBotInfo.getBotId()), str)) {
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MangoAIEntranceExp.isEnable() = false, botid = ");
                    sb.append(aIDoubleBotInfo.getBotId());
                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                    arrayList.add(aIDoubleShowModel);
                }
            }
        }
        c0fxm.LIZLLL = arrayList;
        if (recommendAIDoubleListResponse != null && (statusCode4 = recommendAIDoubleListResponse.getStatusCode()) != null && statusCode4.intValue() == 0) {
            ((C1744320vNr) aLambdaS3S3300000_48.l5).LIZIZ(null, (HashMap) aLambdaS3S3300000_48.l4, true);
            ((Function1) aLambdaS3S3300000_48.l3).invoke(c0fxm);
            C346680Dbj c346680Dbj = C346680Dbj.LIZIZ;
            String enterFrom = aLambdaS3S3300000_48.s1;
            String enterMethod = aLambdaS3S3300000_48.s2;
            RecommendAIDoubleInfo aidouble_list4 = recommendAIDoubleListResponse.getAidouble_list();
            if (aidouble_list4 != null) {
                botLists = aidouble_list4.getBotLists();
            } else {
                botLists = null;
            }
            c346680Dbj.getClass();
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            if (!C346670Dbi.LIZ(enterFrom, enterMethod)) {
                IMModuleTag iMModuleTag2 = IMModuleTag.MANGO_AI;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("can't update cache cacheFileName=");
                sb2.append(C346680Dbj.LIZ(enterFrom, enterMethod));
                IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            } else if (botLists != null && (strLIZ = C346680Dbj.LIZ(enterFrom, enterMethod)) != null) {
                IMModuleTag iMModuleTag3 = IMModuleTag.MANGO_AI;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("use cache data, cacheFileName=");
                sb3.append(strLIZ);
                IMLog2.LIZ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                C2177331A3c.LJ(strLIZ, botLists);
            }
        } else {
            C0FXM c0fxmLIZ = AIDoubleManageUtils.LIZ(aLambdaS3S3300000_48.s1, aLambdaS3S3300000_48.s2, aLambdaS3S3300000_48.s0);
            if (c0fxmLIZ != null) {
                ((Function1) aLambdaS3S3300000_48.l3).invoke(c0fxmLIZ);
                IMModuleTag iMModuleTag4 = IMModuleTag.GROUP_AI;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("response?.statusCode = ");
                if (recommendAIDoubleListResponse != null) {
                    statusCode3 = recommendAIDoubleListResponse.getStatusCode();
                } else {
                    statusCode3 = null;
                }
                sb4.append(statusCode3);
                sb4.append(", use cache, cachedatasize = ");
                IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
            } else {
                ((Function1) aLambdaS3S3300000_48.l3).invoke(c0fxm);
                IMLog2.LJIIJ(IMModuleTag.GROUP_AI, "cache data null", null);
            }
            IMModuleTag iMModuleTag5 = IMModuleTag.GROUP_AI;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" response?.statusCode = ");
            if (recommendAIDoubleListResponse != null) {
                statusCode = recommendAIDoubleListResponse.getStatusCode();
            } else {
                statusCode = null;
            }
            sb5.append(statusCode);
            IMLog2.LIZJ(iMModuleTag5, StringBuilderCache.release(sb5));
            HashMap map = (HashMap) aLambdaS3S3300000_48.l4;
            if (recommendAIDoubleListResponse != null) {
                statusCode2 = recommendAIDoubleListResponse.getStatusCode();
            } else {
                statusCode2 = null;
            }
            map.put("error_code", String.valueOf(statusCode2));
            C1744320vNr c1744320vNr = (C1744320vNr) aLambdaS3S3300000_48.l5;
            HashMap map2 = (HashMap) aLambdaS3S3300000_48.l4;
            if (recommendAIDoubleListResponse != null) {
                statusCode6 = recommendAIDoubleListResponse.getStatusCode();
            }
            c1744320vNr.LIZIZ(String.valueOf(statusCode6), map2, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S3300000_48 aLambdaS3S3300000_48, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && iMUser.getUid() != null) {
            long leftShowTime = ((SocialInnerPushWidgetNB) aLambdaS3S3300000_48.l5).getLeftShowTime();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = aLambdaS3S3300000_48.s2;
            if (str != null) {
                linkedHashMap.put("push_type", str);
            }
            if (leftShowTime > IMProxy.get().getExperimentService().LJJLI()) {
                ILightInteractionService interactionService = IMProxy.get().getInteractionService();
                C1735060v8v c1735060v8v = new C1735060v8v();
                c1735060v8v.LJFF(((SocialInnerPushWidgetNB) aLambdaS3S3300000_48.l5).e);
                c1735060v8v.LJIILIIL(iMUser.getUid());
                c1735060v8v.LJI(new C1734970v8m("click_inner_push", null, linkedHashMap, linkedHashMap, null, false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048562));
                c1735060v8v.LIZIZ(new C1737590vD0((View) aLambdaS3S3300000_48.l4, (View) aLambdaS3S3300000_48.l3));
                c1735060v8v.LJII(new C1382170lxk(true, 2));
                interactionService.LIZJ(c1735060v8v.LIZ());
                SocialInnerPushWidgetNB socialInnerPushWidgetNB = (SocialInnerPushWidgetNB) aLambdaS3S3300000_48.l5;
                if (socialInnerPushWidgetNB.b == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "SocialInnerPushWidgetNB$sayHello$1_invoke_delayHandler");
                    socialInnerPushWidgetNB.b = transmitHandler;
                }
                SocialInnerPushWidgetNB socialInnerPushWidgetNB2 = (SocialInnerPushWidgetNB) aLambdaS3S3300000_48.l5;
                TransmitHandler transmitHandler2 = socialInnerPushWidgetNB2.b;
                if (transmitHandler2 != null) {
                    transmitHandler2.postDelayed(socialInnerPushWidgetNB2.j, IMProxy.get().getExperimentService().LJJLI());
                }
                IExternalInnerPushService innerPushService = IMProxy.get().getInnerPushService();
                Context context = ((SocialInnerPushWidgetNB) aLambdaS3S3300000_48.l5).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                innerPushService.LJJIJIIJI(iMUser, context, ((SocialInnerPushWidgetNB) aLambdaS3S3300000_48.l5).getRootBannerView(), aLambdaS3S3300000_48.s0, AFLambdaS346S0000000_48.get$arr$(626));
            } else {
                ILightInteractionService interactionService2 = IMProxy.get().getInteractionService();
                C1735060v8v c1735060v8v2 = new C1735060v8v();
                c1735060v8v2.LJFF(((SocialInnerPushWidgetNB) aLambdaS3S3300000_48.l5).e);
                c1735060v8v2.LJIILIIL(iMUser.getUid());
                c1735060v8v2.LJI(new C1734970v8m("click_inner_push", null, linkedHashMap, linkedHashMap, null, false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048562));
                interactionService2.LIZJ(c1735060v8v2.LIZ());
                IExternalInnerPushService innerPushService2 = IMProxy.get().getInnerPushService();
                Context context2 = ((SocialInnerPushWidgetNB) aLambdaS3S3300000_48.l5).getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                innerPushService2.LJJIJIIJI(iMUser, context2, ((SocialInnerPushWidgetNB) aLambdaS3S3300000_48.l5).getRootBannerView(), aLambdaS3S3300000_48.s0, new ALambdaS879S0100000_48((SocialInnerPushWidgetNB) aLambdaS3S3300000_48.l5, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
            }
        } else {
            IExternalInnerPushService innerPushService3 = IMProxy.get().getInnerPushService();
            Context context3 = ((SocialInnerPushWidgetNB) aLambdaS3S3300000_48.l5).getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            innerPushService3.LJJIIZI(context3, aLambdaS3S3300000_48.s1, "visitor_push", aLambdaS3S3300000_48.s0, null, null, aLambdaS3S3300000_48.s2, ((SocialInnerPushWidgetNB) aLambdaS3S3300000_48.l5).getRootBannerView());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S3300000_48(C1744320vNr c1744320vNr, C1744320vNr c1744320vNr2, HashMap<String, String> map, Function1<? super C0FXM, Unit> function1, String str, String str2, String str3) {
        super(1);
        this.$t = str3;
        this.l5 = c1744320vNr;
        this.l4 = c1744320vNr2;
        this.l3 = map;
        this.s1 = function1;
        this.s2 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S3300000_48(String str, String str2, String str3, String str4, Function1<? super C0FXM, Unit> function1, C1744320vNr c1744320vNr, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.s1 = str;
        this.s2 = str2;
        this.s0 = str3;
        this.l3 = str4;
        this.l5 = function1;
        this.l4 = c1744320vNr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S3300000_48(SocialInnerPushWidgetNB socialInnerPushWidgetNB, String str, View view, View view2, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l5 = socialInnerPushWidgetNB;
        this.s2 = str;
        this.l4 = view;
        this.l3 = view2;
        this.s0 = str2;
        this.s1 = str3;
    }
}
