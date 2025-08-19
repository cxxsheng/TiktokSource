package com.ss.android.ugc.aweme.tools.infini.maintrack.modechange;

import X.C0U8H;
import X.C680160QfL;
import X.C680170QfM;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class BottomSlidesNotifyComponentNode extends ModeChangeNode {
    public static final /* synthetic */ KProperty<Object>[] LJFF;
    public final C680160QfL LIZLLL;
    public final C680160QfL LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return ModeChangeNode.NodeType.COMPONENT;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BottomSlidesNotifyComponentNode.class, "editSlideSlipBottomStickerApi", "getEditSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BottomSlidesNotifyComponentNode.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        LJFF = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.ExecuteType LIZJ() {
        C680160QfL c680160QfL = this.LIZLLL;
        KProperty<?>[] kPropertyArr = LJFF;
        EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) c680160QfL.getValue(this, kPropertyArr[0]);
        if (editSlideSlipBottomStickerApi != null) {
            editSlideSlipBottomStickerApi.W();
        }
        C0U8H c0u8h = (C0U8H) this.LJ.getValue(this, kPropertyArr[1]);
        if (c0u8h != null) {
            c0u8h.W();
        }
        return ModeChangeNode.ExecuteType.CONTINUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSlidesNotifyComponentNode(ModeChangeChain chain) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZLLL = C680170QfM.LIZIZ(chain.LIZIZ, EditSlideSlipBottomStickerApi.class);
        this.LJ = C680170QfM.LIZIZ(chain.LIZIZ, C0U8H.class);
    }
}
