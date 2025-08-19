package com.ss.android.ugc.aweme.ml.video.channel.model;

import X.C09CC;
import X.C13KQ;
import X.C13KR;
import X.C1686700tsv;
import X.C1686710tsw;
import X.C1686720tsx;
import X.C1686760tt1;
import X.C1BCM;
import X.C2372809Bj;
import X.C2384211IEu;
import X.C2384221IEv;
import X.C2384231IEw;
import X.InterfaceC1366030lXi;
import X.InterfaceC1399020mOv;
import X.InterfaceC1666690tMe;
import X.InterfaceC1683600tnv;
import X.InterfaceC1684060tof;
import X.InterfaceC2178708Ys;
import X.InterfaceC2178808Yt;
import X.InterfaceC942300aWH;
import X.InterfaceC945440abL;
import android.graphics.drawable.Drawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.IDanDataProvider;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MLChannelPlayableCardModel implements C2Model, QModel, C13KR, InterfaceC945440abL, C09CC, IDanDataProvider, InterfaceC2178808Yt, C13KQ, InterfaceC942300aWH {
    public final Aweme a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public Boolean f;
    public Boolean g;
    public final Aweme h;
    public final String i;
    public final C1686760tt1 j;

    @Override // X.C13KR
    public final UrlModel LIZ() {
        return null;
    }

    public final Object[] LJIILJJIL() {
        return new Object[]{this.a, Boolean.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d), Integer.valueOf(this.e)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MLChannelPlayableCardModel) {
            return CheckNpe.checkEqual(((MLChannelPlayableCardModel) obj).LJIILJJIL(), LJIILJJIL());
        }
        return false;
    }

    @Override // X.C09CC
    public final InterfaceC1399020mOv getSeekbarPlayerModel() {
        return null;
    }

    public final int hashCode() {
        return Objects.hash(LJIILJJIL());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MLChannelPlayableCardModel:%s,%s,%s,%s,%s", LJIILJJIL());
    }

    @Override // com.ss.android.ugc.aweme.feed.model.IDanDataProvider
    public final String LIZIZ() {
        return this.i;
    }

    @Override // X.InterfaceC2178808Yt
    public final InterfaceC2178708Ys LIZLLL() {
        return this.j;
    }

    @Override // X.C13KQ
    public final Aweme LJFF() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.IDanDataProvider
    public final Aweme LJII() {
        return this.h;
    }

    @Override // X.InterfaceC942300aWH
    public final Aweme getAweme() {
        return this.a;
    }

    @Override // X.InterfaceC1686310tsI
    public final C2372809Bj getAwemeInfo() {
        return new C2372809Bj(this.a);
    }

    @Override // X.C0Y56
    public final InterfaceC1684060tof getPlayModel() {
        return new InterfaceC1683600tnv() { // from class: X.0tsC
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
            public final Pair<Float, Float> getContainerSize() {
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
                return this.LIZ.a;
            }

            @Override // X.InterfaceC1684060tof
            public final String id() {
                return C1683610tnw.LIZLLL(this);
            }

            @Override // X.InterfaceC1684060tof
            public final UrlModel LJII() {
                ChanFeedVideoStruct chanFeedVideoStruct = this.LIZ.a.chanFeedVideo;
                if (chanFeedVideoStruct != null) {
                    return chanFeedVideoStruct.bigCardUrl;
                }
                return null;
            }
        };
    }

    @Override // X.C09CC
    public final OISeekbarModel getSeekbarModel() {
        return new InterfaceC1366030lXi() { // from class: X.1IEc
            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final boolean LJI() {
                return true;
            }

            @Override // X.InterfaceC1366030lXi, com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final Pair<Integer, Integer> LIZ() {
                return C1IEU.LJII(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final long LIZIZ() {
                return C1IEU.LJFF(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final long LIZLLL() {
                return C1IEU.LJ(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final List<EpisodeHighlight> LJ() {
                return C1IEU.LIZLLL(this);
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final boolean LJFF() {
                return C1IEU.LJI(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final Aweme LJII() {
                return this.LIZ.a;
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

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final C2327008xN LIZJ() {
                Map<String, String> mapLJFF = MLVideoCommonMobExtentionsKt.LJFF(this.LIZ.a, "homepage_mediumvideo");
                C2327008xN c2327008xN = new C2327008xN();
                MLChannelPlayableCardModel mLChannelPlayableCardModel = this.LIZ;
                C2326908xM c2326908xM = new C2326908xM();
                c2326908xM.LIZ = "click_progress_bar";
                Pair[] pairArr = new Pair[11];
                pairArr[0] = TuplesKt.to("enter_from", "homepage_mediumvideo");
                String aid = mLChannelPlayableCardModel.a.getAid();
                Object obj = "";
                if (aid == null) {
                    aid = "";
                }
                pairArr[1] = TuplesKt.to("group_id", aid);
                pairArr[2] = TuplesKt.to("is_clear", "0");
                pairArr[3] = TuplesKt.to("is_landscape_status", "0");
                pairArr[4] = TuplesKt.to("aweme_type", String.valueOf(mLChannelPlayableCardModel.a.getAwemeType()));
                pairArr[5] = TuplesKt.to("is_medium_video_page", ProfileManager.VERSION);
                LinkedHashMap linkedHashMap = (LinkedHashMap) mapLJFF;
                Object obj2 = linkedHashMap.get("data_type");
                if (obj2 == null) {
                    obj2 = "";
                }
                pairArr[6] = TuplesKt.to("data_type", obj2);
                Object obj3 = linkedHashMap.get("id");
                if (obj3 == null) {
                    obj3 = "";
                }
                pairArr[7] = TuplesKt.to("id", obj3);
                Object obj4 = linkedHashMap.get("recommend_type");
                if (obj4 == null) {
                    obj4 = "";
                }
                pairArr[8] = TuplesKt.to("recommend_type", obj4);
                Object obj5 = linkedHashMap.get("item_duration");
                if (obj5 == null) {
                    obj5 = "";
                }
                pairArr[9] = TuplesKt.to("item_duration", obj5);
                Object obj6 = linkedHashMap.get("card_type");
                if (obj6 != null) {
                    obj = obj6;
                }
                pairArr[10] = TuplesKt.to("card_type", obj);
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                Boolean bool = mLChannelPlayableCardModel.g;
                if (bool != null) {
                    bool.booleanValue();
                    if (Intrinsics.areEqual(mLChannelPlayableCardModel.g, Boolean.TRUE)) {
                        mapMutableMapOf.put("small_window_enter_method", "auto_switch_to_page");
                    } else {
                        mapMutableMapOf.put("small_window_enter_method", "switch_to_page");
                    }
                }
                if (C2384211IEu.LIZIZ.LJIJI()) {
                    Object otherParam = mLChannelPlayableCardModel.a.getOtherParam("pad_card_type");
                    if (otherParam == null) {
                        otherParam = "unknown";
                    }
                    mapMutableMapOf.put("card_type", otherParam);
                }
                c2326908xM.LIZIZ = mapMutableMapOf;
                c2327008xN.LIZ = c2326908xM;
                return c2327008xN;
            }
        };
    }

    @Override // X.C13KP
    public final String LJ() {
        String aid;
        Aweme aweme = this.a;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    @Override // X.C13KR
    public final UrlModel LJIILIIL() {
        ChanFeedVideoStruct chanFeedVideoStruct = this.a.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            return chanFeedVideoStruct.bigCardUrl;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final C2FeedPayloads changePayload(C2Model customUIState) {
        Intrinsics.checkNotNullParameter(customUIState, "customUIState");
        if (customUIState instanceof MLChannelPlayableCardModel) {
            C2384221IEv c2384221IEvLIZ = C2384231IEw.LIZ(this, customUIState);
            c2384221IEvLIZ.LIZ(new C1686720tsx[]{C1686710tsw.LIZ}, AFLambdaS391S0000000_33.get$arr$(BuildConfig.VERSION_CODE));
            c2384221IEvLIZ.LIZ(new C1686720tsx[]{C1686700tsv.LIZ}, AFLambdaS391S0000000_33.get$arr$(191));
            return c2384221IEvLIZ.LIZJ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
        boolean z;
        if ((c2Model instanceof MLChannelPlayableCardModel) && (c2Model2 instanceof MLChannelPlayableCardModel)) {
            if (C2384211IEu.LIZIZ.LJIIIZ() && ((MLChannelPlayableCardModel) c2Model).d != ((MLChannelPlayableCardModel) c2Model2).d) {
                z = false;
            } else {
                z = true;
            }
            MLChannelPlayableCardModel mLChannelPlayableCardModel = (MLChannelPlayableCardModel) c2Model;
            MLChannelPlayableCardModel mLChannelPlayableCardModel2 = (MLChannelPlayableCardModel) c2Model2;
            if (mLChannelPlayableCardModel.b != mLChannelPlayableCardModel2.b || mLChannelPlayableCardModel.e != mLChannelPlayableCardModel2.e || !z) {
                return false;
            }
            return true;
        }
        return C2Model.DefaultImpls.areContentsTheSame(this, c2Model, c2Model2);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
        String aid;
        Aweme aweme;
        if (!(c2Model instanceof MLChannelPlayableCardModel) || !(c2Model2 instanceof MLChannelPlayableCardModel)) {
            return false;
        }
        MLChannelPlayableCardModel mLChannelPlayableCardModel = (MLChannelPlayableCardModel) c2Model;
        Aweme aweme2 = mLChannelPlayableCardModel.a;
        String aid2 = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        Aweme aweme3 = ((MLChannelPlayableCardModel) c2Model2).a;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        }
        if (!Intrinsics.areEqual(aid, aid2) || (aweme = mLChannelPlayableCardModel.a) == null || aweme.getAid() == null) {
            return false;
        }
        return true;
    }

    public /* synthetic */ MLChannelPlayableCardModel(Aweme aweme, boolean z, boolean z2) {
        this(aweme, z, z2, false, 0);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0tt1] */
    public MLChannelPlayableCardModel(Aweme aweme, boolean z, boolean z2, boolean z3, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = aweme;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = i;
        C1BCM.LJIJJLI(aweme, true);
        this.h = aweme;
        this.i = "ml_video_channel";
        this.j = new InterfaceC1666690tMe() { // from class: X.0tt1
            @Override // X.InterfaceC2178708Ys
            public final String getEnterFrom() {
                return "homepage_mediumvideo";
            }

            @Override // X.InterfaceC2178708Ys
            public final int getPageType() {
                return 0;
            }

            @Override // X.InterfaceC2178708Ys
            public final Aweme getAweme() {
                return this.LIZ.a;
            }
        };
    }

    public static MLChannelPlayableCardModel LJIIJ(MLChannelPlayableCardModel mLChannelPlayableCardModel, Aweme aweme, boolean z, boolean z2, int i, int i2) {
        boolean z3;
        int i3 = i;
        boolean z4 = z2;
        boolean z5 = z;
        Aweme aweme2 = aweme;
        if ((i2 & 1) != 0) {
            aweme2 = mLChannelPlayableCardModel.a;
        }
        if ((i2 & 2) != 0) {
            z5 = mLChannelPlayableCardModel.b;
        }
        if ((i2 & 4) != 0) {
            z3 = mLChannelPlayableCardModel.c;
        } else {
            z3 = false;
        }
        if ((i2 & 8) != 0) {
            z4 = mLChannelPlayableCardModel.d;
        }
        if ((i2 & 16) != 0) {
            i3 = mLChannelPlayableCardModel.e;
        }
        mLChannelPlayableCardModel.getClass();
        Intrinsics.checkNotNullParameter(aweme2, "aweme");
        return new MLChannelPlayableCardModel(aweme2, z5, z3, z4, i3);
    }
}
