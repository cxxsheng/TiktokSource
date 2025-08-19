package com.ss.ugc.effectplatform.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class RankingDesignerInfoModel implements Serializable {
    public String designer_encrypted_id;
    public String designer_id;
    public Integer effect_count;
    public List<? extends Effect> effects;
    public Integer follow_status;
    public Integer following_count;
    public String name;
    public UrlModel ranking_url;
    public UrlModel small_icon_url;

    public String getDesigner_encrypted_id() {
        return this.designer_encrypted_id;
    }

    public String getDesigner_id() {
        return this.designer_id;
    }

    public Integer getEffect_count() {
        return this.effect_count;
    }

    public List<Effect> getEffects() {
        return this.effects;
    }

    public Integer getFollow_status() {
        return this.follow_status;
    }

    public Integer getFollowing_count() {
        return this.following_count;
    }

    public String getName() {
        return this.name;
    }

    public UrlModel getRanking_url() {
        return this.ranking_url;
    }

    public UrlModel getSmall_icon_url() {
        return this.small_icon_url;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankingDesignerInfoModel(designer_id=");
        sb.append((Object) getDesigner_id());
        sb.append(", designer_encrypted_id=");
        sb.append((Object) getDesigner_encrypted_id());
        sb.append(", name=");
        sb.append((Object) getName());
        sb.append(", small_icon_url=");
        sb.append(getSmall_icon_url());
        sb.append(", ranking_url=");
        sb.append(getRanking_url());
        sb.append(", follow_status=");
        sb.append(getFollow_status());
        sb.append(", following_count=");
        sb.append(getFollowing_count());
        sb.append(", effect_count=");
        sb.append(getEffect_count());
        sb.append(", effects=");
        sb.append(getEffects());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public void setDesigner_encrypted_id(String str) {
        this.designer_encrypted_id = str;
    }

    public void setDesigner_id(String str) {
        this.designer_id = str;
    }

    public void setEffect_count(Integer num) {
        this.effect_count = num;
    }

    public void setEffects(List<? extends Effect> list) {
        this.effects = list;
    }

    public void setFollow_status(Integer num) {
        this.follow_status = num;
    }

    public void setFollowing_count(Integer num) {
        this.following_count = num;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRanking_url(UrlModel urlModel) {
        this.ranking_url = urlModel;
    }

    public void setSmall_icon_url(UrlModel urlModel) {
        this.small_icon_url = urlModel;
    }

    public RankingDesignerInfoModel(String str, String str2, String str3, UrlModel urlModel, UrlModel urlModel2, Integer num, Integer num2, Integer num3, List<? extends Effect> list) {
        this.designer_id = str;
        this.designer_encrypted_id = str2;
        this.name = str3;
        this.small_icon_url = urlModel;
        this.ranking_url = urlModel2;
        this.follow_status = num;
        this.following_count = num2;
        this.effect_count = num3;
        this.effects = list;
    }
}
