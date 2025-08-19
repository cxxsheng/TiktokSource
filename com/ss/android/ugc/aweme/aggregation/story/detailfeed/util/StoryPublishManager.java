package com.ss.android.ugc.aweme.aggregation.story.detailfeed.util;

import X.InterfaceC1405190mYs;
import Y.AConsumerS116S0100000_29;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent;
import io.reactivex.Observable;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS913S0100000_29;

/* loaded from: classes24.dex */
public final class StoryPublishManager {
    public static final StoryPublishManager LJ = new StoryPublishManager();
    public boolean LIZ;
    public final List<InterfaceC1405190mYs> LIZIZ = new ArrayList();
    public final List<Function0<Unit>> LIZJ = new ArrayList();
    public final Map<String, Map<String, IMomentPublishModel>> LIZLLL = new LinkedHashMap();

    public static IMomentPublishManager LIZ() {
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        INowCameraComponentService nowComponentService;
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null || (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) == null || (nowComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getNowComponentService()) == null) {
            return null;
        }
        nowComponentService.LIZ();
        return MomentPublishManager.LIZ;
    }

    public final String LIZIZ() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        if (!this.LIZLLL.containsKey(curUserId)) {
            return null;
        }
        Map linkedHashMap = (Map) ((LinkedHashMap) this.LIZLLL).get(curUserId);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String filePath = ((IMomentPublishModel) entry.getValue()).getFilePath();
            if (filePath == null) {
                filePath = "";
            }
            if (new File(filePath).exists()) {
                return (String) entry.getKey();
            }
        }
        return null;
    }

    public final void LIZJ() {
        Observable<IPublishStateChangeEvent> observableObservePublishFail;
        Observable<IPublishStateChangeEvent> observableObservePublishSuccess;
        Observable<IMomentPublishModel> observableObservePublishFakeSuccess;
        if (this.LIZ) {
            return;
        }
        IMomentPublishManager iMomentPublishManagerLIZ = LIZ();
        if (iMomentPublishManagerLIZ != null && (observableObservePublishFakeSuccess = ((MomentPublishManager) iMomentPublishManagerLIZ).observePublishFakeSuccess()) != null) {
            observableObservePublishFakeSuccess.subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 77), 28), new AConsumerS116S0100000_29((Function1) AFLambdaS377S0000000_19.get$arr$(279), 28));
        }
        IMomentPublishManager iMomentPublishManagerLIZ2 = LIZ();
        if (iMomentPublishManagerLIZ2 != null && (observableObservePublishSuccess = ((MomentPublishManager) iMomentPublishManagerLIZ2).observePublishSuccess()) != null) {
            observableObservePublishSuccess.subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 78), 28), new AConsumerS116S0100000_29((Function1) AFLambdaS377S0000000_19.get$arr$(280), 28));
        }
        IMomentPublishManager iMomentPublishManagerLIZ3 = LIZ();
        if (iMomentPublishManagerLIZ3 != null && (observableObservePublishFail = ((MomentPublishManager) iMomentPublishManagerLIZ3).observePublishFail()) != null) {
            observableObservePublishFail.subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 79), 28), new AConsumerS116S0100000_29((Function1) AFLambdaS377S0000000_19.get$arr$(281), 28));
        }
        this.LIZ = true;
    }

    public final void LIZLLL(IMomentPublishModel iMomentPublishModel) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        String publishId = iMomentPublishModel.getPublishId();
        if (TextUtils.isEmpty(publishId) || !this.LIZLLL.containsKey(curUserId)) {
            return;
        }
        Map map = (Map) ((LinkedHashMap) this.LIZLLL).get(curUserId);
        if (map != null) {
            map.remove(publishId);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("story_publish_draft__");
        sb.append(curUserId);
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.contains(publishId)) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.erase(publishId);
        }
    }
}
