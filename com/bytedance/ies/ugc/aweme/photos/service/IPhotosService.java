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

/* loaded from: classes28.dex */
public interface IPhotosService {

    public static final class DefaultImpls {
    }

    boolean LIZ();

    void LIZIZ(boolean z);

    Map<String, String> LIZLLL(Aweme aweme);

    float LJ(FragmentActivity fragmentActivity, Aweme aweme, View view, boolean z);

    boolean LJFF(float f);

    InterfaceC8241033s LJI(InterfaceC8240033r interfaceC8240033r);

    InterfaceC8241033s LJII(InterfaceC8240033r interfaceC8240033r);

    void LJIIIIZZ(CommonHorizonConfig commonHorizonConfig, Aweme aweme, String str, Fragment fragment, FeedParam feedParam, HorizonEnterFrom horizonEnterFrom);

    ExtendImageHolderAbility LJIIIZ();

    long LJIIJ(Aweme aweme);

    boolean LJIIJJI();

    boolean LJIIL(Aweme aweme);

    String LJIILIIL(int i, Aweme aweme);

    void LJIILJJIL(int i, int i2, Aweme aweme, Context context);

    QUIModule LJIILL(View view);

    QIPresenter LJIILLIIL();

    boolean LJIIZILJ(Aweme aweme);

    boolean LJIJ(Aweme aweme, boolean z);

    InterfaceC1968907gi LJIJI();

    boolean LJIJJ(Aweme aweme);

    boolean LJIJJLI(Aweme aweme, boolean z);

    boolean LJIL(float f, int i, int i2, int i3, int i4, int i5, View view, HorizonScaleType horizonScaleType);

    void LJJ(float f);

    List<Object> LJJI();

    void LJJIFFI(Aweme aweme, String str);

    boolean LJJII();

    void LJJIII(C1661430tEA c1661430tEA, HashMap<String, String> map);

    boolean LJJIIJ(Aweme aweme, String str);

    void LJJIIJZLJL(Context context, Aweme aweme);

    boolean LJJIIZ(String str);

    boolean LJJIIZI();

    InterfaceC415160G9n LJJIJ();

    PreloadConfig LJJIJIIJI();

    boolean LJJIJIIJIL(Aweme aweme);

    ExtendImageHolderAbility LJJIJIL();

    boolean LJJIJL(View view, Aweme aweme);

    List<PublishCallback> LJJIJLIJ(PublishModel publishModel);

    boolean LJJIL(Aweme aweme);

    boolean LJJIZ();

    ISlidesService LJJJ();

    boolean LJJJI();

    InterfaceC1661570tEO LJJJIL(ViewGroup viewGroup, CommonHorizonParams commonHorizonParams, ICommonHorizonView iCommonHorizonView, HorizonEnterFrom horizonEnterFrom);

    InterfaceC551390Ld8 LJJJJ();

    void LJJJJI();

    IVideoConvertPhotoService LJJJJIZL();

    void LJJJJJ(Context context, Aweme aweme, PhotoPreloadAction photoPreloadAction);

    void LJJJJJL(Aweme aweme, CommonHorizonConfig commonHorizonConfig);

    boolean LJJJJL(Aweme aweme);

    float LJJJJLI(FragmentActivity fragmentActivity, Aweme aweme);

    float LJJJJLL();

    InterfaceC21618019cF LJJJJZ(FragmentActivity fragmentActivity);

    InterfaceC1656750t6c LJJJJZI(ViewGroup viewGroup);

    boolean LJJJLIIL(InterfaceC8241033s interfaceC8241033s);

    boolean LJJJLL(Context context);

    void LJJJLZIJ();

    boolean LJJJZ(Aweme aweme);

    List<PhotoModel> LJJL(Aweme aweme);

    boolean LJJLI();

    LegoTask LJJLIIIIJ();

    boolean LJJLIIIJ();

    void LJJLIIIJILLIZJL(String str, boolean z);

    boolean LJJLIIIJJI();

    void LJJLIIIJJIZ(String str, Function2<? super String, ? super String, Unit> function2);

    UrlModel LJJLIIIJL(Integer num, UrlModel urlModel, Aweme aweme);

    Function0<Unit> LJJLIIIJLJLI(PlayFinishObserveParam playFinishObserveParam);

    void LJJLIIIJLLLLLLLZ(View view, Integer num);

    void LJJLIIJ(int i, int i2, Aweme aweme, Context context);

    int LJJLIL(Aweme aweme);

    InterfaceC21580919Rc LJJLJ();

    boolean LJJLJLI(float f, int i, int i2, int i3, int i4, int i5, View view, HorizonScaleType horizonScaleType);

    ExtendImageHolderAbility getFeedImageHolderAbility();

    IFeedSlidesPhotosVM getFeedSlidesPhotosVM(Fragment fragment);

    int getHorizonImageHolderLayoutId();

    int getImageBeatMinPhotoCount();

    InterfaceC1387880m6x getMemoriesBridgeService();

    IPhotosProgressService getPhotosProgressService();

    Integer getReadCount(Aweme aweme, String str);

    int getSingleImageMaxBeatDuration();

    int getSingleImageMinBeatDuration();

    long getSlidesPhotoScrollAnimationDuration(Aweme aweme, long j);

    QUIModule getSlidesRootModule(View view);

    void logEndMultiPhotoConsume(EndMultiPhotoConsumeEvent$Params endMultiPhotoConsumeEvent$Params);

    boolean needFillProgressBarDirectly(Aweme aweme);
}
