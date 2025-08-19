package com.ss.ugc.effectplatform.model;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class RankingEffectInfoModel implements Serializable {
    public String designer_name;
    public Effect effect;
    public RankingEffectModel ranking_info;
    public SimpleVideoInfo[] simple_video_info;

    public String getDesigner_name() {
        return this.designer_name;
    }

    public Effect getEffect() {
        return this.effect;
    }

    public RankingEffectModel getRanking_info() {
        return this.ranking_info;
    }

    public SimpleVideoInfo[] getSimple_video_info() {
        return this.simple_video_info;
    }

    public RankingEffectInfoModel() {
        this(null, null, "", null);
    }

    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder("RankingEffectInfoModel(effect=");
        sb.append(getEffect());
        sb.append(", simple_video_info=");
        SimpleVideoInfo[] simple_video_info = getSimple_video_info();
        if (simple_video_info == null) {
            string = null;
        } else {
            string = Arrays.toString(simple_video_info);
            Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
        }
        sb.append((Object) string);
        sb.append(", designer_name='");
        sb.append(getDesigner_name());
        sb.append("', ranking_info=");
        sb.append(getRanking_info());
        sb.append(')');
        return sb.toString();
    }

    public void setEffect(Effect effect) {
        this.effect = effect;
    }

    public void setRanking_info(RankingEffectModel rankingEffectModel) {
        this.ranking_info = rankingEffectModel;
    }

    public void setSimple_video_info(SimpleVideoInfo[] simpleVideoInfoArr) {
        this.simple_video_info = simpleVideoInfoArr;
    }

    public void setDesigner_name(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.designer_name = str;
    }

    public RankingEffectInfoModel(Effect effect, SimpleVideoInfo[] simpleVideoInfoArr, String designer_name, RankingEffectModel rankingEffectModel) {
        Intrinsics.checkNotNullParameter(designer_name, "designer_name");
        this.effect = effect;
        this.simple_video_info = simpleVideoInfoArr;
        this.designer_name = designer_name;
        this.ranking_info = rankingEffectModel;
    }
}
