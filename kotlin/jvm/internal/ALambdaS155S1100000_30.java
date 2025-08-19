package kotlin.jvm.internal;

import X.AbstractC1473190oKY;
import X.AbstractC1474130oM4;
import X.C0BEL;
import X.C12M5;
import X.C1408020mdR;
import X.C1408240mdn;
import X.C1408250mdo;
import X.C1410900mi5;
import X.C1431000nEV;
import X.C1431010nEW;
import X.C1438030nPq;
import X.C1438040nPr;
import X.C1438050nPs;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1465310o7q;
import X.C1465560o8F;
import X.C1466600o9v;
import X.C1470520oGF;
import X.C1471210oHM;
import X.C1473160oKV;
import X.C1473170oKW;
import X.C1473200oKZ;
import X.C1473210oKa;
import X.C1475140oNh;
import X.C1475190oNm;
import X.C1476450oPo;
import X.C1476560oPz;
import X.C1485210odw;
import X.C1621630sBy;
import X.C2585209xv;
import X.C268930AZc;
import X.C289910BHu;
import X.C407690Frw;
import X.C407710Fry;
import X.C941030aUE;
import X.C944220aZN;
import X.InterfaceC1162704Zy;
import X.InterfaceC1438060nPt;
import X.InterfaceC1487800oi7;
import X.InterfaceC1787506sY;
import Y.AOSubscribeS54S1200000_30;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.camera.CameraDirtyCheckController;
import com.bytedance.android.live.broadcastgame.opengame.lynx.LynxOpenPlugin;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.browser.jsbridge.state.observable.RoomMessageState;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.CheckSellingPointRejectType;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.search.MiniAppChooseSearchViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardTitleEditorDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.TextPosterHelper;
import com.bytedance.android.live.openplatform.impl.miniappanchor.openapi.method.SubscribeAudiencesFollowActionMethod;
import com.bytedance.android.live.openplatform.impl.miniappanchor.openapi.method.SubscribeSpecifiedContentCommentMethod;
import com.bytedance.android.live.openplatform.impl.miniappanchor.openapi.method.SubscribeSpecifiedUserCommentMethod;
import com.bytedance.android.live.openplatform.impl.miniappanchor.openapi.method.UnsubscribeAudiencesFollowActionMethod;
import com.bytedance.android.live.openplatform.impl.miniappanchor.openapi.method.UnsubscribeSpecifiedContentCommentMethod;
import com.bytedance.android.live.openplatform.impl.miniappanchor.openapi.method.UnsubscribeSpecifiedUserCommentMethod;
import com.bytedance.android.live.openplatform.impl.miniappanchor.sellingpoint.ShelfManagementSellingPointSettingDialog;
import com.bytedance.android.live.openplatform.impl.miniappaudience.comment.AudienceCommentContextService;
import com.bytedance.android.live.search.impl.search.viewmodel.LiveSearchUserViewModel;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampSensitiveResponse;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.MdnsServiceManager;
import com.bytedance.android.livesdkapi.minigame.FollowCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.LiveMediaRecordActivity;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS155S1100000_30 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(C1410900mi5 c1410900mi5, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1410900mi5;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(C1438030nPq c1438030nPq, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1438030nPq;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(CameraDirtyCheckController cameraDirtyCheckController, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = cameraDirtyCheckController;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(ExplainCardTitleEditorDialog explainCardTitleEditorDialog, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = explainCardTitleEditorDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(ShelfManagementSellingPointSettingDialog shelfManagementSellingPointSettingDialog, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = shelfManagementSellingPointSettingDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(FollowCallback followCallback, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = followCallback;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(String str, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(String str, LynxOpenPlugin lynxOpenPlugin, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = lynxOpenPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(String str, BootInfoService bootInfoService, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = bootInfoService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(String str, RoomMessageState roomMessageState, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = roomMessageState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(String str, MiniAppChooseSearchViewModel miniAppChooseSearchViewModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = miniAppChooseSearchViewModel;
    }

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
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        ((CameraDirtyCheckController) aLambdaS155S1100000_30.l1).LIZIZ(aLambdaS155S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        Queue callHistory = (Queue) obj;
        Intrinsics.checkNotNullParameter(callHistory, "callHistory");
        return new SubscribeAudiencesFollowActionMethod((OpenPlatformContext) aLambdaS155S1100000_30.l1, callHistory, aLambdaS155S1100000_30.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        Queue callHistory = (Queue) obj;
        Intrinsics.checkNotNullParameter(callHistory, "callHistory");
        return new UnsubscribeAudiencesFollowActionMethod((OpenPlatformContext) aLambdaS155S1100000_30.l1, callHistory, aLambdaS155S1100000_30.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        Queue callHistory = (Queue) obj;
        Intrinsics.checkNotNullParameter(callHistory, "callHistory");
        return new SubscribeSpecifiedContentCommentMethod((OpenPlatformContext) aLambdaS155S1100000_30.l1, callHistory, aLambdaS155S1100000_30.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        Queue callHistory = (Queue) obj;
        Intrinsics.checkNotNullParameter(callHistory, "callHistory");
        return new UnsubscribeSpecifiedContentCommentMethod((OpenPlatformContext) aLambdaS155S1100000_30.l1, callHistory, aLambdaS155S1100000_30.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        Queue callHistory = (Queue) obj;
        Intrinsics.checkNotNullParameter(callHistory, "callHistory");
        return new SubscribeSpecifiedUserCommentMethod((OpenPlatformContext) aLambdaS155S1100000_30.l1, callHistory, aLambdaS155S1100000_30.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        Queue callHistory = (Queue) obj;
        Intrinsics.checkNotNullParameter(callHistory, "callHistory");
        return new UnsubscribeSpecifiedUserCommentMethod((OpenPlatformContext) aLambdaS155S1100000_30.l1, callHistory, aLambdaS155S1100000_30.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        final Queue callHistory = (Queue) obj;
        Intrinsics.checkNotNullParameter(callHistory, "callHistory");
        final OpenPlatformContext openPlatformContext = (OpenPlatformContext) aLambdaS155S1100000_30.l1;
        final String str = aLambdaS155S1100000_30.s0;
        return new AbstractC1474130oM4(openPlatformContext, callHistory, str) { // from class: X.0oIT
            public final String LJFF;

            @Override // X.AbstractC1474130oM4
            public final String LIZJ() {
                return this.LJFF;
            }

            @Override // X.AbstractC1474130oM4
            public final void LIZIZ(JSONObject params, C1474160oM7 callback) throws JSONException {
                long j;
                InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                ShelfInfo value;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                JSONObject jSONObject = new JSONObject();
                Map<Long, Integer> map = ((AudienceCommentContextService) this.LIZIZ.LIZIZ(AudienceCommentContextService.class)).a;
                C1469760oF1.j.getClass();
                C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
                if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
                    j = value.c;
                } else {
                    j = 0;
                }
                Object obj2 = ((LinkedHashMap) map).get(Long.valueOf(j));
                if (obj2 == null) {
                    obj2 = 0;
                }
                jSONObject.put("commentCount", ((Number) obj2).intValue());
                callback.LIZJ(jSONObject);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(openPlatformContext, callHistory, str);
                Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
                Intrinsics.checkNotNullParameter(callHistory, "callHistory");
                Intrinsics.checkNotNullParameter(str, "appId");
                this.LJFF = "getSelfCommentCountDuringPluginRunning";
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        ALogger.i("MdnsServiceManager", "timeout start stopDiscovery");
        MdnsServiceManager.LIZ.LIZLLL((Context) aLambdaS155S1100000_30.l1, aLambdaS155S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        File resultFile = (File) obj;
        Intrinsics.checkNotNullParameter(resultFile, "resultFile");
        return Observable.create(new AOSubscribeS54S1200000_30((LiveMediaRecordActivity) aLambdaS155S1100000_30.l1, resultFile, aLambdaS155S1100000_30.s0, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        Throwable th = (Throwable) obj;
        ((FollowCallback) aLambdaS155S1100000_30.l1).onResult(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("关注失败,id=");
        sb.append(aLambdaS155S1100000_30.s0);
        ALogger.e("mini_game_live_audience", StringBuilderCache.release(sb), th);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        InterfaceC1487800oi7 login = (InterfaceC1487800oi7) obj;
        Intrinsics.checkNotNullParameter(login, "$this$login");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a563);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        login.setMessage(strLJJIII);
        login.setEnterFrom(aLambdaS155S1100000_30.s0);
        login.setSource("enableGift");
        login.setActionType("gift_send");
        login.LIZ(1001);
        login.setBundle((Bundle) aLambdaS155S1100000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        C1476560oPz c1476560oPz = (C1476560oPz) JsonUtil.parse(C1476450oPo.LIZLLL(aLambdaS155S1100000_30.s0), new TypeToken<C1476560oPz>() { // from class: X.0oQ2
        }.getType());
        if (c1476560oPz != null) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30((LynxOpenPlugin) aLambdaS155S1100000_30.l1, c1476560oPz, 36));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        JsonObject jsonObject = (JsonObject) obj;
        String asString = jsonObject.get("message_method").getAsString();
        if (asString == null) {
            asString = "";
        }
        JsonObject jsonObject2 = new JsonObject();
        Intrinsics.checkNotNull(jsonObject);
        String method = aLambdaS155S1100000_30.s0;
        Intrinsics.checkNotNullParameter(method, "method");
        jsonObject2.add("data_v2", GsonProtectorUtils.toJsonTree(GsonHelper.get(), jsonObject));
        jsonObject2.addProperty(MiPushMessage.KEY_MESSAGE_TYPE, asString);
        ((RoomMessageState) aLambdaS155S1100000_30.l1).LJIIIIZZ(jsonObject2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("search mini app fail, keyword: ");
        sb.append(aLambdaS155S1100000_30.s0);
        C268930AZc.LIZIZ("choose_search", StringBuilderCache.release(sb), (Throwable) obj);
        ((MiniAppChooseSearchViewModel) aLambdaS155S1100000_30.l1).e.setValue(new C1473170oKW<>(C1473210oKa.LIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        Integer numValueOf;
        C1485210odw c1485210odw = (C1485210odw) obj;
        FollowCallback followCallback = (FollowCallback) aLambdaS155S1100000_30.l1;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2});
        if (c1485210odw != null) {
            numValueOf = Integer.valueOf(c1485210odw.LJFF);
        } else {
            numValueOf = null;
        }
        followCallback.onResult(CollectionsKt___CollectionsKt.contains(listListOf, numValueOf));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("关注成功,id=");
        sb.append(aLambdaS155S1100000_30.s0);
        ALogger.i("mini_game_live_audience", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        Context context;
        if (((C944220aZN) ((C941030aUE) obj).data).LIZ() == 0) {
            InterfaceC1787506sY interfaceC1787506sY = ((C1438040nPr) aLambdaS155S1100000_30.l1).LJ.LIZ;
            if (interfaceC1787506sY != null) {
                context = interfaceC1787506sY.getContext();
            } else {
                context = null;
            }
            ToastUtil.systemToast(context, C1621630sBy.LJJIII(R.string.__res_0x7f11a7e3));
            InterfaceC1438060nPt interfaceC1438060nPt = ((C1438040nPr) aLambdaS155S1100000_30.l1).LJI;
            if (interfaceC1438060nPt != null) {
                interfaceC1438060nPt.onSuccess(aLambdaS155S1100000_30.s0, 1L);
            }
            C1408020mdR.LIZLLL("on", aLambdaS155S1100000_30.s0, ((C1438040nPr) aLambdaS155S1100000_30.l1).LJ.LIZJ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        Context context;
        if (((C944220aZN) ((C941030aUE) obj).data).LIZ() == 0) {
            InterfaceC1787506sY interfaceC1787506sY = ((C1438050nPs) aLambdaS155S1100000_30.l1).LJ.LIZ;
            if (interfaceC1787506sY != null) {
                context = interfaceC1787506sY.getContext();
            } else {
                context = null;
            }
            ToastUtil.systemToast(context, C1621630sBy.LJJIII(R.string.__res_0x7f11a7e3));
            InterfaceC1438060nPt interfaceC1438060nPt = ((C1438050nPs) aLambdaS155S1100000_30.l1).LJI;
            if (interfaceC1438060nPt != null) {
                interfaceC1438060nPt.onSuccess(aLambdaS155S1100000_30.s0, 3L);
            }
            C1408020mdR.LIZLLL("off", aLambdaS155S1100000_30.s0, ((C1438050nPs) aLambdaS155S1100000_30.l1).LJ.LIZJ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        Context context;
        if (((C944220aZN) ((C941030aUE) obj).data).LIZ() == 0) {
            InterfaceC1787506sY interfaceC1787506sY = ((C1438030nPq) aLambdaS155S1100000_30.l1).LJ.LIZ;
            if (interfaceC1787506sY != null) {
                context = interfaceC1787506sY.getContext();
            } else {
                context = null;
            }
            ToastUtil.systemToast(context, C1621630sBy.LJJIII(R.string.__res_0x7f11a7e3));
            InterfaceC1438060nPt interfaceC1438060nPt = ((C1438030nPq) aLambdaS155S1100000_30.l1).LJI;
            if (interfaceC1438060nPt != null) {
                interfaceC1438060nPt.onSuccess(aLambdaS155S1100000_30.s0, 2L);
            }
            C1408020mdR.LIZLLL("customized", aLambdaS155S1100000_30.s0, ((C1438030nPq) aLambdaS155S1100000_30.l1).LJ.LIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) throws JSONException {
        String str = (String) obj;
        C1410900mi5 c1410900mi5 = (C1410900mi5) aLambdaS155S1100000_30.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("longLinkMessageReceived, type: ");
        sb.append(aLambdaS155S1100000_30.s0);
        String strRelease = StringBuilderCache.release(sb);
        c1410900mi5.getClass();
        C1410900mi5.LIZIZ(strRelease);
        JsBridge2 jsBridge2 = ((C1410900mi5) aLambdaS155S1100000_30.l1).LIZ;
        if (jsBridge2 != null) {
            String str2 = aLambdaS155S1100000_30.s0;
            if (!jsBridge2.LJFF) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", str2);
                jSONObject.put("data", str);
                jsBridge2.LJI("longLinkMessageReceived", jSONObject);
            }
        }
        IHybridComponent iHybridComponent = ((C1410900mi5) aLambdaS155S1100000_30.l1).LIZIZ;
        if (iHybridComponent != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", aLambdaS155S1100000_30.s0);
            jSONObject2.put("data", str);
            iHybridComponent.sendJsEvent("longLinkMessageReceived", jSONObject2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        boolean z;
        C1473170oKW<AbstractC1473190oKY> c1473170oKW;
        List list = (List) obj;
        MutableLiveData<C1473170oKW<AbstractC1473190oKY>> mutableLiveData = ((MiniAppChooseSearchViewModel) aLambdaS155S1100000_30.l1).e;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("search mini app success, keyword: ");
            sb.append(aLambdaS155S1100000_30.s0);
            sb.append(", result is empty");
            C268930AZc.LIZJ("choose_search", StringBuilderCache.release(sb));
            c1473170oKW = new C1473170oKW<>(C1473200oKZ.LIZ);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("search mini app success, keyword: ");
            sb2.append(aLambdaS155S1100000_30.s0);
            C268930AZc.LIZJ("choose_search", StringBuilderCache.release(sb2));
            c1473170oKW = new C1473170oKW<>(new C1473160oKV(list));
        }
        mutableLiveData.setValue(c1473170oKW);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        String str;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        C12M5 c12m5 = (C12M5) obj;
        if (((C2585209xv) c12m5.LIZJ).LIZIZ()) {
            ((ShelfManagementSellingPointSettingDialog) aLambdaS155S1100000_30.l1).onCheckSellingPointSuccess(aLambdaS155S1100000_30.s0);
        } else {
            if (((C2585209xv) c12m5.LIZJ).LIZ() == CheckSellingPointRejectType.SENSITIVE_WORDS.ordinal()) {
                ((ShelfManagementSellingPointSettingDialog) aLambdaS155S1100000_30.l1).updateCheckRejectReasonText(true, ((C2585209xv) c12m5.LIZJ).getRejectReason());
            } else {
                ToastUtil.centerToast(((C2585209xv) c12m5.LIZJ).getRejectReason());
            }
            OpenPlatformContext openPlatformContextLIZ = ((ShelfManagementSellingPointSettingDialog) aLambdaS155S1100000_30.l1).getMiniAppAnchorService().LIZ();
            if (openPlatformContextLIZ != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                C1462200o2p.o.getClass();
                C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                String str2 = "";
                if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
                    str = "";
                }
                int length = aLambdaS155S1100000_30.s0.length();
                String rejectReason = ((C2585209xv) c12m5.LIZJ).getRejectReason();
                if (rejectReason != null) {
                    str2 = rejectReason;
                }
                anchorMiniAppAppLogContextService.reportEditSellingPointResult(str, false, length, str2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        String curUserId;
        C407690Frw c407690Frw = (C407690Frw) obj;
        if (c407690Frw.LIZLLL() == 0) {
            List<User> listLJFF = c407690Frw.LJFF();
            IHostUser iHostUser = ((LiveSearchUserViewModel) aLambdaS155S1100000_30.l1).i;
            ArrayList arrayList = null;
            if (iHostUser != null) {
                curUserId = iHostUser.getCurUserId();
            } else {
                curUserId = null;
            }
            if (listLJFF != null) {
                arrayList = new ArrayList();
                for (Object obj2 : listLJFF) {
                    if (!Intrinsics.areEqual(((User) obj2).getIdString(), curUserId)) {
                        arrayList.add(obj2);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next());
                }
            }
            ((LiveSearchUserViewModel) aLambdaS155S1100000_30.l1).h.put(aLambdaS155S1100000_30.s0, new C407710Fry(arrayList2, c407690Frw.LIZ(), c407690Frw.LIZIZ()));
            if (TextUtils.equals(c407690Frw.LIZJ(), ((LiveSearchUserViewModel) aLambdaS155S1100000_30.l1).hl1().getValue())) {
                ((LiveSearchUserViewModel) aLambdaS155S1100000_30.l1).gl1(TypeIntrinsics.asMutableList(listLJFF), c407690Frw.LIZIZ());
            }
        } else {
            ((LiveSearchUserViewModel) aLambdaS155S1100000_30.l1).fl1(new Throwable(c407690Frw.LJ()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        List arrayList;
        List arrayList2;
        boolean z;
        List<Integer> list;
        String str;
        String str2;
        C1475190oNm c1475190oNm;
        C941030aUE it = (C941030aUE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z2 = false;
        C1465310o7q.LJFF("BootInfoService", "on bootconfig response", ", appId: ", aLambdaS155S1100000_30.s0, ", logId: ", it.logId);
        BootInfoService bootInfoService = (BootInfoService) aLambdaS155S1100000_30.l1;
        String str3 = aLambdaS155S1100000_30.s0;
        C1475140oNh c1475140oNh = (C1475140oNh) it.data;
        bootInfoService.getClass();
        if (c1475140oNh == null || (arrayList = c1475140oNh.LIZIZ) == null) {
            arrayList = new ArrayList();
        }
        if (c1475140oNh == null || (arrayList2 = c1475140oNh.LIZJ) == null) {
            arrayList2 = new ArrayList();
        }
        if (c1475140oNh != null) {
            z = c1475140oNh.LIZLLL;
            z2 = c1475140oNh.LJ;
        } else {
            z = false;
        }
        if (c1475140oNh != null) {
            list = c1475140oNh.LJFF;
        } else {
            list = null;
        }
        if (c1475140oNh == null || (str = c1475140oNh.LJI) == null) {
            str = "unknown";
        }
        C1466600o9v c1466600o9v = new C1466600o9v(str, z, z2, arrayList, arrayList2, list);
        PluginProperty<HashMap<String, String>> pluginProperty = LivePluginProperties.LIVE_OPEN_GAME_LOCAL_SCOPE_MAP;
        HashMap<String, String> mapLIZ = pluginProperty.LIZ();
        Intrinsics.checkNotNull(mapLIZ);
        mapLIZ.put(str3, JsonUtil.toJSONString(c1466600o9v));
        C289910BHu.LJ(pluginProperty, mapLIZ);
        if (c1475140oNh == null || (c1475190oNm = c1475140oNh.LIZ) == null || (str2 = c1475190oNm.LIZ) == null) {
            str2 = "";
        }
        return new C1465560o8F(str2, c1466600o9v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo] */
    /* JADX WARN: Type inference failed for: r0v33, types: [com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo] */
    /* JADX WARN: Type inference failed for: r0v35, types: [com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo] */
    /* JADX WARN: Type inference failed for: r0v36, types: [com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo] */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r2v8, types: [X.0oGF] */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        String strZk1;
        String str;
        String strLJII;
        String str2;
        ProductInfo productInfo;
        String strZk12;
        C941030aUE c941030aUE = (C941030aUE) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on title check success, response: ");
        sb.append(c941030aUE.data);
        C268930AZc.LIZJ("ExplainCardTitleEditorDialog", StringBuilderCache.release(sb));
        String str3 = "";
        if (((StampSensitiveResponse) c941030aUE.data).getHit()) {
            View view_$_findCachedViewById = ((ExplainCardTitleEditorDialog) aLambdaS155S1100000_30.l1)._$_findCachedViewById(R.id.xtt);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
            }
            OpenPlatformContext openPlatformContextLIZ = ((ExplainCardTitleEditorDialog) aLambdaS155S1100000_30.l1).getMiniAppAnchorService().LIZ();
            if (openPlatformContextLIZ != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                ExplainCardSettingViewModel cardViewModel = ((ExplainCardTitleEditorDialog) aLambdaS155S1100000_30.l1).getCardViewModel();
                if (cardViewModel != null && (strZk12 = cardViewModel.Zk1()) != null) {
                    str3 = strZk12;
                }
                anchorMiniAppAppLogContextService.reportPageShelfTitleChangeResult(str3, 2);
            }
        } else {
            ExplainCardSettingViewModel cardViewModel2 = ((ExplainCardTitleEditorDialog) aLambdaS155S1100000_30.l1).getCardViewModel();
            if (cardViewModel2 != null) {
                C1471210oHM c1471210oHM = new C1471210oHM(((ExplainCardTitleEditorDialog) aLambdaS155S1100000_30.l1).type, aLambdaS155S1100000_30.s0);
                String str4 = c1471210oHM.LIZIZ;
                int i = c1471210oHM.LIZ;
                ShelfCardInfo shelfCardInfoLJFF = null;
                if (i != 1) {
                    if (i == 2) {
                        ExplainCardSettingsInfo explainCardSettingsInfo = cardViewModel2.j;
                        if (explainCardSettingsInfo == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                            explainCardSettingsInfo = null;
                        }
                        ShelfCardInfo shelfCardInfo = explainCardSettingsInfo.b;
                        if (shelfCardInfo != null) {
                            productInfo = shelfCardInfo.getProductInfo();
                        } else {
                            productInfo = null;
                        }
                        String strLIZ = TextPosterHelper.LIZ(productInfo);
                        if (strLIZ == null && (shelfCardInfo == null || (strLIZ = shelfCardInfo.LJIJI()) == null)) {
                            strLIZ = "";
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("new title: ");
                        sb2.append(str4);
                        sb2.append(", default title: ");
                        sb2.append(strLIZ);
                        C268930AZc.LIZJ("ExplainCardSettingViewModel", StringBuilderCache.release(sb2));
                        OpenPlatformContext openPlatformContextLIZ2 = cardViewModel2.bl1().LIZ();
                        Intrinsics.checkNotNull(openPlatformContextLIZ2);
                        Context context = openPlatformContextLIZ2.b;
                        String strZk13 = cardViewModel2.Zk1();
                        if (strZk13 == null) {
                            strZk13 = "";
                        }
                        Disposable disposableLIZJ = TextPosterHelper.LIZJ(context, strZk13, str4, new ALambdaS45S2100000_30(cardViewModel2, str4, strLIZ, 1), null);
                        if (disposableLIZJ != null) {
                            cardViewModel2.a.LIZ(disposableLIZJ);
                        }
                    }
                } else {
                    ExplainCardSettingsInfo explainCardSettingsInfo2 = cardViewModel2.j;
                    if (explainCardSettingsInfo2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                        explainCardSettingsInfo2 = null;
                    }
                    ExplainCardSettingsInfo explainCardSettingsInfo3 = cardViewModel2.j;
                    if (explainCardSettingsInfo3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                        explainCardSettingsInfo3 = null;
                    }
                    ShelfCardInfo shelfCardInfo2 = explainCardSettingsInfo3.b;
                    if (shelfCardInfo2 != null) {
                        str = null;
                        shelfCardInfoLJFF = ShelfCardInfo.LJFF(shelfCardInfo2, null, null, null, str4, true, null, 0L, 0, null, null, null, 0, null, null, null, null, null, 0, 0, -97, 7);
                    } else {
                        str = null;
                    }
                    cardViewModel2.j = ExplainCardSettingsInfo.LIZ(explainCardSettingsInfo2, shelfCardInfoLJFF);
                    cardViewModel2.gl1((C0BEL) cardViewModel2.g.getValue(), str4);
                    C0BEL<C1470520oGF> c0belAl1 = cardViewModel2.al1();
                    C1470520oGF value = cardViewModel2.al1().LIZ.getValue();
                    String strLIZ2 = str;
                    if (value != null) {
                        ?? r0 = cardViewModel2.j;
                        if (r0 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                            r0 = str;
                        }
                        ShelfCardInfo shelfCardInfo3 = r0.b;
                        if (shelfCardInfo3 != null) {
                            ?? r02 = cardViewModel2.j;
                            if (r02 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                                r02 = str;
                            }
                            ShelfMicroAppInfo shelfMicroAppInfoLJFF = r02.LJFF();
                            if (shelfMicroAppInfoLJFF != null) {
                                str2 = shelfMicroAppInfoLJFF.b;
                            } else {
                                str2 = str;
                            }
                            strLJII = shelfCardInfo3.LJII(str2);
                        } else {
                            strLJII = str;
                        }
                        strLIZ2 = C1470520oGF.LIZ(value, strLJII, str, 507);
                    }
                    cardViewModel2.gl1(c0belAl1, strLIZ2);
                }
            }
            View view_$_findCachedViewById2 = ((ExplainCardTitleEditorDialog) aLambdaS155S1100000_30.l1)._$_findCachedViewById(R.id.xtt);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(8);
            }
            ((ExplainCardTitleEditorDialog) aLambdaS155S1100000_30.l1).onTitleChangeSuccess(aLambdaS155S1100000_30.s0);
            OpenPlatformContext openPlatformContextLIZ3 = ((ExplainCardTitleEditorDialog) aLambdaS155S1100000_30.l1).getMiniAppAnchorService().LIZ();
            if (openPlatformContextLIZ3 != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService2 = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ3.LIZIZ(AnchorMiniAppAppLogContextService.class);
                ExplainCardSettingViewModel cardViewModel3 = ((ExplainCardTitleEditorDialog) aLambdaS155S1100000_30.l1).getCardViewModel();
                if (cardViewModel3 != null && (strZk1 = cardViewModel3.Zk1()) != null) {
                    str3 = strZk1;
                }
                anchorMiniAppAppLogContextService2.reportPageShelfTitleChangeResult(str3, 1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS155S1100000_30 aLambdaS155S1100000_30, Object obj) {
        String string;
        String string2;
        String str;
        Long l = (Long) obj;
        C1431000nEV c1431000nEV = (C1431000nEV) aLambdaS155S1100000_30.l1;
        String str2 = aLambdaS155S1100000_30.s0;
        synchronized (c1431000nEV) {
            int size = c1431000nEV.LIZJ.size();
            if (size != 0) {
                if (size <= 4) {
                    Iterator<Map.Entry<Integer, Long>> it = c1431000nEV.LIZJ.entrySet().iterator();
                    while (it.hasNext()) {
                        long millis = TimeUnit.NANOSECONDS.toMillis(l.longValue() - it.next().getValue().longValue());
                        C1408250mdo c1408250mdoLIZ = C1431010nEW.LIZ(c1431000nEV.LIZ, "bootconfig_499");
                        c1408250mdoLIZ.LIZ(ProfileManager.VERSION);
                        Integer numValueOf = Integer.valueOf((int) millis);
                        HashMap<String, String> map = c1408250mdoLIZ.LIZ;
                        if (numValueOf == null || (string2 = numValueOf.toString()) == null) {
                            string2 = "";
                        }
                        map.put("param3", string2);
                        if (1 > millis || millis >= 51) {
                            if (51 <= millis && millis < 101) {
                                str = "(51, 100)";
                            } else if (101 <= millis && millis < 501) {
                                str = "(101, 500)";
                            } else if (501 <= millis && millis < 1001) {
                                str = "(501, 1000)";
                            } else if (1001 <= millis && millis < 2001) {
                                str = "(1001, 2000)";
                            } else if (2001 <= millis && millis < 5001) {
                                str = "(2001, 5000)";
                            } else if (5001 <= millis && millis < 10001) {
                                str = "(5001, 10000)";
                            } else {
                                str = "(10000, more)";
                            }
                        } else {
                            str = "(1, 50)";
                        }
                        c1408250mdoLIZ.LIZ.put("param4", str);
                        c1408250mdoLIZ.LIZ.put("param5", str2);
                        new C1408240mdn(c1408250mdoLIZ).LIZ();
                    }
                } else {
                    C1408250mdo c1408250mdoLIZ2 = C1431010nEW.LIZ(c1431000nEV.LIZ, "bootconfig_499");
                    c1408250mdoLIZ2.LIZ(String.valueOf(size));
                    Integer num = -1;
                    HashMap<String, String> map2 = c1408250mdoLIZ2.LIZ;
                    if (num == null || (string = num.toString()) == null) {
                        string = "";
                    }
                    map2.put("param3", string);
                    c1408250mdoLIZ2.LIZ.put("param4", "unknown");
                    c1408250mdoLIZ2.LIZ.put("param5", str2);
                    new C1408240mdn(c1408250mdoLIZ2).LIZ();
                }
                c1431000nEV.LIZJ.clear();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(C1431000nEV c1431000nEV, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1431000nEV;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(LiveSearchUserViewModel liveSearchUserViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveSearchUserViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(LiveMediaRecordActivity liveMediaRecordActivity, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveMediaRecordActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(C1438050nPs c1438050nPs, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1438050nPs;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(OpenPlatformContext openPlatformContext, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = openPlatformContext;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(MiniAppChooseSearchViewModel miniAppChooseSearchViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = miniAppChooseSearchViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1100000_30(C1438040nPr c1438040nPr, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1438040nPr;
        this.s0 = str;
    }
}
