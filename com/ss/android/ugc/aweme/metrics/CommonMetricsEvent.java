package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.comment.statistics.PostCommentEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.HotSearchInfo;
import com.ss.android.ugc.aweme.feed.model.HotSearchInfoStruct;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes40.dex */
public abstract class CommonMetricsEvent<E extends CommonMetricsEvent> extends AbstractC20793016Ib {
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public Boolean LJJ;
    public String LJJI;
    public String LJJIFFI;
    public String LJJII;
    public String LJJIII;
    public int LJJIIJ;
    public String LJJIIJZLJL;
    public Aweme LJJIIZ;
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
    public FeedLiveShareParams LJJJJJ;
    public String LJJJJJL;
    public String LJJJJL;
    public String LJJJJLI;
    public AtomicInteger LJJJJLL;

    public boolean LJJ() {
        return true;
    }

    public String LJJII() {
        return "";
    }

    public boolean LJJIIZI() {
        return this instanceof PostCommentEvent;
    }

    public final void LJIL() {
        HashMap map = (HashMap) this.LJIILIIL;
        if (TextUtils.isEmpty((CharSequence) map.get("search_id"))) {
            map.put("search_id", this.LJJIL);
        }
        if (TextUtils.isEmpty((CharSequence) map.get("search_result_id"))) {
            map.put("search_result_id", this.LJJIIZI);
        }
    }

    public final boolean LJJIFFI() {
        if (TextUtils.equals(this.LIZJ, "general_search") || TextUtils.equals(this.LIZJ, "search_result") || TextUtils.equals(this.LIZJ, "search_ecommerce") || ((TextUtils.equals(this.LIZJ, "others_homepage") && !TextUtils.isEmpty(this.LJJIL)) || TextUtils.equals(this.LIZJ, "playlist_detail") || TextUtils.equals(this.LIZJ, "search_discussion") || TextUtils.equals(this.LIZJ, "search_result_lifeservice_video"))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x05f5 A[Catch: Exception -> 0x062a, OutOfMemoryError -> 0x0634, TryCatch #2 {Exception -> 0x062a, OutOfMemoryError -> 0x0634, blocks: (B:224:0x05bf, B:226:0x05c3, B:228:0x05c7, B:230:0x05cb, B:232:0x05da, B:235:0x05eb, B:236:0x05f1, B:238:0x05f5, B:240:0x05fc, B:242:0x0602, B:243:0x060f, B:245:0x0617, B:247:0x061d, B:248:0x0621), top: B:275:0x05bf }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x068b  */
    @Override // X.AbstractC20793016Ib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIIJ() {
        /*
            Method dump skipped, instructions count: 1698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.metrics.CommonMetricsEvent.LJIIJ():void");
    }

    public final void LJJI(FeedLiveShareParams feedLiveShareParams) {
        this.LJJJJJ = feedLiveShareParams;
    }

    public final void LJJIII(DefaultExtraEventParam defaultExtraEventParam) {
        defaultExtraEventParam.installToMetrics(this);
    }

    public final void LJJIIJ(String str) {
        this.LJJJJLI = str;
    }

    public final void LJJIIJZLJL(String str) {
        this.LJJIJIIJIL = str;
    }

    public final void LJJIIZ(String str) {
        this.LJJIJIIJI = str;
    }

    public final void LJJIJ(String str) {
        this.LJIL = str;
    }

    public final void LJJIJIIJI(String str) {
        this.LJJJJI = str;
    }

    public final void LJJIJIIJIL(String str) {
        this.LJJIL = str;
    }

    public final void LJJIJIL(String str) {
        this.LJJIJ = str;
    }

    public final void LJJIJL(String str) {
        this.LJJIIZI = str;
    }

    public final void LJJIJLIJ(String str) {
        this.LJJIJIL = str;
    }

    public final void LJJIL(String str) {
        this.LJIJJLI = str;
    }

    public final void LJJIZ(String str) {
        this.LJJIZ = str;
    }

    public final void LJJJ(String str) {
        this.LJJJ = str;
    }

    public final void LJJJI(String str) {
        this.LJJJJ = str;
    }

    public final void LJJJIL(String str) {
        this.LJJJIL = str;
    }

    public final void LJJJJ(String str) {
        this.LJJJI = str;
    }

    public CommonMetricsEvent(String str) {
        super(str);
        this.LJJ = Boolean.FALSE;
        this.LJJIIJ = 0;
    }

    public final void LJIJJLI(Aweme aweme) {
        SeriesStructV2 seriesStructV2;
        HashMap<String, String> logExtra;
        if (aweme != null && aweme.getAuthor() != null) {
            this.LJIJJ = aweme.getAuthor().getRegion();
        }
        this.LJJIIZ = aweme;
        LJIIL(aweme);
        if (aweme != null) {
            HotSearchInfo hotSearchInfo = aweme.getHotSearchInfo();
            if (hotSearchInfo != null && hotSearchInfo.getSentence() != null) {
                this.LJI = hotSearchInfo.getSentence();
            } else {
                this.LJI = aweme.getHotSpot();
            }
            HotListStruct hotListStruct = aweme.getHotListStruct();
            if (hotListStruct != null) {
                HashMap<String, String> extra = hotListStruct.getExtra();
                if (extra != null) {
                    appendExtraParams(extra);
                }
                hotListStruct.getType();
                if (TextUtils.isEmpty(this.LJI)) {
                    this.LJI = hotListStruct.getHotSpotWord();
                }
            }
            HotSearchInfoStruct hotSearchInfoStruct = aweme.getHotSearchInfoStruct();
            if (hotSearchInfoStruct != null && (logExtra = hotSearchInfoStruct.getLogExtra()) != null) {
                appendExtraParams(logExtra);
            }
        }
        LJIILIIL(aweme);
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null) {
            this.LJIIIIZZ = seriesStructV2.seriesId;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI(com.ss.android.ugc.aweme.feed.param.FeedParam r4) {
        /*
            r3 = this;
            X.167K r0 = r3.LJ
            r0.LIZLLL(r4)
            X.16Ic r2 = r3.LJFF
            java.lang.String r1 = ""
            if (r4 == 0) goto L1a
            r2.getClass()
            com.ss.android.ugc.aweme.feed.param.PoiFeedParam r0 = r4.getPoiFeedParam()
            if (r0 == 0) goto L1a
            java.lang.String r0 = r0.getPagePoiDeviceSameCity()
            if (r0 != 0) goto L1b
        L1a:
            r0 = r1
        L1b:
            r2.LJFF = r0
            if (r4 == 0) goto L25
            java.lang.String r0 = r4.getPagePoiId()
            if (r0 != 0) goto L26
        L25:
            r0 = r1
        L26:
            r2.LIZLLL = r0
            if (r4 == 0) goto L31
            java.lang.String r0 = r4.getPagePoiBackendType()
            if (r0 == 0) goto L31
            r1 = r0
        L31:
            r2.LJ = r1
            r1 = 0
            if (r4 == 0) goto L61
            com.ss.android.ugc.aweme.feed.param.PoiFeedParam r0 = r4.getPoiFeedParam()
            if (r0 == 0) goto L61
            java.lang.String r0 = r0.getSessionId()
        L40:
            r2.LJI = r0
            if (r4 == 0) goto L5f
            com.ss.android.ugc.aweme.feed.param.PoiFeedParam r0 = r4.getPoiFeedParam()
            if (r0 == 0) goto L5f
            java.lang.String r0 = r0.getPoiEnterPage()
        L4e:
            r2.LJII = r0
            if (r4 == 0) goto L5c
            com.ss.android.ugc.aweme.feed.param.PoiFeedParam r0 = r4.getPoiFeedParam()
            if (r0 == 0) goto L5c
            java.lang.String r1 = r0.getPoiEnterMethod()
        L5c:
            r2.LJIIIIZZ = r1
            return
        L5f:
            r0 = r1
            goto L4e
        L61:
            r0 = r1
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.metrics.CommonMetricsEvent.LJJJJI(com.ss.android.ugc.aweme.feed.param.FeedParam):void");
    }
}
