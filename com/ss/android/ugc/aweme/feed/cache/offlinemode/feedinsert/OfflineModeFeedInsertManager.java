package com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert;

import X.C13T3;
import X.C20187213s3;
import X.C793202wZ;
import X.InterfaceC1659530tB6;
import X.InterfaceC19893012lh;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultCaller;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.GoldenHouse;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.BlockType;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.OfflineModeFeedInsertManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public final class OfflineModeFeedInsertManager {
    public static Disposable LIZJ;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(350));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(300));
    public static final HashSet<String> LIZLLL = new HashSet<>();

    @JvmStatic
    public static final InterfaceC19893012lh LIZIZ() {
        return (InterfaceC19893012lh) LIZ.getValue();
    }

    public static HashSet LIZLLL() {
        return (HashSet) LIZIZ.getValue();
    }

    public static boolean LJ() {
        FeedItemList feedItemListLJI;
        List<Aweme> items;
        if (!C793202wZ.LIZ) {
            return false;
        }
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        if (OfflineActiveDownloadManager.LJJ(true) != null) {
            return true;
        }
        if (!((Boolean) OfflineModeInsertOldVideo.LIZ.getValue()).booleanValue() || (feedItemListLJI = C20187213s3.LJI()) == null || (items = feedItemListLJI.getItems()) == null) {
            return false;
        }
        for (Object obj : items) {
            Aweme aweme = (Aweme) obj;
            if (!CollectionsKt___CollectionsKt.contains(LIZLLL, aweme.getAid()) && !CollectionsKt___CollectionsKt.contains(LIZLLL(), aweme.getAid())) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public static Aweme LIZJ() {
        String nickname;
        Aweme aweme;
        User author;
        String nickname2;
        List<Aweme> items;
        Object next;
        User author2;
        if (!C793202wZ.LIZ) {
            return null;
        }
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        Aweme awemeLJJ = OfflineActiveDownloadManager.LJJ(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取主动缓存的数据   ");
        String str = "没数据";
        if (awemeLJJ == null || (author2 = awemeLJJ.getAuthor()) == null || (nickname = author2.getNickname()) == null) {
            nickname = "没数据";
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        if (awemeLJJ != null) {
            LJFF(awemeLJJ, "已缓存的视频");
            String aid = awemeLJJ.getAid();
            if (aid != null) {
                LIZLLL.add(aid);
            }
            return awemeLJJ;
        }
        if (!((Boolean) OfflineModeInsertOldVideo.LIZ.getValue()).booleanValue()) {
            return null;
        }
        FeedItemList feedItemListLJI = C20187213s3.LJI();
        if (feedItemListLJI != null && (items = feedItemListLJI.getItems()) != null) {
            Iterator<T> it = items.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Aweme aweme2 = (Aweme) next;
                    if (!CollectionsKt___CollectionsKt.contains(LIZLLL, aweme2.getAid()) && !CollectionsKt___CollectionsKt.contains(LIZLLL(), aweme2.getAid())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            aweme = (Aweme) next;
        } else {
            aweme = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("获取被动缓存的数据   ");
        if (aweme != null && (author = aweme.getAuthor()) != null && (nickname2 = author.getNickname()) != null) {
            str = nickname2;
        }
        sb2.append(str);
        StringBuilderCache.release(sb2);
        if (aweme == null) {
            return null;
        }
        LJFF(aweme, "已缓存的推荐视频");
        String aid2 = aweme.getAid();
        if (aid2 != null) {
            LIZLLL.add(aid2);
            if (LIZLLL().add(aid2)) {
                Schedulers.io().scheduleDirect(new Runnable() { // from class: X.13jA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Keva.getRepo("offline_mode").storeStringSet("played_offline_video", OfflineModeFeedInsertManager.LIZLLL());
                    }
                });
            }
            LIZLLL().add(aid2);
        }
        return aweme;
    }

    @JvmStatic
    public static final boolean LIZ(Aweme aweme, String str) {
        boolean z = C793202wZ.LIZ;
        if (!C793202wZ.LIZ || aweme == null || str == null || NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) || !TextUtils.equals(str, "homepage_hot") || !CollectionsKt___CollectionsKt.contains(LIZLLL, aweme.getAid())) {
            return false;
        }
        return true;
    }

    public static void LJFF(Aweme aweme, String str) {
        aweme.relationLabels = null;
        RelationDynamicLabel relationDynamicLabel = new RelationDynamicLabel();
        relationDynamicLabel.setLabelInfo(str);
        relationDynamicLabel.setLabelInfoBackgroundColor("#29292957");
        relationDynamicLabel.setLabelInfoColor("#ffffffff");
        relationDynamicLabel.setShowType(2);
        relationDynamicLabel.setType(39384);
        aweme.setRelationLabel(relationDynamicLabel);
    }

    public static void LJI(final InterfaceC1659530tB6 interfaceC1659530tB6, final BlockType blockType) {
        String nickname;
        User author;
        int i = C13T3.LIZ;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        C13T3.LJIIIZ(!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext()) ? 1 : 0);
        if (GoldenHouse.LIZ().LJII() > 0 || System.currentTimeMillis() - GoldenHouse.LIZ().LJIJ() < 50 || interfaceC1659530tB6.feedDataContext().getCurrentPosition() != interfaceC1659530tB6.feedDataContext().getItemCount() - 1) {
            return;
        }
        if (!((Boolean) OfflineModeInsertInWeakNet.LIZ.getValue()).booleanValue() && NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            return;
        }
        final Aweme awemeLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("插入数据  ");
        sb.append(blockType.name());
        sb.append(' ');
        if (awemeLIZJ == null || (author = awemeLIZJ.getAuthor()) == null || (nickname = author.getNickname()) == null) {
            nickname = "没数据";
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        if (awemeLIZJ != null) {
            interfaceC1659530tB6.feedDataContext().LJIILL("offline_mode", awemeLIZJ, interfaceC1659530tB6.feedDataContext().getCurrentPosition() + 1);
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0tcx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    InterfaceC1676750tcs interfaceC1676750tcs;
                    BlockType blockType2 = blockType;
                    if (blockType2 != BlockType.BlockTimeOutOfRange && blockType2 != BlockType.LoadMore) {
                        z = false;
                    } else {
                        z = true;
                    }
                    String aid = awemeLIZJ.getAid();
                    Aweme item = interfaceC1659530tB6.feedDataContext().getItem(interfaceC1659530tB6.feedDataContext().getCurrentPosition() + 1);
                    String aid2 = null;
                    if (item != null) {
                        aid2 = item.getAid();
                    }
                    boolean zEquals = TextUtils.equals(aid, aid2);
                    if (z && zEquals) {
                        interfaceC1659530tB6.feedViewPagerContext().moveViewPagerToNext(true);
                    }
                    if (blockType == BlockType.LoadMore) {
                        ActivityResultCaller fragmentP = interfaceC1659530tB6.getFragmentP();
                        if ((fragmentP instanceof InterfaceC1676750tcs) && (interfaceC1676750tcs = (InterfaceC1676750tcs) fragmentP) != null) {
                            interfaceC1676750tcs.oJ();
                        }
                    }
                }
            });
        }
    }
}
