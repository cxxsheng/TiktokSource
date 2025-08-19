package com.ss.android.ugc.gamora.editor.toolbar.optimize.config;

import X.C0RDW;
import X.C0S1H;
import X.C0S81;
import X.C0S9C;
import X.C1097490eYa;
import X.C1112660ex3;
import X.C1377880lqp;
import X.C1776250wDM;
import X.C1G59;
import X.C2325508x8;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C720670S8o;
import X.C765450Ttc;
import X.InterfaceC716300RwX;
import Y.AObjectS154S0100000_16;
import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import cn.everphoto.model.EpTemplate;
import cn.everphoto.model.TemplateResponseItem;
import cn.everphoto.template_panel.model.EpTemplateWrapper;
import cn.everphoto.template_panel.viewModel.CutSameMaterialViewModel;
import cn.everphoto.template_panel.viewModel.CutSameTemplateViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.cutsame.cut_android.TemplateSource;
import com.bytedance.ies.cutsame.effectfetcher.EffectManagerSingleton;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoSegment;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.smartmovie.TemplateDavinciHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.smartvideo.SVMediaItem;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS11S0101100_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public class ChangeMaterialsConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] y;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13906m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680160QfL q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13907t;
    public final C0S9C u;
    public boolean v;
    public final AObjectS154S0100000_16 w;
    public final AObjectS155S0100000_17 x;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public int LJJIIZI() {
        return R.string.__res_0x7f1129ec;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public int LJJIJIIJI() {
        return R.drawable.__res_0x7f083327;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public int LJJJ() {
        return R.string.__res_0x7f1129ec;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.CHANGE_MATERIALS;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f13906m;
    }

    public final InterfaceC716300RwX LJJJJI() {
        return (InterfaceC716300RwX) this.p.getValue(this, y[1]);
    }

    public final CutSameMaterialViewModel LJJJJIZL() {
        return (CutSameMaterialViewModel) this.s.getValue();
    }

    public final CutSameTemplateViewModel LJJJJJ() {
        return (CutSameTemplateViewModel) this.r.getValue();
    }

    public final VideoPublishEditModel LJJJJJL() {
        return (VideoPublishEditModel) this.o.getValue(this, y[0]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public boolean LJJJI() {
        if (VideoPublishEditModelExtKt.LJZL(LJJJJJL()) && this.v) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public void LJIIL() {
        MutableLiveData mutableLiveDataBd1 = LJIIJ().bd1(LJJIJIL());
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.w);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(LJJIJIL());
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.x);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChangeMaterialsConfig.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChangeMaterialsConfig.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChangeMaterialsConfig.class, "editCutSameApi", "getEditCutSameApi()Lcom/ss/android/ugc/gamora/editor/cutsame/api/EditCutSameApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        AFLambdaS387S0000000_29 interceptor = AFLambdaS387S0000000_29.get$arr$(439);
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        EffectManagerSingleton.LJ = interceptor;
        TemplateDavinciHelper.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public void onClick(View view) {
        Object objCreateFailure;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if ((num == null || num.intValue() != 0) && ((C1377880lqp) this.f13907t.getValue()).h) {
            C0S1H c0s1h = (C0S1H) LJJJJI().Ll().getValue();
            if (c0s1h != null && c0s1h.getSurfaceView() != null) {
                int smartVideoType = LJJJJJL().getSmartVideoType();
                ArrayList<EpTemplate> arrayList = (ArrayList) GsonProtectorUtils.fromJson(C2325508x8.LIZIZ(), LJJJJJL().getSmartVideoModel().getSvRecommendTemplateList(), new TypeToken<ArrayList<EpTemplate>>() { // from class: X.0S8m
                }.getType());
                LJJJJJ().n = arrayList;
                if (smartVideoType != -1) {
                    try {
                        objCreateFailure = (EpTemplate) C2325508x8.LIZIZ().fromJson(LJJJJJL().getSmartVideoModel().getSvSelectedTemplate(), EpTemplate.class);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.to.opt.con1.cha78", "clcutsam", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1873isSuccessimpl(objCreateFailure)) {
                        EpTemplate epTemplate = (EpTemplate) objCreateFailure;
                        LJJJJJ().fl1(new EpTemplateWrapper(epTemplate, "", false, 0, false, null));
                        CreativeMonitorExperiment.LJII("click_edit_mv_entrance", new ALambdaS11S0101100_16(this, epTemplate.getMergedTemplateItem().getTemplateId(), smartVideoType, 4));
                        List<SVMediaItem> svSelectedTemplateMediaItemList = LJJJJJL().getSmartVideoModel().getSvSelectedTemplateMediaItemList();
                        Intrinsics.checkNotNullExpressionValue(svSelectedTemplateMediaItemList, "getSvSelectedTemplateMediaItemList(...)");
                        ArrayList<MediaItem> arrayListLIZ = C1097490eYa.LIZ(svSelectedTemplateMediaItemList);
                        List<TextItem> list = (List) GsonProtectorUtils.fromJson(C2325508x8.LIZIZ(), LJJJJJL().getSmartVideoModel().getSvSelectedTemplateTextItemList(), new TypeToken<List<TextItem>>() { // from class: X.0S8l
                        }.getType());
                        CutSameMaterialViewModel cutSameMaterialViewModelLJJJJIZL = LJJJJIZL();
                        cutSameMaterialViewModelLJJJJIZL.getClass();
                        Intrinsics.checkNotNullParameter(arrayListLIZ, "<set-?>");
                        cutSameMaterialViewModelLJJJJIZL.c = arrayListLIZ;
                        CutSameMaterialViewModel cutSameMaterialViewModelLJJJJIZL2 = LJJJJIZL();
                        Intrinsics.checkNotNull(list);
                        cutSameMaterialViewModelLJJJJIZL2.getClass();
                        Intrinsics.checkNotNullParameter(list, "<set-?>");
                        cutSameMaterialViewModelLJJJJIZL2.d = list;
                        if (LJI() != null) {
                            Intrinsics.checkNotNull(epTemplate);
                            final List<MediaItem> listAl1 = LJJJJIZL().al1();
                            final List<TextItem> listBl1 = LJJJJIZL().bl1();
                            TemplateResponseItem cutSameInfo = epTemplate.getMergedTemplateItem().getCutSameInfo();
                            if (cutSameInfo != null) {
                                C765450Ttc.LIZ(LJI(), LJJJJJ().Yk1(), cutSameInfo, new C1112660ex3() { // from class: X.0lqs
                                    @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.PrepareListener
                                    public final void onPreSuccess(TemplateModel templateModel) {
                                        TemplateSource templateSource = this.LIZ;
                                        if (templateSource != null) {
                                            List<MediaItem> list2 = listAl1;
                                            List<TextItem> list3 = listBl1;
                                            List<VideoSegment> listLLJJIJIIJIL = templateSource.LLJJIJIIJIL();
                                            Intrinsics.checkNotNullExpressionValue(listLLJJIJIIJIL, "getVideoSegment(...)");
                                            templateSource.LLJJLIIIJLLLLLLLZ(C1113650eye.LIZ(listLLJJIJIIJIL, list2));
                                            templateSource.LLJJL(C1113650eye.LIZIZ(list3));
                                        }
                                    }

                                    @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.PrepareListener
                                    public final void onSuccess(TemplateModel templateModel) {
                                        this.LJ.getClass();
                                        this.LJ.LJJJJJ().j = templateModel;
                                        this.LJ.LJJJJJ().p = templateModel;
                                    }

                                    @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                                    public final void onPreSuccess(NLETemplateModel nLETemplateModel) {
                                        if (nLETemplateModel != null) {
                                            C1095240eUx.LIZJ(nLETemplateModel, this.LJ.LJI(), C567970M9g.LIZ(listAl1));
                                            C1095240eUx.LIZLLL(nLETemplateModel, C567970M9g.LIZ(listBl1));
                                        }
                                    }

                                    @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                                    public final void onSuccess(NLETemplateModel nLETemplateModel) {
                                        this.LJ.LJJJJJ().k = nLETemplateModel;
                                        this.LJ.LJJJJJ().q = nLETemplateModel;
                                        this.LJ.getClass();
                                    }

                                    @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener, com.bytedance.ies.cutsame.cut_android.PrepareListener
                                    public final void onError(int i, String str) {
                                        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("prepare fail,code =");
                                        sb.append(i);
                                        sb.append(",msg = ");
                                        sb.append(str);
                                        C1G59.LJII(c1776250wDM, "CutSameAccess", StringBuilderCache.release(sb));
                                    }
                                }, null, false, 3);
                            }
                            LJJJJ(c0s1h, smartVideoType, arrayList, epTemplate);
                        } else {
                            return;
                        }
                    }
                    Result.m1865boximpl(objCreateFailure);
                    return;
                }
                CreativeMonitorExperiment.LJII("click_edit_mv_entrance", new ALambdaS11S0101100_16(this, -1L, smartVideoType, 4));
                LJJJJ(c0s1h, smartVideoType, arrayList, null);
                return;
            }
            C1G59.LJII(C1776250wDM.LIZIZ, "CutSameAccess", "editor or surfaceView is null !!!");
        }
    }

    public ChangeMaterialsConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f13906m = diContainer;
        this.n = lifecycleOwner;
        C720670S8o.LIZ = false;
        this.o = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.p = C680170QfM.LIZ(diContainer, InterfaceC716300RwX.class);
        this.q = C680170QfM.LIZIZ(diContainer, C0S81.class);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1054));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1052));
        this.f13907t = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1053));
        this.u = new C0S9C();
        this.v = true;
        this.w = new AObjectS154S0100000_16(this, 44);
        this.x = new AObjectS155S0100000_17(this, 155);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJ(X.C0S1H r26, int r27, java.util.ArrayList<cn.everphoto.model.EpTemplate> r28, cn.everphoto.model.EpTemplate r29) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.toolbar.optimize.config.ChangeMaterialsConfig.LJJJJ(X.0S1H, int, java.util.ArrayList, cn.everphoto.model.EpTemplate):void");
    }
}
