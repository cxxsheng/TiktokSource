package kotlin.jvm.internal;

import X.C098S;
import X.C0L4K;
import X.C1875260yn3;
import X.C1875430ynK;
import X.C1875580ynZ;
import X.C1875930yo8;
import X.C1875980yoD;
import X.C425170Gf2;
import X.C432460Gqn;
import X.C545170LJo;
import X.C756170Tee;
import X.InterfaceC1876150yoU;
import Y.ACallableS130S0200000_37;
import Y.ACallableS424S0100000_37;
import android.content.Intent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.AlbumOneClickFilmingReuseTarotFeature;
import com.ss.android.ugc.aweme.property.ExtractFeatureOptV2;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.AlbumAutoFilmChosenResultImpl;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.album.AlbumAutoFilmDataRepo;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.album.AlbumAutoFilmDownloadResource;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.template.TemplateMob;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS7S0302000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class ALambdaS7S0302000_37 extends Lambda implements Function2 {
    public final int $t;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0302000_37 aLambdaS7S0302000_37, Object obj, Object obj2) {
        C1875980yoD downloadResult = (C1875980yoD) obj;
        C1875930yo8 adjustTemplateList = (C1875930yo8) obj2;
        Intrinsics.checkNotNullParameter(downloadResult, "downloadResult");
        Intrinsics.checkNotNullParameter(adjustTemplateList, "adjustTemplateList");
        int i = downloadResult.LIZIZ;
        if (i != 0) {
            if (i != 1) {
                if (i == 3) {
                    TemplateMob.LIZJ(1, 0, null);
                    ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0302000_37.l2).LJIIJ().updateErrorUI("模版应用失败，请重新选择相册内容", true);
                    ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0302000_37.l2).LJIIIZ().setResourceSize(((InterfaceC1876150yoU) ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0302000_37.l2).g.getValue()).LJIIL((CKGenericTemplateModel) CollectionsKt___CollectionsKt.firstOrNull((List) adjustTemplateList.LIZLLL)));
                    AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl = (AlbumAutoFilmChosenResultImpl) aLambdaS7S0302000_37.l2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download fail msg");
                    sb.append(downloadResult.LJ);
                    albumAutoFilmChosenResultImpl.LJIIL(-6, 4, aLambdaS7S0302000_37.i4, aLambdaS7S0302000_37.i3, StringBuilderCache.release(sb));
                }
            } else {
                ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0302000_37.l2).LJIIIZ().setTemplateHitCache(1);
                ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0302000_37.l2).LJIIIZ().setTimestampDownloadFirstEnd(((AlbumAutoFilmChosenResultImpl) aLambdaS7S0302000_37.l2).LJIIIZ().getTimestampDownloadFirstStart());
                ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0302000_37.l2).LJIIIZ().setResourceSize(((InterfaceC1876150yoU) ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0302000_37.l2).g.getValue()).LJIIL((CKGenericTemplateModel) CollectionsKt___CollectionsKt.firstOrNull((List) adjustTemplateList.LIZLLL)));
                TemplateMob.LIZJ(0, 1, null);
                ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0302000_37.l2).LJIIJJI(adjustTemplateList, (List) aLambdaS7S0302000_37.l1, (Intent) aLambdaS7S0302000_37.l0);
            }
        } else {
            TemplateMob.LIZJ(0, 0, null);
            ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0302000_37.l2).LJIIIZ().setTimestampDownloadFirstEnd(System.currentTimeMillis());
            ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0302000_37.l2).LJIIIZ().setResourceSize(((InterfaceC1876150yoU) ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0302000_37.l2).g.getValue()).LJIIL((CKGenericTemplateModel) CollectionsKt___CollectionsKt.firstOrNull((List) adjustTemplateList.LIZLLL)));
            ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0302000_37.l2).LJIIJJI(adjustTemplateList, (List) aLambdaS7S0302000_37.l1, (Intent) aLambdaS7S0302000_37.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0302000_37 aLambdaS7S0302000_37, Object obj, Object obj2) {
        Object next;
        final List list = (List) obj;
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((AlbumAutoFilmChosenResultImpl) aLambdaS7S0302000_37.l2).LJIIIZ().setTimestampTarotProcessEnd(System.currentTimeMillis());
        final AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl = (AlbumAutoFilmChosenResultImpl) aLambdaS7S0302000_37.l2;
        List list2 = (List) aLambdaS7S0302000_37.l1;
        final Intent intent = (Intent) aLambdaS7S0302000_37.l0;
        final int i = aLambdaS7S0302000_37.i4;
        final int i2 = aLambdaS7S0302000_37.i3;
        if (albumAutoFilmChosenResultImpl.LJII()) {
            if (list.isEmpty() && msg.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PresetSmartVideoChosenResultImpl materialTarotTask error tarotMedia");
                sb.append(list.size());
                sb.append(" selectMediaModel");
                sb.append(list2.size());
                sb.append(" error");
                sb.append(msg);
                C545170LJo.LIZ(StringBuilderCache.release(sb));
                albumAutoFilmChosenResultImpl.LJIIJ().updateErrorUI("找不到原素材，无法使用模板", true);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tarot exception ");
                sb2.append(msg);
                albumAutoFilmChosenResultImpl.LJIIL(-80, 1, i, i2, StringBuilderCache.release(sb2));
            } else if (list.size() != list2.size()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("PresetSmartVideoChosenResultImpl materialTarotTask size not equal, tarotMedia");
                sb3.append(list.size());
                sb3.append(" selectMediaModel");
                sb3.append(list2.size());
                C545170LJo.LIZ(StringBuilderCache.release(sb3));
                albumAutoFilmChosenResultImpl.LJIIJ().updateErrorUI("找不到原素材，无法使用模板", true);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("size not equal, tarotMedia");
                sb4.append(list.size());
                sb4.append(" selectMediaModel");
                sb4.append(list2.size());
                albumAutoFilmChosenResultImpl.LJIIL(-4, 1, i, i2, StringBuilderCache.release(sb4));
            } else {
                if (!TemplateMob.LJ) {
                    TemplateMob.LIZ("prepare_resource");
                    try {
                        List list3 = (List) ((LinkedHashMap) TemplateMob.LIZ).get(TemplateMob.LIZIZ);
                        Unit unit = null;
                        if (list3 != null) {
                            Iterator it = list3.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "prepare_resource")) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                            if (c425170Gf2 != null) {
                                C0L4K c0l4k = new C0L4K(null, null, 2047);
                                c0l4k.LIZ = "fetch_list";
                                c0l4k.LJ = -1;
                                c0l4k.LIZJ = System.currentTimeMillis();
                                c425170Gf2.LJI.put("fetch_list", c0l4k);
                                unit = Unit.INSTANCE;
                            }
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "startFetchListNode", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                AlbumAutoFilmDataRepo albumAutoFilmDataRepo = new AlbumAutoFilmDataRepo(list, (C1875260yn3) albumAutoFilmChosenResultImpl.l.getValue());
                albumAutoFilmChosenResultImpl.LJIIJ().updateProgressStatus(2);
                Function1<C1875930yo8, Unit> function1 = new Function1<C1875930yo8, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.AlbumAutoFilmChosenResultImpl$startStepTwoFetchTemplateList$fetchCallback$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C1875930yo8 c1875930yo8) {
                        Boolean boolValueOf;
                        Boolean boolValueOf2;
                        CKGenericTemplateModel cKGenericTemplateModel;
                        C1875930yo8 dataResult = c1875930yo8;
                        Intrinsics.checkNotNullParameter(dataResult, "dataResult");
                        int i3 = dataResult.LIZ;
                        if (i3 != 0) {
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    TemplateMob.LIZLLL(1, dataResult.LIZLLL.size(), "other");
                                    albumAutoFilmChosenResultImpl.LJIILIIL(4, dataResult.LIZLLL.size(), i, i2, "other");
                                    albumAutoFilmChosenResultImpl.LJIIJ().updateErrorUI("当前无匹配模板，请重新选择相册内容", true);
                                    albumAutoFilmChosenResultImpl.LJIIL(dataResult.LIZJ, 2, i, i2, "recommend list fetch other");
                                } else {
                                    TemplateMob.LIZLLL(2, dataResult.LIZLLL.size(), null);
                                    albumAutoFilmChosenResultImpl.LJIILIIL(3, dataResult.LIZLLL.size(), i, i2, "cancel");
                                    albumAutoFilmChosenResultImpl.LJIIJ().updateErrorUI("当前无匹配模板，请重新选择相册内容", true);
                                    albumAutoFilmChosenResultImpl.LJIIL(dataResult.LIZJ, 2, i, i2, "recommend list fetch cancel");
                                }
                            } else {
                                TemplateMob.LIZLLL(1, dataResult.LIZLLL.size(), dataResult.LIZIZ);
                                AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl2 = albumAutoFilmChosenResultImpl;
                                int size = dataResult.LIZLLL.size();
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("error ");
                                sb5.append(dataResult.LIZIZ);
                                albumAutoFilmChosenResultImpl2.LJIILIIL(2, size, i, i2, StringBuilderCache.release(sb5));
                                albumAutoFilmChosenResultImpl.LJIIJ().updateErrorUI("当前无匹配模板，请重新选择相册内容", true);
                                AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl3 = albumAutoFilmChosenResultImpl;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("recommend list fetch fail msg:");
                                sb6.append(dataResult.LIZIZ);
                                albumAutoFilmChosenResultImpl3.LJIIL(dataResult.LIZJ, 2, i, i2, StringBuilderCache.release(sb6));
                            }
                        } else {
                            albumAutoFilmChosenResultImpl.LJIILIIL(1, dataResult.LIZLLL.size(), i, i2, "");
                            if (!dataResult.LIZLLL.isEmpty()) {
                                if (albumAutoFilmChosenResultImpl.LJI()) {
                                    CKGenericTemplateModel cKGenericTemplateModel2 = (CKGenericTemplateModel) CollectionsKt___CollectionsKt.firstOrNull((List) dataResult.LIZLLL);
                                    if (cKGenericTemplateModel2 != null) {
                                        boolValueOf = Boolean.valueOf(ExtensionKt.LIZIZ(cKGenericTemplateModel2));
                                    } else {
                                        boolValueOf = null;
                                    }
                                    if (C098S.LIZ(boolValueOf)) {
                                        CKGenericTemplateModel cKGenericTemplateModel3 = (CKGenericTemplateModel) CollectionsKt___CollectionsKt.firstOrNull((List) dataResult.LIZLLL);
                                        if (cKGenericTemplateModel3 != null) {
                                            boolValueOf2 = Boolean.valueOf(C432460Gqn.LIZ(cKGenericTemplateModel3));
                                        } else {
                                            boolValueOf2 = null;
                                        }
                                        if (C098S.LIZ(boolValueOf2) && (cKGenericTemplateModel = albumAutoFilmChosenResultImpl.n) != null) {
                                            dataResult.LJFF = cKGenericTemplateModel;
                                            CollectionsKt__MutableCollectionsKt.removeFirst(dataResult.LIZLLL);
                                            List<CKGenericTemplateModel> list4 = dataResult.LIZLLL;
                                            CKGenericTemplateModel cKGenericTemplateModel4 = albumAutoFilmChosenResultImpl.n;
                                            Intrinsics.checkNotNull(cKGenericTemplateModel4);
                                            list4.add(0, cKGenericTemplateModel4);
                                        }
                                    }
                                }
                                TemplateMob.LIZLLL(0, dataResult.LIZLLL.size(), null);
                                AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl4 = albumAutoFilmChosenResultImpl;
                                List<C756170Tee> list5 = list;
                                Intent intent2 = intent;
                                int i4 = i;
                                int i5 = i2;
                                if (albumAutoFilmChosenResultImpl4.LJII()) {
                                    albumAutoFilmChosenResultImpl4.LJIIJ().updateProgressStatus(3);
                                    albumAutoFilmChosenResultImpl4.LJIIIZ().setTimestampDownloadFirstStart(System.currentTimeMillis());
                                    TemplateMob.LJIJI();
                                    new AlbumAutoFilmDownloadResource((InterfaceC1876150yoU) albumAutoFilmChosenResultImpl4.g.getValue()).LIZ(dataResult, albumAutoFilmChosenResultImpl4.LJIIIZ(), new ALambdaS7S0302000_37(albumAutoFilmChosenResultImpl4, list5, intent2, i4, i5, 1));
                                    Task.callInBackground(new ACallableS130S0200000_37(albumAutoFilmChosenResultImpl4, dataResult, 6));
                                }
                            } else {
                                C545170LJo.LIZ("PresetSmartVideoChosenResultImpl onChosenResult recommend list fetch data is empty");
                                TemplateMob.LIZLLL(1, dataResult.LIZLLL.size(), "recommend list fetch data is empty");
                                albumAutoFilmChosenResultImpl.LJIIJ().updateErrorUI("当前无匹配模板，请重新选择相册内容", true);
                                albumAutoFilmChosenResultImpl.LJIIL(-5, 2, i, i2, "recommend list fetch data is empty");
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (((Boolean) AlbumOneClickFilmingReuseTarotFeature.LIZ.getValue()).booleanValue() && ExtractFeatureOptV2.LIZ()) {
                    C545170LJo.LIZ("SmartVideoDataRepo, start to handle tarot feature result");
                    albumAutoFilmChosenResultImpl.LJIIIZ().setTimestampStartListAllStart(System.currentTimeMillis());
                    albumAutoFilmChosenResultImpl.LJIIIZ().setTimestampStartFetchListFeatureStart(System.currentTimeMillis());
                    albumAutoFilmChosenResultImpl.LJIIIZ().setUseTarotFeatureExtract(1);
                    ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
                    Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor(...)");
                    Future futureSubmit = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor.submit(new ACallableS424S0100000_37(albumAutoFilmChosenResultImpl, 4));
                    Intrinsics.checkNotNullExpressionValue(futureSubmit, "submit(...)");
                    try {
                        try {
                            C1875430ynK c1875430ynK = (C1875430ynK) futureSubmit.get(ABManager.getInstance().getLongValue(true, "album_one_click_reuse_tarot_feature_timeout", 31744, 5000L), TimeUnit.MILLISECONDS);
                            albumAutoFilmChosenResultImpl.LJIIIZ().setTimestampStartFetchListFeatureEnd(System.currentTimeMillis());
                            if (c1875430ynK.LIZ) {
                                albumAutoFilmChosenResultImpl.LJIIIZ().setTarotFeatureExtractFail(0);
                                albumAutoFilmChosenResultImpl.LJIIIZ().setTarotFeatureExtractTimeout(0);
                                albumAutoFilmDataRepo.LIZIZ(c1875430ynK.LIZIZ, albumAutoFilmChosenResultImpl.a, c1875430ynK.LIZJ, albumAutoFilmChosenResultImpl.LJIIIZ(), function1);
                                albumAutoFilmChosenResultImpl.LJIIIZ().setGenericFeatureMobParams(C1875580ynZ.LIZIZ(c1875430ynK.LIZIZ));
                            } else {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("SmartVideoDataRepo, tarot extracted feature failed, select size: ");
                                sb5.append(list2.size());
                                sb5.append(", featureBeanList size: ");
                                sb5.append(c1875430ynK.LIZIZ.size());
                                sb5.append(",\nand then fetchRecommendPanel with old func");
                                C545170LJo.LIZ(StringBuilderCache.release(sb5));
                                albumAutoFilmChosenResultImpl.LJIIIZ().setTarotFeatureExtractFail(1);
                                albumAutoFilmDataRepo.LIZ(albumAutoFilmChosenResultImpl.a, albumAutoFilmChosenResultImpl.LJIIIZ(), function1);
                            }
                        } catch (TimeoutException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.pix.sma.alb11", "ststetwofettemli", "java/util/concurrent/TimeoutException", ProfileManager.VERSION);
                            albumAutoFilmChosenResultImpl.LJIIIZ().setTarotFeatureExtractTimeout(1);
                            C545170LJo.LIZ("SmartVideoDataRepo, tarot feature task timeout! fetchRecommendPanel with old func");
                            albumAutoFilmDataRepo.LIZ(albumAutoFilmChosenResultImpl.a, albumAutoFilmChosenResultImpl.LJIIIZ(), function1);
                        }
                    } finally {
                        executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor.shutdown();
                    }
                } else {
                    albumAutoFilmChosenResultImpl.LJIIIZ().setUseTarotFeatureExtract(0);
                    albumAutoFilmDataRepo.LIZ(albumAutoFilmChosenResultImpl.a, albumAutoFilmChosenResultImpl.LJIIIZ(), function1);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S0302000_37(AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl, AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl2, List<? extends MediaModel> list, Intent intent, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l2 = albumAutoFilmChosenResultImpl;
        this.l1 = albumAutoFilmChosenResultImpl2;
        this.l0 = list;
        this.i4 = intent;
        this.i3 = i;
    }
}
