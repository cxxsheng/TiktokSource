package com.bytedance.lynx.hybrid;

import X.C2338581GZh;
import X.C2368981Hhd;
import X.C308170Bvo;
import X.C595820NIj;
import X.InterfaceC595830NIk;
import android.content.Context;
import android.graphics.drawable.PictureDrawable;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.component.svg.parser.PreserveAspectRatio;
import com.lynx.component.svg.parser.SVG;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes48.dex */
public final class LynxSkeletonUI extends LynxUI<C308170Bvo> {
    public C308170Bvo a;

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        C595820NIj.LIZIZ("create view", null, "LynxSkeletonUI", 2);
        C308170Bvo c308170Bvo = new C308170Bvo(context);
        this.a = c308170Bvo;
        return c308170Bvo;
    }

    @LynxProp(name = "duration")
    public void setDuration(int i) {
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("duration: ");
        sb.append(i);
        C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, "LynxSkeletonUI", 2);
        C308170Bvo c308170Bvo = this.a;
        if (c308170Bvo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxSkeletonLoading");
        }
        c308170Bvo.setDuration(Long.valueOf(i));
    }

    @LynxProp(name = "fromalpha")
    public void setFromAlpha(float f) {
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fromalpha: ");
        sb.append(f);
        C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, "LynxSkeletonUI", 2);
        C308170Bvo c308170Bvo = this.a;
        if (c308170Bvo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxSkeletonLoading");
        }
        c308170Bvo.setFromAlpha(Float.valueOf(f));
    }

    @LynxProp(name = "hasanimation")
    public void setHasAnimation(boolean z) {
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasanimation: ");
        sb.append(z);
        C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, "LynxSkeletonUI", 2);
        C308170Bvo c308170Bvo = this.a;
        if (c308170Bvo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxSkeletonLoading");
        }
        c308170Bvo.setHasAnimation(z);
    }

    @LynxProp(name = "src")
    public void setSrc(String str) {
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("src: ");
        sb.append(str);
        C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, "LynxSkeletonUI", 2);
        C308170Bvo c308170Bvo = this.a;
        if (c308170Bvo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxSkeletonLoading");
        }
        c308170Bvo.setSrc(str);
    }

    @LynxProp(name = "toalpha")
    public void setToAlpha(float f) {
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toalpha: ");
        sb.append(f);
        C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, "LynxSkeletonUI", 2);
        C308170Bvo c308170Bvo = this.a;
        if (c308170Bvo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxSkeletonLoading");
        }
        c308170Bvo.setToAlpha(Float.valueOf(f));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void afterPropsUpdated(StylesDiffMap stylesDiffMap) throws IOException {
        super.afterPropsUpdated(stylesDiffMap);
        StringBuilder sb = StringBuilderCache.get();
        LynxContext lynxContext = getLynxContext();
        Intrinsics.checkExpressionValueIsNotNull(lynxContext, "lynxContext");
        LynxView lynxView = lynxContext.getLynxView();
        if (lynxView != null) {
            sb.append(((LynxKitView) lynxView).getHybridContext().LJII);
            C308170Bvo c308170Bvo = this.a;
            if (c308170Bvo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lynxSkeletonLoading");
            }
            sb.append(c308170Bvo.getSrc());
            File file = new File(StringBuilderCache.release(sb));
            if (file.exists()) {
                C308170Bvo c308170Bvo2 = this.a;
                if (c308170Bvo2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lynxSkeletonLoading");
                }
                c308170Bvo2.getClass();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                SVG svgLIZJ = SVG.LIZJ(new String(bArr, Charsets.UTF_8));
                if (svgLIZJ != null) {
                    PreserveAspectRatio preserveAspectRatio = PreserveAspectRatio.LIZJ;
                    C2368981Hhd c2368981Hhd = svgLIZJ.LIZ;
                    if (c2368981Hhd != null) {
                        c2368981Hhd.LJIIIIZZ = preserveAspectRatio;
                    } else {
                        throw new IllegalArgumentException("SVG document is empty");
                    }
                }
                c308170Bvo2.c.setImageDrawable(new PictureDrawable(svgLIZJ.LJ(new C2338581GZh(c308170Bvo2.a, c308170Bvo2.b), null)));
                c308170Bvo2.setVisibility(0);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.lynx.hybrid.LynxKitView");
    }
}
