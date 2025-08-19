package com.ss.android.ugc.aweme.tools.infini.adjust;

import X.C1368150lb8;
import X.C1368180lbB;
import X.C1369130lci;
import X.C1DRD;
import X.C2260271DSc;
import X.C2274291DtI;
import X.C677850Qbc;
import X.C712910Rr4;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import Y.ACListenerS552S0100000_28;
import android.app.Activity;
import android.os.Vibrator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.SlotAdjustment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterApplyMode;
import defpackage.b2;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniAdjustmentComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function4<AdjustmentData, Integer, Boolean, Boolean, Unit> {
    public InfiniAdjustmentComponent$sceneActions$1$8(Object obj) {
        super(4, obj, InfiniAdjustmentComponent.class, "onProgressChanged", "onProgressChanged(Lcom/ss/android/ugc/aweme/shortvideo/infini/AdjustmentData;IZZ)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(AdjustmentData adjustmentData, Integer num, Boolean bool, Boolean bool2) {
        invoke(adjustmentData, num.intValue(), bool.booleanValue(), bool2.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v139, types: [T, X.0Rr4] */
    /* JADX WARN: Type inference failed for: r0v92, types: [T, X.0Rr4] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object] */
    public final void invoke(AdjustmentData adjustmentData, int i, boolean z, boolean z2) {
        String name;
        String str;
        boolean z3;
        String name2;
        FilterBean filterBean;
        PackEditorRuntime editor;
        IAdjustmentEditor iAdjustmentEditorLIZJ;
        T next;
        String string;
        InfiniPackData data;
        List<SlotAdjustment> slotAdjustment;
        Vibrator vibrator;
        String name3;
        String filterFolder;
        FilterBean filterBean2;
        PackEditorRuntime editor2;
        IAdjustmentEditor iAdjustmentEditorLIZJ2;
        T next2;
        String string2;
        InfiniPackData data2;
        List<SlotAdjustment> slotAdjustment2;
        InfiniAdjustmentComponent infiniAdjustmentComponent = (InfiniAdjustmentComponent) this.receiver;
        infiniAdjustmentComponent.getClass();
        if (adjustmentData != null) {
            if (z2) {
                infiniAdjustmentComponent.pause();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateAdjustmentIntensity 更新 ");
            sb.append(i);
            sb.append(" fromUser: ");
            sb.append(z2);
            C1368180lbB.LIZIZ(StringBuilderCache.release(sb));
            if (z2) {
                float f = i / 100.0f;
                if (CreationReviewerExtKt.LLJJJJLIIL(infiniAdjustmentComponent.getCreationData()) && infiniAdjustmentComponent.z == FilterApplyMode.SEPARATE) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateAdjustmentIntensityToSlot 更新 ");
                    FilterBean filterBean3 = adjustmentData.getFilterBean();
                    if (filterBean3 != null) {
                        name3 = filterBean3.getName();
                    } else {
                        name3 = null;
                    }
                    sb2.append(name3);
                    sb2.append(" intensity: ");
                    sb2.append(f);
                    sb2.append(" filterFolder:");
                    FilterBean filterBean4 = adjustmentData.getFilterBean();
                    if (filterBean4 != null) {
                        filterFolder = filterBean4.getFilterFolder();
                    } else {
                        filterFolder = null;
                    }
                    sb2.append(filterFolder);
                    C1368180lbB.LIZIZ(StringBuilderCache.release(sb2));
                    if (adjustmentData.getFilterBean() != null && (filterBean2 = adjustmentData.getFilterBean()) != null && filterBean2.getFilterFolder() != null) {
                        String strLJJIJIIJI = infiniAdjustmentComponent.N0().r5().getEditor().LJIIJ().LJJLIIIIJ().LJJIJIIJI();
                        adjustmentData.setIntensity(f);
                        InterfaceC741680SwN interfaceC741680SwN = infiniAdjustmentComponent.u;
                        if (interfaceC741680SwN != null && (data2 = interfaceC741680SwN.getData()) != null && (slotAdjustment2 = data2.getSlotAdjustment()) != null) {
                            C1368150lb8.LIZIZ(slotAdjustment2, strLJJIJIIJI, adjustmentData);
                        }
                        InfiniAdjustmentComponent.Q0(infiniAdjustmentComponent.u);
                        InterfaceC741680SwN interfaceC741680SwN2 = infiniAdjustmentComponent.u;
                        if (interfaceC741680SwN2 != null && (editor2 = interfaceC741680SwN2.getEditor()) != null && (iAdjustmentEditorLIZJ2 = editor2.LIZJ()) != null) {
                            List<C712910Rr4> listLJJLIL = iAdjustmentEditorLIZJ2.LJJLIL(strLJJIJIIJI);
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            Iterator<T> it = listLJJLIL.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next2 = it.next();
                                    String str2 = ((C712910Rr4) next2).LJFF;
                                    FilterBean filterBean5 = adjustmentData.getFilterBean();
                                    if (filterBean5 != null) {
                                        string2 = Integer.valueOf(filterBean5.getId()).toString();
                                    } else {
                                        string2 = null;
                                    }
                                    if (Intrinsics.areEqual(str2, string2)) {
                                        break;
                                    }
                                } else {
                                    next2 = 0;
                                    break;
                                }
                            }
                            objectRef.element = next2;
                            if (next2 == 0) {
                                objectRef.element = b2.LIZIZ(adjustmentData.getFilterBean(), f);
                            }
                            C712910Rr4 c712910Rr4 = (C712910Rr4) objectRef.element;
                            if (c712910Rr4 != null) {
                                c712910Rr4.LJIIIZ = f;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("updateAdjustmentIntensity ");
                                sb3.append(strLJJIJIIJI);
                                sb3.append(" 更新 ");
                                sb3.append(objectRef.element);
                                C1368180lbB.LIZIZ(StringBuilderCache.release(sb3));
                                iAdjustmentEditorLIZJ2.LLIIIZ(strLJJIJIIJI, c712910Rr4);
                            }
                        }
                    }
                } else if (CreationReviewerExtKt.LLJJJJLIIL(infiniAdjustmentComponent.getCreationData())) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("updateAdjustmentIntensityToAllSlot 更新 ");
                    FilterBean filterBean6 = adjustmentData.getFilterBean();
                    if (filterBean6 != null) {
                        name2 = filterBean6.getName();
                    } else {
                        name2 = null;
                    }
                    sb4.append(name2);
                    sb4.append(" intensity: ");
                    sb4.append(f);
                    C1368180lbB.LIZIZ(StringBuilderCache.release(sb4));
                    if (adjustmentData.getFilterBean() != null && (filterBean = adjustmentData.getFilterBean()) != null && filterBean.getFilterFolder() != null) {
                        for (InterfaceC732090Sgu interfaceC732090Sgu : infiniAdjustmentComponent.N0().r5().getEditor().LJIIJ().LLJ()) {
                            adjustmentData.setIntensity(f);
                            InterfaceC741680SwN interfaceC741680SwNR5 = infiniAdjustmentComponent.N0().r5();
                            if (interfaceC741680SwNR5 != null && (data = interfaceC741680SwNR5.getData()) != null && (slotAdjustment = data.getSlotAdjustment()) != null) {
                                C1368150lb8.LIZIZ(slotAdjustment, interfaceC732090Sgu.LJJIJIIJI(), adjustmentData);
                            }
                            InfiniAdjustmentComponent.Q0(infiniAdjustmentComponent.u);
                            InterfaceC741680SwN interfaceC741680SwNR52 = infiniAdjustmentComponent.N0().r5();
                            if (interfaceC741680SwNR52 != null && (editor = interfaceC741680SwNR52.getEditor()) != null && (iAdjustmentEditorLIZJ = editor.LIZJ()) != null) {
                                List<C712910Rr4> listLJJLIL2 = iAdjustmentEditorLIZJ.LJJLIL(interfaceC732090Sgu.LJJIJIIJI());
                                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                                Iterator<T> it2 = listLJJLIL2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        String str3 = ((C712910Rr4) next).LJFF;
                                        FilterBean filterBean7 = adjustmentData.getFilterBean();
                                        if (filterBean7 != null) {
                                            string = Integer.valueOf(filterBean7.getId()).toString();
                                        } else {
                                            string = null;
                                        }
                                        if (Intrinsics.areEqual(str3, string)) {
                                            break;
                                        }
                                    } else {
                                        next = 0;
                                        break;
                                    }
                                }
                                objectRef2.element = next;
                                if (next == 0) {
                                    objectRef2.element = b2.LIZIZ(adjustmentData.getFilterBean(), f);
                                }
                                C712910Rr4 c712910Rr42 = (C712910Rr4) objectRef2.element;
                                if (c712910Rr42 != null) {
                                    c712910Rr42.LJIIIZ = f;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("updateAdjustmentIntensityToAllSlot 更新 ");
                                    sb5.append(objectRef2.element);
                                    C1368180lbB.LIZIZ(StringBuilderCache.release(sb5));
                                    iAdjustmentEditorLIZJ.LJJLIIIJILLIZJL((C712910Rr4) objectRef2.element);
                                }
                            }
                        }
                    }
                } else {
                    adjustmentData.setIntensity(f);
                    List<SlotAdjustment> slotAdjustment3 = infiniAdjustmentComponent.N0().r5().getData().getSlotAdjustment();
                    InterfaceC741680SwN interfaceC741680SwN3 = infiniAdjustmentComponent.u;
                    Intrinsics.checkNotNull(interfaceC741680SwN3);
                    C1368150lb8.LIZIZ(slotAdjustment3, interfaceC741680SwN3.getData().getUuid(), adjustmentData);
                    infiniAdjustmentComponent.N0().r5().getEditor().LJIIIZ().LLILL(b2.LIZ(adjustmentData.getFilterBean(), !infiniAdjustmentComponent.b1(), f));
                }
                if (f == 0.0f && infiniAdjustmentComponent.E != f && (vibrator = (Vibrator) C2274291DtI.LJ(infiniAdjustmentComponent).getSystemService("vibrator")) != null) {
                    vibrator.vibrate(20L);
                }
                infiniAdjustmentComponent.E = f;
            }
            if (z) {
                infiniAdjustmentComponent.setState(new ALambdaS913S0100000_29(adjustmentData, 615));
                if (!infiniAdjustmentComponent.t0() && infiniAdjustmentComponent.k9() && infiniAdjustmentComponent.H && !infiniAdjustmentComponent.I) {
                    if (infiniAdjustmentComponent.getCreationData().getEditorData().getAdjustmentData().getHasNoticeApplyAll()) {
                        if (infiniAdjustmentComponent.H) {
                            infiniAdjustmentComponent.H = false;
                            infiniAdjustmentComponent.W0(infiniAdjustmentComponent.I0(FilterApplyMode.ALL));
                            Activity activityLJ = C2274291DtI.LJ(infiniAdjustmentComponent);
                            C677850Qbc c677850Qbc = new C677850Qbc();
                            c677850Qbc.LIZ.LIZ = C2274291DtI.LJ(infiniAdjustmentComponent).getResources().getString(R.string.__res_0x7f114e43);
                            CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
                        }
                    } else {
                        Activity context = C2274291DtI.LJ(infiniAdjustmentComponent);
                        ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(infiniAdjustmentComponent, 790);
                        ALambdaS860S0100000_29 aLambdaS860S0100000_292 = new ALambdaS860S0100000_29(infiniAdjustmentComponent, 791);
                        Intrinsics.checkNotNullParameter(context, "context");
                        C1DRD c1drd = new C1DRD();
                        c1drd.LIZ.LIZIZ = context.getString(R.string.__res_0x7f110669);
                        c1drd.LIZ.LIZ = context.getString(R.string.__res_0x7f110666);
                        c1drd.LIZIZ(context.getString(R.string.__res_0x7f110668), new ACListenerS552S0100000_28(aLambdaS860S0100000_29, 21));
                        c1drd.LIZ.LJFF = 2;
                        c1drd.LIZ(context.getString(R.string.__res_0x7f117a7c), new ACListenerS552S0100000_28(aLambdaS860S0100000_292, 22));
                        C2260271DSc c2260271DSc = c1drd.LIZ;
                        c2260271DSc.LJIILL = false;
                        c2260271DSc.LJIILLIIL = false;
                        CreativeStyleDialogFactory.LIZ(context, 5000, c1drd).show();
                    }
                }
                infiniAdjustmentComponent.x0();
            }
            infiniAdjustmentComponent.u0();
            if (infiniAdjustmentComponent.t0()) {
                infiniAdjustmentComponent.s.setValue(Boolean.TRUE);
            }
            if (z && z2) {
                FilterBean filterBean8 = adjustmentData.getFilterBean();
                if (filterBean8 == null || (name = filterBean8.getName()) == null) {
                    name = "";
                }
                int i2 = (int) infiniAdjustmentComponent.f13127J;
                CreationData creationData = infiniAdjustmentComponent.getCreationData();
                if (infiniAdjustmentComponent.t0()) {
                    str = "clip_edit_page";
                } else {
                    str = "video_edit_page";
                }
                AdvancedEditMobHelperKt.LJJJZ(creationData, name, i2, i, str, !Intrinsics.areEqual(infiniAdjustmentComponent.y, C1369130lci.LIZ));
                InfiniAdjustmentComponent.Q0(infiniAdjustmentComponent.u);
            }
        }
    }
}
