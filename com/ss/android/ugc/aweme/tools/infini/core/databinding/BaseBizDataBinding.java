package com.ss.android.ugc.aweme.tools.infini.core.databinding;

import X.C0SMK;
import X.C0SMN;
import X.C1G59;
import X.C724160SLz;
import X.InterfaceC741680SwN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class BaseBizDataBinding<T> implements DataBinding {
    public final ObjectContainer a;
    public final DataBindingBizType b;
    public final String c;
    public final Class<T> d;
    public final Gson e;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public void GK(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    public abstract void LIZLLL(InterfaceC741680SwN interfaceC741680SwN, T t2);

    public abstract void LJ(InterfaceC741680SwN interfaceC741680SwN, T t2);

    public abstract void LJFF(InterfaceC741680SwN interfaceC741680SwN, T t2);

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public void ZI0(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public void wS(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    public final Class<T> LIZ() {
        return this.d;
    }

    public final Gson LIZIZ() {
        return this.e;
    }

    public final String LIZJ() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public DataBindingBizType getBizType() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public String LJLL() {
        return C0SMK.LIZ(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public void bs0(InterfaceC741680SwN pack, String scene, List<VeDiffInfo> list) {
        Object objFromJson;
        T next;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                objFromJson = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((VeDiffInfo) next).getExtraKey(), this.c)) {
                        break;
                    }
                } else {
                    next = (T) null;
                    break;
                }
            }
            VeDiffInfo veDiffInfo = next;
            if (veDiffInfo != null) {
                String extra = pack.getEditor().LIZ.LJIIIZ().getExtra(veDiffInfo.getExtraKey());
                Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
                try {
                    objFromJson = this.e.fromJson(extra, (Class) this.d);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.databinding.bas234", "f", "java/lang/Exception", ProfileManager.VERSION);
                    C1G59.LJI(C0SMN.LIZIZ, "(" + LJLL() + ").from | e(" + e + ')');
                }
                int i = C724160SLz.LIZ[veDiffInfo.getChangeType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            C0SMN c0smn = C0SMN.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('(');
                            sb.append(LJLL());
                            sb.append(").reload | middle-delete | value(");
                            sb.append(objFromJson);
                            sb.append(')');
                            C1G59.LJIILIIL(c0smn, StringBuilderCache.release(sb));
                            LJ(pack, objFromJson);
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    C0SMN c0smn2 = C0SMN.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('(');
                    sb2.append(LJLL());
                    sb2.append(").reload | middle-add | value(");
                    sb2.append(objFromJson);
                    sb2.append(')');
                    C1G59.LJIILIIL(c0smn2, StringBuilderCache.release(sb2));
                    LIZLLL(pack, objFromJson);
                    return;
                }
                C0SMN c0smn3 = C0SMN.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append('(');
                sb3.append(LJLL());
                sb3.append(").reload | middle-update | value(");
                sb3.append(objFromJson);
                sb3.append(')');
                C1G59.LJIILIIL(c0smn3, StringBuilderCache.release(sb3));
                LJFF(pack, objFromJson);
            }
        }
    }

    public BaseBizDataBinding(ObjectContainer diContainer, DataBindingBizType bizType, String key, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.a = diContainer;
        this.b = bizType;
        this.c = key;
        this.d = clazz;
        this.e = CreativeNetworkFactory.LIZLLL();
    }
}
