package com.bytedance.lottie.model.layer;

import X.C2366461HdZ;
import X.C2366781He5;
import X.C2367131Hee;
import X.C2367271Hes;
import X.C2367581HfN;
import X.InterfaceC2366131Hd2;
import com.bytedance.lottie.LottieComposition;
import com.bytedance.lottie.model.content.Mask;
import java.util.List;
import java.util.Locale;

/* loaded from: classes49.dex */
public final class Layer {
    public final List<InterfaceC2366131Hd2> LIZ;
    public final LottieComposition LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final LayerType LJ;
    public final long LJFF;
    public final String LJI;
    public final List<Mask> LJII;
    public final C2366461HdZ LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final float LJIIL;
    public final float LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public final C2367271Hes LJIILLIIL;
    public final C2367581HfN LJIIZILJ;
    public final C2366781He5 LJIJ;
    public final List<C2367131Hee<Float>> LJIJI;
    public final MatteType LJIJJ;

    public enum LayerType {
        PreComp,
        Solid,
        Image,
        Null,
        Shape,
        Text,
        Unknown
    }

    public enum MatteType {
        None,
        Add,
        Invert,
        Unknown
    }

    public final String toString() {
        return LIZ("");
    }

    public final String LIZ(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(this.LIZJ);
        sb.append("\n");
        Layer layer = this.LIZIZ.LJI.get(this.LJFF);
        if (layer != null) {
            sb.append("\t\tParents: ");
            sb.append(layer.LIZJ);
            Layer layer2 = this.LIZIZ.LJI.get(layer.LJFF);
            while (layer2 != null) {
                sb.append("->");
                sb.append(layer2.LIZJ);
                layer2 = this.LIZIZ.LJI.get(layer2.LJFF);
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!this.LJII.isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(this.LJII.size());
            sb.append("\n");
        }
        if (this.LJIIIZ != 0 && this.LJIIJ != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI)));
        }
        if (!this.LIZ.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (InterfaceC2366131Hd2 interfaceC2366131Hd2 : this.LIZ) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(interfaceC2366131Hd2);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public Layer(List<InterfaceC2366131Hd2> list, LottieComposition lottieComposition, String str, long j, LayerType layerType, long j2, String str2, List<Mask> list2, C2366461HdZ c2366461HdZ, int i, int i2, int i3, float f, float f2, int i4, int i5, C2367271Hes c2367271Hes, C2367581HfN c2367581HfN, List<C2367131Hee<Float>> list3, MatteType matteType, C2366781He5 c2366781He5) {
        this.LIZ = list;
        this.LIZIZ = lottieComposition;
        this.LIZJ = str;
        this.LIZLLL = j;
        this.LJ = layerType;
        this.LJFF = j2;
        this.LJI = str2;
        this.LJII = list2;
        this.LJIIIIZZ = c2366461HdZ;
        this.LJIIIZ = i;
        this.LJIIJ = i2;
        this.LJIIJJI = i3;
        this.LJIIL = f;
        this.LJIILIIL = f2;
        this.LJIILJJIL = i4;
        this.LJIILL = i5;
        this.LJIILLIIL = c2367271Hes;
        this.LJIIZILJ = c2367581HfN;
        this.LJIJI = list3;
        this.LJIJJ = matteType;
        this.LJIJ = c2366781He5;
    }
}
