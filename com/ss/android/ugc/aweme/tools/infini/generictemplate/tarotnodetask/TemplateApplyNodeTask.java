package com.ss.android.ugc.aweme.tools.infini.generictemplate.tarotnodetask;

import X.AbstractC771260U7d;
import X.C0R93;
import X.C0T42;
import X.C0UC9;
import X.C2268221DjV;
import X.C620802Nn;
import X.C771340U7l;
import X.C771350U7m;
import X.C771410U7s;
import X.C771420U7t;
import X.InterfaceC1876150yoU;
import X.InterfaceC422920GbP;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TemplateApplyNodeTask extends AbstractC771260U7d {
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(630));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(797));
    public CKGenericTemplateModel s;

    /* renamed from: t, reason: collision with root package name */
    public C0UC9 f13372t;
    public C771410U7s u;
    public C771420U7t v;

    @Override // X.AbstractC771260U7d, X.C0REJ
    public final void LIZLLL(C0T42 args) {
        CKGenericTemplateModel cKGenericTemplateModel;
        Object next;
        C771410U7s c771410U7s;
        Object next2;
        Object next3;
        Object next4;
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            cKGenericTemplateModel = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C771340U7l) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C771340U7l)) {
            next = null;
        }
        C771340U7l c771340U7l = (C771340U7l) next;
        if (c771340U7l != null) {
            c771410U7s = c771340U7l.LIZ;
        } else {
            c771410U7s = null;
        }
        this.u = c771410U7s;
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof C771420U7t)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C771420U7t)) {
            next2 = null;
        }
        this.v = (C771420U7t) next2;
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
        this.f13372t = (C0UC9) next3;
        Iterator<T> it4 = args.LIZ.iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (next4 == null || (next4 instanceof C771350U7m)) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (!(next4 instanceof C771350U7m)) {
            next4 = null;
        }
        C771350U7m c771350U7m = (C771350U7m) next4;
        if (c771350U7m != null) {
            cKGenericTemplateModel = c771350U7m.LIZJ;
        }
        this.s = cKGenericTemplateModel;
    }

    @Override // X.C0REJ, X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd1;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        super.LIZJ(args, nodeCallback);
        if (this.u == null) {
            ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-24, new Exception("applyConfig is null"));
            return;
        }
        if (this.v == null) {
            ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-20, new Exception("apply manager is null"));
            return;
        }
        InterfaceC1876150yoU interfaceC1876150yoU = (InterfaceC1876150yoU) this.q.getValue();
        C771410U7s c771410U7s = this.u;
        Intrinsics.checkNotNull(c771410U7s);
        if (interfaceC1876150yoU.isGenericTemplateReady(c771410U7s.LIZJ)) {
            C771410U7s c771410U7s2 = this.u;
            Intrinsics.checkNotNull(c771410U7s2);
            ((InterfaceC422920GbP) this.r.getValue()).LIZ(c771410U7s2.LIZJ, c771410U7s2.LIZIZ, new ALambdaS292S0300000_18(this, c771410U7s2, nodeCallback, 57), AFLambdaS375S0000000_18.get$arr$(252));
            return;
        }
        final C771410U7s c771410U7s3 = this.u;
        Intrinsics.checkNotNull(c771410U7s3);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final GenericTemplate genericTemplate = c771410U7s3.LIZJ;
        EditSlideGenericPerfMonitor.LJIILLIIL(genericTemplate, jCurrentTimeMillis);
        C0UC9 c0uc9 = this.f13372t;
        if (c0uc9 != null && (editEffectPanelPerfMonitorWd1 = c0uc9.Wd1()) != null) {
            editEffectPanelPerfMonitorWd1.LJJII(genericTemplate, jCurrentTimeMillis);
        }
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        appGenericTemplateService.LJIILL(genericTemplate);
        final WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
        ((InterfaceC1876150yoU) this.q.getValue()).LJIIIIZZ(genericTemplate, ResourcePriorityStrategy.InsertFrontAndPauseRunning, new NPGenericTemplatePresetProcessCallback() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.tarotnodetask.TemplateApplyNodeTask$fetchGenericTemplateAndApply$1
            public final /* synthetic */ boolean LIZIZ = true;

            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
            public final void onProgress(float f) {
                String template_id;
                super.onProgress(f);
                CKGenericTemplateModel cKGenericTemplateModel = this.s;
                String template_id2 = null;
                if (cKGenericTemplateModel != null) {
                    template_id = cKGenericTemplateModel.getTemplate_id();
                } else {
                    template_id = null;
                }
                CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
                if (genericTemplateModel != null) {
                    template_id2 = genericTemplateModel.getTemplate_id();
                }
                Intrinsics.areEqual(template_id, template_id2);
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
            public final void onSuccess(NPPreset nPPreset) {
                String template_id;
                String str;
                super.onSuccess(nPPreset);
                C2268221DjV.LIZ().LJJJLZIJ();
                AppGenericTemplateService.LIZ.LJIILJJIL(genericTemplate, nPPreset);
                if (this.LIZIZ) {
                    EditSlideGenericPerfMonitor.LJIILL(genericTemplate, System.currentTimeMillis());
                }
                CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
                if (genericTemplateModel != null) {
                    long j = jCurrentTimeMillis;
                    if (this.LIZIZ) {
                        str = "Apply";
                    } else {
                        str = "Preload";
                    }
                    EditSlideGenericPerfMonitor.LJ(genericTemplateModel, false, true, j, str, null, 1, false, 128);
                }
                CKGenericTemplateModel cKGenericTemplateModel = this.s;
                String template_id2 = null;
                if (cKGenericTemplateModel != null) {
                    template_id = cKGenericTemplateModel.getTemplate_id();
                } else {
                    template_id = null;
                }
                CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
                if (genericTemplateModel2 != null) {
                    template_id2 = genericTemplateModel2.getTemplate_id();
                }
                if (Intrinsics.areEqual(template_id, template_id2) && this.LIZIZ) {
                    C620802Nn.LIZ(new ALambdaS292S0300000_18(this, c771410U7s3, startNodeCallback, 58));
                }
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
            public final void onFailure(NPError nPError) {
                String template_id;
                String str;
                Integer numValueOf;
                String msg;
                EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd12;
                Integer numValueOf2;
                String msg2;
                C0UC9 c0uc92;
                EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd13;
                super.onFailure(nPError);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (nPError != null && nPError.getCode() == -108) {
                    if (this.LIZIZ && (c0uc92 = this.f13372t) != null && (editEffectPanelPerfMonitorWd13 = c0uc92.Wd1()) != null) {
                        GenericTemplate genericTemplate2 = genericTemplate;
                        String msg3 = nPError.getMsg();
                        String msg4 = nPError.getMsg();
                        if (msg4 == null) {
                            msg4 = "fetchGenericTemplate callback cancel event";
                        }
                        editEffectPanelPerfMonitorWd13.LJIJJ(genericTemplate2, jCurrentTimeMillis2, -108, msg3, msg4, false);
                        return;
                    }
                    return;
                }
                String template_id2 = null;
                if (this.LIZIZ) {
                    GenericTemplate genericTemplate3 = genericTemplate;
                    if (nPError != null) {
                        numValueOf = Integer.valueOf(nPError.getCode());
                        msg = nPError.getMsg();
                    } else {
                        numValueOf = null;
                        msg = null;
                    }
                    EditSlideGenericPerfMonitor.LIZJ(genericTemplate3, numValueOf, msg);
                    C0UC9 c0uc93 = this.f13372t;
                    if (c0uc93 != null && (editEffectPanelPerfMonitorWd12 = c0uc93.Wd1()) != null) {
                        GenericTemplate genericTemplate4 = genericTemplate;
                        if (nPError != null) {
                            numValueOf2 = Integer.valueOf(nPError.getCode());
                            msg2 = nPError.getMsg();
                        } else {
                            numValueOf2 = null;
                            msg2 = null;
                        }
                        EditEffectPanelPerfMonitor.LJIL(editEffectPanelPerfMonitorWd12, genericTemplate4, jCurrentTimeMillis2, numValueOf2, msg2, null, null, 48);
                    }
                }
                CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
                if (genericTemplateModel != null) {
                    long j = jCurrentTimeMillis;
                    if (this.LIZIZ) {
                        str = "Apply";
                    } else {
                        str = "Preload";
                    }
                    EditSlideGenericPerfMonitor.LJ(genericTemplateModel, false, false, j, str, nPError, 1, false, 128);
                }
                CKGenericTemplateModel cKGenericTemplateModel = this.s;
                if (cKGenericTemplateModel != null) {
                    template_id = cKGenericTemplateModel.getTemplate_id();
                } else {
                    template_id = null;
                }
                CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
                if (genericTemplateModel2 != null) {
                    template_id2 = genericTemplateModel2.getTemplate_id();
                }
                Intrinsics.areEqual(template_id, template_id2);
            }
        });
    }
}
