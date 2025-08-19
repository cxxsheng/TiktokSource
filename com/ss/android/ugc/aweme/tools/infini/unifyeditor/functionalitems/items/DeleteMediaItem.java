package com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.items;

import X.AbstractC767830TxS;
import X.C0TSQ;
import X.C0TWZ;
import X.C680150QfK;
import X.C680170QfM;
import X.C766110Tug;
import X.InterfaceC1233604lP;
import X.InterfaceC680210QfQ;
import X.InterfaceC756950Tfu;
import X.InterfaceC767910Txa;
import Y.AObjectS288S0100000_18;
import android.app.Dialog;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.ItemState;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.items.DeleteMediaBottomSheetDialog;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.items.DeleteMediaItem;
import com.ss.ugc.aweme.creative.CreationModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class DeleteMediaItem extends AbsUnifyEditorFunctionalItem implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final Lazy j;
    public final AObjectS288S0100000_18 k;
    public final AObjectS288S0100000_18 l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS288S0100000_18 f13578m;

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final CharSequence LJ() {
        return "删除";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final int LJFF() {
        return R.drawable.__res_0x7f0831b4;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final int LJIIIIZZ() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final AbstractC767830TxS LJII() {
        return C766110Tug.LIZIZ;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    public final CreationData LJIIJJI() {
        return (CreationData) this.i.getValue(this, n[4]);
    }

    public final InfiniWindowsPreviewApi LJIIL() {
        return (InfiniWindowsPreviewApi) this.e.getValue(this, n[0]);
    }

    public final InterfaceC756950Tfu LJIILIIL() {
        return (InterfaceC756950Tfu) this.g.getValue(this, n[2]);
    }

    public final UnifyEditorApi LJIILJJIL() {
        return (UnifyEditorApi) this.f.getValue(this, n[1]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final void LIZ() {
        LJIIL().Ph().observe(this.a, this.k);
        LJIIL().Y2().observe(this.a, this.l);
        LJIIL().Ec().observe(this.a, this.f13578m);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DeleteMediaItem.class, "infiniPreviewApi", "getInfiniPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DeleteMediaItem.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(DeleteMediaItem.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(DeleteMediaItem.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(DeleteMediaItem.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final void LIZLLL() {
        if (this.c == ItemState.STATE_DISABLE || ((Dialog) this.j.getValue()).isShowing()) {
            return;
        }
        UnifyEditorMobHelper.LJFF(LJIIJJI());
        ((BottomSheetDialog) this.j.getValue()).setCanceledOnTouchOutside(true);
        ((DeleteMediaBottomSheetDialog) this.j.getValue()).setOnConfirmListener(new InterfaceC1233604lP() { // from class: X.0Tuf
            @Override // X.InterfaceC1233604lP
            public final void LIZ(DeleteMediaBottomSheetDialog dialog) {
                boolean z;
                InfiniResourceMode type;
                Object next;
                InterfaceC741680SwN interfaceC741680SwN;
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                UnifyEditorMobHelper.LJI(this.LIZ.LJIIJJI());
                List<InterfaceC741680SwN> listLJJIJLIJ = this.LIZ.LJIILIIL().LJJIJLIJ();
                DeleteMediaItem deleteMediaItem = this.LIZ;
                Iterator<T> it = listLJJIJLIJ.iterator();
                while (true) {
                    z = false;
                    type = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (((InterfaceC741680SwN) next).getEditor().LJIIJ().LJJLIIJ(deleteMediaItem.LJIILJJIL().w61()) != null) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                InterfaceC741680SwN interfaceC741680SwN2 = (InterfaceC741680SwN) next;
                if (interfaceC741680SwN2 == null) {
                    return;
                }
                int iIndexOf = this.LIZ.LJIILIIL().LJJIJLIJ().indexOf(interfaceC741680SwN2);
                if (this.LIZ.LJIILIIL().LJJIJLIJ().size() == 2) {
                    if (iIndexOf == 0) {
                        interfaceC741680SwN = this.LIZ.LJIILIIL().LJJIJLIJ().get(1);
                    } else {
                        interfaceC741680SwN = this.LIZ.LJIILIIL().LJJIJLIJ().get(0);
                    }
                    InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) interfaceC741680SwN.getData().getOriginDataList());
                    if (infiniClipOriginalData != null) {
                        type = infiniClipOriginalData.getType();
                    }
                    if (type == InfiniResourceMode.VIDEO) {
                        DeleteMediaItem deleteMediaItem2 = this.LIZ;
                        CreativeStyleToastFactory.LIZJ((Context) deleteMediaItem2.h.getValue(deleteMediaItem2, DeleteMediaItem.n[3]), "暂不支持只保留一个视频");
                        CreativeMonitorExperiment.LJ("can_not_change_to_single_video");
                        return;
                    }
                }
                if (this.LIZ.LJIIL().Ae().getData().getPackData().size() > 1) {
                    this.LIZ.LJIIL().rV("UNIFY_EDITOR_FOCUS", false);
                    this.LIZ.LJIIL().K81(InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_DELETE, true, false, new ALambdaS491S0200000_18(this.LIZ, interfaceC741680SwN2, 255));
                    this.LIZ.LJIIL().rV("UNIFY_EDITOR_FOCUS", true);
                    return;
                }
                if (CreationReviewerExtKt.Z(this.LIZ.LJIIJJI())) {
                    List<InterfaceC732090Sgu> listLLJ = this.LIZ.LJIIL().r5().getEditor().LJIIJ().LLJ();
                    DeleteMediaItem deleteMediaItem3 = this.LIZ;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLLJ) {
                        if (!Intrinsics.areEqual(((InterfaceC732090Sgu) obj).LJJIJIIJI(), deleteMediaItem3.LJIILJJIL().w61())) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        if (((InterfaceC732090Sgu) it2.next()).getResourceInfo().getSecond().intValue() == 3) {
                            z = true;
                        }
                    }
                    if (!z) {
                        DeleteMediaItem deleteMediaItem4 = this.LIZ;
                        CreativeStyleToastFactory.LIZJ((Context) deleteMediaItem4.h.getValue(deleteMediaItem4, DeleteMediaItem.n[3]), "暂时需要保留一个视频");
                        return;
                    }
                }
                this.LIZ.LJIIL().RC(InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_DELETE, new ALambdaS902S0100000_18(this.LIZ, 816));
            }
        });
        LJIILJJIL().SN0(null, UnifyEditorApi.PausePreviewReason.DELETE_MEDIA);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((Dialog) this.j.getValue());
    }

    public final void LJIILL() {
        CreationModel creationModel = LJIIJJI().getEditReportModel().getCreationModel();
        if ((creationModel != null && Intrinsics.areEqual(creationModel.getDisableResourceRemove(), Boolean.TRUE)) || C0TWZ.LIZJ(LJIIJJI().getLivePhotoModel()) || InfiniPackDataReviewerExtKt.LJJJJLL(LJIIL().r5().getData()) || (LJIIL().Ae().getData().getPackData().size() <= 1 ? LJIIL().r5().getEditor().LJIIJ().getClipCount() <= 1 : LJIIL().Ae().getData().getPackData().size() <= C0TSQ.LIZIZ(LJIIJJI()))) {
            LJIIJ(ItemState.STATE_DISABLE);
        } else {
            LJIIJ(ItemState.STATE_ACTIVE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteMediaItem(ObjectContainer diContainer, InterfaceC767910Txa container) {
        super(container);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(container, "container");
        this.d = diContainer;
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZ(diContainer, UnifyEditorApi.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.h = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.i = C680170QfM.LIZ(diContainer, CreationData.class);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 820));
        this.k = new AObjectS288S0100000_18(this, 174);
        this.l = new AObjectS288S0100000_18(this, 172);
        this.f13578m = new AObjectS288S0100000_18(this, 173);
    }
}
