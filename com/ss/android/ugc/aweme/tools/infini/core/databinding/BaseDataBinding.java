package com.ss.android.ugc.aweme.tools.infini.core.databinding;

import X.C0SLR;
import X.C0SMK;
import X.C0SMN;
import X.C1G59;
import X.InterfaceC741680SwN;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DiffType;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class BaseDataBinding implements DataBinding {
    public void LIZ(InterfaceC741680SwN pack, String scene) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    public void LIZIZ(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    public void LIZJ(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final String LJLL() {
        return C0SMK.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void bs0(InterfaceC741680SwN pack, String scene, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C0SMN c0smn = C0SMN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(C0SMK.LIZ(this));
        sb.append(").reload | middle-before");
        C1G59.LJIILIIL(c0smn, StringBuilderCache.release(sb));
        LIZIZ(pack);
        pack.getEditor().LJIIZILJ().beginTransaction();
        if (list != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                DiffType changeType = ((VeDiffInfo) obj).getChangeType();
                Object arrayList = linkedHashMap.get(changeType);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(changeType, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            for (DiffType diffType : linkedHashMap.keySet()) {
                int i = C0SLR.LIZ[diffType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            C0SMN c0smn2 = C0SMN.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append('(');
                            sb2.append(C0SMK.LIZ(this));
                            sb2.append(").reload | middle-delete");
                            C1G59.LJIILIIL(c0smn2, StringBuilderCache.release(sb2));
                            GK(pack, (List) linkedHashMap.get(diffType));
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        C0SMN c0smn3 = C0SMN.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append('(');
                        sb3.append(C0SMK.LIZ(this));
                        sb3.append(").reload | middle-add");
                        C1G59.LJIILIIL(c0smn3, StringBuilderCache.release(sb3));
                        ZI0(pack, (List) linkedHashMap.get(diffType));
                    }
                } else {
                    C0SMN c0smn4 = C0SMN.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append('(');
                    sb4.append(C0SMK.LIZ(this));
                    sb4.append(").reload | middle-update");
                    C1G59.LJIILIIL(c0smn4, StringBuilderCache.release(sb4));
                    wS(pack, (List) linkedHashMap.get(diffType));
                }
            }
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append('(');
            sb5.append(C0SMK.LIZ(this));
            sb5.append(").reload | middle-refreshAll");
            C1G59.LJIILIIL(c0smn, StringBuilderCache.release(sb5));
            LIZJ(pack);
        }
        pack.getEditor().LJIIZILJ().endTransaction();
        C0SMN c0smn5 = C0SMN.LIZIZ;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append('(');
        sb6.append(C0SMK.LIZ(this));
        sb6.append(").reload | middle-after");
        C1G59.LJIILIIL(c0smn5, StringBuilderCache.release(sb6));
        LIZ(pack, scene);
    }
}
