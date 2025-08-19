package com.ss.android.ugc.aweme.profile.panda.network;

import X.C0GB3;
import X.C2262481DaF;
import X.C411420Fxx;
import X.C411430Fxy;
import X.C415210G9s;
import X.C415500GAv;
import X.C415510GAw;
import X.C415520GAx;
import X.C415530GAy;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.profile.panda.network.response.OrderCenterSubtitleResponse;
import com.ss.android.ugc.aweme.profile.panda.network.response.OrderGuideResponse;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import com.ss.android.ugc.aweme.profile.tab.api.data.WeakPostAwemeList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class PandaNetApi {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PandaNetApi[] $VALUES;
    public static final PandaNetApi CollectVideoTab;
    public static final PandaNetApi FireFoxFavTab;
    public static final PandaNetApi FirefoxMentionTab;
    public static final PandaNetApi MyUser;
    public static final PandaNetApi OrderCenter;
    public static final PandaNetApi OrderCenterSubtitle;
    public static final PandaNetApi OtherUser;
    public static final PandaNetApi PrivateCombineProfile;
    public static final PandaNetApi RecordEnterProfile;
    public static final PandaNetApi WeakPost;
    public final Function2<C411430Fxy, IPandaNetUrl, Object> block;
    public final Class<? extends C411430Fxy> reqClazz;
    public final Class<?> resClazz;

    public static EnumEntries<PandaNetApi> getEntries() {
        return $ENTRIES;
    }

    public final Function2<C411430Fxy, IPandaNetUrl, Object> getBlock() {
        return this.block;
    }

    public final Class<? extends C411430Fxy> getReqClazz() {
        return this.reqClazz;
    }

    public final Class<?> getResClazz() {
        return this.resClazz;
    }

    public static PandaNetApi[] values() {
        return (PandaNetApi[]) $VALUES.clone();
    }

    static {
        AFLambdaS422S0000000_9 aFLambdaS422S0000000_9 = AFLambdaS422S0000000_9.get$arr$(23);
        Intrinsics.checkNotNull(aFLambdaS422S0000000_9, "null cannot be cast to non-null type kotlin.Function2<com.ss.android.ugc.aweme.profile.panda.network.BasePandaNetReqParam, com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl, com.ss.android.ugc.aweme.profile.presenter.UserResponse>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aFLambdaS422S0000000_9, 2);
        PandaNetApi pandaNetApi = new PandaNetApi("MyUser", 0, C415520GAx.class, UserResponse.class, aFLambdaS422S0000000_9);
        MyUser = pandaNetApi;
        AFLambdaS422S0000000_9 aFLambdaS422S0000000_92 = AFLambdaS422S0000000_9.get$arr$(24);
        Intrinsics.checkNotNull(aFLambdaS422S0000000_92, "null cannot be cast to non-null type kotlin.Function2<com.ss.android.ugc.aweme.profile.panda.network.BasePandaNetReqParam, com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl, com.ss.android.ugc.aweme.profile.presenter.UserResponse>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aFLambdaS422S0000000_92, 2);
        PandaNetApi pandaNetApi2 = new PandaNetApi("OtherUser", 1, C415510GAw.class, UserResponse.class, aFLambdaS422S0000000_92);
        OtherUser = pandaNetApi2;
        AFLambdaS422S0000000_9 aFLambdaS422S0000000_93 = AFLambdaS422S0000000_9.get$arr$(25);
        Intrinsics.checkNotNull(aFLambdaS422S0000000_93, "null cannot be cast to non-null type kotlin.Function2<com.ss.android.ugc.aweme.profile.panda.network.BasePandaNetReqParam, com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl, com.ss.android.ugc.aweme.feed.model.FeedItemList>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aFLambdaS422S0000000_93, 2);
        PandaNetApi pandaNetApi3 = new PandaNetApi("FireFoxFavTab", 2, C2262481DaF.class, FeedItemList.class, aFLambdaS422S0000000_93);
        FireFoxFavTab = pandaNetApi3;
        AFLambdaS422S0000000_9 aFLambdaS422S0000000_94 = AFLambdaS422S0000000_9.get$arr$(26);
        Intrinsics.checkNotNull(aFLambdaS422S0000000_94, "null cannot be cast to non-null type kotlin.Function2<com.ss.android.ugc.aweme.profile.panda.network.BasePandaNetReqParam, com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl, com.ss.android.ugc.aweme.feed.model.FeedItemList>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aFLambdaS422S0000000_94, 2);
        PandaNetApi pandaNetApi4 = new PandaNetApi("CollectVideoTab", 3, C415500GAv.class, FeedItemList.class, aFLambdaS422S0000000_94);
        CollectVideoTab = pandaNetApi4;
        AFLambdaS422S0000000_9 aFLambdaS422S0000000_95 = AFLambdaS422S0000000_9.get$arr$(27);
        Intrinsics.checkNotNull(aFLambdaS422S0000000_95, "null cannot be cast to non-null type kotlin.Function2<com.ss.android.ugc.aweme.profile.panda.network.BasePandaNetReqParam, com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl, com.ss.android.ugc.aweme.feed.model.FeedItemList>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aFLambdaS422S0000000_95, 2);
        PandaNetApi pandaNetApi5 = new PandaNetApi("FirefoxMentionTab", 4, C2262481DaF.class, FeedItemList.class, aFLambdaS422S0000000_95);
        FirefoxMentionTab = pandaNetApi5;
        AFLambdaS422S0000000_9 aFLambdaS422S0000000_96 = AFLambdaS422S0000000_9.get$arr$(28);
        Intrinsics.checkNotNull(aFLambdaS422S0000000_96, "null cannot be cast to non-null type kotlin.Function2<com.ss.android.ugc.aweme.profile.panda.network.BasePandaNetReqParam, com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl, com.ss.android.ugc.aweme.base.api.BaseResponse>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aFLambdaS422S0000000_96, 2);
        PandaNetApi pandaNetApi6 = new PandaNetApi("RecordEnterProfile", 5, C415210G9s.class, BaseResponse.class, aFLambdaS422S0000000_96);
        RecordEnterProfile = pandaNetApi6;
        AFLambdaS422S0000000_9 aFLambdaS422S0000000_97 = AFLambdaS422S0000000_9.get$arr$(29);
        Intrinsics.checkNotNull(aFLambdaS422S0000000_97, "null cannot be cast to non-null type kotlin.Function2<com.ss.android.ugc.aweme.profile.panda.network.BasePandaNetReqParam, com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl, com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aFLambdaS422S0000000_97, 2);
        PandaNetApi pandaNetApi7 = new PandaNetApi("PrivateCombineProfile", 6, C415530GAy.class, CombineMixListResponse.class, aFLambdaS422S0000000_97);
        PrivateCombineProfile = pandaNetApi7;
        AFLambdaS422S0000000_9 aFLambdaS422S0000000_98 = AFLambdaS422S0000000_9.get$arr$(30);
        Intrinsics.checkNotNull(aFLambdaS422S0000000_98, "null cannot be cast to non-null type kotlin.Function2<com.ss.android.ugc.aweme.profile.panda.network.BasePandaNetReqParam, com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl, com.ss.android.ugc.aweme.profile.panda.network.response.OrderGuideResponse>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aFLambdaS422S0000000_98, 2);
        PandaNetApi pandaNetApi8 = new PandaNetApi("OrderCenter", 7, C0GB3.class, OrderGuideResponse.class, aFLambdaS422S0000000_98);
        OrderCenter = pandaNetApi8;
        PandaNetApi pandaNetApi9 = new PandaNetApi("OrderCenterSubtitle", 8, C411430Fxy.class, OrderCenterSubtitleResponse.class, AFLambdaS422S0000000_9.get$arr$(31));
        OrderCenterSubtitle = pandaNetApi9;
        AFLambdaS422S0000000_9 aFLambdaS422S0000000_99 = AFLambdaS422S0000000_9.get$arr$(22);
        Intrinsics.checkNotNull(aFLambdaS422S0000000_99, "null cannot be cast to non-null type kotlin.Function2<com.ss.android.ugc.aweme.profile.panda.network.BasePandaNetReqParam, com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl, com.ss.android.ugc.aweme.profile.tab.api.data.WeakPostAwemeList>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aFLambdaS422S0000000_99, 2);
        PandaNetApi pandaNetApi10 = new PandaNetApi("WeakPost", 9, C411420Fxx.class, WeakPostAwemeList.class, aFLambdaS422S0000000_99);
        WeakPost = pandaNetApi10;
        PandaNetApi[] pandaNetApiArr = {pandaNetApi, pandaNetApi2, pandaNetApi3, pandaNetApi4, pandaNetApi5, pandaNetApi6, pandaNetApi7, pandaNetApi8, pandaNetApi9, pandaNetApi10};
        $VALUES = pandaNetApiArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pandaNetApiArr);
    }

    public static PandaNetApi valueOf(String str) {
        return (PandaNetApi) Enum.valueOf(PandaNetApi.class, str);
    }

    public PandaNetApi(String str, int i, Class cls, Class cls2, Function2 function2) {
        this.reqClazz = cls;
        this.resClazz = cls2;
        this.block = function2;
    }
}
