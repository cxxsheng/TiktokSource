package com.tt.miniapp.about;

import X.C476940IgL;
import X.C476950IgM;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.netapi.apt.commonBasic.service.AbsAboutRequester;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes4.dex */
public class AboutService extends ContextService<BdpAppContext> {
    public AboutInfo aboutInfo;

    public interface OnAboutInfoGetListener {
        void onFail();

        void onSuccess(AboutInfo aboutInfo);
    }

    public AboutService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public void getAboutInfoDirectly(Context context, String str, OnAboutInfoGetListener onAboutInfoGetListener) {
        AboutInfo aboutInfo = this.aboutInfo;
        if (aboutInfo == null) {
            initAboutInfo(context, str, onAboutInfoGetListener);
        } else {
            onAboutInfoGetListener.onSuccess(aboutInfo);
        }
    }

    private void initAboutInfo(Context context, String str, final OnAboutInfoGetListener onAboutInfoGetListener) {
        final TTCode code = TTCodeHolder.getCode(context);
        new AbsAboutRequester().LIZ(new C476950IgM(str, code.code)).map((ICnCall<NetResult<C476940IgL>, N>) new ICnCall<NetResult<C476940IgL>, AboutInfo>() { // from class: com.tt.miniapp.about.AboutService.4
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public AboutInfo call(NetResult<C476940IgL> netResult, Flow flow) {
                C476940IgL c476940IgL = netResult.data;
                if (c476940IgL == null) {
                    onAboutInfoGetListener.onFail();
                    return null;
                }
                AboutService.this.aboutInfo = AboutInfo.parse(code, c476940IgL.LIZ);
                AboutInfo aboutInfo = AboutService.this.aboutInfo;
                if (aboutInfo == null) {
                    onAboutInfoGetListener.onFail();
                    return null;
                }
                onAboutInfoGetListener.onSuccess(aboutInfo);
                return null;
            }
        }).start();
    }

    public void getAndShowAboutInfo(Context context, String str, IAboutView iAboutView, LifecycleOwner lifecycleOwner, Boolean bool) {
        AboutInfo aboutInfo = this.aboutInfo;
        if (aboutInfo == null) {
            initAboutInfo(context, str, iAboutView, lifecycleOwner, bool.booleanValue());
        } else {
            iAboutView.showTargetView(aboutInfo);
        }
    }

    public void initAboutInfo(final Context context, String str, final IAboutView iAboutView, LifecycleOwner lifecycleOwner, final boolean z) {
        final TTCode code = TTCodeHolder.getCode(context);
        Chain<N> map = new AbsAboutRequester().LIZ(new C476950IgM(str, code.code)).map((ICnCall<NetResult<C476940IgL>, N>) new ICnCall<NetResult<C476940IgL>, AboutInfo>() { // from class: com.tt.miniapp.about.AboutService.3
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public AboutInfo call(NetResult<C476940IgL> netResult, Flow flow) throws CancelEvent {
                C476940IgL c476940IgL = netResult.data;
                if (c476940IgL != null) {
                    AboutService.this.aboutInfo = AboutInfo.parse(code, c476940IgL.LIZ);
                    AboutInfo aboutInfo = AboutService.this.aboutInfo;
                    if (aboutInfo != null) {
                        return aboutInfo;
                    }
                    throw new CancelEvent();
                }
                throw new CancelEvent();
            }
        });
        map.onLifecycleOnlyDestroy(lifecycleOwner);
        map.runOnMain();
        map.map((ICnCall<N, N>) new ICnCall<AboutInfo, Object>() { // from class: com.tt.miniapp.about.AboutService.2
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(AboutInfo aboutInfo, Flow flow) {
                iAboutView.showTargetView(aboutInfo);
                return null;
            }
        }).catchCancel(new ICnCall<CancelEvent, Object>() { // from class: com.tt.miniapp.about.AboutService.1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(CancelEvent cancelEvent, Flow flow) {
                if (z) {
                    ToastManager globalInstance = ToastManager.getGlobalInstance();
                    Context context2 = context;
                    globalInstance.showToast(context2, context2.getResources().getString(R.string.__res_0x7f115a2f));
                    return null;
                }
                return null;
            }
        }).start();
    }
}
