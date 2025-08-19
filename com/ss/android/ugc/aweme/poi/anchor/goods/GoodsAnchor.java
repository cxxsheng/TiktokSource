package com.ss.android.ugc.aweme.poi.anchor.goods;

import X.C1002310c54;
import X.C168P;
import X.C168T;
import X.C16B1;
import X.C16MC;
import X.C1IUN;
import X.C207669168a;
import X.C207670168b;
import X.C207710169p;
import X.InterfaceC1659530tB6;
import X.InterfaceC20772416Ad;
import X.InterfaceC878110YQc;
import Y.AObjectS179S0100000_42;
import android.app.Activity;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public abstract class GoodsAnchor extends PoiBaseAnchor<InterfaceC20772416Ad, C207710169p, C168T> implements C16MC {
    public final Activity D;
    public final AObjectS179S0100000_42 E;
    public boolean F;

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final C16B1 LJJJ() {
        return new C207710169p(this.e);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    /* renamed from: LJJJI, reason: merged with bridge method [inline-methods] */
    public C168T LJIIZILJ() {
        return new C168P(LJJIFFI());
    }

    @Override // X.C16MC
    public void onClose() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.LJJIL(this.n);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public void onDestroyView() {
        super.onDestroyView();
        LJJI().reset();
        LJJIFFI().j.removeObserver(this.E);
        this.F = false;
    }

    public final void LJJJJ(String enterPosition) {
        String microAppId;
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = LJJIFFI().l;
        if (poiTradeGoodsLifeComment != null) {
            microAppId = poiTradeGoodsLifeComment.getMicroAppId();
        } else {
            microAppId = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(microAppId)) {
            C168T c168tLJIJJ = LJIJJ();
            C207710169p c207710169pLJJIFFI = LJJIFFI();
            String str = this.b;
            c168tLJIJJ.getClass();
            if (c207710169pLJJIFFI != null) {
                C207669168a c207669168a = new C207669168a();
                c207669168a.LIZ(c207710169pLJJIFFI.d);
                c207669168a.LIZIZ(str, enterPosition);
                C168T.LIZLLL(c207669168a, c207710169pLJJIFFI);
                C1002310c54.LIZLLL(c207669168a.LIZ, c207669168a.toJson());
            }
        }
    }

    public final void LJJJJI(String enterPosition) {
        String microAppId;
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = LJJIFFI().l;
        if (poiTradeGoodsLifeComment != null) {
            microAppId = poiTradeGoodsLifeComment.getMicroAppId();
        } else {
            microAppId = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(microAppId)) {
            C168T c168tLJIJJ = LJIJJ();
            C207710169p c207710169pLJJIFFI = LJJIFFI();
            String str = this.b;
            c168tLJIJJ.getClass();
            if (c207710169pLJJIFFI != null) {
                C207670168b c207670168b = new C207670168b();
                c207670168b.LIZ(c207710169pLJJIFFI.d);
                c207670168b.LIZIZ(str, enterPosition);
                C168T.LIZLLL(c207670168b, c207710169pLJJIFFI);
                C1002310c54.LIZLLL(c207670168b.LIZ, c207670168b.toJson());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public void LJIILLIIL(JSONObject jSONObject, Aweme aweme) {
        super.LJIILLIIL(jSONObject, aweme);
        if (!this.F) {
            if (this.D instanceof LifecycleOwner) {
                LJJIFFI().j.observe((LifecycleOwner) this.D, this.E);
                this.F = true;
            } else {
                PoiMobUtils.LJJIIZI(this.b, 2130, this.n, "GoodsAnchor.prepare");
                throw new IllegalStateException("host activity must be a lifecycle");
            }
        }
        LJJI().reset();
        LJJIFFI().bl1(aweme, this.b, jSONObject);
    }

    public final void LJJJIL(String enterPosition, Map<String, String> params) {
        String microAppId;
        String aid;
        String authorUid;
        JSONObject jSONObjectLIZLLL;
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        Intrinsics.checkNotNullParameter(params, "params");
        PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = LJJIFFI().l;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (poiTradeGoodsLifeComment != null) {
            microAppId = poiTradeGoodsLifeComment.getMicroAppId();
        } else {
            microAppId = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(microAppId)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("_param_for_special", "micro_app");
            jSONObject.put("entrance_form", "poi_detail");
            Aweme aweme = this.n;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            jSONObject.put("group_id", aid);
            Aweme aweme2 = this.n;
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            jSONObject.put("author_id", authorUid);
            jSONObject.put("enter_from_merge", this.b);
            jSONObject.put("enter_position", enterPosition);
            JSONObject jSONObject2 = LJJIFFI().c;
            if (jSONObject2 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            }
            jSONObject.put("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            jSONObject.put("impr_id", LJJIFFI().b);
            InterfaceC878110YQc interfaceC878110YQcLLZZJLIL = C1IUN.LIZJ.LLZZJLIL();
            if (interfaceC878110YQcLLZZJLIL != null && (jSONObjectLIZLLL = interfaceC878110YQcLLZZJLIL.LIZLLL(AppMonitor.INSTANCE.getCurrentActivity(), LJJIFFI().d)) != null) {
                jSONObject.put("search_id", jSONObjectLIZLLL.optString("search_id"));
                jSONObject.put("search_result_id", jSONObjectLIZLLL.optString("search_result_id"));
            }
            params.put("external_bdp_log", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsAnchor(ViewGroup parent, Activity activity, String eventType) {
        super(parent, eventType);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.D = activity;
        this.E = new AObjectS179S0100000_42(this, 161);
    }
}
