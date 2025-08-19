package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo;

import X.C0SMA;
import X.C0SMB;
import X.C0SMC;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class UndoEditorImpl implements IUndoEditor {
    public final NLEEditor LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public final Gson LIZLLL;
    public Function1<? super Boolean, Unit> LJ;
    public C0SMC LJFF;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.IUndoEditor
    public final void LLFF() {
        this.LIZ.LJIJ(0L, 0L);
        C0SMC c0smc = this.LJFF;
        if (c0smc != null) {
            c0smc.removeAll();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.IUndoEditor
    public final void beginTransaction() {
        this.LIZIZ = true;
        this.LIZJ++;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.IUndoEditor
    public final void endTransaction() {
        this.LIZIZ = false;
        int i = this.LIZJ - 1;
        this.LIZJ = i;
        if (i < 0) {
            this.LIZJ = 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.IUndoEditor
    public final boolean LJZ() {
        if (this.LIZ.LJII().LIZJ().size() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.IUndoEditor
    public final void LJLLI(Function1<? super Boolean, Unit> function1) {
        this.LJ = function1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.IUndoEditor
    public final void LLJIJIL(C0SMA c0sma) {
        this.LJFF = c0sma;
    }

    public UndoEditorImpl(NLEEditor editor) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.LIZ = editor;
        this.LIZLLL = new Gson();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.IUndoEditor
    public final boolean LLIILII(NLETrack pre, NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(nLETrack, "new");
        if (pre.LJJLIIIJLLLLLLLZ().size() != nLETrack.LJJLIIIJLLLLLLLZ().size() || pre.getDuration() != nLETrack.getDuration() || pre.LJ() != nLETrack.LJ() || pre.LIZLLL() != nLETrack.LIZLLL()) {
            return true;
        }
        int size = pre.LJJLIIIJLLLLLLLZ().size();
        for (int i = 0; i < size; i++) {
            NLETrackSlot nLETrackSlot = pre.LJJLIIIJLLLLLLLZ().get(i);
            Intrinsics.checkNotNullExpressionValue(nLETrackSlot, "get(...)");
            NLETrackSlot pre2 = nLETrackSlot;
            NLETrackSlot nLETrackSlot2 = nLETrack.LJJLIIIJLLLLLLLZ().get(i);
            Intrinsics.checkNotNullExpressionValue(nLETrackSlot2, "get(...)");
            NLETrackSlot nLETrackSlot3 = nLETrackSlot2;
            Intrinsics.checkNotNullParameter(pre2, "pre");
            Intrinsics.checkNotNullParameter(nLETrackSlot3, "new");
            if (pre2.LJ() != nLETrackSlot3.LJ() || pre2.LIZLLL() != nLETrackSlot3.LIZLLL() || !Intrinsics.areEqual(pre2.LJJLIIIJILLIZJL().getResource().LJ(), nLETrackSlot3.LJJLIIIJILLIZJL().getResource().LJ())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.IUndoEditor
    public final void LJLZ(Object obj, String str, final String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0SMC c0smc = this.LJFF;
        if (c0smc != null) {
            c0smc.LIZIZ(action, linkedHashMap);
        }
        if (obj != null && !TextUtils.isEmpty(str)) {
            this.LIZ.LJIIIZ().setExtra(str, GsonProtectorUtils.toJson(this.LIZLLL, obj));
        }
        for (String str2 : linkedHashMap.keySet()) {
            if (str2.length() > 0 && linkedHashMap.get(str2) != null) {
                this.LIZ.LJIIIZ().setExtra(str2, (String) linkedHashMap.get(str2));
            }
        }
        this.LIZ.LIZJ();
        if (((Boolean) UndoBatchingUseInt.LIZ.getValue()).booleanValue()) {
            if (this.LIZJ > 0) {
                return;
            }
        } else if (this.LIZIZ) {
            return;
        }
        this.LIZ.LJ(GsonProtectorUtils.toJson(this.LIZLLL, new Object(action) { // from class: X.01JI
            public final String LIZ;
            public final String LIZIZ;
            public final String LIZJ;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
            }

            public final boolean equals(Object obj2) {
                if (this == obj2) {
                    return true;
                }
                if (obj2 instanceof C01JI) {
                    return CheckNpe.checkEqual(((C01JI) obj2).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("DoneAction:%s,%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(action, "name");
                this.LIZ = action;
                this.LIZIZ = "";
                this.LIZJ = "";
            }
        }));
        C0SMC c0smc2 = this.LJFF;
        if (c0smc2 != null) {
            c0smc2.LIZ(new C0SMB(jElapsedRealtime, action));
        }
        Function1<? super Boolean, Unit> function1 = this.LJ;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(this.LIZ.LIZIZ()));
        }
    }
}
