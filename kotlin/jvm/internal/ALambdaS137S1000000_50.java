package kotlin.jvm.internal;

import X.C1342130kvA;
import X.C1342910kwQ;
import X.C1ERB;
import X.C20467814wD;
import X.C2318391FiE;
import X.C2318401FiF;
import X.C2318421FiH;
import X.C320240CaB;
import X.C371101Pm;
import X.C501950Jfa;
import android.os.Build;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BackProcessResumer;
import com.bytedance.bdlocation.monitor.LocationExtraDataTraceLogger;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.template.IImuseTemplateService;
import com.ss.android.ugc.aweme.servicimpl.aigc.AIGCStickerServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.sticker.model.WelfareActivity;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CategoryResp;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALambdaS137S1000000_50 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
        }
        return this.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS137S1000000_50 aLambdaS137S1000000_50) {
        AIGCStickerServiceImpl aIGCStickerServiceImpl = AIGCStickerServiceImpl.LIZ;
        AIGCStickerServiceImpl.LIZ(aLambdaS137S1000000_50.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS137S1000000_50 aLambdaS137S1000000_50) {
        IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 2309, null, null, null, false, new ALambdaS934S0100000_50(aLambdaS137S1000000_50, 23), 30, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS137S1000000_50 aLambdaS137S1000000_50) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("activity", aLambdaS137S1000000_50.s0);
        jSONObject.put(LocationExtraDataTraceLogger.SDK_INT, Build.VERSION.SDK_INT);
        BackProcessResumer backProcessResumer = BackProcessResumer.LJII;
        backProcessResumer.getClass();
        jSONObject.put("isBackProcess", BackProcessResumer.LJFF);
        backProcessResumer.getClass();
        jSONObject.put("numActivities", BackProcessResumer.LJI);
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [T, com.ss.android.ugc.aweme.shortvideo.model.MvModel] */
    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS137S1000000_50 aLambdaS137S1000000_50) throws ExecutionException, InterruptedException {
        C20467814wD c20467814wDLIZ;
        List<C2318401FiF> listLIZIZ;
        C2318401FiF c2318401FiF;
        VideoUrlModel videoUrlModel;
        int iLJIIJJI;
        int iLIZLLL;
        String strLIZ;
        String strLIZ2;
        UrlModel urlModelLIZ;
        UrlModel urlModelLIZ2;
        String strLIZJ;
        String strLIZIZ;
        Long l;
        String strLIZIZ2;
        String strLIZ3;
        Long lValueOf;
        WelfareActivity welfareActivityLJIILL;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        boolean zLJIILLIIL = false;
        TemplateResponseItem templateResponseItem = null;
        templateResponseItem = null;
        String strLIZLLL = null;
        templateResponseItem = null;
        templateResponseItem = null;
        templateResponseItem = null;
        templateResponseItem = null;
        Observable templateById$default = IImuseTemplateService.DefaultImpls.getTemplateById$default((IImuseTemplateService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IImuseTemplateService.class)), CollectionsKt__CollectionsJVMKt.listOf(aLambdaS137S1000000_50.s0), 0, 2, null);
        final String mvId = aLambdaS137S1000000_50.s0;
        Intrinsics.checkNotNullParameter(templateById$default, "<this>");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Observable observableDoOnEach = templateById$default.doOnEach(new Observer<CategoryResp>() { // from class: X.1FiG
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C942770aX2.LIZLLL(mvId, "network error", false, -1, "");
            }

            @Override // io.reactivex.Observer
            public final void onNext(CategoryResp categoryResp) {
                int iLIZIZ;
                String strLIZ4;
                C20467814wD c20467814wDLIZ2;
                List<C779590UbK> listLIZ;
                C779590UbK c779590UbK;
                C779600UbL c779600UbLLIZ;
                C20467814wD c20467814wDLIZ3;
                List<C2318401FiF> listLIZIZ2;
                CategoryResp t2 = categoryResp;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (t2.getStatus_code() != 0) {
                    C942770aX2.LIZLLL(mvId, t2.getMessage(), false, Integer.valueOf(t2.getStatus_code()), t2.getLogId());
                    return;
                }
                C2318421FiH c2318421FiHLIZIZ = t2.LIZIZ();
                if (c2318421FiHLIZIZ != null && (c20467814wDLIZ3 = c2318421FiHLIZIZ.LIZ()) != null && (listLIZIZ2 = c20467814wDLIZ3.LIZIZ()) != null && !listLIZIZ2.isEmpty()) {
                    C942770aX2.LIZLLL(mvId, "", true, 0, "");
                    return;
                }
                C2318421FiH c2318421FiHLIZIZ2 = t2.LIZIZ();
                if (c2318421FiHLIZIZ2 != null && (c20467814wDLIZ2 = c2318421FiHLIZIZ2.LIZ()) != null && (listLIZ = c20467814wDLIZ2.LIZ()) != null && (c779590UbK = (C779590UbK) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null && (c779600UbLLIZ = c779590UbK.LIZ()) != null) {
                    iLIZIZ = c779600UbLLIZ.LIZIZ();
                    strLIZ4 = c779600UbLLIZ.LIZ();
                    if (strLIZ4 == null) {
                    }
                    C942770aX2.LIZLLL(mvId, strLIZ4, false, Integer.valueOf(iLIZIZ), t2.getLogId());
                }
                iLIZIZ = 9999;
                strLIZ4 = "filter";
                C942770aX2.LIZLLL(mvId, strLIZ4, false, Integer.valueOf(iLIZIZ), t2.getLogId());
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableDoOnEach, "doOnEach(...)");
        Object obj = observableDoOnEach.toFuture().get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        CategoryResp categoryResp = (CategoryResp) obj;
        Intrinsics.checkNotNullParameter(categoryResp, "<this>");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C2318421FiH c2318421FiHLIZIZ = categoryResp.LIZIZ();
        if (c2318421FiHLIZIZ != null && (c20467814wDLIZ = c2318421FiHLIZIZ.LIZ()) != null && (listLIZIZ = c20467814wDLIZ.LIZIZ()) != null && (c2318401FiF = (C2318401FiF) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null) {
            if (((int) c2318401FiF.LJFF()) == 3) {
                ?? mvModel = new MvModel();
                mvModel.setDesc(c2318401FiF.LIZIZ());
                mvModel.setExtra(c2318401FiF.LIZJ());
                C1342910kwQ c1342910kwQLIZ = c2318401FiF.LIZ();
                if (c1342910kwQLIZ == null || (strLIZ3 = c1342910kwQLIZ.LIZIZ()) == null) {
                    C1342910kwQ c1342910kwQLIZ2 = c2318401FiF.LIZ();
                    if (c1342910kwQLIZ2 != null) {
                        strLIZ3 = c1342910kwQLIZ2.LIZ();
                    } else {
                        strLIZ3 = null;
                    }
                }
                mvModel.setIconUrl(C501950Jfa.LIZ(strLIZ3));
                C2318391FiE c2318391FiELJIIJ = c2318401FiF.LJIIJ();
                if (c2318391FiELJIIJ != null) {
                    zLJIILLIIL = c2318391FiELJIIJ.LJIILLIIL();
                }
                mvModel.setCollected(zLJIILLIIL);
                mvModel.setMvId(String.valueOf(c2318401FiF.LJII()));
                mvModel.setName(c2318401FiF.LJIIIZ());
                C2318391FiE c2318391FiELJIIJ2 = c2318401FiF.LJIIJ();
                if (c2318391FiELJIIJ2 != null) {
                    lValueOf = Long.valueOf(c2318391FiELJIIJ2.LIZLLL());
                } else {
                    lValueOf = null;
                }
                mvModel.setUserCount(lValueOf);
                C2318391FiE c2318391FiELJIIJ3 = c2318401FiF.LJIIJ();
                if (c2318391FiELJIIJ3 != null) {
                    welfareActivityLJIILL = c2318391FiELJIIJ3.LJIILL();
                } else {
                    welfareActivityLJIILL = null;
                }
                mvModel.setWelfareActivity(welfareActivityLJIILL);
                objectRef.element = mvModel;
            } else {
                C2318391FiE c2318391FiELJIIJ4 = c2318401FiF.LJIIJ();
                if (c2318391FiELJIIJ4 != null) {
                    C320240CaB c320240CaBLJIILJJIL = c2318391FiELJIIJ4.LJIILJJIL();
                    Video video = new Video();
                    if (c320240CaBLJIILJJIL != null && (strLIZIZ2 = c320240CaBLJIILJJIL.LIZIZ()) != null && strLIZIZ2.length() != 0) {
                        videoUrlModel = new VideoUrlModel();
                        videoUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLIZIZ2));
                    } else {
                        videoUrlModel = null;
                    }
                    video.setPlayAddr(videoUrlModel);
                    if (c320240CaBLJIILJJIL != null) {
                        iLJIIJJI = c320240CaBLJIILJJIL.LIZJ();
                    } else {
                        iLJIIJJI = c2318401FiF.LJIIJJI();
                    }
                    video.setWidth(iLJIIJJI);
                    if (c320240CaBLJIILJJIL != null) {
                        iLIZLLL = c320240CaBLJIILJJIL.LIZ();
                    } else {
                        iLIZLLL = c2318401FiF.LIZLLL();
                    }
                    video.setHeight(iLIZLLL);
                    C1342910kwQ c1342910kwQLIZ3 = c2318401FiF.LIZ();
                    if (c1342910kwQLIZ3 == null || (strLIZ = c1342910kwQLIZ3.LIZIZ()) == null) {
                        C1342910kwQ c1342910kwQLIZ4 = c2318401FiF.LIZ();
                        if (c1342910kwQLIZ4 != null) {
                            strLIZ = c1342910kwQLIZ4.LIZ();
                        } else {
                            strLIZ = null;
                        }
                    }
                    video.setCover(C501950Jfa.LIZ(strLIZ));
                    C371101Pm c371101PmLJ = c2318391FiELJIIJ4.LJ();
                    if (c371101PmLJ != null) {
                        strLIZ2 = c371101PmLJ.LIZ();
                    } else {
                        strLIZ2 = null;
                    }
                    video.setDynamicCover(C501950Jfa.LIZ(strLIZ2));
                    Music music = new Music();
                    List<Long> listLJIIIZ = c2318391FiELJIIJ4.LJIIIZ();
                    if (listLJIIIZ != null && (l = (Long) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIIZ)) != null) {
                        music.setId(l.longValue());
                    }
                    User user = new User();
                    C1ERB c1erbLIZ = c2318391FiELJIIJ4.LIZ();
                    if (c1erbLIZ != null) {
                        urlModelLIZ = c1erbLIZ.LIZ();
                    } else {
                        urlModelLIZ = null;
                    }
                    user.setAvatarThumb(urlModelLIZ);
                    C1ERB c1erbLIZ2 = c2318391FiELJIIJ4.LIZ();
                    if (c1erbLIZ2 != null) {
                        urlModelLIZ2 = c1erbLIZ2.LIZ();
                    } else {
                        urlModelLIZ2 = null;
                    }
                    user.setAvatarMedium(urlModelLIZ2);
                    C1ERB c1erbLIZ3 = c2318391FiELJIIJ4.LIZ();
                    if (c1erbLIZ3 != null) {
                        strLIZJ = c1erbLIZ3.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    user.setNickname(strLIZJ);
                    C1ERB c1erbLIZ4 = c2318391FiELJIIJ4.LIZ();
                    if (c1erbLIZ4 != null) {
                        strLIZIZ = c1erbLIZ4.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    user.setUid(strLIZIZ);
                    C1ERB c1erbLIZ5 = c2318391FiELJIIJ4.LIZ();
                    if (c1erbLIZ5 != null) {
                        strLIZLLL = c1erbLIZ5.LIZLLL();
                    }
                    user.setSecUid(strLIZLLL);
                    templateResponseItem = new TemplateResponseItem(c2318401FiF.LJII(), user, music, video, c2318401FiF.LJIIIZ(), c2318401FiF.LIZIZ(), c2318401FiF.LJIIIIZZ(), c2318391FiELJIIJ4.LJFF(), c2318391FiELJIIJ4.LIZLLL(), c2318401FiF.LIZJ(), c2318391FiELJIIJ4.LJIILLIIL(), "", -1, c2318401FiF.LJ(), null, null, new ArrayList(), null, null, -1, null, null, 0, null, null, null, null, new ShareInfo());
                }
            }
        }
        C1342130kvA c1342130kvA = new C1342130kvA();
        c1342130kvA.LJIIIIZZ(Integer.valueOf(categoryResp.getStatus_code()));
        c1342130kvA.LJIIIZ(categoryResp.getMessage());
        c1342130kvA.LJI((MvModel) objectRef.element);
        c1342130kvA.LJIIJ(templateResponseItem);
        LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId(categoryResp.getLogId());
        c1342130kvA.LJFF(logPbBean);
        return c1342130kvA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1000000_50(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
