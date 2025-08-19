package com.ss.android.ugc.aweme.tools.infini.binding;

import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC725620SRp;
import X.InterfaceC741680SwN;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class AudioBinding extends BaseDataBinding {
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

    public final InterfaceC725620SRp LIZLLL() {
        return (InterfaceC725620SRp) this.c.getValue(this, d[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AudioBinding.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    public AudioBinding(ObjectContainer diContainer) {
        DataBindingBizType bizType = DataBindingBizType.TYPE_AUDIO;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        this.a = diContainer;
        this.b = bizType;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0229  */
    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.InterfaceC741680SwN r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.binding.AudioBinding.LIZ(X.0SwN, java.lang.String):void");
    }
}
