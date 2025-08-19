package com.bytedance.kmp.live.common.ui.staticimage.config;

import X.C369070ESg;
import X.C385960Exz;
import X.C388910F6o;
import X.InterfaceC369080ESh;
import X.InterfaceC369090ESi;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ImageUIOption {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIILL = {null, null, null, null, null, new ArrayListSerializer(new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(InterfaceC369080ESh.class), new Annotation[0])), new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(InterfaceC369090ESi.class), new Annotation[0])};
    public final Circle LIZ;
    public final Circle LIZIZ;
    public final ParcelableSnapshotMutableState LIZJ;
    public final Label LIZLLL;
    public final ParcelableSnapshotMutableState LJ;
    public final CircleLabel LJFF;
    public final ParcelableSnapshotMutableState LJI;
    public final Animation LJII;
    public final ParcelableSnapshotMutableState LJIIIIZZ;
    public final ParcelableSnapshotMutableState LJIIIZ;
    public final ParcelableSnapshotMutableState LJIIJ;
    public final ParcelableSnapshotMutableState LJIIJJI;
    public final ParcelableSnapshotMutableState LJIIL;
    public final List<InterfaceC369080ESh> LJIILIIL;
    public final InterfaceC369090ESi LJIILJJIL;

    public static final class Companion {
        public final KSerializer<ImageUIOption> serializer() {
            return C369070ESg.LIZ;
        }
    }

    public ImageUIOption() {
        this.LIZ = new Circle();
        C388910F6o.LJIILIIL();
        this.LIZJ = C388910F6o.LJ(null, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJ = C388910F6o.LJ(null, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJI = C388910F6o.LJ(null, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJIIIIZZ = C388910F6o.LJ(0, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJIIIZ = C388910F6o.LJ(0, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJIIJ = C388910F6o.LJ(0, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJIIJJI = C388910F6o.LJ("", C385960Exz.LIZ);
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.LJIIL = C388910F6o.LJ(bool, C385960Exz.LIZ);
        this.LJIILIIL = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageUIOption(circle=");
        sb.append(this.LIZ);
        sb.append(", label=");
        sb.append(this.LIZJ.getValue());
        sb.append(", circleLabel=");
        sb.append(this.LJ.getValue());
        sb.append(", animation=");
        sb.append(this.LJI.getValue());
        sb.append(", groupSizeMin=");
        sb.append(((Number) this.LJIIIIZZ.getValue()).intValue());
        sb.append(", groupSizeMax=");
        sb.append(((Number) this.LJIIIZ.getValue()).intValue());
        sb.append(", padding=");
        sb.append(((Number) this.LJIIJ.getValue()).intValue());
        sb.append(", url='");
        sb.append((String) this.LJIIJJI.getValue());
        sb.append("', show=");
        sb.append(((Boolean) this.LJIIL.getValue()).booleanValue());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ImageUIOption(int i, Circle circle, Circle circle2, Label label, CircleLabel circleLabel, Animation animation, List list, InterfaceC369090ESi interfaceC369090ESi) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C369070ESg.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? new Circle() : circle;
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = circle2;
        }
        C388910F6o.LJIILIIL();
        this.LIZJ = C388910F6o.LJ(null, C385960Exz.LIZ);
        if ((i & 4) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = label;
        }
        C388910F6o.LJIILIIL();
        this.LJ = C388910F6o.LJ(null, C385960Exz.LIZ);
        if ((i & 8) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = circleLabel;
        }
        C388910F6o.LJIILIIL();
        this.LJI = C388910F6o.LJ(null, C385960Exz.LIZ);
        if ((i & 16) == 0) {
            this.LJII = null;
        } else {
            this.LJII = animation;
        }
        C388910F6o.LJIILIIL();
        this.LJIIIIZZ = C388910F6o.LJ(0, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJIIIZ = C388910F6o.LJ(0, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJIIJ = C388910F6o.LJ(0, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJIIJJI = C388910F6o.LJ("", C385960Exz.LIZ);
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.LJIIL = C388910F6o.LJ(bool, C385960Exz.LIZ);
        if ((i & 32) == 0) {
            this.LJIILIIL = new ArrayList();
        } else {
            this.LJIILIIL = list;
        }
        if ((i & 64) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = interfaceC369090ESi;
        }
    }
}
