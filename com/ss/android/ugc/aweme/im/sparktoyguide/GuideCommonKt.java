package com.ss.android.ugc.aweme.im.sparktoyguide;

import O.O;
import X.C15LP;
import X.C1750190vXK;
import X.C1754270vdu;
import X.C1754620veT;
import X.C269890AbA;
import X.C555440Ljf;
import Y.AConsumerS129S0100000_42;
import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.api.GuideMayaApi;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class GuideCommonKt {
    public static final JSONObject LIZ(String str) {
        String queryParameter;
        if (str != null && (queryParameter = Uri.parse(str).getQueryParameter(MiPushMessage.KEY_EXTRA)) != null) {
            try {
                return new JSONObject(Uri.decode(queryParameter));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sparktoyguide.GuideCommonKt", "gex", "org/json/JSONException", ProfileManager.VERSION);
                IMLog2.LIZLLL(IMModuleTag.GuideMaya, O.C("parse extra( ", queryParameter, " ) failed"), e);
            }
        }
        return null;
    }

    public static final void LIZLLL(SimpleDraweeView simpleDraweeView, String str) {
        if (simpleDraweeView == null || str == null) {
            return;
        }
        C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LIZLLL = str;
        frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
        c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
        frescoLoadParams2.LJIJJ = true;
        ImFrescoHelper.loadFresco(frescoLoadParams2);
        simpleDraweeView.setVisibility(0);
    }

    public static final void LJ(C15LP guideMayaData, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(guideMayaData, "guideMayaData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strLJFF = guideMayaData.LJFF();
        String str = "";
        if (strLJFF == null) {
            strLJFF = "";
        }
        String strLJII = guideMayaData.LJII();
        if (strLJII != null) {
            str = strLJII;
        }
        C269890AbA c269890AbA = new C269890AbA("finish", strLJFF, str);
        GuideMayaApi.LIZ.getClass();
        GuideMayaApi.Companion.LIZIZ.getValue().uploadTask(c269890AbA).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.im.sparktoyguide.GuideCommonKt$requestForTaskStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                BaseResponse baseResponse2 = baseResponse;
                if (baseResponse2.status_code == 0) {
                    IMLog2.LJIIJ(IMModuleTag.GuideMaya, "show reward popup", null);
                    callback.invoke(Boolean.TRUE);
                } else {
                    IMModuleTag iMModuleTag = IMModuleTag.GuideMaya;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("show reward popup fail, status message: ");
                    sb.append(baseResponse2.status_msg);
                    sb.append('}');
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    callback.invoke(Boolean.FALSE);
                }
                return Unit.INSTANCE;
            }
        }, 63), new AConsumerS129S0100000_42((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sparktoyguide.GuideCommonKt$requestForTaskStatus$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                IMModuleTag iMModuleTag = IMModuleTag.GuideMaya;
                Intrinsics.checkNotNull(th2);
                IMLog2.LIZLLL(iMModuleTag, "show reward popup fail with exception", th2);
                callback.invoke(Boolean.FALSE);
                return Unit.INSTANCE;
            }
        }, 63));
    }

    public static final String LIZIZ(String source, String str, boolean z) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(source, "source");
        String curUserId = AccountProxyService.userService().getCurUserId();
        String str2 = "";
        if (curUserId == null) {
            curUserId = "";
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(source);
            sb.append('_');
            sb.append(curUserId);
            return StringBuilderCache.release(sb);
        }
        if (str != null && (queryParameter = Uri.parse(str).getQueryParameter("uid")) != null) {
            str2 = queryParameter;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(source);
        sb2.append('_');
        sb2.append(C1754620veT.LIZJ(str2));
        return StringBuilderCache.release(sb2);
    }

    public static final boolean LIZJ(String str, String str2, Map settingsBody, boolean z) {
        String strOptString;
        Intrinsics.checkNotNullParameter(settingsBody, "settingsBody");
        if (str == null) {
            IMLog2.LJIIJ(IMModuleTag.GuideMaya, "source is null, return", null);
            return false;
        }
        if (str2 == null) {
            IMLog2.LJIIJ(IMModuleTag.GuideMaya, "landingScheme is null, return", null);
            return false;
        }
        String strLIZIZ = LIZIZ(str, str2, z);
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().getSparkToyGuide(strLIZIZ)) {
            IMLog2.LJIIJ(IMModuleTag.GuideMaya, "getSparkToyGuide is false, return", null);
            return false;
        }
        Map map = (Map) settingsBody.get(str);
        if (map != null) {
            if (Intrinsics.areEqual(map.get("force_show"), Boolean.TRUE)) {
                IMLog2.LJIIJ(IMModuleTag.GuideMaya, "target is force_show, show", null);
                return true;
            }
            JSONObject jSONObjectLIZ = LIZ(str2);
            if (jSONObjectLIZ != null) {
                strOptString = jSONObjectLIZ.optString("hit_landing_rule", "");
            } else {
                strOptString = null;
            }
            if (Intrinsics.areEqual(strOptString, ProfileManager.VERSION)) {
                IMLog2.LJIIJ(IMModuleTag.GuideMaya, "getHitLandingRule is null, return", null);
                return true;
            }
            IMLog2.LJIIJ(IMModuleTag.GuideMaya, "guideCanShow return false", null);
            return false;
        }
        IMLog2.LJIIJ(IMModuleTag.GuideMaya, "target is null, return", null);
        return false;
    }
}
