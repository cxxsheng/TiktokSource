package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config;

import X.C0SPE;
import X.C722920SHf;
import X.C724500SNh;
import android.view.View;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.EditMode;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.StickerMobHelper;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerConfig extends AbsBottomBarItemConfig {
    public final ObjectContainer n;
    public final Lazy o;

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIIIZZ() {
        return "贴纸";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0825d1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIILIIL() {
        return "贴纸";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final boolean LJIILL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final BottomBarLocalPosition LJIIJJI() {
        return BottomBarLocalPosition.STICKER;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    public StickerConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.n = diContainer;
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(243));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void onClick(View view) {
        C0SPE c0speLIZIZ = LIZIZ();
        if (c0speLIZIZ != null) {
            c0speLIZIZ.oh1(EditMode.STICKER);
        }
        LIZJ().Pr(BottomBarMenu.STICKER, null);
        NLEModel nLEModelLJIIJ = C722920SHf.LJIIJ(LJFF().f40());
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJIIJ.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        boolean z = false;
        loop0: while (true) {
            if (it.hasNext()) {
                NLETrack next = it.next();
                if (!next.LJJLIIIJ()) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it2.hasNext()) {
                        NLETrackSlot next2 = it2.next();
                        Intrinsics.checkNotNull(next2);
                        TrackPanelSlotType trackPanelSlotTypeLIZIZ = ADVEditorExtKt.LIZIZ(nLEModelLJIIJ, next2);
                        if (trackPanelSlotTypeLIZIZ == TrackPanelSlotType.NLE_RENDER_INFO_STICKER || trackPanelSlotTypeLIZIZ == TrackPanelSlotType.TEXT || trackPanelSlotTypeLIZIZ == TrackPanelSlotType.SUBTITLE || trackPanelSlotTypeLIZIZ == TrackPanelSlotType.SUBTITLE_TEXT_TEMPLATE) {
                            long micros = TimeUnit.MILLISECONDS.toMicros(LJFF().f40().getPlayer().LJ());
                            if (next2.LJIIJJI() <= micros && next2.LIZLLL() >= micros) {
                                z = true;
                                break loop0;
                            }
                        }
                    }
                }
            } else {
                LIZJ().uC0().LIZIZ((C724500SNh) this.o.getValue());
                break;
            }
        }
        StickerMobHelper.LJFF(LIZLLL(), z);
    }
}
