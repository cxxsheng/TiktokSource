package com.ss.android.ugc.aweme.longervideo.landscape.model;

import X.C0Y56;
import X.C0YX2;
import X.C2315108vS;
import X.C2372609Bh;
import X.C2372809Bj;
import X.InterfaceC1366030lXi;
import X.InterfaceC1399020mOv;
import X.InterfaceC1683600tnv;
import X.InterfaceC1684060tof;
import X.InterfaceC1686320tsJ;
import android.graphics.drawable.Drawable;
import com.bytedance.lighten.core.BlurOptions;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.model.LandscapeEnterParams;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeFeedItem implements QModel, C0YX2, C0Y56, InterfaceC1686320tsJ, C2Model {
    public static final C2372609Bh Companion = new Object() { // from class: X.09Bh
    };
    public static final int TYPE_XIGUA = 2;

    @SerializedName("aweme")
    public Aweme aweme;
    public CoCreatorStruct coCreatorModel;
    public String compilationPlayMethod;
    public String compilationPlayScene;
    public Pair<Float, Float> containerSize;
    public LandscapeEnterParams enterParams;
    public String feedAuthorId;
    public String feedGroupId;
    public boolean fromCache;
    public boolean isAutoPlay;
    public boolean isFirst;
    public boolean isFirstEnter;
    public boolean isFirstVideoReported;
    public boolean isMuteOnFeed;
    public boolean isRelatedVideo;
    public boolean needDelete;
    public boolean pausePlayOnFeed;
    public boolean pausePlayOnLandscape;
    public LandscapeFeedItem preRelatedItem;
    public boolean startPlay;

    @SerializedName("type")
    public int type = 1;
    public String fromPage = "";
    public String ancestorPage = "";
    public String playletSchemaTransferParams = "";
    public String id = "";
    public String sourceId = "";
    public String awemeDesc = "";

    @Deprecated(message = "")
    public static /* synthetic */ void getType$annotations() {
    }

    @Override // X.C09CC
    public InterfaceC1399020mOv getSeekbarPlayerModel() {
        return null;
    }

    public final String getAncestorPage() {
        return this.ancestorPage;
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final CoCreatorStruct getCoCreatorModel() {
        return this.coCreatorModel;
    }

    public final String getCompilationPlayMethod() {
        return this.compilationPlayMethod;
    }

    public final String getCompilationPlayScene() {
        return this.compilationPlayScene;
    }

    public final Pair<Float, Float> getContainerSize() {
        return this.containerSize;
    }

    public final LandscapeEnterParams getEnterParams() {
        return this.enterParams;
    }

    @Override // X.C0YX2
    public String getEventType() {
        return this.fromPage;
    }

    public final String getFeedAuthorId() {
        return this.feedAuthorId;
    }

    public final String getFeedGroupId() {
        return this.feedGroupId;
    }

    public final boolean getFromCache() {
        return this.fromCache;
    }

    public final String getFromPage() {
        return this.fromPage;
    }

    @Override // X.C0YX2
    public Aweme getLandscapeAweme() {
        return this.aweme;
    }

    public final boolean getNeedDelete() {
        return this.needDelete;
    }

    public final boolean getPausePlayOnFeed() {
        return this.pausePlayOnFeed;
    }

    public final boolean getPausePlayOnLandscape() {
        return this.pausePlayOnLandscape;
    }

    public final String getPlayletSchemaTransferParams() {
        return this.playletSchemaTransferParams;
    }

    public final LandscapeFeedItem getPreRelatedItem() {
        return this.preRelatedItem;
    }

    public final boolean getStartPlay() {
        return this.startPlay;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean isAutoPlay() {
        return this.isAutoPlay;
    }

    public final boolean isFirst() {
        return this.isFirst;
    }

    public final boolean isFirstEnter() {
        return this.isFirstEnter;
    }

    public final boolean isFirstVideoReported() {
        return this.isFirstVideoReported;
    }

    public final boolean isMuteOnFeed() {
        return this.isMuteOnFeed;
    }

    public final boolean isRelatedVideo() {
        return this.isRelatedVideo;
    }

    @Override // X.InterfaceC1686310tsI
    public C2372809Bj getAwemeInfo() {
        return new C2372809Bj(this.aweme);
    }

    @Override // X.C0Y56
    public InterfaceC1684060tof getPlayModel() {
        return new InterfaceC1683600tnv() { // from class: X.0to3
            @Override // X.InterfaceC1684060tof
            public final RenderType LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final Drawable LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final Drawable LJ() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final BlurOptions LJI() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final C1683440tnf LIZ() {
                return C1683610tnw.LJ(this);
            }

            @Override // X.InterfaceC1684060tof
            public final Float LIZJ() {
                return C1683610tnw.LIZ(this);
            }

            @Override // X.InterfaceC1684060tof
            public final FakeHorizontalStruct LJFF() {
                return C1683610tnw.LIZJ(this);
            }

            @Override // X.InterfaceC1683600tnv
            public final Aweme getAweme() {
                return this.LIZ.getAweme();
            }

            @Override // X.InterfaceC1684060tof
            public final Pair<Float, Float> getContainerSize() {
                return this.LIZ.getContainerSize();
            }

            @Override // X.InterfaceC1684060tof
            public final String id() {
                return C1683610tnw.LIZLLL(this);
            }

            @Override // X.InterfaceC1684060tof
            public final UrlModel LJII() {
                if (!C2305308ts.LIZ(this.LIZ.getAweme()) && C1692800u2l.LIZJ(this.LIZ.getAweme())) {
                    return C1683610tnw.LIZIZ(this);
                }
                if (this.LIZ.isFirstEnter()) {
                    return null;
                }
                return C1683610tnw.LIZIZ(this);
            }
        };
    }

    public final boolean isFakeLandscape() {
        return LongerVideoSizeUtils.LIZ(this.aweme);
    }

    public final String getId() {
        String aid;
        Aweme aweme = this.aweme;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            this.id = aid;
        }
        return this.id;
    }

    @Override // X.C09CC
    public InterfaceC1366030lXi getSeekbarModel() {
        return new InterfaceC1366030lXi() { // from class: X.1IEa
            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final C2327008xN LIZJ() {
                return null;
            }

            @Override // X.InterfaceC1366030lXi, com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final Pair<Integer, Integer> LIZ() {
                return C1IEU.LJII(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final long LIZLLL() {
                return C1IEU.LJ(this);
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final boolean LJFF() {
                return C1IEU.LJI(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final Aweme LJII() {
                return this.LIZ.getAweme();
            }

            @Override // X.InterfaceC1366030lXi
            public final List<ChapterInfo> LJIIIIZZ() {
                return C1IEU.LIZ(this);
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final long duration() {
                return C1IEU.LIZIZ(this);
            }

            @Override // X.InterfaceC1366030lXi, com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final String getSourceId() {
                return C1IEU.LIZJ(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final List<EpisodeHighlight> LJ() {
                if (this.LIZ.isRelatedVideo()) {
                    return null;
                }
                return C1IEU.LIZLLL(this);
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final boolean LJI() {
                return !LongerVideoSizeUtils.LIZ(this.LIZ.getAweme());
            }

            @Override // X.InterfaceC1366030lXi
            public final long LIZIZ() {
                int iLJJJ;
                Aweme aweme = this.LIZ.getAweme();
                boolean z = false;
                if (aweme != null && C1695730u7U.LJJIIZI(aweme)) {
                    z = true;
                }
                if (z) {
                    Aweme aweme2 = this.LIZ.getAweme();
                    if (aweme2 == null) {
                        return -1L;
                    }
                    iLJJJ = C1695730u7U.LJJIJL(aweme2);
                } else {
                    Aweme aweme3 = this.LIZ.getAweme();
                    if (aweme3 == null) {
                        return -1L;
                    }
                    iLJJJ = C1695730u7U.LJJJ(aweme3);
                }
                return iLJJJ;
            }
        };
    }

    public int hashCode() {
        Aweme aweme = this.aweme;
        if (aweme != null) {
            return aweme.hashCode();
        }
        return -1;
    }

    public final boolean isFromXiGua() {
        Aweme aweme = this.aweme;
        if (aweme != null) {
            return aweme.isAwemeFromXiGua();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public int modelType() {
        Aweme aweme = this.aweme;
        if (aweme == null || !aweme.isLive()) {
            return 0;
        }
        return 1;
    }

    public String toString() {
        String desc;
        Aweme aweme = this.aweme;
        if (aweme == null || (desc = aweme.getDesc()) == null) {
            return "";
        }
        return desc;
    }

    public final String getAwemeDesc() {
        String strLIZ;
        if (this.awemeDesc.length() == 0) {
            Aweme aweme = this.aweme;
            if (aweme == null || (strLIZ = C2315108vS.LIZ(aweme, true)) == null) {
                strLIZ = "";
            }
            this.awemeDesc = strLIZ;
        }
        return this.awemeDesc;
    }

    public final String getSourceId() {
        String aid;
        if (this.sourceId.length() == 0) {
            Aweme aweme = this.aweme;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            this.sourceId = aid;
        }
        return this.sourceId;
    }

    public final boolean isFromMediumChannelPage() {
        if (!Intrinsics.areEqual(this.fromPage, "homepage_mediumvideo") && !Intrinsics.areEqual(this.ancestorPage, "homepage_mediumvideo")) {
            return false;
        }
        return true;
    }

    public final void setAncestorPage(String str) {
        this.ancestorPage = str;
    }

    public final void setAutoPlay(boolean z) {
        this.isAutoPlay = z;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setCoCreatorModel(CoCreatorStruct coCreatorStruct) {
        this.coCreatorModel = coCreatorStruct;
    }

    public final void setCompilationPlayMethod(String str) {
        this.compilationPlayMethod = str;
    }

    public final void setCompilationPlayScene(String str) {
        this.compilationPlayScene = str;
    }

    public final void setContainerSize(Pair<Float, Float> pair) {
        this.containerSize = pair;
    }

    public final void setEnterParams(LandscapeEnterParams landscapeEnterParams) {
        this.enterParams = landscapeEnterParams;
    }

    public final void setFeedAuthorId(String str) {
        this.feedAuthorId = str;
    }

    public final void setFeedGroupId(String str) {
        this.feedGroupId = str;
    }

    public final void setFirst(boolean z) {
        this.isFirst = z;
    }

    public final void setFirstEnter(boolean z) {
        this.isFirstEnter = z;
    }

    public final void setFirstVideoReported(boolean z) {
        this.isFirstVideoReported = z;
    }

    public final void setFromCache(boolean z) {
        this.fromCache = z;
    }

    public final void setFromPage(String str) {
        this.fromPage = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setMuteOnFeed(boolean z) {
        this.isMuteOnFeed = z;
    }

    public final void setNeedDelete(boolean z) {
        this.needDelete = z;
    }

    public final void setPausePlayOnFeed(boolean z) {
        this.pausePlayOnFeed = z;
    }

    public final void setPausePlayOnLandscape(boolean z) {
        this.pausePlayOnLandscape = z;
    }

    public final void setPlayletSchemaTransferParams(String str) {
        this.playletSchemaTransferParams = str;
    }

    public final void setPreRelatedItem(LandscapeFeedItem landscapeFeedItem) {
        this.preRelatedItem = landscapeFeedItem;
    }

    public final void setRelatedVideo(boolean z) {
        this.isRelatedVideo = z;
    }

    public final void setStartPlay(boolean z) {
        this.startPlay = z;
    }

    public final void setType(int i) {
        this.type = i;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public C2FeedPayloads changePayload(C2Model c2Model) {
        return C2Model.DefaultImpls.changePayload(this, c2Model);
    }

    public final void setAwemeDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.awemeDesc = str;
    }

    public final void setSourceId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sourceId = str;
    }

    public boolean equals(Object obj) {
        String aid;
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof LandscapeFeedItem)) {
            return false;
        }
        Aweme aweme = this.aweme;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = ((LandscapeFeedItem) obj).aweme;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        if (aid != null && aid2 != null) {
            return Intrinsics.areEqual(aid, aid2);
        }
        return super.equals(obj);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
        return C2Model.DefaultImpls.areContentsTheSame(this, c2Model, c2Model2);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
        LandscapeFeedItem landscapeFeedItem;
        LandscapeFeedItem landscapeFeedItem2;
        String aid;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        String aid2 = null;
        if (c2Model instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) c2Model;
        } else {
            landscapeFeedItem = null;
        }
        if (c2Model2 instanceof LandscapeFeedItem) {
            landscapeFeedItem2 = (LandscapeFeedItem) c2Model2;
        } else {
            landscapeFeedItem2 = null;
        }
        if (landscapeFeedItem != null && (aweme3 = landscapeFeedItem.aweme) != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        if (landscapeFeedItem2 != null && (aweme2 = landscapeFeedItem2.aweme) != null) {
            aid2 = aweme2.getAid();
        }
        if (Intrinsics.areEqual(aid, aid2) && landscapeFeedItem != null && (aweme = landscapeFeedItem.aweme) != null && aweme.getAid() != null) {
            return true;
        }
        return false;
    }
}
