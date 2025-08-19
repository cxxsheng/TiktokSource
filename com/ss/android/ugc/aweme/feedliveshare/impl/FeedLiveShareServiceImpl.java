package com.ss.android.ugc.aweme.feedliveshare.impl;

import X.C147E;
import X.C147H;
import X.C148W;
import X.C14BR;
import X.C14K1;
import X.C20679215pD;
import X.C2251051Cwu;
import X.InterfaceC1323160kQZ;
import X.InterfaceC1668290tPE;
import X.InterfaceC1752960vbn;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.AcquaintanceStatus;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feedliveshare.api.IFeedLiveShareApi;
import com.ss.android.ugc.aweme.feedliveshare.api.IShortVideoApi;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FlsInviteFriendResp;
import com.ss.android.ugc.aweme.feedliveshare.api.service.FlsStateProviderService;
import com.ss.android.ugc.aweme.feedliveshare.api.service.FlsUIService;
import com.ss.android.ugc.aweme.feedliveshare.api.service.ICommonUserService;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IFsMonitorService;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IMobService;
import com.ss.android.ugc.aweme.feedliveshare.lifecycle.FeedShareActionManager;
import com.ss.android.ugc.aweme.feedliveshare.player.LivePureVideoPlayHelper;
import com.ss.android.ugc.aweme.feedliveshare.setting.FeedShareDefaultPlaceHolderSettings;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes36.dex */
public final class FeedLiveShareServiceImpl implements IFeedLiveShareService {
    public static volatile FeedLiveShareServiceImpl LIZ;

    public static FeedLiveShareServiceImpl LJIILIIL() {
        if (LIZ == null) {
            synchronized (FeedLiveShareServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedLiveShareServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService
    public final boolean LIZIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService
    public final FlsUIService LIZ() {
        return new FlsUIService() { // from class: X.10Lr
            @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsUIService
            public final boolean LIZIZ(AwemeListPanelParams awemeListPanelParams) {
                FeedShareActionManager.LIZLLL.LIZ().LIZ(awemeListPanelParams);
                return true;
            }

            @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsUIService
            public final void LIZJ(User user) {
                if (user != null && user.getUid() != null) {
                    ServiceManager serviceManager = ServiceManager.get();
                    Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                    IXrtcSdkService iXrtcSdkService = (IXrtcSdkService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IXrtcSdkService.class));
                    String uid = user.getUid();
                    Intrinsics.checkNotNull(uid);
                    Long lLIZ = C928730aAO.LIZ(uid);
                    String secUid = user.getSecUid();
                    AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                    AnonymousClass1477.LJFF(user).name();
                    iXrtcSdkService.LJIIJJI(lLIZ, secUid, Boolean.TRUE);
                }
            }

            @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsUIService
            public final String LIZLLL(int i) {
                List<C959840ayZ> placeHolderInfos;
                Object next;
                String strLIZ;
                FeedShareDefaultPlaceHolderSettings feedShareDefaultPlaceHolderSettingsLIZ = FeedShareDefaultPlaceHolderSettings.Companion.LIZ();
                if (feedShareDefaultPlaceHolderSettingsLIZ != null && (placeHolderInfos = feedShareDefaultPlaceHolderSettingsLIZ.getPlaceHolderInfos()) != null) {
                    Iterator<T> it = placeHolderInfos.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            Integer numLIZIZ = ((C959840ayZ) next).LIZIZ();
                            if (numLIZIZ != null && numLIZIZ.intValue() == i) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C959840ayZ c959840ayZ = (C959840ayZ) next;
                    if (c959840ayZ != null && (strLIZ = c959840ayZ.LIZ()) != null) {
                        return strLIZ;
                    }
                }
                FeedShareDefaultPlaceHolderSettings feedShareDefaultPlaceHolderSettingsLIZ2 = FeedShareDefaultPlaceHolderSettings.Companion.LIZ();
                if (feedShareDefaultPlaceHolderSettingsLIZ2 != null) {
                    return feedShareDefaultPlaceHolderSettingsLIZ2.getDefaultDes();
                }
                return "";
            }

            @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsUIService
            public final boolean LJ(Fragment fragment, C19273410Lp c19273410Lp) {
                if (C147H.LIZ.LLLILZ(fragment)) {
                    FeedShareActionManager.LIZLLL.LIZ().LIZJ(c19273410Lp);
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsUIService
            public final boolean LJFF(Fragment fragment, AwemeListPanelParams awemeListPanelParams) {
                if ((!(fragment instanceof InterfaceC202564147r) || fragment.getActivity() == null) && awemeListPanelParams.LIZLLL != AwemeListPanelParams.ShareFeedStatus.GAMING) {
                    return false;
                }
                FeedShareActionManager.LIZLLL.LIZ().LIZLLL(awemeListPanelParams);
                return true;
            }

            @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsUIService
            public final boolean LJII(Fragment fragment, C19265110Ik c19265110Ik) {
                if (fragment instanceof InterfaceC202564147r) {
                    FeedShareActionManager.LIZLLL.LIZ().LIZIZ(c19265110Ik);
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsUIService
            public final boolean LIZ(Fragment fragment, Long l, String str) {
                if (fragment instanceof InterfaceC202564147r) {
                    AnonymousClass1470 anonymousClass1470LIZ = C1300130jpQ.LIZ(fragment);
                    Boolean bool = Boolean.FALSE;
                    if (l != null) {
                        anonymousClass1470LIZ.d.postValue(new C778830Ua6(l, str, "", bool));
                        return true;
                    }
                    anonymousClass1470LIZ.getClass();
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsUIService
            public final boolean LJI(Fragment fragment, User user, Boolean bool) {
                if (fragment instanceof InterfaceC202564147r) {
                    AnonymousClass1470 anonymousClass1470LIZ = C1300130jpQ.LIZ(fragment);
                    anonymousClass1470LIZ.getClass();
                    anonymousClass1470LIZ.b.postValue(new C19273710Ls(user, bool));
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService
    public final IFeedVoipShareService LIZLLL() {
        return FeedVoipShareServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService
    public final InterfaceC1323160kQZ LJ() {
        return LivePureVideoPlayHelper.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService
    public final ICommonUserService LJFF() {
        return new ICommonUserService() { // from class: X.15pB
            @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.ICommonUserService
            public final void LIZIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.ICommonUserService
            public final Observable<FlsInviteFriendResp> inviteWithCallingPush(Long l, String str) {
                long jLongValue;
                IFeedLiveShareApi iFeedLiveShareApi = C414230G5y.LIZ;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                if (str == null) {
                    str = "";
                }
                Observable<FlsInviteFriendResp> observableSubscribeOn = C414230G5y.LIZ.inviteFriend(jLongValue, str).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                return observableSubscribeOn;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.ICommonUserService
            public final void LIZ(String str, boolean z, C20679115pC c20679115pC) {
                IMUser iMUser;
                if (c20679115pC == null || TextUtils.isEmpty(str)) {
                    return;
                }
                SharePackage.Builder builder = new SharePackage.Builder();
                builder.LIZ = "live";
                builder.LJIIJJI = true;
                c20679115pC.getClass();
                builder.LIZIZ = "";
                Bundle bundle = builder.LJIIJ;
                c20679115pC.getClass();
                bundle.putString("live_id", null);
                c20679115pC.getClass();
                bundle.putString("sec_user_id", null);
                c20679115pC.getClass();
                bundle.putString("author_name", null);
                c20679115pC.getClass();
                bundle.putLong("feed_live_share_privacy", 0L);
                HashMap map = new HashMap();
                map.put("function_type", "co_play_watch");
                c20679115pC.getClass();
                map.put("user_type", C19273010Ll.LIZIZ(null));
                bundle.putSerializable("biz_report_params", map);
                SharePackage sharePackage = new SharePackage(builder);
                if (z) {
                    IMConversation iMConversation = new IMConversation();
                    iMConversation.setConversationId(str);
                    iMUser = iMConversation;
                } else {
                    IMUser iMUser2 = new IMUser();
                    iMUser2.setUid(str);
                    iMUser = iMUser2;
                }
                IMProxy.get().getShareService().LJJIJ(AppMonitor.INSTANCE.getCurrentActivity(), iMUser, sharePackage, null);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService
    public final IFsMonitorService LJI() {
        return new IFsMonitorService() { // from class: X.148B
            @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFsMonitorService
            public final void monitor(C147T c147t) {
                String str;
                if (c147t != null && (str = c147t.LIZIZ) != null) {
                    ApmAgent.monitorEvent(str, null, null, c147t.LIZJ);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService
    public final InterfaceC1668290tPE LJII() {
        return C147H.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService
    public final InterfaceC1752960vbn LJIIIIZZ() {
        return C20679215pD.a;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService
    public final FlsStateProviderService LJIIJ() {
        return new FlsStateProviderService() { // from class: X.14BQ
            @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsStateProviderService
            public final void LIZIZ() {
            }

            @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.FlsStateProviderService
            public final Boolean LIZ(Object obj) {
                if (obj instanceof Context) {
                    return Boolean.valueOf(obj instanceof InterfaceC1053130dP2);
                }
                return Boolean.FALSE;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService
    public final IManageRoomService LJIIJJI() {
        return C14K1.a;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService
    public final C148W getMessageService() {
        return C147E.a;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService
    public final IMobService getMobService() {
        return C14BR.LIZ;
    }

    public static IFeedLiveShareService LJIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedLiveShareService.class, false);
        if (serviceFromMap != null) {
            return (IFeedLiveShareService) serviceFromMap;
        }
        return LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService
    public final View LIZJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d11b1, viewGroup, false);
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService
    public final Disposable LJIIIZ(long j, Function1 onSuccess, Function0 onFail) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        if (j != AcquaintanceStatus.Couples.getValue() && j != AcquaintanceStatus.Bosom.getValue()) {
            onFail.invoke();
            return null;
        }
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin == null) {
            return null;
        }
        return ((IShortVideoApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder("https://webcast.amemv.com/").build().create(IShortVideoApi.class)).getLastLinkData(11, 5, (int) j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS511S0200000_38(onSuccess, (Function1<? super C2251051Cwu, Unit>) onFail, (Function0<Unit>) 43), 143), new AConsumerS106S0100000_19((Function1) new ALambdaS888S0100000_4(onFail, (Function0<Unit>) 235), 143));
    }
}
