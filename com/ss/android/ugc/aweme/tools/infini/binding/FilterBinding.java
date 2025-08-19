package com.ss.android.ugc.aweme.tools.infini.binding;

import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC741680SwN;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class FilterBinding extends BaseDataBinding {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final DataBindingBizType b;
    public final C680160QfL c;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void GK(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void ZI0(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void wS(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final DataBindingBizType getBizType() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FilterBinding.class, "filterApi", "getFilterApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    public FilterBinding(ObjectContainer diContainer) {
        DataBindingBizType bizType = DataBindingBizType.TYPE_FILTER;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        this.a = diContainer;
        this.b = bizType;
        this.c = C680170QfM.LIZIZ(diContainer, InfiniFilterApi.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding
    public final void LIZIZ(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        IFilterEditor iFilterEditorLJIIIIZZ = pack.getEditor().LJIIIIZZ();
        NLEModel nLEModelLJIIIZ = pack.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        iFilterEditorLJIIIIZZ.LJFF(nLEModelLJIIIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0079  */
    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.InterfaceC741680SwN r19) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.binding.FilterBinding.LIZJ(X.0SwN):void");
    }
}
