package com.ss.android.ugc.aweme.tools.infini.applytemplate.handler.image;

import X.AbstractC771170U6u;
import X.C0U6I;
import X.C0U6Y;
import X.C0U7D;
import X.C0U7K;
import X.C0U83;
import X.C425070Ges;
import X.C429880Gmd;
import X.C759160TjT;
import X.C760580Tll;
import X.C771070U6k;
import X.C771150U6s;
import X.C771160U6t;
import X.C771410U7s;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC771180U6v;
import X.InterfaceC771450U7w;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPacType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.launch.PixelPlasticPackComposer2NLEModelKt;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CKTemplateNewPackHandler implements InterfaceC771450U7w {
    public final InfiniWindowsPreviewApi LIZ;
    public final C0U7K LIZIZ;
    public final InterfaceC756950Tfu LIZJ;

    @Override // X.InterfaceC771450U7w
    public final AbstractC771170U6u getScene() {
        return new AbstractC771170U6u() { // from class: X.0U7C
        };
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZIZ(C771070U6k config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC771450U7w
    public final boolean LJI(C0U6I config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return config.LIZJ instanceof C0U7D;
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZ(C771410U7s config) {
        InterfaceC741680SwN interfaceC741680SwNPU;
        InterfaceC771180U6v interfaceC771180U6v;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZLLL)) {
            return;
        }
        C771160U6t c771160U6t = config.LJ;
        if (c771160U6t != null && (interfaceC771180U6v = c771160U6t.LIZIZ) != null) {
            interfaceC771180U6v.LJI();
        }
        List<PixelRequireMaterial> listLIZJ = null;
        C771150U6s.LIZ(this, "beforeApply", config.LIZLLL.LIZJ, null);
        C771160U6t c771160U6t2 = config.LJ;
        if (c771160U6t2 == null) {
            return;
        }
        InterfaceC741680SwN interfaceC741680SwN = config.LIZLLL.LIZIZ;
        PackEditorRuntime editor = interfaceC741680SwN.getEditor();
        if (!GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(config.LIZJ)) {
            List<InterfaceC732090Sgu> listLLJ = editor.LJIIJ().LLJ();
            if (listLLJ.size() > 1) {
                int i = 0;
                for (Object obj : listLLJ) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) obj;
                    if (i > 0) {
                        editor.LJIIJ().LJIILL(interfaceC732090Sgu.LJJIJIIJI());
                    }
                    i = i2;
                }
            }
            C0U6Y c0u6y = config.LIZLLL.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("多图 -> 单图 clips.size: ");
            sb.append(listLLJ.size());
            C771150U6s.LIZ(this, "beforeApply", c0u6y, StringBuilderCache.release(sb));
        }
        if (c771160U6t2.LJ && !C760580Tll.LJII(interfaceC741680SwN)) {
            CKGenericTemplateModel genericTemplateModel = config.LIZJ.getGenericTemplateModel();
            if (genericTemplateModel != null) {
                listLIZJ = PixelPlasticPackComposer2NLEModelKt.LIZJ(genericTemplateModel, true);
            }
            C0U7K c0u7k = this.LIZIZ;
            if (c0u7k != null && (interfaceC741680SwNPU = c0u7k.pU(interfaceC741680SwN, C0U83.LIZLLL(config.LIZJ), listLIZJ)) != null) {
                config.LJ.LJFF = interfaceC741680SwNPU;
                InfiniPackData data = interfaceC741680SwNPU.getData();
                if (data != null) {
                    data.setPackType(InfiniPacType.MULTI_PIXEL_TEMPLATE);
                }
                C0U6I c0u6i = config.LIZLLL;
                NPApplyTarget nPApplyTarget = new NPApplyTarget(interfaceC741680SwNPU.LJJIFFI());
                c0u6i.getClass();
                c0u6i.LIZ = nPApplyTarget;
                String uuid = interfaceC741680SwNPU.getData().getUuid();
                NLEModel model = interfaceC741680SwNPU.LJJIFFI();
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                Intrinsics.checkNotNullParameter(model, "model");
                C425070Ges.LIZLLL.put(uuid, model);
                C0U6Y c0u6y2 = config.LIZLLL.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("生成新生图  ");
                sb2.append(interfaceC741680SwNPU.getData().getUuid());
                sb2.append(" config.photoConfig.newPack: ");
                sb2.append(config.LJ.LJFF);
                C771150U6s.LIZ(this, "beforeApply", c0u6y2, StringBuilderCache.release(sb2));
            }
        }
        if (c771160U6t2.LIZLLL && C760580Tll.LJII(interfaceC741680SwN)) {
            NLEModel nLEModel = C425070Ges.LIZLLL.get(interfaceC741680SwN.getData().getUuid());
            if (nLEModel != null) {
                C0U6I c0u6i2 = config.LIZLLL;
                NPApplyTarget nPApplyTarget2 = new NPApplyTarget(nLEModel);
                c0u6i2.getClass();
                c0u6i2.LIZ = nPApplyTarget2;
            }
            C0U6Y c0u6y3 = config.LIZLLL.LIZJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("新生图切换 ");
            sb3.append(interfaceC741680SwN.getData().getUuid());
            sb3.append(" config.photoConfig.newPack: ");
            sb3.append(config.LJ.LJFF);
            C771150U6s.LIZ(this, "beforeApply", c0u6y3, StringBuilderCache.release(sb3));
        }
        if (c771160U6t2.LIZLLL && c771160U6t2.LJI) {
            interfaceC741680SwN.getData().setPackType(InfiniPacType.MULTI_PIXEL_TEMPLATE);
        }
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZLLL(C771410U7s c771410U7s, TaskStatus taskStatus) {
        C429880Gmd.LIZ(c771410U7s, taskStatus);
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJ(C771410U7s config, NPError nPError) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJFF(C771070U6k config, ArrayList<TrackChangeInfo> arrayList) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZJ)) {
            return;
        }
        C771150U6s.LIZ(this, "removeSuccess", config.LIZJ.LIZJ, null);
        InterfaceC741680SwN interfaceC741680SwN = config.LIZJ.LIZIZ;
        if (this.LIZJ.LJJIJLIJ().size() == 1 && C760580Tll.LJII(interfaceC741680SwN)) {
            interfaceC741680SwN.getEditor().LJIJI();
            PackEditorRuntime editor = interfaceC741680SwN.getEditor();
            List<InterfaceC732090Sgu> listLLJ = editor.LJIIJ().LLJ();
            if (listLLJ.size() > 1) {
                int i = 0;
                for (Object obj : listLLJ) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) obj;
                    if (i > 0) {
                        editor.LJIIJ().LJIILL(interfaceC732090Sgu.LJJIJIIJI());
                    }
                    i = i2;
                }
            }
        }
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZJ(C771410U7s config, ArrayList<TrackChangeInfo> arrayList) {
        Boolean boolValueOf;
        InterfaceC741680SwN interfaceC741680SwN;
        InterfaceC741680SwN interfaceC741680SwN2;
        PackEditorRuntime editor;
        InterfaceC771180U6v interfaceC771180U6v;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZLLL)) {
            return;
        }
        InterfaceC741680SwN interfaceC741680SwN3 = null;
        C771150U6s.LIZ(this, "applySuccess", config.LIZLLL.LIZJ, null);
        C771160U6t c771160U6t = config.LJ;
        if (c771160U6t != null && (interfaceC771180U6v = c771160U6t.LIZIZ) != null) {
            interfaceC771180U6v.LIZJ();
        }
        if (C771150U6s.LIZJ(config)) {
            C771160U6t c771160U6t2 = config.LJ;
            if (c771160U6t2 != null) {
                boolValueOf = Boolean.valueOf(c771160U6t2.LJI);
            } else {
                boolValueOf = null;
            }
            if (C759160TjT.LIZLLL(boolValueOf)) {
                InterfaceC756950Tfu interfaceC756950Tfu = this.LIZJ;
                C771160U6t c771160U6t3 = config.LJ;
                if (c771160U6t3 != null) {
                    interfaceC741680SwN3 = c771160U6t3.LJFF;
                }
                Intrinsics.checkNotNull(interfaceC741680SwN3);
                interfaceC756950Tfu.LJJII(CollectionsKt__CollectionsJVMKt.listOf(interfaceC741680SwN3), AFLambdaS375S0000000_18.get$arr$(BuildConfig.VERSION_CODE), false);
            } else {
                InterfaceC756950Tfu interfaceC756950Tfu2 = this.LIZJ;
                C771160U6t c771160U6t4 = config.LJ;
                if (c771160U6t4 != null) {
                    interfaceC741680SwN3 = c771160U6t4.LJFF;
                }
                Intrinsics.checkNotNull(interfaceC741680SwN3);
                interfaceC756950Tfu2.LJIIZILJ(this.LIZJ.LJJIJLIJ().indexOf(config.LJ.LIZ), interfaceC741680SwN3);
            }
            if (config.LJ.LJFF != null && CollectionsKt___CollectionsKt.contains(this.LIZJ.LJJIJLIJ(), config.LJ.LJFF) && (interfaceC741680SwN = config.LJ.LJFF) != null && interfaceC741680SwN.LJIL() != null && (interfaceC741680SwN2 = config.LJ.LJFF) != null && (editor = interfaceC741680SwN2.getEditor()) != null) {
                PackEditor.LIZ(editor);
            }
        }
    }

    public CKTemplateNewPackHandler(InfiniWindowsPreviewApi windowsPreviewApi, C0U7K c0u7k, InterfaceC756950Tfu infProject) {
        Intrinsics.checkNotNullParameter(windowsPreviewApi, "windowsPreviewApi");
        Intrinsics.checkNotNullParameter(infProject, "infProject");
        this.LIZ = windowsPreviewApi;
        this.LIZIZ = c0u7k;
        this.LIZJ = infProject;
    }
}
