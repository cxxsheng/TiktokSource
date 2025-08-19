package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.provider;

import X.C030H;
import X.C036U;
import X.C809502zC;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.ISequenceItemProviderService;
import com.ss.ugc.aweme.VideoTagStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedTagInfoProvider implements ISequenceItemProviderService {
    public static FeedTagInfoProvider LIZIZ() {
        return new FeedTagInfoProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ISequenceItemProviderService
    public final Collection<C809502zC> LIZ() {
        return C030H.LIZ(TuplesKt.to("tag_ids", new C036U() { // from class: X.02yp
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                List<VideoTagStruct> list = aweme.videoTag;
                if (list != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Long.valueOf(((VideoTagStruct) it.next()).tagId));
                    }
                    return arrayList;
                }
                return null;
            }
        }), TuplesKt.to("tag_names", new C036U() { // from class: X.02yq
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                List<VideoTagStruct> list = aweme.videoTag;
                if (list != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((VideoTagStruct) it.next()).tagName);
                    }
                    return arrayList;
                }
                return null;
            }
        }), TuplesKt.to("tag_level1_id", new C036U() { // from class: X.02yr
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Object next;
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                List<VideoTagStruct> list = aweme.videoTag;
                if (list == null) {
                    return null;
                }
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
                if (videoTagStruct == null) {
                    return null;
                }
                return Long.valueOf(videoTagStruct.tagId);
            }
        }), TuplesKt.to("tag_level2_id", new C036U() { // from class: X.02ys
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Object next;
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                List<VideoTagStruct> list = aweme.videoTag;
                if (list == null) {
                    return null;
                }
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
                if (videoTagStruct == null) {
                    return null;
                }
                return Long.valueOf(videoTagStruct.tagId);
            }
        }), TuplesKt.to("tag_level3_id", new C036U() { // from class: X.02yt
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Object next;
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                List<VideoTagStruct> list = aweme.videoTag;
                if (list == null) {
                    return null;
                }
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
                if (videoTagStruct == null) {
                    return null;
                }
                return Long.valueOf(videoTagStruct.tagId);
            }
        }), TuplesKt.to("tag_level1_name", new C036U() { // from class: X.02yu
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Object next;
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                List<VideoTagStruct> list = aweme.videoTag;
                if (list == null) {
                    return null;
                }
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
                if (videoTagStruct == null) {
                    return null;
                }
                return videoTagStruct.tagName;
            }
        }), TuplesKt.to("tag_level2_name", new C036U() { // from class: X.02yv
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Object next;
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                List<VideoTagStruct> list = aweme.videoTag;
                if (list == null) {
                    return null;
                }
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
                if (videoTagStruct == null) {
                    return null;
                }
                return videoTagStruct.tagName;
            }
        }), TuplesKt.to("tag_level3_name", new C036U() { // from class: X.02yw
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Object next;
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                List<VideoTagStruct> list = aweme.videoTag;
                if (list == null) {
                    return null;
                }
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
                if (videoTagStruct == null) {
                    return null;
                }
                return videoTagStruct.tagName;
            }
        }));
    }
}
