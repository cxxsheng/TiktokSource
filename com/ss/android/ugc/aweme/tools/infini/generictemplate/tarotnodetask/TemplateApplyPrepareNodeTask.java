package com.ss.android.ugc.aweme.tools.infini.generictemplate.tarotnodetask;

import X.AbstractC771260U7d;
import X.C0R93;
import X.C0SGT;
import X.C0T42;
import X.C0U6I;
import X.C0U6K;
import X.C0U6P;
import X.C0U6Q;
import X.C0U6Y;
import X.C0U80;
import X.C0UC9;
import X.C771190U6w;
import X.C771200U6x;
import X.C771210U6y;
import X.C771220U6z;
import X.C771340U7l;
import X.C771350U7m;
import X.C771410U7s;
import X.InterfaceC771310U7i;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.handler.image.CKTemplateNewPackHandler;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.GenericTemplateMusicComponent$genericTemplateApplyStatusCallback$1;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TemplateApplyPrepareNodeTask extends AbstractC771260U7d {
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 697));
    public InfiniWindowsPreviewApi r;
    public C0UC9 s;

    /* renamed from: t, reason: collision with root package name */
    public CreationData f13373t;
    public NPApplyTarget u;

    @Override // X.AbstractC771260U7d, X.C0REJ
    public final void LIZLLL(C0T42 args) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Object next5;
        Intrinsics.checkNotNullParameter(args, "args");
        super.LIZLLL(args);
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof MutableLiveData)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        boolean z = next instanceof MutableLiveData;
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof InfiniWindowsPreviewApi)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof InfiniWindowsPreviewApi)) {
            next2 = null;
        }
        this.r = (InfiniWindowsPreviewApi) next2;
        Iterator<T> it3 = args.LIZ.iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 == null || (next3 instanceof C0UC9)) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof C0UC9)) {
            next3 = null;
        }
        this.s = (C0UC9) next3;
        Iterator<T> it4 = args.LIZ.iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (next4 == null || (next4 instanceof CreationData)) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (!(next4 instanceof CreationData)) {
            next4 = null;
        }
        this.f13373t = (CreationData) next4;
        Iterator<T> it5 = args.LIZ.iterator();
        while (true) {
            if (it5.hasNext()) {
                next5 = it5.next();
                if (next5 == null || (next5 instanceof NPApplyTarget)) {
                    break;
                }
            } else {
                next5 = null;
                break;
            }
        }
        if (next5 instanceof NPApplyTarget) {
            obj = next5;
        }
        this.u = (NPApplyTarget) obj;
    }

    @Override // X.C0REJ, X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Object obj;
        Object next;
        CKGenericTemplateModel cKGenericTemplateModel;
        Object next2;
        Object next3;
        GenericTemplateMusicComponent$genericTemplateApplyStatusCallback$1 genericTemplateMusicComponent$genericTemplateApplyStatusCallback$1NF;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        super.LIZJ(args, nodeCallback);
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C771350U7m) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C771350U7m)) {
            next = null;
        }
        C771350U7m c771350U7m = (C771350U7m) next;
        if (c771350U7m != null && (cKGenericTemplateModel = c771350U7m.LIZ) != null) {
            if (this.r == null) {
                ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-22, new Exception("infini WindowsPreviewApi is null"));
                return;
            }
            Iterator<T> it2 = args.LIZ.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (next2 instanceof C0U6Y) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof C0U6Y)) {
                next2 = null;
            }
            C0U6Y c0u6y = (C0U6Y) next2;
            if (c0u6y == null) {
                ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-21, new Exception("video scene is null"));
                return;
            }
            if (this.f13373t == null) {
                ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-23, new Exception("creationData is null"));
                return;
            }
            if (this.u == null) {
                ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-27, new Exception("tarot pack is null"));
                return;
            }
            final GenericTemplate genericTemplate = new GenericTemplate(cKGenericTemplateModel);
            String str = (String) this.q.getValue();
            NPApplyTarget nPApplyTarget = this.u;
            Intrinsics.checkNotNull(nPApplyTarget);
            InfiniWindowsPreviewApi infiniWindowsPreviewApi = this.r;
            Intrinsics.checkNotNull(infiniWindowsPreviewApi);
            C771410U7s c771410U7s = new C771410U7s(str, genericTemplate, new C0U6I(nPApplyTarget, infiniWindowsPreviewApi.r5(), c0u6y, null, 24), null, new C0U6P(new C0U6Q() { // from class: X.0U7S
                @Override // X.C0U6Q
                public final void LIZLLL(Map<String, ? extends Object> map) {
                    Intrinsics.checkNotNullParameter(map, "map");
                }

                @Override // X.C0U6Q
                public final void LJ(String str2) {
                }

                @Override // X.C0U6Q
                public final void LJFF(List<C0U82> list) {
                }

                @Override // X.C0U6Q
                public final void LIZ() {
                    EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd1;
                    C0UC9 c0uc9 = this.LIZ.s;
                    if (c0uc9 != null && (editEffectPanelPerfMonitorWd1 = c0uc9.Wd1()) != null) {
                        editEffectPanelPerfMonitorWd1.LJJI(genericTemplate, System.currentTimeMillis());
                    }
                }

                @Override // X.C0U6Q
                public final void LIZIZ() {
                    EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd1;
                    C0UC9 c0uc9 = this.LIZ.s;
                    if (c0uc9 != null && (editEffectPanelPerfMonitorWd1 = c0uc9.Wd1()) != null) {
                        editEffectPanelPerfMonitorWd1.LJJIJ(genericTemplate, System.currentTimeMillis());
                    }
                }

                @Override // X.C0U6Q
                public final void LIZJ() {
                    EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd1;
                    C0UC9 c0uc9 = this.LIZ.s;
                    if (c0uc9 != null && (editEffectPanelPerfMonitorWd1 = c0uc9.Wd1()) != null) {
                        editEffectPanelPerfMonitorWd1.LJJIII(genericTemplate, System.currentTimeMillis());
                    }
                }
            }), 80);
            InterfaceC771310U7i interfaceC771310U7i = this.p;
            if (interfaceC771310U7i != null) {
                interfaceC771310U7i.LIZ(c771410U7s);
            }
            CKTemplateNewPackHandler cKTemplateNewPackHandler = this.i;
            if (cKTemplateNewPackHandler != null) {
                cKTemplateNewPackHandler.LIZ(c771410U7s);
            }
            C771190U6w c771190U6w = this.d;
            if (c771190U6w != null) {
                c771190U6w.LIZ(c771410U7s);
            }
            C771220U6z c771220U6z = this.k;
            if (c771220U6z != null) {
                c771220U6z.LIZ(c771410U7s);
            }
            C0U6K c0u6k = this.l;
            if (c0u6k != null) {
                c0u6k.LIZ(c771410U7s);
            }
            C0U80 c0u80 = this.f2318m;
            if (c0u80 != null) {
                c0u80.Lv0(c771410U7s);
            }
            C771200U6x c771200U6x = this.g;
            if (c771200U6x != null) {
                c771200U6x.LIZ(c771410U7s);
            }
            C0SGT c0sgt = this.o;
            if (c0sgt != null && (genericTemplateMusicComponent$genericTemplateApplyStatusCallback$1NF = c0sgt.nF()) != null) {
                genericTemplateMusicComponent$genericTemplateApplyStatusCallback$1NF.LIZIZ(c771410U7s.LIZJ.getGenericTemplateModel());
            }
            C771210U6y c771210U6y = this.j;
            if (c771210U6y != null) {
                c771210U6y.LIZ(c771410U7s);
            }
            Iterator<T> it3 = args.LIZ.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next3 = it3.next();
                    if (next3 instanceof C771340U7l) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            if (next3 instanceof C771340U7l) {
                obj = next3;
            }
            C771340U7l c771340U7l = (C771340U7l) obj;
            if (c771340U7l != null) {
                c771340U7l.LIZ = c771410U7s;
            }
            ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(c771410U7s, false);
            return;
        }
        ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-9, new Exception("template model is null"));
    }
}
