package com.bytedance.ies.ugc.aweme.photos.service;

import X.C1661430tEA;
import X.InterfaceC1387880m6x;
import X.InterfaceC1656750t6c;
import X.InterfaceC1661570tEO;
import X.InterfaceC1968907gi;
import X.InterfaceC21580919Rc;
import X.InterfaceC21618019cF;
import X.InterfaceC415160G9n;
import X.InterfaceC551390Ld8;
import X.InterfaceC8240033r;
import X.InterfaceC8241033s;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.ies.ugc.aweme.photos.mob.EndMultiPhotoConsumeEvent$Params;
import com.bytedance.ies.ugc.aweme.photos.mob.PlayFinishObserveParam;
import com.bytedance.ies.ugc.aweme.photos.model.PhotoPreloadAction;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.experiment.PreloadConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.ugc.aweme.PhotoModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PhotosService implements IPhotosService {
    public static final PhotosService LIZIZ = new PhotosService();
    public final /* synthetic */ IPhotosService LIZ;

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LIZIZ(boolean z) {
        this.LIZ.LIZIZ(z);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final Map<String, String> LIZLLL(Aweme aweme) {
        return this.LIZ.LIZLLL(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final float LJ(FragmentActivity context, Aweme aweme, View view, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJ(context, aweme, view, z);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJFF(float f) {
        return this.LIZ.LJFF(f);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC8241033s LJI(InterfaceC8240033r interfaceC8240033r) {
        return this.LIZ.LJI(interfaceC8240033r);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC8241033s LJII(InterfaceC8240033r interfaceC8240033r) {
        return this.LIZ.LJII(interfaceC8240033r);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJIIIIZZ(CommonHorizonConfig config, Aweme aweme, String str, Fragment fragment, FeedParam feedParam, HorizonEnterFrom horizonEnterFrom) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ.LJIIIIZZ(config, aweme, str, fragment, feedParam, horizonEnterFrom);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final ExtendImageHolderAbility LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final long LJIIJ(Aweme aweme) {
        return this.LIZ.LJIIJ(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJIIL(Aweme aweme) {
        return this.LIZ.LJIIL(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final String LJIILIIL(int i, Aweme aweme) {
        return this.LIZ.LJIILIIL(i, aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJIILJJIL(int i, int i2, Aweme aweme, Context context) {
        this.LIZ.LJIILJJIL(i, i2, aweme, context);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final QUIModule LJIILL(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return this.LIZ.LJIILL(rootView);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final QIPresenter LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJIIZILJ(Aweme aweme) {
        return this.LIZ.LJIIZILJ(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJIJ(Aweme aweme, boolean z) {
        return this.LIZ.LJIJ(aweme, z);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC1968907gi LJIJI() {
        return this.LIZ.LJIJI();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJIJJ(Aweme aweme) {
        return this.LIZ.LJIJJ(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJIJJLI(Aweme aweme, boolean z) {
        return this.LIZ.LJIJJLI(aweme, z);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJIL(float f, int i, int i2, int i3, int i4, int i5, View view, HorizonScaleType scaleType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        return this.LIZ.LJIL(f, i, i2, i3, i4, i5, view, scaleType);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJ(float f) {
        this.LIZ.LJJ(f);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final List<Object> LJJI() {
        return this.LIZ.LJJI();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJIFFI(Aweme aweme, String str) {
        this.LIZ.LJJIFFI(aweme, str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJII() {
        return this.LIZ.LJJII();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJIII(C1661430tEA params, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.LJJIII(params, map);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJIIJ(Aweme aweme, String str) {
        return this.LIZ.LJJIIJ(aweme, str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJIIJZLJL(Context context, Aweme aweme) {
        this.LIZ.LJJIIJZLJL(context, aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJIIZ(String str) {
        return this.LIZ.LJJIIZ(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJIIZI() {
        return this.LIZ.LJJIIZI();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC415160G9n LJJIJ() {
        return this.LIZ.LJJIJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final PreloadConfig LJJIJIIJI() {
        return this.LIZ.LJJIJIIJI();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJIJIIJIL(Aweme aweme) {
        return this.LIZ.LJJIJIIJIL(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final ExtendImageHolderAbility LJJIJIL() {
        return this.LIZ.LJJIJIL();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJIJL(View view, Aweme aweme) {
        return this.LIZ.LJJIJL(view, aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final List<PublishCallback> LJJIJLIJ(PublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        return this.LIZ.LJJIJLIJ(publishModel);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJIL(Aweme aweme) {
        return this.LIZ.LJJIL(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJIZ() {
        return this.LIZ.LJJIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final ISlidesService LJJJ() {
        return this.LIZ.LJJJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJJI() {
        return this.LIZ.LJJJI();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC1661570tEO LJJJIL(ViewGroup container, CommonHorizonParams params, ICommonHorizonView photosView, HorizonEnterFrom enterFrom) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(photosView, "photosView");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZ.LJJJIL(container, params, photosView, enterFrom);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC551390Ld8 LJJJJ() {
        return this.LIZ.LJJJJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJJJI() {
        this.LIZ.LJJJJI();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final IVideoConvertPhotoService LJJJJIZL() {
        return this.LIZ.LJJJJIZL();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJJJJ(Context context, Aweme aweme, PhotoPreloadAction preloadAction) {
        Intrinsics.checkNotNullParameter(preloadAction, "preloadAction");
        this.LIZ.LJJJJJ(context, aweme, preloadAction);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJJJJL(Aweme aweme, CommonHorizonConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ.LJJJJJL(aweme, config);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJJJL(Aweme aweme) {
        return this.LIZ.LJJJJL(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final float LJJJJLI(FragmentActivity context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJJJJLI(context, aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final float LJJJJLL() {
        return this.LIZ.LJJJJLL();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC21618019cF LJJJJZ(FragmentActivity fragmentActivity) {
        return this.LIZ.LJJJJZ(fragmentActivity);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC1656750t6c LJJJJZI(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        return this.LIZ.LJJJJZI(container);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJJLIIL(InterfaceC8241033s interfaceC8241033s) {
        return this.LIZ.LJJJLIIL(interfaceC8241033s);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJJLL(Context context) {
        return this.LIZ.LJJJLL(context);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJJLZIJ() {
        this.LIZ.LJJJLZIJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJJZ(Aweme aweme) {
        return this.LIZ.LJJJZ(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final List<PhotoModel> LJJL(Aweme aweme) {
        return this.LIZ.LJJL(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJLI() {
        return this.LIZ.LJJLI();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final LegoTask LJJLIIIIJ() {
        return this.LIZ.LJJLIIIIJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJLIIIJ() {
        return this.LIZ.LJJLIIIJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJLIIIJILLIZJL(String fromType, boolean z) {
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        this.LIZ.LJJLIIIJILLIZJL(fromType, z);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJLIIIJJI() {
        return this.LIZ.LJJLIIIJJI();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJLIIIJJIZ(String str, Function2<? super String, ? super String, Unit> append) {
        Intrinsics.checkNotNullParameter(append, "append");
        this.LIZ.LJJLIIIJJIZ(str, append);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final UrlModel LJJLIIIJL(Integer num, UrlModel urlModel, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LJJLIIIJL(num, urlModel, aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final Function0<Unit> LJJLIIIJLJLI(PlayFinishObserveParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return this.LIZ.LJJLIIIJLJLI(param);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJLIIIJLLLLLLLZ(View view, Integer num) {
        this.LIZ.LJJLIIIJLLLLLLLZ(view, num);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJLIIJ(int i, int i2, Aweme aweme, Context context) {
        this.LIZ.LJJLIIJ(i, i2, aweme, context);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final int LJJLIL(Aweme aweme) {
        return this.LIZ.LJJLIL(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC21580919Rc LJJLJ() {
        return this.LIZ.LJJLJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJLJLI(float f, int i, int i2, int i3, int i4, int i5, View view, HorizonScaleType scaleType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        return this.LIZ.LJJLJLI(f, i, i2, i3, i4, i5, view, scaleType);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public ExtendImageHolderAbility getFeedImageHolderAbility() {
        return this.LIZ.getFeedImageHolderAbility();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public IFeedSlidesPhotosVM getFeedSlidesPhotosVM(Fragment fragment) {
        return this.LIZ.getFeedSlidesPhotosVM(fragment);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public int getHorizonImageHolderLayoutId() {
        return this.LIZ.getHorizonImageHolderLayoutId();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public int getImageBeatMinPhotoCount() {
        return this.LIZ.getImageBeatMinPhotoCount();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public InterfaceC1387880m6x getMemoriesBridgeService() {
        return this.LIZ.getMemoriesBridgeService();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final IPhotosProgressService getPhotosProgressService() {
        return this.LIZ.getPhotosProgressService();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public Integer getReadCount(Aweme aweme, String str) {
        return this.LIZ.getReadCount(aweme, str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public int getSingleImageMaxBeatDuration() {
        return this.LIZ.getSingleImageMaxBeatDuration();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public int getSingleImageMinBeatDuration() {
        return this.LIZ.getSingleImageMinBeatDuration();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public long getSlidesPhotoScrollAnimationDuration(Aweme aweme, long j) {
        return this.LIZ.getSlidesPhotoScrollAnimationDuration(aweme, j);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public QUIModule getSlidesRootModule(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return this.LIZ.getSlidesRootModule(rootView);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public void logEndMultiPhotoConsume(EndMultiPhotoConsumeEvent$Params params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.logEndMultiPhotoConsume(params);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public boolean needFillProgressBarDirectly(Aweme aweme) {
        return this.LIZ.needFillProgressBarDirectly(aweme);
    }

    public PhotosService() {
        IPhotosService iPhotosServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPhotosService.class, false);
        if (serviceFromMap != null) {
            iPhotosServiceLIZJ = (IPhotosService) serviceFromMap;
        } else {
            iPhotosServiceLIZJ = PhotosServiceImpl.LIZJ();
        }
        this.LIZ = iPhotosServiceLIZJ;
    }
}
