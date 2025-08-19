package kotlin.jvm.internal;

import X.AbstractC19782212Lh;
import X.AnonymousClass1285;
import X.C0A9T;
import X.C11VA;
import X.C124W;
import X.C126Z;
import X.C127L;
import X.C12AB;
import X.C12PN;
import X.C19610911hI;
import X.C19613611hj;
import X.C19619511ig;
import X.C19621711j2;
import X.C19633411kv;
import X.C19640611m5;
import X.C19642811mR;
import X.C19713611xr;
import X.C197347123a;
import X.C197349123c;
import X.C19758012Bz;
import X.C19759412Cn;
import X.C2523009nt;
import X.C2525909oM;
import X.C2537209qB;
import X.C2542709r4;
import X.C646030PFm;
import X.InterfaceC19618211iT;
import X.InterfaceC19641011m9;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.api.response.TeamPlayConfig;
import com.bytedance.android.gamecp.business.api.response.TeamPlayConfigResponse;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betasignupbutton.NewBetaApplySignUpEffect;
import com.bytedance.android.gamecp.business.gamedetail.component.teamplayentrance.TeamPlayEntranceLayerWidget;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestTriggerFrom;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestUtil;
import com.bytedance.android.gamecp.business.instantplay.GameCpInstantPlayService;
import com.bytedance.android.gamecp.business.props.PropDetailPresenter;
import com.bytedance.android.gamecp.business.props.info.BuyGoodsInfo;
import com.bytedance.android.gamecp.common.network.api.exceptions.local.ApiLocalException;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.model.GPTrackAction;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.LoginType;
import com.bytedance.gamecp.cloudgame_impl.api.SubscriptionReportSource;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameSubscriptionHelper;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGEnjoyPlayProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGQueueProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.PlayCardShowStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.apibean.EncryptedDidResponse;
import com.ss.android.ugc.aweme.apibean.LunaComplianceInfo;
import com.ss.android.ugc.aweme.apibean.LunaDownloadInfoResponse;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadDelegate;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo;
import com.ss.android.ugc.aweme.dsp.luna.LunaComplianceView;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS120S1200000_39 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S1200000_39(NewBetaApplySignUpEffect newBetaApplySignUpEffect, String str, InterfaceC19618211iT interfaceC19618211iT, int i) {
        super(1);
        this.$t = i;
        this.l2 = newBetaApplySignUpEffect;
        this.s0 = str;
        this.l1 = interfaceC19618211iT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS120S1200000_39(GameCpInstantPlayService gameCpInstantPlayService, GameCpInstantPlayService gameCpInstantPlayService2, String str, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = gameCpInstantPlayService;
        this.s0 = gameCpInstantPlayService2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S1200000_39(String str, LunaDownloadDelegate lunaDownloadDelegate, DownloadInfo downloadInfo, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = lunaDownloadDelegate;
        this.l1 = downloadInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS120S1200000_39(String str, String str2, Function1<? super LoginType, Unit> function1, Dialog dialog) {
        super(1);
        this.$t = dialog;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS120S1200000_39(String str, String str2, Function2<? super Boolean, ? super C2537209qB, Unit> function2, CGEnjoyPlayProvider cGEnjoyPlayProvider) {
        super(1);
        this.$t = cGEnjoyPlayProvider;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = function2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS120S1200000_39 aLambdaS120S1200000_39, Object obj) {
        String clickResult = (String) obj;
        Intrinsics.checkNotNullParameter(clickResult, "clickResult");
        C124W c124wLIZ = C197349123c.LIZ(((CloudGameSubscriptionHelper) aLambdaS120S1200000_39.l2).a.LJJII);
        if (c124wLIZ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            SubscriptionReportSource subscriptionReportSource = (SubscriptionReportSource) aLambdaS120S1200000_39.l1;
            String str = aLambdaS120S1200000_39.s0;
            linkedHashMap.put("card_source", subscriptionReportSource.getReportName());
            linkedHashMap.put("click_result", clickResult);
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("card_name", str);
            c124wLIZ.LJL("livesdk_cg_subscribe_card_click_result", linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS120S1200000_39 aLambdaS120S1200000_39, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((TeamPlayEntranceLayerWidget) aLambdaS120S1200000_39.l2).Lh(aLambdaS120S1200000_39.s0);
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GPTrackAction gPTrackAction = GPTrackAction.CLICK;
        TeamPlayEntranceLayerWidget teamPlayEntranceLayerWidget = (TeamPlayEntranceLayerWidget) aLambdaS120S1200000_39.l2;
        C19642811mR c19642811mR = (C19642811mR) aLambdaS120S1200000_39.l1;
        teamPlayEntranceLayerWidget.getClass();
        GamecpTracker.LIZ.LJIIL(throttleClick, gPTrackAction, TeamPlayEntranceLayerWidget.Jh(c19642811mR), new HashMap(), false, 0.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS120S1200000_39 aLambdaS120S1200000_39, Object obj) {
        ((GameCpInstantPlayService) aLambdaS120S1200000_39.l2).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportPlayEnterResult Success, playId: ");
        sb.append(aLambdaS120S1200000_39.s0);
        C19613611hj.LIZIZ("GameCpInstantPlayService", StringBuilderCache.release(sb));
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS120S1200000_39.l1).element;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS120S1200000_39 aLambdaS120S1200000_39, Object obj) {
        ((GameCpInstantPlayService) aLambdaS120S1200000_39.l2).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Error reportPlayEnterResult,  playId: ");
        sb.append(aLambdaS120S1200000_39.s0);
        sb.append(", error: ");
        sb.append((Throwable) obj);
        C19613611hj.LIZ("GameCpInstantPlayService", StringBuilderCache.release(sb));
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS120S1200000_39.l1).element;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS120S1200000_39 aLambdaS120S1200000_39, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: ");
        sb.append(th);
        GameCPLogger.LIZIZ("queryOrderState", StringBuilderCache.release(sb));
        JSONObject jSONObjectLIZLLL = ((PropDetailPresenter) aLambdaS120S1200000_39.l2).LIZLLL();
        Intrinsics.checkNotNull(th);
        jSONObjectLIZLLL.put("error_code", C19713611xr.LIZ(th));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("order_id", aLambdaS120S1200000_39.s0);
        C19610911hI.LIZJ(1333, jSONObjectLIZLLL, jSONObject);
        ((PropDetailPresenter) aLambdaS120S1200000_39.l2).LJFF(false, (BuyGoodsInfo) aLambdaS120S1200000_39.l1);
        ((PropDetailPresenter) aLambdaS120S1200000_39.l2).LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS120S1200000_39 aLambdaS120S1200000_39, Object obj) {
        LoginType it = (LoginType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C124W c124wLIZ = C197349123c.LIZ(aLambdaS120S1200000_39.s0);
        if (c124wLIZ != null) {
            c124wLIZ.LJL("dygame_tech_cg_txlogin_auth_suc", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "outer"), TuplesKt.to("login_type", it.getTypeName())));
        }
        ((Function1) aLambdaS120S1200000_39.l2).invoke(it);
        ((Dialog) aLambdaS120S1200000_39.l1).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS120S1200000_39 aLambdaS120S1200000_39, Object obj) throws JSONException {
        boolean z;
        String str;
        EncryptedDidResponse encryptedDidResponse = (EncryptedDidResponse) obj;
        C12PN c12pn = C12PN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryWriteClipboardToken: getEncryptedDid response=");
        sb.append(encryptedDidResponse);
        c12pn.LIZJ(StringBuilderCache.release(sb), null);
        String strLJJLIIIJLJLI = encryptedDidResponse.LJJLIIIJLJLI();
        if (strLJJLIIIJLJLI != null && strLJJLIIIJLJLI.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            strLJJLIIIJLJLI = (String) MusicKVUtils.LIZLLL("cached_encrypted_did", "");
        } else {
            MusicKVUtils.LJI(strLJJLIIIJLJLI, "cached_encrypted_did");
        }
        if (strLJJLIIIJLJLI.length() > 0 || ((str = aLambdaS120S1200000_39.s0) != null && str.length() != 0)) {
            LunaDownloadDelegate lunaDownloadDelegate = (LunaDownloadDelegate) aLambdaS120S1200000_39.l2;
            String str2 = aLambdaS120S1200000_39.s0;
            DownloadInfo downloadInfo = (DownloadInfo) aLambdaS120S1200000_39.l1;
            lunaDownloadDelegate.getClass();
            LunaDownloadDelegate.LIZ(downloadInfo, str2, strLJJLIIIJLJLI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS120S1200000_39 aLambdaS120S1200000_39, Object obj) {
        String str;
        String str2 = (String) MusicKVUtils.LIZLLL("cached_encrypted_did", "");
        C12PN c12pn = C12PN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryWriteClipboardToken: getEncryptedDid failed. cachedEncryptedDid=");
        sb.append(str2);
        sb.append(", throwable=");
        sb.append(Log.getStackTraceString((Throwable) obj));
        c12pn.LIZIZ(StringBuilderCache.release(sb), null, null);
        if (str2.length() > 0 || ((str = aLambdaS120S1200000_39.s0) != null && str.length() != 0)) {
            LunaDownloadDelegate lunaDownloadDelegate = (LunaDownloadDelegate) aLambdaS120S1200000_39.l2;
            String str3 = aLambdaS120S1200000_39.s0;
            DownloadInfo downloadInfo = (DownloadInfo) aLambdaS120S1200000_39.l1;
            lunaDownloadDelegate.getClass();
            LunaDownloadDelegate.LIZ(downloadInfo, str3, str2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS120S1200000_39 aLambdaS120S1200000_39, Object obj) {
        LunaComplianceInfo lunaComplianceInfo;
        LunaDownloadInfoResponse lunaDownloadInfoResponse = (LunaDownloadInfoResponse) obj;
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaApkInfo lunaApkInfoLJI = LunaDownloadUtils.LJIIIZ;
        if (lunaApkInfoLJI == null) {
            lunaApkInfoLJI = LunaDownloadUtils.LJI();
        }
        String strLJIILIIL = null;
        ((LunaComplianceView) aLambdaS120S1200000_39.l2).l = new LunaApkInfo(lunaDownloadInfoResponse.LJJLIIIJLJLI(), lunaDownloadInfoResponse.LJJLIIJ(), lunaDownloadInfoResponse.LJJLIIIJLLLLLLLZ(), aLambdaS120S1200000_39.s0, null, 112);
        LunaComplianceInfo lunaComplianceInfoLJJLIIIJLJLI = lunaDownloadInfoResponse.LJJLIIIJLJLI();
        String strLJIILIIL2 = null;
        if (lunaComplianceInfoLJJLIIIJLJLI != null) {
            strLJIILIIL = lunaComplianceInfoLJJLIIIJLJLI.LJIILIIL();
        }
        if (lunaApkInfoLJI != null && (lunaComplianceInfo = lunaApkInfoLJI.a) != null) {
            strLJIILIIL2 = lunaComplianceInfo.LJIILIIL();
        }
        if (!Intrinsics.areEqual(strLJIILIIL, strLJIILIIL2)) {
            lunaApkInfoLJI = ((LunaComplianceView) aLambdaS120S1200000_39.l2).l;
        }
        ((LunaComplianceView) aLambdaS120S1200000_39.l2).LJ(lunaApkInfoLJI);
        ((Function1) aLambdaS120S1200000_39.l1).invoke(lunaApkInfoLJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS120S1200000_39 aLambdaS120S1200000_39, Object obj) {
        String str;
        C19759412Cn it = (C19759412Cn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String json = GsonProtectorUtils.toJson(new Gson(), it.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        JSONObject jSONObject = new JSONObject(JSONObjectProtectorUtils.getString(new JSONObject(json), "data"));
        boolean z = GameDetailPreRequestUtil.LIZ;
        C19633411kv c19633411kvLJIIJJI = GameDetailPreRequestUtil.LJIIJJI((C19619511ig) aLambdaS120S1200000_39.l2, jSONObject, (GameDetailPreRequestTriggerFrom) aLambdaS120S1200000_39.l1);
        GameDetailPreRequestUtil.LJIILL(aLambdaS120S1200000_39.s0, c19633411kvLJIIJJI);
        String str2 = aLambdaS120S1200000_39.s0;
        if (c19633411kvLJIIJJI != null) {
            str = c19633411kvLJIIJJI.LIZ;
        } else {
            str = null;
        }
        GameDetailPreRequestUtil.LJIILJJIL(str2, str);
        return c19633411kvLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS120S1200000_39 aLambdaS120S1200000_39, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doOnError error: ");
        sb.append(th);
        GameCPLogger.LIZJ("queryOrderState", StringBuilderCache.release(sb));
        if (!(th instanceof ApiLocalException)) {
            ((PropDetailPresenter) aLambdaS120S1200000_39.l2).LJFF(false, (BuyGoodsInfo) aLambdaS120S1200000_39.l1);
            JSONObject jSONObjectLIZLLL = ((PropDetailPresenter) aLambdaS120S1200000_39.l2).LIZLLL();
            Intrinsics.checkNotNull(th);
            jSONObjectLIZLLL.put("error_code", C19713611xr.LIZ(th));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("order_id", aLambdaS120S1200000_39.s0);
            C19610911hI.LIZJ(1333, jSONObjectLIZLLL, jSONObject);
            ((PropDetailPresenter) aLambdaS120S1200000_39.l2).LIZLLL.dispose();
            ((PropDetailPresenter) aLambdaS120S1200000_39.l2).LJ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS120S1200000_39 aLambdaS120S1200000_39, Object obj) throws JSONException {
        AbstractC19782212Lh abstractC19782212Lh = (AbstractC19782212Lh) obj;
        JSONObject jSONObjectLIZLLL = ((PropDetailPresenter) aLambdaS120S1200000_39.l2).LIZLLL();
        jSONObjectLIZLLL.put("error_code", ((C2525909oM) abstractC19782212Lh.LIZ).a);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("order_id", aLambdaS120S1200000_39.s0);
        C19610911hI.LIZJ(1333, jSONObjectLIZLLL, jSONObject);
        if (((C2525909oM) abstractC19782212Lh.LIZ).a == 3) {
            ((PropDetailPresenter) aLambdaS120S1200000_39.l2).LJFF(true, (BuyGoodsInfo) aLambdaS120S1200000_39.l1);
        } else {
            ((PropDetailPresenter) aLambdaS120S1200000_39.l2).LJFF(false, (BuyGoodsInfo) aLambdaS120S1200000_39.l1);
        }
        ((PropDetailPresenter) aLambdaS120S1200000_39.l2).LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS120S1200000_39 aLambdaS120S1200000_39, Object obj) {
        boolean z;
        String str;
        Pair pair = (Pair) obj;
        NewBetaApplySignUpEffect newBetaApplySignUpEffect = (NewBetaApplySignUpEffect) aLambdaS120S1200000_39.l2;
        if (((Boolean) pair.getFirst()).booleanValue() && !Intrinsics.areEqual(pair.getSecond(), "onFail_4014137")) {
            z = true;
        } else {
            z = false;
        }
        newBetaApplySignUpEffect.f = z;
        if (Intrinsics.areEqual("native_bottom_signup_btn", aLambdaS120S1200000_39.s0)) {
            C19621711j2 c19621711j2 = (C19621711j2) ((InterfaceC19618211iT) aLambdaS120S1200000_39.l1);
            if (c19621711j2.LJIIJJI) {
                Map<String, String> mapLJFF = ((NewBetaApplySignUpEffect) aLambdaS120S1200000_39.l2).LJFF();
                String string = ((C19621711j2) ((InterfaceC19618211iT) aLambdaS120S1200000_39.l1)).LJIIIZ;
                if (((NewBetaApplySignUpEffect) aLambdaS120S1200000_39.l2).f && !TextUtils.isEmpty(string)) {
                    string = Uri.parse(((C19621711j2) ((InterfaceC19618211iT) aLambdaS120S1200000_39.l1)).LJIIIZ).buildUpon().appendQueryParameter("show_reserved_info", "true").toString();
                }
                C19640611m5.LIZIZ(((C19621711j2) ((InterfaceC19618211iT) aLambdaS120S1200000_39.l1)).LIZ, string, mapLJFF);
            } else {
                NewBetaApplySignUpEffect newBetaApplySignUpEffect2 = (NewBetaApplySignUpEffect) aLambdaS120S1200000_39.l2;
                Context context = c19621711j2.LIZ;
                String str2 = c19621711j2.LJIIIZ;
                boolean z2 = newBetaApplySignUpEffect2.f;
                if (((Boolean) pair.getFirst()).booleanValue()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                C19621711j2 c19621711j22 = (C19621711j2) ((InterfaceC19618211iT) aLambdaS120S1200000_39.l1);
                String str3 = c19621711j22.LJFF;
                String str4 = c19621711j22.LJII;
                int i = c19621711j22.LJIIJ;
                Map<String, String> mapLJFF2 = newBetaApplySignUpEffect2.LJFF();
                mapLJFF2.put("show_reverved_info", String.valueOf(z2));
                mapLJFF2.put("reserved_status", str);
                if (str3 == null) {
                    str3 = "";
                }
                mapLJFF2.put("plan_id", str3);
                mapLJFF2.put("test_plan_open_type", String.valueOf(1));
                mapLJFF2.put("test_qualification_type", String.valueOf(0));
                mapLJFF2.put("activation_code", "");
                mapLJFF2.put("recruitment_test_result", String.valueOf(str4));
                mapLJFF2.put("beta_game_stage", String.valueOf(i));
                C19640611m5.LIZLLL(context, str2, mapLJFF2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS120S1200000_39 aLambdaS120S1200000_39, Object obj) {
        String str;
        List<String> list;
        String str2;
        C2542709r4 c2542709r4;
        TeamPlayConfigResponse teamPlayConfigResponse = (TeamPlayConfigResponse) ((AbstractC19782212Lh) obj).LIZ;
        TeamPlayConfig teamPlayConfig = teamPlayConfigResponse.a;
        String strJoinToString$default = null;
        if (teamPlayConfig != null && (c2542709r4 = teamPlayConfig.a) != null) {
            str = c2542709r4.b;
        } else {
            str = null;
        }
        C2523009nt c2523009nt = teamPlayConfigResponse.b;
        if (c2523009nt != null) {
            list = c2523009nt.d;
            str2 = c2523009nt.a;
        } else {
            list = null;
            str2 = null;
        }
        String str3 = teamPlayConfigResponse.c;
        String str4 = teamPlayConfigResponse.d;
        ((GameCpInstantPlayService) aLambdaS120S1200000_39.l2).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openMobileGame: ");
        sb.append(str);
        sb.append(", ");
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(42), 31, null);
        }
        sb.append(strJoinToString$default);
        sb.append(", ");
        sb.append(str2);
        C19613611hj.LIZIZ("GameCpInstantPlayService", StringBuilderCache.release(sb));
        if (str == null || str.length() == 0 || (list != null && list.isEmpty())) {
            ToastUtil.LIZIZ("链接为空", 0);
        } else {
            InterfaceC19641011m9 interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
            if (interfaceC19641011m9 != null) {
                interfaceC19641011m9.openMobileGame((Context) aLambdaS120S1200000_39.l1, str, str2, list, true, str3, str4, new ALambdaS14S3100000_38((GameCpInstantPlayService) aLambdaS120S1200000_39.l2, aLambdaS120S1200000_39.s0, str3, str, 0));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS120S1200000_39 r6, java.lang.Object r7) throws org.json.JSONException {
        /*
            X.12Lh r7 = (X.AbstractC19782212Lh) r7
            DATA r0 = r7.LIZ
            com.bytedance.android.gamecp.business.props.info.QueryGameAccountInfo r0 = (com.bytedance.android.gamecp.business.props.info.QueryGameAccountInfo) r0
            java.util.List<X.0A9T> r0 = r0.a
            r5 = 1
            r3 = 0
            if (r0 == 0) goto Lc4
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r5) goto Lc4
            r0 = 1
        L15:
            r2 = 0
            if (r0 == 0) goto Lb0
            java.lang.Object r0 = r6.l1
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Lae
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lae
            java.lang.Object r0 = r6.l1
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r4 = r0.iterator()
        L2c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lae
            java.lang.Object r0 = r4.next()
            X.0A9T r0 = (X.C0A9T) r0
            java.lang.String r1 = r0.b
            DATA r0 = r7.LIZ
            com.bytedance.android.gamecp.business.props.info.QueryGameAccountInfo r0 = (com.bytedance.android.gamecp.business.props.info.QueryGameAccountInfo) r0
            java.util.List<X.0A9T> r0 = r0.a
            if (r0 == 0) goto Lac
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            X.0A9T r0 = (X.C0A9T) r0
            if (r0 == 0) goto Lac
            java.lang.String r0 = r0.b
        L4c:
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L2c
        L52:
            java.lang.Object r0 = r6.l2
            com.bytedance.android.gamecp.business.props.PropDetailPresenter r0 = (com.bytedance.android.gamecp.business.props.PropDetailPresenter) r0
            X.11gw r4 = r0.LIZIZ
            if (r4 == 0) goto L72
            DATA r0 = r7.LIZ
            com.bytedance.android.gamecp.business.props.info.QueryGameAccountInfo r0 = (com.bytedance.android.gamecp.business.props.info.QueryGameAccountInfo) r0
            java.util.List<X.0A9T> r0 = r0.a
            if (r0 == 0) goto Laa
            java.lang.Object r1 = kotlin.collections.CollectionsKt.first(r0)
            X.0A9T r1 = (X.C0A9T) r1
        L68:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            r4.onGameAccountInfoGet(r1, r0)
        L72:
            java.lang.Object r0 = r6.l2
            com.bytedance.android.gamecp.business.props.PropDetailPresenter r0 = (com.bytedance.android.gamecp.business.props.PropDetailPresenter) r0
            org.json.JSONObject r4 = r0.LIZLLL()
            java.lang.String r0 = "error_code"
            r4.put(r0, r3)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r1 = r6.s0
            java.lang.String r0 = "guid"
            r3.put(r0, r1)
            DATA r0 = r7.LIZ
            com.bytedance.android.gamecp.business.props.info.QueryGameAccountInfo r0 = (com.bytedance.android.gamecp.business.props.info.QueryGameAccountInfo) r0
            java.util.List<X.0A9T> r0 = r0.a
            if (r0 == 0) goto L9d
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.0A9T r0 = (X.C0A9T) r0
            if (r0 == 0) goto L9d
            java.lang.String r2 = r0.g
        L9d:
            java.lang.String r0 = "real_role_id"
            r3.put(r0, r2)
            r0 = 1323(0x52b, float:1.854E-42)
            X.C19610911hI.LIZJ(r0, r4, r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Laa:
            r1 = r2
            goto L68
        Lac:
            r0 = r2
            goto L4c
        Lae:
            r5 = 0
            goto L52
        Lb0:
            r0 = 2131859643(0x7f1198bb, float:1.9353108E38)
            com.bytedance.android.gamecp.common.utils.ToastUtil.LIZ(r0)
            java.lang.Object r0 = r6.l2
            com.bytedance.android.gamecp.business.props.PropDetailPresenter r0 = (com.bytedance.android.gamecp.business.props.PropDetailPresenter) r0
            X.11gw r1 = r0.LIZIZ
            if (r1 == 0) goto L72
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.onGameAccountInfoGet(r2, r0)
            goto L72
        Lc4:
            r0 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS120S1200000_39.invoke$7(kotlin.jvm.internal.ALambdaS120S1200000_39, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS120S1200000_39 aLambdaS120S1200000_39, Object obj) {
        Long lValueOf;
        Long lValueOf2;
        C19758012Bz c19758012Bz;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CloudGameStartParam cloudGameStartParam;
        C19758012Bz c19758012Bz2;
        CGRuntimeProvider cGRuntimeProvider;
        CGQueueProvider cGQueueProvider;
        CGQueueProvider cGQueueProvider2;
        C19759412Cn c19759412Cn = (C19759412Cn) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success to fetch enjoy card Info , orderId: ");
        sb.append(aLambdaS120S1200000_39.s0);
        sb.append(", data=");
        sb.append(c19759412Cn.LIZIZ);
        C197347123a.LIZLLL("CGEnjoyPlayProvider", StringBuilderCache.release(sb));
        C2537209qB c2537209qB = (C2537209qB) c19759412Cn.LIZIZ;
        if (c2537209qB != null) {
            CGEnjoyPlayProvider cGEnjoyPlayProvider = (CGEnjoyPlayProvider) aLambdaS120S1200000_39.l2;
            C126Z c126zLJJJJZI = cGEnjoyPlayProvider.LJJJJZI();
            AnonymousClass1285 anonymousClass1285 = null;
            if (c126zLJJJJZI != null) {
                lValueOf = Long.valueOf(c126zLJJJJZI.LJI);
            } else {
                lValueOf = null;
            }
            Boolean bool = c2537209qB.a;
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                C126Z c126zLJJJJZI2 = cGEnjoyPlayProvider.LJJJJZI();
                if (c126zLJJJJZI2 != null) {
                    c126zLJJJJZI2.LJFF = zBooleanValue;
                }
            }
            Long l = c2537209qB.b;
            if (l != null) {
                long jLongValue = l.longValue();
                C126Z c126zLJJJJZI3 = cGEnjoyPlayProvider.LJJJJZI();
                if (c126zLJJJJZI3 != null) {
                    c126zLJJJJZI3.LJI = jLongValue;
                }
            }
            Long l2 = c2537209qB.c;
            if (l2 != null) {
                long jLongValue2 = l2.longValue();
                C126Z c126zLJJJJZI4 = cGEnjoyPlayProvider.LJJJJZI();
                if (c126zLJJJJZI4 != null) {
                    c126zLJJJJZI4.LJII = jLongValue2;
                }
            }
            cGEnjoyPlayProvider.LJJJLL("unlimited_card_pay", null);
            C126Z c126zLJJJJZI5 = cGEnjoyPlayProvider.LJJJJZI();
            if (c126zLJJJJZI5 != null) {
                lValueOf2 = Long.valueOf(c126zLJJJJZI5.LJI);
            } else {
                lValueOf2 = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onPayUpdateEnjoyCardInfo, previousCardDay=");
            sb2.append(lValueOf);
            sb2.append(", curCardDay=");
            sb2.append(lValueOf2);
            C197347123a.LIZLLL("CGEnjoyPlayProvider", StringBuilderCache.release(sb2));
            if (lValueOf != null && lValueOf2 != null && lValueOf.longValue() <= 0 && lValueOf2.longValue() > 0) {
                C19758012Bz c19758012Bz3 = cGEnjoyPlayProvider.a;
                if (c19758012Bz3 != null && (cGQueueProvider2 = (CGQueueProvider) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class))) != null) {
                    anonymousClass1285 = cGQueueProvider2.c;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("handleOpenPlayCard, queueState=");
                sb3.append(anonymousClass1285);
                sb3.append(", 设置不block");
                C197347123a.LIZLLL("CGEnjoyPlayProvider", StringBuilderCache.release(sb3));
                if (anonymousClass1285 instanceof C127L) {
                    C19758012Bz c19758012Bz4 = cGEnjoyPlayProvider.a;
                    if (c19758012Bz4 != null && (cGQueueProvider = (CGQueueProvider) c19758012Bz4.LIZIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class))) != null) {
                        cGQueueProvider.LJJJLIIL();
                    }
                } else if (cGEnjoyPlayProvider.k != PlayCardShowStatus.HIDE && (c19758012Bz = cGEnjoyPlayProvider.a) != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (cloudGameStartParam = cGRuntimeContextProvider.b) != null && (c19758012Bz2 = cGEnjoyPlayProvider.a) != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
                    cGRuntimeProvider.LJIIIIZZ(cloudGameStartParam, "on_unlimited_play_card_pay_success", new C12AB());
                }
            }
        }
        ((Function2) aLambdaS120S1200000_39.l1).invoke(Boolean.TRUE, c2537209qB);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01fc A[Catch: all -> 0x0216, TryCatch #3 {all -> 0x0216, blocks: (B:80:0x0198, B:82:0x019e, B:83:0x01a3, B:84:0x01a6, B:94:0x01e1, B:96:0x01e7, B:97:0x01f6, B:93:0x01d7, B:98:0x01f8, B:100:0x01fc, B:103:0x0212, B:79:0x018e, B:102:0x020b), top: B:315:0x014f }] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019e A[Catch: all -> 0x0216, TryCatch #3 {all -> 0x0216, blocks: (B:80:0x0198, B:82:0x019e, B:83:0x01a3, B:84:0x01a6, B:94:0x01e1, B:96:0x01e7, B:97:0x01f6, B:93:0x01d7, B:98:0x01f8, B:100:0x01fc, B:103:0x0212, B:79:0x018e, B:102:0x020b), top: B:315:0x014f }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e7 A[Catch: all -> 0x0216, TryCatch #3 {all -> 0x0216, blocks: (B:80:0x0198, B:82:0x019e, B:83:0x01a3, B:84:0x01a6, B:94:0x01e1, B:96:0x01e7, B:97:0x01f6, B:93:0x01d7, B:98:0x01f8, B:100:0x01fc, B:103:0x0212, B:79:0x018e, B:102:0x020b), top: B:315:0x014f }] */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.util.Map, java.util.Map<java.lang.String, java.lang.String>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS120S1200000_39 r55, java.lang.Object r56) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS120S1200000_39.invoke$0(kotlin.jvm.internal.ALambdaS120S1200000_39, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S1200000_39(CloudGameSubscriptionHelper cloudGameSubscriptionHelper, SubscriptionReportSource subscriptionReportSource, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = cloudGameSubscriptionHelper;
        this.l1 = subscriptionReportSource;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S1200000_39(C19619511ig c19619511ig, GameDetailPreRequestTriggerFrom gameDetailPreRequestTriggerFrom, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = c19619511ig;
        this.l1 = gameDetailPreRequestTriggerFrom;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S1200000_39(PropDetailPresenter propDetailPresenter, BuyGoodsInfo buyGoodsInfo, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = propDetailPresenter;
        this.l1 = buyGoodsInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS120S1200000_39(C11VA c11va, C11VA c11va2, Pair<String, Integer> pair, String str) {
        super(1);
        this.$t = str;
        this.l2 = c11va;
        this.l1 = c11va2;
        this.s0 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S1200000_39(GameCpInstantPlayService gameCpInstantPlayService, Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = gameCpInstantPlayService;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS120S1200000_39(List list, List<C0A9T> list2, PropDetailPresenter propDetailPresenter, String str) {
        super(1);
        this.$t = str;
        this.l1 = list;
        this.l2 = list2;
        this.s0 = propDetailPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS120S1200000_39(LunaComplianceView lunaComplianceView, LunaComplianceView lunaComplianceView2, String str, Function1<? super LunaApkInfo, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = lunaComplianceView;
        this.s0 = lunaComplianceView2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S1200000_39(TeamPlayEntranceLayerWidget teamPlayEntranceLayerWidget, String str, C19642811mR c19642811mR, int i) {
        super(1);
        this.$t = i;
        this.l2 = teamPlayEntranceLayerWidget;
        this.s0 = str;
        this.l1 = c19642811mR;
    }
}
