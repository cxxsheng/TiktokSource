package com.ss.android.ugc.aweme.memories.data;

import X.C0MDU;
import X.C1387700m6f;
import X.InterfaceC1386740m57;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.memories.data.IThumbnailFling;
import com.ss.android.ugc.aweme.memories.publish.MemoriesDownloader;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryLimitLocalAssetsCount;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.ConstantsExtKt;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalImagesMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAwemeModelsKt;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes24.dex */
public final class MemoriesDataCenter {
    public static final List<Aweme> LIZ = new ArrayList();
    public static final List<Memento> LIZIZ = new ArrayList();
    public static final List<Aweme> LIZJ = new ArrayList();
    public static int LIZLLL = 5;
    public static int LJ;
    public static String LJFF;
    public static final ConcurrentHashSet<InterfaceC1386740m57> LJI;
    public static LaunchConfig LJII;
    public static final List<Aweme> LJIIIIZZ;

    public static String LIZJ() {
        if (LJFF == null) {
            LJFF = UUID.randomUUID().toString();
        }
        return LJFF;
    }

    static {
        new Pair(0, 0);
        LJI = new ConcurrentHashSet<>();
        LJII = new LaunchConfig();
        LJIIIIZZ = new ArrayList();
    }

    public static void LJ(InterfaceC1386740m57 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJI.add(listener);
    }

    public static void LJIIIIZZ(InterfaceC1386740m57 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJI.remove(listener);
    }

    public static List LIZLLL(Function1 function1) {
        if (function1 != null) {
            List<Memento> list = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((Boolean) function1.invoke(next)).booleanValue()) {
                    arrayList.add(next);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList != null) {
                return mutableList;
            }
        }
        return LIZIZ;
    }

    public static Memento LIZIZ(Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZIZ);
        Iterator it = mutableList.iterator();
        int iMax = 0;
        while (true) {
            if (it.hasNext()) {
                Aweme playerAweme = ((Memento) it.next()).getPlayerAweme();
                if (playerAweme != null) {
                    aid = playerAweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, aweme.getAid())) {
                    break;
                }
                iMax++;
            } else {
                iMax = -1;
                break;
            }
        }
        if (aweme.isMultiImage()) {
            iMax += Math.max(0, aweme.getShareLocalData().getDailyPhotosSharePos());
        }
        if (iMax < 0 || iMax > mutableList.size() - 1) {
            return null;
        }
        return (Memento) mutableList.get(iMax);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento] */
    /* JADX WARN: Type inference failed for: r11v2, types: [T, com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento] */
    /* JADX WARN: Type inference failed for: r11v6, types: [T, com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalVideoMemoryAweme] */
    public static void LIZ(List memmories, boolean z) {
        LocalImagesMemoryAweme localImagesMemoryAweme;
        Intrinsics.checkNotNullParameter(memmories, "memmories");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = memmories.iterator();
        while (true) {
            ImageUrlStruct imageUrlStruct = null;
            if (it.hasNext()) {
                Memory memory = (Memory) it.next();
                if (memory instanceof Memory.ThemeVideoMemory) {
                    Memory.ThemeVideoMemory themeVideoMemory = (Memory.ThemeVideoMemory) memory;
                    MemoriesThemeVideoServerInfo content = themeVideoMemory.getContent();
                    Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo");
                    LocalData coverData = themeVideoMemory.getCoverData();
                    boolean zIsVideo = coverData.isVideo();
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    LocalThemeVideoMemoryAweme localThemeVideoMemoryAwemeCreate = LocalThemeVideoMemoryAweme.Companion.create(content, themeVideoMemory);
                    ?? memento = new Memento(zIsVideo ? 1 : 0, coverData.getUri(), null, null, coverData.getDurationMs(), localThemeVideoMemoryAwemeCreate, "memories", "memories_recall");
                    memento.setThumbnailSize(new Pair(Integer.valueOf(coverData.getWidth()), Integer.valueOf(coverData.getHeight())));
                    objectRef.element = memento;
                    arrayList2.add(localThemeVideoMemoryAwemeCreate);
                    arrayList.add(objectRef.element);
                } else if (memory instanceof Memory.LocalMemory) {
                    Object content2 = memory.getContent();
                    Intrinsics.checkNotNull(content2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData");
                    LocalData localData = (LocalData) content2;
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    Intrinsics.checkNotNull(localData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData");
                    if (localData.isVideo()) {
                        ?? Create = LocalVideoMemoryAweme.Companion.create(localData);
                        ?? memento2 = new Memento(1, localData.getUri(), null, null, localData.getDurationMs(), Create, "memories", LJII.getScene());
                        memento2.setThumbnailSize(new Pair(Integer.valueOf(localData.getWidth()), Integer.valueOf(localData.getHeight())));
                        objectRef2.element = memento2;
                        localImagesMemoryAweme = Create;
                    } else {
                        LocalImagesMemoryAweme localImagesMemoryAwemeCreate = LocalImagesMemoryAweme.Companion.create(CollectionsKt__CollectionsJVMKt.listOf(localData), null);
                        String uri = localData.getUri();
                        List<ImageUrlStruct> list = localImagesMemoryAwemeCreate.images;
                        if (list != null) {
                            imageUrlStruct = list.get(0);
                        }
                        ?? memento3 = new Memento(0, uri, imageUrlStruct, null, 0L, localImagesMemoryAwemeCreate, "memories", LJII.getScene());
                        memento3.setThumbnailSize(new Pair(Integer.valueOf(localData.getWidth()), Integer.valueOf(localData.getHeight())));
                        objectRef2.element = memento3;
                        localImagesMemoryAweme = localImagesMemoryAwemeCreate;
                    }
                    Lazy lazy = PastMemoryLimitLocalAssetsCount.LIZ;
                    if (((Number) lazy.getValue()).intValue() < 0 || ((ArrayList) LIZJ).size() < ((Number) lazy.getValue()).intValue()) {
                        arrayList2.add(localImagesMemoryAweme);
                        arrayList.add(objectRef2.element);
                        ((ArrayList) LIZJ).add(localImagesMemoryAweme);
                    }
                }
                if (memory instanceof Memory.AwemeMemory) {
                    Object content3 = memory.getContent();
                    Intrinsics.checkNotNull(content3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                    Aweme aweme = (Aweme) content3;
                    arrayList2.add(aweme);
                    if (aweme.getAwemeType() == 68) {
                        List<ImageUrlStruct> list2 = aweme.images;
                        if (list2 != null) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(new Memento(2, null, (ImageUrlStruct) it2.next(), null, 0L, aweme, "memories", ConstantsExtKt.subtitleToSceneTitle(Integer.valueOf(aweme.pastMemorySubType))));
                            }
                        }
                    } else if (aweme.getAwemeType() == 2) {
                        List<ImageInfo> imageInfos = aweme.getImageInfos();
                        if (imageInfos != null) {
                            Iterator it3 = imageInfos.iterator();
                            while (it3.hasNext()) {
                                arrayList.add(new Memento(2, null, null, ((ImageInfo) it3.next()).getLabelThumb(), 0L, aweme, "memories", ConstantsExtKt.subtitleToSceneTitle(Integer.valueOf(aweme.pastMemorySubType))));
                            }
                        }
                    } else if (aweme.getVideo() != null) {
                        Video video = aweme.getVideo();
                        Intrinsics.checkNotNull(video);
                        UrlModel cover = video.getCover();
                        Intrinsics.checkNotNull(aweme.getVideo());
                        Memento memento4 = new Memento(3, null, null, cover, r1.getDuration(), aweme, "memories", ConstantsExtKt.subtitleToSceneTitle(Integer.valueOf(aweme.pastMemorySubType)));
                        arrayList.add(memento4);
                        int i = LIZLLL;
                        LIZLLL = i - 1;
                        if (1 <= i && i < 6) {
                            ReentrantLock reentrantLock = MemoriesDownloader.LIZJ;
                            MemoriesDownloader.Companion.LIZIZ(memento4);
                        }
                    } else {
                        arrayList2.remove(aweme);
                    }
                }
            } else {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDU.LIZ, null, new MemoriesDataCenter$addData$2(z, arrayList, arrayList2, null), 2, null);
                return;
            }
        }
    }

    public static void LJI(int i, int i2, IThumbnailFling.FlingStatus flingStatus) {
        boolean z;
        List<ImageUrlStruct> list;
        int iIndexOf = 0;
        if (i2 >= 0 && i2 < ((ArrayList) LIZIZ).size()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Memento memento = (Memento) ((ArrayList) LIZIZ).get(i2);
            Aweme playerAweme = memento.getPlayerAweme();
            if (playerAweme != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int iIndexOf2 = ((ArrayList) LIZ).indexOf(playerAweme);
                if (!MemoriesAwemeModelsKt.isMemoriesFakeAweme(playerAweme) && playerAweme.getAwemeType() == 68 && (list = playerAweme.images) != null) {
                    Intrinsics.checkNotNull(list);
                    iIndexOf = list.indexOf(memento.getImageUrlStruct());
                }
                if (flingStatus != null) {
                    Pair<Integer, Integer> pair = new Pair<>(Integer.valueOf(iIndexOf2), Integer.valueOf(iIndexOf));
                    Iterator<InterfaceC1386740m57> it = LJI.iterator();
                    while (it.hasNext()) {
                        it.next().LJLJJL(pair, i2, flingStatus);
                    }
                } else {
                    LJII(i, i2, null, new Pair(Integer.valueOf(iIndexOf2), Integer.valueOf(iIndexOf)));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemClick -step<setCurMementoPosition> ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                C1387700m6f.LIZ(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (i2 == ((ArrayList) LIZIZ).size()) {
            ArrayList arrayList = (ArrayList) LIZ;
            LJII(i, i2, null, new Pair(Integer.valueOf(arrayList.size()), 0));
            Pair<Integer, Integer> pair2 = new Pair<>(Integer.valueOf(arrayList.size()), 0);
            IThumbnailFling.FlingStatus flingStatus2 = IThumbnailFling.FlingStatus.END;
            Iterator<InterfaceC1386740m57> it2 = LJI.iterator();
            while (it2.hasNext()) {
                it2.next().LJLJJL(pair2, i2, flingStatus2);
            }
        }
    }

    public static void LJFF(Aweme aweme, int i, int i2, InterfaceC1386740m57 interfaceC1386740m57) {
        int iCoerceAtLeast;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme instanceof PlaceholderAweme) {
            iCoerceAtLeast = ((ArrayList) LIZIZ).size();
        } else {
            Iterator it = ((ArrayList) LIZIZ).iterator();
            int i3 = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(((Memento) it.next()).getPlayerAweme(), aweme)) {
                        break;
                    } else {
                        i3++;
                    }
                } else {
                    i3 = -1;
                    break;
                }
            }
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i3, 0);
        }
        LJII(2, iCoerceAtLeast + i2, interfaceC1386740m57, new Pair(Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static void LJII(int i, int i2, InterfaceC1386740m57 interfaceC1386740m57, Pair curAwemePos) {
        Intrinsics.checkNotNullParameter(curAwemePos, "curAwemePos");
        LJ = i2;
        Iterator<InterfaceC1386740m57> it = LJI.iterator();
        while (it.hasNext()) {
            InterfaceC1386740m57 next = it.next();
            if (!Intrinsics.areEqual(next, interfaceC1386740m57)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                next.m(i, i2, curAwemePos);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemClick -step<setCurPosChanged> ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append("  ");
                sb.append(Reflection.getOrCreateKotlinClass(next.getClass()).getSimpleName());
                C1387700m6f.LIZ(StringBuilderCache.release(sb));
            }
        }
    }
}
