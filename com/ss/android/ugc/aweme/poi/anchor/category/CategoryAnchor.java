package com.ss.android.ugc.aweme.poi.anchor.category;

import X.AnonymousClass1689;
import X.C1002310c54;
import X.C1523430pda;
import X.C168Y;
import X.C16A6;
import X.C16AX;
import X.C16B1;
import X.C16XP;
import X.C207708169n;
import Y.AObjectS179S0100000_42;
import android.app.Activity;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor;
import com.ss.android.ugc.aweme.poi.anchor.category.event.EventHelper;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public abstract class CategoryAnchor extends PoiBaseAnchor<AnonymousClass1689<C16A6>, C207708169n, EventHelper> {
    public final Activity D;
    public AObjectS179S0100000_42 E;

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public void LJJIII(C16AX event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIJIL() {
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIJL() {
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final C16B1 LJJJ() {
        return new C207708169n(this.e);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final IEvent LJIIZILJ() {
        return new EventHelper(LJJIFFI());
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public void onDestroyView() {
        super.onDestroyView();
        AObjectS179S0100000_42 aObjectS179S0100000_42 = this.E;
        if (aObjectS179S0100000_42 != null) {
            LJJIFFI().j.removeObserver(aObjectS179S0100000_42);
        }
        LJJI().reset();
        this.E = null;
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public void LJJIIZ() throws JSONException {
        EventHelper eventHelperLJIJJ = LJIJJ();
        JSONObject jSONObjectLIZJ = eventHelperLJIJJ.LIZJ();
        C207708169n c207708169n = eventHelperLJIJJ.LJI;
        eventHelperLJIJJ.LIZ(c207708169n.d, c207708169n.e, new C168Y("", jSONObjectLIZJ));
        eventHelperLJIJJ.LIZLLL(jSONObjectLIZJ, eventHelperLJIJJ.LJI.d);
        C1002310c54.LIZLLL("life_anchor_entrance_click", jSONObjectLIZJ);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public void LJJIJ() throws JSONException {
        EventHelper eventHelperLJIJJ = LJIJJ();
        JSONObject jSONObjectLIZJ = eventHelperLJIJJ.LIZJ();
        C207708169n c207708169n = eventHelperLJIJJ.LJI;
        eventHelperLJIJJ.LIZ(c207708169n.d, c207708169n.e, new C168Y("", jSONObjectLIZJ));
        eventHelperLJIJJ.LIZLLL(jSONObjectLIZJ, eventHelperLJIJJ.LJI.d);
        PoiMobUtils.LJIJJLI(new C168Y("", jSONObjectLIZJ), eventHelperLJIJJ.LJI.d);
        C1002310c54.LIZLLL("life_anchor_entrance_show", jSONObjectLIZJ);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) {
        super.LJIILLIIL(jSONObject, aweme);
        if (this.E == null) {
            if (this.D instanceof LifecycleOwner) {
                AObjectS179S0100000_42 aObjectS179S0100000_42 = new AObjectS179S0100000_42(this, 1);
                LJJIFFI().j.observe((LifecycleOwner) this.D, aObjectS179S0100000_42);
                this.E = aObjectS179S0100000_42;
            } else {
                PoiMobUtils.LJJIIZI(this.b, 2160, this.n, "CategoryAnchor.prepare");
                throw new IllegalStateException("host activity must be a lifecycle");
            }
        }
        C207708169n c207708169nLJJIFFI = LJJIFFI();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        c207708169nLJJIFFI.bl1(aweme, str, jSONObject);
        C16XP.LIZ();
        C1523430pda.LIZ.LIZLLL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryAnchor(ViewGroup parent, Activity activity, String str) {
        super(parent, str);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.D = activity;
    }
}
