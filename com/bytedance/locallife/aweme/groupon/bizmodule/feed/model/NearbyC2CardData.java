package com.bytedance.locallife.aweme.groupon.bizmodule.feed.model;

import X.C1910480zhr;
import X.C2030907qi;
import X.C2384231IEw;
import X.C547560LSt;
import X.C976640bPf;
import X.C984760bcl;
import X.C985220bdV;
import android.text.TextUtils;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondGuideTipVO;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.common.tabnotice.topguide.RecommendCardDynamicInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.LifeMallFeedInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class NearbyC2CardData implements C2Model {
    public static final C985220bdV Companion = new Object() { // from class: X.0bdV
    };
    public Aweme aweme;
    public CardFrameAttr cardFrameAttr;
    public C2030907qi cardPosition;
    public C1910480zhr cardStyle;
    public String cardSubType;
    public DiamondGuideTipVO diamondGuideTipVO;
    public String feedCardUpdateReq;
    public boolean firstShowRecommendAfterClick;
    public boolean hasExposed;
    public boolean isCache;
    public boolean isChanged;
    public boolean isDislike;
    public boolean isForceUpdate;
    public boolean isNearbyDisplayReport;
    public boolean isPreload;
    public String latestImpressionTransportInfo;
    public JSONObject nativeDslData;
    public NearbyC2DynamicCard nearbyC2DynamicCard;
    public Integer properHeight;
    public Integer properWidth;
    public String recommendAfterClickData;
    public RecommendCardDynamicInfo recommendAfterClickDynamicCard;
    public boolean recommendAfterClickNeedReUpdateUIDelay;
    public C976640bPf showStyle;
    public boolean isNeedReBind = true;
    public boolean isFirstPull = true;
    public int cardHeightAfterDraw = -1;
    public boolean isFirstLoad = true;
    public int positionInDataList = -1;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final CardFrameAttr getCardFrameAttr() {
        return this.cardFrameAttr;
    }

    public final int getCardHeightAfterDraw() {
        return this.cardHeightAfterDraw;
    }

    public final C1910480zhr getCardStyle() {
        return this.cardStyle;
    }

    public final String getCardSubType() {
        return this.cardSubType;
    }

    public final DiamondGuideTipVO getDiamondGuideTipVO() {
        return this.diamondGuideTipVO;
    }

    public final String getFeedCardUpdateReq() {
        return this.feedCardUpdateReq;
    }

    public final boolean getFirstShowRecommendAfterClick() {
        return this.firstShowRecommendAfterClick;
    }

    public final boolean getHasExposed() {
        return this.hasExposed;
    }

    public final String getLatestImpressionTransportInfo() {
        return this.latestImpressionTransportInfo;
    }

    public final JSONObject getNativeDslData() {
        return this.nativeDslData;
    }

    public final NearbyC2DynamicCard getNearbyC2DynamicCard() {
        return this.nearbyC2DynamicCard;
    }

    public final Integer getProperHeight() {
        return this.properHeight;
    }

    public final Integer getProperWidth() {
        return this.properWidth;
    }

    public final String getRecommendAfterClickData() {
        return this.recommendAfterClickData;
    }

    public final RecommendCardDynamicInfo getRecommendAfterClickDynamicCard() {
        return this.recommendAfterClickDynamicCard;
    }

    public final boolean getRecommendAfterClickNeedReUpdateUIDelay() {
        return this.recommendAfterClickNeedReUpdateUIDelay;
    }

    public final C976640bPf getShowStyle() {
        return this.showStyle;
    }

    public final boolean isCache() {
        return this.isCache;
    }

    public final boolean isChanged() {
        return this.isChanged;
    }

    public final boolean isDislike() {
        return this.isDislike;
    }

    public final boolean isFirstLoad() {
        return this.isFirstLoad;
    }

    public final boolean isFirstPull() {
        return this.isFirstPull;
    }

    public final boolean isForceUpdate() {
        return this.isForceUpdate;
    }

    public final boolean isNearbyDisplayReport() {
        return this.isNearbyDisplayReport;
    }

    public final boolean isNeedReBind() {
        return this.isNeedReBind;
    }

    public final boolean isPreload() {
        return this.isPreload;
    }

    public final String getRecommendAfterClickCardId() {
        NearbyC2DynamicCard c2DynamicCard;
        RecommendCardDynamicInfo recommendCardDynamicInfo = this.recommendAfterClickDynamicCard;
        if (recommendCardDynamicInfo != null && (c2DynamicCard = recommendCardDynamicInfo.getC2DynamicCard()) != null) {
            return c2DynamicCard.getCardId();
        }
        return null;
    }

    public final boolean isForceInserted() {
        LifeMallFeedInfo lifeMallFeedInfo;
        Aweme aweme = this.aweme;
        if (aweme != null && (lifeMallFeedInfo = aweme.lifeMallFeedInfo) != null && lifeMallFeedInfo.getAbsoluteIndex()) {
            return true;
        }
        NearbyC2DynamicCard nearbyC2DynamicCard = this.nearbyC2DynamicCard;
        if (nearbyC2DynamicCard != null && nearbyC2DynamicCard.getAbsoluteIndex()) {
            return true;
        }
        return false;
    }

    public final NearbyC2CardData copy() {
        NearbyC2CardData nearbyC2CardData = new NearbyC2CardData();
        nearbyC2CardData.isNearbyDisplayReport = this.isNearbyDisplayReport;
        nearbyC2CardData.aweme = this.aweme;
        nearbyC2CardData.isNeedReBind = this.isNeedReBind;
        nearbyC2CardData.nearbyC2DynamicCard = this.nearbyC2DynamicCard;
        nearbyC2CardData.nativeDslData = this.nativeDslData;
        nearbyC2CardData.isFirstPull = this.isFirstPull;
        nearbyC2CardData.isCache = this.isCache;
        nearbyC2CardData.cardFrameAttr = this.cardFrameAttr;
        nearbyC2CardData.cardSubType = this.cardSubType;
        nearbyC2CardData.cardStyle = this.cardStyle;
        nearbyC2CardData.showStyle = this.showStyle;
        return nearbyC2CardData;
    }

    public final String getUniqueId() {
        String aid;
        Aweme aweme = this.aweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.isEmpty(aid)) {
            Aweme aweme2 = this.aweme;
            if (aweme2 == null) {
                return null;
            }
            return aweme2.getAid();
        }
        NearbyC2DynamicCard nearbyC2DynamicCard = this.nearbyC2DynamicCard;
        if (nearbyC2DynamicCard == null) {
            return null;
        }
        return nearbyC2DynamicCard.getCardId();
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setCache(boolean z) {
        this.isCache = z;
    }

    public final void setCardFrameAttr(CardFrameAttr cardFrameAttr) {
        this.cardFrameAttr = cardFrameAttr;
    }

    public final void setCardHeightAfterDraw(int i) {
        this.cardHeightAfterDraw = i;
    }

    public final void setCardStyle(C1910480zhr c1910480zhr) {
        this.cardStyle = c1910480zhr;
    }

    public final void setCardSubType(String str) {
        this.cardSubType = str;
    }

    public final void setChanged(boolean z) {
        this.isChanged = z;
    }

    public final void setDiamondGuideTipVO(DiamondGuideTipVO diamondGuideTipVO) {
        this.diamondGuideTipVO = diamondGuideTipVO;
    }

    public final void setDislike(boolean z) {
        this.isDislike = z;
    }

    public final void setFeedCardUpdateReq(String str) {
        this.feedCardUpdateReq = str;
    }

    public final void setFirstLoad(boolean z) {
        this.isFirstLoad = z;
    }

    public final void setFirstPull(boolean z) {
        this.isFirstPull = z;
    }

    public final void setFirstShowRecommendAfterClick(boolean z) {
        this.firstShowRecommendAfterClick = z;
    }

    public final void setForceUpdate(boolean z) {
        this.isForceUpdate = z;
    }

    public final void setHasExposed(boolean z) {
        this.hasExposed = z;
    }

    public final void setLatestImpressionTransportInfo(String str) {
        this.latestImpressionTransportInfo = str;
    }

    public final void setNativeDslData(JSONObject jSONObject) {
        this.nativeDslData = jSONObject;
    }

    public final void setNearbyC2DynamicCard(NearbyC2DynamicCard nearbyC2DynamicCard) {
        this.nearbyC2DynamicCard = nearbyC2DynamicCard;
    }

    public final void setNearbyDisplayReport(boolean z) {
        this.isNearbyDisplayReport = z;
    }

    public final void setNeedReBind(boolean z) {
        this.isNeedReBind = z;
    }

    public final void setPreload(boolean z) {
        this.isPreload = z;
    }

    public final void setProperHeight(Integer num) {
        this.properHeight = num;
    }

    public final void setProperWidth(Integer num) {
        this.properWidth = num;
    }

    public final void setRecommendAfterClickDynamicCard(RecommendCardDynamicInfo recommendCardDynamicInfo) {
        this.recommendAfterClickDynamicCard = recommendCardDynamicInfo;
    }

    public final void setRecommendAfterClickNeedReUpdateUIDelay(boolean z) {
        this.recommendAfterClickNeedReUpdateUIDelay = z;
    }

    public final void setShowStyle(C976640bPf c976640bPf) {
        this.showStyle = c976640bPf;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public C2FeedPayloads changePayload(C2Model customUIState) {
        Intrinsics.checkNotNullParameter(customUIState, "customUIState");
        if ((customUIState instanceof NearbyC2CardData) && C984760bcl.LIZIZ((NearbyC2CardData) customUIState)) {
            return C2384231IEw.LIZ(this, customUIState).LIZJ;
        }
        return C2Model.DefaultImpls.changePayload(this, customUIState);
    }

    public final void setRecommendAfterClickData(String str) {
        Object objCreateFailure;
        this.recommendAfterClickData = str;
        if (str != null && str.length() != 0) {
            try {
                GsonUtil.LIZ.getClass();
                this.recommendAfterClickDynamicCard = (RecommendCardDynamicInfo) GsonUtil.LIZ(str, RecommendCardDynamicInfo.class);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.mo.nea169", "serec2afcld", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        this.recommendAfterClickDynamicCard = null;
    }

    public final int getPositionInModule(NearbyPageType nearbyPageType) {
        C2030907qi c2030907qi;
        Integer num;
        Integer num2;
        int iIntValue;
        Integer num3;
        String aid;
        String cardId;
        Integer num4;
        Integer num5;
        int iIntValue2 = -1;
        if (Intrinsics.areEqual(this.cardSubType, NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
            C2030907qi c2030907qi2 = this.cardPosition;
            if (c2030907qi2 != null && (num5 = c2030907qi2.LIZ) != null) {
                iIntValue2 = num5.intValue();
            }
        } else if (this.cardSubType != null) {
            C2030907qi c2030907qi3 = this.cardPosition;
            if (c2030907qi3 != null && (num2 = c2030907qi3.LIZ) != null) {
                int iIntValue3 = num2.intValue();
                C2030907qi c2030907qi4 = this.cardPosition;
                if (c2030907qi4 != null && (num3 = c2030907qi4.LIZIZ) != null) {
                    iIntValue = num3.intValue();
                } else {
                    iIntValue = 0;
                }
                iIntValue2 = iIntValue3 - iIntValue;
            }
        } else if (nearbyPageType == NearbyPageType.TAB_NEARBY && (c2030907qi = this.cardPosition) != null && (num = c2030907qi.LIZ) != null) {
            iIntValue2 = num.intValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPositionInModule:");
        Aweme aweme = this.aweme;
        Integer num6 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" - ");
        NearbyC2DynamicCard nearbyC2DynamicCard = this.nearbyC2DynamicCard;
        if (nearbyC2DynamicCard != null) {
            cardId = nearbyC2DynamicCard.getCardId();
        } else {
            cardId = null;
        }
        sb.append(cardId);
        sb.append(": ");
        sb.append(iIntValue2);
        sb.append(" - (");
        sb.append(this.positionInDataList);
        sb.append('-');
        C2030907qi c2030907qi5 = this.cardPosition;
        if (c2030907qi5 != null) {
            num4 = c2030907qi5.LIZ;
        } else {
            num4 = null;
        }
        sb.append(num4);
        sb.append('-');
        C2030907qi c2030907qi6 = this.cardPosition;
        if (c2030907qi6 != null) {
            num6 = c2030907qi6.LIZIZ;
        }
        sb.append(num6);
        sb.append(')');
        StringBuilderCache.release(sb);
        return iIntValue2;
    }

    public final void updatePositionInData(int i, Integer num) {
        this.cardPosition = new C2030907qi(Integer.valueOf(i), num);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
        Boolean boolValueOf;
        if ((c2Model instanceof NearbyC2CardData) && (c2Model2 instanceof NearbyC2CardData)) {
            NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) c2Model;
            Aweme aweme = nearbyC2CardData.aweme;
            Boolean boolValueOf2 = null;
            if (aweme != null) {
                boolValueOf = Boolean.valueOf(aweme.isLive());
            } else {
                boolValueOf = null;
            }
            if (C547560LSt.LIZLLL(boolValueOf, false)) {
                NearbyC2CardData nearbyC2CardData2 = (NearbyC2CardData) c2Model2;
                Aweme aweme2 = nearbyC2CardData2.aweme;
                if (aweme2 != null) {
                    boolValueOf2 = Boolean.valueOf(aweme2.isLive());
                }
                if (C547560LSt.LIZLLL(boolValueOf2, false) && this.isNeedReBind && !Intrinsics.areEqual(nearbyC2CardData.aweme, nearbyC2CardData2.aweme)) {
                    this.isNeedReBind = true;
                    return false;
                }
            }
            if (C984760bcl.LIZIZ(nearbyC2CardData) && C984760bcl.LIZIZ((NearbyC2CardData) c2Model2)) {
                if (c2Model2 != c2Model) {
                    return false;
                }
                return true;
            }
            return C2Model.DefaultImpls.areContentsTheSame(this, c2Model, c2Model2);
        }
        return C2Model.DefaultImpls.areContentsTheSame(this, c2Model, c2Model2);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
        String aid;
        String aid2;
        boolean z;
        String aid3;
        Aweme aweme;
        String aid4;
        Aweme aweme2;
        if (!(c2Model instanceof NearbyC2CardData)) {
            CrashlyticsWrapper.log(4, "NearbyC2Feed", "areItemsTheSame: oldItem cast error");
            return false;
        }
        if (!(c2Model2 instanceof NearbyC2CardData)) {
            CrashlyticsWrapper.log(4, "NearbyC2Feed", "areItemsTheSame: newItem cast error");
            return false;
        }
        NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) c2Model;
        String aid5 = null;
        if (C984760bcl.LIZIZ(nearbyC2CardData)) {
            NearbyC2CardData nearbyC2CardData2 = (NearbyC2CardData) c2Model2;
            if (C984760bcl.LIZIZ(nearbyC2CardData2)) {
                Aweme aweme3 = nearbyC2CardData.aweme;
                if (aweme3 != null) {
                    aid4 = aweme3.getAid();
                } else {
                    aid4 = null;
                }
                Aweme aweme4 = nearbyC2CardData2.aweme;
                if (aweme4 != null) {
                    aid5 = aweme4.getAid();
                }
                if (!Intrinsics.areEqual(aid4, aid5) || (aweme2 = nearbyC2CardData.aweme) == null || aweme2.getAid() == null) {
                    return false;
                }
                return true;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("areItemsTheSame ");
        sb.append(getPositionInModule$default(nearbyC2CardData, null, 1, null));
        sb.append(": ");
        Aweme aweme5 = nearbyC2CardData.aweme;
        if (aweme5 != null) {
            aid = aweme5.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" : ");
        NearbyC2CardData nearbyC2CardData3 = (NearbyC2CardData) c2Model2;
        Aweme aweme6 = nearbyC2CardData3.aweme;
        if (aweme6 != null) {
            aid2 = aweme6.getAid();
        } else {
            aid2 = null;
        }
        sb.append(aid2);
        sb.append(" : ");
        if (nearbyC2CardData.isCache == nearbyC2CardData3.isCache) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        CrashlyticsWrapper.log(4, "NearbyC2Feed", StringBuilderCache.release(sb));
        Aweme aweme7 = nearbyC2CardData.aweme;
        if (aweme7 != null) {
            aid3 = aweme7.getAid();
        } else {
            aid3 = null;
        }
        Aweme aweme8 = nearbyC2CardData3.aweme;
        if (aweme8 != null) {
            aid5 = aweme8.getAid();
        }
        if (!Intrinsics.areEqual(aid3, aid5) || (aweme = nearbyC2CardData.aweme) == null || aweme.getAid() == null || nearbyC2CardData.isCache != nearbyC2CardData3.isCache || nearbyC2CardData3.isChanged) {
            return false;
        }
        return true;
    }

    public static /* synthetic */ int getPositionInModule$default(NearbyC2CardData nearbyC2CardData, NearbyPageType nearbyPageType, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                nearbyPageType = null;
            }
            return nearbyC2CardData.getPositionInModule(nearbyPageType);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPositionInModule");
    }
}
