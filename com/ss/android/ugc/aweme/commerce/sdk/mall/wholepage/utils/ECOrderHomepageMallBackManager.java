package com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.utils;

import X.C199100iw;
import X.C594800NEl;
import X.C954403hT;
import Y.ACallableS401S0100000_14;
import android.app.Activity;
import android.util.TypedValue;
import androidx.activity.result.ActivityResultCaller;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.shopping.api.mall.IECNativeHomeContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.ECMallBackRefreshConfig;
import com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.IMallActionRecordMessageHandler;
import com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.MallActionRecordScene;
import com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.ShoppingMallWholePageFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.utils.BackRefreshRecorder;
import com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.utils.ECOrderHomepageMallBackManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECOrderHomepageMallBackManager {
    public final Activity LIZ;
    public long LIZIZ;
    public IDuxToastOperation LIZJ;
    public final Map<String, Map<String, Object>> LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public int LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public final ECOrderHomepageMallBackManager$pitayaMessageHandler$1 LJIIJ;

    public final void LIZIZ() {
        if (!C199100iw.LIZ()) {
            return;
        }
        Iterator it = ((LinkedHashMap) this.LIZLLL).entrySet().iterator();
        while (it.hasNext()) {
            ((Map) ((Map.Entry) it.next()).getValue()).clear();
        }
    }

    public final void LIZ(Object obj) {
        if (!C199100iw.LIZ() || "ecom_refresh_type".length() == 0) {
            return;
        }
        Iterator it = ((LinkedHashMap) this.LIZLLL).entrySet().iterator();
        while (it.hasNext()) {
            ((Map) ((Map.Entry) it.next()).getValue()).put("ecom_refresh_type", obj);
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.utils.ECOrderHomepageMallBackManager$pitayaMessageHandler$1] */
    public ECOrderHomepageMallBackManager(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("homepage", new LinkedHashMap());
        this.LIZLLL = linkedHashMap;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(587));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(588));
        this.LJIIIIZZ = 1;
        this.LJIIJ = new IMallActionRecordMessageHandler() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.utils.ECOrderHomepageMallBackManager$pitayaMessageHandler$1
            public final MallActionRecordScene scene = MallActionRecordScene.ORDER_HOMEPAGE_BACK_REFRESH;

            @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.IMallActionRecordMessageHandler
            public MallActionRecordScene getScene() {
                return this.scene;
            }

            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) {
                Intrinsics.checkNotNullParameter(message, "message");
                int iOptInt = message.optInt("back_refresh", -1);
                if (iOptInt != 0) {
                    if (iOptInt == 1) {
                        ECOrderHomepageMallBackManager eCOrderHomepageMallBackManager = this.this$0;
                        eCOrderHomepageMallBackManager.LJII = true;
                        eCOrderHomepageMallBackManager.LJIIIZ = 1;
                    }
                } else {
                    this.this$0.LJIIIZ = 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ECOrderHomepageMallBackManager pitayaMessageHandler onMessage, message = ");
                sb.append(message);
                C594800NEl.LIZJ(StringBuilderCache.release(sb));
                return message;
            }
        };
    }

    public final void LIZJ(final String str) {
        final boolean z;
        boolean z2 = false;
        if (!Intrinsics.areEqual(str, "back") && !Intrinsics.areEqual(str, "back_direct")) {
            z = false;
        } else {
            z = true;
            Lazy lazy = BackRefreshRecorder.LIZ;
            if (this.LJI > 0) {
                z2 = true;
            }
            boolean z3 = this.LJII;
            if (BackRefreshRecorder.LIZ()) {
                BackRefreshRecorder.BackRefreshRecordModel backRefreshRecordModelLIZIZ = BackRefreshRecorder.LIZIZ();
                backRefreshRecordModelLIZIZ.setTotalExitCount(backRefreshRecordModelLIZIZ.getTotalExitCount() + 1);
                if (z2) {
                    if (z3) {
                        backRefreshRecordModelLIZIZ.setValidRetainCount(backRefreshRecordModelLIZIZ.getValidRetainCount() + 1);
                    } else {
                        backRefreshRecordModelLIZIZ.setInvalidRetainCount(backRefreshRecordModelLIZIZ.getInvalidRetainCount() + 1);
                    }
                }
                Single.fromCallable(new ACallableS401S0100000_14(backRefreshRecordModelLIZIZ, 12)).subscribeOn(Schedulers.io()).subscribe();
            }
        }
        ECHybrid.INSTANCE.getClass();
        ECHybrid.LIZIZ().submit(new Runnable() { // from class: X.0NFO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                ECOrderHomepageMallBackManager eCOrderHomepageMallBackManager = this.a;
                boolean z4 = z;
                String str2 = str;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("result", str2);
                    jSONObject.putOpt("page_name", "order_homepage");
                    jSONObject.putOpt("EVENT_ORIGIN_FEATURE", "TEMAI");
                    jSONObject.putOpt("type", "back_button");
                    int i2 = 1;
                    if (HostSetupWatcher.INSTANCE.isHostSetup()) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject.putOpt("pitaya_is_ready", Integer.valueOf(i));
                    if (z4) {
                        if (eCOrderHomepageMallBackManager.LJI == 0) {
                            i2 = 0;
                        } else if (eCOrderHomepageMallBackManager.LJII) {
                            i2 = 2;
                        }
                        jSONObject.putOpt("retention_validity", Integer.valueOf(i2));
                    }
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ecom_mall_user_back", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.utils.ECOrderHomepageMallBackManager", "com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.utils.ECOrderHomepageMallBackManager$reportECMallUserBack$1", "run", "()V", "0");
                    C594800NEl.LIZJ("ECOrderHomepageMallBackManager reportECMallUserBack, message=" + jSONObject + ", backRefreshCount=" + eCOrderHomepageMallBackManager.LJI + ", hasValidBackRefresh=" + eCOrderHomepageMallBackManager.LJII + ", pitayaSignalFuncEnable=" + eCOrderHomepageMallBackManager.LJIIIIZZ + ", pitayaSignalBackRefresh=" + eCOrderHomepageMallBackManager.LJIIIZ);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.wholepage.ut.ECOrderHomepageMallBackManager$reportECMallUserBack$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }

    public final void LIZLLL(ShoppingMallWholePageFragment shoppingMallWholePageFragment) {
        IECNativeHomeContainer iECNativeHomeContainer;
        IECNativeHomeContainer iECNativeHomeContainer2;
        try {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Activity activity = this.LIZ;
            this.LIZJ = duxToastV2.LJFF(activity, new DuxToastContent.DuxToastTextContent(activity.getText(R.string.__res_0x7f11566e).toString()), new C954403hT(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), new DuxToastCenterLocation(0, 0), Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, false, true, false);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.wholepage.ut.ECOrderHomepageMallBackManager", "retainUser", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        boolean backTopAnimateOpt = ((ECMallBackRefreshConfig) this.LJ.getValue()).getBackTopAnimateOpt();
        ActivityResultCaller activityResultCaller = shoppingMallWholePageFragment.f9111O;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer2 = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer2.LJJIIJZLJL(backTopAnimateOpt);
        }
        LIZ(10001);
        Map<String, ? extends Object> reportExtraParams = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("refresh_source", "back_signal"));
        ALambdaS898S0100000_14 aLambdaS898S0100000_14 = new ALambdaS898S0100000_14(this, 571);
        Intrinsics.checkNotNullParameter(reportExtraParams, "reportExtraParams");
        ActivityResultCaller activityResultCaller2 = shoppingMallWholePageFragment.f9111O;
        if ((activityResultCaller2 instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller2) != null) {
            iECNativeHomeContainer.uk(reportExtraParams, true, true, false, false, aLambdaS898S0100000_14);
        }
        this.LJI++;
        this.LJIIIZ = 0;
        if (BackRefreshRecorder.LIZ()) {
            BackRefreshRecorder.BackRefreshRecordModel backRefreshRecordModelLIZIZ = BackRefreshRecorder.LIZIZ();
            if (backRefreshRecordModelLIZIZ.getFirstBackRefreshTime() == 0) {
                backRefreshRecordModelLIZIZ.setFirstBackRefreshTime(System.currentTimeMillis());
            }
        }
        LIZJ("refresh");
    }
}
