package com.ss.android.ugc.aweme.miniapp_impl;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.miniapp_api.depend.IABTestDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IAdDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IConstantDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IGardenTaskDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.ISocialInviteDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.BaseLibDependImpl;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.IMImpl;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.NetWorkImpl;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.RouterImpl;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.SocialInviteDependImpl;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.e;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.h;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.i;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.k;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.p;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.q;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class MiniAppDependServiceImpl implements IMiniAppDependService {
    public static volatile MiniAppDependServiceImpl singletonServiceImplInstanceOfSPI;
    public IABTestDepend mABTestDepend;
    public IAdDepend mAdDepend;
    public IBaseLibDepend mBaseLibDepend;
    public IConstantDepend mConstantDepend;
    public IIMDepend mImDepend;
    public ILocalTestDepend mLocalTestDepend;
    public IMonitorDepend mMonitorDepend;
    public INetWorkDepend mNetWorkDepend;
    public IPopToastDepend mPopToastDepend;
    public IRouterDepend mRouterDepend;
    public volatile ISettingsDepend mSettingsDepend;
    public ISocialInviteDepend mSocialPanelDepend;
    public IVideoEditorDepend mVideoEditorDepend;

    public static MiniAppDependServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (MiniAppDependServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new MiniAppDependServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService
    public IGardenTaskDepend getGardenTaskDepend() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService
    public String getBusinessVersionName() {
        return AppContextManager.INSTANCE.getBussinessVersionName();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService
    public IABTestDepend getABTestDepend() {
        if (this.mABTestDepend == null) {
            this.mABTestDepend = new com.ss.android.ugc.aweme.miniapp_impl.dependImpl.a();
        }
        IABTestDepend iABTestDepend = this.mABTestDepend;
        if (iABTestDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mABTestDepend");
            return null;
        }
        return iABTestDepend;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService
    public IAdDepend getAdDepend() {
        if (this.mAdDepend == null) {
            this.mAdDepend = new com.ss.android.ugc.aweme.miniapp_impl.dependImpl.b();
        }
        IAdDepend iAdDepend = this.mAdDepend;
        if (iAdDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdDepend");
            return null;
        }
        return iAdDepend;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService
    public IBaseLibDepend getBaseLibDepend() {
        if (this.mBaseLibDepend == null) {
            this.mBaseLibDepend = new BaseLibDependImpl();
        }
        IBaseLibDepend iBaseLibDepend = this.mBaseLibDepend;
        if (iBaseLibDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBaseLibDepend");
            return null;
        }
        return iBaseLibDepend;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService
    public IConstantDepend getConstantDepend() {
        if (this.mConstantDepend == null) {
            this.mConstantDepend = new e();
        }
        IConstantDepend iConstantDepend = this.mConstantDepend;
        if (iConstantDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConstantDepend");
            return null;
        }
        return iConstantDepend;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService
    public IIMDepend getIMDepend() {
        if (this.mImDepend == null) {
            this.mImDepend = new IMImpl();
        }
        IIMDepend iIMDepend = this.mImDepend;
        if (iIMDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mImDepend");
            return null;
        }
        return iIMDepend;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService
    public ILocalTestDepend getLocalTestDepend() {
        if (this.mLocalTestDepend == null) {
            this.mLocalTestDepend = new h();
        }
        ILocalTestDepend iLocalTestDepend = this.mLocalTestDepend;
        if (iLocalTestDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLocalTestDepend");
            return null;
        }
        return iLocalTestDepend;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService
    public IMonitorDepend getMonitorDepend() {
        if (this.mMonitorDepend == null) {
            this.mMonitorDepend = new i();
        }
        IMonitorDepend iMonitorDepend = this.mMonitorDepend;
        if (iMonitorDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMonitorDepend");
            return null;
        }
        return iMonitorDepend;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService
    public INetWorkDepend getNetWorkDepend() {
        if (this.mNetWorkDepend == null) {
            this.mNetWorkDepend = new NetWorkImpl();
        }
        INetWorkDepend iNetWorkDepend = this.mNetWorkDepend;
        if (iNetWorkDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNetWorkDepend");
            return null;
        }
        return iNetWorkDepend;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService
    public IPopToastDepend getPopToastDepend() {
        if (this.mPopToastDepend == null) {
            this.mPopToastDepend = new k();
        }
        IPopToastDepend iPopToastDepend = this.mPopToastDepend;
        if (iPopToastDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopToastDepend");
            return null;
        }
        return iPopToastDepend;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService
    public IRouterDepend getRouterDepend() {
        if (this.mRouterDepend == null) {
            this.mRouterDepend = new RouterImpl();
        }
        IRouterDepend iRouterDepend = this.mRouterDepend;
        if (iRouterDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRouterDepend");
            return null;
        }
        return iRouterDepend;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService
    public ISettingsDepend getSettingsDepend() {
        if (this.mSettingsDepend == null) {
            this.mSettingsDepend = new p();
        }
        ISettingsDepend iSettingsDepend = this.mSettingsDepend;
        if (iSettingsDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSettingsDepend");
            return null;
        }
        return iSettingsDepend;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService
    public ISocialInviteDepend getSocialInviteDepend() {
        if (this.mSocialPanelDepend == null) {
            this.mSocialPanelDepend = new SocialInviteDependImpl();
        }
        ISocialInviteDepend iSocialInviteDepend = this.mSocialPanelDepend;
        if (iSocialInviteDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSocialPanelDepend");
            return null;
        }
        return iSocialInviteDepend;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService
    public IVideoEditorDepend getVideoEditorDepend() {
        if (this.mVideoEditorDepend == null) {
            this.mVideoEditorDepend = new q();
        }
        IVideoEditorDepend iVideoEditorDepend = this.mVideoEditorDepend;
        if (iVideoEditorDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoEditorDepend");
            return null;
        }
        return iVideoEditorDepend;
    }

    public static IMiniAppDependService createIMiniAppDependServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniAppDependService.class, z);
        if (serviceFromMap != null) {
            return (IMiniAppDependService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
