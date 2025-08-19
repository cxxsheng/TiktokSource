package com.ss.android.ugc.aweme.emoji.searchemoji;

import X.C1739920vGl;
import X.C1740000vGt;
import X.C1742360vKh;
import Y.AConsumerS121S0100000_34;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.experiment.ImGifSearchHotWordConfigSettings;
import com.ss.android.ugc.aweme.emoji.model.GifSearchKeyResponse;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;

/* loaded from: classes29.dex */
public final class GifSearchUtils {
    public static void LIZ() {
        if (System.currentTimeMillis() - C1739920vGl.LIZ().LIZ.getLong("key_gif_search_hot_words_ts", 0L) > ((Number) ImGifSearchHotWordConfigSettings.LIZ.getValue()).intValue() * 60000) {
            C1739920vGl.LIZ().LIZ.getString("key_gif_search_hot_words_version", "");
            EmojiApiUtil.LIZ.getAllSearchKeyFromServer("", 1).subscribeOn(Schedulers.io()).subscribe(new AConsumerS121S0100000_34((GifSearchUtils$querySearchGifHotWords$1) new Function1<GifSearchKeyResponse, Unit>() { // from class: com.ss.android.ugc.aweme.emoji.searchemoji.GifSearchUtils$querySearchGifHotWords$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(GifSearchKeyResponse gifSearchKeyResponse) {
                    Integer numValueOf;
                    boolean z;
                    List<C1740000vGt> listLJJLJ;
                    GifSearchKeyResponse gifSearchKeyResponse2 = gifSearchKeyResponse;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryLoadAllGifSearchKeyFromServer onSuccess: ");
                    List<C1740000vGt> listLJJLJ2 = null;
                    if (gifSearchKeyResponse2 != null && (listLJJLJ = gifSearchKeyResponse2.LJJLJ()) != null) {
                        numValueOf = Integer.valueOf(listLJJLJ.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    if (gifSearchKeyResponse2 != null) {
                        listLJJLJ2 = gifSearchKeyResponse2.LJJLJ();
                    }
                    if (listLJJLJ2 != null && (!listLJJLJ2.isEmpty())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listLJJLJ2) {
                            if (IMExtensionsKt.isNonNullOrEmpty(((C1740000vGt) obj).LIZ())) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((C1740000vGt) it.next()).LIZ());
                        }
                        int size = arrayList2.size();
                        Collection collectionSubList = arrayList2;
                        if (size > 15) {
                            collectionSubList = arrayList2.subList(0, 15);
                        }
                        C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
                        c1739920vGlLIZ.getClass();
                        try {
                            c1739920vGlLIZ.LIZ.edit().putString("key_gif_search_hot_words", C1742360vKh.LIZJ(collectionSubList)).commit();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.bus", "segifseahotwor1", "java/lang/Exception", ProfileManager.VERSION);
                            IMLog.e("setGifSearchHotWords error:", e);
                        }
                        C1739920vGl.LIZ().LIZ.edit().putString("key_gif_search_hot_words_version", gifSearchKeyResponse2.LJJLIIIJLJLI()).commit();
                    } else {
                        if (gifSearchKeyResponse2 != null) {
                        }
                        C1739920vGl.LIZ().LIZ.edit().putLong("key_gif_search_hot_words_ts", System.currentTimeMillis()).commit();
                        return Unit.INSTANCE;
                    }
                    List<C1740000vGt> listLJJLIIIJLLLLLLLZ = gifSearchKeyResponse2.LJJLIIIJLLLLLLLZ();
                    if (listLJJLIIIJLLLLLLLZ != null && (!listLJJLIIIJLLLLLLLZ.isEmpty())) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : listLJJLIIIJLLLLLLLZ) {
                            if (IMExtensionsKt.isNonNullOrEmpty(((C1740000vGt) obj2).LIZ())) {
                                arrayList3.add(obj2);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            arrayList4.add(((C1740000vGt) it2.next()).LIZ());
                        }
                        int size2 = arrayList4.size();
                        Collection collectionSubList2 = arrayList4;
                        if (size2 > 15) {
                            collectionSubList2 = arrayList4.subList(0, 15);
                        }
                        C1739920vGl c1739920vGlLIZ2 = C1739920vGl.LIZ();
                        c1739920vGlLIZ2.getClass();
                        try {
                            c1739920vGlLIZ2.LIZ.edit().putString("key_gif_search_deploy_words", C1742360vKh.LIZJ(collectionSubList2)).commit();
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.em.ut.bus", "segifseadep3wor1", "java/lang/Exception", ProfileManager.VERSION);
                            IMLog.e("setGifSearchHotWords error:", e2);
                        }
                    }
                    C1739920vGl.LIZ().LIZ.edit().putLong("key_gif_search_hot_words_ts", System.currentTimeMillis()).commit();
                    return Unit.INSTANCE;
                }
            }, 11), new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(7), 11));
        }
    }
}
