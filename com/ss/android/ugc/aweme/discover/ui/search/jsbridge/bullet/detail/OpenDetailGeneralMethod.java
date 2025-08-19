package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail;

import X.AbstractC1023460cdB;
import X.AbstractC888220Ym9;
import X.C0G0D;
import X.C0LMX;
import X.C0YD0;
import X.C0YD7;
import X.C0YD9;
import X.C0YDE;
import X.C0YDF;
import X.C0YDN;
import X.C0YOB;
import X.C1168140gOX;
import X.C1192580h1x;
import X.C16DW;
import X.C21629519e6;
import X.C431801fN;
import X.C874530YCi;
import X.C880790YaA;
import X.C892520Yt5;
import X.InterfaceC1181330gjo;
import X.InterfaceC537170KvI;
import X.InterfaceC867750XuE;
import X.InterfaceC874540YCj;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.internal.LinkedTreeMap;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceState;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchInnerReRankModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchUserGuide;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.CloseInnerRerankInDeconstruct;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.SearchResultActivityStack;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class OpenDetailGeneralMethod implements InterfaceC874540YCj {
    public final ContextProviderFactory LIZ;
    public final XContextProviderFactory LIZIZ;
    public String LIZJ = "from_no_request";

    @Override // X.InterfaceC874540YCj
    public final XContextProviderFactory LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC874540YCj
    public final ContextProviderFactory getContextProviderFactory() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0085 A[Catch: Exception -> 0x0be5, TRY_ENTER, TryCatch #8 {Exception -> 0x0be5, blocks: (B:25:0x0074, B:28:0x0085, B:35:0x009c, B:45:0x00ba), top: B:668:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0669 A[Catch: Exception -> 0x0791, TRY_ENTER, TRY_LEAVE, TryCatch #22 {Exception -> 0x0791, blocks: (B:291:0x0590, B:293:0x0596, B:294:0x059b, B:296:0x059f, B:298:0x05a5, B:290:0x057f, B:300:0x05cc, B:302:0x05d3, B:304:0x05da, B:306:0x05e0, B:308:0x05e6, B:310:0x05ed, B:312:0x05f3, B:314:0x05f9, B:315:0x05fd, B:317:0x0603, B:318:0x060a, B:320:0x0610, B:321:0x0614, B:323:0x061a, B:327:0x0627, B:333:0x0643, B:335:0x064a, B:337:0x0650, B:339:0x0656, B:342:0x0669, B:347:0x069f, B:353:0x06b1, B:357:0x06c6, B:359:0x06cc, B:361:0x06d8, B:363:0x06e2, B:369:0x06fb, B:371:0x0701, B:375:0x0711, B:287:0x056f), top: B:695:0x0532, inners: #9, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:346:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x079a  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x079c A[Catch: Exception -> 0x0a0d, TRY_ENTER, TryCatch #16 {Exception -> 0x0a0d, blocks: (B:381:0x072c, B:383:0x074a, B:387:0x0753, B:390:0x075a, B:391:0x075e, B:402:0x07a0, B:407:0x07ab, B:409:0x07b1, B:411:0x07b8, B:415:0x07d9, B:417:0x07ee, B:419:0x07f5, B:421:0x07fb, B:422:0x0808, B:424:0x080e, B:412:0x07c3, B:414:0x07ca, B:401:0x079c), top: B:683:0x072c }] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x07ee A[Catch: Exception -> 0x0a0d, TryCatch #16 {Exception -> 0x0a0d, blocks: (B:381:0x072c, B:383:0x074a, B:387:0x0753, B:390:0x075a, B:391:0x075e, B:402:0x07a0, B:407:0x07ab, B:409:0x07b1, B:411:0x07b8, B:415:0x07d9, B:417:0x07ee, B:419:0x07f5, B:421:0x07fb, B:422:0x0808, B:424:0x080e, B:412:0x07c3, B:414:0x07ca, B:401:0x079c), top: B:683:0x072c }] */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0870 A[Catch: Exception -> 0x088d, TryCatch #15 {Exception -> 0x088d, blocks: (B:425:0x0814, B:427:0x0820, B:429:0x082c, B:430:0x0838, B:431:0x0840, B:433:0x0846, B:434:0x085a, B:436:0x0863, B:438:0x086a, B:440:0x0870, B:442:0x0878, B:444:0x0881, B:445:0x0886), top: B:681:0x0814 }] */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0895 A[Catch: Exception -> 0x0a01, TryCatch #24 {Exception -> 0x0a01, blocks: (B:448:0x0890, B:450:0x0895, B:452:0x089c, B:454:0x08a3, B:455:0x08ad, B:457:0x08b3, B:459:0x08bb, B:461:0x08c3, B:463:0x08d8, B:465:0x08de, B:470:0x08e9, B:472:0x08f5, B:474:0x08fb, B:475:0x0900, B:477:0x0906, B:479:0x0914, B:481:0x0918, B:483:0x0921, B:485:0x092c, B:492:0x0941, B:493:0x0955, B:500:0x0974, B:502:0x097a, B:504:0x0980, B:514:0x099e, B:516:0x09a9, B:517:0x09ad, B:519:0x09b5, B:525:0x09c0, B:529:0x09d0, B:533:0x09e0, B:534:0x09e4, B:506:0x0987, B:509:0x0991), top: B:699:0x0890 }] */
    /* JADX WARN: Removed duplicated region for block: B:463:0x08d8 A[Catch: Exception -> 0x0a01, TryCatch #24 {Exception -> 0x0a01, blocks: (B:448:0x0890, B:450:0x0895, B:452:0x089c, B:454:0x08a3, B:455:0x08ad, B:457:0x08b3, B:459:0x08bb, B:461:0x08c3, B:463:0x08d8, B:465:0x08de, B:470:0x08e9, B:472:0x08f5, B:474:0x08fb, B:475:0x0900, B:477:0x0906, B:479:0x0914, B:481:0x0918, B:483:0x0921, B:485:0x092c, B:492:0x0941, B:493:0x0955, B:500:0x0974, B:502:0x097a, B:504:0x0980, B:514:0x099e, B:516:0x09a9, B:517:0x09ad, B:519:0x09b5, B:525:0x09c0, B:529:0x09d0, B:533:0x09e0, B:534:0x09e4, B:506:0x0987, B:509:0x0991), top: B:699:0x0890 }] */
    /* JADX WARN: Removed duplicated region for block: B:466:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x08e7  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x093f  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0987 A[Catch: Exception -> 0x0a01, TRY_LEAVE, TryCatch #24 {Exception -> 0x0a01, blocks: (B:448:0x0890, B:450:0x0895, B:452:0x089c, B:454:0x08a3, B:455:0x08ad, B:457:0x08b3, B:459:0x08bb, B:461:0x08c3, B:463:0x08d8, B:465:0x08de, B:470:0x08e9, B:472:0x08f5, B:474:0x08fb, B:475:0x0900, B:477:0x0906, B:479:0x0914, B:481:0x0918, B:483:0x0921, B:485:0x092c, B:492:0x0941, B:493:0x0955, B:500:0x0974, B:502:0x097a, B:504:0x0980, B:514:0x099e, B:516:0x09a9, B:517:0x09ad, B:519:0x09b5, B:525:0x09c0, B:529:0x09d0, B:533:0x09e0, B:534:0x09e4, B:506:0x0987, B:509:0x0991), top: B:699:0x0890 }] */
    /* JADX WARN: Removed duplicated region for block: B:516:0x09a9 A[Catch: Exception -> 0x0a01, TryCatch #24 {Exception -> 0x0a01, blocks: (B:448:0x0890, B:450:0x0895, B:452:0x089c, B:454:0x08a3, B:455:0x08ad, B:457:0x08b3, B:459:0x08bb, B:461:0x08c3, B:463:0x08d8, B:465:0x08de, B:470:0x08e9, B:472:0x08f5, B:474:0x08fb, B:475:0x0900, B:477:0x0906, B:479:0x0914, B:481:0x0918, B:483:0x0921, B:485:0x092c, B:492:0x0941, B:493:0x0955, B:500:0x0974, B:502:0x097a, B:504:0x0980, B:514:0x099e, B:516:0x09a9, B:517:0x09ad, B:519:0x09b5, B:525:0x09c0, B:529:0x09d0, B:533:0x09e0, B:534:0x09e4, B:506:0x0987, B:509:0x0991), top: B:699:0x0890 }] */
    /* JADX WARN: Removed duplicated region for block: B:522:0x09ba  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x09d0 A[Catch: Exception -> 0x0a01, TRY_ENTER, TryCatch #24 {Exception -> 0x0a01, blocks: (B:448:0x0890, B:450:0x0895, B:452:0x089c, B:454:0x08a3, B:455:0x08ad, B:457:0x08b3, B:459:0x08bb, B:461:0x08c3, B:463:0x08d8, B:465:0x08de, B:470:0x08e9, B:472:0x08f5, B:474:0x08fb, B:475:0x0900, B:477:0x0906, B:479:0x0914, B:481:0x0918, B:483:0x0921, B:485:0x092c, B:492:0x0941, B:493:0x0955, B:500:0x0974, B:502:0x097a, B:504:0x0980, B:514:0x099e, B:516:0x09a9, B:517:0x09ad, B:519:0x09b5, B:525:0x09c0, B:529:0x09d0, B:533:0x09e0, B:534:0x09e4, B:506:0x0987, B:509:0x0991), top: B:699:0x0890 }] */
    /* JADX WARN: Removed duplicated region for block: B:531:0x09dd  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x09de  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x09f4 A[Catch: Exception -> 0x0be3, TryCatch #10 {Exception -> 0x0be3, blocks: (B:535:0x09ea, B:537:0x09f4, B:538:0x09f8, B:542:0x0a04, B:552:0x0a19, B:553:0x0a20, B:556:0x0a24, B:558:0x0a53, B:560:0x0a59, B:561:0x0a63, B:563:0x0a69, B:565:0x0a75, B:567:0x0a7b, B:569:0x0a81, B:571:0x0a8b, B:572:0x0a8d, B:574:0x0a95, B:625:0x0b93, B:627:0x0b99, B:628:0x0ba1, B:630:0x0ba9, B:631:0x0bb1, B:633:0x0bb7, B:624:0x0b8b, B:634:0x0bc6, B:636:0x0bca, B:638:0x0bd0, B:639:0x0bd4, B:576:0x0a9f, B:577:0x0aa6, B:579:0x0aac, B:581:0x0ab6, B:582:0x0abb, B:584:0x0ac1, B:586:0x0acd, B:588:0x0ad3, B:590:0x0add, B:592:0x0ae7, B:594:0x0aed, B:601:0x0b07, B:596:0x0af3, B:598:0x0afd, B:600:0x0b03, B:603:0x0b1f, B:605:0x0b25, B:607:0x0b2f, B:609:0x0b39, B:611:0x0b3f, B:618:0x0b59, B:613:0x0b45, B:615:0x0b4f, B:617:0x0b55), top: B:672:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0a04 A[Catch: Exception -> 0x0be3, TRY_ENTER, TryCatch #10 {Exception -> 0x0be3, blocks: (B:535:0x09ea, B:537:0x09f4, B:538:0x09f8, B:542:0x0a04, B:552:0x0a19, B:553:0x0a20, B:556:0x0a24, B:558:0x0a53, B:560:0x0a59, B:561:0x0a63, B:563:0x0a69, B:565:0x0a75, B:567:0x0a7b, B:569:0x0a81, B:571:0x0a8b, B:572:0x0a8d, B:574:0x0a95, B:625:0x0b93, B:627:0x0b99, B:628:0x0ba1, B:630:0x0ba9, B:631:0x0bb1, B:633:0x0bb7, B:624:0x0b8b, B:634:0x0bc6, B:636:0x0bca, B:638:0x0bd0, B:639:0x0bd4, B:576:0x0a9f, B:577:0x0aa6, B:579:0x0aac, B:581:0x0ab6, B:582:0x0abb, B:584:0x0ac1, B:586:0x0acd, B:588:0x0ad3, B:590:0x0add, B:592:0x0ae7, B:594:0x0aed, B:601:0x0b07, B:596:0x0af3, B:598:0x0afd, B:600:0x0b03, B:603:0x0b1f, B:605:0x0b25, B:607:0x0b2f, B:609:0x0b39, B:611:0x0b3f, B:618:0x0b59, B:613:0x0b45, B:615:0x0b4f, B:617:0x0b55), top: B:672:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0a53 A[Catch: Exception -> 0x0be3, TryCatch #10 {Exception -> 0x0be3, blocks: (B:535:0x09ea, B:537:0x09f4, B:538:0x09f8, B:542:0x0a04, B:552:0x0a19, B:553:0x0a20, B:556:0x0a24, B:558:0x0a53, B:560:0x0a59, B:561:0x0a63, B:563:0x0a69, B:565:0x0a75, B:567:0x0a7b, B:569:0x0a81, B:571:0x0a8b, B:572:0x0a8d, B:574:0x0a95, B:625:0x0b93, B:627:0x0b99, B:628:0x0ba1, B:630:0x0ba9, B:631:0x0bb1, B:633:0x0bb7, B:624:0x0b8b, B:634:0x0bc6, B:636:0x0bca, B:638:0x0bd0, B:639:0x0bd4, B:576:0x0a9f, B:577:0x0aa6, B:579:0x0aac, B:581:0x0ab6, B:582:0x0abb, B:584:0x0ac1, B:586:0x0acd, B:588:0x0ad3, B:590:0x0add, B:592:0x0ae7, B:594:0x0aed, B:601:0x0b07, B:596:0x0af3, B:598:0x0afd, B:600:0x0b03, B:603:0x0b1f, B:605:0x0b25, B:607:0x0b2f, B:609:0x0b39, B:611:0x0b3f, B:618:0x0b59, B:613:0x0b45, B:615:0x0b4f, B:617:0x0b55), top: B:672:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0a69 A[Catch: Exception -> 0x0be3, TryCatch #10 {Exception -> 0x0be3, blocks: (B:535:0x09ea, B:537:0x09f4, B:538:0x09f8, B:542:0x0a04, B:552:0x0a19, B:553:0x0a20, B:556:0x0a24, B:558:0x0a53, B:560:0x0a59, B:561:0x0a63, B:563:0x0a69, B:565:0x0a75, B:567:0x0a7b, B:569:0x0a81, B:571:0x0a8b, B:572:0x0a8d, B:574:0x0a95, B:625:0x0b93, B:627:0x0b99, B:628:0x0ba1, B:630:0x0ba9, B:631:0x0bb1, B:633:0x0bb7, B:624:0x0b8b, B:634:0x0bc6, B:636:0x0bca, B:638:0x0bd0, B:639:0x0bd4, B:576:0x0a9f, B:577:0x0aa6, B:579:0x0aac, B:581:0x0ab6, B:582:0x0abb, B:584:0x0ac1, B:586:0x0acd, B:588:0x0ad3, B:590:0x0add, B:592:0x0ae7, B:594:0x0aed, B:601:0x0b07, B:596:0x0af3, B:598:0x0afd, B:600:0x0b03, B:603:0x0b1f, B:605:0x0b25, B:607:0x0b2f, B:609:0x0b39, B:611:0x0b3f, B:618:0x0b59, B:613:0x0b45, B:615:0x0b4f, B:617:0x0b55), top: B:672:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0aa6 A[Catch: Exception -> 0x0be3, TryCatch #10 {Exception -> 0x0be3, blocks: (B:535:0x09ea, B:537:0x09f4, B:538:0x09f8, B:542:0x0a04, B:552:0x0a19, B:553:0x0a20, B:556:0x0a24, B:558:0x0a53, B:560:0x0a59, B:561:0x0a63, B:563:0x0a69, B:565:0x0a75, B:567:0x0a7b, B:569:0x0a81, B:571:0x0a8b, B:572:0x0a8d, B:574:0x0a95, B:625:0x0b93, B:627:0x0b99, B:628:0x0ba1, B:630:0x0ba9, B:631:0x0bb1, B:633:0x0bb7, B:624:0x0b8b, B:634:0x0bc6, B:636:0x0bca, B:638:0x0bd0, B:639:0x0bd4, B:576:0x0a9f, B:577:0x0aa6, B:579:0x0aac, B:581:0x0ab6, B:582:0x0abb, B:584:0x0ac1, B:586:0x0acd, B:588:0x0ad3, B:590:0x0add, B:592:0x0ae7, B:594:0x0aed, B:601:0x0b07, B:596:0x0af3, B:598:0x0afd, B:600:0x0b03, B:603:0x0b1f, B:605:0x0b25, B:607:0x0b2f, B:609:0x0b39, B:611:0x0b3f, B:618:0x0b59, B:613:0x0b45, B:615:0x0b4f, B:617:0x0b55), top: B:672:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x0b1d  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x0b82  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0b89  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x0bca A[Catch: Exception -> 0x0be3, TryCatch #10 {Exception -> 0x0be3, blocks: (B:535:0x09ea, B:537:0x09f4, B:538:0x09f8, B:542:0x0a04, B:552:0x0a19, B:553:0x0a20, B:556:0x0a24, B:558:0x0a53, B:560:0x0a59, B:561:0x0a63, B:563:0x0a69, B:565:0x0a75, B:567:0x0a7b, B:569:0x0a81, B:571:0x0a8b, B:572:0x0a8d, B:574:0x0a95, B:625:0x0b93, B:627:0x0b99, B:628:0x0ba1, B:630:0x0ba9, B:631:0x0bb1, B:633:0x0bb7, B:624:0x0b8b, B:634:0x0bc6, B:636:0x0bca, B:638:0x0bd0, B:639:0x0bd4, B:576:0x0a9f, B:577:0x0aa6, B:579:0x0aac, B:581:0x0ab6, B:582:0x0abb, B:584:0x0ac1, B:586:0x0acd, B:588:0x0ad3, B:590:0x0add, B:592:0x0ae7, B:594:0x0aed, B:601:0x0b07, B:596:0x0af3, B:598:0x0afd, B:600:0x0b03, B:603:0x0b1f, B:605:0x0b25, B:607:0x0b2f, B:609:0x0b39, B:611:0x0b3f, B:618:0x0b59, B:613:0x0b45, B:615:0x0b4f, B:617:0x0b55), top: B:672:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:650:0x0c11  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x0968 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC874540YCj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData r29, X.InterfaceC537170KvI r30, com.bytedance.ies.xbridge.model.idl.CompletionBlock<X.C0YDN> r31) {
        /*
            Method dump skipped, instructions count: 3101
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailGeneralMethod.LJ(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData, X.0KvI, com.bytedance.ies.xbridge.model.idl.CompletionBlock):void");
    }

    @Override // X.InterfaceC874540YCj
    public final C892520Yt5 LIZ() {
        return C874530YCi.LIZLLL(this);
    }

    public static C0YD9 LJIILJJIL() {
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && (topActivity instanceof IMainActivity) && NewHubbleHomePageSearchPlan.LIZ()) {
            ViewModelProvider viewModelProviderOf = ViewModelProviders.of((FragmentActivity) topActivity);
            if (viewModelProviderOf != null) {
                return (C0YD7) viewModelProviderOf.get(C0YD7.class);
            }
            return null;
        }
        InterfaceC1181330gjo interfaceC1181330gjoLIZ = SearchResultActivityStack.LIZ();
        if (interfaceC1181330gjoLIZ != null) {
            return interfaceC1181330gjoLIZ.C1();
        }
        return null;
    }

    public final Context LJIIIIZZ(OpenDetailData openDetailData) {
        return C874530YCi.LIZ(this, openDetailData);
    }

    public final LynxContext LJIIL(OpenDetailData openDetailData) {
        return C874530YCi.LIZIZ(openDetailData);
    }

    public static String LJIILIIL(String str) {
        if (str == null) {
            return "from_search_mix";
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -85567126) {
            if (iHashCode != 3322092) {
                if (iHashCode == 110546223 && str.equals(MiPushMessage.KEY_TOPIC)) {
                    return "from_topic_detail";
                }
            } else if (str.equals("live")) {
                return "from_search_live";
            }
        } else if (str.equals("experience")) {
            return "from_experience_detail";
        }
        return "from_search_mix";
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJII(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData r11) {
        /*
            r10 = this;
            java.lang.String r5 = ""
            if (r11 == 0) goto Lc6
            java.util.Map r2 = r11.getLogExtra()
            if (r2 == 0) goto Lc6
            java.lang.String r0 = "btm"
            java.lang.Object r8 = r2.get(r0)
            java.lang.String r0 = "bcm"
            java.lang.Object r7 = r2.get(r0)
            java.lang.String r1 = "search_params"
            if (r7 != 0) goto L1e
            java.lang.Object r7 = r2.get(r1)
        L1e:
            java.lang.Integer r0 = r11.getSessionId()
            r6 = 0
            if (r0 == 0) goto Lc3
            int r3 = r0.intValue()
            X.0YIc r2 = X.C876030YIc.LIZ
            int r0 = r11.getCardRank()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.0YD0 r9 = r2.LIZJ(r3, r0)
        L37:
            com.bytedance.ies.xbridge.model.context.XContextProviderFactory r2 = r10.LIZIZ
            if (r2 == 0) goto Lc1
            java.lang.Class<com.bytedance.ies.bullet.core.model.context.ContextProviderFactory> r0 = com.bytedance.ies.bullet.core.model.context.ContextProviderFactory.class
            java.lang.Object r2 = r2.provideInstance(r0)
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r2 = (com.bytedance.ies.bullet.core.model.context.ContextProviderFactory) r2
            if (r2 == 0) goto Lc1
            java.lang.Class<com.bytedance.ies.bullet.ui.common.BulletContainerView> r0 = com.bytedance.ies.bullet.ui.common.BulletContainerView.class
            java.lang.Object r0 = r2.provideInstance(r0)
            com.bytedance.ies.bullet.ui.common.BulletCardView r0 = (com.bytedance.ies.bullet.ui.common.BulletCardView) r0
            if (r0 == 0) goto L5b
            com.bytedance.ies.bullet.service.base.IKitViewService r0 = r0.getKitView()
            if (r0 == 0) goto L5b
            android.view.View r3 = r0.realView()
            if (r3 != 0) goto L6d
        L5b:
            java.lang.Class<com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext> r0 = com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext.class
            java.lang.Object r0 = r2.provideInstance(r0)
            com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext r0 = (com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext) r0
            if (r0 == 0) goto Lc1
            X.0YnQ r0 = r0.o
            if (r0 == 0) goto Lc1
            com.bytedance.android.anniex.ui.AnnieXLynxView r3 = r0.LIZLLL()
        L6d:
            boolean r2 = r7 instanceof java.util.Map
            if (r2 == 0) goto Lbf
            r0 = r7
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto Lbf
            java.lang.Object r1 = r0.get(r1)
        L7a:
            com.bytedance.android.btm.api.BtmSDK r4 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            boolean r0 = r8 instanceof java.lang.String
            if (r0 == 0) goto L85
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L85
            r5 = r8
        L85:
            if (r9 == 0) goto L94
            java.lang.ref.WeakReference<android.view.View> r0 = r9.LJ
            if (r0 == 0) goto L94
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L94
            r3 = r0
        L94:
            com.bytedance.android.btm.api.model.PageFinder r3 = com.bytedance.android.btm.api.model.PageFinder.via(r3)
            java.lang.String r0 = "via(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            com.bytedance.android.bcm.api.model.BcmParams$Companion r0 = com.bytedance.android.bcm.api.model.BcmParams.Companion
            if (r2 == 0) goto Lbd
            java.util.Map r7 = (java.util.Map) r7
        La3:
            com.bytedance.android.bcm.api.model.BcmParams r2 = r0.fromMap(r7)
            if (r1 == 0) goto Lb8
            X.0h1x r0 = X.C1192580h1x.LIZIZ
            org.json.JSONObject r1 = r0.anyToJsonObject(r1, r6)
            com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService r0 = com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate.LIZJ()
            if (r0 == 0) goto Lb8
            r0.appendStandardBcmParams(r2, r1)
        Lb8:
            java.lang.String r0 = r4.createJumpSourceBtmToken(r5, r3, r2)
            return r0
        Lbd:
            r7 = r6
            goto La3
        Lbf:
            r1 = r6
            goto L7a
        Lc1:
            r3 = r6
            goto L6d
        Lc3:
            r9 = r6
            goto L37
        Lc6:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailGeneralMethod.LJII(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData):java.lang.String");
    }

    @Override // X.InterfaceC874540YCj
    public final void LIZIZ(InterfaceC537170KvI interfaceC537170KvI, CompletionBlock<C0YDN> completionBlock) {
        C874530YCi.LJI(interfaceC537170KvI, completionBlock);
    }

    public OpenDetailGeneralMethod(ContextProviderFactory contextProviderFactory, XContextProviderFactory xContextProviderFactory) {
        this.LIZ = contextProviderFactory;
        this.LIZIZ = xContextProviderFactory;
    }

    public static Integer LJIIJ(C0YD0 c0yd0, Aweme aweme) {
        C0LMX c0lmx;
        List<Aweme> awemeList;
        if (aweme != null) {
            Object obj = c0yd0.LJIIJ;
            if ((obj instanceof C0LMX) && (c0lmx = (C0LMX) obj) != null && (awemeList = c0lmx.getAwemeList()) != null) {
                int i = 0;
                for (Object obj2 : awemeList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme2 = (Aweme) obj2;
                    if (aweme == aweme2 && aweme.getAwemeType() == aweme2.getAwemeType()) {
                        return Integer.valueOf(i);
                    }
                    i = i2;
                }
            }
        }
        return null;
    }

    public static boolean LJIIZILJ(String str, Map map) {
        if (CloseInnerRerankInDeconstruct.LIZ() && (AppMonitor.INSTANCE.getCurrentActivity() instanceof InterfaceC867750XuE)) {
            return false;
        }
        if (!Intrinsics.areEqual(map.get("search_inner_rerank"), Double.valueOf(1.0d)) && !Intrinsics.areEqual(str, "homepage_search_result")) {
            return false;
        }
        return true;
    }

    public static String LJIIIZ(Context context, String str) {
        if (str == null) {
            return "general_search";
        }
        switch (str.hashCode()) {
            case -85567126:
                if (!str.equals("experience")) {
                    return "general_search";
                }
                return "search_experience";
            case 3322092:
                if (!str.equals("live")) {
                    return "general_search";
                }
                if (C1168140gOX.LJIILIIL(context)) {
                    return "search_result_lifeservice_live";
                }
                return "search_result_live";
            case 110546223:
                if (!str.equals(MiPushMessage.KEY_TOPIC)) {
                    return "general_search";
                }
                return "challenge";
            case 1484834676:
                if (!str.equals("general_scan")) {
                    return "general_search";
                }
                return "general_search_scan";
            case 1671386080:
                if (!str.equals("discuss")) {
                    return "general_search";
                }
                return "search_discussion";
            default:
                return "general_search";
        }
    }

    public final void LJI(Bundle bundle, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                bundle.putString(str, (String) value);
            } else if (value instanceof Integer) {
                bundle.putInt(str, ((Number) value).intValue());
            } else if (value instanceof Double) {
                bundle.putDouble(str, ((Number) value).doubleValue());
            } else if (value instanceof Float) {
                bundle.putFloat(str, ((Number) value).floatValue());
            } else if (value instanceof Long) {
                bundle.putLong(str, ((Number) value).longValue());
            } else if (value instanceof LinkedTreeMap) {
                bundle.putString(str, C1192580h1x.LIZIZ.toJson(value));
            } else if (value instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) value);
            } else if (value instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) value);
            }
        }
    }

    @Override // X.InterfaceC874540YCj
    public final void LIZJ(String str, InterfaceC537170KvI interfaceC537170KvI, CompletionBlock completionBlock) {
        C874530YCi.LJ(str, interfaceC537170KvI, completionBlock);
    }

    public static Function2 LJIILLIIL(OpenDetailGeneralMethod openDetailGeneralMethod, OpenDetailData openDetailData, Context context, C0YD0 c0yd0) {
        openDetailGeneralMethod.getClass();
        return new OpenDetailGeneralMethod$injectBundle$1(c0yd0, openDetailData, openDetailGeneralMethod, context, null);
    }

    public static void LJFF(C0YDE c0yde, C0YD0 c0yd0, Aweme aweme, Context context) {
        String str;
        if (NewHubbleHomePageSearchPlan.LIZ() && c0yd0 != null) {
            ItemMobParam itemMobParam = c0yd0.LIZLLL;
            View view = null;
            if (itemMobParam != null) {
                str = itemMobParam.LJII;
            } else {
                str = null;
            }
            if ((Intrinsics.areEqual(str, "homepage_search_result") || (AppMonitor.INSTANCE.getCurrentActivity() instanceof IMainActivity)) && aweme != null && context != null) {
                c0yde.LJIILL = Boolean.TRUE;
                List listLIZ = C0G0D.LIZ(c0yd0.LIZ.getAwemeList());
                WeakReference<View> weakReference = c0yd0.LJ;
                if (weakReference != null) {
                    view = weakReference.get();
                }
                c0yde.LJIILLIIL = new C0YDF(aweme, listLIZ, view, context);
            }
        }
    }

    public static void LJIJ(AbstractC1023460cdB abstractC1023460cdB, C0YD0 c0yd0, Aweme aweme, OpenDetailData openDetailData) {
        FragmentActivity fragmentActivity;
        MultiColumnViewModel multiColumnViewModel;
        int iIntValue;
        Object obj;
        String str;
        Object obj2;
        Object obj3;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String str2;
        Map map;
        Map<String, Object> logExtra = openDetailData.getLogExtra();
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        String string = null;
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && (multiColumnViewModel = (MultiColumnViewModel) ViewModelProviders.of(fragmentActivity).get(MultiColumnViewModel.class)) != null) {
            Integer numLJIIJ = c0yd0.LJIJ;
            int searchPosition = -1;
            if ((numLJIIJ != null && numLJIIJ.intValue() >= 0) || (numLJIIJ = LJIIJ(c0yd0, aweme)) != null) {
                iIntValue = numLJIIJ.intValue();
            } else {
                Integer numValueOf = Integer.valueOf(c0yd0.LJIIL);
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = -1;
                }
            }
            C880790YaA c880790YaA = (C880790YaA) ViewModelProviders.of(fragmentActivity).get(C880790YaA.class);
            if (c880790YaA != null) {
                c880790YaA.Yk1(iIntValue);
            }
            if (abstractC1023460cdB instanceof SearchInnerReRankModel) {
                if (logExtra != null) {
                    obj = logExtra.get("search_result_id");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" id1:");
                sb.append(str);
                StringBuilderCache.release(sb);
                if (str == null) {
                    if (logExtra != null) {
                        obj2 = logExtra.get("search_params");
                    } else {
                        obj2 = null;
                    }
                    if ((obj2 instanceof Map) && (map = (Map) obj2) != null) {
                        obj3 = map.get("search_result_id");
                    } else {
                        obj3 = null;
                    }
                    if ((obj3 instanceof String) && (str2 = (String) obj3) != null) {
                        string = str2;
                    } else {
                        JSONObject originParamsJson = openDetailData.getOriginParamsJson();
                        if (originParamsJson != null && (jSONObjectOptJSONObject = originParamsJson.optJSONObject("log_extra")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("search_params")) != null) {
                            string = Long.valueOf(jSONObjectOptJSONObject2.optLong("search_result_id")).toString();
                        }
                    }
                } else {
                    string = str;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" id:");
                sb2.append(string);
                StringBuilderCache.release(sb2);
                SearchInnerReRankModel searchInnerReRankModel = (SearchInnerReRankModel) abstractC1023460cdB;
                HashSet<String> hashSet = multiColumnViewModel.d;
                if (aweme != null) {
                    searchPosition = aweme.getSearchPosition();
                }
                searchInnerReRankModel.LJLIL(string, hashSet, searchPosition);
            }
        }
    }

    public static void LJIJI(C0YD0 c0yd0, C0YD0 c0yd02, OpenDetailData openDetailData, Aweme aweme) {
        String str;
        String str2;
        Object obj;
        String str3;
        ItemMobParam itemMobParam;
        String str4;
        ItemMobParam itemMobParam2;
        if (aweme == null) {
            return;
        }
        String str5 = "";
        if (c0yd0 == null || (itemMobParam2 = c0yd0.LIZLLL) == null || (str = itemMobParam2.LIZLLL) == null) {
            str = "";
        }
        if ((c0yd0 == null || (str2 = c0yd0.LJIJI) == null) && (c0yd02 == null || (str2 = c0yd02.LJIJI) == null)) {
            str2 = "";
        }
        C1192580h1x c1192580h1x = C1192580h1x.LIZIZ;
        Map<String, Object> logExtra = openDetailData.getLogExtra();
        if (logExtra != null) {
            obj = logExtra.get("search_params");
        } else {
            obj = null;
        }
        String strOptString = c1192580h1x.anyToJsonObject(obj, null).optString("aladdin_button_type");
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        C431801fN.LIZ(2, aid);
        String aid2 = aweme.getAid();
        if (aid2 == null) {
            aid2 = "";
        }
        SearchVideoPlayExperienceState searchVideoPlayExperienceState = SearchVideoPlayExperienceState.CLICK_TO_INNER;
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("tab_type", str);
        pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, "click_transition_cost");
        pairArr[2] = TuplesKt.to("click_play_continuously", ProfileManager.VERSION);
        pairArr[3] = TuplesKt.to("card_name", str2);
        if (C21629519e6.LJJJIL(aweme)) {
            str3 = "album";
        } else {
            str3 = UGCMonitor.TYPE_VIDEO;
        }
        pairArr[4] = TuplesKt.to("card_business_type", str3);
        pairArr[5] = TuplesKt.to("is_lynx_card", ProfileManager.VERSION);
        pairArr[6] = TuplesKt.to("rank", String.valueOf(openDetailData.getCardRank()));
        if (strOptString == null || strOptString.length() == 0) {
            strOptString = "default";
        }
        pairArr[7] = TuplesKt.to("click_area_type", strOptString);
        if (c0yd0 != null && (itemMobParam = c0yd0.LIZLLL) != null && (str4 = itemMobParam.LJII) != null) {
            str5 = str4;
        }
        pairArr[8] = TuplesKt.to("source_from", str5);
        C431801fN.LIZJ(aid2, searchVideoPlayExperienceState, MapsKt__MapsKt.hashMapOf(pairArr));
    }

    public final void LJIILL(Context context, Bundle bundle, String str, Map map) {
        int iIntValue;
        String str2;
        String str3;
        Integer num;
        SearchUserGuide searchUserGuide;
        int iIntValue2;
        int iIntValue3;
        Object obj = map.get("show_guide");
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            Lazy lazy = SearchTools.LIZ;
            GlobalDoodleConfig globalDoodleConfigLIZLLL = SearchTools.LIZLLL(context);
            if (globalDoodleConfigLIZLLL != null && (searchUserGuide = globalDoodleConfigLIZLLL.userGuide) != null) {
                bundle.putBoolean("should_show_search_guide", searchUserGuide.showInflowGuide);
                Integer num2 = searchUserGuide.inflowSecond;
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                bundle.putInt("search_guide_delay", iIntValue2);
                Integer num3 = searchUserGuide.inflowStop;
                if (num3 != null) {
                    iIntValue3 = num3.intValue();
                } else {
                    iIntValue3 = -1;
                }
                bundle.putInt("search_guide_duration", iIntValue3);
            }
        }
        if (Intrinsics.areEqual(map.get("long_desc_open"), bool)) {
            bundle.putBoolean("is_long_desc", true);
        }
        if (Intrinsics.areEqual(this.LIZJ, "rn_rank_list")) {
            C16DW c16dw = new C16DW();
            c16dw.LJJIIJ = true;
            Object obj2 = map.get("next_cursor");
            if ((obj2 instanceof Integer) && (num = (Integer) obj2) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 1;
            }
            c16dw.LJJJJZ = Integer.valueOf(iIntValue);
            Object obj3 = map.get("rank_id");
            if (obj3 instanceof String) {
                str2 = (String) obj3;
            } else {
                str2 = null;
            }
            String str4 = "";
            if (str2 == null) {
                str2 = "";
            }
            c16dw.LJJIJ = str2;
            Object obj4 = map.get("rank_pois");
            if ((obj4 instanceof String) && (str3 = (String) obj4) != null) {
                str4 = str3;
            }
            c16dw.LJJIJIIJI = str4;
            bundle.putSerializable("poi_feed_param", c16dw.LIZIZ());
        } else {
            LJI(bundle, map);
        }
        if (Intrinsics.areEqual(map.get("search_inner_rerank"), Double.valueOf(1.0d))) {
            Object obj5 = map.get("doc_layout_type");
            if (!(obj5 instanceof String)) {
                obj5 = null;
            }
            if (Intrinsics.areEqual(obj5, "2") || Intrinsics.areEqual(obj5, "0")) {
                if (Intrinsics.areEqual(str, "search_inner_rerank") && !LJIIZILJ(null, map)) {
                    return;
                }
                bundle.putBoolean("search_inner_rerank", true);
            }
        }
    }

    public static AbstractC1023460cdB LJIIJJI(C0YD0 c0yd0, Aweme aweme, Integer num, Map map, Bundle bundle) {
        String str;
        HashSet<String> hashSet;
        HashMap<String, Integer> map2;
        String str2;
        String str3;
        FragmentActivity fragmentActivity;
        AbstractC1023460cdB<?, ?> abstractC1023460cdB = c0yd0.LJIIJ;
        ItemMobParam itemMobParam = c0yd0.LIZLLL;
        String aid = null;
        if (itemMobParam != null) {
            str = itemMobParam.LJII;
        } else {
            str = null;
        }
        if (map != null && LJIIZILJ(str, map)) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                MultiColumnViewModel multiColumnViewModel = (MultiColumnViewModel) ViewModelProviders.of(fragmentActivity).get(MultiColumnViewModel.class);
                hashSet = multiColumnViewModel.d;
                map2 = multiColumnViewModel.e;
            } else {
                hashSet = null;
                map2 = null;
            }
            Object obj = map.get("doc_layout_type");
            if ((obj instanceof String) && (str2 = (String) obj) != null && (Intrinsics.areEqual(str2, "2") || Intrinsics.areEqual(str2, "0"))) {
                SearchInnerReRankModel searchInnerReRankModel = new SearchInnerReRankModel();
                if (abstractC1023460cdB instanceof C0YOB) {
                    C0YOB c0yob = (C0YOB) abstractC1023460cdB;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    }
                    searchInnerReRankModel = searchInnerReRankModel;
                    searchInnerReRankModel.LJLIIL(c0yob, hashSet, map2, aid, num, str2);
                } else if (abstractC1023460cdB instanceof AbstractC888220Ym9) {
                    AbstractC888220Ym9<?> abstractC888220Ym9 = (AbstractC888220Ym9) abstractC1023460cdB;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    }
                    searchInnerReRankModel.LJLIIIL(abstractC888220Ym9, hashSet, map2, aid, aweme, num, str2);
                }
                if (Intrinsics.areEqual(str2, "2")) {
                    str3 = "dual";
                } else if (Intrinsics.areEqual(str2, "0")) {
                    str3 = "single";
                } else {
                    str3 = "";
                }
                bundle.putString("column_type", str3);
                return searchInnerReRankModel;
            }
        }
        return abstractC1023460cdB;
    }
}
