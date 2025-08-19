package com.ss.android.ugc.aweme.commercialize.feed.mannor.componentutils;

import X.C146D;
import X.C1567500qmf;
import X.C1569150qpK;
import X.C1572560qup;
import X.C19818112Zc;
import X.C21403418ij;
import X.C21615119bm;
import X.C415601cl;
import X.C951690alQ;
import X.InterfaceC1564960qiZ;
import X.InterfaceC1565110qio;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.MannorSlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS13S0600000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class NewConvertAreaUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C146D dataProvider, String failReason) {
        AwemeRawAd awemeRawAdLIZIZ;
        String aid;
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        HashMap map = new HashMap();
        Aweme aweme = dataProvider.getAweme();
        if (aweme != null && (aid = aweme.getAid()) != null) {
            C21403418ij.LIZIZ(aid, map);
        }
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme aweme2 = dataProvider.getAweme();
        if (aweme2 != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow_fail", null);
        c19818112ZcLJ.LIZLLL("button", "refer");
        c19818112ZcLJ.LIZJ("button_lynx", "sub_refer");
        c19818112ZcLJ.LIZJ(failReason, "fail_reason");
        c19818112ZcLJ.LIZJ(Boolean.valueOf(MannorSlideBackExperiment.LIZ(dataProvider)), "is_scroll_back");
        c19818112ZcLJ.LIZJ(Boolean.valueOf(AdComponentDirectShowExperiment.LIZ(dataProvider, true)), "is_direct_show");
        c19818112ZcLJ.LIZJ(Boolean.TRUE, "is_mannor");
        c19818112ZcLJ.LIZ(map);
        c19818112ZcLJ.LJIIIZ();
    }

    @JvmStatic
    public static final void LIZ(C146D dataProvider, JSONObject params, InterfaceC1565110qio iReturn) {
        Context context;
        Object objCreateFailure;
        Long adId;
        ViewModelProvider viewModelProviderLIZ;
        C1572560qup c1572560qup;
        QArchLiveData<Object> qArchLiveData;
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Aweme aweme = dataProvider.getAweme();
        View rootView = dataProvider.getRootView();
        if (rootView != null) {
            context = rootView.getContext();
        } else {
            context = null;
        }
        Fragment fragment = dataProvider.getFragment();
        C21615119bm c21615119bmLIZLLL = dataProvider.LIZLLL();
        InterfaceC1564960qiZ interfaceC1564960qiZLJ = dataProvider.LJ();
        try {
            objCreateFailure = (C1569150qpK) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), C1569150qpK.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.man1.com70.new58", "obutcl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C1569150qpK c1569150qpK = (C1569150qpK) objCreateFailure;
        if (c1569150qpK == null) {
            iReturn.onFailed(0, "cannot decode the params:" + params + " to LynxButtonModel");
            return;
        }
        if (aweme != null && context != null) {
            try {
                String strLIZ = c1569150qpK.LIZ();
                if (strLIZ == null) {
                    strLIZ = "{}";
                }
                JSONObject jSONObject = new JSONObject(strLIZ);
                jSONObject.put("is_annie", true);
                jSONObject.put("is_from_component", 1);
                c1569150qpK.LJIIIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.f.man1.com70.new58", "obutcl", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NewConvertAreaUtils id=");
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                adId = awemeRawAdLIZIZ.getAdId();
            } else {
                adId = null;
            }
            sb.append(adId);
            sb.append(", label=click, params=");
            sb.append(params);
            AdALogHelper.LJIIIIZZ("Spider_Mannor_SDK_Info", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(c1569150qpK.LIZIZ(), "action") && C1567500qmf.LIZ(AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                if (fragment != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null && (c1572560qup = (C1572560qup) viewModelProviderLIZ.get(C1572560qup.class)) != null && (qArchLiveData = c1572560qup.a) != null) {
                    qArchLiveData.postValue(null);
                }
                AdLynxCardManager.LIZ.getClass();
                AdLynxCardManager.LJIIIZ(c1569150qpK, aweme, context);
                return;
            }
            if (c21615119bmLIZLLL != null && interfaceC1564960qiZLJ != null) {
                C415601cl.LIZ(new ALambdaS13S0600000_31(aweme, c1569150qpK, dataProvider, context, c21615119bmLIZLLL, interfaceC1564960qiZLJ, 2));
                return;
            } else {
                iReturn.onFailed(0, "adViewController or adOpenCallback is null");
                return;
            }
        }
        iReturn.onFailed(0, "aweme or context is null");
    }
}
