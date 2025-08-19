package com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz;

import X.C1022800cc7;
import X.C1030860cp7;
import X.C1229440hzP;
import X.C1318760kJT;
import X.C1671410tUG;
import X.C19RT;
import X.C19S0;
import X.C19S1;
import X.C19S2;
import X.C19S3;
import X.C19S5;
import X.C19S6;
import X.C19SC;
import X.C19SI;
import X.C19SN;
import X.C21581419Rh;
import X.C547420LSf;
import X.C857510Xdi;
import X.InterfaceC21581719Rk;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.desc.config.EnterDetailPageByLongPressDesc;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseConfig;
import com.ss.android.ugc.aweme.feed.mensa.MensaEventFunction;
import com.ss.android.ugc.aweme.feed.mensa.behavior.event.MensaEventPriority;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.VideoMaskLayerConfigExp;
import com.ss.android.ugc.aweme.feed.quick.helper.DescCommonHelper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes40.dex */
public final class MaskLayerEventListener extends C19S5 {
    public static final MaskLayerEventListener LIZ = new MaskLayerEventListener();
    public static final MensaEventPriority LIZIZ = MensaEventPriority.MASK_LAYER;
    public static final C19S6 LIZJ = C19SI.LIZJ(C19SI.LIZJ(C19SI.LIZJ(C19SI.LIZJ(C19S0.LIZIZ, C19S2.LIZIZ), C19S3.LIZIZ), C19S1.LIZIZ), C1030860cp7.LIZIZ);

    @Override // X.C19S5
    public final MensaEventPriority LIZ() {
        return LIZIZ;
    }

    @Override // X.C19S5
    public final C19SN LIZIZ() {
        return LIZJ;
    }

    @Override // X.C19S5
    public final MensaEventFunction LIZJ(C19SN mEvent, MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mEvent, "mEvent");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return LIZLLL(mEvent, mContext, string);
    }

    @Override // X.C19S5
    public final MensaEventFunction LIZLLL(C19SN mEvent, MensaContext mContext, String processId) {
        String str;
        Intrinsics.checkNotNullParameter(mEvent, "mEvent");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(processId, "processId");
        Aweme awemeLIZIZ = C19RT.LIZIZ(mContext);
        if (awemeLIZIZ == null) {
            return null;
        }
        C2PreviewViewModel.w = System.currentTimeMillis();
        if (Intrinsics.areEqual(mEvent, C19S0.LIZIZ)) {
            C1022800cc7.LIZ(16, awemeLIZIZ.getAid());
            return LJ(mContext, mEvent, "click_caption", processId);
        }
        if (Intrinsics.areEqual(mEvent, C19S2.LIZIZ)) {
            DppAIPanelExp.Config config = DppAIPanelExp.LIZ;
            if (DppAIPanelExp.LIZ(C19RT.LIZIZ(mContext), C19RT.LJ(mContext))) {
                return LJ(mContext, mEvent, "ai_parse", processId);
            }
            return LJ(mContext, mEvent, "click_btn", processId);
        }
        if (Intrinsics.areEqual(mEvent, C19S3.LIZIZ)) {
            return LJ(mContext, mEvent, "click_long_caption", processId);
        }
        if (Intrinsics.areEqual(mEvent, C1030860cp7.LIZIZ)) {
            return LJ(mContext, mEvent, "click_blank", processId);
        }
        if (!Intrinsics.areEqual(mEvent, C19S1.LIZIZ) || !((Boolean) ClickDescLayerMaskRelatedCommendExp.LIZLLL.getValue()).booleanValue() || awemeLIZIZ.isAd()) {
            return null;
        }
        List<InterfaceC21581719Rk> extendEvents = mContext.getExtendEvents();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = extendEvents.iterator();
        while (it.hasNext()) {
            C19SC c19scProvideCommonConfigInterceptor = ((InterfaceC21581719Rk) it.next()).provideCommonConfigInterceptor();
            if (c19scProvideCommonConfigInterceptor != null) {
                arrayList.add(c19scProvideCommonConfigInterceptor);
            }
        }
        Iterator it2 = C547420LSf.LIZ(arrayList, MaskLayerEventListener$onEvent$2.INSTANCE, C21581419Rh.LIZLLL).iterator();
        while (it2.hasNext()) {
            if (((C19SC) it2.next()).avoidEnterMaskLayerByClickSpan(mContext, C19RT.LIZIZ(mContext))) {
                return null;
            }
        }
        TextExtraStruct textExtraStruct = mContext.getMParams().LJJIZ;
        if (textExtraStruct == null) {
            return null;
        }
        if (textExtraStruct.getType() != 1 && (textExtraStruct.getType() != 0 || textExtraStruct.getSubtype() != 0)) {
            return null;
        }
        int type = textExtraStruct.getType();
        if (type != 0) {
            if (type != 1) {
                if (type != 5) {
                    str = "other";
                } else {
                    str = "click_word";
                }
            } else {
                str = "click_hashtag";
            }
        } else {
            str = "click_at";
        }
        return LJ(mContext, mEvent, str, processId);
    }

    public static MensaEventFunction LJ(final MensaContext mensaContext, C19SN c19sn, final String str, final String str2) {
        final int iIntValue;
        ScrollMentionTextView scrollMentionTextViewLIZLLL;
        Integer num;
        C1318760kJT c1318760kJT;
        MensaParams mParams = mensaContext.getMParams();
        final Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
        VideoItemParams videoItemParams = mParams.LIZJ;
        if (videoItemParams == null) {
            return null;
        }
        if (Intrinsics.areEqual(str, "click_long_caption") && !((Boolean) EnterDetailPageByLongPressDesc.LIZ.getValue()).booleanValue()) {
            return null;
        }
        if (DetailPagePauseConfig.LIZIZ() && mParams.LJIILL) {
            return null;
        }
        final boolean z = mParams.LJIJJLI;
        final int i = mParams.LJIJ;
        final int i2 = mParams.LJIJI;
        final boolean z2 = mParams.LJJIII;
        if (DescCommonHelper.LJII(C19RT.LIZJ(mensaContext), videoItemParams)) {
            C1318760kJT c1318760kJT2 = videoItemParams.mDataCenter;
            if (c1318760kJT2 != null && (num = (Integer) c1318760kJT2.get("dpp_from_preload")) != null) {
                iIntValue = num.intValue();
                if (iIntValue > 0 && (c1318760kJT = videoItemParams.mDataCenter) != null) {
                    c1318760kJT.bl1(0, "dpp_from_preload");
                }
            } else {
                iIntValue = 0;
            }
            FragmentActivity fragmentActivityLIZ = C19RT.LIZ(mensaContext);
            C857510Xdi c857510Xdi = new C857510Xdi();
            c857510Xdi.LIZIZ = str2;
            c857510Xdi.LIZJ = "video_more";
            DetailPagePanelProxy.LJIIIIZZ(fragmentActivityLIZ, videoItemParams, str, c857510Xdi);
            Task.call(new Callable() { // from class: X.0i1j
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int iMax;
                    String aid;
                    Object obj;
                    Map<String, String> mapLJII;
                    if (z) {
                        iMax = Math.max(0, i - i2);
                    } else {
                        iMax = 0;
                    }
                    Pair[] pairArr = new Pair[13];
                    StringBuilder sb = StringBuilderCache.get();
                    String str3 = "";
                    sb.append("");
                    sb.append(C19RT.LJ(mensaContext));
                    pairArr[0] = TuplesKt.to("enter_from", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("");
                    Aweme aweme = awemeLIZIZ;
                    String authorUid = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb2.append(aid);
                    pairArr[1] = TuplesKt.to("group_id", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("");
                    Aweme aweme2 = awemeLIZIZ;
                    if (aweme2 != null) {
                        authorUid = aweme2.getAuthorUid();
                    }
                    sb3.append(authorUid);
                    pairArr[2] = TuplesKt.to("author_id", StringBuilderCache.release(sb3));
                    pairArr[3] = TuplesKt.to("process_id", str2);
                    boolean z3 = z2;
                    String str4 = ProfileManager.VERSION;
                    if (!z3) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    pairArr[4] = TuplesKt.to("is_fold", obj);
                    Aweme aweme3 = awemeLIZIZ;
                    if (aweme3 == null || !aweme3.isAd()) {
                        str4 = "0";
                    }
                    pairArr[5] = TuplesKt.to("if_ad", str4);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("");
                    sb4.append(iMax);
                    pairArr[6] = TuplesKt.to("fold_row", StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("");
                    sb5.append(str);
                    pairArr[7] = TuplesKt.to("click_method", StringBuilderCache.release(sb5));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("");
                    sb6.append(C1667410tNo.LIZJ(awemeLIZIZ));
                    pairArr[8] = TuplesKt.to("item_play_time", StringBuilderCache.release(sb6));
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("");
                    sb7.append(i);
                    pairArr[9] = TuplesKt.to("spread_row", StringBuilderCache.release(sb7));
                    pairArr[10] = TuplesKt.to("is_from_preload", String.valueOf(iIntValue));
                    pairArr[11] = TuplesKt.to("clue_is_biz_account", AdAppendLogUtils.LJIIIIZZ().LJFF(awemeLIZIZ));
                    if (C1700380uEz.LIZ(awemeLIZIZ)) {
                        str3 = "playlet";
                    }
                    pairArr[12] = TuplesKt.to("business_type", str3);
                    Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                    Aweme aweme4 = awemeLIZIZ;
                    MensaContext mensaContext2 = mensaContext;
                    if (C1700380uEz.LIZ(aweme4) && (mapLJII = C1697090u9g.LJII(C19RT.LJ(mensaContext2), "video_title_click", MapsKt__MapsKt.emptyMap(), aweme4, null, Boolean.FALSE)) != null && TypeIntrinsics.isMutableMap(mapMapOf)) {
                        mapMapOf.putAll(mapLJII);
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title_click", (Map<String, String>) mapMapOf, "com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz.MaskLayerEventListener", "com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz.MaskLayerEventListener$handleClickByDescMaskLayer$2", "call", "()V", "0");
                    return Unit.INSTANCE;
                }
            }, MobClickHelper.getExecutorService());
            if (c19sn.LIZ == 8 && (scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mensaContext)) != null) {
                scrollMentionTextViewLIZLLL.performHapticFeedback(0, 1);
            }
            C1229440hzP.LIZIZ("video_title_function", videoItemParams.getEventType());
            if (awemeLIZIZ != null && C1671410tUG.LIZLLL(awemeLIZIZ)) {
                return MensaEventFunction.PIC_MORE;
            }
            return MensaEventFunction.VIDEO_MORE;
        }
        if (!Intrinsics.areEqual(videoItemParams.getEventType(), "homepage_hot") && VideoMaskLayerConfigExp.LIZ()) {
            int i3 = c19sn.LIZ;
            PlatformDescEventListener platformDescEventListener = PlatformDescEventListener.LIZ;
            platformDescEventListener.getClass();
            if ((i3 & PlatformDescEventListener.LIZJ.LIZ) == c19sn.LIZ) {
                platformDescEventListener.LIZLLL(c19sn, mensaContext, str2);
                return MensaEventFunction.OTHER;
            }
        }
        return null;
    }
}
