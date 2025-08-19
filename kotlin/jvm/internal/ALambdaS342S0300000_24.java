package kotlin.jvm.internal;

import X.AbstractC1040350d4Q;
import X.C01B4;
import X.C08C8;
import X.C1025820cgz;
import X.C1027160cj9;
import X.C1027180cjB;
import X.C1027220cjF;
import X.C1027230cjG;
import X.C1027270cjK;
import X.C1027320cjP;
import X.C1027390cjW;
import X.C1027860ckH;
import X.C1028260ckv;
import X.C1028670cla;
import X.C1040250d4G;
import X.C1040310d4M;
import X.C1042500d7t;
import X.C1042520d7v;
import X.C1042550d7y;
import X.C1042590d82;
import X.C1047100dFJ;
import X.C1052020dNF;
import X.C14KQ;
import X.C1690690tzM;
import X.C1835810xlQ;
import X.C819590Vyk;
import X.InterfaceC1040320d4N;
import Y.ACListenerS255S0200000_24;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.utils.ToastUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive.InteractiveViewModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentInputFragment;
import com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager;
import com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.ECVideoViewHolder;
import com.ss.android.ugc.aweme.commerce.sdk.proxy.CommerceMainServiceUtil;
import com.ss.android.ugc.aweme.commerce.sdk.util.OpenThirdPlatformUtil;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commerce.service.models.DetailPromotion;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPublishTips;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.setting.model.AwemeSettings;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class ALambdaS342S0300000_24 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS342S0300000_24 aLambdaS342S0300000_24, Object obj, Object obj2) {
        CheckMsgInfo checkMsgInfoLIZ;
        IMConversation iMConversation = (IMConversation) obj;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj2;
        boolean z = false;
        if (c1835810xlQ != null && c1835810xlQ.LIZLLL == 0) {
            z = true;
        }
        String conversationId = null;
        if (!z) {
            Context context = (Context) aLambdaS342S0300000_24.l0;
            if (c1835810xlQ != null && (checkMsgInfoLIZ = c1835810xlQ.LIZ()) != null) {
                conversationId = checkMsgInfoLIZ.getStatusMsg();
            }
            ToastUtils.showToast(context, conversationId);
            ((Function0) aLambdaS342S0300000_24.l1).invoke();
        } else {
            Function2 function2 = (Function2) aLambdaS342S0300000_24.l2;
            if (iMConversation != null) {
                conversationId = iMConversation.getConversationId();
            }
            function2.invoke(conversationId, c1835810xlQ.LJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS342S0300000_24 aLambdaS342S0300000_24, Object obj, Object obj2) {
        int i;
        Context contextLJIIIZ;
        Exception exc = (Exception) obj2;
        C1040250d4G.LIZIZ((C1040310d4M) aLambdaS342S0300000_24.l1, (List) aLambdaS342S0300000_24.l0, true);
        if (((C1040310d4M) aLambdaS342S0300000_24.l1).LIZLLL == 1) {
            i = R.string.__res_0x7f112497;
        } else {
            i = R.string.__res_0x7f11b4dc;
        }
        AbstractC1040350d4Q<?> abstractC1040350d4Q = ((InteractiveViewModel) aLambdaS342S0300000_24.l2).LIZJ;
        if (abstractC1040350d4Q != null) {
            contextLJIIIZ = abstractC1040350d4Q.LJIIIZ();
        } else {
            contextLJIIIZ = null;
        }
        C819590Vyk.LJFF(contextLJIIIZ, exc, i);
        List list = (List) aLambdaS342S0300000_24.l0;
        InteractiveViewModel interactiveViewModel = (InteractiveViewModel) aLambdaS342S0300000_24.l2;
        C1040310d4M c1040310d4M = (C1040310d4M) aLambdaS342S0300000_24.l1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            InterfaceC1040320d4N interfaceC1040320d4N = (InterfaceC1040320d4N) ((LinkedHashMap) interactiveViewModel.LIZ).get(Integer.valueOf(iIntValue));
            if (interfaceC1040320d4N != null) {
                interfaceC1040320d4N.LIZ(c1040310d4M, exc);
            }
        }
        ((InteractiveViewModel) aLambdaS342S0300000_24.l2).LJIIIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS342S0300000_24 aLambdaS342S0300000_24, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        ECVideoViewHolder eCVideoViewHolder = (ECVideoViewHolder) aLambdaS342S0300000_24.l2;
        if (eCVideoViewHolder.LJIIL) {
            if (zBooleanValue) {
                eCVideoViewHolder.LJI();
            } else {
                ((C1027860ckH) aLambdaS342S0300000_24.l0).LJJJZ = str;
                C1027220cjF.LIZIZ().logCommerceEvents("load_multi_product_video_card_api_fail", (C1027860ckH) aLambdaS342S0300000_24.l0);
                C1028260ckv c1028260ckv = (C1028260ckv) aLambdaS342S0300000_24.l1;
                if (c1028260ckv.f2822m) {
                    TerminalMonitor.monitorStatusRate("aweme_commerce_card_display_error_rate", 0, c1028260ckv.q);
                } else if (c1028260ckv.n) {
                    TerminalMonitor.monitorStatusRate("aweme_commerce_card_display_error_rate", 1, c1028260ckv.q);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("【load_multi_product_video_card_api_fai】, awemeID = ");
                sb.append(((C1027860ckH) aLambdaS342S0300000_24.l0).LJJJJLL);
                sb.append(", author_id=");
                sb.append(((C1027860ckH) aLambdaS342S0300000_24.l0).LJI);
                sb.append(", fail_msg=");
                sb.append(((C1027860ckH) aLambdaS342S0300000_24.l0).LJJJZ);
                sb.append(",avideo_source_page=");
                sb.append(((C1027860ckH) aLambdaS342S0300000_24.l0).LJJJJZI);
                sb.append("from_ad_data=");
                sb.append(((C1027860ckH) aLambdaS342S0300000_24.l0).LJJJLIIL);
                sb.append("from_star_atlas=");
                sb.append(((C1027860ckH) aLambdaS342S0300000_24.l0).LJJJLL);
                sb.append("meta_param=");
                sb.append(((C1027860ckH) aLambdaS342S0300000_24.l0).LJJJJZ);
                CrashlyticsWrapper.log(4, "feed_anchor_ec", StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS342S0300000_24 aLambdaS342S0300000_24, Object obj, Object obj2) {
        String strLIZ;
        String strLIZJ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            if (zBooleanValue2) {
                OpenThirdPlatformUtil.LIZIZ((Activity) aLambdaS342S0300000_24.l0, (C1042500d7t) aLambdaS342S0300000_24.l2);
                Function1 function1 = (Function1) aLambdaS342S0300000_24.l1;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
            } else {
                Activity activity = (Activity) aLambdaS342S0300000_24.l0;
                C1042500d7t thirdParam = (C1042500d7t) aLambdaS342S0300000_24.l2;
                ALambdaS247S0300000_24 aLambdaS247S0300000_24 = new ALambdaS247S0300000_24(activity, (Activity) thirdParam, (C1042500d7t) aLambdaS342S0300000_24.l1, (Function1<? super Boolean, Unit>) 30);
                Intrinsics.checkNotNullParameter(thirdParam, "thirdParam");
                if (activity != null) {
                    AwemeSettings.LIZ().getClass();
                    AwemeSettings.ShoppingConfig shoppingConfigLIZJ = AwemeSettings.LIZJ();
                    if (shoppingConfigLIZJ != null && !shoppingConfigLIZJ.lawWindow) {
                        aLambdaS247S0300000_24.invoke(Boolean.TRUE);
                    } else {
                        long j = thirdParam.LIZ;
                        HashMap mapLIZ = C08C8.LIZ();
                        C1042550d7y c1042550d7yLIZ = C1042590d82.LIZ(j);
                        if (c1042550d7yLIZ == null || (strLIZ = c1042550d7yLIZ.LIZ()) == null) {
                            strLIZ = "unknown_type";
                        }
                        String str = (String) mapLIZ.get(strLIZ);
                        String str2 = "";
                        if (str == null) {
                            str = "";
                        }
                        if (!TextUtils.isEmpty(str)) {
                            aLambdaS247S0300000_24.invoke(Boolean.TRUE);
                        } else {
                            C1042550d7y c1042550d7yLIZ2 = C1042590d82.LIZ(thirdParam.LIZ);
                            if (c1042550d7yLIZ2 != null && (strLIZJ = c1042550d7yLIZ2.LIZJ()) != null) {
                                str2 = strLIZJ;
                            }
                            if (TextUtils.isEmpty(str2)) {
                                aLambdaS247S0300000_24.invoke(Boolean.TRUE);
                            } else {
                                AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                                builder.setTitle(str2);
                                builder.setPositiveButton(R.string.__res_0x7f111e60, new ACListenerS255S0200000_24(thirdParam, (C1042500d7t) aLambdaS247S0300000_24, (Function1<? super Boolean, Unit>) 3));
                                builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS255S0200000_24(thirdParam, (C1042500d7t) aLambdaS247S0300000_24, (Function1<? super Boolean, Unit>) 4));
                                builder.show();
                                C1028670cla c1028670cla = thirdParam.LJI;
                                if (c1028670cla != null) {
                                    C1042520d7v c1042520d7v = new C1042520d7v();
                                    c1042520d7v.LJIIIIZZ = null;
                                    c1042520d7v.LJIIIZ = c1028670cla.LIZ;
                                    c1042520d7v.LJIIJ = c1028670cla.LIZIZ;
                                    c1042520d7v.LJFF = c1028670cla.LIZJ;
                                    c1042520d7v.LJ = c1028670cla.LIZLLL;
                                    c1042520d7v.LJIIJJI = null;
                                    c1042520d7v.LJIIL = null;
                                    c1042520d7v.LJI = c1028670cla.LJ;
                                    c1042520d7v.LJII = null;
                                    c1042520d7v.LJI();
                                }
                            }
                        }
                    }
                }
            }
        } else {
            Function1 function12 = (Function1) aLambdaS342S0300000_24.l1;
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS342S0300000_24 aLambdaS342S0300000_24, Object obj, Object obj2) {
        Aweme awemeLIZIZ;
        FragmentActivity activity = (FragmentActivity) obj;
        Context context = (Context) obj2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(context, "context");
        NormalCommentEditManager normalCommentEditManager = ((CommentInputFragment) aLambdaS342S0300000_24.l2).H;
        if (normalCommentEditManager != null) {
            normalCommentEditManager.n3((Comment) aLambdaS342S0300000_24.l0);
        }
        if (CommentFeatureSettingsForPublishTips.LIZ() && StringExtKt.isNotNullOrEmpty(((CommentResponse) aLambdaS342S0300000_24.l1).LJJZZIII())) {
            DuxToast.showText(((CommentInputFragment) aLambdaS342S0300000_24.l2).requireContext(), ((CommentResponse) aLambdaS342S0300000_24.l1).LJJZZIII());
        } else if (Intrinsics.areEqual(((CommentInputFragment) aLambdaS342S0300000_24.l2).getEventType(), "comment_board")) {
            DuxToast.showText(((CommentInputFragment) aLambdaS342S0300000_24.l2).requireContext(), context.getString(R.string.__res_0x7f11168d));
        } else {
            DuxToast.showText(((CommentInputFragment) aLambdaS342S0300000_24.l2).requireContext(), context.getString(R.string.__res_0x7f1116a8));
        }
        ((CommentInputFragment) aLambdaS342S0300000_24.l2).K = false;
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LJJIIZ(context, (CommentResponse) aLambdaS342S0300000_24.l1);
        String str = null;
        if (C1047100dFJ.LIZ(((CommentInputFragment) aLambdaS342S0300000_24.l2).LJIIJJI())) {
            CommentDependService commentDependServiceCreateCommentDependServicebyMonsterPlugin = CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false);
            CommentRoot<?> commentRootLJIIJJI = ((CommentInputFragment) aLambdaS342S0300000_24.l2).LJIIJJI();
            if (commentRootLJIIJJI != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI);
            } else {
                awemeLIZIZ = null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("module", "bottom_comment");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ui.CommentInputFragment$onCommentInputPublishSuccess$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            commentDependServiceCreateCommentDependServicebyMonsterPlugin.logFeedRawAdComment(context, awemeLIZIZ, "comment_sign", jSONObject);
        }
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        if (((CommentInputFragment) aLambdaS342S0300000_24.l2).LJIIJJI() != null) {
            CommentRoot<?> commentRootLJIIJJI2 = ((CommentInputFragment) aLambdaS342S0300000_24.l2).LJIIJJI();
            if (commentRootLJIIJJI2 != null) {
                str = commentRootLJIIJJI2.LIZ;
            }
            if (!commentServiceLLLL.LJJJJJ(activity, str)) {
                commentServiceLLLL.LJLJI(activity, (Comment) aLambdaS342S0300000_24.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS342S0300000_24 aLambdaS342S0300000_24, Object obj, Object obj2) throws JSONException {
        JSONObject jSONObjectLJ;
        String entranceInfo;
        String strOptString;
        JSONObject jSONObject;
        String strOptString2;
        String ecParams;
        String anchorContent;
        String strOptString3;
        Map<String, String> mapLJIILLIIL;
        Pair<String, String> pairLJIILL;
        String productId;
        String first;
        String strOptString4;
        JSONObject jSONObjectLJ2;
        String tracker;
        DetailPromotion data = (DetailPromotion) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(data, "data");
        CommerceMainServiceUtil.LIZ().LIZ(AppContextManager.INSTANCE.getApplicationContext(), (Aweme) aLambdaS342S0300000_24.l0);
        FeedParam feedParam = ((ECVideoViewHolder) aLambdaS342S0300000_24.l2).LJ;
        String second = null;
        if (feedParam != null && (tracker = feedParam.getTracker()) != null) {
            jSONObjectLJ = C1027390cjW.LJ(tracker);
        } else {
            jSONObjectLJ = null;
        }
        FeedParam feedParam2 = ((ECVideoViewHolder) aLambdaS342S0300000_24.l2).LJ;
        if (feedParam2 != null) {
            entranceInfo = feedParam2.getEntranceInfo();
        } else {
            entranceInfo = null;
        }
        if (!TextUtils.isEmpty(entranceInfo)) {
            FeedParam feedParam3 = ((ECVideoViewHolder) aLambdaS342S0300000_24.l2).LJ;
            if (feedParam3 != null) {
                strOptString = feedParam3.getEntranceInfo();
                if (strOptString != null || (jSONObject = C1027390cjW.LJ(strOptString)) == null) {
                }
            }
            jSONObject = new JSONObject();
        } else {
            if (jSONObjectLJ != null) {
                strOptString = jSONObjectLJ.optString("entrance_info");
                if (strOptString != null) {
                }
            }
            jSONObject = new JSONObject();
        }
        if (jSONObjectLJ != null) {
            String strOptString5 = jSONObjectLJ.optString("ecom_scene_id");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strOptString5, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : listSplit$default) {
                if (!Intrinsics.areEqual(obj3, "1002")) {
                    arrayList.add(obj3);
                }
            }
            arrayList.add("1002");
            jSONObjectLJ.put("ecom_scene_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
        String str = "";
        if (jSONObjectLJ == null || (strOptString2 = jSONObjectLJ.optString("ecom_entrance_form", "")) == null) {
            strOptString2 = "";
        }
        ECVideoViewHolder eCVideoViewHolder = (ECVideoViewHolder) aLambdaS342S0300000_24.l2;
        Context context = ((C1028260ckv) aLambdaS342S0300000_24.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        JSONObject jSONObjectLJIIIZ = eCVideoViewHolder.LJIIIZ(context);
        ((ECVideoViewHolder) aLambdaS342S0300000_24.l2).getClass();
        if (jSONObjectLJIIIZ != null) {
            jSONObject.put("search_params", jSONObjectLJIIIZ);
        }
        FeedParam feedParam4 = ((ECVideoViewHolder) aLambdaS342S0300000_24.l2).LJ;
        if (feedParam4 != null) {
            ecParams = feedParam4.getEcParams();
        } else {
            ecParams = null;
        }
        JSONObject jSONObjectLJ3 = C1027390cjW.LJ(ecParams);
        if (jSONObjectLJ3 != null) {
            Iterator<String> itKeys = jSONObjectLJ3.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectLJ3.optString(next));
            }
        }
        String requestId = ((Aweme) aLambdaS342S0300000_24.l0).getRequestId();
        if (requestId != null) {
            str = requestId;
        }
        jSONObject.put("request_id", str);
        SimplePromotion promotion = ((Aweme) aLambdaS342S0300000_24.l0).getPromotion();
        if (promotion != null) {
            anchorContent = promotion.getAnchorContent();
        } else {
            anchorContent = null;
        }
        JSONObject jSONObjectLJ4 = C1027390cjW.LJ(anchorContent);
        if (jSONObjectLJ4 != null) {
            strOptString3 = jSONObjectLJ4.optString("tag_extra_list");
        } else {
            strOptString3 = null;
        }
        C1027270cjK c1027270cjKLIZIZ = C1027180cjB.LIZIZ(strOptString3);
        String str2 = c1027270cjKLIZIZ.LIZ;
        if (str2 != null) {
            jSONObject.put("anchor_detail_info", str2);
        }
        String str3 = c1027270cjKLIZIZ.LIZIZ;
        if (str3 != null) {
            jSONObject.put("sellpoint_bp_video", str3);
        }
        jSONObject.put("is_label_show", ProfileManager.VERSION);
        if (jSONObjectLJ != null) {
            Iterator<String> itKeys2 = jSONObjectLJ.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                Intrinsics.checkNotNull(next2, "null cannot be cast to non-null type kotlin.String");
                String str4 = next2;
                if (!Intrinsics.areEqual(str4, "entrance_info")) {
                    jSONObject.put(str4, jSONObjectLJ.optString(str4));
                }
            }
        }
        Gson gson = new Gson();
        SimplePromotion simplePromotion = (SimplePromotion) GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, data), SimplePromotion.class);
        JSONObject jSONObjectLJ5 = C1027390cjW.LJ(data.getAnchorContent());
        if (jSONObjectLJ5 != null && (strOptString4 = jSONObjectLJ5.optString("extra_log")) != null && (jSONObjectLJ2 = C1027390cjW.LJ(strOptString4)) != null) {
            ((ECVideoViewHolder) aLambdaS342S0300000_24.l2).getClass();
            mapLJIILLIIL = ECVideoViewHolder.LJIILLIIL(jSONObjectLJ2);
        } else {
            mapLJIILLIIL = null;
        }
        simplePromotion.setExtraLog(mapLJIILLIIL);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("btm_id", ((ECVideoViewHolder) aLambdaS342S0300000_24.l2).LJIIJJI());
        jSONObject.put("anchor_extras_info", jSONObject2);
        if (C01B4.LIZ()) {
            C1025820cgz c1025820cgz = new C1025820cgz();
            c1025820cgz.LJ = true;
            C1027220cjF.LIZ().LIZLLL(((ECVideoViewHolder) aLambdaS342S0300000_24.l2).LIZLLL, (Aweme) aLambdaS342S0300000_24.l0, simplePromotion, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), null, "click_transform_card", "transform_card", "product_card", ((C1028260ckv) aLambdaS342S0300000_24.l1).getEnterFrom(), c1025820cgz, ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition(), String.valueOf(iIntValue), false, null, "c70244.d89127", null, Boolean.FALSE);
        } else {
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            Context context2 = ((C1028260ckv) aLambdaS342S0300000_24.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Aweme aweme = (Aweme) aLambdaS342S0300000_24.l0;
            String enterFrom = ((C1028260ckv) aLambdaS342S0300000_24.l1).getEnterFrom();
            long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            if (TextUtils.isEmpty(strOptString2)) {
                strOptString2 = "transform_card";
            }
            String strValueOf = String.valueOf(iIntValue);
            C1025820cgz c1025820cgz2 = new C1025820cgz();
            c1025820cgz2.LJ = true;
            iCommerceServiceLIZIZ.onFeedAnchorClick(context2, aweme, simplePromotion, false, enterFrom, "click_transform_card", "transform_card", currentPosition, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strOptString2, jSONObjectLJIIIZ, strValueOf, c1025820cgz2, null, null, -1, "multi_product_card", ((ECVideoViewHolder) aLambdaS342S0300000_24.l2).LIZLLL, Boolean.FALSE, null, null);
            if (C1027230cjG.LIZ()) {
                C1027320cjP c1027320cjP = C1027320cjP.LIZ;
                Aweme aweme2 = (Aweme) aLambdaS342S0300000_24.l0;
                c1027320cjP.getClass();
                C1027160cj9 c1027160cj9LIZ = C1027320cjP.LIZ(aweme2);
                if (c1027160cj9LIZ != null) {
                    pairLJIILL = c1027160cj9LIZ.LJIILL();
                } else {
                    pairLJIILL = null;
                }
                IShopAnchorService iShopAnchorServiceLIZ = C1027220cjF.LIZ();
                String aid = ((Aweme) aLambdaS342S0300000_24.l0).getAid();
                SimplePromotion promotion2 = ((Aweme) aLambdaS342S0300000_24.l0).getPromotion();
                if (promotion2 != null) {
                    productId = promotion2.getProductId();
                } else {
                    productId = null;
                }
                String authorUid = ((Aweme) aLambdaS342S0300000_24.l0).getAuthorUid();
                String enterFrom2 = ((C1028260ckv) aLambdaS342S0300000_24.l1).getEnterFrom();
                if (pairLJIILL != null) {
                    first = pairLJIILL.getFirst();
                    second = pairLJIILL.getSecond();
                } else {
                    first = null;
                }
                iShopAnchorServiceLIZ.LJ(aid, productId, authorUid, enterFrom2, "click_transform_card", first, second, (Aweme) aLambdaS342S0300000_24.l0);
            }
        }
        try {
            CrashlyticsWrapper.log("ABSDK_COMMERCE_LOG Anchor pre " + C14KQ.LIZ());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vie11.ECVideoViewHolder$preloadCommerceCard$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS342S0300000_24(Aweme aweme, ECVideoViewHolder eCVideoViewHolder, C1028260ckv c1028260ckv, int i) {
        super(2);
        this.$t = i;
        this.l0 = aweme;
        this.l2 = eCVideoViewHolder;
        this.l1 = c1028260ckv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS342S0300000_24(ECVideoViewHolder eCVideoViewHolder, C1027860ckH c1027860ckH, C1028260ckv c1028260ckv, int i) {
        super(2);
        this.$t = i;
        this.l2 = eCVideoViewHolder;
        this.l0 = c1027860ckH;
        this.l1 = c1028260ckv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS342S0300000_24(CommentInputFragment commentInputFragment, Comment comment, CommentResponse commentResponse, int i) {
        super(2);
        this.$t = i;
        this.l2 = commentInputFragment;
        this.l0 = comment;
        this.l1 = commentResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS342S0300000_24(Activity activity, Activity activity2, C1042500d7t c1042500d7t, Function1<? super Boolean, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l0 = activity;
        this.l2 = activity2;
        this.l1 = c1042500d7t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS342S0300000_24(C1040310d4M c1040310d4M, C1040310d4M c1040310d4M2, InteractiveViewModel interactiveViewModel, List<Integer> list) {
        super(2);
        this.$t = list;
        this.l1 = c1040310d4M;
        this.l2 = c1040310d4M2;
        this.l0 = interactiveViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS342S0300000_24(Context context, Context context2, Function0<Unit> function0, Function2<? super String, ? super String, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l0 = context;
        this.l1 = context2;
        this.l2 = function0;
    }
}
