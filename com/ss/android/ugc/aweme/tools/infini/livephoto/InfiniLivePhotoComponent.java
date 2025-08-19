package com.ss.android.ugc.aweme.tools.infini.livephoto;

import X.C0GKG;
import X.C0SH7;
import X.C0TWZ;
import X.C0U93;
import X.C1373260ljN;
import X.C1373400ljb;
import X.C2276561Dwx;
import X.C2402061Itt;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C693630R2o;
import X.C723090SHw;
import X.C760580Tll;
import X.C761940Tnx;
import X.C767030TwA;
import X.C767040TwB;
import X.C767050TwC;
import X.C767060TwD;
import X.C768780Tyz;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC731390Sfm;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC764920Tsl;
import X.InterfaceC767530Twy;
import Y.AObjectS287S0100000_17;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.publish.EditorAnrCrashFixSwitch;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.INLEDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.livephoto.utils.LivePhotoMobUtilsKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.AFLambdaS431S0000000_18;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniLivePhotoComponent extends LogicComponent<InterfaceC764920Tsl> implements InterfaceC764920Tsl, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final ObjectContainer a;
    public final InfiniLivePhotoComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final long f;
    public final int g;
    public final int h;
    public final int i;
    public volatile long j;
    public final Lazy k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<C693630R2o<InterfaceC741680SwN>> f13410m;
    public final MutableLiveData<C693630R2o<InterfaceC741680SwN>> n;

    @Override // X.InterfaceC764920Tsl
    public final MutableLiveData dj() {
        return this.f13410m;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.l;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC764920Tsl
    public final MutableLiveData og() {
        return this.n;
    }

    public final InfiniWindowsPreviewApi B0() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, o[1]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, o[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniLivePhotoComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniLivePhotoComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniLivePhotoComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS901S0100000_17(this, 479));
        }
        this.f13410m.observe(this, new AObjectS287S0100000_17(this, 101));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        InterfaceC741680SwN interfaceC741680SwNR5;
        PackEditorRuntime editor;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        super.onDestroy();
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) findReadyComponent(this, InfiniWindowsPreviewApi.class);
        if (infiniWindowsPreviewApi != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApi.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ()) != null) {
            iNLEMainTrackEditorRuntimeLJIIJ.LLI((Function2) this.k.getValue());
        }
    }

    public final void E0() {
        C0GKG c0gkg;
        LivePhotoDraftModel livePhotoModel = getCreationData().getLivePhotoModel();
        if (livePhotoModel != null && !C760580Tll.LJIILL(B0().r5()) && !C760580Tll.LJIILIIL(B0().r5()) && !C760580Tll.LJIILJJIL(B0().r5()) && (c0gkg = (C0GKG) findReadyComponent(this, C0GKG.class)) != null) {
            c0gkg.Bz0(livePhotoModel.getMode());
        }
    }

    public InfiniLivePhotoComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.f = 30000L;
        this.g = 5000;
        this.h = LivePhotoEditExperiments.getValue();
        this.i = AVExternalServiceImpl.LIZ().abTestService().getLivePhotoImageShowDuration();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 603));
        this.l = "InfiniLivePhotoComponent";
        this.f13410m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
    }

    @Override // X.InterfaceC764920Tsl
    public final void M5(InterfaceC741680SwN pack) {
        Integer numValueOf;
        int iIntValue;
        Intrinsics.checkNotNullParameter(pack, "pack");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LivePhotoDraftModel livePhotoModel = getCreationData().getLivePhotoModel();
        Integer numValueOf2 = null;
        if (livePhotoModel != null) {
            numValueOf = Integer.valueOf(livePhotoModel.getMode());
            if (numValueOf != null) {
                if (numValueOf.intValue() == 3) {
                    z0(this, 1);
                } else if (numValueOf != null) {
                    if (numValueOf.intValue() == 1) {
                        if (CreationReviewerExtKt.LLLIZZ(getCreationData())) {
                            z0(this, 3);
                        } else {
                            z0(this, 2);
                        }
                    } else if (numValueOf.intValue() == 2) {
                        z0(this, 3);
                    }
                }
            }
        } else {
            numValueOf = null;
        }
        LivePhotoDraftModel livePhotoModel2 = getCreationData().getLivePhotoModel();
        if (livePhotoModel2 != null) {
            numValueOf2 = Integer.valueOf(livePhotoModel2.getMode());
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        int iIntValue2 = 0;
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        if (numValueOf2 != null) {
            iIntValue2 = numValueOf2.intValue();
        }
        LivePhotoMobUtilsKt.LIZ(iIntValue, iIntValue2, getCreationData(), pack.getData(), jCurrentTimeMillis2);
    }

    public static Object A0(Map map, Function2 function2) {
        if (map == null) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (((Boolean) function2.invoke(entry.getKey(), entry.getValue())).booleanValue()) {
                return entry.getValue();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer x0(long r7, java.lang.Long r9) {
        /*
            r6 = this;
            r5 = 0
            if (r9 == 0) goto L58
            long r2 = r9.longValue()
            long r0 = r6.f
            long r0 = java.lang.Math.min(r2, r0)
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            if (r4 == 0) goto L59
            long r0 = r4.longValue()
            long r0 = java.lang.Math.max(r0, r7)
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
        L1f:
            X.0Tnx r2 = X.C761940Tnx.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "livephoto calFinalDuration bgmDuration:"
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = ", infoStickerDuration:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", realMusicDuration:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", realDuration:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.e(r2, r0)
            if (r3 == 0) goto L57
            long r1 = r3.longValue()
            int r0 = (int) r1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L57:
            return r5
        L58:
            r4 = r5
        L59:
            r1 = 0
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 <= 0) goto L64
            java.lang.Long r3 = java.lang.Long.valueOf(r7)
            goto L1f
        L64:
            r3 = r5
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponent.x0(long, java.lang.Long):java.lang.Integer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void z0(InfiniLivePhotoComponent infiniLivePhotoComponent, int i) {
        Long lValueOf;
        MutableLiveData mutableLiveDataDg0;
        C723090SHw c723090SHw;
        InfiniMusicPlayInfo infiniMusicPlayInfo;
        LivePhotoDraftModel livePhotoModel = infiniLivePhotoComponent.getCreationData().getLivePhotoModel();
        if (livePhotoModel != null && livePhotoModel.getMode() != i) {
            infiniLivePhotoComponent.n.setValue(new C693630R2o<>(infiniLivePhotoComponent.B0().r5()));
            livePhotoModel.setMode(i);
            C0SH7 c0sh7 = (C0SH7) infiniLivePhotoComponent.findReadyComponent(infiniLivePhotoComponent, C0SH7.class);
            if (c0sh7 != null && (mutableLiveDataDg0 = c0sh7.dg0()) != null && (c723090SHw = (C723090SHw) mutableLiveDataDg0.getValue()) != null && (infiniMusicPlayInfo = c723090SHw.LIZJ) != null) {
                lValueOf = Long.valueOf(infiniMusicPlayInfo.LIZIZ);
            } else {
                lValueOf = null;
            }
            C761940Tnx c761940Tnx = C761940Tnx.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livephoto changeType infoStickerDuration:");
            sb.append(infiniLivePhotoComponent.j);
            sb.append(", musicDuration:");
            sb.append(lValueOf);
            ToolsLogUtil.i(c761940Tnx, StringBuilderCache.release(sb));
            infiniLivePhotoComponent.D0(livePhotoModel, infiniLivePhotoComponent.x0(infiniLivePhotoComponent.j, lValueOf), true);
            infiniLivePhotoComponent.f13410m.setValue(new C693630R2o<>(infiniLivePhotoComponent.B0().r5()));
        }
    }

    public final void D0(LivePhotoDraftModel livePhotoDraftModel, Integer num, boolean z) {
        ClipTransformDecoration clipTransformDecoration;
        ClipCropDecoration clipCropDecoration;
        Object next;
        Pair pair;
        Object next2;
        Pair pair2;
        int i;
        Integer num2;
        int i2;
        int i3;
        char c;
        C0U93 c0u93LIZIZ;
        C0U93 c0u93LIZIZ2;
        int i4;
        Integer num3;
        Integer numValueOf = num;
        if (livePhotoDraftModel == null || !C0TWZ.LIZJ(livePhotoDraftModel) || C760580Tll.LJIILL(B0().r5()) || C760580Tll.LJIILIIL(B0().r5()) || C760580Tll.LJIILJJIL(B0().r5())) {
            return;
        }
        InterfaceC741680SwN interfaceC741680SwNR5 = B0().r5();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = interfaceC741680SwNR5.getEditor().LJIIJ().LLJ().iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC732090Sgu) it.next()).LJJIJIIJI());
        }
        Map<String, INLEDecoration> mapLJIIL = ((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwNR5.getEditor().LJIIJ().LLJ())).LJIIL();
        Object objA0 = A0(mapLJIIL, AFLambdaS422S0000000_9.get$arr$(75));
        if (objA0 instanceof ClipTransformDecoration) {
            clipTransformDecoration = (ClipTransformDecoration) objA0;
        } else {
            clipTransformDecoration = null;
        }
        Object objA02 = A0(mapLJIIL, AFLambdaS431S0000000_18.get$arr$(10));
        if (objA02 instanceof ClipCropDecoration) {
            clipCropDecoration = (ClipCropDecoration) objA02;
        } else {
            clipCropDecoration = null;
        }
        Iterator<T> it2 = interfaceC741680SwNR5.getData().getOriginDataList().iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((InfiniClipOriginalData) next).getType() == InfiniResourceMode.IMAGE) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) next;
        if (infiniClipOriginalData != null) {
            pair = TuplesKt.to(Integer.valueOf(infiniClipOriginalData.getOriginWidth()), Integer.valueOf(infiniClipOriginalData.getOriginHeight()));
        } else {
            pair = null;
        }
        Iterator<T> it3 = interfaceC741680SwNR5.getData().getOriginDataList().iterator();
        while (true) {
            if (it3.hasNext()) {
                next2 = it3.next();
                if (((InfiniClipOriginalData) next2).getType() == InfiniResourceMode.VIDEO) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        InfiniClipOriginalData infiniClipOriginalData2 = (InfiniClipOriginalData) next2;
        if (infiniClipOriginalData2 != null) {
            pair2 = TuplesKt.to(Integer.valueOf(infiniClipOriginalData2.getOriginWidth()), Integer.valueOf(infiniClipOriginalData2.getOriginHeight()));
        } else {
            pair2 = null;
        }
        Pair pairLIZIZ = C2276561Dwx.LIZIZ(getCreationData());
        ArrayList arrayList2 = new ArrayList();
        C761940Tnx c761940Tnx = C761940Tnx.LIZIZ;
        ToolsLogUtil.i(c761940Tnx, "livephoto replaceTrack livePhotoModel.mode:" + livePhotoDraftModel.getMode() + ", videoSource:" + livePhotoDraftModel.getVideoSource() + ", imageSource:" + livePhotoDraftModel.getImageSource());
        int mode = livePhotoDraftModel.getMode();
        if (mode != 1) {
            if (mode != 2) {
                if (mode == 3) {
                    arrayList2.add(s0(this, livePhotoDraftModel, pairLIZIZ, pair, clipTransformDecoration, clipCropDecoration, null, numValueOf, 0, 32));
                }
            } else if (numValueOf == null) {
                VEUtils.VEVideoFileInfo vEVideoFileInfo = VEUtils.getVEVideoFileInfo(livePhotoDraftModel.getVideoSource());
                ToolsLogUtil.i(c761940Tnx, "livephoto replaceTrack LOOP_MODE no music videoInfo:" + vEVideoFileInfo);
                arrayList2.add(t0(livePhotoDraftModel, pairLIZIZ, pair2, clipTransformDecoration, clipCropDecoration, vEVideoFileInfo, 0, 0));
            } else {
                VEUtils.VEVideoFileInfo vEVideoFileInfo2 = VEUtils.getVEVideoFileInfo(livePhotoDraftModel.getVideoSource());
                ToolsLogUtil.i(c761940Tnx, "livephoto replaceTrack LOOP_MODE musicDuration:" + numValueOf + " videoInfo:" + vEVideoFileInfo2);
                if (vEVideoFileInfo2 != null) {
                    i4 = vEVideoFileInfo2.duration;
                } else {
                    i4 = 0;
                }
                if (numValueOf.intValue() <= i4) {
                    arrayList2.add(t0(livePhotoDraftModel, pairLIZIZ, pair2, clipTransformDecoration, clipCropDecoration, vEVideoFileInfo2, 0, 0));
                } else {
                    int i5 = 0;
                    while (numValueOf.intValue() > i4) {
                        numValueOf = Integer.valueOf(numValueOf.intValue() - i4);
                        if (numValueOf.intValue() <= i4) {
                            num3 = numValueOf;
                        } else {
                            num3 = null;
                        }
                        int i6 = i5 + 1;
                        int i7 = i5 * i4;
                        arrayList2.add(t0(livePhotoDraftModel, pairLIZIZ, pair2, clipTransformDecoration, clipCropDecoration, vEVideoFileInfo2, Integer.valueOf(i7), null));
                        if (num3 != null) {
                            arrayList2.add(t0(livePhotoDraftModel, pairLIZIZ, pair2, clipTransformDecoration, clipCropDecoration, vEVideoFileInfo2, Integer.valueOf(i7 + i4), num3));
                        }
                        i5 = i6;
                    }
                    ToolsLogUtil.i(C761940Tnx.LIZIZ, "livephoto replaceTrack LOOP_MODE addTimes:" + i5 + ' ');
                }
            }
        } else if (numValueOf == null) {
            VEUtils.VEVideoFileInfo vEVideoFileInfo3 = VEUtils.getVEVideoFileInfo(livePhotoDraftModel.getVideoSource());
            ToolsLogUtil.i(c761940Tnx, "livephoto replaceTrack LIVE_MODE no music videoInfo:" + vEVideoFileInfo3);
            arrayList2.add(t0(livePhotoDraftModel, pairLIZIZ, pair2, clipTransformDecoration, clipCropDecoration, vEVideoFileInfo3, null, null));
            if (vEVideoFileInfo3 != null) {
                i3 = vEVideoFileInfo3.duration;
            } else {
                i3 = 0;
            }
            arrayList2.add(s0(this, livePhotoDraftModel, pairLIZIZ, pair, clipTransformDecoration, clipCropDecoration, Integer.valueOf(i3), null, 0, 64));
        } else {
            VEUtils.VEVideoFileInfo vEVideoFileInfo4 = VEUtils.getVEVideoFileInfo(livePhotoDraftModel.getVideoSource());
            ToolsLogUtil.i(c761940Tnx, "livephoto replaceTrack LIVE_MODE musicDuration:" + numValueOf + " videoInfo:" + vEVideoFileInfo4);
            if (vEVideoFileInfo4 != null) {
                i = vEVideoFileInfo4.duration;
            } else {
                i = 0;
            }
            int i8 = i + this.i;
            if (numValueOf.intValue() <= i8) {
                arrayList2.add(t0(livePhotoDraftModel, pairLIZIZ, pair2, clipTransformDecoration, clipCropDecoration, vEVideoFileInfo4, null, null));
                if (vEVideoFileInfo4 != null) {
                    i2 = vEVideoFileInfo4.duration;
                } else {
                    i2 = 0;
                }
                arrayList2.add(s0(this, livePhotoDraftModel, pairLIZIZ, pair, clipTransformDecoration, clipCropDecoration, Integer.valueOf(i2), null, 0, 64));
            } else {
                int i9 = 0;
                while (numValueOf.intValue() > i8) {
                    numValueOf = Integer.valueOf(numValueOf.intValue() - i8);
                    if (numValueOf.intValue() <= i8) {
                        num2 = numValueOf;
                    } else {
                        num2 = null;
                    }
                    int i10 = i9 + 1;
                    int i11 = i9 * i8;
                    VEUtils.VEVideoFileInfo vEVideoFileInfo5 = vEVideoFileInfo4;
                    arrayList2.add(t0(livePhotoDraftModel, pairLIZIZ, pair2, clipTransformDecoration, clipCropDecoration, vEVideoFileInfo4, Integer.valueOf(i11), null));
                    arrayList2.add(s0(this, livePhotoDraftModel, pairLIZIZ, pair, clipTransformDecoration, clipCropDecoration, Integer.valueOf(i11 + i), null, null, 192));
                    if (num2 != null) {
                        if (num2.intValue() < i) {
                            arrayList2.add(t0(livePhotoDraftModel, pairLIZIZ, pair2, clipTransformDecoration, clipCropDecoration, vEVideoFileInfo5, Integer.valueOf(i11 + i8), null));
                        } else {
                            int i12 = i11 + i8;
                            arrayList2.add(t0(livePhotoDraftModel, pairLIZIZ, pair2, clipTransformDecoration, clipCropDecoration, vEVideoFileInfo5, Integer.valueOf(i12), null));
                            arrayList2.add(s0(this, livePhotoDraftModel, pairLIZIZ, pair, clipTransformDecoration, clipCropDecoration, Integer.valueOf(i12 + i), null, Integer.valueOf(num2.intValue() - i), 64));
                        }
                    }
                    i9 = i10;
                    vEVideoFileInfo4 = vEVideoFileInfo5;
                }
                ToolsLogUtil.i(C761940Tnx.LIZIZ, "livephoto replaceTrack LIVE_MODE addTimes:" + i9);
            }
        }
        interfaceC741680SwNR5.getEditor().LJIIJ().LJLILLLLZI(arrayList2, arrayList, RenderBuz.LIVE_PHOTO);
        if (z) {
            if (EditorAnrCrashFixSwitch.LIZ().getLivePhotoSeekTimeOpt()) {
                B0().Sg(new ALambdaS849S0100000_18(this, 722));
            } else {
                B0().s7();
                B0().rW(C2402061Itt.LIZIZ);
            }
        }
        if (livePhotoDraftModel.getMode() != 1) {
            c = 2;
            if (livePhotoDraftModel.getMode() != 2) {
                InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.e.getValue(this, o[2]);
                if (interfaceC767530Twy != null && (c0u93LIZIZ2 = C768780Tyz.LIZIZ(interfaceC767530Twy)) != null) {
                    c0u93LIZIZ2.LJFF(new C1373260ljN(InterfaceC731390Sfm.class), UIAreaManagerReason.InfiniLivePhotoComponent);
                    return;
                }
                return;
            }
        } else {
            c = 2;
        }
        InterfaceC767530Twy interfaceC767530Twy2 = (InterfaceC767530Twy) this.e.getValue(this, o[c]);
        if (interfaceC767530Twy2 == null || (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530Twy2)) == null) {
            return;
        }
        c0u93LIZIZ.LJFF(new C1373400ljb(InterfaceC731390Sfm.class, null), UIAreaManagerReason.InfiniLivePhotoComponent);
    }

    public final NLECanvasClip t0(LivePhotoDraftModel livePhotoDraftModel, Pair pair, Pair pair2, ClipTransformDecoration clipTransformDecoration, ClipCropDecoration clipCropDecoration, VEUtils.VEVideoFileInfo vEVideoFileInfo, Integer num, Integer num2) {
        int i;
        Triple triple;
        int i2;
        int i3;
        int i4;
        Pair pair3 = pair2;
        int iIntValue = 0;
        if (vEVideoFileInfo != null) {
            i = vEVideoFileInfo.duration;
        } else {
            i = 0;
        }
        int iMin = Math.min(this.h, i / 3);
        if (num != null) {
            iIntValue = num.intValue();
        }
        int i5 = iIntValue + i;
        if (num2 == null) {
            triple = new Triple(Long.valueOf(iMin), Boolean.TRUE, livePhotoDraftModel.getEffectPath());
        } else {
            triple = null;
        }
        String videoSource = livePhotoDraftModel.getVideoSource();
        if (pair3 == null) {
            pair3 = pair;
        }
        if (vEVideoFileInfo != null) {
            i2 = vEVideoFileInfo.bitrate;
            i3 = vEVideoFileInfo.fps;
            i4 = vEVideoFileInfo.codec;
        } else {
            i2 = -1;
            i3 = -1;
            i4 = -1;
        }
        NLECanvasClip nLECanvasClipLIZ = C767040TwB.LIZ(new C767050TwC(videoSource, i, 0, i, pair3, pair, i2, i3, i4, livePhotoDraftModel.getVideoSource(), false, null, null, null, null, null, null, null, 0.0f, null, null, 0, 0, triple, iIntValue, i5, null, null, null, 956298240));
        if (clipTransformDecoration != null) {
            nLECanvasClipLIZ.addDecoration(clipTransformDecoration);
        }
        if (clipCropDecoration != null) {
            nLECanvasClipLIZ.addDecoration(clipCropDecoration);
        }
        return nLECanvasClipLIZ;
    }

    public static NLECanvasClip s0(InfiniLivePhotoComponent infiniLivePhotoComponent, LivePhotoDraftModel livePhotoDraftModel, Pair pair, Pair pair2, ClipTransformDecoration clipTransformDecoration, ClipCropDecoration clipCropDecoration, Integer num, Integer num2, Integer num3, int i) {
        int iIntValue;
        int iIntValue2;
        Pair pair3 = pair2;
        Triple triple = null;
        if ((i & 32) != 0) {
            num = null;
        }
        if ((i & 64) != 0) {
            num2 = null;
        }
        if ((i & 128) != 0) {
            num3 = null;
        }
        if (num2 != null) {
            infiniLivePhotoComponent.getClass();
            iIntValue = num2.intValue();
        } else {
            iIntValue = infiniLivePhotoComponent.g;
        }
        if (num == null) {
            iIntValue2 = 0;
        } else {
            iIntValue = infiniLivePhotoComponent.i;
            iIntValue2 = num.intValue();
        }
        int i2 = iIntValue2 + iIntValue;
        if (num3 == null) {
            triple = new Triple(Long.valueOf(infiniLivePhotoComponent.h), Boolean.TRUE, livePhotoDraftModel.getEffectPath());
        }
        String imageSource = livePhotoDraftModel.getImageSource();
        String imageSource2 = livePhotoDraftModel.getImageSource();
        if (pair3 == null) {
            pair3 = pair;
        }
        NLECanvasClip nLECanvasClipLIZ = C767030TwA.LIZ(new C767060TwD(imageSource, imageSource2, 1, pair3, pair, iIntValue, 0, iIntValue, livePhotoDraftModel.getImageSource(), false, -1, null, null, null, null, null, null, null, null, null, 0, 0, triple, iIntValue2, i2, null, null, null, 478148608));
        if (clipTransformDecoration != null) {
            nLECanvasClipLIZ.addDecoration(clipTransformDecoration);
        }
        if (clipCropDecoration != null) {
            nLECanvasClipLIZ.addDecoration(clipCropDecoration);
        }
        return nLECanvasClipLIZ;
    }
}
