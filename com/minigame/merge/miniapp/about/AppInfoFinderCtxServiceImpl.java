package com.minigame.merge.miniapp.about;

import X.C478980Ijd;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICertainCall;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.minigame.merge.appbase.service.AbsAppInfoFinderCtxService;
import com.bytedance.minigame.merge.appbase.service.IAppInfoFinderResult;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AboutModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AboutParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsAboutRequester;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AppInfoFinderCtxServiceImpl extends AbsAppInfoFinderCtxService {
    public C478980Ijd mAboutInfo;

    public AppInfoFinderCtxServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.AbsAppInfoFinderCtxService
    public void findAppInfo(String str, TTCode tTCode, final IAppInfoFinderResult iAppInfoFinderResult) {
        ComponentActivity componentActivity;
        if (getAppContext().getCurrentActivity() == null) {
            return;
        }
        if (getAppContext().getCurrentActivity() instanceof FragmentActivity) {
            componentActivity = (ComponentActivity) getAppContext().getCurrentActivity();
        } else {
            componentActivity = null;
        }
        C478980Ijd c478980Ijd = new C478980Ijd();
        this.mAboutInfo = c478980Ijd;
        String str2 = tTCode.code;
        c478980Ijd.LIZ = tTCode.i;
        c478980Ijd.LIZIZ = tTCode.v;
        AbsAboutRequester absAboutRequester = new AbsAboutRequester();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        Chain<NetResult<AboutModel>> chainRequestAbout = absAboutRequester.requestAbout(new AboutParams(str, str2));
        chainRequestAbout.runOnMain();
        chainRequestAbout.onLifecycleOnlyDestroy(componentActivity);
        chainRequestAbout.map((ICnCall<NetResult<AboutModel>, N>) new ICnCall<NetResult<AboutModel>, JSONObject>() { // from class: X.0Ijb
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final JSONObject call(NetResult<AboutModel> netResult, Flow flow) {
                AboutModel aboutModel = netResult.data;
                if (aboutModel == null) {
                    return null;
                }
                C478980Ijd c478980Ijd2 = this.LIZ.mAboutInfo;
                return new JSONObject(SafetyUtil.AESDecrypt(c478980Ijd2.LIZ, c478980Ijd2.LIZIZ, aboutModel.data));
            }
        }).certain((ICertainCall<N, N>) new ICertainCall<JSONObject, Object>() { // from class: X.0Ijc
            @Override // com.bytedance.bdp.appbase.chain.ICertainCall
            public final Object call(JSONObject jSONObject, Throwable th, Flow flow) {
                boolean z;
                JSONObject jSONObject2 = jSONObject;
                IAppInfoFinderResult iAppInfoFinderResult2 = iAppInfoFinderResult;
                if (jSONObject2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                iAppInfoFinderResult2.onResult(z, jSONObject2);
                return null;
            }
        }).start();
    }
}
