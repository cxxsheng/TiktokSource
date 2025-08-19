package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0REX;
import X.C0RGR;
import X.C0RYS;
import X.C701690RXo;
import X.InterfaceC687510QrC;
import X.InterfaceC688550Qss;
import X.InterfaceC688630Qt0;
import X.InterfaceC689590QuY;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.common.utility.Lists;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordStickerMusicChangeHandler {
    public final FragmentActivity LIZ;
    public final ShortVideoContext LIZIZ;
    public final InterfaceC688550Qss LIZJ;
    public final C0RGR LIZLLL;
    public final InterfaceC689590QuY LJ;
    public final InterfaceC687510QrC LJFF;
    public FaceStickerBean LJI;
    public final Lazy LJII;
    public final C0RYS LJIIIIZZ;

    public final void LIZ(FaceStickerBean faceStickerBean) {
        AVMusic aVMusic;
        Integer num;
        String forceBindMusicPath;
        if (this.LIZ.isFinishing() || this.LIZIZ.LJLLLL()) {
            return;
        }
        ShortVideoSegments shortVideoSegments = this.LIZIZ.b.g;
        if ((shortVideoSegments == null || shortVideoSegments.isEmpty()) && faceStickerBean != null && !Intrinsics.areEqual(faceStickerBean, this.LJI)) {
            if (faceStickerBean.isForceBind() && Lists.notEmpty(faceStickerBean.getMusicIds()) && ((aVMusic = C701690RXo.LJ().LIZ) == null || aVMusic.getMusicPriority() <= -1)) {
                if (C0REX.LIZ(faceStickerBean) != null && (forceBindMusicPath = faceStickerBean.getForceBindMusicPath()) != null && forceBindMusicPath.length() != 0) {
                    num = 1;
                } else {
                    num = null;
                }
                this.LIZLLL.za(num);
            }
            this.LJI = faceStickerBean;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.sticker.model.FaceStickerBean r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.RecordStickerMusicChangeHandler.LIZIZ(com.ss.android.ugc.aweme.sticker.model.FaceStickerBean, boolean):void");
    }

    public RecordStickerMusicChangeHandler(ObjectContainer objectContainer, FragmentActivity activity, LifecycleOwner lifecycleOwner, ShortVideoContext shortVideoContext, InterfaceC688550Qss interfaceC688550Qss, C0RGR chooseMusicApiComponent, InterfaceC689590QuY interfaceC689590QuY, InterfaceC687510QrC interfaceC687510QrC) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(chooseMusicApiComponent, "chooseMusicApiComponent");
        this.LIZ = activity;
        this.LIZIZ = shortVideoContext;
        this.LIZJ = interfaceC688550Qss;
        this.LIZLLL = chooseMusicApiComponent;
        this.LJ = interfaceC689590QuY;
        this.LJFF = interfaceC687510QrC;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 706));
        this.LJIIIIZZ = new C0RYS();
        ObjectContainerExtensionsKt.LIZIZ(objectContainer, InterfaceC688630Qt0.class, new ALambdaS489S0200000_16(lifecycleOwner, this, 236));
    }
}
