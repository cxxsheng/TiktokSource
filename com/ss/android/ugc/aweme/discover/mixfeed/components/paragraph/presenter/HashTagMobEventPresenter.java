package com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter;

import X.AbstractC870630Xys;
import X.C1067930dmu;
import X.C861500Xk9;
import X.C865660Xqr;
import X.InterfaceC864550Xp4;
import Y.AObjectS159S0100000_21;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.scene.ParagraphTextScene;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class HashTagMobEventPresenter<S> extends AbstractC870630Xys<S, C865660Xqr> {
    public final AObjectS159S0100000_21 d;
    public final AObjectS159S0100000_21 e;
    public final Lazy f;
    public boolean g;

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.g = false;
        C861500Xk9 c861500Xk9 = (C861500Xk9) getQContext().vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null) {
            c861500Xk9.i.removeObserver(this.d);
            c861500Xk9.d.removeObserver(this.e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashTagMobEventPresenter(InterfaceC864550Xp4<S, C865660Xqr> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = new AObjectS159S0100000_21(this, 159);
        this.e = new AObjectS159S0100000_21(this, 158);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 333));
    }

    @Override // X.AbstractC870630Xys
    public final void T(C865660Xqr moduleModel) {
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        C861500Xk9 c861500Xk9 = (C861500Xk9) getQContext().vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null) {
            c861500Xk9.i.observe(getQContext().lifecycleOwner(), this.d);
            c861500Xk9.d.observe(getQContext().lifecycleOwner(), this.e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, String> V(TextExtraStruct textExtraStruct) {
        String usageScene;
        Map<String, String> map;
        Set<Map.Entry<String, String>> setEntrySet;
        ParagraphTextScene paragraphTextScene;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("hashtag", textExtraStruct.getHashTagName());
        eventMapBuilderNewBuilder.appendParam("tag_id", textExtraStruct.getCid());
        C865660Xqr c865660Xqr = (C865660Xqr) this.b;
        if (c865660Xqr == null || (paragraphTextScene = c865660Xqr.o) == null || (usageScene = paragraphTextScene.getUsageScene()) == null) {
            usageScene = "";
        }
        eventMapBuilderNewBuilder.appendParam("position_type", usageScene);
        eventMapBuilderNewBuilder.appendParam("is_ugc_hashtag", ObjectExtKt.toInt(C1067930dmu.LIZ(textExtraStruct)));
        C865660Xqr c865660Xqr2 = (C865660Xqr) this.b;
        if (c865660Xqr2 != null && (map = c865660Xqr2.p) != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }
}
