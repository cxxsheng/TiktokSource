package com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.items;

import X.AbstractC767830TxS;
import X.C1177504cM;
import X.C680150QfK;
import X.C680170QfM;
import X.C764350Trq;
import X.C817760Vvn;
import X.InterfaceC680210QfQ;
import X.InterfaceC756950Tfu;
import X.InterfaceC767910Txa;
import Y.AObjectS288S0100000_18;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.ItemState;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class AdjustRangeItem extends AbsUnifyEditorFunctionalItem implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final AObjectS288S0100000_18 h;

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final int LJFF() {
        return R.drawable.__res_0x7f0831b1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final int LJIIIIZZ() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final AbstractC767830TxS LJII() {
        return new AbstractC767830TxS() { // from class: X.0TxT
        };
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final CharSequence LJ() {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114e0c);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }

    public final UnifyEditorApi LJIIL() {
        return (UnifyEditorApi) this.f.getValue(this, i[1]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final void LIZLLL() {
        ItemState itemState = this.c;
        if (itemState != ItemState.STATE_DISABLE && itemState != ItemState.STATE_DISABLE_ON) {
            LJIIL().A11();
            LJIIL().Pq();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final boolean LJIIIZ() {
        if (((C764350Trq) LJIIL().yf0().getValue()).LIZ == UnifyEditorApi.Function.TRIM) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AdjustRangeItem.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AdjustRangeItem.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AdjustRangeItem.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final void LIZ() {
        LJIIL().yf0().observe(this.a, this.h);
        LJIIL().Y6().observe(this.a, new AObjectS288S0100000_18(this, 171));
        LJIIL().vc().observe(this.a, new C1177504cM(new ALambdaS902S0100000_18(this, 815)));
    }

    public final void LJIIJJI(int i2) {
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = i;
        if (((InterfaceC756950Tfu) c680150QfK.getValue(this, kPropertyArr[0])).LJJIJLIJ().size() > 1) {
            if (((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) ((InfiniWindowsPreviewApi) this.g.getValue(this, kPropertyArr[2])).r5().getData().getOriginDataList())).getType() == InfiniResourceMode.VIDEO) {
                LJIIJ(ItemState.STATE_ACTIVE);
                return;
            } else {
                LJIIJ(ItemState.STATE_DISABLE);
                return;
            }
        }
        LJIIJ(ItemState.STATE_ACTIVE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustRangeItem(ObjectContainer diContainer, InterfaceC767910Txa container) {
        super(container);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(container, "container");
        this.d = diContainer;
        this.e = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.f = C680170QfM.LIZ(diContainer, UnifyEditorApi.class);
        this.g = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.h = new AObjectS288S0100000_18(this, 170);
    }
}
