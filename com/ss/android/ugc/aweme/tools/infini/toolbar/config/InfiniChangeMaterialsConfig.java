package com.ss.android.ugc.aweme.tools.infini.toolbar.config;

import X.C0RDW;
import X.C0S9C;
import X.C0S9K;
import X.C0TRM;
import X.C1097490eYa;
import X.C1112660ex3;
import X.C1149770fuu;
import X.C2325508x8;
import X.C513100JxZ;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C720670S8o;
import X.C765450Ttc;
import Y.AObjectS154S0100000_16;
import Y.AObjectS155S0100000_17;
import android.text.TextUtils;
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
import com.ss.android.ugc.aweme.shortvideo.edit.smartmovie.TemplateDavinciHelper;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS11S0101100_16;
import kotlin.jvm.internal.ALambdaS31S0200100_17;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public class InfiniChangeMaterialsConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] y;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13557m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680160QfL q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13558t;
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
        return this.f13557m;
    }

    public final CreationData LJJJJIZL() {
        return (CreationData) this.o.getValue(this, y[0]);
    }

    public final CutSameMaterialViewModel LJJJJJ() {
        return (CutSameMaterialViewModel) this.s.getValue();
    }

    public final CutSameTemplateViewModel LJJJJJL() {
        return (CutSameTemplateViewModel) this.r.getValue();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public boolean LJJJI() {
        String svSelectedTemplate;
        if (TextUtils.equals("upload", CreationReviewerExtKt.LJJIJLIJ(LJJJJIZL())) && CreationReviewerExtKt.LJLJI(LJJJJIZL()) == 0 && (svSelectedTemplate = CreationReviewerExtKt.LJLILLLLZI(LJJJJIZL()).getSvSelectedTemplate()) != null && svSelectedTemplate.length() > 0 && this.v) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniChangeMaterialsConfig.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniChangeMaterialsConfig.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniChangeMaterialsConfig.class, "editCutSameApi", "getEditCutSameApi()Lcom/ss/android/ugc/aweme/tools/infini/cutsame/InfiniCutSameEditApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        AFLambdaS315S0000000_17 aFLambdaS315S0000000_17 = AFLambdaS315S0000000_17.get$arr$(345);
        Intrinsics.checkNotNullParameter(aFLambdaS315S0000000_17, "<set-?>");
        EffectManagerSingleton.LIZIZ = aFLambdaS315S0000000_17;
        TemplateDavinciHelper.LIZ();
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
        C1149770fuu.LIZ = C0TRM.LJIJI();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        ((InfiniWindowsPreviewApi) this.p.getValue(this, y[1])).kP().observe(this.n, new C513100JxZ(new ALambdaS31S0200100_17(booleanRef, this, jCurrentTimeMillis, 5)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        LJJJJ(true);
    }

    public final void LJJJJ(boolean z) {
        Object objCreateFailure;
        int iLJLJI = CreationReviewerExtKt.LJLJI(LJJJJIZL());
        ArrayList<EpTemplate> arrayList = (ArrayList) GsonProtectorUtils.fromJson(C2325508x8.LIZIZ(), CreationReviewerExtKt.LJLILLLLZI(LJJJJIZL()).getSvRecommendTemplateList(), new TypeToken<ArrayList<EpTemplate>>() { // from class: X.0S9J
        }.getType());
        LJJJJJL().n = arrayList;
        if (iLJLJI != -1) {
            try {
                objCreateFailure = (EpTemplate) C2325508x8.LIZIZ().fromJson(CreationReviewerExtKt.LJLILLLLZI(LJJJJIZL()).getSvSelectedTemplate(), EpTemplate.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.to.con1.inf109", "clcutsam", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                EpTemplate epTemplate = (EpTemplate) objCreateFailure;
                LJJJJJL().fl1(new EpTemplateWrapper(epTemplate, "", false, 0, false, null));
                if (z) {
                    CreativeMonitorExperiment.LJII("click_edit_mv_entrance", new ALambdaS11S0101100_16(this, epTemplate.getMergedTemplateItem().getTemplateId(), iLJLJI, 2));
                }
                ArrayList<MediaItem> arrayListLIZ = C1097490eYa.LIZ(CreationReviewerExtKt.LJLILLLLZI(LJJJJIZL()).getSvSelectedTemplateMediaItemList());
                List<TextItem> list = (List) GsonProtectorUtils.fromJson(C2325508x8.LIZIZ(), CreationReviewerExtKt.LJLILLLLZI(LJJJJIZL()).getSvSelectedTemplateTextItemList(), new TypeToken<List<TextItem>>() { // from class: X.0S9I
                }.getType());
                CutSameMaterialViewModel cutSameMaterialViewModelLJJJJJ = LJJJJJ();
                cutSameMaterialViewModelLJJJJJ.getClass();
                Intrinsics.checkNotNullParameter(arrayListLIZ, "<set-?>");
                cutSameMaterialViewModelLJJJJJ.c = arrayListLIZ;
                CutSameMaterialViewModel cutSameMaterialViewModelLJJJJJ2 = LJJJJJ();
                Intrinsics.checkNotNull(list);
                cutSameMaterialViewModelLJJJJJ2.getClass();
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                cutSameMaterialViewModelLJJJJJ2.d = list;
                if (LJI() == null) {
                    return;
                }
                Intrinsics.checkNotNull(epTemplate);
                final List<MediaItem> listAl1 = LJJJJJ().al1();
                final List<TextItem> listBl1 = LJJJJJ().bl1();
                TemplateResponseItem cutSameInfo = epTemplate.getMergedTemplateItem().getCutSameInfo();
                if (cutSameInfo != null) {
                    C765450Ttc.LIZ(LJI(), LJJJJJL().Yk1(), cutSameInfo, new C1112660ex3() { // from class: X.0lqr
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
                            this.LJ.LJJJJJL().j = templateModel;
                            this.LJ.LJJJJJL().p = templateModel;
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
                            this.LJ.LJJJJJL().k = nLETemplateModel;
                            this.LJ.LJJJJJL().q = nLETemplateModel;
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
                LJJJJI(iLJLJI, arrayList, epTemplate);
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        if (z) {
            CreativeMonitorExperiment.LJII("click_edit_mv_entrance", new ALambdaS11S0101100_16(this, -1L, iLJLJI, 2));
        }
        LJJJJI(iLJLJI, arrayList, null);
    }

    public InfiniChangeMaterialsConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f13557m = diContainer;
        this.n = lifecycleOwner;
        C720670S8o.LIZ = false;
        this.o = C680170QfM.LIZ(diContainer, CreationData.class);
        this.p = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.q = C680170QfM.LIZIZ(diContainer, C0S9K.class);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1072));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1070));
        this.f13558t = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1071));
        this.u = new C0S9C();
        this.v = true;
        this.w = new AObjectS154S0100000_16(this, 28);
        this.x = new AObjectS155S0100000_17(this, 86);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI(int r27, java.util.ArrayList<cn.everphoto.model.EpTemplate> r28, cn.everphoto.model.EpTemplate r29) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniChangeMaterialsConfig.LJJJJI(int, java.util.ArrayList, cn.everphoto.model.EpTemplate):void");
    }
}
