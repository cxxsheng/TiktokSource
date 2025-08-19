package com.ss.ugc.android.editor.core.api.impl;

import X.C0SHL;
import X.C0SHM;
import X.C0SHP;
import X.C0SHR;
import X.C0SHZ;
import X.C0SLF;
import X.C722880SHb;
import X.C722890SHc;
import X.C722900SHd;
import X.C722960SHj;
import X.C723940SLd;
import X.InterfaceC722990SHm;
import X.InterfaceC723050SHs;
import X.InterfaceC723080SHv;
import X.InterfaceC723650SKa;
import X.InterfaceC723660SKb;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import com.ss.ugc.android.editor.core.api.params.EditMedia;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class DefaultEditor implements InterfaceC723080SHv {
    public final C0SHZ a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public NLEEditor k;

    @Override // X.InterfaceC723080SHv
    public void reload() {
    }

    @Override // X.InterfaceC723080SHv
    public void LJIIJJI() {
        LJJIIZI().LJIIL();
    }

    @Override // X.InterfaceC723650SKa
    public void LJJI() {
        LJJL().LJJI();
    }

    @Override // X.InterfaceC722990SHm
    public final void LJJJJJ() {
        LIZ().LJJJJJ();
    }

    public final InterfaceC722990SHm LIZ() {
        return (InterfaceC722990SHm) this.e.getValue();
    }

    @Override // X.InterfaceC723050SHs
    public final NLETrackSlot LIZLLL() {
        return LJJLI().LIZLLL();
    }

    @Override // X.InterfaceC723080SHv
    public final NLEEditor LJJIIZI() {
        return (NLEEditor) this.j.getValue();
    }

    public final InterfaceC723660SKb LJJIJIIJI() {
        return (InterfaceC723660SKb) this.g.getValue();
    }

    @Override // X.InterfaceC723050SHs
    public final NLETrackSlot LJJIZ() {
        return LJJLI().LJJIZ();
    }

    @Override // X.InterfaceC722990SHm
    public final boolean LJJJJ() {
        return LIZ().LJJJJ();
    }

    @Override // X.InterfaceC722990SHm
    public final float LJJJLL() {
        return LIZ().LJJJLL();
    }

    @Override // X.InterfaceC723650SKa
    public final float LJJJZ() {
        return LJJL().LJJJZ();
    }

    public final InterfaceC723650SKa LJJL() {
        return (InterfaceC723650SKa) this.d.getValue();
    }

    public final InterfaceC723050SHs LJJLI() {
        return (InterfaceC723050SHs) this.b.getValue();
    }

    @Override // X.InterfaceC723080SHv
    public final NLEModel LJJIIJZLJL() {
        if (LJJIIZI().LJIIIZ() == null) {
            return new NLEModel();
        }
        NLEModel nLEModelLJIIIZ = LJJIIZI().LJIIIZ();
        Intrinsics.checkNotNull(nLEModelLJIIIZ);
        return nLEModelLJIIIZ;
    }

    @Override // X.InterfaceC723050SHs
    public final void LJI(long j) {
        LJJLI().LJI(j);
    }

    @Override // X.InterfaceC723650SKa
    public final void LJJJJZ(C0SHR c0shr) {
        LJJL().LJJJJZ(c0shr);
    }

    @Override // X.InterfaceC723080SHv
    public final void LJJJLZIJ(NLEEditor nleEditor) {
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        this.k = nleEditor;
    }

    @Override // X.InterfaceC723650SKa
    public final boolean LIZJ(CommitLevel commitLevel) {
        return LJJL().LIZJ(commitLevel);
    }

    @Override // X.InterfaceC723660SKb
    public final NLETrackSlot LJFF(CommitLevel commitLevel) {
        return LJJIJIIJI().LJFF(commitLevel);
    }

    @Override // X.InterfaceC723650SKa
    public boolean LJII(CommitLevel commitLevel) {
        return LJJL().LJII(commitLevel);
    }

    @Override // X.InterfaceC722990SHm
    public final boolean LJIIIIZZ(CommitLevel commitLevel) {
        return LIZ().LJIIIIZZ(commitLevel);
    }

    @Override // X.InterfaceC723660SKb
    public final NLETrackSlot LJIIJ(CommitLevel commitLevel) {
        return LJJIJIIJI().LJIIJ(commitLevel);
    }

    @Override // X.InterfaceC723080SHv
    public void LJIILL(String str) {
        C723940SLd.LIZ(LJJIIZI(), false, str, 5);
    }

    @Override // X.InterfaceC723650SKa
    public boolean LJIJJ(CommitLevel commitLevel) {
        return LJJL().LJIJJ(commitLevel);
    }

    @Override // X.InterfaceC723650SKa
    public final boolean LJJIFFI(List<EditMedia> selectedMedias) {
        Intrinsics.checkNotNullParameter(selectedMedias, "selectedMedias");
        return LJJL().LJJIFFI(selectedMedias);
    }

    @Override // X.InterfaceC723660SKb
    public final boolean LJJIIZ(CommitLevel commitLevel) {
        return LJJIJIIJI().LJJIIZ(commitLevel);
    }

    @Override // X.InterfaceC722990SHm
    public final Pair<Integer, NLETrack> LJJIJLIJ(String str) {
        return LIZ().LJJIJLIJ(str);
    }

    public DefaultEditor(C0SHZ editorContext) {
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        this.a = editorContext;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1375));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1368));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1374));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1369));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1370));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1373));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1371));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1367));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1372));
    }

    @Override // X.InterfaceC723650SKa
    public void LJ(float f, CommitLevel commitLevel) {
        LJJL().LJ(f, commitLevel);
    }

    @Override // X.InterfaceC723650SKa
    public void LJIJI(float f, CommitLevel commitLevel) {
        LJJL().LJIJI(f, commitLevel);
    }

    @Override // X.InterfaceC723650SKa
    public final void LJJIII(boolean z, CommitLevel commitLevel) {
        LJJL().LJJIII(z, commitLevel);
    }

    public void LJJJJLL(long j, CommitLevel commitLevel) {
        LJJLI().LJJJJLL(j, commitLevel);
    }

    @Override // X.InterfaceC723660SKb
    public final boolean LIZIZ(Float f, CommitLevel commitLevel) {
        return LJJIJIIJI().LIZIZ(f, commitLevel);
    }

    public void LJIILJJIL(C722960SHj param, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        LJJLI().LJIILJJIL(param, CommitLevel.COMMIT);
    }

    @Override // X.InterfaceC723650SKa
    public void LJIIZILJ(C0SHM param, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        LJJL().LJIIZILJ(param, commitLevel);
    }

    @Override // X.InterfaceC723660SKb
    public final boolean LJIJJLI(Float f, CommitLevel commitLevel) {
        return LJJIJIIJI().LJIJJLI(f, commitLevel);
    }

    @Override // X.InterfaceC723650SKa
    public void LJJIJ(C0SHM param, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        LJJL().LJJIJ(param, commitLevel);
    }

    public void LJJIJL(C0SHM param, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        LIZ().LJJIJL(param, commitLevel);
    }

    public void LJJJ(C0SHM param, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        LIZ().LJJJ(param, commitLevel);
    }

    @Override // X.InterfaceC723660SKb
    public final NLETrackSlot LJJJI(C722890SHc resourceParam, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(resourceParam, "resourceParam");
        return LJJIJIIJI().LJJJI(resourceParam, commitLevel);
    }

    @Override // X.InterfaceC723660SKb
    public final NLETrackSlot LJJJJI(CommitLevel commitLevel, String utf8Code) {
        Intrinsics.checkNotNullParameter(utf8Code, "utf8Code");
        return LJJIJIIJI().LJJJJI(commitLevel, utf8Code);
    }

    public void LJJJJJL(C722960SHj param, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        LJJLI().LJJJJJL(param, commitLevel);
    }

    @Override // X.InterfaceC723660SKb
    public final NLETrackSlot LJJJJZI(C722880SHb param, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        return LJJIJIIJI().LJJJJZI(param, commitLevel);
    }

    @Override // X.InterfaceC722990SHm
    public final void LJIIL(NLETrack audioTrack, NLETrackSlot newSlot) {
        Intrinsics.checkNotNullParameter(audioTrack, "audioTrack");
        Intrinsics.checkNotNullParameter(newSlot, "newSlot");
        LIZ().LJIIL(audioTrack, newSlot);
    }

    @Override // X.InterfaceC723650SKa
    public final NLETrackSlot LJJIL(List<EditMedia> selectedMedias, C0SHP param) {
        Intrinsics.checkNotNullParameter(selectedMedias, "selectedMedias");
        Intrinsics.checkNotNullParameter(param, "param");
        return LJJL().LJJIL(selectedMedias, param);
    }

    @Override // X.InterfaceC723650SKa
    public void LJIILIIL(float f, List<? extends NLEResType> targetResTypes, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(targetResTypes, "targetResTypes");
        LJJL().LJIILIIL(f, targetResTypes, commitLevel);
    }

    @Override // X.InterfaceC723660SKb
    public final boolean LJIL(Float f, Float f2, CommitLevel commitLevel) {
        return LJJIJIIJI().LJIL(f, f2, commitLevel);
    }

    @Override // X.InterfaceC723660SKb
    public final boolean LJJ(Long l, Long l2, CommitLevel commitLevel) {
        return LJJIJIIJI().LJJ(l, l2, commitLevel);
    }

    @Override // X.InterfaceC723660SKb
    public final C0SLF LJJIJIIJIL(C722900SHd info, String str, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(info, "info");
        return LJJIJIIJI().LJJIJIIJIL(info, str, commitLevel);
    }

    @Override // X.InterfaceC723660SKb
    public final boolean LJJIJIL(Float f, Float f2, CommitLevel commitLevel) {
        return LJJIJIIJI().LJJIJIL(f, f2, commitLevel);
    }

    @Override // X.InterfaceC723660SKb
    public final boolean LJJJIL(Boolean bool, boolean z, CommitLevel commitLevel) {
        return LJJIJIIJI().LJJJIL(bool, z, commitLevel);
    }

    @Override // X.InterfaceC722990SHm
    public final boolean LJJJJIZL(C0SHL param, int i, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        return LIZ().LJJJJIZL(param, i, commitLevel);
    }

    @Override // X.InterfaceC722990SHm
    public final boolean LJJJJL(C0SHL param, int i, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        return LIZ().LJJJJL(param, i, commitLevel);
    }

    @Override // X.InterfaceC722990SHm
    public final boolean LJJJJLI(C0SHL param, int i, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        return LIZ().LJJJJLI(param, i, commitLevel);
    }

    @Override // X.InterfaceC722990SHm
    public final boolean LJJJLIIL(C0SHL param, int i, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        return LIZ().LJJJLIIL(param, i, commitLevel);
    }

    @Override // X.InterfaceC723650SKa
    public void LJIILLIIL(List<EditMedia> selectedMedias, C0SHP param, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(selectedMedias, "selectedMedias");
        Intrinsics.checkNotNullParameter(param, "param");
        LJJL().LJIILLIIL(selectedMedias, param, commitLevel);
    }

    @Override // X.InterfaceC723650SKa
    public void LJIIIZ(NLETrackSlot nleTrackSlot, int i, int i2, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(nleTrackSlot, "nleTrackSlot");
        LJJL().LJIIIZ(nleTrackSlot, i, i2, commitLevel);
    }

    @Override // X.InterfaceC723650SKa
    public void LJJIIJ(NLETrackSlot slot, long j, long j2, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        LJJL().LJJIIJ(slot, j, j2, commitLevel);
    }

    @Override // X.InterfaceC723650SKa
    public void LJIJ(NLETrackSlot slot, int i, int i2, int i3, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        LJJL().LJIJ(slot, i, i2, i3, commitLevel);
    }

    @Override // X.InterfaceC723650SKa
    public void LJJII(int i, int i2, NLETrackSlot slot, long j, long j2, long j3, boolean z, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        LJJL().LJJII(i, i2, slot, j, j2, j3, z, commitLevel);
    }
}
