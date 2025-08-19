package com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter;

import X.AbstractC870630Xys;
import X.C861500Xk9;
import X.C865660Xqr;
import X.InterfaceC864550Xp4;
import Y.AObjectS159S0100000_21;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.event.ParagraphTextButtonType;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.event.ParagraphTextClickMobEvent;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.event.ParagraphTextShowMobEvent;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.scene.ParagraphTextScene;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ParagraphMobEventPresenter<S> extends AbstractC870630Xys<S, C865660Xqr> {
    public final AObjectS159S0100000_21 d;
    public final AObjectS159S0100000_21 e;
    public final AObjectS159S0100000_21 f;
    public final AObjectS159S0100000_21 g;
    public final AObjectS159S0100000_21 h;
    public final AObjectS159S0100000_21 i;
    public final Lazy j;
    public boolean k;

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C861500Xk9 c861500Xk9 = (C861500Xk9) getQContext().vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null) {
            c861500Xk9.i.removeObserver(this.d);
            c861500Xk9.a.removeObserver(this.e);
            c861500Xk9.d.removeObserver(this.f);
            c861500Xk9.g.removeObserver(this.g);
            c861500Xk9.e.removeObserver(this.h);
            c861500Xk9.h.removeObserver(this.i);
        }
        this.k = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W() {
        ParagraphTextScene usageScene;
        Map<String, String> map;
        Set<Map.Entry<String, String>> setEntrySet;
        if (this.k) {
            return;
        }
        this.k = true;
        ParagraphTextShowMobEvent paragraphTextShowMobEvent = new ParagraphTextShowMobEvent();
        C865660Xqr c865660Xqr = (C865660Xqr) this.b;
        if (c865660Xqr == null || (usageScene = c865660Xqr.o) == null) {
            usageScene = ParagraphTextScene.UNKNOWN;
        }
        Intrinsics.checkNotNullParameter(usageScene, "usageScene");
        paragraphTextShowMobEvent.LJJI("position_type", usageScene.getUsageScene());
        C865660Xqr c865660Xqr2 = (C865660Xqr) this.b;
        if (c865660Xqr2 != null && (map = c865660Xqr2.p) != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                paragraphTextShowMobEvent.LIZLLL((String) entry.getKey(), (String) entry.getValue());
            }
        }
        paragraphTextShowMobEvent.post();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParagraphMobEventPresenter(InterfaceC864550Xp4<S, C865660Xqr> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = new AObjectS159S0100000_21(this, 165);
        this.e = new AObjectS159S0100000_21(this, 164);
        this.f = new AObjectS159S0100000_21(this, 161);
        this.g = new AObjectS159S0100000_21(this, 166);
        this.h = new AObjectS159S0100000_21(this, 162);
        this.i = new AObjectS159S0100000_21(this, 163);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 335));
    }

    @Override // X.AbstractC870630Xys
    public final void T(C865660Xqr c865660Xqr) {
        C865660Xqr moduleModel = c865660Xqr;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        C861500Xk9 c861500Xk9 = (C861500Xk9) getQContext().vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null) {
            c861500Xk9.i.observe(getQContext().lifecycleOwner(), this.d);
            c861500Xk9.a.observe(getQContext().lifecycleOwner(), this.e);
            c861500Xk9.d.observe(getQContext().lifecycleOwner(), this.f);
            c861500Xk9.g.observe(getQContext().lifecycleOwner(), this.g);
            c861500Xk9.e.observe(getQContext().lifecycleOwner(), this.h);
            c861500Xk9.h.observe(getQContext().lifecycleOwner(), this.i);
        }
        if (moduleModel.o == ParagraphTextScene.COMMENT) {
            W();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V(ParagraphTextButtonType buttonType) {
        ParagraphTextScene usageScene;
        Map<String, String> map;
        Set<Map.Entry<String, String>> setEntrySet;
        ParagraphTextClickMobEvent paragraphTextClickMobEvent = new ParagraphTextClickMobEvent();
        C865660Xqr c865660Xqr = (C865660Xqr) this.b;
        if (c865660Xqr == null || (usageScene = c865660Xqr.o) == null) {
            usageScene = ParagraphTextScene.UNKNOWN;
        }
        Intrinsics.checkNotNullParameter(usageScene, "usageScene");
        paragraphTextClickMobEvent.LJJI("position_type", usageScene.getUsageScene());
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        paragraphTextClickMobEvent.LJJI("button_type", buttonType.getButtonTypeName());
        C865660Xqr c865660Xqr2 = (C865660Xqr) this.b;
        if (c865660Xqr2 != null && (map = c865660Xqr2.p) != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                paragraphTextClickMobEvent.LIZLLL((String) entry.getKey(), (String) entry.getValue());
            }
        }
        paragraphTextClickMobEvent.post();
    }
}
