package com.ss.android.ugc.aweme.hotspot.fop.hotspot;

import X.AbstractC1320230kLq;
import X.C1319960kLP;
import X.C1320040kLX;
import X.C1320360kM3;
import X.C1320470kME;
import X.C1320480kMF;
import X.C1320520kMJ;
import Y.AConsumerS115S0100000_28;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S0101000_28;
import kotlin.jvm.internal.ALambdaS78S0201000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotInitNode extends AbstractC1320230kLq {
    public final FeedParam LJIIL;
    public final HotSpotParam LJIILIIL;
    public final C1320360kM3 LJIILJJIL;

    @Override // X.AbstractC1320090kLc
    public final int LJ() {
        return 0;
    }

    @Override // X.AbstractC1320090kLc
    public final Object LIZ() {
        return this.LJIILJJIL;
    }

    @Override // X.AbstractC1320090kLc
    public final String LIZLLL() {
        HotSpotParam hotSpotParam = this.LJIILIIL;
        if (hotSpotParam == null) {
            return "";
        }
        return C1320040kLX.LIZIZ(hotSpotParam.getKeyword(), hotSpotParam.getParentWord());
    }

    @Override // X.AbstractC1320090kLc
    public final Disposable LJII(int i) {
        Long lValueOf;
        boolean z;
        int i2;
        boolean z2;
        String eventType = this.LJIIL.getEventType();
        if (Intrinsics.areEqual(this.LJIIL.getHotEnterMethod(), "push")) {
            eventType = "push";
        }
        if (TextUtils.equals(this.LJIIL.getHotEnterMethod(), "local_push")) {
            eventType = "local_push";
        }
        if (this.LJIILIIL.getFromNewNearbyTag() || this.LJIILIIL.getBoardType() == 1) {
            eventType = "local_billboard";
        }
        String sentenceId = this.LJIILIIL.getSentenceId();
        if (sentenceId != null) {
            try {
                lValueOf = Long.valueOf(Long.parseLong(sentenceId));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.fop.hot.hot23", "grepar", "java/lang/Exception", ProfileManager.VERSION);
                lValueOf = 0L;
            }
        } else {
            lValueOf = null;
        }
        String outAwemeId = this.LJIIL.getOutAwemeId();
        String itemIdList = this.LJIIL.getItemIdList();
        String strLIZ = C1319960kLP.LIZ(this.LJIIL, this.LJIILIIL);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("related_gids", this.LJIILIIL.extra.get("related_gids"));
        linkedHashMap.put("hotlist_param", this.LJIILIIL.getHotListParam());
        linkedHashMap.put("entry_name", this.LJIILIIL.getEntryName());
        if (Intrinsics.areEqual(this.LJIIL.getHotEnterMethod(), "live")) {
            linkedHashMap.put("room_id", outAwemeId);
            linkedHashMap.put("is_from_live", "true");
        }
        int pageType = this.LJIIL.getPageType();
        C1320520kMJ c1320520kMJ = new C1320520kMJ(this.LIZ.LIZIZ, null, 12);
        String hotSearch = this.LJIIL.getHotSearch();
        if (hotSearch == null) {
            hotSearch = "";
        }
        String parentWord = this.LJIILIIL.getParentWord();
        boolean zIsAd = this.LJIILIIL.isAd();
        Intrinsics.checkNotNull(eventType);
        boolean trending = this.LJIILIIL.getTrending();
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        int boardType = this.LJIILIIL.getBoardType();
        String boardSubType = this.LJIILIIL.getBoardSubType();
        if (this.LJIILIIL.getWordType() == 14) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        String parentId = this.LJIILIIL.getParentId();
        if (parentId != null && parentId.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        C1320480kMF c1320480kMF = new C1320480kMF(pageType, c1320520kMJ, hotSearch, parentWord, zIsAd, eventType, lValueOf, outAwemeId, itemIdList, trending, strLIZ, z, boardType, boardSubType, linkedHashMap, null, i2, !z2);
        return C1320470kME.LIZ(c1320480kMF).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS78S0201000_28(this, c1320480kMF, i, 3), 52), new AConsumerS115S0100000_28((Function1) new ALambdaS129S0101000_28(this, i, 4), 52));
    }

    public HotSpotInitNode(FeedParam feedParam, HotSpotParam hotSpotParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(hotSpotParam, "hotSpotParam");
        this.LJIIL = feedParam;
        this.LJIILIIL = hotSpotParam;
        this.LJIILJJIL = new C1320360kM3(hotSpotParam.getKeyword(), null, null, 14);
    }
}
