package com.ss.android.ugc.aweme.profile.model;

import X.C0G80;
import X.C888750Yn0;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.profile.api.SelectCityApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class SelelctCityModel extends C0G80<CityListBean> {
    public static final SelectCityApi S_API = (SelectCityApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(SelectCityApi.class);
    public static final /* synthetic */ int a = 0;
    public ArrayList<String> indexs = new ArrayList<>();

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<String> LJIILL() {
        T t2 = this.mData;
        if (t2 != 0 && ((CityListBean) t2).data != null && !((CityListBean) t2).data.isEmpty()) {
            if (this.indexs.size() == 0) {
                this.indexs.add(0, AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f11633a));
                Iterator<CityBean> it = ((CityListBean) this.mData).data.iterator();
                while (it.hasNext()) {
                    this.indexs.add(it.next().name);
                }
            }
            return this.indexs;
        }
        return null;
    }

    public static /* synthetic */ void LJIIJJI(boolean z) {
        int i;
        try {
            SelectCityApi selectCityApi = S_API;
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            selectCityApi.hideLocation(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.mo.sel23", "lam17loc9", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        S_API.queryCityList().continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<String> LJIILIIL(int i) {
        if (i == 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f11b50c));
            return arrayList;
        }
        T t2 = this.mData;
        if (t2 != 0 && ((CityListBean) t2).data != null && !((CityListBean) t2).data.isEmpty()) {
            int i2 = i - 1;
            if (((CityListBean) this.mData).data.get(i2) != null) {
                return ((CityListBean) this.mData).data.get(i2).cities;
            }
        }
        return null;
    }
}
