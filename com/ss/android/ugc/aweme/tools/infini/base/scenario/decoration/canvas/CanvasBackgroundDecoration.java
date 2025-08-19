package com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.canvas;

import X.C767000Tw7;
import X.C767080TwF;
import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLECanvasType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CanvasBackgroundDecoration implements ICanvasDecoration {
    public static final C767080TwF Companion = new Object() { // from class: X.0TwF
    };

    @SerializedName("endColor")
    public final int endColor;

    @SerializedName("imagePath")
    public final String imagePath;

    @SerializedName("startColor")
    public final int startColor;

    @SerializedName("type")
    public final int type;

    public final int getEndColor() {
        return this.endColor;
    }

    public final String getImagePath() {
        return this.imagePath;
    }

    public final int getStartColor() {
        return this.startColor;
    }

    public final int getType() {
        return this.type;
    }

    public CanvasBackgroundDecoration() {
        this.imagePath = "";
    }

    public final boolean isEmpty() {
        if (this.type == 0) {
            int i = this.startColor;
            if (i == -16777216 || i == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public CanvasBackgroundDecoration(String imagePath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        this.type = 0;
        this.startColor = 0;
        this.endColor = 0;
        this.imagePath = imagePath;
    }

    public CanvasBackgroundDecoration(int i) {
        this.startColor = i;
        this.endColor = i;
        this.imagePath = "";
    }

    public CanvasBackgroundDecoration(C767000Tw7 background) throws NumberFormatException {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(background, "background");
        if (!TextUtils.isEmpty(background.LIZ)) {
            i = 3;
        } else {
            String str = background.LIZJ;
            if (str != null && !Intrinsics.areEqual(str, "0") && !Intrinsics.areEqual(background.LIZIZ, background.LIZJ)) {
                i = 2;
            } else {
                i = 0;
            }
        }
        this.type = i;
        String str2 = background.LIZIZ;
        if (str2 != null && str2.length() > 0) {
            String str3 = background.LIZIZ;
            if (str3 != null) {
                i2 = Integer.parseInt(str3);
            } else {
                i2 = 0;
            }
            this.startColor = i2;
        } else {
            this.startColor = 0;
        }
        String str4 = background.LIZJ;
        if (str4 != null && str4.length() > 0) {
            String str5 = background.LIZJ;
            this.endColor = str5 != null ? Integer.parseInt(str5) : 0;
        } else {
            this.endColor = 0;
        }
        this.imagePath = background.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.canvas.ICanvasDecoration
    public void applyToCanvas(NLEStyCanvas styleCanvas) {
        Intrinsics.checkNotNullParameter(styleCanvas, "styleCanvas");
        int i = this.type;
        if (i != 2) {
            if (i != 3) {
                styleCanvas.LJIJJ(NLECanvasType.COLOR);
                styleCanvas.LJIILLIIL(this.startColor);
            } else {
                styleCanvas.LJIJJ(NLECanvasType.IMAGE);
                NLEResourceNode nLEResourceNode = new NLEResourceNode();
                nLEResourceNode.LJIILJJIL(this.imagePath);
                styleCanvas.LJIJ(nLEResourceNode);
            }
        } else {
            styleCanvas.LJIJJ(NLECanvasType.GRADIENT_COLOR);
            styleCanvas.LJIJI(this.startColor);
            styleCanvas.LJIIZILJ(this.endColor);
        }
        styleCanvas.LJIILIIL();
    }

    public CanvasBackgroundDecoration(int i, int i2) {
        this.type = 2;
        this.startColor = i;
        this.endColor = i2;
        this.imagePath = "";
    }
}
