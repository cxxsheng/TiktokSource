package com.bytedance.xbridge.cn.gen;

import X.C0K6O;
import android.app.Activity;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelper;
import com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelperOpt;
import com.ss.android.ugc.aweme.bullet.transcode.PageType;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeBlackList$Video;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.aweme.bullet.transcode.ab.SearchNovelPreTranscodeThreshold;
import com.ss.android.ugc.aweme.bullet.transcode.ab.SearchVideoPreTranscodeThreshold;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.TranscodeType;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class xbridge3_Creator_search_preTranscode {
    public static IDLXBridgeMethod create() {
        return new C0K6O() { // from class: X.1Bkn
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C0K6R params = (C0K6R) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final String url = params.getUrl();
                String type = params.getType();
                Number expireTime = params.getExpireTime();
                final String mobParamsString = params.getMobParams();
                if (Intrinsics.areEqual(type, TranscodeType.VIDEO.getValue())) {
                    if (ABManager.getInstance().getIntValue(true, "video_pre_transcode_opt", 31744, 0) == 1) {
                        final long jLongValue = expireTime.longValue();
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(mobParamsString, "mobParamsString");
                        C2217821BkP c2217821BkP = VideoPreTranscodeHelper.LIZJ.get(url);
                        if (c2217821BkP == null || System.currentTimeMillis() - c2217821BkP.LJ >= c2217821BkP.LIZLLL) {
                            C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                            String str = PageType.VIDEO.getStr();
                            c2218291BlA.getClass();
                            C2218291BlA.LJII(url, str, mobParamsString);
                            Lazy lazy = SearchVideoPreTranscodeThreshold.LIZ;
                            if (RangesKt___RangesKt.random(new IntRange(1, 100), Random.Default) <= ((Number) SearchVideoPreTranscodeThreshold.LIZ.getValue()).intValue()) {
                                if (!C2218121Bkt.LIZLLL) {
                                    C2218121Bkt.LIZIZ.clear();
                                    C2218121Bkt.LIZJ.clear();
                                    FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1Bkv
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Looper.myQueue().addIdleHandler(C2218121Bkt.LJ);
                                        }
                                    });
                                    C2218121Bkt.LIZLLL = true;
                                }
                                C2218291BlA.LJJ(1, url, "transcode_process_total", true);
                                Task.callInBackground(new Callable() { // from class: X.1BkE
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() throws Throwable {
                                        FragmentActivity fragmentActivity;
                                        final String str2 = url;
                                        final long j = jLongValue;
                                        final String str3 = mobParamsString;
                                        Lazy lazy2 = TranscodeLog.LIZ;
                                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                        if (currentActivity instanceof FragmentActivity) {
                                            fragmentActivity = (FragmentActivity) currentActivity;
                                        } else {
                                            fragmentActivity = null;
                                        }
                                        TranscodeLog.LIZIZ(fragmentActivity, "开始进行预转码", new C19840112dA());
                                        Lazy lazy3 = TranscodeBlackList$Video.LIZ;
                                        if (str2 != null && TranscodeBlackList$Video.LIZJ().contains(str2)) {
                                            VideoPreTranscodeHelperOpt.LIZIZ(j, str2, str3);
                                        } else {
                                            final JSONObject jSONObject = new JSONObject();
                                            jSONObject.put("origin_url", str2);
                                            final long jCurrentTimeMillis = System.currentTimeMillis();
                                            String strLIZIZ = C2177391A3i.LIZIZ(str2);
                                            C2218291BlA.LIZ.getClass();
                                            C2218291BlA.LJJ(1, str2, "server_data_request", true);
                                            Single.fromObservable(SearchApi.LJIIIIZZ(0, strLIZIZ)).subscribeOn(Schedulers.io()).observeOn(Schedulers.newThread()).subscribe(new SingleObserver<C101Z>() { // from class: X.1BkC
                                                @Override // io.reactivex.SingleObserver
                                                public final void onSubscribe(Disposable d) {
                                                    Intrinsics.checkNotNullParameter(d, "d");
                                                }

                                                @Override // io.reactivex.SingleObserver
                                                public final void onError(Throwable e) throws JSONException {
                                                    Intrinsics.checkNotNullParameter(e, "e");
                                                    LIZ(0);
                                                    C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                                                    String str4 = str2;
                                                    c2218291BlA2.getClass();
                                                    C2218291BlA.LJJ(1, str4, "server_data_request", false);
                                                    VideoPreTranscodeHelperOpt.LIZIZ(j, str2, str3);
                                                }

                                                public final void LIZ(int i) throws JSONException {
                                                    jSONObject.put("result", i);
                                                    jSONObject.put("cost", System.currentTimeMillis() - jCurrentTimeMillis);
                                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("search_video_transcode_get_server_data_cost", jSONObject, "com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelperOpt", "com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelperOpt$getTranscodeDataFromServer$1", "mobResult", "(I)V", "0");
                                                }

                                                @Override // io.reactivex.SingleObserver
                                                public final void onSuccess(C101Z c101z) throws JSONException {
                                                    FragmentActivity fragmentActivity2;
                                                    C101Z t2 = c101z;
                                                    Intrinsics.checkNotNullParameter(t2, "t");
                                                    C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                                                    String str4 = str2;
                                                    c2218291BlA2.getClass();
                                                    C2218291BlA.LJJ(1, str4, "server_data_request", false);
                                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                                    String strLIZ = t2.LIZ();
                                                    if (strLIZ != null) {
                                                        String str5 = str2;
                                                        long j2 = j;
                                                        String str6 = str3;
                                                        JSONObject jSONObject2 = jSONObject;
                                                        long j3 = jCurrentTimeMillis;
                                                        if (strLIZ.length() == 0) {
                                                            LIZ(2);
                                                            VideoPreTranscodeHelperOpt.LIZIZ(j2, str5, str6);
                                                            return;
                                                        }
                                                        String strLIZ2 = C2177391A3i.LIZ(strLIZ);
                                                        jSONObject2.put("decrypt_cost", System.currentTimeMillis() - jCurrentTimeMillis2);
                                                        jSONObject2.put("request_cost", jCurrentTimeMillis2 - j3);
                                                        LIZ(1);
                                                        String strLIZIZ2 = t2.LIZIZ();
                                                        String str7 = "detail";
                                                        if (strLIZIZ2 == null) {
                                                            strLIZIZ2 = "detail";
                                                        }
                                                        VideoPreTranscodeHelper.LIZJ.put(str5, new C2217821BkP(strLIZ2, "", j2, System.currentTimeMillis(), true, strLIZIZ2));
                                                        Lazy lazy4 = TranscodeLog.LIZ;
                                                        Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                                                        if (currentActivity2 instanceof FragmentActivity) {
                                                            fragmentActivity2 = (FragmentActivity) currentActivity2;
                                                        } else {
                                                            fragmentActivity2 = null;
                                                        }
                                                        TranscodeLog.LIZIZ(fragmentActivity2, "预转码链路中从服务端取得数据", new C19840112dA());
                                                        C2218291BlA.LJJIFFI(1, 1, str5);
                                                        String strLIZIZ3 = t2.LIZIZ();
                                                        if (strLIZIZ3 != null) {
                                                            str7 = strLIZIZ3;
                                                        }
                                                        C2218291BlA.LJJIII(1, str5, str7);
                                                        C2218291BlA.LJJ(1, str5, "transcode_process_total", false);
                                                        C2218291BlA.LJIJ(1, str5);
                                                        C2218291BlA.LJIIZILJ(1, str5);
                                                        C2218291BlA.LJJI(1, str5);
                                                        return;
                                                    }
                                                    VideoPreTranscodeHelperOpt.LIZIZ(j, str2, str3);
                                                }
                                            });
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                            } else {
                                C2218291BlA.LJIJJ(1, 100015, url, "预转码时，控制预转码开关生成的随机数高于阈值，不执行预转码");
                            }
                        }
                    } else {
                        VideoPreTranscodeHelper.LIZ.LIZIZ(expireTime.longValue(), url, mobParamsString);
                    }
                } else if (Intrinsics.areEqual(type, TranscodeType.NOVEL.getValue()) && ABManager.getInstance().getIntValue(true, "novel_pre_transcode", 31744, 0) == 1) {
                    long jLongValue2 = expireTime.longValue();
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(mobParamsString, "mobParamsString");
                    C2217811BkO c2217811BkO = C2217751BkI.LIZ.get(url);
                    if (c2217811BkO == null || System.currentTimeMillis() - c2217811BkO.LIZJ >= c2217811BkO.LIZIZ) {
                        C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                        String str2 = PageType.NOVEL.getStr();
                        c2218291BlA2.getClass();
                        C2218291BlA.LJII(url, str2, mobParamsString);
                        Lazy lazy2 = SearchNovelPreTranscodeThreshold.LIZ;
                        if (RangesKt___RangesKt.random(new IntRange(1, 100), Random.Default) <= ((Number) SearchNovelPreTranscodeThreshold.LIZ.getValue()).intValue()) {
                            if (!C2218121Bkt.LIZLLL) {
                                C2218121Bkt.LIZIZ.clear();
                                C2218121Bkt.LIZJ.clear();
                                FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1Bkv
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Looper.myQueue().addIdleHandler(C2218121Bkt.LJ);
                                    }
                                });
                                C2218121Bkt.LIZLLL = true;
                            }
                            C2218291BlA.LJJ(1, url, "transcode_process_total", true);
                            C2218121Bkt.LIZIZ.add(new RunnableC2217791BkM(url, jLongValue2, mobParamsString));
                        } else {
                            C2218291BlA.LJIJJ(1, 100015, url, "预转码时，控制预转码开关生成的随机数高于阈值，不执行预转码");
                        }
                    }
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0K6P.class));
                ((C0K6P) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
