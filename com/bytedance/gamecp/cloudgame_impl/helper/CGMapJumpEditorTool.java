package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC197420125v;
import X.AnonymousClass1208;
import X.AnonymousClass1258;
import X.C0CVB;
import X.C124W;
import X.C127X;
import X.C12B6;
import X.C12B7;
import X.C12CK;
import X.C1415040mol;
import X.C1478570oTE;
import X.C197347123a;
import X.C197348123b;
import X.C197349123c;
import X.C197375124c;
import X.C197407125i;
import X.C19758012Bz;
import X.C406390Fpq;
import X.C519860KKf;
import X.C528930Ki0;
import X.C826900WPd;
import X.C961140b0f;
import X.InterfaceC197421125w;
import Y.ACListenerS4S0201000_6;
import Y.AConsumerS126S0100000_39;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.utils.NetworkUtils;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.cloudgame.PublishListener;
import com.bytedance.android.gamecp.host_api.cloudgame.VideoRecord;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.GetVideoAnchorInfoResponse;
import com.bytedance.gamecp.cloudgame_impl.api.LiveCloudGameApi;
import com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.view.DownloadProgressDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS313S0300000_39;
import kotlin.jvm.internal.ALambdaS38S1201000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CGMapJumpEditorTool extends AbstractC197420125v {
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public VideoRecord g;
    public final CompositeDisposable h;
    public boolean i;
    public DownloadProgressDialog j;
    public GetVideoAnchorInfoResponse k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final long f7532m;
    public boolean n;
    public boolean o;
    public volatile boolean p;
    public volatile boolean q;
    public final int r;
    public final C127X s;

    /* renamed from: t, reason: collision with root package name */
    public final ExecutorService f7533t;

    public final String LJIIZILJ() {
        JSONObject jSONObject;
        String strOptString;
        CloudGameStartParam cloudGameStartParam = this.a.LJJJJ;
        if (cloudGameStartParam != null && (jSONObject = cloudGameStartParam.LJJLI) != null && (strOptString = jSONObject.optString("shoot_way")) != null && UtilsKt.LIZIZ(strOptString)) {
            return strOptString;
        }
        return "live_gamecp_share";
    }

    public final void LJJ() {
        this.n = false;
        DownloadProgressDialog downloadProgressDialog = this.j;
        if (downloadProgressDialog != null && downloadProgressDialog.isShowing()) {
            ToastUtil.LIZ(R.string.__res_0x7f1134f0);
            DownloadProgressDialog downloadProgressDialog2 = this.j;
            if (downloadProgressDialog2 != null) {
                downloadProgressDialog2.dismiss();
            }
        }
    }

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        InterfaceC197421125w interfaceC197421125w;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        VideoRecord videoRecord = this.g;
        if (videoRecord != null && (interfaceC197421125w = this.a.LIZ) != null && (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) != null) {
            iXPlayApiForLiveLJFF.stopVideoRecord(videoRecord);
        }
        this.h.dispose();
        this.g = null;
        this.o = false;
        DownloadProgressDialog downloadProgressDialog = this.j;
        if (downloadProgressDialog != null) {
            downloadProgressDialog.dismiss();
        }
        this.j = null;
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIZ() {
        InterfaceC197421125w interfaceC197421125w;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        VideoRecord videoRecord = this.g;
        if (videoRecord != null && (interfaceC197421125w = this.a.LIZ) != null && (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) != null) {
            iXPlayApiForLiveLJFF.stopVideoRecord(videoRecord);
        }
        this.g = null;
        this.o = false;
        DownloadProgressDialog downloadProgressDialog = this.j;
        if (downloadProgressDialog != null) {
            downloadProgressDialog.dismiss();
        }
        this.j = null;
    }

    public final boolean LJIIL() {
        C19758012Bz c19758012BzLJJJJLI;
        CloudGameInternalDataProvider cloudGameInternalDataProviderLIZ;
        CloudGameStartParam cloudGameStartParam;
        String str;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (c19758012BzLJJJJLI = interfaceC197421125w.LJJJJLI()) != null && (cloudGameInternalDataProviderLIZ = C197375124c.LIZ(c19758012BzLJJJJLI)) != null && (cloudGameStartParam = cloudGameInternalDataProviderLIZ.b) != null && (str = cloudGameStartParam.LJJ) != null && C406390Fpq.LIZ.getValue().contains(str)) {
            return true;
        }
        return false;
    }

    public final void LJIJJ() {
        if (this.p) {
            ToastUtil.LIZIZ("跳转相册中", 0);
        } else if (this.k == null) {
            LJIILIIL(new ALambdaS870S0100000_39(this, 194), AFLambdaS337S0000000_39.get$arr$(232));
        } else {
            LJIJJLI();
        }
    }

    public final void LJJIII() {
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        if (this.g != null && this.o) {
            InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
            if (interfaceC197421125w != null && (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) != null) {
                VideoRecord videoRecord = this.g;
                Intrinsics.checkNotNull(videoRecord);
                iXPlayApiForLiveLJFF.stopVideoRecord(videoRecord);
                return;
            }
            return;
        }
        C197347123a.LIZ(this.c, "stopRecord failed, videoRecord is null");
    }

    public final void LJIJJLI() {
        Context context;
        Integer numValueOf;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (context = interfaceC197421125w.context()) != null) {
            final Map<String, Object> mapLJIILL = LJIILL();
            Activity[] activityStack = HostProxy.getHostService().getHostAppService().getActivityStack();
            if (activityStack != null && (numValueOf = Integer.valueOf(activityStack.length)) != null && numValueOf.intValue() > 1) {
                InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
                if (interfaceC197421125w2 != null) {
                    interfaceC197421125w2.hide();
                }
            } else {
                Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(context.getPackageManager(), context.getPackageName());
                if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
                }
            }
            Handler handlerLIZ = ThreadUtils.LIZ();
            Runnable runnable = new Runnable() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool$jumpAlbumAndEdit$1
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool$jumpAlbumAndEdit$1$1] */
                @Override // java.lang.Runnable
                public final void run() {
                    C197407125i c197407125iLIZ;
                    C124W c124wLIZJ;
                    InterfaceC197421125w interfaceC197421125w3 = this.a.a.LIZ;
                    if (interfaceC197421125w3 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w3)) != null) {
                        c124wLIZJ.LJJLIIIJILLIZJL(true);
                    }
                    InterfaceC197421125w interfaceC197421125w4 = this.a.a.LIZ;
                    if (interfaceC197421125w4 != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w4)) != null) {
                        c197407125iLIZ.LJJL(true);
                    }
                    HostProxy.getHostService().getCloudGameService().LLFZ(mapLJIILL, new PublishListener() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool$jumpAlbumAndEdit$1.1
                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.PublishListener
                        public void onFinish(int i) {
                            PublishListener.DefaultImpls.onFinish(this, i);
                            if (i == 0) {
                                C1478570oTE.LIZ().LIZIZ(new C12B6(i, true));
                            }
                        }
                    });
                }
            };
            Long value = new SettingKey<Long>() { // from class: X.0Fpv
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            handlerLIZ.postDelayed(runnable, value.longValue());
        }
    }

    public final Map<String, String> LJIILLIIL() {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        C19758012Bz c19758012BzLJJJJLI;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        CloudGameInternalDataProvider cloudGameInternalDataProviderLIZ = null;
        if (interfaceC197421125w != null && (c19758012BzLJJJJLI = interfaceC197421125w.LJJJJLI()) != null) {
            cloudGameInternalDataProviderLIZ = C197375124c.LIZ(c19758012BzLJJJJLI);
        }
        linkedHashMap.put("shoot_way", LJIIZILJ());
        if (cloudGameInternalDataProviderLIZ != null) {
            String strLJIIJ = cloudGameInternalDataProviderLIZ.LJIIJ();
            if (strLJIIJ != null && UtilsKt.LIZIZ(strLJIIJ)) {
                linkedHashMap.put("game_name", strLJIIJ);
            }
            String strLJIJI = cloudGameInternalDataProviderLIZ.LJIJI();
            if (strLJIJI != null && UtilsKt.LIZIZ(strLJIJI)) {
                linkedHashMap.put("promote_game_id", strLJIJI);
            }
        }
        CloudGameStartParam cloudGameStartParam = this.a.LJJJJ;
        if (cloudGameStartParam != null) {
            String strLIZ = cloudGameStartParam.LIZ();
            if (UtilsKt.LIZIZ(strLIZ) && strLIZ != null) {
                linkedHashMap.put("map_id", strLIZ);
            }
        }
        CloudGameStartParam cloudGameStartParam2 = this.a.LJJJJ;
        if (cloudGameStartParam2 != null) {
            JSONObject jSONObject2 = cloudGameStartParam2.LJIL;
            if (jSONObject2 == null || (strOptString = jSONObject2.optString("map_name")) == null) {
                strOptString = "";
            }
            if (UtilsKt.LIZIZ(strOptString)) {
                linkedHashMap.put("map_name", strOptString);
            }
        }
        CloudGameStartParam cloudGameStartParam3 = this.a.LJJJJ;
        if (cloudGameStartParam3 != null && (jSONObject = cloudGameStartParam3.LJJLI) != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("shoot_track_extra")) != null) {
            linkedHashMap.putAll(UtilsKt.LJ(jSONObjectOptJSONObject));
        }
        return linkedHashMap;
    }

    public final Map<String, Object> LJIILL() throws JSONException {
        JSONObject jSONObject;
        CloudGameInternalDataProvider cloudGameInternalDataProviderLIZ;
        CloudGameInternalDataProvider cloudGameInternalDataProviderLIZ2;
        String strOptString;
        int iIntValue;
        int iIntValue2;
        String str;
        String strLIZ;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        C19758012Bz c19758012BzLJJJJLI;
        CloudGameInternalDataProvider cloudGameInternalDataProviderLIZ3;
        String strLJIJI;
        Integer num;
        Integer num2;
        String strLJIIZILJ;
        String str2;
        String strLJIIIZ;
        String strLJIJI2;
        String strLJIIJ;
        String str3;
        JSONObject jSONObject2;
        JSONObject jSONObjectOptJSONObject;
        String strOptString6;
        String strLJIJI3;
        String strLJIIJ2;
        C19758012Bz c19758012BzLJJJJLI2;
        C19758012Bz c19758012BzLJJJJLI3;
        JSONObject jSONObjectOptJSONObject2;
        Object objCreateFailure;
        Boolean bool;
        Object objCreateFailure2;
        Object objCreateFailure3;
        CloudGameStartParam cloudGameStartParam = this.a.LJJJJ;
        String strOptString7 = null;
        if (cloudGameStartParam != null) {
            jSONObject = cloudGameStartParam.LJJLI;
        } else {
            jSONObject = null;
        }
        C528930Ki0 c528930Ki0 = new C528930Ki0(LJIIZILJ());
        if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("music")) != null) {
            C519860KKf c519860KKf = new C519860KKf();
            try {
                objCreateFailure = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject2, "music_id");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.h.CGMapJumpEditorTool", "generateJumpEditorExtras", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            c519860KKf.LIZ = (String) objCreateFailure;
            int iOptInt = jSONObjectOptJSONObject2.optInt("post_download", -1);
            if (iOptInt != 0) {
                if (iOptInt != 1) {
                    bool = null;
                } else {
                    bool = Boolean.TRUE;
                }
            } else {
                bool = Boolean.FALSE;
            }
            c519860KKf.LIZIZ = bool;
            try {
                objCreateFailure2 = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObjectOptJSONObject2, "strategy"));
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.g.cl.h.CGMapJumpEditorTool", "generateJumpEditorExtras", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                objCreateFailure2 = null;
            }
            c519860KKf.LIZJ = (Integer) objCreateFailure2;
            try {
                objCreateFailure3 = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObjectOptJSONObject2, "apply_type"));
                Result.m1866constructorimpl(objCreateFailure3);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.g.cl.h.CGMapJumpEditorTool", "generateJumpEditorExtras", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure3 = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(objCreateFailure3);
            }
            if (Result.m1872isFailureimpl(objCreateFailure3)) {
                objCreateFailure3 = null;
            }
            c519860KKf.LIZLLL = (Integer) objCreateFailure3;
            c528930Ki0.LIZIZ = c519860KKf;
        }
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (c19758012BzLJJJJLI3 = interfaceC197421125w.LJJJJLI()) != null) {
            cloudGameInternalDataProviderLIZ = C197375124c.LIZ(c19758012BzLJJJJLI3);
        } else {
            cloudGameInternalDataProviderLIZ = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
        if (interfaceC197421125w2 != null && (c19758012BzLJJJJLI2 = interfaceC197421125w2.LJJJJLI()) != null) {
            cloudGameInternalDataProviderLIZ2 = C197375124c.LIZ(c19758012BzLJJJJLI2);
        } else {
            cloudGameInternalDataProviderLIZ2 = null;
        }
        if (cloudGameInternalDataProviderLIZ2 != null && (strLJIIJ2 = cloudGameInternalDataProviderLIZ2.LJIIJ()) != null) {
            if (!UtilsKt.LIZIZ(strLJIIJ2)) {
                strLJIIJ2 = null;
            }
            if (strLJIIJ2 != null) {
                linkedHashMap.put("game_name", strLJIIJ2);
            }
        }
        if (cloudGameInternalDataProviderLIZ2 != null && (strLJIJI3 = cloudGameInternalDataProviderLIZ2.LJIJI()) != null) {
            if (!UtilsKt.LIZIZ(strLJIJI3)) {
                strLJIJI3 = null;
            }
            if (strLJIJI3 != null) {
                linkedHashMap.put("promote_game_id", strLJIJI3);
            }
        }
        CloudGameStartParam cloudGameStartParam2 = this.a.LJJJJ;
        if (cloudGameStartParam2 != null) {
            String strLIZ2 = cloudGameStartParam2.LIZ();
            if (!UtilsKt.LIZIZ(strLIZ2)) {
                strLIZ2 = null;
            }
            if (strLIZ2 != null) {
                linkedHashMap.put("map_id", strLIZ2);
            }
        }
        CloudGameStartParam cloudGameStartParam3 = this.a.LJJJJ;
        String str4 = "";
        if (cloudGameStartParam3 != null) {
            JSONObject jSONObject3 = cloudGameStartParam3.LJIL;
            if (jSONObject3 == null || (strOptString6 = jSONObject3.optString("map_name")) == null) {
                strOptString6 = "";
            }
            if (!UtilsKt.LIZIZ(strOptString6)) {
                strOptString6 = null;
            }
            if (strOptString6 != null) {
                linkedHashMap.put("map_name", strOptString6);
            }
        }
        CloudGameStartParam cloudGameStartParam4 = this.a.LJJJJ;
        if (cloudGameStartParam4 != null && (jSONObject2 = cloudGameStartParam4.LJJLI) != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("publish_track_extra")) != null) {
            linkedHashMap.putAll(UtilsKt.LJ(jSONObjectOptJSONObject));
        }
        c528930Ki0.LIZJ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (cloudGameInternalDataProviderLIZ != null && (str3 = (String) cloudGameInternalDataProviderLIZ.y.LIZ(cloudGameInternalDataProviderLIZ, CloudGameInternalDataProvider.V[23])) != null) {
            if (!UtilsKt.LIZIZ(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                linkedHashMap2.put("user_id", str3);
            }
        }
        if (cloudGameInternalDataProviderLIZ != null && (strLJIIJ = cloudGameInternalDataProviderLIZ.LJIIJ()) != null) {
            if (!UtilsKt.LIZIZ(strLJIIJ)) {
                strLJIIJ = null;
            }
            if (strLJIIJ != null) {
                linkedHashMap2.put("game_name", strLJIIJ);
            }
        }
        if (cloudGameInternalDataProviderLIZ != null && (strLJIJI2 = cloudGameInternalDataProviderLIZ.LJIJI()) != null) {
            if (!UtilsKt.LIZIZ(strLJIJI2)) {
                strLJIJI2 = null;
            }
            if (strLJIJI2 != null) {
                linkedHashMap2.put("promote_game_id", strLJIJI2);
            }
        }
        if (cloudGameInternalDataProviderLIZ != null && (strLJIIIZ = cloudGameInternalDataProviderLIZ.LJIIIZ()) != null) {
            if (!UtilsKt.LIZIZ(strLJIIIZ)) {
                strLJIIIZ = null;
            }
            if (strLJIIIZ != null) {
                linkedHashMap2.put("enter_from", strLJIIIZ);
            }
        }
        if (cloudGameInternalDataProviderLIZ != null) {
            CloudGameStartParam cloudGameStartParam5 = cloudGameInternalDataProviderLIZ.b;
            if (cloudGameStartParam5 != null) {
                str2 = cloudGameStartParam5.LJJ;
            } else {
                str2 = null;
            }
            if (str2 != null) {
                if (!UtilsKt.LIZIZ(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    linkedHashMap2.put("enter_method", str2);
                }
            }
        }
        if (cloudGameInternalDataProviderLIZ != null && (strLJIIZILJ = cloudGameInternalDataProviderLIZ.LJIIZILJ()) != null) {
            if (!UtilsKt.LIZIZ(strLJIIZILJ)) {
                strLJIIZILJ = null;
            }
            if (strLJIIZILJ != null) {
                linkedHashMap2.put("start_type", strLJIIZILJ);
            }
        }
        c528930Ki0.LIZLLL = linkedHashMap2;
        c528930Ki0.LJ = LJIILLIIL();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.putAll(UtilsKt.LJ(this.a.LJJIJLIJ));
        JSONObject jSONObject4 = this.a.LJJIJLIJ;
        if (jSONObject4 == null || (strOptString = jSONObject4.optString(this.f)) == null) {
            strOptString = "";
        }
        linkedHashMap3.put("id", strOptString);
        GetVideoAnchorInfoResponse getVideoAnchorInfoResponse = this.k;
        if (getVideoAnchorInfoResponse != null && (num2 = getVideoAnchorInfoResponse.a) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        linkedHashMap3.put("type", Integer.valueOf(iIntValue));
        GetVideoAnchorInfoResponse getVideoAnchorInfoResponse2 = this.k;
        if (getVideoAnchorInfoResponse2 != null && (num = getVideoAnchorInfoResponse2.f) != null) {
            iIntValue2 = num.intValue();
        } else {
            iIntValue2 = 0;
        }
        linkedHashMap3.put("source", Integer.valueOf(iIntValue2));
        GetVideoAnchorInfoResponse getVideoAnchorInfoResponse3 = this.k;
        if (getVideoAnchorInfoResponse3 == null || (str = getVideoAnchorInfoResponse3.b) == null) {
            str = "";
        }
        linkedHashMap3.put(MiPushMessage.KEY_CONTENT, str);
        linkedHashMap3.put("enterFrom", "live_gamecp_share");
        JSONObject jSONObject5 = new JSONObject();
        CloudGameStartParam cloudGameStartParam6 = this.a.LJJJJ;
        if (cloudGameStartParam6 == null) {
            strLIZ = "";
        } else {
            strLIZ = cloudGameStartParam6.LIZ();
        }
        jSONObject5.put("map_id", strLIZ);
        InterfaceC197421125w interfaceC197421125w3 = this.a.LIZ;
        if (interfaceC197421125w3 != null && (c19758012BzLJJJJLI = interfaceC197421125w3.LJJJJLI()) != null && (cloudGameInternalDataProviderLIZ3 = C197375124c.LIZ(c19758012BzLJJJJLI)) != null && (strLJIJI = cloudGameInternalDataProviderLIZ3.LJIJI()) != null) {
            str4 = strLJIJI;
        }
        jSONObject5.put("game_id", str4);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        linkedHashMap3.put("game_xplay_map_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("if_have_same_style_challenge", ProfileManager.VERSION);
        pairArr[1] = TuplesKt.to("if_same_style_share_source", ProfileManager.VERSION);
        JSONObject jSONObject6 = this.a.LJJIJLIJ;
        if (jSONObject6 != null) {
            strOptString2 = jSONObject6.optString(this.d);
        } else {
            strOptString2 = null;
        }
        pairArr[2] = TuplesKt.to("map_id", strOptString2);
        JSONObject jSONObject7 = this.a.LJJIJLIJ;
        if (jSONObject7 != null) {
            strOptString3 = jSONObject7.optString(this.e);
        } else {
            strOptString3 = null;
        }
        pairArr[3] = TuplesKt.to("map_name", strOptString3);
        linkedHashMap3.put("publish", MapsKt__MapsKt.mutableMapOf(pairArr));
        Pair[] pairArr2 = new Pair[4];
        pairArr2[0] = TuplesKt.to("if_have_same_style_challenge", ProfileManager.VERSION);
        pairArr2[1] = TuplesKt.to("if_same_style_share_source", ProfileManager.VERSION);
        JSONObject jSONObject8 = this.a.LJJIJLIJ;
        if (jSONObject8 != null) {
            strOptString4 = jSONObject8.optString(this.d);
        } else {
            strOptString4 = null;
        }
        pairArr2[2] = TuplesKt.to("map_id", strOptString4);
        JSONObject jSONObject9 = this.a.LJJIJLIJ;
        if (jSONObject9 != null) {
            strOptString5 = jSONObject9.optString(this.e);
        } else {
            strOptString5 = null;
        }
        pairArr2[3] = TuplesKt.to("map_name", strOptString5);
        linkedHashMap3.put("publish_finish", MapsKt__MapsKt.mutableMapOf(pairArr2));
        JSONObject jSONObject10 = this.a.LJJIJLIJ;
        if (jSONObject10 != null) {
            strOptString7 = jSONObject10.optString(this.e);
        }
        if (UtilsKt.LIZIZ(strOptString7)) {
            linkedHashMap3.put(MiPushMessage.KEY_TITLE, String.valueOf(strOptString7));
            linkedHashMap3.put("tag", this.a.LJJIIJ);
        } else {
            linkedHashMap3.put(MiPushMessage.KEY_TITLE, this.a.LJJIIJ);
        }
        linkedHashMap3.put("jump_editor_page_config", c528930Ki0);
        return linkedHashMap3;
    }

    public static int LJJII(MediaExtractor mediaExtractor) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
            Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
            String string = trackFormat.getString("mime");
            Intrinsics.checkNotNull(string);
            if (StringsKt__StringsJVMKt.startsWith$default(string, "video/", false, 2, null)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CGMapJumpEditorTool(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = "CloudGameRecordingTool";
        this.d = "map_id";
        this.e = "map_name";
        this.f = "unified_game_id";
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.h = compositeDisposable;
        this.f7532m = 1000L;
        this.n = true;
        this.r = 1;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.127X
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    int i = msg.what;
                    CGMapJumpEditorTool cGMapJumpEditorTool = this.r;
                    if (i == cGMapJumpEditorTool.r) {
                        C197347123a.LIZLLL(cGMapJumpEditorTool.c, "abort processing video front cover");
                        this.r.q = true;
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "CGMapJumpEditorTool_<init>");
        this.s = (C127X) transmitHandler;
        this.f7533t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        Disposable disposableSubscribe = C1478570oTE.LIZ().LIZJ(C0CVB.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, middleWire, 137), 102));
        if (disposableSubscribe != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, compositeDisposable);
        }
        Disposable disposableSubscribe2 = C1478570oTE.LIZ().LIZJ(C12B7.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 384), 102));
        if (disposableSubscribe2 != null) {
            AnonymousClass1208.LIZ(disposableSubscribe2, compositeDisposable);
        }
        Disposable disposableSubscribe3 = C1478570oTE.LIZ().LIZJ(C12B6.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(middleWire, 385), 102));
        if (disposableSubscribe3 != null) {
            AnonymousClass1208.LIZ(disposableSubscribe3, compositeDisposable);
        }
        Disposable disposableSubscribe4 = C1478570oTE.LIZ().LIZJ(C1415040mol.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 386), 102));
        if (disposableSubscribe4 != null) {
            AnonymousClass1208.LIZ(disposableSubscribe4, compositeDisposable);
        }
    }

    public static int LJIJ(MediaExtractor mediaExtractor, C961140b0f c961140b0f) {
        int integer;
        if (c961140b0f != null) {
            try {
                if (c961140b0f.LIZIZ() == 1) {
                    MediaFormat trackFormat = mediaExtractor.getTrackFormat(LJJII(mediaExtractor));
                    Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
                    if (trackFormat.containsKey("frame-rate")) {
                        integer = trackFormat.getInteger("frame-rate");
                    } else {
                        integer = 1;
                    }
                    return c961140b0f.LIZJ() * integer;
                }
                return c961140b0f.LIZJ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.g.cl.h.CGMapJumpEditorTool", "getVideoFrontCoverDuration", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return 1;
    }

    public static Bitmap LJJIFFI(MediaExtractor mediaExtractor, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        MediaFormat trackFormat = mediaExtractor.getTrackFormat(LJJII(mediaExtractor));
        Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
        int integer = trackFormat.getInteger("width");
        int integer2 = trackFormat.getInteger("height");
        int iMax = Math.max(integer, integer2);
        int iMin = Math.min(integer, integer2);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iMax, iMax, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
        if (integer > integer2) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, 0, (iMax - iMin) / 2, integer, integer2);
            Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, (iMax - iMin) / 2, 0, integer, integer2);
        Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
    }

    public final void LJIILIIL(Function0<Unit> function0, Function0<Unit> function02) {
        String strOptString;
        int i;
        String strOptString2;
        this.p = true;
        JSONObject jSONObject = this.a.LJJIJLIJ;
        String strOptString3 = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString(this.f, "");
        } else {
            strOptString = null;
        }
        String str = this.a.LJJJ;
        if (UtilsKt.LIZIZ(str) && C406390Fpq.LIZ.getValue().contains(str)) {
            i = 10;
        } else {
            i = 5;
        }
        JSONObject jSONObject2 = new JSONObject();
        String str2 = this.d;
        JSONObject jSONObject3 = this.a.LJJIJLIJ;
        if (jSONObject3 != null) {
            strOptString2 = jSONObject3.optString(str2, "");
        } else {
            strOptString2 = null;
        }
        jSONObject2.put(str2, strOptString2);
        String str3 = this.e;
        JSONObject jSONObject4 = this.a.LJJIJLIJ;
        if (jSONObject4 != null) {
            strOptString3 = jSONObject4.optString(str3, "");
        }
        jSONObject2.put(str3, strOptString3);
        Disposable disposableSubscribe = ((LiveCloudGameApi) C12CK.LIZ().LIZIZ(LiveCloudGameApi.class)).getVideoAnchorInfo(strOptString, Integer.valueOf(i), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, (CGMapJumpEditorTool) function0, (Function0<Unit>) 138), 102), new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, (CGMapJumpEditorTool) function02, (Function0<Unit>) 139), 102));
        if (disposableSubscribe != null) {
            this.h.add(disposableSubscribe);
        }
    }

    public static Bitmap LJIIJJI(MediaMetadataRetriever retriever, MediaExtractor extractor, int i) {
        long j;
        int integer;
        Intrinsics.checkNotNullParameter(retriever, "retriever");
        Intrinsics.checkNotNullParameter(extractor, "extractor");
        if (Build.VERSION.SDK_INT >= 28) {
            return retriever.getFrameAtIndex(i);
        }
        MediaFormat trackFormat = extractor.getTrackFormat(LJJII(extractor));
        Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
        if (trackFormat.containsKey("frame-rate") && (integer = trackFormat.getInteger("frame-rate")) > 0) {
            j = 1000000 / integer;
        } else {
            j = 33000;
        }
        return retriever.getFrameAtTime(j);
    }

    public final void LJJI(Context context, String str, String str2) {
        C197407125i c197407125iLIZ;
        C124W c124wLIZJ;
        File file = new File(str, str2);
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            c124wLIZJ.LJJLIIIJ(file.getAbsolutePath(), null, null, true);
        }
        InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
        if (interfaceC197421125w2 != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w2)) != null) {
            c197407125iLIZ.LJJJZ(file.getAbsolutePath(), 0, "", true);
        }
        UtilityKotlinExtentionsKt.LJI(1000L, false, false, new ALambdaS313S0300000_39(this, context, file, 26));
    }

    public final void LJIIJ(final Context context, String str, final String str2) {
        C197407125i c197407125iLIZ;
        C124W c124wLIZJ;
        if (!NetworkUtils.LJ(context)) {
            ToastUtil.LIZ(R.string.__res_0x7f1134f0);
            InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
            if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
                c124wLIZJ.LJJLIIIJ(null, -1, "网络不可用", false);
            }
            InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
            if (interfaceC197421125w2 != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w2)) != null) {
                c197407125iLIZ.LJJJZ(null, -1, "网络不可用", false);
                return;
            }
            return;
        }
        if (context == null) {
            C197347123a.LIZ(this.c, "context is null");
            return;
        }
        if (this.n && str != null && str.length() != 0) {
            if (this.j == null) {
                this.j = new DownloadProgressDialog(context);
            }
            DownloadProgressDialog downloadProgressDialog = this.j;
            if (downloadProgressDialog != null && !downloadProgressDialog.isShowing()) {
                UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(this, 193));
                DownloadProgressDialog downloadProgressDialog2 = this.j;
                if (downloadProgressDialog2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(downloadProgressDialog2);
                }
            }
            if (str != null && str.length() != 0) {
                final File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C826900WPd.LIZLLL());
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
                    C197347123a.LIZ(this.c, "savePath is null");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(UUID.randomUUID());
                sb.append(".mp4");
                final String strRelease = StringBuilderCache.release(sb);
                DownloadTask downloadTaskWith = BaseDownloader.with(C826900WPd.LIZLLL());
                downloadTaskWith.url(str);
                downloadTaskWith.name(strRelease);
                downloadTaskWith.savePath(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath());
                downloadTaskWith.retryCount(3);
                downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.126j
                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onProgress(DownloadInfo downloadInfo) {
                        int curBytes;
                        super.onProgress(downloadInfo);
                        if (downloadInfo == null) {
                            return;
                        }
                        if (downloadInfo.getTotalBytes() <= 0) {
                            curBytes = 0;
                        } else {
                            curBytes = (int) ((downloadInfo.getCurBytes() / downloadInfo.getTotalBytes()) * 100);
                        }
                        float totalBytes = (downloadInfo.getTotalBytes() - downloadInfo.getCurBytes()) / 1048576.0f;
                        DownloadProgressDialog downloadProgressDialog3 = this.a.j;
                        if (downloadProgressDialog3 != null) {
                            downloadProgressDialog3.setProgress(curBytes);
                        }
                        DownloadProgressDialog downloadProgressDialog4 = this.a.j;
                        if (downloadProgressDialog4 != null) {
                            downloadProgressDialog4.setRemainSize(totalBytes);
                        }
                        String str3 = this.a.c;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("progress ");
                        sb2.append(curBytes);
                        C197347123a.LIZLLL(str3, StringBuilderCache.release(sb2));
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo entity) {
                        C124W c124wLIZJ2;
                        C124W c124wLIZJ3;
                        Intrinsics.checkNotNullParameter(entity, "entity");
                        super.onSuccessed(entity);
                        DownloadProgressDialog downloadProgressDialog3 = this.a.j;
                        if (downloadProgressDialog3 != null) {
                            downloadProgressDialog3.setProgress(99);
                        }
                        DownloadProgressDialog downloadProgressDialog4 = this.a.j;
                        if (downloadProgressDialog4 != null) {
                            downloadProgressDialog4.setRemainSize(0.0f);
                        }
                        this.a.i = true;
                        try {
                            final C129A value = new SettingKey<C129A>() { // from class: X.1299
                                {
                                    new C129A(0, 0, new C961140b0f(0, 1), 20, 150);
                                    new C129A(0, 0, new C961140b0f(0, 1), 20, 150);
                                }
                            }.getValue();
                            String str3 = this.a.c;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("frameType ");
                            sb2.append(value.LIZJ());
                            sb2.append(", imagePaht ");
                            sb2.append(str2);
                            C197347123a.LIZLLL(str3, StringBuilderCache.release(sb2));
                            InterfaceC197421125w interfaceC197421125w3 = this.a.a.LIZ;
                            if (interfaceC197421125w3 != null && (c124wLIZJ3 = C197349123c.LIZJ(interfaceC197421125w3)) != null) {
                                c124wLIZJ3.j.LIZ.LJL("dygame_tech_cg_map_play_cover_create_start", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cover_type", String.valueOf(value.LIZJ()))));
                            }
                            int iLIZJ = value.LIZJ();
                            if (iLIZJ != 1) {
                                if (iLIZJ != 2) {
                                    CGMapJumpEditorTool cGMapJumpEditorTool = this.a;
                                    String absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
                                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                    cGMapJumpEditorTool.LJJI(context, absolutePath, strRelease);
                                    InterfaceC197421125w interfaceC197421125w4 = this.a.a.LIZ;
                                    if (interfaceC197421125w4 != null && (c124wLIZJ2 = C197349123c.LIZJ(interfaceC197421125w4)) != null) {
                                        c124wLIZJ2.LJJLIIIJJIZ(value.LIZJ(), "success", true);
                                        return;
                                    }
                                    return;
                                }
                                final CGMapJumpEditorTool cGMapJumpEditorTool2 = this.a;
                                ExecutorService executorService = cGMapJumpEditorTool2.f7533t;
                                final String str4 = strRelease;
                                final String str5 = str2;
                                final File file = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
                                final Context context2 = context;
                                executorService.execute(new Runnable() { // from class: X.129B
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws IOException, IllegalArgumentException {
                                        C124W c124wLIZJ4;
                                        String strReplace$default;
                                        C124W c124wLIZJ5;
                                        C124W c124wLIZJ6;
                                        CGMapJumpEditorTool cGMapJumpEditorTool3 = cGMapJumpEditorTool2;
                                        QmiHandler.removeMessages2(cGMapJumpEditorTool3.s, cGMapJumpEditorTool3.r);
                                        cGMapJumpEditorTool2.q = false;
                                        CGMapJumpEditorTool cGMapJumpEditorTool4 = cGMapJumpEditorTool2;
                                        cGMapJumpEditorTool4.s.sendEmptyMessageDelayed(cGMapJumpEditorTool4.r, value.LJ() * 1000);
                                        String str6 = str4;
                                        try {
                                            String str7 = str5;
                                            if (str7 != null && !TextUtils.isEmpty(str7)) {
                                                long jCurrentTimeMillis = System.currentTimeMillis();
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append(file.getAbsolutePath());
                                                sb3.append('/');
                                                sb3.append(str4);
                                                String strRelease2 = StringBuilderCache.release(sb3);
                                                long jLIZLLL = value.LIZLLL() * 1000000;
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("temp_");
                                                sb4.append(str4);
                                                String strRelease3 = StringBuilderCache.release(sb4);
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append(file.getAbsolutePath());
                                                sb5.append('/');
                                                sb5.append(strRelease3);
                                                String strRelease4 = StringBuilderCache.release(sb5);
                                                if (StringsKt__StringsJVMKt.startsWith$default(str5, "file://", false, 2, null)) {
                                                    strReplace$default = StringsKt__StringsJVMKt.replace$default(str5, "file://", "", false, 4, (Object) null);
                                                } else {
                                                    strReplace$default = str5;
                                                }
                                                MediaExtractor mediaExtractor = new MediaExtractor();
                                                mediaExtractor.setDataSource(strRelease2);
                                                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                                                mediaMetadataRetriever.setDataSource(strRelease2);
                                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strReplace$default);
                                                cGMapJumpEditorTool2.getClass();
                                                Bitmap bitmapLJJIFFI = CGMapJumpEditorTool.LJJIFFI(mediaExtractor, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                                                CGMapJumpEditorTool cGMapJumpEditorTool5 = cGMapJumpEditorTool2;
                                                C961140b0f c961140b0fLIZ = value.LIZ();
                                                cGMapJumpEditorTool5.getClass();
                                                boolean zLJIJI = cGMapJumpEditorTool2.LJIJI(mediaExtractor, cGMapJumpEditorTool5.LJIILJJIL(mediaExtractor, mediaMetadataRetriever, bitmapLJJIFFI, CGMapJumpEditorTool.LJIJ(mediaExtractor, c961140b0fLIZ), jLIZLLL, true), strRelease4);
                                                String str8 = cGMapJumpEditorTool2.c;
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append("processing video front cover cost: ");
                                                sb6.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                C197347123a.LIZLLL(str8, StringBuilderCache.release(sb6));
                                                CGMapJumpEditorTool cGMapJumpEditorTool6 = cGMapJumpEditorTool2;
                                                QmiHandler.removeMessages2(cGMapJumpEditorTool6.s, cGMapJumpEditorTool6.r);
                                                if (!cGMapJumpEditorTool2.q && zLJIJI) {
                                                    try {
                                                        InterfaceC197421125w interfaceC197421125w5 = cGMapJumpEditorTool2.a.LIZ;
                                                        if (interfaceC197421125w5 != null && (c124wLIZJ6 = C197349123c.LIZJ(interfaceC197421125w5)) != null) {
                                                            c124wLIZJ6.LJJLIIIJJIZ(value.LIZJ(), "success", true);
                                                        }
                                                        str6 = strRelease3;
                                                    } catch (Exception e) {
                                                        e = e;
                                                        str6 = strRelease3;
                                                        CatcherTrace.reportThrowable(e, "c.b.g.cl.h.CGMapJumpEditorTool$downloadAndShareVideo$taskId$1$onSuccessed$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                                        String str9 = cGMapJumpEditorTool2.c;
                                                        StringBuilder sb7 = StringBuilderCache.get();
                                                        sb7.append("processing video front cover failed:");
                                                        sb7.append(Log.getStackTraceString(e));
                                                        C197347123a.LIZ(str9, StringBuilderCache.release(sb7));
                                                        InterfaceC197421125w interfaceC197421125w6 = cGMapJumpEditorTool2.a.LIZ;
                                                        if (interfaceC197421125w6 != null && (c124wLIZJ4 = C197349123c.LIZJ(interfaceC197421125w6)) != null) {
                                                            StringBuilder sb8 = StringBuilderCache.get();
                                                            sb8.append("catch exception : ");
                                                            sb8.append(e);
                                                            c124wLIZJ4.LJJLIIIJJIZ(value.LIZJ(), StringBuilderCache.release(sb8), false);
                                                        }
                                                        CGMapJumpEditorTool cGMapJumpEditorTool7 = cGMapJumpEditorTool2;
                                                        String absolutePath2 = file.getAbsolutePath();
                                                        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                                                        cGMapJumpEditorTool7.LJJI(context2, absolutePath2, str6);
                                                    }
                                                } else {
                                                    InterfaceC197421125w interfaceC197421125w7 = cGMapJumpEditorTool2.a.LIZ;
                                                    if (interfaceC197421125w7 != null && (c124wLIZJ5 = C197349123c.LIZJ(interfaceC197421125w7)) != null) {
                                                        StringBuilder sb9 = StringBuilderCache.get();
                                                        sb9.append("isAbortProcessingVideo: ");
                                                        sb9.append(cGMapJumpEditorTool2.q);
                                                        sb9.append(", result ");
                                                        sb9.append(zLJIJI);
                                                        c124wLIZJ5.LJJLIIIJJIZ(value.LIZJ(), StringBuilderCache.release(sb9), false);
                                                    }
                                                }
                                                mediaExtractor.release();
                                                mediaMetadataRetriever.release();
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                        }
                                        CGMapJumpEditorTool cGMapJumpEditorTool72 = cGMapJumpEditorTool2;
                                        String absolutePath22 = file.getAbsolutePath();
                                        Intrinsics.checkNotNullExpressionValue(absolutePath22, "getAbsolutePath(...)");
                                        cGMapJumpEditorTool72.LJJI(context2, absolutePath22, str6);
                                    }
                                });
                                return;
                            }
                            final CGMapJumpEditorTool cGMapJumpEditorTool3 = this.a;
                            ExecutorService executorService2 = cGMapJumpEditorTool3.f7533t;
                            final String str6 = strRelease;
                            final File file2 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
                            final Context context3 = context;
                            executorService2.execute(new Runnable() { // from class: X.129C
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws IOException, IllegalArgumentException {
                                    String strRelease2;
                                    C124W c124wLIZJ4;
                                    C124W c124wLIZJ5;
                                    C124W c124wLIZJ6;
                                    cGMapJumpEditorTool3.q = false;
                                    CGMapJumpEditorTool cGMapJumpEditorTool4 = cGMapJumpEditorTool3;
                                    cGMapJumpEditorTool4.s.sendEmptyMessageDelayed(cGMapJumpEditorTool4.r, value.LJ() * 1000);
                                    String str7 = str6;
                                    try {
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(file2.getAbsolutePath());
                                        sb3.append('/');
                                        sb3.append(str6);
                                        String strRelease3 = StringBuilderCache.release(sb3);
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("temp_");
                                        sb4.append(str6);
                                        strRelease2 = StringBuilderCache.release(sb4);
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append(file2.getAbsolutePath());
                                        sb5.append('/');
                                        sb5.append(strRelease2);
                                        MediaExtractor mediaExtractor = new MediaExtractor();
                                        mediaExtractor.setDataSource(strRelease3);
                                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                                        mediaMetadataRetriever.setDataSource(strRelease3);
                                        CGMapJumpEditorTool cGMapJumpEditorTool5 = cGMapJumpEditorTool3;
                                        int iLIZIZ = value.LIZIZ();
                                        cGMapJumpEditorTool5.getClass();
                                        Bitmap bitmapLJIIJJI = CGMapJumpEditorTool.LJIIJJI(mediaMetadataRetriever, mediaExtractor, iLIZIZ);
                                        CGMapJumpEditorTool cGMapJumpEditorTool6 = cGMapJumpEditorTool3;
                                        C961140b0f c961140b0fLIZ = value.LIZ();
                                        cGMapJumpEditorTool6.getClass();
                                        boolean zLJIJI = cGMapJumpEditorTool3.LJIJI(mediaExtractor, cGMapJumpEditorTool6.LJIILJJIL(mediaExtractor, mediaMetadataRetriever, bitmapLJIIJJI, CGMapJumpEditorTool.LJIJ(mediaExtractor, c961140b0fLIZ), value.LIZLLL() * 1000000, false), StringBuilderCache.release(sb5));
                                        String str8 = cGMapJumpEditorTool3.c;
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("processing video front cover cost: ");
                                        sb6.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                        C197347123a.LIZLLL(str8, StringBuilderCache.release(sb6));
                                        CGMapJumpEditorTool cGMapJumpEditorTool7 = cGMapJumpEditorTool3;
                                        QmiHandler.removeMessages2(cGMapJumpEditorTool7.s, cGMapJumpEditorTool7.r);
                                        if (!cGMapJumpEditorTool3.q && zLJIJI) {
                                            try {
                                                InterfaceC197421125w interfaceC197421125w5 = cGMapJumpEditorTool3.a.LIZ;
                                                if (interfaceC197421125w5 != null && (c124wLIZJ6 = C197349123c.LIZJ(interfaceC197421125w5)) != null) {
                                                    c124wLIZJ6.LJJLIIIJJIZ(value.LIZJ(), "success", true);
                                                }
                                                str7 = strRelease2;
                                            } catch (Exception e) {
                                                e = e;
                                                CatcherTrace.reportThrowable(e, "c.b.g.cl.h.CGMapJumpEditorTool$downloadAndShareVideo$taskId$1$onSuccessed$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                                String str9 = cGMapJumpEditorTool3.c;
                                                StringBuilder sb7 = StringBuilderCache.get();
                                                sb7.append("processing video front cover failed :");
                                                sb7.append(Log.getStackTraceString(e));
                                                C197347123a.LIZ(str9, StringBuilderCache.release(sb7));
                                                InterfaceC197421125w interfaceC197421125w6 = cGMapJumpEditorTool3.a.LIZ;
                                                if (interfaceC197421125w6 != null && (c124wLIZJ4 = C197349123c.LIZJ(interfaceC197421125w6)) != null) {
                                                    StringBuilder sb8 = StringBuilderCache.get();
                                                    sb8.append("catch exception : ");
                                                    sb8.append(e);
                                                    c124wLIZJ4.LJJLIIIJJIZ(value.LIZJ(), StringBuilderCache.release(sb8), false);
                                                }
                                                str7 = strRelease2;
                                                CGMapJumpEditorTool cGMapJumpEditorTool8 = cGMapJumpEditorTool3;
                                                String absolutePath2 = file2.getAbsolutePath();
                                                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                                                cGMapJumpEditorTool8.LJJI(context3, absolutePath2, str7);
                                            }
                                        } else {
                                            InterfaceC197421125w interfaceC197421125w7 = cGMapJumpEditorTool3.a.LIZ;
                                            if (interfaceC197421125w7 != null && (c124wLIZJ5 = C197349123c.LIZJ(interfaceC197421125w7)) != null) {
                                                StringBuilder sb9 = StringBuilderCache.get();
                                                sb9.append("isAbortProcessingVideo: ");
                                                sb9.append(cGMapJumpEditorTool3.q);
                                                sb9.append(", result ");
                                                sb9.append(zLJIJI);
                                                c124wLIZJ5.LJJLIIIJJIZ(value.LIZJ(), StringBuilderCache.release(sb9), false);
                                            }
                                        }
                                        mediaExtractor.release();
                                        mediaMetadataRetriever.release();
                                    } catch (Exception e2) {
                                        e = e2;
                                        strRelease2 = str7;
                                    }
                                    CGMapJumpEditorTool cGMapJumpEditorTool82 = cGMapJumpEditorTool3;
                                    String absolutePath22 = file2.getAbsolutePath();
                                    Intrinsics.checkNotNullExpressionValue(absolutePath22, "getAbsolutePath(...)");
                                    cGMapJumpEditorTool82.LJJI(context3, absolutePath22, str7);
                                }
                            });
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.CGMapJumpEditorTool$downloadAndShareVideo$taskId$1", "osuc3", "java/lang/Throwable", ProfileManager.VERSION);
                            DownloadProgressDialog downloadProgressDialog5 = this.a.j;
                            if (downloadProgressDialog5 != null) {
                                downloadProgressDialog5.dismiss();
                            }
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo entity, BaseException e) {
                        C197407125i c197407125iLIZ2;
                        C124W c124wLIZJ2;
                        Intrinsics.checkNotNullParameter(entity, "entity");
                        Intrinsics.checkNotNullParameter(e, "e");
                        super.onFailed(entity, e);
                        String str3 = this.a.c;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onFailed, ");
                        sb2.append(e);
                        C197347123a.LIZLLL(str3, StringBuilderCache.release(sb2));
                        InterfaceC197421125w interfaceC197421125w3 = this.a.a.LIZ;
                        if (interfaceC197421125w3 != null && (c124wLIZJ2 = C197349123c.LIZJ(interfaceC197421125w3)) != null) {
                            c124wLIZJ2.LJJLIIIJ(null, -1, C19718611yf.LIZ(e), false);
                        }
                        InterfaceC197421125w interfaceC197421125w4 = this.a.a.LIZ;
                        if (interfaceC197421125w4 != null && (c197407125iLIZ2 = C197348123b.LIZ(interfaceC197421125w4)) != null) {
                            c197407125iLIZ2.LJJJZ(null, -1, C19718611yf.LIZ(e), false);
                        }
                        DownloadProgressDialog downloadProgressDialog3 = this.a.j;
                        if (downloadProgressDialog3 != null) {
                            downloadProgressDialog3.dismiss();
                        }
                    }
                });
                int iDownload = downloadTaskWith.download();
                DownloadProgressDialog downloadProgressDialog3 = this.j;
                if (downloadProgressDialog3 != null) {
                    downloadProgressDialog3.setCloseViewClickListener(new ACListenerS4S0201000_6(iDownload, this, context, 4));
                    return;
                }
                return;
            }
            String str3 = this.c;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("url error: ");
            sb2.append(str);
            C197347123a.LIZ(str3, StringBuilderCache.release(sb2));
            return;
        }
        ToastUtil.LIZ(R.string.__res_0x7f1134f0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool$jumpToEditorPageWithRetry$2] */
    public final void LJIL(int i, Context context, final String str) throws JSONException {
        C197407125i c197407125iLIZ;
        C124W c124wLIZJ;
        if (i > 0 && this.k == null) {
            C197347123a.LIZLLL(this.c, "jumpToEditorPageWithRetry");
            UtilityKotlinExtentionsKt.LJI(1000L, false, false, new ALambdaS38S1201000_39(this, context, str, i, 0));
            return;
        }
        String str2 = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jumpToEditorPage videoPath: ");
        sb.append(str);
        C197347123a.LIZLLL(str2, StringBuilderCache.release(sb));
        if (this.k == null) {
            ToastUtil.LIZ(R.string.__res_0x7f1134f0);
            return;
        }
        Map<String, Object> mapLJIILL = LJIILL();
        mapLJIILL.put("url", str);
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null) {
            interfaceC197421125w.hide();
        }
        InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
        if (interfaceC197421125w2 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w2)) != null) {
            c124wLIZJ.LJJLIIIJILLIZJL(false);
        }
        InterfaceC197421125w interfaceC197421125w3 = this.a.LIZ;
        if (interfaceC197421125w3 != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w3)) != null) {
            c197407125iLIZ.LJJL(false);
        }
        HostProxy.getHostService().getCloudGameService().LLIL(context, mapLJIILL, new PublishListener() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool$jumpToEditorPageWithRetry$2
            @Override // com.bytedance.android.gamecp.host_api.cloudgame.PublishListener
            public void onFinish(int i2) {
                PublishListener.DefaultImpls.onFinish(this, i2);
                if (i2 == 0) {
                    C1478570oTE.LIZ().LIZIZ(new C12B7(str));
                    C1478570oTE.LIZ().LIZIZ(new C12B6(i2, false));
                }
            }
        }, new ALambdaS923S0100000_39(this, 387));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0160 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJI(android.media.MediaExtractor r23, X.C127Y r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool.LJIJI(android.media.MediaExtractor, X.127Y, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C127Y LJIILJJIL(android.media.MediaExtractor r25, android.media.MediaMetadataRetriever r26, android.graphics.Bitmap r27, int r28, long r29, boolean r31) throws java.lang.InterruptedException, android.view.Surface.OutOfResourcesException, java.io.IOException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool.LJIILJJIL(android.media.MediaExtractor, android.media.MediaMetadataRetriever, android.graphics.Bitmap, int, long, boolean):X.127Y");
    }
}
