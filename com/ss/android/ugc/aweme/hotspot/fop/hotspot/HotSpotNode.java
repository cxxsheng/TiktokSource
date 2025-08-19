package com.ss.android.ugc.aweme.hotspot.fop.hotspot;

import X.AbstractC1320090kLc;
import X.AbstractC1320230kLq;
import X.C1319960kLP;
import X.C1320040kLX;
import X.C1320360kM3;
import X.C1320470kME;
import X.C1320480kMF;
import X.C1320520kMJ;
import X.C1331610keC;
import Y.AConsumerS115S0100000_28;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.HotSearchAdData;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S0101000_28;
import kotlin.jvm.internal.ALambdaS78S0201000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class HotSpotNode extends AbstractC1320230kLq {
    public final HotSearchItem LJIIL;
    public final HotSpotMainViewModel LJIILIIL;
    public final FeedParam LJIILJJIL;
    public final HotSpotParam LJIILL;
    public final C1320360kM3 LJIILLIIL;

    @Override // X.AbstractC1320090kLc
    public int LJ() {
        return 0;
    }

    @Override // X.AbstractC1320090kLc
    public final Object LIZ() {
        return this.LJIILLIIL;
    }

    public C1320520kMJ LJIIIIZZ() {
        return new C1320520kMJ(this.LIZ.LIZIZ, null, 12);
    }

    @Override // X.AbstractC1320090kLc
    public AbstractC1320090kLc LIZIZ() {
        HotSpotMainViewModel hotSpotMainViewModel = this.LJIILIIL;
        if (!hotSpotMainViewModel.f10430m && !hotSpotMainViewModel.f10431t) {
            return new HotSpotHiddenVideoNode(this.LJIIL, hotSpotMainViewModel);
        }
        return null;
    }

    @Override // X.AbstractC1320090kLc
    public String LIZLLL() {
        String word;
        HotSearchItem hotSearchItem = this.LJIIL;
        if (hotSearchItem == null) {
            return "";
        }
        String word2 = hotSearchItem.getWord();
        HotSearchItem parentWord = hotSearchItem.getParentWord();
        if (parentWord != null) {
            word = parentWord.getWord();
        } else {
            word = null;
        }
        return C1320040kLX.LIZIZ(word2, word);
    }

    @Override // X.AbstractC1320090kLc
    public boolean LJFF() {
        HotSearchItem hotSearchItem = this.LJIIL;
        boolean z = false;
        if (hotSearchItem != null && hotSearchItem.isOtherSpot() && hotSearchItem.getParentWord() == null) {
            z = true;
        }
        return !z;
    }

    @Override // X.AbstractC1320090kLc
    public Disposable LJII(int i) {
        return C1320470kME.LIZ(LJIIIZ(i)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS78S0201000_28(this, LJIIIZ(i), i, 4), 53), new AConsumerS115S0100000_28((Function1) new ALambdaS129S0101000_28(this, i, 5), 53));
    }

    public final C1320480kMF LJIIIZ(int i) {
        Long lValueOf;
        String outAwemeId;
        String itemIdList;
        String word;
        boolean z;
        int mBoardType;
        int i2;
        String eventType = this.LJIILJJIL.getEventType();
        if (Intrinsics.areEqual(this.LJIILJJIL.getHotEnterMethod(), "push")) {
            eventType = "push";
        }
        if (TextUtils.equals(this.LJIILJJIL.getHotEnterMethod(), "local_push")) {
            eventType = "local_push";
        }
        HotSpotBoardTabStruct hotSpotBoardTabStruct = this.LJIIL.channelInfo;
        if (hotSpotBoardTabStruct != null && hotSpotBoardTabStruct.getMBoardType() == 1) {
            eventType = "local_billboard";
        }
        String sentenceId = this.LJIIL.getSentenceId();
        String mBoardSubType = null;
        if (sentenceId != null) {
            try {
                lValueOf = Long.valueOf(Long.parseLong(sentenceId));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.fop.hot.hot39", "grepar", "java/lang/Exception", ProfileManager.VERSION);
                lValueOf = 0L;
            }
        } else {
            lValueOf = null;
        }
        if (Intrinsics.areEqual(this.LJIIL.getWord(), this.LJIILJJIL.getHotSearch())) {
            outAwemeId = this.LJIILJJIL.getOutAwemeId();
        } else {
            outAwemeId = "";
        }
        HotSearchAdData adData = this.LJIIL.getAdData();
        if (adData == null || (itemIdList = adData.getItemIdList()) == null) {
            itemIdList = this.LJIILJJIL.getItemIdList();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (Intrinsics.areEqual(this.LJIIL.getWord(), this.LJIILL.getKeyword())) {
            linkedHashMap.put("related_gids", this.LJIILL.extra.get("related_gids"));
            linkedHashMap.put("hotlist_param", this.LJIILL.getHotListParam());
        } else {
            this.LJIILL.setEntryName("hot_spot_inner");
        }
        linkedHashMap.put("entry_name", this.LJIILL.getEntryName());
        String strLIZ = C1319960kLP.LIZ(this.LJIILJJIL, this.LJIILL);
        if (Intrinsics.areEqual(this.LJIILJJIL.getHotEnterMethod(), "live") && Intrinsics.areEqual(this.LJIIL.getWord(), this.LJIILJJIL.getHotSearch())) {
            linkedHashMap.put("room_id", outAwemeId);
            linkedHashMap.put("is_from_live", "true");
        }
        int pageType = this.LJIILIIL.j.getPageType();
        C1320520kMJ c1320520kMJLJIIIIZZ = LJIIIIZZ();
        String word2 = this.LJIIL.getWord();
        Intrinsics.checkNotNullExpressionValue(word2, "getWord(...)");
        HotSearchItem parentWord = this.LJIIL.getParentWord();
        if (parentWord != null) {
            word = parentWord.getWord();
        } else {
            word = null;
        }
        boolean zIsAd = this.LJIIL.isAd();
        Intrinsics.checkNotNull(eventType);
        IHotSpotFeedService.Companion.getClass();
        boolean zIsTrendingNew = C1331610keC.LIZIZ.isTrendingNew(this.LJIIL);
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        HotSpotBoardTabStruct hotSpotBoardTabStruct2 = this.LJIIL.channelInfo;
        if (hotSpotBoardTabStruct2 != null) {
            mBoardType = hotSpotBoardTabStruct2.getMBoardType();
        } else {
            mBoardType = 0;
        }
        HotSpotBoardTabStruct hotSpotBoardTabStruct3 = this.LJIIL.channelInfo;
        if (hotSpotBoardTabStruct3 != null) {
            mBoardSubType = hotSpotBoardTabStruct3.getMBoardSubType();
        }
        List<Aweme> awemeList = this.LJIIL.getAwemeList();
        if (this.LJIILL.getWordType() == 14) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        return new C1320480kMF(pageType, c1320520kMJLJIIIIZZ, word2, word, zIsAd, eventType, lValueOf, outAwemeId, itemIdList, zIsTrendingNew, strLIZ, z, mBoardType, mBoardSubType, linkedHashMap, awemeList, i2, this.LJIILIIL.f10430m);
    }

    public HotSpotNode(HotSearchItem item, HotSpotMainViewModel mainViewModel) {
        String word;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(mainViewModel, "mainViewModel");
        this.LJIIL = item;
        this.LJIILIIL = mainViewModel;
        this.LJIILJJIL = mainViewModel.j;
        this.LJIILL = mainViewModel.bl1();
        String word2 = item.getWord();
        HotSearchItem parentWord = item.getParentWord();
        if (parentWord != null) {
            word = parentWord.getWord();
        } else {
            word = null;
        }
        this.LJIILLIIL = new C1320360kM3(word2, word, item, 8);
    }
}
