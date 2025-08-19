package com.ss.android.ugc.aweme.minigame_impl.merge;

import X.C500280Jct;
import android.app.Activity;
import android.content.DialogInterface;
import com.byted.mgl.merge.service.api.ad.AdTrackUrlsHandler;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.miniapp_api.depend.IABTestDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IConstantDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.IMImpl;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.NetWorkImpl;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.a;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.e;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.h;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.i;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.k;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.p;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameGardenTaskDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameAdDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameEProjectDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameRouterDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.ISocialInviteDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.listener.IMiniGameDialogFailCallback;
import com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameFollowAwemeUserHostCallback;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.MiniGameBaseLibDependImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.RouterImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.SocialInviteDependImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class MiniGameDependServiceImpl implements IMergeMiniGameDependService {
    public static volatile MiniGameDependServiceImpl singletonServiceImplInstanceOfSPI;
    public IABTestDepend mABTestDepend;
    public IConstantDepend mConstantDepend;
    public IMiniGameEProjectDepend mEProjectDepend;
    public IIMDepend mImDepend;
    public ILocalTestDepend mLocalTestDepend;
    public IMiniGameAdDepend mMiniGameAdDepend;
    public IMiniGameBaseLibDepend mMiniGameBaseLibDepend;
    public IMiniGameRouterDepend mMiniGameRouterDepend;
    public IMonitorDepend mMonitorDepend;
    public INetWorkDepend mNetWorkDepend;
    public IPopToastDepend mPopToastDepend;
    public ISettingsDepend mSettingsDepend;
    public ISocialInviteDepend mSocialPanelDepend;
    public IMergeMiniGameVideoEditorDepend mVideoEditorDepend;

    public static MiniGameDependServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (MiniGameDependServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new MiniGameDependServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
    public IMergeMiniGameGardenTaskDepend getGardenTaskDepend() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
    public String getBusinessVersionName() {
        return AppContextManager.INSTANCE.getBussinessVersionName();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
    public IABTestDepend getABTestDepend() {
        if (this.mABTestDepend == null) {
            this.mABTestDepend = new a();
        }
        IABTestDepend iABTestDepend = this.mABTestDepend;
        if (iABTestDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mABTestDepend");
            return null;
        }
        return iABTestDepend;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
    public IMiniGameAdDepend getAdDepend() {
        if (this.mMiniGameAdDepend == null) {
            this.mMiniGameAdDepend = new IMiniGameAdDepend() { // from class: X.0x6h
                @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameAdDepend
                public final AdTrackUrlsHandler createAdTrackUrlsHandler() {
                    return new AdTrackUrlsHandler() { // from class: X.0x6f
                        @Override // com.byted.mgl.merge.service.api.ad.AdTrackUrlsHandler
                        public final void adTrackUrls(List<String> list, JSONObject jSONObject) {
                            if (jSONObject == null) {
                                return;
                            }
                            C1810550x6g c1810550x6g = new C1810550x6g();
                            c1810550x6g.LIZ = jSONObject.optLong("value");
                            c1810550x6g.LIZIZ = jSONObject.optString("log_extra");
                            c1810550x6g.LIZJ = jSONObject.optString("label");
                            MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend().track(c1810550x6g.LIZJ, list, Long.valueOf(c1810550x6g.LIZ), c1810550x6g.LIZIZ);
                        }
                    };
                }
            };
        }
        IMiniGameAdDepend iMiniGameAdDepend = this.mMiniGameAdDepend;
        if (iMiniGameAdDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMiniGameAdDepend");
            return null;
        }
        return iMiniGameAdDepend;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
    public IMiniGameBaseLibDepend getBaseLibDepend() {
        if (this.mMiniGameBaseLibDepend == null) {
            this.mMiniGameBaseLibDepend = new MiniGameBaseLibDependImpl();
        }
        IMiniGameBaseLibDepend iMiniGameBaseLibDepend = this.mMiniGameBaseLibDepend;
        if (iMiniGameBaseLibDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMiniGameBaseLibDepend");
            return null;
        }
        return iMiniGameBaseLibDepend;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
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

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
    public IMiniGameEProjectDepend getEProjectDepend() {
        if (this.mEProjectDepend == null) {
            this.mEProjectDepend = new IMiniGameEProjectDepend() { // from class: X.1CrK
                @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameEProjectDepend
                public final void noticeVenusUpdateInfo(int i, JSONObject json) {
                    Intrinsics.checkNotNullParameter(json, "json");
                }

                @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameEProjectDepend
                public final void followAwemeUser(String str, final MiniGameFollowAwemeUserHostCallback callback) {
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getContactService().LJJJJIZL(new InterfaceC1082190e9u() { // from class: X.1CrL
                        @Override // X.InterfaceC1082190e9u
                        public final void onSuccess() {
                            callback.onSuccess();
                        }

                        @Override // X.InterfaceC1082190e9u
                        public final void onFail(int i) {
                            if (i != 1) {
                                if (i != 2) {
                                    callback.onFollowFail();
                                    return;
                                } else {
                                    callback.onUserQueryFail();
                                    return;
                                }
                            }
                            callback.onInvlidUid();
                        }
                    }, str);
                }

                @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameEProjectDepend
                public final void showMiniGameUserInfoDialog(String str, Activity activity, IMiniGameDialogFailCallback openFailCallback, DialogInterface.OnShowListener showListener, DialogInterface.OnDismissListener dismissListener) {
                    Intrinsics.checkNotNullParameter(openFailCallback, "openFailCallback");
                    Intrinsics.checkNotNullParameter(showListener, "showListener");
                    Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
                    ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService().LIZJ(str, activity, new C2247441Cr5(openFailCallback), showListener, dismissListener);
                }
            };
        }
        IMiniGameEProjectDepend iMiniGameEProjectDepend = this.mEProjectDepend;
        if (iMiniGameEProjectDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEProjectDepend");
            return null;
        }
        return iMiniGameEProjectDepend;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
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

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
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

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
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

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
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

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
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

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
    public IMiniGameRouterDepend getRouterDepend() {
        if (this.mMiniGameRouterDepend == null) {
            this.mMiniGameRouterDepend = new RouterImpl();
        }
        IMiniGameRouterDepend iMiniGameRouterDepend = this.mMiniGameRouterDepend;
        if (iMiniGameRouterDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMiniGameRouterDepend");
            return null;
        }
        return iMiniGameRouterDepend;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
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

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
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

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
    public IMergeMiniGameVideoEditorDepend getVideoEditorDepend() {
        if (this.mVideoEditorDepend == null) {
            this.mVideoEditorDepend = new C500280Jct();
        }
        IMergeMiniGameVideoEditorDepend iMergeMiniGameVideoEditorDepend = this.mVideoEditorDepend;
        if (iMergeMiniGameVideoEditorDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoEditorDepend");
            return null;
        }
        return iMergeMiniGameVideoEditorDepend;
    }

    public static IMergeMiniGameDependService createIMergeMiniGameDependServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMergeMiniGameDependService.class, z);
        if (serviceFromMap != null) {
            return (IMergeMiniGameDependService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
