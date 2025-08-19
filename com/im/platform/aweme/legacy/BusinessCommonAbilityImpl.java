package com.im.platform.aweme.legacy;

import X.C0G80;
import X.C1257210iiC;
import X.C16EP;
import X.C1889470z9y;
import X.C2266301DgP;
import X.C970110bF8;
import X.InterfaceC1277160jEN;
import X.InterfaceC20716215vB;
import Y.ACallableS57S0300000_23;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.im.core.client.IMEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMediaAlbumExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.ugc.aweme.ImSocialEffectModel;
import com.ss.ugc.aweme.ImSocialRequestType;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class BusinessCommonAbilityImpl implements InterfaceC20716215vB {
    public static final BusinessCommonAbilityImpl LIZ = new BusinessCommonAbilityImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(58));

    @Override // X.InterfaceC20716215vB
    public final void LJIIL() {
    }

    @Override // X.InterfaceC20716215vB
    public final long LJIIJ() {
        return C1257210iiC.LIZIZ;
    }

    @Override // X.InterfaceC20716215vB
    public final long LJIIJJI() {
        return C1257210iiC.LIZJ;
    }

    @Override // X.InterfaceC20716215vB
    public final boolean LJI() {
        return ImMediaAlbumExperiment.LIZ();
    }

    @Override // X.InterfaceC20716215vB
    public final void LIZIZ(boolean z) {
        PhotosService.LIZIZ.LIZIZ(z);
    }

    @Override // X.InterfaceC20716215vB
    public final Map<String, String> LIZLLL(Aweme aweme) {
        return PhotosService.LIZIZ.LIZLLL(aweme);
    }

    @Override // X.InterfaceC20716215vB
    public final boolean LJII(String str) {
        return C1889470z9y.LIZIZ(str);
    }

    @Override // X.InterfaceC20716215vB
    public final String LJFF(int i) {
        if (i == IMEnum.ConversationType.GROUP_CHAT) {
            return "group";
        }
        return "private";
    }

    @Override // X.InterfaceC20716215vB
    public final void LIZJ(InterfaceC1277160jEN appLifecycleCallback) {
        Intrinsics.checkNotNullParameter(appLifecycleCallback, "appLifecycleCallback");
        BusinessComponentServiceImpl.createIBusinessComponentServicebyMonsterPlugin(false).getAppStateReporter().LIZJ(appLifecycleCallback);
    }

    @Override // X.InterfaceC20716215vB
    public final boolean LJIIIZ(ShareAwemeContent shareAwemeContent) {
        if (!(shareAwemeContent instanceof SharePhotosContent)) {
            shareAwemeContent = null;
        }
        if (shareAwemeContent != null && shareAwemeContent.getAwemeType() == 68) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20716215vB
    public final void LJ(int i, boolean z) {
        PhotosScaleService.INSTANCE.LJ(z, PhotoScaleScene.IM_HALF_CHAT, i);
    }

    @Override // X.InterfaceC20716215vB
    public final void LIZ(ImSocialEffectModel imSocialEffectModel, List<ImSocialRequestType> imSocialRequestTypeList, Function1<? super C970110bF8, Unit> callback) {
        Intrinsics.checkNotNullParameter(imSocialRequestTypeList, "imSocialRequestTypeList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Task.call(new ACallableS57S0300000_23(imSocialEffectModel, callback, imSocialRequestTypeList, 1), ThreadPoolHelper.getIOExecutor());
    }

    @Override // X.InterfaceC20716215vB
    public final void LJIIIIZZ(String aid, boolean z, int i, String str, VideoHighLightIds videoHighLightIds) {
        boolean z2;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (!Intrinsics.areEqual(str, "homepage_mediumvideo") && !Intrinsics.areEqual(str, "homepage_mediumvideo_landscape_mode")) {
            z2 = false;
        } else {
            z2 = true;
        }
        C0G80 c0g80 = (C0G80) LIZIZ.getValue();
        C2266301DgP c2266301DgP = new C2266301DgP();
        c2266301DgP.LIZIZ = aid;
        c2266301DgP.LIZIZ(z);
        c2266301DgP.LJJJI = 1;
        c2266301DgP.LIZLLL = "im_share";
        c2266301DgP.LIZJ = i;
        c2266301DgP.LIZ = C16EP.LIZ(str);
        c2266301DgP.LJJIJIIJIL = videoHighLightIds;
        c2266301DgP.LJJLJ = z2;
        c0g80.sendRequest(c2266301DgP.LIZ(), new BDNetworkTagContextProviderAdapter() { // from class: com.im.platform.aweme.legacy.BusinessCommonAbilityImpl$reportAwemeStatus$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        });
    }
}
