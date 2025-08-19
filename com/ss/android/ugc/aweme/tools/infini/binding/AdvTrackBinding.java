package com.ss.android.ugc.aweme.tools.infini.binding;

import X.C0SPH;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC741680SwN;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditorData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseBizDataBinding;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class AdvTrackBinding extends BaseBizDataBinding<InfiniAdvanceEditorData> {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final C680160QfL f;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AdvTrackBinding.class, "advEditorApi", "getAdvEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseBizDataBinding
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public void LIZLLL(InterfaceC741680SwN pack, InfiniAdvanceEditorData infiniAdvanceEditorData) {
        C0SPH c0sph;
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (infiniAdvanceEditorData != null && (c0sph = (C0SPH) this.f.getValue(this, g[0])) != null) {
            c0sph.x90(infiniAdvanceEditorData);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseBizDataBinding
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public void LJ(InterfaceC741680SwN pack, InfiniAdvanceEditorData infiniAdvanceEditorData) {
        C0SPH c0sph;
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (infiniAdvanceEditorData != null && (c0sph = (C0SPH) this.f.getValue(this, g[0])) != null) {
            c0sph.x90(infiniAdvanceEditorData);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseBizDataBinding
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public void LJFF(InterfaceC741680SwN pack, InfiniAdvanceEditorData infiniAdvanceEditorData) {
        C0SPH c0sph;
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (infiniAdvanceEditorData != null && (c0sph = (C0SPH) this.f.getValue(this, g[0])) != null) {
            c0sph.x90(infiniAdvanceEditorData);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvTrackBinding(ObjectContainer diContainer, DataBindingBizType bizType, Class<InfiniAdvanceEditorData> clazz) {
        super(diContainer, bizType, BizBindingKey.ADV_TRACK.getKey(), clazz);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.f = C680170QfM.LIZIZ(getDiContainer(), C0SPH.class);
    }
}
