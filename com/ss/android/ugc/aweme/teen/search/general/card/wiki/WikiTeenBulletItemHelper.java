package com.ss.android.ugc.aweme.teen.search.general.card.wiki;

import X.C1310450k64;
import X.C1310620k6L;
import X.C1532060prV;
import X.InterfaceC1310660k6P;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.TeenMinorKnowledge;
import com.ss.android.ugc.aweme.teen.base.model.TeenWikiCard;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralViewModel;
import com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class WikiTeenBulletItemHelper extends AbsTeenBulletItemHelper<TeenWikiCard> {
    public final String g;
    public final Lazy h;

    /* loaded from: classes2.dex */
    public static final class WikiCard {

        @SerializedName(MiPushMessage.KEY_EXTRA)
        public final Map<String, String> extra;

        @SerializedName("knowledge_info")
        public final TeenMinorKnowledge knowledgeInfo;

        @SerializedName("related_knowledge_list")
        public final List<TeenMinorKnowledge> relatedKnowledgeList;

        public final WikiCard copy(TeenMinorKnowledge teenMinorKnowledge, List<TeenMinorKnowledge> list, Map<String, String> map) {
            return new WikiCard(teenMinorKnowledge, list, map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WikiCard)) {
                return false;
            }
            WikiCard wikiCard = (WikiCard) obj;
            return Intrinsics.areEqual(this.knowledgeInfo, wikiCard.knowledgeInfo) && Intrinsics.areEqual(this.relatedKnowledgeList, wikiCard.relatedKnowledgeList) && Intrinsics.areEqual(this.extra, wikiCard.extra);
        }

        public int hashCode() {
            TeenMinorKnowledge teenMinorKnowledge = this.knowledgeInfo;
            int iHashCode = (teenMinorKnowledge == null ? 0 : teenMinorKnowledge.hashCode()) * 31;
            List<TeenMinorKnowledge> list = this.relatedKnowledgeList;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            Map<String, String> map = this.extra;
            return iHashCode2 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WikiCard(knowledgeInfo=");
            sb.append(this.knowledgeInfo);
            sb.append(", relatedKnowledgeList=");
            sb.append(this.relatedKnowledgeList);
            sb.append(", extra=");
            sb.append(this.extra);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Map<String, String> getExtra() {
            return this.extra;
        }

        public final TeenMinorKnowledge getKnowledgeInfo() {
            return this.knowledgeInfo;
        }

        public final List<TeenMinorKnowledge> getRelatedKnowledgeList() {
            return this.relatedKnowledgeList;
        }

        public WikiCard() {
            this(null, null, null);
        }

        public WikiCard(TeenMinorKnowledge teenMinorKnowledge, List<TeenMinorKnowledge> list, Map<String, String> map) {
            this.knowledgeInfo = teenMinorKnowledge;
            this.relatedKnowledgeList = list;
            this.extra = map;
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper
    public final String LJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper
    public final String LJFF() {
        if (C1532060prV.LJFF()) {
            return "https://tosv.byted.org/obj/gecko-internal/10732/gecko/resource/ky_fe_baike_card_lynx/lynx/kyApp/components/WikiCard/template.js";
        }
        return "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10731/gecko/resource/ky_fe_baike_card_lynx/lynx/kyApp/components/WikiCard/template.js";
    }

    public WikiTeenBulletItemHelper(C1310450k64 c1310450k64) {
        super(c1310450k64);
        this.g = "teen_bullet_wiki";
        this.h = UiExtKt.LJJI(new ALambdaS835S0100000_4(c1310450k64, 685));
    }

    @Override // com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper
    public final Object LIZLLL(TeenWikiCard teenWikiCard) {
        String str;
        TeenMinorKnowledge knowledgeInfo;
        JSONObject mobData;
        String strOptString;
        TeenWikiCard teenWikiCard2 = teenWikiCard;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from", "general_search");
        TeenSearchGeneralViewModel teenSearchGeneralViewModel = (TeenSearchGeneralViewModel) this.h.getValue();
        String str2 = "";
        if (teenSearchGeneralViewModel == null || (str = teenSearchGeneralViewModel.i) == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("search_id", str);
        if (teenWikiCard2 != null && (mobData = teenWikiCard2.getMobData()) != null && (strOptString = mobData.optString("search_attach_info")) != null) {
            str2 = strOptString;
        }
        pairArr[2] = TuplesKt.to("search_attach_info", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        List<TeenMinorKnowledge> relatedKnowledgeList = null;
        if (teenWikiCard2 != null) {
            knowledgeInfo = teenWikiCard2.getKnowledgeInfo();
            relatedKnowledgeList = teenWikiCard2.getRelatedKnowledgeList();
        } else {
            knowledgeInfo = null;
        }
        return GsonUtil.toJson(new WikiCard(knowledgeInfo, relatedKnowledgeList, mapMutableMapOf));
    }

    @Override // com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper
    public final InterfaceC1310660k6P<TeenWikiCard> LIZJ(Context ctx, C1310450k64 c1310450k64) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        WikiBackupView wikiBackupView = new WikiBackupView(ctx);
        wikiBackupView.c = c1310450k64;
        wikiBackupView.b = new C1310620k6L(c1310450k64);
        ((RecyclerView) wikiBackupView.LIZ(R.id.vx8)).addItemDecoration(wikiBackupView.d);
        return wikiBackupView;
    }
}
