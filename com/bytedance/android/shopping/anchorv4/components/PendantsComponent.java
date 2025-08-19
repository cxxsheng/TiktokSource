package com.bytedance.android.shopping.anchorv4.components;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PendantsComponent {
    public final ViewGroup LIZ;
    public final Map<String, View> LIZIZ = new LinkedHashMap();
    public Map<String, PendantsComponentVO> LIZJ;
    public final PendantsComponent$scrollWatch$1 LIZLLL;

    public PendantsComponent(ViewGroup viewGroup, AnchorV4VM anchorV4VM) {
        this.LIZ = viewGroup;
        if (anchorV4VM != null) {
            anchorV4VM.P0 = new Function1<String, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.components.PendantsComponent.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    String id = str;
                    Intrinsics.checkNotNullParameter(id, "id");
                    View view = (View) ((LinkedHashMap) PendantsComponent.this.LIZIZ).get(id);
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    return Unit.INSTANCE;
                }
            };
        }
        this.LIZLLL = new PendantsComponent$scrollWatch$1(this);
    }
}
