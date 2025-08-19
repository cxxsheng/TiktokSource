package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.cutout;

import X.C713980Rsn;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.cutout.CutoutTemplateFetcher;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.cutout.CutoutUpdateOperation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NLECutoutEditorImpl implements INLECutoutEditor {
    public final NLEModel LIZ;
    public Function1<? super BaseOperation, Unit> LIZIZ;
    public final HashMap<String, C713980Rsn> LIZJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.cutout.INLECutoutEditor
    public final C713980Rsn LJLI(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return this.LIZJ.get(uuid);
    }

    public NLECutoutEditorImpl(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        this.LIZ = nleModel;
        this.LIZJ = new HashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor
    public final void LJFF(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        LinkedList<C713980Rsn> linkedListLIZIZ = new CutoutTemplateFetcher(AFLambdaS373S0000000_17.get$arr$(139)).LIZIZ(nleModel);
        this.LIZJ.clear();
        Iterator<C713980Rsn> it = linkedListLIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C713980Rsn next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C713980Rsn c713980Rsn = next;
            HashMap<String, C713980Rsn> map = this.LIZJ;
            String uuid = c713980Rsn.getUuid();
            Intrinsics.checkNotNull(uuid);
            map.put(uuid, c713980Rsn);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.cutout.INLECutoutEditor
    public final float[] LJJIJL(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C713980Rsn c713980Rsn = this.LIZJ.get(uuid);
        if (c713980Rsn == null) {
            return new float[]{0.5f, 0.5f, 0.5f, 0.5f};
        }
        float y = c713980Rsn.getY();
        float f = 2;
        float x = c713980Rsn.getX() / f;
        float f2 = y / f;
        return new float[]{(c713980Rsn.a - x) * c713980Rsn.getScale(), (c713980Rsn.b + f2) * c713980Rsn.getScale(), (c713980Rsn.a + x) * c713980Rsn.getScale(), (c713980Rsn.b - f2) * c713980Rsn.getScale()};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.cutout.INLECutoutEditor
    public final void LJJLI(String uuid, float f, float f2, Float f3, Float f4, Boolean bool) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C713980Rsn c713980Rsn = this.LIZJ.get(uuid);
        if (c713980Rsn != null) {
            c713980Rsn.a = f;
            c713980Rsn.b = f2;
            if (bool != null) {
                c713980Rsn.setMirrorX(bool.booleanValue());
            }
            if (f3 != null) {
                c713980Rsn.setRotation(f3.floatValue());
            }
            if (f4 != null) {
                c713980Rsn.setScale(f4.floatValue());
            }
            Function1<? super BaseOperation, Unit> function1 = this.LIZIZ;
            if (function1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handleOperation");
                function1 = null;
            }
            function1.invoke(new CutoutUpdateOperation(c713980Rsn, uuid));
        }
    }
}
