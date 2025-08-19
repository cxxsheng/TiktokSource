package kotlin.jvm.internal;

import X.C1EWF;
import X.C925450a56;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.feed.services.AppointmentService;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.feed.widget.bottomsearch.PreviewBottomUniversalSearchWidget;
import com.ss.android.ugc.aweme.feed.widget.roombacksearchcard.LivePreviewRoomBackSearchCardWidget;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS52S1300000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS52S1300000_22 aLambdaS52S1300000_22, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message != null && StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "network not available", false, 2, (Object) null)) {
            ToastUtil.centerToast(R.string.__res_0x7f11a785);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11adf9);
        }
        ((AppointmentService) aLambdaS52S1300000_22.l3).logClickReserve("reserve_fail", (FeedItem) aLambdaS52S1300000_22.l2, aLambdaS52S1300000_22.s0, Long.valueOf(((Appointment) aLambdaS52S1300000_22.l1).appointmentId), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS52S1300000_22 aLambdaS52S1300000_22, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message != null && StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "network not available", false, 2, (Object) null)) {
            ToastUtil.centerToast(R.string.__res_0x7f11a785);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11adf9);
        }
        ((AppointmentService) aLambdaS52S1300000_22.l3).logClickReserve("reserve_fail", (FeedItem) aLambdaS52S1300000_22.l2, aLambdaS52S1300000_22.s0, Long.valueOf(((Appointment) aLambdaS52S1300000_22.l1).appointmentId), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS52S1300000_22 aLambdaS52S1300000_22, Object obj) {
        Word word;
        String recallSource;
        String qrecForSearch;
        String recommendReason;
        CommentExtraInfo extraInfo;
        CommentExtraInfo extraInfo2;
        CommentExtraInfo extraInfo3;
        TypeWords typeWords;
        List<Word> listLIZLLL;
        SuggestWordResponse response = (SuggestWordResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        List<TypeWords> listLIZ = response.LIZ();
        String tagIcon = null;
        if (listLIZ != null && (typeWords = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null && (listLIZLLL = typeWords.LIZLLL()) != null) {
            word = (Word) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZLLL);
        } else {
            word = null;
        }
        if (word == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("room_id=");
            sb.append((Long) aLambdaS52S1300000_22.l2);
            sb.append(", word is null");
            C1EWF.LIZIZ(4, "PreviewBottomUniversalSearchWidget", StringBuilderCache.release(sb));
            return new C925450a56(null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, 1048575);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("room_id=");
        sb2.append((Long) aLambdaS52S1300000_22.l2);
        sb2.append(", word=");
        sb2.append(word.getWord());
        sb2.append(", word_id=");
        sb2.append(word.getId());
        C1EWF.LIZIZ(4, "PreviewBottomUniversalSearchWidget", StringBuilderCache.release(sb2));
        long jOptLong = ((JSONObject) aLambdaS52S1300000_22.l1).optLong("valid_ts", 0L);
        String word2 = word.getWord();
        String id = word.getId();
        JSONObject jSONObjectOptJSONObject = ((JSONObject) aLambdaS52S1300000_22.l1).optJSONObject("after_feed_params");
        String strLIZJ = response.LIZJ();
        Params params = word.getParams();
        if (params != null) {
            recallSource = params.getRecallSource();
        } else {
            recallSource = null;
        }
        Params params2 = word.getParams();
        if (params2 != null && (extraInfo3 = params2.getExtraInfo()) != null) {
            qrecForSearch = extraInfo3.getQrecForSearch();
        } else {
            qrecForSearch = null;
        }
        Params params3 = word.getParams();
        if (params3 != null && (extraInfo2 = params3.getExtraInfo()) != null) {
            recommendReason = extraInfo2.getRecommendReason();
        } else {
            recommendReason = null;
        }
        C925450a56 c925450a56 = new C925450a56(word2, id, Long.valueOf(jOptLong), 0, jSONObjectOptJSONObject, (Long) aLambdaS52S1300000_22.l2, recallSource, strLIZJ, aLambdaS52S1300000_22.s0, qrecForSearch, recommendReason, null, null, null, null, response, 515072);
        PreviewBottomUniversalSearchWidget previewBottomUniversalSearchWidget = (PreviewBottomUniversalSearchWidget) aLambdaS52S1300000_22.l3;
        Params params4 = word.getParams();
        if (params4 != null && (extraInfo = params4.getExtraInfo()) != null) {
            tagIcon = extraInfo.getTagIcon();
        }
        previewBottomUniversalSearchWidget.getClass();
        if (tagIcon == null || tagIcon.length() == 0) {
            return c925450a56;
        }
        try {
            if (tagIcon == null) {
                tagIcon = "";
            }
            JSONObject jSONObject = new JSONObject(tagIcon);
            String strOptString = jSONObject.optString("uri");
            String strOptString2 = jSONObject.optString("text");
            String strOptString3 = jSONObject.optString("text_color");
            if (AnchorV3ParamKt.isNotNullOrEmpty(strOptString)) {
                try {
                    c925450a56.LJIIJ = strOptString;
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.bot7.pre40", "ana2taiicpar2", "java/lang/Exception", ProfileManager.VERSION);
                    return c925450a56;
                }
            }
            if (AnchorV3ParamKt.isNotNullOrEmpty(strOptString2)) {
                c925450a56.LJIIJJI = strOptString2;
            }
            if (!AnchorV3ParamKt.isNotNullOrEmpty(strOptString3)) {
                return c925450a56;
            }
            c925450a56.LJIIL = strOptString3;
            return c925450a56;
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0169 A[PHI: r13
      0x0169: PHI (r13v1 java.lang.String) = (r13v0 java.lang.String), (r13v3 java.lang.String), (r13v3 java.lang.String) binds: [B:65:0x0165, B:18:0x005c, B:20:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS52S1300000_22 r22, java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS52S1300000_22.invoke$3(kotlin.jvm.internal.ALambdaS52S1300000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S1300000_22(AppointmentService appointmentService, FeedItem feedItem, String str, Appointment appointment, int i) {
        super(1);
        this.$t = i;
        this.l3 = appointmentService;
        this.l2 = feedItem;
        this.s0 = str;
        this.l1 = appointment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S1300000_22(Long l, JSONObject jSONObject, String str, PreviewBottomUniversalSearchWidget previewBottomUniversalSearchWidget, int i) {
        super(1);
        this.$t = i;
        this.l2 = l;
        this.l1 = jSONObject;
        this.s0 = str;
        this.l3 = previewBottomUniversalSearchWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S1300000_22(JSONObject jSONObject, LivePreviewRoomBackSearchCardWidget livePreviewRoomBackSearchCardWidget, Long l, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = jSONObject;
        this.l3 = livePreviewRoomBackSearchCardWidget;
        this.l2 = l;
        this.s0 = str;
    }
}
