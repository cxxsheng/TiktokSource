package com.minigame.merge.miniapp.business.ui;

import X.C0JI0;
import X.C0JI2;
import X.C0JI5;
import X.C0JI6;
import X.C473260IaP;
import X.C496360JRv;
import Y.ACListenerS24S0200000_11;
import Y.ACListenerS42S0100000_4;
import android.app.Activity;
import android.app.Application;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.ActivityEnterViewService;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.ResultCallback;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.minigame.merge.miniapp.business.ui.ActivityEnterViewServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ActivityEnterViewServiceImpl extends ActivityEnterViewService {
    public static final C0JI6 Companion = new Object() { // from class: X.0JI6
    };
    public boolean isRequesting;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityEnterViewServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZIZ(C0JI0 c0ji0) {
        FrameLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = c0ji0.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            getAppContext().getApplicationContext();
            layoutParams.bottomMargin = (int) C496360JRv.LIZIZ(70.0f);
            layoutParams.gravity = 81;
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ui.ActivityEnterViewService
    public void hideActivityEnterView(ResultCallback resultCallback) {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        C0JI0 c0ji0;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            viewGroup = (ViewGroup) currentActivity.findViewById(R.id.q12);
        } else {
            viewGroup = null;
        }
        if (viewGroup instanceof ViewGroup) {
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    if (viewGroup != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                    }
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C0JI0) && (c0ji0 = (C0JI0) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                        QmiHandler.removeCallbacks2(C0JI0.b, c0ji0.a);
                        c0ji0.setVisibility(8);
                        if (resultCallback != null) {
                            resultCallback.onSucceed();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0JI4] */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ui.ActivityEnterViewService
    public void showActivityEnterView(final ResultCallback resultCallback) {
        ViewGroup viewGroup;
        int childCount;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            viewGroup = (ViewGroup) currentActivity.findViewById(R.id.q12);
        } else {
            viewGroup = null;
        }
        if (!(viewGroup instanceof ViewGroup)) {
            viewGroup = null;
        }
        boolean z = false;
        if (viewGroup != null) {
            childCount = viewGroup.getChildCount();
        } else {
            childCount = 0;
        }
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            if (viewGroup != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C0JI0) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0) {
                    z = true;
                }
            } else {
                i++;
            }
        }
        if (z) {
            if (resultCallback != null) {
                resultCallback.onFailed(-1, "previous request not finis");
            }
        } else {
            if (this.isRequesting) {
                if (resultCallback != null) {
                    resultCallback.onFailed(-1, "previous request not finis");
                    return;
                }
                return;
            }
            this.isRequesting = true;
            final Application context = getAppContext().getApplicationContext();
            final IAppInfo appInfo = getAppContext().getAppInfo();
            final ?? r1 = new C0JI5() { // from class: X.0JI4
                @Override // X.C0JI5
                public final void LIZ(C0JI2 c0ji2) {
                    ActivityEnterViewServiceImpl activityEnterViewServiceImpl = this.LIZ;
                    activityEnterViewServiceImpl.isRequesting = false;
                    BdpPool.runOnMain(new ALambdaS285S0300000_11(c0ji2, resultCallback, activityEnterViewServiceImpl, 27));
                }
            };
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(appInfo, "appInfo");
            BdpPool.execute(new Runnable() { // from class: X.0JHz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String deviceId = HostAppInfoUtil.getHostInfo().getDeviceId(appInfo.getAppId());
                    String appId = HostAppInfoUtil.getHostInfo().getAppId();
                    C483410Iqm.LIZ().getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("https://i.snssdk.com/ttgame/mgplatform/activity/");
                    sb.append("act_ad_config?app_id=");
                    sb.append(appInfo.getAppId());
                    sb.append("&device_platform=android&aid=");
                    sb.append(appId);
                    sb.append("&debug_id=123456&device_id=");
                    sb.append(deviceId);
                    BdpNetResponse bdpNetResponseLIZ = C0JI1.LIZ(context, StringBuilderCache.release(sb));
                    if (bdpNetResponseLIZ.isSuccessful()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("get launch config success ");
                        sb2.append(bdpNetResponseLIZ.getCode());
                        BdpLogger.i("ShareLaunchConfigHelper", StringBuilderCache.release(sb2));
                        JSONObject jSONObject = new JSONObject(bdpNetResponseLIZ.stringBody());
                        int iOptInt = jSONObject.optInt("status_code");
                        String strOptString = jSONObject.optString("message");
                        if (iOptInt != 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("get launch config fail ");
                            sb3.append(iOptInt);
                            sb3.append("   message: ");
                            sb3.append(strOptString);
                            BdpLogger.i("ShareLaunchConfigHelper", StringBuilderCache.release(sb3));
                            r1.LIZ(null);
                            return;
                        }
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        if (jSONObjectOptJSONObject == null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("get launch config fail ");
                            sb4.append(iOptInt);
                            sb4.append("   message: ");
                            sb4.append(strOptString);
                            BdpLogger.i("ShareLaunchConfigHelper", StringBuilderCache.release(sb4));
                            r1.LIZ(null);
                            return;
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("get getAdEnterConfig  successful!  ");
                        sb5.append(jSONObjectOptJSONObject);
                        BdpLogger.i("ShareLaunchConfigHelper", StringBuilderCache.release(sb5));
                        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("open");
                        String jumpUrl = jSONObjectOptJSONObject.optString("jump_url");
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("url_type");
                        int iOptInt3 = jSONObjectOptJSONObject.optInt("show_second");
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("pic_url");
                        ArrayList arrayList = new ArrayList();
                        if (jSONArrayOptJSONArray != null) {
                            int length = jSONArrayOptJSONArray.length();
                            for (int i2 = 0; i2 < length; i2++) {
                                String strOptString2 = jSONArrayOptJSONArray.optString(i2);
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "arrayUrl.optString(i)");
                                arrayList.add(strOptString2);
                            }
                        }
                        C0JI5 c0ji5 = r1;
                        Intrinsics.checkNotNullExpressionValue(jumpUrl, "jumpUrl");
                        c0ji5.LIZ(new C0JI2(iOptInt2, 0, iOptInt3, jumpUrl, arrayList, zOptBoolean));
                        return;
                    }
                    C0JI5 c0ji52 = r1;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("request fail , ");
                    sb6.append(bdpNetResponseLIZ.getMessage());
                    StringBuilderCache.release(sb6);
                    c0ji52.LIZ(null);
                }
            });
        }
    }

    public final void LIZ(C0JI2 c0ji2) {
        String targetId;
        String str;
        SchemaInfo schemaInfoBuild = new SchemaInfo.Builder(c0ji2.LIZIZ).build();
        if (c0ji2.LIZJ == 1) {
            targetId = c0ji2.LIZIZ;
        } else if (schemaInfoBuild == null || (targetId = schemaInfoBuild.getAppId()) == null) {
            targetId = "";
        }
        if (c0ji2.LIZJ == 1) {
            str = "h5";
        } else {
            str = "micro_program";
        }
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            schemeInfo.isGame();
        }
        String appId = appContext.getAppInfo().getAppId();
        String appName = appContext.getAppInfo().getAppName();
        C473260IaP c473260IaP = new C473260IaP("mp_cp_ads_show", appContext, schemaInfoBuild, null);
        c473260IaP.LIZ.kv("_param_for_special", "micro_game");
        c473260IaP.LIZ.kv("mp_id", appId);
        c473260IaP.LIZ.kv("mp_name", appName);
        c473260IaP.LIZ.kv("target_id", targetId);
        c473260IaP.LIZ.kv("target_type", str);
        c473260IaP.LIZ();
    }

    public final void showView(C0JI2 c0ji2, ResultCallback resultCallback) {
        List<String> list;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        C0JI0 c0ji0;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (c0ji2.LIZ) {
            String str = c0ji2.LIZIZ;
            if (str != null && str.length() != 0 && currentActivity != null && (list = c0ji2.LJ) != null && !list.isEmpty() && c0ji2.LIZJ != 3) {
                ACListenerS24S0200000_11 aCListenerS24S0200000_11 = new ACListenerS24S0200000_11(c0ji2, this, 2);
                ACListenerS42S0100000_4 aCListenerS42S0100000_4 = new ACListenerS42S0100000_4(this, 125);
                View viewFindViewById = currentActivity.findViewById(R.id.q12);
                if (viewFindViewById instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewFindViewById;
                    if (viewGroup != null) {
                        int childCount = viewGroup.getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            if (viewGroup != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                            }
                            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C0JI0) && (c0ji0 = (C0JI0) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                                LIZIZ(c0ji0);
                                c0ji0.LIZ(c0ji2, aCListenerS24S0200000_11, aCListenerS42S0100000_4);
                                if (resultCallback != null) {
                                    resultCallback.onSucceed();
                                }
                                LIZ(c0ji2);
                                return;
                            }
                        }
                    }
                } else {
                    viewGroup = null;
                }
                C0JI0 c0ji02 = new C0JI0(currentActivity);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0ji02, new ViewGroup.LayoutParams(-2, -2));
                if (viewGroup != null) {
                    viewGroup.addView(c0ji02);
                }
                LIZIZ(c0ji02);
                c0ji02.LIZ(c0ji2, aCListenerS24S0200000_11, aCListenerS42S0100000_4);
                if (resultCallback != null) {
                    resultCallback.onSucceed();
                }
                LIZ(c0ji2);
                return;
            }
        }
        if (resultCallback != null) {
            resultCallback.onFailed(-2, "response error");
        }
    }
}
