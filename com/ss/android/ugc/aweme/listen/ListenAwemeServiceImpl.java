package com.ss.android.ugc.aweme.listen;

import X.C1091720ePH;
import X.C1091730ePI;
import X.C1351480lAF;
import X.C14BS;
import X.C1690690tzM;
import X.C20193813t7;
import X.C20194513tE;
import X.C20194613tF;
import X.C20196313tW;
import X.C20196413tX;
import X.C21629519e6;
import X.C814430VqQ;
import X.C814540Vqb;
import X.C815630VsM;
import X.InterfaceC20194413tD;
import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.backgroundplay.ListenAwemeComponent;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeMidRecommend;
import com.ss.android.ugc.aweme.listen.musiccover.FeedListenAwemeMusicCoverModule;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.experiment.LAPlayDataRecreate;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.list.localadd.LocalAddPlayingListCacheManager;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemeAlarm;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeActivityV2;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ListenAwemeServiceImpl implements IListenAwemeService {
    public static volatile ListenAwemeServiceImpl LIZ;

    public static ListenAwemeServiceImpl LJIILJJIL() {
        if (LIZ == null) {
            synchronized (ListenAwemeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ListenAwemeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.listen.IListenAwemeService
    public final C814540Vqb LIZIZ() {
        return new C814540Vqb();
    }

    @Override // com.ss.android.ugc.aweme.listen.IListenAwemeService
    public final C814430VqQ LJ() {
        return new C814430VqQ();
    }

    @Override // com.ss.android.ugc.aweme.listen.IListenAwemeService
    public final FeedListenAwemeMusicCoverModule LJIIJ() {
        return new FeedListenAwemeMusicCoverModule();
    }

    @Override // com.ss.android.ugc.aweme.listen.IListenAwemeService
    public final String getListenAwemeTitle() {
        return C20196313tW.LIZIZ.getListenAwemeTitle();
    }

    @Override // com.ss.android.ugc.aweme.listen.IListenAwemeService
    public final boolean LIZ() {
        return !C20193813t7.LIZIZ.isEmpty();
    }

    @Override // com.ss.android.ugc.aweme.listen.IListenAwemeService
    public final IPlayerManager LJFF() {
        IPlayerManager iPlayerManager = C20194613tF.LIZ;
        if (iPlayerManager == null) {
            return C1690690tzM.LIZJ();
        }
        return iPlayerManager;
    }

    @Override // com.ss.android.ugc.aweme.listen.IListenAwemeService
    public final String LJIIJJI() {
        return C815630VsM.LIZ().LIZ();
    }

    public static IListenAwemeService LJIILIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IListenAwemeService.class, false);
        if (serviceFromMap != null) {
            return (IListenAwemeService) serviceFromMap;
        }
        return LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.listen.IListenAwemeService
    public final ArrayList<String> LIZLLL() {
        ArrayList<String> arrayList = C20196413tX.LIZ;
        ArrayList<String> arrayList2 = (ArrayList) SettingsManager.getInstance().getValueSafely("aweme_listen_scene_allow_list", ArrayList.class, C20196413tX.LIZIZ);
        if (arrayList2 == null) {
            return C20196413tX.LIZ;
        }
        return arrayList2;
    }

    @Override // com.ss.android.ugc.aweme.listen.IListenAwemeService
    public final void LJIIIZ() {
        if (LAPlayDataRecreate.LIZ()) {
            LinkedBlockingDeque<Object> linkedBlockingDeque = C20194513tE.LIZ;
            if (linkedBlockingDeque.size() != 0) {
                linkedBlockingDeque.clear();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.listen.IListenAwemeService
    public final void LJI(InterfaceC20194413tD callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C20193813t7.LIZ(callback);
    }

    @Override // com.ss.android.ugc.aweme.listen.IListenAwemeService
    public final void LJIIIIZZ(InterfaceC20194413tD callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) C20193813t7.LIZ).remove(callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.listen.IListenAwemeService
    public final boolean LJII(String str) {
        boolean z;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (((Boolean) ListenAwemeMidRecommend.LIZ.getValue()).booleanValue() && Intrinsics.areEqual("homepage_mediumvideo", str)) {
                z = true;
            } else {
                z = false;
            }
            callResult.value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.listen.IListenAwemeService
    public final boolean LIZJ(Aweme aweme, String str, String str2, String str3) {
        Set<String> set = ListenAwemeComponent.o;
        if (!C1091730ePI.LIZ(new C1091720ePH(str, str2, str3)) || PhotosService.LIZIZ.LJJJ().isSlides(aweme) || C21629519e6.LJJIJL(aweme) || C14BS.LIZIZ.LJII().LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.listen.IListenAwemeService
    public final void LJIIL(Context context, EntranceParam params, FeedParam feedParam, IPlayerManager iPlayerManager, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        C20194613tF.LIZ = iPlayerManager;
        C1351480lAF.LIZ = obj;
        if (LAPlayDataRecreate.LIZ()) {
            LinkedBlockingDeque<Object> linkedBlockingDeque = C20194513tE.LIZ;
            if (obj != null) {
                C20194513tE.LIZ.addFirst(obj);
            }
        }
        C20193813t7.LIZ(LocalAddPlayingListCacheManager.LIZ);
        C20193813t7.LIZ(ListenAwemeAlarm.LIZ);
        Intent intent = new Intent(context, (Class<?>) ListenAwemeActivityV2.class);
        intent.putExtra("listen_aweme_entrance_param", params);
        intent.putExtra("extra_feed_param", feedParam);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, ActivityOptions.makeCustomAnimation(context, R.anim.__res_0x7f0101db, 0).toBundle());
    }
}
