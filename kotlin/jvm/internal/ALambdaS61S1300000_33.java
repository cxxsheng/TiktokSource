package kotlin.jvm.internal;

import X.C21629519e6;
import X.InterfaceC1658660t9h;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aggregation.repository.StoryFeedPagedRepo;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.jsbridge.IAvExternalJsBridgeService;
import com.ss.ugc.aweme.ShootPositionTagInteractionStickerStruct;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS61S1300000_33 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS61S1300000_33 aLambdaS61S1300000_33, Object obj) {
        String aid;
        String authorUid;
        IExternalService it = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IAvExternalJsBridgeService iAvExternalJsBridgeServiceBridgeService = it.bridgeService();
        Context context = (Context) aLambdaS61S1300000_33.l2;
        String str = aLambdaS61S1300000_33.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = ((ShootPositionTagInteractionStickerStruct) aLambdaS61S1300000_33.l3).shootPositionId;
        if (str3 == null) {
            str3 = "";
        }
        Aweme aweme = (Aweme) aLambdaS61S1300000_33.l1;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        Aweme aweme2 = (Aweme) aLambdaS61S1300000_33.l1;
        if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
            str2 = authorUid;
        }
        iAvExternalJsBridgeServiceBridgeService.openCameraPositionDetail(context, str, "photo_tag", str3, aid, str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS61S1300000_33 aLambdaS61S1300000_33, Object obj) {
        String aid;
        Throwable th = (Throwable) obj;
        if (((StoryFeedPagedRepo) aLambdaS61S1300000_33.l3).LJIJJLI < 2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StoryFeedPagedRepo storyFeedPagedRepo = (StoryFeedPagedRepo) aLambdaS61S1300000_33.l3;
            if (jCurrentTimeMillis - storyFeedPagedRepo.LJIL > 1000) {
                storyFeedPagedRepo.LJIJJLI++;
                storyFeedPagedRepo.LJIL = System.currentTimeMillis();
                List mutableList = ArraysKt___ArraysKt.toMutableList(((StoryFeedPagedRepo) aLambdaS61S1300000_33.l3).LJIIIIZZ);
                ArraysKt___ArraysJvmKt.fill$default(((StoryFeedPagedRepo) aLambdaS61S1300000_33.l3).LJIIIIZZ, (Object) null, 0, 0, 6, (Object) null);
                StoryFeedPagedRepo storyFeedPagedRepo2 = (StoryFeedPagedRepo) aLambdaS61S1300000_33.l3;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : mutableList) {
                    StoryStruct storyStruct = (StoryStruct) obj2;
                    Aweme story = null;
                    if (storyStruct != null && storyStruct.getStory() != null) {
                        if (storyStruct != null) {
                            story = storyStruct.getStory();
                        }
                        storyFeedPagedRepo2.getClass();
                        if (!C21629519e6.LJIILJJIL(story)) {
                            arrayList.add(obj2);
                        }
                    }
                }
                ((StoryFeedPagedRepo) aLambdaS61S1300000_33.l3).LJII = mutableList.size();
                storyFeedPagedRepo2.LJIIIIZZ = (StoryStruct[]) arrayList.toArray(new StoryStruct[0]);
                ((StoryFeedPagedRepo) aLambdaS61S1300000_33.l3).LJIIL.clear();
                ((StoryFeedPagedRepo) aLambdaS61S1300000_33.l3).LJIILLIIL.clear();
                ((StoryFeedPagedRepo) aLambdaS61S1300000_33.l3).LJIJJLI();
                StoryFeedPagedRepo storyFeedPagedRepo3 = (StoryFeedPagedRepo) aLambdaS61S1300000_33.l3;
                PublishSubject<Pair<String, Integer>> publishSubject = storyFeedPagedRepo3.LJIJI;
                Aweme aweme = storyFeedPagedRepo3.LIZ;
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                publishSubject.onNext(TuplesKt.to(aid, Integer.valueOf(((StoryGroupStruct) aLambdaS61S1300000_33.l2).getOffset())));
            }
        }
        InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api.getStoryFeeds failed authorUid:");
        sb.append(((Aweme) aLambdaS61S1300000_33.l1).getAuthorUid());
        sb.append(", cursor: ");
        sb.append(aLambdaS61S1300000_33.s0);
        sb.append(" count:");
        sb.append(((StoryFeedPagedRepo) aLambdaS61S1300000_33.l3).LJIJJLI);
        interfaceC1658660t9hLJIJJLI.LIZ("StoryRepository", StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S1300000_33(StoryFeedPagedRepo storyFeedPagedRepo, StoryGroupStruct storyGroupStruct, Aweme aweme, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = storyFeedPagedRepo;
        this.l2 = storyGroupStruct;
        this.l1 = aweme;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S1300000_33(Context context, String str, ShootPositionTagInteractionStickerStruct shootPositionTagInteractionStickerStruct, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l2 = context;
        this.s0 = str;
        this.l3 = shootPositionTagInteractionStickerStruct;
        this.l1 = aweme;
    }
}
