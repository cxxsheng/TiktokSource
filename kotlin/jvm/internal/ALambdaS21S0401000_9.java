package kotlin.jvm.internal;

import X.C0G9Z;
import X.C0GOW;
import X.C2268221DjV;
import X.C416880GGd;
import X.C423120Gbj;
import X.C432630Gr4;
import X.C433100Grp;
import X.InterfaceC432780GrJ;
import X.InterfaceC679930Qey;
import Y.AConsumerS97S0100000_9;
import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic;
import com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService;
import com.ss.android.ugc.aweme.setting.InspirationTabAllMaterialsSupportCollection;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.Category;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.LogPb;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ALambdaS21S0401000_9 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S0401000_9 aLambdaS21S0401000_9) {
        if (!((Ref.BooleanRef) aLambdaS21S0401000_9.l1).element) {
            int size = ((List) aLambdaS21S0401000_9.l2).size();
            ((InterfaceC679930Qey) aLambdaS21S0401000_9.l3).T1(((int) ((aLambdaS21S0401000_9.i4 * 70.0d) / size)) + 30);
            ((C0GOW) aLambdaS21S0401000_9.l0).onProgress(aLambdaS21S0401000_9.i4, size);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S0401000_9 aLambdaS21S0401000_9) {
        Object tag;
        RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic = (RecordInspireBottomPresenterLogic) aLambdaS21S0401000_9.l3;
        TmpMaterialDetail tmpMaterialDetail = (TmpMaterialDetail) aLambdaS21S0401000_9.l2;
        Aweme aweme = (Aweme) aLambdaS21S0401000_9.l0;
        ImageView imageView = recordInspireBottomPresenterLogic.LJI;
        Object obj = null;
        if (imageView != null) {
            tag = imageView.getTag();
        } else {
            tag = null;
        }
        if (tag instanceof Boolean) {
            obj = tag;
        }
        recordInspireBottomPresenterLogic.LJIILIIL(tmpMaterialDetail, aweme, Intrinsics.areEqual(obj, Boolean.TRUE), (ICategory) aLambdaS21S0401000_9.l1, aLambdaS21S0401000_9.i4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS21S0401000_9 aLambdaS21S0401000_9) {
        Object tag;
        RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic = (RecordInspireBottomPresenterLogic) aLambdaS21S0401000_9.l3;
        TmpMaterialDetail tmpMaterialDetail = (TmpMaterialDetail) aLambdaS21S0401000_9.l2;
        Aweme aweme = (Aweme) aLambdaS21S0401000_9.l0;
        DuxTextView duxTextView = recordInspireBottomPresenterLogic.LJIIIZ;
        Object obj = null;
        if (duxTextView != null) {
            tag = duxTextView.getTag();
        } else {
            tag = null;
        }
        if (tag instanceof Boolean) {
            obj = tag;
        }
        recordInspireBottomPresenterLogic.LJIILIIL(tmpMaterialDetail, aweme, Intrinsics.areEqual(obj, Boolean.TRUE), (ICategory) aLambdaS21S0401000_9.l1, aLambdaS21S0401000_9.i4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS21S0401000_9 aLambdaS21S0401000_9) {
        Bundle bundle = new Bundle();
        Category category = (Category) aLambdaS21S0401000_9.l2;
        int i = aLambdaS21S0401000_9.i4;
        RecordInspireModel recordInspireModel = (RecordInspireModel) aLambdaS21S0401000_9.l3;
        bundle.putString("mv_source", "mv_list");
        bundle.putString("mv_tab", category.getName());
        bundle.putString("content_type", "jianying_mv");
        bundle.putString("category_name", category.getName());
        bundle.putInt("mv_location", i + 1);
        bundle.putLong("mv_click_start_time", System.currentTimeMillis());
        bundle.putString("mv_enter_method", "cut_button");
        bundle.putParcelable("extra_record_inspire_model", recordInspireModel);
        InterfaceC432780GrJ interfaceC432780GrJ = C432630Gr4.LIZIZ;
        if (interfaceC432780GrJ != null) {
            interfaceC432780GrJ.LIZJ((Activity) aLambdaS21S0401000_9.l0, (NewMvItem) aLambdaS21S0401000_9.l1, AFLambdaS362S0000000_9.get$arr$(328), "cut_button", bundle);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS21S0401000_9 aLambdaS21S0401000_9) {
        ((InfiniAILivePhotoComponent) aLambdaS21S0401000_9.l3).x0(C416880GGd.LIZIZ((AigcProcessTaskInfoResponse) aLambdaS21S0401000_9.l1));
        InfiniAILivePhotoComponent infiniAILivePhotoComponent = (InfiniAILivePhotoComponent) aLambdaS21S0401000_9.l3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[dealAigcQueryResult] onAllTaskResult have wrong state, status: ");
        sb.append(aLambdaS21S0401000_9.i4);
        sb.append(", result: ");
        sb.append((LocalAigcProcessResponse) aLambdaS21S0401000_9.l2);
        sb.append(", error: ");
        sb.append((Exception) aLambdaS21S0401000_9.l0);
        infiniAILivePhotoComponent.I0(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS21S0401000_9 aLambdaS21S0401000_9) {
        Object tag;
        boolean z;
        boolean z2;
        final RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic = (RecordInspireBottomPresenterLogic) aLambdaS21S0401000_9.l3;
        final TmpMaterialDetail tmpMaterialDetail = (TmpMaterialDetail) aLambdaS21S0401000_9.l2;
        final Aweme aweme = (Aweme) aLambdaS21S0401000_9.l0;
        int type = tmpMaterialDetail.getType();
        DuxTextView duxTextView = ((RecordInspireBottomPresenterLogic) aLambdaS21S0401000_9.l3).LJIIIZ;
        Object obj = null;
        if (duxTextView != null) {
            tag = duxTextView.getTag();
        } else {
            tag = null;
        }
        if (tag instanceof Boolean) {
            obj = tag;
        }
        final boolean zAreEqual = Intrinsics.areEqual(obj, Boolean.TRUE);
        final ICategory iCategory = (ICategory) aLambdaS21S0401000_9.l1;
        int i = aLambdaS21S0401000_9.i4;
        recordInspireBottomPresenterLogic.getClass();
        TemplateResponseItem template = tmpMaterialDetail.getTemplate();
        if (template != null) {
            final long id = template.getId();
            if (!zAreEqual) {
                z = true;
            } else {
                z = false;
            }
            try {
                recordInspireBottomPresenterLogic.LJIILJJIL(z);
                C0G9Z c0g9zLJJIJIIJIL = C2268221DjV.LIZ().LJJIJIIJIL();
                String strValueOf = String.valueOf(id);
                if (!zAreEqual) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c0g9zLJJIJIIJIL.collectPixelPlasticTemplate(strValueOf, type, z2, new Function1<C423120Gbj, Unit>() { // from class: com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic$togglePixelTemplateCollect$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C423120Gbj c423120Gbj) {
                        C423120Gbj it = c423120Gbj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (it.LIZJ() != 0) {
                            recordInspireBottomPresenterLogic.LJIILJJIL(zAreEqual);
                            recordInspireBottomPresenterLogic.LJIIL(zAreEqual);
                        } else {
                            C2268221DjV.LIZ().LJJJJLI().setCollectionChanged(true);
                            C433100Grp.LIZ(id, !zAreEqual);
                            recordInspireBottomPresenterLogic.LJIIL(!zAreEqual);
                            recordInspireBottomPresenterLogic.LJII(true ^ zAreEqual, tmpMaterialDetail, aweme, iCategory);
                        }
                        return Unit.INSTANCE;
                    }
                }, new ALambdaS80S0110000_9(recordInspireBottomPresenterLogic, zAreEqual, 10));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ins1.de.rec101", "togglePixelTemplateCollect", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            RecordInspireBottomPresenterLogic.LJIIIIZZ(recordInspireBottomPresenterLogic, iCategory, i, tmpMaterialDetail, "favorite_icon");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS21S0401000_9 aLambdaS21S0401000_9) {
        Object tag;
        TmpMaterialDetail tmpMaterialDetail;
        final int i;
        Observable<C423120Gbj> observableObserveOn;
        final RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic = (RecordInspireBottomPresenterLogic) aLambdaS21S0401000_9.l3;
        final TmpMaterialDetail tmpMaterialDetail2 = (TmpMaterialDetail) aLambdaS21S0401000_9.l2;
        final Aweme aweme = (Aweme) aLambdaS21S0401000_9.l0;
        int type = tmpMaterialDetail2.getType();
        DuxTextView duxTextView = ((RecordInspireBottomPresenterLogic) aLambdaS21S0401000_9.l3).LJIIIZ;
        Object obj = null;
        if (duxTextView != null) {
            tag = duxTextView.getTag();
        } else {
            tag = null;
        }
        if (tag instanceof Boolean) {
            obj = tag;
        }
        final boolean zAreEqual = Intrinsics.areEqual(obj, Boolean.TRUE);
        final ICategory iCategory = (ICategory) aLambdaS21S0401000_9.l1;
        int i2 = aLambdaS21S0401000_9.i4;
        recordInspireBottomPresenterLogic.getClass();
        TemplateResponseItem template = tmpMaterialDetail2.getTemplate();
        if (template != null) {
            final long id = template.getId();
            try {
                if (type == InspirationMaterialType.VideoTemplatePixel.getType()) {
                    i = 14;
                } else if (InspirationTabAllMaterialsSupportCollection.getEnable()) {
                    i = 1;
                } else {
                    i = 13;
                }
                boolean z = !zAreEqual;
                recordInspireBottomPresenterLogic.LJIILJJIL(z);
                observableObserveOn = ((IToolsTemplateService) recordInspireBottomPresenterLogic.LJIILL.getValue()).collectTemplate(id, i, z ? 1 : 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                tmpMaterialDetail = tmpMaterialDetail2;
            } catch (Throwable th) {
                th = th;
                tmpMaterialDetail = tmpMaterialDetail2;
            }
            try {
                Result.m1866constructorimpl(observableObserveOn.subscribe(new AConsumerS97S0100000_9((Function1) new Function1<C423120Gbj, Unit>() { // from class: com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic$toggleTemplateCollect$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C423120Gbj c423120Gbj) {
                        String imprId;
                        C423120Gbj c423120Gbj2 = c423120Gbj;
                        if (c423120Gbj2.LIZJ() != 0) {
                            recordInspireBottomPresenterLogic.LJIILJJIL(zAreEqual);
                            recordInspireBottomPresenterLogic.LJIIL(zAreEqual);
                            RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic2 = recordInspireBottomPresenterLogic;
                            String strValueOf = String.valueOf(id);
                            int i3 = i;
                            boolean z2 = !zAreEqual;
                            Integer numValueOf = Integer.valueOf(c423120Gbj2.LIZJ());
                            String strLIZLLL = c423120Gbj2.LIZLLL();
                            LogPb logPbLIZIZ = c423120Gbj2.LIZIZ();
                            if (logPbLIZIZ != null) {
                                imprId = logPbLIZIZ.getImprId();
                            } else {
                                imprId = null;
                            }
                            recordInspireBottomPresenterLogic2.getClass();
                            CreativeMonitorExperiment.LJII("mv_template_collection_error_state", new RecordInspireBottomPresenterLogic$monitorCollect$1(false, numValueOf, strLIZLLL, imprId, strValueOf, i3, z2));
                        } else {
                            RecordInspireBottomPresenterLogic.LJIIIZ(recordInspireBottomPresenterLogic, true, String.valueOf(id), i, !zAreEqual, null, null, 112);
                            C2268221DjV.LIZ().LJJJJLI().setCollectionChanged(true);
                            recordInspireBottomPresenterLogic.LJIIL(!zAreEqual);
                            recordInspireBottomPresenterLogic.LJII(!zAreEqual, tmpMaterialDetail2, aweme, iCategory);
                        }
                        return Unit.INSTANCE;
                    }
                }, 31), new AConsumerS97S0100000_9((Function1) new ALambdaS0S0111100_9(recordInspireBottomPresenterLogic, zAreEqual, id, i, 0), 31)));
            } catch (Throwable th2) {
                th = th2;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ins1.de.rec101", "tog1temcol1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                RecordInspireBottomPresenterLogic.LJIIIIZZ(recordInspireBottomPresenterLogic, iCategory, i2, tmpMaterialDetail, "favorite_icon");
                return Unit.INSTANCE;
            }
            RecordInspireBottomPresenterLogic.LJIIIIZZ(recordInspireBottomPresenterLogic, iCategory, i2, tmpMaterialDetail, "favorite_icon");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0401000_9(Activity activity, NewMvItem newMvItem, Category category, int i, RecordInspireModel recordInspireModel, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = activity;
        this.l1 = newMvItem;
        this.l2 = category;
        this.i4 = i;
        this.l3 = recordInspireModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0401000_9(InfiniAILivePhotoComponent infiniAILivePhotoComponent, AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse, int i, LocalAigcProcessResponse localAigcProcessResponse, Exception exc, int i2) {
        super(0);
        this.$t = i2;
        this.l3 = infiniAILivePhotoComponent;
        this.l1 = aigcProcessTaskInfoResponse;
        this.i4 = i;
        this.l2 = localAigcProcessResponse;
        this.l0 = exc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S0401000_9(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, List<String> list, InterfaceC679930Qey interfaceC679930Qey, int i, C0GOW<List<AICreationCheckResult>> c0gow) {
        super(0);
        this.$t = c0gow;
        this.l1 = booleanRef;
        this.l2 = booleanRef2;
        this.l3 = list;
        this.i4 = interfaceC679930Qey;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0401000_9(RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic, TmpMaterialDetail tmpMaterialDetail, Aweme aweme, ICategory iCategory, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l3 = recordInspireBottomPresenterLogic;
        this.l2 = tmpMaterialDetail;
        this.l0 = aweme;
        this.l1 = iCategory;
        this.i4 = i;
    }
}
