package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.C135L;
import X.C1992407kV;
import X.C1992607kX;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.api.ISmartHARService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import java.util.List;

/* loaded from: classes22.dex */
public final class ShootEvent extends AbstractC20793016Ib {
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public String LJJIFFI;
    public String LJJII;
    public String LJJIII;
    public String LJJIIJ;
    public String LJJIIJZLJL;
    public String LJJIIZ;
    public String LJJIIZI;
    public String LJJIJ;
    public String LJJIJIIJI;
    public String LJJIJIIJIL;
    public String LJJIJIL;
    public String LJJIJL;
    public String LJJIJLIJ;
    public String LJJIL;
    public String LJJIZ;
    public String LJJJ;
    public String LJJJI;
    public String LJJJIL;
    public String LJJJJ;
    public String LJJJJI;
    public String LJJJJIZL;
    public int LJJJJJ;

    public ShootEvent() {
        super("shoot");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        String strValueOf;
        String str = this.LJIJJ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("shoot_way", str, c8398039t);
        if (!TextUtils.isEmpty(this.LJJIJIIJI)) {
            LIZLLL("enter_from", this.LJJIJIIJI);
        }
        if (!TextUtils.isEmpty(this.LJIJJLI)) {
            LJ("music_id", this.LJIJJLI, InterfaceC1992507kW.LIZIZ);
        }
        SmartHARService.Companion.getClass();
        ISmartHARService iSmartHARService = C135L.LIZ;
        if (iSmartHARService.enable()) {
            iSmartHARService.triggerSmartHarPredict("tools");
            LIZLLL("har_record", String.valueOf(iSmartHARService.getLastStatus()));
            List<Integer> lastRangeStatus = iSmartHARService.getLastRangeStatus(3, true);
            if (lastRangeStatus == null) {
                strValueOf = "";
            } else {
                strValueOf = String.valueOf(lastRangeStatus);
            }
            LIZLLL("har_record_list", strValueOf);
        }
        if (!TextUtils.isEmpty(this.LJJI)) {
            LJ("group_id", this.LJJI, InterfaceC1992507kW.LIZIZ);
        }
        if (!TextUtils.isEmpty(this.LJJ)) {
            LJ("poi_id", this.LJJ, InterfaceC1992507kW.LIZIZ);
        }
        if (!TextUtils.isEmpty(this.LJIL)) {
            LJ("tag_id", this.LJIL, InterfaceC1992507kW.LIZIZ);
        }
        if (!TextUtils.isEmpty(this.LJJIII)) {
            String str2 = this.LJJIII;
            C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
            LJ("sticker_id", str2, c1992407kV);
            LJ("prop_id", this.LJJIII, c1992407kV);
        }
        if (!TextUtils.isEmpty(this.LJJIIJ)) {
            LJ("mv_id", this.LJJIIJ, InterfaceC1992507kW.LIZIZ);
        }
        LJ("content_type", this.LJJIFFI, c8398039t);
        LJ("content_cnt", String.valueOf(0), c8398039t);
        LJ("creation_id", this.LJJIIJZLJL, c8398039t);
        LJ("content_source", this.LJJII, c8398039t);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(0);
        sb.append("");
        LIZLLL("is_reposted", StringBuilderCache.release(sb));
        LIZLLL("repost_from_group_id", null);
        LIZLLL("repost_from_user_id", null);
        if (!TextUtils.isEmpty(this.LJJIJIIJIL)) {
            LIZLLL("enter_method", this.LJJIJIIJIL);
        }
        if (!TextUtils.isEmpty(this.LJJIJIL)) {
            LIZLLL("from_parent_id", this.LJJIJIL);
        }
        if (!TextUtils.isEmpty(this.LJJIJL)) {
            LIZLLL("is_groot_new", this.LJJIJL);
        }
        if (!TextUtils.isEmpty(this.LJJIJLIJ)) {
            LIZLLL("species_name", this.LJJIJLIJ);
        }
        if (!TextUtils.isEmpty(this.LJJIL)) {
            LIZLLL("baike_id", this.LJJIL);
        }
        if (!TextUtils.isEmpty(this.LJJIZ)) {
            LIZLLL("project_id", this.LJJIZ);
        }
        if (!TextUtils.isEmpty(this.LJJJ)) {
            LIZLLL("theme_id", this.LJJJ);
        }
        if (!TextUtils.isEmpty(this.LJJJI)) {
            LIZLLL("theme_name", this.LJJJI);
        }
        if (!TextUtils.isEmpty(this.LJJJIL)) {
            LIZLLL("staus", this.LJJJIL);
        }
        if (C1992607kX.LIZIZ().LIZJ(this.LJJI)) {
            LJ("previous_page", "push", c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJIIZ)) {
            LIZLLL("coupon_code", this.LJJIIZ);
        }
        if (!TextUtils.isEmpty(this.LJJIIZI)) {
            LIZLLL("supplier_id", this.LJJIIZI);
        }
        if (!TextUtils.isEmpty(this.LJJIJ)) {
            LIZLLL("order_id", this.LJJIJ);
        }
        if (!TextUtils.isEmpty(this.LJJJJ)) {
            LIZLLL("template_type", this.LJJJJ);
        }
        if (!TextUtils.isEmpty(this.LJJJJIZL)) {
            LIZLLL("flash_mob_title", this.LJJJJIZL);
        }
        if (!TextUtils.isEmpty(this.LJJJJI)) {
            LIZLLL("flash_mob_id", this.LJJJJI);
            LIZLLL("flash_mob_title_from", "auto");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(this.LJJJJJ);
        LIZLLL("flash_mob_type", StringBuilderCache.release(sb2));
    }
}
