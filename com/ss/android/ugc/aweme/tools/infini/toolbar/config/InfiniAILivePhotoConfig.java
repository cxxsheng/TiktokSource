package com.ss.android.ugc.aweme.tools.infini.toolbar.config;

import X.AbstractC2274651Dts;
import X.C0RDW;
import X.C425510Gfa;
import X.C425550Gfe;
import X.C425560Gff;
import X.C635802Th;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1386040m3z;
import X.InterfaceC419010GOi;
import X.InterfaceC425450GfU;
import X.InterfaceC425520Gfb;
import Y.AObjectS149S0100000_9;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.toolbar.AILivePhotoEditToolbarExperiment;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.livephoto.AIGCLivePhotoLoadingState;
import com.ss.android.ugc.aweme.tools.infini.livephoto.utils.AILivePhotoKeva;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.tools.view.widget.CircularProgressView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class InfiniAILivePhotoConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] C;
    public final AObjectS149S0100000_9 A;
    public final AObjectS149S0100000_9 B;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13553m;
    public final AbstractC2274651Dts n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final C680150QfK q;
    public final C680160QfL r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public CircularProgressView f13554t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final Lazy x;
    public final Lazy y;
    public final AObjectS149S0100000_9 z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.AI_LIVE_PHOTO;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f13553m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        if (!LJJJI()) {
            return false;
        }
        return true;
    }

    public final InterfaceC425450GfU LJJJJI() {
        return (InterfaceC425450GfU) this.p.getValue(this, C[1]);
    }

    public final CreationData LJJJJIZL() {
        return (CreationData) this.o.getValue(this, C[0]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJIJLIJ() {
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(LJJJJIZL());
        if (aigcLivePhotoInfoLJJIIJ == null || aigcLivePhotoInfoLJJIIJ.getMode() != -2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        Integer numValueOf;
        int iIntValue;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(LJJJJIZL());
        if (aigcLivePhotoInfoLJJIIJ != null) {
            numValueOf = Integer.valueOf(aigcLivePhotoInfoLJJIIJ.getMode());
        } else {
            numValueOf = null;
        }
        Map map = (Map) this.x.getValue();
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = -1;
        }
        Integer num = (Integer) map.get(Integer.valueOf(iIntValue));
        if (num != null) {
            return num.intValue();
        }
        return R.string.__res_0x7f1152c3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        Integer numValueOf;
        int iIntValue;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(LJJJJIZL());
        if (aigcLivePhotoInfoLJJIIJ != null) {
            numValueOf = Integer.valueOf(aigcLivePhotoInfoLJJIIJ.getMode());
        } else {
            numValueOf = null;
        }
        Map map = (Map) this.y.getValue();
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = -1;
        }
        Integer num = (Integer) map.get(Integer.valueOf(iIntValue));
        if (num != null) {
            return num.intValue();
        }
        return R.drawable.__res_0x7f08323f;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        Integer numValueOf;
        int iIntValue;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(LJJJJIZL());
        if (aigcLivePhotoInfoLJJIIJ != null) {
            numValueOf = Integer.valueOf(aigcLivePhotoInfoLJJIIJ.getMode());
        } else {
            numValueOf = null;
        }
        Map map = (Map) this.x.getValue();
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = -1;
        }
        Integer num = (Integer) map.get(Integer.valueOf(iIntValue));
        if (num != null) {
            return num.intValue();
        }
        return R.string.__res_0x7f1152c3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        AILivePhotoEditToolbarExperiment aILivePhotoEditToolbarExperiment = AILivePhotoEditToolbarExperiment.LIZ;
        if (!AILivePhotoEditToolbarExperiment.LIZIZ()) {
            return false;
        }
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(LJJJJIZL());
        if ((aigcLivePhotoInfoLJJIIJ != null && aigcLivePhotoInfoLJJIIJ.getMode() == 1) || CreationReviewerExtKt.LLIFFJFJJ(LJJJJIZL()) || !CreationReviewerExtKt.LJIIJJI(LJJJJIZL(), false) || CreationReviewerExtKt.LJJIIJ(LJJJJIZL()) == null) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAILivePhotoConfig.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAILivePhotoConfig.class, "aiLivePhotoApi", "getAiLivePhotoApi()Lcom/ss/android/ugc/aweme/tools/infini/livephoto/InfiniAILivePhotoApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAILivePhotoConfig.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniAILivePhotoConfig.class, "loadingPanelApi", "getLoadingPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/livephoto/InfiniAILivePhotoBottomLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        C = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        Object objLJII = getDiContainer().LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC425450GfU.class, new ALambdaS893S0100000_9(this, 996));
        Object objLJII2 = getDiContainer().LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII2).IE0(InfiniWindowsPreviewApi.class, new ALambdaS893S0100000_9(this, 997));
        this.n.getLifecycle().addObserver(C425510Gfa.a);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIJI() {
        Integer numValueOf;
        if (!StudioCreateCameraSpecificationsRecord.LIZ()) {
            return;
        }
        InfiniPackData data = ((InfiniWindowsPreviewApi) this.q.getValue(this, C[2])).r5().getData();
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(LJJJJIZL());
        if (aigcLivePhotoInfoLJJIIJ != null) {
            numValueOf = Integer.valueOf(aigcLivePhotoInfoLJJIIJ.getMode());
        } else {
            numValueOf = null;
        }
        int size = LJJJJIZL().getEditorData().getPackData().size();
        if (!InfiniPackDataReviewerExtKt.LJJJJLL(data) && size <= 1) {
            if (numValueOf != null) {
                LIZJ(1, false);
                return;
            } else {
                LJIILLIIL(true);
                return;
            }
        }
        LJIILLIIL(true);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIJJI(int i) {
        C425510Gfa.a.hideGuide();
        C425550Gfe.LIZIZ.LIZ();
    }

    public final String LJJJJ(int i) {
        int i2 = i / 60;
        int i3 = i % 60;
        if (i2 > 0) {
            if (i3 > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i2);
                sb.append(" 小时 ");
                sb.append(i3);
                sb.append(" 分钟");
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i2);
            sb2.append(" 小时");
            return StringBuilderCache.release(sb2);
        }
        if (i3 > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(i3);
            sb3.append(" 分钟");
            return StringBuilderCache.release(sb3);
        }
        return "0 分钟";
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJ(boolean r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.LJJJJIZL()
            java.lang.String r4 = X.C0TMK.LIZIZ(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.LJJJJIZL()
            java.lang.String r3 = com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt.LJJIJ(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.LJJJJIZL()
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJJIIJ(r0)
            if (r0 == 0) goto L26
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto L26
            java.lang.String r0 = r0.getEffectId()
            if (r0 != 0) goto L6f
        L26:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.LJJJJIZL()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            r2 = 0
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r1 = r0.getEditPageEffectData()
            if (r1 == 0) goto L73
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel r0 = r1.getAigcInfoModel()
            if (r0 == 0) goto L59
            com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams r0 = r0.getAigcMobParams()
            if (r0 == 0) goto L59
            com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams r0 = r0.getCoreMobParams()
            if (r0 == 0) goto L59
            java.lang.String r0 = r0.getStickerId()
            if (r0 != 0) goto L6f
        L59:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r1.getEditPageSlideEffectMobModel()
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
            if (r0 == 0) goto L73
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getBackupEffect()
            if (r0 == 0) goto L73
            java.lang.String r0 = r0.getEffectId()
        L6f:
            com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt.LJIIIZ(r4, r3, r0, r6)
            return
        L73:
            r0 = r2
            goto L6f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniAILivePhotoConfig.LJJJJJ(boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        MutableLiveData<AIGCLivePhotoLoadingState> mutableLiveDataWt0;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        ((Keva) AILivePhotoKeva.LIZ.getValue()).storeBoolean(AILivePhotoKeva.LIZ(), true);
        C425510Gfa.a.hideGuide();
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(LJJJJIZL());
        if (aigcLivePhotoInfoLJJIIJ != null && aigcLivePhotoInfoLJJIIJ.getMode() == -1) {
            LJJJJJ(false);
            InterfaceC425450GfU interfaceC425450GfULJJJJI = LJJJJI();
            if (interfaceC425450GfULJJJJI != null && (mutableLiveDataWt0 = interfaceC425450GfULJJJJI.Wt0()) != null) {
                C635802Th.LIZ(mutableLiveDataWt0, AIGCLivePhotoLoadingState.PROGRESSING);
            }
            InterfaceC425450GfU interfaceC425450GfULJJJJI2 = LJJJJI();
            if (interfaceC425450GfULJJJJI2 != null) {
                interfaceC425450GfULJJJJI2.M5(((InfiniWindowsPreviewApi) this.q.getValue(this, C[2])).r5());
            }
            this.w = true;
            return;
        }
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ2 = CreationReviewerExtKt.LJJIIJ(LJJJJIZL());
        if (aigcLivePhotoInfoLJJIIJ2 != null && aigcLivePhotoInfoLJJIIJ2.taskIsRunning()) {
            LJJJJJ(true);
            InterfaceC425520Gfb interfaceC425520Gfb = (InterfaceC425520Gfb) this.r.getValue(this, C[3]);
            if (interfaceC425520Gfb == null) {
                return;
            }
            interfaceC425520Gfb.xF0();
            return;
        }
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ3 = CreationReviewerExtKt.LJJIIJ(LJJJJIZL());
        if (aigcLivePhotoInfoLJJIIJ3 == null || !aigcLivePhotoInfoLJJIIJ3.taskIsCompleteButNotUpdate()) {
            return;
        }
        LJJJJJ(false);
        InterfaceC425450GfU interfaceC425450GfULJJJJI3 = LJJJJI();
        if (interfaceC425450GfULJJJJI3 == null) {
            return;
        }
        interfaceC425450GfULJJJJI3.VO(true);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIJJLI(View view) {
        ViewGroup viewGroup;
        Integer numValueOf;
        boolean z;
        float taskProgress;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ;
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ2 = CreationReviewerExtKt.LJJIIJ(LJJJJIZL());
        if (aigcLivePhotoInfoLJJIIJ2 != null && (numValueOf = Integer.valueOf(aigcLivePhotoInfoLJJIIJ2.getMode())) != null && numValueOf.intValue() == -2) {
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            if (UnifyAIGCEffectConfig.LJIILL(LJJJJIZL()) && (aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(LJJJJIZL())) != null && aigcLivePhotoInfoLJJIIJ.getTaskProgress() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.f13554t == null) {
                CircularProgressView circularProgressView = new CircularProgressView(LJI());
                circularProgressView.setTag("progress");
                circularProgressView.setThickness(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 2.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                circularProgressView.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJI(), R.color.__res_0x7f060156));
                circularProgressView.setAnimSwoopDuration(0);
                float f = 25;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams.gravity = 17;
                layoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.12d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.7d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(circularProgressView, layoutParams);
                this.f13554t = circularProgressView;
            }
            if (viewGroup != null && viewGroup.findViewWithTag("progress") == null && viewGroup != null) {
                viewGroup.addView(this.f13554t);
            }
            if (z) {
                this.u = true;
                CircularProgressView circularProgressView2 = this.f13554t;
                if (circularProgressView2 != null) {
                    AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ3 = CreationReviewerExtKt.LJJIIJ(LJJJJIZL());
                    if (aigcLivePhotoInfoLJJIIJ3 != null) {
                        taskProgress = aigcLivePhotoInfoLJJIIJ3.getTaskProgress();
                    } else {
                        taskProgress = 0.0f;
                    }
                    circularProgressView2.setProgress(taskProgress);
                }
                CircularProgressView circularProgressView3 = this.f13554t;
                if (circularProgressView3 != null) {
                    circularProgressView3.setVisibility(0);
                    return;
                }
                return;
            }
            if (this.u) {
                return;
            }
            this.u = true;
            CircularProgressView circularProgressView4 = this.f13554t;
            if (circularProgressView4 == null) {
                return;
            }
            circularProgressView4.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJJL(View view) {
        boolean z;
        InterfaceC425450GfU interfaceC425450GfULJJJJI;
        InterfaceC425450GfU interfaceC425450GfULJJJJI2;
        InterfaceC425450GfU interfaceC425450GfULJJJJI3;
        InterfaceC425450GfU interfaceC425450GfULJJJJI4;
        int estimatedMinutes;
        InterfaceC425450GfU interfaceC425450GfULJJJJI5;
        MutableLiveData mutableLiveDataZf1;
        Integer num;
        InterfaceC1386040m3z interfaceC1386040m3z;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ2;
        if (!LJI().isFinishing() && view.getWindowToken() != null) {
            if (LJJJI() || ((aigcLivePhotoInfoLJJIIJ2 = CreationReviewerExtKt.LJJIIJ(LJJJJIZL())) != null && aigcLivePhotoInfoLJJIIJ2.taskIsCompleteButNotUpdate())) {
                if (LJIIJ().p50(OptimizeEditToolbarLocalPosition.AI_LIVE_PHOTO) || ((aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(LJJJJIZL())) != null && aigcLivePhotoInfoLJJIIJ.taskIsCompleteButNotUpdate())) {
                    CreationData creationData = LJJJJIZL();
                    Intrinsics.checkNotNullParameter(creationData, "creationData");
                    AILivePhotoEditToolbarExperiment aILivePhotoEditToolbarExperiment = AILivePhotoEditToolbarExperiment.LIZ;
                    if (AILivePhotoEditToolbarExperiment.LIZIZ() && CreationReviewerExtKt.LLJJJ(creationData) && !CreationReviewerExtKt.LLJILLL(creationData) && (!((Keva) AILivePhotoKeva.LIZ.getValue()).getBoolean(AILivePhotoKeva.LIZ(), false))) {
                        FragmentActivity activity = LJI();
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        C425560Gff c425560Gff = C425510Gfa.b;
                        if (c425560Gff == null || (interfaceC1386040m3z = c425560Gff.LIZ) == null || !interfaceC1386040m3z.isShowing()) {
                            C425560Gff c425560Gff2 = C425510Gfa.b;
                            if (c425560Gff2 != null) {
                                c425560Gff2.LIZ();
                            }
                            C425560Gff c425560Gff3 = new C425560Gff(1035);
                            C425510Gfa.b = c425560Gff3;
                            c425560Gff3.LIZJ(activity, view, null, "");
                        }
                        this.v = false;
                    } else {
                        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ3 = CreationReviewerExtKt.LJJIIJ(LJJJJIZL());
                        if (aigcLivePhotoInfoLJJIIJ3 != null && aigcLivePhotoInfoLJJIIJ3.taskIsRunning()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            InterfaceC425450GfU interfaceC425450GfULJJJJI6 = LJJJJI();
                            if (interfaceC425450GfULJJJJI6 != null && (mutableLiveDataZf1 = interfaceC425450GfULJJJJI6.zf1()) != null && (num = (Integer) mutableLiveDataZf1.getValue()) != null && num.intValue() > 0) {
                                estimatedMinutes = num.intValue();
                            } else {
                                AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ4 = CreationReviewerExtKt.LJJIIJ(LJJJJIZL());
                                if (aigcLivePhotoInfoLJJIIJ4 != null) {
                                    estimatedMinutes = aigcLivePhotoInfoLJJIIJ4.getEstimatedMinutes();
                                }
                                this.v = false;
                            }
                            if (estimatedMinutes > 0 && ((interfaceC425450GfULJJJJI5 = LJJJJI()) == null || !interfaceC425450GfULJJJJI5.PI())) {
                                if (LJJJJIZL().realFromDraft()) {
                                    if (this.w) {
                                        C425550Gfe c425550Gfe = C425550Gfe.LIZIZ;
                                        FragmentActivity fragmentActivityLJI = LJI();
                                        String string = LJI().getString(R.string.__res_0x7f110482, LJJJJ(estimatedMinutes));
                                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                        c425550Gfe.LIZLLL(fragmentActivityLJI, string, view);
                                    }
                                } else {
                                    C425550Gfe c425550Gfe2 = C425550Gfe.LIZIZ;
                                    FragmentActivity fragmentActivityLJI2 = LJI();
                                    String string2 = LJI().getString(R.string.__res_0x7f110482, LJJJJ(estimatedMinutes));
                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                    c425550Gfe2.LIZLLL(fragmentActivityLJI2, string2, view);
                                }
                            }
                            this.v = false;
                        } else {
                            AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ5 = CreationReviewerExtKt.LJJIIJ(LJJJJIZL());
                            if (aigcLivePhotoInfoLJJIIJ5 == null || !aigcLivePhotoInfoLJJIIJ5.taskIsCompleteButNotUpdate() || (interfaceC425450GfULJJJJI3 = LJJJJI()) == null || !interfaceC425450GfULJJJJI3.vC() || (((interfaceC425450GfULJJJJI4 = LJJJJI()) != null && interfaceC425450GfULJJJJI4.PI()) || this.v)) {
                                AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ6 = CreationReviewerExtKt.LJJIIJ(LJJJJIZL());
                                if (aigcLivePhotoInfoLJJIIJ6 == null || !aigcLivePhotoInfoLJJIIJ6.taskIsCompleteButNotUpdate() || (((interfaceC425450GfULJJJJI2 = LJJJJI()) != null && interfaceC425450GfULJJJJI2.PI()) || this.v)) {
                                    AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ7 = CreationReviewerExtKt.LJJIIJ(LJJJJIZL());
                                    if (aigcLivePhotoInfoLJJIIJ7 != null && aigcLivePhotoInfoLJJIIJ7.taskIsError() && ((interfaceC425450GfULJJJJI = LJJJJI()) == null || !interfaceC425450GfULJJJJI.PI())) {
                                        C425550Gfe c425550Gfe3 = C425550Gfe.LIZIZ;
                                        FragmentActivity fragmentActivityLJI3 = LJI();
                                        String string3 = LJI().getString(R.string.__res_0x7f11047f);
                                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                        c425550Gfe3.LIZLLL(fragmentActivityLJI3, string3, view);
                                        this.v = false;
                                    }
                                } else {
                                    C425550Gfe c425550Gfe4 = C425550Gfe.LIZIZ;
                                    FragmentActivity fragmentActivityLJI4 = LJI();
                                    String string4 = LJI().getString(R.string.__res_0x7f110481);
                                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                    c425550Gfe4.LIZLLL(fragmentActivityLJI4, string4, view);
                                    this.v = true;
                                }
                            } else {
                                C425550Gfe c425550Gfe5 = C425550Gfe.LIZIZ;
                                FragmentActivity fragmentActivityLJI5 = LJI();
                                String string5 = LJI().getString(R.string.__res_0x7f11047e);
                                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                                c425550Gfe5.LIZLLL(fragmentActivityLJI5, string5, view);
                                this.v = true;
                            }
                        }
                    }
                    this.s = view;
                    return;
                }
                this.s = null;
                return;
            }
            this.s = null;
            return;
        }
        this.s = null;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJ(SmartImageView smartImageView, View view) {
        if (smartImageView == null) {
            return false;
        }
        LJJJJJL(smartImageView);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIIJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getString(R.string.__res_0x7f1152c3);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getString(R.string.__res_0x7f1152c3);
    }

    public InfiniAILivePhotoConfig(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.f13553m = diContainer;
        this.n = parentScene;
        this.o = C680170QfM.LIZ(diContainer, CreationData.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC425450GfU.class);
        this.q = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC425520Gfb.class);
        this.x = LazyKt__LazyJVMKt.lazy((InfiniAILivePhotoConfig$titleResMap$2) new Function0<Map<Integer, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniAILivePhotoConfig$titleResMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<Integer, ? extends Integer> invoke() {
                Integer numValueOf = Integer.valueOf(R.string.__res_0x7f1152c3);
                return MapsKt__MapsKt.mapOf(TuplesKt.to(-2, numValueOf), TuplesKt.to(-1, numValueOf));
            }
        });
        this.y = LazyKt__LazyJVMKt.lazy((InfiniAILivePhotoConfig$iconResMap$2) new Function0<Map<Integer, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniAILivePhotoConfig$iconResMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<Integer, ? extends Integer> invoke() {
                return MapsKt__MapsKt.mapOf(TuplesKt.to(-2, Integer.valueOf(R.drawable.__res_0x7f083240)), TuplesKt.to(-1, Integer.valueOf(R.drawable.__res_0x7f08323f)));
            }
        });
        this.z = new AObjectS149S0100000_9(this, 29);
        this.A = new AObjectS149S0100000_9(this, 31);
        this.B = new AObjectS149S0100000_9(this, 30);
    }
}
