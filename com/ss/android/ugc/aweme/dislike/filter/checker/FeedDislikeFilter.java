package com.ss.android.ugc.aweme.dislike.filter.checker;

import X.C3135013i;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.MatchedPGCSoundInfo;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.ugc.aweme.VideoTagStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class FeedDislikeFilter extends ICommonFeedFilter<Aweme> {
    public static final FeedDislikeFilter LIZJ = new FeedDislikeFilter();

    @Override // X.InterfaceC8391039m
    public final String name() {
        return "dislike";
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.checker.ICommonFeedFilter
    public final boolean LIZJ() {
        Map<String, List<String>> map = C3135013i.LIZ;
        return !C3135013i.LIZIZ.isEmpty();
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.checker.ICommonFeedFilter
    public final Aweme LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return aweme;
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.checker.ICommonFeedFilter
    public final String LJII(Aweme aweme) {
        Aweme t2 = aweme;
        Intrinsics.checkNotNullParameter(t2, "t");
        return t2.getAid();
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.checker.ICommonFeedFilter
    public final List<String> LJ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Map<String, List<String>> map = C3135013i.LIZ;
        return C3135013i.LIZIZ.get(scene);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.ss.android.ugc.aweme.dislike.filter.checker.ICommonFeedFilter
    public final Function1<Aweme, Set<String>> LIZLLL(String filterType) {
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        int iHashCode = filterType.hashCode();
        if (iHashCode != -1406328437) {
            if (iHashCode != 104263205) {
                if (iHashCode != 1402633315) {
                    switch (iHashCode) {
                        case -169865870:
                            if (!filterType.equals("tag_new_level_1")) {
                                return null;
                            }
                            return (FeedDislikeFilter$getFilterAction$7) new Function1<Aweme, Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.dislike.filter.checker.FeedDislikeFilter$getFilterAction$7
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Set<? extends String> invoke(Aweme aweme) {
                                    JSONObject jSONObjectOptJSONObject;
                                    Long lValueOf;
                                    Aweme aweme2 = aweme;
                                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                                    JSONObject videoTagsV2Json = aweme2.getVideoTagsV2Json();
                                    if (videoTagsV2Json != null && (jSONObjectOptJSONObject = videoTagsV2Json.optJSONObject("level1")) != null && (lValueOf = Long.valueOf(jSONObjectOptJSONObject.optLong("tag_id"))) != null) {
                                        return SetsKt__SetsJVMKt.setOf(lValueOf.toString());
                                    }
                                    return SetsKt__SetsKt.emptySet();
                                }
                            };
                        case -169865869:
                            if (!filterType.equals("tag_new_level_2")) {
                                return null;
                            }
                            return (FeedDislikeFilter$getFilterAction$8) new Function1<Aweme, Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.dislike.filter.checker.FeedDislikeFilter$getFilterAction$8
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Set<? extends String> invoke(Aweme aweme) {
                                    JSONObject jSONObjectOptJSONObject;
                                    Long lValueOf;
                                    Aweme aweme2 = aweme;
                                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                                    JSONObject videoTagsV2Json = aweme2.getVideoTagsV2Json();
                                    if (videoTagsV2Json != null && (jSONObjectOptJSONObject = videoTagsV2Json.optJSONObject("level2")) != null && (lValueOf = Long.valueOf(jSONObjectOptJSONObject.optLong("tag_id"))) != null) {
                                        return SetsKt__SetsJVMKt.setOf(lValueOf.toString());
                                    }
                                    return SetsKt__SetsKt.emptySet();
                                }
                            };
                        case -169865868:
                            if (!filterType.equals("tag_new_level_3")) {
                                return null;
                            }
                            return (FeedDislikeFilter$getFilterAction$9) new Function1<Aweme, Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.dislike.filter.checker.FeedDislikeFilter$getFilterAction$9
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Set<? extends String> invoke(Aweme aweme) {
                                    JSONObject jSONObjectOptJSONObject;
                                    Long lValueOf;
                                    Aweme aweme2 = aweme;
                                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                                    JSONObject videoTagsV2Json = aweme2.getVideoTagsV2Json();
                                    if (videoTagsV2Json != null && (jSONObjectOptJSONObject = videoTagsV2Json.optJSONObject("level3")) != null && (lValueOf = Long.valueOf(jSONObjectOptJSONObject.optLong("tag_id"))) != null) {
                                        return SetsKt__SetsJVMKt.setOf(lValueOf.toString());
                                    }
                                    return SetsKt__SetsKt.emptySet();
                                }
                            };
                        case -169865867:
                            if (!filterType.equals("tag_new_level_4")) {
                                return null;
                            }
                            return (FeedDislikeFilter$getFilterAction$10) new Function1<Aweme, Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.dislike.filter.checker.FeedDislikeFilter$getFilterAction$10
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Set<? extends String> invoke(Aweme aweme) {
                                    JSONObject jSONObjectOptJSONObject;
                                    Long lValueOf;
                                    Aweme aweme2 = aweme;
                                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                                    JSONObject videoTagsV2Json = aweme2.getVideoTagsV2Json();
                                    if (videoTagsV2Json != null && (jSONObjectOptJSONObject = videoTagsV2Json.optJSONObject("level4")) != null && (lValueOf = Long.valueOf(jSONObjectOptJSONObject.optLong("tag_id"))) != null) {
                                        return SetsKt__SetsJVMKt.setOf(lValueOf.toString());
                                    }
                                    return SetsKt__SetsKt.emptySet();
                                }
                            };
                        default:
                            switch (iHashCode) {
                                case 1068892817:
                                    if (!filterType.equals("tag_level_1")) {
                                        return null;
                                    }
                                    return (FeedDislikeFilter$getFilterAction$4) new Function1<Aweme, Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.dislike.filter.checker.FeedDislikeFilter$getFilterAction$4
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Set<? extends String> invoke(Aweme aweme) {
                                            Object next;
                                            Long lValueOf;
                                            Aweme aweme2 = aweme;
                                            Intrinsics.checkNotNullParameter(aweme2, "aweme");
                                            List<VideoTagStruct> list = aweme2.videoTag;
                                            if (list != null) {
                                                Iterator<T> it = list.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        next = it.next();
                                                        if (((VideoTagStruct) next).level == 1) {
                                                            break;
                                                        }
                                                    } else {
                                                        next = null;
                                                        break;
                                                    }
                                                }
                                                VideoTagStruct videoTagStruct = (VideoTagStruct) next;
                                                if (videoTagStruct != null && (lValueOf = Long.valueOf(videoTagStruct.tagId)) != null && lValueOf.longValue() > 0) {
                                                    return SetsKt__SetsJVMKt.setOf(lValueOf.toString());
                                                }
                                            }
                                            return SetsKt__SetsKt.emptySet();
                                        }
                                    };
                                case 1068892818:
                                    if (!filterType.equals("tag_level_2")) {
                                        return null;
                                    }
                                    return (FeedDislikeFilter$getFilterAction$5) new Function1<Aweme, Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.dislike.filter.checker.FeedDislikeFilter$getFilterAction$5
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Set<? extends String> invoke(Aweme aweme) {
                                            Object next;
                                            Long lValueOf;
                                            Aweme aweme2 = aweme;
                                            Intrinsics.checkNotNullParameter(aweme2, "aweme");
                                            List<VideoTagStruct> list = aweme2.videoTag;
                                            if (list != null) {
                                                Iterator<T> it = list.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        next = it.next();
                                                        if (((VideoTagStruct) next).level == 2) {
                                                            break;
                                                        }
                                                    } else {
                                                        next = null;
                                                        break;
                                                    }
                                                }
                                                VideoTagStruct videoTagStruct = (VideoTagStruct) next;
                                                if (videoTagStruct != null && (lValueOf = Long.valueOf(videoTagStruct.tagId)) != null && lValueOf.longValue() > 0) {
                                                    return SetsKt__SetsJVMKt.setOf(lValueOf.toString());
                                                }
                                            }
                                            return SetsKt__SetsKt.emptySet();
                                        }
                                    };
                                case 1068892819:
                                    if (!filterType.equals("tag_level_3")) {
                                        return null;
                                    }
                                    return (FeedDislikeFilter$getFilterAction$6) new Function1<Aweme, Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.dislike.filter.checker.FeedDislikeFilter$getFilterAction$6
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Set<? extends String> invoke(Aweme aweme) {
                                            Object next;
                                            Long lValueOf;
                                            Aweme aweme2 = aweme;
                                            Intrinsics.checkNotNullParameter(aweme2, "aweme");
                                            List<VideoTagStruct> list = aweme2.videoTag;
                                            if (list != null) {
                                                Iterator<T> it = list.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        next = it.next();
                                                        if (((VideoTagStruct) next).level == 3) {
                                                            break;
                                                        }
                                                    } else {
                                                        next = null;
                                                        break;
                                                    }
                                                }
                                                VideoTagStruct videoTagStruct = (VideoTagStruct) next;
                                                if (videoTagStruct != null && (lValueOf = Long.valueOf(videoTagStruct.tagId)) != null && lValueOf.longValue() > 0) {
                                                    return SetsKt__SetsJVMKt.setOf(lValueOf.toString());
                                                }
                                            }
                                            return SetsKt__SetsKt.emptySet();
                                        }
                                    };
                                default:
                                    return null;
                            }
                    }
                }
                if (!filterType.equals("challenge")) {
                    return null;
                }
                return (FeedDislikeFilter$getFilterAction$3) new Function1<Aweme, Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.dislike.filter.checker.FeedDislikeFilter$getFilterAction$3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Set<? extends String> invoke(Aweme aweme) {
                        Aweme aweme2 = aweme;
                        Intrinsics.checkNotNullParameter(aweme2, "aweme");
                        List<Challenge> challengeList = aweme2.getChallengeList();
                        if (challengeList != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : challengeList) {
                                String cid = ((Challenge) obj).getCid();
                                if (cid != null && !StringsKt__StringsKt.isBlank(cid)) {
                                    arrayList.add(obj);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                String cid2 = ((Challenge) it.next()).getCid();
                                Intrinsics.checkNotNull(cid2);
                                arrayList2.add(cid2);
                            }
                            Set<? extends String> set = CollectionsKt___CollectionsKt.toSet(arrayList2);
                            if (set != null) {
                                return set;
                            }
                        }
                        return SetsKt__SetsKt.emptySet();
                    }
                };
            }
            if (!filterType.equals("music")) {
                return null;
            }
            return (FeedDislikeFilter$getFilterAction$2) new Function1<Aweme, Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.dislike.filter.checker.FeedDislikeFilter$getFilterAction$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Set<? extends String> invoke(Aweme aweme) {
                    String musicName;
                    MatchedPGCSoundInfo matchedPGCSoundInfo;
                    String title;
                    Aweme aweme2 = aweme;
                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                    String[] strArr = new String[2];
                    Music music = aweme2.getMusic();
                    String str = "";
                    if (music == null || (musicName = music.getMusicName()) == null) {
                        musicName = "";
                    }
                    strArr[0] = musicName;
                    Music music2 = aweme2.getMusic();
                    if (music2 != null && (matchedPGCSoundInfo = music2.getMatchedPGCSoundInfo()) != null && (title = matchedPGCSoundInfo.getTitle()) != null) {
                        str = title;
                    }
                    strArr[1] = str;
                    List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) strArr);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listListOf) {
                        if (!StringsKt__StringsKt.isBlank((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    return CollectionsKt___CollectionsKt.toSet(arrayList);
                }
            };
        }
        if (!filterType.equals("author")) {
            return null;
        }
        return (FeedDislikeFilter$getFilterAction$1) new Function1<Aweme, Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.dislike.filter.checker.FeedDislikeFilter$getFilterAction$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Set<? extends String> invoke(Aweme aweme) {
                Aweme aweme2 = aweme;
                Intrinsics.checkNotNullParameter(aweme2, "aweme");
                String authorUid = aweme2.getAuthorUid();
                if (authorUid == null) {
                    authorUid = "";
                }
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(authorUid);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listListOf) {
                    if (!StringsKt__StringsKt.isBlank((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                return CollectionsKt___CollectionsKt.toSet(arrayList);
            }
        };
    }
}
